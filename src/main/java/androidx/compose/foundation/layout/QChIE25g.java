package androidx.compose.foundation.layout;

import android.os.Build;
import android.view.View;
import androidx.core.view.HTDmd;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class QChIE25g extends androidx.core.view.FjjWA4N.AAnYcst implements Runnable, androidx.core.view.RNKsLmd, View.OnAttachStateChangeListener {
    public HTDmd fdmP9GD;
    public final CpUzy gmzPK;
    public boolean xINpNt2d;
    public boolean zYD7SXW6;

    public QChIE25g(CpUzy cpUzy) {
        super(!cpUzy.eLbhX59K() ? 1 : 0);
        this.gmzPK = cpUzy;
    }

    @Override // androidx.core.view.FjjWA4N.AAnYcst
    public void aXYSYCVY(androidx.core.view.FjjWA4N fjjWA4N) {
        this.zYD7SXW6 = false;
        this.xINpNt2d = false;
        HTDmd hTDmd = this.fdmP9GD;
        if (fjjWA4N.aXYSYCVY() != 0 && hTDmd != null) {
            this.gmzPK.uTIfLNK0(hTDmd);
            this.gmzPK.uYRSwDm(hTDmd);
            CpUzy.q1ORKN(this.gmzPK, hTDmd, 0, 2, null);
        }
        this.fdmP9GD = null;
        super.aXYSYCVY(fjjWA4N);
    }

    @Override // androidx.core.view.FjjWA4N.AAnYcst
    public void eLbhX59K(androidx.core.view.FjjWA4N fjjWA4N) {
        this.zYD7SXW6 = true;
        this.xINpNt2d = true;
        super.eLbhX59K(fjjWA4N);
    }

    @Override // androidx.core.view.FjjWA4N.AAnYcst
    public androidx.core.view.FjjWA4N.MY3jR ivfTYNl(androidx.core.view.FjjWA4N fjjWA4N, androidx.core.view.FjjWA4N.MY3jR mY3jR) {
        this.zYD7SXW6 = false;
        return super.ivfTYNl(fjjWA4N, mY3jR);
    }

    @Override // androidx.core.view.RNKsLmd
    public HTDmd onApplyWindowInsets(View view, HTDmd hTDmd) {
        this.fdmP9GD = hTDmd;
        this.gmzPK.uYRSwDm(hTDmd);
        if (this.zYD7SXW6) {
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
            }
        } else if (!this.xINpNt2d) {
            this.gmzPK.uTIfLNK0(hTDmd);
            CpUzy.q1ORKN(this.gmzPK, hTDmd, 0, 2, null);
        }
        return this.gmzPK.eLbhX59K() ? HTDmd.aXYSYCVY : hTDmd;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        view.requestApplyInsets();
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.zYD7SXW6) {
            this.zYD7SXW6 = false;
            this.xINpNt2d = false;
            HTDmd hTDmd = this.fdmP9GD;
            if (hTDmd != null) {
                this.gmzPK.uTIfLNK0(hTDmd);
                CpUzy.q1ORKN(this.gmzPK, hTDmd, 0, 2, null);
                this.fdmP9GD = null;
            }
        }
    }

    @Override // androidx.core.view.FjjWA4N.AAnYcst
    public HTDmd zDWsfFRp(HTDmd hTDmd, List list) {
        CpUzy.q1ORKN(this.gmzPK, hTDmd, 0, 2, null);
        return this.gmzPK.eLbhX59K() ? HTDmd.aXYSYCVY : hTDmd;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
    }
}
