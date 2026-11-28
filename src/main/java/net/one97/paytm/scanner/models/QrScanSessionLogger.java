package net.one97.paytm.scanner.models;

import Am.N1vNRFSd;
import Dm.GU39Hcg;
import Dm.HicDZW;
import Dm.JQAVH;
import Im.MY3jR;
import J6.AAnYcst;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import net.one97.paytm.scanner.fastscan.I1KGSb0S;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class QrScanSessionLogger {
    public static final String ACTION_BACKGROUND = "Background";
    public static final String ACTION_CASHIER_LAUNCHED = "cashierLaunched";
    public static final String ACTION_EAS_LAUNCHED = "easLaunched";
    public static final String ACTION_OTHERS = "Others";
    public static final String ACTION_QRERROR = "QrError";
    public static final String ACTION_QRFOUND = "QrFound";
    public static final String ACTION_RECENTS = "Recents";
    public static final String ACTION_SCAN = "Scan";
    public static final String ACTION_SEARCH = "Search";
    public static final String ACTION_UPI = "UPI";
    public static final String TRIGGER_FOREGROUND = "Foreground";
    public static final String TRIGGER_SCAN = "Scan";
    public static final String logTag = "ScanAnalyticsEvents";
    private static QrScanSessionLogger qrScanSessionLogger;
    private final GU39Hcg analyticsReporter;
    public QrData qrData;
    private final HicDZW stateHolder;
    private final JQAVH timingTracker;
    private final String TAG = getClass().getName();
    public boolean torchTurnedOnAutomaticallyInFastScanFragment = false;

    private QrScanSessionLogger() {
        HicDZW hicDZW = new HicDZW(getInitCameraXZoomValue());
        this.stateHolder = hicDZW;
        JQAVH jqavh = new JQAVH(hicDZW);
        this.timingTracker = jqavh;
        this.analyticsReporter = new GU39Hcg(hicDZW, jqavh);
        this.qrData = hicDZW.zDWsfFRp();
    }

    private float getInitCameraXZoomValue() {
        try {
            return MY3jR.eszJ2B0a.eszJ2B0a().getValue();
        } catch (Throwable unused) {
            return 0.0f;
        }
    }

    public static QrScanSessionLogger getInstance() {
        if (qrScanSessionLogger == null) {
            qrScanSessionLogger = new QrScanSessionLogger();
        }
        return qrScanSessionLogger;
    }

    public static void setIsAlignTextShown(boolean z10) {
        HicDZW.uYRSwDm(z10);
    }

    public static void setLaunchSource(String str) {
        HicDZW.yxejkub(str);
    }

    public void destroy() {
        qrScanSessionLogger = null;
    }

    public float getCameraZoomValue() {
        return this.analyticsReporter.oZ7qYn();
    }

    public Pair<Integer, Integer> getPreviewSize() {
        return this.analyticsReporter.rjljd6i();
    }

    public String getResolutionAsString() {
        return this.analyticsReporter.zPJpxWz();
    }

    public String getTorchStateAsString() {
        return this.analyticsReporter.qLLw0g();
    }

    public QrData.UiMode getUiMode() {
        return HicDZW.dUI84();
    }

    public void incrementDarkFrames() {
        this.timingTracker.osx7Pl0E();
    }

    public boolean isToRecordOnPause() {
        return this.stateHolder.zPJpxWz();
    }

    public void onCameraInitialized() {
        this.timingTracker.dUI84();
    }

    public void onEnterAmountScreen() {
        this.timingTracker.oZ7qYn();
    }

    public void onEnterAmountScreenSettled(String str, String str2, String str3) {
        this.analyticsReporter.yxejkub(str, str2, str3);
    }

    public void onFirstFrameRender() {
        this.timingTracker.rjljd6i();
    }

    public void onQR2EnterAmountScreenSettled(String str, String str2, String str3) {
        this.analyticsReporter.mTWLV(str, str2, str3);
    }

    public void onQRProcessed(I1KGSb0S i1KGSb0S) {
        this.analyticsReporter.rJCQt16(i1KGSb0S);
    }

    public void onQrFirstFrameRender() {
        this.timingTracker.q1ORKN();
    }

    public void onQrFound(long j10) {
        this.timingTracker.uYRSwDm(j10);
    }

    public void onQrResolutionCamera1(String str, int i10, String str2) {
        this.timingTracker.rJCQt16(str, i10, str2);
    }

    public void onQrResolutionCameraX(I1KGSb0S i1KGSb0S, int i10, String str) {
        this.timingTracker.jAM6dcNA(i1KGSb0S, i10, str);
    }

    public void onScanInitialised() {
        this.analyticsReporter.jAM6dcNA();
    }

    public void onScanScreenReady() {
        this.timingTracker.rtsRj();
    }

    public void onSurfaceCreated() {
        this.timingTracker.oyaOvpOs();
    }

    public void recordTraceOnHawkeye(String str) {
        this.analyticsReporter.rtsRj(str);
    }

    public void recordTraceOnHawkeyeFromCamera(String str) {
        this.analyticsReporter.oyaOvpOs(str);
    }

    public void resetAllForUltra() {
        this.timingTracker.n84TFkA9();
    }

    public void resetUltraTimingsForCameraFirstFrame() {
        this.timingTracker.bsO5Vo();
    }

    public void saveTbackend() {
        this.timingTracker.sMxPLer();
    }

    public void saveTcache() {
        this.timingTracker.c1pvtY();
    }

    public void sendErrorCaseHawkeye() {
        this.analyticsReporter.bsO5Vo();
    }

    public void sendErrorCaseHawkeyeCameraX() {
        this.analyticsReporter.sMxPLer();
    }

    public void sendScanCompletedPulseEvent(String str, int i10, Long l10, String str2, String str3) {
        this.analyticsReporter.c1pvtY(str, i10, l10, str2, str3);
    }

    public void sendScanResolvedHawkeyeEvent(String str, int i10, Long l10, String str2, boolean z10, AAnYcst.MY3jR mY3jR, AtomicReference<Set<I1KGSb0S>> atomicReference) {
        this.analyticsReporter.eImdmIyv(str, i10, l10, str2, z10, mY3jR, atomicReference);
    }

    public void setAnalysisMetadata(AAnYcst.MY3jR mY3jR) {
        this.stateHolder.qLLw0g(mY3jR);
    }

    public void setAttachChildViewTime(Long l10) {
        this.stateHolder.zDWsfFRp().setAttachChildViewTime(l10);
    }

    public void setBorderAnimationTime(Long l10) {
        this.stateHolder.zDWsfFRp().setBorderAnimationTime(l10);
    }

    public void setModuleInitTime(Long l10) {
        this.stateHolder.zDWsfFRp().setModuleInitTime(l10);
    }

    public void setNewTriggerPoint(String str) {
        this.timingTracker.eImdmIyv(str);
    }

    public void setQrBurstAnimationTime(Long l10) {
        this.stateHolder.zDWsfFRp().setQrBurstAnimationTime(l10);
    }

    public void setRecentsDataLoadTime(Long l10) {
        this.stateHolder.zDWsfFRp().setRecentsDataLoadTime(l10);
    }

    public void setRecentsUiRenderingTime(Long l10) {
        this.stateHolder.zDWsfFRp().setRecentsContainerRenderingTimeRenderingTime(l10);
    }

    public void setScanClickToUiVisible() {
        this.timingTracker.mK94T();
    }

    public void setScanConfigData(N1vNRFSd n1vNRFSd) {
        this.stateHolder.mTWLV(n1vNRFSd);
    }

    public void setScannedQrData(I1KGSb0S i1KGSb0S) {
        this.stateHolder.rJCQt16(i1KGSb0S);
    }

    public void setScannerUiBindingCreationTime(Long l10) {
        this.stateHolder.zDWsfFRp().setScannerUiBindingCreationTime(l10);
    }

    public void setScannerUiContainerCreationTime(Long l10) {
        this.stateHolder.zDWsfFRp().setScannerUiContainerCreationTime(l10);
    }

    public void setTcacheTBackendStartTime() {
        this.timingTracker.eTQUrp();
    }

    public void setToRecordOnPause(boolean z10) {
        this.stateHolder.jAM6dcNA(z10);
    }

    public void setTransitionFlowSrc(String str) {
        this.stateHolder.rtsRj(str);
    }

    public void setTriggerPoint(String str) {
        this.timingTracker.nyeBEo(str);
    }

    public void setUiMode(QrData.UiMode uiMode) {
        HicDZW.oyaOvpOs(uiMode);
    }

    public void setUltraScannerUiResumed() {
        this.timingTracker.wtGiK9b(UltraScannerMetrics.INSTANCE.stopFragmentInitToUiResume());
    }

    public void setZoomCameraByAutoZoom(float f10) {
        setZoomCameraX(f10);
        this.stateHolder.uTIfLNK0(true);
    }

    public void setZoomCameraX(float f10) {
        this.stateHolder.q1ORKN(f10);
    }

    public void startCameraInitialization() {
        this.timingTracker.jdF33N();
    }

    public void startCameraPreview() {
        this.timingTracker.gA0EO();
    }

    public void startEASMeasure() {
        this.timingTracker.fk0tr();
    }

    public void startLoadingUltraScannerUi() {
        this.timingTracker.z3luKc("Scan");
    }

    public void startMeasureCameraFirstFrame() {
        this.timingTracker.egsKh("Scan");
    }

    public void startMeasureCameraFirstFrameFromBackground() {
        this.timingTracker.ceTXybVl(ACTION_BACKGROUND);
    }

    public void startQr2EasMeasure() {
        this.timingTracker.d3penA();
    }

    public void startSurfaceCreation() {
        this.timingTracker.f4bPf();
    }
}
