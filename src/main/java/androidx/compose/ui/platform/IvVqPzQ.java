package androidx.compose.ui.platform;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class IvVqPzQ implements androidx.compose.ui.VVpVRy {
    public final androidx.compose.runtime.BcXKTU njNibPNp = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(1.0f);

    public void aXYSYCVY(float f10) {
        this.njNibPNp.mTWLV(f10);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public Object fold(Object obj, Function2 function2) {
        return androidx.compose.ui.VVpVRy.MY3jR.eszJ2B0a(this, obj, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext.Element get(CoroutineContext.Key key) {
        return androidx.compose.ui.VVpVRy.MY3jR.aXYSYCVY(this, key);
    }

    @Override // androidx.compose.ui.VVpVRy
    public float jdF33N() {
        return this.njNibPNp.eszJ2B0a();
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.Key key) {
        return androidx.compose.ui.VVpVRy.MY3jR.eLbhX59K(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext) {
        return androidx.compose.ui.VVpVRy.MY3jR.zDWsfFRp(this, coroutineContext);
    }
}
