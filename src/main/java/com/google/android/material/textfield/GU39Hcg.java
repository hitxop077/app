package com.google.android.material.textfield;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class GU39Hcg extends q2br1ibc.HicDZW {
    public AAnYcst c7YX1WU9;

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 extends GU39Hcg {
        public RFQ3AA8(AAnYcst aAnYcst) {
            super(aAnYcst);
        }

        @Override // q2br1ibc.HicDZW
        public void jAM6dcNA(Canvas canvas) {
            if (this.c7YX1WU9.sMxPLer.isEmpty()) {
                super.jAM6dcNA(canvas);
                return;
            }
            canvas.save();
            if (Build.VERSION.SDK_INT >= 26) {
                canvas.clipOutRect(this.c7YX1WU9.sMxPLer);
            } else {
                canvas.clipRect(this.c7YX1WU9.sMxPLer, Region.Op.DIFFERENCE);
            }
            super.jAM6dcNA(canvas);
            canvas.restore();
        }
    }

    public static GU39Hcg pGHyP(AAnYcst aAnYcst) {
        return new RFQ3AA8(aAnYcst);
    }

    public static GU39Hcg zgyCN88q(q2br1ibc.SFMiYa sFMiYa) {
        if (sFMiYa == null) {
            sFMiYa = new q2br1ibc.SFMiYa();
        }
        return pGHyP(new AAnYcst(sFMiYa, new RectF()));
    }

    public void asrpyB() {
        k1RnCK1W(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public boolean ax4dV() {
        return !this.c7YX1WU9.sMxPLer.isEmpty();
    }

    public void k1RnCK1W(float f10, float f11, float f12, float f13) {
        if (f10 == this.c7YX1WU9.sMxPLer.left && f11 == this.c7YX1WU9.sMxPLer.top && f12 == this.c7YX1WU9.sMxPLer.right && f13 == this.c7YX1WU9.sMxPLer.bottom) {
            return;
        }
        this.c7YX1WU9.sMxPLer.set(f10, f11, f12, f13);
        invalidateSelf();
    }

    @Override // q2br1ibc.HicDZW, android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.c7YX1WU9 = new AAnYcst(this.c7YX1WU9);
        return this;
    }

    public void pIeOLUO0(RectF rectF) {
        k1RnCK1W(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends q2br1ibc.HicDZW.RFQ3AA8 {
        public final RectF sMxPLer;

        @Override // q2br1ibc.HicDZW.RFQ3AA8, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            GU39Hcg gU39HcgPGHyP = GU39Hcg.pGHyP(this);
            gU39HcgPGHyP.invalidateSelf();
            return gU39HcgPGHyP;
        }

        public AAnYcst(q2br1ibc.SFMiYa sFMiYa, RectF rectF) {
            super(sFMiYa, null);
            this.sMxPLer = rectF;
        }

        public AAnYcst(AAnYcst aAnYcst) {
            super(aAnYcst);
            this.sMxPLer = aAnYcst.sMxPLer;
        }
    }

    public GU39Hcg(AAnYcst aAnYcst) {
        super(aAnYcst);
        this.c7YX1WU9 = aAnYcst;
    }
}
