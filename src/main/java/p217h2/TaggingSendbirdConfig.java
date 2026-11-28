package p217h2;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: h2.VX4rr, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, d2 = {"Lh2/VX4rr;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "shouldCheckSbIdCharCount", "", "sbIdCharCount", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Integer;)V", "component1", "()Ljava/lang/Boolean;", "component2", "()Ljava/lang/Integer;", "copy", "(Ljava/lang/Boolean;Ljava/lang/Integer;)Lh2/VX4rr;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "getShouldCheckSbIdCharCount", "Ljava/lang/Integer;", "getSbIdCharCount", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TaggingSendbirdConfig implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName("sendbirdIdCharCount")
    private final Integer sbIdCharCount;

    @SerializedName("enableSendbirdIdCharCount")
    private final Boolean shouldCheckSbIdCharCount;

    public TaggingSendbirdConfig() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ TaggingSendbirdConfig copy$default(TaggingSendbirdConfig taggingSendbirdConfig, Boolean bool, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = taggingSendbirdConfig.shouldCheckSbIdCharCount;
        }
        if ((i10 & 2) != 0) {
            num = taggingSendbirdConfig.sbIdCharCount;
        }
        return taggingSendbirdConfig.copy(bool, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getShouldCheckSbIdCharCount() {
        return this.shouldCheckSbIdCharCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getSbIdCharCount() {
        return this.sbIdCharCount;
    }

    public final TaggingSendbirdConfig copy(Boolean shouldCheckSbIdCharCount, Integer sbIdCharCount) {
        return new TaggingSendbirdConfig(shouldCheckSbIdCharCount, sbIdCharCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TaggingSendbirdConfig)) {
            return false;
        }
        TaggingSendbirdConfig taggingSendbirdConfig = (TaggingSendbirdConfig) other;
        return Intrinsics.areEqual(this.shouldCheckSbIdCharCount, taggingSendbirdConfig.shouldCheckSbIdCharCount) && Intrinsics.areEqual(this.sbIdCharCount, taggingSendbirdConfig.sbIdCharCount);
    }

    public final Integer getSbIdCharCount() {
        return this.sbIdCharCount;
    }

    public final Boolean getShouldCheckSbIdCharCount() {
        return this.shouldCheckSbIdCharCount;
    }

    public int hashCode() {
        Boolean bool = this.shouldCheckSbIdCharCount;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.sbIdCharCount;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "TaggingSendbirdConfig(shouldCheckSbIdCharCount=" + this.shouldCheckSbIdCharCount + ", sbIdCharCount=" + this.sbIdCharCount + ")";
    }

    public TaggingSendbirdConfig(Boolean bool, Integer num) {
        this.shouldCheckSbIdCharCount = bool;
        this.sbIdCharCount = num;
    }

    public /* synthetic */ TaggingSendbirdConfig(Boolean bool, Integer num, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? Boolean.FALSE : bool, (i10 & 2) != 0 ? null : num);
    }
}
