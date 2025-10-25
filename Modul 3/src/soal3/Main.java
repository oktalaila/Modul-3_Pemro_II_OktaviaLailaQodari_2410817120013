package soal3;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static ArrayList<Student> studentList = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean isRunning = true;

        while (isRunning) {
            showMenu();

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        addStudent();
                        break;
                    case 2:
                        deleteStudent();
                        break;
                    case 3:
                        findStudent();
                        break;
                    case 4:
                        showAllStudents();
                        break;
                    case 0:
                        isRunning = false;
                        System.out.println("Terima kasih!");
                        break;
                    default:
                        System.out.println("Pilihan tidak valid, coba lagi.");
                        break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Input tidak valid. Harap masukkan angka.");
            }
        }
        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\nMenu:");
        System.out.println("1. Tambah Mahasiswa");
        System.out.println("2. Hapus Mahasiswa berdasarkan NIM");
        System.out.println("3. Cari Mahasiswa berdasarkan NIM");
        System.out.println("4. Tampilkan Daftar Mahasiswa");
        System.out.println("0. Keluar");
        System.out.print("Pilihan: ");
    }

    private static void addStudent() {
        System.out.print("Masukkan Nama Mahasiswa: ");
        String name = scanner.nextLine();
        System.out.print("Masukkan NIM Mahasiswa (harus unik): ");
        String nim = scanner.nextLine();

        boolean isUnique = true;
        for (Student s : studentList) {
            if (s.getNim().equals(nim)) {
                isUnique = false;
                break;
            }
        }

        if (isUnique) {
            studentList.add(new Student(name, nim));
            System.out.println("Mahasiswa " + name + " ditambahkan.");
        } else {
            System.out.println("NIM sudah terdaftar. Mahasiswa gagal ditambahkan.");
        }
    }

    private static void deleteStudent() {
        System.out.print("Masukkan NIM Mahasiswa yang akan dihapus: ");
        String nim = scanner.nextLine();

        Student studentToRemove = null;
        for (Student s : studentList) {
            if (s.getNim().equals(nim)) {
                studentToRemove = s;
                break;
            }
        }

        if (studentToRemove != null) {
            studentList.remove(studentToRemove);
            System.out.println("Mahasiswa dengan NIM " + nim + " dihapus.");
        } else {
            System.out.println("Mahasiswa dengan NIM " + nim + " tidak ditemukan.");
        }
    }

    private static void findStudent() {
        System.out.print("Masukkan NIM Mahasiswa yang akan dicari: ");
        String nim = scanner.nextLine();

        Student foundStudent = null;
        for (Student s : studentList) {
            if (s.getNim().equals(nim)) {
                foundStudent = s;
                break;
            }
        }

        if (foundStudent != null) {
            System.out.println("Data Mahasiswa:");
            System.out.println("NIM: " + foundStudent.getNim() + ", Nama: " + foundStudent.getName());
        } else {
            System.out.println("Mahasiswa dengan NIM " + nim + " tidak ditemukan.");
        }
    }

    private static void showAllStudents() {
        System.out.println("Daftar Mahasiswa:");
        if (studentList.isEmpty()) {
            System.out.println("Tidak ada data mahasiswa.");
        } else {
            for (Student s : studentList) {
                // Format output sesuai contoh
                System.out.println("NIM: " + s.getNim() + ", Nama: " + s.getName());
            }
        }
    }
}