package kotlinx.coroutines;

import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class PNhZ1c extends UjGBKKw {
    public boolean gmzPK;
    public long vo5p9AUA;
    public ArrayDeque zYD7SXW6;

    public static /* synthetic */ void aB0u11(PNhZ1c pNhZ1c, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
        }
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        pNhZ1c.pIeOLUO0(z10);
    }

    public static /* synthetic */ void qCP0O(PNhZ1c pNhZ1c, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
        }
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        pNhZ1c.cn2fu(z10);
    }

    public final long ajI4U(boolean z10) {
        return z10 ? 4294967296L : 1L;
    }

    public final void cn2fu(boolean z10) {
        long jAjI4U = this.vo5p9AUA - ajI4U(z10);
        this.vo5p9AUA = jAjI4U;
        if (jAjI4U <= 0 && this.gmzPK) {
            shutdown();
        }
    }

    public final void iQPti(B7egvu b7egvu) {
        ArrayDeque arrayDeque = this.zYD7SXW6;
        if (arrayDeque == null) {
            arrayDeque = new ArrayDeque();
            this.zYD7SXW6 = arrayDeque;
        }
        arrayDeque.addLast(b7egvu);
    }

    public long k1RnCK1W() {
        ArrayDeque arrayDeque = this.zYD7SXW6;
        if (arrayDeque == null || arrayDeque.isEmpty()) {
            return LongCompanionObject.MAX_VALUE;
        }
        return 0L;
    }

    public final boolean nZaGFW() {
        return this.vo5p9AUA >= ajI4U(true);
    }

    public final void pIeOLUO0(boolean z10) {
        this.vo5p9AUA += ajI4U(z10);
        if (z10) {
            return;
        }
        this.gmzPK = true;
    }

    public final boolean pwNLHN6() {
        B7egvu b7egvu;
        ArrayDeque arrayDeque = this.zYD7SXW6;
        if (arrayDeque == null || (b7egvu = (B7egvu) arrayDeque.removeFirstOrNull()) == null) {
            return false;
        }
        b7egvu.run();
        return true;
    }

    public final boolean r5PETn() {
        ArrayDeque arrayDeque = this.zYD7SXW6;
        if (arrayDeque != null) {
            return arrayDeque.isEmpty();
        }
        return true;
    }

    public abstract long rD35B();

    public abstract void shutdown();

    public boolean tV9jQB5() {
        return false;
    }

    @Override // kotlinx.coroutines.UjGBKKw
    public final UjGBKKw zlPyDfl(int i10, String str) {
        p257ib.SFMiYa.eszJ2B0a(i10);
        return p257ib.SFMiYa.aXYSYCVY(this, str);
    }
}
