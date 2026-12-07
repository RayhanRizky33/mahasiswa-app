package id.ac.stis.mahasiswa.service;

import id.ac.stis.mahasiswa.entity.Mahasiswa;
import id.ac.stis.mahasiswa.repository.MahasiswaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class MahasiswaService {

    private final MahasiswaRepository repository;

    public MahasiswaService(MahasiswaRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<Mahasiswa> findAll() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Page<Mahasiswa> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    @Transactional(readOnly = true)
    public Mahasiswa findByNim(String nim) {
        return repository.findById(nim)
                .orElseThrow(() ->
                        new MahasiswaNotFoundException("Mahasiswa tidak ditemukan: " + nim));
    }

    public Mahasiswa save(Mahasiswa mahasiswa) {
        return repository.save(mahasiswa);
    }

    public void deleteByNim(String nim) {
        Mahasiswa mahasiswa = findByNim(nim);
        repository.delete(mahasiswa);
    }

    @Transactional(readOnly = true)
    public Page<Mahasiswa> search(String keyword, Pageable pageable) {
        return repository.findByNimContainingIgnoreCaseOrNamaContainingIgnoreCase(
                keyword, keyword, pageable
        );
    }

    @Transactional(readOnly = true)
    public boolean existsByNim(String nim) {
        return repository.existsByNim(nim);
    }

    @Transactional(readOnly = true)
    public List<Object[]> getStatistikJurusan() {
        return repository.countMahasiswaByJurusan();
    }
}