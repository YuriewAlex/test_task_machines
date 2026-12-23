# Задача 2

## 1. Состав таблиц

Имеется таблица `department` с полями `id` и `name`, описывающая названия отделов в компании.
Также есть таблица `employee` с полями `id, department_id, chief_id, name, salary`, описывающая сотрудников, их заплату и в каком отделе они работают.


**Связи в таблицах**

- Many-to-one`employee.departmetn_id → department.id`: несколько сотрудников могут работать в одном отделе.
- Many-to-one `employee.chief_id → employee.id`: несколько сотрудников подчиняются одному руководителю.

**Рекомендуемые индексы**

- `Employee(DEPARTMENT_ID)`: индекс для ускорения поиска сотрудников по отделам.
- `Employee(CHIEF_ID)`: индекс для ускорения поиска подчиненных по руководителю.

## 2. Проверка дублей

Если запрос возвращает не пустое значение, то дубли есть.

```sql
SELECT id, COUNT(*)
FROM department
GROUP BY id
HAVING COUNT(*) > 1;

SELECT id, COUNT(*)
FROM employee
GROUP BY id
HAVING COUNT(*) > 1;
```

## 3. Присвоение новых ID дублям


```sql
UPDATE department d
SET id = (SELECT MAX(id) FROM department) + x.n
FROM (
    SELECT ctid AS row_id, ROW_NUMBER() OVER () AS n
    FROM department a
    WHERE EXISTS (SELECT 1 FROM department b
                  WHERE b.id = a.id AND b.ctid < a.ctid)
) x
WHERE d.ctid = x.row_id;

UPDATE employee e
SET id = (SELECT MAX(id) FROM employee) + x.n
FROM (
    SELECT ctid AS row_id, ROW_NUMBER() OVER () AS n
    FROM employee a
    WHERE EXISTS (SELECT 1 FROM employee b
                  WHERE b.id = a.id AND b.ctid < a.ctid)
) x
WHERE e.ctid = x.row_id;
```


## 4. Нахождение руководителей без руководителей

```sql
SELECT DISTINCT m.*
FROM employee m
JOIN employee boss ON boss.id = m.chief_id
JOIN employee sub ON sub.chief_id = m.id
WHERE boss.chief_id IS NULL;
```

## 5. Отделы с наибольшим числом сотрудников

```sql
SELECT d.id, d.name, COUNT(*) AS employees
FROM department d
JOIN employee e ON e.departmetn_id = d.id
GROUP BY d.id, d.name
ORDER BY employees DESC
LIMIT 3;
```

## 6. Отделы без руководителей


```sql
SELECT *
FROM department
WHERE id NOT IN (
    SELECT departmetn_id
    FROM employee
    WHERE id IN (SELECT chief_id FROM employee)
    AND departmetn_id IS NOT NULL
);
```