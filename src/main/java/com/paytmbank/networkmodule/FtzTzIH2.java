package com.paytmbank.networkmodule;

import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.NetworkException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class FtzTzIH2 implements N1vNRFSd {
    public final /* synthetic */ AAnYcst eszJ2B0a;

    public FtzTzIH2(AAnYcst aAnYcst) {
        this.eszJ2B0a = aAnYcst;
    }

    public final void eszJ2B0a(QChIE25g response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.eszJ2B0a == 1) {
            Exception exc = response.dUI84;
            if (exc instanceof NetworkException) {
                NetworkException networkException = (NetworkException) exc;
                response.aXYSYCVY = Integer.valueOf(networkException.getCronetInternalErrorCode());
                networkException.getMessage();
                networkException.getErrorCode();
                networkException.getCronetInternalErrorCode();
                networkException.immediatelyRetryable();
            }
        }
        this.eszJ2B0a.zPJpxWz.mK94T.eszJ2B0a(response);
    }
}
