package fr.vigoria.client.rankings;

import fr.vigoria.client.resources.Resource;
import lombok.Getter;

@Getter
public enum RankingBadge {

    DEFAULT(Resource.RANKING_RANK_DEFAULT),
    BRONZE(Resource.RANKING_RANK_BRONZE),
    IRON(Resource.RANKING_RANK_IRON),
    GOLD(Resource.RANKING_RANK_GOLD),
    DIAMOND(Resource.RANKING_RANK_DIAMOND),
    CHAMPION(Resource.RANKING_RANK_CHAMPION),
    ;

    private final Resource resource;

    RankingBadge(Resource resource) {
        this.resource = resource;
    }
}