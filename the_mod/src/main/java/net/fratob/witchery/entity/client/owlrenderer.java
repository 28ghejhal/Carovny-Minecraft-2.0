package net.fratob.witchery.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;

import net.fratob.witchery.Witchery;
import net.fratob.witchery.entity.custom.owlentity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class owlrenderer extends MobRenderer<owlentity, OwlModel<owlentity>>{

    public owlrenderer(EntityRendererProvider.Context pContext){
        super(pContext,new OwlModel<>(pContext.bakeLayer(ModModelLayers.OWL_LAYER)),2f);
    }


    @Override
    public ResourceLocation getTextureLocation(owlentity pEntity){
        return new ResourceLocation(Witchery.MODID, "textures/entity/owl.png");
    }

    @Override
    public void render(owlentity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pMatrixStack, MultiBufferSource pBuffer, int pPackedLight){
        
        if(pEntity.isBaby()){
            pMatrixStack.scale(0.5f, 0.5f, 0.5f);
        }
        
        
        super.render(pEntity, pEntityYaw, pPartialTicks, pMatrixStack, pBuffer, pPackedLight);
    }
    
}
