package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.B7egvu;
import dkax3h0.GU39Hcg;
import dkax3h0.JQAVH;
import g13xi.AAnYcst;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class FabTransformationSheetBehavior extends FabTransformationBehavior {
    public Map dNE3s;

    public FabTransformationSheetBehavior() {
    }

    @Override // com.google.android.material.transformation.FabTransformationBehavior
    public FabTransformationBehavior.N1vNRFSd eTQUrp(Context context, boolean z10) {
        int i10 = z10 ? AAnYcst.mtrl_fab_transformation_sheet_expand_spec : AAnYcst.mtrl_fab_transformation_sheet_collapse_spec;
        FabTransformationBehavior.N1vNRFSd n1vNRFSd = new FabTransformationBehavior.N1vNRFSd();
        n1vNRFSd.eszJ2B0a = GU39Hcg.zDWsfFRp(context, i10);
        n1vNRFSd.aXYSYCVY = new JQAVH(17, 0.0f, 0.0f);
        return n1vNRFSd;
    }

    public final void wtGiK9b(View view, boolean z10) {
        ViewParent parent = view.getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z10) {
                this.dNE3s = new HashMap(childCount);
            }
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                boolean z11 = (childAt.getLayoutParams() instanceof CoordinatorLayout.LayoutParams) && (((CoordinatorLayout.LayoutParams) childAt.getLayoutParams()).getBehavior() instanceof FabTransformationScrimBehavior);
                if (childAt != view && !z11) {
                    if (z10) {
                        this.dNE3s.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        B7egvu.aB0u11(childAt, 4);
                    } else {
                        Map map = this.dNE3s;
                        if (map != null && map.containsKey(childAt)) {
                            B7egvu.aB0u11(childAt, ((Integer) this.dNE3s.get(childAt)).intValue());
                        }
                    }
                }
            }
            if (z10) {
                return;
            }
            this.dNE3s = null;
        }
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior, com.google.android.material.transformation.ExpandableBehavior
    public boolean zDWsfFRp(View view, View view2, boolean z10, boolean z11) {
        wtGiK9b(view2, z10);
        return super.zDWsfFRp(view, view2, z10, z11);
    }

    public FabTransformationSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
