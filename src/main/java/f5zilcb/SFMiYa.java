package f5zilcb;

import com.google.android.gms.common.internal.RootTelemetryConfiguration;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class SFMiYa {
    public static SFMiYa aXYSYCVY;
    public static final RootTelemetryConfiguration eLbhX59K = new RootTelemetryConfiguration(0, false, false, 0, 0);
    public RootTelemetryConfiguration eszJ2B0a;

    public static synchronized SFMiYa aXYSYCVY() {
        try {
            if (aXYSYCVY == null) {
                aXYSYCVY = new SFMiYa();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return aXYSYCVY;
    }

    public final synchronized void eLbhX59K(RootTelemetryConfiguration rootTelemetryConfiguration) {
        try {
            if (rootTelemetryConfiguration == null) {
                this.eszJ2B0a = eLbhX59K;
                return;
            }
            RootTelemetryConfiguration rootTelemetryConfiguration2 = this.eszJ2B0a;
            if (rootTelemetryConfiguration2 == null || rootTelemetryConfiguration2.fIz14cTt() < rootTelemetryConfiguration.fIz14cTt()) {
                this.eszJ2B0a = rootTelemetryConfiguration;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public RootTelemetryConfiguration eszJ2B0a() {
        return this.eszJ2B0a;
    }
}
