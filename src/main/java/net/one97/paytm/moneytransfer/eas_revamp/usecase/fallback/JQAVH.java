package net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback;

import Mj.UpiLrnDetails;
import android.app.Activity;
import kotlin.Result;
import kotlin.ResultKt;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.pluginupi.common.model.LksRT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class JQAVH {
    public static final net.one97.paytm.moneytransfer.eas.model.XbU7b eLbhX59K(net.one97.paytm.moneytransfer.eas.model.XbU7b xbU7b, UpiLrnDetails upiLrnDetails, String str) {
        xbU7b.setPerTxnLimit(upiLrnDetails.getPerTxnLimit());
        xbU7b.setPaymentMode(LksRT6.MY3jR.UPI_LITE);
        xbU7b.setLrn(upiLrnDetails.getLrn());
        xbU7b.setBank(upiLrnDetails.getSubTitle());
        xbU7b.setTitle(upiLrnDetails.getTitle());
        xbU7b.setUpiCredsAllowed(upiLrnDetails.getUpiCredsAllowed());
        xbU7b.setBalance(str);
        xbU7b.setLogoUrl(null);
        return xbU7b;
    }

    public static final W7Cnq5 zDWsfFRp(Activity activity, boolean z10, QLaNltKD qLaNltKD) {
        Object objM429constructorimpl;
        Object objM429constructorimpl2;
        try {
            Result.Companion companion = Result.INSTANCE;
            try {
                objM429constructorimpl2 = Result.m429constructorimpl(Vj.MY3jR.zDWsfFRp(activity, null));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl2 = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            Result.m432exceptionOrNullimpl(objM429constructorimpl2);
            if (Result.m435isFailureimpl(objM429constructorimpl2)) {
                objM429constructorimpl2 = null;
            }
            objM429constructorimpl = Result.m429constructorimpl(new W7Cnq5((net.one97.paytm.pluginupi.common.repository.N1vNRFSd) objM429constructorimpl2, qLaNltKD, z10));
        } catch (Throwable th3) {
            Result.Companion companion3 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th3));
        }
        Result.m432exceptionOrNullimpl(objM429constructorimpl);
        return (W7Cnq5) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
    }
}
