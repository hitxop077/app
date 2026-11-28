package I3;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"LI3/N1vNRFSd;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "", "title", "deeplink", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/Boolean;", "getEnabled", "()Ljava/lang/Boolean;", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getDeeplink", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class N1vNRFSd implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName("deeplink")
    private final String deeplink;

    @SerializedName(SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON)
    private final Boolean enabled;

    @SerializedName("title")
    private final String title;

    public N1vNRFSd(Boolean bool, String str, String str2) {
        this.enabled = bool;
        this.title = str;
        this.deeplink = str2;
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final Boolean getEnabled() {
        return this.enabled;
    }

    public final String getTitle() {
        return this.title;
    }
}
