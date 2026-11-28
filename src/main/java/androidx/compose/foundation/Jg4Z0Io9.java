package androidx.compose.foundation;

import android.graphics.Canvas;
import android.widget.EdgeEffect;
import androidx.compose.ui.platform.HUwff;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Jg4Z0Io9 extends HUwff implements androidx.compose.ui.draw.JQAVH {
    public final B7egvu dUI84;
    public final AAnYcst ivfTYNl;
    public final ItX6BnZf osx7Pl0E;

    public Jg4Z0Io9(AAnYcst aAnYcst, ItX6BnZf itX6BnZf, B7egvu b7egvu, Function1 function1) {
        super(function1);
        this.ivfTYNl = aAnYcst;
        this.osx7Pl0E = itX6BnZf;
        this.dUI84 = b7egvu;
    }

    @Override // androidx.compose.ui.draw.JQAVH
    public void jAM6dcNA(androidx.compose.ui.graphics.drawscope.RFQ3AA8 rfq3aa8) {
        this.ivfTYNl.jAM6dcNA(rfq3aa8.eszJ2B0a());
        if (fu36n3.VVpVRy.qLLw0g(rfq3aa8.eszJ2B0a())) {
            rfq3aa8.rD35B();
            return;
        }
        rfq3aa8.rD35B();
        this.ivfTYNl.zPJpxWz().getValue();
        Canvas canvasZDWsfFRp = androidx.compose.ui.graphics.Qq2TyU2J.zDWsfFRp(rfq3aa8.oG3PNj().zDWsfFRp());
        ItX6BnZf itX6BnZf = this.osx7Pl0E;
        boolean zQLLw0g = itX6BnZf.jAM6dcNA() ? qLLw0g(rfq3aa8, itX6BnZf.oZ7qYn(), canvasZDWsfFRp) : false;
        if (itX6BnZf.eImdmIyv()) {
            zQLLw0g = uTIfLNK0(rfq3aa8, itX6BnZf.q1ORKN(), canvasZDWsfFRp) || zQLLw0g;
        }
        if (itX6BnZf.n84TFkA9()) {
            zQLLw0g = q1ORKN(rfq3aa8, itX6BnZf.zPJpxWz(), canvasZDWsfFRp) || zQLLw0g;
        }
        if (itX6BnZf.yxejkub()) {
            zQLLw0g = zDWsfFRp(rfq3aa8, itX6BnZf.osx7Pl0E(), canvasZDWsfFRp) || zQLLw0g;
        }
        if (zQLLw0g) {
            this.ivfTYNl.qLLw0g();
        }
    }

    public final boolean q1ORKN(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b, EdgeEffect edgeEffect, Canvas canvas) {
        return uYRSwDm(90.0f, fu36n3.GU39Hcg.eszJ2B0a(0.0f, (-MathKt.roundToInt(fu36n3.VVpVRy.rjljd6i(xbU7b.eszJ2B0a()))) + xbU7b.wsnPLH(this.dUI84.eszJ2B0a().eLbhX59K(xbU7b.getLayoutDirection()))), edgeEffect, canvas);
    }

    public final boolean qLLw0g(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b, EdgeEffect edgeEffect, Canvas canvas) {
        return uYRSwDm(270.0f, fu36n3.GU39Hcg.eszJ2B0a(-fu36n3.VVpVRy.dUI84(xbU7b.eszJ2B0a()), xbU7b.wsnPLH(this.dUI84.eszJ2B0a().eszJ2B0a(xbU7b.getLayoutDirection()))), edgeEffect, canvas);
    }

    public final boolean uTIfLNK0(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b, EdgeEffect edgeEffect, Canvas canvas) {
        return uYRSwDm(0.0f, fu36n3.GU39Hcg.eszJ2B0a(0.0f, xbU7b.wsnPLH(this.dUI84.eszJ2B0a().zDWsfFRp())), edgeEffect, canvas);
    }

    public final boolean uYRSwDm(float f10, long j10, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(f10);
        canvas.translate(fu36n3.W7Cnq5.uTIfLNK0(j10), fu36n3.W7Cnq5.uYRSwDm(j10));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    public final boolean zDWsfFRp(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b, EdgeEffect edgeEffect, Canvas canvas) {
        return uYRSwDm(180.0f, fu36n3.GU39Hcg.eszJ2B0a(-fu36n3.VVpVRy.rjljd6i(xbU7b.eszJ2B0a()), (-fu36n3.VVpVRy.dUI84(xbU7b.eszJ2B0a())) + xbU7b.wsnPLH(this.dUI84.eszJ2B0a().aXYSYCVY())), edgeEffect, canvas);
    }
}
