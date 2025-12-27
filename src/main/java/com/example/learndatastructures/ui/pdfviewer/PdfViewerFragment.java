package com.example.learndatastructures.ui.pdfviewer;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.learndatastructures.databinding.FragmentPdfViewerBinding;
import com.github.barteksc.pdfviewer.PDFView;

import java.io.BufferedInputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class PdfViewerFragment extends Fragment {

    private FragmentPdfViewerBinding binding;
    private static final String TAG = "PdfViewerFragment";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentPdfViewerBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        if (getArguments() != null) {
            String pdfUrl = getArguments().getString("pdfUrl");
            String pdfTitle = getArguments().getString("pdfTitle");

            if (pdfUrl != null && !pdfUrl.isEmpty()) {
                new RetrievePDFStream(binding.pdfView, getContext(), pdfTitle).execute(pdfUrl);
            }
        }
    }

    private static class RetrievePDFStream extends AsyncTask<String, Void, InputStream> {
        private final PDFView pdfView;
        private final Context context;
        private final String fileName;

        public RetrievePDFStream(PDFView pdfView, Context context, String fileName) {
            this.pdfView = pdfView;
            this.context = context;
            this.fileName = fileName;
        }

        @Override
        protected void onPreExecute() {
            Toast.makeText(context, "Loading " + fileName + "...", Toast.LENGTH_SHORT).show();
        }

        @Override
        protected InputStream doInBackground(String... strings) {
            InputStream inputStream = null;
            try {
                URL url = new URL(strings[0]);
                HttpURLConnection urlConnection = (HttpURLConnection) url.openConnection();
                urlConnection.setInstanceFollowRedirects(true);
                if (urlConnection.getResponseCode() == HttpURLConnection.HTTP_OK) {
                    inputStream = new BufferedInputStream(urlConnection.getInputStream());
                }
            } catch (Exception e) {
                Log.e(TAG, "Error downloading PDF", e);
            }
            return inputStream;
        }

        @Override
        protected void onPostExecute(InputStream inputStream) {
            if (inputStream != null) {
                pdfView.fromStream(inputStream).load();
                Toast.makeText(context, fileName + " loaded.", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(context, "Failed to load " + fileName, Toast.LENGTH_LONG).show();
            }
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
