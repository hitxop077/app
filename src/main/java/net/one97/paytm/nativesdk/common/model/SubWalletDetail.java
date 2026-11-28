package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class SubWalletDetail extends BaseDataModel {

    @SerializedName(SFConstants.UPI_LITE_BALANCE)
    private String balance;

    @SerializedName("displayName")
    private String displayName;

    @SerializedName(SFMiYa.KEY_CONTACT_IMAGEURL)
    private String imageUrl;

    public String getBalance() {
        return this.balance;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public void setBalance(String str) {
        this.balance = str;
    }

    public void setDisplayName(String str) {
        this.displayName = str;
    }

    public void setImageUrl(String str) {
        this.imageUrl = str;
    }
}
