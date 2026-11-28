package net.one97.paytm.searchv2.customview;

import android.content.Context;
import android.util.AttributeSet;
import androidx.compose.foundation.layout.BcXKTU;
import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.VaiTyLF;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.foundation.text.LksRT6;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.RkdvoZ;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.platform.AbstractComposeView;
import androidx.compose.ui.text.Kuh1mAB7;
import androidx.compose.ui.text.input.CWlPQz9u;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.design.element.BUkEd;
import net.one97.paytm.design.element.IY86dI;
import net.one97.paytm.design.element.PaytmVoiceSearchConfiguration;
import net.one97.paytm.design.v3.components.compose.CPitRVD;
import net.one97.paytm.design.v3.components.compose.ItX6BnZf;
import net.one97.paytm.design.v3.components.compose.Q5YIo;
import net.one97.paytm.searchv2.viewmodel.SearchFragmentVM;
import net.one97.storefront.utils.LogUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 g2\u00020\u0001:\u0001hB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0003¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0017¢\u0006\u0004\b\u000e\u0010\fR+\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R+\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\u00188F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR;\u0010&\u001a\n  *\u0004\u0018\u00010\u001f0\u001f2\u000e\u0010\u0010\u001a\n  *\u0004\u0018\u00010\u001f0\u001f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b!\u0010\u0012\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R+\u0010-\u001a\u00020'2\u0006\u0010\u0010\u001a\u00020'8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b(\u0010\u0012\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u00105\u001a\u0004\u0018\u00010.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R+\u00109\u001a\u00020'2\u0006\u0010\u0010\u001a\u00020'8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b6\u0010\u0012\u001a\u0004\b7\u0010*\"\u0004\b8\u0010,R+\u0010@\u001a\u00020:2\u0006\u0010\u0010\u001a\u00020:8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b;\u0010\u0012\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001b\u0010F\u001a\u00020A8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\"\u0010I\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010*\"\u0004\bJ\u0010,R\"\u0010R\u001a\u00020K8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR:\u0010[\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010S2\u000e\u0010T\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010S8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR/\u0010b\u001a\u0004\u0018\u00010\\2\b\u0010\u0010\u001a\u0004\u0018\u00010\\8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b]\u0010\u0012\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR+\u0010f\u001a\u00020'2\u0006\u0010\u0010\u001a\u00020'8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bc\u0010\u0012\u001a\u0004\bd\u0010*\"\u0004\be\u0010,¨\u0006i"}, d2 = {"Lnet/one97/paytm/searchv2/customview/HomeSearchHeaderComposeView;", "Landroidx/compose/ui/platform/AbstractComposeView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "sMxPLer", "(Landroidx/compose/runtime/SFMiYa;I)V", "n84TFkA9", "Content", "Landroidx/compose/ui/text/input/CWlPQz9u;", "<set-?>", "njNibPNp", "Landroidx/compose/runtime/FjjWA4N;", "getSearchQuery", "()Landroidx/compose/ui/text/input/CWlPQz9u;", "setSearchQuery", "(Landroidx/compose/ui/text/input/CWlPQz9u;)V", "searchQuery", "Lnet/one97/paytm/design/element/BUkEd;", "vo5p9AUA", "getSearchPlaceholder", "()Lnet/one97/paytm/design/element/BUkEd;", "setSearchPlaceholder", "(Lnet/one97/paytm/design/element/BUkEd;)V", "searchPlaceholder", "", "kotlin.jvm.PlatformType", "gmzPK", "getDebounceTime", "()Ljava/lang/Long;", "setDebounceTime", "(Ljava/lang/Long;)V", "debounceTime", "", "zYD7SXW6", "getSearchHeaderProgress", "()Z", "setSearchHeaderProgress", "(Z)V", "searchHeaderProgress", "LVm/AAnYcst;", "xINpNt2d", "LVm/AAnYcst;", "getEventListener", "()LVm/AAnYcst;", "setEventListener", "(LVm/AAnYcst;)V", "eventListener", "fdmP9GD", "aNB31q", "setVoiceSearchEnabled", "isVoiceSearchEnabled", "Lnet/one97/paytm/design/element/IY86dI;", "vskcqLTQ", "getPaytmVoiceSearch", "()Lnet/one97/paytm/design/element/IY86dI;", "setPaytmVoiceSearch", "(Lnet/one97/paytm/design/element/IY86dI;)V", "paytmVoiceSearch", "Landroidx/compose/ui/focus/LksRT6;", "pz7TsV", "Lkotlin/Lazy;", "getFocusRequester", "()Landroidx/compose/ui/focus/LksRT6;", "focusRequester", "dNE3s", "Z", "isFromBottomTab", "setFromBottomTab", "Lnet/one97/paytm/searchv2/viewmodel/SearchFragmentVM;", "i2VlO", "Lnet/one97/paytm/searchv2/viewmodel/SearchFragmentVM;", "getViewModel", "()Lnet/one97/paytm/searchv2/viewmodel/SearchFragmentVM;", "setViewModel", "(Lnet/one97/paytm/searchv2/viewmodel/SearchFragmentVM;)V", "viewModel", "Lkotlin/Function0;", "value", "zigsCJW", "Lkotlin/jvm/functions/Function0;", "getMicClickListener", "()Lkotlin/jvm/functions/Function0;", "setMicClickListener", "(Lkotlin/jvm/functions/Function0;)V", "micClickListener", "Lbd/MY3jR;", "ca3iT", "getMicIconConfig", "()Lbd/MY3jR;", "setMicIconConfig", "(Lbd/MY3jR;)V", "micIconConfig", "bBHqyf", "ydGaB1bU", "setSwitchFirstOption", "isSwitchFirstOption", "xnFvJEz", "MY3jR", "home_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HomeSearchHeaderComposeView extends AbstractComposeView {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final FjjWA4N isSwitchFirstOption;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final FjjWA4N micIconConfig;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public boolean isFromBottomTab;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final FjjWA4N isVoiceSearchEnabled;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final FjjWA4N debounceTime;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public SearchFragmentVM viewModel;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final FjjWA4N searchQuery;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final Lazy focusRequester;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final FjjWA4N searchPlaceholder;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final FjjWA4N paytmVoiceSearch;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public Vm.AAnYcst eventListener;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final FjjWA4N searchHeaderProgress;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public Function0 micClickListener;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int cOkM2 = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function2 {
        public AAnYcst() {
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1910090205, i10, -1, "net.one97.paytm.searchv2.customview.HomeSearchHeaderComposeView.Content.<anonymous> (HomeSearchHeaderComposeView.kt:99)");
            }
            HomeSearchHeaderComposeView.this.sMxPLer(sFMiYa, 0);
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

    /* JADX INFO: renamed from: net.one97.paytm.searchv2.customview.HomeSearchHeaderComposeView$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(HomeSearchHeaderComposeView h10, boolean z10) {
            Intrinsics.checkNotNullParameter(h10, "h");
            h10.setFromBottomTab(z10);
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ HomeSearchHeaderComposeView njNibPNp;

            /* JADX INFO: renamed from: net.one97.paytm.searchv2.customview.HomeSearchHeaderComposeView$RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C2008MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ Boolean $isKeyboardOpen;
                int label;
                final /* synthetic */ HomeSearchHeaderComposeView this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C2008MY3jR(Boolean bool, HomeSearchHeaderComposeView homeSearchHeaderComposeView, Continuation<? super C2008MY3jR> continuation) {
                    super(2, continuation);
                    this.$isKeyboardOpen = bool;
                    this.this$0 = homeSearchHeaderComposeView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C2008MY3jR(this.$isKeyboardOpen, this.this$0, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    if (this.$isKeyboardOpen.booleanValue()) {
                        this.this$0.getFocusRequester().dUI84();
                    } else {
                        Boxing.boxBoolean(this.this$0.getFocusRequester().ivfTYNl());
                    }
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((C2008MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            public MY3jR(HomeSearchHeaderComposeView homeSearchHeaderComposeView) {
                this.njNibPNp = homeSearchHeaderComposeView;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Boolean bool, Continuation continuation) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(p467p7.AAnYcst.eszJ2B0a.aXYSYCVY()), null, null, new C2008MY3jR(bool, this.njNibPNp, null), 3, null);
                return Unit.INSTANCE;
            }
        }

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeSearchHeaderComposeView.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                HomeSearchHeaderComposeView homeSearchHeaderComposeView = HomeSearchHeaderComposeView.this;
                if (homeSearchHeaderComposeView.viewModel != null) {
                    Boolean bool = (Boolean) homeSearchHeaderComposeView.getViewModel().getSearchKeyboardLiveData().getValue();
                    if (bool == null) {
                        kotlinx.coroutines.flow.HicDZW hicDZWEszJ2B0a = androidx.lifecycle.Bv3FS.eszJ2B0a(HomeSearchHeaderComposeView.this.getViewModel().getSearchKeyboardLiveData());
                        MY3jR mY3jR = new MY3jR(HomeSearchHeaderComposeView.this);
                        this.label = 1;
                        if (hicDZWEszJ2B0a.collect(mY3jR, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else if (bool.booleanValue()) {
                        HomeSearchHeaderComposeView.this.getFocusRequester().dUI84();
                    } else {
                        Boxing.boxBoolean(HomeSearchHeaderComposeView.this.getFocusRequester().ivfTYNl());
                    }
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

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HomeSearchHeaderComposeView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final Unit bsO5Vo(HomeSearchHeaderComposeView homeSearchHeaderComposeView, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        homeSearchHeaderComposeView.n84TFkA9(sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit c1pvtY(HomeSearchHeaderComposeView homeSearchHeaderComposeView) {
        Vm.AAnYcst aAnYcst = homeSearchHeaderComposeView.eventListener;
        if (aAnYcst != null) {
            aAnYcst.vOPeUOp();
        }
        return Unit.INSTANCE;
    }

    public static final Unit ceTXybVl(HomeSearchHeaderComposeView homeSearchHeaderComposeView) {
        Vm.AAnYcst aAnYcst = homeSearchHeaderComposeView.eventListener;
        if (aAnYcst != null) {
            aAnYcst.d1Kf5();
        }
        return Unit.INSTANCE;
    }

    public static final Unit d3penA(HomeSearchHeaderComposeView homeSearchHeaderComposeView, String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        Vm.AAnYcst aAnYcst = homeSearchHeaderComposeView.eventListener;
        if (aAnYcst != null) {
            aAnYcst.oqgjooY();
        }
        return Unit.INSTANCE;
    }

    public static final Unit eImdmIyv(HomeSearchHeaderComposeView homeSearchHeaderComposeView, boolean z10) {
        homeSearchHeaderComposeView.setSwitchFirstOption(z10);
        return Unit.INSTANCE;
    }

    public static final Unit eTQUrp(HomeSearchHeaderComposeView homeSearchHeaderComposeView, LksRT6 KeyboardActions) {
        Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
        Vm.AAnYcst aAnYcst = homeSearchHeaderComposeView.eventListener;
        if (aAnYcst != null) {
            aAnYcst.oqgjooY();
        }
        return Unit.INSTANCE;
    }

    public static final Unit egsKh(HomeSearchHeaderComposeView homeSearchHeaderComposeView, CWlPQz9u it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        Vm.AAnYcst aAnYcst = homeSearchHeaderComposeView.eventListener;
        if (aAnYcst != null) {
            aAnYcst.nZaGFW(it2);
        }
        return Unit.INSTANCE;
    }

    public static final Unit fk0tr(HomeSearchHeaderComposeView homeSearchHeaderComposeView) {
        Vm.AAnYcst aAnYcst = homeSearchHeaderComposeView.eventListener;
        if (aAnYcst != null) {
            aAnYcst.oqgjooY();
        }
        return Unit.INSTANCE;
    }

    public static final Unit gA0EO(HomeSearchHeaderComposeView homeSearchHeaderComposeView) {
        Vm.AAnYcst aAnYcst = homeSearchHeaderComposeView.eventListener;
        if (aAnYcst != null) {
            aAnYcst.d1Kf5();
        }
        return Unit.INSTANCE;
    }

    public static final Unit jdF33N(HomeSearchHeaderComposeView homeSearchHeaderComposeView) {
        Vm.AAnYcst aAnYcst = homeSearchHeaderComposeView.eventListener;
        if (aAnYcst != null) {
            aAnYcst.vOPeUOp();
        }
        return Unit.INSTANCE;
    }

    public static final Unit mK94T(HomeSearchHeaderComposeView homeSearchHeaderComposeView, LksRT6 KeyboardActions) {
        Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
        Vm.AAnYcst aAnYcst = homeSearchHeaderComposeView.eventListener;
        if (aAnYcst != null) {
            aAnYcst.oqgjooY();
        }
        return Unit.INSTANCE;
    }

    public static final androidx.compose.ui.focus.LksRT6 myMyVU() {
        return new androidx.compose.ui.focus.LksRT6();
    }

    public static final Unit nyeBEo(HomeSearchHeaderComposeView homeSearchHeaderComposeView, CWlPQz9u it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        Vm.AAnYcst aAnYcst = homeSearchHeaderComposeView.eventListener;
        if (aAnYcst != null) {
            aAnYcst.nZaGFW(it2);
        }
        return Unit.INSTANCE;
    }

    public static final void sgXstV(HomeSearchHeaderComposeView homeSearchHeaderComposeView, boolean z10) {
        INSTANCE.eszJ2B0a(homeSearchHeaderComposeView, z10);
    }

    public static final Unit wtGiK9b(HomeSearchHeaderComposeView homeSearchHeaderComposeView, String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        Vm.AAnYcst aAnYcst = homeSearchHeaderComposeView.eventListener;
        if (aAnYcst != null) {
            aAnYcst.oqgjooY();
        }
        return Unit.INSTANCE;
    }

    public static final Unit z3luKc(HomeSearchHeaderComposeView homeSearchHeaderComposeView, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        homeSearchHeaderComposeView.sMxPLer(sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public void Content(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(-2090633619);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-2090633619, i10, -1, "net.one97.paytm.searchv2.customview.HomeSearchHeaderComposeView.Content (HomeSearchHeaderComposeView.kt:85)");
        }
        p740yc.MY3jR mY3jRAXYSYCVY = p740yc.RFQ3AA8.aXYSYCVY();
        boolean z10 = false;
        if (mY3jRAXYSYCVY != null && mY3jRAXYSYCVY.isDarkThemeEnabled(getContext())) {
            z10 = true;
        }
        Xc.XbU7b.rjljd6i(z10 ? Uc.MY3jR.PAYTM_DARK_V3 : Uc.MY3jR.PAYTM_LIGHT_V3, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1910090205, true, new AAnYcst(), sFMiYa, 54), sFMiYa, 48);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
    }

    public final boolean aNB31q() {
        return ((Boolean) this.isVoiceSearchEnabled.getValue()).booleanValue();
    }

    public final Long getDebounceTime() {
        return (Long) this.debounceTime.getValue();
    }

    public final Vm.AAnYcst getEventListener() {
        return this.eventListener;
    }

    public final androidx.compose.ui.focus.LksRT6 getFocusRequester() {
        return (androidx.compose.ui.focus.LksRT6) this.focusRequester.getValue();
    }

    public final Function0<Boolean> getMicClickListener() {
        return this.micClickListener;
    }

    public final p046bd.MY3jR getMicIconConfig() {
        return (p046bd.MY3jR) this.micIconConfig.getValue();
    }

    public final IY86dI getPaytmVoiceSearch() {
        return (IY86dI) this.paytmVoiceSearch.getValue();
    }

    public final boolean getSearchHeaderProgress() {
        return ((Boolean) this.searchHeaderProgress.getValue()).booleanValue();
    }

    public final BUkEd getSearchPlaceholder() {
        return (BUkEd) this.searchPlaceholder.getValue();
    }

    public final CWlPQz9u getSearchQuery() {
        return (CWlPQz9u) this.searchQuery.getValue();
    }

    public final SearchFragmentVM getViewModel() {
        SearchFragmentVM searchFragmentVM = this.viewModel;
        if (searchFragmentVM != null) {
            return searchFragmentVM;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void n84TFkA9(androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-102189251);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-102189251, i11, -1, "net.one97.paytm.searchv2.customview.HomeSearchHeaderComposeView.ObserveSearchKeyboardFocus (HomeSearchHeaderComposeView.kt:179)");
            }
            Unit unit = Unit.INSTANCE;
            sFMiYaMK94T.rJCQt16(-1231573969);
            boolean zANB31q = sFMiYaMK94T.aNB31q(this);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new RFQ3AA8(null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(unit, (Function2) objSgXstV, sFMiYaMK94T, 6);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.searchv2.customview.Bv3FS
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HomeSearchHeaderComposeView.bsO5Vo(this.njNibPNp, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void sMxPLer(androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(999173080);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(999173080, i11, -1, "net.one97.paytm.searchv2.customview.HomeSearchHeaderComposeView.SearchHeaderContent (HomeSearchHeaderComposeView.kt:105)");
            }
            if (this.isFromBottomTab) {
                sFMiYaMK94T.rJCQt16(1138674450);
                androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                float f10 = 4;
                float f11 = 12;
                androidx.compose.ui.JQAVH jqavhAXYSYCVY = Wg91SLQ.aXYSYCVY(Db8eU7XV.uTIfLNK0(Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f10)), 0.0f, fxz8mb.GU39Hcg.qLLw0g(56), 1, null);
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhWtGiK9b = Wg91SLQ.wtGiK9b(jqavhAXYSYCVY, mY3jR2.ivfTYNl(), false, 2, null);
                UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR2.q1ORKN(), sFMiYaMK94T, 0);
                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhWtGiK9b);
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
                Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
                BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
                CWlPQz9u searchQuery = getSearchQuery();
                BUkEd searchPlaceholder = getSearchPlaceholder();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.focus.RkdvoZ.eszJ2B0a(Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), getFocusRequester());
                Long debounceTime = getDebounceTime();
                Intrinsics.checkNotNullExpressionValue(debounceTime, "<get-debounceTime>(...)");
                long jLongValue = debounceTime.longValue();
                boolean searchHeaderProgress = getSearchHeaderProgress();
                CPitRVD cPitRVDEszJ2B0a = CPitRVD.osx7Pl0E.eszJ2B0a();
                boolean zANB31q = aNB31q();
                IY86dI paytmVoiceSearch = getPaytmVoiceSearch();
                Function0 function0 = this.micClickListener;
                sFMiYaMK94T.rJCQt16(-396572933);
                boolean zANB31q2 = sFMiYaMK94T.aNB31q(this);
                Object objSgXstV = sFMiYaMK94T.sgXstV();
                if (zANB31q2 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: net.one97.paytm.searchv2.customview.GU39Hcg
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HomeSearchHeaderComposeView.eTQUrp(this.njNibPNp, (LksRT6) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.text.RkdvoZ rkdvoZ = new androidx.compose.foundation.text.RkdvoZ(null, null, null, null, (Function1) objSgXstV, null, 47, null);
                p046bd.MY3jR micIconConfig = getMicIconConfig();
                sFMiYaMK94T.rJCQt16(-396586631);
                boolean zANB31q3 = sFMiYaMK94T.aNB31q(this);
                Object objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zANB31q3 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.searchv2.customview.HicDZW
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HomeSearchHeaderComposeView.nyeBEo(this.njNibPNp, (CWlPQz9u) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                Function1 function1 = (Function1) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-396568377);
                boolean zANB31q4 = sFMiYaMK94T.aNB31q(this);
                Object objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zANB31q4 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.searchv2.customview.JQAVH
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HomeSearchHeaderComposeView.wtGiK9b(this.njNibPNp, (String) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                Function1 function2 = (Function1) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-396589235);
                boolean zANB31q5 = sFMiYaMK94T.aNB31q(this);
                Object objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (zANB31q5 || objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV4 = new Function0() { // from class: net.one97.paytm.searchv2.customview.Lx1jI
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return HomeSearchHeaderComposeView.jdF33N(this.njNibPNp);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                Function0 function3 = (Function0) objSgXstV4;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-396565812);
                boolean zANB31q6 = sFMiYaMK94T.aNB31q(this);
                Object objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (zANB31q6 || objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV5 = new Function0() { // from class: net.one97.paytm.searchv2.customview.SFMiYa
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return HomeSearchHeaderComposeView.gA0EO(this.njNibPNp);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                Function0 function4 = (Function0) objSgXstV5;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-396577753);
                boolean zANB31q7 = sFMiYaMK94T.aNB31q(this);
                Object objSgXstV6 = sFMiYaMK94T.sgXstV();
                if (zANB31q7 || objSgXstV6 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV6 = new Function0() { // from class: net.one97.paytm.searchv2.customview.U080F
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return HomeSearchHeaderComposeView.fk0tr(this.njNibPNp);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
                Q5YIo.fk0tr(searchQuery, function1, jqavhEszJ2B0a, searchPlaceholder, cPitRVDEszJ2B0a, false, false, 0, 0, 0, function2, null, function3, function0, function4, (Function0) objSgXstV6, zANB31q, paytmVoiceSearch, micIconConfig, false, false, null, null, rkdvoZ, 0, null, searchHeaderProgress, jLongValue, null, false, sFMiYa2, (BUkEd.eszJ2B0a << 9) | 24576, p046bd.MY3jR.oZ7qYn << 24, 0, 863505376);
                sFMiYa2.dUI84();
                sFMiYa2.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(1137150025);
                CWlPQz9u searchQuery2 = getSearchQuery();
                BUkEd searchPlaceholder2 = getSearchPlaceholder();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.focus.RkdvoZ.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), getFocusRequester());
                Long debounceTime2 = getDebounceTime();
                Intrinsics.checkNotNullExpressionValue(debounceTime2, "<get-debounceTime>(...)");
                long jLongValue2 = debounceTime2.longValue();
                boolean searchHeaderProgress2 = getSearchHeaderProgress();
                boolean zANB31q8 = aNB31q();
                IY86dI paytmVoiceSearch2 = getPaytmVoiceSearch();
                Function0 function5 = this.micClickListener;
                sFMiYaMK94T.rJCQt16(-1902956268);
                boolean zANB31q9 = sFMiYaMK94T.aNB31q(this);
                Object objSgXstV7 = sFMiYaMK94T.sgXstV();
                if (zANB31q9 || objSgXstV7 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV7 = new Function1() { // from class: net.one97.paytm.searchv2.customview.VVpVRy
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HomeSearchHeaderComposeView.mK94T(this.njNibPNp, (LksRT6) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.text.RkdvoZ rkdvoZ2 = new androidx.compose.foundation.text.RkdvoZ(null, null, null, null, (Function1) objSgXstV7, null, 47, null);
                p046bd.MY3jR micIconConfig2 = getMicIconConfig();
                CPitRVD cPitRVDEszJ2B0a2 = CPitRVD.osx7Pl0E.eszJ2B0a();
                net.one97.paytm.design.v3.components.compose.N1vNRFSd n1vNRFSd = net.one97.paytm.design.v3.components.compose.N1vNRFSd.SegmentedPill;
                boolean zYdGaB1bU = ydGaB1bU();
                sFMiYaMK94T.rJCQt16(-1902966406);
                boolean zANB31q10 = sFMiYaMK94T.aNB31q(this);
                Object objSgXstV8 = sFMiYaMK94T.sgXstV();
                if (zANB31q10 || objSgXstV8 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV8 = new Function1() { // from class: net.one97.paytm.searchv2.customview.Gyx10a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HomeSearchHeaderComposeView.egsKh(this.njNibPNp, (CWlPQz9u) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV8);
                }
                Function1 function6 = (Function1) objSgXstV8;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1902949683);
                boolean zANB31q11 = sFMiYaMK94T.aNB31q(this);
                Object objSgXstV9 = sFMiYaMK94T.sgXstV();
                if (zANB31q11 || objSgXstV9 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV9 = new Function0() { // from class: net.one97.paytm.searchv2.customview.NUIvmoc
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return HomeSearchHeaderComposeView.ceTXybVl(this.njNibPNp);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV9);
                }
                Function0 function7 = (Function0) objSgXstV9;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1902952216);
                boolean zANB31q12 = sFMiYaMK94T.aNB31q(this);
                Object objSgXstV10 = sFMiYaMK94T.sgXstV();
                if (zANB31q12 || objSgXstV10 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV10 = new Function1() { // from class: net.one97.paytm.searchv2.customview.O5Z56VT6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HomeSearchHeaderComposeView.d3penA(this.njNibPNp, (String) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV10);
                }
                Function1 function8 = (Function1) objSgXstV10;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1902968882);
                boolean zANB31q13 = sFMiYaMK94T.aNB31q(this);
                Object objSgXstV11 = sFMiYaMK94T.sgXstV();
                if (zANB31q13 || objSgXstV11 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV11 = new Function0() { // from class: net.one97.paytm.searchv2.customview.AXWzg4r
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return HomeSearchHeaderComposeView.c1pvtY(this.njNibPNp);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV11);
                }
                Function0 function9 = (Function0) objSgXstV11;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1902938049);
                boolean zANB31q14 = sFMiYaMK94T.aNB31q(this);
                Object objSgXstV12 = sFMiYaMK94T.sgXstV();
                if (zANB31q14 || objSgXstV12 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV12 = new Function1() { // from class: net.one97.paytm.searchv2.customview.JmXmcSi
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HomeSearchHeaderComposeView.eImdmIyv(this.njNibPNp, ((Boolean) obj).booleanValue());
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV12);
                }
                sFMiYaMK94T.uYRSwDm();
                ItX6BnZf.dUI84(searchQuery2, function6, null, jqavhEszJ2B0a2, 0, null, null, true, false, 0, 0, null, function7, null, function8, function9, function5, false, zYdGaB1bU, (Function1) objSgXstV12, null, rkdvoZ2, null, 0, null, searchPlaceholder2, searchHeaderProgress2, jLongValue2, micIconConfig2, paytmVoiceSearch2, zANB31q8, cPitRVDEszJ2B0a2, n1vNRFSd, false, sFMiYaMK94T, 12582912, 0, (BUkEd.eszJ2B0a << 15) | (p046bd.MY3jR.oZ7qYn << 24), 432, 30551924, 4);
                n84TFkA9(sFMiYaMK94T, i11 & 14);
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.searchv2.customview.VI3TfJlk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HomeSearchHeaderComposeView.z3luKc(this.njNibPNp, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void setDebounceTime(Long l10) {
        this.debounceTime.setValue(l10);
    }

    public final void setEventListener(Vm.AAnYcst aAnYcst) {
        this.eventListener = aAnYcst;
    }

    public final void setFromBottomTab(boolean z10) {
        this.isFromBottomTab = z10;
    }

    public final void setMicClickListener(Function0<Boolean> function0) {
        this.micClickListener = function0;
        if (function0 != null) {
            LogUtils.d("CA-205945", "HomeSearchHeaderComposeView.micClickListener set successfully");
        }
    }

    public final void setMicIconConfig(p046bd.MY3jR mY3jR) {
        this.micIconConfig.setValue(mY3jR);
    }

    public final void setPaytmVoiceSearch(IY86dI iY86dI) {
        Intrinsics.checkNotNullParameter(iY86dI, "<set-?>");
        this.paytmVoiceSearch.setValue(iY86dI);
    }

    public final void setSearchHeaderProgress(boolean z10) {
        this.searchHeaderProgress.setValue(Boolean.valueOf(z10));
    }

    public final void setSearchPlaceholder(BUkEd bUkEd) {
        Intrinsics.checkNotNullParameter(bUkEd, "<set-?>");
        this.searchPlaceholder.setValue(bUkEd);
    }

    public final void setSearchQuery(CWlPQz9u cWlPQz9u) {
        Intrinsics.checkNotNullParameter(cWlPQz9u, "<set-?>");
        this.searchQuery.setValue(cWlPQz9u);
    }

    public final void setSwitchFirstOption(boolean z10) {
        this.isSwitchFirstOption.setValue(Boolean.valueOf(z10));
    }

    public final void setViewModel(SearchFragmentVM searchFragmentVM) {
        Intrinsics.checkNotNullParameter(searchFragmentVM, "<set-?>");
        this.viewModel = searchFragmentVM;
    }

    public final void setVoiceSearchEnabled(boolean z10) {
        this.isVoiceSearchEnabled.setValue(Boolean.valueOf(z10));
    }

    public final boolean ydGaB1bU() {
        return ((Boolean) this.isSwitchFirstOption.getValue()).booleanValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HomeSearchHeaderComposeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ HomeSearchHeaderComposeView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeSearchHeaderComposeView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.searchQuery = AWBQ0Hz.ivfTYNl(new CWlPQz9u((String) null, 0L, (Kuh1mAB7) null, 7, (DefaultConstructorMarker) null), null, 2, null);
        this.searchPlaceholder = AWBQ0Hz.ivfTYNl(new BUkEd.AAnYcst("Search for contacts to pay"), null, 2, null);
        this.debounceTime = AWBQ0Hz.ivfTYNl(yc.AAnYcst.N1vNRFSd.eszJ2B0a, null, 2, null);
        Boolean bool = Boolean.FALSE;
        this.searchHeaderProgress = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
        this.isVoiceSearchEnabled = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
        PaytmVoiceSearchConfiguration paytmVoiceSearchConfiguration = null;
        String str = null;
        this.paytmVoiceSearch = AWBQ0Hz.ivfTYNl(new IY86dI(paytmVoiceSearchConfiguration, null, str, 7, null), null, 2, null);
        this.focusRequester = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.searchv2.customview.W7Cnq5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HomeSearchHeaderComposeView.myMyVU();
            }
        });
        this.micIconConfig = AWBQ0Hz.ivfTYNl(null, null, 2, null);
        this.isSwitchFirstOption = AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
    }
}
