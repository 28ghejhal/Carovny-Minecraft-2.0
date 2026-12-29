package net.fratob.witchery.screen;

import com.mojang.blaze3d.systems.RenderSystem;

import net.fratob.witchery.Witchery;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

// Makes screen for destillery station (Screen = what player sees - gui and arrow)
public class DestilleryStationScreen extends AbstractContainerScreen<DestilleryStationMenu> {
    private static final ResourceLocation TEXTURE =
        new ResourceLocation(Witchery.MODID, "textures/gui/destillery_station_gui.png");

    public DestilleryStationScreen(DestilleryStationMenu pMenu, Inventory pPlayerInventory, Component pTitle) {
        super(pMenu, pPlayerInventory, pTitle);
    }

    // Set coordinates of titles of station and inventory
    @Override
    protected void init() {
        super.init();
        this.inventoryLabelY = 1000;
        this.titleLabelY = 1000;
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float pPartialTick, int pMouseX, int pMouseY) {
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.setShaderTexture(0, TEXTURE);
        // Set coordinates of gui on the screen
        int x = (width - imageWidth) / 2;
        int y = (height - imageHeight) / 2;

        guiGraphics.blit(TEXTURE, x, y, 0, 0, imageWidth, imageHeight);

        renderProgressArrow(guiGraphics, x, y);
    }

    private void renderProgressArrow(GuiGraphics guiGraphics, int x, int y) {
        if(menu.isCrafting()) {
            // Draw texture TEXTURE on coords x,y - with offset horizontal and vertical (to include just the arrow) - and with width and height (to include just the arrow and its progress)
            guiGraphics.blit(TEXTURE, x + 30, y + 19, 0, 166, menu.getScaledProgress(), 39);
        }
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float delta) {
        renderBackground(guiGraphics);
        super.render(guiGraphics, mouseX, mouseY, delta);
        renderTooltip(guiGraphics, mouseX, mouseY);
    }

}
