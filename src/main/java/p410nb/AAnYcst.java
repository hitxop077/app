package p410nb;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QChIE25g;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AAnYcst implements QChIE25g {
    public final /* synthetic */ MY3jR njNibPNp = MY3jR.njNibPNp;

    public boolean equals(Object obj) {
        return (obj instanceof AAnYcst) || (obj instanceof MY3jR);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public Object fold(Object obj, Function2 function2) {
        return this.njNibPNp.fold(obj, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext.Element get(CoroutineContext.Key key) {
        return this.njNibPNp.get(key);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public CoroutineContext.Key getKey() {
        return this.njNibPNp.getKey();
    }

    @Override // kotlinx.coroutines.QChIE25g
    public void handleException(CoroutineContext coroutineContext, Throwable th2) {
        this.njNibPNp.handleException(coroutineContext, th2);
    }

    public int hashCode() {
        return MY3jR.njNibPNp.hashCode();
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.Key key) {
        return this.njNibPNp.minusKey(key);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext) {
        return this.njNibPNp.plus(coroutineContext);
    }
}
