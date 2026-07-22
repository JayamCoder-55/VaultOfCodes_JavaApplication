@echo off
title Student Fee Payer App
echo Compiling project...
javac -cp .;lib/* -d bin src/com/feepayerapp/config/*.java src/com/feepayerapp/model/*.java src/com/feepayerapp/dao/*.java src/com/feepayerapp/ui/*.java src/com/feepayerapp/*.java

if %errorlevel% equ 0 (
    echo Launching Application...
    java -cp bin;lib/* com.feepayerapp.Main
) else (
    echo Compilation failed!
    pause
)