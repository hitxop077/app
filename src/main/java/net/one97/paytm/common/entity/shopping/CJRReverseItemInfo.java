package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRReverseItemInfo implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName(SFMiYa.KEY_SEATS_INFO)
    private CJRExchangeInfo exchangeInfo;

    @SerializedName("exchangeSubtitle")
    private String exchangeSubtitle;

    @SerializedName("exchangeText")
    private String exchangeText;

    @SerializedName("exchangeTitle")
    private String exchangeTitle;

    @SerializedName("status")
    private String status;

    public CJRExchangeInfo getExchangeInfo() {
        return this.exchangeInfo;
    }

    public String getExchangeSubtitle() {
        return this.exchangeSubtitle;
    }

    public String getExchangeText() {
        return this.exchangeText;
    }

    public String getExchangeTitle() {
        return this.exchangeTitle;
    }

    public String getStatus() {
        return this.status;
    }

    public void setExchangeInfo(CJRExchangeInfo cJRExchangeInfo) {
        this.exchangeInfo = cJRExchangeInfo;
    }

    public void setExchangeSubtitle(String str) {
        this.exchangeSubtitle = str;
    }

    public void setExchangeText(String str) {
        this.exchangeText = str;
    }

    public void setExchangeTitle(String str) {
        this.exchangeTitle = str;
    }

    public void setStatus(String str) {
        this.status = str;
    }
}
