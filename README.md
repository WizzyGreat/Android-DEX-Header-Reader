## README.md

# Android DEX Header Reader

A Java tool that reads Android DEX (Dalvik Executable) files and extracts header information.

## Features

- Read DEX file magic bytes (dex\n035\0, dex\n037\0, etc.)
- Get actual file size
- Verify file exists
- Error handling

## Requirements

- Java 17 or higher

## Usage

1. Extract classes.dex from any APK:
`bash
unzip -j app.apk classes.dex -d ~/

2. Update path in Dexinfo.java:

String dexPath = "/home/yourusername/classes.dex";
1. Run:

javac Dexinfo.java
java Dexinfo
Example Output

=== DEX FILE INFORMATION ===
Path: /home/greatfavour/classes.dex
Filename: classes.dex
File size: 2576288 bytes
File exists: true
Magic: dex\n035\0
Author
[WizzyGreat]
