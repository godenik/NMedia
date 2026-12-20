package ru.netology.nmedia.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import ru.netology.nmedia.dto.Post
import ru.netology.nmedia.repository.PostRepository
import ru.netology.nmedia.repository.PostRepositoryFileImpl

private val emptyPost = Post()

class PostViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: PostRepository = PostRepositoryFileImpl(application)

    val data: LiveData<List<Post>> = repository.getData()

    val selectedPostId = MutableLiveData<Long?>()

    fun selectPost(post: Post) {
        selectedPostId.value = post.id
    }

    fun likeById(id: Long) {
        repository.likeById(id)
    }

    fun shareById(id: Long) {
        repository.shareById(id)
    }

    fun viewById(id: Long) {
        repository.viewById(id)
    }

    fun removeById(id: Long) {
        repository.removeById(id)
    }

    val edited = MutableLiveData<Post?>(null)

    fun save(content: String) {
        val post = edited.value ?: emptyPost
        val trimmed = content.trim()
        val video = extractVideoUrl(trimmed)

        if (trimmed != post.content || video != post.video) {
            repository.save(
                post.copy(
                    content = trimmed,
                    video = video
                )
            )
        }

        edited.value = null
    }

    private fun extractVideoUrl(content: String): String? {
        val regex = Regex(
            """https?://(?:www\.)?rutube\.ru/\S+""",
            RegexOption.IGNORE_CASE
        )

        return regex.find(content)
            ?.value
            ?.trimEnd('.', ',', '!', '?', ')', ']')
    }

    fun edit(post: Post) {
        edited.value = post
    }

    fun cancelEdit() {
        edited.value = null
    }
}


