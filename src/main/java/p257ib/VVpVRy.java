package p257ib;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.AL02fFI;
import kotlinx.coroutines.ECK8f;
import kotlinx.coroutines.IJQvNt;
import kotlinx.coroutines.SFMiYa;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.UvR31Td;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class VVpVRy extends UjGBKKw implements AL02fFI {
    public static final /* synthetic */ AtomicIntegerFieldUpdater pz7TsV = AtomicIntegerFieldUpdater.newUpdater(VVpVRy.class, "runningWorkers$volatile");
    public final NUIvmoc fdmP9GD;
    public final UjGBKKw gmzPK;
    private volatile /* synthetic */ int runningWorkers$volatile;
    public final /* synthetic */ AL02fFI vo5p9AUA;
    public final Object vskcqLTQ;
    public final String xINpNt2d;
    public final int zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR implements Runnable {
        public Runnable njNibPNp;

        public MY3jR(Runnable runnable) {
            this.njNibPNp = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10 = 0;
            while (true) {
                try {
                    this.njNibPNp.run();
                } catch (Throwable th2) {
                    UvR31Td.eszJ2B0a(EmptyCoroutineContext.INSTANCE, th2);
                }
                try {
                    Runnable runnablePIeOLUO0 = VVpVRy.this.pIeOLUO0();
                    if (runnablePIeOLUO0 == null) {
                        return;
                    }
                    this.njNibPNp = runnablePIeOLUO0;
                    i10++;
                    if (i10 >= 16 && JQAVH.zDWsfFRp(VVpVRy.this.gmzPK, VVpVRy.this)) {
                        JQAVH.eLbhX59K(VVpVRy.this.gmzPK, VVpVRy.this, this);
                        return;
                    }
                } catch (Throwable th3) {
                    Object obj = VVpVRy.this.vskcqLTQ;
                    VVpVRy vVpVRy = VVpVRy.this;
                    synchronized (obj) {
                        VVpVRy.k1RnCK1W().decrementAndGet(vVpVRy);
                        throw th3;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VVpVRy(UjGBKKw ujGBKKw, int i10, String str) {
        AL02fFI aL02fFI = ujGBKKw instanceof AL02fFI ? (AL02fFI) ujGBKKw : null;
        this.vo5p9AUA = aL02fFI == null ? ECK8f.eszJ2B0a() : aL02fFI;
        this.gmzPK = ujGBKKw;
        this.zYD7SXW6 = i10;
        this.xINpNt2d = str;
        this.fdmP9GD = new NUIvmoc(false);
        this.vskcqLTQ = new Object();
    }

    public static final /* synthetic */ AtomicIntegerFieldUpdater k1RnCK1W() {
        return pz7TsV;
    }

    public final boolean aB0u11() {
        synchronized (this.vskcqLTQ) {
            if (pz7TsV.get(this) >= this.zYD7SXW6) {
                return false;
            }
            pz7TsV.incrementAndGet(this);
            return true;
        }
    }

    @Override // kotlinx.coroutines.UjGBKKw
    public void jAM6dcNA(CoroutineContext coroutineContext, Runnable runnable) {
        Runnable runnablePIeOLUO0;
        this.fdmP9GD.eszJ2B0a(runnable);
        if (pz7TsV.get(this) >= this.zYD7SXW6 || !aB0u11() || (runnablePIeOLUO0 = pIeOLUO0()) == null) {
            return;
        }
        try {
            JQAVH.eLbhX59K(this.gmzPK, this, new MY3jR(runnablePIeOLUO0));
        } catch (Throwable th2) {
            pz7TsV.decrementAndGet(this);
            throw th2;
        }
    }

    @Override // kotlinx.coroutines.AL02fFI
    public void osx7Pl0E(long j10, SFMiYa sFMiYa) {
        this.vo5p9AUA.osx7Pl0E(j10, sFMiYa);
    }

    @Override // kotlinx.coroutines.UjGBKKw
    public void oyaOvpOs(CoroutineContext coroutineContext, Runnable runnable) {
        Runnable runnablePIeOLUO0;
        this.fdmP9GD.eszJ2B0a(runnable);
        if (pz7TsV.get(this) >= this.zYD7SXW6 || !aB0u11() || (runnablePIeOLUO0 = pIeOLUO0()) == null) {
            return;
        }
        try {
            this.gmzPK.oyaOvpOs(this, new MY3jR(runnablePIeOLUO0));
        } catch (Throwable th2) {
            pz7TsV.decrementAndGet(this);
            throw th2;
        }
    }

    public final Runnable pIeOLUO0() {
        while (true) {
            Runnable runnable = (Runnable) this.fdmP9GD.ivfTYNl();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.vskcqLTQ) {
                pz7TsV.decrementAndGet(this);
                if (this.fdmP9GD.eLbhX59K() == 0) {
                    return null;
                }
                pz7TsV.incrementAndGet(this);
            }
        }
    }

    @Override // kotlinx.coroutines.AL02fFI
    public IJQvNt rJCQt16(long j10, Runnable runnable, CoroutineContext coroutineContext) {
        return this.vo5p9AUA.rJCQt16(j10, runnable, coroutineContext);
    }

    @Override // kotlinx.coroutines.UjGBKKw
    public String toString() {
        String str = this.xINpNt2d;
        if (str != null) {
            return str;
        }
        return this.gmzPK + ".limitedParallelism(" + this.zYD7SXW6 + ')';
    }

    @Override // kotlinx.coroutines.UjGBKKw
    public UjGBKKw zlPyDfl(int i10, String str) {
        SFMiYa.eszJ2B0a(i10);
        return i10 >= this.zYD7SXW6 ? SFMiYa.aXYSYCVY(this, str) : super.zlPyDfl(i10, str);
    }
}
