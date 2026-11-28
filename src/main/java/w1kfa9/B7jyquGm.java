package w1kfa9;

import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class B7jyquGm implements androidx.camera.core.impl.CkUmZ9 {
    public final O4Wup9pT aXYSYCVY;

    public B7jyquGm(Context context) {
        this.aXYSYCVY = O4Wup9pT.eLbhX59K(context);
    }

    @Override // androidx.camera.core.impl.CkUmZ9
    public androidx.camera.core.impl.D4KLUvX eszJ2B0a(androidx.camera.core.impl.CkUmZ9.AAnYcst aAnYcst, int i10) {
        androidx.camera.core.impl.B7jyquGm b7jyquGmZlPyDfl = androidx.camera.core.impl.B7jyquGm.zlPyDfl();
        androidx.camera.core.impl.EzDLb.AAnYcst aAnYcst2 = new androidx.camera.core.impl.EzDLb.AAnYcst();
        aAnYcst2.nyeBEo(DVb0tc.aXYSYCVY(aAnYcst, i10));
        b7jyquGmZlPyDfl.f4bPf(androidx.camera.core.impl.Ncz6mJ.sMxPLer, aAnYcst2.mTWLV());
        b7jyquGmZlPyDfl.f4bPf(androidx.camera.core.impl.Ncz6mJ.eImdmIyv, MkXy0K3.eszJ2B0a);
        androidx.camera.core.impl.CuakH3s9.MY3jR mY3jR = new androidx.camera.core.impl.CuakH3s9.MY3jR();
        mY3jR.bsO5Vo(DVb0tc.eszJ2B0a(aAnYcst, i10));
        b7jyquGmZlPyDfl.f4bPf(androidx.camera.core.impl.Ncz6mJ.c1pvtY, mY3jR.oZ7qYn());
        b7jyquGmZlPyDfl.f4bPf(androidx.camera.core.impl.Ncz6mJ.mK94T, aAnYcst == androidx.camera.core.impl.CkUmZ9.AAnYcst.IMAGE_CAPTURE ? Mxizm49z.eLbhX59K : DrXCNOo9.eszJ2B0a);
        if (aAnYcst == androidx.camera.core.impl.CkUmZ9.AAnYcst.PREVIEW) {
            b7jyquGmZlPyDfl.f4bPf(androidx.camera.core.impl.PI2oT3rO.rtsRj, this.aXYSYCVY.osx7Pl0E());
        }
        b7jyquGmZlPyDfl.f4bPf(androidx.camera.core.impl.PI2oT3rO.uYRSwDm, Integer.valueOf(this.aXYSYCVY.zDWsfFRp(true).getRotation()));
        if (aAnYcst == androidx.camera.core.impl.CkUmZ9.AAnYcst.VIDEO_CAPTURE || aAnYcst == androidx.camera.core.impl.CkUmZ9.AAnYcst.STREAM_SHARING) {
            b7jyquGmZlPyDfl.f4bPf(androidx.camera.core.impl.Ncz6mJ.gA0EO, Boolean.TRUE);
        }
        return androidx.camera.core.impl.OTtpwH.baBvqf(b7jyquGmZlPyDfl);
    }
}
