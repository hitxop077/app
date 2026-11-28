package kotlinx.coroutines;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class FOuNY extends ZQB7k {
    public final Continuation zYD7SXW6;

    public FOuNY(CoroutineContext coroutineContext, Function2 function2) {
        super(coroutineContext, false);
        this.zYD7SXW6 = IntrinsicsKt.createCoroutineUnintercepted(function2, this, this);
    }

    @Override // kotlinx.coroutines.GJpNs6
    public void o2Yc6s8() throws Throwable {
        p287jb.MY3jR.aXYSYCVY(this.zYD7SXW6, this);
    }
}
