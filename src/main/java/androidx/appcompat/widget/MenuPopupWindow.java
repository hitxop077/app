package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.transition.Transition;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class MenuPopupWindow extends ListPopupWindow implements ItX6BnZf {
    public static Method iAc5tE;
    public ItX6BnZf mmRtg;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public static void eszJ2B0a(PopupWindow popupWindow, boolean z10) {
            popupWindow.setTouchModal(z10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static void aXYSYCVY(PopupWindow popupWindow, Transition transition) {
            popupWindow.setExitTransition(transition);
        }

        public static void eszJ2B0a(PopupWindow popupWindow, Transition transition) {
            popupWindow.setEnterTransition(transition);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MenuDropDownListView extends IMpOqqn {
        public final int cOkM2;
        public ItX6BnZf sRtu3PUY;
        public final int xnFvJEz;
        public MenuItem ytgMq;

        public MenuDropDownListView(Context context, boolean z10) {
            super(context, z10);
            if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
                this.xnFvJEz = 21;
                this.cOkM2 = 22;
            } else {
                this.xnFvJEz = 22;
                this.cOkM2 = 21;
            }
        }

        @Override // androidx.appcompat.widget.IMpOqqn, android.view.ViewGroup, android.view.View
        public /* bridge */ /* synthetic */ boolean hasFocus() {
            return super.hasFocus();
        }

        @Override // androidx.appcompat.widget.IMpOqqn, android.view.View
        public /* bridge */ /* synthetic */ boolean hasWindowFocus() {
            return super.hasWindowFocus();
        }

        @Override // androidx.appcompat.widget.IMpOqqn, android.view.View
        public /* bridge */ /* synthetic */ boolean isFocused() {
            return super.isFocused();
        }

        @Override // androidx.appcompat.widget.IMpOqqn, android.view.View
        public /* bridge */ /* synthetic */ boolean isInTouchMode() {
            return super.isInTouchMode();
        }

        @Override // androidx.appcompat.widget.IMpOqqn
        public /* bridge */ /* synthetic */ boolean ivfTYNl(MotionEvent motionEvent, int i10) {
            return super.ivfTYNl(motionEvent, i10);
        }

        @Override // androidx.appcompat.widget.IMpOqqn, android.view.View
        public boolean onHoverEvent(MotionEvent motionEvent) {
            androidx.appcompat.view.menu.LNd998w lNd998w;
            int headersCount;
            int iPointToPosition;
            int i10;
            if (this.sRtu3PUY != null) {
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    lNd998w = (androidx.appcompat.view.menu.LNd998w) headerViewListAdapter.getWrappedAdapter();
                } else {
                    lNd998w = (androidx.appcompat.view.menu.LNd998w) adapter;
                    headersCount = 0;
                }
                androidx.appcompat.view.menu.W7Cnq5 item = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i10 = iPointToPosition - headersCount) < 0 || i10 >= lNd998w.getCount()) ? null : lNd998w.getItem(i10);
                MenuItem menuItem = this.ytgMq;
                if (menuItem != item) {
                    androidx.appcompat.view.menu.N1vNRFSd n1vNRFSdAXYSYCVY = lNd998w.aXYSYCVY();
                    if (menuItem != null) {
                        this.sRtu3PUY.rjljd6i(n1vNRFSdAXYSYCVY, menuItem);
                    }
                    this.ytgMq = item;
                    if (item != null) {
                        this.sRtu3PUY.eLbhX59K(n1vNRFSdAXYSYCVY, item);
                    }
                }
            }
            return super.onHoverEvent(motionEvent);
        }

        @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
        public boolean onKeyDown(int i10, KeyEvent keyEvent) {
            ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
            if (listMenuItemView != null && i10 == this.xnFvJEz) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            }
            if (listMenuItemView == null || i10 != this.cOkM2) {
                return super.onKeyDown(i10, keyEvent);
            }
            setSelection(-1);
            ListAdapter adapter = getAdapter();
            (adapter instanceof HeaderViewListAdapter ? (androidx.appcompat.view.menu.LNd998w) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (androidx.appcompat.view.menu.LNd998w) adapter).aXYSYCVY().ivfTYNl(false);
            return true;
        }

        @Override // androidx.appcompat.widget.IMpOqqn, android.widget.AbsListView, android.view.View
        public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        public void setHoverListener(ItX6BnZf itX6BnZf) {
            this.sRtu3PUY = itX6BnZf;
        }

        @Override // androidx.appcompat.widget.IMpOqqn, android.widget.AbsListView
        public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
            super.setSelector(drawable);
        }

        @Override // androidx.appcompat.widget.IMpOqqn
        public /* bridge */ /* synthetic */ int zDWsfFRp(int i10, int i11, int i12, int i13, int i14) {
            return super.zDWsfFRp(i10, i11, i12, i13, i14);
        }
    }

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                iAc5tE = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
        }
    }

    public MenuPopupWindow(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
    }

    @Override // androidx.appcompat.widget.ItX6BnZf
    public void eLbhX59K(androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd, MenuItem menuItem) {
        ItX6BnZf itX6BnZf = this.mmRtg;
        if (itX6BnZf != null) {
            itX6BnZf.eLbhX59K(n1vNRFSd, menuItem);
        }
    }

    public void hOK23P5(ItX6BnZf itX6BnZf) {
        this.mmRtg = itX6BnZf;
    }

    @Override // androidx.appcompat.widget.ListPopupWindow
    public IMpOqqn jAM6dcNA(Context context, boolean z10) {
        MenuDropDownListView menuDropDownListView = new MenuDropDownListView(context, z10);
        menuDropDownListView.setHoverListener(this);
        return menuDropDownListView;
    }

    public void m7KrVcu(Object obj) {
        MY3jR.eszJ2B0a(this.tsE7SX, (Transition) obj);
    }

    @Override // androidx.appcompat.widget.ItX6BnZf
    public void rjljd6i(androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd, MenuItem menuItem) {
        ItX6BnZf itX6BnZf = this.mmRtg;
        if (itX6BnZf != null) {
            itX6BnZf.rjljd6i(n1vNRFSd, menuItem);
        }
    }

    public void rrOpSI(Object obj) {
        MY3jR.aXYSYCVY(this.tsE7SX, (Transition) obj);
    }

    public void yiLiUsMh(boolean z10) {
        if (Build.VERSION.SDK_INT > 28) {
            AAnYcst.eszJ2B0a(this.tsE7SX, z10);
            return;
        }
        Method method = iAc5tE;
        if (method != null) {
            try {
                method.invoke(this.tsE7SX, Boolean.valueOf(z10));
            } catch (Exception unused) {
            }
        }
    }
}
