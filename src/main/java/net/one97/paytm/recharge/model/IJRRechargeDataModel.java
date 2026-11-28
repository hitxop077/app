package net.one97.paytm.recharge.model;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001c\u0010\u000b\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016R \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000f"}, d2 = {"Lnet/one97/paytm/recharge/model/IJRRechargeDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", "rawResponse", "", "getRawResponse", "()Ljava/lang/String;", "setRawResponse", "(Ljava/lang/String;)V", "parseResponse", "p0", "p1", "Lcom/google/gson/Gson;", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class IJRRechargeDataModel extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("rawResponse")
    private String rawResponse;

    public final String getRawResponse() {
        return this.rawResponse;
    }

    @Override // com.paytm.network.model.IJRPaytmDataModel
    public IJRPaytmDataModel parseResponse(String p10, Gson p11) throws Exception {
        IJRPaytmDataModel response = super.parseResponse(p10, p11);
        if (response instanceof IJRRechargeDataModel) {
            ((IJRRechargeDataModel) response).rawResponse = p10;
        }
        Intrinsics.checkNotNull(response);
        return response;
    }

    public final void setRawResponse(String str) {
        this.rawResponse = str;
    }
}
