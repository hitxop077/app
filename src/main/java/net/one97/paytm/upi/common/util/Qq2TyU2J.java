package net.one97.paytm.upi.common.util;

import androidx.lifecycle.AfGFIA;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class Qq2TyU2J {
    public static final Qq2TyU2J eszJ2B0a = new Qq2TyU2J();
    public static final AfGFIA aXYSYCVY = new AfGFIA();
    public static final AfGFIA eLbhX59K = new AfGFIA();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final Object aXYSYCVY;
        public final String eszJ2B0a;

        public AAnYcst(String type, Object data) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(data, "data");
            this.eszJ2B0a = type;
            this.aXYSYCVY = data;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final String aXYSYCVY;
        public final String eszJ2B0a;

        public MY3jR(String type, String data) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(data, "data");
            this.eszJ2B0a = type;
            this.aXYSYCVY = data;
        }

        public final String aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final String eszJ2B0a() {
            return this.aXYSYCVY;
        }
    }

    public final void aXYSYCVY(MY3jR mY3jR) {
        aXYSYCVY.postValue(mY3jR);
    }

    public final void eLbhX59K(AAnYcst aAnYcst) {
        eLbhX59K.postValue(aAnYcst);
    }

    public final AfGFIA eszJ2B0a() {
        return aXYSYCVY;
    }
}
