# Spring MVC Lab (Week 4)

Project latihan Week 4 untuk mata kuliah **WEB-202 - Spring Boot Full-Stack Web Development**.

## Teknologi

- Spring Boot 4.0.2
- Java 23 (diatur lewat Gradle toolchain)
- Spring Web
- Thymeleaf
- Tailwind CSS (CDN)

## Menjalankan Project

1. Pastikan JDK 23 sudah ter-install dan dikenali oleh Gradle.
2. Dari root project, jalankan:

```bash
./gradlew bootRun
```

Lalu buka `http://localhost:8080` di browser.

## Struktur Penting

- `SpringMvcLabApplication` – kelas utama Spring Boot
- `controller/` – berisi `HomeController`, `ProductController`, `AboutController`, `StatisticsController`, dll.
- `service/ProductService` – data dummy produk + logika pencarian/filter/statistik.
- `model/Product` – data class produk.
- `templates/` – view Thymeleaf:
  - `home.html`, `about.html`, `statistics.html`
  - `product/list.html`, `product/detail.html`, `product/categories.html`
  - `fragments/layout.html` (navbar + footer)
- `static/css/style.css` – sedikit custom CSS pelengkap Tailwind.

## Tugas Laporan

- Gunakan folder `screenshots/` untuk menyimpan semua screenshot yang diminta.
- Jawaban eksperimen dan refleksi ada di `JAWABAN.md`.

