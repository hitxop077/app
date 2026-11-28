package p217h2;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lh2/ECK8f;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "enableOnMLP", "enableOnHome", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getEnableOnMLP", "()Ljava/lang/Boolean;", "getEnableOnHome", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ECK8f implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName("enableOnHome")
    private final Boolean enableOnHome;

    @SerializedName("enableOnMLP")
    private final Boolean enableOnMLP;

    public ECK8f(Boolean bool, Boolean bool2) {
        this.enableOnMLP = bool;
        this.enableOnHome = bool2;
    }

    public final Boolean getEnableOnHome() {
        return this.enableOnHome;
    }

    public final Boolean getEnableOnMLP() {
        return this.enableOnMLP;
    }
}
