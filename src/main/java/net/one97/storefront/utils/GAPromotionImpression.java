package net.one97.storefront.utils;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import net.one97.storefront.ga.GaEvent;
import net.one97.storefront.modal.Promotion;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class GAPromotionImpression implements GaEvent {

    @SerializedName(p497q7.SFMiYa.PROMO_VIEW)
    private PromoView impressionsList;

    /* JADX INFO: compiled from: Obfuscated */
    public static class PromoView {

        @SerializedName("promotions")
        private List<Promotion> promotionList = new ArrayList();

        public List<Promotion> getImpressionsList() {
            return this.promotionList;
        }

        public void setImpressionsList(List<Promotion> list) {
            this.promotionList = list;
        }
    }

    public PromoView getPromotion() {
        return this.impressionsList;
    }

    public void setPromotion(PromoView promoView) {
        this.impressionsList = promoView;
    }

    @Override // net.one97.storefront.ga.GaEvent
    public String toJson() {
        try {
            return SFGsonUtils.INSTANCE.toJson(this);
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
            return new JSONObject().toString();
        }
    }
}
