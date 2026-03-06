@echo off
set EMP_NAME=%~1
set DEPT=%~2

echo [CLI] Executing: hr onboard "%EMP_NAME%" "%DEPT%"
echo.
echo =========================================
echo Onboarding New Employee...
echo Name       : %EMP_NAME%
echo Department : %DEPT%
echo System     : Provisioning IT accounts...
echo Setup      : Scheduling orientation...
echo Status     : SUCCESS - Employee ID E-004 created.
echo Onboarded %EMP_NAME% to %DEPT%. >> C:\work\clitoolcalling\validation.txt
echo =========================================
