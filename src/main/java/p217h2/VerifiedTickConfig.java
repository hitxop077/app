package p217h2;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: h2.Q5YIo, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J@\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\u0010R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b!\u0010\u0012R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b\"\u0010\u0012¨\u0006#"}, d2 = {"Lh2/Q5YIo;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "", "", "customTypes", "", "visibleOnScreens", "<init>", "(Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;)V", "Lh2/CuakH3s9;", "screen", "isScreenWhitelisted", "(Lh2/CuakH3s9;)Z", "component1", "()Ljava/lang/Boolean;", "component2", "()Ljava/util/List;", "component3", "copy", "(Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;)Lh2/Q5YIo;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "getEnabled", "Ljava/util/List;", "getCustomTypes", "getVisibleOnScreens", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class VerifiedTickConfig implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("customTypes")
    private final List<String> customTypes;

    @SerializedName(SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON)
    private final Boolean enabled;

    @SerializedName("screens")
    private final List<Integer> visibleOnScreens;

    public VerifiedTickConfig(Boolean bool, List<String> list, List<Integer> list2) {
        this.enabled = bool;
        this.customTypes = list;
        this.visibleOnScreens = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VerifiedTickConfig copy$default(VerifiedTickConfig verifiedTickConfig, Boolean bool, List list, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = verifiedTickConfig.enabled;
        }
        if ((i10 & 2) != 0) {
            list = verifiedTickConfig.customTypes;
        }
        if ((i10 & 4) != 0) {
            list2 = verifiedTickConfig.visibleOnScreens;
        }
        return verifiedTickConfig.copy(bool, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getEnabled() {
        return this.enabled;
    }

    public final List<String> component2() {
        return this.customTypes;
    }

    public final List<Integer> component3() {
        return this.visibleOnScreens;
    }

    public final VerifiedTickConfig copy(Boolean enabled, List<String> customTypes, List<Integer> visibleOnScreens) {
        return new VerifiedTickConfig(enabled, customTypes, visibleOnScreens);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VerifiedTickConfig)) {
            return false;
        }
        VerifiedTickConfig verifiedTickConfig = (VerifiedTickConfig) other;
        return Intrinsics.areEqual(this.enabled, verifiedTickConfig.enabled) && Intrinsics.areEqual(this.customTypes, verifiedTickConfig.customTypes) && Intrinsics.areEqual(this.visibleOnScreens, verifiedTickConfig.visibleOnScreens);
    }

    public final List<String> getCustomTypes() {
        return this.customTypes;
    }

    public final Boolean getEnabled() {
        return this.enabled;
    }

    public final List<Integer> getVisibleOnScreens() {
        return this.visibleOnScreens;
    }

    public int hashCode() {
        Boolean bool = this.enabled;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        List<String> list = this.customTypes;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<Integer> list2 = this.visibleOnScreens;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final boolean isScreenWhitelisted(CuakH3s9 screen) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        List<Integer> list = this.visibleOnScreens;
        if (list != null) {
            return list.contains(Integer.valueOf(screen.getScreenCode()));
        }
        return false;
    }

    public String toString() {
        return "VerifiedTickConfig(enabled=" + this.enabled + ", customTypes=" + this.customTypes + ", visibleOnScreens=" + this.visibleOnScreens + ")";
    }
}
