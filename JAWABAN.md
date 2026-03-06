# Jawaban Week 4 Lab

## Latihan 1

### Eksperimen 1: @Controller vs @RestController
- /test/view → Menampilkan halaman HTML `test.html` dengan tulisan "Ini dari @Controller (render HTML)" di `<h1>`.
- /test/text → Menampilkan teks biasa di browser: `Ini dari @Controller + @ResponseBody → text langsung`.
- Kesimpulan: `@Controller` tanpa `@ResponseBody` mengembalikan **nama view/template** yang akan dirender oleh Thymeleaf, sedangkan method dengan `@ResponseBody` mengembalikan **isi teks langsung ke body response** seperti `@RestController`.

### Eksperimen 2: Template Tidak Ada
- HTTP Status: `500 Internal Server Error`
- Error: Spring (Thymeleaf) memberi pesan error bahwa template `product/halaman-tidak-ada` tidak bisa ditemukan / di-resolve (TemplateInputException).

### Eksperimen 3: @RequestParam vs @PathVariable

| URL | Hasil di Halaman |
|---|---|
| `/greet` | `Selamat Pagi, Mahasiswa!` (pakai nilai default untuk `name` dan `waktu`) |
| `/greet?name=Budi` | `Selamat Pagi, Budi!` |
| `/greet?name=Budi&waktu=Siang` | `Selamat Siang, Budi!` |
| `/greet/Ani` | `Halo, Ani!` (nama diambil dari path) |
| `/greet/Ani/detail` | `Halo, Ani!` (nama dari path, bahasa default ID) |
| `/greet/Ani/detail?lang=EN` | `Hello, Ani!` (nama dari path, bahasa dari query param `lang`) |

**Pertanyaan:**

- URL yang pakai `@RequestParam` → Semua URL yang punya query string, yaitu:  
  `/greet`, `/greet?name=Budi`, `/greet?name=Budi&waktu=Siang`, dan `/greet/Ani/detail?lang=EN` (di sini `lang` diambil dengan `@RequestParam`).
- URL yang pakai `@PathVariable` → `/greet/Ani` dan `/greet/Ani/detail` (nama diambil dari `{name}` di path).
- URL yang pakai keduanya → `/greet/Ani/detail` dan `/greet/Ani/detail?lang=EN` (punya `name` di path dan `lang` di query string).

### Pertanyaan Refleksi

1. **Apa perbedaan antara `@Controller` dan `@RestController`? Dalam kasus apa kamu pakai masing-masing?**  
   - `@Controller` digunakan saat kita ingin mengembalikan **nama view** (misalnya file HTML Thymeleaf). Data dikirim ke view lewat objek `Model`, dan hasil akhirnya adalah halaman HTML.  
   - `@RestController` dipakai saat kita ingin mengembalikan **data langsung** (String/JSON) ke client tanpa lewat template HTML, biasanya untuk API.  
   - Ringkasnya: gunakan `@Controller` untuk web app berbasis halaman HTML, dan `@RestController` untuk REST API (JSON).

2. **Template `product/list.html` dipakai oleh 3 endpoint berbeda. Apa keuntungannya?**  
   - Kode HTML jadi **tidak duplikat** (DRY), lebih mudah dirawat, dan jika desain tabel mau diubah cukup di satu file.  
   - Controller bisa mengirim data yang berbeda (semua produk, hasil filter kategori, atau hasil search), tapi tampilan tabel tetap konsisten.

3. **Kenapa Controller inject `ProductService` (bukan langsung akses data di ArrayList)? Apa yang terjadi kalau Controller langsung manage data?**  
   - Dengan `ProductService`, logika bisnis dan data disimpan di **lapisan service (Model layer)**, sedangkan Controller fokus mengatur alur request–response.  
   - Kalau Controller langsung mengelola `ArrayList`, kode akan bercampur, susah dites, susah diubah (misalnya nanti pindah ke database), dan melanggar pemisahan tanggung jawab (separation of concerns).

4. **Apa perbedaan `model.addAttribute("products", products)` dengan return `products` langsung seperti di `@RestController`?**  
   - `model.addAttribute("products", products)` artinya data disiapkan untuk **dipakai di view** (template HTML), dan method tetap mengembalikan nama view (misalnya `"product/list"`).  
   - Return `products` langsung di `@RestController` berarti isi `products` akan dikonversi menjadi JSON dan dikirim sebagai body response, **tanpa** melewati template HTML.

5. **Jika kamu buka `http://localhost:8080/products/abc` (ID bukan angka), apa yang terjadi? Kenapa?**  
   - Aplikasi akan memberi **HTTP 400 Bad Request** (atau error serupa) karena Spring gagal mengubah `abc` menjadi tipe `Long` yang diminta oleh parameter `@PathVariable Long id`.  
   - Jadi error terjadi di tahap binding parameter, sebelum method Controller dijalankan.

