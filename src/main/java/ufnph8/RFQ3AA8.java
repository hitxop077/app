package ufnph8;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import java.nio.ByteBuffer;
import java.util.List;
import wjvz9nzo.Lx1jI;
import wtq3v5k.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class RFQ3AA8 extends Drawable implements XbU7b.AAnYcst, Animatable {
    public Paint dNE3s;
    public int fdmP9GD;
    public boolean gmzPK;
    public Rect i2VlO;
    public final MY3jR njNibPNp;
    public boolean pz7TsV;
    public boolean vo5p9AUA;
    public int vskcqLTQ;
    public boolean xINpNt2d;
    public boolean zYD7SXW6;
    public List zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Drawable.ConstantState {
        public final XbU7b eszJ2B0a;

        public MY3jR(XbU7b xbU7b) {
            this.eszJ2B0a = xbU7b;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return newDrawable();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new RFQ3AA8(this);
        }
    }

    public RFQ3AA8(Context context, qxcom4.MY3jR mY3jR, VVpVRy vVpVRy, int i10, int i11, Bitmap bitmap) {
        this(new MY3jR(new XbU7b(com.bumptech.glide.RFQ3AA8.eLbhX59K(context), mY3jR, i10, i11, vVpVRy, bitmap)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Drawable.Callback aXYSYCVY() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        return callback;
    }

    public int dUI84() {
        return this.njNibPNp.eszJ2B0a.zDWsfFRp();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.zYD7SXW6) {
            return;
        }
        if (this.pz7TsV) {
            Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), zDWsfFRp());
            this.pz7TsV = false;
        }
        canvas.drawBitmap(this.njNibPNp.eszJ2B0a.eLbhX59K(), (Rect) null, zDWsfFRp(), oZ7qYn());
    }

    public ByteBuffer eLbhX59K() {
        return this.njNibPNp.eszJ2B0a.aXYSYCVY();
    }

    @Override // ufnph8.XbU7b.AAnYcst
    public void eszJ2B0a() {
        if (aXYSYCVY() == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (dUI84() == osx7Pl0E() - 1) {
            this.fdmP9GD++;
        }
        int i10 = this.vskcqLTQ;
        if (i10 == -1 || this.fdmP9GD < i10) {
            return;
        }
        zPJpxWz();
        stop();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.njNibPNp;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.njNibPNp.eszJ2B0a.oZ7qYn();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.njNibPNp.eszJ2B0a.q1ORKN();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.vo5p9AUA;
    }

    public Bitmap ivfTYNl() {
        return this.njNibPNp.eszJ2B0a.ivfTYNl();
    }

    public final void mTWLV() {
        Lx1jI.eszJ2B0a(!this.zYD7SXW6, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.njNibPNp.eszJ2B0a.osx7Pl0E() == 1) {
            invalidateSelf();
        } else {
            if (this.vo5p9AUA) {
                return;
            }
            this.vo5p9AUA = true;
            this.njNibPNp.eszJ2B0a.oyaOvpOs(this);
            invalidateSelf();
        }
    }

    public final Paint oZ7qYn() {
        if (this.dNE3s == null) {
            this.dNE3s = new Paint(2);
        }
        return this.dNE3s;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.pz7TsV = true;
    }

    public int osx7Pl0E() {
        return this.njNibPNp.eszJ2B0a.osx7Pl0E();
    }

    public final void q1ORKN() {
        this.fdmP9GD = 0;
    }

    public void qLLw0g() {
        this.zYD7SXW6 = true;
        this.njNibPNp.eszJ2B0a.eszJ2B0a();
    }

    public final void rJCQt16() {
        this.vo5p9AUA = false;
        this.njNibPNp.eszJ2B0a.n84TFkA9(this);
    }

    public int rjljd6i() {
        return this.njNibPNp.eszJ2B0a.qLLw0g();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        oZ7qYn().setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        oZ7qYn().setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        Lx1jI.eszJ2B0a(!this.zYD7SXW6, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.xINpNt2d = z10;
        if (!z10) {
            rJCQt16();
        } else if (this.gmzPK) {
            mTWLV();
        }
        return super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.gmzPK = true;
        q1ORKN();
        if (this.xINpNt2d) {
            mTWLV();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.gmzPK = false;
        rJCQt16();
    }

    public void uTIfLNK0(VVpVRy vVpVRy, Bitmap bitmap) {
        this.njNibPNp.eszJ2B0a.mTWLV(vVpVRy, bitmap);
    }

    public void uYRSwDm(int i10) {
        if (i10 <= 0 && i10 != -1 && i10 != 0) {
            throw new IllegalArgumentException("Loop count must be greater than 0, or equal to GlideDrawable.LOOP_FOREVER, or equal to GlideDrawable.LOOP_INTRINSIC");
        }
        if (i10 != 0) {
            this.vskcqLTQ = i10;
        } else {
            int iRjljd6i = this.njNibPNp.eszJ2B0a.rjljd6i();
            this.vskcqLTQ = iRjljd6i != 0 ? iRjljd6i : -1;
        }
    }

    public void yxejkub() {
        Lx1jI.eszJ2B0a(!this.vo5p9AUA, "You cannot restart a currently running animation.");
        this.njNibPNp.eszJ2B0a.rJCQt16();
        start();
    }

    public final Rect zDWsfFRp() {
        if (this.i2VlO == null) {
            this.i2VlO = new Rect();
        }
        return this.i2VlO;
    }

    public final void zPJpxWz() {
        List list = this.zigsCJW;
        if (list != null) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((j7p73.AAnYcst) this.zigsCJW.get(i10)).aXYSYCVY(this);
            }
        }
    }

    public RFQ3AA8(MY3jR mY3jR) {
        this.xINpNt2d = true;
        this.vskcqLTQ = -1;
        this.njNibPNp = (MY3jR) Lx1jI.zDWsfFRp(mY3jR);
    }
}
