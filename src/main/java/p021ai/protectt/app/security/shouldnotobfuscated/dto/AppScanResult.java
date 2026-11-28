package p021ai.protectt.app.security.shouldnotobfuscated.dto;

import android.graphics.drawable.Drawable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.YEvqLi;
import p104db.Gyx10a;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0080\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\nHÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00030\fHÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u000fHÆ\u0003Ja\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0013\u0010'\u001a\u00020\u000f2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\bHÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0015R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006+"}, d2 = {"Lai/protectt/app/security/shouldnotobfuscated/dto/AppScanResult;", "", "appName", "", "packageName", "appIcon", "Landroid/graphics/drawable/Drawable;", "riskScore", "", "status", "Lai/protectt/app/security/shouldnotobfuscated/dto/AppStatus;", "issues", "", "signature", "isHiddenApp", "", "(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;ILai/protectt/app/security/shouldnotobfuscated/dto/AppStatus;Ljava/util/List;Ljava/lang/String;Z)V", "getAppIcon", "()Landroid/graphics/drawable/Drawable;", "getAppName", "()Ljava/lang/String;", "()Z", "getIssues", "()Ljava/util/List;", "getPackageName", "getRiskScore", "()I", "getSignature", "getStatus", "()Lai/protectt/app/security/shouldnotobfuscated/dto/AppStatus;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class AppScanResult {
    private final Drawable appIcon;
    private final String appName;
    private final boolean isHiddenApp;
    private final List<String> issues;
    private final String packageName;
    private final int riskScore;
    private final String signature;
    private final AppStatus status;

    public AppScanResult(String appName, String packageName, Drawable drawable, int i10, AppStatus status, List<String> issues, String signature, boolean z10) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(issues, "issues");
        Intrinsics.checkNotNullParameter(signature, "signature");
        this.appName = appName;
        this.packageName = packageName;
        this.appIcon = drawable;
        this.riskScore = i10;
        this.status = status;
        this.issues = issues;
        this.signature = signature;
        this.isHiddenApp = z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AppScanResult copy$default(AppScanResult appScanResult, String str, String str2, Drawable drawable, int i10, AppStatus appStatus, List list, String str3, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = appScanResult.appName;
        }
        if ((i11 & 2) != 0) {
            str2 = appScanResult.packageName;
        }
        if ((i11 & 4) != 0) {
            drawable = appScanResult.appIcon;
        }
        if ((i11 & 8) != 0) {
            i10 = appScanResult.riskScore;
        }
        if ((i11 & 16) != 0) {
            appStatus = appScanResult.status;
        }
        if ((i11 & 32) != 0) {
            list = appScanResult.issues;
        }
        if ((i11 & 64) != 0) {
            str3 = appScanResult.signature;
        }
        if ((i11 & 128) != 0) {
            z10 = appScanResult.isHiddenApp;
        }
        String str4 = str3;
        boolean z11 = z10;
        AppStatus appStatus2 = appStatus;
        List list2 = list;
        return appScanResult.copy(str, str2, drawable, i10, appStatus2, list2, str4, z11);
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
    public final Drawable getAppIcon() {
        return this.appIcon;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getRiskScore() {
        return this.riskScore;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final AppStatus getStatus() {
        return this.status;
    }

    public final List<String> component6() {
        return this.issues;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSignature() {
        return this.signature;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsHiddenApp() {
        return this.isHiddenApp;
    }

    public final AppScanResult copy(String appName, String packageName, Drawable appIcon, int riskScore, AppStatus status, List<String> issues, String signature, boolean isHiddenApp) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(issues, "issues");
        Intrinsics.checkNotNullParameter(signature, "signature");
        return new AppScanResult(appName, packageName, appIcon, riskScore, status, issues, signature, isHiddenApp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppScanResult)) {
            return false;
        }
        AppScanResult appScanResult = (AppScanResult) other;
        return Intrinsics.areEqual(this.appName, appScanResult.appName) && Intrinsics.areEqual(this.packageName, appScanResult.packageName) && Intrinsics.areEqual(this.appIcon, appScanResult.appIcon) && this.riskScore == appScanResult.riskScore && this.status == appScanResult.status && Intrinsics.areEqual(this.issues, appScanResult.issues) && Intrinsics.areEqual(this.signature, appScanResult.signature) && this.isHiddenApp == appScanResult.isHiddenApp;
    }

    public final Drawable getAppIcon() {
        return this.appIcon;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final List<String> getIssues() {
        return this.issues;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final int getRiskScore() {
        return this.riskScore;
    }

    public final String getSignature() {
        return this.signature;
    }

    public final AppStatus getStatus() {
        return this.status;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    public int hashCode() {
        int iIhueSqAL = YEvqLi.ihueSqAL(this.packageName, this.appName.hashCode() * 31, 31);
        Drawable drawable = this.appIcon;
        int iIhueSqAL2 = YEvqLi.ihueSqAL(this.signature, (this.issues.hashCode() + ((this.status.hashCode() + Gyx10a.eszJ2B0a(this.riskScore, (iIhueSqAL + (drawable == null ? 0 : drawable.hashCode())) * 31, 31)) * 31)) * 31, 31);
        boolean z10 = this.isHiddenApp;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        return iIhueSqAL2 + r10;
    }

    public final boolean isHiddenApp() {
        return this.isHiddenApp;
    }

    public String toString() {
        return "AppScanResult(appName=" + this.appName + ", packageName=" + this.packageName + ", appIcon=" + this.appIcon + ", riskScore=" + this.riskScore + ", status=" + this.status + ", issues=" + this.issues + ", signature=" + this.signature + ", isHiddenApp=" + this.isHiddenApp + ")";
    }

    public /* synthetic */ AppScanResult(String str, String str2, Drawable drawable, int i10, AppStatus appStatus, List list, String str3, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i11 & 4) != 0 ? null : drawable, i10, appStatus, list, str3, (i11 & 128) != 0 ? false : z10);
    }
}
