# Upload
curl -X POST http://localhost:8080/cookbook/upload \
-F "file=@/sökväg/till/din/fil.pdf" \
-F "filename=mitt-dokument.pdf"

# Download
curl -OJ http://localhost:8080/cookbook/download/myImage.jpg

# lägg till recept
curl -X POST http://localhost:8080/api/recipes \
-H "Content-Type: application/json" \
-d '{"name":"Pannkakor","ingredient":"Mjöl, ägg, mjölk","imageName":"pannkakor.jpg"}'

curl http://localhost:8080/api/recipes/1