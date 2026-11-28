package kotlinx.coroutines.channels;

import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.SvaBAkIt;
import p257ib.ItX6BnZf;
import p257ib.RkdvoZ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Bv3FS extends ItX6BnZf {
    public final /* synthetic */ AtomicReferenceArray fdmP9GD;
    public final N1vNRFSd xINpNt2d;

    public Bv3FS(long j10, Bv3FS bv3FS, N1vNRFSd n1vNRFSd, int i10) {
        super(j10, bv3FS, i10);
        this.xINpNt2d = n1vNRFSd;
        this.fdmP9GD = new AtomicReferenceArray(XbU7b.aXYSYCVY * 2);
    }

    public final boolean bsO5Vo(int i10, Object obj, Object obj2) {
        return p738ya.RFQ3AA8.eszJ2B0a(mK94T(), (i10 * 2) + 1, obj, obj2);
    }

    public final Object c1pvtY(int i10, Object obj) {
        return mK94T().getAndSet((i10 * 2) + 1, obj);
    }

    public final N1vNRFSd eImdmIyv() {
        N1vNRFSd n1vNRFSd = this.xINpNt2d;
        Intrinsics.checkNotNull(n1vNRFSd);
        return n1vNRFSd;
    }

    public final Object eTQUrp(int i10) {
        return mK94T().get(i10 * 2);
    }

    public final void fk0tr(int i10, Object obj) {
        mK94T().set((i10 * 2) + 1, obj);
    }

    public final void gA0EO(int i10, Object obj) {
        mK94T().set(i10 * 2, obj);
    }

    @Override // p257ib.ItX6BnZf
    public int jAM6dcNA() {
        return XbU7b.aXYSYCVY;
    }

    public final Object jdF33N(int i10) {
        Object objETQUrp = eTQUrp(i10);
        sMxPLer(i10);
        return objETQUrp;
    }

    public final /* synthetic */ AtomicReferenceArray mK94T() {
        return this.fdmP9GD;
    }

    public final Object nyeBEo(int i10) {
        return mK94T().get((i10 * 2) + 1);
    }

    @Override // p257ib.ItX6BnZf
    public void rtsRj(int i10, Throwable th2, CoroutineContext coroutineContext) {
        Function1 function1;
        Function1 function2;
        int i11 = XbU7b.aXYSYCVY;
        boolean z10 = i10 >= i11;
        if (z10) {
            i10 -= i11;
        }
        Object objETQUrp = eTQUrp(i10);
        while (true) {
            Object objNyeBEo = nyeBEo(i10);
            if ((objNyeBEo instanceof SvaBAkIt) || (objNyeBEo instanceof LksRT6)) {
                if (bsO5Vo(i10, objNyeBEo, z10 ? XbU7b.zPJpxWz : XbU7b.qLLw0g)) {
                    sMxPLer(i10);
                    wtGiK9b(i10, !z10);
                    if (!z10 || (function1 = eImdmIyv().vo5p9AUA) == null) {
                        return;
                    }
                    RkdvoZ.eszJ2B0a(function1, objETQUrp, coroutineContext);
                    return;
                }
            } else {
                if (objNyeBEo == XbU7b.zPJpxWz || objNyeBEo == XbU7b.qLLw0g) {
                    break;
                }
                if (objNyeBEo != XbU7b.dUI84 && objNyeBEo != XbU7b.osx7Pl0E) {
                    if (objNyeBEo == XbU7b.rjljd6i || objNyeBEo == XbU7b.zDWsfFRp || objNyeBEo == XbU7b.mK94T()) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + objNyeBEo).toString());
                }
            }
        }
        sMxPLer(i10);
        if (!z10 || (function2 = eImdmIyv().vo5p9AUA) == null) {
            return;
        }
        RkdvoZ.eszJ2B0a(function2, objETQUrp, coroutineContext);
    }

    public final void sMxPLer(int i10) {
        gA0EO(i10, null);
    }

    public final void wtGiK9b(int i10, boolean z10) {
        if (z10) {
            eImdmIyv().qTUhfZ((this.gmzPK * ((long) XbU7b.aXYSYCVY)) + ((long) i10));
        }
        oyaOvpOs();
    }

    public final void z3luKc(int i10, Object obj) {
        gA0EO(i10, obj);
    }
}
