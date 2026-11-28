package net.one97.paytm.recharge.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/recharge/model/CJROSMetroSmartCard;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "<init>", "()V", "avmUrl", "", "getAvmUrl", "()Ljava/lang/String;", "setAvmUrl", "(Ljava/lang/String;)V", "visibility", "", "getVisibility", "()I", "setVisibility", "(I)V", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJROSMetroSmartCard extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("avm_url")
    private String avmUrl;

    @SerializedName("visibility")
    private int visibility = -1;

    public final String getAvmUrl() {
        return this.avmUrl;
    }

    public final int getVisibility() {
        return this.visibility;
    }

    public final void setAvmUrl(String str) {
        this.avmUrl = str;
    }

    public final void setVisibility(int i10) {
        this.visibility = i10;
    }
}
