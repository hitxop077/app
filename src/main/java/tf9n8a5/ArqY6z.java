package tf9n8a5;

import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ArqY6z extends AbstractCoroutineContextElement implements kotlinx.coroutines.QChIE25g {
    public ArqY6z(kotlinx.coroutines.QChIE25g.MY3jR mY3jR) {
        super(mY3jR);
    }

    @Override // kotlinx.coroutines.QChIE25g
    public final void handleException(CoroutineContext coroutineContext, Throwable th2) {
        LogUtil.INSTANCE.error("InternetChecker", "monitor failed: " + th2, th2 instanceof Exception ? (Exception) th2 : null);
    }
}
