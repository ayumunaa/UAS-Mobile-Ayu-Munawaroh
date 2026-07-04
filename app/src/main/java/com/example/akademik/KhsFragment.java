package com.example.akademik;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.pdf.PdfDocument;
import android.os.Bundle;
import android.os.Environment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class KhsFragment extends Fragment {

    private LinearLayout layoutKontenKHS;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_khs, container, false);

        layoutKontenKHS = view.findViewById(R.id.layout_konten_khs);
        Button btnCetak = view.findViewById(R.id.btn_cetak_khs);

        btnCetak.setOnClickListener(v -> {
            if (layoutKontenKHS != null && layoutKontenKHS.getWidth() > 0) {
                generatePDF();
            } else {
                Toast.makeText(getActivity(), "Tampilan belum siap", Toast.LENGTH_SHORT).show();
            }
        });

        return view;
    }

    private void generatePDF() {
        // Membuat bitmap dari layout
        Bitmap bitmap = Bitmap.createBitmap(layoutKontenKHS.getWidth(), layoutKontenKHS.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        layoutKontenKHS.draw(canvas);

        PdfDocument document = new PdfDocument();
        PdfDocument.PageInfo pageInfo = new PdfDocument.PageInfo.Builder(bitmap.getWidth(), bitmap.getHeight(), 1).create();
        PdfDocument.Page page = document.startPage(pageInfo);

        Canvas pdfCanvas = page.getCanvas();
        pdfCanvas.drawBitmap(bitmap, 0, 0, null);
        document.finishPage(page);

        // Simpan ke folder Downloads
        String namaFile = "KHS_Ayu_Munawaroh.pdf";
        File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), namaFile);

        try {
            document.writeTo(new FileOutputStream(file));
            Toast.makeText(getContext(), "Berhasil: " + file.getPath(), Toast.LENGTH_LONG).show();
        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Gagal cetak: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }

        document.close();
    }
}