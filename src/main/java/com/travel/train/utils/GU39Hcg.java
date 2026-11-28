package com.travel.train.utils;

import android.R;
import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.util.HashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class GU39Hcg implements ViewTreeObserver.OnGlobalLayoutListener {
    public static HashMap xINpNt2d = new HashMap();
    public Boolean gmzPK = null;
    public MY3jR njNibPNp;
    public View vo5p9AUA;
    public float zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eszJ2B0a(boolean z10);
    }

    public GU39Hcg(Activity activity, MY3jR mY3jR) {
        this.njNibPNp = mY3jR;
        View childAt = ((ViewGroup) activity.findViewById(R.id.content)).getChildAt(0);
        this.vo5p9AUA = childAt;
        childAt.getViewTreeObserver().addOnGlobalLayoutListener(this);
        this.zYD7SXW6 = activity.getResources().getDisplayMetrics().density;
    }

    public static void aXYSYCVY(MY3jR mY3jR) {
        if (xINpNt2d.containsKey(mY3jR)) {
            ((GU39Hcg) xINpNt2d.get(mY3jR)).eLbhX59K();
            xINpNt2d.remove(mY3jR);
        }
    }

    public static void eszJ2B0a(Activity activity, MY3jR mY3jR) {
        aXYSYCVY(mY3jR);
        xINpNt2d.put(mY3jR, new GU39Hcg(activity, mY3jR));
    }

    public final void eLbhX59K() {
        this.njNibPNp = null;
        this.vo5p9AUA.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        Rect rect = new Rect();
        this.vo5p9AUA.getWindowVisibleDisplayFrame(rect);
        boolean z10 = ((float) (this.vo5p9AUA.getRootView().getHeight() - (rect.bottom - rect.top))) / this.zYD7SXW6 > 200.0f;
        if (this.njNibPNp != null) {
            Boolean bool = this.gmzPK;
            if (bool == null || z10 != bool.booleanValue()) {
                this.gmzPK = Boolean.valueOf(z10);
                this.njNibPNp.eszJ2B0a(z10);
            }
        }
    }
}
