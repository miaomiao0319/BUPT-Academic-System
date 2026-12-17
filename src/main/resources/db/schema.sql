CREATE TABLE IF NOT EXISTS student (
    id INTEGER PRIMARY KEY,
    student_no TEXT NOT NULL UNIQUE CHECK(length(trim(student_no)) BETWEEN 1 AND 32),
    name TEXT NOT NULL CHECK(length(trim(name)) BETWEEN 1 AND 80),
    major TEXT NOT NULL CHECK(length(trim(major)) BETWEEN 1 AND 80),
    class_name TEXT NOT NULL CHECK(length(trim(class_name)) BETWEEN 1 AND 80)
);
CREATE TABLE IF NOT EXISTS m0_metadata (key TEXT PRIMARY KEY);
INSERT OR IGNORE INTO student(student_no,name,major,class_name)
SELECT 'DEMO001','示例学生甲','软件工程','软工2601' WHERE NOT EXISTS(SELECT 1 FROM m0_metadata WHERE key='student_seed_v1');
INSERT OR IGNORE INTO student(student_no,name,major,class_name)
SELECT 'DEMO002','示例学生乙','计算机科学','计科2601' WHERE NOT EXISTS(SELECT 1 FROM m0_metadata WHERE key='student_seed_v1');
INSERT OR IGNORE INTO m0_metadata(key) VALUES ('student_seed_v1');
