package pahtxf;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import w1kfa9.ZnYtB8l;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AXWzg4r {
    public final List aXYSYCVY = Collections.synchronizedList(new ArrayList());
    public final boolean eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class MY3jR extends CameraCaptureSession.CaptureCallback {
        public androidx.concurrent.futures.RFQ3AA8.MY3jR aXYSYCVY;
        public final kh5243.N1vNRFSd eszJ2B0a = androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: pahtxf.O5Z56VT6
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                return AXWzg4r.MY3jR.eszJ2B0a(this.eszJ2B0a, mY3jR);
            }
        });

        public static /* synthetic */ Object eszJ2B0a(MY3jR mY3jR, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR2) {
            mY3jR.aXYSYCVY = mY3jR2;
            return "RequestCompleteListener[" + mY3jR + "]";
        }

        public final void aXYSYCVY() {
            androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR = this.aXYSYCVY;
            if (mY3jR != null) {
                mY3jR.eLbhX59K(null);
                this.aXYSYCVY = null;
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            aXYSYCVY();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
            aXYSYCVY();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceAborted(CameraCaptureSession cameraCaptureSession, int i10) {
            aXYSYCVY();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceCompleted(CameraCaptureSession cameraCaptureSession, int i10, long j10) {
            aXYSYCVY();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j10, long j11) {
            aXYSYCVY();
        }
    }

    public AXWzg4r(boolean z10) {
        this.eszJ2B0a = z10;
    }

    public static /* synthetic */ Void aXYSYCVY(List list) {
        return null;
    }

    public static /* synthetic */ void eszJ2B0a(AXWzg4r aXWzg4r, MY3jR mY3jR, kh5243.N1vNRFSd n1vNRFSd) {
        aXWzg4r.getClass();
        Objects.toString(mY3jR);
        aXWzg4r.toString();
        aXWzg4r.aXYSYCVY.remove(n1vNRFSd);
    }

    public void dUI84() {
        LinkedList linkedList = new LinkedList(this.aXYSYCVY);
        while (!linkedList.isEmpty()) {
            kh5243.N1vNRFSd n1vNRFSd = (kh5243.N1vNRFSd) linkedList.poll();
            Objects.requireNonNull(n1vNRFSd);
            n1vNRFSd.cancel(true);
        }
    }

    public final CameraCaptureSession.CaptureCallback eLbhX59K() {
        final MY3jR mY3jR = new MY3jR();
        final kh5243.N1vNRFSd n1vNRFSd = mY3jR.eszJ2B0a;
        this.aXYSYCVY.add(n1vNRFSd);
        toString();
        n1vNRFSd.yxejkub(new Runnable() { // from class: pahtxf.NUIvmoc
            @Override // java.lang.Runnable
            public final void run() {
                AXWzg4r.eszJ2B0a(this.njNibPNp, mY3jR, n1vNRFSd);
            }
        }, dqrdahh.MY3jR.eszJ2B0a());
        return mY3jR;
    }

    public kh5243.N1vNRFSd ivfTYNl() {
        return this.aXYSYCVY.isEmpty() ? z4yzqcs.SFMiYa.mTWLV(null) : z4yzqcs.SFMiYa.rtsRj(z4yzqcs.SFMiYa.c1pvtY(z4yzqcs.SFMiYa.sMxPLer(new ArrayList(this.aXYSYCVY)), new cep38wc.MY3jR() { // from class: pahtxf.Gyx10a
            @Override // cep38wc.MY3jR
            public final Object apply(Object obj) {
                return AXWzg4r.aXYSYCVY((List) obj);
            }
        }, dqrdahh.MY3jR.eszJ2B0a()));
    }

    public boolean osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public CameraCaptureSession.CaptureCallback zDWsfFRp(CameraCaptureSession.CaptureCallback captureCallback) {
        return osx7Pl0E() ? ZnYtB8l.aXYSYCVY(eLbhX59K(), captureCallback) : captureCallback;
    }
}
