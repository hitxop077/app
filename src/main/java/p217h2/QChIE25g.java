package p217h2;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lh2/QChIE25g;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "", "ttl", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Long;)V", "Ljava/lang/Boolean;", "getEnabled", "()Ljava/lang/Boolean;", "Ljava/lang/Long;", "getTtl", "()Ljava/lang/Long;", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QChIE25g implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName(SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON)
    private final Boolean enabled;

    @SerializedName("ttl")
    private final Long ttl;

    public QChIE25g(Boolean bool, Long l10) {
        this.enabled = bool;
        this.ttl = l10;
    }

    public final Boolean getEnabled() {
        return this.enabled;
    }

    public final Long getTtl() {
        return this.ttl;
    }
}
