# Courier Tracking System

Bu proje, Migros mağazaları etrafında kuryelerin konumlarını takip eden ve belirli kriterlere göre loglama yapan bir RESTful web uygulamasıdır. Ayrıca her kuryenin toplam mesafesini hesaplar ve Observer Design Pattern kullanır.

---

## Özellikler

1. Kuryelerden gelen geolocation verilerini alır.
2. Bir kurye herhangi bir mağaza alanına (100 metre yarıçap) girdiğinde loglama yapar.
3. Aynı kurye aynı mağazaya 1 dakikadan kısa sürede tekrar girerse loglama yapmaz.
4. Kuryelerin toplam hareket ettiği mesafeyi hesaplar.
5. Observer pattern kullanılarak mağaza girişlerini dinler.

---

## Gereksinimler

- Java 17+  
- Maven  
- Spring Boot 3.x  

---

## Proje Yapısı

- **entity**: Courier ve Store sınıfları.  
- **dto**: CourierDTO, dış dünya ile veri transferi için.  
- **service**: CourierService ve StoreService. İş mantığı burada.  
- **logger**: StoreLogger, Observer pattern ile mağaza girişlerini loglar.  
- **controller**: CourierController, REST API uç noktalarını sağlar.  
- **config**: CourierObserverRegistrar, uygulama başladığında Observer'ları kayıt eder.

---

## Başlatma

1. Maven bağımlılıklarını yükle:

```bash
mvn clean install
```

2. Uygulamayı çalıştır:

```bash
mvn spring-boot:run
```

3. Uygulama çalıştığında Observer’lar otomatik olarak kaydolur.

---

## API Uç Noktaları

### 1. Kurye Ekle

- **POST** `/controller/couriers`  
- **Request Body**:

```json
{
    "name": "Berk",
    "lat": 40.99233,
    "lng": 29.12442,
    "enteredAt": "2025-08-20T19:00:00"
}
```

- **Response**: Gönderilen CourierDTO

---

## Örnek Çalışma

1. Kurye mağaza alanına girdiğinde konsola log düşer:

```
Courier Ali entered Ataşehir MMM Migros at Tue Aug 20 19:00:00 TRT 2025
```

2. Aynı kurye aynı mağazaya 1 dakikadan kısa sürede tekrar girerse log basılmaz.

3. Kurye hareket ettikçe toplam mesafe güncellenir:

```
Courier total Distance: 45.67 meters
```

---

## Notlar

- Mağazaların konumları `stores.json` dosyasında tanımlıdır.  
- Observer pattern ile her mağaza için bir `StoreLogger` örneği eklenir ve `CourierService` üzerinden kuryelerin girişlerini dinler.  
- `Map<String, Date>` ile her kuryenin her mağazadaki son giriş zamanı tutulur.

