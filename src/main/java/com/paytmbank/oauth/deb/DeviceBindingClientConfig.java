package com.paytmbank.oauth.deb;

import android.os.Bundle;
import androidx.navigation.internal.BX.meAnPBps;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001fBq\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0018R\u0016\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0016\u0010\n\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0018R\u0016\u0010\u000b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0018R\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014¨\u0006 "}, d2 = {"Lcom/paytmbank/oauth/deb/DeviceBindingClientConfig;", "", "flowName", "", "verticalName", "screenName", "showContinueWithOtp", "", "isCustomHandlingForContinueWithOtp", "autoDeviceBinding", "isForceDeviceBinding", "isUPIPluginSdk", "metaInfo", "Landroid/os/Bundle;", "mobileNumber", "debInitReason", "debInitSubReason", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZZLandroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFlowName", "()Ljava/lang/String;", "getVerticalName", "getScreenName", "getShowContinueWithOtp", "()Z", "getAutoDeviceBinding", "getMetaInfo", "()Landroid/os/Bundle;", "getMobileNumber", "getDebInitReason", "getDebInitSubReason", "DeviceBindingClientConfigBuilder", "oauth_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeviceBindingClientConfig {

    @SerializedName("auto_device_binding")
    private final boolean autoDeviceBinding;

    @SerializedName("deb_init_reason")
    private final String debInitReason;

    @SerializedName("deb_init_sub_reason")
    private final String debInitSubReason;

    @SerializedName("flow_name")
    private final String flowName;

    @SerializedName("is_custom_handling_for_continue_with_otp")
    private final boolean isCustomHandlingForContinueWithOtp;

    @SerializedName("is_force_device_binding")
    private final boolean isForceDeviceBinding;

    @SerializedName("is_upi_plugin_sdk")
    private final boolean isUPIPluginSdk;

    @SerializedName("meta_info")
    private final Bundle metaInfo;

    @SerializedName(SFMiYa.COUNTLY_KEY_MOBILE_NUMBER)
    private final String mobileNumber;

    @SerializedName("screen_name")
    private final String screenName;

    @SerializedName("show_continue_with_otp")
    private final boolean showContinueWithOtp;

    @SerializedName("vertical_name")
    private final String verticalName;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u000e\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003J\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0003J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0007J\u0006\u0010\u0013\u001a\u00020\u0014J\t\u0010\u0015\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÂ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÂ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÂ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÂ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÂ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\rHÂ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u0089\u0001\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/paytmbank/oauth/deb/DeviceBindingClientConfig$DeviceBindingClientConfigBuilder;", "", "flowName", "", "verticalName", "screenName", "isCustomHandlingForContinueWithOtp", "", "showContinueWithOtp", "autoDeviceBinding", "isForceDeviceBinding", "isUPIPluginSdk", "metaInfo", "Landroid/os/Bundle;", "mobileNumber", "debInitReason", "debInitSubReason", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZZLandroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "build", "Lcom/paytmbank/oauth/deb/DeviceBindingClientConfig;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "oauth_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DeviceBindingClientConfigBuilder {
        private boolean autoDeviceBinding;
        private String debInitReason;
        private String debInitSubReason;
        private String flowName;
        private boolean isCustomHandlingForContinueWithOtp;
        private boolean isForceDeviceBinding;
        private boolean isUPIPluginSdk;
        private Bundle metaInfo;
        private String mobileNumber;
        private String screenName;
        private boolean showContinueWithOtp;
        private String verticalName;

        public DeviceBindingClientConfigBuilder() {
            this(null, null, null, false, false, false, false, false, null, null, null, null, 4095, null);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        private final String getFlowName() {
            return this.flowName;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        private final String getMobileNumber() {
            return this.mobileNumber;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        private final String getDebInitReason() {
            return this.debInitReason;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        private final String getDebInitSubReason() {
            return this.debInitSubReason;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        private final String getVerticalName() {
            return this.verticalName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        private final String getScreenName() {
            return this.screenName;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        private final boolean getIsCustomHandlingForContinueWithOtp() {
            return this.isCustomHandlingForContinueWithOtp;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        private final boolean getShowContinueWithOtp() {
            return this.showContinueWithOtp;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        private final boolean getAutoDeviceBinding() {
            return this.autoDeviceBinding;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        private final boolean getIsForceDeviceBinding() {
            return this.isForceDeviceBinding;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        private final boolean getIsUPIPluginSdk() {
            return this.isUPIPluginSdk;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        private final Bundle getMetaInfo() {
            return this.metaInfo;
        }

        public static /* synthetic */ DeviceBindingClientConfigBuilder copy$default(DeviceBindingClientConfigBuilder deviceBindingClientConfigBuilder, String str, String str2, String str3, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, Bundle bundle, String str4, String str5, String str6, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = deviceBindingClientConfigBuilder.flowName;
            }
            if ((i10 & 2) != 0) {
                str2 = deviceBindingClientConfigBuilder.verticalName;
            }
            if ((i10 & 4) != 0) {
                str3 = deviceBindingClientConfigBuilder.screenName;
            }
            if ((i10 & 8) != 0) {
                z10 = deviceBindingClientConfigBuilder.isCustomHandlingForContinueWithOtp;
            }
            if ((i10 & 16) != 0) {
                z11 = deviceBindingClientConfigBuilder.showContinueWithOtp;
            }
            if ((i10 & 32) != 0) {
                z12 = deviceBindingClientConfigBuilder.autoDeviceBinding;
            }
            if ((i10 & 64) != 0) {
                z13 = deviceBindingClientConfigBuilder.isForceDeviceBinding;
            }
            if ((i10 & 128) != 0) {
                z14 = deviceBindingClientConfigBuilder.isUPIPluginSdk;
            }
            if ((i10 & 256) != 0) {
                bundle = deviceBindingClientConfigBuilder.metaInfo;
            }
            if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                str4 = deviceBindingClientConfigBuilder.mobileNumber;
            }
            if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                str5 = deviceBindingClientConfigBuilder.debInitReason;
            }
            if ((i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                str6 = deviceBindingClientConfigBuilder.debInitSubReason;
            }
            String str7 = str5;
            String str8 = str6;
            Bundle bundle2 = bundle;
            String str9 = str4;
            boolean z15 = z13;
            boolean z16 = z14;
            boolean z17 = z11;
            boolean z18 = z12;
            return deviceBindingClientConfigBuilder.copy(str, str2, str3, z10, z17, z18, z15, z16, bundle2, str9, str7, str8);
        }

        public final DeviceBindingClientConfigBuilder autoDeviceBinding(boolean autoDeviceBinding) {
            this.autoDeviceBinding = autoDeviceBinding;
            return this;
        }

        public final DeviceBindingClientConfig build() {
            return new DeviceBindingClientConfig(this.flowName, this.verticalName, this.screenName, this.showContinueWithOtp, this.isCustomHandlingForContinueWithOtp, this.autoDeviceBinding, this.isForceDeviceBinding, this.isUPIPluginSdk, this.metaInfo, this.mobileNumber, this.debInitReason, this.debInitSubReason, null);
        }

        public final DeviceBindingClientConfigBuilder copy(String flowName, String verticalName, String screenName, boolean isCustomHandlingForContinueWithOtp, boolean showContinueWithOtp, boolean autoDeviceBinding, boolean isForceDeviceBinding, boolean isUPIPluginSdk, Bundle metaInfo, String mobileNumber, String debInitReason, String debInitSubReason) {
            Intrinsics.checkNotNullParameter(flowName, "flowName");
            Intrinsics.checkNotNullParameter(verticalName, "verticalName");
            Intrinsics.checkNotNullParameter(screenName, "screenName");
            return new DeviceBindingClientConfigBuilder(flowName, verticalName, screenName, isCustomHandlingForContinueWithOtp, showContinueWithOtp, autoDeviceBinding, isForceDeviceBinding, isUPIPluginSdk, metaInfo, mobileNumber, debInitReason, debInitSubReason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DeviceBindingClientConfigBuilder)) {
                return false;
            }
            DeviceBindingClientConfigBuilder deviceBindingClientConfigBuilder = (DeviceBindingClientConfigBuilder) other;
            return Intrinsics.areEqual(this.flowName, deviceBindingClientConfigBuilder.flowName) && Intrinsics.areEqual(this.verticalName, deviceBindingClientConfigBuilder.verticalName) && Intrinsics.areEqual(this.screenName, deviceBindingClientConfigBuilder.screenName) && this.isCustomHandlingForContinueWithOtp == deviceBindingClientConfigBuilder.isCustomHandlingForContinueWithOtp && this.showContinueWithOtp == deviceBindingClientConfigBuilder.showContinueWithOtp && this.autoDeviceBinding == deviceBindingClientConfigBuilder.autoDeviceBinding && this.isForceDeviceBinding == deviceBindingClientConfigBuilder.isForceDeviceBinding && this.isUPIPluginSdk == deviceBindingClientConfigBuilder.isUPIPluginSdk && Intrinsics.areEqual(this.metaInfo, deviceBindingClientConfigBuilder.metaInfo) && Intrinsics.areEqual(this.mobileNumber, deviceBindingClientConfigBuilder.mobileNumber) && Intrinsics.areEqual(this.debInitReason, deviceBindingClientConfigBuilder.debInitReason) && Intrinsics.areEqual(this.debInitSubReason, deviceBindingClientConfigBuilder.debInitSubReason);
        }

        public final DeviceBindingClientConfigBuilder flowName(String flowName) {
            Intrinsics.checkNotNullParameter(flowName, "flowName");
            this.flowName = flowName;
            return this;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((this.flowName.hashCode() * 31) + this.verticalName.hashCode()) * 31) + this.screenName.hashCode()) * 31) + Boolean.hashCode(this.isCustomHandlingForContinueWithOtp)) * 31) + Boolean.hashCode(this.showContinueWithOtp)) * 31) + Boolean.hashCode(this.autoDeviceBinding)) * 31) + Boolean.hashCode(this.isForceDeviceBinding)) * 31) + Boolean.hashCode(this.isUPIPluginSdk)) * 31;
            Bundle bundle = this.metaInfo;
            int iHashCode2 = (iHashCode + (bundle == null ? 0 : bundle.hashCode())) * 31;
            String str = this.mobileNumber;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.debInitReason;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.debInitSubReason;
            return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
        }

        public final DeviceBindingClientConfigBuilder isCustomHandlingForContinueWithOtp(boolean isCustomHandlingForContinueWithOtp) {
            this.isCustomHandlingForContinueWithOtp = isCustomHandlingForContinueWithOtp;
            return this;
        }

        public final DeviceBindingClientConfigBuilder isForceDeviceBinding(boolean isForceDeviceBinding) {
            this.isForceDeviceBinding = isForceDeviceBinding;
            return this;
        }

        public final DeviceBindingClientConfigBuilder screenName(String screenName) {
            Intrinsics.checkNotNullParameter(screenName, "screenName");
            this.screenName = screenName;
            return this;
        }

        public final DeviceBindingClientConfigBuilder showContinueWithOtp(boolean showContinueWithOtp) {
            this.showContinueWithOtp = showContinueWithOtp;
            return this;
        }

        public final DeviceBindingClientConfigBuilder verticalName(String verticalName) {
            Intrinsics.checkNotNullParameter(verticalName, "verticalName");
            this.verticalName = verticalName;
            return this;
        }

        public DeviceBindingClientConfigBuilder(String flowName, String verticalName, String screenName, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, Bundle bundle, String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(flowName, "flowName");
            Intrinsics.checkNotNullParameter(verticalName, "verticalName");
            Intrinsics.checkNotNullParameter(screenName, "screenName");
            this.flowName = flowName;
            this.verticalName = verticalName;
            this.screenName = screenName;
            this.isCustomHandlingForContinueWithOtp = z10;
            this.showContinueWithOtp = z11;
            this.autoDeviceBinding = z12;
            this.isForceDeviceBinding = z13;
            this.isUPIPluginSdk = z14;
            this.metaInfo = bundle;
            this.mobileNumber = str;
            this.debInitReason = str2;
            this.debInitSubReason = str3;
        }

        public String toString() {
            return "DeviceBindingClientConfigBuilder(flowName=" + this.flowName + ", verticalName=" + this.verticalName + ", screenName=" + this.screenName + ", isCustomHandlingForContinueWithOtp=" + this.isCustomHandlingForContinueWithOtp + ", showContinueWithOtp=" + this.showContinueWithOtp + ", autoDeviceBinding=" + this.autoDeviceBinding + ", isForceDeviceBinding=" + this.isForceDeviceBinding + meAnPBps.jADBpM + this.isUPIPluginSdk + ", metaInfo=" + this.metaInfo + ", mobileNumber=" + this.mobileNumber + ", debInitReason=" + this.debInitReason + ", debInitSubReason=" + this.debInitSubReason + ")";
        }

        public /* synthetic */ DeviceBindingClientConfigBuilder(String str, String str2, String str3, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, Bundle bundle, String str4, String str5, String str6, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? SDKConstants.DEVICE_BINDING_UI_LOGGER_EVENT : str, (i10 & 2) != 0 ? PBCommonNetworkCall.VerticalId.PB_OAUTH.value : str2, (i10 & 4) != 0 ? SDKConstants.DEVICE_BINDING_UI_LOGGER_EVENT : str3, (i10 & 8) != 0 ? false : z10, (i10 & 16) != 0 ? false : z11, (i10 & 32) != 0 ? false : z12, (i10 & 64) != 0 ? false : z13, (i10 & 128) != 0 ? false : z14, (i10 & 256) != 0 ? null : bundle, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str4, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str5, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str6);
        }
    }

    public /* synthetic */ DeviceBindingClientConfig(String str, String str2, String str3, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, Bundle bundle, String str4, String str5, String str6, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, z10, z11, z12, z13, z14, bundle, str4, str5, str6);
    }

    public final boolean getAutoDeviceBinding() {
        return this.autoDeviceBinding;
    }

    public final String getDebInitReason() {
        return this.debInitReason;
    }

    public final String getDebInitSubReason() {
        return this.debInitSubReason;
    }

    public final String getFlowName() {
        return this.flowName;
    }

    public final Bundle getMetaInfo() {
        return this.metaInfo;
    }

    public final String getMobileNumber() {
        return this.mobileNumber;
    }

    public final String getScreenName() {
        return this.screenName;
    }

    public final boolean getShowContinueWithOtp() {
        return this.showContinueWithOtp;
    }

    public final String getVerticalName() {
        return this.verticalName;
    }

    /* JADX INFO: renamed from: isCustomHandlingForContinueWithOtp, reason: from getter */
    public final boolean getIsCustomHandlingForContinueWithOtp() {
        return this.isCustomHandlingForContinueWithOtp;
    }

    /* JADX INFO: renamed from: isForceDeviceBinding, reason: from getter */
    public final boolean getIsForceDeviceBinding() {
        return this.isForceDeviceBinding;
    }

    /* JADX INFO: renamed from: isUPIPluginSdk, reason: from getter */
    public final boolean getIsUPIPluginSdk() {
        return this.isUPIPluginSdk;
    }

    private DeviceBindingClientConfig(String str, String str2, String str3, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, Bundle bundle, String str4, String str5, String str6) {
        this.flowName = str;
        this.verticalName = str2;
        this.screenName = str3;
        this.showContinueWithOtp = z10;
        this.isCustomHandlingForContinueWithOtp = z11;
        this.autoDeviceBinding = z12;
        this.isForceDeviceBinding = z13;
        this.isUPIPluginSdk = z14;
        this.metaInfo = bundle;
        this.mobileNumber = str4;
        this.debInitReason = str5;
        this.debInitSubReason = str6;
    }
}
