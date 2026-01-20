package com.hcn.autouserguide;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.github.barteksc.pdfviewer.PDFView;
import com.shockwave.pdfium.PdfDocument;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "UserGuide.MainActivity";

    private PDFView pdfView;
    private RecyclerView rvToc;

    private File finallyFile;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        initFile();
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        pdfView = findViewById(R.id.pdf_view);
        rvToc = findViewById(R.id.rv_pdf_catalog);

        rvToc.setLayoutManager(new LinearLayoutManager(this));
        loadPdfAndBuildToc();
    }

    public void initFile() {
        Locale locale = getResources().getConfiguration().getLocales().get(0);
        File apdFile = Utils.getApdFile(locale), systemDataFile = Utils.getSystemDataFile(locale), defaultFile = Utils.getDefaultFile();
        Log.d(TAG, "locale : " + locale);
        Log.d(TAG, "check [" + apdFile.getPath() + "] exists ? " + apdFile.exists());
        Log.d(TAG, "check [" + systemDataFile.getPath() + "] exists ? " + systemDataFile.exists());
        Log.d(TAG, "check [" + defaultFile.getPath() + "] exists ? " + defaultFile.exists());

        if (apdFile.exists()) {
            finallyFile = apdFile;
        } else if (systemDataFile.exists()) {
            finallyFile = systemDataFile;
        } else if (defaultFile.exists()) {
            finallyFile = defaultFile;
        }
    }


    private void loadPdfAndBuildToc() {
        pdfView.fromFile(finallyFile)
                .onLoad(nbPages -> {
                    List<PdfDocument.Bookmark> toc =
                            pdfView.getTableOfContents();

                    if (toc == null || toc.isEmpty()) {
                        return;
                    }
                    List<TocItem> flat = new ArrayList<>();
                    for (PdfDocument.Bookmark b : toc) {
                        flat.add(new TocItem(b.getTitle(),
                                (int) b.getPageIdx(),
                                0));
                    }
                    rvToc.setAdapter(new TocAdapter(flat, page -> {
                        pdfView.jumpTo(page, true);
                    }));
                })
                .load();
    }
}