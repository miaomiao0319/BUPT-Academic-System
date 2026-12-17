$ErrorActionPreference = 'Stop'
Set-Location (Join-Path $PSScriptRoot '../..')
$out = Join-Path ([System.IO.Path]::GetTempPath()) ([guid]::NewGuid().ToString())
New-Item -ItemType Directory -Path $out | Out-Null
try {
  $files = @(Get-ChildItem src/main/java/edu/caams/domain,src/main/java/edu/caams/application,src/main/java/edu/caams/infrastructure/persistence/memory -Recurse -Filter *.java | ForEach-Object FullName)
  & javac --release 21 -encoding UTF-8 -d $out @files examples/code/CoreSmoke.java
  if ($LASTEXITCODE -ne 0) { throw 'javac failed' }
  & java -cp $out CoreSmoke
  if ($LASTEXITCODE -ne 0) { throw 'smoke failed' }
} finally { Remove-Item -Recurse -Force $out }
