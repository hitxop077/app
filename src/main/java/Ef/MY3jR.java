package Ef;

import com.google.gson.Gson;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.Result;
import kotlin.ResultKt;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR extends SFMiYa {
    public static final int $stable = 8;
    private String rawResponse;
    private CWlPQz9u.MY3jR transactionStatus;

    public final String getRawResponse() {
        return this.rawResponse;
    }

    public final CWlPQz9u.MY3jR getTransactionStatus() {
        return this.transactionStatus;
    }

    @Override // com.paytm.network.model.IJRPaytmDataModel
    public IJRPaytmDataModel parseResponse(String str, Gson gson) {
        Object objM429constructorimpl;
        this.rawResponse = str;
        try {
            Result.Companion companion = Result.INSTANCE;
            if (gson == null) {
                gson = new Gson();
            }
            objM429constructorimpl = Result.m429constructorimpl((CWlPQz9u.MY3jR) gson.fromJson(str, CWlPQz9u.MY3jR.class));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = null;
        }
        this.transactionStatus = (CWlPQz9u.MY3jR) objM429constructorimpl;
        return this;
    }

    public final void setRawResponse(String str) {
        this.rawResponse = str;
    }

    public final void setTransactionStatus(CWlPQz9u.MY3jR mY3jR) {
        this.transactionStatus = mY3jR;
    }
}
