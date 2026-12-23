# Задача 1

Предположим, что наша таблица называется ```gearbox_data```. Сначала отберем строки с ```value = 1``` и сгруппируем их
по ```mode```. Дальше сделаем разметку групп по интервалу времени, если он больше 10 с, то значит начался новый период работы. 
В конце выводим отсортированный результат. Временем окончания периода считаем последнее время когда режим был включен + 10 с.



```sql
WITH on_rows AS (
    SELECT mode, datename,
    LAG(datename) OVER (PARTITION BY mode ORDER BY datename) AS prev_ts
    FROM gearbox_data
    WHERE value = 1
),
marked AS (
    SELECT mode, datename,
    COUNT(*) FILTER (WHERE prev_ts IS NULL OR datename - prev_ts > interval '10 seconds')
        OVER (PARTITION BY mode ORDER BY datename) AS grp
    FROM on_rows
)
SELECT mode,
    MIN(datename) AS started_at,
    MAX(datename) + interval '10 seconds' AS ended_at
FROM marked
GROUP BY mode, grp
ORDER BY started_at, mode;
```