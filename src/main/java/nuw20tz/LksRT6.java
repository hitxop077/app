package nuw20tz;

import androidx.camera.core.impl.CkUmZ9;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LksRT6 implements H8UuVVi {
    public final ctc37xy.MY3jR aXYSYCVY;
    public final CkUmZ9 eLbhX59K;
    public final androidx.camera.core.impl.AL02fFI eszJ2B0a;
    public final o6e1e5.VVpVRy zDWsfFRp;

    public LksRT6(androidx.camera.core.impl.AL02fFI cameraRepository, ctc37xy.MY3jR cameraCoordinator, CkUmZ9 useCaseConfigFactory, o6e1e5.VVpVRy streamSpecsCalculator) {
        Intrinsics.checkNotNullParameter(cameraRepository, "cameraRepository");
        Intrinsics.checkNotNullParameter(cameraCoordinator, "cameraCoordinator");
        Intrinsics.checkNotNullParameter(useCaseConfigFactory, "useCaseConfigFactory");
        Intrinsics.checkNotNullParameter(streamSpecsCalculator, "streamSpecsCalculator");
        this.eszJ2B0a = cameraRepository;
        this.aXYSYCVY = cameraCoordinator;
        this.eLbhX59K = useCaseConfigFactory;
        this.zDWsfFRp = streamSpecsCalculator;
    }

    public static /* synthetic */ o6e1e5.XbU7b zDWsfFRp(LksRT6 lksRT6, androidx.camera.core.impl.QChIE25g qChIE25g, androidx.camera.core.impl.QChIE25g qChIE25g2, androidx.camera.core.impl.LNd998w lNd998w, androidx.camera.core.impl.LNd998w lNd998w2, Qq2TyU2J qq2TyU2J, Qq2TyU2J qq2TyU2J2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            qChIE25g2 = null;
        }
        if ((i10 & 8) != 0) {
            lNd998w2 = null;
        }
        if ((i10 & 16) != 0) {
            qq2TyU2J = Qq2TyU2J.zDWsfFRp;
        }
        if ((i10 & 32) != 0) {
            qq2TyU2J2 = Qq2TyU2J.zDWsfFRp;
        }
        return lksRT6.eLbhX59K(qChIE25g, qChIE25g2, lNd998w, lNd998w2, qq2TyU2J, qq2TyU2J2);
    }

    @Override // nuw20tz.H8UuVVi
    public o6e1e5.XbU7b aXYSYCVY(String cameraId) {
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        androidx.camera.core.impl.QChIE25g qChIE25gQ1ORKN = this.eszJ2B0a.q1ORKN(cameraId);
        Intrinsics.checkNotNullExpressionValue(qChIE25gQ1ORKN, "getCamera(...)");
        return zDWsfFRp(this, qChIE25gQ1ORKN, null, new androidx.camera.core.impl.LNd998w(qChIE25gQ1ORKN.osx7Pl0E(), androidx.camera.core.impl.Qq2TyU2J.eszJ2B0a()), null, null, null, 58, null);
    }

    public final o6e1e5.XbU7b eLbhX59K(androidx.camera.core.impl.QChIE25g qChIE25g, androidx.camera.core.impl.QChIE25g qChIE25g2, androidx.camera.core.impl.LNd998w lNd998w, androidx.camera.core.impl.LNd998w lNd998w2, Qq2TyU2J qq2TyU2J, Qq2TyU2J qq2TyU2J2) {
        return new o6e1e5.XbU7b(qChIE25g, qChIE25g2, lNd998w, lNd998w2, qq2TyU2J, qq2TyU2J2, this.aXYSYCVY, this.zDWsfFRp, this.eLbhX59K);
    }

    @Override // nuw20tz.H8UuVVi
    public o6e1e5.XbU7b eszJ2B0a(androidx.camera.core.impl.QChIE25g camera, androidx.camera.core.impl.QChIE25g qChIE25g, androidx.camera.core.impl.LNd998w adapterCameraInfo, androidx.camera.core.impl.LNd998w lNd998w, Qq2TyU2J compositionSettings, Qq2TyU2J secondaryCompositionSettings) {
        Intrinsics.checkNotNullParameter(camera, "camera");
        Intrinsics.checkNotNullParameter(adapterCameraInfo, "adapterCameraInfo");
        Intrinsics.checkNotNullParameter(compositionSettings, "compositionSettings");
        Intrinsics.checkNotNullParameter(secondaryCompositionSettings, "secondaryCompositionSettings");
        return eLbhX59K(camera, qChIE25g, adapterCameraInfo, lNd998w, compositionSettings, secondaryCompositionSettings);
    }
}
