package w1kfa9;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Range;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class FOuNY {

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static CaptureRequest.Builder eszJ2B0a(CameraDevice cameraDevice, TotalCaptureResult totalCaptureResult) {
            return cameraDevice.createReprocessCaptureRequest(totalCaptureResult);
        }
    }

    public static void aXYSYCVY(CaptureRequest.Builder builder, androidx.camera.core.impl.D4KLUvX d4KLUvX) {
        oyh4h.Bv3FS bv3FSELbhX59K = oyh4h.Bv3FS.MY3jR.zDWsfFRp(d4KLUvX).eLbhX59K();
        for (androidx.camera.core.impl.D4KLUvX.MY3jR mY3jR : bv3FSELbhX59K.dUI84()) {
            CaptureRequest.Key key = (CaptureRequest.Key) mY3jR.zDWsfFRp();
            try {
                builder.set(key, bv3FSELbhX59K.eszJ2B0a(mY3jR));
            } catch (IllegalArgumentException unused) {
                nuw20tz.BcXKTU.eLbhX59K("Camera2CaptureRequestBuilder", "CaptureRequest.Key is not supported: " + key);
            }
        }
    }

    public static List dUI84(List list, Map map) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Surface surface = (Surface) map.get((androidx.camera.core.impl.BcXKTU) it2.next());
            if (surface == null) {
                throw new IllegalArgumentException("DeferrableSurface not in configuredSurfaceMap");
            }
            arrayList.add(surface);
        }
        return arrayList;
    }

    public static void eLbhX59K(CaptureRequest.Builder builder, int i10, pahtxf.RkdvoZ rkdvoZ) {
        for (Map.Entry entry : rkdvoZ.eszJ2B0a(i10).entrySet()) {
            builder.set((CaptureRequest.Key) entry.getKey(), entry.getValue());
        }
    }

    public static void eszJ2B0a(androidx.camera.core.impl.CuakH3s9 cuakH3s9, CaptureRequest.Builder builder) {
        Range rangeIvfTYNl = cuakH3s9.ivfTYNl();
        if (!rangeIvfTYNl.equals(androidx.camera.core.impl.GAJbYy.eszJ2B0a)) {
            builder.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, rangeIvfTYNl);
        }
        nuw20tz.BcXKTU.eszJ2B0a("Camera2CaptureRequestBuilder", "applyAeFpsRange: expectedFrameRateRange = " + rangeIvfTYNl);
    }

    public static CaptureRequest ivfTYNl(androidx.camera.core.impl.CuakH3s9 cuakH3s9, CameraDevice cameraDevice, Map map, boolean z10, pahtxf.RkdvoZ rkdvoZ) throws CameraAccessException {
        CaptureRequest.Builder builderCreateCaptureRequest;
        if (cameraDevice == null) {
            return null;
        }
        List listDUI84 = dUI84(cuakH3s9.rjljd6i(), map);
        if (listDUI84.isEmpty()) {
            return null;
        }
        androidx.camera.core.impl.PGzD6265 pGzD6265ZDWsfFRp = cuakH3s9.zDWsfFRp();
        if (cuakH3s9.qLLw0g() == 5 && pGzD6265ZDWsfFRp != null && (pGzD6265ZDWsfFRp.zPJpxWz() instanceof TotalCaptureResult)) {
            nuw20tz.BcXKTU.eszJ2B0a("Camera2CaptureRequestBuilder", "createReprocessCaptureRequest");
            builderCreateCaptureRequest = MY3jR.eszJ2B0a(cameraDevice, (TotalCaptureResult) pGzD6265ZDWsfFRp.zPJpxWz());
        } else {
            nuw20tz.BcXKTU.eszJ2B0a("Camera2CaptureRequestBuilder", "createCaptureRequest");
            if (cuakH3s9.qLLw0g() == 5) {
                builderCreateCaptureRequest = cameraDevice.createCaptureRequest(z10 ? 1 : 2);
            } else {
                builderCreateCaptureRequest = cameraDevice.createCaptureRequest(cuakH3s9.qLLw0g());
            }
        }
        eLbhX59K(builderCreateCaptureRequest, cuakH3s9.qLLw0g(), rkdvoZ);
        eszJ2B0a(cuakH3s9, builderCreateCaptureRequest);
        zDWsfFRp(cuakH3s9, builderCreateCaptureRequest);
        androidx.camera.core.impl.D4KLUvX d4KLUvXDUI84 = cuakH3s9.dUI84();
        androidx.camera.core.impl.D4KLUvX.MY3jR mY3jR = androidx.camera.core.impl.CuakH3s9.rjljd6i;
        if (d4KLUvXDUI84.ivfTYNl(mY3jR)) {
            builderCreateCaptureRequest.set(CaptureRequest.JPEG_ORIENTATION, (Integer) cuakH3s9.dUI84().eszJ2B0a(mY3jR));
        }
        androidx.camera.core.impl.D4KLUvX d4KLUvXDUI85 = cuakH3s9.dUI84();
        androidx.camera.core.impl.D4KLUvX.MY3jR mY3jR2 = androidx.camera.core.impl.CuakH3s9.zPJpxWz;
        if (d4KLUvXDUI85.ivfTYNl(mY3jR2)) {
            builderCreateCaptureRequest.set(CaptureRequest.JPEG_QUALITY, Byte.valueOf(((Integer) cuakH3s9.dUI84().eszJ2B0a(mY3jR2)).byteValue()));
        }
        aXYSYCVY(builderCreateCaptureRequest, cuakH3s9.dUI84());
        Iterator it2 = listDUI84.iterator();
        while (it2.hasNext()) {
            builderCreateCaptureRequest.addTarget((Surface) it2.next());
        }
        builderCreateCaptureRequest.setTag(cuakH3s9.zPJpxWz());
        return builderCreateCaptureRequest.build();
    }

    public static Integer oZ7qYn(androidx.camera.core.impl.CuakH3s9 cuakH3s9) {
        if (cuakH3s9.oZ7qYn() == 1 || cuakH3s9.q1ORKN() == 1) {
            return 0;
        }
        if (cuakH3s9.oZ7qYn() == 2) {
            return 2;
        }
        return cuakH3s9.q1ORKN() == 2 ? 1 : null;
    }

    public static CaptureRequest osx7Pl0E(androidx.camera.core.impl.CuakH3s9 cuakH3s9, CameraDevice cameraDevice, pahtxf.RkdvoZ rkdvoZ) throws CameraAccessException {
        if (cameraDevice == null) {
            return null;
        }
        nuw20tz.BcXKTU.eszJ2B0a("Camera2CaptureRequestBuilder", "template type = " + cuakH3s9.qLLw0g());
        CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(cuakH3s9.qLLw0g());
        eLbhX59K(builderCreateCaptureRequest, cuakH3s9.qLLw0g(), rkdvoZ);
        eszJ2B0a(cuakH3s9, builderCreateCaptureRequest);
        aXYSYCVY(builderCreateCaptureRequest, cuakH3s9.dUI84());
        return builderCreateCaptureRequest.build();
    }

    public static void zDWsfFRp(androidx.camera.core.impl.CuakH3s9 cuakH3s9, CaptureRequest.Builder builder) {
        Integer numOZ7qYn = oZ7qYn(cuakH3s9);
        if (numOZ7qYn != null) {
            builder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, numOZ7qYn);
        }
        nuw20tz.BcXKTU.eszJ2B0a("Camera2CaptureRequestBuilder", "applyVideoStabilization: mode = " + numOZ7qYn);
    }
}
