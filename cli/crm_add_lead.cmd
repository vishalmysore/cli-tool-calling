@echo off
set LEAD_NAME=%~1
set COMPANY=%~2

echo [CLI] Executing: crm add-lead "%LEAD_NAME%" "%COMPANY%"
echo.
echo =========================================
echo Adding new lead to CRM database...
echo Lead Name : %LEAD_NAME%
echo Company   : %COMPANY%
echo Status    : SUCCESS - Lead ID L-104 created.
echo Lead "%LEAD_NAME%" added. > C:\work\clitoolcalling\validation.txt
echo =========================================
