package fr.vigoria.client.jobs;

import fr.vigoria.client.resources.Resource;
import lombok.Getter;

@Getter
public enum JobType {

    WARRIOR("Guerrier", Resource.JOB_WARRIOR, Resource.JOB_WARRIOR_HOVER,
        "&6Tuer un joueur &7- &f15 &aEXP",
            "&6Utiliser une enclume &7- &eAu dessus du &6Niv.15 &e= &f5 &aEXP &esinon &f3 &aEXP",
            "&6Enchanter une armure &7- &eAu dessus du &6Niv.15 &e= &f5 &aEXP &esinon &f3 &aEXP",
            "&6Utiliser un outil &7- &eAu dessus du &6Niv.15 &e= &f5 &aEXP &esinon &f3 &aEXP",
            "&6Utiliser une livre &7- &eAu dessus du &6Niv.15 &e= &f5 &aEXP &esinon &f2 &aEXP"
    ),
    MINER("Mineur", Resource.JOB_MINER, Resource.JOB_MINER_HOVER,
            "&6Miner de la roche &7- &f1 &aEXP",
            "&6Miner de l'Opale &7- &f2 &aEXP",
            "&6Miner de l'Or &7- &f2 &aEXP",
            "&6Miner un minerai d'Experience &7- &f2 &aEXP",
            "&6Miner un Random Ore &7- &f4 &aEXP",
            "&6Miner du Jade &7- &f3 &aEXP",
            "&6Miner du Vigornite &7- &f8 &aEXP"
    ),
    FARMER("Farmeur", Resource.JOB_FARMER, Resource.JOB_FARMER_HOVER,
            "&6Récolter des Patates &7- &f2 &aEXP",
            "&6Récolter des Carrotes &7- &f2 &aEXP",
            "&6Récolter du Blé &7- &f3 &aEXP",
            "&6Récolter des Nether Warts &7- &f4 &aEXP",
            "&6Récolter du Raisin &7- &f5 &aEXP",
            "&6Récolter des Oranges &7- &f5 &aEXP"
    ),
    FISHER("Pêcheur", Resource.JOB_FISHER, Resource.JOB_FISHER_HOVER,
            "&6Pêcher un poisson &7- &f3 &aEXP",
            "&6Pêcher un bonus &7- &f2 &aEXP",
            "&6Cuire un poisson &7- &f2 &aEXP",
            "&6Cuire un saumon &7- &f4 &aEXP"
    )

    ;

    private final String name;
    private final Resource resource;
    private final Resource hoverResource;
    private final String[] description;
    
    JobType(String name, Resource resource, Resource hoverResource, String... description) {
        this.name = name;
        this.resource = resource;
        this.hoverResource = hoverResource;
        this.description = description;
    }
}
