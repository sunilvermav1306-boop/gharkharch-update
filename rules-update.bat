@echo off
cd /d "%~dp0"
echo Ye sirf tab chalaiye jab sab phones par nayi app khul chuki ho aur Firestore database ban chuka ho.
pause
call firebase deploy --only firestore:rules --project ghar-kharch-217f3
pause
