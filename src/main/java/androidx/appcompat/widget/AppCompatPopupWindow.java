package androidx.appcompat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
class AppCompatPopupWindow extends PopupWindow {
    public static final boolean aXYSYCVY = false;
    public boolean eszJ2B0a;

    public AppCompatPopupWindow(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        eszJ2B0a(context, attributeSet, i10, 0);
    }

    public final void aXYSYCVY(boolean z10) {
        if (aXYSYCVY) {
            this.eszJ2B0a = z10;
        } else {
            androidx.core.widget.JQAVH.eszJ2B0a(this, z10);
        }
    }

    public final void eszJ2B0a(Context context, AttributeSet attributeSet, int i10, int i11) {
        UvR31Td uvR31TdBsO5Vo = UvR31Td.bsO5Vo(context, attributeSet, phbrmr.JQAVH.PopupWindow, i10, i11);
        int i12 = phbrmr.JQAVH.PopupWindow_overlapAnchor;
        if (uvR31TdBsO5Vo.rtsRj(i12)) {
            aXYSYCVY(uvR31TdBsO5Vo.eszJ2B0a(i12, false));
        }
        setBackgroundDrawable(uvR31TdBsO5Vo.dUI84(phbrmr.JQAVH.PopupWindow_android_popupBackground));
        uvR31TdBsO5Vo.c1pvtY();
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i10, int i11) {
        if (aXYSYCVY && this.eszJ2B0a) {
            i11 -= view.getHeight();
        }
        super.showAsDropDown(view, i10, i11);
    }

    @Override // android.widget.PopupWindow
    public void update(View view, int i10, int i11, int i12, int i13) {
        if (aXYSYCVY && this.eszJ2B0a) {
            i11 -= view.getHeight();
        }
        super.update(view, i10, i11, i12, i13);
    }

    public AppCompatPopupWindow(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        eszJ2B0a(context, attributeSet, i10, i11);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i10, int i11, int i12) {
        if (aXYSYCVY && this.eszJ2B0a) {
            i11 -= view.getHeight();
        }
        super.showAsDropDown(view, i10, i11, i12);
    }
}
