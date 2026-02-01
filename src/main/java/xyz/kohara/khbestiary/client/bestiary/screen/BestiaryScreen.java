package xyz.kohara.khbestiary.client.bestiary.screen;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.ObjectSelectionList;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xyz.kohara.khbestiary.KHBestiary;

public class BestiaryScreen extends Screen {

    private final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(KHBestiary.MOD_ID, "textures/gui/bestiary.png");
    private EntryList entryList;

    public BestiaryScreen() {
        super(Component.literal("Bestiary"));
    }

    @Override
    protected void init() {

        this.entryList = new EntryList((this.width - 295) / 2,  (this.height - 180) / 2, 90, 80);
        this.addWidget(this.entryList);
    }

    @Override
    public void render(@NotNull GuiGraphics pGuiGraphics, int pMouseX, int pMouseY, float pPartialTick) {
        // Dark background
        this.renderBackground(pGuiGraphics);

        // Title
        pGuiGraphics.drawCenteredString(this.font, this.title, this.width / 2, 40, 16777215);

        // Book texture
        int x = (this.width - 295) / 2;
        int y = (this.height - 180) / 2;
        pGuiGraphics.blit(
                TEXTURE,
                x, y,
                0, 0,
                295, 180,
                512, 512
        );

        // Render the list
        if (this.entryList != null) {
            this.entryList.render(pGuiGraphics, pMouseX, pMouseY, pPartialTick);
        }

        super.render(pGuiGraphics, pMouseX, pMouseY, pPartialTick);
    }

    @OnlyIn(Dist.CLIENT)
    class EntryList extends ObjectSelectionList<EntryList.Entry> {

        public EntryList(int x, int y, int width, int height) {
            super(BestiaryScreen.this.minecraft, width, height, y, y + height, 25);
            this.setLeftPos(x + 50);
            this.setRenderBackground(false);

            // Add temp entries, i'll populate the list properly later
            this.addEntry(new Entry("Zombie"));
            this.addEntry(new Entry("Creeper"));
            this.addEntry(new Entry("Skeleton"));
            this.addEntry(new Entry("Enderman"));
            this.addEntry(new Entry("Blaze"));
            this.addEntry(new Entry("Spider"));
            this.addEntry(new Entry("Witch"));
        }

        public void setSelected(@Nullable BestiaryScreen.EntryList.Entry entry) {
            super.setSelected(entry);
            if (entry != null) {
            }
        }

        @OnlyIn(Dist.CLIENT)
        class Entry extends ObjectSelectionList.Entry<Entry> {
            final String line;

            Entry(String line) {
                this.line = line;
            }

            @Override
            public void render(GuiGraphics guiGraphics, int index, int top, int left, int width, int height, int mouseX, int mouseY, boolean hovering, float partialTick) {
                guiGraphics.drawString(BestiaryScreen.this.font, this.line, width + 2, height + 2, 0xFFFFFF);
            }

            @Override
            public @NotNull Component getNarration() {
                return Component.literal(this.line);
            }

            public boolean mouseClicked(double x, double y, int mouseButton) {
                if (mouseButton == 0) {
                    EntryList.this.setSelected(this);
                    return true;
                } else {
                    return false;
                }
            }
        }

    }
}
