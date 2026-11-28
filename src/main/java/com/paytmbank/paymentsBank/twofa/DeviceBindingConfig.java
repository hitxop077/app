package com.paytmbank.paymentsBank.twofa;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00060\u0001j\u0002`\u0002B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003J-\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0004HÖ\u0001R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR \u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001e\u0010\u0011\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/paytmbank/paymentsBank/twofa/DeviceBindingConfig;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/paymentsBank/pblibalias/BankIJRPaytmBankDataModel;", "flowName", "", "screenName", "verticalName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFlowName", "()Ljava/lang/String;", "setFlowName", "(Ljava/lang/String;)V", "getScreenName", "setScreenName", "getVerticalName", "setVerticalName", "isForceDeviceBinding", "", "()Z", "setForceDeviceBinding", "(Z)V", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DeviceBindingConfig extends PBNetworkDataModel {

    @SerializedName("flowName")
    private String flowName;

    @SerializedName("isForceDeviceBinding")
    private boolean isForceDeviceBinding;

    @SerializedName("screenName")
    private String screenName;

    @SerializedName("verticalName")
    private String verticalName;

    public DeviceBindingConfig() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ DeviceBindingConfig copy$default(DeviceBindingConfig deviceBindingConfig, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = deviceBindingConfig.flowName;
        }
        if ((i10 & 2) != 0) {
            str2 = deviceBindingConfig.screenName;
        }
        if ((i10 & 4) != 0) {
            str3 = deviceBindingConfig.verticalName;
        }
        return deviceBindingConfig.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFlowName() {
        return this.flowName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getScreenName() {
        return this.screenName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVerticalName() {
        return this.verticalName;
    }

    public final DeviceBindingConfig copy(String flowName, String screenName, String verticalName) {
        return new DeviceBindingConfig(flowName, screenName, verticalName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceBindingConfig)) {
            return false;
        }
        DeviceBindingConfig deviceBindingConfig = (DeviceBindingConfig) other;
        return Intrinsics.areEqual(this.flowName, deviceBindingConfig.flowName) && Intrinsics.areEqual(this.screenName, deviceBindingConfig.screenName) && Intrinsics.areEqual(this.verticalName, deviceBindingConfig.verticalName);
    }

    public final String getFlowName() {
        return this.flowName;
    }

    public final String getScreenName() {
        return this.screenName;
    }

    public final String getVerticalName() {
        return this.verticalName;
    }

    public int hashCode() {
        String str = this.flowName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.screenName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.verticalName;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    /* JADX INFO: renamed from: isForceDeviceBinding, reason: from getter */
    public final boolean getIsForceDeviceBinding() {
        return this.isForceDeviceBinding;
    }

    public final void setFlowName(String str) {
        this.flowName = str;
    }

    public final void setForceDeviceBinding(boolean z10) {
        this.isForceDeviceBinding = z10;
    }

    public final void setScreenName(String str) {
        this.screenName = str;
    }

    public final void setVerticalName(String str) {
        this.verticalName = str;
    }

    public String toString() {
        return "DeviceBindingConfig(flowName=" + this.flowName + ", screenName=" + this.screenName + ", verticalName=" + this.verticalName + ")";
    }

    public /* synthetic */ DeviceBindingConfig(String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3);
    }

    public DeviceBindingConfig(String str, String str2, String str3) {
        this.flowName = str;
        this.screenName = str2;
        this.verticalName = str3;
    }
}
