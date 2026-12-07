package id.ac.stis.mahasiswa.repository;

import id.ac.stis.mahasiswa.entity.Mahasiswa;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface MahasiswaRepository extends JpaRepository<Mahasiswa, String> {

    // Pencarian dengan dukungan pagination & sorting
    Page<Mahasiswa> findByNimContainingIgnoreCaseOrNamaContainingIgnoreCase(
            String nim, String nama, Pageable pageable
    );

    // Mengecek keunikan NIM
    boolean existsByNim(String nim);

    // Menghitung jumlah mahasiswa per jurusan untuk dashboard
    @Query("SELECT m.jurusan, COUNT(m) FROM Mahasiswa m GROUP BY m.jurusan ORDER BY COUNT(m) DESC")
    List<Object[]> countMahasiswaByJurusan();
}