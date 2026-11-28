package androidx.camera.core.impl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class A1EmNsWL {
    public static nuw20tz.H8UuVVi aXYSYCVY;
    public static final A1EmNsWL eszJ2B0a = new A1EmNsWL();

    public static final void aXYSYCVY(nuw20tz.H8UuVVi h8UuVVi) {
        Intrinsics.checkNotNullParameter(h8UuVVi, "<set-?>");
        aXYSYCVY = h8UuVVi;
    }

    public static final o6e1e5.AAnYcst eLbhX59K(UjGBKKw cameraInfoInternal, nuw20tz.IGmZk sessionConfig, boolean z10, knkelhif.AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(cameraInfoInternal, "cameraInfoInternal");
        Intrinsics.checkNotNullParameter(sessionConfig, "sessionConfig");
        if (aXYSYCVY == null) {
            throw new IllegalStateException("mCameraUseCaseAdapterProvider must be initialized first!");
        }
        nuw20tz.H8UuVVi h8UuVViEszJ2B0a = eszJ2B0a();
        String strIvfTYNl = cameraInfoInternal.ivfTYNl();
        Intrinsics.checkNotNullExpressionValue(strIvfTYNl, "getCameraId(...)");
        o6e1e5.XbU7b xbU7bAXYSYCVY = h8UuVViEszJ2B0a.aXYSYCVY(strIvfTYNl);
        xbU7bAXYSYCVY.qCP0O(sessionConfig.q1ORKN());
        xbU7bAXYSYCVY.oFBLnx7(sessionConfig.eLbhX59K());
        xbU7bAXYSYCVY.cn2fu(sessionConfig.rjljd6i());
        xbU7bAXYSYCVY.supclA(sessionConfig.osx7Pl0E());
        List listQLLw0g = sessionConfig.qLLw0g();
        if (aAnYcst == null) {
            aAnYcst = knkelhif.AAnYcst.MY3jR.eLbhX59K(knkelhif.AAnYcst.aXYSYCVY, sessionConfig, cameraInfoInternal, null, 2, null);
        }
        o6e1e5.AAnYcst aAnYcstAjI4U = xbU7bAXYSYCVY.ajI4U(listQLLw0g, aAnYcst, z10);
        Intrinsics.checkNotNullExpressionValue(aAnYcstAjI4U, "simulateAddUseCases(...)");
        return aAnYcstAjI4U;
    }

    public static final nuw20tz.H8UuVVi eszJ2B0a() {
        nuw20tz.H8UuVVi h8UuVVi = aXYSYCVY;
        if (h8UuVVi != null) {
            return h8UuVVi;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cameraUseCaseAdapterProvider");
        return null;
    }
}
