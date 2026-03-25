# Upload
curl -X POST http://localhost:8080/cookbook/upload \
-F "file=@/sökväg/till/din/fil.pdf" \
-F "filename=mitt-dokument.pdf"

# Download
curl -OJ http://localhost:8080/cookbook/download/myImage.jpg