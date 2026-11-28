package Z9;

import java.util.Objects;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LuF0Mbnr extends AbstractCoroutineContextElement implements kotlinx.coroutines.QChIE25g {
    public LuF0Mbnr(kotlinx.coroutines.QChIE25g.MY3jR mY3jR) {
        super(mY3jR);
    }

    @Override // kotlinx.coroutines.QChIE25g
    public final void handleException(CoroutineContext coroutineContext, Throwable th2) {
        LogUtil logUtil = LogUtil.INSTANCE;
        Objects.toString(th2);
        logUtil.getClass();
    }
}