6. **Apa keuntungan pakai `@RequestMapping("/products")` di level class dibanding menulis full path di setiap `@GetMapping`?**  
   - Path dasar `/products` cukup ditulis **satu kali** di level class, lalu di method hanya sisa bagian akhirnya (misalnya `""`, `"/{id}"`, `"/search"`).  
   - Kode lebih rapi, lebih mudah dibaca, dan jika prefix path mau diubah (misalnya jadi `/items`), cukup ubah di satu tempat.

7. **Dalam lab ini, kata "Model" muncul dalam beberapa konteks berbeda. Sebutkan minimal 2 arti dan jelaskan perbedaannya.**  
   - `Model` sebagai **objek Spring di parameter method Controller** (misalnya `Model model`) adalah nampan/baki untuk mengirim data dari Controller ke View: kita taruh data dengan `model.addAttribute(...)`.  
   - Package `model` dan class `Product` adalah **data class (POJO)** yang merepresentasikan data produk, seperti struktur tabel atau entitas. Ini bukan `Model` Spring, tetapi objek yang isinya nanti dikirim lewat `Model`.  
   - (Tambahan) `Model layer` / `Service` (`ProductService`) adalah lapisan yang mengelola data dan logika bisnis (dapur), bukan objek `Model` Spring.

## Latihan 2

### Eksperimen 1: Fragment Tidak Ada
- Jika nama fragment salah, misalnya `navbar-yang-salah`, halaman akan gagal merender dengan benar dan biasanya muncul **HTTP 500** dengan pesan Thymeleaf bahwa fragment tersebut tidak bisa ditemukan.  
- Artinya, Thymeleaf mencari fragment yang diminta, tapi tidak menemukannya di template `fragments/layout.html`.

### Eksperimen 2: Static Resource Path
- Jika `th:href="@{/css/style.css}"` diganti menjadi `href="/css/style.css"` dan file memang ada, CSS masih tetap ter-load (karena path absolut `/css/style.css` valid).  
- Jika path diganti ke file yang tidak ada, misalnya `th:href="@{/css/tidak-ada.css}"`, halaman HTML tetap tampil, tapi CSS tersebut tidak diterapkan dan di network akan terlihat error 404 untuk file CSS.  
- Kesimpulan: `th:href="@{}"` lebih baik karena **otomatis menyesuaikan context-path aplikasi**, sehingga URL tetap benar walaupun aplikasi tidak di-root `/`. Jika file CSS tidak ada, yang rusak hanya styling-nya, bukan seluruh halaman.

### Pertanyaan Refleksi

1. **Apa keuntungan menggunakan Thymeleaf Fragment untuk navbar dan footer?**  
   - Navbar dan footer cukup ditulis **satu kali** di file fragment, lalu dipakai ulang di banyak halaman dengan `th:replace`.  
   - Kalau ada perubahan menu atau tampilan, kita hanya perlu mengubah di satu tempat, sehingga tampilan lebih konsisten dan perawatan lebih mudah.

2. **Apa bedanya file di `static/` dan `templates/`? Kenapa CSS ada di `static/` bukan `templates/`?**  
   - File di `templates/` diproses oleh Thymeleaf (bisa memakai `th:*`, `${...}`, dan lain-lain) sebelum dikirim ke browser.  
   - File di `static/` dikirim **apa adanya** (static), cocok untuk CSS, JS, dan gambar. CSS diletakkan di `static/` karena **tidak perlu diproses** oleh Thymeleaf, cukup disajikan langsung sebagai file statis.

3. **Apa yang dimaksud dengan `th:replace` dan bagaimana bedanya dengan `th:insert`?**  
   - `th:replace` mengganti elemen tempat dia dipanggil dengan isi fragment seluruhnya (tag pembungkus fragment ikut menggantikan).  
   - `th:insert` memasukkan isi fragment **di dalam** elemen yang sudah ada, sehingga struktur HTML jadi sedikit berbeda (elemen pembungkus awal tetap ada).  
   - Untuk navbar dan footer, `th:replace` sering lebih rapi karena benar-benar mengganti placeholder dengan fragment.

4. **Kenapa kita pakai `@{}` untuk URL di Thymeleaf, bukan langsung tulis path?**  
   - `@{}` membuat Thymeleaf otomatis menyusun URL yang benar, termasuk context-path aplikasi dan parameter (path variable maupun query string).  
   - Ini mencegah error ketika aplikasi dipasang bukan di root `/` dan membuat penulisan URL lebih aman dan konsisten.

5. **ProductController inject ProductService melalui Constructor Injection. Apa jadinya kalau Controller tidak pakai DI dan langsung `new ProductService()`?**  
   - Kita akan kehilangan keuntungan dari Spring seperti manajemen lifecycle bean, single instance yang bisa dishare, dan kemudahan pengujian (mock).  
   - Kode akan menjadi lebih kaku (tight coupling), lebih sulit diganti implementasinya (misalnya nanti pindah dari ArrayList ke database), dan tidak mengikuti pola Dependency Injection yang dianjurkan Spring.

