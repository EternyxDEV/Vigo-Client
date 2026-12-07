package fr.vigoria.client.sickles;

import lombok.Getter;

import java.util.Arrays;

import fr.vigoria.client.resources.Resource;

@Getter
public enum SickleType {

     UNBREAKING("Durabilité", Resource.SICKLE_UNBREAKING, Resource.SICKLE_UNBREAKING_HOVER),
     RAY("Rayon", Resource.SICKLE_RAY, Resource.SICKLE_RAY_HOVER),
     DROP("Inventaire", Resource.SICKLE_DROP, Resource.SICKLE_DROP_HOVER),
     FORTUNE("Fortune", Resource.SICKLE_FORTUNE, Resource.SICKLE_FORTUNE_HOVER),
     ;

     private final @Getter String alias;
     private final Resource resource, hover;

     SickleType(String alias, Resource resource, Resource hover) {
          this.alias = alias;
          this.resource = resource;
          this.hover = hover;
     }

     public static SickleType getType(String name) {
          return Arrays.stream(SickleType.values()).filter(type -> type.name().equalsIgnoreCase(name)).findFirst().orElse(null);
     }
}
