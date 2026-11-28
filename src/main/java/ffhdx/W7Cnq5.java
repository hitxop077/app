package ffhdx;

import d14g6x.Jg4Z0Io9;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class W7Cnq5 implements wtq3v5k.Lx1jI {
    public static final wtq3v5k.GU39Hcg eLbhX59K = wtq3v5k.GU39Hcg.osx7Pl0E("com.bumptech.glide.integration.webp.decoder.StreamWebpDecoder.DisableAnimation", Boolean.FALSE);
    public final hw7y7j.AAnYcst aXYSYCVY;
    public final wtq3v5k.Lx1jI eszJ2B0a;

    public W7Cnq5(wtq3v5k.Lx1jI lx1jI, hw7y7j.AAnYcst aAnYcst) {
        this.eszJ2B0a = lx1jI;
        this.aXYSYCVY = aAnYcst;
    }

    @Override // wtq3v5k.Lx1jI
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public Jg4Z0Io9 aXYSYCVY(InputStream inputStream, int i10, int i11, wtq3v5k.HicDZW hicDZW) {
        byte[] bArrAXYSYCVY = GU39Hcg.aXYSYCVY(inputStream);
        if (bArrAXYSYCVY == null) {
            return null;
        }
        return this.eszJ2B0a.aXYSYCVY(ByteBuffer.wrap(bArrAXYSYCVY), i10, i11, hicDZW);
    }

    @Override // wtq3v5k.Lx1jI
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public boolean eszJ2B0a(InputStream inputStream, wtq3v5k.HicDZW hicDZW) {
        if (((Boolean) hicDZW.eLbhX59K(eLbhX59K)).booleanValue()) {
            return false;
        }
        return com.bumptech.glide.integration.webp.RFQ3AA8.ivfTYNl(com.bumptech.glide.integration.webp.RFQ3AA8.aXYSYCVY(inputStream, this.aXYSYCVY));
    }
}
