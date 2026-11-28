package net.one97.paytm.dynamic.module.mall.communicator.util;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import net.one97.paytm.dynamic.module.mall.communicator.entity.CJRPromocodeErrorResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CommonUtil {
    public static String parseErrorResponse(NetworkCustomError networkCustomError) {
        NetworkResponse networkResponse;
        byte[] bArr;
        try {
            new CJRPromocodeErrorResponse();
            if (networkCustomError == null || (networkResponse = networkCustomError.networkResponse) == null || (bArr = networkResponse.data) == null) {
                return "";
            }
            CJRPromocodeErrorResponse cJRPromocodeErrorResponse = (CJRPromocodeErrorResponse) new Gson().fromJson(new String(bArr), CJRPromocodeErrorResponse.class);
            return (cJRPromocodeErrorResponse == null || TextUtils.isEmpty(cJRPromocodeErrorResponse.getError())) ? "" : cJRPromocodeErrorResponse.getError();
        } catch (Exception e10) {
            e10.getMessage();
            return "";
        }
    }
}
