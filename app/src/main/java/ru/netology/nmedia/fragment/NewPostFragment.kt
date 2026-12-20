package ru.netology.nmedia.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import ru.netology.nmedia.databinding.FragmentNewPostBinding
import ru.netology.nmedia.utils.AndroidUtils
import ru.netology.nmedia.utils.StringArg
import ru.netology.nmedia.viewmodel.PostViewModel

class NewPostFragment : Fragment() {
    private val viewModel: PostViewModel by activityViewModels()
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val binding = FragmentNewPostBinding.inflate(inflater, container, false)

        val edited = viewModel.edited.value
        val content = edited?.content ?: arguments?.contentArg ?: ""
        binding.edit.setText(content)

        if (edited != null) {
            binding.group.visibility = View.VISIBLE
            binding.editText.text = edited.content
        }

        AndroidUtils.showKeyboard(binding.edit)

        binding.cancel.setOnClickListener {
            viewModel.cancelEdit()
            findNavController().navigateUp()
        }

        binding.ok.setOnClickListener {
            val text = binding.edit.text.toString().trim()
            if (text.isNotBlank()) {
                viewModel.save(text)
            }
            findNavController().navigateUp()
        }

        return binding.root
    }

    companion object {
        var Bundle.contentArg by StringArg
    }
}
