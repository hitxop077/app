package net.one97.paytm.common.entity.hotels;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.shopping.CJRHomePageLayout;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRCarouselData implements IJRDataModel {

    @SerializedName(SFMiYa.INTENT_OFFER_LIST)
    private ArrayList<CJRHomePageLayout> mCarouselOffers;

    public ArrayList<CJRHomePageLayout> getCarouselOffers() {
        return this.mCarouselOffers;
    }

    public void setCarouselOffers(ArrayList<CJRHomePageLayout> arrayList) {
        this.mCarouselOffers = arrayList;
    }
}
