package com.paytm.sprint.sdk;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.paytm.sprint.sdk.sdui.actions.ActionDispatcher;
import com.paytm.sprint.sdk.sdui.actions.PlatformContextKt;
import com.paytm.sprint.sdk.sdui.actions.SheetHeightCacheInfo;
import com.paytm.sprint.sdk.sdui.actions.StateProvider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class SprintBottomSheetFragment$onCreateView$1$1 implements Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> {
    final /* synthetic */ SprintBottomSheetFragment this$0;

    public SprintBottomSheetFragment$onCreateView$1$1(SprintBottomSheetFragment sprintBottomSheetFragment) {
        this.this$0 = sprintBottomSheetFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$10$lambda$9(SprintBottomSheetFragment sprintBottomSheetFragment, SheetHeightCacheInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        String str = sprintBottomSheetFragment.heightCacheKey;
        Integer num = sprintBottomSheetFragment.appliedSeedHeightPx;
        boolean z10 = false;
        if (num != null && num.intValue() == info.getHeightPx()) {
            z10 = true;
        }
        if (z10) {
            SprintModalHeightCacheKt.logModalHeight("[bs key=" + str + "] save skipped (" + info.getHeightPx() + "px is the applied seed, not measured content)");
        }
        if (str != null && !z10) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(sprintBottomSheetFragment), null, null, new SprintBottomSheetFragment$onCreateView$1$1$onSheetHeightCache$1$1$1(sprintBottomSheetFragment, str, info, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$6(SprintBottomSheetFragment sprintBottomSheetFragment, double d10) {
        if (!sprintBottomSheetFragment.sheetContentReadyCalled) {
            sprintBottomSheetFragment.sheetContentReadyCalled = true;
            SprintModalHeightCacheKt.logModalHeight("[bs key=" + sprintBottomSheetFragment.heightCacheKey + "] switch -> WRAP_CONTENT + re-expand (reported " + d10 + "dp)");
            final View view = sprintBottomSheetFragment.bottomSheetViewForWrapContent;
            if (view != null) {
                view.post(new Runnable() { // from class: com.paytm.sprint.sdk.VI3TfJlk
                    @Override // java.lang.Runnable
                    public final void run() {
                        SprintBottomSheetFragment$onCreateView$1$1.invoke$lambda$7$lambda$6$lambda$5$lambda$4(view);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$7$lambda$6$lambda$5$lambda$4(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = -2;
        }
        view.requestLayout();
        BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(view);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
        bottomSheetBehaviorFrom.setState(3);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa, Integer num) {
        invoke(sFMiYa, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        StateProvider parentStateProvider;
        ActionDispatcher parentActionDispatcher;
        Function1 function1;
        if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
            sFMiYa.qLLw0g();
            return;
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1961564474, i10, -1, "com.paytm.sprint.sdk.SprintBottomSheetFragment.onCreateView.<anonymous>.<anonymous> (SprintBottomSheetFragment.kt:341)");
        }
        SprintModelParcelable model = this.this$0.getModel();
        Function1 function2 = null;
        final SprintModel sprintModel = model != null ? model.toSprintModel() : null;
        sFMiYa.rJCQt16(1436843961);
        SprintBottomSheetFragment sprintBottomSheetFragment = this.this$0;
        Object objSgXstV = sFMiYa.sgXstV();
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
        if (objSgXstV == mY3jR.eszJ2B0a()) {
            Object activity = sprintBottomSheetFragment.getActivity();
            objSgXstV = activity != null ? activity : null;
            sFMiYa.z3luKc(objSgXstV);
        }
        FragmentActivity fragmentActivity = (FragmentActivity) objSgXstV;
        sFMiYa.uYRSwDm();
        Object parentId = this.this$0.getParentId();
        sFMiYa.rJCQt16(1436847928);
        boolean zMTWLV = sFMiYa.mTWLV(parentId) | sFMiYa.mTWLV(fragmentActivity);
        SprintBottomSheetFragment sprintBottomSheetFragment2 = this.this$0;
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV2 == mY3jR.eszJ2B0a()) {
            String parentId2 = sprintBottomSheetFragment2.getParentId();
            if (parentId2 != null) {
                objSgXstV2 = fragmentActivity != null ? ((ParentReferenceViewModel) new androidx.lifecycle.KpPYc30(fragmentActivity).eszJ2B0a(ParentReferenceViewModel.class)).get(parentId2) : null;
            } else {
                objSgXstV2 = null;
            }
            sFMiYa.z3luKc(objSgXstV2);
        }
        ParentReferenceViewModel.ParentReferences parentReferences = (ParentReferenceViewModel.ParentReferences) objSgXstV2;
        sFMiYa.uYRSwDm();
        if (parentReferences == null || (parentStateProvider = parentReferences.getStateProvider()) == null) {
            parentStateProvider = this.this$0.getParentStateProvider();
        }
        final StateProvider stateProvider = parentStateProvider;
        if (parentReferences == null || (parentActionDispatcher = parentReferences.getActionDispatcher()) == null) {
            parentActionDispatcher = this.this$0.getParentActionDispatcher();
        }
        final ActionDispatcher actionDispatcher = parentActionDispatcher;
        if (sprintModel != null && this.this$0.getResultKey() != null && stateProvider != null && actionDispatcher != null) {
            sFMiYa.rJCQt16(1436873243);
            if (Intrinsics.areEqual(sprintModel.getExtras().get(BottomSheetDismissPolicyKt.SHEET_HEIGHT_EXTRA_KEY), "wrap_content")) {
                sFMiYa.rJCQt16(1436875815);
                boolean zANB31q = sFMiYa.aNB31q(this.this$0);
                final SprintBottomSheetFragment sprintBottomSheetFragment3 = this.this$0;
                Object objSgXstV3 = sFMiYa.sgXstV();
                if (zANB31q || objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = new Function1() { // from class: com.paytm.sprint.sdk.Gyx10a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SprintBottomSheetFragment$onCreateView$1$1.invoke$lambda$7$lambda$6(sprintBottomSheetFragment3, ((Double) obj).doubleValue());
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV3);
                }
                function1 = (Function1) objSgXstV3;
                sFMiYa.uYRSwDm();
            } else {
                function1 = null;
            }
            sFMiYa.uYRSwDm();
            sFMiYa.rJCQt16(1436922737);
            if (Intrinsics.areEqual(sprintModel.getExtras().get(BottomSheetDismissPolicyKt.SHEET_HEIGHT_EXTRA_KEY), "wrap_content")) {
                sFMiYa.rJCQt16(1436925429);
                boolean zANB31q2 = sFMiYa.aNB31q(this.this$0);
                final SprintBottomSheetFragment sprintBottomSheetFragment4 = this.this$0;
                Object objSgXstV4 = sFMiYa.sgXstV();
                if (zANB31q2 || objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = new Function1() { // from class: com.paytm.sprint.sdk.NUIvmoc
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SprintBottomSheetFragment$onCreateView$1$1.invoke$lambda$10$lambda$9(sprintBottomSheetFragment4, (SheetHeightCacheInfo) obj);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV4);
                }
                function2 = (Function1) objSgXstV4;
                sFMiYa.uYRSwDm();
            }
            final Function1 function3 = function2;
            sFMiYa.uYRSwDm();
            androidx.compose.runtime.HTDmd hTDmdZDWsfFRp = PlatformContextKt.getLocalSprintSheetDebugInfo().zDWsfFRp(this.this$0.sheetDebugInfo);
            final SprintBottomSheetFragment sprintBottomSheetFragment5 = this.this$0;
            final Function1 function4 = function1;
            androidx.compose.runtime.LksRT6.eszJ2B0a(hTDmdZDWsfFRp, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-394531807, true, new Function2<androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: com.paytm.sprint.sdk.SprintBottomSheetFragment$onCreateView$1$1.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                    invoke(sFMiYa2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa2, int i11) {
                    if ((i11 & 3) == 2 && sFMiYa2.aXYSYCVY()) {
                        sFMiYa2.qLLw0g();
                        return;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-394531807, i11, -1, "com.paytm.sprint.sdk.SprintBottomSheetFragment.onCreateView.<anonymous>.<anonymous>.<anonymous> (SprintBottomSheetFragment.kt:411)");
                    }
                    SprintBottomSheetFragment sprintBottomSheetFragment6 = sprintBottomSheetFragment5;
                    SprintModel sprintModel2 = sprintModel;
                    String resultKey = sprintBottomSheetFragment6.getResultKey();
                    Intrinsics.checkNotNull(resultKey);
                    sprintBottomSheetFragment6.SheetContent(sprintModel2, resultKey, stateProvider, actionDispatcher, function4, function3, sFMiYa2, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }, sFMiYa, 54), sFMiYa, androidx.compose.runtime.HTDmd.rjljd6i | 48);
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
    }
}
