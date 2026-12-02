# REST API команд

| Метод | URI | Тело запроса | Успех | Ошибки |
| --- | --- | --- | --- | --- |
| GET | `/api/teams?page=0&size=1` | — | `200`, список | `400` |
| GET | `/api/teams/{id}` | — | `200`, карточка | `400`, `404` |
| POST | `/api/teams` | JSON команды | `201`, карточка и заголовок `Location` | `400`, `409`, `415` |
| PUT | `/api/teams/{id}` | JSON команды со всеми полями | `200`, обновлённая карточка | `400`, `404`, `409`, `415` |
| DELETE | `/api/teams/{id}` | — | `204`, пустое тело | `400`, `404`, `409` |

`{id}` — UUID команды. Для `POST` и `PUT` нужен `Content-Type: application/json`. `400` — неверный запрос, `404` — команда не найдена, `409` — дубликат имени или попытка удалить команду с игроками, `415` — неподдерживаемый тип содержимого.

## Примеры JSON

**Тело POST и PUT**

```json
{"name":"Волга Баскет","city":"Самара","description":"Профессиональный баскетбольный клуб.","foundedYear":2004}
```

**Карточка команды**

```json
{"id":"33333333-3333-4333-8333-333333333333","name":"Волга Баскет","city":"Самара","description":"Профессиональный баскетбольный клуб.","foundedYear":2004}
```

**Список команд**

```json
{
  "content": [{"id":"33333333-3333-4333-8333-333333333333","name":"Волга Баскет","city":"Самара","description":"Профессиональный баскетбольный клуб."}],
  "page":0,"size":1,"totalElements":2,"totalPages":2,"first":true,"last":false
}
```

## Проверка в PowerShell

Выполните блок при запущенном приложении. Команды создают, читают, обновляют и удаляют одну тестовую команду.

```powershell
$api = 'http://localhost:8083/api/teams'
$name = "API Demo $([guid]::NewGuid().ToString('N').Substring(0, 8))"
$team = @{ name=$name; city='Самара'; description='Учебная команда баскетбольной лиги.'; foundedYear=2004 }

$created = $team | ConvertTo-Json -Compress | curl.exe -fsS --json '@-' $api
if ($LASTEXITCODE -ne 0) { throw 'Не удалось создать тестовую команду' }
$created
$teamUrl = "$api/$(($created | ConvertFrom-Json).id)"

curl.exe -fsS -i -w '\n' "$($api)?page=0&size=1" $teamUrl
$team.city = 'Казань'
$team | ConvertTo-Json -Compress | curl.exe -fsS -i -X PUT --json '@-' $teamUrl
curl.exe -fsS -i -X DELETE $teamUrl
```
