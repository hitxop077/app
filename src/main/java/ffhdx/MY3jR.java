package ffhdx;

import com.bumptech.glide.integration.webp.WebpImage;
import d14g6x.Jg4Z0Io9;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR {
    public static final wtq3v5k.GU39Hcg zDWsfFRp = wtq3v5k.GU39Hcg.osx7Pl0E("com.bumptech.glide.integration.webp.decoder.AnimatedWebpBitmapDecoder.DisableBitmap", Boolean.FALSE);
    public final hw7y7j.LNd998w aXYSYCVY;
    public final ufnph8.AAnYcst eLbhX59K;
    public final hw7y7j.AAnYcst eszJ2B0a;

    public MY3jR(hw7y7j.AAnYcst aAnYcst, hw7y7j.LNd998w lNd998w) {
        this.eszJ2B0a = aAnYcst;
        this.aXYSYCVY = lNd998w;
        this.eLbhX59K = new ufnph8.AAnYcst(lNd998w, aAnYcst);
    }

    public Jg4Z0Io9 aXYSYCVY(ByteBuffer byteBuffer, int i10, int i11, wtq3v5k.HicDZW hicDZW) {
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.get(bArr, 0, iRemaining);
        WebpImage webpImageCreate = WebpImage.create(bArr);
        HicDZW hicDZW2 = new HicDZW(this.eLbhX59K, webpImageCreate, byteBuffer, GU39Hcg.eszJ2B0a(webpImageCreate.getWidth(), webpImageCreate.getHeight(), i10, i11));
        try {
            hicDZW2.ivfTYNl();
            return pswdyn.LNd998w.ivfTYNl(hicDZW2.getNextFrame(), this.aXYSYCVY);
        } finally {
            hicDZW2.clear();
        }
    }

    public boolean eLbhX59K(InputStream inputStream, wtq3v5k.HicDZW hicDZW) {
        if (((Boolean) hicDZW.eLbhX59K(zDWsfFRp)).booleanValue()) {
            return false;
        }
        return com.bumptech.glide.integration.webp.RFQ3AA8.ivfTYNl(com.bumptech.glide.integration.webp.RFQ3AA8.aXYSYCVY(inputStream, this.eszJ2B0a));
    }

    public Jg4Z0Io9 eszJ2B0a(InputStream inputStream, int i10, int i11, wtq3v5k.HicDZW hicDZW) {
        byte[] bArrAXYSYCVY = GU39Hcg.aXYSYCVY(inputStream);
        if (bArrAXYSYCVY == null) {
            return null;
        }
        return aXYSYCVY(ByteBuffer.wrap(bArrAXYSYCVY), i10, i11, hicDZW);
    }

    public boolean zDWsfFRp(ByteBuffer byteBuffer, wtq3v5k.HicDZW hicDZW) {
        if (((Boolean) hicDZW.eLbhX59K(zDWsfFRp)).booleanValue()) {
            return false;
        }
        return com.bumptech.glide.integration.webp.RFQ3AA8.ivfTYNl(com.bumptech.glide.integration.webp.RFQ3AA8.eLbhX59K(byteBuffer));
    }
}
