package net.one97.paytm.common.entity.vipcashback;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import p411nc.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class MerchantCashbackOffer extends AAnYcst {

    @SerializedName("data")
    private Data data;

    /* JADX INFO: compiled from: Obfuscated */
    public class Data extends IJRPaytmDataModel {

        @SerializedName("has_expired_offers")
        private boolean hasExpiredOffers;

        @SerializedName("is_next")
        private boolean isNext;

        @SerializedName("supercash_list")
        private ArrayList<MerchantGameItem> supercashList;

        public Data() {
        }

        public ArrayList<MerchantGameItem> getSupercashList() {
            return this.supercashList;
        }

        public boolean hasExpiredOffers() {
            return this.hasExpiredOffers;
        }

        public boolean isNext() {
            return this.isNext;
        }
    }

    public Data getData() {
        return this.data;
    }
}
