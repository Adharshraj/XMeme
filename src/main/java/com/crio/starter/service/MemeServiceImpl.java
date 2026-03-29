package com.crio.starter.service;

import com.crio.starter.data.MemeEntity;
import com.crio.starter.exceptions.DuplicateMemeException;
import com.crio.starter.exceptions.ResourceNotFoundException;
import com.crio.starter.exchange.requestDto;
import com.crio.starter.repository.MemeRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MemeServiceImpl implements MemeService {

  @Autowired
  private MemeRepository memeRepository;

  @Override
  public String create(requestDto memeEntity) {
    
    MemeEntity meme=memeRepository.findByNameAndUrlAndCaption(memeEntity.getName(), memeEntity.getUrl(), memeEntity.getCaption());
    if(meme!=null){
      throw new DuplicateMemeException();
    }

    MemeEntity me=new MemeEntity(null, memeEntity.getName(), memeEntity.getUrl(), memeEntity.getCaption());
    MemeEntity newMeme = memeRepository.save(me);
    return newMeme.getId();
  }

  @Override
  public List<MemeEntity> findAllMeme() {
    List<MemeEntity> memes= memeRepository.findAllByOrderByIdDesc();
    if(memes.size()>100){
      return memes.subList(0, 100);
    }
    return memes;
  }

  @Override
  public MemeEntity findByid(String id) {
    return memeRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Meme not found"));
  }
}