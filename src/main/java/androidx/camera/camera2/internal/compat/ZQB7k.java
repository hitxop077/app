package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Size;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class ZQB7k extends AL02fFI {
    public ZQB7k(StreamConfigurationMap streamConfigurationMap) {
        super(streamConfigurationMap);
    }

    @Override // androidx.camera.camera2.internal.compat.ZTkvew3.MY3jR
    public long aXYSYCVY(int i10, Size size) {
        return this.eszJ2B0a.getOutputMinFrameDuration(i10, size);
    }

    @Override // androidx.camera.camera2.internal.compat.ZTkvew3.MY3jR
    public Size[] eLbhX59K(int i10) {
        return this.eszJ2B0a.getOutputSizes(i10);
    }
}
