#!/bin/bash

echo "=== Shadow Dungeon Diagnostic Tool ==="
echo

echo "1. Checking Java version..."
java -version
echo

echo "2. Checking if project compiled successfully..."
if [ -f "target/classes/ShadowDungeon.class" ]; then
    echo "✅ ShadowDungeon.class found"
else
    echo "❌ ShadowDungeon.class NOT found - need to compile first"
fi
echo

echo "3. Checking dependencies..."
if [ -d "target/dependency" ]; then
    echo "✅ Dependencies directory exists"
    echo "   Number of JAR files: $(ls target/dependency/*.jar 2>/dev/null | wc -l)"
    if [ -f "target/dependency/bagel-1.9.3.jar" ]; then
        echo "✅ Bagel framework found"
    else
        echo "❌ Bagel framework missing"
    fi
else
    echo "❌ Dependencies not downloaded"
fi
echo

echo "4. Checking resource files..."
if [ -d "res" ]; then
    echo "✅ res/ directory exists"
    echo "   Files in res/:"
    ls -la res/
else
    echo "❌ res/ directory missing"
fi
echo

echo "5. Testing basic compilation..."
source "$HOME/.sdkman/bin/sdkman-init.sh" 2>/dev/null
mvn compile -q
if [ $? -eq 0 ]; then
    echo "✅ Maven compilation successful"
else
    echo "❌ Maven compilation failed"
fi
echo

echo "6. Attempting to run the game..."
echo "   Command: java -cp \"target/classes:target/dependency/*\" ShadowDungeon"
java -cp "target/classes:target/dependency/*" ShadowDungeon 2>&1 | head -10
echo

echo "=== Diagnostic Complete ==="
echo "If you see errors above, please share them for troubleshooting."