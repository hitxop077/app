package net.one97.paytm.common.entity.insurance;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class FulFillmentRequest implements IJRDataModel {

    @SerializedName("category_id")
    private String categoryId;

    @SerializedName(SFMiYa.INSURANCE_TYPE)
    private int insurance_type;

    @SerializedName("pointsOrderSummary")
    private String pointsOrderSummary;

    @SerializedName("price")
    private String price;

    @SerializedName(AddMoneyDeepLinkConstant.QUERY_PARAMETER_TARGET_MOBILE)
    private String targetMobile;

    public String getCategoryId() {
        return this.categoryId;
    }

    public int getInsurance_type() {
        return this.insurance_type;
    }

    public String getPointsOrderSummary() {
        return this.pointsOrderSummary;
    }

    public String getPrice() {
        return this.price;
    }

    public String getTargetMobile() {
        return this.targetMobile;
    }

    public void setTargetMobile(String str) {
        this.targetMobile = str;
    }
}
