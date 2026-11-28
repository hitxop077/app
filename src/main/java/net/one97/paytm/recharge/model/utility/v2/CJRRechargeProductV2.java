package net.one97.paytm.recharge.model.utility.v2;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRRechargeProductV2 implements IJRDataModel {

    @SerializedName(SFMiYa.UTILITY_KEY_INPUT_FIELDS)
    private List<CJRRechargeInputFieldsTypeV2> inputFieldsTypeV2List;

    @SerializedName("id")
    private String productId;

    @SerializedName("attributes")
    private CJRRechargeProductAttributesV2 rechargeProductAttributesV2;

    public List<CJRRechargeInputFieldsTypeV2> getInputFieldsTypeV2List() {
        return this.inputFieldsTypeV2List;
    }

    public String getProductId() {
        return this.productId;
    }

    public CJRRechargeProductAttributesV2 getRechargeProductAttributesV2() {
        return this.rechargeProductAttributesV2;
    }

    public void setInputFieldsTypeV2List(List<CJRRechargeInputFieldsTypeV2> list) {
        this.inputFieldsTypeV2List = list;
    }

    public void setProductId(String str) {
        this.productId = str;
    }

    public void setRechargeProductAttributesV2(CJRRechargeProductAttributesV2 cJRRechargeProductAttributesV2) {
        this.rechargeProductAttributesV2 = cJRRechargeProductAttributesV2;
    }
}
