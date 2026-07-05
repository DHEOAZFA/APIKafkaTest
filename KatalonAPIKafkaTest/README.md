# KatalonAPIKafkaTest

Katalon Project untuk uji kemampuan teknis:
1. Pengujian REST API — Katalon sebagai **producer** (POST) dan **consumer** (GET)
2. Pengujian Kafka — Katalon sebagai **consumer**

## Cara Menjalankan

### 1. Jalankan Kafka (Docker)
```bash
docker-compose up -d
docker exec -it kafka kafka-topics --create --topic test-topic \
  --bootstrap-server localhost:9092 --partitions 1 --replication-factor 1
```

Kirim pesan dummy ke topic (biar ada yang dikonsumsi test):
```bash
docker exec -it kafka kafka-console-producer --topic test-topic --bootstrap-server localhost:9092
```
Ketik: `{"id":1,"message":"hello kafka"}` lalu Enter, lalu Ctrl+D

### 2. Buka Project di Katalon Studio
1. Buka Katalon Studio → **File > Open Project** → arahkan ke folder ini
2. Kalau Katalon minta "repair"/reindex project karena format manual, ikuti saja prompt-nya
3. **PENTING**: download `kafka-clients-3.6.1.jar` dan `slf4j-api-2.0.9.jar` dari Maven Central, taruh di folder `Drivers/`, lalu restart Katalon Studio (supaya keyword Kafka bisa jalan)

### 3. Jalankan Test
- Buka **Test Suites > TS_Full_Regression**, klik kanan → **Run**
- Atau jalankan tiap Test Case satu-satu dari folder **Test Cases**

### 4. Push ke GitLab
```bash
git init
git add .
git commit -m "Initial commit: Katalon REST API & Kafka test"
git branch -M main
git remote add origin https://gitlab.com/<username>/<repo-name>.git
git push -u origin main
```
Pastikan repo GitLab diset **Public**, sesuai instruksi soal.

## Struktur Project
```
KatalonAPIKafkaTest/
├── Test Cases/
│   ├── API/
│   │   ├── TC_REST_Producer_CreatePost.tc
│   │   └── TC_REST_Consumer_GetPost.tc
│   └── Kafka/
│       └── TC_Kafka_ConsumeMessage.tc
├── Scripts/               (script Groovy aktual tiap test case)
├── Object Repository/API/ (Create_Post.rs, Get_Post.rs)
├── Keywords/kafka/        (KafkaConsumerHelper.groovy)
├── Test Suites/           (TS_Full_Regression.ts)
├── Drivers/               (taruh kafka-clients jar di sini)
├── docker-compose.yml
└── KatalonAPIKafkaTest.prj
```

## Catatan
- API dummy publik: JSONPlaceholder (`https://jsonplaceholder.typicode.com`)
- Kafka broker via Docker Compose (Zookeeper + Kafka + Kafka UI di port 8080)
- Kalau ada error saat membuka project di Katalon Studio (karena file ini disusun manual, bukan hasil generate asli dari aplikasi), cek pesan errornya — biasanya cuma perlu penyesuaian kecil di Katalon Studio sendiri (recreate test case dari script yang sudah ada, dsb)
