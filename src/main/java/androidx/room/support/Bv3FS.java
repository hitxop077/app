package androidx.room.support;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Bv3FS implements pg42gf77.LNd998w.RFQ3AA8 {
    public final AAnYcst aXYSYCVY;
    public final pg42gf77.LNd998w.RFQ3AA8 eszJ2B0a;

    public Bv3FS(pg42gf77.LNd998w.RFQ3AA8 delegate, AAnYcst autoCloser) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(autoCloser, "autoCloser");
        this.eszJ2B0a = delegate;
        this.aXYSYCVY = autoCloser;
    }

    @Override // pg42gf77.LNd998w.RFQ3AA8
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public W7Cnq5 eszJ2B0a(pg42gf77.LNd998w.AAnYcst configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return new W7Cnq5(this.eszJ2B0a.eszJ2B0a(configuration), this.aXYSYCVY);
    }
}
