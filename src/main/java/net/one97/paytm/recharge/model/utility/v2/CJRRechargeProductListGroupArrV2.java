package net.one97.paytm.recharge.model.utility.v2;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRRechargeProductListGroupArrV2 implements IJRDataModel {

    @SerializedName(SFMiYa.KEY_CIRCLE)
    private CJRRechargeProductListGroupArrItemV2 circleItem;

    @SerializedName("operator")
    private CJRRechargeProductListGroupArrItemV2 operatorItem;

    @SerializedName("producttype")
    private CJRRechargeProductListGroupArrItemV2 productType;

    public CJRRechargeProductListGroupArrItemV2 getCircleItem() {
        return this.circleItem;
    }

    public CJRRechargeProductListGroupArrItemV2 getOperatorItem() {
        return this.operatorItem;
    }

    public CJRRechargeProductListGroupArrItemV2 getProductType() {
        return this.productType;
    }

    public void setCircleItem(CJRRechargeProductListGroupArrItemV2 cJRRechargeProductListGroupArrItemV2) {
        this.circleItem = cJRRechargeProductListGroupArrItemV2;
    }

    public void setOperatorItem(CJRRechargeProductListGroupArrItemV2 cJRRechargeProductListGroupArrItemV2) {
        this.operatorItem = cJRRechargeProductListGroupArrItemV2;
    }

    public void setProductTypeItem(CJRRechargeProductListGroupArrItemV2 cJRRechargeProductListGroupArrItemV2) {
        this.productType = cJRRechargeProductListGroupArrItemV2;
    }
}
