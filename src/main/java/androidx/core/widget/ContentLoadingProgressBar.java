package androidx.core.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class ContentLoadingProgressBar extends ProgressBar {
    public final Runnable fdmP9GD;
    public boolean gmzPK;
    public long njNibPNp;
    public boolean vo5p9AUA;
    public final Runnable xINpNt2d;
    public boolean zYD7SXW6;

    public ContentLoadingProgressBar(Context context) {
        this(context, null);
    }

    public static /* synthetic */ void aXYSYCVY(ContentLoadingProgressBar contentLoadingProgressBar) {
        contentLoadingProgressBar.vo5p9AUA = false;
        contentLoadingProgressBar.njNibPNp = -1L;
        contentLoadingProgressBar.setVisibility(8);
    }

    public static /* synthetic */ void eszJ2B0a(ContentLoadingProgressBar contentLoadingProgressBar) {
        contentLoadingProgressBar.gmzPK = false;
        if (contentLoadingProgressBar.zYD7SXW6) {
            return;
        }
        contentLoadingProgressBar.njNibPNp = System.currentTimeMillis();
        contentLoadingProgressBar.setVisibility(0);
    }

    public final void eLbhX59K() {
        removeCallbacks(this.xINpNt2d);
        removeCallbacks(this.fdmP9GD);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        eLbhX59K();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        eLbhX59K();
    }

    public ContentLoadingProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.njNibPNp = -1L;
        this.vo5p9AUA = false;
        this.gmzPK = false;
        this.zYD7SXW6 = false;
        this.xINpNt2d = new Runnable() { // from class: androidx.core.widget.LNd998w
            @Override // java.lang.Runnable
            public final void run() {
                ContentLoadingProgressBar.aXYSYCVY(this.njNibPNp);
            }
        };
        this.fdmP9GD = new Runnable() { // from class: androidx.core.widget.N1vNRFSd
            @Override // java.lang.Runnable
            public final void run() {
                ContentLoadingProgressBar.eszJ2B0a(this.njNibPNp);
            }
        };
    }
}
