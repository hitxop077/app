package net.one97.paytm.recharge.model;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.Map;
import java.util.Objects;
import p481pm.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRContributionData extends IJRPaytmDataModel {

    @SerializedName("data")
    private Object data;

    @SerializedName("message")
    private String message;

    public Object getData() {
        return this.data;
    }

    public String getMessage() {
        return this.message;
    }

    public String getTotalContributedAmount(String str) {
        if (this.data == null || TextUtils.isEmpty(str)) {
            return null;
        }
        Object obj = this.data;
        if (!(obj instanceof Map) || !((Map) obj).containsKey(str)) {
            return null;
        }
        try {
            Object obj2 = ((Map) this.data).get(str);
            if (!(obj2 instanceof Map) || !((Map) obj2).containsKey("totalAmountRaised")) {
                return null;
            }
            Object obj3 = ((Map) obj2).get("totalAmountRaised");
            Objects.requireNonNull(obj3);
            return obj3.toString();
        } catch (Exception unused) {
            AAnYcst.eszJ2B0a.dUI84("Unable to find contribution-data for: " + str);
            return null;
        }
    }
}
