package com.crio.starter.service;

import com.crio.starter.data.MemeEntity;
import com.crio.starter.exchange.requestDto;
import java.util.List;

public interface MemeService {
  String create(requestDto memeEntity);

  List<MemeEntity> findAllMeme();

  MemeEntity findByid(String id);
}