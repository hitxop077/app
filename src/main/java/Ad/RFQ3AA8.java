package Ad;

import java.util.HashMap;
import java.util.Objects;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.scanner.models.QrData;
import net.one97.paytm.scanner.utils.ScanPayGtmKeys;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();
    public static final Set aXYSYCVY = SetsKt.setOf((Object[]) new String[]{"location", "appVersion", "appVersionCode", "theme", "networkType", "networkSubType", "networkCarrier", "deviceClass", "appSessionId", "timestamp", "standByBucket"});
    public static final Set eLbhX59K = SetsKt.setOf((Object[]) new String[]{"vpn", "hotspotOn", "llft"});
    public static final int zDWsfFRp = 8;

    public static final Set eLbhX59K() {
        return eLbhX59K;
    }

    public final Set aXYSYCVY() {
        return aXYSYCVY;
    }

    public final HashMap eszJ2B0a(QrData qrData) {
        Intrinsics.checkNotNullParameter(qrData, "qrData");
        Objects.toString(qrData);
        HashMap map = new HashMap();
        map.put("eventName", qrData.getEventName());
        map.put("isMultiQREnabled", qrData.getIsMultiQREnabled());
        map.put("scanDuration", qrData.getScanDuration());
        map.put("firstQrDetectedTime", qrData.getFirstQrDetectedTime());
        map.put("scannedCount", qrData.getScannedCount());
        map.put("isSuccess", qrData.getIsSuccess());
        map.put("qrPayload", qrData.getQrPayload());
        map.put("scanSessionId", qrData.getScanSessionId());
        map.put("failReason", qrData.getFailReason());
        map.put("isWinner", qrData.getIsWinner());
        map.put("qrVersion", qrData.getQrVersion());
        map.put("eventStartTime", qrData.getEventStartTime());
        map.put("eventEndTime", qrData.getEventEndTime());
        map.put("timeTaken", qrData.getTimeTaken());
        map.put("status", qrData.getStatus());
        map.put("flow", qrData.getFlow());
        map.put("scanPaySessionStartTime", qrData.getScanPaySessionEndTime());
        map.put("scanPaySessionEndTime", qrData.getScanPaySessionEndTime());
        map.put("scanPaySessionEndTime", qrData.getScanPaySessionEndTime());
        map.put("Tscan", qrData.getTscan());
        map.put("Tbackend", qrData.getTbackend());
        map.put("Tcache", qrData.getTcache());
        map.put("Tprocess", qrData.getTprocess());
        map.put("Tpayment", qrData.getTpayment());
        map.put("scanClick_firstFrame", qrData.getScanClick_firstFrame());
        map.put("firstFrame_QrFound", qrData.getFirstFrame_QrFound());
        map.put("zxing_falied_attempts", Integer.valueOf(qrData.getZxing_falied_attempts()));
        map.put("firebase_failed_attempts", Integer.valueOf(qrData.getFirebase_failed_attempts()));
        map.put("trigger_point", qrData.getTrigger_point());
        map.put("action", qrData.getAction());
        map.put("qrFound_qrResolution", qrData.getQrFound_qrResolution());
        map.put("qrResolution_enterAmount", qrData.getQrResolution_enterAmount());
        map.put("scanClick_enterAmount", qrData.getScanClick_enterAmount());
        map.put("scanClick_scanScreenReady", qrData.getScanClick_scanScreenReady());
        map.put("cameraOpenTime", qrData.getCameraOpenTime());
        map.put("surfaceCreatedTime", qrData.getSurfaceCreatedTime());
        map.put("cameraPreviewTime", qrData.getCameraPreviewTime());
        map.put("cameraPictureHeight", Integer.valueOf(qrData.getCameraPictureHeight()));
        map.put("cameraPictureWidth", Integer.valueOf(qrData.getCameraPictureHeight()));
        map.put("cameraPictureWidth", Integer.valueOf(qrData.getCameraPictureHeight()));
        map.put("cameraResolutionHeight", Integer.valueOf(qrData.getCameraResolutionHeight()));
        map.put("cameraResolutionWidth", Integer.valueOf(qrData.getCameraResolutionWidth()));
        map.put("cameraFocusMode", qrData.getCameraFocusMode());
        map.put("cameraZoomvalue", Float.valueOf(qrData.getCameraZoomvalue()));
        map.put("winnerLibName", qrData.getWinnerLibName());
        map.put("barcodeSuccessDecodeTime", Long.valueOf(qrData.getBarcodeSuccessDecodeTime()));
        map.put("zxingReceivedFrameCount", Integer.valueOf(qrData.getZxingReceivedFrameCount()));
        map.put("firebaseReceivedFrameCount", Integer.valueOf(qrData.getFirebaseReceivedFrameCount()));
        map.put("nullDataFrameCount", Integer.valueOf(qrData.getNullDataFrameCount()));
        map.put("shouldDetectProfileQR", qrData.shouldDetectProfileQR());
        map.put("upiHandle", qrData.getUpiHandle());
        map.put("darkp", Float.valueOf(qrData.getDarkPercent()));
        map.put("camera2InfoSupportedHardwareLevel", Integer.valueOf(qrData.getCamera2InfoSupportedHardwareLevel()));
        map.put("scannerVersion", Float.valueOf(qrData.getScannerVersion()));
        map.put("vwExp", Integer.valueOf(qrData.getVwExp()));
        map.put("qr2eas", Float.valueOf(qrData.getQr2eas()));
        map.put("sc_ui", qrData.getScanClick_UIVisible());
        map.put("ui_ff", qrData.getUIVisible_firstFrame());
        map.put("sc_ff_tt", qrData.getScanClick_firstFrame_timeTaken());
        map.put("sc_qrr_tt", qrData.getScanClick_qrResolve_timeTaken());
        map.put("tp", qrData.getTp());
        map.put("qrf_qrr", qrData.getQrFound_qrResolutionNew());
        map.put("sc_qrf", qrData.getScanClick_qrFound());
        map.put("ff_qrf", qrData.getFirstFrame_qrFoundNew());
        map.put("lsrc", qrData.getLaunchSource());
        map.put("mqr", qrData.getMulti_qr());
        map.put(ScanPayGtmKeys.KEY_ENABLE_RECENTS, qrData.isRecentsEnabled());
        map.put(ScanPayGtmKeys.IS_RESOLUTION_OPTIMIZATION_ENABLED, qrData.getResolutionOptimization());
        map.put(ScanPayGtmKeys.KEY_SCANNER_AUTO_ZOOM_ENABLED, Boolean.valueOf(qrData.isAutoZoomFeatureEnabled()));
        map.put("byAutoz", Boolean.valueOf(qrData.isByAutoZoom()));
        map.put("acvt", qrData.getAttachChildViewTime());
        map.put("bat", qrData.getBorderAnimationTime());
        map.put("qbat", qrData.getQrBurstAnimationTime());
        map.put("mit", qrData.getModuleInitTime());
        map.put("sbct", qrData.getScannerUiBindingCreationTime());
        map.put("scct", qrData.getScannerUiContainerCreationTime());
        map.put("rcrt", qrData.getRecentsContainerRenderingTime());
        map.put("rdlt", qrData.getRecentsDataLoadTime());
        map.put("scMnOn", Boolean.valueOf(qrData.isMotionDetectionEnabled()));
        map.put("qrf_a", Float.valueOf(qrData.getAcceleration()));
        map.put("lnd_anim", Boolean.valueOf(qrData.getBorderAnimationFlag()));
        map.put("qr_det_sctr", Boolean.valueOf(qrData.getQrBurstAnimationFlag()));
        map.put("screenName", qrData.getScreenName());
        map.put("pinf", Boolean.valueOf(qrData.isPreinflateEnabled()));
        return map;
    }
}
