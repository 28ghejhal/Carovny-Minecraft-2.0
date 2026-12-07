package net.fratob.witchery.datagen;

import java.util.concurrent.CompletableFuture;
import org.jetbrains.annotations.Nullable;

import net.fratob.witchery.Witchery;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.PoiTypeTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.PoiTypeTags;
import net.minecraftforge.common.data.ExistingFileHelper;

public class ModPoiTypeTagsProvider extends PoiTypeTagsProvider {

    public ModPoiTypeTagsProvider(PackOutput pOutput, CompletableFuture<Provider> pProvider,
            @Nullable ExistingFileHelper existingFileHelper) {
        super(pOutput, pProvider, Witchery.MODID, existingFileHelper);
    }
    @Override 
    protected void addTags(HolderLookup.Provider pProvider){
        tag(PoiTypeTags.ACQUIRABLE_JOB_SITE)
        .addOptional(new ResourceLocation(Witchery.MODID, "crystal_poi"));
    }
    
    
}
