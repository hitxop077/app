package p340l2;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: l2.RFQ3AA8, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\"B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J8\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0010J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\u0010¨\u0006#"}, d2 = {"Ll2/RFQ3AA8;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Ll2/RFQ3AA8$MY3jR;", "operation", "", "Ll2/MY3jR;", "splitData", "", "splitName", "<init>", "(Ll2/RFQ3AA8$MY3jR;Ljava/util/List;Ljava/lang/String;)V", "component1", "()Ll2/RFQ3AA8$MY3jR;", "component2", "()Ljava/util/List;", "component3", "()Ljava/lang/String;", "copy", "(Ll2/RFQ3AA8$MY3jR;Ljava/util/List;Ljava/lang/String;)Ll2/RFQ3AA8;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ll2/RFQ3AA8$MY3jR;", "getOperation", "Ljava/util/List;", "getSplitData", "Ljava/lang/String;", "getSplitName", "MY3jR", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpdateSplitRequest implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("operation")
    private final MY3jR operation;

    @SerializedName("splitData")
    private final List<p340l2.MY3jR> splitData;

    @SerializedName("splitName")
    private final String splitName;

    /* JADX INFO: renamed from: l2.RFQ3AA8$MY3jR */
    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        PAY,
        FULFILLED,
        DEACTIVATE,
        RENAME;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UpdateSplitRequest(MY3jR operation, List<? extends p340l2.MY3jR> list, String str) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        this.operation = operation;
        this.splitData = list;
        this.splitName = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UpdateSplitRequest copy$default(UpdateSplitRequest updateSplitRequest, MY3jR mY3jR, List list, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            mY3jR = updateSplitRequest.operation;
        }
        if ((i10 & 2) != 0) {
            list = updateSplitRequest.splitData;
        }
        if ((i10 & 4) != 0) {
            str = updateSplitRequest.splitName;
        }
        return updateSplitRequest.copy(mY3jR, list, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MY3jR getOperation() {
        return this.operation;
    }

    public final List<p340l2.MY3jR> component2() {
        return this.splitData;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSplitName() {
        return this.splitName;
    }

    public final UpdateSplitRequest copy(MY3jR operation, List<? extends p340l2.MY3jR> splitData, String splitName) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        return new UpdateSplitRequest(operation, splitData, splitName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateSplitRequest)) {
            return false;
        }
        UpdateSplitRequest updateSplitRequest = (UpdateSplitRequest) other;
        return this.operation == updateSplitRequest.operation && Intrinsics.areEqual(this.splitData, updateSplitRequest.splitData) && Intrinsics.areEqual(this.splitName, updateSplitRequest.splitName);
    }

    public final MY3jR getOperation() {
        return this.operation;
    }

    public final List<p340l2.MY3jR> getSplitData() {
        return this.splitData;
    }

    public final String getSplitName() {
        return this.splitName;
    }

    public int hashCode() {
        int iHashCode = this.operation.hashCode() * 31;
        List<p340l2.MY3jR> list = this.splitData;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.splitName;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "UpdateSplitRequest(operation=" + this.operation + ", splitData=" + this.splitData + ", splitName=" + this.splitName + ")";
    }

    public /* synthetic */ UpdateSplitRequest(MY3jR mY3jR, List list, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(mY3jR, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : str);
    }
}
