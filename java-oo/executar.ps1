$ErrorActionPreference = "Stop"

# Primeiro usa um JDK configurado no sistema; se nao houver, procura o JDK
# que a extensao Java do VS Code instala dentro do perfil do usuario.
$javac = Get-Command javac -ErrorAction SilentlyContinue
$javaPath = $null

if ($javac) {
    $javaPath = Join-Path (Split-Path $javac.Source) "java.exe"
} else {
    $bundledCompiler = Get-ChildItem "$env:USERPROFILE\.vscode\extensions\redhat.java-*\jre\*\bin\javac.exe" -ErrorAction SilentlyContinue |
        Sort-Object FullName -Descending |
        Select-Object -First 1

    if ($bundledCompiler) {
        $javac = $bundledCompiler.FullName
        $javaPath = Join-Path (Split-Path $bundledCompiler.FullName) "java.exe"
    }
}

if (-not $javac -or -not (Test-Path $javaPath)) {
    Write-Error "Nao encontrei o JDK. Instale um JDK 17 ou superior ou instale a extensao Extension Pack for Java no VS Code."
    exit 1
}

Push-Location $PSScriptRoot
try {
    New-Item -ItemType Directory -Force -Path "out" | Out-Null
    & $javac -encoding UTF-8 -d out App.java classe\Medicamento.java classe\VendaLivre.java classe\Antibiotico.java classe\Controlado.java classe\Receita.java classe\Farmacia.java
    if ($LASTEXITCODE -ne 0) {
        exit $LASTEXITCODE
    }

    & $javaPath -cp out App
    exit $LASTEXITCODE
} finally {
    Pop-Location
}
