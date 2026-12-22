#!/usr/bin/env groovy
// Releases go to https://zeugwerk.dev/downloads/Zeugwerk Quickstart/; a release starts the Quickstart Visualization.
// The Visualization compiles .NET 4 bindings only, so every build makes those.
staging(release: 'Zeugwerk Quickstart', releaseDownstream: 'Zeugwerk-Development-Kit/Quickstart_Visualization',
        TC3BINDINGS_PARAMS: '--no-prefix --dotnet 4')
