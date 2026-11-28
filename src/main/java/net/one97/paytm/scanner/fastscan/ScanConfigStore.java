package net.one97.paytm.scanner.fastscan;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\bf\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001eR\u0014\u0010\u0003\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0004R\u0014\u0010\u0016\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0004R\u0014\u0010\u0018\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0004R\u0014\u0010\u001a\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0004R\u0014\u0010\u001b\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0004R\u0014\u0010\u001c\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0004¨\u0006\u001f"}, d2 = {"Lnet/one97/paytm/scanner/fastscan/ScanConfigStore;", "", "", "isRecentsEnabled", "()Z", "isGrowthWidgetEnabled", "getShowMyQrOnScanner", "showMyQrOnScanner", "", "getMyQrRedirectDeeplink", "()Ljava/lang/String;", "myQrRedirectDeeplink", "LGm/MY3jR;", "getScanosaurConfig", "()LGm/MY3jR;", "scanosaurConfig", "Lkotlin/text/Regex;", "getPriorityQrPayeeRegex", "()Lkotlin/text/Regex;", "priorityQrPayeeRegex", "isFullScreenScannerEnabled", "getEnableScannerNetAnimation", "enableScannerNetAnimation", "getEnableDarkModePulseAnimation", "enableDarkModePulseAnimation", "getResolutionOptimization", "resolutionOptimization", "isAutoZoomEnabled", "isMotionDetectionEnabled", "Provider", "MY3jR", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ScanConfigStore {

    /* JADX INFO: renamed from: Provider, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.aXYSYCVY;

    /* JADX INFO: renamed from: net.one97.paytm.scanner.fastscan.ScanConfigStore$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion implements ScanConfigStore {
        public static final /* synthetic */ Companion aXYSYCVY = new Companion();
        public final /* synthetic */ RNKsLmd eszJ2B0a = RNKsLmd.eszJ2B0a;

        @Override // net.one97.paytm.scanner.fastscan.ScanConfigStore
        public boolean getEnableDarkModePulseAnimation() {
            return this.eszJ2B0a.getEnableDarkModePulseAnimation();
        }

        @Override // net.one97.paytm.scanner.fastscan.ScanConfigStore
        public boolean getEnableScannerNetAnimation() {
            return this.eszJ2B0a.getEnableScannerNetAnimation();
        }

        @Override // net.one97.paytm.scanner.fastscan.ScanConfigStore
        public String getMyQrRedirectDeeplink() {
            return this.eszJ2B0a.getMyQrRedirectDeeplink();
        }

        @Override // net.one97.paytm.scanner.fastscan.ScanConfigStore
        public Regex getPriorityQrPayeeRegex() {
            return this.eszJ2B0a.getPriorityQrPayeeRegex();
        }

        @Override // net.one97.paytm.scanner.fastscan.ScanConfigStore
        public boolean getResolutionOptimization() {
            return this.eszJ2B0a.getResolutionOptimization();
        }

        @Override // net.one97.paytm.scanner.fastscan.ScanConfigStore
        public Gm.MY3jR getScanosaurConfig() {
            Gm.MY3jR scanosaurConfig = this.eszJ2B0a.getScanosaurConfig();
            Intrinsics.checkNotNullExpressionValue(scanosaurConfig, "<get-scanosaurConfig>(...)");
            return scanosaurConfig;
        }

        @Override // net.one97.paytm.scanner.fastscan.ScanConfigStore
        public boolean getShowMyQrOnScanner() {
            return this.eszJ2B0a.getShowMyQrOnScanner();
        }

        @Override // net.one97.paytm.scanner.fastscan.ScanConfigStore
        public boolean isAutoZoomEnabled() {
            return this.eszJ2B0a.isAutoZoomEnabled();
        }

        @Override // net.one97.paytm.scanner.fastscan.ScanConfigStore
        public boolean isFullScreenScannerEnabled() {
            return this.eszJ2B0a.isFullScreenScannerEnabled();
        }

        @Override // net.one97.paytm.scanner.fastscan.ScanConfigStore
        public boolean isGrowthWidgetEnabled() {
            return this.eszJ2B0a.isGrowthWidgetEnabled();
        }

        @Override // net.one97.paytm.scanner.fastscan.ScanConfigStore
        public boolean isMotionDetectionEnabled() {
            return this.eszJ2B0a.isMotionDetectionEnabled();
        }

        @Override // net.one97.paytm.scanner.fastscan.ScanConfigStore
        public boolean isRecentsEnabled() {
            return this.eszJ2B0a.isRecentsEnabled();
        }
    }

    boolean getEnableDarkModePulseAnimation();

    boolean getEnableScannerNetAnimation();

    String getMyQrRedirectDeeplink();

    Regex getPriorityQrPayeeRegex();

    boolean getResolutionOptimization();

    Gm.MY3jR getScanosaurConfig();

    boolean getShowMyQrOnScanner();

    boolean isAutoZoomEnabled();

    boolean isFullScreenScannerEnabled();

    boolean isGrowthWidgetEnabled();

    boolean isMotionDetectionEnabled();

    boolean isRecentsEnabled();
}
