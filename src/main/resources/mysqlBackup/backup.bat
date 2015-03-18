@echo off
echo Running dump...
mysqldump -uiozee -p60sql61 --result-file="%PRINTADMIN_HOME%\src\main\resources\mysqlBackup\eaPrint-%DATE:/=-%.sql" eaPrint
echo Done!