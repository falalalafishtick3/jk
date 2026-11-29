# Build configuration note

This project uses ForgeGradle 3.0.197. The previous configuration referenced 3.0.200, which is not a published ForgeGradle release.

The GitHub Actions workflow uses Java 8 and Gradle 4.10.3 for this legacy Minecraft Forge 1.12.2 project.

If the build fails after dependency resolution, check the next compiler/build error separately; this change only corrects the missing ForgeGradle plugin version.
