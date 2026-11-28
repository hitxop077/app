package U2;

import V2.Bv3FS;
import com.google.gson.Gson;
import com.paytm.android.chat.network.HicDZW;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import com.paytm.network.utils.BrotliUtils;
import com.paytm.network.utils.GzipUtils;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.Reader;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import net.one97.paytm.common.entity.IJRDataModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst extends Bv3FS implements IJRDataModel {
    private String stringResponse;
    public static final MY3jR Companion = new MY3jR(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AAnYcst eszJ2B0a(U2.MY3jR apiError) {
            Object objM429constructorimpl;
            byte[] bArr;
            Intrinsics.checkNotNullParameter(apiError, "apiError");
            NetworkCustomError error = apiError.getError();
            NetworkResponse networkResponse = error != null ? error.networkResponse : null;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl((networkResponse == null || (bArr = networkResponse.data) == null) ? null : new JSONObject(new String(bArr, Charsets.UTF_8)).getString(AddMoneyConstants.THIRD_PARTY_ERROR));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                objM429constructorimpl = null;
            }
            String message = (String) objM429constructorimpl;
            if (message == null) {
                NetworkCustomError error2 = apiError.getError();
                message = error2 != null ? error2.getMessage() : null;
            }
            AAnYcst aAnYcst = new AAnYcst();
            aAnYcst.setSuccess(Boolean.FALSE);
            aAnYcst.setResultCode(String.valueOf(apiError.getErrorCode()));
            aAnYcst.setNetworkResponse(networkResponse);
            aAnYcst.setResultMessage(message);
            IJRPaytmDataModel errorResponse = apiError.getErrorResponse();
            aAnYcst.setUniqueRequestId(errorResponse != null ? errorResponse.getUniqueRequestId() : null);
            return aAnYcst;
        }

        public MY3jR() {
        }
    }

    public final int getResponseCode() {
        NetworkResponse networkResponse = getNetworkResponse();
        if (networkResponse != null) {
            return networkResponse.statusCode;
        }
        return -1;
    }

    public final String getStringResponse() {
        String strGA0EO = com.paytm.android.chat.Bv3FS.gA0EO(this.stringResponse);
        if (strGA0EO == null) {
            strGA0EO = null;
            try {
                HicDZW.MY3jR mY3jR = HicDZW.eLbhX59K;
                if (mY3jR.ivfTYNl(getNetworkResponse().headers)) {
                    strGA0EO = GzipUtils.convertString(GzipUtils.convertReader(getNetworkResponse().data));
                } else if (mY3jR.zDWsfFRp(getNetworkResponse().headers)) {
                    byte[] data = getNetworkResponse().data;
                    Intrinsics.checkNotNullExpressionValue(data, "data");
                    Reader readerConvertReader = BrotliUtils.convertReader(data);
                    if (readerConvertReader != null) {
                        strGA0EO = BrotliUtils.convertString(readerConvertReader);
                    }
                } else {
                    byte[] data2 = getNetworkResponse().data;
                    Intrinsics.checkNotNullExpressionValue(data2, "data");
                    strGA0EO = new String(data2, Charsets.UTF_8);
                }
            } catch (Exception unused) {
            }
        }
        return strGA0EO;
    }

    @Override // com.paytm.network.model.IJRPaytmDataModel
    public IJRPaytmDataModel parseResponse(String str, Gson gson) throws Exception {
        this.stringResponse = str;
        IJRPaytmDataModel response = super.parseResponse(str, gson);
        Intrinsics.checkNotNullExpressionValue(response, "parseResponse(...)");
        return response;
    }
}
