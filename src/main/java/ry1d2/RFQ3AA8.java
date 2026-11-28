package ry1d2;

import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.graphics.ImageDecoder$OnPartialImageListener;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import pswdyn.Gyx10a;
import pswdyn.Jg4Z0Io9;
import pswdyn.VVpVRy;
import wtq3v5k.GU39Hcg;
import wtq3v5k.HicDZW;
import wtq3v5k.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 implements ImageDecoder$OnHeaderDecodedListener {
    public final int aXYSYCVY;
    public final JQAVH dUI84;
    public final int eLbhX59K;
    public final Jg4Z0Io9 eszJ2B0a = Jg4Z0Io9.aXYSYCVY();
    public final VVpVRy ivfTYNl;
    public final boolean osx7Pl0E;
    public final wtq3v5k.AAnYcst zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements ImageDecoder$OnPartialImageListener {
        public MY3jR() {
        }

        public boolean onPartialImage(ImageDecoder.DecodeException decodeException) {
            return false;
        }
    }

    public RFQ3AA8(int i10, int i11, HicDZW hicDZW) {
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
        this.zDWsfFRp = (wtq3v5k.AAnYcst) hicDZW.eLbhX59K(Gyx10a.osx7Pl0E);
        this.ivfTYNl = (VVpVRy) hicDZW.eLbhX59K(VVpVRy.oZ7qYn);
        GU39Hcg gU39Hcg = Gyx10a.zPJpxWz;
        this.osx7Pl0E = hicDZW.eLbhX59K(gU39Hcg) != null && ((Boolean) hicDZW.eLbhX59K(gU39Hcg)).booleanValue();
        this.dUI84 = (JQAVH) hicDZW.eLbhX59K(Gyx10a.dUI84);
    }

    public void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        if (this.eszJ2B0a.osx7Pl0E(this.aXYSYCVY, this.eLbhX59K, this.osx7Pl0E, false)) {
            imageDecoder.setAllocator(3);
        } else {
            imageDecoder.setAllocator(1);
        }
        if (this.zDWsfFRp == wtq3v5k.AAnYcst.PREFER_RGB_565) {
            imageDecoder.setMemorySizePolicy(0);
        }
        imageDecoder.setOnPartialImageListener(new MY3jR());
        Size size = imageInfo.getSize();
        int width = this.aXYSYCVY;
        if (width == Integer.MIN_VALUE) {
            width = size.getWidth();
        }
        int height = this.eLbhX59K;
        if (height == Integer.MIN_VALUE) {
            height = size.getHeight();
        }
        float fAXYSYCVY = this.ivfTYNl.aXYSYCVY(size.getWidth(), size.getHeight(), width, height);
        int iRound = Math.round(size.getWidth() * fAXYSYCVY);
        int iRound2 = Math.round(fAXYSYCVY * size.getHeight());
        if (Log.isLoggable("ImageDecoder", 2)) {
            size.getWidth();
            size.getHeight();
        }
        imageDecoder.setTargetSize(iRound, iRound2);
        JQAVH jqavh = this.dUI84;
        if (jqavh != null) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 28) {
                imageDecoder.setTargetColorSpace(ColorSpace.get((jqavh == JQAVH.DISPLAY_P3 && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB));
            } else if (i10 >= 26) {
                imageDecoder.setTargetColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
            }
        }
    }
}
