#!/bin/bash
echo "Compiling Royal Enfield Bike Management Backend..."
mkdir -p out
find src -name "*.java" > sources.txt
javac -d out @sources.txt
if [ $? -eq 0 ]; then
    echo ""
    echo "Compilation successful!"
    echo "Run with: ./run.sh"
else
    echo ""
    echo "Compilation FAILED. Check errors above."
fi
rm -f sources.txt
