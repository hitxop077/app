package d0jit6e;

import android.content.Context;
import android.hardware.camera2.CameraManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class LNd998w implements W7Cnq5 {
    public final CameraManager eszJ2B0a;

    public LNd998w(Context context) {
        this.eszJ2B0a = (CameraManager) context.getSystemService(CameraManager.class);
    }

    @Override // d0jit6e.W7Cnq5
    public N1vNRFSd eszJ2B0a(String str) {
        return new RFQ3AA8(this.eszJ2B0a, str);
    }
}
