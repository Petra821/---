WITH 合計労働時間集計 AS (
	SELECT
	日付,所属コード,所定内勤務,残業,
	to_char(
	CAST(coalesce(所定内勤務, '00:00') AS TIME) +
	CAST(COALESCE(残業, '00:00') AS INTERVAL),
 	'HH24:MI' ) AS 合計労働時間
 	FROM knt.t_sti_kintai tsk
 	WHERE 日付::date BETWEEN '2025/03/01' AND '2025/03/03'
 	)
WITH 店舗別合計労働時間集計 AS ( 
	SELECT 日付,所属コード,所定内勤務,残業,合計労働時間,
 	to_char(SUM(
 		CAST(合計労働時間 AS INTERVAL)),'HH24:MI')
 	AS 店舗別合計労働時間
FROM 合計労働時間集計
WHERE 日付::date BETWEEN '2025/03/01' AND '2025/03/03'
 	)
SELECT 日付,所属コード,所定内勤務,残業,合計労働時間,店舗別合計労働時間
FROM 店舗別合計労働時間集計
WHERE 日付::date BETWEEN '2025/03/01' AND '2025/03/03'
GROUP BY 所属コード;