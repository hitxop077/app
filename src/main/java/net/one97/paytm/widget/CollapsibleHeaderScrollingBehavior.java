package net.one97.paytm.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import java.util.HashSet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class CollapsibleHeaderScrollingBehavior extends AppBarLayout.ScrollingViewBehavior {
    public boolean dNE3s;
    public final HashSet i2VlO;
    public RecyclerView pz7TsV;
    public final RecyclerView.Gyx10a zigsCJW;

    public CollapsibleHeaderScrollingBehavior() {
        this.dNE3s = false;
        this.i2VlO = new HashSet();
        this.zigsCJW = new MY3jR();
    }

    public final void jAM6dcNA(View view) {
        if (view == null) {
            return;
        }
        int i10 = 0;
        if (!(view instanceof RecyclerView)) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                while (i10 < childCount) {
                    jAM6dcNA(viewGroup.getChildAt(i10));
                    i10++;
                }
                return;
            }
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView != this.pz7TsV && recyclerView.isNestedScrollingEnabled()) {
            recyclerView.setNestedScrollingEnabled(false);
            this.i2VlO.add(recyclerView);
            Integer.toHexString(System.identityHashCode(recyclerView));
        }
        int childCount2 = recyclerView.getChildCount();
        while (i10 < childCount2) {
            jAM6dcNA(recyclerView.getChildAt(i10));
            i10++;
        }
    }

    @Override // com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior, com.google.android.material.appbar.ViewOffsetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i10) {
        RecyclerView recyclerViewOyaOvpOs = oyaOvpOs(view);
        if (recyclerViewOyaOvpOs != null) {
            this.pz7TsV = recyclerViewOyaOvpOs;
            rtsRj(recyclerViewOyaOvpOs);
            jAM6dcNA(view);
        }
        return super.onLayoutChild(coordinatorLayout, view, i10);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i10, int i11) {
        RecyclerView recyclerView = this.pz7TsV;
        if (recyclerView != null && view3 != recyclerView && (view3 instanceof RecyclerView)) {
            RecyclerView recyclerView2 = (RecyclerView) view3;
            if (recyclerView2.isNestedScrollingEnabled()) {
                recyclerView2.setNestedScrollingEnabled(false);
                this.i2VlO.add(view3);
                view3.getClass();
                Integer.toHexString(System.identityHashCode(view3));
            }
        }
        return super.onStartNestedScroll(coordinatorLayout, view, view2, view3, i10, i11);
    }

    public final RecyclerView oyaOvpOs(View view) {
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            RecyclerView recyclerViewOyaOvpOs = oyaOvpOs(viewGroup.getChildAt(i10));
            if (recyclerViewOyaOvpOs != null) {
                return recyclerViewOyaOvpOs;
            }
        }
        return null;
    }

    public final void rtsRj(RecyclerView recyclerView) {
        if (this.dNE3s) {
            return;
        }
        recyclerView.addOnChildAttachStateChangeListener(this.zigsCJW);
        this.dNE3s = true;
        Integer.toHexString(System.identityHashCode(recyclerView));
    }

    public CollapsibleHeaderScrollingBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.dNE3s = false;
        this.i2VlO = new HashSet();
        this.zigsCJW = new MY3jR();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements RecyclerView.Gyx10a {
        public MY3jR() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Gyx10a
        public void aXYSYCVY(View view) {
            CollapsibleHeaderScrollingBehavior.this.jAM6dcNA(view);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Gyx10a
        public void eszJ2B0a(View view) {
        }
    }
}
