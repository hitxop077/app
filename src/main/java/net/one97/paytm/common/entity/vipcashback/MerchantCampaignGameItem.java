package net.one97.paytm.common.entity.vipcashback;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import p411nc.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class MerchantCampaignGameItem extends IJRPaytmDataModel {

    @SerializedName("campaign")
    private MY3jR campaign;

    @SerializedName("isSupercashGame")
    private boolean isSupercashGame;

    @SerializedName("supercashGame")
    private MerchantGameItem supercashGame;

    public MY3jR getCampaign() {
        return this.campaign;
    }

    public MerchantGameItem getSupercashGame() {
        return this.supercashGame;
    }

    public boolean isIsSupercashGame() {
        return this.isSupercashGame;
    }
}
