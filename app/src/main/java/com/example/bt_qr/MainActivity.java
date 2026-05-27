package com.example.bt_qr;

import androidx.activity.result.ActivityResultLauncher;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.journeyapps.barcodescanner.ScanContract;
import com.journeyapps.barcodescanner.ScanOptions;

public class MainActivity extends AppCompatActivity {

    private Button btnScan;
    private TextView tvResult;

    private final ActivityResultLauncher<ScanOptions> qrLauncher = registerForActivityResult(
            new ScanContract(),
            result -> {
                if (result.getContents() == null) {
                    Toast.makeText(MainActivity.this, "Người dùng đã hủy quét mã", Toast.LENGTH_SHORT).show();
                } else {
                    String qrContent = result.getContents();
                    tvResult.setText(qrContent);
                    handleQrResult(qrContent);
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnScan = findViewById(R.id.btnScan);
        tvResult = findViewById(R.id.tvResult);

        // Thêm hoạt họa khi nhấn nút
        btnScan.setOnClickListener(v -> {
            v.animate().scaleX(0.9f).scaleY(0.9f).setDuration(100).withEndAction(() -> {
                v.animate().scaleX(1.0f).scaleY(1.0f).setDuration(100).start();
                startQrScanner();
            }).start();
        });
    }

    private void startQrScanner() {
        ScanOptions options = new ScanOptions();
        options.setPrompt("Hướng camera về phía mã QR cần quét\nẤn Tăng âm lượng để bật đèn Flash");
        options.setBeepEnabled(true);
        options.setOrientationLocked(true);
        options.setBarcodeImageEnabled(false);
        // Đổi dòng setCaptureActivity thành tên class ta vừa tạo:
        options.setCaptureActivity(CustomScannerActivity.class);

        qrLauncher.launch(options);
    }

    private void handleQrResult(String content) {
        if (content.startsWith("http://") || content.startsWith("https://")) {
            try {
                Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(content));
                startActivity(browserIntent);
            } catch (Exception e) {
                Toast.makeText(this, "Không thể mở đường link này", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, "Đã bóc tách dữ liệu văn bản thành công", Toast.LENGTH_SHORT).show();
        }
    }
}