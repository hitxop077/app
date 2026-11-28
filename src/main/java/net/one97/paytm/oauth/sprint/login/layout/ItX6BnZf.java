package net.one97.paytm.oauth.sprint.login.layout;

import android.content.Context;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.ui.graphics.BB13E1gA;
import androidx.compose.ui.graphics.JmDWKvbs;
import androidx.compose.ui.graphics.WEiZIW;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.sdui.actions.Action;
import com.paytm.sprint.sdk.sdui.actions.ActionDispatcher;
import com.paytm.sprint.sdk.sdui.actions.DefaultStateProvider;
import com.paytm.sprint.sdk.sdui.actions.DelegateScope;
import com.paytm.sprint.sdk.sdui.engine.BindsValue;
import com.paytm.sprint.sdk.sdui.engine.CustomNodeParams;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class ItX6BnZf {
    public static final ItX6BnZf eszJ2B0a = new ItX6BnZf();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $countries$delegate;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $countriesLoading$delegate;
        Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;

            public MY3jR(Continuation<? super MY3jR> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return p596tg.N1vNRFSd.eszJ2B0a.eLbhX59K();
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super List<p596tg.W7Cnq5>> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.runtime.FjjWA4N fjjWA4N2, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$countriesLoading$delegate = fjjWA4N;
            this.$countries$delegate = fjjWA4N2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$countriesLoading$delegate, this.$countries$delegate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            androidx.compose.runtime.FjjWA4N fjjWA4N;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ItX6BnZf.rtsRj(this.$countriesLoading$delegate, true);
                androidx.compose.runtime.FjjWA4N fjjWA4N2 = this.$countries$delegate;
                kotlinx.coroutines.UjGBKKw ujGBKKwAXYSYCVY = kotlinx.coroutines.Q5YIo.aXYSYCVY();
                MY3jR mY3jR = new MY3jR(null);
                this.L$0 = fjjWA4N2;
                this.label = 1;
                Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKwAXYSYCVY, mY3jR, this);
                if (objDUI84 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                fjjWA4N = fjjWA4N2;
                obj = objDUI84;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            ItX6BnZf.fk0tr(fjjWA4N, (List) obj);
            ItX6BnZf.rtsRj(this.$countriesLoading$delegate, false);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final String eszJ2B0a;
        public final String ivfTYNl;
        public final String zDWsfFRp;

        public GU39Hcg(String title, String searchPlaceholder, String closeA11y, String emptyResults, String needHelp) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(searchPlaceholder, "searchPlaceholder");
            Intrinsics.checkNotNullParameter(closeA11y, "closeA11y");
            Intrinsics.checkNotNullParameter(emptyResults, "emptyResults");
            Intrinsics.checkNotNullParameter(needHelp, "needHelp");
            this.eszJ2B0a = title;
            this.aXYSYCVY = searchPlaceholder;
            this.eLbhX59K = closeA11y;
            this.zDWsfFRp = emptyResults;
            this.ivfTYNl = needHelp;
        }

        public final String aXYSYCVY() {
            return this.zDWsfFRp;
        }

        public final String eLbhX59K() {
            return this.ivfTYNl;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof GU39Hcg)) {
                return false;
            }
            GU39Hcg gU39Hcg = (GU39Hcg) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, gU39Hcg.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, gU39Hcg.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, gU39Hcg.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, gU39Hcg.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, gU39Hcg.ivfTYNl);
        }

        public final String eszJ2B0a() {
            return this.eLbhX59K;
        }

        public int hashCode() {
            return (((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode();
        }

        public final String ivfTYNl() {
            return this.eszJ2B0a;
        }

        public String toString() {
            return "PickerLabels(title=" + this.eszJ2B0a + ", searchPlaceholder=" + this.aXYSYCVY + ", closeA11y=" + this.eLbhX59K + ", emptyResults=" + this.zDWsfFRp + ", needHelp=" + this.ivfTYNl + ")";
        }

        public final String zDWsfFRp() {
            return this.aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        final /* synthetic */ Map<String, String> $args;
        final /* synthetic */ BindsValue $binds;
        final /* synthetic */ ActionDispatcher $d;
        final /* synthetic */ String $method;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(ActionDispatcher actionDispatcher, String str, Map<String, String> map, BindsValue bindsValue, Continuation<? super HicDZW> continuation) {
            super(2, continuation);
            this.$d = actionDispatcher;
            this.$method = str;
            this.$args = map;
            this.$binds = bindsValue;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new HicDZW(this.$d, this.$method, this.$args, this.$binds, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ActionDispatcher actionDispatcher = this.$d;
                Action.CustomSprintAction customSprintAction = new Action.CustomSprintAction("oauthLogin", this.$method, this.$args, "", "", CollectionsKt.emptyList(), CollectionsKt.emptyList(), DelegateScope.Local);
                BindsValue bindsValue = this.$binds;
                this.label = 1;
                if (ActionDispatcher.dispatch$default(actionDispatcher, customSprintAction, null, null, null, bindsValue, this, 14, null) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        final /* synthetic */ BindsValue $binds;
        final /* synthetic */ ActionDispatcher $d;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(ActionDispatcher actionDispatcher, BindsValue bindsValue, Continuation<? super JQAVH> continuation) {
            super(2, continuation);
            this.$d = actionDispatcher;
            this.$binds = bindsValue;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new JQAVH(this.$d, this.$binds, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ActionDispatcher actionDispatcher = this.$d;
                Action.GoBack goBack = new Action.GoBack("");
                BindsValue bindsValue = this.$binds;
                this.label = 1;
                if (ActionDispatcher.dispatch$default(actionDispatcher, goBack, null, null, null, bindsValue, this, 14, null) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Function2 {
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ long vo5p9AUA;

        public LNd998w(String str, long j10) {
            this.njNibPNp = str;
            this.vo5p9AUA = j10;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1419698695, i10, -1, "net.one97.paytm.oauth.sprint.login.layout.LoginCountryPickerSheetNode.CountryPickerSheet.<anonymous>.<anonymous>.<anonymous> (LoginCountryPickerSheetNode.kt:208)");
            }
            androidx.compose.material3.Qq2TyU2J.aXYSYCVY(z5w1aoe.RFQ3AA8.eszJ2B0a(y6ckw.MY3jR.eszJ2B0a.eszJ2B0a()), this.njNibPNp, null, this.vo5p9AUA, sFMiYa, 0, 4);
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
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $debouncedQuery$delegate;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $query$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.runtime.FjjWA4N fjjWA4N2, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$query$delegate = fjjWA4N;
            this.$debouncedQuery$delegate = fjjWA4N2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$query$delegate, this.$debouncedQuery$delegate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (kotlinx.coroutines.VX4rr.aXYSYCVY(300L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ItX6BnZf.jdF33N(this.$debouncedQuery$delegate, ItX6BnZf.rJCQt16(this.$query$delegate));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Function3 {
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ long vo5p9AUA;

        public N1vNRFSd(String str, long j10, androidx.compose.runtime.FjjWA4N fjjWA4N) {
            this.njNibPNp = str;
            this.vo5p9AUA = j10;
            this.gmzPK = fjjWA4N;
        }

        public final void eszJ2B0a(Function2 inner, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            int i11;
            int i12;
            androidx.compose.runtime.SFMiYa sFMiYa2 = sFMiYa;
            Intrinsics.checkNotNullParameter(inner, "inner");
            if ((i10 & 6) == 0) {
                i11 = i10 | (sFMiYa2.aNB31q(inner) ? 4 : 2);
            } else {
                i11 = i10;
            }
            if ((i11 & 19) == 18 && sFMiYa2.aXYSYCVY()) {
                sFMiYa2.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(863359760, i11, -1, "net.one97.paytm.oauth.sprint.login.layout.LoginCountryPickerSheetNode.CountryPickerSheet.<anonymous>.<anonymous>.<anonymous> (LoginCountryPickerSheetNode.kt:230)");
            }
            sFMiYa2.rJCQt16(1375537190);
            if (ItX6BnZf.rJCQt16(this.gmzPK).length() == 0) {
                i12 = i11;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(this.njNibPNp, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(this.vo5p9AUA, fxz8mb.XR9Xco.rjljd6i(16), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), sFMiYa, 0, 0, 65534);
                sFMiYa2 = sFMiYa;
            } else {
                i12 = i11;
            }
            sFMiYa2.uYRSwDm();
            inner.invoke(sFMiYa2, Integer.valueOf(i12 & 14));
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((Function2) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ BindsValue $binds;
        final /* synthetic */ ActionDispatcher $dispatcher;
        final /* synthetic */ kotlinx.coroutines.QLaNltKD $scope;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(ActionDispatcher actionDispatcher, BindsValue bindsValue, kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$dispatcher = actionDispatcher;
            this.$binds = bindsValue;
            this.$scope = qLaNltKD;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$dispatcher, this.$binds, this.$scope, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ItX6BnZf.hOK23P5(ItX6BnZf.eszJ2B0a, this.$dispatcher, this.$binds, this.$scope, "countryPickerOpened", null, 16, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements Function4 {
        public final /* synthetic */ ActionDispatcher fdmP9GD;
        public final /* synthetic */ long gmzPK;
        public final /* synthetic */ List njNibPNp;
        public final /* synthetic */ kotlinx.coroutines.QLaNltKD pz7TsV;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ BindsValue vskcqLTQ;
        public final /* synthetic */ long xINpNt2d;
        public final /* synthetic */ long zYD7SXW6;

        public W7Cnq5(List list, String str, long j10, long j11, long j12, ActionDispatcher actionDispatcher, BindsValue bindsValue, kotlinx.coroutines.QLaNltKD qLaNltKD) {
            this.njNibPNp = list;
            this.vo5p9AUA = str;
            this.gmzPK = j10;
            this.zYD7SXW6 = j11;
            this.xINpNt2d = j12;
            this.fdmP9GD = actionDispatcher;
            this.vskcqLTQ = bindsValue;
            this.pz7TsV = qLaNltKD;
        }

        public static final Unit eLbhX59K(ActionDispatcher actionDispatcher, BindsValue bindsValue, kotlinx.coroutines.QLaNltKD qLaNltKD, tg.XbU7b.MY3jR mY3jR) {
            ItX6BnZf itX6BnZf = ItX6BnZf.eszJ2B0a;
            itX6BnZf.rrOpSI(actionDispatcher, bindsValue, qLaNltKD, "countrySelected", MapsKt.mapOf(TuplesKt.to("iso", mY3jR.eszJ2B0a().zDWsfFRp())));
            itX6BnZf.yiLiUsMh(actionDispatcher, bindsValue, qLaNltKD);
            return Unit.INSTANCE;
        }

        public final void aXYSYCVY(androidx.compose.foundation.lazy.RFQ3AA8 items, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
            int i12;
            Intrinsics.checkNotNullParameter(items, "$this$items");
            if ((i11 & 48) == 0) {
                i12 = i11 | (sFMiYa.n84TFkA9(i10) ? 32 : 16);
            } else {
                i12 = i11;
            }
            if ((i12 & 145) == 144 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1973803978, i12, -1, "net.one97.paytm.oauth.sprint.login.layout.LoginCountryPickerSheetNode.CountryPickerSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LoginCountryPickerSheetNode.kt:305)");
            }
            final tg.XbU7b.MY3jR mY3jR = (tg.XbU7b.MY3jR) this.njNibPNp.get(i10);
            ItX6BnZf itX6BnZf = ItX6BnZf.eszJ2B0a;
            boolean zEquals = StringsKt.equals(mY3jR.eszJ2B0a().zDWsfFRp(), this.vo5p9AUA, true);
            boolean z10 = i10 < CollectionsKt.getLastIndex(this.njNibPNp);
            long j10 = this.gmzPK;
            boolean z11 = z10;
            long j11 = this.zYD7SXW6;
            long j12 = this.xINpNt2d;
            sFMiYa.rJCQt16(448920812);
            boolean zANB31q = sFMiYa.aNB31q(this.fdmP9GD) | sFMiYa.aNB31q(this.vskcqLTQ) | sFMiYa.aNB31q(this.pz7TsV) | sFMiYa.aNB31q(mY3jR);
            final ActionDispatcher actionDispatcher = this.fdmP9GD;
            final BindsValue bindsValue = this.vskcqLTQ;
            final kotlinx.coroutines.QLaNltKD qLaNltKD = this.pz7TsV;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: net.one97.paytm.oauth.sprint.login.layout.GMtmhHQ
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ItX6BnZf.W7Cnq5.eLbhX59K(actionDispatcher, bindsValue, qLaNltKD, mY3jR);
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            itX6BnZf.z3luKc(mY3jR, zEquals, z11, j10, j11, j12, (Function0) objSgXstV, sFMiYa, 12582912);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            aXYSYCVY((androidx.compose.foundation.lazy.RFQ3AA8) obj, ((Number) obj2).intValue(), (androidx.compose.runtime.SFMiYa) obj3, ((Number) obj4).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements Function2 {
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ long vo5p9AUA;

        public XbU7b(String str, long j10) {
            this.njNibPNp = str;
            this.vo5p9AUA = j10;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-720161355, i10, -1, "net.one97.paytm.oauth.sprint.login.layout.LoginCountryPickerSheetNode.CountryPickerSheet.<anonymous>.<anonymous>.<anonymous> (LoginCountryPickerSheetNode.kt:244)");
            }
            androidx.compose.material3.Qq2TyU2J.aXYSYCVY(z5w1aoe.RFQ3AA8.eszJ2B0a(y6ckw.MY3jR.eszJ2B0a.eszJ2B0a()), this.njNibPNp, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(20)), this.vo5p9AUA, sFMiYa, 384, 0);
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

    public static final Unit bsO5Vo(ActionDispatcher actionDispatcher, BindsValue bindsValue, kotlinx.coroutines.QLaNltKD qLaNltKD) {
        eszJ2B0a.m7KrVcu(actionDispatcher, bindsValue, qLaNltKD);
        return Unit.INSTANCE;
    }

    public static final Map bzHsCEa(QwG7ExJ qwG7ExJ) {
        return (Map) qwG7ExJ.getValue();
    }

    public static final Unit c1pvtY(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        n84TFkA9(fjjWA4N, "");
        return Unit.INSTANCE;
    }

    public static final Unit eImdmIyv(ActionDispatcher actionDispatcher, BindsValue bindsValue, kotlinx.coroutines.QLaNltKD qLaNltKD) {
        hOK23P5(eszJ2B0a, actionDispatcher, bindsValue, qLaNltKD, "countryPickerNeedHelp", null, 16, null);
        return Unit.INSTANCE;
    }

    public static final Object eTQUrp(List list, int i10) {
        return ((tg.XbU7b.MY3jR) list.get(i10)).eszJ2B0a().zDWsfFRp();
    }

    public static final Unit egsKh(ItX6BnZf itX6BnZf, tg.XbU7b.MY3jR mY3jR, boolean z10, boolean z11, long j10, long j11, long j12, Function0 function0, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        itX6BnZf.z3luKc(mY3jR, z10, z11, j10, j11, j12, function0, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final void fk0tr(androidx.compose.runtime.FjjWA4N fjjWA4N, List list) {
        fjjWA4N.setValue(list);
    }

    public static final List gA0EO(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return (List) fjjWA4N.getValue();
    }

    public static /* synthetic */ void hOK23P5(ItX6BnZf itX6BnZf, ActionDispatcher actionDispatcher, BindsValue bindsValue, kotlinx.coroutines.QLaNltKD qLaNltKD, String str, Map map, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            map = MapsKt.emptyMap();
        }
        itX6BnZf.rrOpSI(actionDispatcher, bindsValue, qLaNltKD, str, map);
    }

    public static final boolean jAM6dcNA(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    public static final void jdF33N(androidx.compose.runtime.FjjWA4N fjjWA4N, String str) {
        fjjWA4N.setValue(str);
    }

    public static final Unit mK94T(final List list, String str, long j10, long j11, long j12, ActionDispatcher actionDispatcher, BindsValue bindsValue, kotlinx.coroutines.QLaNltKD qLaNltKD, androidx.compose.foundation.lazy.LksRT6 LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        androidx.compose.foundation.lazy.LksRT6.ivfTYNl(LazyColumn, list.size(), new Function1() { // from class: net.one97.paytm.oauth.sprint.login.layout.PGzD6265
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ItX6BnZf.eTQUrp(list, ((Integer) obj).intValue());
            }
        }, null, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(1973803978, true, new W7Cnq5(list, str, j10, j11, j12, actionDispatcher, bindsValue, qLaNltKD)), 4, null);
        return Unit.INSTANCE;
    }

    public static final void n84TFkA9(androidx.compose.runtime.FjjWA4N fjjWA4N, String str) {
        fjjWA4N.setValue(str);
    }

    public static final Unit nyeBEo(ItX6BnZf itX6BnZf, CustomNodeParams customNodeParams, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        itX6BnZf.mTWLV(customNodeParams, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit oyaOvpOs(r11p5ikb.W7Cnq5 w7Cnq5, JmDWKvbs graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.nZaGFW(w7Cnq5);
        graphicsLayer.rJCQt16(true);
        return Unit.INSTANCE;
    }

    public static final String rJCQt16(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return (String) fjjWA4N.getValue();
    }

    public static final void rtsRj(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    public static final Unit sMxPLer(androidx.compose.runtime.FjjWA4N fjjWA4N, String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        n84TFkA9(fjjWA4N, it2);
        return Unit.INSTANCE;
    }

    public static final Unit uTIfLNK0(ItX6BnZf itX6BnZf, String str, long j10, androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        itX6BnZf.q1ORKN(str, j10, jqavh, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final String wtGiK9b(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return (String) fjjWA4N.getValue();
    }

    public static final Unit yxejkub(ItX6BnZf itX6BnZf, long j10, androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        itX6BnZf.uYRSwDm(j10, jqavh, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public final Map gOqrBax(DefaultStateProvider defaultStateProvider, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(1859375700);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1859375700, i10, -1, "net.one97.paytm.oauth.sprint.login.layout.LoginCountryPickerSheetNode.rememberExternalStateMap (LoginCountryPickerSheetNode.kt:509)");
        }
        if (defaultStateProvider == null) {
            Map mapEmptyMap = MapsKt.emptyMap();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return mapEmptyMap;
        }
        Map mapBzHsCEa = bzHsCEa(SvaBAkIt.aXYSYCVY(defaultStateProvider.getStateFlow(), null, sFMiYa, 0, 1));
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return mapBzHsCEa;
    }

    public final long jNLC3lHE(BindsValue bindsValue, String str, long j10, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(-1194838424);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1194838424, i10, -1, "net.one97.paytm.oauth.sprint.login.layout.LoginCountryPickerSheetNode.resolveColorToken (LoginCountryPickerSheetNode.kt:553)");
        }
        long jAXYSYCVY = p714xg.MY3jR.eszJ2B0a.aXYSYCVY(bindsValue, str, j10, sFMiYa, BindsValue.$stable | 3072 | (i10 & 14) | (i10 & 112) | (i10 & 896), 0);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return jAXYSYCVY;
    }

    public final String kOOHmYh(Context context, BindsValue bindsValue, Map map, String str, String str2) {
        String str3 = (String) map.get(str);
        if (str3 != null) {
            if (StringsKt.isBlank(str3)) {
                str3 = null;
            }
            if (str3 != null) {
                str2 = str3;
            }
        }
        String strResolveString = bindsValue.resolveString(str2);
        if (!StringsKt.isBlank(strResolveString)) {
            return strResolveString;
        }
        switch (str.hashCode()) {
            case -1948407157:
                return !str.equals("emptyResultsLabel") ? "" : p565sg.GU39Hcg.eszJ2B0a.aXYSYCVY(context, "lbl_country_code_not_found");
            case -1079300437:
                return !str.equals("searchPlaceholder") ? "" : p565sg.GU39Hcg.eszJ2B0a.aXYSYCVY(context, "hint_search_country");
            case -483103632:
                return !str.equals("closeA11y") ? "" : p565sg.GU39Hcg.eszJ2B0a.aXYSYCVY(context, "lbl_a11y_close");
            case 110371416:
                return !str.equals("title") ? "" : p565sg.GU39Hcg.eszJ2B0a.aXYSYCVY(context, "lbl_a11y_select_country");
            case 1946157117:
                return !str.equals("needHelpLabel") ? "" : p565sg.GU39Hcg.eszJ2B0a.aXYSYCVY(context, "lbl_need_help");
            default:
                return "";
        }
    }

    public final void m7KrVcu(ActionDispatcher actionDispatcher, BindsValue bindsValue, kotlinx.coroutines.QLaNltKD qLaNltKD) {
        hOK23P5(this, actionDispatcher, bindsValue, qLaNltKD, "countryPickerClosed", null, 16, null);
        yiLiUsMh(actionDispatcher, bindsValue, qLaNltKD);
    }

    public final void mTWLV(final CustomNodeParams customNodeParams, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        String string;
        BindsValue bindsValue;
        Object gU39Hcg;
        final androidx.compose.runtime.FjjWA4N fjjWA4N;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-239194146);
        if ((i10 & 6) == 0) {
            i11 = i10 | ((i10 & 8) == 0 ? sFMiYaMK94T.mTWLV(customNodeParams) : sFMiYaMK94T.aNB31q(customNodeParams) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(this) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-239194146, i11, -1, "net.one97.paytm.oauth.sprint.login.layout.LoginCountryPickerSheetNode.CountryPickerSheet (LoginCountryPickerSheetNode.kt:85)");
            }
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                Object aliKj1I = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                sFMiYaMK94T.z3luKc(aliKj1I);
                objSgXstV = aliKj1I;
            }
            final kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a = ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a();
            BindsValue bindsValue2 = customNodeParams.getBindsValue();
            final ActionDispatcher actionDispatcher = customNodeParams.getActionDispatcher();
            Object obj = gOqrBax((DefaultStateProvider) sFMiYaMK94T.gA0EO(CuakH3s9.eLbhX59K()), sFMiYaMK94T, DefaultStateProvider.$stable | (i11 & 112)).get("countryIso");
            if (obj == null || (string = obj.toString()) == null) {
                string = "IN";
            }
            sFMiYaMK94T.rJCQt16(673827212);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = AWBQ0Hz.ivfTYNl("", null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(673829196);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = AWBQ0Hz.ivfTYNl("", null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N3 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
            sFMiYaMK94T.uYRSwDm();
            String strRJCQt16 = rJCQt16(fjjWA4N2);
            sFMiYaMK94T.rJCQt16(673831251);
            Object objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = new MY3jR(fjjWA4N2, fjjWA4N3, null);
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(strRJCQt16, (Function2) objSgXstV4, sFMiYaMK94T, 0);
            sFMiYaMK94T.rJCQt16(673835305);
            Object objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                objSgXstV5 = AWBQ0Hz.ivfTYNl(CollectionsKt.emptyList(), null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N4 = (androidx.compose.runtime.FjjWA4N) objSgXstV5;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(673838254);
            Object objSgXstV6 = sFMiYaMK94T.sgXstV();
            if (objSgXstV6 == mY3jR.eszJ2B0a()) {
                objSgXstV6 = AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV6);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N5 = (androidx.compose.runtime.FjjWA4N) objSgXstV6;
            sFMiYaMK94T.uYRSwDm();
            Unit unit = Unit.INSTANCE;
            sFMiYaMK94T.rJCQt16(673840463);
            Object objSgXstV7 = sFMiYaMK94T.sgXstV();
            if (objSgXstV7 == mY3jR.eszJ2B0a()) {
                objSgXstV7 = new AAnYcst(fjjWA4N5, fjjWA4N4, null);
                sFMiYaMK94T.z3luKc(objSgXstV7);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(unit, (Function2) objSgXstV7, sFMiYaMK94T, 6);
            Object objWtGiK9b = wtGiK9b(fjjWA4N3);
            Object objGA0EO = gA0EO(fjjWA4N4);
            sFMiYaMK94T.rJCQt16(673848747);
            boolean zMTWLV = sFMiYaMK94T.mTWLV(objWtGiK9b) | sFMiYaMK94T.mTWLV(objGA0EO);
            Object objSgXstV8 = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV8 == mY3jR.eszJ2B0a()) {
                objSgXstV8 = p596tg.XbU7b.eszJ2B0a.eszJ2B0a(gA0EO(fjjWA4N4), wtGiK9b(fjjWA4N3));
                sFMiYaMK94T.z3luKc(objSgXstV8);
            }
            final List list = (List) objSgXstV8;
            sFMiYaMK94T.uYRSwDm();
            Map<String, String> data = customNodeParams.getComponent().getData();
            Object obj2 = (String) sFMiYaMK94T.gA0EO(p565sg.AAnYcst.eLbhX59K());
            Context context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            sFMiYaMK94T.rJCQt16(673860446);
            boolean zMTWLV2 = sFMiYaMK94T.mTWLV(obj2) | sFMiYaMK94T.mTWLV(bindsValue2) | sFMiYaMK94T.mTWLV(data);
            Object objSgXstV9 = sFMiYaMK94T.sgXstV();
            if (zMTWLV2 || objSgXstV9 == mY3jR.eszJ2B0a()) {
                ItX6BnZf itX6BnZf = eszJ2B0a;
                bindsValue = bindsValue2;
                gU39Hcg = new GU39Hcg(itX6BnZf.kOOHmYh(context, bindsValue, data, "title", "{{$.picker.selectCountryTitle}}"), itX6BnZf.kOOHmYh(context, bindsValue, data, "searchPlaceholder", "{{$.picker.searchPlaceholder}}"), itX6BnZf.kOOHmYh(context, bindsValue, data, "closeA11y", "{{$.picker.closeA11y}}"), itX6BnZf.kOOHmYh(context, bindsValue, data, "emptyResultsLabel", "{{$.picker.emptyResultsLabel}}"), itX6BnZf.kOOHmYh(context, bindsValue, data, "needHelpLabel", "{{$.picker.needHelpLabel}}"));
                sFMiYaMK94T.z3luKc(gU39Hcg);
            } else {
                gU39Hcg = objSgXstV9;
                bindsValue = bindsValue2;
            }
            GU39Hcg gU39Hcg2 = (GU39Hcg) gU39Hcg;
            sFMiYaMK94T.uYRSwDm();
            String strIvfTYNl = gU39Hcg2.ivfTYNl();
            String strZDWsfFRp = gU39Hcg2.zDWsfFRp();
            String strEszJ2B0a = gU39Hcg2.eszJ2B0a();
            String strAXYSYCVY = gU39Hcg2.aXYSYCVY();
            String strELbhX59K = gU39Hcg2.eLbhX59K();
            androidx.compose.ui.graphics.ANa7XE.MY3jR mY3jR2 = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY;
            final String str = string;
            long jEszJ2B0a = mY3jR2.eszJ2B0a();
            int i12 = BindsValue.$stable;
            int i13 = (i11 << 6) & 7168;
            final BindsValue bindsValue3 = bindsValue;
            final long jJNLC3lHE = jNLC3lHE(bindsValue3, "token:text.neutralStrong", jEszJ2B0a, sFMiYaMK94T, i12 | 432 | i13);
            long jJNLC3lHE2 = jNLC3lHE(bindsValue3, "token:text.neutralModerate", mY3jR2.eLbhX59K(), sFMiYaMK94T, i12 | 432 | i13);
            final long jJNLC3lHE3 = jNLC3lHE(bindsValue3, "token:text.primaryStrong", androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4278218687L), sFMiYaMK94T, i12 | 432 | i13);
            long jJNLC3lHE4 = jNLC3lHE(bindsValue3, "token:text.neutralMedium", androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4286479998L), sFMiYaMK94T, i12 | 432 | i13);
            final long jJNLC3lHE5 = jNLC3lHE(bindsValue3, "token:border.neutralWeak", androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4282466884L), sFMiYaMK94T, i12 | 432 | i13);
            long jJNLC3lHE6 = jNLC3lHE(bindsValue3, "token:background.surface3", androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4294967295L), sFMiYaMK94T, i12 | 432 | i13);
            float f10 = 16;
            final r11p5ikb.W7Cnq5 w7Cnq5DUI84 = r11p5ikb.GU39Hcg.dUI84(fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 12, null);
            r11p5ikb.W7Cnq5 w7Cnq5IvfTYNl = r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(24));
            androidx.compose.foundation.lazy.PGzD6265 pGzD6265ELbhX59K = androidx.compose.foundation.lazy.AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
            sFMiYaMK94T.rJCQt16(673951512);
            boolean zANB31q = sFMiYaMK94T.aNB31q(actionDispatcher) | sFMiYaMK94T.aNB31q(bindsValue3) | sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a);
            Object objSgXstV10 = sFMiYaMK94T.sgXstV();
            if (zANB31q || objSgXstV10 == mY3jR.eszJ2B0a()) {
                objSgXstV10 = new RFQ3AA8(actionDispatcher, bindsValue3, qLaNltKDEszJ2B0a, null);
                sFMiYaMK94T.z3luKc(objSgXstV10);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(unit, (Function2) objSgXstV10, sFMiYaMK94T, 6);
            androidx.compose.ui.JQAVH.MY3jR mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR3, 0.0f, 1, null);
            sFMiYaMK94T.rJCQt16(673959286);
            boolean zMTWLV3 = sFMiYaMK94T.mTWLV(w7Cnq5DUI84);
            Object objSgXstV11 = sFMiYaMK94T.sgXstV();
            if (zMTWLV3 || objSgXstV11 == mY3jR.eszJ2B0a()) {
                objSgXstV11 = new Function1() { // from class: net.one97.paytm.oauth.sprint.login.layout.O5Z56VT6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return ItX6BnZf.oyaOvpOs(w7Cnq5DUI84, (JmDWKvbs) obj3);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV11);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhUTIfLNK0 = androidx.compose.foundation.layout.Db8eU7XV.uTIfLNK0(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(WEiZIW.eszJ2B0a(jqavhOsx7Pl0E, (Function1) objSgXstV11), jJNLC3lHE6, null, 2, null), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(32), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10));
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR4 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR4.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUTIfLNK0);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR5.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR5.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR5.dUI84());
            Function2 function2AXYSYCVY = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR5.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR4.rjljd6i(), sFMiYaMK94T, 48);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn);
            Function0 function0EszJ2B0a2 = mY3jR5.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR5.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR5.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E3, mY3jR5.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            long jRjljd6i = fxz8mb.XR9Xco.rjljd6i(20);
            androidx.compose.ui.text.font.ZKBAd.MY3jR mY3jR6 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(strIvfTYNl, androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR3, 1.0f, false, 2, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(jJNLC3lHE, jRjljd6i, mY3jR6.aXYSYCVY(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYaMK94T, 0, 0, 65532);
            sFMiYaMK94T.rJCQt16(-1035210558);
            boolean zANB31q2 = sFMiYaMK94T.aNB31q(actionDispatcher) | sFMiYaMK94T.aNB31q(bindsValue3) | sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a);
            Object objSgXstV12 = sFMiYaMK94T.sgXstV();
            if (zANB31q2 || objSgXstV12 == mY3jR.eszJ2B0a()) {
                objSgXstV12 = new Function0() { // from class: net.one97.paytm.oauth.sprint.login.layout.JmXmcSi
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ItX6BnZf.bsO5Vo(actionDispatcher, bindsValue3, qLaNltKDEszJ2B0a);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV12);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.material3.EY5bX.eszJ2B0a((Function0) objSgXstV12, null, false, null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1419698695, true, new LNd998w(strEszJ2B0a, jJNLC3lHE), sFMiYaMK94T, 54), sFMiYaMK94T, 196608, 30);
            sFMiYaMK94T.dUI84();
            float f11 = 8;
            androidx.compose.ui.JQAVH jqavhQLLw0g = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.GU39Hcg.osx7Pl0E(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null), w7Cnq5IvfTYNl), fxz8mb.GU39Hcg.qLLw0g(1), jJNLC3lHE4, w7Cnq5IvfTYNl), fxz8mb.GU39Hcg.qLLw0g(12), fxz8mb.GU39Hcg.qLLw0g(f11));
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.yxejkub(fxz8mb.GU39Hcg.qLLw0g(f11)), mY3jR4.rjljd6i(), sFMiYaMK94T, 54);
            int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g);
            Function0 function0EszJ2B0a3 = mY3jR5.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdAXYSYCVY2, mY3jR5.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR5.dUI84());
            Function2 function2AXYSYCVY3 = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E4, mY3jR5.osx7Pl0E());
            float f12 = 27;
            androidx.compose.material3.Qq2TyU2J.aXYSYCVY(z5w1aoe.HicDZW.eszJ2B0a(y6ckw.MY3jR.eszJ2B0a.eszJ2B0a()), null, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f12)), jJNLC3lHE3, sFMiYaMK94T, 432, 0);
            String strRJCQt17 = rJCQt16(fjjWA4N2);
            androidx.compose.ui.text.ZTkvew3 zTkvew3 = new androidx.compose.ui.text.ZTkvew3(jJNLC3lHE, fxz8mb.XR9Xco.rjljd6i(16), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null);
            BB13E1gA bB13E1gA = new BB13E1gA(jJNLC3lHE, null);
            androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR3, 1.0f, false, 2, null);
            sFMiYaMK94T.rJCQt16(-1035179271);
            Object objSgXstV13 = sFMiYaMK94T.sgXstV();
            if (objSgXstV13 == mY3jR.eszJ2B0a()) {
                fjjWA4N = fjjWA4N2;
                objSgXstV13 = new Function1() { // from class: net.one97.paytm.oauth.sprint.login.layout.Jg4Z0Io9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return ItX6BnZf.sMxPLer(fjjWA4N, (String) obj3);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV13);
            } else {
                fjjWA4N = fjjWA4N2;
            }
            sFMiYaMK94T.uYRSwDm();
            final androidx.compose.runtime.FjjWA4N fjjWA4N6 = fjjWA4N;
            androidx.compose.foundation.text.RFQ3AA8.aXYSYCVY(strRJCQt17, (Function1) objSgXstV13, jqavhIvfTYNl, false, false, zTkvew3, null, null, false, 0, 0, null, null, null, bB13E1gA, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(863359760, true, new N1vNRFSd(strZDWsfFRp, jJNLC3lHE, fjjWA4N), sFMiYaMK94T, 54), sFMiYaMK94T, 48, 196608, 16344);
            androidx.compose.runtime.SFMiYa sFMiYa2 = sFMiYaMK94T;
            sFMiYa2.rJCQt16(-1035159080);
            if (rJCQt16(fjjWA4N6).length() > 0) {
                sFMiYa2.rJCQt16(-1035156487);
                Object objSgXstV14 = sFMiYa2.sgXstV();
                if (objSgXstV14 == mY3jR.eszJ2B0a()) {
                    objSgXstV14 = new Function0() { // from class: net.one97.paytm.oauth.sprint.login.layout.XR9Xco
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ItX6BnZf.c1pvtY(fjjWA4N6);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV14);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.material3.EY5bX.eszJ2B0a((Function0) objSgXstV14, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f12)), false, null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-720161355, true, new XbU7b(strEszJ2B0a, jJNLC3lHE2), sFMiYa2, 54), sFMiYa2, 196662, 28);
                sFMiYa2 = sFMiYa2;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            sFMiYa2.rJCQt16(853110058);
            if (!StringsKt.isBlank(strELbhX59K)) {
                androidx.compose.ui.text.ZTkvew3 zTkvew4 = new androidx.compose.ui.text.ZTkvew3(jJNLC3lHE3, fxz8mb.XR9Xco.rjljd6i(14), mY3jR6.osx7Pl0E(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, androidx.compose.ui.text.style.JQAVH.aXYSYCVY.aXYSYCVY(), 0, 0L, null, null, null, 0, 0, null, 16744440, null);
                androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null);
                sFMiYa2.rJCQt16(853128501);
                boolean zANB31q3 = sFMiYa2.aNB31q(actionDispatcher) | sFMiYa2.aNB31q(bindsValue3) | sFMiYa2.aNB31q(qLaNltKDEszJ2B0a);
                Object objSgXstV15 = sFMiYa2.sgXstV();
                if (zANB31q3 || objSgXstV15 == mY3jR.eszJ2B0a()) {
                    objSgXstV15 = new Function0() { // from class: net.one97.paytm.oauth.sprint.login.layout.H8UuVVi
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ItX6BnZf.eImdmIyv(actionDispatcher, bindsValue3, qLaNltKDEszJ2B0a);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV15);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.runtime.SFMiYa sFMiYa3 = sFMiYa2;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(strELbhX59K, androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhUYRSwDm, false, null, null, (Function0) objSgXstV15, 7, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew4, sFMiYa3, 0, 0, 65532);
                sFMiYa2 = sFMiYa3;
            }
            sFMiYa2.uYRSwDm();
            if (jAM6dcNA(fjjWA4N5)) {
                sFMiYa2.rJCQt16(853142508);
                androidx.compose.runtime.SFMiYa sFMiYa4 = sFMiYa2;
                eszJ2B0a.uYRSwDm(jJNLC3lHE3, androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.NUIvmoc.aXYSYCVY(o5z56vt6, androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), 1.0f, false, 2, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(14), 0.0f, 0.0f, 13, null), sFMiYa4, 384, 0);
                sFMiYa4.uYRSwDm();
                sFMiYaMK94T = sFMiYa4;
            } else if (list.isEmpty()) {
                sFMiYa2.rJCQt16(853154683);
                eszJ2B0a.q1ORKN(strAXYSYCVY, jJNLC3lHE, androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.NUIvmoc.aXYSYCVY(o5z56vt6, androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), 1.0f, false, 2, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(14), 0.0f, 0.0f, 13, null), sFMiYa2, 3072, 0);
                androidx.compose.runtime.SFMiYa sFMiYa5 = sFMiYa2;
                sFMiYa5.uYRSwDm();
                sFMiYaMK94T = sFMiYa5;
            } else {
                androidx.compose.runtime.SFMiYa sFMiYa6 = sFMiYa2;
                sFMiYa6.rJCQt16(678442945);
                androidx.compose.ui.JQAVH jqavhUYRSwDm2 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.NUIvmoc.aXYSYCVY(o5z56vt6, androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), 1.0f, false, 2, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(14), 0.0f, 0.0f, 13, null);
                sFMiYa6.rJCQt16(853178425);
                boolean zANB31q4 = sFMiYa6.aNB31q(list) | sFMiYa6.mTWLV(str) | sFMiYa6.bsO5Vo(jJNLC3lHE) | sFMiYa6.bsO5Vo(jJNLC3lHE3) | sFMiYa6.bsO5Vo(jJNLC3lHE5) | sFMiYa6.aNB31q(actionDispatcher) | sFMiYa6.aNB31q(bindsValue3) | sFMiYa6.aNB31q(qLaNltKDEszJ2B0a);
                Object objSgXstV16 = sFMiYa6.sgXstV();
                if (zANB31q4 || objSgXstV16 == mY3jR.eszJ2B0a()) {
                    Object obj3 = new Function1() { // from class: net.one97.paytm.oauth.sprint.login.layout.LksRT6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            return ItX6BnZf.mK94T(list, str, jJNLC3lHE, jJNLC3lHE3, jJNLC3lHE5, actionDispatcher, bindsValue3, qLaNltKDEszJ2B0a, (androidx.compose.foundation.lazy.LksRT6) obj4);
                        }
                    };
                    sFMiYa6.z3luKc(obj3);
                    objSgXstV16 = obj3;
                }
                sFMiYa6.uYRSwDm();
                androidx.compose.foundation.lazy.AAnYcst.eszJ2B0a(jqavhUYRSwDm2, pGzD6265ELbhX59K, null, false, null, null, null, false, (Function1) objSgXstV16, sFMiYa6, 0, 252);
                sFMiYaMK94T = sFMiYa6;
                sFMiYaMK94T.uYRSwDm();
            }
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.oauth.sprint.login.layout.RkdvoZ
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    return ItX6BnZf.nyeBEo(this.njNibPNp, customNodeParams, i10, (androidx.compose.runtime.SFMiYa) obj4, ((Integer) obj5).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0075 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0077  */
    /* JADX WARN: Code duplicated, block: B:42:0x007b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0082  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:57:0x0101  */
    /* JADX WARN: Code duplicated, block: B:60:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:64:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    public final void q1ORKN(final String str, final long j10, androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        String str2;
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        androidx.compose.ui.JQAVH jqavh3;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final androidx.compose.ui.JQAVH jqavh4;
        OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1468394424);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            str2 = str;
        } else {
            str2 = str;
            if ((i10 & 6) == 0) {
                i12 = (sFMiYaMK94T.mTWLV(str2) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.bsO5Vo(j10) ? 32 : 16;
        }
        int i13 = i11 & 4;
        if (i13 == 0) {
            if ((i10 & 384) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 256 : 128;
            }
            if ((i12 & 147) == 146 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i13 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1468394424, i12, -1, "net.one97.paytm.oauth.sprint.login.layout.LoginCountryPickerSheetNode.CountryNotFoundEmptyState (LoginCountryPickerSheetNode.kt:354)");
                }
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.foundation.VaiTyLF.osx7Pl0E(jqavh3, androidx.compose.foundation.VaiTyLF.eLbhX59K(0, sFMiYaMK94T, 0, 1), false, null, false, 14, null);
                androidx.compose.ui.JQAVH jqavh5 = jqavh3;
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.dUI84(), sFMiYaMK94T, 48);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
                function2AXYSYCVY = mY3jR.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(p261ig.U080F.oauth_login_country_not_found, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K, str2, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(105)), null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl(), 0.0f, null, sFMiYaMK94T, ((i12 << 3) & 112) | 24960, 104);
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(str, androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR2, 0.0f, fxz8mb.GU39Hcg.qLLw0g(24), 0.0f, 0.0f, 13, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(j10, fxz8mb.XR9Xco.rjljd6i(18), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), null, null, null, null, fxz8mb.XR9Xco.dUI84(-0.41d), null, null, null, 0L, null, null, null, androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a(), 0, fxz8mb.XR9Xco.rjljd6i(24), null, null, null, 0, 0, null, 16613240, null), sFMiYa2, (i12 & 14) | 48, 0, 65532);
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh5;
            } else {
                sFMiYaMK94T.qLLw0g();
                jqavh4 = jqavh2;
                sFMiYa2 = sFMiYaMK94T;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.oauth.sprint.login.layout.IMpOqqn
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ItX6BnZf.uTIfLNK0(this.njNibPNp, str, j10, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        jqavh2 = jqavh;
        if ((i12 & 147) == 146) {
            if (i13 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1468394424, i12, -1, "net.one97.paytm.oauth.sprint.login.layout.LoginCountryPickerSheetNode.CountryNotFoundEmptyState (LoginCountryPickerSheetNode.kt:354)");
            }
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.foundation.VaiTyLF.osx7Pl0E(jqavh3, androidx.compose.foundation.VaiTyLF.eLbhX59K(0, sFMiYaMK94T, 0, 1), false, null, false, 14, null);
            androidx.compose.ui.JQAVH jqavh6 = jqavh3;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.dUI84(), sFMiYaMK94T, 48);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E3);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a2, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E4, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K2 = yse280u.N1vNRFSd.eLbhX59K(p261ig.U080F.oauth_login_country_not_found, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH.MY3jR mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K2, str2, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(105)), null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl(), 0.0f, null, sFMiYaMK94T, ((i12 << 3) & 112) | 24960, 104);
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(str, androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR4, 0.0f, fxz8mb.GU39Hcg.qLLw0g(24), 0.0f, 0.0f, 13, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(j10, fxz8mb.XR9Xco.rjljd6i(18), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), null, null, null, null, fxz8mb.XR9Xco.dUI84(-0.41d), null, null, null, 0L, null, null, null, androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a(), 0, fxz8mb.XR9Xco.rjljd6i(24), null, null, null, 0, 0, null, 16613240, null), sFMiYa2, (i12 & 14) | 48, 0, 65532);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh6;
        } else {
            if (i13 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1468394424, i12, -1, "net.one97.paytm.oauth.sprint.login.layout.LoginCountryPickerSheetNode.CountryNotFoundEmptyState (LoginCountryPickerSheetNode.kt:354)");
            }
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.foundation.VaiTyLF.osx7Pl0E(jqavh3, androidx.compose.foundation.VaiTyLF.eLbhX59K(0, sFMiYaMK94T, 0, 1), false, null, false, 14, null);
            androidx.compose.ui.JQAVH jqavh7 = jqavh3;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.dUI84(), sFMiYaMK94T, 48);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E5);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR5.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a3, mY3jR5.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR5.dUI84());
            function2AXYSYCVY = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E6, mY3jR5.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt8 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K3 = yse280u.N1vNRFSd.eLbhX59K(p261ig.U080F.oauth_login_country_not_found, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH.MY3jR mY3jR6 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K3, str2, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(105)), null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl(), 0.0f, null, sFMiYaMK94T, ((i12 << 3) & 112) | 24960, 104);
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(str, androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR6, 0.0f, fxz8mb.GU39Hcg.qLLw0g(24), 0.0f, 0.0f, 13, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(j10, fxz8mb.XR9Xco.rjljd6i(18), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), null, null, null, null, fxz8mb.XR9Xco.dUI84(-0.41d), null, null, null, 0L, null, null, null, androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a(), 0, fxz8mb.XR9Xco.rjljd6i(24), null, null, null, 0, 0, null, 16613240, null), sFMiYa2, (i12 & 14) | 48, 0, 65532);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh7;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.oauth.sprint.login.layout.IMpOqqn
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ItX6BnZf.uTIfLNK0(this.njNibPNp, str, j10, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void rrOpSI(ActionDispatcher actionDispatcher, BindsValue bindsValue, kotlinx.coroutines.QLaNltKD qLaNltKD, String str, Map map) {
        if (actionDispatcher == null) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new HicDZW(actionDispatcher, str, map, bindsValue, null), 3, null);
    }

    public final Function3 sVizei() {
        return net.one97.paytm.oauth.sprint.login.layout.AAnYcst.eszJ2B0a.eszJ2B0a();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0055 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0061  */
    /* JADX WARN: Code duplicated, block: B:38:0x008a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0096  */
    /* JADX WARN: Code duplicated, block: B:42:0x009a  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:50:0x0109  */
    /* JADX WARN: Code duplicated, block: B:54:0x0113  */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    public final void uYRSwDm(final long j10, androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        long j11;
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        androidx.compose.ui.JQAVH jqavh3;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        final androidx.compose.ui.JQAVH jqavh4;
        OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1413080537);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            j11 = j10;
        } else {
            j11 = j10;
            if ((i10 & 6) == 0) {
                i12 = i10 | (sFMiYaMK94T.bsO5Vo(j11) ? 4 : 2);
            } else {
                i12 = i10;
            }
        }
        int i13 = i11 & 2;
        if (i13 == 0) {
            if ((i10 & 48) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 32 : 16;
            }
            if ((i12 & 19) == 18 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i13 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1413080537, i12, -1, "net.one97.paytm.oauth.sprint.login.layout.LoginCountryPickerSheetNode.CountryPickerLoadingState (LoginCountryPickerSheetNode.kt:336)");
                }
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
                function2AXYSYCVY = mY3jR.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                androidx.compose.material3.ZQB7k.aXYSYCVY(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(40)), j11, fxz8mb.GU39Hcg.qLLw0g(3), 0L, 0, sFMiYaMK94T, ((i12 << 3) & 112) | 390, 24);
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
            } else {
                sFMiYaMK94T.qLLw0g();
                jqavh4 = jqavh2;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.oauth.sprint.login.layout.AliKj1I
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ItX6BnZf.yxejkub(this.njNibPNp, j10, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        jqavh2 = jqavh;
        if ((i12 & 19) == 18) {
            if (i13 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1413080537, i12, -1, "net.one97.paytm.oauth.sprint.login.layout.LoginCountryPickerSheetNode.CountryPickerLoadingState (LoginCountryPickerSheetNode.kt:336)");
            }
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR2.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn2, mY3jR2.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR2.dUI84());
            function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            androidx.compose.material3.ZQB7k.aXYSYCVY(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(40)), j11, fxz8mb.GU39Hcg.qLLw0g(3), 0L, 0, sFMiYaMK94T, ((i12 << 3) & 112) | 390, 24);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh3;
        } else {
            if (i13 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1413080537, i12, -1, "net.one97.paytm.oauth.sprint.login.layout.LoginCountryPickerSheetNode.CountryPickerLoadingState (LoginCountryPickerSheetNode.kt:336)");
            }
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn3, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
            function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS3 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            androidx.compose.material3.ZQB7k.aXYSYCVY(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(40)), j11, fxz8mb.GU39Hcg.qLLw0g(3), 0L, 0, sFMiYaMK94T, ((i12 << 3) & 112) | 390, 24);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh3;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.oauth.sprint.login.layout.AliKj1I
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ItX6BnZf.yxejkub(this.njNibPNp, j10, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void yiLiUsMh(ActionDispatcher actionDispatcher, BindsValue bindsValue, kotlinx.coroutines.QLaNltKD qLaNltKD) {
        if (actionDispatcher == null) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new JQAVH(actionDispatcher, bindsValue, null), 3, null);
    }

    public final void z3luKc(final tg.XbU7b.MY3jR mY3jR, final boolean z10, final boolean z11, final long j10, final long j11, final long j12, final Function0 function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        tg.XbU7b.MY3jR mY3jR2;
        int i11;
        Function0 function1;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1062862345);
        if ((i10 & 6) == 0) {
            mY3jR2 = mY3jR;
            i11 = (sFMiYaMK94T.aNB31q(mY3jR2) ? 4 : 2) | i10;
        } else {
            mY3jR2 = mY3jR;
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.rtsRj(z10) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.rtsRj(z11) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.bsO5Vo(j10) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i10 & 24576) == 0) {
            i11 |= sFMiYaMK94T.bsO5Vo(j11) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= sFMiYaMK94T.bsO5Vo(j12) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            function1 = function0;
            i11 |= sFMiYaMK94T.aNB31q(function1) ? 1048576 : 524288;
        } else {
            function1 = function0;
        }
        if ((599187 & i11) == 599186 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1062862345, i11, -1, "net.one97.paytm.oauth.sprint.login.layout.LoginCountryPickerSheetNode.CountryRow (LoginCountryPickerSheetNode.kt:392)");
            }
            p596tg.W7Cnq5 w7Cnq5EszJ2B0a = mY3jR2.eszJ2B0a();
            androidx.compose.ui.JQAVH.MY3jR mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.SFMiYa.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), false, null, null, function1, 7, null);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR4 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = mY3jR4.rjljd6i();
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYaMK94T, 48);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR5.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR5.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR5.dUI84());
            Function2 function2AXYSYCVY = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR5.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            float f10 = 20;
            B7egvu.aXYSYCVY(w7Cnq5EszJ2B0a.zDWsfFRp(), androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(mY3jR3, fxz8mb.GU39Hcg.qLLw0g((float) 26.67d), fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYaMK94T, 48, 0);
            androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR3, 1.0f, false, 2, null), fxz8mb.GU39Hcg.qLLw0g(12), 0.0f, 0.0f, 0.0f, 14, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR4.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm);
            Function0 function0EszJ2B0a2 = mY3jR5.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a, mY3jR5.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR5.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR5.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR4.rjljd6i(), sFMiYaMK94T, 48);
            int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN);
            Function0 function0EszJ2B0a3 = mY3jR5.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdAXYSYCVY2, mY3jR5.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR5.dUI84());
            Function2 function2AXYSYCVY3 = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR5.osx7Pl0E());
            androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR3, 1.0f, false, 2, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY3 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR4.rjljd6i(), sFMiYaMK94T, 48);
            int iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl);
            Function0 function0EszJ2B0a4 = mY3jR5.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a4 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdAXYSYCVY3, mY3jR5.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp4, mY3jR5.dUI84());
            Function2 function2AXYSYCVY4 = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E4, mY3jR5.osx7Pl0E());
            sFMiYaMK94T.rJCQt16(997761052);
            if (mY3jR2.zDWsfFRp().length() > 0) {
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(mY3jR2.zDWsfFRp(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(j10, fxz8mb.XR9Xco.rjljd6i(16), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYaMK94T, 0, 0, 65534);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(997771390);
            if (mY3jR2.eLbhX59K().length() > 0) {
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(mY3jR2.eLbhX59K(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(j11, fxz8mb.XR9Xco.rjljd6i(16), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYaMK94T, 0, 0, 65534);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(997781784);
            if (mY3jR2.aXYSYCVY().length() > 0) {
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(mY3jR2.aXYSYCVY(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(j10, fxz8mb.XR9Xco.rjljd6i(16), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYaMK94T, 0, 0, 65534);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(997792169);
            if (z10) {
                androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(p261ig.U080F.oauth_login_green_circle_tick, sFMiYaMK94T, 0), null, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(6), 0.0f, 0.0f, 0.0f, 14, null), fxz8mb.GU39Hcg.qLLw0g(24)), null, null, 0.0f, null, sFMiYaMK94T, 432, 120);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(ku.XbU7b.ANY_NON_NULL_MARKER + w7Cnq5EszJ2B0a.eLbhX59K(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(j10, fxz8mb.XR9Xco.rjljd6i(16), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYaMK94T, 0, 0, 65534);
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.rJCQt16(1169060710);
            if (z11) {
                androidx.compose.material3.PGzD6265.eszJ2B0a(null, fxz8mb.GU39Hcg.qLLw0g(1), j12, sFMiYaMK94T, ((i11 >> 9) & 896) | 48, 1);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.oauth.sprint.login.layout.AXWzg4r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ItX6BnZf.egsKh(this.njNibPNp, mY3jR, z10, z11, j10, j11, j12, function0, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
