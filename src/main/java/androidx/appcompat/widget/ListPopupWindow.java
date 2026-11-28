package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class ListPopupWindow implements w21gkqr.XbU7b {
    public static Method gWHlGdCk;
    public static Method rNBr2J6;
    public final HicDZW aunfN;
    public boolean bBHqyf;
    public final W7Cnq5 c7YX1WU9;
    public int cOkM2;
    public int ca3iT;
    public boolean dNE3s;
    public final Handler egwiL;
    public int fdmP9GD;
    public IMpOqqn gmzPK;
    public AdapterView.OnItemSelectedListener gzG2nSGx;
    public final Rect hPPIn;
    public boolean i2VlO;
    public Runnable jac3rpKK;
    public Drawable kEFka3;
    public DataSetObserver lw3QOa;
    public final GU39Hcg lxTJQA;
    public AdapterView.OnItemClickListener nhkrxQ;
    public Context njNibPNp;
    public int pz7TsV;
    public View qLTwSRg;
    public View sRtu3PUY;
    public Rect tEbMphw;
    public PopupWindow tsE7SX;
    public final N1vNRFSd unpHX;
    public ListAdapter vo5p9AUA;
    public int vskcqLTQ;
    public boolean vzUOf;
    public int xINpNt2d;
    public boolean xnFvJEz;
    public int ytgMq;
    public int zYD7SXW6;
    public boolean zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg implements View.OnTouchListener {
        public GU39Hcg() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x10 = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = ListPopupWindow.this.tsE7SX) != null && popupWindow.isShowing() && x10 >= 0 && x10 < ListPopupWindow.this.tsE7SX.getWidth() && y10 >= 0 && y10 < ListPopupWindow.this.tsE7SX.getHeight()) {
                ListPopupWindow listPopupWindow = ListPopupWindow.this;
                listPopupWindow.egwiL.postDelayed(listPopupWindow.aunfN, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            ListPopupWindow listPopupWindow2 = ListPopupWindow.this;
            listPopupWindow2.egwiL.removeCallbacks(listPopupWindow2.aunfN);
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class HicDZW implements Runnable {
        public HicDZW() {
        }

        @Override // java.lang.Runnable
        public void run() {
            IMpOqqn iMpOqqn = ListPopupWindow.this.gmzPK;
            if (iMpOqqn == null || !iMpOqqn.isAttachedToWindow() || ListPopupWindow.this.gmzPK.getCount() <= ListPopupWindow.this.gmzPK.getChildCount()) {
                return;
            }
            int childCount = ListPopupWindow.this.gmzPK.getChildCount();
            ListPopupWindow listPopupWindow = ListPopupWindow.this;
            if (childCount <= listPopupWindow.cOkM2) {
                listPopupWindow.tsE7SX.setInputMethodMode(2);
                ListPopupWindow.this.show();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w {
        public static void aXYSYCVY(PopupWindow popupWindow, boolean z10) {
            popupWindow.setIsClippedToScreen(z10);
        }

        public static void eszJ2B0a(PopupWindow popupWindow, Rect rect) {
            popupWindow.setEpicenterBounds(rect);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public MY3jR() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View viewRtsRj = ListPopupWindow.this.rtsRj();
            if (viewRtsRj == null || viewRtsRj.getWindowToken() == null) {
                return;
            }
            ListPopupWindow.this.show();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements Runnable {
        public N1vNRFSd() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ListPopupWindow.this.rJCQt16();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
        public static int eszJ2B0a(PopupWindow popupWindow, View view, int i10, boolean z10) {
            return popupWindow.getMaxAvailableHeight(view, i10, z10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b extends DataSetObserver {
        public XbU7b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (ListPopupWindow.this.aXYSYCVY()) {
                ListPopupWindow.this.show();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ListPopupWindow.this.dismiss();
        }
    }

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                rNBr2J6 = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
            }
            try {
                gWHlGdCk = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
            }
        }
    }

    public ListPopupWindow(Context context) {
        this(context, null, phbrmr.MY3jR.listPopupWindowStyle);
    }

    public void aNB31q(int i10) {
        this.ytgMq = i10;
    }

    @Override // w21gkqr.XbU7b
    public boolean aXYSYCVY() {
        return this.tsE7SX.isShowing();
    }

    public long bsO5Vo() {
        if (aXYSYCVY()) {
            return this.gmzPK.getSelectedItemId();
        }
        return Long.MIN_VALUE;
    }

    public View c1pvtY() {
        if (aXYSYCVY()) {
            return this.gmzPK.getSelectedView();
        }
        return null;
    }

    public void ceTXybVl(boolean z10) {
        this.vzUOf = z10;
        this.tsE7SX.setFocusable(z10);
    }

    public void d3penA(PopupWindow.OnDismissListener onDismissListener) {
        this.tsE7SX.setOnDismissListener(onDismissListener);
    }

    @Override // w21gkqr.XbU7b
    public void dismiss() {
        this.tsE7SX.dismiss();
        nyeBEo();
        this.tsE7SX.setContentView(null);
        this.gmzPK = null;
        this.egwiL.removeCallbacks(this.aunfN);
    }

    public int eImdmIyv() {
        return this.xINpNt2d;
    }

    public boolean eTQUrp() {
        return this.vzUOf;
    }

    public void egsKh(int i10) {
        this.tsE7SX.setInputMethodMode(i10);
    }

    public void eszJ2B0a(Drawable drawable) {
        this.tsE7SX.setBackgroundDrawable(drawable);
    }

    public void f4bPf(AdapterView.OnItemClickListener onItemClickListener) {
        this.nhkrxQ = onItemClickListener;
    }

    public void fIz14cTt(int i10) {
        IMpOqqn iMpOqqn = this.gmzPK;
        if (!aXYSYCVY() || iMpOqqn == null) {
            return;
        }
        iMpOqqn.setListSelectionHidden(false);
        iMpOqqn.setSelection(i10);
        if (iMpOqqn.getChoiceMode() != 0) {
            iMpOqqn.setItemChecked(i10, true);
        }
    }

    public void fk0tr(int i10) {
        this.ca3iT = i10;
    }

    public void gA0EO(int i10) {
        Drawable background = this.tsE7SX.getBackground();
        if (background == null) {
            sVizei(i10);
            return;
        }
        background.getPadding(this.hPPIn);
        Rect rect = this.hPPIn;
        this.xINpNt2d = rect.left + rect.right + i10;
    }

    public void ivfTYNl(int i10) {
        this.vskcqLTQ = i10;
        this.dNE3s = true;
    }

    public IMpOqqn jAM6dcNA(Context context, boolean z10) {
        return new IMpOqqn(context, z10);
    }

    public void jdF33N(int i10) {
        this.tsE7SX.setAnimationStyle(i10);
    }

    public boolean mK94T() {
        return this.tsE7SX.getInputMethodMode() == 2;
    }

    public final int mTWLV() {
        int measuredHeight;
        int i10;
        int iMakeMeasureSpec;
        View view;
        int i11;
        if (this.gmzPK == null) {
            Context context = this.njNibPNp;
            this.jac3rpKK = new MY3jR();
            IMpOqqn iMpOqqnJAM6dcNA = jAM6dcNA(context, !this.vzUOf);
            this.gmzPK = iMpOqqnJAM6dcNA;
            Drawable drawable = this.kEFka3;
            if (drawable != null) {
                iMpOqqnJAM6dcNA.setSelector(drawable);
            }
            this.gmzPK.setAdapter(this.vo5p9AUA);
            this.gmzPK.setOnItemClickListener(this.nhkrxQ);
            this.gmzPK.setFocusable(true);
            this.gmzPK.setFocusableInTouchMode(true);
            this.gmzPK.setOnItemSelectedListener(new AAnYcst());
            this.gmzPK.setOnScrollListener(this.c7YX1WU9);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.gzG2nSGx;
            if (onItemSelectedListener != null) {
                this.gmzPK.setOnItemSelectedListener(onItemSelectedListener);
            }
            IMpOqqn iMpOqqn = this.gmzPK;
            View view2 = this.sRtu3PUY;
            if (view2 != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i12 = this.ytgMq;
                if (i12 == 0) {
                    linearLayout.addView(view2);
                    linearLayout.addView(iMpOqqn, layoutParams);
                } else if (i12 == 1) {
                    linearLayout.addView(iMpOqqn, layoutParams);
                    linearLayout.addView(view2);
                }
                int i13 = this.xINpNt2d;
                if (i13 >= 0) {
                    i11 = Integer.MIN_VALUE;
                } else {
                    i13 = 0;
                    i11 = 0;
                }
                view2.measure(View.MeasureSpec.makeMeasureSpec(i13, i11), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                measuredHeight = view2.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                view = linearLayout;
            } else {
                measuredHeight = 0;
                view = iMpOqqn;
            }
            this.tsE7SX.setContentView(view);
        } else {
            View view3 = this.sRtu3PUY;
            if (view3 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view3.getLayoutParams();
                measuredHeight = view3.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                measuredHeight = 0;
            }
        }
        Drawable background = this.tsE7SX.getBackground();
        if (background != null) {
            background.getPadding(this.hPPIn);
            Rect rect = this.hPPIn;
            int i14 = rect.top;
            i10 = rect.bottom + i14;
            if (!this.dNE3s) {
                this.vskcqLTQ = -i14;
            }
        } else {
            this.hPPIn.setEmpty();
            i10 = 0;
        }
        int iOyaOvpOs = oyaOvpOs(rtsRj(), this.vskcqLTQ, this.tsE7SX.getInputMethodMode() == 2);
        if (this.bBHqyf || this.zYD7SXW6 == -1) {
            return iOyaOvpOs + i10;
        }
        int i15 = this.xINpNt2d;
        if (i15 == -2) {
            int i16 = this.njNibPNp.getResources().getDisplayMetrics().widthPixels;
            Rect rect2 = this.hPPIn;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16 - (rect2.left + rect2.right), Integer.MIN_VALUE);
        } else if (i15 != -1) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
        } else {
            int i17 = this.njNibPNp.getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = this.hPPIn;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i17 - (rect3.left + rect3.right), 1073741824);
        }
        int iZDWsfFRp = this.gmzPK.zDWsfFRp(iMakeMeasureSpec, 0, -1, iOyaOvpOs - measuredHeight, -1);
        if (iZDWsfFRp > 0) {
            measuredHeight += i10 + this.gmzPK.getPaddingTop() + this.gmzPK.getPaddingBottom();
        }
        return iZDWsfFRp + measuredHeight;
    }

    public void myMyVU(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.gzG2nSGx = onItemSelectedListener;
    }

    public Object n84TFkA9() {
        if (aXYSYCVY()) {
            return this.gmzPK.getSelectedItem();
        }
        return null;
    }

    public final void nyeBEo() {
        View view = this.sRtu3PUY;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.sRtu3PUY);
            }
        }
    }

    public int oZ7qYn() {
        if (this.dNE3s) {
            return this.vskcqLTQ;
        }
        return 0;
    }

    public final int oyaOvpOs(View view, int i10, boolean z10) {
        return RFQ3AA8.eszJ2B0a(this.tsE7SX, view, i10, z10);
    }

    public void q1ORKN(int i10) {
        this.fdmP9GD = i10;
    }

    public int qLLw0g() {
        return this.fdmP9GD;
    }

    public void rJCQt16() {
        IMpOqqn iMpOqqn = this.gmzPK;
        if (iMpOqqn != null) {
            iMpOqqn.setListSelectionHidden(true);
            iMpOqqn.requestLayout();
        }
    }

    public View rtsRj() {
        return this.qLTwSRg;
    }

    public int sMxPLer() {
        if (aXYSYCVY()) {
            return this.gmzPK.getSelectedItemPosition();
        }
        return -1;
    }

    public void sVizei(int i10) {
        this.xINpNt2d = i10;
    }

    public void sgXstV(boolean z10) {
        this.zigsCJW = true;
        this.i2VlO = z10;
    }

    @Override // w21gkqr.XbU7b
    public void show() {
        int iMTWLV = mTWLV();
        boolean zMK94T = mK94T();
        androidx.core.widget.JQAVH.aXYSYCVY(this.tsE7SX, this.pz7TsV);
        if (this.tsE7SX.isShowing()) {
            if (rtsRj().isAttachedToWindow()) {
                int width = this.xINpNt2d;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = rtsRj().getWidth();
                }
                int i10 = this.zYD7SXW6;
                if (i10 == -1) {
                    if (!zMK94T) {
                        iMTWLV = -1;
                    }
                    if (zMK94T) {
                        this.tsE7SX.setWidth(this.xINpNt2d == -1 ? -1 : 0);
                        this.tsE7SX.setHeight(0);
                    } else {
                        this.tsE7SX.setWidth(this.xINpNt2d == -1 ? -1 : 0);
                        this.tsE7SX.setHeight(-1);
                    }
                } else if (i10 != -2) {
                    iMTWLV = i10;
                }
                this.tsE7SX.setOutsideTouchable((this.xnFvJEz || this.bBHqyf) ? false : true);
                this.tsE7SX.update(rtsRj(), this.fdmP9GD, this.vskcqLTQ, width < 0 ? -1 : width, iMTWLV < 0 ? -1 : iMTWLV);
                return;
            }
            return;
        }
        int width2 = this.xINpNt2d;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = rtsRj().getWidth();
        }
        int i11 = this.zYD7SXW6;
        if (i11 == -1) {
            iMTWLV = -1;
        } else if (i11 != -2) {
            iMTWLV = i11;
        }
        this.tsE7SX.setWidth(width2);
        this.tsE7SX.setHeight(iMTWLV);
        ydGaB1bU(true);
        this.tsE7SX.setOutsideTouchable((this.xnFvJEz || this.bBHqyf) ? false : true);
        this.tsE7SX.setTouchInterceptor(this.lxTJQA);
        if (this.zigsCJW) {
            androidx.core.widget.JQAVH.eszJ2B0a(this.tsE7SX, this.i2VlO);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = gWHlGdCk;
            if (method != null) {
                try {
                    method.invoke(this.tsE7SX, this.tEbMphw);
                } catch (Exception unused) {
                }
            }
        } else {
            LNd998w.eszJ2B0a(this.tsE7SX, this.tEbMphw);
        }
        androidx.core.widget.JQAVH.eLbhX59K(this.tsE7SX, rtsRj(), this.fdmP9GD, this.vskcqLTQ, this.ca3iT);
        this.gmzPK.setSelection(-1);
        if (!this.vzUOf || this.gmzPK.isInTouchMode()) {
            rJCQt16();
        }
        if (this.vzUOf) {
            return;
        }
        this.egwiL.post(this.unpHX);
    }

    public void wtGiK9b(View view) {
        this.qLTwSRg = view;
    }

    public final void ydGaB1bU(boolean z10) {
        if (Build.VERSION.SDK_INT > 28) {
            LNd998w.aXYSYCVY(this.tsE7SX, z10);
            return;
        }
        Method method = rNBr2J6;
        if (method != null) {
            try {
                method.invoke(this.tsE7SX, Boolean.valueOf(z10));
            } catch (Exception unused) {
            }
        }
    }

    public void yxejkub(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.lw3QOa;
        if (dataSetObserver == null) {
            this.lw3QOa = new XbU7b();
        } else {
            ListAdapter listAdapter2 = this.vo5p9AUA;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.vo5p9AUA = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.lw3QOa);
        }
        IMpOqqn iMpOqqn = this.gmzPK;
        if (iMpOqqn != null) {
            iMpOqqn.setAdapter(this.vo5p9AUA);
        }
    }

    public void z3luKc(Rect rect) {
        this.tEbMphw = rect != null ? new Rect(rect) : null;
    }

    public Drawable zDWsfFRp() {
        return this.tsE7SX.getBackground();
    }

    @Override // w21gkqr.XbU7b
    public ListView zPJpxWz() {
        return this.gmzPK;
    }

    public ListPopupWindow(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, phbrmr.MY3jR.listPopupWindowStyle);
    }

    public ListPopupWindow(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public ListPopupWindow(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.zYD7SXW6 = -2;
        this.xINpNt2d = -2;
        this.pz7TsV = 1002;
        this.ca3iT = 0;
        this.bBHqyf = false;
        this.xnFvJEz = false;
        this.cOkM2 = IntCompanionObject.MAX_VALUE;
        this.ytgMq = 0;
        this.aunfN = new HicDZW();
        this.lxTJQA = new GU39Hcg();
        this.c7YX1WU9 = new W7Cnq5();
        this.unpHX = new N1vNRFSd();
        this.hPPIn = new Rect();
        this.njNibPNp = context;
        this.egwiL = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, phbrmr.JQAVH.ListPopupWindow, i10, i11);
        this.fdmP9GD = typedArrayObtainStyledAttributes.getDimensionPixelOffset(phbrmr.JQAVH.ListPopupWindow_android_dropDownHorizontalOffset, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(phbrmr.JQAVH.ListPopupWindow_android_dropDownVerticalOffset, 0);
        this.vskcqLTQ = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.dNE3s = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        AppCompatPopupWindow appCompatPopupWindow = new AppCompatPopupWindow(context, attributeSet, i10, i11);
        this.tsE7SX = appCompatPopupWindow;
        appCompatPopupWindow.setInputMethodMode(1);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements AdapterView.OnItemSelectedListener {
        public AAnYcst() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i10, long j10) {
            IMpOqqn iMpOqqn;
            if (i10 == -1 || (iMpOqqn = ListPopupWindow.this.gmzPK) == null) {
                return;
            }
            iMpOqqn.setListSelectionHidden(false);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 implements AbsListView.OnScrollListener {
        public W7Cnq5() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i10) {
            if (i10 != 1 || ListPopupWindow.this.mK94T() || ListPopupWindow.this.tsE7SX.getContentView() == null) {
                return;
            }
            ListPopupWindow listPopupWindow = ListPopupWindow.this;
            listPopupWindow.egwiL.removeCallbacks(listPopupWindow.aunfN);
            ListPopupWindow.this.aunfN.run();
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i10, int i11, int i12) {
        }
    }
}
