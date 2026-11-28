package net.one97.paytm.common.entity.vipcashback;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import java.util.Iterator;
import net.one97.paytm.referral.utility.CommonUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class ScratchCardImagesList extends IJRPaytmDataModel {

    @SerializedName("bonusReward")
    private String bonusReward;

    @SerializedName("bonusRewardCard")
    private String bonusRewardCard;

    @SerializedName("goldBonusReward")
    private String goldBonusReward;

    @SerializedName("goldBonusRewardCard")
    private String goldBonusRewardCard;

    @SerializedName("path")
    private String path = "";

    @SerializedName("sclist")
    private ArrayList<String> sclist = null;

    @SerializedName("gold")
    private String gold = "";

    @SerializedName("luckyDraw")
    private String luckyDraw = "";

    @SerializedName("locked")
    private String locked = "";

    @SerializedName("deal")
    private String deal = "";

    @SerializedName("postTxn")
    private String postTxn = "";

    @SerializedName("unsupported")
    private String unsupported = "";

    @SerializedName("un_lucky_mega")
    private String un_lucky_mega = "";

    @SerializedName("lo_lucky_mega")
    private String lo_lucky_mega = "";

    @SerializedName("un_lucky")
    private String un_lucky = "";

    @SerializedName("lo_lucky")
    private String lo_lucky = "";

    @SerializedName("scratchCardList")
    private ArrayList<String> scratchCardList = null;

    @SerializedName("goldCard")
    private String goldCard = "";

    @SerializedName("luckyDrawCard")
    private String luckyDrawCard = "";

    @SerializedName("collectibleBg")
    private String collectibleBg = "";

    @SerializedName("luckyDrawTop")
    private String luckyDrawTop = "";

    @SerializedName("lockedCard")
    private String lockedCard = "";

    @SerializedName("unsupportedCard")
    private String unsupportedCard = "";

    @SerializedName("collectibleCard")
    private String collectibleCard = "";

    @SerializedName("dealCard")
    private String dealCard = "";

    @SerializedName("postTxnDeal")
    private String postTxnDeal = "";

    @SerializedName("sc_coins")
    private String sc_coins = "";

    @SerializedName("sc_cashback")
    private String sc_cashback = "";

    @SerializedName("sc_coins_img")
    private String sc_coins_img = "";

    @SerializedName("sc_cashback_img")
    private String sc_cashback_img = "";

    @SerializedName("un_lucky_mega_card")
    private String un_lucky_mega_card = "";

    @SerializedName("lo_lucky_mega_card")
    private String lo_lucky_mega_card = "";

    @SerializedName("un_lucky_card")
    private String un_lucky_card = "";

    @SerializedName("lo_lucky_card")
    private String lo_lucky_card = "";
    boolean isPPSFlow = false;

    public String getBonusRewardCard() {
        String str = getPath() + this.bonusReward;
        this.bonusRewardCard = str;
        return str;
    }

    public String getCollectibleBg() {
        return getPath() + this.collectibleBg;
    }

    public String getDealCard() {
        String str = getPath() + this.deal;
        this.dealCard = str;
        return str;
    }

    public String getGoldBonusRewardCard() {
        String str = getPath() + this.goldBonusReward;
        this.goldBonusRewardCard = str;
        return str;
    }

    public String getGoldCard() {
        String str = getPath() + this.gold;
        this.goldCard = str;
        return str;
    }

    public String getLockedCard() {
        String str = getPath() + this.locked;
        this.lockedCard = str;
        return str;
    }

    public String getLockedLuckyMegaReward() {
        String str = getPath() + this.lo_lucky_mega;
        this.lo_lucky_mega_card = str;
        return str;
    }

    public String getLockedLuckyWithoutMegaReward() {
        String str = getPath() + this.lo_lucky;
        this.lo_lucky_card = str;
        return str;
    }

    public String getLuckyDrawCard() {
        String str = getPath() + this.luckyDraw;
        this.luckyDrawCard = str;
        return str;
    }

    public String getLuckyDrawTop() {
        return getPath() + this.luckyDrawTop;
    }

    public String getPath() {
        if (this.isPPSFlow) {
            CommonUtility commonUtility = CommonUtility.eszJ2B0a;
            if (commonUtility.n84TFkA9() != null && !TextUtils.isEmpty(commonUtility.n84TFkA9())) {
                return commonUtility.n84TFkA9();
            }
        } else {
            CommonUtility commonUtility2 = CommonUtility.eszJ2B0a;
            if (commonUtility2.oyaOvpOs() != null && !TextUtils.isEmpty(commonUtility2.oyaOvpOs())) {
                return commonUtility2.oyaOvpOs();
            }
        }
        return this.path;
    }

    public String getPostTxnDeal() {
        String str = getPath() + this.postTxn;
        this.postTxnDeal = str;
        return str;
    }

    public String getSc_cashback_img() {
        String str = getPath() + this.sc_cashback;
        this.sc_cashback_img = str;
        return str;
    }

    public String getSc_coins_img() {
        String str = getPath() + this.sc_coins;
        this.sc_coins_img = str;
        return str;
    }

    public ArrayList<String> getScratchCardList() {
        ArrayList<String> arrayList = new ArrayList<>();
        ArrayList<String> arrayList2 = this.sclist;
        if (arrayList2 != null) {
            Iterator<String> it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList.add(getPath() + it2.next());
            }
        }
        this.scratchCardList = arrayList;
        return arrayList;
    }

    public String getUnScratchLuckyMegaReward() {
        String str = getPath() + this.un_lucky_mega;
        this.un_lucky_mega_card = str;
        return str;
    }

    public String getUnScratchLuckyWithoutMegaReward() {
        String str = getPath() + this.un_lucky;
        this.un_lucky_card = str;
        return str;
    }

    public String getUnsupportedCard() {
        String str = getPath() + this.unsupported;
        this.unsupportedCard = str;
        return str;
    }

    public boolean isPPSFlow() {
        return this.isPPSFlow;
    }

    public void setCollectibleBg(String str) {
        this.collectibleBg = str;
    }

    public void setIsPPSFlow(boolean z10) {
        this.isPPSFlow = z10;
    }

    public void setLocked(String str) {
        this.locked = str;
    }

    public void setLuckyDrawTop(String str) {
        this.luckyDrawTop = str;
    }

    public void setSclist(ArrayList<String> arrayList) {
        this.sclist = arrayList;
    }
}
