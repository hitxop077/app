package com.bumptech.glide.integration.webp;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MY3jR {
    public final int aXYSYCVY;
    public final boolean dUI84;
    public final int eLbhX59K;
    public final int eszJ2B0a;
    public final int ivfTYNl;
    public final boolean oZ7qYn;
    public final int osx7Pl0E;
    public final int zDWsfFRp;

    public MY3jR(int i10, WebpFrame webpFrame) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = webpFrame.getXOffest();
        this.eLbhX59K = webpFrame.getYOffest();
        this.zDWsfFRp = webpFrame.getWidth();
        this.ivfTYNl = webpFrame.getHeight();
        this.osx7Pl0E = webpFrame.getDurationMs();
        this.dUI84 = webpFrame.isBlendWithPreviousFrame();
        this.oZ7qYn = webpFrame.shouldDisposeToBackgroundColor();
    }

    public String toString() {
        return "frameNumber=" + this.eszJ2B0a + ", xOffset=" + this.aXYSYCVY + ", yOffset=" + this.eLbhX59K + ", width=" + this.zDWsfFRp + ", height=" + this.ivfTYNl + ", duration=" + this.osx7Pl0E + ", blendPreviousFrame=" + this.dUI84 + ", disposeBackgroundColor=" + this.oZ7qYn;
    }
}
