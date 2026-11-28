package S0;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.zxing.client.android.CaptureActivity;
import java.io.ByteArrayOutputStream;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b extends Handler {
    public final com.google.zxing.JQAVH aXYSYCVY;
    public boolean eLbhX59K = true;
    public final CaptureActivity eszJ2B0a;

    public XbU7b(CaptureActivity captureActivity, Map map) {
        com.google.zxing.JQAVH jqavh = new com.google.zxing.JQAVH();
        this.aXYSYCVY = jqavh;
        jqavh.zDWsfFRp(map);
        this.eszJ2B0a = captureActivity;
    }

    public static void eszJ2B0a(com.google.zxing.VVpVRy vVpVRy, Bundle bundle) {
        int[] iArrRjljd6i = vVpVRy.rjljd6i();
        int iOZ7qYn = vVpVRy.oZ7qYn();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArrRjljd6i, 0, iOZ7qYn, iOZ7qYn, vVpVRy.dUI84(), Bitmap.Config.ARGB_8888);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 50, byteArrayOutputStream);
        bundle.putByteArray("barcode_bitmap", byteArrayOutputStream.toByteArray());
        bundle.putFloat("barcode_scaled_factor", iOZ7qYn / vVpVRy.zDWsfFRp());
    }

    public final void aXYSYCVY(byte[] bArr, int i10, int i11) {
        com.google.zxing.VI3TfJlk vI3TfJlkELbhX59K;
        System.currentTimeMillis();
        byte[] bArr2 = new byte[bArr.length];
        for (int i12 = 0; i12 < i11; i12++) {
            for (int i13 = 0; i13 < i10; i13++) {
                bArr2[(((i13 * i11) + i11) - i12) - 1] = bArr[(i12 * i10) + i13];
            }
        }
        com.google.zxing.VVpVRy vVpVRyEszJ2B0a = this.eszJ2B0a.osx7Pl0E().eszJ2B0a(bArr2, i11, i10);
        if (vVpVRyEszJ2B0a != null) {
            try {
                vI3TfJlkELbhX59K = this.aXYSYCVY.eLbhX59K(new com.google.zxing.RFQ3AA8(new p095d1.JQAVH(vVpVRyEszJ2B0a)));
                this.aXYSYCVY.reset();
            } catch (com.google.zxing.U080F unused) {
                this.aXYSYCVY.reset();
                vI3TfJlkELbhX59K = null;
            } catch (Throwable th2) {
                this.aXYSYCVY.reset();
                throw th2;
            }
        } else {
            vI3TfJlkELbhX59K = null;
        }
        Handler handlerDUI84 = this.eszJ2B0a.dUI84();
        if (vI3TfJlkELbhX59K == null) {
            if (handlerDUI84 != null) {
                Message.obtain(handlerDUI84, O5Z56VT6.decode_failed).sendToTarget();
                return;
            }
            return;
        }
        System.currentTimeMillis();
        if (handlerDUI84 != null) {
            Message messageObtain = Message.obtain(handlerDUI84, O5Z56VT6.decode_succeeded, vI3TfJlkELbhX59K);
            Bundle bundle = new Bundle();
            eszJ2B0a(vVpVRyEszJ2B0a, bundle);
            messageObtain.setData(bundle);
            messageObtain.sendToTarget();
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (this.eLbhX59K) {
            int i10 = message.what;
            if (i10 == O5Z56VT6.decode) {
                aXYSYCVY((byte[]) message.obj, message.arg1, message.arg2);
            } else if (i10 == O5Z56VT6.quit) {
                this.eLbhX59K = false;
                Looper.myLooper().quit();
            }
        }
    }
}
