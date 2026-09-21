# Basit toplu e-posta servisi

Her alıcıya ayrı `To` mesajı ve PDF CV eki gönderir.

## Çalıştırma

`.env` dosyasına Gmail adresini ve Google uygulama şifreni yaz:

```bash
SMTP_USERNAME=mailadresin@gmail.com
SMTP_PASSWORD=gmail_uygulama_sifren
```

Ardından `./run.sh` komutunu çalıştır. Gmail normal hesap şifresi yerine iki aşamalı doğrulama ile oluşturulan uygulama şifresini kullan. `.env` Git'e yüklenmez; `.env.example` yalnızca şablon olarak yüklenir.

## Kampanya oluşturma

```bash
curl -X POST http://localhost:8086/api/emails \
  -F 'email={"subject":"Backend Developer Başvurusu","body":"Merhaba, özgeçmişimi değerlendirmeniz için iletiyorum. İyi çalışmalar.","recipients":["ik@firma1.com","jobs@firma2.com"],"delaySeconds":30};type=application/json' \
  -F 'cv=@/tam/yol/cv.pdf;type=application/pdf'
```

İstek bütün mailler gönderilince `{"total":2,"sent":2,"failed":0,"failedRecipients":[]}` benzeri bir sonuç döndürür.
