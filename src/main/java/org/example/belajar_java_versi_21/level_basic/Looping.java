package org.example.belajar_java_versi_21.level_basic;

import java.util.*;

public class Looping {
  public static void main(String[] args) {
//    forLooping(5);
//    hitungJumlahAngkaGenap(20);
//    System.out.println(sortString("programer java"));

    String[] words = {"cook", "save", "taste", "aves", "vase", "state", "map"};
    System.out.println(groupAnagram(words));

    doWhileLooping(10);
    whileLooping(100);

  }

  public static void forLooping(int angka) {

    for (int i = 1; i <= angka; i++) {
      if (i % 2 == 0) {
        continue;
      }
      System.out.println("Ganjil " + i);
    }

    for (int i = 1; i <= angka; i++) {
      for (int j = 0; j < i; j++) {
        System.out.print("*");
      }
      System.out.println();
    }

    for (int i = angka; i >= 1; i--) {
      for (int j = 0; j < i; j++) {
        System.out.print("*");
      }
      System.out.println();
    }

    System.out.println();

    for (int i = 1; i <= angka; i++) {
      for (int j = angka; j > i; j--) {
        System.out.print(" "); // spasi
      }
      for (int k = 0; k < i; k++) {
        System.out.print("*");
      }
      System.out.println();
    }

    System.out.println();

    for (int i = 1; i <= angka; i++) {
      for (int j = angka; j > i; j--) {
        System.out.print(" "); // spasi
      }
      for (int k = 0; k < (2 * i - 1); k++) {
        System.out.print("*");
      }
      System.out.println();
    }

    System.out.println();

    for (int i = 1; i <= angka; i++) {
      for (int j = 1; j <= angka; j++) {
        if (i == 1 || i == angka || j == 1 || j == angka || i == 3 || j == 3) {
          System.out.print("*");
        } else {
          System.out.print(" ");
        }
      }
      System.out.println();
    }
  }

  public static void doWhileLooping(Integer angka) {
    do {
      // pengecekan kondisi dilakukan setelah perulangan dilakukan
      // minimal dilakukan 1 kali meski hasilnya false
      System.out.println("Perulangan ke  " + angka);
      angka++;
    } while (angka <= 10);
  }

  public static void whileLooping(Integer angka) {
    while (angka <= 10) {
      // hanya terdapat kondisi perulangan, tanpda ada init statement dan post statement
      // pengecekan kondisi dilakukan diawal sebelum perulangan dilakukan

      System.out.println("Perulangan ke  " + angka);
      angka++;
    }
  }

  public static void hitungJumlahAngkaGenap(int angka) {
    int count = 0;

    for (int i = 0; i < angka; i++) {
      if (i % 2 == 0) {
        count++;
      }
    }
    System.out.println("Jumlah Angka Genap " + count);
  }

  public static String bubleSortString(String str) {
    char[] charArray = str.toCharArray();
    for (int i = 0; i < charArray.length - 1; i++) {
      for (int j = i + 1; j < charArray.length; j++) {
        if (charArray[i] > charArray[j]) {
          char temp = charArray[i];
          charArray[i] = charArray[j];
          charArray[j] = temp;
        }
      }
    }
    return new String(charArray);
  }

  public static ArrayList<ArrayList<String>> groupAnagram(String[] words) {
    ArrayList<ArrayList<String>> result = new ArrayList<>();

    for (String word : words) {
      String sortedWord = bubleSortString(word);
      boolean found = false;

      for (ArrayList<String> group : result) {
        if (bubleSortString(group.get(0)).equals(sortedWord)) {
          group.add(word);
          found = true;
          break;
        }
      }

      if (!found) {
        ArrayList<String> newGroup = new ArrayList<>();
        newGroup.add(word);
        result.add(newGroup);
      }
    }
    return result;
  }

