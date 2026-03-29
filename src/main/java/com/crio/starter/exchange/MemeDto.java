package com.crio.starter.exchange;

import com.crio.starter.data.MemeEntity;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MemeDto {
  @JsonProperty("memeResponse")
  private List<MemeEntity> memes;
}