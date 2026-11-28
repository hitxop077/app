package net.one97.paytm.nativesdk.instruments.debitCreditcard.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class EmiDetail {

    @SerializedName("emiChannelInfos")
    @Expose
    private List<EmiChannelInfo> emiChannelInfos = null;

    public List<EmiChannelInfo> getEmiChannelInfos() {
        return this.emiChannelInfos;
    }

    public void setEmiChannelInfos(List<EmiChannelInfo> list) {
        this.emiChannelInfos = list;
    }
}
