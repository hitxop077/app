package soch7u;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.bumptech.glide.load.ImageHeaderParser;
import d14g6x.Jg4Z0Io9;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GU39Hcg {
    public final hw7y7j.AAnYcst aXYSYCVY;
    public final List eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements wtq3v5k.Lx1jI {
        public final GU39Hcg eszJ2B0a;

        public AAnYcst(GU39Hcg gU39Hcg) {
            this.eszJ2B0a = gU39Hcg;
        }

        @Override // wtq3v5k.Lx1jI
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public Jg4Z0Io9 aXYSYCVY(ByteBuffer byteBuffer, int i10, int i11, wtq3v5k.HicDZW hicDZW) {
            return this.eszJ2B0a.aXYSYCVY(ImageDecoder.createSource(byteBuffer), i10, i11, hicDZW);
        }

        @Override // wtq3v5k.Lx1jI
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public boolean eszJ2B0a(ByteBuffer byteBuffer, wtq3v5k.HicDZW hicDZW) {
            return this.eszJ2B0a.zDWsfFRp(byteBuffer);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class MY3jR implements Jg4Z0Io9 {
        public final AnimatedImageDrawable njNibPNp;

        public MY3jR(AnimatedImageDrawable animatedImageDrawable) {
            this.njNibPNp = animatedImageDrawable;
        }

        @Override // d14g6x.Jg4Z0Io9
        public int aXYSYCVY() {
            return this.njNibPNp.getIntrinsicWidth() * this.njNibPNp.getIntrinsicHeight() * wjvz9nzo.Bv3FS.zPJpxWz(Bitmap.Config.ARGB_8888) * 2;
        }

        @Override // d14g6x.Jg4Z0Io9
        public Class eLbhX59K() {
            return Drawable.class;
        }

        @Override // d14g6x.Jg4Z0Io9
        public void eszJ2B0a() {
            this.njNibPNp.stop();
            this.njNibPNp.clearAnimationCallbacks();
        }

        @Override // d14g6x.Jg4Z0Io9
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public AnimatedImageDrawable get() {
            return this.njNibPNp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements wtq3v5k.Lx1jI {
        public final GU39Hcg eszJ2B0a;

        public RFQ3AA8(GU39Hcg gU39Hcg) {
            this.eszJ2B0a = gU39Hcg;
        }

        @Override // wtq3v5k.Lx1jI
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public Jg4Z0Io9 aXYSYCVY(InputStream inputStream, int i10, int i11, wtq3v5k.HicDZW hicDZW) {
            return this.eszJ2B0a.aXYSYCVY(ImageDecoder.createSource(wjvz9nzo.MY3jR.aXYSYCVY(inputStream)), i10, i11, hicDZW);
        }

        @Override // wtq3v5k.Lx1jI
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public boolean eszJ2B0a(InputStream inputStream, wtq3v5k.HicDZW hicDZW) {
            return this.eszJ2B0a.eLbhX59K(inputStream);
        }
    }

    public GU39Hcg(List list, hw7y7j.AAnYcst aAnYcst) {
        this.eszJ2B0a = list;
        this.aXYSYCVY = aAnYcst;
    }

    public static wtq3v5k.Lx1jI eszJ2B0a(List list, hw7y7j.AAnYcst aAnYcst) {
        return new AAnYcst(new GU39Hcg(list, aAnYcst));
    }

    public static wtq3v5k.Lx1jI osx7Pl0E(List list, hw7y7j.AAnYcst aAnYcst) {
        return new RFQ3AA8(new GU39Hcg(list, aAnYcst));
    }

    public Jg4Z0Io9 aXYSYCVY(ImageDecoder.Source source, int i10, int i11, wtq3v5k.HicDZW hicDZW) throws IOException {
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source, new ry1d2.RFQ3AA8(i10, i11, hicDZW));
        if (soch7u.AAnYcst.eszJ2B0a(drawableDecodeDrawable)) {
            return new MY3jR(soch7u.RFQ3AA8.eszJ2B0a(drawableDecodeDrawable));
        }
        throw new IOException("Received unexpected drawable type for animated image, failing: " + drawableDecodeDrawable);
    }

    public boolean eLbhX59K(InputStream inputStream) {
        return ivfTYNl(com.bumptech.glide.load.MY3jR.osx7Pl0E(this.eszJ2B0a, inputStream, this.aXYSYCVY));
    }

    public final boolean ivfTYNl(ImageHeaderParser.ImageType imageType) {
        if (imageType != ImageHeaderParser.ImageType.ANIMATED_WEBP) {
            return Build.VERSION.SDK_INT >= 31 && imageType == ImageHeaderParser.ImageType.ANIMATED_AVIF;
        }
        return true;
    }

    public boolean zDWsfFRp(ByteBuffer byteBuffer) {
        return ivfTYNl(com.bumptech.glide.load.MY3jR.dUI84(this.eszJ2B0a, byteBuffer));
    }
}
