package net.one97.paytm.nativesdk.instruments.upipush.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/upipush/model/SubHeader2;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "subHeaderText", "", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getSubHeaderText", "()Ljava/lang/String;", "setSubHeaderText", "(Ljava/lang/String;)V", "getType", "setType", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SubHeader2 extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName("text")
    private String subHeaderText;

    @SerializedName("type")
    private String type;

    public SubHeader2() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ SubHeader2 copy$default(SubHeader2 subHeader2, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = subHeader2.subHeaderText;
        }
        if ((i10 & 2) != 0) {
            str2 = subHeader2.type;
        }
        return subHeader2.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSubHeaderText() {
        return this.subHeaderText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final SubHeader2 copy(String subHeaderText, String type) {
        return new SubHeader2(subHeaderText, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubHeader2)) {
            return false;
        }
        SubHeader2 subHeader2 = (SubHeader2) other;
        return Intrinsics.areEqual(this.subHeaderText, subHeader2.subHeaderText) && Intrinsics.areEqual(this.type, subHeader2.type);
    }

    public final String getSubHeaderText() {
        return this.subHeaderText;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.subHeaderText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.type;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setSubHeaderText(String str) {
        this.subHeaderText = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public String toString() {
        return "SubHeader2(subHeaderText=" + this.subHeaderText + ", type=" + this.type + ")";
    }

    public /* synthetic */ SubHeader2(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2);
    }

    public SubHeader2(String str, String str2) {
        this.subHeaderText = str;
        this.type = str2;
    }
}
