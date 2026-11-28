package androidx.compose.ui.text.platform;

import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextPaint;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.ui.graphics.BB13E1gA;
import androidx.compose.ui.graphics.BcXKTU;
import androidx.compose.ui.graphics.CuakH3s9;
import androidx.compose.ui.graphics.FsJiNjAN;
import androidx.compose.ui.graphics.IY86dI;
import androidx.compose.ui.graphics.IvVqPzQ;
import androidx.compose.ui.graphics.Jgaqro;
import androidx.compose.ui.graphics.O4dWSEah;
import androidx.compose.ui.graphics.PEHS84h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 extends TextPaint {
    public androidx.compose.ui.text.style.Lx1jI aXYSYCVY;
    public fu36n3.VVpVRy dUI84;
    public int eLbhX59K;
    public PEHS84h eszJ2B0a;
    public BcXKTU ivfTYNl;
    public androidx.compose.ui.graphics.drawscope.W7Cnq5 oZ7qYn;
    public QwG7ExJ osx7Pl0E;
    public IY86dI zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        final /* synthetic */ BcXKTU $brush;
        final /* synthetic */ long $size;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(BcXKTU bcXKTU, long j10) {
            super(0);
            this.$brush = bcXKTU;
            this.$size = j10;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Shader invoke() {
            return ((O4dWSEah) this.$brush).mo200createShaderuvyYCjk(this.$size);
        }
    }

    public W7Cnq5(int i10, float f10) {
        super(i10);
        ((TextPaint) this).density = f10;
        this.aXYSYCVY = androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.eLbhX59K();
        this.eLbhX59K = androidx.compose.ui.graphics.drawscope.XbU7b.osx7Pl0E.eszJ2B0a();
        this.zDWsfFRp = IY86dI.zDWsfFRp.eszJ2B0a();
    }

    public final int aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final void dUI84(androidx.compose.ui.graphics.drawscope.W7Cnq5 w7Cnq5) {
        if (w7Cnq5 == null || Intrinsics.areEqual(this.oZ7qYn, w7Cnq5)) {
            return;
        }
        this.oZ7qYn = w7Cnq5;
        if (Intrinsics.areEqual(w7Cnq5, androidx.compose.ui.graphics.drawscope.JQAVH.eszJ2B0a)) {
            setStyle(Paint.Style.FILL);
            return;
        }
        if (w7Cnq5 instanceof androidx.compose.ui.graphics.drawscope.Lx1jI) {
            eLbhX59K().eImdmIyv(Jgaqro.eszJ2B0a.aXYSYCVY());
            androidx.compose.ui.graphics.drawscope.Lx1jI lx1jI = (androidx.compose.ui.graphics.drawscope.Lx1jI) w7Cnq5;
            eLbhX59K().mK94T(lx1jI.osx7Pl0E());
            eLbhX59K().c1pvtY(lx1jI.zDWsfFRp());
            eLbhX59K().jAM6dcNA(lx1jI.eLbhX59K());
            eLbhX59K().yxejkub(lx1jI.aXYSYCVY());
            eLbhX59K().wtGiK9b(lx1jI.ivfTYNl());
        }
    }

    public final PEHS84h eLbhX59K() {
        PEHS84h pEHS84h = this.eszJ2B0a;
        if (pEHS84h != null) {
            return pEHS84h;
        }
        PEHS84h pEHS84hAXYSYCVY = FsJiNjAN.aXYSYCVY(this);
        this.eszJ2B0a = pEHS84hAXYSYCVY;
        return pEHS84hAXYSYCVY;
    }

    public final void eszJ2B0a() {
        this.osx7Pl0E = null;
        this.ivfTYNl = null;
        this.dUI84 = null;
        setShader(null);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0035  */
    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0041  */
    public final void ivfTYNl(BcXKTU bcXKTU, long j10, float f10) {
        if (bcXKTU == null) {
            eszJ2B0a();
            return;
        }
        if (bcXKTU instanceof BB13E1gA) {
            osx7Pl0E(androidx.compose.ui.text.style.VVpVRy.eLbhX59K(((BB13E1gA) bcXKTU).eszJ2B0a(), f10));
            return;
        }
        if (bcXKTU instanceof O4dWSEah) {
            if (Intrinsics.areEqual(this.ivfTYNl, bcXKTU)) {
                fu36n3.VVpVRy vVpVRy = this.dUI84;
                if (!(vVpVRy == null ? false : fu36n3.VVpVRy.osx7Pl0E(vVpVRy.uTIfLNK0(), j10))) {
                    if (j10 != 9205357640488583168L) {
                        this.ivfTYNl = bcXKTU;
                        this.dUI84 = fu36n3.VVpVRy.eLbhX59K(j10);
                        this.osx7Pl0E = SvaBAkIt.ivfTYNl(new MY3jR(bcXKTU, j10));
                    }
                }
            } else {
                if (j10 != 9205357640488583168L) {
                    this.ivfTYNl = bcXKTU;
                    this.dUI84 = fu36n3.VVpVRy.eLbhX59K(j10);
                    this.osx7Pl0E = SvaBAkIt.ivfTYNl(new MY3jR(bcXKTU, j10));
                }
            }
            PEHS84h pEHS84hELbhX59K = eLbhX59K();
            QwG7ExJ qwG7ExJ = this.osx7Pl0E;
            pEHS84hELbhX59K.gA0EO(qwG7ExJ != null ? (Shader) qwG7ExJ.getValue() : null);
            GU39Hcg.eszJ2B0a(this, f10);
        }
    }

    public final void oZ7qYn(IY86dI iY86dI) {
        if (iY86dI == null || Intrinsics.areEqual(this.zDWsfFRp, iY86dI)) {
            return;
        }
        this.zDWsfFRp = iY86dI;
        if (Intrinsics.areEqual(iY86dI, IY86dI.zDWsfFRp.eszJ2B0a())) {
            clearShadowLayer();
        } else {
            setShadowLayer(androidx.compose.ui.text.platform.extensions.LNd998w.aXYSYCVY(this.zDWsfFRp.aXYSYCVY()), fu36n3.W7Cnq5.uTIfLNK0(this.zDWsfFRp.zDWsfFRp()), fu36n3.W7Cnq5.uYRSwDm(this.zDWsfFRp.zDWsfFRp()), IvVqPzQ.qLLw0g(this.zDWsfFRp.eLbhX59K()));
        }
    }

    public final void osx7Pl0E(long j10) {
        if (j10 != 16) {
            setColor(IvVqPzQ.qLLw0g(j10));
            eszJ2B0a();
        }
    }

    public final void rjljd6i(androidx.compose.ui.text.style.Lx1jI lx1jI) {
        if (lx1jI == null || Intrinsics.areEqual(this.aXYSYCVY, lx1jI)) {
            return;
        }
        this.aXYSYCVY = lx1jI;
        androidx.compose.ui.text.style.Lx1jI.MY3jR mY3jR = androidx.compose.ui.text.style.Lx1jI.aXYSYCVY;
        setUnderlineText(lx1jI.zDWsfFRp(mY3jR.zDWsfFRp()));
        setStrikeThruText(this.aXYSYCVY.zDWsfFRp(mY3jR.aXYSYCVY()));
    }

    public final void zDWsfFRp(int i10) {
        if (CuakH3s9.gA0EO(i10, this.eLbhX59K)) {
            return;
        }
        eLbhX59K().nyeBEo(i10);
        this.eLbhX59K = i10;
    }
}
