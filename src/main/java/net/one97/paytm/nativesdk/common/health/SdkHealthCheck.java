package net.one97.paytm.nativesdk.common.health;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\b\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lnet/one97/paytm/nativesdk/common/health/SdkHealthCheck;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "status", "Lnet/one97/paytm/nativesdk/common/health/HealthStatus;", "context", "Landroid/content/Context;", "checkSdkVersion", "Lnet/one97/paytm/nativesdk/common/health/CheckResult;", "checkContext", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SdkHealthCheck {
    public static final int $stable = 0;
    public static final SdkHealthCheck INSTANCE = new SdkHealthCheck();
    private static final String TAG = "SdkHealthCheck";

    private SdkHealthCheck() {
    }

    private final CheckResult checkContext(Context context) {
        try {
            context.getPackageName();
            return new CheckResult("context_valid", CheckStatus.PASS, "Application context is valid");
        } catch (Exception e10) {
            return new CheckResult("context_valid", CheckStatus.FAIL, "Invalid context: " + e10.getMessage());
        }
    }

    private final CheckResult checkSdkVersion() {
        return new CheckResult("sdk_version", CheckStatus.PASS, "SDK version 1.0");
    }

    public final HealthStatus status(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        arrayList.add(checkSdkVersion());
        arrayList.add(checkContext(context));
        boolean z10 = true;
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (((CheckResult) it2.next()).getStatus() != CheckStatus.PASS) {
                    z10 = false;
                    break;
                }
            }
        }
        ArrayList<CheckResult> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((CheckResult) obj).getStatus() != CheckStatus.PASS) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (CheckResult checkResult : arrayList2) {
            arrayList3.add(checkResult.getName() + ": " + checkResult.getMessage());
        }
        return new HealthStatus(z10, "1.0", arrayList, arrayList3);
    }
}
