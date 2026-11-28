package p021ai.protectt.app.security.shouldnotobfuscated.dto;

import android.content.Intent;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0017"}, d2 = {"Lai/protectt/app/security/shouldnotobfuscated/dto/HarmfulAppInfo;", "", "appName", "", "packageName", "navigationIntent", "Landroid/content/Intent;", "(Ljava/lang/String;Ljava/lang/String;Landroid/content/Intent;)V", "getAppName", "()Ljava/lang/String;", "getNavigationIntent", "()Landroid/content/Intent;", "getPackageName", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class HarmfulAppInfo {
    private final String appName;
    private final Intent navigationIntent;
    private final String packageName;

    public HarmfulAppInfo(String str, String str2, Intent intent) {
        this.appName = str;
        this.packageName = str2;
        this.navigationIntent = intent;
    }

    public static /* synthetic */ HarmfulAppInfo copy$default(HarmfulAppInfo harmfulAppInfo, String str, String str2, Intent intent, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = harmfulAppInfo.appName;
        }
        if ((i10 & 2) != 0) {
            str2 = harmfulAppInfo.packageName;
        }
        if ((i10 & 4) != 0) {
            intent = harmfulAppInfo.navigationIntent;
        }
        return harmfulAppInfo.copy(str, str2, intent);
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
    public final Intent getNavigationIntent() {
        return this.navigationIntent;
    }

    public final HarmfulAppInfo copy(String appName, String packageName, Intent navigationIntent) {
        return new HarmfulAppInfo(appName, packageName, navigationIntent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HarmfulAppInfo)) {
            return false;
        }
        HarmfulAppInfo harmfulAppInfo = (HarmfulAppInfo) other;
        return Intrinsics.areEqual(this.appName, harmfulAppInfo.appName) && Intrinsics.areEqual(this.packageName, harmfulAppInfo.packageName) && Intrinsics.areEqual(this.navigationIntent, harmfulAppInfo.navigationIntent);
    }

    public final String getAppName() {
        return this.appName;
    }

    public final Intent getNavigationIntent() {
        return this.navigationIntent;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public int hashCode() {
        String str = this.appName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.packageName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Intent intent = this.navigationIntent;
        return iHashCode2 + (intent != null ? intent.hashCode() : 0);
    }

    public String toString() {
        return "HarmfulAppInfo(appName=" + this.appName + ", packageName=" + this.packageName + ", navigationIntent=" + this.navigationIntent + ")";
    }

    public /* synthetic */ HarmfulAppInfo(String str, String str2, Intent intent, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i10 & 4) != 0 ? null : intent);
    }
}
