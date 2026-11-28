package o6e1e5;

import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nuw20tz.B7egvu;
import nuw20tz.BcXKTU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Lx1jI implements B7egvu.JQAVH {
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public final Object aXYSYCVY;
    public boolean eLbhX59K;
    public final B7egvu.JQAVH eszJ2B0a;
    public B7egvu.Lx1jI zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Lx1jI eszJ2B0a(B7egvu.JQAVH jqavh) {
            return new Lx1jI(jqavh, null);
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ Lx1jI(B7egvu.JQAVH jqavh, DefaultConstructorMarker defaultConstructorMarker) {
        this(jqavh);
    }

    public static final Lx1jI dUI84(B7egvu.JQAVH jqavh) {
        return ivfTYNl.eszJ2B0a(jqavh);
    }

    public static final void eLbhX59K(Lx1jI lx1jI) {
        synchronized (lx1jI.aXYSYCVY) {
            try {
                if (lx1jI.zDWsfFRp == null) {
                    BcXKTU.q1ORKN("ScreenFlashWrapper", "apply: pendingListener is null!");
                }
                lx1jI.ivfTYNl();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // nuw20tz.B7egvu.JQAVH
    public void clear() {
        zDWsfFRp();
    }

    @Override // nuw20tz.B7egvu.JQAVH
    public void eszJ2B0a(long j10, B7egvu.Lx1jI screenFlashListener) {
        Intrinsics.checkNotNullParameter(screenFlashListener, "screenFlashListener");
        synchronized (this.aXYSYCVY) {
            this.eLbhX59K = true;
            this.zDWsfFRp = screenFlashListener;
            Unit unit = Unit.INSTANCE;
        }
        B7egvu.JQAVH jqavh = this.eszJ2B0a;
        if (jqavh != null) {
            jqavh.eszJ2B0a(j10, new B7egvu.Lx1jI() { // from class: o6e1e5.JQAVH
                @Override // nuw20tz.B7egvu.Lx1jI
                public final void onCompleted() {
                    Lx1jI.eLbhX59K(this.eszJ2B0a);
                }
            });
        } else {
            BcXKTU.eLbhX59K("ScreenFlashWrapper", "apply: screenFlash is null!");
            ivfTYNl();
        }
    }

    public final void ivfTYNl() {
        synchronized (this.aXYSYCVY) {
            try {
                B7egvu.Lx1jI lx1jI = this.zDWsfFRp;
                if (lx1jI != null) {
                    lx1jI.onCompleted();
                }
                this.zDWsfFRp = null;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final B7egvu.JQAVH oZ7qYn() {
        return this.eszJ2B0a;
    }

    public final void osx7Pl0E() {
        ivfTYNl();
        zDWsfFRp();
    }

    public final void zDWsfFRp() {
        synchronized (this.aXYSYCVY) {
            try {
                if (this.eLbhX59K) {
                    B7egvu.JQAVH jqavh = this.eszJ2B0a;
                    if (jqavh != null) {
                        jqavh.clear();
                    } else {
                        BcXKTU.eLbhX59K("ScreenFlashWrapper", "completePendingScreenFlashClear: screenFlash is null!");
                    }
                } else {
                    BcXKTU.q1ORKN("ScreenFlashWrapper", "completePendingScreenFlashClear: none pending!");
                }
                this.eLbhX59K = false;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public Lx1jI(B7egvu.JQAVH jqavh) {
        this.eszJ2B0a = jqavh;
        this.aXYSYCVY = new Object();
    }
}
