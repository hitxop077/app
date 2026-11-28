package androidx.lifecycle;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class UjGBKKw extends kotlinx.coroutines.UjGBKKw {
    public final GU39Hcg vo5p9AUA = new GU39Hcg();

    @Override // kotlinx.coroutines.UjGBKKw
    public void jAM6dcNA(CoroutineContext context, Runnable block) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(block, "block");
        this.vo5p9AUA.eLbhX59K(context, block);
    }

    @Override // kotlinx.coroutines.UjGBKKw
    public boolean n84TFkA9(CoroutineContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (kotlinx.coroutines.Q5YIo.eLbhX59K().cn2fu().n84TFkA9(context)) {
            return true;
        }
        return !this.vo5p9AUA.aXYSYCVY();
    }
}
