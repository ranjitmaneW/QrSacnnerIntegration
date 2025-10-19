package com.example.demo;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/qr")
public class QRCodeController {

    @Autowired
    private QRCodeScannerService qrCodeScannerService;

    @PostMapping("/scan")
    public ResponseEntity<String> scanQRCode(@RequestParam("file") MultipartFile file) {
        try {
            String qrText = qrCodeScannerService.scanQRCode(file.getInputStream());
            return ResponseEntity.ok(qrText);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Failed to scan QR code: " + e.getMessage());
        }
    }
}
