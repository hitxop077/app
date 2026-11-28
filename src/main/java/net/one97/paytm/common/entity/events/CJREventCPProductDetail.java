package net.one97.paytm.common.entity.events;

import Ac.RFQ3AA8;
import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJREventCPProductDetail implements IJRDataModel {

    @SerializedName("imgurl")
    private String imageUrl;

    @SerializedName(RFQ3AA8.GTM_KEY_PDP_PID_TXT)
    private long pid;

    public String getImageUrl() {
        return this.imageUrl;
    }

    public long getPid() {
        return this.pid;
    }
}
