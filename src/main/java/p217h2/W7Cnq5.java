package p217h2;

import com.google.gson.annotations.SerializedName;
import com.paytm.android.chat.utils.Jg4Z0Io9;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B?\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lh2/W7Cnq5;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "", "customTypes", "", "limit", "ttl", "rollout", "", SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "<init>", "(Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;)V", SFMiYa.KEY_CAMEL_CASE_CUSTOMER_ID, "isEligibleForRollout", "(Ljava/lang/String;)Z", "Ljava/util/List;", "getCustomTypes", "()Ljava/util/List;", "Ljava/lang/Integer;", "getLimit", "()Ljava/lang/Integer;", "getTtl", "getRollout", "Ljava/lang/Boolean;", "getEnabled", "()Ljava/lang/Boolean;", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class W7Cnq5 implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("custom_types")
    private final List<String> customTypes;

    @SerializedName(SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON)
    private final Boolean enabled;

    @SerializedName("limit")
    private final Integer limit;

    @SerializedName("rollout")
    private final Integer rollout;

    @SerializedName("ttl")
    private final Integer ttl;

    public W7Cnq5(List<String> list, Integer num, Integer num2, Integer num3, Boolean bool) {
        this.customTypes = list;
        this.limit = num;
        this.ttl = num2;
        this.rollout = num3;
        this.enabled = bool;
    }

    public final List<String> getCustomTypes() {
        return this.customTypes;
    }

    public final Boolean getEnabled() {
        return this.enabled;
    }

    public final Integer getLimit() {
        return this.limit;
    }

    public final Integer getRollout() {
        return this.rollout;
    }

    public final Integer getTtl() {
        return this.ttl;
    }

    public final boolean isEligibleForRollout(String customerId) {
        Intrinsics.checkNotNullParameter(customerId, "customerId");
        return Jg4Z0Io9.eszJ2B0a.eszJ2B0a(this.rollout, customerId) && Intrinsics.areEqual(this.enabled, Boolean.TRUE);
    }
}
