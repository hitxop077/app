package p475pg;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lpg/RFQ3AA8;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", "", "code", "Ljava/lang/String;", "getCode", "()Ljava/lang/String;", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RFQ3AA8 extends IJRPaytmDataModel {
    public static final int $stable = 0;

    @SerializedName("code")
    private final String code;

    public final String getCode() {
        return this.code;
    }
}
