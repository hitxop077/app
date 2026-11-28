package androidx.appcompat.widget;

import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.B7egvu;
import androidx.core.view.Q5YIo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class ECK8f implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {
    public static ECK8f ca3iT;
    public static ECK8f zigsCJW;
    public boolean dNE3s;
    public int fdmP9GD;
    public final int gmzPK;
    public boolean i2VlO;
    public final View njNibPNp;
    public ZTkvew3 pz7TsV;
    public final CharSequence vo5p9AUA;
    public int vskcqLTQ;
    public final Runnable zYD7SXW6 = new Runnable() { // from class: androidx.appcompat.widget.FsJiNjAN
        @Override // java.lang.Runnable
        public final void run() {
            this.njNibPNp.oZ7qYn(false);
        }
    };
    public final Runnable xINpNt2d = new Runnable() { // from class: androidx.appcompat.widget.Kuh1mAB7
        @Override // java.lang.Runnable
        public final void run() {
            this.njNibPNp.zDWsfFRp();
        }
    };

    public ECK8f(View view, CharSequence charSequence) {
        this.njNibPNp = view;
        this.vo5p9AUA = charSequence;
        this.gmzPK = Q5YIo.dUI84(ViewConfiguration.get(view.getContext()));
        eLbhX59K();
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    public static void dUI84(View view, CharSequence charSequence) {
        ECK8f eCK8f = zigsCJW;
        if (eCK8f != null && eCK8f.njNibPNp == view) {
            osx7Pl0E(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new ECK8f(view, charSequence);
            return;
        }
        ECK8f eCK8f2 = ca3iT;
        if (eCK8f2 != null && eCK8f2.njNibPNp == view) {
            eCK8f2.zDWsfFRp();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    public static void osx7Pl0E(ECK8f eCK8f) {
        ECK8f eCK8f2 = zigsCJW;
        if (eCK8f2 != null) {
            eCK8f2.aXYSYCVY();
        }
        zigsCJW = eCK8f;
        if (eCK8f != null) {
            eCK8f.ivfTYNl();
        }
    }

    public final void aXYSYCVY() {
        this.njNibPNp.removeCallbacks(this.zYD7SXW6);
    }

    public final void eLbhX59K() {
        this.i2VlO = true;
    }

    public final void ivfTYNl() {
        this.njNibPNp.postDelayed(this.zYD7SXW6, ViewConfiguration.getLongPressTimeout());
    }

    public void oZ7qYn(boolean z10) {
        long longPressTimeout;
        long j10;
        long j11;
        if (this.njNibPNp.isAttachedToWindow()) {
            osx7Pl0E(null);
            ECK8f eCK8f = ca3iT;
            if (eCK8f != null) {
                eCK8f.zDWsfFRp();
            }
            ca3iT = this;
            this.dNE3s = z10;
            ZTkvew3 zTkvew3 = new ZTkvew3(this.njNibPNp.getContext());
            this.pz7TsV = zTkvew3;
            zTkvew3.ivfTYNl(this.njNibPNp, this.fdmP9GD, this.vskcqLTQ, this.dNE3s, this.vo5p9AUA);
            this.njNibPNp.addOnAttachStateChangeListener(this);
            if (this.dNE3s) {
                j11 = 2500;
            } else {
                if ((B7egvu.ydGaB1bU(this.njNibPNp) & 1) == 1) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j10 = p497q7.SFMiYa.ANIM_VIEWPAGER_DELAY;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j10 = 15000;
                }
                j11 = j10 - longPressTimeout;
            }
            this.njNibPNp.removeCallbacks(this.xINpNt2d);
            this.njNibPNp.postDelayed(this.xINpNt2d, j11);
        }
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.pz7TsV != null && this.dNE3s) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.njNibPNp.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                eLbhX59K();
                zDWsfFRp();
            }
        } else if (this.njNibPNp.isEnabled() && this.pz7TsV == null && rjljd6i(motionEvent)) {
            osx7Pl0E(this);
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.fdmP9GD = view.getWidth() / 2;
        this.vskcqLTQ = view.getHeight() / 2;
        oZ7qYn(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        zDWsfFRp();
    }

    public final boolean rjljd6i(MotionEvent motionEvent) {
        int x10 = (int) motionEvent.getX();
        int y10 = (int) motionEvent.getY();
        if (!this.i2VlO && Math.abs(x10 - this.fdmP9GD) <= this.gmzPK && Math.abs(y10 - this.vskcqLTQ) <= this.gmzPK) {
            return false;
        }
        this.fdmP9GD = x10;
        this.vskcqLTQ = y10;
        this.i2VlO = false;
        return true;
    }

    public void zDWsfFRp() {
        if (ca3iT == this) {
            ca3iT = null;
            ZTkvew3 zTkvew3 = this.pz7TsV;
            if (zTkvew3 != null) {
                zTkvew3.eLbhX59K();
                this.pz7TsV = null;
                eLbhX59K();
                this.njNibPNp.removeOnAttachStateChangeListener(this);
            }
        }
        if (zigsCJW == this) {
            osx7Pl0E(null);
        }
        this.njNibPNp.removeCallbacks(this.xINpNt2d);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }
}
