package oyh4h;

import androidx.camera.core.impl.ArqY6z;
import androidx.camera.core.impl.B7jyquGm;
import androidx.camera.core.impl.D4KLUvX;
import androidx.camera.core.impl.MkXy0K3;
import androidx.camera.core.impl.OTtpwH;
import nuw20tz.I1KGSb0S;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class Bv3FS implements ArqY6z {
    public final D4KLUvX fIz14cTt;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements I1KGSb0S {
        public final B7jyquGm eszJ2B0a = B7jyquGm.zlPyDfl();

        public static /* synthetic */ boolean eszJ2B0a(MY3jR mY3jR, D4KLUvX d4KLUvX, D4KLUvX.MY3jR mY3jR2) {
            mY3jR.aXYSYCVY().uYRSwDm(mY3jR2, d4KLUvX.oZ7qYn(mY3jR2), d4KLUvX.eszJ2B0a(mY3jR2));
            return true;
        }

        public static MY3jR zDWsfFRp(final D4KLUvX d4KLUvX) {
            final MY3jR mY3jR = new MY3jR();
            d4KLUvX.aXYSYCVY("camera2.captureRequest.option.", new D4KLUvX.AAnYcst() { // from class: oyh4h.Lx1jI
                @Override // androidx.camera.core.impl.D4KLUvX.AAnYcst
                public final boolean eszJ2B0a(D4KLUvX.MY3jR mY3jR2) {
                    return Bv3FS.MY3jR.eszJ2B0a(this.eszJ2B0a, d4KLUvX, mY3jR2);
                }
            });
            return mY3jR;
        }

        @Override // nuw20tz.I1KGSb0S
        public MkXy0K3 aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public Bv3FS eLbhX59K() {
            return new Bv3FS(OTtpwH.baBvqf(this.eszJ2B0a));
        }
    }

    public Bv3FS(D4KLUvX d4KLUvX) {
        this.fIz14cTt = d4KLUvX;
    }

    @Override // androidx.camera.core.impl.ArqY6z
    public D4KLUvX getConfig() {
        return this.fIz14cTt;
    }
}
