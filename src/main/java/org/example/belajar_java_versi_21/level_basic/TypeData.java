package org.example.belajar_java_versi_21.level_basic;

public class TypeData {
  public static void main(String[] args) {

//    -------------------------------------------------------------------------------------

    /**
     *  Type data primitf tidak bisa diubah lagi,
     *  number, char, boolean adalah tipe data primitif tipe data primitif selalu memiliki nilai
     *  default
     */

    int number = 10;
    byte typeByte = 10;
    char grade = 'A';

    /**
     *  tipe data bukan primitif tidak memiliki nilai default value dan bisa berisi null, tipe data
     * bukan primitf bisa memiliki method / function
     */

    Integer angkaNonPrimitif; //null

    //    --------------------------------------------------------------------------------------

    // Type data string adalah tipe data yang berisikan data kumpulan karakter atau teks

    String firstName = "adam";
    String lastName = "utama";
    System.out.println(firstName + " " + lastName);
    //    --------------------------------------------------------------------------------------

    //tipe data number default'a 0

    byte typeDataByte = -128; // max 127
    short typeDataShort = -31768; // max 32767
    int typeDataInt = -2147483648; // max 2147483647
    long typeDataLong = -9223372036854775808L; // max 9223372036854775807L

    System.out.println("=============================");
    System.out.println("Integer atau bilangan bulat");
    System.out.println("=============================");
    System.out.println("type data byte : " + typeDataByte);
    System.out.println("type data short : " + typeDataShort);
    System.out.println("type data int : " + typeDataInt);
    System.out.println("type data long : " + typeDataLong);
    System.out.println();

    // floating point number atau decimal
    float typeDataFloat = 3.14f;
    double typeDataDouble = 12.500;

    System.out.println("=============================");
    System.out.println("floating point number atau pecahan desimal");
    System.out.println("=============================");
    System.out.println("type data float : " + typeDataFloat);
    System.out.println("type data double : " + typeDataDouble);
    System.out.println();


    int hexInt = 0x132B; // untuk hexadesimal
    int binInt = 0b01010101; // untuk binary

    System.out.println("=============================");
    System.out.println("Literals Number");
    System.out.println("=============================");
    System.out.println("untuk hexa desimal : " + hexInt);
    System.out.println("untuk binery desimal : " + binInt);

    System.out.println();

    System.out.println("Underscore sebagai pemisah");
    // di java 7 atau 8 bisa menambahkan underscore sebagai pemisah
    int amount = 1_000_000;
    System.out.println(amount);

    /**
     * Konversi tipe data number
     * Widening Casting (Otomatis) : byte->short->int->long->float->double karena maksimum short lebih besar dari byte dst maka bisa di konversi otomatis
     * Narrowing Casting (Manual) : double->float->long->int->short->byte
     * Contoh konversi otomatis atau Widening Casting
     */

    byte iniByte = 10;
    short iniShort = iniByte; // konversi dari byte ke short
    int iniInt = iniShort;
    long iniLong = iniInt;
    float iniFloat = iniLong;
    double iniDouble = iniFloat;
    double byteToDouble = iniByte;

    //    contoh konversi manual atau Narrowing Casting
    float iniFloat2 = (float) iniDouble; //konversi manual dari double ke float dengan menambahkan kata kunci di dalam tanda kurung
    long iniLong2 = (long) iniFloat2;
    int iniInt2 = (int) iniLong2;
    short iniShort2 = (short) iniInt2;
    byte iniByte2 = (byte) iniShort2;
    //    --------------------------------------------------------------------------------------

    // tipe data boolean adalah tipe data yg memiliki 2 nilai, benar atau salah
    // default valuenya false / salah

    boolean benar = true;
    boolean salah = false;


    System.out.println(benar);
    System.out.println(salah);

//    ------------------------------------------------------------------------------------------
    /**
     * tipe data array
     * kumpulan data dengan tipe yang sama dan jumlah data di array tidak bisa berubah setelah pertama kali dibuat
     */

    String[] stringArray;
    stringArray = new String[3];
    stringArray[0] = "I";
    stringArray[1] = "Love";
    stringArray[2] = "Java";

    System.out.println(stringArray[0]);
    System.out.println(stringArray[1]);
    System.out.println(stringArray[2]);


    int[] arrayInt = new int[]{
        1,2,3,4
    };
    System.out.println(arrayInt[0]);


    String[][] members = {
        {"I","Love","Java"},
        {"I","Love","Coding"}
    };

    System.out.println(members[0][0]);
    System.out.println(members[0][1]);

    int lenght3 = arrayInt.length;
    for(int i = 0; i < lenght3; i++){
      System.out.println(arrayInt[i]);
    }

    int lenght4 = members.length;
    for(int i = 0; i < lenght4; i++){
      
    }

  }
}
