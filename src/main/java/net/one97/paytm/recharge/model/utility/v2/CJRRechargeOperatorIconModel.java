package net.one97.paytm.recharge.model.utility.v2;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRRechargeOperatorIconModel implements IJRDataModel, Comparable<CJRRechargeOperatorIconModel> {

    @SerializedName(SDKConstants.ICON_URL)
    private String iconUrl;

    @SerializedName("operator")
    private String operator;

    @SerializedName("operatorDisplayName")
    private String operatorDisplayName;

    @SerializedName("schedulable")
    private boolean schedulable;

    public String getIconUrl() {
        return this.iconUrl;
    }

    public String getOperator() {
        return this.operator;
    }

    public String getOperatorDisplayName() {
        return this.operatorDisplayName;
    }

    public boolean isSchedulable() {
        return this.schedulable;
    }

    public void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public void setOperator(String str) {
        this.operator = str;
    }

    public void setOperatorDisplayName(String str) {
        this.operatorDisplayName = str;
    }

    public void setSchedulable(boolean z10) {
        this.schedulable = z10;
    }

    @Override // java.lang.Comparable
    public int compareTo(CJRRechargeOperatorIconModel cJRRechargeOperatorIconModel) {
        return this.operator.compareTo(cJRRechargeOperatorIconModel.operator);
    }
}
