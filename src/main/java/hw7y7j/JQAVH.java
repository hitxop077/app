package hw7y7j;

import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class JQAVH implements LNd998w {
    public static final Bitmap.Config qLLw0g = Bitmap.Config.ARGB_8888;
    public final Set aXYSYCVY;
    public int dUI84;
    public final long eLbhX59K;
    public final Lx1jI eszJ2B0a;
    public long ivfTYNl;
    public int oZ7qYn;
    public long osx7Pl0E;
    public int rjljd6i;
    public final MY3jR zDWsfFRp;
    public int zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface MY3jR {
        void aXYSYCVY(Bitmap bitmap);

        void eszJ2B0a(Bitmap bitmap);
    }

    public JQAVH(long j10, Lx1jI lx1jI, Set set) {
        this.eLbhX59K = j10;
        this.ivfTYNl = j10;
        this.eszJ2B0a = lx1jI;
        this.aXYSYCVY = set;
        this.zDWsfFRp = new AAnYcst();
    }

    public static Bitmap dUI84(int i10, int i11, Bitmap.Config config) {
        if (config == null) {
            config = qLLw0g;
        }
        return Bitmap.createBitmap(i10, i11, config);
    }

    public static void mTWLV(Bitmap bitmap) {
        bitmap.setHasAlpha(true);
        yxejkub(bitmap);
    }

    public static void osx7Pl0E(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE) {
            throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
        }
    }

    public static Lx1jI q1ORKN() {
        return new VVpVRy();
    }

    public static Set qLLw0g() {
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        int i10 = Build.VERSION.SDK_INT;
        hashSet.add(null);
        if (i10 >= 26) {
            hashSet.remove(Bitmap.Config.HARDWARE);
        }
        return Collections.unmodifiableSet(hashSet);
    }

    public static void yxejkub(Bitmap bitmap) {
        bitmap.setPremultiplied(true);
    }

    @Override // hw7y7j.LNd998w
    public void aXYSYCVY() {
        Log.isLoggable("LruBitmapPool", 3);
        rJCQt16(0L);
    }

    @Override // hw7y7j.LNd998w
    public synchronized void eLbhX59K(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable() && this.eszJ2B0a.aXYSYCVY(bitmap) <= this.ivfTYNl && this.aXYSYCVY.contains(bitmap.getConfig())) {
                int iAXYSYCVY = this.eszJ2B0a.aXYSYCVY(bitmap);
                this.eszJ2B0a.eLbhX59K(bitmap);
                this.zDWsfFRp.eszJ2B0a(bitmap);
                this.rjljd6i++;
                this.osx7Pl0E += (long) iAXYSYCVY;
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    this.eszJ2B0a.ivfTYNl(bitmap);
                }
                oZ7qYn();
                zPJpxWz();
                return;
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                this.eszJ2B0a.ivfTYNl(bitmap);
                bitmap.isMutable();
                this.aXYSYCVY.contains(bitmap.getConfig());
            }
            bitmap.recycle();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // hw7y7j.LNd998w
    public void eszJ2B0a(int i10) {
        Log.isLoggable("LruBitmapPool", 3);
        if (i10 >= 40 || i10 >= 20) {
            aXYSYCVY();
        } else if (i10 >= 20 || i10 == 15) {
            rJCQt16(uYRSwDm() / 2);
        }
    }

    @Override // hw7y7j.LNd998w
    public Bitmap ivfTYNl(int i10, int i11, Bitmap.Config config) {
        Bitmap bitmapUTIfLNK0 = uTIfLNK0(i10, i11, config);
        return bitmapUTIfLNK0 == null ? dUI84(i10, i11, config) : bitmapUTIfLNK0;
    }

    public final void oZ7qYn() {
        if (Log.isLoggable("LruBitmapPool", 2)) {
            rjljd6i();
        }
    }

    public final synchronized void rJCQt16(long j10) {
        while (this.osx7Pl0E > j10) {
            try {
                Bitmap bitmapRemoveLast = this.eszJ2B0a.removeLast();
                if (bitmapRemoveLast == null) {
                    if (Log.isLoggable("LruBitmapPool", 5)) {
                        rjljd6i();
                    }
                    this.osx7Pl0E = 0L;
                    return;
                } else {
                    this.zDWsfFRp.aXYSYCVY(bitmapRemoveLast);
                    this.osx7Pl0E -= (long) this.eszJ2B0a.aXYSYCVY(bitmapRemoveLast);
                    this.zPJpxWz++;
                    if (Log.isLoggable("LruBitmapPool", 3)) {
                        this.eszJ2B0a.ivfTYNl(bitmapRemoveLast);
                    }
                    oZ7qYn();
                    bitmapRemoveLast.recycle();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void rjljd6i() {
        Objects.toString(this.eszJ2B0a);
    }

    public final synchronized Bitmap uTIfLNK0(int i10, int i11, Bitmap.Config config) {
        Bitmap bitmapZDWsfFRp;
        try {
            osx7Pl0E(config);
            bitmapZDWsfFRp = this.eszJ2B0a.zDWsfFRp(i10, i11, config != null ? config : qLLw0g);
            if (bitmapZDWsfFRp == null) {
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    this.eszJ2B0a.eszJ2B0a(i10, i11, config);
                }
                this.oZ7qYn++;
            } else {
                this.dUI84++;
                this.osx7Pl0E -= (long) this.eszJ2B0a.aXYSYCVY(bitmapZDWsfFRp);
                this.zDWsfFRp.aXYSYCVY(bitmapZDWsfFRp);
                mTWLV(bitmapZDWsfFRp);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                this.eszJ2B0a.eszJ2B0a(i10, i11, config);
            }
            oZ7qYn();
        } catch (Throwable th2) {
            throw th2;
        }
        return bitmapZDWsfFRp;
    }

    public long uYRSwDm() {
        return this.ivfTYNl;
    }

    @Override // hw7y7j.LNd998w
    public Bitmap zDWsfFRp(int i10, int i11, Bitmap.Config config) {
        Bitmap bitmapUTIfLNK0 = uTIfLNK0(i10, i11, config);
        if (bitmapUTIfLNK0 == null) {
            return dUI84(i10, i11, config);
        }
        bitmapUTIfLNK0.eraseColor(0);
        return bitmapUTIfLNK0;
    }

    public final void zPJpxWz() {
        rJCQt16(this.ivfTYNl);
    }

    public JQAVH(long j10) {
        this(j10, q1ORKN(), qLLw0g());
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements MY3jR {
        @Override // hw7y7j.JQAVH.MY3jR
        public void aXYSYCVY(Bitmap bitmap) {
        }

        @Override // hw7y7j.JQAVH.MY3jR
        public void eszJ2B0a(Bitmap bitmap) {
        }
    }
}
