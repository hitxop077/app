package p257ib;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Xad7syi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class O0DWnU implements Xad7syi {
    public final CoroutineContext.Key gmzPK;
    public final Object njNibPNp;
    public final ThreadLocal vo5p9AUA;

    public O0DWnU(Object obj, ThreadLocal threadLocal) {
        this.njNibPNp = obj;
        this.vo5p9AUA = threadLocal;
        this.gmzPK = new QLaNltKD(threadLocal);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public Object fold(Object obj, Function2 function2) {
        return Xad7syi.MY3jR.eszJ2B0a(this, obj, function2);
    }

    @Override // kotlinx.coroutines.Xad7syi
    public Object gOqrBax(CoroutineContext coroutineContext) {
        Object obj = this.vo5p9AUA.get();
        this.vo5p9AUA.set(this.njNibPNp);
        return obj;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext.Element get(CoroutineContext.Key key) {
        if (!Intrinsics.areEqual(getKey(), key)) {
            return null;
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type E of kotlinx.coroutines.internal.ThreadLocalElement.get");
        return this;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public CoroutineContext.Key getKey() {
        return this.gmzPK;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.Key key) {
        return Intrinsics.areEqual(getKey(), key) ? EmptyCoroutineContext.INSTANCE : this;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext) {
        return Xad7syi.MY3jR.aXYSYCVY(this, coroutineContext);
    }

    public String toString() {
        return "ThreadLocal(value=" + this.njNibPNp + ", threadLocal = " + this.vo5p9AUA + ')';
    }

    @Override // kotlinx.coroutines.Xad7syi
    public void uTIfLNK0(CoroutineContext coroutineContext, Object obj) {
        this.vo5p9AUA.set(obj);
    }
}
