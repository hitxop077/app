package Z9;

import com.android.volley.NetworkResponse;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import kotlin.Result;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class DbVfpSJ implements Response.ErrorListener {
    public final /* synthetic */ kotlinx.coroutines.VI3TfJlk njNibPNp;

    public DbVfpSJ(kotlinx.coroutines.VI3TfJlk vI3TfJlk) {
        this.njNibPNp = vI3TfJlk;
    }

    @Override // com.android.volley.Response.ErrorListener
    public final void onErrorResponse(VolleyError volleyError) {
        NetworkResponse networkResponse = volleyError.networkResponse;
        Integer numValueOf = networkResponse != null ? Integer.valueOf(networkResponse.statusCode) : null;
        String message = volleyError.getMessage();
        if (message == null) {
            message = "Unknown error";
        }
        LogUtil logUtil = LogUtil.INSTANCE;
        ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
        LogUtil.error$default(logUtil, "ScanCore", "postSecurityEventToServer error: " + numValueOf + " - " + message, null, 4, null);
        if (this.njNibPNp.yxejkub()) {
            return;
        }
        kotlinx.coroutines.VI3TfJlk vI3TfJlk = this.njNibPNp;
        Result.Companion companion = Result.INSTANCE;
        vI3TfJlk.resumeWith(Result.m429constructorimpl("API failed: " + (numValueOf != null ? numValueOf.intValue() : 0) + " - " + message));
    }
}
