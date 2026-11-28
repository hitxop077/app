package androidx.compose.runtime;

import kotlin.KotlinNothingValueException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class HTDmd {
    public static final int rjljd6i = 8;
    public final boolean aXYSYCVY;
    public final Object dUI84;
    public final KeEzd6Yp eLbhX59K;
    public final XR9Xco eszJ2B0a;
    public final Function1 ivfTYNl;
    public boolean oZ7qYn = true;
    public final boolean osx7Pl0E;
    public final FjjWA4N zDWsfFRp;

    public HTDmd(XR9Xco xR9Xco, Object obj, boolean z10, KeEzd6Yp keEzd6Yp, FjjWA4N fjjWA4N, Function1 function1, boolean z11) {
        this.eszJ2B0a = xR9Xco;
        this.aXYSYCVY = z10;
        this.eLbhX59K = keEzd6Yp;
        this.zDWsfFRp = fjjWA4N;
        this.ivfTYNl = function1;
        this.osx7Pl0E = z11;
        this.dUI84 = obj;
    }

    public final XR9Xco aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final Object dUI84() {
        return this.dUI84;
    }

    public final Function1 eLbhX59K() {
        return this.ivfTYNl;
    }

    public final boolean eszJ2B0a() {
        return this.oZ7qYn;
    }

    public final KeEzd6Yp ivfTYNl() {
        return this.eLbhX59K;
    }

    public final HTDmd oZ7qYn() {
        this.oZ7qYn = false;
        return this;
    }

    public final FjjWA4N osx7Pl0E() {
        return this.zDWsfFRp;
    }

    public final boolean rjljd6i() {
        return this.osx7Pl0E;
    }

    public final Object zDWsfFRp() {
        if (this.aXYSYCVY) {
            return null;
        }
        FjjWA4N fjjWA4N = this.zDWsfFRp;
        if (fjjWA4N != null) {
            return fjjWA4N.getValue();
        }
        Object obj = this.dUI84;
        if (obj != null) {
            return obj;
        }
        Gyx10a.oyaOvpOs("Unexpected form of a provided value");
        throw new KotlinNothingValueException();
    }

    public final boolean zPJpxWz() {
        return (this.aXYSYCVY || dUI84() != null) && !this.osx7Pl0E;
    }
}
