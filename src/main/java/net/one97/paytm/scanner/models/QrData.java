package net.one97.paytm.scanner.models;

import Im.MY3jR;
import Sm.W7Cnq5;
import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.scanner.fastscan.H8UuVVi;
import net.one97.paytm.scanner.fastscan.ScanConfigStore;
import net.one97.paytm.scanner.utils.ScanPayGtmKeys;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class QrData implements IJRDataModel {

    @SerializedName("Tbackend")
    private Long Tbackend;

    @SerializedName("Tcache")
    private Long Tcache;

    @SerializedName("Tpayment")
    private Long Tpayment;

    @SerializedName("Tprocess")
    private Long Tprocess;

    @SerializedName("Tscan")
    private Long Tscan;

    @SerializedName("ui_ff")
    private Long UIVisible_firstFrame;

    @SerializedName("qrf_a")
    private float acceleration;

    @SerializedName("acvt")
    private Long attachChildViewTime;

    @SerializedName("lnd_anim")
    private boolean borderAnimationFlag;

    @SerializedName("bat")
    private Long borderAnimationTime;

    @SerializedName("byAutoz")
    private boolean byAutoZoom;

    @SerializedName("cameraFocusMode")
    String cameraFocusMode;

    @SerializedName("cameraOpenTime")
    private Long cameraOpenTime;

    @SerializedName("cameraPictureHeight")
    private int cameraPictureHeight;

    @SerializedName("cameraPictureWidth")
    private int cameraPictureWidth;

    @SerializedName("cameraPreviewTime")
    private Long cameraPreviewTime;

    @SerializedName("cameraResolutionHeight")
    private int cameraResolutionHeight;

    @SerializedName("cameraResolutionWidth")
    private int cameraResolutionWidth;

    @SerializedName("cameraZoomvalue")
    private float cameraZoomvalue;

    @SerializedName("correctionLevel")
    private String correctionLevel;

    @SerializedName("darkp")
    private float darkPercent;

    @SerializedName("eventEndTime")
    private Long eventEndTime;

    @SerializedName("eventName")
    private String eventName;

    @SerializedName("eventStartTime")
    private Long eventStartTime;

    @SerializedName("failReason")
    private String failReason;

    @SerializedName("firebaseReceivedFrameCount")
    private int firebaseReceivedFrameCount;

    @SerializedName("firebase_failed_attempts")
    private int firebase_failed_attempts;

    @SerializedName("firstFrame_QrFound")
    private Long firstFrame_QrFound;

    @SerializedName("ff_qrf")
    private Long firstFrame_qrFoundNew;

    @SerializedName("firstQrDetectedTime")
    private String firstQrDetectedTime;

    @SerializedName("flow")
    private String flow;

    @SerializedName(ScanPayGtmKeys.KEY_SCANNER_AUTO_ZOOM_ENABLED)
    private final boolean isAutoZoomFeatureEnabled;

    @SerializedName("scMnOn")
    private boolean isMotionDetectionEnabled;

    @SerializedName("isMultiQREnabled")
    private String isMultiQREnabled;

    @SerializedName("pinf")
    private final boolean isPreinflateEnabled;

    @SerializedName(ScanPayGtmKeys.KEY_ENABLE_RECENTS)
    private final String isRecentsEnabled;

    @SerializedName("isSuccess")
    private String isSuccess;

    @SerializedName("isWinner")
    private String isWinner;

    @SerializedName("lsrc")
    private String launchSource;

    @SerializedName("mit")
    private Long moduleInitTime;

    @SerializedName("mqr")
    private String multi_qr;

    @SerializedName("nullDataFrameCount")
    private int nullDataFrameCount;

    @SerializedName("qr2eas")
    private float qr2eas;

    @SerializedName("qr_det_sctr")
    private boolean qrBurstAnimationFlag;

    @SerializedName("qbat")
    private Long qrBurstAnimationTime;

    @SerializedName("qrFound_qrResolution")
    private Long qrFound_qrResolution;

    @SerializedName("qrf_qrr")
    private String qrFound_qrResolutionNew;

    @SerializedName("qrPayload")
    private String qrPayload;

    @SerializedName("qrResolution_enterAmount")
    private Long qrResolution_enterAmount;

    @SerializedName("qrVersion")
    private String qrVersion;

    @SerializedName("rcrt")
    private Long recentsContainerRenderingTime;

    @SerializedName("rdlt")
    private Long recentsDataLoadTime;

    @SerializedName(ScanPayGtmKeys.IS_RESOLUTION_OPTIMIZATION_ENABLED)
    private final String resolutionOptimization;

    @SerializedName("sc_ui")
    private Long scanClick_UIVisible;

    @SerializedName("scanClick_enterAmount")
    private Long scanClick_enterAmount;

    @SerializedName("scanClick_firstFrame")
    private Long scanClick_firstFrame;

    @SerializedName("sc_ff_tt")
    private Long scanClick_firstFrame_timeTaken;

    @SerializedName("sc_qrf")
    private Long scanClick_qrFound;

    @SerializedName("sc_qrr_tt")
    private Long scanClick_qrResolve_timeTaken;

    @SerializedName("scanClick_scanScreenReady")
    private Long scanClick_scanScreenReady;

    @SerializedName("scanDuration")
    private Long scanDuration;

    @SerializedName("scanPaySessionEndTime")
    private String scanPaySessionEndTime;

    @SerializedName("scanPaySessionStartTime")
    private String scanPaySessionStartTime;

    @SerializedName("scanSessionId")
    private String scanSessionId;

    @SerializedName("scannedCount")
    private String scannedCount;

    @SerializedName("sbct")
    private Long scannerUiBindingCreationTime;

    @SerializedName("scct")
    private Long scannerUiContainerCreationTime;

    @SerializedName("screenName")
    private String screenName;

    @SerializedName("shouldDetectProfileQR")
    private String shouldDetectProfileQR;

    @SerializedName("status")
    private String status;

    @SerializedName("surfaceCreatedTime")
    private Long surfaceCreatedTime;

    @SerializedName("timeTaken")
    private Long timeTaken;

    /* JADX INFO: renamed from: tp, reason: collision with root package name */
    @SerializedName("tp")
    private String f4033tp;

    @SerializedName("trigger_point")
    private String trigger_point;

    @SerializedName("upiHandle")
    private String upiHandle;

    @SerializedName("vwExp")
    private int vwExp;

    @SerializedName("winnerLibName")
    String winnerLibName;

    @SerializedName("zxingReceivedFrameCount")
    private int zxingReceivedFrameCount;

    @SerializedName("zxing_falied_attempts")
    private int zxing_falied_attempts;

    @SerializedName("action")
    private String action = "Scan";

    @SerializedName("barcodeSuccessDecodeTime")
    Long barcodeSuccessDecodeTime = 0L;

    @SerializedName("camera2InfoSupportedHardwareLevel")
    private final int camera2InfoSupportedHardwareLevel = getCamera2InfoSupportedHardwareLevel();

    @SerializedName("scannerVersion")
    private final float scannerVersion = getScannerVersion();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public enum UiMode {
        BOX(1),
        FULL(2),
        ULTRA(3),
        CORE_MODULE_REVAMP(4);

        public final int value;

        UiMode(int i10) {
            this.value = i10;
        }
    }

    public QrData() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("");
        ScanConfigStore.Companion mY3jR = ScanConfigStore.INSTANCE;
        sb2.append(mY3jR.isRecentsEnabled());
        this.isRecentsEnabled = sb2.toString();
        this.resolutionOptimization = "" + mY3jR.getResolutionOptimization();
        this.isAutoZoomFeatureEnabled = isAutoZoomFeatureEnabled();
        this.byAutoZoom = false;
        this.isMotionDetectionEnabled = isMotionDetectionEnabled();
        this.isPreinflateEnabled = W7Cnq5.rjljd6i();
    }

    public float getAcceleration() {
        return this.acceleration;
    }

    public String getAction() {
        return this.action;
    }

    public Long getAttachChildViewTime() {
        return this.attachChildViewTime;
    }

    public long getBarcodeSuccessDecodeTime() {
        return this.barcodeSuccessDecodeTime.longValue();
    }

    public boolean getBorderAnimationFlag() {
        return this.borderAnimationFlag;
    }

    public Long getBorderAnimationTime() {
        return this.borderAnimationTime;
    }

    public int getCamera2InfoSupportedHardwareLevel() {
        try {
            return H8UuVVi.zDWsfFRp().intValue();
        } catch (Throwable unused) {
            return -1;
        }
    }

    public String getCameraFocusMode() {
        return this.cameraFocusMode;
    }

    public Long getCameraOpenTime() {
        return this.cameraOpenTime;
    }

    public int getCameraPictureHeight() {
        return this.cameraPictureHeight;
    }

    public int getCameraPictureWidth() {
        return this.cameraPictureWidth;
    }

    public Long getCameraPreviewTime() {
        return this.cameraPreviewTime;
    }

    public int getCameraResolutionHeight() {
        return this.cameraResolutionHeight;
    }

    public int getCameraResolutionWidth() {
        return this.cameraResolutionWidth;
    }

    public float getCameraZoomvalue() {
        return this.cameraZoomvalue;
    }

    public String getCorrectionLevel() {
        return this.correctionLevel;
    }

    public float getDarkPercent() {
        return this.darkPercent;
    }

    public Long getEventEndTime() {
        return this.eventEndTime;
    }

    public String getEventName() {
        return this.eventName;
    }

    public Long getEventStartTime() {
        return this.eventStartTime;
    }

    public float getExposure() {
        if (net.one97.paytm.scanner.utils.H8UuVVi.aXYSYCVY()) {
            return MY3jR.eszJ2B0a.dUI84();
        }
        return 0.0f;
    }

    public String getFailReason() {
        return this.failReason;
    }

    public int getFirebaseReceivedFrameCount() {
        return this.firebaseReceivedFrameCount;
    }

    public int getFirebase_failed_attempts() {
        return this.firebase_failed_attempts;
    }

    public Long getFirstFrame_QrFound() {
        return this.firstFrame_QrFound;
    }

    public Long getFirstFrame_qrFoundNew() {
        return this.firstFrame_qrFoundNew;
    }

    public String getFirstQrDetectedTime() {
        return this.firstQrDetectedTime;
    }

    public String getFlow() {
        return this.flow;
    }

    public String getIsMultiQREnabled() {
        return this.isMultiQREnabled;
    }

    public String getIsRecentsEnabled() {
        return this.isRecentsEnabled;
    }

    public String getIsSuccess() {
        return this.isSuccess;
    }

    public String getIsWinner() {
        return this.isWinner;
    }

    public String getLaunchSource() {
        return this.launchSource;
    }

    public Long getModuleInitTime() {
        return this.moduleInitTime;
    }

    public String getMulti_qr() {
        return this.multi_qr;
    }

    public int getNullDataFrameCount() {
        return this.nullDataFrameCount;
    }

    public float getQr2eas() {
        return this.qr2eas;
    }

    public boolean getQrBurstAnimationFlag() {
        return this.qrBurstAnimationFlag;
    }

    public Long getQrBurstAnimationTime() {
        return this.qrBurstAnimationTime;
    }

    public Long getQrFound_qrResolution() {
        return this.qrFound_qrResolution;
    }

    public String getQrFound_qrResolutionNew() {
        return this.qrFound_qrResolutionNew;
    }

    public String getQrPayload() {
        return this.qrPayload;
    }

    public Long getQrResolution_enterAmount() {
        return this.qrResolution_enterAmount;
    }

    public String getQrVersion() {
        return this.qrVersion;
    }

    public Long getRecentsContainerRenderingTime() {
        return this.recentsContainerRenderingTime;
    }

    public Long getRecentsDataLoadTime() {
        return this.recentsDataLoadTime;
    }

    public String getResolutionOptimization() {
        return this.resolutionOptimization;
    }

    public Long getScanClick_UIVisible() {
        return this.scanClick_UIVisible;
    }

    public Long getScanClick_enterAmount() {
        return this.scanClick_enterAmount;
    }

    public Long getScanClick_firstFrame() {
        return this.scanClick_firstFrame;
    }

    public Long getScanClick_firstFrame_timeTaken() {
        return this.scanClick_firstFrame_timeTaken;
    }

    public Long getScanClick_qrFound() {
        return this.scanClick_qrFound;
    }

    public Long getScanClick_qrResolve_timeTaken() {
        return this.scanClick_qrResolve_timeTaken;
    }

    public Long getScanClick_scanScreenReady() {
        return this.scanClick_scanScreenReady;
    }

    public Long getScanDuration() {
        return this.scanDuration;
    }

    public String getScanPaySessionEndTime() {
        return this.scanPaySessionEndTime;
    }

    public String getScanPaySessionStartTime() {
        return this.scanPaySessionStartTime;
    }

    public String getScanSessionId() {
        return this.scanSessionId;
    }

    public String getScanTriggerPoint() {
        return this.f4033tp;
    }

    public String getScannedCount() {
        return this.scannedCount;
    }

    public Long getScannerUiBindingCreationTime() {
        return this.scannerUiBindingCreationTime;
    }

    public Long getScannerUiContainerCreationTime() {
        return this.scannerUiContainerCreationTime;
    }

    public float getScannerVersion() {
        try {
            return net.one97.paytm.scanner.utils.H8UuVVi.aXYSYCVY() ? 2.0f : 1.5f;
        } catch (Throwable unused) {
            return -1.0f;
        }
    }

    public String getScreenName() {
        return this.screenName;
    }

    public String getShouldDetectProfileQR() {
        return this.shouldDetectProfileQR;
    }

    public String getStatus() {
        return this.status;
    }

    public Long getSurfaceCreatedTime() {
        return this.surfaceCreatedTime;
    }

    public Long getTbackend() {
        return this.Tbackend;
    }

    public Long getTcache() {
        return this.Tcache;
    }

    public Long getTimeTaken() {
        return this.timeTaken;
    }

    public String getTp() {
        return this.f4033tp;
    }

    public Long getTpayment() {
        return this.Tpayment;
    }

    public Long getTprocess() {
        return this.Tprocess;
    }

    public String getTrigger_point() {
        return this.trigger_point;
    }

    public Long getTscan() {
        return this.Tscan;
    }

    public Long getUIVisible_firstFrame() {
        return this.UIVisible_firstFrame;
    }

    public String getUpiHandle() {
        return this.upiHandle;
    }

    public int getVwExp() {
        return this.vwExp;
    }

    public String getWinnerLibName() {
        return this.winnerLibName;
    }

    public int getZxingReceivedFrameCount() {
        return this.zxingReceivedFrameCount;
    }

    public int getZxing_falied_attempts() {
        return this.zxing_falied_attempts;
    }

    public boolean isAutoZoomFeatureEnabled() {
        return ScanConfigStore.INSTANCE.isAutoZoomEnabled();
    }

    public boolean isByAutoZoom() {
        return this.byAutoZoom;
    }

    public boolean isMotionDetectionEnabled() {
        return ScanConfigStore.INSTANCE.isMotionDetectionEnabled();
    }

    public boolean isPreinflateEnabled() {
        return this.isPreinflateEnabled;
    }

    public String isRecentsEnabled() {
        return this.isRecentsEnabled;
    }

    public void setAcceleration(float f10) {
        this.acceleration = f10;
    }

    public void setAction(String str) {
        this.action = str;
    }

    public void setAttachChildViewTime(Long l10) {
        this.attachChildViewTime = l10;
    }

    public void setBarcodeDecodeTime(Long l10) {
        this.qrResolution_enterAmount = l10;
    }

    public void setBarcodeSuccessDecodeTime(Long l10) {
        this.barcodeSuccessDecodeTime = l10;
    }

    public void setBorderAnimationFlag(boolean z10) {
        this.borderAnimationFlag = z10;
    }

    public void setBorderAnimationTime(Long l10) {
        this.borderAnimationTime = l10;
    }

    public void setByAutoZoom(boolean z10) {
        this.byAutoZoom = z10;
    }

    public void setCameraFocusMode(String str) {
        this.cameraFocusMode = str;
    }

    public void setCameraOpenTime(Long l10) {
        this.cameraOpenTime = l10;
    }

    public void setCameraPictureHeight(int i10) {
        this.cameraPictureHeight = i10;
    }

    public void setCameraPictureWidth(int i10) {
        this.cameraPictureWidth = i10;
    }

    public void setCameraPreviewTime(Long l10) {
        this.cameraPreviewTime = l10;
    }

    public void setCameraResolutionHeight(int i10) {
        this.cameraResolutionHeight = i10;
    }

    public void setCameraResolutionWidth(int i10) {
        this.cameraResolutionWidth = i10;
    }

    public void setCameraZoomvalue(float f10) {
        this.cameraZoomvalue = f10;
    }

    public void setCorrectionLevel(String str) {
        this.correctionLevel = str;
    }

    public void setDarkPercent(float f10) {
        this.darkPercent = f10;
    }

    public void setEventEndTime(Long l10) {
        this.eventEndTime = l10;
    }

    public void setEventName(String str) {
        this.eventName = str;
    }

    public void setEventStartTime(Long l10) {
        this.eventStartTime = l10;
    }

    public void setFailReason(String str) {
        this.failReason = str;
    }

    public void setFirebaseReceivedFrameCount(int i10) {
        this.firebaseReceivedFrameCount = i10;
    }

    public void setFirebase_failed_attempts(int i10) {
        this.firebase_failed_attempts = i10;
    }

    public void setFirstFrame_QrFound(Long l10) {
        this.firstFrame_QrFound = l10;
    }

    public void setFirstFrame_qrFoundNew(Long l10) {
        this.firstFrame_qrFoundNew = l10;
    }

    public void setFirstQrDetectedTime(String str) {
        this.firstQrDetectedTime = str;
    }

    public void setFlow(String str) {
        this.flow = str;
    }

    public void setIsMultiQREnabled(String str) {
        this.isMultiQREnabled = str;
    }

    public void setIsSuccess(String str) {
        this.isSuccess = str;
    }

    public void setIsWinner(String str) {
        this.isWinner = str;
    }

    public void setLaunchSource(String str) {
        this.launchSource = str;
    }

    public void setModuleInitTime(Long l10) {
        this.moduleInitTime = l10;
    }

    public void setMulti_qr(String str) {
        this.multi_qr = str;
    }

    public void setNullDataFrameCount(int i10) {
        this.nullDataFrameCount = i10;
    }

    public void setQr2eas(float f10) {
        this.qr2eas = f10;
    }

    public void setQrBurstAnimationFlag(boolean z10) {
        this.qrBurstAnimationFlag = z10;
    }

    public void setQrBurstAnimationTime(Long l10) {
        this.qrBurstAnimationTime = l10;
    }

    public void setQrFound_qrResolution(Long l10) {
        this.qrFound_qrResolution = l10;
    }

    public void setQrFound_qrResolutionNew(String str) {
        this.qrFound_qrResolutionNew = str;
    }

    public void setQrPayload(String str) {
        this.qrPayload = str;
    }

    public void setQrResolution_enterAmount(Long l10) {
        this.qrResolution_enterAmount = l10;
    }

    public void setQrVersion(String str) {
        this.qrVersion = str;
    }

    public void setRecentsContainerRenderingTimeRenderingTime(Long l10) {
        this.recentsContainerRenderingTime = l10;
    }

    public void setRecentsDataLoadTime(Long l10) {
        this.recentsDataLoadTime = l10;
    }

    public void setScanClick_UIVisible(Long l10) {
        this.scanClick_UIVisible = l10;
    }

    public void setScanClick_enterAmount(Long l10) {
        this.scanClick_enterAmount = l10;
    }

    public void setScanClick_firstFrame(Long l10) {
        this.scanClick_firstFrame = l10;
    }

    public void setScanClick_firstFrame_timeTaken(Long l10) {
        this.scanClick_firstFrame_timeTaken = l10;
    }

    public void setScanClick_qrFound(Long l10) {
        this.scanClick_qrFound = l10;
    }

    public void setScanClick_qrResolve_timeTaken(Long l10) {
        this.scanClick_qrResolve_timeTaken = l10;
    }

    public void setScanClick_scanScreenReady(Long l10) {
        this.scanClick_scanScreenReady = l10;
    }

    public void setScanDuration(Long l10) {
        this.scanDuration = l10;
    }

    public void setScanPaySessionEndTime(String str) {
        this.scanPaySessionEndTime = str;
    }

    public void setScanPaySessionStartTime(String str) {
        this.scanPaySessionStartTime = str;
    }

    public void setScanSessionId(String str) {
        this.scanSessionId = str;
    }

    public void setScanTriggerPoint(String str) {
        this.f4033tp = str;
    }

    public void setScannedCount(String str) {
        this.scannedCount = str;
    }

    public void setScannerUiBindingCreationTime(Long l10) {
        this.scannerUiBindingCreationTime = l10;
    }

    public void setScannerUiContainerCreationTime(Long l10) {
        this.scannerUiContainerCreationTime = l10;
    }

    public void setScreenName(String str) {
        this.screenName = str;
    }

    public void setShouldDetectProfileQR(String str) {
        this.shouldDetectProfileQR = str;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public void setSurfaceCreatedTime(Long l10) {
        this.surfaceCreatedTime = l10;
    }

    public void setTbackend(Long l10) {
        this.Tbackend = l10;
    }

    public void setTcache(Long l10) {
        this.Tcache = l10;
    }

    public void setTimeTaken(Long l10) {
        this.timeTaken = l10;
    }

    public void setTpayment(Long l10) {
        this.Tpayment = l10;
    }

    public void setTprocess(Long l10) {
        this.Tprocess = l10;
    }

    public void setTrigger_point(String str) {
        this.trigger_point = str;
    }

    public void setTscan(Long l10) {
        this.Tscan = l10;
    }

    public void setUIVisible_firstFrame(Long l10) {
        this.UIVisible_firstFrame = l10;
    }

    public void setUpiHandle(String str) {
        this.upiHandle = str;
    }

    public void setViewVersion(int i10) {
        this.vwExp = i10;
    }

    public void setWinnerLibName(String str) {
        this.winnerLibName = str;
    }

    public void setZxingReceivedFrameCount(int i10) {
        this.zxingReceivedFrameCount = i10;
    }

    public void setZxing_falied_attempts(int i10) {
        this.zxing_falied_attempts = i10;
    }

    public String shouldDetectProfileQR() {
        return this.shouldDetectProfileQR;
    }

    public String toString() {
        return "QrData{eventName='" + this.eventName + "', isMultiQREnabled='" + this.isMultiQREnabled + "', scanDuration='" + this.scanDuration + "', firstQrDetectedTime='" + this.firstQrDetectedTime + "', scannedCount='" + this.scannedCount + "', isSuccess='" + this.isSuccess + "', qrPayload='" + this.qrPayload + "', scanSessionId='" + this.scanSessionId + "', failReason='" + this.failReason + "', isWinner='" + this.isWinner + "', qrVersion='" + this.qrVersion + "', correctionLevel='" + this.correctionLevel + "', eventStartTime=" + this.eventStartTime + ", eventEndTime=" + this.eventEndTime + ", timeTaken=" + this.timeTaken + ", status='" + this.status + "', flow='" + this.flow + "', scanPaySessionStartTime='" + this.scanPaySessionStartTime + "', scanPaySessionEndTime='" + this.scanPaySessionEndTime + "', Tscan=" + this.Tscan + ", Tbackend=" + this.Tbackend + ", Tcache=" + this.Tcache + ", Tprocess=" + this.Tprocess + ", Tpayment=" + this.Tpayment + ", scanClick_firstFrame=" + this.scanClick_firstFrame + ", firstFrame_QrFound=" + this.firstFrame_QrFound + ", zxing_falied_attempts=" + this.zxing_falied_attempts + ", firebase_failed_attempts=" + this.firebase_failed_attempts + ", trigger_point='" + this.trigger_point + "', action='" + this.action + "', qrFound_qrResolution=" + this.qrFound_qrResolution + ", qrResolution_enterAmount=" + this.qrResolution_enterAmount + ", scanClick_enterAmount=" + this.scanClick_enterAmount + ", scanClick_scanScreenReady=" + this.scanClick_scanScreenReady + ", cameraOpenTime=" + this.cameraOpenTime + ", surfaceCreatedTime=" + this.surfaceCreatedTime + ", cameraPreviewTime=" + this.cameraPreviewTime + ", cameraPictureHeight=" + this.cameraPictureHeight + ", cameraPictureWidth=" + this.cameraPictureWidth + ", cameraResolutionHeight=" + this.cameraResolutionHeight + ", cameraResolutionWidth=" + this.cameraResolutionWidth + ", cameraFocusMode='" + this.cameraFocusMode + "', cameraZoomvalue=" + this.cameraZoomvalue + ", winnerLibName='" + this.winnerLibName + "', barcodeSuccessDecodeTime=" + this.barcodeSuccessDecodeTime + ", zxingReceivedFrameCount=" + this.zxingReceivedFrameCount + ", firebaseReceivedFrameCount=" + this.firebaseReceivedFrameCount + ", nullDataFrameCount=" + this.nullDataFrameCount + ", shouldDetectProfileQR='" + this.shouldDetectProfileQR + "', upiHandle='" + this.upiHandle + "', darkPercent=" + this.darkPercent + ", camera2InfoSupportedHardwareLevel=" + this.camera2InfoSupportedHardwareLevel + ", scannerVersion=" + this.scannerVersion + ", vwExp=" + this.vwExp + ", qr2eas=" + this.qr2eas + ", scanClick_UIVisible=" + this.scanClick_UIVisible + ", UIVisible_firstFrame=" + this.UIVisible_firstFrame + ", scanClick_firstFrame_timeTaken=" + this.scanClick_firstFrame_timeTaken + ", scanClick_qrResolve_timeTaken=" + this.scanClick_qrResolve_timeTaken + ", tp='" + this.f4033tp + "', qrFound_qrResolutionNew='" + this.qrFound_qrResolutionNew + "', scanClick_qrFound=" + this.scanClick_qrFound + ", firstFrame_qrFoundNew=" + this.firstFrame_qrFoundNew + ", launchSource='" + this.launchSource + "', multi_qr='" + this.multi_qr + "', isRecentsEnabled='" + this.isRecentsEnabled + "', scMnOn='" + this.isMotionDetectionEnabled + "', qrf_a='" + this.acceleration + "', resolutionOptimization='" + this.resolutionOptimization + "', isAutoZoomFeatureEnabled=" + this.isAutoZoomFeatureEnabled + ", byAutoZoom=" + this.byAutoZoom + ", attachChildViewTime=" + this.attachChildViewTime + ", borderAnimationTime=" + this.borderAnimationTime + ", qrBurstAnimationTime=" + this.qrBurstAnimationTime + ", moduleInitTime=" + this.moduleInitTime + ", scannerUiBindingCreationTime=" + this.scannerUiBindingCreationTime + ", scannerUiContainerCreationTime=" + this.scannerUiContainerCreationTime + ", recentsContainerRenderingTime=" + this.recentsContainerRenderingTime + ", recentsDataLoadTime=" + this.recentsDataLoadTime + ", borderAnimationFlag=" + this.borderAnimationFlag + ", qrBurstAnimationFlag=" + this.qrBurstAnimationFlag + ", screenName=" + this.screenName + ", isPreinflateEnabled=" + this.isPreinflateEnabled + '}';
    }

    public void setViewVersion(UiMode uiMode) {
        setViewVersion(uiMode.value);
    }

    public QrData(String str, Long l10, long j10, long j11, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("");
        ScanConfigStore.Companion mY3jR = ScanConfigStore.INSTANCE;
        sb2.append(mY3jR.isRecentsEnabled());
        this.isRecentsEnabled = sb2.toString();
        this.resolutionOptimization = "" + mY3jR.getResolutionOptimization();
        this.isAutoZoomFeatureEnabled = isAutoZoomFeatureEnabled();
        this.byAutoZoom = false;
        this.isMotionDetectionEnabled = isMotionDetectionEnabled();
        this.isPreinflateEnabled = W7Cnq5.rjljd6i();
        setEventName(str);
        setEventStartTime(l10);
        setEventEndTime(Long.valueOf(j10));
        setTimeTaken(Long.valueOf(j11));
        setStatus(str2);
        setFlow(str3);
    }
}
