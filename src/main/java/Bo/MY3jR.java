package Bo;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\f\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\r\u0010\u000bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\t\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u000f"}, d2 = {"LBo/MY3jR;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "minAmount", SFMiYa.INTENT_QUERY, "qrExpire", "qrTs", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "getMinAmount", "()Ljava/lang/String;", "getQuery", "getQrExpire", "getQrTs", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MY3jR extends net.one97.paytm.pluginupi.common.model.SFMiYa {

    @SerializedName("mam")
    private final String minAmount;

    @SerializedName("qrExpire")
    private final String qrExpire;

    @SerializedName("qrTs")
    private final String qrTs;

    @SerializedName(SFMiYa.INTENT_QUERY)
    private final String query;

    public MY3jR(String str, String str2, String str3, String str4) {
        this.minAmount = str;
        this.query = str2;
        this.qrExpire = str3;
        this.qrTs = str4;
    }

    public final String getMinAmount() {
        return this.minAmount;
    }

    public final String getQrExpire() {
        return this.qrExpire;
    }

    public final String getQrTs() {
        return this.qrTs;
    }

    public final String getQuery() {
        return this.query;
    }
}
