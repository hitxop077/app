package net.one97.storefront.utils;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import net.one97.storefront.ga.GaEvent;
import net.one97.storefront.modal.Promotion;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class GaPromotionClick implements GaEvent {

    @SerializedName(p497q7.SFMiYa.PROMO_CLICK)
    private PromoClick promoClick;

    /* JADX INFO: compiled from: Obfuscated */
    public static class PromoClick {

        @SerializedName("promotions")
        private List<Promotion> promotions;

        public List<Promotion> getPromotions() {
            return this.promotions;
        }

        public void setPromotions(List<Promotion> list) {
            this.promotions = list;
        }
    }

    public PromoClick getPromoClick() {
        return this.promoClick;
    }

    public void setPromoClick(PromoClick promoClick) {
        this.promoClick = promoClick;
    }

    @Override // net.one97.storefront.ga.GaEvent
    public String toJson() {
        try {
            return new Gson().toJson(this, GaPromotionClick.class);
        } catch (RuntimeException e10) {
            LogUtils.printStackTrace(e10);
            return new JSONObject().toString();
        }
    }
}
