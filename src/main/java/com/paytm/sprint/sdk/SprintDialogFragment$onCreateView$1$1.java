package com.paytm.sprint.sdk;

import android.app.Dialog;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.paytm.sprint.sdk.sdui.actions.ActionDispatcher;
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
public final class SprintDialogFragment$onCreateView$1$1 implements Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> {
    final /* synthetic */ SprintDialogFragment this$0;

    public SprintDialogFragment$onCreateView$1$1(SprintDialogFragment sprintDialogFragment) {
        this.this$0 = sprintDialogFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$6(SprintDialogFragment sprintDialogFragment, double d10) {
        final Window window;
        if (!sprintDialogFragment.dialogContentReadyCalled) {
            sprintDialogFragment.dialogContentReadyCalled = true;
            SprintModalHeightCacheKt.logModalHeight("[popup key=" + sprintDialogFragment.heightCacheKey + "] switch -> WRAP_CONTENT (reported " + d10 + "dp)");
            Dialog dialog = sprintDialogFragment.getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null) {
                window.getDecorView().post(new Runnable() { // from class: com.paytm.sprint.sdk.IMpOqqn
                    @Override // java.lang.Runnable
                    public final void run() {
                        window.setLayout(-1, -2);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$9$lambda$8(SprintDialogFragment sprintDialogFragment, SheetHeightCacheInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        String str = sprintDialogFragment.heightCacheKey;
        if (str != null) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(sprintDialogFragment), null, null, new SprintDialogFragment$onCreateView$1$1$onDialogHeightCache$1$1$1(sprintDialogFragment, str, info, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa, Integer num) {
        invoke(sFMiYa, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        StateProvider parentStateProvider;
        ActionDispatcher parentActionDispatcher;
        Function1<? super Double, Unit> function1;
        if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
            sFMiYa.qLLw0g();
            return;
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1831806454, i10, -1, "com.paytm.sprint.sdk.SprintDialogFragment.onCreateView.<anonymous>.<anonymous> (SprintDialogFragment.kt:146)");
        }
        SprintModelParcelable model = this.this$0.getModel();
        Function1<? super SheetHeightCacheInfo, Unit> function2 = null;
        SprintModel sprintModel = model != null ? model.toSprintModel() : null;
        sFMiYa.rJCQt16(-1608257008);
        SprintDialogFragment sprintDialogFragment = this.this$0;
        Object objSgXstV = sFMiYa.sgXstV();
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
        if (objSgXstV == mY3jR.eszJ2B0a()) {
            Object activity = sprintDialogFragment.getActivity();
            objSgXstV = activity != null ? activity : null;
            sFMiYa.z3luKc(objSgXstV);
        }
        FragmentActivity fragmentActivity = (FragmentActivity) objSgXstV;
        sFMiYa.uYRSwDm();
        Object parentId = this.this$0.getParentId();
        sFMiYa.rJCQt16(-1608253196);
        boolean zMTWLV = sFMiYa.mTWLV(parentId) | sFMiYa.mTWLV(fragmentActivity);
        SprintDialogFragment sprintDialogFragment2 = this.this$0;
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV2 == mY3jR.eszJ2B0a()) {
            String parentId2 = sprintDialogFragment2.getParentId();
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
        StateProvider stateProvider = parentStateProvider;
        if (parentReferences == null || (parentActionDispatcher = parentReferences.getActionDispatcher()) == null) {
            parentActionDispatcher = this.this$0.getParentActionDispatcher();
        }
        ActionDispatcher actionDispatcher = parentActionDispatcher;
        if (sprintModel != null && this.this$0.getResultKey() != null && stateProvider != null && actionDispatcher != null) {
            boolean zAreEqual = Intrinsics.areEqual(sprintModel.getExtras().get("dialog_height"), "wrap_content");
            sFMiYa.rJCQt16(-1608218688);
            if (zAreEqual) {
                sFMiYa.rJCQt16(-1608217325);
                boolean zANB31q = sFMiYa.aNB31q(this.this$0);
                final SprintDialogFragment sprintDialogFragment3 = this.this$0;
                Object objSgXstV3 = sFMiYa.sgXstV();
                if (zANB31q || objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = new Function1() { // from class: com.paytm.sprint.sdk.LksRT6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SprintDialogFragment$onCreateView$1$1.invoke$lambda$7$lambda$6(sprintDialogFragment3, ((Double) obj).doubleValue());
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV3);
                }
                sFMiYa.uYRSwDm();
                function1 = (Function1) objSgXstV3;
            } else {
                function1 = null;
            }
            sFMiYa.uYRSwDm();
            sFMiYa.rJCQt16(-1608178565);
            if (zAreEqual) {
                sFMiYa.rJCQt16(-1608177202);
                boolean zANB31q2 = sFMiYa.aNB31q(this.this$0);
                final SprintDialogFragment sprintDialogFragment4 = this.this$0;
                Object objSgXstV4 = sFMiYa.sgXstV();
                if (zANB31q2 || objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = new Function1() { // from class: com.paytm.sprint.sdk.RkdvoZ
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SprintDialogFragment$onCreateView$1$1.invoke$lambda$9$lambda$8(sprintDialogFragment4, (SheetHeightCacheInfo) obj);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV4);
                }
                function2 = (Function1) objSgXstV4;
                sFMiYa.uYRSwDm();
            }
            sFMiYa.uYRSwDm();
            SprintDialogFragment sprintDialogFragment5 = this.this$0;
            String resultKey = sprintDialogFragment5.getResultKey();
            Intrinsics.checkNotNull(resultKey);
            sprintDialogFragment5.DialogContent(sprintModel, resultKey, stateProvider, actionDispatcher, function1, function2, sFMiYa, 0);
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
    }
}
