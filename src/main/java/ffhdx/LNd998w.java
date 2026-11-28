package ffhdx;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.integration.webp.WebpImage;
import d14g6x.Jg4Z0Io9;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class LNd998w implements wtq3v5k.Lx1jI {
    public static final wtq3v5k.GU39Hcg zDWsfFRp = wtq3v5k.GU39Hcg.osx7Pl0E("com.bumptech.glide.integration.webp.decoder.ByteBufferWebpDecoder.DisableAnimation", Boolean.FALSE);
    public final hw7y7j.LNd998w aXYSYCVY;
    public final ufnph8.AAnYcst eLbhX59K;
    public final Context eszJ2B0a;

    public LNd998w(Context context, hw7y7j.AAnYcst aAnYcst, hw7y7j.LNd998w lNd998w) {
        this.eszJ2B0a = context.getApplicationContext();
        this.aXYSYCVY = lNd998w;
        this.eLbhX59K = new ufnph8.AAnYcst(lNd998w, aAnYcst);
    }

    @Override // wtq3v5k.Lx1jI
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public Jg4Z0Io9 aXYSYCVY(ByteBuffer byteBuffer, int i10, int i11, wtq3v5k.HicDZW hicDZW) {
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.get(bArr, 0, iRemaining);
        WebpImage webpImageCreate = WebpImage.create(bArr);
        HicDZW hicDZW2 = new HicDZW(this.eLbhX59K, webpImageCreate, byteBuffer, GU39Hcg.eszJ2B0a(webpImageCreate.getWidth(), webpImageCreate.getHeight(), i10, i11), (SFMiYa) hicDZW.eLbhX59K(U080F.rtsRj));
        hicDZW2.ivfTYNl();
        Bitmap nextFrame = hicDZW2.getNextFrame();
        if (nextFrame == null) {
            return null;
        }
        return new Bv3FS(new Lx1jI(this.eszJ2B0a, hicDZW2, this.aXYSYCVY, ry1d2.N1vNRFSd.eLbhX59K(), i10, i11, nextFrame));
    }

    @Override // wtq3v5k.Lx1jI
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public boolean eszJ2B0a(ByteBuffer byteBuffer, wtq3v5k.HicDZW hicDZW) {
        if (((Boolean) hicDZW.eLbhX59K(zDWsfFRp)).booleanValue()) {
            return false;
        }
        return com.bumptech.glide.integration.webp.RFQ3AA8.ivfTYNl(com.bumptech.glide.integration.webp.RFQ3AA8.eLbhX59K(byteBuffer));
    }
}
