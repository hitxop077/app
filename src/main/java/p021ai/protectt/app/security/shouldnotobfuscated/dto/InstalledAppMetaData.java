package p021ai.protectt.app.security.shouldnotobfuscated.dto;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.YEvqLi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lai/protectt/app/security/shouldnotobfuscated/dto/InstalledAppMetaData;", "", "appName", "", "packageName", "baseApkHash", "signature", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAppName", "()Ljava/lang/String;", "getBaseApkHash", "getPackageName", "getSignature", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class InstalledAppMetaData {
    private final String appName;
    private final String baseApkHash;
    private final String packageName;
    private final String signature;

    public InstalledAppMetaData(String appName, String packageName, String baseApkHash, String str) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(baseApkHash, "baseApkHash");
        this.appName = appName;
        this.packageName = packageName;
        this.baseApkHash = baseApkHash;
        this.signature = str;
    }

    public static /* synthetic */ InstalledAppMetaData copy$default(InstalledAppMetaData installedAppMetaData, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = installedAppMetaData.appName;
        }
        if ((i10 & 2) != 0) {
            str2 = installedAppMetaData.packageName;
        }
        if ((i10 & 4) != 0) {
            str3 = installedAppMetaData.baseApkHash;
        }
        if ((i10 & 8) != 0) {
            str4 = installedAppMetaData.signature;
        }
        return installedAppMetaData.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAppName() {
        return this.appName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBaseApkHash() {
        return this.baseApkHash;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSignature() {
        return this.signature;
    }

    public final InstalledAppMetaData copy(String appName, String packageName, String baseApkHash, String signature) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(baseApkHash, "baseApkHash");
        return new InstalledAppMetaData(appName, packageName, baseApkHash, signature);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstalledAppMetaData)) {
            return false;
        }
        InstalledAppMetaData installedAppMetaData = (InstalledAppMetaData) other;
        return Intrinsics.areEqual(this.appName, installedAppMetaData.appName) && Intrinsics.areEqual(this.packageName, installedAppMetaData.packageName) && Intrinsics.areEqual(this.baseApkHash, installedAppMetaData.baseApkHash) && Intrinsics.areEqual(this.signature, installedAppMetaData.signature);
    }

    public final String getAppName() {
        return this.appName;
    }

    public final String getBaseApkHash() {
        return this.baseApkHash;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getSignature() {
        return this.signature;
    }

    public int hashCode() {
        int iIhueSqAL = YEvqLi.ihueSqAL(this.baseApkHash, YEvqLi.ihueSqAL(this.packageName, this.appName.hashCode() * 31, 31), 31);
        String str = this.signature;
        return iIhueSqAL + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "InstalledAppMetaData(appName=" + this.appName + ", packageName=" + this.packageName + ", baseApkHash=" + this.baseApkHash + ", signature=" + this.signature + ")";
    }
}
