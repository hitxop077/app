package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Range;
import android.util.Size;
import nuw20tz.BcXKTU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AL02fFI implements ZTkvew3.MY3jR {
    public final StreamConfigurationMap eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static Size[] eszJ2B0a(StreamConfigurationMap streamConfigurationMap, int i10) {
            return streamConfigurationMap.getHighResolutionOutputSizes(i10);
        }
    }

    public AL02fFI(StreamConfigurationMap streamConfigurationMap) {
        this.eszJ2B0a = streamConfigurationMap;
    }

    @Override // androidx.camera.camera2.internal.compat.ZTkvew3.MY3jR
    public Size[] dUI84(int i10) {
        return MY3jR.eszJ2B0a(this.eszJ2B0a, i10);
    }

    @Override // androidx.camera.camera2.internal.compat.ZTkvew3.MY3jR
    public StreamConfigurationMap eszJ2B0a() {
        return this.eszJ2B0a;
    }

    @Override // androidx.camera.camera2.internal.compat.ZTkvew3.MY3jR
    public Size[] ivfTYNl() {
        return this.eszJ2B0a.getHighSpeedVideoSizes();
    }

    @Override // androidx.camera.camera2.internal.compat.ZTkvew3.MY3jR
    public Size[] oZ7qYn(Range range) {
        return this.eszJ2B0a.getHighSpeedVideoSizesFor(range);
    }

    @Override // androidx.camera.camera2.internal.compat.ZTkvew3.MY3jR
    public Range[] osx7Pl0E(Size size) {
        return this.eszJ2B0a.getHighSpeedVideoFpsRangesFor(size);
    }

    @Override // androidx.camera.camera2.internal.compat.ZTkvew3.MY3jR
    public int[] zDWsfFRp() {
        try {
            return this.eszJ2B0a.getOutputFormats();
        } catch (IllegalArgumentException | NullPointerException e10) {
            BcXKTU.uTIfLNK0("StreamConfigurationMapCompatBaseImpl", "Failed to get output formats from StreamConfigurationMap", e10);
            return null;
        }
    }
}
