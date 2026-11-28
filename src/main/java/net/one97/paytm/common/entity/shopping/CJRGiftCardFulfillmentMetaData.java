package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRGiftCardFulfillmentMetaData implements IJRDataModel {

    @SerializedName("is_self_order")
    private boolean is_self_order;

    @SerializedName("promocode")
    private String promocode;

    @SerializedName("promopin")
    private String promopin;

    @SerializedName("voucher_code")
    private String voucher_code;

    public boolean getIsSelfOrder() {
        return this.is_self_order;
    }

    public String getPromocode() {
        return this.promocode;
    }

    public String getPromopin() {
        return this.promopin;
    }

    public String getVoucherCode() {
        return this.voucher_code;
    }
}
