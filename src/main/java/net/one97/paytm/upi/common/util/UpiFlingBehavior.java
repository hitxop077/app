package net.one97.paytm.upi.common.util;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class UpiFlingBehavior extends AppBarLayout.Behavior {
    public boolean ytgMq;

    public UpiFlingBehavior() {
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: bzHsCEa, reason: merged with bridge method [inline-methods] */
    public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i10, int i11, int[] iArr) {
        super.onNestedPreScroll(coordinatorLayout, appBarLayout, view, i10, i11, iArr);
        this.ytgMq = i11 > 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: gOqrBax, reason: merged with bridge method [inline-methods] */
    public boolean onNestedFling(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, float f10, float f11, boolean z10) {
        if ((f11 > 0.0f && !this.ytgMq) || (f11 < 0.0f && this.ytgMq)) {
            f11 *= -1.0f;
        }
        float f12 = f11;
        if (view instanceof RecyclerView) {
            RecyclerView recyclerView = (RecyclerView) view;
            if (f12 < 0.0f) {
                z10 = false;
                if (recyclerView.getChildAdapterPosition(recyclerView.getChildAt(0)) > 3) {
                    z10 = true;
                }
            }
        }
        return super.onNestedFling(coordinatorLayout, appBarLayout, view, f10, f12, z10);
    }

    public UpiFlingBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
