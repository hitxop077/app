package net.one97.paytm.pluginupi.common.model.transaction;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;

/* JADX INFO: renamed from: net.one97.paytm.pluginupi.common.model.transaction.VVpVRy, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJJ\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b!\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\"\u0010\fR\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b#\u0010\fR\u0011\u0010$\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lnet/one97/paytm/pluginupi/common/model/transaction/VVpVRy;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "umn", "", "validityStartDate", "validityEndDate", "mandateState", "type", "<init>", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Long;", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Lnet/one97/paytm/pluginupi/common/model/transaction/VVpVRy;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getUmn", "Ljava/lang/Long;", "getValidityStartDate", "getValidityEndDate", "getMandateState", "getType", "isRecurring", "()Z", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MandateDetails extends net.one97.paytm.pluginupi.common.model.SFMiYa {
    public static final int $stable = 0;

    @SerializedName("mandateState")
    private final String mandateState;

    @SerializedName("type")
    private final String type;

    @SerializedName("umn")
    private final String umn;

    @SerializedName("validityEndDate")
    private final Long validityEndDate;

    @SerializedName("validityStartDate")
    private final Long validityStartDate;

    public MandateDetails(String str, Long l10, Long l11, String str2, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.umn = str;
        this.validityStartDate = l10;
        this.validityEndDate = l11;
        this.mandateState = str2;
        this.type = type;
    }

    public static /* synthetic */ MandateDetails copy$default(MandateDetails mandateDetails, String str, Long l10, Long l11, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = mandateDetails.umn;
        }
        if ((i10 & 2) != 0) {
            l10 = mandateDetails.validityStartDate;
        }
        if ((i10 & 4) != 0) {
            l11 = mandateDetails.validityEndDate;
        }
        if ((i10 & 8) != 0) {
            str2 = mandateDetails.mandateState;
        }
        if ((i10 & 16) != 0) {
            str3 = mandateDetails.type;
        }
        String str4 = str3;
        Long l12 = l11;
        return mandateDetails.copy(str, l10, l12, str2, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUmn() {
        return this.umn;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getValidityStartDate() {
        return this.validityStartDate;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getValidityEndDate() {
        return this.validityEndDate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMandateState() {
        return this.mandateState;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final MandateDetails copy(String umn, Long validityStartDate, Long validityEndDate, String mandateState, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new MandateDetails(umn, validityStartDate, validityEndDate, mandateState, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MandateDetails)) {
            return false;
        }
        MandateDetails mandateDetails = (MandateDetails) other;
        return Intrinsics.areEqual(this.umn, mandateDetails.umn) && Intrinsics.areEqual(this.validityStartDate, mandateDetails.validityStartDate) && Intrinsics.areEqual(this.validityEndDate, mandateDetails.validityEndDate) && Intrinsics.areEqual(this.mandateState, mandateDetails.mandateState) && Intrinsics.areEqual(this.type, mandateDetails.type);
    }

    public final String getMandateState() {
        return this.mandateState;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUmn() {
        return this.umn;
    }

    public final Long getValidityEndDate() {
        return this.validityEndDate;
    }

    public final Long getValidityStartDate() {
        return this.validityStartDate;
    }

    public int hashCode() {
        String str = this.umn;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l10 = this.validityStartDate;
        int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.validityEndDate;
        int iHashCode3 = (iHashCode2 + (l11 == null ? 0 : l11.hashCode())) * 31;
        String str2 = this.mandateState;
        return ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.type.hashCode();
    }

    public final boolean isRecurring() {
        return Intrinsics.areEqual(this.type, PostPaymentConstants.MANDATE_TYPE_RM);
    }

    public String toString() {
        return "MandateDetails(umn=" + this.umn + ", validityStartDate=" + this.validityStartDate + ", validityEndDate=" + this.validityEndDate + ", mandateState=" + this.mandateState + ", type=" + this.type + ")";
    }
}
