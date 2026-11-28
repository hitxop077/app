package androidx.appcompat.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class ZTkvew3 {
    public final View aXYSYCVY;
    public final int[] dUI84;
    public final TextView eLbhX59K;
    public final Context eszJ2B0a;
    public final Rect ivfTYNl;
    public final int[] osx7Pl0E;
    public final WindowManager.LayoutParams zDWsfFRp;

    public ZTkvew3(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.zDWsfFRp = layoutParams;
        this.ivfTYNl = new Rect();
        this.osx7Pl0E = new int[2];
        this.dUI84 = new int[2];
        this.eszJ2B0a = context;
        View viewInflate = LayoutInflater.from(context).inflate(phbrmr.W7Cnq5.abc_tooltip, (ViewGroup) null);
        this.aXYSYCVY = viewInflate;
        this.eLbhX59K = (TextView) viewInflate.findViewById(phbrmr.XbU7b.message);
        layoutParams.setTitle(getClass().getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = phbrmr.HicDZW.Animation_AppCompat_Tooltip;
        layoutParams.flags = 24;
    }

    public static View aXYSYCVY(View view) {
        View rootView = view.getRootView();
        ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
        if (!(layoutParams instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams).type != 2) {
            for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
                if (context instanceof Activity) {
                    return ((Activity) context).getWindow().getDecorView();
                }
            }
        }
        return rootView;
    }

    public void eLbhX59K() {
        if (zDWsfFRp()) {
            ((WindowManager) this.eszJ2B0a.getSystemService("window")).removeView(this.aXYSYCVY);
        }
    }

    public final void eszJ2B0a(View view, int i10, int i11, boolean z10, WindowManager.LayoutParams layoutParams) {
        int height;
        int i12;
        layoutParams.token = view.getApplicationWindowToken();
        int dimensionPixelOffset = this.eszJ2B0a.getResources().getDimensionPixelOffset(phbrmr.LNd998w.tooltip_precise_anchor_threshold);
        if (view.getWidth() < dimensionPixelOffset) {
            i10 = view.getWidth() / 2;
        }
        if (view.getHeight() >= dimensionPixelOffset) {
            int dimensionPixelOffset2 = this.eszJ2B0a.getResources().getDimensionPixelOffset(phbrmr.LNd998w.tooltip_precise_anchor_extra_offset);
            height = i11 + dimensionPixelOffset2;
            i12 = i11 - dimensionPixelOffset2;
        } else {
            height = view.getHeight();
            i12 = 0;
        }
        layoutParams.gravity = 49;
        int dimensionPixelOffset3 = this.eszJ2B0a.getResources().getDimensionPixelOffset(z10 ? phbrmr.LNd998w.tooltip_y_offset_touch : phbrmr.LNd998w.tooltip_y_offset_non_touch);
        View viewAXYSYCVY = aXYSYCVY(view);
        if (viewAXYSYCVY == null) {
            return;
        }
        viewAXYSYCVY.getWindowVisibleDisplayFrame(this.ivfTYNl);
        Rect rect = this.ivfTYNl;
        if (rect.left < 0 && rect.top < 0) {
            Resources resources = this.eszJ2B0a.getResources();
            int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            this.ivfTYNl.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        viewAXYSYCVY.getLocationOnScreen(this.dUI84);
        view.getLocationOnScreen(this.osx7Pl0E);
        int[] iArr = this.osx7Pl0E;
        int i13 = iArr[0];
        int[] iArr2 = this.dUI84;
        int i14 = i13 - iArr2[0];
        iArr[0] = i14;
        iArr[1] = iArr[1] - iArr2[1];
        layoutParams.x = (i14 + i10) - (viewAXYSYCVY.getWidth() / 2);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.aXYSYCVY.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        int measuredHeight = this.aXYSYCVY.getMeasuredHeight();
        int i15 = this.osx7Pl0E[1];
        int i16 = ((i12 + i15) - dimensionPixelOffset3) - measuredHeight;
        int i17 = i15 + height + dimensionPixelOffset3;
        if (z10) {
            if (i16 >= 0) {
                layoutParams.y = i16;
                return;
            } else {
                layoutParams.y = i17;
                return;
            }
        }
        if (measuredHeight + i17 <= this.ivfTYNl.height()) {
            layoutParams.y = i17;
        } else {
            layoutParams.y = i16;
        }
    }

    public void ivfTYNl(View view, int i10, int i11, boolean z10, CharSequence charSequence) {
        if (zDWsfFRp()) {
            eLbhX59K();
        }
        this.eLbhX59K.setText(charSequence);
        eszJ2B0a(view, i10, i11, z10, this.zDWsfFRp);
        ((WindowManager) this.eszJ2B0a.getSystemService("window")).addView(this.aXYSYCVY, this.zDWsfFRp);
    }

    public boolean zDWsfFRp() {
        return this.aXYSYCVY.getParent() != null;
    }
}
