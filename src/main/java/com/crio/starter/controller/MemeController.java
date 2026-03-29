package com.crio.starter.controller;

import com.crio.starter.data.MemeEntity;
import com.crio.starter.exchange.MemeDto;
import com.crio.starter.exchange.requestDto;
import com.crio.starter.service.MemeService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/memes")
public class MemeController {
  
  private final MemeService memeService;

  public MemeController(MemeService memeService) {
    this.memeService = memeService;
  }

  @PostMapping("/")
  public ResponseEntity<Map<String,String>> createMeme(@Valid @RequestBody requestDto memeEntity) {

    String meme = memeService.create(memeEntity);

    Map<String,String> res=new HashMap<>();
    res.put("id", meme);
    return ResponseEntity.ok(res);
  }

  @GetMapping("/")
  public ResponseEntity<List<MemeEntity>> viewAllMeme() {
    List<MemeEntity> memes = memeService.findAllMeme();
    int count=memes.size();
    System.out.println(count);
    return ResponseEntity.ok(memes);
  }

  @GetMapping("/{id}")
  public ResponseEntity<MemeEntity> viewMeme(@PathVariable String id) {
    try {
      MemeEntity me = memeService.findByid(id);
      return ResponseEntity.ok(me);
    } catch (RuntimeException e) {
      return ResponseEntity.notFound().build();
    }
  }
}