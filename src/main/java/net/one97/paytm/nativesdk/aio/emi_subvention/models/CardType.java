package net.one97.paytm.nativesdk.aio.emi_subvention.models;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class CardType implements Serializable {

    @SerializedName("cardLabel")
    @Expose
    private String cardLabel;

    @SerializedName("cardType")
    @Expose
    private String cardType;

    public String getCardLabel() {
        return this.cardLabel;
    }

    public String getCardType() {
        return this.cardType;
    }

    public void setCardLabel(String str) {
        this.cardLabel = str;
    }

    public void setCardType(String str) {
        this.cardType = str;
    }
}
