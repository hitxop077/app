package com.paytm.sprint.sdk;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.FragmentActivity;
import com.paytm.sprint.sdk.color.SprintColorPalette;
import com.paytm.sprint.sdk.sdui.actions.Action;
import com.paytm.sprint.sdk.sdui.actions.DataConfig;
import com.paytm.sprint.sdk.sdui.actions.LayoutConfig;
import com.paytm.sprint.sdk.sdui.actions.PlatformContextKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0017\u0018\u0000 /2\u00020\u0001:\u0001/B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\tH\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001cH\u0015¢\u0006\u0004\b\u001e\u0010\u001fJ3\u0010'\u001a\u00020&2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u00040$H\u0014¢\u0006\u0004\b'\u0010(R$\u0010)\u001a\u0004\u0018\u00010\u001c8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00061²\u0006\u000e\u00100\u001a\u00020\"8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/paytm/sprint/sdk/SprintFragment;", "Lsd/HicDZW;", "<init>", "()V", "", "SprintFragmentRoot", "(Landroidx/compose/runtime/SFMiYa;I)V", "", "message", "Lkotlin/Function0;", "onBack", "SprintErrorView", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/SFMiYa;I)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lcom/paytm/sprint/sdk/SprintModelParcelable;", "parcel", "SprintFragmentBody", "(Lcom/paytm/sprint/sdk/SprintModelParcelable;Landroidx/compose/runtime/SFMiYa;I)V", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "action", "Lcom/paytm/sprint/sdk/SprintModel;", "currentModel", "Lkotlin/Function1;", "updateModel", "", "interceptSprintAction", "(Lcom/paytm/sprint/sdk/sdui/actions/Action;Lcom/paytm/sprint/sdk/SprintModel;Lkotlin/jvm/functions/Function1;)Z", "model", "Lcom/paytm/sprint/sdk/SprintModelParcelable;", "getModel", "()Lcom/paytm/sprint/sdk/SprintModelParcelable;", "setModel", "(Lcom/paytm/sprint/sdk/SprintModelParcelable;)V", "Companion", "sprintModel", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class SprintFragment extends p562sd.HicDZW {
    public static final String ARG_MODEL = "sprint_model";
    private SprintModelParcelable model;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJP\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0010J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/paytm/sprint/sdk/SprintFragment$Companion;", "", "<init>", "()V", "ARG_MODEL", "", "newInstance", "Lcom/paytm/sprint/sdk/SprintFragment;", "model", "Lcom/paytm/sprint/sdk/SprintModelParcelable;", "layoutUrl", "dataUrl", p497q7.SFMiYa.EXTRA_LAYOUT_TYPE, "dataType", "title", p497q7.SFMiYa.EXTRAS, "", "deeplinkUrl", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SprintFragment newInstance$default(Companion companion, String str, String str2, String str3, String str4, String str5, Map map, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                str3 = null;
            }
            if ((i10 & 8) != 0) {
                str4 = null;
            }
            if ((i10 & 16) != 0) {
                str5 = null;
            }
            if ((i10 & 32) != 0) {
                map = MapsKt.emptyMap();
            }
            return companion.newInstance(str, str2, str3, str4, str5, map);
        }

        public final SprintFragment newInstance(SprintModelParcelable model) {
            Intrinsics.checkNotNullParameter(model, "model");
            SprintFragment sprintFragment = new SprintFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(SprintFragment.ARG_MODEL, model);
            sprintFragment.setArguments(bundle);
            return sprintFragment;
        }

        private Companion() {
        }

        public final SprintFragment newInstance(String layoutUrl, String dataUrl, String layoutType, String dataType, String title, Map<String, String> extras) {
            Intrinsics.checkNotNullParameter(layoutUrl, "layoutUrl");
            Intrinsics.checkNotNullParameter(dataUrl, "dataUrl");
            Intrinsics.checkNotNullParameter(extras, "extras");
            return newInstance(SprintModelParcelable.INSTANCE.fromSprintModel(new SprintModel(new LayoutConfig(layoutUrl, (String) null, layoutType, (String) null, MapsKt.emptyMap(), 2, (DefaultConstructorMarker) null), new DataConfig(dataUrl, null, dataType, null, MapsKt.emptyMap(), null, 34, null), title, extras, null, null, null, null, null, 496, null)));
        }

        public final SprintFragment newInstance(String deeplinkUrl) {
            Intrinsics.checkNotNullParameter(deeplinkUrl, "deeplinkUrl");
            DeeplinkParseResult deeplink = SprintDeeplinkHandlerKt.parseDeeplink(deeplinkUrl);
            if (deeplink instanceof DeeplinkParseResult.Success) {
                return newInstance(SprintModelParcelable.INSTANCE.fromSprintModel(((DeeplinkParseResult.Success) deeplink).getModel()));
            }
            if (deeplink instanceof DeeplinkParseResult.Error) {
                SprintFragment sprintFragment = new SprintFragment();
                Bundle bundle = new Bundle();
                bundle.putParcelable(SprintFragment.ARG_MODEL, null);
                sprintFragment.setArguments(bundle);
                return sprintFragment;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintFragment$SprintFragmentRoot$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 implements Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> {
        public AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(SprintFragment sprintFragment) {
            androidx.activity.EY5bX onBackPressedDispatcher;
            FragmentActivity activity = sprintFragment.getActivity();
            if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
                onBackPressedDispatcher.q1ORKN();
            }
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
                androidx.compose.runtime.Gyx10a.rrOpSI(-578119318, i10, -1, "com.paytm.sprint.sdk.SprintFragment.SprintFragmentRoot.<anonymous> (SprintFragment.kt:87)");
            }
            SprintModelParcelable model = SprintFragment.this.getModel();
            if (model != null) {
                sFMiYa.rJCQt16(1088200039);
                SprintFragment.this.SprintFragmentBody(model, sFMiYa, 0);
                sFMiYa.uYRSwDm();
            } else {
                sFMiYa.rJCQt16(1088269386);
                SprintFragment sprintFragment = SprintFragment.this;
                sFMiYa.rJCQt16(35110391);
                boolean zANB31q = sFMiYa.aNB31q(SprintFragment.this);
                final SprintFragment sprintFragment2 = SprintFragment.this;
                Object objSgXstV = sFMiYa.sgXstV();
                if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: com.paytm.sprint.sdk.EY5bX
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SprintFragment.AnonymousClass1.invoke$lambda$1$lambda$0(sprintFragment2);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                sFMiYa.uYRSwDm();
                sprintFragment.SprintErrorView("Failed to load Sprint screen: missing or invalid configuration", (Function0) objSgXstV, sFMiYa, 6);
                sFMiYa.uYRSwDm();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void SprintErrorView(final String str, final Function0<Unit> function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1828384604);
        if ((i10 & 6) == 0) {
            i11 = i10 | (sFMiYaMK94T.mTWLV(str) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function0) ? 32 : 16;
        }
        int i12 = i11;
        if ((i12 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1828384604, i12, -1, "com.paytm.sprint.sdk.SprintFragment.SprintErrorView (SprintFragment.kt:128)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR, 0.0f, 1, null);
            SprintColorPalette sprintColorPalette = SprintColorPalette.INSTANCE;
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(jqavhOsx7Pl0E, sprintColorPalette.m352getChromeBackground0d7_KjU(), null, 2, null);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            float f10 = 8;
            androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = androidx.compose.foundation.SFMiYa.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), fxz8mb.GU39Hcg.qLLw0g(48)), false, null, null, function0, 7, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp2);
            Function0 function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn2, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
            y6ckw.MY3jR.C2356MY3jR c2356MY3jR = y6ckw.MY3jR.C2356MY3jR.eszJ2B0a;
            float f11 = 24;
            androidx.compose.material3.Qq2TyU2J.aXYSYCVY(z5w1aoe.MY3jR.eszJ2B0a(c2356MY3jR), "Go back", androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f11)), sprintColorPalette.m353getChromeOnBackground0d7_KjU(), sFMiYaMK94T, 432, 0);
            sFMiYaMK94T.dUI84();
            androidx.compose.ui.JQAVH jqavhZPJpxWz = androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f11));
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY(), mY3jR2.dUI84(), sFMiYaMK94T, 54);
            int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZPJpxWz);
            Function0 function0EszJ2B0a3 = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
            Function2 function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E4, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.material3.Qq2TyU2J.aXYSYCVY(z5w1aoe.LNd998w.eszJ2B0a(c2356MY3jR), "Error illustration", androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(120)), sprintColorPalette.m353getChromeOnBackground0d7_KjU(), sFMiYaMK94T, 432, 0);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(16)), sFMiYaMK94T, 6);
            long jRjljd6i = fxz8mb.XR9Xco.rjljd6i(20);
            androidx.compose.ui.text.font.ZKBAd zKBAdAXYSYCVY = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY();
            long jM353getChromeOnBackground0d7_KjU = sprintColorPalette.m353getChromeOnBackground0d7_KjU();
            androidx.compose.ui.text.style.JQAVH.MY3jR mY3jR4 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY("Something went wrong", null, jM353getChromeOnBackground0d7_KjU, jRjljd6i, null, zKBAdAXYSYCVY, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(mY3jR4.eszJ2B0a()), 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 199686, 0, 130514);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYaMK94T, 6);
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(str, null, sprintColorPalette.m354getChromeOnBackgroundSecondary0d7_KjU(), fxz8mb.XR9Xco.rjljd6i(14), null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(mY3jR4.eszJ2B0a()), 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, (i12 & 14) | 3072, 0, 130546);
            sFMiYaMK94T = sFMiYaMK94T;
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.sprint.sdk.PGzD6265
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SprintFragment.SprintErrorView$lambda$14(this.njNibPNp, str, function0, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SprintErrorView$lambda$14(SprintFragment sprintFragment, String str, Function0 function0, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        sprintFragment.SprintErrorView(str, function0, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SprintFragmentBody$lambda$10$lambda$9(SprintFragment sprintFragment, final androidx.compose.runtime.FjjWA4N fjjWA4N, Action action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return sprintFragment.interceptSprintAction(action, SprintFragmentBody$lambda$4(fjjWA4N), new Function1() { // from class: com.paytm.sprint.sdk.ZKBAd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SprintFragment.SprintFragmentBody$lambda$10$lambda$9$lambda$8(fjjWA4N, (SprintModel) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SprintFragmentBody$lambda$10$lambda$9$lambda$8(androidx.compose.runtime.FjjWA4N fjjWA4N, SprintModel next) {
        Intrinsics.checkNotNullParameter(next, "next");
        fjjWA4N.setValue(next);
        return Unit.INSTANCE;
    }

    private static final SprintModel SprintFragmentBody$lambda$4(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return (SprintModel) fjjWA4N.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SprintFragmentBody$lambda$7$lambda$6(SprintFragment sprintFragment) {
        androidx.activity.EY5bX onBackPressedDispatcher;
        FragmentActivity activity = sprintFragment.getActivity();
        if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
            onBackPressedDispatcher.q1ORKN();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void SprintFragmentRoot(androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1422433110);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1422433110, i11, -1, "com.paytm.sprint.sdk.SprintFragment.SprintFragmentRoot (SprintFragment.kt:84)");
            }
            FragmentActivity activity = getActivity();
            if (activity == null) {
                activity = null;
            }
            androidx.compose.runtime.LksRT6.eszJ2B0a(PlatformContextKt.getLocalFragmentActivity().zDWsfFRp(activity), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-578119318, true, new AnonymousClass1(), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.sprint.sdk.GMtmhHQ
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SprintFragment.SprintFragmentRoot$lambda$2(this.njNibPNp, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SprintFragmentRoot$lambda$2(SprintFragment sprintFragment, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        sprintFragment.SprintFragmentRoot(sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public void SprintFragmentBody(SprintModelParcelable parcel, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        sFMiYa.rJCQt16(-1272478048);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1272478048, i10, -1, "com.paytm.sprint.sdk.SprintFragment.SprintFragmentBody (SprintFragment.kt:103)");
        }
        sFMiYa.rJCQt16(-785738627);
        boolean zMTWLV = sFMiYa.mTWLV(parcel);
        Object objSgXstV = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = AWBQ0Hz.ivfTYNl(parcel.toSprintModel(), null, 2, null);
            sFMiYa.z3luKc(objSgXstV);
        }
        final androidx.compose.runtime.FjjWA4N fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
        sFMiYa.uYRSwDm();
        SprintModel sprintModelSprintFragmentBody$lambda$4 = SprintFragmentBody$lambda$4(fjjWA4N);
        sFMiYa.rJCQt16(-785734280);
        boolean zANB31q = sFMiYa.aNB31q(this);
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (zANB31q || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV2 = new Function0() { // from class: com.paytm.sprint.sdk.AliKj1I
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SprintFragment.SprintFragmentBody$lambda$7$lambda$6(this.njNibPNp);
                }
            };
            sFMiYa.z3luKc(objSgXstV2);
        }
        Function0 function0 = (Function0) objSgXstV2;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(-785731467);
        boolean zANB31q2 = sFMiYa.aNB31q(this) | sFMiYa.mTWLV(fjjWA4N);
        Object objSgXstV3 = sFMiYa.sgXstV();
        if (zANB31q2 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV3 = new Function1() { // from class: com.paytm.sprint.sdk.ItX6BnZf
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(SprintFragment.SprintFragmentBody$lambda$10$lambda$9(this.njNibPNp, fjjWA4N, (Action) obj));
                }
            };
            sFMiYa.z3luKc(objSgXstV3);
        }
        sFMiYa.uYRSwDm();
        SprintScreenKt.SprintScreen(sprintModelSprintFragmentBody$lambda$4, null, function0, (Function1) objSgXstV3, null, null, null, null, null, null, null, null, null, sFMiYa, 0, 0, 8178);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
    }

    public final SprintModelParcelable getModel() {
        return this.model;
    }

    public boolean interceptSprintAction(Action action, SprintModel currentModel, Function1<? super SprintModel, Unit> updateModel) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(currentModel, "currentModel");
        Intrinsics.checkNotNullParameter(updateModel, "updateModel");
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (!SprintSDK.INSTANCE.isInitialized()) {
            throw new IllegalArgumentException("SprintSDK must be initialized before using SprintFragment. Call SprintSDK.init(context, config) in your Application.onCreate().");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        this.model = arguments != null ? (SprintModelParcelable) arguments.getParcelable(ARG_MODEL) : null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(645722230, true, new Function2<androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: com.paytm.sprint.sdk.SprintFragment$onCreateView$1$1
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
                    androidx.compose.runtime.Gyx10a.rrOpSI(645722230, i10, -1, "com.paytm.sprint.sdk.SprintFragment.onCreateView.<anonymous>.<anonymous> (SprintFragment.kt:78)");
                }
                this.this$0.SprintFragmentRoot(sFMiYa, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }));
        return composeView;
    }

    public final void setModel(SprintModelParcelable sprintModelParcelable) {
        this.model = sprintModelParcelable;
    }
}
