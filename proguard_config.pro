
# Preserve the package structure and required classes
-dontwarn **

# Preserve all public classes and methods from being obfuscated
-keep public class * {
    public *;
}

# Obfuscate everything else
-obfuscate

# Output the obfuscated jar
-outjars /mnt/data/hertzmod-obfuscated.jar
