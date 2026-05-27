package com.example.bt_qr;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.journeyapps.barcodescanner.CaptureManager;
import com.journeyapps.barcodescanner.DecoratedBarcodeView;

public class CustomScannerActivity extends AppCompatActivity {

    private CaptureManager capture;
    private DecoratedBarcodeView barcodeScannerView;
    private Button btnFlash;
    private boolean isFlashOn = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_custom_scanner);

        barcodeScannerView = findViewById(R.id.zxing_barcode_scanner);
        btnFlash = findViewById(R.id.btn_flash);

        // Khởi tạo luồng quét camera
        capture = new CaptureManager(this, barcodeScannerView);
        capture.initializeFromIntent(getIntent(), savedInstanceState);
        capture.decode();

        // Xử lý bật/tắt đèn Flash khi bấm nút
        btnFlash.setOnClickListener(v -> {
            if (isFlashOn) {
                barcodeScannerView.setTorchOff();
                btnFlash.setText("🔦 BẬT ĐÈN FLASH");
            } else {
                barcodeScannerView.setTorchOn();
                btnFlash.setText("🔦 TẤT ĐÈN FLASH");
            }
            isFlashOn = !isFlashOn;
        });
    }

    // Các hàm vòng đời bắt buộc để Camera không bị lỗi khi ẩn app
    @Override protected void onResume() { super.onResume(); capture.onResume(); }
    @Override protected void onPause() { super.onPause(); capture.onPause(); }
    @Override protected void onDestroy() { super.onDestroy(); capture.onDestroy(); }
    @Override protected void onSaveInstanceState(Bundle outState) { super.onSaveInstanceState(outState); capture.onSaveInstanceState(outState); }
}