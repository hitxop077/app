package kotlinx.coroutines.selects;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.SFMiYa;
import p257ib.EY5bX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class Bv3FS {
    public static final Function3 eszJ2B0a = MY3jR.njNibPNp;
    public static final EY5bX aXYSYCVY = new EY5bX("STATE_REG");
    public static final EY5bX eLbhX59K = new EY5bX("STATE_COMPLETED");
    public static final EY5bX zDWsfFRp = new EY5bX("STATE_CANCELLED");
    public static final EY5bX ivfTYNl = new EY5bX("NO_RESULT");
    public static final EY5bX osx7Pl0E = new EY5bX("PARAM_CLAUSE_0");

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function3 {
        public static final MY3jR njNibPNp = new MY3jR();

        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(Object obj, Object obj2, Object obj3) {
            return null;
        }
    }

    public static final VVpVRy eszJ2B0a(int i10) {
        if (i10 == 0) {
            return VVpVRy.SUCCESSFUL;
        }
        if (i10 == 1) {
            return VVpVRy.REREGISTER;
        }
        if (i10 == 2) {
            return VVpVRy.CANCELLED;
        }
        if (i10 == 3) {
            return VVpVRy.ALREADY_SELECTED;
        }
        throw new IllegalStateException(("Unexpected internal result: " + i10).toString());
    }

    public static final EY5bX rjljd6i() {
        return osx7Pl0E;
    }

    public static final boolean zPJpxWz(SFMiYa sFMiYa, Function3 function3) {
        Object objEgsKh = sFMiYa.egsKh(Unit.INSTANCE, null, function3);
        if (objEgsKh == null) {
            return false;
        }
        sFMiYa.eImdmIyv(objEgsKh);
        return true;
    }
}
