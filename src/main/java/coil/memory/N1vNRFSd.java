package coil.memory;

import android.graphics.Bitmap;
import androidx.collection.H8UuVVi;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd implements W7Cnq5 {
    public final AAnYcst aXYSYCVY;
    public final GU39Hcg eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends H8UuVVi {
        public final /* synthetic */ N1vNRFSd zPJpxWz;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(int i10, N1vNRFSd n1vNRFSd) {
            super(i10);
            this.zPJpxWz = n1vNRFSd;
        }

        @Override // androidx.collection.H8UuVVi
        /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
        public void aXYSYCVY(boolean z10, MemoryCache.Key key, MY3jR mY3jR, MY3jR mY3jR2) {
            this.zPJpxWz.eszJ2B0a.eLbhX59K(key, mY3jR.eszJ2B0a(), mY3jR.aXYSYCVY(), mY3jR.eLbhX59K());
        }

        @Override // androidx.collection.H8UuVVi
        /* JADX INFO: renamed from: uYRSwDm, reason: merged with bridge method [inline-methods] */
        public int zPJpxWz(MemoryCache.Key key, MY3jR mY3jR) {
            return mY3jR.eLbhX59K();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final Map aXYSYCVY;
        public final int eLbhX59K;
        public final Bitmap eszJ2B0a;

        public MY3jR(Bitmap bitmap, Map map, int i10) {
            this.eszJ2B0a = bitmap;
            this.aXYSYCVY = map;
            this.eLbhX59K = i10;
        }

        public final Map aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final int eLbhX59K() {
            return this.eLbhX59K;
        }

        public final Bitmap eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    public N1vNRFSd(int i10, GU39Hcg gU39Hcg) {
        this.eszJ2B0a = gU39Hcg;
        this.aXYSYCVY = new AAnYcst(i10, this);
    }

    @Override // coil.memory.W7Cnq5
    public MemoryCache.AAnYcst aXYSYCVY(MemoryCache.Key key) {
        MY3jR mY3jR = (MY3jR) this.aXYSYCVY.zDWsfFRp(key);
        if (mY3jR != null) {
            return new MemoryCache.AAnYcst(mY3jR.eszJ2B0a(), mY3jR.aXYSYCVY());
        }
        return null;
    }

    public int dUI84() {
        return this.aXYSYCVY.rjljd6i();
    }

    @Override // coil.memory.W7Cnq5
    public void eLbhX59K(MemoryCache.Key key, Bitmap bitmap, Map map) {
        int iEszJ2B0a = coil.util.MY3jR.eszJ2B0a(bitmap);
        if (iEszJ2B0a <= osx7Pl0E()) {
            this.aXYSYCVY.osx7Pl0E(key, new MY3jR(bitmap, map, iEszJ2B0a));
        } else {
            this.aXYSYCVY.dUI84(key);
            this.eszJ2B0a.eLbhX59K(key, bitmap, map, iEszJ2B0a);
        }
    }

    @Override // coil.memory.W7Cnq5
    public void eszJ2B0a(int i10) {
        if (i10 >= 40) {
            ivfTYNl();
        } else {
            if (10 > i10 || i10 >= 20) {
                return;
            }
            this.aXYSYCVY.q1ORKN(dUI84() / 2);
        }
    }

    public void ivfTYNl() {
        this.aXYSYCVY.eLbhX59K();
    }

    public int osx7Pl0E() {
        return this.aXYSYCVY.ivfTYNl();
    }
}
