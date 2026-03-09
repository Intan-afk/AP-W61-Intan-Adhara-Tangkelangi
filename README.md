1. Karena sudah ditimpa di class cat menjadi "Meoaw" makanya outputnya  berubah.
2. ouputnya:
    Vehicle is moving
    Car is moving

    Vehicle v1 = new Vehicle(); (karena kode ini untuk memanggil dirinya sendiri, diclass nya sendiri )
    Vehicle v2 = new Car(); (kalau ini kenapa dia cetak car is moving? karena dia override dari induknya, dan methodnya ada didalam induknya, dia hanya menggubah atau menimpa method tersebut)
3. outpunya:   
    Programmer writes code
    Employee attends meeting

    penjelasanya;
    Vehicle v1 = new Vehicle();
    v1.move() // memanggil method move() yang berada di dalam classnya Vehicle. 
    Vehicle v2 = new Car();
    v2.move();  //kalau ini memanggil method move() yang berada didalam class car namun sdah ada diclass Vehicle tetapi sudah di override maka dari itu outputnya berbeda dengan parentnya. contoh kode override;
    @Override
    void work() {
    System.out.println("Programmer writes code"); 
    }//kode ini berada di class induknya

    sedangkan inherited yaitu kode;
    void attendMeeting() {
    System.out.println("Employee attends meeting");
    }
    dimana kode tersebut diwariskan dari class induknya
    