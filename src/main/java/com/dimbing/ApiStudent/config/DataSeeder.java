package com.dimbing.ApiStudent.config;

import com.dimbing.ApiStudent.entity.Kelas;
import com.dimbing.ApiStudent.entity.MataPelajaran;
import com.dimbing.ApiStudent.entity.Nilai;
import com.dimbing.ApiStudent.entity.Siswa;
import com.dimbing.ApiStudent.repository.KelasRepository;
import com.dimbing.ApiStudent.repository.MataPelajaranRepository;
import com.dimbing.ApiStudent.repository.NilaiRepository;
import com.dimbing.ApiStudent.repository.SiswaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {
  private final KelasRepository kelasRepository;
  private final SiswaRepository siswaRepository;
  private final MataPelajaranRepository mataPelajaranRepository;
  private final NilaiRepository nilaiRepository;


  @Override
  public void run(String... args) throws Exception {
    /// insert into bla bla bla
    Kelas kelasX = kelasRepository.save(Kelas.builder()
            .namaKelas("X IPA 1").tingkat("X").waliKelas("Budi Sudarsono").build());
    Kelas kelasXI = kelasRepository.save(Kelas.builder()
            .namaKelas("XI IPA 2").tingkat("XI").waliKelas("Andi Sudarsono").build());

    Siswa andi = siswaRepository.save(Siswa.builder()
            .nis("2026001").nama("Andi Pratama").email("andi@sekolah.id")
            .tanggalLahir(LocalDate.of(2002, 7, 5)).kelas(kelasX)
            .build());
    Siswa aditya = siswaRepository.save(Siswa.builder()
            .nis("2026002").nama("aditya Pratama").email("aditya@sekolah.id")
            .tanggalLahir(LocalDate.of(2002, 9, 5)).kelas(kelasX)
            .build());
    Siswa dwi = siswaRepository.save(Siswa.builder()
            .nis("2026003").nama("dwi Pratama").email("dwi@sekolah.id")
            .tanggalLahir(LocalDate.of(2002, 8, 5)).kelas(kelasXI)
            .build());

    MataPelajaran matematika = mataPelajaranRepository.save(MataPelajaran
            .builder()
            .kodeMapel("MTK01").namaMapel("Matematika").sks(4)
            .build());

    MataPelajaran bindo = mataPelajaranRepository.save(MataPelajaran
            .builder()
            .kodeMapel("BIN01").namaMapel("Bahasa Indonesia").sks(4)
            .build());


    MataPelajaran fisika = mataPelajaranRepository.save(MataPelajaran
            .builder()
            .kodeMapel("FIS01").namaMapel("Fisika").sks(4)
            .build());

    String semester = "Ganjil 2025/2026";
    nilaiRepository.saveAll(List.of(
            Nilai.builder().siswa(andi).mapel(matematika).nilai(88.0).semester(semester).build(),
            Nilai.builder().siswa(andi).mapel(bindo).nilai(90.0).semester(semester).build(),
            Nilai.builder().siswa(andi).mapel(fisika).nilai(70.0).semester(semester).build(),

            Nilai.builder().siswa(aditya).mapel(matematika).nilai(50.0).semester(semester).build(),
            Nilai.builder().siswa(aditya).mapel(bindo).nilai(60.0).semester(semester).build(),
            Nilai.builder().siswa(aditya).mapel(fisika).nilai(90.0).semester(semester).build(),
            Nilai.builder().siswa(dwi).mapel(matematika).nilai(100.0).semester(semester).build(),
            Nilai.builder().siswa(dwi).mapel(bindo).nilai(30.0).semester(semester).build(),
            Nilai.builder().siswa(dwi).mapel(fisika).nilai(40.0).semester(semester).build()
    ));
  }
}
