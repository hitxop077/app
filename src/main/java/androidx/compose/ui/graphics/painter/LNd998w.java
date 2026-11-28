package androidx.compose.ui.graphics.painter;

import androidx.compose.ui.graphics.CpUzy;
import androidx.compose.ui.graphics.FsJiNjAN;
import androidx.compose.ui.graphics.PEHS84h;
import androidx.compose.ui.graphics.Wg91SLQ;
import androidx.compose.ui.graphics.drawscope.XbU7b;
import fu36n3.HicDZW;
import fu36n3.JQAVH;
import fu36n3.SFMiYa;
import fu36n3.VVpVRy;
import fu36n3.W7Cnq5;
import fxz8mb.AXWzg4r;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class LNd998w {
    public CpUzy gmzPK;
    public PEHS84h njNibPNp;
    public boolean vo5p9AUA;
    public float zYD7SXW6 = 1.0f;
    public AXWzg4r xINpNt2d = AXWzg4r.Ltr;
    public final Function1 fdmP9GD = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((XbU7b) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(XbU7b xbU7b) {
            LNd998w.this.zPJpxWz(xbU7b);
        }
    }

    public boolean aXYSYCVY(CpUzy cpUzy) {
        return false;
    }

    public final void dUI84(XbU7b xbU7b, long j10, float f10, CpUzy cpUzy) {
        zDWsfFRp(f10);
        ivfTYNl(cpUzy);
        osx7Pl0E(xbU7b.getLayoutDirection());
        float fRjljd6i = VVpVRy.rjljd6i(xbU7b.eszJ2B0a()) - VVpVRy.rjljd6i(j10);
        float fDUI84 = VVpVRy.dUI84(xbU7b.eszJ2B0a()) - VVpVRy.dUI84(j10);
        xbU7b.oG3PNj().dUI84().oZ7qYn(0.0f, 0.0f, fRjljd6i, fDUI84);
        if (f10 > 0.0f) {
            try {
                if (VVpVRy.rjljd6i(j10) > 0.0f && VVpVRy.dUI84(j10) > 0.0f) {
                    if (this.vo5p9AUA) {
                        HicDZW hicDZWAXYSYCVY = JQAVH.aXYSYCVY(W7Cnq5.aXYSYCVY.eLbhX59K(), SFMiYa.eszJ2B0a(VVpVRy.rjljd6i(j10), VVpVRy.dUI84(j10)));
                        Wg91SLQ wg91SLQZDWsfFRp = xbU7b.oG3PNj().zDWsfFRp();
                        try {
                            wg91SLQZDWsfFRp.oZ7qYn(hicDZWAXYSYCVY, rjljd6i());
                            zPJpxWz(xbU7b);
                            wg91SLQZDWsfFRp.rJCQt16();
                        } catch (Throwable th2) {
                            wg91SLQZDWsfFRp.rJCQt16();
                            throw th2;
                        }
                    } else {
                        zPJpxWz(xbU7b);
                    }
                }
            } catch (Throwable th3) {
                xbU7b.oG3PNj().dUI84().oZ7qYn(-0.0f, -0.0f, -fRjljd6i, -fDUI84);
                throw th3;
            }
        }
        xbU7b.oG3PNj().dUI84().oZ7qYn(-0.0f, -0.0f, -fRjljd6i, -fDUI84);
    }

    public boolean eLbhX59K(AXWzg4r aXWzg4r) {
        return false;
    }

    public boolean eszJ2B0a(float f10) {
        return false;
    }

    public final void ivfTYNl(CpUzy cpUzy) {
        if (Intrinsics.areEqual(this.gmzPK, cpUzy)) {
            return;
        }
        if (!aXYSYCVY(cpUzy)) {
            if (cpUzy == null) {
                PEHS84h pEHS84h = this.njNibPNp;
                if (pEHS84h != null) {
                    pEHS84h.fk0tr(null);
                }
                this.vo5p9AUA = false;
            } else {
                rjljd6i().fk0tr(cpUzy);
                this.vo5p9AUA = true;
            }
        }
        this.gmzPK = cpUzy;
    }

    public abstract long oZ7qYn();

    public final void osx7Pl0E(AXWzg4r aXWzg4r) {
        if (this.xINpNt2d != aXWzg4r) {
            eLbhX59K(aXWzg4r);
            this.xINpNt2d = aXWzg4r;
        }
    }

    public final PEHS84h rjljd6i() {
        PEHS84h pEHS84h = this.njNibPNp;
        if (pEHS84h != null) {
            return pEHS84h;
        }
        PEHS84h pEHS84hEszJ2B0a = FsJiNjAN.eszJ2B0a();
        this.njNibPNp = pEHS84hEszJ2B0a;
        return pEHS84hEszJ2B0a;
    }

    public final void zDWsfFRp(float f10) {
        if (this.zYD7SXW6 == f10) {
            return;
        }
        if (!eszJ2B0a(f10)) {
            if (f10 == 1.0f) {
                PEHS84h pEHS84h = this.njNibPNp;
                if (pEHS84h != null) {
                    pEHS84h.eLbhX59K(f10);
                }
                this.vo5p9AUA = false;
            } else {
                rjljd6i().eLbhX59K(f10);
                this.vo5p9AUA = true;
            }
        }
        this.zYD7SXW6 = f10;
    }

    public abstract void zPJpxWz(XbU7b xbU7b);
}
