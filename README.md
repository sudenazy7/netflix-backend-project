# 🎬 Netflix Application — Database Design & Backend Implementation

<p align="left">
  <img src="https://img.shields.io/badge/Language-Java-orange?style=flat-square&logo=java" alt="Java">
  <img src="https://img.shields.io/badge/Framework-Spring_Boot-brightgreen?style=flat-square&logo=spring" alt="Spring Boot">
  <img src="https://img.shields.io/badge/Database-PostgreSQL-blue?style=flat-square&logo=postgresql" alt="PostgreSQL">
  <img src="https://img.shields.io/badge/Scope-Academic_Project-blue?style=flat-square" alt="Academic">
</p>

Bu proje, bir Netflix klonunun arka plan mimarisini simüle etmek amacıyla geliştirilmiş, ilişkisel veri tabanı tasarımı ve backend entegrasyonunu kapsayan kurumsal seviyede bir çalışmadır. Sistem, verilerin PostgreSQL üzerinde modellenmesi, ilişkilerin kurulması ve bu verilere Spring Boot REST API'leri üzerinden erişilerek analitik raporlamalar sunulması prensibine dayanır.

---

## 👥 Geliştiriciler (Grup Üyeleri)

| İsim | Öğrenci Numarası | Program / Öğretim |
| :--- | :--- | :--- |
| **Ayşe ARSLAN** | `230315020` | 1st Ed. |
| **Sude Naz AY** | `230315074` | 1st Ed. |

---

## 🏗️ Katmanlı Mimari (Package Structure)

Projenin backend bileşenleri Spring Boot standartlarına uygun olarak **katmanlı mimari (layered architecture)** prensibiyle `com.netflix.netflix` ana paketi altında geliştirilmiştir:

- **📁 controller:** HTTP isteklerini karşılayan ve API uç noktalarını (endpoints) dış dünyaya açan REST Controller sınıfları.
- **📁 entity:** Veri tabanındaki tabloları birebir Java nesnelerine eşleyen JPA/Hibernate Entity sınıfları[cite: 1].
- **📁 repository:** Veri tabanı erişim ve sorgulama operasyonlarını yürüten, Spring Data JPA tabanlı Repository arayüzleri (Ayrıca burada analitik yerel SQL sorguları barındırılır)[cite: 1].

---

## 📊 Veri Tabanı Tasarımı (E-R Diagram)

Sistem veri bütünlüğünü, birincil anahtarları (PK) ve yabancı anahtar (FK) kısıtlamalarını koruyacak şekilde tasarlanmış **6 çekirdek tablodan** oluşmaktadır[cite: 1]:

1. **Categories:** İçerik türlerini (Drama, Komedi, Bilim Kurgu vb.) saklar[cite: 1].
2. **Users:** Kayıtlı üyelerin profil ve kimlik bilgilerini barındırır[cite: 1].
3. **Contents:** Platformdaki film ve dizilerin metadatalarını saklar (Categories tablosuna bağlıdır)[cite: 1].
4. **Subscriptions:** Kullanıcıların üyelik planlarını (Basic, Premium vb.) ve geçerlilik sürelerini yönetir[cite: 1].
5. **Ratings:** Kullanıcıların içeriklere verdiği 1-5 arasındaki puanları kısıtlamalarla (CHECK constraint) saklar[cite: 1].
6. **Watch History:** Kullanıcılar ve içerikler arasında çoktan çoğa (Many-to-Many) ilişki kuran izleme geçmişi tablosudur[cite: 1].

---

## 🔍 Öne Çıkan Analitik SQL Sorguları & API Uç Noktaları

Repository katmanında yazılan ve Controller üzerinden `/users`, `/contents` ve `/categories` base path'leri ile erişilebilen analitik sorgulardan bazıları şunlardır[cite: 1]:

### 1. Kullanıcı Abonelik Detayları (`/users/subscriptions`)
Kullanıcıların hangi plan türüne sahip olduğunu ve aboneliklerinin ne zaman biteceğini listeler, tarihe göre sıralar[cite: 1].
```sql
SELECT u.name, u.email, s.plan_type, s.end_date
FROM users u
JOIN subscriptions s ON u.user_id = s.user_id
ORDER BY s.end_date;
