package net.one97.paytm.recharge.model.utility.v2;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class RechargeProductListKeyV2 implements IJRDataModel {

    @SerializedName(SFMiYa.KEY_CIRCLE)
    private String circle;

    @SerializedName("operator")
    private String operator;

    public RechargeProductListKeyV2(String str, String str2) {
        this.operator = str;
        this.circle = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RechargeProductListKeyV2)) {
            return false;
        }
        RechargeProductListKeyV2 rechargeProductListKeyV2 = (RechargeProductListKeyV2) obj;
        return this.operator.equals(rechargeProductListKeyV2.operator) && this.circle.equals(rechargeProductListKeyV2.circle);
    }

    public String getCircle() {
        return this.circle;
    }

    public String getOperator() {
        return this.operator;
    }

    public int hashCode() {
        return (TextUtils.isEmpty(this.operator) || TextUtils.isEmpty(this.circle)) ? super.hashCode() : this.operator.hashCode() << (this.circle.hashCode() + 16);
    }

    public void setCircle(String str) {
        this.circle = str;
    }

    public void setOperator(String str) {
        this.operator = str;
    }
}
