package ufnph8;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;
import wjvz9nzo.Bv3FS;
import wtq3v5k.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR implements Lx1jI {
    public final List aXYSYCVY;
    public final AAnYcst eLbhX59K;
    public final Context eszJ2B0a;
    public final ufnph8.AAnYcst ivfTYNl;
    public final C2282MY3jR zDWsfFRp;
    public static final C2282MY3jR osx7Pl0E = new C2282MY3jR();
    public static final AAnYcst dUI84 = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public final Queue eszJ2B0a = Bv3FS.dUI84(0);

        public synchronized void aXYSYCVY(qxcom4.LNd998w lNd998w) {
            lNd998w.eszJ2B0a();
            this.eszJ2B0a.offer(lNd998w);
        }

        public synchronized qxcom4.LNd998w eszJ2B0a(ByteBuffer byteBuffer) {
            qxcom4.LNd998w lNd998w;
            try {
                lNd998w = (qxcom4.LNd998w) this.eszJ2B0a.poll();
                if (lNd998w == null) {
                    lNd998w = new qxcom4.LNd998w();
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return lNd998w.mTWLV(byteBuffer);
        }
    }

    /* JADX INFO: renamed from: ufnph8.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C2282MY3jR {
        public qxcom4.MY3jR eszJ2B0a(qxcom4.MY3jR.InterfaceC2212MY3jR interfaceC2212MY3jR, qxcom4.RFQ3AA8 rfq3aa8, ByteBuffer byteBuffer, int i10) {
            return new qxcom4.N1vNRFSd(interfaceC2212MY3jR, rfq3aa8, byteBuffer, i10);
        }
    }

    public MY3jR(Context context, List list, hw7y7j.LNd998w lNd998w, hw7y7j.AAnYcst aAnYcst) {
        this(context, list, lNd998w, aAnYcst, dUI84, osx7Pl0E);
    }

    public static int ivfTYNl(qxcom4.RFQ3AA8 rfq3aa8, int i10, int i11) {
        int iMin = Math.min(rfq3aa8.eszJ2B0a() / i11, rfq3aa8.zDWsfFRp() / i10);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
            rfq3aa8.zDWsfFRp();
            rfq3aa8.eszJ2B0a();
        }
        return iMax;
    }

    public final LNd998w eLbhX59K(ByteBuffer byteBuffer, int i10, int i11, qxcom4.LNd998w lNd998w, wtq3v5k.HicDZW hicDZW) {
        long jAXYSYCVY = wjvz9nzo.W7Cnq5.aXYSYCVY();
        try {
            qxcom4.RFQ3AA8 rfq3aa8ELbhX59K = lNd998w.eLbhX59K();
            if (rfq3aa8ELbhX59K.aXYSYCVY() > 0 && rfq3aa8ELbhX59K.eLbhX59K() == 0) {
                Bitmap.Config config = hicDZW.eLbhX59K(GU39Hcg.eszJ2B0a) == wtq3v5k.AAnYcst.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                qxcom4.MY3jR mY3jREszJ2B0a = this.zDWsfFRp.eszJ2B0a(this.ivfTYNl, rfq3aa8ELbhX59K, byteBuffer, ivfTYNl(rfq3aa8ELbhX59K, i10, i11));
                mY3jREszJ2B0a.eszJ2B0a(config);
                mY3jREszJ2B0a.ivfTYNl();
                Bitmap nextFrame = mY3jREszJ2B0a.getNextFrame();
                if (nextFrame == null) {
                    return null;
                }
                return new LNd998w(new RFQ3AA8(this.eszJ2B0a, mY3jREszJ2B0a, ry1d2.N1vNRFSd.eLbhX59K(), i10, i11, nextFrame));
            }
            return null;
        } finally {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                wjvz9nzo.W7Cnq5.eszJ2B0a(jAXYSYCVY);
            }
        }
    }

    @Override // wtq3v5k.Lx1jI
    /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
    public boolean eszJ2B0a(ByteBuffer byteBuffer, wtq3v5k.HicDZW hicDZW) {
        return !((Boolean) hicDZW.eLbhX59K(GU39Hcg.aXYSYCVY)).booleanValue() && com.bumptech.glide.load.MY3jR.dUI84(this.aXYSYCVY, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }

    @Override // wtq3v5k.Lx1jI
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public LNd998w aXYSYCVY(ByteBuffer byteBuffer, int i10, int i11, wtq3v5k.HicDZW hicDZW) {
        qxcom4.LNd998w lNd998wEszJ2B0a = this.eLbhX59K.eszJ2B0a(byteBuffer);
        try {
            return eLbhX59K(byteBuffer, i10, i11, lNd998wEszJ2B0a, hicDZW);
        } finally {
            this.eLbhX59K.aXYSYCVY(lNd998wEszJ2B0a);
        }
    }

    public MY3jR(Context context, List list, hw7y7j.LNd998w lNd998w, hw7y7j.AAnYcst aAnYcst, AAnYcst aAnYcst2, C2282MY3jR c2282MY3jR) {
        this.eszJ2B0a = context.getApplicationContext();
        this.aXYSYCVY = list;
        this.zDWsfFRp = c2282MY3jR;
        this.ivfTYNl = new ufnph8.AAnYcst(lNd998w, aAnYcst);
        this.eLbhX59K = aAnYcst2;
    }
}
