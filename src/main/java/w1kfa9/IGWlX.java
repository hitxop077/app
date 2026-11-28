package w1kfa9;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class IGWlX extends CameraCaptureSession.CaptureCallback {
    public MY3jR aXYSYCVY = null;
    public final Map eszJ2B0a = new HashMap();

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eszJ2B0a(CameraCaptureSession cameraCaptureSession, int i10, boolean z10);
    }

    public final List aXYSYCVY(CaptureRequest captureRequest) {
        List list = (List) this.eszJ2B0a.get(captureRequest);
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public void eLbhX59K(MY3jR mY3jR) {
        this.aXYSYCVY = mY3jR;
    }

    public void eszJ2B0a(CaptureRequest captureRequest, List list) {
        List list2 = (List) this.eszJ2B0a.get(captureRequest);
        if (list2 == null) {
            this.eszJ2B0a.put(captureRequest, list);
            return;
        }
        ArrayList arrayList = new ArrayList(list.size() + list2.size());
        arrayList.addAll(list);
        arrayList.addAll(list2);
        this.eszJ2B0a.put(captureRequest, arrayList);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureBufferLost(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, Surface surface, long j10) {
        Iterator it2 = aXYSYCVY(captureRequest).iterator();
        while (it2.hasNext()) {
            androidx.camera.camera2.internal.compat.RFQ3AA8.eszJ2B0a((CameraCaptureSession.CaptureCallback) it2.next(), cameraCaptureSession, captureRequest, surface, j10);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        Iterator it2 = aXYSYCVY(captureRequest).iterator();
        while (it2.hasNext()) {
            ((CameraCaptureSession.CaptureCallback) it2.next()).onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
        Iterator it2 = aXYSYCVY(captureRequest).iterator();
        while (it2.hasNext()) {
            ((CameraCaptureSession.CaptureCallback) it2.next()).onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureProgressed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) {
        Iterator it2 = aXYSYCVY(captureRequest).iterator();
        while (it2.hasNext()) {
            ((CameraCaptureSession.CaptureCallback) it2.next()).onCaptureProgressed(cameraCaptureSession, captureRequest, captureResult);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureSequenceAborted(CameraCaptureSession cameraCaptureSession, int i10) {
        Iterator it2 = this.eszJ2B0a.values().iterator();
        while (it2.hasNext()) {
            Iterator it3 = ((List) it2.next()).iterator();
            while (it3.hasNext()) {
                ((CameraCaptureSession.CaptureCallback) it3.next()).onCaptureSequenceAborted(cameraCaptureSession, i10);
            }
        }
        MY3jR mY3jR = this.aXYSYCVY;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a(cameraCaptureSession, i10, true);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureSequenceCompleted(CameraCaptureSession cameraCaptureSession, int i10, long j10) {
        Iterator it2 = this.eszJ2B0a.values().iterator();
        while (it2.hasNext()) {
            Iterator it3 = ((List) it2.next()).iterator();
            while (it3.hasNext()) {
                ((CameraCaptureSession.CaptureCallback) it3.next()).onCaptureSequenceCompleted(cameraCaptureSession, i10, j10);
            }
        }
        MY3jR mY3jR = this.aXYSYCVY;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a(cameraCaptureSession, i10, false);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j10, long j11) {
        Iterator it2 = aXYSYCVY(captureRequest).iterator();
        while (it2.hasNext()) {
            ((CameraCaptureSession.CaptureCallback) it2.next()).onCaptureStarted(cameraCaptureSession, captureRequest, j10, j11);
        }
    }
}
