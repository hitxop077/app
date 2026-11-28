package p524r4;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: r4.SFMiYa, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ@\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\u001f\u0010\u000e¨\u0006 "}, d2 = {"Lr4/SFMiYa;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "enableLongPress", "", "Lr4/RFQ3AA8;", "ctas", "", "reminderCustomTypes", "<init>", "(Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;)V", "component1", "()Ljava/lang/Boolean;", "component2", "()Ljava/util/List;", "component3", "copy", "(Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;)Lr4/SFMiYa;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "getEnableLongPress", "Ljava/util/List;", "getCtas", "getReminderCustomTypes", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LongPressSheetConfig implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("ctas")
    private final List<CTAConfig> ctas;

    @SerializedName("enableLongPress")
    private final Boolean enableLongPress;

    @SerializedName("rmdrCstmType")
    private final List<String> reminderCustomTypes;

    public LongPressSheetConfig() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LongPressSheetConfig copy$default(LongPressSheetConfig longPressSheetConfig, Boolean bool, List list, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = longPressSheetConfig.enableLongPress;
        }
        if ((i10 & 2) != 0) {
            list = longPressSheetConfig.ctas;
        }
        if ((i10 & 4) != 0) {
            list2 = longPressSheetConfig.reminderCustomTypes;
        }
        return longPressSheetConfig.copy(bool, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getEnableLongPress() {
        return this.enableLongPress;
    }

    public final List<CTAConfig> component2() {
        return this.ctas;
    }

    public final List<String> component3() {
        return this.reminderCustomTypes;
    }

    public final LongPressSheetConfig copy(Boolean enableLongPress, List<CTAConfig> ctas, List<String> reminderCustomTypes) {
        return new LongPressSheetConfig(enableLongPress, ctas, reminderCustomTypes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LongPressSheetConfig)) {
            return false;
        }
        LongPressSheetConfig longPressSheetConfig = (LongPressSheetConfig) other;
        return Intrinsics.areEqual(this.enableLongPress, longPressSheetConfig.enableLongPress) && Intrinsics.areEqual(this.ctas, longPressSheetConfig.ctas) && Intrinsics.areEqual(this.reminderCustomTypes, longPressSheetConfig.reminderCustomTypes);
    }

    public final List<CTAConfig> getCtas() {
        return this.ctas;
    }

    public final Boolean getEnableLongPress() {
        return this.enableLongPress;
    }

    public final List<String> getReminderCustomTypes() {
        return this.reminderCustomTypes;
    }

    public int hashCode() {
        Boolean bool = this.enableLongPress;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        List<CTAConfig> list = this.ctas;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.reminderCustomTypes;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "LongPressSheetConfig(enableLongPress=" + this.enableLongPress + ", ctas=" + this.ctas + ", reminderCustomTypes=" + this.reminderCustomTypes + ")";
    }

    public LongPressSheetConfig(Boolean bool, List<CTAConfig> list, List<String> list2) {
        this.enableLongPress = bool;
        this.ctas = list;
        this.reminderCustomTypes = list2;
    }

    public /* synthetic */ LongPressSheetConfig(Boolean bool, List list, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : bool, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : list2);
    }
}
