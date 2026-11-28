package net.one97.paytm.referral.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class AXWzg4r extends IJRPaytmDataModel {

    @SerializedName("bonus_detail")
    ArrayList<AAnYcst> bonus_detail;

    @SerializedName("campaigns")
    ArrayList<LNd998w> campaigns;

    @SerializedName("referee_greeting_messages")
    ArrayList<String> referee_greeting_messages;

    @SerializedName("referral_code_info")
    LksRT6 referral_code_info;

    @SerializedName("referral_links")
    HashMap<String, MY3jR> referral_links;

    @SerializedName("referrals_info")
    RkdvoZ referrals_info;

    public ArrayList<AAnYcst> getBonus_detail() {
        return this.bonus_detail;
    }

    public ArrayList<LNd998w> getCampaigns() {
        return this.campaigns;
    }

    public ArrayList<String> getReferee_greeting_messages() {
        return this.referee_greeting_messages;
    }

    public LksRT6 getReferral_code_info() {
        return this.referral_code_info;
    }

    public HashMap<String, MY3jR> getReferral_links() {
        return this.referral_links;
    }

    public RkdvoZ getReferrals_info() {
        return this.referrals_info;
    }

    public void setBonus_detail(ArrayList<AAnYcst> arrayList) {
        this.bonus_detail = arrayList;
    }

    public void setCampaigns(ArrayList<LNd998w> arrayList) {
        this.campaigns = arrayList;
    }

    public void setReferee_greeting_messages(ArrayList<String> arrayList) {
        this.referee_greeting_messages = arrayList;
    }

    public void setReferral_code_info(LksRT6 lksRT6) {
        this.referral_code_info = lksRT6;
    }

    public void setReferral_links(HashMap<String, MY3jR> map) {
        this.referral_links = map;
    }

    public void setReferrals_info(RkdvoZ rkdvoZ) {
        this.referrals_info = rkdvoZ;
    }
}
