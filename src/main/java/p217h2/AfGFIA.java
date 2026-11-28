package p217h2;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\b\u001a\u0004\b\u000b\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"Lh2/AfGFIA;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "enableOfflineFailure", "enableOfflinePending", "enableOfflineSuccess", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getEnableOfflineFailure", "()Ljava/lang/Boolean;", "getEnableOfflinePending", "getEnableOfflineSuccess", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AfGFIA implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName("enable_offline_failure")
    private final Boolean enableOfflineFailure;

    @SerializedName("enable_offline_pending")
    private final Boolean enableOfflinePending;

    @SerializedName("enable_offline_success")
    private final Boolean enableOfflineSuccess;

    public AfGFIA(Boolean bool, Boolean bool2, Boolean bool3) {
        this.enableOfflineFailure = bool;
        this.enableOfflinePending = bool2;
        this.enableOfflineSuccess = bool3;
    }

    public final Boolean getEnableOfflineFailure() {
        return this.enableOfflineFailure;
    }

    public final Boolean getEnableOfflinePending() {
        return this.enableOfflinePending;
    }

    public final Boolean getEnableOfflineSuccess() {
        return this.enableOfflineSuccess;
    }
}
