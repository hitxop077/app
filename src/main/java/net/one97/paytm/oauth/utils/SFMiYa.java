package net.one97.paytm.oauth.utils;

import android.os.Bundle;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0007\u0018\u00002\u00020\u0001:\u0001)B\u0081\u0001\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001f\u0010\u0018R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010!\u001a\u0004\b$\u0010#R\u001a\u0010\u000b\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010!\u001a\u0004\b\u0015\u0010#R\u001a\u0010\f\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b%\u0010#R\u001a\u0010\r\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010!\u001a\u0004\b&\u0010#R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010'\u001a\u0004\b\u001e\u0010(R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010\u0016\u001a\u0004\b \u0010\u0018R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018¨\u0006*"}, d2 = {"Lnet/one97/paytm/oauth/utils/SFMiYa;", "", "", "flowName", "verticalName", "screenName", "pspIDs", "secondaryPspIDs", "", "showContinueWithOtp", "isCustomHandlingForContinueWithOtp", "autoDeviceBinding", "isForceDeviceBinding", "isUPIPluginSdk", "Landroid/os/Bundle;", "metaInfo", "mobileNumber", "debInitReason", "debInitSubReason", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZZLandroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "eszJ2B0a", "Ljava/lang/String;", "zDWsfFRp", "()Ljava/lang/String;", "aXYSYCVY", "qLLw0g", "eLbhX59K", "oZ7qYn", "dUI84", "ivfTYNl", "rjljd6i", "osx7Pl0E", "Z", "zPJpxWz", "()Z", "q1ORKN", "uTIfLNK0", "uYRSwDm", "Landroid/os/Bundle;", "()Landroid/os/Bundle;", "MY3jR", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFMiYa {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
    @SerializedName("vertical_name")
    private final String verticalName;

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata */
    @SerializedName("is_custom_handling_for_continue_with_otp")
    private final boolean isCustomHandlingForContinueWithOtp;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata */
    @SerializedName("screen_name")
    private final String screenName;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    @SerializedName("flow_name")
    private final String flowName;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata */
    @SerializedName("secondary_psp_ids")
    private final String secondaryPspIDs;

    /* JADX INFO: renamed from: oZ7qYn, reason: from kotlin metadata */
    @SerializedName("auto_device_binding")
    private final boolean autoDeviceBinding;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata */
    @SerializedName("show_continue_with_otp")
    private final boolean showContinueWithOtp;

    /* JADX INFO: renamed from: q1ORKN, reason: from kotlin metadata */
    @SerializedName(p497q7.SFMiYa.COUNTLY_KEY_MOBILE_NUMBER)
    private final String mobileNumber;

    /* JADX INFO: renamed from: qLLw0g, reason: from kotlin metadata */
    @SerializedName("meta_info")
    private final Bundle metaInfo;

    /* JADX INFO: renamed from: rjljd6i, reason: from kotlin metadata */
    @SerializedName("is_force_device_binding")
    private final boolean isForceDeviceBinding;

    /* JADX INFO: renamed from: uTIfLNK0, reason: from kotlin metadata */
    @SerializedName("deb_init_reason")
    private final String debInitReason;

    /* JADX INFO: renamed from: uYRSwDm, reason: from kotlin metadata */
    @SerializedName("deb_init_sub_reason")
    private final String debInitSubReason;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata */
    @SerializedName("psp_ids")
    private final String pspIDs;

    /* JADX INFO: renamed from: zPJpxWz, reason: from kotlin metadata */
    @SerializedName("is_upi_plugin_sdk")
    private final boolean isUPIPluginSdk;

    public /* synthetic */ SFMiYa(String str, String str2, String str3, String str4, String str5, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, Bundle bundle, String str6, String str7, String str8, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, z10, z11, z12, z13, z14, bundle, str6, str7, str8);
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getDebInitReason() {
        return this.debInitReason;
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final String getPspIDs() {
        return this.pspIDs;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getDebInitSubReason() {
        return this.debInitSubReason;
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final boolean getAutoDeviceBinding() {
        return this.autoDeviceBinding;
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final Bundle getMetaInfo() {
        return this.metaInfo;
    }

    /* JADX INFO: renamed from: oZ7qYn, reason: from getter */
    public final String getScreenName() {
        return this.screenName;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final String getMobileNumber() {
        return this.mobileNumber;
    }

    /* JADX INFO: renamed from: q1ORKN, reason: from getter */
    public final boolean getIsCustomHandlingForContinueWithOtp() {
        return this.isCustomHandlingForContinueWithOtp;
    }

    /* JADX INFO: renamed from: qLLw0g, reason: from getter */
    public final String getVerticalName() {
        return this.verticalName;
    }

    /* JADX INFO: renamed from: rjljd6i, reason: from getter */
    public final String getSecondaryPspIDs() {
        return this.secondaryPspIDs;
    }

    /* JADX INFO: renamed from: uTIfLNK0, reason: from getter */
    public final boolean getIsForceDeviceBinding() {
        return this.isForceDeviceBinding;
    }

    /* JADX INFO: renamed from: uYRSwDm, reason: from getter */
    public final boolean getIsUPIPluginSdk() {
        return this.isUPIPluginSdk;
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final String getFlowName() {
        return this.flowName;
    }

    /* JADX INFO: renamed from: zPJpxWz, reason: from getter */
    public final boolean getShowContinueWithOtp() {
        return this.showContinueWithOtp;
    }

    public SFMiYa(String str, String str2, String str3, String str4, String str5, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, Bundle bundle, String str6, String str7, String str8) {
        this.flowName = str;
        this.verticalName = str2;
        this.screenName = str3;
        this.pspIDs = str4;
        this.secondaryPspIDs = str5;
        this.showContinueWithOtp = z10;
        this.isCustomHandlingForContinueWithOtp = z11;
        this.autoDeviceBinding = z12;
        this.isForceDeviceBinding = z13;
        this.isUPIPluginSdk = z14;
        this.metaInfo = bundle;
        this.mobileNumber = str6;
        this.debInitReason = str7;
        this.debInitSubReason = str8;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public String aXYSYCVY;
        public boolean dUI84;
        public String eLbhX59K;
        public String eszJ2B0a;
        public String ivfTYNl;
        public boolean oZ7qYn;
        public boolean osx7Pl0E;
        public String q1ORKN;
        public Bundle qLLw0g;
        public boolean rjljd6i;
        public String uTIfLNK0;
        public String uYRSwDm;
        public String zDWsfFRp;
        public boolean zPJpxWz;

        public MY3jR(String flowName, String verticalName, String screenName, String pspIDs, String secondaryPspIDs, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, Bundle bundle, String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(flowName, "flowName");
            Intrinsics.checkNotNullParameter(verticalName, "verticalName");
            Intrinsics.checkNotNullParameter(screenName, "screenName");
            Intrinsics.checkNotNullParameter(pspIDs, "pspIDs");
            Intrinsics.checkNotNullParameter(secondaryPspIDs, "secondaryPspIDs");
            this.eszJ2B0a = flowName;
            this.aXYSYCVY = verticalName;
            this.eLbhX59K = screenName;
            this.zDWsfFRp = pspIDs;
            this.ivfTYNl = secondaryPspIDs;
            this.osx7Pl0E = z10;
            this.dUI84 = z11;
            this.oZ7qYn = z12;
            this.rjljd6i = z13;
            this.zPJpxWz = z14;
            this.qLLw0g = bundle;
            this.q1ORKN = str;
            this.uTIfLNK0 = str2;
            this.uYRSwDm = str3;
        }

        public final SFMiYa aXYSYCVY() {
            return new SFMiYa(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.dUI84, this.osx7Pl0E, this.oZ7qYn, this.rjljd6i, this.zPJpxWz, this.qLLw0g, this.q1ORKN, this.uTIfLNK0, this.uYRSwDm, null);
        }

        public final MY3jR dUI84(boolean z10) {
            this.rjljd6i = z10;
            return this;
        }

        public final MY3jR eLbhX59K(String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.uTIfLNK0 = reason;
            return this;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, mY3jR.ivfTYNl) && this.osx7Pl0E == mY3jR.osx7Pl0E && this.dUI84 == mY3jR.dUI84 && this.oZ7qYn == mY3jR.oZ7qYn && this.rjljd6i == mY3jR.rjljd6i && this.zPJpxWz == mY3jR.zPJpxWz && Intrinsics.areEqual(this.qLLw0g, mY3jR.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, mY3jR.q1ORKN) && Intrinsics.areEqual(this.uTIfLNK0, mY3jR.uTIfLNK0) && Intrinsics.areEqual(this.uYRSwDm, mY3jR.uYRSwDm);
        }

        public final MY3jR eszJ2B0a(boolean z10) {
            this.oZ7qYn = z10;
            return this;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode()) * 31) + Boolean.hashCode(this.osx7Pl0E)) * 31) + Boolean.hashCode(this.dUI84)) * 31) + Boolean.hashCode(this.oZ7qYn)) * 31) + Boolean.hashCode(this.rjljd6i)) * 31) + Boolean.hashCode(this.zPJpxWz)) * 31;
            Bundle bundle = this.qLLw0g;
            int iHashCode2 = (iHashCode + (bundle == null ? 0 : bundle.hashCode())) * 31;
            String str = this.q1ORKN;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.uTIfLNK0;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.uYRSwDm;
            return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
        }

        public final MY3jR ivfTYNl(String flowName) {
            Intrinsics.checkNotNullParameter(flowName, "flowName");
            this.eszJ2B0a = flowName;
            return this;
        }

        public final MY3jR oZ7qYn(boolean z10) {
            this.zPJpxWz = z10;
            return this;
        }

        public final MY3jR osx7Pl0E(boolean z10) {
            this.osx7Pl0E = z10;
            return this;
        }

        public final MY3jR q1ORKN(String verticalName) {
            Intrinsics.checkNotNullParameter(verticalName, "verticalName");
            this.aXYSYCVY = verticalName;
            return this;
        }

        public final MY3jR qLLw0g(boolean z10) {
            this.dUI84 = z10;
            return this;
        }

        public final MY3jR rjljd6i(Bundle bundle) {
            this.qLLw0g = bundle;
            return this;
        }

        public String toString() {
            return "DeviceBindingClientConfigBuilder(flowName=" + this.eszJ2B0a + ", verticalName=" + this.aXYSYCVY + ", screenName=" + this.eLbhX59K + ", pspIDs=" + this.zDWsfFRp + ", secondaryPspIDs=" + this.ivfTYNl + ", isCustomHandlingForContinueWithOtp=" + this.osx7Pl0E + ", showContinueWithOtp=" + this.dUI84 + ", autoDeviceBinding=" + this.oZ7qYn + ", isForceDeviceBinding=" + this.rjljd6i + ", isUPIPluginSdk=" + this.zPJpxWz + ", metaInfo=" + this.qLLw0g + ", mobileNumber=" + this.q1ORKN + ", debInitReason=" + this.uTIfLNK0 + ", debInitSubReason=" + this.uYRSwDm + ")";
        }

        public final MY3jR zDWsfFRp(String subReason) {
            Intrinsics.checkNotNullParameter(subReason, "subReason");
            this.uYRSwDm = subReason;
            return this;
        }

        public final MY3jR zPJpxWz(String mobileNo) {
            Intrinsics.checkNotNullParameter(mobileNo, "mobileNo");
            this.q1ORKN = mobileNo;
            return this;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public MY3jR(String flowName, String verticalName, String screenName) {
            this(flowName, verticalName, screenName, "", "", false, false, false, false, false, null, null, null, null);
            Intrinsics.checkNotNullParameter(flowName, "flowName");
            Intrinsics.checkNotNullParameter(verticalName, "verticalName");
            Intrinsics.checkNotNullParameter(screenName, "screenName");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public MY3jR(String flowName, String verticalName, String screenName, String pspIDs) {
            this(flowName, verticalName, screenName, pspIDs, "", false, false, false, false, false, null, null, null, null);
            Intrinsics.checkNotNullParameter(flowName, "flowName");
            Intrinsics.checkNotNullParameter(verticalName, "verticalName");
            Intrinsics.checkNotNullParameter(screenName, "screenName");
            Intrinsics.checkNotNullParameter(pspIDs, "pspIDs");
        }
    }
}
