package com.paytm.integrity.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR&\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/paytm/integrity/model/IntegrityPayload;", "", "appRecognitionVerdict", "", "deviceRecognitionVerdict", "", "appLicensingVerdict", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getAppRecognitionVerdict", "()Ljava/lang/String;", "setAppRecognitionVerdict", "(Ljava/lang/String;)V", "getDeviceRecognitionVerdict", "()Ljava/util/List;", "setDeviceRecognitionVerdict", "(Ljava/util/List;)V", "getAppLicensingVerdict", "setAppLicensingVerdict", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "android-module-integrity_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class IntegrityPayload {

    @SerializedName("appLicensingVerdict")
    private String appLicensingVerdict;

    @SerializedName("appRecognitionVerdict")
    private String appRecognitionVerdict;

    @SerializedName("deviceRecognitionVerdict")
    private List<String> deviceRecognitionVerdict;

    public IntegrityPayload() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ IntegrityPayload copy$default(IntegrityPayload integrityPayload, String str, List list, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = integrityPayload.appRecognitionVerdict;
        }
        if ((i10 & 2) != 0) {
            list = integrityPayload.deviceRecognitionVerdict;
        }
        if ((i10 & 4) != 0) {
            str2 = integrityPayload.appLicensingVerdict;
        }
        return integrityPayload.copy(str, list, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAppRecognitionVerdict() {
        return this.appRecognitionVerdict;
    }

    public final List<String> component2() {
        return this.deviceRecognitionVerdict;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAppLicensingVerdict() {
        return this.appLicensingVerdict;
    }

    public final IntegrityPayload copy(String appRecognitionVerdict, List<String> deviceRecognitionVerdict, String appLicensingVerdict) {
        return new IntegrityPayload(appRecognitionVerdict, deviceRecognitionVerdict, appLicensingVerdict);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IntegrityPayload)) {
            return false;
        }
        IntegrityPayload integrityPayload = (IntegrityPayload) other;
        return Intrinsics.areEqual(this.appRecognitionVerdict, integrityPayload.appRecognitionVerdict) && Intrinsics.areEqual(this.deviceRecognitionVerdict, integrityPayload.deviceRecognitionVerdict) && Intrinsics.areEqual(this.appLicensingVerdict, integrityPayload.appLicensingVerdict);
    }

    public final String getAppLicensingVerdict() {
        return this.appLicensingVerdict;
    }

    public final String getAppRecognitionVerdict() {
        return this.appRecognitionVerdict;
    }

    public final List<String> getDeviceRecognitionVerdict() {
        return this.deviceRecognitionVerdict;
    }

    public int hashCode() {
        String str = this.appRecognitionVerdict;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.deviceRecognitionVerdict;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.appLicensingVerdict;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setAppLicensingVerdict(String str) {
        this.appLicensingVerdict = str;
    }

    public final void setAppRecognitionVerdict(String str) {
        this.appRecognitionVerdict = str;
    }

    public final void setDeviceRecognitionVerdict(List<String> list) {
        this.deviceRecognitionVerdict = list;
    }

    public String toString() {
        return "IntegrityPayload(appRecognitionVerdict=" + this.appRecognitionVerdict + ", deviceRecognitionVerdict=" + this.deviceRecognitionVerdict + ", appLicensingVerdict=" + this.appLicensingVerdict + ")";
    }

    public IntegrityPayload(String str, List<String> list, String str2) {
        this.appRecognitionVerdict = str;
        this.deviceRecognitionVerdict = list;
        this.appLicensingVerdict = str2;
    }

    public /* synthetic */ IntegrityPayload(String str, List list, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? "" : str2);
    }
}
