@echo off
cd /d "%~dp0"
echo GharKharch: nayi app online bhej rahe hain...
call firebase deploy --only hosting --project ghar-kharch-217f3
pause
