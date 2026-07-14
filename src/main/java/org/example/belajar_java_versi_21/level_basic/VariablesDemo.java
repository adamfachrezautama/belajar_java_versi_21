package org.example.belajar_java_versi_21.level_basic;

public class VariablesDemo {
  public static void main(String[] args) {

   // tempat menyimpan data

    // membuat variabel dengan type data

    String name;
    int age = 10;
    name = "adam";
    System.out.println(name);
    System.out.println(age);


    // menggunakan kata kunci var tanpa harus menyebut tipe datanya
    // menggunakan kata kunci var wajib mengisi value variablenya

    var lastname = "utama";
    var newAgae = 15;

    System.out.println(lastname);
    System.out.println(newAgae);

    // kata kunci final variable yang datanya tidak boleh diubah

    final String gender = "Pria";
    System.out.println("nama " + name + " " + lastname);
    System.out.println("usia " + age);
    System.out.println("Jenis Kelamin " + " " + gender);
  }
}
