package com.paytm.android.chat.base;

import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QChIE25g;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class Bv3FS {
    public static final boolean eszJ2B0a = StringsKt.contains((CharSequence) N2.MY3jR.eszJ2B0a().eTQUrp().getBuildType(), (CharSequence) "debug", true);
    public static final QChIE25g aXYSYCVY = new MY3jR(QChIE25g.mK94T);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AbstractCoroutineContextElement implements QChIE25g {
        public MY3jR(QChIE25g.MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) throws Throwable {
            RuntimeException runtimeException = new RuntimeException("Failed in GlobalExceptionHandler", th2);
            th2.getMessage();
            Ac.HicDZW.zDWsfFRp(runtimeException);
            if (Bv3FS.aXYSYCVY()) {
                runtimeException.printStackTrace();
                throw th2;
            }
        }
    }

    public static final boolean aXYSYCVY() {
        return eszJ2B0a;
    }

    public static final QChIE25g eszJ2B0a() {
        return aXYSYCVY;
    }
}
