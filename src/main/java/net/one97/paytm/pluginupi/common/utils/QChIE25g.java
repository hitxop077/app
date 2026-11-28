package net.one97.paytm.pluginupi.common.utils;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class QChIE25g implements ViewTreeObserver.OnGlobalLayoutListener {
    public int gmzPK;
    public final View njNibPNp;
    public MY3jR vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eszJ2B0a(boolean z10);
    }

    public QChIE25g(View view, MY3jR mY3jR) {
        this.njNibPNp = view;
        this.vo5p9AUA = mY3jR;
        view.getViewTreeObserver().addOnGlobalLayoutListener(this);
    }

    public void eszJ2B0a() {
        this.njNibPNp.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        this.vo5p9AUA = null;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        Rect rect = new Rect();
        this.njNibPNp.getWindowVisibleDisplayFrame(rect);
        int height = this.njNibPNp.getHeight();
        int i10 = height - rect.bottom;
        if (this.gmzPK == 0) {
            this.gmzPK = height;
            return;
        }
        if (i10 > ((double) height) * 0.15d) {
            MY3jR mY3jR = this.vo5p9AUA;
            if (mY3jR != null) {
                mY3jR.eszJ2B0a(true);
                return;
            }
            return;
        }
        MY3jR mY3jR2 = this.vo5p9AUA;
        if (mY3jR2 != null) {
            mY3jR2.eszJ2B0a(false);
        }
    }
}
