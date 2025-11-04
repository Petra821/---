CREATE MATERIALIZED VIEW test.attendance_summary
-- TABLESPACE pg_default
WITH 労働時間算出 AS (
	SELECT
		日付,
		所属コード,
		1 AS 人数,
		所定内勤務,
		残業,
		CAST(COALESCE(所定内勤務, '00:00') AS TIME) +
		CAST(COALESCE(残業, '00:00') AS INTERVAL)
		AS 労働時間
 	FROM
 		knt.t_sti_kintai tsk
 	WHERE
 		(日付::DATE BETWEEN '2025/03/01' AND '2025/03/31') 
 		AND 所属コード = '1541' -- sample code
 		AND (所定内勤務 IS NOT NULL OR 残業 IS NOT NULL) 
), 労働時間集計 AS(
		SELECT
		日付,
		所属コード,
			SUM(人数) AS 人数,
			SUM(労働時間) AS 労働時間
		FROM
		労働時間算出
		GROUP BY
		日付,
		所属コード
)
SELECT
	所属コード,
		SUM(人数) AS 合計人数,
		SUM(労働時間) AS 合計労働時間
	FROM
	労働時間集計
	GROUP BY
	所属コード

-- SELECT 
--     -- customer_id,
--     -- SUM(order_amount) AS total_dpent
-- FROM
--     knt.t_sti_kintai tsk
-- GROUP BY
--     -- customer_id
WITH DATA;