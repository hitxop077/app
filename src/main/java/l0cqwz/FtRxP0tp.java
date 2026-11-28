package l0cqwz;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import nuw20tz.BcXKTU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class FtRxP0tp {
    public int eszJ2B0a = new fshvj5bu.MY3jR().eszJ2B0a();
    public final Map aXYSYCVY = new HashMap();

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void ivfTYNl(FtRxP0tp ftRxP0tp);
    }

    public static /* synthetic */ void aXYSYCVY(FtRxP0tp ftRxP0tp, nuw20tz.B7egvu.HicDZW hicDZW) {
        nuw20tz.B7egvu.W7Cnq5 w7Cnq5Q1ORKN = ftRxP0tp.q1ORKN();
        Objects.requireNonNull(w7Cnq5Q1ORKN);
        Objects.requireNonNull(hicDZW);
        w7Cnq5Q1ORKN.zDWsfFRp(hicDZW);
    }

    public static FtRxP0tp bsO5Vo(Executor executor, nuw20tz.B7egvu.XbU7b xbU7b, nuw20tz.B7egvu.W7Cnq5 w7Cnq5, nuw20tz.B7egvu.GU39Hcg gU39Hcg, nuw20tz.B7egvu.GU39Hcg gU39Hcg2, Rect rect, Matrix matrix, int i10, int i11, int i12, boolean z10, List list) {
        wodoxfe.HicDZW.aXYSYCVY((w7Cnq5 == null) == (gU39Hcg == null), "onDiskCallback and outputFileOptions should be both null or both non-null.");
        wodoxfe.HicDZW.aXYSYCVY(!(w7Cnq5 == null), "One and only one on-disk or in-memory callback should be present.");
        HicDZW hicDZW = new HicDZW(executor, xbU7b, w7Cnq5, gU39Hcg, gU39Hcg2, rect, matrix, i10, i11, i12, z10, list);
        if (z10) {
            hicDZW.jAM6dcNA();
        }
        return hicDZW;
    }

    public static /* synthetic */ void eLbhX59K(FtRxP0tp ftRxP0tp, androidx.camera.core.LNd998w lNd998w) {
        ftRxP0tp.zPJpxWz();
        throw null;
    }

    public static /* synthetic */ void eszJ2B0a(FtRxP0tp ftRxP0tp, nuw20tz.TPlO3 tPlO3) {
        ftRxP0tp.zPJpxWz();
        if (ftRxP0tp.q1ORKN() == null) {
            throw new IllegalStateException("One and only one callback is allowed.");
        }
        nuw20tz.B7egvu.W7Cnq5 w7Cnq5Q1ORKN = ftRxP0tp.q1ORKN();
        Objects.requireNonNull(w7Cnq5Q1ORKN);
        w7Cnq5Q1ORKN.ivfTYNl(tPlO3);
    }

    public static /* synthetic */ void ivfTYNl(FtRxP0tp ftRxP0tp, int i10) {
        if (ftRxP0tp.q1ORKN() != null) {
            ftRxP0tp.q1ORKN().eszJ2B0a(i10);
        } else {
            ftRxP0tp.zPJpxWz();
        }
    }

    public static /* synthetic */ void zDWsfFRp(FtRxP0tp ftRxP0tp, Bitmap bitmap) {
        if (ftRxP0tp.q1ORKN() != null) {
            ftRxP0tp.q1ORKN().eLbhX59K(bitmap);
        } else {
            ftRxP0tp.zPJpxWz();
        }
    }

    public void c1pvtY(final nuw20tz.TPlO3 tPlO3) {
        dUI84().execute(new Runnable() { // from class: l0cqwz.Q5YIo
            @Override // java.lang.Runnable
            public final void run() {
                FtRxP0tp.eszJ2B0a(this.njNibPNp, tPlO3);
            }
        });
    }

    public abstract Executor dUI84();

    public void eImdmIyv(final Bitmap bitmap) {
        dUI84().execute(new Runnable() { // from class: l0cqwz.IJQvNt
            @Override // java.lang.Runnable
            public final void run() {
                FtRxP0tp.zDWsfFRp(this.njNibPNp, bitmap);
            }
        });
    }

    public void eTQUrp(final nuw20tz.B7egvu.HicDZW hicDZW) {
        dUI84().execute(new Runnable() { // from class: l0cqwz.D4KLUvX
            @Override // java.lang.Runnable
            public final void run() {
                FtRxP0tp.aXYSYCVY(this.njNibPNp, hicDZW);
            }
        });
    }

    public void jAM6dcNA() {
        Map map = this.aXYSYCVY;
        Boolean bool = Boolean.FALSE;
        map.put(32, bool);
        this.aXYSYCVY.put(256, bool);
    }

    public void mK94T(final androidx.camera.core.LNd998w lNd998w) {
        dUI84().execute(new Runnable() { // from class: l0cqwz.CuakH3s9
            @Override // java.lang.Runnable
            public final void run() {
                FtRxP0tp.eLbhX59K(this.njNibPNp, lNd998w);
            }
        });
    }

    public abstract Matrix mTWLV();

    public void n84TFkA9(int i10, boolean z10) {
        if (this.aXYSYCVY.containsKey(Integer.valueOf(i10))) {
            this.aXYSYCVY.put(Integer.valueOf(i10), Boolean.valueOf(z10));
        } else {
            BcXKTU.eLbhX59K("TakePictureRequest", "The format is not supported in simultaneous capture");
        }
    }

    public abstract int oZ7qYn();

    public boolean osx7Pl0E() {
        irvr1b.LksRT6.aXYSYCVY();
        int i10 = this.eszJ2B0a;
        if (i10 <= 0) {
            return false;
        }
        this.eszJ2B0a = i10 - 1;
        return true;
    }

    public abstract boolean oyaOvpOs();

    public abstract nuw20tz.B7egvu.W7Cnq5 q1ORKN();

    public abstract int qLLw0g();

    public abstract List rJCQt16();

    public abstract Rect rjljd6i();

    public boolean rtsRj() {
        Iterator it2 = this.aXYSYCVY.entrySet().iterator();
        while (it2.hasNext()) {
            if (!((Boolean) ((Map.Entry) it2.next()).getValue()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public void sMxPLer(final int i10) {
        dUI84().execute(new Runnable() { // from class: l0cqwz.KpPYc30
            @Override // java.lang.Runnable
            public final void run() {
                FtRxP0tp.ivfTYNl(this.njNibPNp, i10);
            }
        });
    }

    public abstract nuw20tz.B7egvu.GU39Hcg uTIfLNK0();

    public abstract int uYRSwDm();

    public abstract nuw20tz.B7egvu.GU39Hcg yxejkub();

    public abstract nuw20tz.B7egvu.XbU7b zPJpxWz();
}
