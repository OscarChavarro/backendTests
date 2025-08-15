package co.cubestudio.api;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

@RestController
@RequiredArgsConstructor
@Slf4j
public class UploadController {
    private static final String FOLDER = "./data/";
    @PostMapping("/upload")
    public ResponseEntity<String> postUpload(@RequestParam("file") MultipartFile file) {
        try {
            String filename = file.getOriginalFilename();
            if (filename == null || filename.isBlank()) {
                return ResponseEntity.badRequest().body("Filename is missing");
            }

            byte[] content = file.getBytes();
            File outputFile = new File(FOLDER + filename);
            try (FileOutputStream fos = new FileOutputStream(outputFile)) {
                fos.write(content);
            }

            return ResponseEntity.ok("File saved: " + outputFile.getAbsolutePath() + "\n\n");
        } catch (IOException exception) {
            log.error("Failed to save file", exception);
            return ResponseEntity.internalServerError()
                .body("Error saving file: " + exception.getMessage());
        }
    }
}
