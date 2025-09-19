public class UnaryOperatorsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Unary Operators
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk memahami
         * unary operators, terutama perbedaan antara pre dan post increment/decrement.
         */

        // ===== OPERATOR INCREMENT DAN DECREMENT =====
        System.out.println("=== OPERATOR INCREMENT DAN DECREMENT ===");

        // Latihan 1: Increment dan decrement dasar
        // - Buat variabel 'counter' dengan nilai 5
        int counter = 5;

        // - Gunakan pre-increment (++counter) dan print hasilnya
        System.out.println("Pre-increment (++counter): " + (++counter));

        // - Gunakan post-increment (counter++) dan print hasilnya
        System.out.println("Post-increment (counter++): " + (counter++));

        // - Reset counter ke 5, lalu gunakan pre-decrement (--counter) dan print hasilnya
        counter = 5;
        System.out.println("Pre-decrement (--counter): " + (--counter));
        // - Gunakan post-decrement (counter--) dan print hasilnya
        System.out.println("Post-decrement (counter--): " + (counter--));

        // ===== PERILAKU PRE vs POST INCREMENT =====
        System.out.println("\\n=== PERILAKU PRE vs POST INCREMENT ===");

        // Latihan 2: Pahami perbedaan antara pre dan post increment
        // - Buat dua variabel: a = 10, b = 10
        int a = 10;
        int b = 10;

        // - Buat variabel 'result1' dan assign nilai dari ++a (pre-increment)
        int result1 = ++a; // pre-increment, a menjadi 11 dan disimpan ke result1

        // - Print kedua 'a' dan 'result1' - amati nilainya
        System.out.println("a: " + a + ", result1: " + result1);

        // - Buat variabel 'result2' dan assign nilai dari b++ (post-increment)
        int result2 = b++; // post-increment, result2 = 10, dan b naik jadi 11

        // - Print kedua 'b' dan 'result2' - amati nilainya
        System.out.println("b: " + b + ", result2: " + result2);

        // - Jelaskan dalam komentar apa yang Anda amati tentang perbedaannya
        // Pre-increment (++a) menaikkan nilai terlebih dahulu baru digunakan.
        // Post-increment (b++) menggunakan nilai lama dulu baru ditingkatkan.

        // ===== PERILAKU PRE vs POST DECREMENT =====
        System.out.println("\\n=== PERILAKU PRE vs POST DECREMENT ===");

        // Latihan 3: Pahami perbedaan antara pre dan post decrement
        // - Buat dua variabel: x = 8, y = 8
        int x = 8;
        int y = 8;

        // - Print nilai dari --x (pre-decrement) dan kemudian print x lagi
        System.out.println("Pre-decrement (--x): " + (--x));
        System.out.println("Nilai x sekarang: " + x);

        // - Print nilai dari y-- (post-decrement) dan kemudian print y lagi
        System.out.println("Post-decrement (y--): " + (y--));
        System.out.println("Nilai y sekarang: " + y);

        // - Tulis komentar yang menjelaskan kapan decrement terjadi pada setiap kasus
        // Pre-decrement langsung menurunkan nilai sebelum dipakai.
        // Post-decrement menggunakan nilai lama dulu, baru diturunkan.

        // ===== UNARY PLUS DAN MINUS =====
        System.out.println("\\n=== UNARY PLUS DAN MINUS ===");

        // Latihan 4: Berlatih operator unary plus dan minus
        // - Buat variabel integer positif 'positive' dengan nilai 42
        int positive = 42;

        // - Buat variabel integer negatif 'negative' menggunakan operator unary minus pada positive
        int negative = -positive;

        // - Buat variabel 'backToPositive' menggunakan unary minus pada negative (membuatnya positif lagi)
        int backToPositive = -negative;
        int unchanged = +positive;

        // - Print ketiga variabel tersebut
        System.out.println("positive: " + positive);
        System.out.println("negative: " + negative);
        System.out.println("backToPositive: " + backToPositive);

        // - Demonstrasikan bahwa unary plus tidak mengubah nilai (buat variabel dengan +positive)
        System.out.println("unchanged (+positive): " + unchanged);


        // ===== OPERATOR BOOLEAN NOT =====
        System.out.println("\\n=== OPERATOR BOOLEAN NOT ===");

        // Latihan 5: Berlatih operator boolean NOT
        // - Buat variabel boolean 'isReady' dengan nilai true

        // - Buat boolean lain 'isNotReady' menggunakan operator NOT (!) pada isReady

        // - Print kedua variabel

        // - Buat ekspresi boolean yang mengecek apakah suatu angka TIDAK sama dengan nol
        // Gunakan angka apapun dan print hasilnya

        // - Rangkai beberapa operator NOT: buat variabel dengan !!isReady dan amati hasilnya

        // ===== APLIKASI PRAKTIS =====
        System.out.println("\\n=== APLIKASI PRAKTIS ===");

        // Latihan 6: Gunakan unary operators dalam skenario praktis
        // - Buat variabel 'attempts' dimulai dari 0

        // - Simulasikan tiga percobaan login yang gagal dengan increment 'attempts' setiap kali
        // Print "Attempt: " + attempts setelah setiap increment

        // - Buat variabel 'lives' dimulai dari 3

        // - Simulasikan kehilangan nyawa dalam game dengan decrement 'lives'
        // Print "Lives remaining: " + lives setelah setiap decrement

        // Latihan 7: Loop counters dengan increment/decrement
        // - Gunakan while loop yang berjalan 5 kali menggunakan post-increment
        // Buat variabel 'i' dimulai dari 1, kondisi: i <= 5, increment: i++
        // Print loop counter setiap iterasi

        // - Gunakan while loop yang menghitung mundur dari 3 ke 1 menggunakan post-decrement
        // Buat variabel 'countdown' dimulai dari 3, kondisi: countdown > 0, decrement: countdown--
        // Print "Countdown: " + countdown setiap iterasi

        // ===== SKENARIO MENANTANG =====
        System.out.println("\\n=== SKENARIO MENANTANG ===");

        // Latihan 8: Skenario increment/decrement kompleks
        // - Buat variabel 'value' dengan nilai awal 5

        // - Hitung dan simpan hasil dari: value++ + ++value
        // Print kedua hasil dan nilai akhir dari 'value'

        // - Reset value ke 5, lalu hitung: --value + value--
        // Print kedua hasil dan nilai akhir dari 'value'

        // - Prediksi hasilnya sebelum menjalankan dan tambahkan komentar dengan prediksi Anda

        // Latihan 9: Increment/Decrement dengan pemanggilan method
        // - Buat variabel 'score' dengan nilai 10

        // - Print hasil dari Math.max(++score, 12)
        // Kemudian print nilai score saat ini

        // - Reset score ke 10, lalu print hasil dari Math.max(score++, 12)
        // Kemudian print nilai score saat ini

        // - Komentari perbedaan perilaku yang Anda amati
    }
}


        // Latihan 1

        // ===== PERILAKU PRE vs POST INCREMENT =====
        System.out.println("\n=== PERILAKU PRE vs POST INCREMENT ===");

        int a = 10, b = 10;
        int result1 = ++a; // a = 11, result1 = 11
        System.out.println("a: " + a + ", result1: " + result1);

        int result2 = b++; // result2 = 10, b = 11
        System.out.println("b: " + b + ", result2: " + result2);

        // Perbedaan:
        // Pre-increment (++a) menaikkan nilai terlebih dahulu baru digunakan.
        // Post-increment (b++) menggunakan nilai lama dulu baru ditingkatkan.

        // ===== PERILAKU PRE vs POST DECREMENT =====
        System.out.println("\n=== PERILAKU PRE vs POST DECREMENT ===");

        int x = 8, y = 8;
        System.out.println("Pre-decrement (--x): " + (--x)); // x=7
        System.out.println("Nilai x sekarang: " + x);

        System.out.println("Post-decrement (y--): " + (y--)); // cetak 8 dulu
        System.out.println("Nilai y sekarang: " + y); // y=7

        // Pre-decrement langsung menurunkan nilai sebelum dipakai.
        // Post-decrement menggunakan nilai lama dulu, baru diturunkan.

        // ===== UNARY PLUS DAN MINUS =====
        System.out.println("\n=== UNARY PLUS DAN MINUS ===");

        int positive = 42;
        int negative = -positive;
        int backToPositive = -negative;
        int unchanged = +positive;

        System.out.println("positive: " + positive);
        System.out.println("negative: " + negative);
        System.out.println("backToPositive: " + backToPositive);
        System.out.println("unchanged (+positive): " + unchanged);

        // ===== OPERATOR BOOLEAN NOT =====
        System.out.println("\n=== OPERATOR BOOLEAN NOT ===");

        boolean isReady = true;
        boolean isNotReady = !isReady;
        System.out.println("isReady: " + isReady);
        System.out.println("isNotReady: " + isNotReady);

        int number = 7;
        System.out.println("Apakah number != 0? " + (number != 0));

        boolean doubleNot = !!isReady;
        System.out.println("!!isReady: " + doubleNot);

        // ===== APLIKASI PRAKTIS =====
        System.out.println("\n=== APLIKASI PRAKTIS ===");

        int attempts = 0;
        attempts++;
        System.out.println("Attempt: " + attempts);
        attempts++;
        System.out.println("Attempt: " + attempts);
        attempts++;
        System.out.println("Attempt: " + attempts);

        int lives = 3;
        lives--;
        System.out.println("Lives remaining: " + lives);
        lives--;
        System.out.println("Lives remaining: " + lives);
        lives--;
        System.out.println("Lives remaining: " + lives);

        // Latihan 7
        int i = 1;
        while (i <= 5) {
            System.out.println("Loop i: " + i);
            i++;
        }

        int countdown = 3;
        while (countdown > 0) {
            System.out.println("Countdown: " + countdown);
            countdown--;
        }

        // ===== SKENARIO MENANTANG =====
        System.out.println("\n=== SKENARIO MENANTANG ===");

        int value = 5;
        int hasil1 = value++ + ++value;
        System.out.println("Hasil (value++ + ++value): " + hasil1);
        System.out.println("Nilai akhir value: " + value);

        value = 5;
        int hasil2 = --value + value--;
        System.out.println("Hasil (--value + value--): " + hasil2);
        System.out.println("Nilai akhir value: " + value);

        // Prediksi:
        // value++ + ++value -> (5 + 7) = 12, value akhir = 7
        // --value + value-- -> (4 + 4) = 8, value akhir = 3

        // Latihan 9
        int score = 10;
        System.out.println("Math.max(++score, 12): " + Math.max(++score, 12));
        System.out.println("Score sekarang: " + score);

        score = 10;
        System.out.println("Math.max(score++, 12): " + Math.max(score++, 12));
        System.out.println("Score sekarang: " + score);

        // Perbedaan:
        // ++score menaikkan nilai sebelum dibandingkan.
        // score++ membandingkan nilai lama dulu, baru dinaikkan setelah dipakai.
    }
}

