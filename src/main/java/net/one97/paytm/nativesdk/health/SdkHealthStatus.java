package net.one97.paytm.nativesdk.health;

import kotlin.Metadata;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lnet/one97/paytm/nativesdk/health/SdkHealthStatus;", "", "<init>", "()V", "HEALTH_PATH", "", RkpDetection.RKP_TAG, "status", "Lnet/one97/paytm/nativesdk/health/HealthStatus;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SdkHealthStatus {
    public static final int $stable = 0;
    public static final String HEALTH_PATH = "/health";
    public static final SdkHealthStatus INSTANCE = new SdkHealthStatus();
    private static final String TAG = "SdkHealthStatus";

    private SdkHealthStatus() {
    }

    public final HealthStatus status() {
        return new HealthStatus(true, "1.0", "SDK operational");
    }
}
