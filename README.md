# Bilgehan Eğitim Kurumları | Eğitim Yönetimi

İstanbul Medipol Üniversitesi - Yazılım Geliştirme Ortam ve Araçları final projesi.
Ceren Sude Demir (H5250068) - Öğretim elemanı: Özkan Sarı.

Bu artım yalnızca kurs/seminer ekleme ve listeleme işlevlerini uygular. Maven, Java 17 ve Spring Boot kullanılır. Veriler eşzamanlı isteklere uygun, uygulama içi listede tutulur; uygulama kapatıldığında silinir. Veritabanı veya başka bir uygulama teknolojisi yoktur.

## Çalıştırma

JDK 17 (veya JDK 21) ve Maven 3.9.x kurulu olmalı.

```sh
java -version
mvn -version
mvn clean verify
mvn spring-boot:run
```

Postman/JMeter istekleri çalışırken sunucuyu açık tutun.

### Eğitim ekleme

POST http://localhost:8080/api/egitimler

Header: Content-Type: application/json

```json
{
  "egitimAdi": "Java Kursu",
  "egitimTipi": "Kurs",
  "egitmenAdi": "Ayse Yilmaz"
}
```

HTTP 201 (Created): id ve üç alanı döndürür.
Tip tam olarak `Kurs` veya `Seminer` olmalıdır. Farklı tip, eksik ad ve eksik eğitmen HTTP 400 ve JSON hata mesajı döndürür.

### Eğitimleri listeleme

GET http://localhost:8080/api/egitimler

HTTP 200 (OK): tüm bilgileri içeren JSON dizisi. İlk durumda boş dizi (`[]`).

## Postman

1. Postman'da Import > `tests/postman/Bilgehan.postman_collection.json` dosyasını açın.
2. Koleksiyon değişkeni baseUrl = http://localhost:8080 olarak ayarlıdır.
3. Koleksiyonun Run menüsünde tüm istekleri sırayla çalıştırın.
4. Kurs, seminer, yanlış tip, boş eğitmen ve GET isteklerinin status ve Tests sonuçlarını kontrol edin.
5. GUI ekran görüntülerini alın. Komut satırı alternatifi: `newman run tests/postman/Bilgehan.postman_collection.json`.

## JMeter

1. Apache JMeter 5.6.3 açın ve File > Open ile `tests/jmeter/Bilgehan.jmx` planını yükleyin.
2. Thread Group varsayılanı 10 thread, 5 saniye ramp-up, 5 döngüdür. Her döngü bir POST + bir GET içerir.
3. Summary Report dinleyicisini inceleyin; tekil cevapları görmek için varsayılan olarak kapalı olan View Results Tree dinleyicisini etkinleştirin. 50 thread ile ikinci kez çalıştırarak karşılaştırın.
4. HTTP durum kodları POST 201, GET 200 olmalıdır; Response Assertions bunları doğrular.
5. Gerçek ekran görüntülerini rapora koyun. Komut satırı alternatifi:

```sh
jmeter -n -t tests/jmeter/Bilgehan.jmx -Jusers=10 -l tests/jmeter/10-user.jtl
jmeter -n -t tests/jmeter/Bilgehan.jmx -Jusers=50 -l tests/jmeter/50-user.jtl
```

JMeter GUI'de varsayılan 10 thread değerini 50 ile değiştirin; komut satırında -Jusers ile ayarlayın. Önceki .jtl dosyalarının üzerine yazmadan yeni isim kullanın. Performans sonuçları bilgisayar ve sunucu yüküne göre değişir.

## Gerçek yerel sonuçlar

Maven: 7/7 test başarılı. Newman (Postman koleksiyonu): 5 istek ve 12/12 assertion başarılı. JMeter: 10 kullanıcı 100 istek, 50 kullanıcı 500 istek; her iki koşuda 0 hata. Ham CSV, JSON ve metin çıktıları ile gerçek JMeter HTML istatistik ekranı görselleri `tests/sonuclar/` içindedir. Postman masaüstü ekran görüntüsü henüz alınmadı; Newman konsol görüntüsü eklenmiştir.

## GitHub teslimi

GitHub'da New repository > Bilgehan-Egitim-Kurumlari > Private seçin. README'yi uzak depoda önceden başlatmayın. Proje klasörünün içinde:

```sh
git init
git branch -M main
git add .
git commit -m "Bilgehan egitim REST servisi ve testleri"
git remote add origin https://github.com/KULLANICI_ADI/Bilgehan-Egitim-Kurumlari.git
git push -u origin main
```

KULLANICI_ADI kısmını gerçek kullanıcı adınızla değiştirin. GitHub Actions sekmesinde **Java Maven CI** iş akışını açın; başarılı tamamlanmayı kontrol edin. Raporun kök dizinde bulunduğunu doğrulayın, depo adresini ekleyin ve gerekiyorsa raporu yeniden commit/push edin. Öğretmeninize private depo erişimi verilmesi gerekiyorsa doğru GitHub hesabını doğrulayarak Settings > Collaborators üzerinden davet edin.

Classroom'a yalnızca gerçek GitHub repository adresi gönderilecektir; ZIP veya PDF yüklenmeyecektir.
