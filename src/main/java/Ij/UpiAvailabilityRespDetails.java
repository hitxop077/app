package Ij;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.pluginupi.common.model.SFMiYa;

/* JADX INFO: renamed from: Ij.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0099\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0014J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0014J\u0018\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0014J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001dJ\u0018\u0010!\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b!\u0010\u0019J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u001dJ¨\u0001\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b%\u0010\u001fJ\u0010\u0010'\u001a\u00020&HÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020\u00022\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b+\u0010,R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010-\u001a\u0004\b\u0003\u0010\u0014\"\u0004\b.\u0010/R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010-\u001a\u0004\b0\u0010\u0014\"\u0004\b1\u0010/R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010-\u001a\u0004\b\u0005\u0010\u0014\"\u0004\b2\u0010/R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010-\u001a\u0004\b3\u0010\u0014\"\u0004\b4\u0010/R*\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u00105\u001a\u0004\b6\u0010\u0019\"\u0004\b7\u00108R*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u00105\u001a\u0004\b9\u0010\u0019\"\u0004\b:\u00108R\"\u0010\u000b\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010-\u001a\u0004\b;\u0010\u0014\"\u0004\b<\u0010/R$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010=\u001a\u0004\b>\u0010\u001d\"\u0004\b?\u0010@R$\u0010\r\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010A\u001a\u0004\bB\u0010\u001f\"\u0004\bC\u0010DR$\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010=\u001a\u0004\bE\u0010\u001d\"\u0004\bF\u0010@R*\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u00105\u001a\u0004\bG\u0010\u0019\"\u0004\bH\u00108R$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010=\u001a\u0004\bI\u0010\u001d\"\u0004\bJ\u0010@R\"\u0010L\u001a\u00020K8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010Q¨\u0006R"}, d2 = {"LIj/MY3jR;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "isUpiUser", "liteOnboardEligible", "isBankAccountAdded", "mPinSet", "", "", "onboardedPspName", "prefferedPspList", "creditBlocked", "shouldShowInterstitial", "upiProfileStatus", "upiCircleVpaExists", "upiCirclePrefferedPspNameList", "upiCircleSecondaryUser", "<init>", "(ZZZZLjava/util/List;Ljava/util/List;ZLjava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;)V", "component1", "()Z", "component2", "component3", "component4", "component5", "()Ljava/util/List;", "component6", "component7", "component8", "()Ljava/lang/Boolean;", "component9", "()Ljava/lang/String;", "component10", "component11", "component12", "copy", "(ZZZZLjava/util/List;Ljava/util/List;ZLjava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;)LIj/MY3jR;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Z", "setUpiUser", "(Z)V", "getLiteOnboardEligible", "setLiteOnboardEligible", "setBankAccountAdded", "getMPinSet", "setMPinSet", "Ljava/util/List;", "getOnboardedPspName", "setOnboardedPspName", "(Ljava/util/List;)V", "getPrefferedPspList", "setPrefferedPspList", "getCreditBlocked", "setCreditBlocked", "Ljava/lang/Boolean;", "getShouldShowInterstitial", "setShouldShowInterstitial", "(Ljava/lang/Boolean;)V", "Ljava/lang/String;", "getUpiProfileStatus", "setUpiProfileStatus", "(Ljava/lang/String;)V", "getUpiCircleVpaExists", "setUpiCircleVpaExists", "getUpiCirclePrefferedPspNameList", "setUpiCirclePrefferedPspNameList", "getUpiCircleSecondaryUser", "setUpiCircleSecondaryUser", "Lak/AAnYcst;", "recommended", "Lak/AAnYcst;", "getRecommended", "()Lak/AAnYcst;", "setRecommended", "(Lak/AAnYcst;)V", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiAvailabilityRespDetails extends SFMiYa {
    public static final int $stable = 8;

    @SerializedName("creditBlocked")
    private boolean creditBlocked;

    @SerializedName(SDKConstants.KEY_BANK_ACCOUNT_ADDED)
    private boolean isBankAccountAdded;

    @SerializedName("upiUser")
    private boolean isUpiUser;

    @SerializedName("liteOnboardEligible")
    private boolean liteOnboardEligible;

    @SerializedName("mpinSet")
    private boolean mPinSet;

    @SerializedName("onboardedPspNameList")
    private List<String> onboardedPspName;

    @SerializedName("prefferedPspNameList")
    private List<String> prefferedPspList;
    private p023ak.AAnYcst recommended;

    @SerializedName("masterKey")
    private Boolean shouldShowInterstitial;

    @SerializedName("upiCirclePrefferedPspNameList")
    private List<String> upiCirclePrefferedPspNameList;

    @SerializedName("upiCircleSecondaryUser")
    private Boolean upiCircleSecondaryUser;

    @SerializedName("upiCircleVpaExists")
    private Boolean upiCircleVpaExists;

    @SerializedName("upiProfileStatus")
    private String upiProfileStatus;

    public UpiAvailabilityRespDetails(boolean z10, boolean z11, boolean z12, boolean z13) {
        this(z10, z11, z12, z13, null, null, false, null, null, null, null, null, 4080, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UpiAvailabilityRespDetails copy$default(UpiAvailabilityRespDetails upiAvailabilityRespDetails, boolean z10, boolean z11, boolean z12, boolean z13, List list, List list2, boolean z14, Boolean bool, String str, Boolean bool2, List list3, Boolean bool3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = upiAvailabilityRespDetails.isUpiUser;
        }
        if ((i10 & 2) != 0) {
            z11 = upiAvailabilityRespDetails.liteOnboardEligible;
        }
        if ((i10 & 4) != 0) {
            z12 = upiAvailabilityRespDetails.isBankAccountAdded;
        }
        if ((i10 & 8) != 0) {
            z13 = upiAvailabilityRespDetails.mPinSet;
        }
        if ((i10 & 16) != 0) {
            list = upiAvailabilityRespDetails.onboardedPspName;
        }
        if ((i10 & 32) != 0) {
            list2 = upiAvailabilityRespDetails.prefferedPspList;
        }
        if ((i10 & 64) != 0) {
            z14 = upiAvailabilityRespDetails.creditBlocked;
        }
        if ((i10 & 128) != 0) {
            bool = upiAvailabilityRespDetails.shouldShowInterstitial;
        }
        if ((i10 & 256) != 0) {
            str = upiAvailabilityRespDetails.upiProfileStatus;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            bool2 = upiAvailabilityRespDetails.upiCircleVpaExists;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            list3 = upiAvailabilityRespDetails.upiCirclePrefferedPspNameList;
        }
        if ((i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
            bool3 = upiAvailabilityRespDetails.upiCircleSecondaryUser;
        }
        List list4 = list3;
        Boolean bool4 = bool3;
        String str2 = str;
        Boolean bool5 = bool2;
        boolean z15 = z14;
        Boolean bool6 = bool;
        List list5 = list;
        List list6 = list2;
        return upiAvailabilityRespDetails.copy(z10, z11, z12, z13, list5, list6, z15, bool6, str2, bool5, list4, bool4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsUpiUser() {
        return this.isUpiUser;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getUpiCircleVpaExists() {
        return this.upiCircleVpaExists;
    }

    public final List<String> component11() {
        return this.upiCirclePrefferedPspNameList;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Boolean getUpiCircleSecondaryUser() {
        return this.upiCircleSecondaryUser;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getLiteOnboardEligible() {
        return this.liteOnboardEligible;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsBankAccountAdded() {
        return this.isBankAccountAdded;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getMPinSet() {
        return this.mPinSet;
    }

    public final List<String> component5() {
        return this.onboardedPspName;
    }

    public final List<String> component6() {
        return this.prefferedPspList;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getCreditBlocked() {
        return this.creditBlocked;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getShouldShowInterstitial() {
        return this.shouldShowInterstitial;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getUpiProfileStatus() {
        return this.upiProfileStatus;
    }

    public final UpiAvailabilityRespDetails copy(boolean isUpiUser, boolean liteOnboardEligible, boolean isBankAccountAdded, boolean mPinSet, List<String> onboardedPspName, List<String> prefferedPspList, boolean creditBlocked, Boolean shouldShowInterstitial, String upiProfileStatus, Boolean upiCircleVpaExists, List<String> upiCirclePrefferedPspNameList, Boolean upiCircleSecondaryUser) {
        return new UpiAvailabilityRespDetails(isUpiUser, liteOnboardEligible, isBankAccountAdded, mPinSet, onboardedPspName, prefferedPspList, creditBlocked, shouldShowInterstitial, upiProfileStatus, upiCircleVpaExists, upiCirclePrefferedPspNameList, upiCircleSecondaryUser);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiAvailabilityRespDetails)) {
            return false;
        }
        UpiAvailabilityRespDetails upiAvailabilityRespDetails = (UpiAvailabilityRespDetails) other;
        return this.isUpiUser == upiAvailabilityRespDetails.isUpiUser && this.liteOnboardEligible == upiAvailabilityRespDetails.liteOnboardEligible && this.isBankAccountAdded == upiAvailabilityRespDetails.isBankAccountAdded && this.mPinSet == upiAvailabilityRespDetails.mPinSet && Intrinsics.areEqual(this.onboardedPspName, upiAvailabilityRespDetails.onboardedPspName) && Intrinsics.areEqual(this.prefferedPspList, upiAvailabilityRespDetails.prefferedPspList) && this.creditBlocked == upiAvailabilityRespDetails.creditBlocked && Intrinsics.areEqual(this.shouldShowInterstitial, upiAvailabilityRespDetails.shouldShowInterstitial) && Intrinsics.areEqual(this.upiProfileStatus, upiAvailabilityRespDetails.upiProfileStatus) && Intrinsics.areEqual(this.upiCircleVpaExists, upiAvailabilityRespDetails.upiCircleVpaExists) && Intrinsics.areEqual(this.upiCirclePrefferedPspNameList, upiAvailabilityRespDetails.upiCirclePrefferedPspNameList) && Intrinsics.areEqual(this.upiCircleSecondaryUser, upiAvailabilityRespDetails.upiCircleSecondaryUser);
    }

    public final boolean getCreditBlocked() {
        return this.creditBlocked;
    }

    public final boolean getLiteOnboardEligible() {
        return this.liteOnboardEligible;
    }

    public final boolean getMPinSet() {
        return this.mPinSet;
    }

    public final List<String> getOnboardedPspName() {
        return this.onboardedPspName;
    }

    public final List<String> getPrefferedPspList() {
        return this.prefferedPspList;
    }

    public final p023ak.AAnYcst getRecommended() {
        return this.recommended;
    }

    public final Boolean getShouldShowInterstitial() {
        return this.shouldShowInterstitial;
    }

    public final List<String> getUpiCirclePrefferedPspNameList() {
        return this.upiCirclePrefferedPspNameList;
    }

    public final Boolean getUpiCircleSecondaryUser() {
        return this.upiCircleSecondaryUser;
    }

    public final Boolean getUpiCircleVpaExists() {
        return this.upiCircleVpaExists;
    }

    public final String getUpiProfileStatus() {
        return this.upiProfileStatus;
    }

    public int hashCode() {
        int iHashCode = ((((((Boolean.hashCode(this.isUpiUser) * 31) + Boolean.hashCode(this.liteOnboardEligible)) * 31) + Boolean.hashCode(this.isBankAccountAdded)) * 31) + Boolean.hashCode(this.mPinSet)) * 31;
        List<String> list = this.onboardedPspName;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.prefferedPspList;
        int iHashCode3 = (((iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31) + Boolean.hashCode(this.creditBlocked)) * 31;
        Boolean bool = this.shouldShowInterstitial;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.upiProfileStatus;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool2 = this.upiCircleVpaExists;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        List<String> list3 = this.upiCirclePrefferedPspNameList;
        int iHashCode7 = (iHashCode6 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Boolean bool3 = this.upiCircleSecondaryUser;
        return iHashCode7 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final boolean isBankAccountAdded() {
        return this.isBankAccountAdded;
    }

    public final boolean isUpiUser() {
        return this.isUpiUser;
    }

    public final void setBankAccountAdded(boolean z10) {
        this.isBankAccountAdded = z10;
    }

    public final void setCreditBlocked(boolean z10) {
        this.creditBlocked = z10;
    }

    public final void setLiteOnboardEligible(boolean z10) {
        this.liteOnboardEligible = z10;
    }

    public final void setMPinSet(boolean z10) {
        this.mPinSet = z10;
    }

    public final void setOnboardedPspName(List<String> list) {
        this.onboardedPspName = list;
    }

    public final void setPrefferedPspList(List<String> list) {
        this.prefferedPspList = list;
    }

    public final void setRecommended(p023ak.AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(aAnYcst, "<set-?>");
        this.recommended = aAnYcst;
    }

    public final void setShouldShowInterstitial(Boolean bool) {
        this.shouldShowInterstitial = bool;
    }

    public final void setUpiCirclePrefferedPspNameList(List<String> list) {
        this.upiCirclePrefferedPspNameList = list;
    }

    public final void setUpiCircleSecondaryUser(Boolean bool) {
        this.upiCircleSecondaryUser = bool;
    }

    public final void setUpiCircleVpaExists(Boolean bool) {
        this.upiCircleVpaExists = bool;
    }

    public final void setUpiProfileStatus(String str) {
        this.upiProfileStatus = str;
    }

    public final void setUpiUser(boolean z10) {
        this.isUpiUser = z10;
    }

    public String toString() {
        return "UpiAvailabilityRespDetails(isUpiUser=" + this.isUpiUser + ", liteOnboardEligible=" + this.liteOnboardEligible + ", isBankAccountAdded=" + this.isBankAccountAdded + ", mPinSet=" + this.mPinSet + ", onboardedPspName=" + this.onboardedPspName + ", prefferedPspList=" + this.prefferedPspList + ", creditBlocked=" + this.creditBlocked + ", shouldShowInterstitial=" + this.shouldShowInterstitial + ", upiProfileStatus=" + this.upiProfileStatus + ", upiCircleVpaExists=" + this.upiCircleVpaExists + ", upiCirclePrefferedPspNameList=" + this.upiCirclePrefferedPspNameList + ", upiCircleSecondaryUser=" + this.upiCircleSecondaryUser + ")";
    }

    public UpiAvailabilityRespDetails(boolean z10, boolean z11, boolean z12, boolean z13, List<String> list) {
        this(z10, z11, z12, z13, list, null, false, null, null, null, null, null, 4064, null);
    }

    public UpiAvailabilityRespDetails(boolean z10, boolean z11, boolean z12, boolean z13, List<String> list, List<String> list2) {
        this(z10, z11, z12, z13, list, list2, false, null, null, null, null, null, 4032, null);
    }

    public UpiAvailabilityRespDetails(boolean z10, boolean z11, boolean z12, boolean z13, List<String> list, List<String> list2, boolean z14) {
        this(z10, z11, z12, z13, list, list2, z14, null, null, null, null, null, 3968, null);
    }

    public UpiAvailabilityRespDetails(boolean z10, boolean z11, boolean z12, boolean z13, List<String> list, List<String> list2, boolean z14, Boolean bool) {
        this(z10, z11, z12, z13, list, list2, z14, bool, null, null, null, null, 3840, null);
    }

    public UpiAvailabilityRespDetails(boolean z10, boolean z11, boolean z12, boolean z13, List<String> list, List<String> list2, boolean z14, Boolean bool, String str) {
        this(z10, z11, z12, z13, list, list2, z14, bool, str, null, null, null, 3584, null);
    }

    public UpiAvailabilityRespDetails(boolean z10, boolean z11, boolean z12, boolean z13, List<String> list, List<String> list2, boolean z14, Boolean bool, String str, Boolean bool2) {
        this(z10, z11, z12, z13, list, list2, z14, bool, str, bool2, null, null, 3072, null);
    }

    public UpiAvailabilityRespDetails(boolean z10, boolean z11, boolean z12, boolean z13, List<String> list, List<String> list2, boolean z14, Boolean bool, String str, Boolean bool2, List<String> list3) {
        this(z10, z11, z12, z13, list, list2, z14, bool, str, bool2, list3, null, EmiUtil.EMI_PLAN_REQUEST_CODE, null);
    }

    public /* synthetic */ UpiAvailabilityRespDetails(boolean z10, boolean z11, boolean z12, boolean z13, List list, List list2, boolean z14, Boolean bool, String str, Boolean bool2, List list3, Boolean bool3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, z11, z12, z13, (i10 & 16) != 0 ? CollectionsKt.emptyList() : list, (i10 & 32) != 0 ? CollectionsKt.emptyList() : list2, (i10 & 64) != 0 ? false : z14, (i10 & 128) != 0 ? Boolean.FALSE : bool, (i10 & 256) != 0 ? null : str, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? Boolean.FALSE : bool2, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? CollectionsKt.emptyList() : list3, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? Boolean.FALSE : bool3);
    }

    public UpiAvailabilityRespDetails(boolean z10, boolean z11, boolean z12, boolean z13, List<String> list, List<String> list2, boolean z14, Boolean bool, String str, Boolean bool2, List<String> list3, Boolean bool3) {
        p023ak.AAnYcst c0276AAnYcst;
        this.isUpiUser = z10;
        this.liteOnboardEligible = z11;
        this.isBankAccountAdded = z12;
        this.mPinSet = z13;
        this.onboardedPspName = list;
        this.prefferedPspList = list2;
        this.creditBlocked = z14;
        this.shouldShowInterstitial = bool;
        this.upiProfileStatus = str;
        this.upiCircleVpaExists = bool2;
        this.upiCirclePrefferedPspNameList = list3;
        this.upiCircleSecondaryUser = bool3;
        if (z10) {
            c0276AAnYcst = new ak.AAnYcst.MY3jR(null, 1, null);
        } else {
            c0276AAnYcst = new p023ak.AAnYcst.C0276AAnYcst(false, false, false, null, 15, null);
        }
        this.recommended = c0276AAnYcst;
    }
}
