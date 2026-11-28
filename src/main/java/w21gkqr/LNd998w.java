package w21gkqr;

import android.content.Context;
import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.HicDZW;
import androidx.appcompat.view.menu.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class LNd998w implements XbU7b, HicDZW, AdapterView.OnItemClickListener {
    public Rect njNibPNp;

    public static boolean eImdmIyv(androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd) {
        int size = n1vNRFSd.size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = n1vNRFSd.getItem(i10);
            if (item.isVisible() && item.getIcon() != null) {
                return true;
            }
        }
        return false;
    }

    public static androidx.appcompat.view.menu.LNd998w mK94T(ListAdapter listAdapter) {
        return listAdapter instanceof HeaderViewListAdapter ? (androidx.appcompat.view.menu.LNd998w) ((HeaderViewListAdapter) listAdapter).getWrappedAdapter() : (androidx.appcompat.view.menu.LNd998w) listAdapter;
    }

    public static int mTWLV(ListAdapter listAdapter, ViewGroup viewGroup, Context context, int i10) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = listAdapter.getCount();
        int i11 = 0;
        int i12 = 0;
        View view = null;
        for (int i13 = 0; i13 < count; i13++) {
            int itemViewType = listAdapter.getItemViewType(i13);
            if (itemViewType != i12) {
                view = null;
                i12 = itemViewType;
            }
            if (viewGroup == null) {
                viewGroup = new FrameLayout(context);
            }
            view = listAdapter.getView(i13, view, viewGroup);
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            int measuredWidth = view.getMeasuredWidth();
            if (measuredWidth >= i10) {
                return i10;
            }
            if (measuredWidth > i11) {
                i11 = measuredWidth;
            }
        }
        return i11;
    }

    public abstract void bsO5Vo(PopupWindow.OnDismissListener onDismissListener);

    public abstract void c1pvtY(int i10);

    @Override // androidx.appcompat.view.menu.HicDZW
    public boolean dUI84(androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd, W7Cnq5 w7Cnq5) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public boolean eLbhX59K(androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd, W7Cnq5 w7Cnq5) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public int getId() {
        return 0;
    }

    public void jAM6dcNA(Rect rect) {
        this.njNibPNp = rect;
    }

    public abstract void n84TFkA9(int i10);

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        ListAdapter listAdapter = (ListAdapter) adapterView.getAdapter();
        mK94T(listAdapter).njNibPNp.fIz14cTt((MenuItem) listAdapter.getItem(i10), this, uYRSwDm() ? 0 : 4);
    }

    public abstract void oyaOvpOs(int i10);

    public abstract void rJCQt16(View view);

    public abstract void rtsRj(boolean z10);

    public abstract void sMxPLer(boolean z10);

    public abstract void uTIfLNK0(androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd);

    public boolean uYRSwDm() {
        return true;
    }

    public Rect yxejkub() {
        return this.njNibPNp;
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public void oZ7qYn(Context context, androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd) {
    }
}
