package net.one97.paytm.recharge.model.utility.v2;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class LocalizedOperatorIcon implements IJRDataModel {

    @SerializedName("operatorDisplayName")
    private String operatorDisplayName;

    @SerializedName("operatorIconUrl")
    private String operatorIconUrl;

    @SerializedName("schedulable")
    private boolean schedulable;

    public String getOperatorDisplayName() {
        return this.operatorDisplayName;
    }

    public String getOperatorIconUrl() {
        return this.operatorIconUrl;
    }

    public boolean isSchedulable() {
        return this.schedulable;
    }

    public void setOperatorDisplayName(String str) {
        this.operatorDisplayName = str;
    }

    public void setOperatorIconUrl(String str) {
        this.operatorIconUrl = str;
    }

    public void setSchedulable(boolean z10) {
        this.schedulable = z10;
    }
}
