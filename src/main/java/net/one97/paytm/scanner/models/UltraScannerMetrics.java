package net.one97.paytm.scanner.models;

import kotlin.Metadata;
import net.one97.paytm.scanner.utils.IMpOqqn;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\u0006J\r\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\tJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0003J\r\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u000bJ\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0011\u0010\u0006J\r\u0010\u0012\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\tJ\r\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u000bJ\r\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0015\u0010\u0006J\u000f\u0010\u0016\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0016\u0010\u0006J\r\u0010\u0017\u001a\u00020\u000e¢\u0006\u0004\b\u0017\u0010\u0003R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001a¨\u0006\u001d"}, d2 = {"Lnet/one97/paytm/scanner/models/UltraScannerMetrics;", "", "<init>", "()V", "", "getFragmentInitToUiResumeTime", "()Ljava/lang/Long;", "", "startFragmentInitToUiResume", "()Z", "stopFragmentInitToUiResume", "()J", "getSwipeToCameraFirstFrameTime", "startSwipeToCameraFirstFrame", "", "resetSwipeToCameraFirstFrame", "stopSwipeToCameraFirstFrame", "getCameraFirstFrameToQrResolveTime", "startCameraFirstFrameToQrResolve", "stopCameraFirstFrameToQrResolve", "resetCameraFirstFrameToQrResolve", "getTotalTimeFromCameraFirstFrameToQrResolve", "getTotalTimeFromFragmentInitToQrResolve", "resetAll", "Lnet/one97/paytm/scanner/utils/IMpOqqn;", "fragmentInitToUiResume", "Lnet/one97/paytm/scanner/utils/IMpOqqn;", "swipeToCameraFirstFrame", "cameraFirstFrameToQrResolve", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UltraScannerMetrics {
    public static final UltraScannerMetrics INSTANCE = new UltraScannerMetrics();
    private static final IMpOqqn fragmentInitToUiResume = new IMpOqqn("FragmentInit2UiResume");
    private static final IMpOqqn swipeToCameraFirstFrame = new IMpOqqn("Swipe2CameraFirstFrame");
    private static final IMpOqqn cameraFirstFrameToQrResolve = new IMpOqqn("CameraFirstFrame2QrResolve");

    private UltraScannerMetrics() {
    }

    public final Long getCameraFirstFrameToQrResolveTime() {
        return cameraFirstFrameToQrResolve.eszJ2B0a();
    }

    public final Long getFragmentInitToUiResumeTime() {
        return fragmentInitToUiResume.eszJ2B0a();
    }

    public final Long getSwipeToCameraFirstFrameTime() {
        return swipeToCameraFirstFrame.eszJ2B0a();
    }

    public final Long getTotalTimeFromCameraFirstFrameToQrResolve() {
        Long swipeToCameraFirstFrameTime = getSwipeToCameraFirstFrameTime();
        Long cameraFirstFrameToQrResolveTime = getCameraFirstFrameToQrResolveTime();
        if (swipeToCameraFirstFrameTime == null || cameraFirstFrameToQrResolveTime == null) {
            return null;
        }
        return Long.valueOf(swipeToCameraFirstFrameTime.longValue() + cameraFirstFrameToQrResolveTime.longValue());
    }

    public final Long getTotalTimeFromFragmentInitToQrResolve() {
        Long fragmentInitToUiResumeTime = getFragmentInitToUiResumeTime();
        Long cameraFirstFrameToQrResolveTime = getCameraFirstFrameToQrResolveTime();
        if (fragmentInitToUiResumeTime == null || cameraFirstFrameToQrResolveTime == null) {
            return null;
        }
        return Long.valueOf(fragmentInitToUiResumeTime.longValue() + cameraFirstFrameToQrResolveTime.longValue());
    }

    public final void resetAll() {
        fragmentInitToUiResume.aXYSYCVY();
        swipeToCameraFirstFrame.aXYSYCVY();
        cameraFirstFrameToQrResolve.aXYSYCVY();
    }

    public final void resetCameraFirstFrameToQrResolve() {
        cameraFirstFrameToQrResolve.aXYSYCVY();
    }

    public final void resetSwipeToCameraFirstFrame() {
        swipeToCameraFirstFrame.aXYSYCVY();
    }

    public final boolean startCameraFirstFrameToQrResolve() {
        return cameraFirstFrameToQrResolve.eLbhX59K();
    }

    public final boolean startFragmentInitToUiResume() {
        return fragmentInitToUiResume.eLbhX59K();
    }

    public final boolean startSwipeToCameraFirstFrame() {
        return swipeToCameraFirstFrame.eLbhX59K();
    }

    public final long stopCameraFirstFrameToQrResolve() {
        return cameraFirstFrameToQrResolve.zDWsfFRp();
    }

    public final long stopFragmentInitToUiResume() {
        return fragmentInitToUiResume.zDWsfFRp();
    }

    public final long stopSwipeToCameraFirstFrame() {
        return swipeToCameraFirstFrame.zDWsfFRp();
    }
}
