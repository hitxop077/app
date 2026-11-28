package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/common/entity/shopping/CJRGroupDisplayValue;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "label", "", "key", "", "Lnet/one97/paytm/common/entity/shopping/CJRGroupDisplayValueKey;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getLabel", "()Ljava/lang/String;", "getKey", "()Ljava/util/List;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CJRGroupDisplayValue implements IJRDataModel {

    @SerializedName("key")
    private final List<CJRGroupDisplayValueKey> key;

    @SerializedName("label")
    private final String label;

    public CJRGroupDisplayValue() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CJRGroupDisplayValue copy$default(CJRGroupDisplayValue cJRGroupDisplayValue, String str, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cJRGroupDisplayValue.label;
        }
        if ((i10 & 2) != 0) {
            list = cJRGroupDisplayValue.key;
        }
        return cJRGroupDisplayValue.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public final List<CJRGroupDisplayValueKey> component2() {
        return this.key;
    }

    public final CJRGroupDisplayValue copy(String label, List<CJRGroupDisplayValueKey> key) {
        return new CJRGroupDisplayValue(label, key);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CJRGroupDisplayValue)) {
            return false;
        }
        CJRGroupDisplayValue cJRGroupDisplayValue = (CJRGroupDisplayValue) other;
        return Intrinsics.areEqual(this.label, cJRGroupDisplayValue.label) && Intrinsics.areEqual(this.key, cJRGroupDisplayValue.key);
    }

    public final List<CJRGroupDisplayValueKey> getKey() {
        return this.key;
    }

    public final String getLabel() {
        return this.label;
    }

    public int hashCode() {
        String str = this.label;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<CJRGroupDisplayValueKey> list = this.key;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "CJRGroupDisplayValue(label=" + this.label + ", key=" + this.key + ")";
    }

    public CJRGroupDisplayValue(String str, List<CJRGroupDisplayValueKey> list) {
        this.label = str;
        this.key = list;
    }

    public /* synthetic */ CJRGroupDisplayValue(String str, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : list);
    }
}
