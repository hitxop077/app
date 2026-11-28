package seuo101j;

import android.graphics.Rect;
import android.util.Size;
import irvr1b.RkdvoZ;
import java.util.UUID;
import nhyo99.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class XbU7b {
    public static XbU7b oZ7qYn(int i10, int i11, Rect rect, Size size, int i12, boolean z10) {
        return rjljd6i(i10, i11, rect, size, i12, z10, false);
    }

    public static XbU7b rjljd6i(int i10, int i11, Rect rect, Size size, int i12, boolean z10, boolean z11) {
        return new AAnYcst(UUID.randomUUID(), i10, i11, rect, size, i12, z10, z11);
    }

    public static XbU7b zPJpxWz(UjGBKKw ujGBKKw) {
        return oZ7qYn(ujGBKKw.oyaOvpOs(), ujGBKKw.mTWLV(), ujGBKKw.uYRSwDm(), RkdvoZ.osx7Pl0E(ujGBKKw.uYRSwDm(), ujGBKKw.rJCQt16()), ujGBKKw.rJCQt16(), ujGBKKw.sMxPLer());
    }

    public abstract int aXYSYCVY();

    public abstract boolean dUI84();

    public abstract int eLbhX59K();

    public abstract Rect eszJ2B0a();

    public abstract int ivfTYNl();

    public abstract UUID osx7Pl0E();

    public abstract boolean qLLw0g();

    public abstract Size zDWsfFRp();
}
