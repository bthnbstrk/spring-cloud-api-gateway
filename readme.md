# 🌐 Spring Cloud API Gateway – Microservices Demo

Bu proje, **Spring Cloud Gateway (WebFlux)** kullanılarak geliştirilmiş,
çok modüllü bir **mikroservis mimarisi demo uygulamasıdır**.

Projenin amacı:
- API Gateway yönlendirme (routing)
- Request / Response header yönetimi
- Custom Gateway Filter kullanımı
- Properties ve Java Config farklarının gösterilmesi
- Basit authentication senaryosunun uygulanması

---

## 🧱 Mimari Yapı

client (8089) <br>
│
▼
API Gateway - main (8080) <br>
│
├── module1 (8081) <br>
└── module2 (8082) <br>


---

## 📦 Modüller

### 🔹 module1
**Port:** `8081`  
Gateway konfigürasyonu **application.properties** üzerinden yapılmıştır.

#### Endpoints
| Endpoint | Açıklama |
|--------|----------|
| `/module1/header1` | `Header 1 {header}` değerini döner |
| `/module1/message1` | `message1` döner |

---

### 🔹 module2
**Port:** `8082`  
Gateway konfigürasyonu **Java Configuration (`GatewayConfiguration`)** üzerinden yapılmıştır.

#### Endpoints
| Endpoint | Açıklama |
|--------|----------|
| `/module2/header2` | `Header 2 {header}` değerini döner |
| `/module2/message2` | `message2` döner |

#### Ek Özellikler
- Gelen request adresi loglanır
- Gateway tarafından eklenen request header okunur
- Gateway tarafından eklenen response header kontrol edilir
- CustomFilter implementasyonu uygulanmıştır

---

### 🔹 main – API Gateway
**Port:** `8080`

Spring Cloud Gateway kullanılarak:
- Route yönetimi
- Request / Response header ekleme
- Custom authentication filter
- Module bazlı yönlendirme

işlemleri gerçekleştirilmiştir.

---

## 🔐 CustomFilter – Authentication Senaryosu

Basit bir authentication kontrolü uygulanmıştır.

### Kontrol Kuralları
- İstek path’i **`/module2`** içeriyor mu?
- Request header içinde:
    - `MyHeader` var mı?
    - Değeri **`token`** mı?

### Sonuç
| Durum | HTTP Status |
|-----|------------|
| Header yok / yanlış | `401 UNAUTHORIZED` |
| `MyHeader=token` | İstek devam eder |

---

## 🧪 Client Uygulaması
**Port:** `8089`

API Gateway üzerinden servisleri test etmek için geliştirilmiştir.

### Clients

#### 🔸 HeaderClient
- Gateway tarafından eklenen:
    - Request Header
    - Response Header
      değerlerini tetikler ve doğrular.

---

#### 🔸 MessageClient
- API Gateway üzerinden:
    - module1 → `/message1`
    - module2 → `/message2`
      endpointlerini çağırır.

---

#### 🔸 CustomClient
Authentication senaryolarını test eder:
- ❌ Disallowed istekler
- ✅ Allowed (`MyHeader=token`) istekler

---

## ⚙️ Kullanılan Teknolojiler

- Java 17
- Spring Boot
- Spring Cloud Gateway (WebFlux)
- Reactive Programming
- Maven

---

## 🚀 Çalıştırma Sırası

Aşağıdaki sırayla uygulamaları başlatınız:

```text
module1 → 8081
module2 → 8082
main (API Gateway) → 8080
client → 8089

