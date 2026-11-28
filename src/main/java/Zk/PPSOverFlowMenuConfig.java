package Zk;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Zk.W7Cnq5, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u0003\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\f¨\u0006\u001c"}, d2 = {"LZk/W7Cnq5;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "isEnable", "", "LZk/Lx1jI;", "options", "<init>", "(ZLjava/util/List;)V", "component1", "()Z", "component2", "()Ljava/util/List;", "copy", "(ZLjava/util/List;)LZk/W7Cnq5;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Z", "Ljava/util/List;", "getOptions", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PPSOverFlowMenuConfig implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("isEnable")
    private final boolean isEnable;

    @SerializedName("options")
    private final List<PpsActionMenuCTAConfig> options;

    public PPSOverFlowMenuConfig(boolean z10, List<PpsActionMenuCTAConfig> options) {
        Intrinsics.checkNotNullParameter(options, "options");
        this.isEnable = z10;
        this.options = options;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PPSOverFlowMenuConfig copy$default(PPSOverFlowMenuConfig pPSOverFlowMenuConfig, boolean z10, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = pPSOverFlowMenuConfig.isEnable;
        }
        if ((i10 & 2) != 0) {
            list = pPSOverFlowMenuConfig.options;
        }
        return pPSOverFlowMenuConfig.copy(z10, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsEnable() {
        return this.isEnable;
    }

    public final List<PpsActionMenuCTAConfig> component2() {
        return this.options;
    }

    public final PPSOverFlowMenuConfig copy(boolean isEnable, List<PpsActionMenuCTAConfig> options) {
        Intrinsics.checkNotNullParameter(options, "options");
        return new PPSOverFlowMenuConfig(isEnable, options);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PPSOverFlowMenuConfig)) {
            return false;
        }
        PPSOverFlowMenuConfig pPSOverFlowMenuConfig = (PPSOverFlowMenuConfig) other;
        return this.isEnable == pPSOverFlowMenuConfig.isEnable && Intrinsics.areEqual(this.options, pPSOverFlowMenuConfig.options);
    }

    public final List<PpsActionMenuCTAConfig> getOptions() {
        return this.options;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.isEnable) * 31) + this.options.hashCode();
    }

    public final boolean isEnable() {
        return this.isEnable;
    }

    public String toString() {
        return "PPSOverFlowMenuConfig(isEnable=" + this.isEnable + ", options=" + this.options + ")";
    }
}
