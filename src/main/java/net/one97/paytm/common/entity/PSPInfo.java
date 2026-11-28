package net.one97.paytm.common.entity;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003JI\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\f\"\u0004\b\u0013\u0010\u000eR \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0015\u0010\u000eR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\f¨\u0006%"}, d2 = {"Lnet/one97/paytm/common/entity/PSPInfo;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "pspId", "", SFMiYa.SUBSCRIPTION_ID, "deviceBindingTime", "isIntervene", "pspCustId", "pspDeviceId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPspId", "()Ljava/lang/String;", "setPspId", "(Ljava/lang/String;)V", "getSubscriptionId", "setSubscriptionId", "getDeviceBindingTime", "setDeviceBindingTime", "setIntervene", "getPspCustId", "setPspCustId", "getPspDeviceId", "component1", "component2", "component3", "component4", "component5", "component6", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PSPInfo extends IJRPaytmDataModel {

    @SerializedName("deviceBindingTime")
    private String deviceBindingTime;

    @SerializedName("isIntervene")
    private String isIntervene;

    @SerializedName("pspCustId")
    private String pspCustId;

    @SerializedName("pspDeviceId")
    private final String pspDeviceId;

    @SerializedName("pspId")
    private String pspId;

    @SerializedName(SFMiYa.SUBSCRIPTION_ID)
    private String subscriptionId;

    public /* synthetic */ PSPInfo(String str, String str2, String str3, String str4, String str5, String str6, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i10 & 16) != 0 ? "" : str5, (i10 & 32) != 0 ? "" : str6);
    }

    public static /* synthetic */ PSPInfo copy$default(PSPInfo pSPInfo, String str, String str2, String str3, String str4, String str5, String str6, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = pSPInfo.pspId;
        }
        if ((i10 & 2) != 0) {
            str2 = pSPInfo.subscriptionId;
        }
        if ((i10 & 4) != 0) {
            str3 = pSPInfo.deviceBindingTime;
        }
        if ((i10 & 8) != 0) {
            str4 = pSPInfo.isIntervene;
        }
        if ((i10 & 16) != 0) {
            str5 = pSPInfo.pspCustId;
        }
        if ((i10 & 32) != 0) {
            str6 = pSPInfo.pspDeviceId;
        }
        String str7 = str5;
        String str8 = str6;
        return pSPInfo.copy(str, str2, str3, str4, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPspId() {
        return this.pspId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubscriptionId() {
        return this.subscriptionId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDeviceBindingTime() {
        return this.deviceBindingTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIsIntervene() {
        return this.isIntervene;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPspCustId() {
        return this.pspCustId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPspDeviceId() {
        return this.pspDeviceId;
    }

    public final PSPInfo copy(String pspId, String subscriptionId, String deviceBindingTime, String isIntervene, String pspCustId, String pspDeviceId) {
        Intrinsics.checkNotNullParameter(pspId, "pspId");
        Intrinsics.checkNotNullParameter(subscriptionId, "subscriptionId");
        Intrinsics.checkNotNullParameter(deviceBindingTime, "deviceBindingTime");
        Intrinsics.checkNotNullParameter(isIntervene, "isIntervene");
        return new PSPInfo(pspId, subscriptionId, deviceBindingTime, isIntervene, pspCustId, pspDeviceId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PSPInfo)) {
            return false;
        }
        PSPInfo pSPInfo = (PSPInfo) other;
        return Intrinsics.areEqual(this.pspId, pSPInfo.pspId) && Intrinsics.areEqual(this.subscriptionId, pSPInfo.subscriptionId) && Intrinsics.areEqual(this.deviceBindingTime, pSPInfo.deviceBindingTime) && Intrinsics.areEqual(this.isIntervene, pSPInfo.isIntervene) && Intrinsics.areEqual(this.pspCustId, pSPInfo.pspCustId) && Intrinsics.areEqual(this.pspDeviceId, pSPInfo.pspDeviceId);
    }

    public final String getDeviceBindingTime() {
        return this.deviceBindingTime;
    }

    public final String getPspCustId() {
        return this.pspCustId;
    }

    public final String getPspDeviceId() {
        return this.pspDeviceId;
    }

    public final String getPspId() {
        return this.pspId;
    }

    public final String getSubscriptionId() {
        return this.subscriptionId;
    }

    public int hashCode() {
        int iHashCode = ((((((this.pspId.hashCode() * 31) + this.subscriptionId.hashCode()) * 31) + this.deviceBindingTime.hashCode()) * 31) + this.isIntervene.hashCode()) * 31;
        String str = this.pspCustId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.pspDeviceId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String isIntervene() {
        return this.isIntervene;
    }

    public final void setDeviceBindingTime(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deviceBindingTime = str;
    }

    public final void setIntervene(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.isIntervene = str;
    }

    public final void setPspCustId(String str) {
        this.pspCustId = str;
    }

    public final void setPspId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pspId = str;
    }

    public final void setSubscriptionId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.subscriptionId = str;
    }

    public String toString() {
        return "PSPInfo(pspId=" + this.pspId + ", subscriptionId=" + this.subscriptionId + ", deviceBindingTime=" + this.deviceBindingTime + ", isIntervene=" + this.isIntervene + ", pspCustId=" + this.pspCustId + ", pspDeviceId=" + this.pspDeviceId + ")";
    }

    public PSPInfo(String pspId, String subscriptionId, String deviceBindingTime, String isIntervene, String str, String str2) {
        Intrinsics.checkNotNullParameter(pspId, "pspId");
        Intrinsics.checkNotNullParameter(subscriptionId, "subscriptionId");
        Intrinsics.checkNotNullParameter(deviceBindingTime, "deviceBindingTime");
        Intrinsics.checkNotNullParameter(isIntervene, "isIntervene");
        this.pspId = pspId;
        this.subscriptionId = subscriptionId;
        this.deviceBindingTime = deviceBindingTime;
        this.isIntervene = isIntervene;
        this.pspCustId = str;
        this.pspDeviceId = str2;
    }
}
