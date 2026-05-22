package com.vn.text.feed.impl.data.mapper

import com.vn.text.feed.impl.data.local.entity.UserEntity
import com.vn.text.feed.impl.data.remote.dto.UserDetailDto
import com.vn.text.feed.impl.data.remote.dto.UserDto
import kotlin.test.assertEquals
import kotlin.test.assertNull
import org.junit.Test

class UserMapperTest {

    private val userDto = UserDto(
        id = 1,
        login = "octocat",
        avatarUrl = "https://avatars.example.com/1",
        htmlUrl = "https://github.com/octocat",
    )

    private val userEntity = UserEntity(
        id = 1,
        login = "octocat",
        avatarUrl = "https://avatars.example.com/1",
        htmlUrl = "https://github.com/octocat",
    )

    private val userDetailDto = UserDetailDto(
        login = "octocat",
        name = "The Octocat",
        avatarUrl = "https://avatars.example.com/1",
        htmlUrl = "https://github.com/octocat",
        location = "San Francisco",
        blog = "https://github.blog",
        followers = 9001,
        following = 9,
    )

    @Test
    fun `UserDto toDomain maps all fields correctly`() {
        val domain = userDto.toDomain()
        assertEquals(1, domain.id)
        assertEquals("octocat", domain.login)
        assertEquals("https://avatars.example.com/1", domain.avatarUrl)
        assertEquals("https://github.com/octocat", domain.htmlUrl)
    }

    @Test
    fun `UserDto toEntity maps all fields correctly`() {
        val entity = userDto.toEntity()
        assertEquals(1, entity.id)
        assertEquals("octocat", entity.login)
        assertEquals("https://avatars.example.com/1", entity.avatarUrl)
        assertEquals("https://github.com/octocat", entity.htmlUrl)
    }

    @Test
    fun `UserEntity toDomain maps all fields correctly`() {
        val domain = userEntity.toDomain()
        assertEquals(1, domain.id)
        assertEquals("octocat", domain.login)
        assertEquals("https://avatars.example.com/1", domain.avatarUrl)
        assertEquals("https://github.com/octocat", domain.htmlUrl)
    }

    @Test
    fun `UserDetailDto toDomain maps all fields correctly`() {
        val domain = userDetailDto.toDomain()
        assertEquals("octocat", domain.login)
        assertEquals("The Octocat", domain.name)
        assertEquals("https://avatars.example.com/1", domain.avatarUrl)
        assertEquals("https://github.com/octocat", domain.htmlUrl)
        assertEquals("San Francisco", domain.location)
        assertEquals("https://github.blog", domain.blog)
        assertEquals(9001, domain.followers)
        assertEquals(9, domain.following)
    }

    @Test
    fun `UserDetailDto toDomain with nullable fields null`() {
        val dto = userDetailDto.copy(name = null, location = null, blog = null)
        val domain = dto.toDomain()
        assertNull(domain.name)
        assertNull(domain.location)
        assertNull(domain.blog)
    }
}
