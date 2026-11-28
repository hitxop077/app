package U0;

import android.graphics.Point;
import android.hardware.Camera;
import android.os.Handler;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class W7Cnq5 implements Camera.PreviewCallback {
    public Handler aXYSYCVY;
    public int eLbhX59K;
    public final RFQ3AA8 eszJ2B0a;

    public W7Cnq5(RFQ3AA8 rfq3aa8) {
        this.eszJ2B0a = rfq3aa8;
    }

    public void eszJ2B0a(Handler handler, int i10) {
        this.aXYSYCVY = handler;
        this.eLbhX59K = i10;
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        Point pointAXYSYCVY = this.eszJ2B0a.aXYSYCVY();
        Handler handler = this.aXYSYCVY;
        if (pointAXYSYCVY == null || handler == null) {
            return;
        }
        handler.obtainMessage(this.eLbhX59K, pointAXYSYCVY.x, pointAXYSYCVY.y, bArr).sendToTarget();
        this.aXYSYCVY = null;
    }
}
