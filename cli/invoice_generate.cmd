@echo off
set CUSTOMER_NAME=%~1
set AMOUNT=%~2

echo [CLI] Executing: invoice generate "%CUSTOMER_NAME%" "%AMOUNT%"
echo.
echo =========================================
echo Generating internal invoice...
echo Customer : %CUSTOMER_NAME%
echo Amount   : $%AMOUNT%
echo Status   : SUCCESS - Invoice #8901 generated and emailed.
echo Invoice generated for %CUSTOMER_NAME% for $%AMOUNT%. >> C:\work\clitoolcalling\validation.txt
echo =========================================
