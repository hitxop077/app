package hz7t3r41;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b extends UjGBKKw {
    public static final /* synthetic */ AtomicIntegerFieldUpdater zYD7SXW6 = AtomicIntegerFieldUpdater.newUpdater(XbU7b.class, "gmzPK");
    public volatile /* synthetic */ int gmzPK = 1;
    public final UjGBKKw vo5p9AUA;

    public XbU7b(UjGBKKw ujGBKKw) {
        this.vo5p9AUA = ujGBKKw;
    }

    public final void ajI4U(boolean z10) {
        this.gmzPK = z10 ? 1 : 0;
    }

    public final UjGBKKw cn2fu() {
        return zYD7SXW6.get(this) == 1 ? Q5YIo.zDWsfFRp() : this.vo5p9AUA;
    }

    @Override // kotlinx.coroutines.UjGBKKw
    public void jAM6dcNA(CoroutineContext coroutineContext, Runnable runnable) {
        cn2fu().jAM6dcNA(coroutineContext, runnable);
    }

    @Override // kotlinx.coroutines.UjGBKKw
    public boolean n84TFkA9(CoroutineContext coroutineContext) {
        return cn2fu().n84TFkA9(coroutineContext);
    }

    @Override // kotlinx.coroutines.UjGBKKw
    public void oyaOvpOs(CoroutineContext coroutineContext, Runnable runnable) {
        cn2fu().oyaOvpOs(coroutineContext, runnable);
    }

    @Override // kotlinx.coroutines.UjGBKKw
    public String toString() {
        return "DeferredDispatchCoroutineDispatcher(delegate=" + this.vo5p9AUA + ")";
    }

    @Override // kotlinx.coroutines.UjGBKKw
    public UjGBKKw zlPyDfl(int i10, String str) {
        return cn2fu().zlPyDfl(i10, str);
    }
}
