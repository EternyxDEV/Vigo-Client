package fr.vigoria.client.cosmetics.emoticons.utils.resources;

import java.util.ArrayList;
import java.util.List;

import com.google.common.base.Objects;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.ResourceLocation;

public class MultiResourceLocation extends ResourceLocation {

	public List<ResourceLocation> children = new ArrayList<>();

    public MultiResourceLocation() {
        /* This needed so there would less chances to match with an
         * actual ResourceLocation */
        super("it_would_be_very_ironic", "if_this_would_match_with_regular_rls");
    }
    
	public MultiResourceLocation(String string) {
		super(string);
		this.children.add(RLUtils.create(string));
	}

	public MultiResourceLocation(String string, String string2) {
		super(string, string2);
		this.children.add(RLUtils.create(string, string2));
	}

	public String getResourcePath() {
		return this.children.isEmpty() ? "" : this.children.get(0).getResourcePath();
	}

	public String getResourceDomain() {
		return this.children.isEmpty() ? "" : this.children.get(0).getResourceDomain();
	}

	public boolean equals(Object object) {
		if (object instanceof MultiResourceLocation) {
			boolean bl;
			MultiResourceLocation multiResourceLocation = (MultiResourceLocation)object;
			boolean bl2 = bl = this.children.size() == multiResourceLocation.children.size();
			if (bl) {
				int n = this.children.size();
				for (int i = 0; i < n; ++i) {
					bl = bl && Objects.equal(this.children.get(i), multiResourceLocation.children.get(i));
				}
			}
			return bl;
		}
		return super.equals(object);
	}

	public int hashCode() {
		int n = super.hashCode();
		int n2 = this.children.size();
		for (int i = 0; i < n2; ++i) {
			n = 31 * n + this.children.hashCode();
		}
		return n;
	}
}