  public static String selectionSortString(String str) {
    char[] charArray = str.toCharArray();
    int n = charArray.length;

    for (int i = 0; i < n - 1; i++) {
      int minIndex = i;
      for (int j = i + 1; j < n; j++) {
        if (charArray[j] < charArray[minIndex]) {
          minIndex = j;
        }
      }
      char temp = charArray[i];
      charArray[i] = charArray[minIndex];
      charArray[minIndex] = temp;
    }

    return new String(charArray);
  }

  public static void radixSort(char[] charArray) {
    final int RADIX = 256;
    int n = charArray.length;
    char[] temp = new char[n];
    int[] count = new int[RADIX + 1];

    for (char c : charArray) {
      count[c + 1]++;
    }

    for (int i = 1; i < count.length; i++) {
      count[i] += count[i - 1];

    }

    for (char c : charArray) {
      temp[count[c]++] = c;
    }
    System.arraycopy(temp, 0, charArray, 0, n);
  }

  public static String sortString(String str) {
    char[] charArray = str.toCharArray();
    final int RADIX = 256;

    radixSort(charArray);
    return new String(charArray);
  }

  public static int partition(char[] arr, int low, int high){
    char pivot = arr[high];
    int i = low - 1;

    for(int j = low; j < high; j++){
      if (arr[j] < pivot){
        i++;
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
      }
    }

    char temp = arr[i + 1];
    arr[i + 1] = arr[high];
    arr[high] = temp;

    return i + 1;
  }

  private static void quickSort(char[] arr, int low, int high) {
    if (low < high) {
      int pi = partition(arr, low, high);
      quickSort(arr, low, pi - 1);
      quickSort(arr, pi + 1, high);
    }
  }

  public static void merge(char[] arr, int low, int mid, int high) {
    int n1 = mid - low + 1;
    int n2 = high - mid;

    char[] lowArr = new char[n1];
    char[] highArr = new char[n2];

    for(int i = 0; i < n1; i++)
      lowArr[i] = arr[low + i];
    for(int i = 0; i < n2; i++)
      highArr[i] = arr[mid + 1 + i];

    int i = 0, j = 0, k = low;
    while(i < n1 && j < n2){
      if(lowArr[i] <= highArr[j]){
        arr[k] = lowArr[i];
        i++;
      }else{
        arr[k] = highArr[j];
        j++;
      }
      k++;
    }

    while(i < n1)arr[k++] = lowArr[i++];
    while(j < n2)highArr[k++] = highArr[j++];
  }

  private static void mergeSort(char[] arr, int low, int high) {
    if(low < high) {
      int mid = low + (high - low) / 2;
      mergeSort(arr, low, mid);
      mergeSort(arr, mid + 1, high);
      merge(arr, low, mid, high);
    }
  }

  public static List<List<String>> groupAnagrams(String[] words) {
    List<List<String>> result = new ArrayList<>();
    for(String word : words) {
      String sortedWordBubbleSorting = bubleSortString(word);
      boolean found = false;

      for (List<String> group : result) {
        if (bubleSortString(group.get(0)).equals(sortedWordBubbleSorting)){
          group.add(word);
          found = true;
          break;
        }
      }

      if(!found){
        ArrayList<String> newGroup = new ArrayList<>();
        newGroup.add(word);
        result.add(newGroup);
      }
    }

    return result;
  }

  public static List<List<String>> groupAnagrams2(String[] words){
    List<List<String>> result = new ArrayList<>();
    for (String word : words){
      String sortedWordSelectionSortString = selectionSortString(word);
      boolean found = false;

      for (List<String> group : result){
        if(bubleSortString(group.get(0)).equals(sortedWordSelectionSortString)){
          group.add(word);
          found = true;
          break;
        }
      }

      if(!found){
        ArrayList<String> newGroup = new ArrayList<>();
        newGroup.add(word);
        result.add(newGroup);
      }
    }
    return result;
  }

  public static List<List<String>> groupAnagrams3(String[] words){
    Map<String, List<String>> map = new HashMap<>();

    for(String word : words){
      char[] chars = word.toCharArray();
      Arrays.sort(chars);
      String key = new String(chars);

      map.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
    }
    return new ArrayList<>(map.values());
  }
}