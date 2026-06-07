@echo off
:: FFmpeg stream script for Windows
:: Edit the variables below to match your device names

set VIDEO_DEVICE="Integrated Camera"
set AUDIO_DEVICE="Microphone (Realtek Audio)"
set RTMP_URL=rtmp://localhost/live/mystream

echo Listing available devices...
ffmpeg -list_devices true -f dshow -i dummy

echo.
echo Starting stream using:
echo Video: %VIDEO_DEVICE%
echo Audio: %AUDIO_DEVICE%
echo URL: %RTMP_URL%
echo.

:: Uncomment the line you want to use

:: Option 1: Video only
:: ffmpeg -f dshow -i video=%VIDEO_DEVICE% -vcodec libx264 -preset ultrafast -tune zerolatency -f flv %RTMP_URL%

:: Option 2: Video and Audio
ffmpeg -f dshow -i video=%VIDEO_DEVICE%:audio=%AUDIO_DEVICE% -vcodec libx264 -preset ultrafast -tune zerolatency -acodec aac -f flv %RTMP_URL%

pause
