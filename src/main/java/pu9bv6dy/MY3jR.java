package pu9bv6dy;

import android.graphics.Bitmap;
import d14g6x.Jg4Z0Io9;
import java.io.ByteArrayOutputStream;
import wtq3v5k.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR implements N1vNRFSd {
    public final int aXYSYCVY;
    public final Bitmap.CompressFormat eszJ2B0a;

    public MY3jR() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    @Override // pu9bv6dy.N1vNRFSd
    public Jg4Z0Io9 eszJ2B0a(Jg4Z0Io9 jg4Z0Io9, HicDZW hicDZW) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ((Bitmap) jg4Z0Io9.get()).compress(this.eszJ2B0a, this.aXYSYCVY, byteArrayOutputStream);
        jg4Z0Io9.eszJ2B0a();
        return new etf31al1.AAnYcst(byteArrayOutputStream.toByteArray());
    }

    public MY3jR(Bitmap.CompressFormat compressFormat, int i10) {
        this.eszJ2B0a = compressFormat;
        this.aXYSYCVY = i10;
    }
}
