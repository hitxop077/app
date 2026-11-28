package com.paytmbank.networkmodule;

import com.paytmbank.networkmodule.api.dispatcher.PBNetworkDispatcher;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class CWlPQz9u {
    public final /* synthetic */ FsJiNjAN eszJ2B0a;

    public CWlPQz9u(FsJiNjAN fsJiNjAN) {
        this.eszJ2B0a = fsJiNjAN;
    }

    public final void eszJ2B0a(QChIE25g response) {
        String message;
        String strSubstringAfter$default;
        Intrinsics.checkNotNullParameter(response, "response");
        FsJiNjAN fsJiNjAN = this.eszJ2B0a;
        fsJiNjAN.sMxPLer = true;
        fsJiNjAN.oyaOvpOs = response;
        int i10 = response.eszJ2B0a;
        if (i10 == 0) {
            try {
                PBNetworkDataModel pBNetworkDataModelAXYSYCVY = fsJiNjAN.aXYSYCVY(response);
                if (pBNetworkDataModelAXYSYCVY != null) {
                    fsJiNjAN.c1pvtY = true;
                    if (fsJiNjAN.osx7Pl0E) {
                        PBNetworkDispatcher.dispatchSuccessResponse(new MCUSO(new Wg91SLQ(fsJiNjAN.eszJ2B0a, pBNetworkDataModelAXYSYCVY)));
                    } else {
                        fsJiNjAN.eszJ2B0a.onApiSuccess(pBNetworkDataModelAXYSYCVY);
                    }
                }
            } catch (PBNetworkCustomError e10) {
                fsJiNjAN.c1pvtY = false;
                fsJiNjAN.eszJ2B0a.handleErrorCode(e10.getStatusCode(), fsJiNjAN.eLbhX59K, e10);
            }
        } else if (i10 == 1) {
            Exception exc = response.dUI84;
            if (exc == null || !(exc instanceof PBNetworkCustomError)) {
                boolean z10 = (exc == null || (message = exc.getMessage()) == null || (strSubstringAfter$default = StringsKt.substringAfter$default(message, "Retryable=", (String) null, 2, (Object) null)) == null) ? false : Boolean.parseBoolean(strSubstringAfter$default);
                String message2 = null;
                FsJiNjAN fsJiNjAN2 = this.eszJ2B0a;
                Exception exc2 = response.dUI84;
                if (exc2 != null) {
                    message2 = exc2.getMessage();
                }
                PBNetworkCustomError pBNetworkCustomErrorEszJ2B0a = fsJiNjAN2.eszJ2B0a(message2, PBNetworkCustomError.ErrorType.NoConnectionError, null, response, z10);
                try {
                    fsJiNjAN2.zDWsfFRp(pBNetworkCustomErrorEszJ2B0a);
                } catch (PBNetworkCustomError unused) {
                    fsJiNjAN2.c1pvtY = false;
                    fsJiNjAN2.eszJ2B0a.handleErrorCode(-1, fsJiNjAN2.eLbhX59K, pBNetworkCustomErrorEszJ2B0a);
                }
            } else {
                String message3 = ((PBNetworkCustomError) exc).getMessage();
                PBNetworkCustomError.ErrorType mErrorType = ((PBNetworkCustomError) response.dUI84).mErrorType;
                Intrinsics.checkNotNullExpressionValue(mErrorType, "mErrorType");
                PBNetworkCustomError pBNetworkCustomErrorEszJ2B0a2 = fsJiNjAN.eszJ2B0a(message3, mErrorType, null, response, ((PBNetworkCustomError) response.dUI84).isRecoverable());
                try {
                    fsJiNjAN.zDWsfFRp(pBNetworkCustomErrorEszJ2B0a2);
                } catch (PBNetworkCustomError unused2) {
                    fsJiNjAN.c1pvtY = false;
                    fsJiNjAN.eszJ2B0a.handleErrorCode(-1, fsJiNjAN.eLbhX59K, pBNetworkCustomErrorEszJ2B0a2);
                }
            }
        }
        FsJiNjAN.eLbhX59K(this.eszJ2B0a);
    }
}
