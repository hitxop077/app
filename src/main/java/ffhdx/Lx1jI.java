package ffhdx;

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

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class Lx1jI extends Drawable implements U080F.AAnYcst, Animatable {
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
    public static class MY3jR extends Drawable.ConstantState {
        public final U080F aXYSYCVY;
        public final hw7y7j.LNd998w eszJ2B0a;

        public MY3jR(hw7y7j.LNd998w lNd998w, U080F u080f) {
            this.eszJ2B0a = lNd998w;
            this.aXYSYCVY = u080f;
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
            return new Lx1jI(this);
        }
    }

    public Lx1jI(Context context, HicDZW hicDZW, hw7y7j.LNd998w lNd998w, wtq3v5k.VVpVRy vVpVRy, int i10, int i11, Bitmap bitmap) {
        this(new MY3jR(lNd998w, new U080F(com.bumptech.glide.RFQ3AA8.eLbhX59K(context), hicDZW, i10, i11, vVpVRy, bitmap)));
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
        return this.njNibPNp.aXYSYCVY.zDWsfFRp();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (zPJpxWz()) {
            return;
        }
        if (this.pz7TsV) {
            Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), zDWsfFRp());
            this.pz7TsV = false;
        }
        canvas.drawBitmap(this.njNibPNp.aXYSYCVY.eLbhX59K(), (Rect) null, zDWsfFRp(), oZ7qYn());
    }

    public ByteBuffer eLbhX59K() {
        return this.njNibPNp.aXYSYCVY.aXYSYCVY();
    }

    @Override // ffhdx.U080F.AAnYcst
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
        stop();
        qLLw0g();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.njNibPNp;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.njNibPNp.aXYSYCVY.oZ7qYn();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.njNibPNp.aXYSYCVY.q1ORKN();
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
        return this.njNibPNp.aXYSYCVY.ivfTYNl();
    }

    public final void jAM6dcNA() {
        this.vo5p9AUA = false;
        this.njNibPNp.aXYSYCVY.n84TFkA9(this);
    }

    public void mTWLV() {
        wjvz9nzo.Lx1jI.eszJ2B0a(!this.vo5p9AUA, "You cannot restart a currently running animation.");
        this.njNibPNp.aXYSYCVY.rJCQt16();
        start();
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
        return this.njNibPNp.aXYSYCVY.osx7Pl0E();
    }

    public void q1ORKN() {
        this.zYD7SXW6 = true;
        this.njNibPNp.aXYSYCVY.eszJ2B0a();
    }

    public final void qLLw0g() {
        List list = this.zigsCJW;
        if (list != null) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((j7p73.AAnYcst) this.zigsCJW.get(i10)).aXYSYCVY(this);
            }
        }
    }

    public final void rJCQt16() {
        wjvz9nzo.Lx1jI.eszJ2B0a(!this.zYD7SXW6, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.njNibPNp.aXYSYCVY.osx7Pl0E() == 1) {
            invalidateSelf();
        } else {
            if (this.vo5p9AUA) {
                return;
            }
            this.vo5p9AUA = true;
            this.njNibPNp.aXYSYCVY.oyaOvpOs(this);
            invalidateSelf();
        }
    }

    public int rjljd6i() {
        return this.njNibPNp.aXYSYCVY.qLLw0g();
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
        wjvz9nzo.Lx1jI.eszJ2B0a(!this.zYD7SXW6, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.xINpNt2d = z10;
        if (!z10) {
            jAM6dcNA();
        } else if (this.gmzPK) {
            rJCQt16();
        }
        return super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.gmzPK = true;
        uTIfLNK0();
        if (this.xINpNt2d) {
            rJCQt16();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.gmzPK = false;
        jAM6dcNA();
    }

    public final void uTIfLNK0() {
        this.fdmP9GD = 0;
    }

    public void uYRSwDm(wtq3v5k.VVpVRy vVpVRy, Bitmap bitmap) {
        this.njNibPNp.aXYSYCVY.mTWLV(vVpVRy, bitmap);
    }

    public void yxejkub(int i10) {
        if (i10 <= 0 && i10 != -1 && i10 != 0) {
            throw new IllegalArgumentException("Loop count must be greater than 0, or equal to LOOP_FOREVER, or equal to LOOP_INTRINSIC");
        }
        if (i10 != 0) {
            this.vskcqLTQ = i10;
        } else {
            int iRjljd6i = this.njNibPNp.aXYSYCVY.rjljd6i();
            this.vskcqLTQ = iRjljd6i != 0 ? iRjljd6i : -1;
        }
    }

    public final Rect zDWsfFRp() {
        if (this.i2VlO == null) {
            this.i2VlO = new Rect();
        }
        return this.i2VlO;
    }

    public boolean zPJpxWz() {
        return this.zYD7SXW6;
    }

    public Lx1jI(MY3jR mY3jR) {
        this.vskcqLTQ = -1;
        this.xINpNt2d = true;
        this.njNibPNp = (MY3jR) wjvz9nzo.Lx1jI.zDWsfFRp(mY3jR);
        yxejkub(0);
    }
}
