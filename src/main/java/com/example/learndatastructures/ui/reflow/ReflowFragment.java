package com.example.learndatastructures.ui.reflow;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

import com.example.learndatastructures.R;
import com.example.learndatastructures.databinding.FragmentReflowBinding;

import java.util.HashMap;
import java.util.Map;

public class ReflowFragment extends Fragment {

    private FragmentReflowBinding binding;

    private final Map<String, String> pdfUrls = new HashMap<String, String>() {{
        put("Introduction", "https://github.com/manvitharoy123/DataStructures/raw/master/app/src/main/assets/introduction.pdf");
        put("Algorithms", "https://github.com/manvitharoy123/DataStructures/raw/master/app/src/main/assets/algorithms.pdf");
        put("Arrays", "https://github.com/manvitharoy123/DataStructures/raw/master/app/src/main/assets/arrays.pdf");
        put("Graphs", "https://github.com/manvitharoy123/DataStructures/raw/master/app/src/main/assets/graphs.pdf");
        put("Linked List", "https://github.com/manvitharoy123/DataStructures/raw/master/app/src/main/assets/linkedlist.pdf");
        put("Queues", "https://github.com/manvitharoy123/DataStructures/raw/master/app/src/main/assets/queues.pdf");
        put("Searching and Sorting", "https://github.com/manvitharoy123/DataStructures/raw/master/app/src/main/assets/searchingandsorting.pdf");
        put("Stacks", "https://github.com/manvitharoy123/DataStructures/raw/master/app/src/main/assets/stacks.pdf");
        put("Trees", "https://github.com/manvitharoy123/DataStructures/raw/master/app/src/main/assets/trees.pdf");
    }};

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        binding = FragmentReflowBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        View.OnClickListener pdfButtonListener = v -> {
            Button clickedButton = (Button) v;
            String pdfKey = clickedButton.getText().toString();

            if (pdfUrls.containsKey(pdfKey)) {
                String pdfUrl = pdfUrls.get(pdfKey);

                Bundle bundle = new Bundle();
                bundle.putString("pdfUrl", pdfUrl);
                bundle.putString("pdfTitle", pdfKey);

                NavController navController = Navigation.findNavController(requireActivity(), R.id.nav_host_fragment_content_main);
                navController.navigate(R.id.action_reflowFragment_to_pdfViewerFragment, bundle);
            }
        };

        binding.btnIntroduction.setOnClickListener(pdfButtonListener);
        binding.btnAlgorithms.setOnClickListener(pdfButtonListener);
        binding.btnArrays.setOnClickListener(pdfButtonListener);
        binding.btnGraphs.setOnClickListener(pdfButtonListener);
        binding.btnLinkedlist.setOnClickListener(pdfButtonListener);
        binding.btnQueues.setOnClickListener(pdfButtonListener);
        binding.btnSearchingandsorting.setOnClickListener(pdfButtonListener);
        binding.btnStacks.setOnClickListener(pdfButtonListener);
        binding.btnTrees.setOnClickListener(pdfButtonListener);

        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
