package p217h2;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lh2/RNKsLmd;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "", "duration", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Integer;)V", "Ljava/lang/Boolean;", "getEnabled", "()Ljava/lang/Boolean;", "Ljava/lang/Integer;", "getDuration", "()Ljava/lang/Integer;", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RNKsLmd implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName("duration")
    private final Integer duration;

    @SerializedName(SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON)
    private final Boolean enabled;

    public RNKsLmd() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public final Integer getDuration() {
        return this.duration;
    }

    public final Boolean getEnabled() {
        return this.enabled;
    }

    public RNKsLmd(Boolean bool, Integer num) {
        this.enabled = bool;
        this.duration = num;
    }

    public /* synthetic */ RNKsLmd(Boolean bool, Integer num, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : bool, (i10 & 2) != 0 ? null : num);
    }
}
