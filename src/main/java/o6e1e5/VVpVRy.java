package o6e1e5;

import android.util.Range;
import androidx.camera.core.impl.GMtmhHQ;
import androidx.camera.core.impl.RNKsLmd;
import androidx.camera.core.impl.UjGBKKw;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public interface VVpVRy {
    public static final AAnYcst eszJ2B0a = AAnYcst.eszJ2B0a;
    public static final VVpVRy aXYSYCVY = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public static final /* synthetic */ AAnYcst eszJ2B0a = new AAnYcst();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements VVpVRy {
        @Override // o6e1e5.VVpVRy
        public Bv3FS eszJ2B0a(int i10, UjGBKKw cameraInfoInternal, List newUseCases, List attachedUseCases, GMtmhHQ cameraConfig, int i11, Range targetFrameRate, boolean z10, boolean z11) {
            Intrinsics.checkNotNullParameter(cameraInfoInternal, "cameraInfoInternal");
            Intrinsics.checkNotNullParameter(newUseCases, "newUseCases");
            Intrinsics.checkNotNullParameter(attachedUseCases, "attachedUseCases");
            Intrinsics.checkNotNullParameter(cameraConfig, "cameraConfig");
            Intrinsics.checkNotNullParameter(targetFrameRate, "targetFrameRate");
            return new Bv3FS(null, 0, 3, 0 == true ? 1 : 0);
        }
    }

    default void aXYSYCVY(RNKsLmd cameraDeviceSurfaceManager) {
        Intrinsics.checkNotNullParameter(cameraDeviceSurfaceManager, "cameraDeviceSurfaceManager");
    }

    Bv3FS eszJ2B0a(int i10, UjGBKKw ujGBKKw, List list, List list2, GMtmhHQ gMtmhHQ, int i11, Range range, boolean z10, boolean z11);
}
