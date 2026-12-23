@echo off
cd /d "%~dp0"
echo GharKharch: app aur login ke rules online bhej rahe hain...
call firebase deploy --only hosting,firestore:rules --project ghar-kharch-217f3
pause
