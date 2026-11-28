package androidx.compose.foundation;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.widget.EdgeEffect;
import androidx.compose.ui.graphics.Wg91SLQ;
import androidx.compose.ui.platform.HUwff;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class PGzD6265 extends HUwff implements androidx.compose.ui.draw.JQAVH {
    public RenderNode dUI84;
    public final AAnYcst ivfTYNl;
    public final ItX6BnZf osx7Pl0E;

    public PGzD6265(AAnYcst aAnYcst, ItX6BnZf itX6BnZf, Function1 function1) {
        super(function1);
        this.ivfTYNl = aAnYcst;
        this.osx7Pl0E = itX6BnZf;
    }

    @Override // androidx.compose.ui.draw.JQAVH
    public void jAM6dcNA(androidx.compose.ui.graphics.drawscope.RFQ3AA8 rfq3aa8) {
        boolean zQLLw0g;
        this.ivfTYNl.jAM6dcNA(rfq3aa8.eszJ2B0a());
        if (fu36n3.VVpVRy.qLLw0g(rfq3aa8.eszJ2B0a())) {
            rfq3aa8.rD35B();
            return;
        }
        this.ivfTYNl.zPJpxWz().getValue();
        float fWsnPLH = rfq3aa8.wsnPLH(Gyx10a.aXYSYCVY());
        Canvas canvasZDWsfFRp = androidx.compose.ui.graphics.Qq2TyU2J.zDWsfFRp(rfq3aa8.oG3PNj().zDWsfFRp());
        ItX6BnZf itX6BnZf = this.osx7Pl0E;
        boolean zRJCQt16 = rJCQt16();
        boolean zMTWLV = mTWLV();
        if (zRJCQt16 && zMTWLV) {
            yxejkub().setPosition(0, 0, canvasZDWsfFRp.getWidth(), canvasZDWsfFRp.getHeight());
        } else if (zRJCQt16) {
            yxejkub().setPosition(0, 0, canvasZDWsfFRp.getWidth() + (MathKt.roundToInt(fWsnPLH) * 2), canvasZDWsfFRp.getHeight());
        } else {
            if (!zMTWLV) {
                rfq3aa8.rD35B();
                return;
            }
            yxejkub().setPosition(0, 0, canvasZDWsfFRp.getWidth(), canvasZDWsfFRp.getHeight() + (MathKt.roundToInt(fWsnPLH) * 2));
        }
        RecordingCanvas recordingCanvasBeginRecording = yxejkub().beginRecording();
        if (itX6BnZf.rtsRj()) {
            EdgeEffect edgeEffectRjljd6i = itX6BnZf.rjljd6i();
            q1ORKN(edgeEffectRjljd6i, recordingCanvasBeginRecording);
            edgeEffectRjljd6i.finish();
        }
        if (itX6BnZf.jAM6dcNA()) {
            EdgeEffect edgeEffectOZ7qYn = itX6BnZf.oZ7qYn();
            zQLLw0g = qLLw0g(edgeEffectOZ7qYn, recordingCanvasBeginRecording);
            if (itX6BnZf.oyaOvpOs()) {
                float fUYRSwDm = fu36n3.W7Cnq5.uYRSwDm(this.ivfTYNl.rjljd6i());
                AliKj1I aliKj1I = AliKj1I.eszJ2B0a;
                aliKj1I.zDWsfFRp(itX6BnZf.rjljd6i(), aliKj1I.aXYSYCVY(edgeEffectOZ7qYn), 1 - fUYRSwDm);
            }
        } else {
            zQLLw0g = false;
        }
        if (itX6BnZf.mK94T()) {
            EdgeEffect edgeEffectUTIfLNK0 = itX6BnZf.uTIfLNK0();
            zDWsfFRp(edgeEffectUTIfLNK0, recordingCanvasBeginRecording);
            edgeEffectUTIfLNK0.finish();
        }
        if (itX6BnZf.eImdmIyv()) {
            EdgeEffect edgeEffectQ1ORKN = itX6BnZf.q1ORKN();
            zQLLw0g = uTIfLNK0(edgeEffectQ1ORKN, recordingCanvasBeginRecording) || zQLLw0g;
            if (itX6BnZf.eTQUrp()) {
                float fUTIfLNK0 = fu36n3.W7Cnq5.uTIfLNK0(this.ivfTYNl.rjljd6i());
                AliKj1I aliKj1I2 = AliKj1I.eszJ2B0a;
                aliKj1I2.zDWsfFRp(itX6BnZf.uTIfLNK0(), aliKj1I2.aXYSYCVY(edgeEffectQ1ORKN), fUTIfLNK0);
            }
        }
        if (itX6BnZf.bsO5Vo()) {
            EdgeEffect edgeEffectQLLw0g = itX6BnZf.qLLw0g();
            qLLw0g(edgeEffectQLLw0g, recordingCanvasBeginRecording);
            edgeEffectQLLw0g.finish();
        }
        if (itX6BnZf.n84TFkA9()) {
            EdgeEffect edgeEffectZPJpxWz = itX6BnZf.zPJpxWz();
            zQLLw0g = q1ORKN(edgeEffectZPJpxWz, recordingCanvasBeginRecording) || zQLLw0g;
            if (itX6BnZf.sMxPLer()) {
                float fUYRSwDm2 = fu36n3.W7Cnq5.uYRSwDm(this.ivfTYNl.rjljd6i());
                AliKj1I aliKj1I3 = AliKj1I.eszJ2B0a;
                aliKj1I3.zDWsfFRp(itX6BnZf.qLLw0g(), aliKj1I3.aXYSYCVY(edgeEffectZPJpxWz), fUYRSwDm2);
            }
        }
        if (itX6BnZf.mTWLV()) {
            EdgeEffect edgeEffectDUI84 = itX6BnZf.dUI84();
            uTIfLNK0(edgeEffectDUI84, recordingCanvasBeginRecording);
            edgeEffectDUI84.finish();
        }
        if (itX6BnZf.yxejkub()) {
            EdgeEffect edgeEffectOsx7Pl0E = itX6BnZf.osx7Pl0E();
            boolean z10 = zDWsfFRp(edgeEffectOsx7Pl0E, recordingCanvasBeginRecording) || zQLLw0g;
            if (itX6BnZf.rJCQt16()) {
                float fUTIfLNK1 = fu36n3.W7Cnq5.uTIfLNK0(this.ivfTYNl.rjljd6i());
                AliKj1I aliKj1I4 = AliKj1I.eszJ2B0a;
                aliKj1I4.zDWsfFRp(itX6BnZf.dUI84(), aliKj1I4.aXYSYCVY(edgeEffectOsx7Pl0E), 1 - fUTIfLNK1);
            }
            zQLLw0g = z10;
        }
        if (zQLLw0g) {
            this.ivfTYNl.qLLw0g();
        }
        float f10 = zMTWLV ? 0.0f : fWsnPLH;
        if (zRJCQt16) {
            fWsnPLH = 0.0f;
        }
        fxz8mb.AXWzg4r layoutDirection = rfq3aa8.getLayoutDirection();
        Wg91SLQ wg91SLQAXYSYCVY = androidx.compose.ui.graphics.Qq2TyU2J.aXYSYCVY(recordingCanvasBeginRecording);
        long jEszJ2B0a = rfq3aa8.eszJ2B0a();
        fxz8mb.LNd998w density = rfq3aa8.oG3PNj().getDensity();
        fxz8mb.AXWzg4r layoutDirection2 = rfq3aa8.oG3PNj().getLayoutDirection();
        Wg91SLQ wg91SLQZDWsfFRp = rfq3aa8.oG3PNj().zDWsfFRp();
        long jEszJ2B0a2 = rfq3aa8.oG3PNj().eszJ2B0a();
        androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8Osx7Pl0E = rfq3aa8.oG3PNj().osx7Pl0E();
        androidx.compose.ui.graphics.drawscope.LNd998w lNd998wOG3PNj = rfq3aa8.oG3PNj();
        lNd998wOG3PNj.aXYSYCVY(rfq3aa8);
        lNd998wOG3PNj.eLbhX59K(layoutDirection);
        lNd998wOG3PNj.rjljd6i(wg91SLQAXYSYCVY);
        lNd998wOG3PNj.ivfTYNl(jEszJ2B0a);
        lNd998wOG3PNj.oZ7qYn(null);
        wg91SLQAXYSYCVY.c1pvtY();
        try {
            rfq3aa8.oG3PNj().dUI84().eLbhX59K(f10, fWsnPLH);
            try {
                rfq3aa8.rD35B();
                float f11 = -f10;
                float f12 = -fWsnPLH;
                rfq3aa8.oG3PNj().dUI84().eLbhX59K(f11, f12);
                wg91SLQAXYSYCVY.rJCQt16();
                androidx.compose.ui.graphics.drawscope.LNd998w lNd998wOG3PNj2 = rfq3aa8.oG3PNj();
                lNd998wOG3PNj2.aXYSYCVY(density);
                lNd998wOG3PNj2.eLbhX59K(layoutDirection2);
                lNd998wOG3PNj2.rjljd6i(wg91SLQZDWsfFRp);
                lNd998wOG3PNj2.ivfTYNl(jEszJ2B0a2);
                lNd998wOG3PNj2.oZ7qYn(rfq3aa8Osx7Pl0E);
                yxejkub().endRecording();
                int iSave = canvasZDWsfFRp.save();
                canvasZDWsfFRp.translate(f11, f12);
                canvasZDWsfFRp.drawRenderNode(yxejkub());
                canvasZDWsfFRp.restoreToCount(iSave);
            } catch (Throwable th2) {
                rfq3aa8.oG3PNj().dUI84().eLbhX59K(-f10, -fWsnPLH);
                throw th2;
            }
        } catch (Throwable th3) {
            wg91SLQAXYSYCVY.rJCQt16();
            androidx.compose.ui.graphics.drawscope.LNd998w lNd998wOG3PNj3 = rfq3aa8.oG3PNj();
            lNd998wOG3PNj3.aXYSYCVY(density);
            lNd998wOG3PNj3.eLbhX59K(layoutDirection2);
            lNd998wOG3PNj3.rjljd6i(wg91SLQZDWsfFRp);
            lNd998wOG3PNj3.ivfTYNl(jEszJ2B0a2);
            lNd998wOG3PNj3.oZ7qYn(rfq3aa8Osx7Pl0E);
            throw th3;
        }
    }

    public final boolean mTWLV() {
        ItX6BnZf itX6BnZf = this.osx7Pl0E;
        return itX6BnZf.jAM6dcNA() || itX6BnZf.rtsRj() || itX6BnZf.n84TFkA9() || itX6BnZf.bsO5Vo();
    }

    public final boolean q1ORKN(EdgeEffect edgeEffect, Canvas canvas) {
        return uYRSwDm(90.0f, edgeEffect, canvas);
    }

    public final boolean qLLw0g(EdgeEffect edgeEffect, Canvas canvas) {
        return uYRSwDm(270.0f, edgeEffect, canvas);
    }

    public final boolean rJCQt16() {
        ItX6BnZf itX6BnZf = this.osx7Pl0E;
        return itX6BnZf.eImdmIyv() || itX6BnZf.mK94T() || itX6BnZf.yxejkub() || itX6BnZf.mTWLV();
    }

    public final boolean uTIfLNK0(EdgeEffect edgeEffect, Canvas canvas) {
        return uYRSwDm(0.0f, edgeEffect, canvas);
    }

    public final boolean uYRSwDm(float f10, EdgeEffect edgeEffect, Canvas canvas) {
        if (f10 == 0.0f) {
            return edgeEffect.draw(canvas);
        }
        int iSave = canvas.save();
        canvas.rotate(f10);
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    public final RenderNode yxejkub() {
        RenderNode renderNode = this.dUI84;
        if (renderNode != null) {
            return renderNode;
        }
        RenderNode renderNodeEszJ2B0a = IMpOqqn.eszJ2B0a("AndroidEdgeEffectOverscrollEffect");
        this.dUI84 = renderNodeEszJ2B0a;
        return renderNodeEszJ2B0a;
    }

    public final boolean zDWsfFRp(EdgeEffect edgeEffect, Canvas canvas) {
        return uYRSwDm(180.0f, edgeEffect, canvas);
    }
}
