package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.core.view.ROakya;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class IMpOqqn extends ListView {
    public XbU7b bBHqyf;
    public androidx.core.widget.GU39Hcg ca3iT;
    public boolean dNE3s;
    public int fdmP9GD;
    public int gmzPK;
    public boolean i2VlO;
    public final Rect njNibPNp;
    public boolean pz7TsV;
    public int vo5p9AUA;
    public LNd998w vskcqLTQ;
    public int xINpNt2d;
    public int zYD7SXW6;
    public ROakya zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public static Method aXYSYCVY;
        public static Method eLbhX59K;
        public static Method eszJ2B0a;
        public static boolean zDWsfFRp;

        static {
            try {
                Class cls = Integer.TYPE;
                Class cls2 = Boolean.TYPE;
                Class cls3 = Float.TYPE;
                Method declaredMethod = AbsListView.class.getDeclaredMethod("positionSelector", cls, View.class, cls2, cls3, cls3);
                eszJ2B0a = declaredMethod;
                declaredMethod.setAccessible(true);
                Method declaredMethod2 = AdapterView.class.getDeclaredMethod("setSelectedPositionInt", cls);
                aXYSYCVY = declaredMethod2;
                declaredMethod2.setAccessible(true);
                Method declaredMethod3 = AdapterView.class.getDeclaredMethod("setNextSelectedPositionInt", cls);
                eLbhX59K = declaredMethod3;
                declaredMethod3.setAccessible(true);
                zDWsfFRp = true;
            } catch (NoSuchMethodException e10) {
                e10.printStackTrace();
            }
        }

        public static void aXYSYCVY(IMpOqqn iMpOqqn, int i10, View view) {
            try {
                eszJ2B0a.invoke(iMpOqqn, Integer.valueOf(i10), view, Boolean.FALSE, -1, -1);
                aXYSYCVY.invoke(iMpOqqn, Integer.valueOf(i10));
                eLbhX59K.invoke(iMpOqqn, Integer.valueOf(i10));
            } catch (IllegalAccessException e10) {
                e10.printStackTrace();
            } catch (InvocationTargetException e11) {
                e11.printStackTrace();
            }
        }

        public static boolean eszJ2B0a() {
            return zDWsfFRp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w extends c97kw.MY3jR {
        public boolean vo5p9AUA;

        public LNd998w(Drawable drawable) {
            super(drawable);
            this.vo5p9AUA = true;
        }

        public void aXYSYCVY(boolean z10) {
            this.vo5p9AUA = z10;
        }

        @Override // c97kw.MY3jR, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.vo5p9AUA) {
                super.draw(canvas);
            }
        }

        @Override // c97kw.MY3jR, android.graphics.drawable.Drawable
        public void setHotspot(float f10, float f11) {
            if (this.vo5p9AUA) {
                super.setHotspot(f10, f11);
            }
        }

        @Override // c97kw.MY3jR, android.graphics.drawable.Drawable
        public void setHotspotBounds(int i10, int i11, int i12, int i13) {
            if (this.vo5p9AUA) {
                super.setHotspotBounds(i10, i11, i12, i13);
            }
        }

        @Override // c97kw.MY3jR, android.graphics.drawable.Drawable
        public boolean setState(int[] iArr) {
            if (this.vo5p9AUA) {
                return super.setState(iArr);
            }
            return false;
        }

        @Override // c97kw.MY3jR, android.graphics.drawable.Drawable
        public boolean setVisible(boolean z10, boolean z11) {
            if (this.vo5p9AUA) {
                return super.setVisible(z10, z11);
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static void eszJ2B0a(View view, float f10, float f11) {
            view.drawableHotspotChanged(f10, f11);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd {
        public static final Field eszJ2B0a;

        static {
            Field declaredField = null;
            try {
                declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e10) {
                e10.printStackTrace();
            }
            eszJ2B0a = declaredField;
        }

        public static void aXYSYCVY(AbsListView absListView, boolean z10) {
            Field field = eszJ2B0a;
            if (field != null) {
                try {
                    field.set(absListView, Boolean.valueOf(z10));
                } catch (IllegalAccessException e10) {
                    e10.printStackTrace();
                }
            }
        }

        public static boolean eszJ2B0a(AbsListView absListView) {
            Field field = eszJ2B0a;
            if (field == null) {
                return false;
            }
            try {
                return field.getBoolean(absListView);
            } catch (IllegalAccessException e10) {
                e10.printStackTrace();
                return false;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
        public static void aXYSYCVY(AbsListView absListView, boolean z10) {
            absListView.setSelectedChildViewEnabled(z10);
        }

        public static boolean eszJ2B0a(AbsListView absListView) {
            return absListView.isSelectedChildViewEnabled();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b implements Runnable {
        public XbU7b() {
        }

        public void aXYSYCVY() {
            IMpOqqn.this.post(this);
        }

        public void eszJ2B0a() {
            IMpOqqn iMpOqqn = IMpOqqn.this;
            iMpOqqn.bBHqyf = null;
            iMpOqqn.removeCallbacks(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            IMpOqqn iMpOqqn = IMpOqqn.this;
            iMpOqqn.bBHqyf = null;
            iMpOqqn.drawableStateChanged();
        }
    }

    public IMpOqqn(Context context, boolean z10) {
        super(context, null, phbrmr.MY3jR.dropDownListViewStyle);
        this.njNibPNp = new Rect();
        this.vo5p9AUA = 0;
        this.gmzPK = 0;
        this.zYD7SXW6 = 0;
        this.xINpNt2d = 0;
        this.dNE3s = z10;
        setCacheColorHint(0);
    }

    public final void aXYSYCVY(View view, int i10) {
        performItemClick(view, i10, getItemIdAtPosition(i10));
    }

    public final void dUI84(int i10, View view) {
        Drawable selector = getSelector();
        boolean z10 = (selector == null || i10 == -1) ? false : true;
        if (z10) {
            selector.setVisible(false, false);
        }
        osx7Pl0E(i10, view);
        if (z10) {
            Rect rect = this.njNibPNp;
            float fExactCenterX = rect.exactCenterX();
            float fExactCenterY = rect.exactCenterY();
            selector.setVisible(getVisibility() == 0, false);
            kvnq9ju.MY3jR.qLLw0g(selector, fExactCenterX, fExactCenterY);
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        eLbhX59K(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        if (this.bBHqyf != null) {
            return;
        }
        super.drawableStateChanged();
        zPJpxWz(true);
        uYRSwDm();
    }

    public final void eLbhX59K(Canvas canvas) {
        Drawable selector;
        if (this.njNibPNp.isEmpty() || (selector = getSelector()) == null) {
            return;
        }
        selector.setBounds(this.njNibPNp);
        selector.draw(canvas);
    }

    public final void eszJ2B0a() {
        this.i2VlO = false;
        setPressed(false);
        drawableStateChanged();
        View childAt = getChildAt(this.fdmP9GD - getFirstVisiblePosition());
        if (childAt != null) {
            childAt.setPressed(false);
        }
        ROakya rOakya = this.zigsCJW;
        if (rOakya != null) {
            rOakya.eLbhX59K();
            this.zigsCJW = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        return this.dNE3s || super.hasFocus();
    }

    @Override // android.view.View
    public boolean hasWindowFocus() {
        return this.dNE3s || super.hasWindowFocus();
    }

    @Override // android.view.View
    public boolean isFocused() {
        return this.dNE3s || super.isFocused();
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        return (this.dNE3s && this.pz7TsV) || super.isInTouchMode();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    /* JADX WARN: Code duplicated, block: B:25:0x004f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0053  */
    /* JADX WARN: Code duplicated, block: B:30:0x0065  */
    /* JADX WARN: Code duplicated, block: B:32:0x0069  */
    /* JADX WARN: Code duplicated, block: B:9:0x0011  */
    public boolean ivfTYNl(MotionEvent motionEvent, int i10) {
        boolean z10;
        boolean z11;
        androidx.core.widget.GU39Hcg gU39Hcg;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            z10 = false;
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    z10 = true;
                    z11 = false;
                } else {
                    z11 = false;
                    z10 = false;
                }
                if (z10 || z11) {
                    eszJ2B0a();
                }
                if (z10) {
                    gU39Hcg = this.ca3iT;
                    if (gU39Hcg != null) {
                        gU39Hcg.uTIfLNK0(false);
                    }
                    return z10;
                }
                if (this.ca3iT == null) {
                    this.ca3iT = new androidx.core.widget.GU39Hcg(this);
                }
                this.ca3iT.uTIfLNK0(true);
                this.ca3iT.onTouch(this, motionEvent);
                return z10;
            }
            z10 = true;
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(i10);
        if (iFindPointerIndex < 0) {
            z11 = false;
            z10 = false;
        } else {
            int x10 = (int) motionEvent.getX(iFindPointerIndex);
            int y10 = (int) motionEvent.getY(iFindPointerIndex);
            int iPointToPosition = pointToPosition(x10, y10);
            if (iPointToPosition == -1) {
                z11 = true;
            } else {
                View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
                rjljd6i(childAt, iPointToPosition, x10, y10);
                if (actionMasked == 1) {
                    aXYSYCVY(childAt, iPointToPosition);
                }
                z10 = true;
                z11 = false;
            }
        }
        if (z10) {
            eszJ2B0a();
        } else {
            eszJ2B0a();
        }
        if (z10) {
            gU39Hcg = this.ca3iT;
            if (gU39Hcg != null) {
                gU39Hcg.uTIfLNK0(false);
            }
            return z10;
        }
        if (this.ca3iT == null) {
            this.ca3iT = new androidx.core.widget.GU39Hcg(this);
        }
        this.ca3iT.uTIfLNK0(true);
        this.ca3iT.onTouch(this, motionEvent);
        return z10;
    }

    public final void oZ7qYn(int i10, View view, float f10, float f11) {
        dUI84(i10, view);
        Drawable selector = getSelector();
        if (selector == null || i10 == -1) {
            return;
        }
        kvnq9ju.MY3jR.qLLw0g(selector, f10, f11);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.bBHqyf = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.bBHqyf == null) {
            XbU7b xbU7b = new XbU7b();
            this.bBHqyf = xbU7b;
            xbU7b.aXYSYCVY();
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked != 9 && actionMasked != 7) {
            setSelection(-1);
            return zOnHoverEvent;
        }
        int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
            View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
            if (childAt.isEnabled()) {
                requestFocus();
                if (i10 < 30 || !AAnYcst.eszJ2B0a()) {
                    setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                } else {
                    AAnYcst.aXYSYCVY(this, iPointToPosition, childAt);
                }
            }
            uYRSwDm();
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.fdmP9GD = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        XbU7b xbU7b = this.bBHqyf;
        if (xbU7b != null) {
            xbU7b.eszJ2B0a();
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void osx7Pl0E(int i10, View view) {
        Rect rect = this.njNibPNp;
        rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        rect.left -= this.vo5p9AUA;
        rect.top -= this.gmzPK;
        rect.right += this.zYD7SXW6;
        rect.bottom += this.xINpNt2d;
        boolean zQLLw0g = qLLw0g();
        if (view.isEnabled() != zQLLw0g) {
            q1ORKN(!zQLLw0g);
            if (i10 != -1) {
                refreshDrawableState();
            }
        }
    }

    public final void q1ORKN(boolean z10) {
        if (Build.VERSION.SDK_INT >= 33) {
            RFQ3AA8.aXYSYCVY(this, z10);
        } else {
            N1vNRFSd.aXYSYCVY(this, z10);
        }
    }

    public final boolean qLLw0g() {
        return Build.VERSION.SDK_INT >= 33 ? RFQ3AA8.eszJ2B0a(this) : N1vNRFSd.eszJ2B0a(this);
    }

    public final void rjljd6i(View view, int i10, float f10, float f11) {
        View childAt;
        this.i2VlO = true;
        MY3jR.eszJ2B0a(this, f10, f11);
        if (!isPressed()) {
            setPressed(true);
        }
        layoutChildren();
        int i11 = this.fdmP9GD;
        if (i11 != -1 && (childAt = getChildAt(i11 - getFirstVisiblePosition())) != null && childAt != view && childAt.isPressed()) {
            childAt.setPressed(false);
        }
        this.fdmP9GD = i10;
        MY3jR.eszJ2B0a(view, f10 - view.getLeft(), f11 - view.getTop());
        if (!view.isPressed()) {
            view.setPressed(true);
        }
        oZ7qYn(i10, view, f10, f11);
        zPJpxWz(false);
        refreshDrawableState();
    }

    public void setListSelectionHidden(boolean z10) {
        this.pz7TsV = z10;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        LNd998w lNd998w = drawable != null ? new LNd998w(drawable) : null;
        this.vskcqLTQ = lNd998w;
        super.setSelector(lNd998w);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.vo5p9AUA = rect.left;
        this.gmzPK = rect.top;
        this.zYD7SXW6 = rect.right;
        this.xINpNt2d = rect.bottom;
    }

    public final boolean uTIfLNK0() {
        return this.i2VlO;
    }

    public final void uYRSwDm() {
        Drawable selector = getSelector();
        if (selector != null && uTIfLNK0() && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    public int zDWsfFRp(int i10, int i11, int i12, int i13, int i14) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        View view = null;
        while (i15 < count) {
            int itemViewType = adapter.getItemViewType(i15);
            if (itemViewType != i16) {
                view = null;
                i16 = itemViewType;
            }
            view = adapter.getView(i15, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i18 = layoutParams.height;
            view.measure(i10, i18 > 0 ? View.MeasureSpec.makeMeasureSpec(i18, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i15 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i13) {
                return (i14 < 0 || i15 <= i14 || i17 <= 0 || measuredHeight == i13) ? i13 : i17;
            }
            if (i14 >= 0 && i15 >= i14) {
                i17 = measuredHeight;
            }
            i15++;
        }
        return measuredHeight;
    }

    public final void zPJpxWz(boolean z10) {
        LNd998w lNd998w = this.vskcqLTQ;
        if (lNd998w != null) {
            lNd998w.aXYSYCVY(z10);
        }
    }
}
