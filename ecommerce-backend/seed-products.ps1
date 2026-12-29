# Fetches all products from FakeStore API and POSTs them to your running Spring Boot app
$fakeProducts = Invoke-RestMethod -Uri "https://fakestoreapi.com/products" -Method Get

foreach ($p in $fakeProducts) {
    $body = @{
        title       = $p.title
        price       = [double]$p.price
        description = $p.description
        category    = $p.category
        image       = $p.image
        rating      = @{
            rate  = [double]$p.rating.rate
            count = [int]$p.rating.count
        }
    } | ConvertTo-Json -Depth 5

    try {
        Invoke-RestMethod -Uri "http://localhost:8080/products" `
            -Method Post `
            -ContentType "application/json" `
            -Body $body | Out-Null
        Write-Host "Inserted: $($p.title)"
    } catch {
        Write-Warning "Failed to insert ID $($p.id): $($_.Exception.Message)"
    }
}

Write-Host "`nDone! Total products in DB:"
(Invoke-RestMethod -Uri "http://localhost:8080/products" -Method Get).Count
