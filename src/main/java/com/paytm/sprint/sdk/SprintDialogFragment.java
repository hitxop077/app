package com.paytm.sprint.sdk;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.FragmentActivity;
import com.paytm.sprint.sdk.sdui.actions.ActionDispatcher;
import com.paytm.sprint.sdk.sdui.actions.PlatformContextKt;
import com.paytm.sprint.sdk.sdui.actions.SheetHeightCacheInfo;
import com.paytm.sprint.sdk.sdui.actions.StateProvider;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0017\u0018\u0000 H2\u00020\u0001:\u0001HB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J_\u0010!\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\n\u0010\u001b\u001a\u00060\u0019j\u0002`\u001a2\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001c2\u0014\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001cH\u0015¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0006H\u0016¢\u0006\u0004\b#\u0010\u0003JG\u0010+\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0014\u001a\u00020&2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\n\u0010\u001b\u001a\u00060\u0019j\u0002`\u001a2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'H\u0000¢\u0006\u0004\b)\u0010*R$\u0010\u0014\u001a\u0004\u0018\u00010&8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0016\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0018\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R*\u0010\u001b\u001a\n\u0018\u00010\u0019j\u0004\u0018\u0001`\u001a8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R$\u0010@\u001a\u0004\u0018\u00010\u00158\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b@\u00101\u001a\u0004\bA\u00103\"\u0004\bB\u00105R\u0016\u0010D\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010F\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u00101R\u0018\u0010(\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010G¨\u0006I"}, d2 = {"Lcom/paytm/sprint/sdk/SprintDialogFragment;", "Lsd/GU39Hcg;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lcom/paytm/sprint/sdk/SprintModel;", "model", "", "resultKey", "Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;", "parentStateProvider", "Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;", "Lcom/paytm/sprint/sdk/ActionDispatcher;", "parentActionDispatcher", "Lkotlin/Function1;", "", "onDialogContentHeight", "Lcom/paytm/sprint/sdk/sdui/actions/SheetHeightCacheInfo;", "onDialogHeightCache", "DialogContent", "(Lcom/paytm/sprint/sdk/SprintModel;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/SFMiYa;I)V", "onDestroy", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lcom/paytm/sprint/sdk/SprintModelParcelable;", "", "seedHeightPx", "configure$sprint_sdk_release", "(Landroidx/fragment/app/FragmentActivity;Lcom/paytm/sprint/sdk/SprintModelParcelable;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;Ljava/lang/Integer;)V", "configure", "Lcom/paytm/sprint/sdk/SprintModelParcelable;", "getModel", "()Lcom/paytm/sprint/sdk/SprintModelParcelable;", "setModel", "(Lcom/paytm/sprint/sdk/SprintModelParcelable;)V", "Ljava/lang/String;", "getResultKey", "()Ljava/lang/String;", "setResultKey", "(Ljava/lang/String;)V", "Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;", "getParentStateProvider", "()Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;", "setParentStateProvider", "(Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;)V", "Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;", "getParentActionDispatcher", "()Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;", "setParentActionDispatcher", "(Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;)V", "parentId", "getParentId", "setParentId", "", "dialogContentReadyCalled", "Z", "heightCacheKey", "Ljava/lang/Integer;", "Companion", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class SprintDialogFragment extends p562sd.GU39Hcg {
    private static final String ARG_MODEL = "sprint_model";
    private static final String ARG_PARENT_ID = "parent_id";
    private static final String ARG_RESULT_KEY = "result_key";
    private static final String ARG_SEED_HEIGHT_PX = "seed_height_px";
    private boolean dialogContentReadyCalled;
    private String heightCacheKey;
    private SprintModelParcelable model;
    private ActionDispatcher parentActionDispatcher;
    private String parentId;
    private StateProvider parentStateProvider;
    private String resultKey;
    private Integer seedHeightPx;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\n\u0010\u0012\u001a\u00060\u0013j\u0002`\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0002\u0010\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/paytm/sprint/sdk/SprintDialogFragment$Companion;", "", "<init>", "()V", "ARG_MODEL", "", "ARG_RESULT_KEY", "ARG_PARENT_ID", "ARG_SEED_HEIGHT_PX", "newInstance", "Lcom/paytm/sprint/sdk/SprintDialogFragment;", "activity", "Landroidx/fragment/app/FragmentActivity;", "model", "Lcom/paytm/sprint/sdk/SprintModelParcelable;", "resultKey", "parentStateProvider", "Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;", "parentActionDispatcher", "Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;", "Lcom/paytm/sprint/sdk/ActionDispatcher;", "seedHeightPx", "", "(Landroidx/fragment/app/FragmentActivity;Lcom/paytm/sprint/sdk/SprintModelParcelable;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;Ljava/lang/Integer;)Lcom/paytm/sprint/sdk/SprintDialogFragment;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ SprintDialogFragment newInstance$default(Companion companion, FragmentActivity fragmentActivity, SprintModelParcelable sprintModelParcelable, String str, StateProvider stateProvider, ActionDispatcher actionDispatcher, Integer num, int i10, Object obj) {
            if ((i10 & 32) != 0) {
                num = null;
            }
            return companion.newInstance(fragmentActivity, sprintModelParcelable, str, stateProvider, actionDispatcher, num);
        }

        public final SprintDialogFragment newInstance(FragmentActivity activity, SprintModelParcelable model, String resultKey, StateProvider parentStateProvider, ActionDispatcher parentActionDispatcher, Integer seedHeightPx) {
            SprintDialogFragment sprintDialogFragment;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(resultKey, "resultKey");
            Intrinsics.checkNotNullParameter(parentStateProvider, "parentStateProvider");
            Intrinsics.checkNotNullParameter(parentActionDispatcher, "parentActionDispatcher");
            String str = model.getExtras().get("screen");
            SprintConfig config = SprintSDK.INSTANCE.getConfig();
            SprintPresentationHooks presentationHooks = config != null ? config.getPresentationHooks() : null;
            AndroidSprintPresentationHooks androidSprintPresentationHooks = presentationHooks instanceof AndroidSprintPresentationHooks ? (AndroidSprintPresentationHooks) presentationHooks : null;
            SprintAndroidDialogFactory sprintDialogFactory = androidSprintPresentationHooks != null ? androidSprintPresentationHooks.getSprintDialogFactory() : null;
            if (sprintDialogFactory == null || (sprintDialogFragment = sprintDialogFactory.createDialog(model, str)) == null) {
                sprintDialogFragment = new SprintDialogFragment();
            }
            SprintDialogFragment sprintDialogFragment2 = sprintDialogFragment;
            sprintDialogFragment2.configure$sprint_sdk_release(activity, model, resultKey, parentStateProvider, parentActionDispatcher, seedHeightPx);
            return sprintDialogFragment2;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintDialogFragment$DialogContent$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 implements Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> {
        final /* synthetic */ kotlinx.coroutines.QLaNltKD $callbackScope;
        final /* synthetic */ SprintModel $model;
        final /* synthetic */ ActionDispatcher $parentActionDispatcher;
        final /* synthetic */ StateProvider $parentStateProvider;
        final /* synthetic */ String $resultKey;
        final /* synthetic */ SprintDialogFragment this$0;

        public AnonymousClass1(SprintModel sprintModel, String str, StateProvider stateProvider, ActionDispatcher actionDispatcher, kotlinx.coroutines.QLaNltKD qLaNltKD, SprintDialogFragment sprintDialogFragment) {
            this.$model = sprintModel;
            this.$resultKey = str;
            this.$parentStateProvider = stateProvider;
            this.$parentActionDispatcher = actionDispatcher;
            this.$callbackScope = qLaNltKD;
            this.this$0 = sprintDialogFragment;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(SprintDialogFragment sprintDialogFragment) {
            sprintDialogFragment.dismiss();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa, Integer num) {
            invoke(sFMiYa, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-47173162, i10, -1, "com.paytm.sprint.sdk.SprintDialogFragment.DialogContent.<anonymous> (SprintDialogFragment.kt:245)");
            }
            SprintModel sprintModel = this.$model;
            String str = this.$resultKey;
            StateProvider stateProvider = this.$parentStateProvider;
            ActionDispatcher actionDispatcher = this.$parentActionDispatcher;
            kotlinx.coroutines.QLaNltKD qLaNltKD = this.$callbackScope;
            sFMiYa.rJCQt16(-1385795505);
            boolean zANB31q = sFMiYa.aNB31q(this.this$0);
            final SprintDialogFragment sprintDialogFragment = this.this$0;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: com.paytm.sprint.sdk.H8UuVVi
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SprintDialogFragment.AnonymousClass1.invoke$lambda$1$lambda$0(sprintDialogFragment);
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            SprintL2ScreenKt.SprintL2Screen(sprintModel, str, stateProvider, actionDispatcher, qLaNltKD, (Function0) objSgXstV, null, null, null, null, null, null, null, null, null, null, null, sFMiYa, 0, 0, 131008);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    public static /* synthetic */ void configure$sprint_sdk_release$default(SprintDialogFragment sprintDialogFragment, FragmentActivity fragmentActivity, SprintModelParcelable sprintModelParcelable, String str, StateProvider stateProvider, ActionDispatcher actionDispatcher, Integer num, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: configure");
        }
        if ((i10 & 32) != 0) {
            num = null;
        }
        sprintDialogFragment.configure$sprint_sdk_release(fragmentActivity, sprintModelParcelable, str, stateProvider, actionDispatcher, num);
    }

    public void DialogContent(SprintModel model, String resultKey, StateProvider parentStateProvider, ActionDispatcher parentActionDispatcher, Function1<? super Double, Unit> function1, Function1<? super SheetHeightCacheInfo, Unit> function2, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        Object objAXYSYCVY;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(resultKey, "resultKey");
        Intrinsics.checkNotNullParameter(parentStateProvider, "parentStateProvider");
        Intrinsics.checkNotNullParameter(parentActionDispatcher, "parentActionDispatcher");
        sFMiYa.rJCQt16(986455318);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(986455318, i10, -1, "com.paytm.sprint.sdk.SprintDialogFragment.DialogContent (SprintDialogFragment.kt:234)");
        }
        sFMiYa.rJCQt16(-2023900157);
        Object objSgXstV = sFMiYa.sgXstV();
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
        if (objSgXstV == mY3jR.eszJ2B0a()) {
            objSgXstV = getActivity();
            if (objSgXstV == null) {
                objSgXstV = null;
            }
            sFMiYa.z3luKc(objSgXstV);
        }
        FragmentActivity fragmentActivity = (FragmentActivity) objSgXstV;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(-2023897174);
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (objSgXstV2 == mY3jR.eszJ2B0a()) {
            FragmentActivity activity = getActivity();
            if (activity == null || (objAXYSYCVY = androidx.lifecycle.IMpOqqn.eszJ2B0a(activity)) == null) {
                objAXYSYCVY = kotlinx.coroutines.YcaGN.aXYSYCVY();
            }
            objSgXstV2 = objAXYSYCVY;
            sFMiYa.z3luKc(objSgXstV2);
        }
        sFMiYa.uYRSwDm();
        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{PlatformContextKt.getLocalFragmentActivity().zDWsfFRp(fragmentActivity), PlatformContextKt.getLocalOnSheetContentHeight().zDWsfFRp(function1), PlatformContextKt.getLocalOnSheetHeightCache().zDWsfFRp(function2)}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-47173162, true, new AnonymousClass1(model, resultKey, parentStateProvider, parentActionDispatcher, (kotlinx.coroutines.QLaNltKD) objSgXstV2, this), sFMiYa, 54), sFMiYa, androidx.compose.runtime.HTDmd.rjljd6i | 48);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
    }

    public final void configure$sprint_sdk_release(FragmentActivity activity, SprintModelParcelable model, String resultKey, StateProvider parentStateProvider, ActionDispatcher parentActionDispatcher, Integer seedHeightPx) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(resultKey, "resultKey");
        Intrinsics.checkNotNullParameter(parentStateProvider, "parentStateProvider");
        Intrinsics.checkNotNullParameter(parentActionDispatcher, "parentActionDispatcher");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        ((ParentReferenceViewModel) new androidx.lifecycle.KpPYc30(activity).eszJ2B0a(ParentReferenceViewModel.class)).put(string, parentStateProvider, parentActionDispatcher);
        Bundle bundle = new Bundle();
        bundle.putParcelable("sprint_model", model);
        bundle.putString(ARG_RESULT_KEY, resultKey);
        bundle.putString("parent_id", string);
        if (seedHeightPx != null) {
            bundle.putInt(ARG_SEED_HEIGHT_PX, seedHeightPx.intValue());
        }
        setArguments(bundle);
        this.resultKey = resultKey;
        this.parentStateProvider = parentStateProvider;
        this.parentActionDispatcher = parentActionDispatcher;
        this.parentId = string;
    }

    public final SprintModelParcelable getModel() {
        return this.model;
    }

    public final ActionDispatcher getParentActionDispatcher() {
        return this.parentActionDispatcher;
    }

    public final String getParentId() {
        return this.parentId;
    }

    public final StateProvider getParentStateProvider() {
        return this.parentStateProvider;
    }

    public final String getResultKey() {
        return this.resultKey;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004e  */
    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        Integer numValueOf;
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        this.model = arguments != null ? (SprintModelParcelable) arguments.getParcelable("sprint_model") : null;
        Bundle arguments2 = getArguments();
        this.resultKey = arguments2 != null ? arguments2.getString(ARG_RESULT_KEY) : null;
        Bundle arguments3 = getArguments();
        this.parentId = arguments3 != null ? arguments3.getString("parent_id") : null;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            numValueOf = Integer.valueOf(arguments4.getInt(ARG_SEED_HEIGHT_PX, -1));
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
        } else {
            numValueOf = null;
        }
        this.seedHeightPx = numValueOf;
        setStyle(0, android.R.style.Theme.Material.Dialog);
        SprintModelParcelable sprintModelParcelable = this.model;
        if (sprintModelParcelable != null && Intrinsics.areEqual(sprintModelParcelable.getExtras().get("dialog_height"), "wrap_content")) {
            this.heightCacheKey = SprintModalHeightCache.INSTANCE.generateCacheKey(sprintModelParcelable, "popup");
        }
        String str = this.parentId;
        if (str != null) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            if (fragmentActivityRequireActivity == null) {
                fragmentActivityRequireActivity = null;
            }
            if (fragmentActivityRequireActivity != null) {
                ParentReferenceViewModel.ParentReferences parentReferences = ((ParentReferenceViewModel) new androidx.lifecycle.KpPYc30(fragmentActivityRequireActivity).eszJ2B0a(ParentReferenceViewModel.class)).get(str);
                this.parentStateProvider = parentReferences != null ? parentReferences.getStateProvider() : null;
                this.parentActionDispatcher = parentReferences != null ? parentReferences.getActionDispatcher() : null;
            }
        }
    }

    @Override // androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Map<String, String> mapEmptyMap;
        int iFloatValue;
        Float floatOrNull;
        String str;
        Float floatOrNull2;
        SprintModel sprintModel;
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        SprintModelParcelable sprintModelParcelable = this.model;
        if (sprintModelParcelable == null || (sprintModel = sprintModelParcelable.toSprintModel()) == null || (mapEmptyMap = sprintModel.getExtras()) == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            String str2 = mapEmptyMap.get("dialog_height");
            if (Intrinsics.areEqual(str2, "wrap_content")) {
                Integer num = this.seedHeightPx;
                String str3 = mapEmptyMap.get("dialog_loading_height");
                float fCoerceIn = (str3 == null || (floatOrNull2 = StringsKt.toFloatOrNull(str3)) == null) ? 0.25f : RangesKt.coerceIn(floatOrNull2.floatValue(), 0.1f, 1.0f);
                iFloatValue = SprintModalHeightCache.INSTANCE.resolveModalSeedHeightPx(num, fCoerceIn, getResources().getDisplayMetrics().heightPixels);
                String str4 = this.heightCacheKey;
                String str5 = mapEmptyMap.get("screen");
                if (str5 == null) {
                    str5 = Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER;
                }
                if (num == null || num.intValue() <= 0) {
                    str = "fraction=" + fCoerceIn;
                } else {
                    str = p497q7.SFMiYa.ORDER_SUMMARY_IS_FROM_CACHE;
                }
                SprintModalHeightCacheKt.logModalHeight("[popup key=" + str4 + " screen=" + str5 + "] seed applied " + iFloatValue + "px (source=" + str + ")");
            } else {
                Float fValueOf = (str2 == null || (floatOrNull = StringsKt.toFloatOrNull(str2)) == null) ? null : Float.valueOf(RangesKt.coerceIn(floatOrNull.floatValue(), 0.0f, 1.0f));
                iFloatValue = (fValueOf == null || fValueOf.floatValue() <= 0.0f) ? -2 : (int) (getResources().getDisplayMetrics().heightPixels * fValueOf.floatValue());
            }
            window.setLayout(-1, iFloatValue);
            if (Intrinsics.areEqual(mapEmptyMap.get("dialog_transparent_background"), "true")) {
                window.setBackgroundDrawable(new ColorDrawable(0));
            }
            String str6 = mapEmptyMap.get("dialog_dim");
            if (Intrinsics.areEqual(str6, SDKConstants.FALSE) || Intrinsics.areEqual(str6, "0")) {
                window.clearFlags(2);
            } else if (str6 != null) {
                Float floatOrNull3 = StringsKt.toFloatOrNull(str6);
                float fCoerceIn2 = floatOrNull3 != null ? RangesKt.coerceIn(floatOrNull3.floatValue(), 0.0f, 1.0f) : 0.5f;
                WindowManager.LayoutParams attributes = window.getAttributes();
                if (attributes != null) {
                    attributes.dimAmount = fCoerceIn2;
                } else {
                    attributes = null;
                }
                window.setAttributes(attributes);
            }
            String str7 = mapEmptyMap.get("dialog_corner_radius");
            Float floatOrNull4 = str7 != null ? StringsKt.toFloatOrNull(str7) : null;
            if (floatOrNull4 != null && floatOrNull4.floatValue() > 0.0f) {
                float fApplyDimension = TypedValue.applyDimension(1, floatOrNull4.floatValue(), getResources().getDisplayMetrics());
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(-1);
                gradientDrawable.setCornerRadius(fApplyDimension);
                window.setBackgroundDrawable(gradientDrawable);
            }
        }
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(1831806454, true, new SprintDialogFragment$onCreateView$1$1(this)));
        return composeView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        String str = this.parentId;
        if (str != null) {
            FragmentActivity activity = getActivity();
            if (activity == null) {
                activity = null;
            }
            if (activity != null) {
                ((ParentReferenceViewModel) new androidx.lifecycle.KpPYc30(activity).eszJ2B0a(ParentReferenceViewModel.class)).remove(str);
            }
        }
    }

    public final void setModel(SprintModelParcelable sprintModelParcelable) {
        this.model = sprintModelParcelable;
    }

    public final void setParentActionDispatcher(ActionDispatcher actionDispatcher) {
        this.parentActionDispatcher = actionDispatcher;
    }

    public final void setParentId(String str) {
        this.parentId = str;
    }

    public final void setParentStateProvider(StateProvider stateProvider) {
        this.parentStateProvider = stateProvider;
    }

    public final void setResultKey(String str) {
        this.resultKey = str;
    }
}
