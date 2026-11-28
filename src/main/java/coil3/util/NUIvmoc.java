package coil3.util;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class NUIvmoc implements VVpVRy {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public NUIvmoc(O5Z56VT6 o5z56vt6) {
    }

    @Override // coil3.util.VVpVRy
    public boolean aXYSYCVY(bk1xwvoq.XbU7b xbU7b) {
        bk1xwvoq.MY3jR mY3jRAXYSYCVY = xbU7b.aXYSYCVY();
        boolean z10 = mY3jRAXYSYCVY instanceof bk1xwvoq.MY3jR.C0767MY3jR;
        int iOsx7Pl0E = IntCompanionObject.MAX_VALUE;
        if ((z10 ? ((bk1xwvoq.MY3jR.C0767MY3jR) mY3jRAXYSYCVY).osx7Pl0E() : Integer.MAX_VALUE) <= 100) {
            return false;
        }
        bk1xwvoq.MY3jR mY3jREszJ2B0a = xbU7b.eszJ2B0a();
        if (mY3jREszJ2B0a instanceof bk1xwvoq.MY3jR.C0767MY3jR) {
            iOsx7Pl0E = ((bk1xwvoq.MY3jR.C0767MY3jR) mY3jREszJ2B0a).osx7Pl0E();
        }
        return iOsx7Pl0E > 100;
    }

    @Override // coil3.util.VVpVRy
    public boolean eszJ2B0a() {
        return HicDZW.eszJ2B0a.aXYSYCVY(null);
    }
}
