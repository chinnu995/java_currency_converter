# Database Query Script for Currency Converter
# Usage: .\query_db.ps1 [command]
# Commands: users, conversions, all

param(
    [Parameter(Mandatory=$false)]
    [string]$Command = "help"
)

$baseUrl = "http://localhost:8080/api/db"

function Show-Help {
    Write-Host "`n=== Currency Converter Database Query Tool ===" -ForegroundColor Cyan
    Write-Host "`nUsage: .\query_db.ps1 [command]" -ForegroundColor Yellow
    Write-Host "`nAvailable Commands:" -ForegroundColor Green
    Write-Host "  users         - Show all users"
    Write-Host "  conversions   - Show all conversion history"
    Write-Host "  all           - Show conversions with user details"
    Write-Host "  help          - Show this help message"
    Write-Host "`nExamples:" -ForegroundColor Green
    Write-Host "  .\query_db.ps1 users"
    Write-Host "  .\query_db.ps1 conversions"
    Write-Host ""
}

function Query-Database {
    param($endpoint)
    
    try {
        $response = Invoke-RestMethod -Uri "$baseUrl/$endpoint" -Method Get
        $response | ConvertTo-Json -Depth 10 | Write-Output
    } catch {
        Write-Host "Error: $_" -ForegroundColor Red
        Write-Host "Make sure the application is running on http://localhost:8080" -ForegroundColor Yellow
    }
}

switch ($Command.ToLower()) {
    "users" {
        Write-Host "`nFetching all users..." -ForegroundColor Cyan
        Query-Database "users"
    }
    "conversions" {
        Write-Host "`nFetching all conversions..." -ForegroundColor Cyan
        Query-Database "conversions"
    }
    "all" {
        Write-Host "`nFetching conversions with user details..." -ForegroundColor Cyan
        Query-Database "conversions-with-users"
    }
    "help" {
        Show-Help
    }
    default {
        Write-Host "Unknown command: $Command" -ForegroundColor Red
        Show-Help
    }
}
