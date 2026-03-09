1. Karena sudah ditimpa di class cat menjadi "Meoaw" makanya outputnya  berubah.
2. ouputnya:
    Vehicle is moving
    Car is moving

    Vehicle v1 = new Vehicle(); (karena kode ini untuk memanggil dirinya sendiri, diclass nya sendiri )
    Vehicle v2 = new Car(); (kalau ini kenapa dia cetak car is moving? karena dia override dari induknya, dan methodnya ada didalam induknya, dia hanya menggubah atau menimpa method tersebut)


    