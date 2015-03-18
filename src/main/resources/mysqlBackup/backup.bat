@echo off
echo Running dump...
C:\wamp\bin\mysql\mysql5.6.17\bin\mysqldump -uiozee -p60sql61 --result-file="%PRINTADMIN_HOME%\file.sql" eaPrint
pause
echo Done!