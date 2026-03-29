package com.crio.starter.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.crio.starter.data.MemeEntity;
import com.crio.starter.exchange.requestDto;
import com.crio.starter.service.MemeService;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(MemeController.class)
public class MemeContollerTest {

  @Autowired
  private MockMvc mockMvc;

  private final ObjectMapper objectMapper = new ObjectMapper();

  @MockBean
  private MemeService memeService;

  @Test
  void getAllMemeTest() throws Exception {
    List<MemeEntity> memes = List.of(
        new MemeEntity("1", "Adharsh", "https://www.shutterstock.com/image-photo/sun-sets-behind-mountain-ranges-600nw-2479236003.jpg", "hello"),
        new MemeEntity("2", "Vishnu", "https://www.freepik.com/free-photos-vectors/landscape", "The Tree in the lanveder field"),
        new MemeEntity("3", "Appudu", "https://unsplash.com/s/photos/image", "The Girl Clicking the Image Using Her camera")
    );

    when(memeService.findAllMeme()).thenReturn(memes);

    mockMvc.perform(get("/memes/"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.length()").value(3))
        .andExpect(jsonPath("$[0].name").value("Adharsh"))
        .andExpect(jsonPath("$[1].name").value("Vishnu"))
        .andExpect(jsonPath("$[2].name").value("Appudu"));
  }

  @Test
  void createMemeTest() throws Exception {
    requestDto savedMeme = new requestDto("Adharsh", "https://www.freepik.com/free-photos-vectors/landscape", "You are learning java mockito and springBoot");

    when(memeService.create(any(requestDto.class))).thenReturn("1");

    mockMvc.perform(
        post("/memes/")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(savedMeme)))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.id").value("1"));
  }

  @Test
  void findByIdMemeTest() throws Exception {
    MemeEntity mem1 = new MemeEntity("2", "Adharsh", "https://www.shutterstock.com/image-photo/sun-sets-behind-mountain-ranges-600nw-2479236003.jpg", "hello adharsh, good morining");

    when(memeService.findByid("2")).thenReturn(mem1);

    mockMvc.perform(get("/memes/2"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.id").value("2"))
        .andExpect(jsonPath("$.name").value("Adharsh"))
        .andExpect(jsonPath("$.url").value("https://www.shutterstock.com/image-photo/sun-sets-behind-mountain-ranges-600nw-2479236003.jpg"))
        .andExpect(jsonPath("$.caption").value("hello adharsh, good morining"));
  }

  @Test
  void getMemeById_whenIdNotExists_shouldReturn404() throws Exception {
    when(memeService.findByid("99"))
        .thenThrow(new RuntimeException("Meme not found"));

    mockMvc.perform(get("/memes/99"))
        .andExpect(status().isNotFound());
  }
}