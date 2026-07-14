package org.example.belajar_java_versi_21.level_basic;

import java.util.Scanner;

public class Condition {
  static Scanner input = new Scanner(System.in);

  public static void main(String[] args) {


//    IfElseStatement();
//    ElseStatement();
//    SwitchCase();
//    SwitchCaseLambda();
//    SwitchCaseYield("USER", 4);
//    TernaryOperation(80);
//    NestedTernaryOperation(16);
    printSameNumber();
  }

  public static void IfElseStatement(){

    System.out.print("Masukan Nilai ");
    Integer nilai = input.nextInt();
    System.out.print("Masukan Absen ");
    Integer absen = input.nextInt();

    if(nilai >= 75 && absen >=75){
      System.out.println("Anda Lulus");
    }else {
      System.out.println("Anda tidak lulus");
    }
  }

  public static void ElseStatement(){
    int jam = input.nextInt();

//
//    if((jam >= 8 && jam < 12) || (jam >= 13 && jam <= 16)){
//      System.out.println("Jam Kerja");
//    } else if (jam >=17 && jam <= 24) {
//      System.out.println("Diluar Jam Kerja");
//    }else if (jam >=12 && jam <= 13) {
//      System.out.println("Istirahat");
//    }else{
//      System.out.println("diluar format jam");
//    }

//    if((jam >= 8 && jam < 12) || (jam > 13 && jam <= 17)){
//      System.out.println("Jam belajar");
//    }else if(jam >= 24 || jam < 0){
//      System.out.println("waktu hanya 24 jam");
//    }else{
//      System.out.println("waktu istirahat");
//    }

  if(jam > 0 && jam <= 24) {
    if((jam >= 8 && jam < 12) || (jam > 13 && jam <= 17)) System.out.println("Jam belajar");
    else System.out.println("Jam istirahat");
  }else System.out.println("waktu hanya 24 jam");
  }

  public static void SwitchCase(int bulan){
      switch(bulan){
        case 1:
          System.out.println("Januari");
          break;
        case 2:
          System.out.println("Februari");
          break;
        case 3:
          System.out.println("Maret");
          break;
        case 4:
          System.out.println("April");
          break;
        case 5:
          System.out.println("Mei");
          break;
        case 6:
          System.out.println("Juni");
          break;
        case 7:
          System.out.println("Juli");
          break;
        case 8:
          System.out.println("Agustus");
          break;
        case 9:
          System.out.println("September");
          break;
        case 10:
          System.out.println("Oktober");
          break;
        case 11:
          System.out.println("November");
          break;
        case 12:
          System.out.println("Desember");
          break;
        default:
          System.out.println("Kosong");
      }
  }

  public static void SwitchCaseLambda(){
    System.out.println("masukan angka 1 - 12 : ");
    int bulan = input.nextInt();

      switch(bulan){
        case 1 -> System.out.println("Januari");
        case 2 -> System.out.println("Februari");
        case 3 -> System.out.println("Maret");
        case 4 -> System.out.println("April");
        case 5 -> System.out.println("Mei");
        case 6 -> System.out.println("Juni");
        case 7 -> System.out.println("Juli");
        case 8 -> System.out.println("Agustus");
        case 9 -> System.out.println("September");
        case 10 -> System.out.println("Oktober");
        case 11 -> System.out.println("November");
        case 12 -> System.out.println("Desember");
        default -> System.out.println("Kosong");
      }
  }

  public static void SwitchCaseYield(String role, int loginAttempts){
    /**
     * support di versi java 14++
     * Dipakai di: switch expression dengan blok kode kompleks.

        Kapan cocok:

    Kalau di dalam case ada lebih dari satu statement.

        Kalau butuh return value dari blok.
     **/
    String accessLevel = switch (role){
      case "ADMIN" -> "Full Access";
      case "USER" ->{
        //blok kompleks : ada logika tambahan
        if(loginAttempts > 3){
          System.out.println("User terlalu banyaj gagal login");
          yield "Limited Access";
        }else{
          yield "Standard Access";
        }
      }
      case "GUEST" ->{
        System.out.println("Guest login terdeteksi");
        String msg = "Read-Only Access";
        yield msg;
      }
      default -> "No Access";
    };
    System.out.println("Role : " + role + " -> " + accessLevel);
  }

  public static void TernaryOperation(int nilai){
    String Status = (nilai > 75) ? "Lulus" : "Tidak Lulus";
    System.out.println(Status);
  }

  public static void NestedTernaryOperation(int usia){
    String Status =
      (usia > 21) ? "Dewasa"
          : (usia > 17) ? "Remaja" : "Anak - anak";
    System.out.println(Status);
  }

  public static void printSameNumber() {
    Integer[] number1 = {1, 2, 3, 4, 5, 6};
    Integer[] number2 = {4, 5, 6, 7, 8, 9, 10};

    for(int i = 0; i < number1.length; i++){
      for(int j = 0; j < number2.length; j++){
        if(number1[i] == number2[j]){
          System.out.print(number1[i] + " ");
        }
      }
    }
  }

}
