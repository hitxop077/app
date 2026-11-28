package net.one97.paytm.common.entity.vipcashback;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lnet/one97/paytm/common/entity/vipcashback/CashbackVoucherDetailsResponse;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", "response", "Lnet/one97/paytm/common/entity/vipcashback/MyVoucherDetailsResData;", "getResponse", "()Lnet/one97/paytm/common/entity/vipcashback/MyVoucherDetailsResData;", "setResponse", "(Lnet/one97/paytm/common/entity/vipcashback/MyVoucherDetailsResData;)V", "status", "", "getStatus", "()Ljava/lang/String;", "setStatus", "(Ljava/lang/String;)V", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CashbackVoucherDetailsResponse extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("response")
    private MyVoucherDetailsResData response;

    @SerializedName("status")
    private String status;

    public final MyVoucherDetailsResData getResponse() {
        return this.response;
    }

    public final String getStatus() {
        return this.status;
    }

    public final void setResponse(MyVoucherDetailsResData myVoucherDetailsResData) {
        this.response = myVoucherDetailsResData;
    }

    public final void setStatus(String str) {
        this.status = str;
    }
}
