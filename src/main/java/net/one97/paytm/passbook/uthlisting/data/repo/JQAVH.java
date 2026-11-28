package net.one97.paytm.passbook.uthlisting.data.repo;

import Hg.PaymentHistoryResponse;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class JQAVH {
    public static final boolean aXYSYCVY(PaymentHistoryResponse paymentHistoryResponse) {
        JsonElement jsonElement;
        JsonElement updatesPaginationParams = paymentHistoryResponse.getUpdatesPaginationParams();
        JsonObject jsonObject = updatesPaginationParams instanceof JsonObject ? (JsonObject) updatesPaginationParams : null;
        if (jsonObject != null && (jsonElement = jsonObject.get("hasMoreUpdates")) != null) {
            JsonElement jsonElement2 = jsonElement.isJsonPrimitive() ? jsonElement : null;
            if (jsonElement2 != null && jsonElement2.getAsBoolean()) {
                return true;
            }
        }
        return false;
    }
}
