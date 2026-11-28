package net.one97.paytm.flyout.fragment;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.HTDmd;
import androidx.compose.ui.platform.CuakH3s9;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.YcaGN;
import com.paytm.sprint.sdk.DeeplinkParseResult;
import com.paytm.sprint.sdk.RefreshPolicy;
import com.paytm.sprint.sdk.SprintDeeplinkHandlerKt;
import com.paytm.sprint.sdk.SprintFragment;
import com.paytm.sprint.sdk.SprintFragmentHostApiKt;
import com.paytm.sprint.sdk.SprintModelParcelable;
import com.paytm.sprint.sdk.SprintScreenChrome;
import com.paytm.sprint.sdk.SprintScreenHostApi;
import com.paytm.sprint.sdk.SprintScreenUiState;
import java.util.Map;
import java.util.Objects;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.CWlPQz9u;
import net.one97.paytm.flyout.viewmodel.LeftFlyoutViewModel;
import net.one97.paytm.utils.ROakya;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 +2\u00020\u00012\u00020\u0002:\u0001,B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0015¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0013J\u000f\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001a\u0010\u0004J\u0019\u0010\u001d\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0011\u0010#\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b#\u0010$R\u001b\u0010*\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006-"}, d2 = {"Lnet/one97/paytm/flyout/fragment/GMtmhHQ;", "Lcom/paytm/sprint/sdk/SprintFragment;", "Lnet/one97/paytm/flyout/fragment/AAnYcst;", "<init>", "()V", "Lcom/paytm/sprint/sdk/SprintModelParcelable;", "model", "", "SprintFragmentBody", "(Lcom/paytm/sprint/sdk/SprintModelParcelable;Landroidx/compose/runtime/SFMiYa;I)V", "Landroid/view/View;", SFConstants.VIEW, "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "isOpen", "mVyDwN", "(Z)V", "owktvLvb", "e13FQ6", "isSecurityShieldClicked", "eeGvX4e", "sRtu3PUY", "cD2sVQK", "kizXFy", "", "pageBackground", "tGEOvI2", "(Ljava/lang/String;)V", "Lcom/paytm/sprint/sdk/SprintScreenHostApi;", "hostApi", "eKMa02P", "(Lcom/paytm/sprint/sdk/SprintScreenHostApi;)V", "yhZm6", "()Lcom/paytm/sprint/sdk/SprintScreenHostApi;", "Lnet/one97/paytm/flyout/viewmodel/LeftFlyoutViewModel;", "njNibPNp", "Lkotlin/Lazy;", "zQo6G", "()Lnet/one97/paytm/flyout/viewmodel/LeftFlyoutViewModel;", "leftFlyoutViewModel", "vo5p9AUA", "MY3jR", "home_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GMtmhHQ extends SprintFragment implements net.one97.paytm.flyout.fragment.AAnYcst {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Lazy leftFlyoutViewModel = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.flyout.fragment.ItX6BnZf
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return GMtmhHQ.ncaY0ovd(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int gmzPK = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function2 {
        public final /* synthetic */ SprintModelParcelable vo5p9AUA;

        public AAnYcst(SprintModelParcelable sprintModelParcelable) {
            this.vo5p9AUA = sprintModelParcelable;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1053199969, i10, -1, "net.one97.paytm.flyout.fragment.SprintBasedFlyoutChildFragment.SprintFragmentBody.<anonymous> (SprintBasedFlyoutChildFragment.kt:69)");
            }
            GMtmhHQ.super.SprintFragmentBody(this.vo5p9AUA, sFMiYa, SprintModelParcelable.$stable);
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

    /* JADX INFO: renamed from: net.one97.paytm.flyout.fragment.GMtmhHQ$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SprintModelParcelable aXYSYCVY(String deeplink) {
            Intrinsics.checkNotNullParameter(deeplink, "deeplink");
            DeeplinkParseResult deeplink2 = SprintDeeplinkHandlerKt.parseDeeplink(deeplink);
            if (!(deeplink2 instanceof DeeplinkParseResult.Success)) {
                if (!(deeplink2 instanceof DeeplinkParseResult.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                ((DeeplinkParseResult.Error) deeplink2).getMessage();
                return null;
            }
            DeeplinkParseResult.Success success = (DeeplinkParseResult.Success) deeplink2;
            Map<String, String> extras = success.getModel().getExtras();
            RefreshPolicy refPolicy = success.getModel().getRefPolicy();
            Objects.toString(extras);
            Objects.toString(refPolicy);
            return SprintModelParcelable.INSTANCE.fromSprintModel(success.getModel());
        }

        public final GMtmhHQ eszJ2B0a(SprintModelParcelable parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            GMtmhHQ gMtmhHQ = new GMtmhHQ();
            Bundle bundle = new Bundle();
            bundle.putParcelable(SprintFragment.ARG_MODEL, parcel);
            gMtmhHQ.setArguments(bundle);
            return gMtmhHQ;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ GMtmhHQ this$0;

            /* JADX INFO: renamed from: net.one97.paytm.flyout.fragment.GMtmhHQ$RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1624MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ SprintScreenHostApi gmzPK;
                public final /* synthetic */ GMtmhHQ njNibPNp;
                public final /* synthetic */ Ref.BooleanRef vo5p9AUA;

                public C1624MY3jR(GMtmhHQ gMtmhHQ, Ref.BooleanRef booleanRef, SprintScreenHostApi sprintScreenHostApi) {
                    this.njNibPNp = gMtmhHQ;
                    this.vo5p9AUA = booleanRef;
                    this.gmzPK = sprintScreenHostApi;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(SprintScreenUiState sprintScreenUiState, Continuation continuation) {
                    GMtmhHQ gMtmhHQ = this.njNibPNp;
                    SprintScreenChrome chrome = sprintScreenUiState.getChrome();
                    gMtmhHQ.tGEOvI2(chrome != null ? chrome.getPageBackground() : null);
                    if (!this.vo5p9AUA.element && sprintScreenUiState.getComponent() != null) {
                        this.njNibPNp.eKMa02P(this.gmzPK);
                        this.gmzPK.mergeHostNamespaceData("flyout_host", MapsKt.mapOf(TuplesKt.to("flyoutOpen", Boxing.boxBoolean(p502qd.N1vNRFSd.eszJ2B0a.aXYSYCVY()))));
                        this.vo5p9AUA.element = true;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(GMtmhHQ gMtmhHQ, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = gMtmhHQ;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    SprintScreenHostApi sprintScreenHostApiYhZm6 = this.this$0.yhZm6();
                    if (sprintScreenHostApiYhZm6 == null) {
                        return Unit.INSTANCE;
                    }
                    sprintScreenHostApiYhZm6.setLocalCustomActionables(CollectionsKt.listOf(new net.one97.paytm.flyout.fragment.MY3jR(this.this$0.zQo6G())));
                    Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    CWlPQz9u uiState = sprintScreenHostApiYhZm6.getUiState();
                    C1624MY3jR c1624MY3jR = new C1624MY3jR(this.this$0, booleanRef, sprintScreenHostApiYhZm6);
                    this.label = 1;
                    if (uiState.collect(c1624MY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GMtmhHQ.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.lifecycle.RkdvoZ viewLifecycleOwner = GMtmhHQ.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED;
                MY3jR mY3jR = new MY3jR(GMtmhHQ.this, null);
                this.label = 1;
                if (YcaGN.aXYSYCVY(viewLifecycleOwner, aAnYcst, mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final LeftFlyoutViewModel ncaY0ovd(GMtmhHQ gMtmhHQ) {
        FragmentActivity fragmentActivityRequireActivity = gMtmhHQ.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return (LeftFlyoutViewModel) new KpPYc30(fragmentActivityRequireActivity).eszJ2B0a(LeftFlyoutViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LeftFlyoutViewModel zQo6G() {
        return (LeftFlyoutViewModel) this.leftFlyoutViewModel.getValue();
    }

    @Override // com.paytm.sprint.sdk.SprintFragment
    public void SprintFragmentBody(SprintModelParcelable model, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        Intrinsics.checkNotNullParameter(model, "model");
        sFMiYa.rJCQt16(1928084703);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1928084703, i10, -1, "net.one97.paytm.flyout.fragment.SprintBasedFlyoutChildFragment.SprintFragmentBody (SprintBasedFlyoutChildFragment.kt:64)");
        }
        androidx.compose.runtime.LksRT6.eszJ2B0a(CuakH3s9.ivfTYNl().zDWsfFRp(fxz8mb.XbU7b.eszJ2B0a(((fxz8mb.LNd998w) sFMiYa.gA0EO(CuakH3s9.ivfTYNl())).getDensity(), 1.0f)), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1053199969, true, new AAnYcst(model), sFMiYa, 54), sFMiYa, HTDmd.rjljd6i | 48);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
    }

    @Override // net.one97.paytm.flyout.fragment.AAnYcst
    public void e13FQ6() {
        SprintScreenHostApi sprintScreenHostApiYhZm6 = yhZm6();
        if (sprintScreenHostApiYhZm6 != null) {
            sprintScreenHostApiYhZm6.dispatchAction("{\"type\":\"scrollTo\",\"target\":\"top\"}");
        }
    }

    public final void eKMa02P(SprintScreenHostApi hostApi) {
        Object objM429constructorimpl;
        Context context = getContext();
        if (context == null) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            p740yc.LNd998w lNd998wELbhX59K = p740yc.RFQ3AA8.eLbhX59K();
            String strANB31q = p497q7.Lx1jI.aNB31q(context);
            String string = lNd998wELbhX59K.rJCQt16() ? context.getString(p229he.JQAVH.home_footer_version_debug, strANB31q, lNd998wELbhX59K.getVersionCode()) : context.getString(p229he.JQAVH.home_footer_version, strANB31q);
            Intrinsics.checkNotNull(string);
            hostApi.setHostNamespaceData("flyout_host", MapsKt.mapOf(TuplesKt.to("appVersion", string)));
            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            thM432exceptionOrNullimpl.getMessage();
        }
    }

    public final void kizXFy() {
        androidx.lifecycle.RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new RFQ3AA8(null), 3, null);
    }

    @Override // net.one97.paytm.flyout.fragment.AAnYcst
    public void mVyDwN(boolean isOpen) {
        SprintScreenHostApi sprintScreenHostApiYhZm6 = yhZm6();
        if (sprintScreenHostApiYhZm6 == null) {
            return;
        }
        sprintScreenHostApiYhZm6.mergeHostNamespaceData("flyout_host", MapsKt.mapOf(TuplesKt.to("flyoutOpen", Boolean.valueOf(isOpen))));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        kizXFy();
    }

    @Override // net.one97.paytm.flyout.fragment.AAnYcst
    public void owktvLvb() {
        SprintScreenHostApi sprintScreenHostApiYhZm6 = yhZm6();
        if (sprintScreenHostApiYhZm6 == null) {
            return;
        }
        sprintScreenHostApiYhZm6.triggerNetworkRefresh();
    }

    public final void tGEOvI2(String pageBackground) {
        Object objM429constructorimpl;
        Context context = getContext();
        if (context == null) {
            return;
        }
        Integer num = null;
        num = null;
        if (pageBackground != null) {
            if (!StringsKt.startsWith$default(pageBackground, "#", false, 2, (Object) null)) {
                pageBackground = null;
            }
            if (pageBackground != null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(Integer.valueOf(Color.parseColor(pageBackground)));
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                }
                num = (Integer) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
            }
        }
        zQo6G().znIff(num != null ? num.intValue() : ROakya.resolveColor$default(ROakya.SURFACE_4, context, p229he.LNd998w.color_F5F5F5, null, 4, null));
    }

    public final SprintScreenHostApi yhZm6() {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(SprintFragmentHostApiKt.requireSprintScreenHostApi(this));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = null;
        }
        return (SprintScreenHostApi) objM429constructorimpl;
    }

    @Override // net.one97.paytm.flyout.fragment.AAnYcst
    public void cD2sVQK() {
    }

    @Override // net.one97.paytm.flyout.fragment.AAnYcst
    public void sRtu3PUY() {
    }

    @Override // net.one97.paytm.flyout.fragment.AAnYcst
    public void eeGvX4e(boolean isSecurityShieldClicked) {
    }
}
