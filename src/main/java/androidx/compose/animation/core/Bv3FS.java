package androidx.compose.animation.core;

import kotlin.jvm.internal.FloatCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Bv3FS {
    public static final Lx1jI aXYSYCVY(Wg91SLQ wg91SLQ, Object obj, Object obj2, long j10, long j11, boolean z10) {
        return new Lx1jI(wg91SLQ, obj, (Gyx10a) wg91SLQ.eszJ2B0a().invoke(obj2), j10, j11, z10);
    }

    public static /* synthetic */ Lx1jI dUI84(Lx1jI lx1jI, float f10, float f11, long j10, long j11, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = ((Number) lx1jI.getValue()).floatValue();
        }
        if ((i10 & 2) != 0) {
            f11 = ((VVpVRy) lx1jI.gA0EO()).osx7Pl0E();
        }
        if ((i10 & 4) != 0) {
            j10 = lx1jI.yxejkub();
        }
        if ((i10 & 8) != 0) {
            j11 = lx1jI.q1ORKN();
        }
        if ((i10 & 16) != 0) {
            z10 = lx1jI.fk0tr();
        }
        boolean z11 = z10;
        long j12 = j11;
        return ivfTYNl(lx1jI, f10, f11, j10, j12, z11);
    }

    public static /* synthetic */ Lx1jI eLbhX59K(float f10, float f11, long j10, long j11, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f11 = 0.0f;
        }
        if ((i10 & 4) != 0) {
            j10 = Long.MIN_VALUE;
        }
        if ((i10 & 8) != 0) {
            j11 = Long.MIN_VALUE;
        }
        if ((i10 & 16) != 0) {
            z10 = false;
        }
        return eszJ2B0a(f10, f11, j10, j11, z10);
    }

    public static final Lx1jI eszJ2B0a(float f10, float f11, long j10, long j11, boolean z10) {
        return new Lx1jI(FjjWA4N.rjljd6i(FloatCompanionObject.INSTANCE), Float.valueOf(f10), NUIvmoc.eszJ2B0a(f11), j10, j11, z10);
    }

    public static final Lx1jI ivfTYNl(Lx1jI lx1jI, float f10, float f11, long j10, long j11, boolean z10) {
        return new Lx1jI(lx1jI.sMxPLer(), Float.valueOf(f10), NUIvmoc.eszJ2B0a(f11), j10, j11, z10);
    }

    public static /* synthetic */ Lx1jI oZ7qYn(Lx1jI lx1jI, Object obj, Gyx10a gyx10a, long j10, long j11, boolean z10, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = lx1jI.getValue();
        }
        if ((i10 & 2) != 0) {
            gyx10a = NUIvmoc.ivfTYNl(lx1jI.gA0EO());
        }
        if ((i10 & 4) != 0) {
            j10 = lx1jI.yxejkub();
        }
        if ((i10 & 8) != 0) {
            j11 = lx1jI.q1ORKN();
        }
        if ((i10 & 16) != 0) {
            z10 = lx1jI.fk0tr();
        }
        boolean z11 = z10;
        long j12 = j11;
        return osx7Pl0E(lx1jI, obj, gyx10a, j10, j12, z11);
    }

    public static final Lx1jI osx7Pl0E(Lx1jI lx1jI, Object obj, Gyx10a gyx10a, long j10, long j11, boolean z10) {
        return new Lx1jI(lx1jI.sMxPLer(), obj, gyx10a, j10, j11, z10);
    }

    public static final Gyx10a rjljd6i(Wg91SLQ wg91SLQ, Object obj) {
        Gyx10a gyx10a = (Gyx10a) wg91SLQ.eszJ2B0a().invoke(obj);
        gyx10a.zDWsfFRp();
        return gyx10a;
    }

    public static /* synthetic */ Lx1jI zDWsfFRp(Wg91SLQ wg91SLQ, Object obj, Object obj2, long j10, long j11, boolean z10, int i10, Object obj3) {
        if ((i10 & 8) != 0) {
            j10 = Long.MIN_VALUE;
        }
        if ((i10 & 16) != 0) {
            j11 = Long.MIN_VALUE;
        }
        if ((i10 & 32) != 0) {
            z10 = false;
        }
        return aXYSYCVY(wg91SLQ, obj, obj2, j10, j11, z10);
    }
}
