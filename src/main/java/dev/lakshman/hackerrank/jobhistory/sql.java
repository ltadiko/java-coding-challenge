/*
package dev.lakshman.hackerrank.jobhistory;

public class sql {

    */
/*
Enter your query below.
Please append a semicolon ";" at the end of the query
*//*


    SELECT
            job_name,
    MAX(execution_id) AS last_execution_id
    FROM
            job_executions
    GROUP BY
    job_name;


    */
/*
Enter your query below.
Please append a semicolon ";" at the end of the query
*//*


    SELECT
    jobExecutions.job_name,
    jobExecutions.execution_id AS last_execution_id,
    max(jobStatusHistory.timestamp)  as latest_timestamp

    FROM
    job_executions jobExecutions
    join
    job_status_history jobStatusHistory on jobStatusHistory.execution_id = jobExecutions.execution_id
    where jobExecutions.execution_id IN (
            SELECT MAX(execution_id) from job_executions
    group by job_name
)
    GROUP by jobExecutions.job_name,jobExecutions.execution_id;

*/
/*
Enter your query below.
Please append a semicolon ";" at the end of the query
*//*


    SELECT
    jobExecutions.job_name,
    jobStatusHistory.status
            FROM
    job_executions jobExecutions
    join
    job_status_history jobStatusHistory on jobStatusHistory.execution_id = jobExecutions.execution_id
    where jobExecutions.execution_id IN (
            SELECT MAX(execution_id) from job_executions
    group by job_name
)
        -- filter for the latest timestamp job status history
    AND jobStatusHistory.timestamp = (
    SELECT MAX(timestamp) from job_status_history
    where  execution_id = jobStatusHistory.execution_id
)
}
*/
