package androidx.compose.foundation.lazy.grid;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class XR9Xco implements androidx.compose.foundation.lazy.layout.AliKj1I {
    public final androidx.compose.foundation.lazy.layout.RkdvoZ aXYSYCVY;
    public final int eLbhX59K;
    public final Bv3FS eszJ2B0a;

    public XR9Xco(Bv3FS bv3FS, androidx.compose.foundation.lazy.layout.RkdvoZ rkdvoZ, int i10) {
        this.eszJ2B0a = bv3FS;
        this.aXYSYCVY = rkdvoZ;
        this.eLbhX59K = i10;
    }

    public abstract Jg4Z0Io9 aXYSYCVY(int i10, Object obj, Object obj2, int i11, int i12, List list, long j10, int i13, int i14);

    @Override // androidx.compose.foundation.lazy.layout.AliKj1I
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public Jg4Z0Io9 eszJ2B0a(int i10, int i11, int i12, long j10) {
        return zDWsfFRp(i10, j10, i11, i12, this.eLbhX59K);
    }

    public final androidx.compose.foundation.lazy.layout.H8UuVVi ivfTYNl() {
        return this.eszJ2B0a.eszJ2B0a();
    }

    public final Jg4Z0Io9 zDWsfFRp(int i10, long j10, int i11, int i12, int i13) {
        int iUTIfLNK0;
        Object key = this.eszJ2B0a.getKey(i10);
        Object contentType = this.eszJ2B0a.getContentType(i10);
        List listYiLiUsMh = this.aXYSYCVY.yiLiUsMh(i10, j10);
        if (fxz8mb.AAnYcst.zPJpxWz(j10)) {
            iUTIfLNK0 = fxz8mb.AAnYcst.uYRSwDm(j10);
        } else {
            if (!fxz8mb.AAnYcst.rjljd6i(j10)) {
                throw new IllegalArgumentException("does not have fixed height");
            }
            iUTIfLNK0 = fxz8mb.AAnYcst.uTIfLNK0(j10);
        }
        return aXYSYCVY(i10, key, contentType, iUTIfLNK0, i13, listYiLiUsMh, j10, i11, i12);
    }
}
