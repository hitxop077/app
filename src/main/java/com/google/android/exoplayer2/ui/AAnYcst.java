package com.google.android.exoplayer2.ui;

import android.graphics.Typeface;
import android.view.accessibility.CaptioningManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst {
    public static final AAnYcst dUI84 = new AAnYcst(-1, p497q7.SFMiYa.QR_KEY_BLACK, 0, 0, -1, null);
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final int eszJ2B0a;
    public final int ivfTYNl;
    public final Typeface osx7Pl0E;
    public final int zDWsfFRp;

    public AAnYcst(int i10, int i11, int i12, int i13, int i14, Typeface typeface) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = i12;
        this.zDWsfFRp = i13;
        this.ivfTYNl = i14;
        this.osx7Pl0E = typeface;
    }

    public static AAnYcst aXYSYCVY(CaptioningManager.CaptionStyle captionStyle) {
        return new AAnYcst(captionStyle.foregroundColor, captionStyle.backgroundColor, 0, captionStyle.edgeType, captionStyle.edgeColor, captionStyle.getTypeface());
    }

    public static AAnYcst eLbhX59K(CaptioningManager.CaptionStyle captionStyle) {
        return new AAnYcst(captionStyle.hasForegroundColor() ? captionStyle.foregroundColor : dUI84.eszJ2B0a, captionStyle.hasBackgroundColor() ? captionStyle.backgroundColor : dUI84.aXYSYCVY, captionStyle.hasWindowColor() ? captionStyle.windowColor : dUI84.eLbhX59K, captionStyle.hasEdgeType() ? captionStyle.edgeType : dUI84.zDWsfFRp, captionStyle.hasEdgeColor() ? captionStyle.edgeColor : dUI84.ivfTYNl, captionStyle.getTypeface());
    }

    public static AAnYcst eszJ2B0a(CaptioningManager.CaptionStyle captionStyle) {
        return t3jmd7k.YcaGN.eszJ2B0a >= 21 ? eLbhX59K(captionStyle) : aXYSYCVY(captionStyle);
    }
}
