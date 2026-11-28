package p257ib;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.AL02fFI;
import kotlinx.coroutines.ECK8f;
import kotlinx.coroutines.IJQvNt;
import kotlinx.coroutines.SFMiYa;
import kotlinx.coroutines.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LksRT6 extends UjGBKKw implements AL02fFI {
    public final UjGBKKw gmzPK;
    public final /* synthetic */ AL02fFI vo5p9AUA;
    public final String zYD7SXW6;

    /* JADX WARN: Multi-variable type inference failed */
    public LksRT6(UjGBKKw ujGBKKw, String str) {
        AL02fFI aL02fFI = ujGBKKw instanceof AL02fFI ? (AL02fFI) ujGBKKw : null;
        this.vo5p9AUA = aL02fFI == null ? ECK8f.eszJ2B0a() : aL02fFI;
        this.gmzPK = ujGBKKw;
        this.zYD7SXW6 = str;
    }

    @Override // kotlinx.coroutines.UjGBKKw
    public void jAM6dcNA(CoroutineContext coroutineContext, Runnable runnable) {
        this.gmzPK.jAM6dcNA(coroutineContext, runnable);
    }

    @Override // kotlinx.coroutines.UjGBKKw
    public boolean n84TFkA9(CoroutineContext coroutineContext) {
        return this.gmzPK.n84TFkA9(coroutineContext);
    }

    @Override // kotlinx.coroutines.AL02fFI
    public void osx7Pl0E(long j10, SFMiYa sFMiYa) {
        this.vo5p9AUA.osx7Pl0E(j10, sFMiYa);
    }

    @Override // kotlinx.coroutines.UjGBKKw
    public void oyaOvpOs(CoroutineContext coroutineContext, Runnable runnable) {
        this.gmzPK.oyaOvpOs(coroutineContext, runnable);
    }

    @Override // kotlinx.coroutines.AL02fFI
    public IJQvNt rJCQt16(long j10, Runnable runnable, CoroutineContext coroutineContext) {
        return this.vo5p9AUA.rJCQt16(j10, runnable, coroutineContext);
    }

    @Override // kotlinx.coroutines.UjGBKKw
    public String toString() {
        return this.zYD7SXW6;
    }
}
