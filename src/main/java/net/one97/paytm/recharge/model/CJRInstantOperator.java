package net.one97.paytm.recharge.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRInstantOperator extends IJRPaytmDataModel implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("Circle")
    private String mCircle;

    @SerializedName(SFMiYa.EVENT_OPERATOR)
    private String mOperator;

    @SerializedName("postpaid")
    private boolean mPostPaid;

    @SerializedName("product_id")
    private String mProductId;

    @SerializedName("status")
    private boolean mStatus;

    public String getCircle() {
        return this.mCircle;
    }

    public String getOperator() {
        return this.mOperator;
    }

    public boolean getPostPaid() {
        return this.mPostPaid;
    }

    public boolean getStatus() {
        return this.mStatus;
    }

    public String getmProductId() {
        return this.mProductId;
    }

    public void setPostPaid(boolean z10) {
        this.mPostPaid = z10;
    }

    public void setStatus(boolean z10) {
        this.mStatus = z10;
    }

    public void setmOperator(String str) {
        this.mOperator = str;
    }

    public void setmProductId(String str) {
        this.mProductId = str;
    }

    public void setmircle(String str) {
        this.mCircle = str;
    }
}
