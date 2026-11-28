package zmj5nmx;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import q2br1ibc.Gyx10a;
import q2br1ibc.HicDZW;
import q2br1ibc.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MY3jR extends Drawable implements Gyx10a {
    public AAnYcst njNibPNp;

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        AAnYcst aAnYcst = this.njNibPNp;
        if (aAnYcst.aXYSYCVY) {
            aAnYcst.eszJ2B0a.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public MY3jR mutate() {
        this.njNibPNp = new AAnYcst(this.njNibPNp);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.njNibPNp;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.njNibPNp.eszJ2B0a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.njNibPNp.eszJ2B0a.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean zOnStateChange = super.onStateChange(iArr);
        if (this.njNibPNp.eszJ2B0a.setState(iArr)) {
            zOnStateChange = true;
        }
        boolean zIvfTYNl = zmj5nmx.AAnYcst.ivfTYNl(iArr);
        AAnYcst aAnYcst = this.njNibPNp;
        if (aAnYcst.aXYSYCVY == zIvfTYNl) {
            return zOnStateChange;
        }
        aAnYcst.aXYSYCVY = zIvfTYNl;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.njNibPNp.eszJ2B0a.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.njNibPNp.eszJ2B0a.setColorFilter(colorFilter);
    }

    @Override // q2br1ibc.Gyx10a
    public void setShapeAppearanceModel(SFMiYa sFMiYa) {
        this.njNibPNp.eszJ2B0a.setShapeAppearanceModel(sFMiYa);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        this.njNibPNp.eszJ2B0a.setTint(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.njNibPNp.eszJ2B0a.setTintList(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.njNibPNp.eszJ2B0a.setTintMode(mode);
    }

    public MY3jR(SFMiYa sFMiYa) {
        this(new AAnYcst(new HicDZW(sFMiYa)));
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Drawable.ConstantState {
        public boolean aXYSYCVY;
        public HicDZW eszJ2B0a;

        public AAnYcst(HicDZW hicDZW) {
            this.eszJ2B0a = hicDZW;
            this.aXYSYCVY = false;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public MY3jR newDrawable() {
            return new MY3jR(new AAnYcst(this));
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        public AAnYcst(AAnYcst aAnYcst) {
            this.eszJ2B0a = (HicDZW) aAnYcst.eszJ2B0a.getConstantState().newDrawable();
            this.aXYSYCVY = aAnYcst.aXYSYCVY;
        }
    }

    public MY3jR(AAnYcst aAnYcst) {
        this.njNibPNp = aAnYcst;
    }
}
