package id.ac.stis.mahasiswa.controller;

import id.ac.stis.mahasiswa.entity.Mahasiswa;
import id.ac.stis.mahasiswa.service.MahasiswaService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/mahasiswa")
public class MahasiswaController {
    private final MahasiswaService service;
    public MahasiswaController(MahasiswaService service) {
        this.service = service;
    }

    @GetMapping
    public String list(@RequestParam(required = false) String keyword,
                       @RequestParam(defaultValue = "0") int page,
                       @RequestParam(defaultValue = "5") int size,
                       @RequestParam(defaultValue = "nim") String sortBy,
                       @RequestParam(defaultValue = "asc") String dir,
                       Model model) {
        Sort sort = dir.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Mahasiswa> mahasiswaPage = (keyword == null || keyword.isBlank())
                ? service.findAll(pageable)
                : service.search(keyword, pageable);

        model.addAttribute("mahasiswaPage", mahasiswaPage);
        model.addAttribute("mahasiswaList", mahasiswaPage.getContent());
        model.addAttribute("keyword", keyword == null ? "" : keyword);
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("dir", dir);
        return "mahasiswa/list";
    }

    @GetMapping("/baru")
    public String createForm(Model model) {
        model.addAttribute("mahasiswa", new Mahasiswa());
        model.addAttribute("formTitle", "Tambah Mahasiswa");
        model.addAttribute("isEdit", false);
        return "mahasiswa/form";
    }

    @PostMapping
    public String save(@Valid @ModelAttribute("mahasiswa") Mahasiswa mahasiswa,
                       BindingResult result,
                       @RequestParam(defaultValue = "false") boolean isEdit,
                       Model model,
                       RedirectAttributes redirect) {
        // Validasi keunikan NIM khusus untuk tambah data baru
        if (!isEdit && mahasiswa.getNim() != null && !mahasiswa.getNim().isBlank()
                && service.existsByNim(mahasiswa.getNim())) {
            result.rejectValue("nim", "error.mahasiswa", "NIM sudah terdaftar, gunakan NIM lain.");
        }

        if (result.hasErrors()) {
            model.addAttribute("formTitle", isEdit ? "Edit Mahasiswa" : "Tambah Mahasiswa");
            model.addAttribute("isEdit", isEdit);
            return "mahasiswa/form";
        }
        service.save(mahasiswa);
        redirect.addFlashAttribute("success", "Data mahasiswa berhasil disimpan.");
        return "redirect:/mahasiswa";
    }

    @GetMapping("/{nim}/edit")
    public String editForm(@PathVariable String nim, Model model) {
        model.addAttribute("mahasiswa", service.findByNim(nim));
        model.addAttribute("formTitle", "Edit Mahasiswa");
        model.addAttribute("isEdit", true);
        return "mahasiswa/form";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        List<Object[]> statistikJurusan = service.getStatistikJurusan();
        long totalMahasiswa = statistikJurusan.stream()
                .mapToLong(row -> (Long) row[1])
                .sum();
        model.addAttribute("statistikJurusan", statistikJurusan);
        model.addAttribute("totalMahasiswa", totalMahasiswa);
        return "mahasiswa/dashboard";
    }
}