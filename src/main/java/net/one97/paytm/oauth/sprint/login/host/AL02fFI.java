package net.one97.paytm.oauth.sprint.login.host;

import android.app.Activity;
import android.content.Context;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.runtime.ANdw3bYe;
import androidx.compose.runtime.AjKBk;
import androidx.compose.runtime.HTDmd;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.FragmentActivity;
import com.paytm.sprint.sdk.SprintBottomSheetFragment;
import com.paytm.sprint.sdk.SprintL2ScreenKt;
import com.paytm.sprint.sdk.SprintModel;
import com.paytm.sprint.sdk.sdui.actions.ActionDispatcher;
import com.paytm.sprint.sdk.sdui.actions.DefaultStateProvider;
import com.paytm.sprint.sdk.sdui.actions.PlatformContextKt;
import com.paytm.sprint.sdk.sdui.actions.StateProvider;
import com.paytm.sprint.sdk.sdui.dependencies.SprintScreenDependencies;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import net.one97.paytm.oauth.sprint.login.layout.CuakH3s9;
import net.one97.paytm.oauth.sprint.login.layout.Db8eU7XV;
import net.one97.paytm.oauth.sprint.login.layout.IvVqPzQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\b\u0017\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003J[\u0010\u0014\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000f2\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000fH\u0015¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u001a²\u0006\u000e\u0010\u0019\u001a\u00020\u00188\n@\nX\u008a\u008e\u0002"}, d2 = {"Lnet/one97/paytm/oauth/sprint/login/host/AL02fFI;", "Lcom/paytm/sprint/sdk/SprintBottomSheetFragment;", "<init>", "()V", "", "onStart", "onStop", "Lcom/paytm/sprint/sdk/SprintModel;", "model", "", "resultKey", "Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;", "parentStateProvider", "Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;", "parentActionDispatcher", "Lkotlin/Function1;", "", "onSheetContentHeight", "Lcom/paytm/sprint/sdk/sdui/actions/SheetHeightCacheInfo;", "onSheetHeightCache", "SheetContent", "(Lcom/paytm/sprint/sdk/SprintModel;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/SFMiYa;I)V", "njNibPNp", "MY3jR", "", "localeRefreshEpoch", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class AL02fFI extends SprintBottomSheetFragment {
    public static final net.one97.paytm.oauth.sprint.login.layout.Lx1jI vo5p9AUA = new net.one97.paytm.oauth.sprint.login.layout.Lx1jI();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function2 {
        public final /* synthetic */ SprintScreenDependencies dNE3s;
        public final /* synthetic */ AL02fFI fdmP9GD;
        public final /* synthetic */ StateProvider gmzPK;
        public final /* synthetic */ SprintModel njNibPNp;
        public final /* synthetic */ List pz7TsV;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ Function1 vskcqLTQ;
        public final /* synthetic */ kotlinx.coroutines.QLaNltKD xINpNt2d;
        public final /* synthetic */ ActionDispatcher zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ SprintScreenDependencies dNE3s;
            public final /* synthetic */ AL02fFI fdmP9GD;
            public final /* synthetic */ StateProvider gmzPK;
            public final /* synthetic */ SprintModel njNibPNp;
            public final /* synthetic */ List pz7TsV;
            public final /* synthetic */ String vo5p9AUA;
            public final /* synthetic */ Function1 vskcqLTQ;
            public final /* synthetic */ kotlinx.coroutines.QLaNltKD xINpNt2d;
            public final /* synthetic */ ActionDispatcher zYD7SXW6;

            public MY3jR(SprintModel sprintModel, String str, StateProvider stateProvider, ActionDispatcher actionDispatcher, kotlinx.coroutines.QLaNltKD qLaNltKD, AL02fFI aL02fFI, Function1 function1, List list, SprintScreenDependencies sprintScreenDependencies) {
                this.njNibPNp = sprintModel;
                this.vo5p9AUA = str;
                this.gmzPK = stateProvider;
                this.zYD7SXW6 = actionDispatcher;
                this.xINpNt2d = qLaNltKD;
                this.fdmP9GD = aL02fFI;
                this.vskcqLTQ = function1;
                this.pz7TsV = list;
                this.dNE3s = sprintScreenDependencies;
            }

            public static final Unit eLbhX59K(AL02fFI aL02fFI) {
                aL02fFI.dismiss();
                return Unit.INSTANCE;
            }

            public final void aXYSYCVY(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1038143132, i10, -1, "net.one97.paytm.oauth.sprint.login.host.OAuthLoginSprintBottomSheetFragment.SheetContent.<anonymous>.<anonymous> (OAuthLoginSprintBottomSheetFragment.kt:129)");
                }
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = Wg91SLQ.osx7Pl0E(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
                SprintModel sprintModel = this.njNibPNp;
                String str = this.vo5p9AUA;
                StateProvider stateProvider = this.gmzPK;
                ActionDispatcher actionDispatcher = this.zYD7SXW6;
                kotlinx.coroutines.QLaNltKD qLaNltKD = this.xINpNt2d;
                final AL02fFI aL02fFI = this.fdmP9GD;
                Function1 function1 = this.vskcqLTQ;
                List list = this.pz7TsV;
                SprintScreenDependencies sprintScreenDependencies = this.dNE3s;
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhOsx7Pl0E);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
                Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
                if (sFMiYa.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa.rjljd6i();
                if (sFMiYa.eImdmIyv()) {
                    sFMiYa.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYa.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
                Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                Map mapAXYSYCVY = IvVqPzQ.eszJ2B0a.aXYSYCVY();
                sFMiYa.rJCQt16(1120505190);
                boolean zMTWLV = sFMiYa.mTWLV(aL02fFI);
                Object objSgXstV = sFMiYa.sgXstV();
                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.oauth.sprint.login.host.VX4rr
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AL02fFI.AAnYcst.MY3jR.eLbhX59K(aL02fFI);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                sFMiYa.uYRSwDm();
                SprintL2ScreenKt.SprintL2Screen(sprintModel, str, stateProvider, actionDispatcher, qLaNltKD, (Function0) objSgXstV, function1, null, list, null, null, sprintScreenDependencies, null, null, null, mapAXYSYCVY, null, sFMiYa, SprintModel.$stable | (ActionDispatcher.$stable << 9), SprintScreenDependencies.$stable << 3, 95872);
                sFMiYa.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                aXYSYCVY((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        public AAnYcst(SprintModel sprintModel, String str, StateProvider stateProvider, ActionDispatcher actionDispatcher, kotlinx.coroutines.QLaNltKD qLaNltKD, AL02fFI aL02fFI, Function1 function1, List list, SprintScreenDependencies sprintScreenDependencies) {
            this.njNibPNp = sprintModel;
            this.vo5p9AUA = str;
            this.gmzPK = stateProvider;
            this.zYD7SXW6 = actionDispatcher;
            this.xINpNt2d = qLaNltKD;
            this.fdmP9GD = aL02fFI;
            this.vskcqLTQ = function1;
            this.pz7TsV = list;
            this.dNE3s = sprintScreenDependencies;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1107459701, i10, -1, "net.one97.paytm.oauth.sprint.login.host.OAuthLoginSprintBottomSheetFragment.SheetContent.<anonymous> (OAuthLoginSprintBottomSheetFragment.kt:128)");
            }
            p714xg.GU39Hcg.aXYSYCVY(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1038143132, true, new MY3jR(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, this.vskcqLTQ, this.pz7TsV, this.dNE3s), sFMiYa, 54), sFMiYa, 6);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements androidx.compose.runtime.UvR31Td {
        public final /* synthetic */ androidx.lifecycle.XR9Xco aXYSYCVY;
        public final /* synthetic */ androidx.lifecycle.RkdvoZ eszJ2B0a;

        public RFQ3AA8(androidx.lifecycle.RkdvoZ rkdvoZ, androidx.lifecycle.XR9Xco xR9Xco) {
            this.eszJ2B0a = rkdvoZ;
            this.aXYSYCVY = xR9Xco;
        }

        @Override // androidx.compose.runtime.UvR31Td
        public void dispose() {
            this.eszJ2B0a.getLifecycle().zDWsfFRp(this.aXYSYCVY);
        }
    }

    public static final int eKMa02P(AjKBk ajKBk) {
        return ajKBk.zDWsfFRp();
    }

    public static final void nZA6mbkU(AjKBk ajKBk, int i10) {
        ajKBk.dUI84(i10);
    }

    public static final Activity ncaY0ovd(Function0 function0) {
        return (Activity) function0.invoke();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object, java.lang.String] */
    public static final void yhZm6(Context context, Ref.ObjectRef objectRef, AjKBk ajKBk, androidx.lifecycle.RkdvoZ rkdvoZ, androidx.lifecycle.VI3TfJlk.MY3jR event) {
        Intrinsics.checkNotNullParameter(rkdvoZ, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == androidx.lifecycle.VI3TfJlk.MY3jR.ON_RESUME) {
            p565sg.LNd998w lNd998w = p565sg.LNd998w.eszJ2B0a;
            Intrinsics.checkNotNull(context);
            ?? EszJ2B0a = lNd998w.eszJ2B0a(context);
            if (Intrinsics.areEqual((Object) EszJ2B0a, objectRef.element)) {
                return;
            }
            objectRef.element = EszJ2B0a;
            nZA6mbkU(ajKBk, eKMa02P(ajKBk) + 1);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.String] */
    public static final androidx.compose.runtime.UvR31Td zQo6G(final Context context, androidx.lifecycle.RkdvoZ rkdvoZ, final AjKBk ajKBk, androidx.compose.runtime.O0DWnU DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        p565sg.LNd998w lNd998w = p565sg.LNd998w.eszJ2B0a;
        Intrinsics.checkNotNull(context);
        objectRef.element = lNd998w.eszJ2B0a(context);
        androidx.lifecycle.XR9Xco xR9Xco = new androidx.lifecycle.XR9Xco() { // from class: net.one97.paytm.oauth.sprint.login.host.ZQB7k
            @Override // androidx.lifecycle.XR9Xco
            public final void onStateChanged(androidx.lifecycle.RkdvoZ rkdvoZ2, androidx.lifecycle.VI3TfJlk.MY3jR mY3jR) {
                AL02fFI.yhZm6(context, objectRef, ajKBk, rkdvoZ2, mY3jR);
            }
        };
        rkdvoZ.getLifecycle().eszJ2B0a(xR9Xco);
        return new RFQ3AA8(rkdvoZ, xR9Xco);
    }

    @Override // com.paytm.sprint.sdk.SprintBottomSheetFragment
    public void SheetContent(SprintModel model, String resultKey, StateProvider parentStateProvider, ActionDispatcher parentActionDispatcher, Function1 function1, Function1 function2, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(resultKey, "resultKey");
        Intrinsics.checkNotNullParameter(parentStateProvider, "parentStateProvider");
        Intrinsics.checkNotNullParameter(parentActionDispatcher, "parentActionDispatcher");
        sFMiYa.rJCQt16(-261953099);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-261953099, i10, -1, "net.one97.paytm.oauth.sprint.login.host.OAuthLoginSprintBottomSheetFragment.SheetContent (OAuthLoginSprintBottomSheetFragment.kt:64)");
        }
        sFMiYa.rJCQt16(1150531686);
        Object objSgXstV = sFMiYa.sgXstV();
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
        if (objSgXstV == mY3jR.eszJ2B0a()) {
            objSgXstV = getActivity();
            if (objSgXstV == null) {
                objSgXstV = null;
            }
            sFMiYa.z3luKc(objSgXstV);
        }
        final FragmentActivity fragmentActivity = (FragmentActivity) objSgXstV;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(1150533968);
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (objSgXstV2 == mY3jR.eszJ2B0a()) {
            FragmentActivity activity = getActivity();
            if (activity == null || (objSgXstV2 = androidx.lifecycle.IMpOqqn.eszJ2B0a(activity)) == null) {
                objSgXstV2 = kotlinx.coroutines.YcaGN.aXYSYCVY();
            }
            sFMiYa.z3luKc(objSgXstV2);
        }
        kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) objSgXstV2;
        sFMiYa.uYRSwDm();
        DefaultStateProvider defaultStateProvider = parentStateProvider instanceof DefaultStateProvider ? (DefaultStateProvider) parentStateProvider : null;
        sFMiYa.rJCQt16(1150538845);
        Object objSgXstV3 = sFMiYa.sgXstV();
        if (objSgXstV3 == mY3jR.eszJ2B0a()) {
            objSgXstV3 = new Function0() { // from class: net.one97.paytm.oauth.sprint.login.host.Kuh1mAB7
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AL02fFI.kizXFy(fragmentActivity);
                }
            };
            sFMiYa.z3luKc(objSgXstV3);
        }
        final Function0 function0 = (Function0) objSgXstV3;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(1150540806);
        Object objSgXstV4 = sFMiYa.sgXstV();
        if (objSgXstV4 == mY3jR.eszJ2B0a()) {
            objSgXstV4 = EY5bX.eszJ2B0a.aXYSYCVY(function0);
            sFMiYa.z3luKc(objSgXstV4);
        }
        List list = (List) objSgXstV4;
        sFMiYa.uYRSwDm();
        Context context = (Context) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
        final Context applicationContext = context.getApplicationContext();
        sFMiYa.rJCQt16(1150547293);
        Object objSgXstV5 = sFMiYa.sgXstV();
        if (objSgXstV5 == mY3jR.eszJ2B0a()) {
            objSgXstV5 = ANdw3bYe.eszJ2B0a(0);
            sFMiYa.z3luKc(objSgXstV5);
        }
        final AjKBk ajKBk = (AjKBk) objSgXstV5;
        sFMiYa.uYRSwDm();
        int iEKMa02P = eKMa02P(ajKBk);
        sFMiYa.rJCQt16(1150549624);
        boolean zN84TFkA9 = sFMiYa.n84TFkA9(iEKMa02P);
        Object objSgXstV6 = sFMiYa.sgXstV();
        if (zN84TFkA9 || objSgXstV6 == mY3jR.eszJ2B0a()) {
            p565sg.N1vNRFSd n1vNRFSd = p565sg.N1vNRFSd.eszJ2B0a;
            Intrinsics.checkNotNull(applicationContext);
            objSgXstV6 = n1vNRFSd.eszJ2B0a(applicationContext, eKMa02P(ajKBk));
            sFMiYa.z3luKc(objSgXstV6);
        }
        Object obj = (String) objSgXstV6;
        sFMiYa.uYRSwDm();
        final androidx.lifecycle.RkdvoZ rkdvoZ = (androidx.lifecycle.RkdvoZ) sFMiYa.gA0EO(androidx.lifecycle.compose.RFQ3AA8.eLbhX59K());
        sFMiYa.rJCQt16(1150557678);
        boolean zANB31q = sFMiYa.aNB31q(applicationContext) | sFMiYa.aNB31q(rkdvoZ);
        Object objSgXstV7 = sFMiYa.sgXstV();
        if (zANB31q || objSgXstV7 == mY3jR.eszJ2B0a()) {
            objSgXstV7 = new Function1() { // from class: net.one97.paytm.oauth.sprint.login.host.ECK8f
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return AL02fFI.zQo6G(applicationContext, rkdvoZ, ajKBk, (androidx.compose.runtime.O0DWnU) obj2);
                }
            };
            sFMiYa.z3luKc(objSgXstV7);
        }
        sFMiYa.uYRSwDm();
        androidx.compose.runtime.CWlPQz9u.aXYSYCVY(rkdvoZ, applicationContext, (Function1) objSgXstV7, sFMiYa, 0);
        sFMiYa.rJCQt16(1150578725);
        Object objSgXstV8 = sFMiYa.sgXstV();
        if (objSgXstV8 == mY3jR.eszJ2B0a()) {
            objSgXstV8 = p261ig.LNd998w.bsO5Vo();
            sFMiYa.z3luKc(objSgXstV8);
        }
        p261ig.LNd998w lNd998w = (p261ig.LNd998w) objSgXstV8;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(1150581645);
        boolean zMTWLV = sFMiYa.mTWLV(lNd998w) | ((((i10 & 14) ^ 6) > 4 && sFMiYa.mTWLV(model)) || (i10 & 6) == 4);
        Object objSgXstV9 = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV9 == mY3jR.eszJ2B0a()) {
            objSgXstV9 = net.one97.paytm.oauth.sprint.login.layout.NUIvmoc.eszJ2B0a.eszJ2B0a(model, lNd998w.hOK23P5(), lNd998w.rrOpSI());
            sFMiYa.z3luKc(objSgXstV9);
        }
        SprintModel sprintModel = (SprintModel) objSgXstV9;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(1150592234);
        Object objSgXstV10 = sFMiYa.sgXstV();
        if (objSgXstV10 == mY3jR.eszJ2B0a()) {
            objSgXstV10 = Db8eU7XV.zDWsfFRp(Db8eU7XV.eszJ2B0a, context, null, 2, null);
            sFMiYa.z3luKc(objSgXstV10);
        }
        Function1 function3 = (Function1) objSgXstV10;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(1150595720);
        Object objSgXstV11 = sFMiYa.sgXstV();
        if (objSgXstV11 == mY3jR.eszJ2B0a()) {
            objSgXstV11 = Db8eU7XV.aXYSYCVY(Db8eU7XV.eszJ2B0a, context, null, 2, null);
            sFMiYa.z3luKc(objSgXstV11);
        }
        Function1 function4 = (Function1) objSgXstV11;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(1150599455);
        boolean zMTWLV2 = sFMiYa.mTWLV(context);
        Object objSgXstV12 = sFMiYa.sgXstV();
        if (zMTWLV2 || objSgXstV12 == mY3jR.eszJ2B0a()) {
            objSgXstV12 = Db8eU7XV.q1ORKN(Db8eU7XV.eszJ2B0a, context, new Function0() { // from class: net.one97.paytm.oauth.sprint.login.host.ZTkvew3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AL02fFI.ncaY0ovd(function0);
                }
            }, null, 4, null);
            sFMiYa.z3luKc(objSgXstV12);
        }
        SprintScreenDependencies sprintScreenDependencies = (SprintScreenDependencies) objSgXstV12;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(1150608142);
        boolean zMTWLV3 = sFMiYa.mTWLV(sprintModel) | sFMiYa.mTWLV(sprintScreenDependencies) | sFMiYa.mTWLV(obj);
        Object objSgXstV13 = sFMiYa.sgXstV();
        if (zMTWLV3 || objSgXstV13 == mY3jR.eszJ2B0a()) {
            objSgXstV13 = Db8eU7XV.zPJpxWz(Db8eU7XV.eszJ2B0a, sprintModel, sprintScreenDependencies, vo5p9AUA, function3, function4, null, null, 96, null);
            sFMiYa.z3luKc(objSgXstV13);
        }
        sFMiYa.uYRSwDm();
        androidx.compose.runtime.LksRT6.aXYSYCVY(new HTDmd[]{PlatformContextKt.getLocalFragmentActivity().zDWsfFRp(fragmentActivity), PlatformContextKt.getLocalOnSheetContentHeight().zDWsfFRp(function1), PlatformContextKt.getLocalOnSheetHeightCache().zDWsfFRp(function2), CuakH3s9.eLbhX59K().zDWsfFRp(defaultStateProvider), p565sg.AAnYcst.eLbhX59K().zDWsfFRp(obj)}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1107459701, true, new AAnYcst(sprintModel, resultKey, parentStateProvider, parentActionDispatcher, qLaNltKD, this, function1, list, (SprintScreenDependencies) objSgXstV13), sFMiYa, 54), sFMiYa, HTDmd.rjljd6i | 48);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            UvR31Td.eszJ2B0a.eLbhX59K(activity);
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    public static final FragmentActivity kizXFy(FragmentActivity fragmentActivity) {
        return fragmentActivity;
    }
}
