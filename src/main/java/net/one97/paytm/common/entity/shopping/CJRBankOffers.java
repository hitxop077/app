package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.storefront.utils.ItemViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRBankOffers implements IJRDataModel {

    @SerializedName(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON)
    public String icon;

    @SerializedName("offer")
    public List<CJRPaytmOffers> nestedBankOffers;

    @SerializedName("offer_text")
    public String offerText;

    public String getIcon() {
        return this.icon;
    }

    public List<CJRPaytmOffers> getNestedBankOffers() {
        return this.nestedBankOffers;
    }

    public String getOfferText() {
        return this.offerText;
    }
}
