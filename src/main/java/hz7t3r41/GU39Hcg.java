package hz7t3r41;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class GU39Hcg implements CoroutineContext {
    public final CoroutineContext njNibPNp;

    public GU39Hcg(CoroutineContext coroutineContext) {
        this.njNibPNp = coroutineContext;
    }

    public abstract GU39Hcg aXYSYCVY(CoroutineContext coroutineContext, CoroutineContext coroutineContext2);

    public boolean equals(Object obj) {
        return Intrinsics.areEqual(this.njNibPNp, obj);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public Object fold(Object obj, Function2 function2) {
        return this.njNibPNp.fold(obj, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext.Element get(CoroutineContext.Key key) {
        return this.njNibPNp.get(key);
    }

    public int hashCode() {
        return this.njNibPNp.hashCode();
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.Key key) {
        return aXYSYCVY(this, this.njNibPNp.minusKey(key));
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext) {
        return aXYSYCVY(this, this.njNibPNp.plus(coroutineContext));
    }

    public String toString() {
        return "ForwardingCoroutineContext(delegate=" + this.njNibPNp + ")";
    }
}
