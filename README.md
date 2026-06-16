## Базовое использование Langchain4j
#### Настройки:
Сначала требуется в докере запустить ollama (docker run -d -v ollama:/root/.ollama -p 11434:11434 --name ollama ollama/ollama) CPU!!!

После чего в ollama загрузить манифест ЛЛМ и запустить (docker exec -it ollama ollama run qwen3-coder:480b-cloud).

Для облачных версий потребуется регистрация на сайте https://ollama.com и привязка ssh.

После запуска ЛЛМ можно запускать веб приложение spring и делать запрос к http://localhost:8080/call с указанием тела запроса
{
"userRequest": "who are you?"
}
