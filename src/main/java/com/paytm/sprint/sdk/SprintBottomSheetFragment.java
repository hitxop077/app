package com.paytm.sprint.sdk;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.core.view.PxxW8Q1;
import androidx.fragment.app.FragmentActivity;
import com.google.android.exoplayer2.WRf.SMGb;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytm.sprint.sdk.color.SprintColorDelegate;
import com.paytm.sprint.sdk.debug.SprintDebugMode;
import com.paytm.sprint.sdk.debug.SprintLogger;
import com.paytm.sprint.sdk.sdui.actions.ActionDispatcher;
import com.paytm.sprint.sdk.sdui.actions.PlatformContextKt;
import com.paytm.sprint.sdk.sdui.actions.SheetHeightCacheInfo;
import com.paytm.sprint.sdk.sdui.actions.SprintSheetDebugInfo;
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
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000 [2\u00020\u0001:\u0001[B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u00020\u00072\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ_\u0010)\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u001f2\n\u0010#\u001a\u00060!j\u0002`\"2\u0014\u0010&\u001a\u0010\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\f\u0018\u00010$2\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\f\u0018\u00010$H\u0015¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\f2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\f2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b/\u0010.J\u000f\u00100\u001a\u00020\fH\u0016¢\u0006\u0004\b0\u0010\u0003JG\u00108\u001a\u00020\f2\u0006\u00102\u001a\u0002012\u0006\u0010\u001d\u001a\u0002032\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u001f2\n\u0010#\u001a\u00060!j\u0002`\"2\n\b\u0002\u00105\u001a\u0004\u0018\u000104H\u0000¢\u0006\u0004\b6\u00107R$\u0010\u001d\u001a\u0004\u0018\u0001038\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001d\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R$\u0010\u001e\u001a\u0004\u0018\u00010\u00058\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR$\u0010 \u001a\u0004\u0018\u00010\u001f8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b \u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR*\u0010#\u001a\n\u0018\u00010!j\u0004\u0018\u0001`\"8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b#\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR$\u0010M\u001a\u0004\u0018\u00010\u00058\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bM\u0010>\u001a\u0004\bN\u0010@\"\u0004\bO\u0010BR\u0018\u0010P\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010R\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0018\u0010T\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010>R\u0018\u00105\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010UR\u0018\u0010V\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010UR\u0014\u0010X\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0018\u0010Z\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010>¨\u0006\\"}, d2 = {"Lcom/paytm/sprint/sdk/SprintBottomSheetFragment;", "Lsd/W7Cnq5;", "<init>", "()V", "", "", p497q7.SFMiYa.EXTRAS, "", "isSheetDebugMode", "(Ljava/util/Map;)Z", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lcom/paytm/sprint/sdk/SprintModel;", "model", "resultKey", "Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;", "parentStateProvider", "Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;", "Lcom/paytm/sprint/sdk/ActionDispatcher;", "parentActionDispatcher", "Lkotlin/Function1;", "", "onSheetContentHeight", "Lcom/paytm/sprint/sdk/sdui/actions/SheetHeightCacheInfo;", "onSheetHeightCache", "SheetContent", "(Lcom/paytm/sprint/sdk/SprintModel;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/SFMiYa;I)V", "Landroid/content/DialogInterface;", "dialog", "onCancel", "(Landroid/content/DialogInterface;)V", "onDismiss", "onDestroy", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lcom/paytm/sprint/sdk/SprintModelParcelable;", "", "seedHeightPx", "configure$sprint_sdk_release", "(Landroidx/fragment/app/FragmentActivity;Lcom/paytm/sprint/sdk/SprintModelParcelable;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;Ljava/lang/Integer;)V", "configure", "Lcom/paytm/sprint/sdk/SprintModelParcelable;", "getModel", "()Lcom/paytm/sprint/sdk/SprintModelParcelable;", "setModel", "(Lcom/paytm/sprint/sdk/SprintModelParcelable;)V", "Ljava/lang/String;", "getResultKey", "()Ljava/lang/String;", "setResultKey", "(Ljava/lang/String;)V", "Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;", "getParentStateProvider", "()Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;", "setParentStateProvider", "(Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;)V", "Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;", "getParentActionDispatcher", "()Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;", "setParentActionDispatcher", "(Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;)V", "parentId", "getParentId", "setParentId", "bottomSheetViewForWrapContent", "Landroid/view/View;", "sheetContentReadyCalled", "Z", "heightCacheKey", "Ljava/lang/Integer;", "appliedSeedHeightPx", "Lcom/paytm/sprint/sdk/sdui/actions/SprintSheetDebugInfo;", "sheetDebugInfo", "Lcom/paytm/sprint/sdk/sdui/actions/SprintSheetDebugInfo;", "pendingDismissCause", "Companion", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class SprintBottomSheetFragment extends p562sd.W7Cnq5 {
    private static final String ARG_MODEL = "sprint_model";
    private static final String ARG_PARENT_ID = "parent_id";
    private static final String ARG_RESULT_KEY = "result_key";
    private static final String ARG_SEED_HEIGHT_PX = "seed_height_px";
    private Integer appliedSeedHeightPx;
    private View bottomSheetViewForWrapContent;
    private String heightCacheKey;
    private SprintModelParcelable model;
    private ActionDispatcher parentActionDispatcher;
    private String parentId;
    private StateProvider parentStateProvider;
    private String pendingDismissCause;
    private String resultKey;
    private Integer seedHeightPx;
    private boolean sheetContentReadyCalled;
    private final SprintSheetDebugInfo sheetDebugInfo = new SprintSheetDebugInfo();

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\n\u0010\u0012\u001a\u00060\u0013j\u0002`\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0002\u0010\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/paytm/sprint/sdk/SprintBottomSheetFragment$Companion;", "", "<init>", "()V", "ARG_MODEL", "", "ARG_RESULT_KEY", "ARG_PARENT_ID", "ARG_SEED_HEIGHT_PX", "newInstance", "Lcom/paytm/sprint/sdk/SprintBottomSheetFragment;", "activity", "Landroidx/fragment/app/FragmentActivity;", "model", "Lcom/paytm/sprint/sdk/SprintModelParcelable;", "resultKey", "parentStateProvider", "Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;", "parentActionDispatcher", "Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;", "Lcom/paytm/sprint/sdk/ActionDispatcher;", "seedHeightPx", "", "(Landroidx/fragment/app/FragmentActivity;Lcom/paytm/sprint/sdk/SprintModelParcelable;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;Ljava/lang/Integer;)Lcom/paytm/sprint/sdk/SprintBottomSheetFragment;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ SprintBottomSheetFragment newInstance$default(Companion companion, FragmentActivity fragmentActivity, SprintModelParcelable sprintModelParcelable, String str, StateProvider stateProvider, ActionDispatcher actionDispatcher, Integer num, int i10, Object obj) {
            if ((i10 & 32) != 0) {
                num = null;
            }
            return companion.newInstance(fragmentActivity, sprintModelParcelable, str, stateProvider, actionDispatcher, num);
        }

        public final SprintBottomSheetFragment newInstance(FragmentActivity activity, SprintModelParcelable model, String resultKey, StateProvider parentStateProvider, ActionDispatcher parentActionDispatcher, Integer seedHeightPx) {
            SprintBottomSheetFragment sprintBottomSheetFragment;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(resultKey, "resultKey");
            Intrinsics.checkNotNullParameter(parentStateProvider, "parentStateProvider");
            Intrinsics.checkNotNullParameter(parentActionDispatcher, "parentActionDispatcher");
            String str = model.getExtras().get("screen");
            SprintConfig config = SprintSDK.INSTANCE.getConfig();
            SprintPresentationHooks presentationHooks = config != null ? config.getPresentationHooks() : null;
            AndroidSprintPresentationHooks androidSprintPresentationHooks = presentationHooks instanceof AndroidSprintPresentationHooks ? (AndroidSprintPresentationHooks) presentationHooks : null;
            SprintAndroidBottomSheetFactory sprintBottomSheetFactory = androidSprintPresentationHooks != null ? androidSprintPresentationHooks.getSprintBottomSheetFactory() : null;
            if (sprintBottomSheetFactory == null || (sprintBottomSheetFragment = sprintBottomSheetFactory.createBottomSheet(model, str)) == null) {
                sprintBottomSheetFragment = new SprintBottomSheetFragment();
            }
            SprintBottomSheetFragment sprintBottomSheetFragment2 = sprintBottomSheetFragment;
            sprintBottomSheetFragment2.configure$sprint_sdk_release(activity, model, resultKey, parentStateProvider, parentActionDispatcher, seedHeightPx);
            return sprintBottomSheetFragment2;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintBottomSheetFragment$SheetContent$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 implements Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> {
        final /* synthetic */ kotlinx.coroutines.QLaNltKD $callbackScope;
        final /* synthetic */ SprintModel $model;
        final /* synthetic */ Function1<Double, Unit> $onSheetContentHeight;
        final /* synthetic */ ActionDispatcher $parentActionDispatcher;
        final /* synthetic */ StateProvider $parentStateProvider;
        final /* synthetic */ String $resultKey;
        final /* synthetic */ SprintBottomSheetFragment this$0;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(SprintModel sprintModel, String str, StateProvider stateProvider, ActionDispatcher actionDispatcher, kotlinx.coroutines.QLaNltKD qLaNltKD, SprintBottomSheetFragment sprintBottomSheetFragment, Function1<? super Double, Unit> function1) {
            this.$model = sprintModel;
            this.$resultKey = str;
            this.$parentStateProvider = stateProvider;
            this.$parentActionDispatcher = actionDispatcher;
            this.$callbackScope = qLaNltKD;
            this.this$0 = sprintBottomSheetFragment;
            this.$onSheetContentHeight = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(SprintBottomSheetFragment sprintBottomSheetFragment) {
            sprintBottomSheetFragment.pendingDismissCause = "action";
            sprintBottomSheetFragment.dismiss();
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
                androidx.compose.runtime.Gyx10a.rrOpSI(-900162805, i10, -1, "com.paytm.sprint.sdk.SprintBottomSheetFragment.SheetContent.<anonymous> (SprintBottomSheetFragment.kt:451)");
            }
            SprintModel sprintModel = this.$model;
            String str = this.$resultKey;
            StateProvider stateProvider = this.$parentStateProvider;
            ActionDispatcher actionDispatcher = this.$parentActionDispatcher;
            kotlinx.coroutines.QLaNltKD qLaNltKD = this.$callbackScope;
            sFMiYa.rJCQt16(-2033687825);
            boolean zANB31q = sFMiYa.aNB31q(this.this$0);
            final SprintBottomSheetFragment sprintBottomSheetFragment = this.this$0;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: com.paytm.sprint.sdk.U080F
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SprintBottomSheetFragment.AnonymousClass1.invoke$lambda$1$lambda$0(sprintBottomSheetFragment);
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            SprintL2ScreenKt.SprintL2Screen(sprintModel, str, stateProvider, actionDispatcher, qLaNltKD, (Function0) objSgXstV, this.$onSheetContentHeight, null, null, null, null, null, null, null, null, null, null, sFMiYa, 0, 0, 130944);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    public static /* synthetic */ void configure$sprint_sdk_release$default(SprintBottomSheetFragment sprintBottomSheetFragment, FragmentActivity fragmentActivity, SprintModelParcelable sprintModelParcelable, String str, StateProvider stateProvider, ActionDispatcher actionDispatcher, Integer num, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: configure");
        }
        if ((i10 & 32) != 0) {
            num = null;
        }
        sprintBottomSheetFragment.configure$sprint_sdk_release(fragmentActivity, sprintModelParcelable, str, stateProvider, actionDispatcher, num);
    }

    private final boolean isSheetDebugMode(Map<String, String> extras) {
        if (SprintDebugMode.INSTANCE.isEnabled()) {
            return true;
        }
        String str = extras.get("debugMode");
        return str != null ? Intrinsics.areEqual(StringsKt.toBooleanStrictOrNull(str), Boolean.TRUE) : false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:105:0x0270  */
    /* JADX WARN: Code duplicated, block: B:108:0x0290  */
    /* JADX WARN: Code duplicated, block: B:111:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:112:0x02a7  */
    /* JADX WARN: Type inference failed for: r2v34, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r6v8, types: [T, java.lang.Integer] */
    public static final void onCreateDialog$lambda$12(Map map, BottomSheetDialog bottomSheetDialog, SprintBottomSheetFragment sprintBottomSheetFragment, DialogInterface dialogInterface) {
        int iIntValue;
        final SprintBottomSheetFragment sprintBottomSheetFragment2;
        boolean z10;
        float f10;
        Float fValueOf;
        boolean z11;
        String str;
        Float floatOrNull;
        String str2;
        Float floatOrNull2;
        xg1i86h.N1vNRFSd n1vNRFSdOsx7Pl0E;
        SprintColorDelegate colorDelegate;
        SprintConfig config = SprintSDK.INSTANCE.getConfig();
        boolean zIsDarkMode = (config == null || (colorDelegate = config.getColorDelegate()) == null) ? false : colorDelegate.isDarkMode();
        Integer numResolveNavBarColorArgb = NavBarColorKt.resolveNavBarColorArgb(map);
        if (numResolveNavBarColorArgb != null) {
            iIntValue = numResolveNavBarColorArgb.intValue();
        } else {
            iIntValue = zIsDarkMode ? p497q7.SFMiYa.QR_KEY_BLACK : -1;
        }
        int i10 = iIntValue;
        Window window = bottomSheetDialog.getWindow();
        if (window != null) {
            window.setNavigationBarColor(i10);
            PxxW8Q1 pxxW8Q1AXYSYCVY = androidx.core.view.ZIAa4n.aXYSYCVY(window, window.getDecorView());
            pxxW8Q1AXYSYCVY.ivfTYNl(!zIsDarkMode);
            pxxW8Q1AXYSYCVY.zDWsfFRp(!zIsDarkMode);
        }
        final View viewFindViewById = bottomSheetDialog.findViewById(g13xi.W7Cnq5.design_bottom_sheet);
        if (viewFindViewById != null) {
            final BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
            Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
            final Ref.IntRef intRef = new Ref.IntRef();
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            if (Build.VERSION.SDK_INT >= 35) {
                androidx.core.view.HTDmd hTDmdZ3luKc = androidx.core.view.B7egvu.z3luKc(viewFindViewById);
                intRef.element = (hTDmdZ3luKc == null || (n1vNRFSdOsx7Pl0E = hTDmdZ3luKc.osx7Pl0E(androidx.core.view.HTDmd.VI3TfJlk.osx7Pl0E())) == null) ? 0 : n1vNRFSdOsx7Pl0E.zDWsfFRp;
                sprintBottomSheetFragment2 = sprintBottomSheetFragment;
                final Function0 function0 = new Function0() { // from class: com.paytm.sprint.sdk.Bv3FS
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SprintBottomSheetFragment.onCreateDialog$lambda$12$lambda$6(intRef, viewFindViewById, objectRef, bottomSheetBehaviorFrom, objectRef2, sprintBottomSheetFragment2);
                    }
                };
                function0.invoke();
                viewFindViewById.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.paytm.sprint.sdk.VVpVRy
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
                        function0.invoke();
                    }
                });
            } else {
                sprintBottomSheetFragment2 = sprintBottomSheetFragment;
            }
            if (!Intrinsics.areEqual(map.get("sheet_transparent_background"), "true")) {
                viewFindViewById.setBackgroundColor(i10);
            }
            if (Intrinsics.areEqual(map.get("sheet_transparent_background"), "true")) {
                viewFindViewById.setBackgroundDrawable(new ColorDrawable(0));
            }
            String str3 = (String) map.get("sheet_dim");
            Window window2 = bottomSheetDialog.getWindow();
            if (window2 != null) {
                if (Intrinsics.areEqual(str3, SDKConstants.FALSE)) {
                    z10 = true;
                } else {
                    z10 = true;
                    if (!Intrinsics.areEqual(str3, "0")) {
                        if (str3 != null) {
                            Float floatOrNull3 = StringsKt.toFloatOrNull(str3);
                            float fCoerceIn = floatOrNull3 != null ? RangesKt.coerceIn(floatOrNull3.floatValue(), 0.0f, 1.0f) : 0.5f;
                            WindowManager.LayoutParams attributes = window2.getAttributes();
                            if (attributes != null) {
                                attributes.dimAmount = fCoerceIn;
                            } else {
                                attributes = null;
                            }
                            window2.setAttributes(attributes);
                        }
                    }
                }
                window2.clearFlags(2);
            } else {
                z10 = true;
            }
            bottomSheetBehaviorFrom.setDraggable(!Intrinsics.areEqual(map.get("sheet_draggable"), SDKConstants.FALSE));
            if (Intrinsics.areEqual(map.get(BottomSheetDismissPolicyKt.SHEET_SKIP_HALF_EXPANDED_EXTRA_KEY), "true")) {
                bottomSheetBehaviorFrom.setFitToContents(z10);
                bottomSheetBehaviorFrom.setState(3);
            }
            String str4 = (String) map.get(BottomSheetDismissPolicyKt.SHEET_HEIGHT_EXTRA_KEY);
            if (!Intrinsics.areEqual(str4, "wrap_content")) {
                if (str4 != null) {
                    Float floatOrNull4 = StringsKt.toFloatOrNull(str4);
                    if (floatOrNull4 != null) {
                        f10 = 0.0f;
                        fValueOf = Float.valueOf(RangesKt.coerceIn(floatOrNull4.floatValue(), 0.0f, 1.0f));
                    } else {
                        f10 = 0.0f;
                        fValueOf = null;
                    }
                    if (fValueOf != null && fValueOf.floatValue() > f10) {
                        int iFloatValue = (int) (sprintBottomSheetFragment2.getResources().getDisplayMetrics().heightPixels * fValueOf.floatValue());
                        objectRef.element = Integer.valueOf(iFloatValue);
                        bottomSheetBehaviorFrom.setPeekHeight(iFloatValue);
                        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.height = iFloatValue;
                        }
                        z11 = true;
                        bottomSheetBehaviorFrom.setFitToContents(true);
                        bottomSheetBehaviorFrom.setState(3);
                        viewFindViewById.requestLayout();
                    }
                }
                if (BottomSheetDismissPolicyKt.shouldSkipCollapsedForSwipeDismiss(map)) {
                    bottomSheetBehaviorFrom.setHideable(z11);
                    bottomSheetBehaviorFrom.setSkipCollapsed(z11);
                }
                sprintBottomSheetFragment2.sheetDebugInfo.setPeekHeightPx(Integer.valueOf(bottomSheetBehaviorFrom.getPeekHeight()));
                sprintBottomSheetFragment2.sheetDebugInfo.setSeedHeightPx(sprintBottomSheetFragment2.appliedSeedHeightPx);
                if (sprintBottomSheetFragment2.isSheetDebugMode(map)) {
                    bottomSheetBehaviorFrom.addBottomSheetCallback(new BottomSheetBehavior.W7Cnq5() { // from class: com.paytm.sprint.sdk.SprintBottomSheetFragment$onCreateDialog$1$5
                        private boolean dragged;

                        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
                        public void onSlide(View sheet, float slideOffset) {
                            Intrinsics.checkNotNullParameter(sheet, "sheet");
                        }

                        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
                        public void onStateChanged(View sheet, int newState) {
                            Intrinsics.checkNotNullParameter(sheet, "sheet");
                            if (newState == 1) {
                                this.dragged = true;
                                return;
                            }
                            if (newState == 3) {
                                this.dragged = false;
                                return;
                            }
                            if (newState != 4) {
                                if (newState == 5 && this.dragged) {
                                    this.this$0.pendingDismissCause = "swipe";
                                    return;
                                }
                                return;
                            }
                            if (bottomSheetBehaviorFrom.getPeekHeight() == 0) {
                                SprintLogger sprintLogger = SprintLogger.INSTANCE;
                                SprintBottomSheetFragment sprintBottomSheetFragment3 = this.this$0;
                                SprintLogger.Level level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "SprintSheet", "[bs key=" + sprintBottomSheetFragment3.heightCacheKey + "] settled COLLAPSED at peekHeight=0 — sheet is invisible but not dismissed");
                                }
                            }
                        }
                    });
                }
                str = (String) map.get("sheet_corner_radius");
                if (str != null) {
                    floatOrNull = StringsKt.toFloatOrNull(str);
                } else {
                    floatOrNull = null;
                }
                if (floatOrNull != null || floatOrNull.floatValue() <= 0.0f) {
                }
                float fApplyDimension = TypedValue.applyDimension(1, floatOrNull.floatValue(), sprintBottomSheetFragment2.getResources().getDisplayMetrics());
                q2br1ibc.SFMiYa sFMiYaUTIfLNK0 = q2br1ibc.SFMiYa.eszJ2B0a().gA0EO(0, fApplyDimension).d3penA(0, fApplyDimension).oyaOvpOs(0, 0.0f).eImdmIyv(0, 0.0f).uTIfLNK0();
                Intrinsics.checkNotNullExpressionValue(sFMiYaUTIfLNK0, "build(...)");
                Drawable background = viewFindViewById.getBackground();
                q2br1ibc.HicDZW hicDZW = background instanceof q2br1ibc.HicDZW ? (q2br1ibc.HicDZW) background : null;
                if (hicDZW != null) {
                    hicDZW.setShapeAppearanceModel(sFMiYaUTIfLNK0);
                } else {
                    int i11 = Intrinsics.areEqual(map.get("sheet_transparent_background"), "true") ? 0 : i10;
                    q2br1ibc.HicDZW hicDZW2 = new q2br1ibc.HicDZW(sFMiYaUTIfLNK0);
                    hicDZW2.setTint(i11);
                    viewFindViewById.setBackground(hicDZW2);
                }
                viewFindViewById.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
                viewFindViewById.setClipToOutline(true);
                return;
            }
            sprintBottomSheetFragment2.bottomSheetViewForWrapContent = viewFindViewById;
            Integer num = sprintBottomSheetFragment2.seedHeightPx;
            String str5 = (String) map.get("sheet_loading_height");
            float fCoerceIn2 = (str5 == null || (floatOrNull2 = StringsKt.toFloatOrNull(str5)) == null) ? 0.25f : RangesKt.coerceIn(floatOrNull2.floatValue(), 0.1f, 1.0f);
            int iResolveModalSeedHeightPx = SprintModalHeightCache.INSTANCE.resolveModalSeedHeightPx(num, fCoerceIn2, sprintBottomSheetFragment2.getResources().getDisplayMetrics().heightPixels);
            String str6 = sprintBottomSheetFragment2.heightCacheKey;
            String str7 = (String) map.get("screen");
            if (str7 == null) {
                str7 = Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER;
            }
            if (num == null || num.intValue() <= 0) {
                str2 = "fraction=" + fCoerceIn2;
            } else {
                str2 = p497q7.SFMiYa.ORDER_SUMMARY_IS_FROM_CACHE;
            }
            SprintModalHeightCacheKt.logModalHeight("[bs key=" + str6 + " screen=" + str7 + "] seed applied " + iResolveModalSeedHeightPx + "px (source=" + str2 + ") navBar=" + intRef.element);
            sprintBottomSheetFragment2.appliedSeedHeightPx = Integer.valueOf(iResolveModalSeedHeightPx);
            objectRef2.element = Integer.valueOf(iResolveModalSeedHeightPx);
            ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = iResolveModalSeedHeightPx;
            }
            bottomSheetBehaviorFrom.setPeekHeight(0);
            bottomSheetBehaviorFrom.setFitToContents(true);
            bottomSheetBehaviorFrom.setState(3);
            viewFindViewById.requestLayout();
            View view = sprintBottomSheetFragment2.getView();
            ViewGroup.LayoutParams layoutParams3 = view != null ? view.getLayoutParams() : null;
            FrameLayout.LayoutParams layoutParams4 = layoutParams3 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams3 : null;
            if (layoutParams4 != null) {
                layoutParams4.gravity = 80;
                View view2 = sprintBottomSheetFragment2.getView();
                if (view2 != null) {
                    view2.setLayoutParams(layoutParams4);
                }
            }
            z11 = true;
            if (BottomSheetDismissPolicyKt.shouldSkipCollapsedForSwipeDismiss(map)) {
                bottomSheetBehaviorFrom.setHideable(z11);
                bottomSheetBehaviorFrom.setSkipCollapsed(z11);
            }
            sprintBottomSheetFragment2.sheetDebugInfo.setPeekHeightPx(Integer.valueOf(bottomSheetBehaviorFrom.getPeekHeight()));
            sprintBottomSheetFragment2.sheetDebugInfo.setSeedHeightPx(sprintBottomSheetFragment2.appliedSeedHeightPx);
            if (sprintBottomSheetFragment2.isSheetDebugMode(map)) {
                bottomSheetBehaviorFrom.addBottomSheetCallback(new BottomSheetBehavior.W7Cnq5() { // from class: com.paytm.sprint.sdk.SprintBottomSheetFragment$onCreateDialog$1$5
                    private boolean dragged;

                    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
                    public void onSlide(View sheet, float slideOffset) {
                        Intrinsics.checkNotNullParameter(sheet, "sheet");
                    }

                    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
                    public void onStateChanged(View sheet, int newState) {
                        Intrinsics.checkNotNullParameter(sheet, "sheet");
                        if (newState == 1) {
                            this.dragged = true;
                            return;
                        }
                        if (newState == 3) {
                            this.dragged = false;
                            return;
                        }
                        if (newState != 4) {
                            if (newState == 5 && this.dragged) {
                                this.this$0.pendingDismissCause = "swipe";
                                return;
                            }
                            return;
                        }
                        if (bottomSheetBehaviorFrom.getPeekHeight() == 0) {
                            SprintLogger sprintLogger = SprintLogger.INSTANCE;
                            SprintBottomSheetFragment sprintBottomSheetFragment3 = this.this$0;
                            SprintLogger.Level level = SprintLogger.Level.WARN;
                            if (sprintLogger.isEnabled(level)) {
                                sprintLogger.log(level, "SprintSheet", "[bs key=" + sprintBottomSheetFragment3.heightCacheKey + "] settled COLLAPSED at peekHeight=0 — sheet is invisible but not dismissed");
                            }
                        }
                    }
                });
            }
            str = (String) map.get("sheet_corner_radius");
            if (str != null) {
                floatOrNull = StringsKt.toFloatOrNull(str);
            } else {
                floatOrNull = null;
            }
            if (floatOrNull != null) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit onCreateDialog$lambda$12$lambda$6(Ref.IntRef intRef, View view, Ref.ObjectRef objectRef, BottomSheetBehavior bottomSheetBehavior, Ref.ObjectRef objectRef2, SprintBottomSheetFragment sprintBottomSheetFragment) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        int i10 = Build.VERSION.SDK_INT;
        int i11 = intRef.element;
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        int iSheetNavBarOverlapPx = BottomSheetNavBarInsetKt.sheetNavBarOverlapPx(i10, i11, view2 != null ? BottomSheetNavBarInsetKt.bottomOnScreenPx(view2) : 0, BottomSheetNavBarInsetKt.windowBottomPx(view));
        BottomSheetNavBarInsetKt.applySheetNavBarPadding(view, iSheetNavBarOverlapPx);
        Integer num = (Integer) objectRef.element;
        if (num != null && ((layoutParams2 = view.getLayoutParams()) == null || layoutParams2.height != num.intValue() + iSheetNavBarOverlapPx)) {
            bottomSheetBehavior.setPeekHeight(num.intValue() + iSheetNavBarOverlapPx);
            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
            if (layoutParams3 != null) {
                layoutParams3.height = num.intValue() + iSheetNavBarOverlapPx;
            }
            view.requestLayout();
        }
        Integer num2 = (Integer) objectRef2.element;
        if (num2 != null && !sprintBottomSheetFragment.sheetContentReadyCalled && ((layoutParams = view.getLayoutParams()) == null || layoutParams.height != num2.intValue() + iSheetNavBarOverlapPx)) {
            ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
            if (layoutParams4 != null) {
                layoutParams4.height = num2.intValue() + iSheetNavBarOverlapPx;
            }
            view.requestLayout();
        }
        return Unit.INSTANCE;
    }

    public void SheetContent(SprintModel model, String resultKey, StateProvider parentStateProvider, ActionDispatcher parentActionDispatcher, Function1<? super Double, Unit> function1, Function1<? super SheetHeightCacheInfo, Unit> function2, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        Object objAXYSYCVY;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(resultKey, "resultKey");
        Intrinsics.checkNotNullParameter(parentStateProvider, "parentStateProvider");
        Intrinsics.checkNotNullParameter(parentActionDispatcher, "parentActionDispatcher");
        sFMiYa.rJCQt16(676419531);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(676419531, i10, -1, "com.paytm.sprint.sdk.SprintBottomSheetFragment.SheetContent (SprintBottomSheetFragment.kt:442)");
        }
        sFMiYa.rJCQt16(1564805868);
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
        sFMiYa.rJCQt16(1564808851);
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
        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{PlatformContextKt.getLocalFragmentActivity().zDWsfFRp(fragmentActivity), PlatformContextKt.getLocalOnSheetContentHeight().zDWsfFRp(function1), PlatformContextKt.getLocalOnSheetHeightCache().zDWsfFRp(function2)}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-900162805, true, new AnonymousClass1(model, resultKey, parentStateProvider, parentActionDispatcher, (kotlinx.coroutines.QLaNltKD) objSgXstV2, this, function1), sFMiYa, 54), sFMiYa, androidx.compose.runtime.HTDmd.rjljd6i | 48);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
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

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (this.pendingDismissCause == null) {
            this.pendingDismissCause = "back/outside";
        }
        super.onCancel(dialog);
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
        SprintModelParcelable sprintModelParcelable = this.model;
        if (sprintModelParcelable != null) {
            this.heightCacheKey = SprintModalHeightCache.INSTANCE.generateCacheKey(sprintModelParcelable, "bs");
        }
        this.sheetDebugInfo.setCacheKey(this.heightCacheKey);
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

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        final Map<String, String> mapEmptyMap;
        SprintModel sprintModel;
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        final BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        SprintModelParcelable sprintModelParcelable = this.model;
        if (sprintModelParcelable == null || (sprintModel = sprintModelParcelable.toSprintModel()) == null || (mapEmptyMap = sprintModel.getExtras()) == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.paytm.sprint.sdk.SFMiYa
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                SprintBottomSheetFragment.onCreateDialog$lambda$12(mapEmptyMap, bottomSheetDialog, this, dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1961564474, true, new SprintBottomSheetFragment$onCreateView$1$1(this)));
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

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Map<String, String> mapEmptyMap;
        SprintModel sprintModel;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        SprintModelParcelable sprintModelParcelable = this.model;
        if (sprintModelParcelable == null || (sprintModel = sprintModelParcelable.toSprintModel()) == null || (mapEmptyMap = sprintModel.getExtras()) == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        if (isSheetDebugMode(mapEmptyMap)) {
            SprintLogger sprintLogger = SprintLogger.INSTANCE;
            SprintLogger.Level level = SprintLogger.Level.INFO;
            if (sprintLogger.isEnabled(level)) {
                String str = this.heightCacheKey;
                String str2 = this.pendingDismissCause;
                if (str2 == null) {
                    str2 = "programmatic";
                }
                sprintLogger.log(level, "SprintSheet", "[bs key=" + str + "] dismissed: " + str2);
            }
        }
        super.onDismiss(dialog);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        SprintModel sprintModel;
        Map<String, String> extras;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        SprintModelParcelable sprintModelParcelable = this.model;
        if (Intrinsics.areEqual((sprintModelParcelable == null || (sprintModel = sprintModelParcelable.toSprintModel()) == null || (extras = sprintModel.getExtras()) == null) ? null : extras.get(BottomSheetDismissPolicyKt.SHEET_HEIGHT_EXTRA_KEY), "wrap_content")) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = -2;
            }
            view.requestLayout();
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
            bundle.putInt(SMGb.JiXqyvvXibqo, seedHeightPx.intValue());
        }
        setArguments(bundle);
        this.resultKey = resultKey;
        this.parentStateProvider = parentStateProvider;
        this.parentActionDispatcher = parentActionDispatcher;
        this.parentId = string;
    }
}
