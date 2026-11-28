package w1kfa9;

import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class QeEV5ji {
    public final androidx.lifecycle.AfGFIA aXYSYCVY;
    public final androidx.camera.core.impl.DrXCNOo9 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[androidx.camera.core.impl.QChIE25g.MY3jR.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[androidx.camera.core.impl.QChIE25g.MY3jR.PENDING_OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[androidx.camera.core.impl.QChIE25g.MY3jR.OPENING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[androidx.camera.core.impl.QChIE25g.MY3jR.OPEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[androidx.camera.core.impl.QChIE25g.MY3jR.CONFIGURED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                eszJ2B0a[androidx.camera.core.impl.QChIE25g.MY3jR.CLOSING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                eszJ2B0a[androidx.camera.core.impl.QChIE25g.MY3jR.RELEASING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                eszJ2B0a[androidx.camera.core.impl.QChIE25g.MY3jR.CLOSED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                eszJ2B0a[androidx.camera.core.impl.QChIE25g.MY3jR.RELEASED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public QeEV5ji(androidx.camera.core.impl.DrXCNOo9 drXCNOo9) {
        this.eszJ2B0a = drXCNOo9;
        androidx.lifecycle.AfGFIA afGFIA = new androidx.lifecycle.AfGFIA();
        this.aXYSYCVY = afGFIA;
        afGFIA.postValue(nuw20tz.Jg4Z0Io9.eszJ2B0a(nuw20tz.Jg4Z0Io9.AAnYcst.CLOSED));
    }

    public final nuw20tz.Jg4Z0Io9 aXYSYCVY() {
        return this.eszJ2B0a.eLbhX59K() ? nuw20tz.Jg4Z0Io9.eszJ2B0a(nuw20tz.Jg4Z0Io9.AAnYcst.OPENING) : nuw20tz.Jg4Z0Io9.eszJ2B0a(nuw20tz.Jg4Z0Io9.AAnYcst.PENDING_OPEN);
    }

    public void eLbhX59K(androidx.camera.core.impl.QChIE25g.MY3jR mY3jR, nuw20tz.Jg4Z0Io9.MY3jR mY3jR2) {
        nuw20tz.Jg4Z0Io9 jg4Z0Io9AXYSYCVY;
        if (mY3jR2 == null || mY3jR2.zDWsfFRp() != 8) {
            switch (MY3jR.eszJ2B0a[mY3jR.ordinal()]) {
                case 1:
                    jg4Z0Io9AXYSYCVY = aXYSYCVY();
                    break;
                case 2:
                    jg4Z0Io9AXYSYCVY = nuw20tz.Jg4Z0Io9.aXYSYCVY(nuw20tz.Jg4Z0Io9.AAnYcst.OPENING, mY3jR2);
                    break;
                case 3:
                case 4:
                    jg4Z0Io9AXYSYCVY = nuw20tz.Jg4Z0Io9.aXYSYCVY(nuw20tz.Jg4Z0Io9.AAnYcst.OPEN, mY3jR2);
                    break;
                case 5:
                case 6:
                    jg4Z0Io9AXYSYCVY = nuw20tz.Jg4Z0Io9.aXYSYCVY(nuw20tz.Jg4Z0Io9.AAnYcst.CLOSING, mY3jR2);
                    break;
                case 7:
                case 8:
                    jg4Z0Io9AXYSYCVY = nuw20tz.Jg4Z0Io9.aXYSYCVY(nuw20tz.Jg4Z0Io9.AAnYcst.CLOSED, mY3jR2);
                    break;
                default:
                    throw new IllegalStateException("Unknown internal camera state: " + mY3jR);
            }
        } else {
            jg4Z0Io9AXYSYCVY = nuw20tz.Jg4Z0Io9.aXYSYCVY(nuw20tz.Jg4Z0Io9.AAnYcst.CLOSED, mY3jR2);
        }
        nuw20tz.BcXKTU.eszJ2B0a("CameraStateMachine", "New public camera state " + jg4Z0Io9AXYSYCVY + " from " + mY3jR + " and " + mY3jR2);
        if (Objects.equals((nuw20tz.Jg4Z0Io9) this.aXYSYCVY.getValue(), jg4Z0Io9AXYSYCVY)) {
            return;
        }
        nuw20tz.BcXKTU.eszJ2B0a("CameraStateMachine", "Publishing new public camera state " + jg4Z0Io9AXYSYCVY);
        this.aXYSYCVY.postValue(jg4Z0Io9AXYSYCVY);
    }

    public androidx.lifecycle.ZKBAd eszJ2B0a() {
        return this.aXYSYCVY;
    }
}
