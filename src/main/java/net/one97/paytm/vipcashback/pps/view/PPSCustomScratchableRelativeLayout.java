package net.one97.paytm.vipcashback.pps.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.jackpocket.scratchoff.views.ScratchableRelativeLayout;
import net.one97.storefront.utils.SFConstants;
import p497q7.ZQB7k;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class PPSCustomScratchableRelativeLayout extends ScratchableRelativeLayout {
    public boolean fdmP9GD;
    public long gmzPK;
    public long vo5p9AUA;
    public boolean xINpNt2d;
    public int zYD7SXW6;

    public PPSCustomScratchableRelativeLayout(Context context) {
        super(context);
        this.zYD7SXW6 = 0;
        this.xINpNt2d = true;
        this.fdmP9GD = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.vo5p9AUA = ZQB7k.eszJ2B0a.ivfTYNl();
            getParent().requestDisallowInterceptTouchEvent(this.xINpNt2d);
        } else if (actionMasked == 1) {
            this.zYD7SXW6++;
            long jIvfTYNl = this.gmzPK + (ZQB7k.eszJ2B0a.ivfTYNl() - this.vo5p9AUA);
            this.gmzPK = jIvfTYNl;
            if (jIvfTYNl >= SFConstants.SF_INFO_BAR_SWITCHING_DELAY && this.zYD7SXW6 > 2) {
                aXYSYCVY();
            }
            getParent().requestDisallowInterceptTouchEvent(false);
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
        } else if ((ZQB7k.eszJ2B0a.ivfTYNl() - this.vo5p9AUA) + this.gmzPK >= 2000) {
            aXYSYCVY();
        }
        try {
            return super.dispatchTouchEvent(motionEvent);
        } catch (Exception unused) {
            return false;
        }
    }

    public void eLbhX59K() {
        this.xINpNt2d = false;
    }

    @Override // android.view.View
    public Bitmap getDrawingCache(boolean z10) {
        Bitmap drawingCache = super.getDrawingCache(z10);
        return (drawingCache == null || drawingCache.getWidth() <= 0 || drawingCache.getHeight() <= 0) ? Bitmap.createBitmap(100, 100, Bitmap.Config.ALPHA_8) : drawingCache;
    }

    public PPSCustomScratchableRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.zYD7SXW6 = 0;
        this.xINpNt2d = true;
        this.fdmP9GD = false;
    }

    public PPSCustomScratchableRelativeLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.zYD7SXW6 = 0;
        this.xINpNt2d = true;
        this.fdmP9GD = false;
    }

    public final void aXYSYCVY() {
    }
}
