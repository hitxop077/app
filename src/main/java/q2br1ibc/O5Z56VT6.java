package q2br1ibc;

import android.graphics.Outline;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class O5Z56VT6 extends NUIvmoc {
    public boolean osx7Pl0E = false;
    public float dUI84 = 0.0f;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends ViewOutlineProvider {
        public MY3jR() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            O5Z56VT6 o5z56vt6 = O5Z56VT6.this;
            if (o5z56vt6.eLbhX59K == null || o5z56vt6.zDWsfFRp.isEmpty()) {
                return;
            }
            O5Z56VT6 o5z56vt7 = O5Z56VT6.this;
            RectF rectF = o5z56vt7.zDWsfFRp;
            outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, o5z56vt7.dUI84);
        }
    }

    public O5Z56VT6(View view) {
        uYRSwDm(view);
    }

    public static boolean rJCQt16(SFMiYa sFMiYa) {
        return (sFMiYa.rJCQt16() instanceof VVpVRy) && (sFMiYa.rtsRj() instanceof VVpVRy) && (sFMiYa.rjljd6i() instanceof VVpVRy) && (sFMiYa.qLLw0g() instanceof VVpVRy);
    }

    private void uYRSwDm(View view) {
        view.setOutlineProvider(new MY3jR());
    }

    @Override // q2br1ibc.NUIvmoc
    public void aXYSYCVY(View view) {
        this.dUI84 = uTIfLNK0();
        this.osx7Pl0E = yxejkub() || mTWLV();
        view.setClipToOutline(!zPJpxWz());
        if (zPJpxWz()) {
            view.invalidate();
        } else {
            view.invalidateOutline();
        }
    }

    public final boolean mTWLV() {
        SFMiYa sFMiYa;
        if (!this.zDWsfFRp.isEmpty() && (sFMiYa = this.eLbhX59K) != null && this.aXYSYCVY && !sFMiYa.n84TFkA9(this.zDWsfFRp) && rJCQt16(this.eLbhX59K)) {
            float fEszJ2B0a = this.eLbhX59K.jAM6dcNA().eszJ2B0a(this.zDWsfFRp);
            float fEszJ2B0a2 = this.eLbhX59K.oyaOvpOs().eszJ2B0a(this.zDWsfFRp);
            float fEszJ2B0a3 = this.eLbhX59K.zPJpxWz().eszJ2B0a(this.zDWsfFRp);
            float fEszJ2B0a4 = this.eLbhX59K.q1ORKN().eszJ2B0a(this.zDWsfFRp);
            if (fEszJ2B0a == 0.0f && fEszJ2B0a3 == 0.0f && fEszJ2B0a2 == fEszJ2B0a4) {
                RectF rectF = this.zDWsfFRp;
                rectF.set(rectF.left - fEszJ2B0a2, rectF.top, rectF.right, rectF.bottom);
                this.dUI84 = fEszJ2B0a2;
                return true;
            }
            if (fEszJ2B0a == 0.0f && fEszJ2B0a2 == 0.0f && fEszJ2B0a3 == fEszJ2B0a4) {
                RectF rectF2 = this.zDWsfFRp;
                rectF2.set(rectF2.left, rectF2.top - fEszJ2B0a3, rectF2.right, rectF2.bottom);
                this.dUI84 = fEszJ2B0a3;
                return true;
            }
            if (fEszJ2B0a2 == 0.0f && fEszJ2B0a4 == 0.0f && fEszJ2B0a == fEszJ2B0a3) {
                RectF rectF3 = this.zDWsfFRp;
                rectF3.set(rectF3.left, rectF3.top, rectF3.right + fEszJ2B0a, rectF3.bottom);
                this.dUI84 = fEszJ2B0a;
                return true;
            }
            if (fEszJ2B0a3 == 0.0f && fEszJ2B0a4 == 0.0f && fEszJ2B0a == fEszJ2B0a2) {
                RectF rectF4 = this.zDWsfFRp;
                rectF4.set(rectF4.left, rectF4.top, rectF4.right, rectF4.bottom + fEszJ2B0a);
                this.dUI84 = fEszJ2B0a;
                return true;
            }
        }
        return false;
    }

    public final float uTIfLNK0() {
        RectF rectF;
        SFMiYa sFMiYa = this.eLbhX59K;
        if (sFMiYa == null || (rectF = this.zDWsfFRp) == null) {
            return 0.0f;
        }
        return sFMiYa.osx7Pl0E.eszJ2B0a(rectF);
    }

    public final boolean yxejkub() {
        SFMiYa sFMiYa;
        if (this.zDWsfFRp.isEmpty() || (sFMiYa = this.eLbhX59K) == null) {
            return false;
        }
        return sFMiYa.n84TFkA9(this.zDWsfFRp);
    }

    @Override // q2br1ibc.NUIvmoc
    public boolean zPJpxWz() {
        return !this.osx7Pl0E || this.eszJ2B0a;
    }
}
