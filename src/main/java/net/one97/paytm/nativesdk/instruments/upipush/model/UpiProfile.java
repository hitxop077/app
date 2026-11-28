package net.one97.paytm.nativesdk.instruments.upipush.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import net.one97.paytm.nativesdk.instruments.upi_wallet.model.LRNDetail;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010*\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0011\u0010,\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003J\\\u0010-\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010.J\u0013\u0010/\u001a\u00020\u00052\b\u00100\u001a\u0004\u0018\u000101HÖ\u0003J\t\u00102\u001a\u000203HÖ\u0001J\t\u00104\u001a\u00020\bHÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R \u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR \u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R&\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u00065"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/upipush/model/UpiProfile;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "respDetails", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/ResponseDetails;", "upiOnboarding", "", "onboardNewUPIBankAcct", "priority", "", "lrnDetails", "Lnet/one97/paytm/nativesdk/instruments/upi_wallet/model/LRNDetail;", "circleDetails", "", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;", "<init>", "(Lnet/one97/paytm/nativesdk/instruments/upipush/model/ResponseDetails;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lnet/one97/paytm/nativesdk/instruments/upi_wallet/model/LRNDetail;Ljava/util/List;)V", "getRespDetails", "()Lnet/one97/paytm/nativesdk/instruments/upipush/model/ResponseDetails;", "setRespDetails", "(Lnet/one97/paytm/nativesdk/instruments/upipush/model/ResponseDetails;)V", "getUpiOnboarding", "()Ljava/lang/Boolean;", "setUpiOnboarding", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getOnboardNewUPIBankAcct", "setOnboardNewUPIBankAcct", "getPriority", "()Ljava/lang/String;", "setPriority", "(Ljava/lang/String;)V", "getLrnDetails", "()Lnet/one97/paytm/nativesdk/instruments/upi_wallet/model/LRNDetail;", "setLrnDetails", "(Lnet/one97/paytm/nativesdk/instruments/upi_wallet/model/LRNDetail;)V", "getCircleDetails", "()Ljava/util/List;", "setCircleDetails", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Lnet/one97/paytm/nativesdk/instruments/upipush/model/ResponseDetails;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lnet/one97/paytm/nativesdk/instruments/upi_wallet/model/LRNDetail;Ljava/util/List;)Lnet/one97/paytm/nativesdk/instruments/upipush/model/UpiProfile;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiProfile extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName("circleDetails")
    private List<VpaBankAccountDetail> circleDetails;

    @SerializedName("lrnDetails")
    private LRNDetail lrnDetails;

    @SerializedName("onboardNewUPIBankAcct")
    private Boolean onboardNewUPIBankAcct;

    @SerializedName("priority")
    private String priority;

    @SerializedName("respDetails")
    private ResponseDetails respDetails;

    @SerializedName("upiOnboarding")
    private Boolean upiOnboarding;

    public /* synthetic */ UpiProfile(ResponseDetails responseDetails, Boolean bool, Boolean bool2, String str, LRNDetail lRNDetail, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(responseDetails, bool, bool2, str, lRNDetail, (i10 & 32) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UpiProfile copy$default(UpiProfile upiProfile, ResponseDetails responseDetails, Boolean bool, Boolean bool2, String str, LRNDetail lRNDetail, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            responseDetails = upiProfile.respDetails;
        }
        if ((i10 & 2) != 0) {
            bool = upiProfile.upiOnboarding;
        }
        if ((i10 & 4) != 0) {
            bool2 = upiProfile.onboardNewUPIBankAcct;
        }
        if ((i10 & 8) != 0) {
            str = upiProfile.priority;
        }
        if ((i10 & 16) != 0) {
            lRNDetail = upiProfile.lrnDetails;
        }
        if ((i10 & 32) != 0) {
            list = upiProfile.circleDetails;
        }
        LRNDetail lRNDetail2 = lRNDetail;
        List list2 = list;
        return upiProfile.copy(responseDetails, bool, bool2, str, lRNDetail2, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ResponseDetails getRespDetails() {
        return this.respDetails;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getUpiOnboarding() {
        return this.upiOnboarding;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getOnboardNewUPIBankAcct() {
        return this.onboardNewUPIBankAcct;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPriority() {
        return this.priority;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LRNDetail getLrnDetails() {
        return this.lrnDetails;
    }

    public final List<VpaBankAccountDetail> component6() {
        return this.circleDetails;
    }

    public final UpiProfile copy(ResponseDetails respDetails, Boolean upiOnboarding, Boolean onboardNewUPIBankAcct, String priority, LRNDetail lrnDetails, List<VpaBankAccountDetail> circleDetails) {
        return new UpiProfile(respDetails, upiOnboarding, onboardNewUPIBankAcct, priority, lrnDetails, circleDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiProfile)) {
            return false;
        }
        UpiProfile upiProfile = (UpiProfile) other;
        return Intrinsics.areEqual(this.respDetails, upiProfile.respDetails) && Intrinsics.areEqual(this.upiOnboarding, upiProfile.upiOnboarding) && Intrinsics.areEqual(this.onboardNewUPIBankAcct, upiProfile.onboardNewUPIBankAcct) && Intrinsics.areEqual(this.priority, upiProfile.priority) && Intrinsics.areEqual(this.lrnDetails, upiProfile.lrnDetails) && Intrinsics.areEqual(this.circleDetails, upiProfile.circleDetails);
    }

    public final List<VpaBankAccountDetail> getCircleDetails() {
        return this.circleDetails;
    }

    public final LRNDetail getLrnDetails() {
        return this.lrnDetails;
    }

    public final Boolean getOnboardNewUPIBankAcct() {
        return this.onboardNewUPIBankAcct;
    }

    public final String getPriority() {
        return this.priority;
    }

    public final ResponseDetails getRespDetails() {
        return this.respDetails;
    }

    public final Boolean getUpiOnboarding() {
        return this.upiOnboarding;
    }

    public int hashCode() {
        ResponseDetails responseDetails = this.respDetails;
        int iHashCode = (responseDetails == null ? 0 : responseDetails.hashCode()) * 31;
        Boolean bool = this.upiOnboarding;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.onboardNewUPIBankAcct;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str = this.priority;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        LRNDetail lRNDetail = this.lrnDetails;
        int iHashCode5 = (iHashCode4 + (lRNDetail == null ? 0 : lRNDetail.hashCode())) * 31;
        List<VpaBankAccountDetail> list = this.circleDetails;
        return iHashCode5 + (list != null ? list.hashCode() : 0);
    }

    public final void setCircleDetails(List<VpaBankAccountDetail> list) {
        this.circleDetails = list;
    }

    public final void setLrnDetails(LRNDetail lRNDetail) {
        this.lrnDetails = lRNDetail;
    }

    public final void setOnboardNewUPIBankAcct(Boolean bool) {
        this.onboardNewUPIBankAcct = bool;
    }

    public final void setPriority(String str) {
        this.priority = str;
    }

    public final void setRespDetails(ResponseDetails responseDetails) {
        this.respDetails = responseDetails;
    }

    public final void setUpiOnboarding(Boolean bool) {
        this.upiOnboarding = bool;
    }

    public String toString() {
        return "UpiProfile(respDetails=" + this.respDetails + ", upiOnboarding=" + this.upiOnboarding + ", onboardNewUPIBankAcct=" + this.onboardNewUPIBankAcct + ", priority=" + this.priority + ", lrnDetails=" + this.lrnDetails + ", circleDetails=" + this.circleDetails + ")";
    }

    public UpiProfile(ResponseDetails responseDetails, Boolean bool, Boolean bool2, String str, LRNDetail lRNDetail, List<VpaBankAccountDetail> list) {
        this.respDetails = responseDetails;
        this.upiOnboarding = bool;
        this.onboardNewUPIBankAcct = bool2;
        this.priority = str;
        this.lrnDetails = lRNDetail;
        this.circleDetails = list;
    }
}
