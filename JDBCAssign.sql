create database jdbc1DB;
use jdbc1DB;

create table student(
id int primary key,
name varchar(20),
marks int
);

INSERT INTO student VALUES (101, 'Priya', 85);
INSERT INTO student VALUES (102, 'Ram', 90);

DELIMITER &&
create procedure getStudentById(
in p_id int
)
begin 
select id,name,marks
from student
where id = p_id;
end &&
DELIMITER ;

CALL getStudentById(101);
