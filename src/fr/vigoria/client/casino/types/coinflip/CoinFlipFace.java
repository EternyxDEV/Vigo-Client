package fr.vigoria.client.casino.types.coinflip;

import fr.vigoria.client.resources.Resource;
import lombok.Getter;

import java.util.Arrays;

@Getter
public enum CoinFlipFace {

    HEAD("Pile", Resource.COINFLIP_FACE_HEAD),
    TAIL("Face", Resource.COINFLIP_FACE_TAIL)
    ;

    private final String displayName;
    private final Resource resource;

    CoinFlipFace(String displayName, Resource resource) {
        this.displayName = displayName;
        this.resource = resource;
    }
}
