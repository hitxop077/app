package p318kb;

import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.ZIAa4n;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class XbU7b extends ZIAa4n {
    public final String fdmP9GD;
    public final int gmzPK;
    public MY3jR vskcqLTQ = qCP0O();
    public final long xINpNt2d;
    public final int zYD7SXW6;

    public XbU7b(int i10, int i11, long j10, String str) {
        this.gmzPK = i10;
        this.zYD7SXW6 = i11;
        this.xINpNt2d = j10;
        this.fdmP9GD = str;
    }

    public final void ajI4U(Runnable runnable, boolean z10, boolean z11) {
        this.vskcqLTQ.rjljd6i(runnable, z10, z11);
    }

    @Override // kotlinx.coroutines.ZIAa4n
    public Executor cn2fu() {
        return this.vskcqLTQ;
    }

    @Override // kotlinx.coroutines.UjGBKKw
    public void jAM6dcNA(CoroutineContext coroutineContext, Runnable runnable) {
        MY3jR.zPJpxWz(this.vskcqLTQ, runnable, false, false, 6, null);
    }

    @Override // kotlinx.coroutines.UjGBKKw
    public void oyaOvpOs(CoroutineContext coroutineContext, Runnable runnable) {
        MY3jR.zPJpxWz(this.vskcqLTQ, runnable, false, true, 2, null);
    }

    public final MY3jR qCP0O() {
        return new MY3jR(this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD);
    }
}
