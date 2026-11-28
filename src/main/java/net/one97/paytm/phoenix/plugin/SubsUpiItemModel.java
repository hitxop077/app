package net.one97.paytm.phoenix.plugin;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: net.one97.paytm.phoenix.plugin.Vq0zTrP6, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\f\"\u0004\b\u0013\u0010\u001cR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\f\"\u0004\b\u001f\u0010\u001cR$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u001a\u001a\u0004\b!\u0010\f\"\u0004\b\u001d\u0010\u001cR$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001a\u001a\u0004\b#\u0010\f\"\u0004\b\u0019\u0010\u001c¨\u0006$"}, d2 = {"Lnet/one97/paytm/phoenix/plugin/Vq0zTrP6;", "", "", "paymentMethodId", "", "appName", "vpa", "processName", "packageName", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Ljava/lang/Integer;", "getPaymentMethodId", "()Ljava/lang/Integer;", "setPaymentMethodId", "(Ljava/lang/Integer;)V", "aXYSYCVY", "Ljava/lang/String;", "getAppName", "(Ljava/lang/String;)V", "eLbhX59K", "getVpa", "setVpa", "zDWsfFRp", "getProcessName", "ivfTYNl", "getPackageName", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SubsUpiItemModel {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
    @SerializedName("appName")
    private String appName;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata and from toString */
    @SerializedName("vpa")
    private String vpa;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
    @SerializedName("paymentMethodId")
    private Integer paymentMethodId;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata and from toString */
    @SerializedName("packageName")
    private String packageName;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata and from toString */
    @SerializedName("processName")
    private String processName;

    public SubsUpiItemModel() {
        this(null, null, null, null, null, 31, null);
    }

    public final void aXYSYCVY(String str) {
        this.packageName = str;
    }

    public final void eLbhX59K(String str) {
        this.processName = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubsUpiItemModel)) {
            return false;
        }
        SubsUpiItemModel subsUpiItemModel = (SubsUpiItemModel) other;
        return Intrinsics.areEqual(this.paymentMethodId, subsUpiItemModel.paymentMethodId) && Intrinsics.areEqual(this.appName, subsUpiItemModel.appName) && Intrinsics.areEqual(this.vpa, subsUpiItemModel.vpa) && Intrinsics.areEqual(this.processName, subsUpiItemModel.processName) && Intrinsics.areEqual(this.packageName, subsUpiItemModel.packageName);
    }

    public final void eszJ2B0a(String str) {
        this.appName = str;
    }

    public int hashCode() {
        Integer num = this.paymentMethodId;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.appName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.vpa;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.processName;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.packageName;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "SubsUpiItemModel(paymentMethodId=" + this.paymentMethodId + ", appName=" + this.appName + ", vpa=" + this.vpa + ", processName=" + this.processName + ", packageName=" + this.packageName + ")";
    }

    public SubsUpiItemModel(Integer num, String str, String str2, String str3, String str4) {
        this.paymentMethodId = num;
        this.appName = str;
        this.vpa = str2;
        this.processName = str3;
        this.packageName = str4;
    }

    public /* synthetic */ SubsUpiItemModel(Integer num, String str, String str2, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4);
    }
}
