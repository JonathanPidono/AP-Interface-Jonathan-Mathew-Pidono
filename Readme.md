The Design Note:
Saya menggunakan interface untuk Payable karena Employee dan Invoice perlu menggunakan method getPaymentAmount(), tetapi mereka tidak memiliki logika "is-a" seperti mobil adalah sebuah kendaraan, relasi yang bisa validasi abstract class yang sama. Sebuah interface membaca class yang tidak mempunyai hubungan untuk memenuhi kontrak yang sama.

Output:

<img src="output.png">