# Sistem Perpustakaan – Microservices CI/CD & Monitoring

Proyek ini merupakan implementasi sistem manajemen perpustakaan berbasis arsitektur microservices yang dilengkapi dengan pipeline CI/CD menggunakan Jenkins serta monitoring dan sentralisasi log menggunakan ELK Stack (Elasticsearch, Logstash, dan Kibana). Seluruh layanan dijalankan menggunakan Docker Compose untuk mempermudah proses setup dan deployment.

## Infrastruktur Sistem

Infrastruktur pendukung terdiri dari Jenkins sebagai alat otomatisasi CI/CD dan ELK Stack sebagai solusi monitoring serta logging terpusat.

## Monitoring dengan ELK Stack

ELK Stack digunakan untuk mengumpulkan, memproses, dan menampilkan log dari seluruh microservices dalam satu dashboard terpusat.

Untuk menjalankan ELK Stack, gunakan perintah berikut:

    docker-compose -f docker-compose-elk.yml up -d

Setelah ELK Stack berjalan, layanan dapat diakses melalui:
- Kibana: http://localhost:5601
- Elasticsearch: http://localhost:9200
- Logstash: Port 5000 (TCP/UDP)

## CI/CD dengan Jenkins

Jenkins digunakan untuk mengotomatisasi proses build, testing, serta pembuatan Docker image dari setiap microservice.

Untuk menjalankan Jenkins, gunakan perintah berikut:

    docker-compose -f docker-compose-jenkins.yml up -d

Jenkins dapat diakses melalui browser pada alamat:
http://localhost:8080

## Konfigurasi Awal Jenkins

Setelah Jenkins berjalan, lakukan konfigurasi awal agar pipeline dapat digunakan.

Ambil password admin awal dengan perintah:

    docker exec jenkins cat /var/jenkins_home/secrets/initialAdminPassword

Gunakan password tersebut untuk login pertama kali, kemudian pilih Install suggested plugins dan tunggu hingga proses instalasi selesai.

Selanjutnya lakukan konfigurasi tools dengan masuk ke menu Dashboard → Manage Jenkins → Tools.

Pada bagian JDK Installations, tambahkan konfigurasi:
- Name: JDK 17
- Install automatically: Nonaktif
- JAVA_HOME: /opt/java/openjdk

Pada bagian Maven Installations, tambahkan konfigurasi:
- Name: Maven 3.9
- Install automatically: Aktif
- Versi: 3.9.6 atau versi terbaru

Simpan seluruh konfigurasi dengan menekan tombol Save.

## Pembuatan Pipeline Jenkins

Untuk membuat pipeline CI/CD:
1. Masuk ke Dashboard → New Item
2. Masukkan nama job (contoh: Library-CI-CD)
3. Pilih tipe Pipeline
4. Atur konfigurasi pipeline sebagai berikut:
   - Definition: Pipeline script from SCM
   - SCM: Git
   - Repository URL: URL repository GitHub
   - Branch Specifier: */main
   - Script Path: Jenkinsfile
5. Simpan konfigurasi dan jalankan pipeline dengan memilih Build Now

## Daftar Microservices

Sistem ini terdiri dari beberapa microservice dengan fungsi dan port sebagai berikut:
- Eureka Server sebagai service discovery (Port 8761)
- API Gateway sebagai gerbang utama akses API (Port 9000)
- Anggota Service untuk manajemen data anggota (Port 8081)
- Buku Service untuk manajemen data buku (Port 8082)
- Peminjaman Service untuk proses peminjaman buku (Port 8083)
- Pengembalian Service untuk proses pengembalian buku (Port 8084)
- Email Service untuk pengiriman notifikasi email (Port 8085)
