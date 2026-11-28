package net.one97.paytm.searchv2.customview;

import android.content.Context;
import android.provider.Settings;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.widget.FrameLayout;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.BcXKTU;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.HTDmd;
import androidx.compose.runtime.IvVqPzQ;
import androidx.compose.runtime.LksRT6;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.text.Kuh1mAB7;
import androidx.compose.ui.text.input.CWlPQz9u;
import androidx.fragment.app.FragmentActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.design.element.BUkEd;
import net.one97.paytm.design.element.IY86dI;
import net.one97.paytm.design.v3.components.compose.Q5YIo;
import net.one97.paytm.homepage.viewmodel.SFHomeVM;
import net.one97.storefront.utils.LogUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 {2\u00020\u0001:\u0001|B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0017\u0010\u000fJ\r\u0010\u0018\u001a\u00020\r¢\u0006\u0004\b\u0018\u0010\u000fJ\u000f\u0010\u0019\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0019\u0010\u000fJ\u0015\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010+\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R+\u00104\u001a\u00020,2\u0006\u0010-\u001a\u00020,8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u0010<\u001a\u0004\u0018\u0001058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R+\u0010A\u001a\u00020\n2\u0006\u0010-\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b=\u0010/\u001a\u0004\b>\u0010\f\"\u0004\b?\u0010@R+\u0010H\u001a\u00020B2\u0006\u0010-\u001a\u00020B8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bC\u0010/\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010J\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010#\u001a\u0004\bJ\u0010\f\"\u0004\bK\u0010@R\"\u0010S\u001a\u00020L8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR*\u0010[\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010T8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR$\u0010a\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010\u001dR/\u0010h\u001a\u0004\u0018\u00010b2\b\u0010-\u001a\u0004\u0018\u00010b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bc\u0010/\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR+\u0010l\u001a\u00020\n2\u0006\u0010-\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bi\u0010/\u001a\u0004\bj\u0010\f\"\u0004\bk\u0010@R+\u0010r\u001a\u00020\u00132\u0006\u0010-\u001a\u00020\u00138B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010\u0016R\"\u0010z\u001a\u00020s8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bt\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010y¨\u0006}"}, d2 = {"Lnet/one97/paytm/searchv2/customview/HomeFragmentSearchComposeView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "oZ7qYn", "()Z", "", "qLLw0g", "()V", "dUI84", "eLbhX59K", "(Landroidx/compose/runtime/SFMiYa;I)V", "", "fraction", "uTIfLNK0", "(F)V", "onAttachedToWindow", "osx7Pl0E", "onDetachedFromWindow", "", "msg", "zPJpxWz", "(Ljava/lang/String;)V", "Landroidx/compose/ui/platform/ComposeView;", "njNibPNp", "Landroidx/compose/ui/platform/ComposeView;", "composeView", "vo5p9AUA", "Z", "isComposeInitialized", "Ljava/lang/Runnable;", "gmzPK", "Ljava/lang/Runnable;", "settingsProbeRunnable", "zYD7SXW6", "I", "settingsProbeAttempt", "Lnet/one97/paytm/design/element/BUkEd;", "<set-?>", "xINpNt2d", "Landroidx/compose/runtime/FjjWA4N;", "getSearchPlaceholder", "()Lnet/one97/paytm/design/element/BUkEd;", "setSearchPlaceholder", "(Lnet/one97/paytm/design/element/BUkEd;)V", "searchPlaceholder", "Lnet/one97/paytm/homepage/helper/W7Cnq5;", "fdmP9GD", "Lnet/one97/paytm/homepage/helper/W7Cnq5;", "getEventListener", "()Lnet/one97/paytm/homepage/helper/W7Cnq5;", "setEventListener", "(Lnet/one97/paytm/homepage/helper/W7Cnq5;)V", "eventListener", "vskcqLTQ", "rjljd6i", "setVoiceSearchEnabled", "(Z)V", "isVoiceSearchEnabled", "Lnet/one97/paytm/design/element/IY86dI;", "pz7TsV", "getPaytmVoiceSearch", "()Lnet/one97/paytm/design/element/IY86dI;", "setPaytmVoiceSearch", "(Lnet/one97/paytm/design/element/IY86dI;)V", "paytmVoiceSearch", "dNE3s", "isFromBottomTab", "setFromBottomTab", "Lnet/one97/paytm/homepage/viewmodel/SFHomeVM;", "i2VlO", "Lnet/one97/paytm/homepage/viewmodel/SFHomeVM;", "getViewModel", "()Lnet/one97/paytm/homepage/viewmodel/SFHomeVM;", "setViewModel", "(Lnet/one97/paytm/homepage/viewmodel/SFHomeVM;)V", "viewModel", "Lkotlin/Function0;", "zigsCJW", "Lkotlin/jvm/functions/Function0;", "getMicClickListener", "()Lkotlin/jvm/functions/Function0;", "setMicClickListener", "(Lkotlin/jvm/functions/Function0;)V", "micClickListener", "ca3iT", "Ljava/lang/String;", "getStorefrontUiType", "()Ljava/lang/String;", "setStorefrontUiType", "storefrontUiType", "Lbd/MY3jR;", "bBHqyf", "getMicIconConfig", "()Lbd/MY3jR;", "setMicIconConfig", "(Lbd/MY3jR;)V", "micIconConfig", "xnFvJEz", "getRollerCollapsedOnly", "setRollerCollapsedOnly", "rollerCollapsedOnly", "cOkM2", "Landroidx/compose/runtime/BcXKTU;", "getCollapseFraction", "()F", "setCollapseFraction", "collapseFraction", "Landroidx/fragment/app/FragmentActivity;", "sRtu3PUY", "Landroidx/fragment/app/FragmentActivity;", "getHostActivity", "()Landroidx/fragment/app/FragmentActivity;", "setHostActivity", "(Landroidx/fragment/app/FragmentActivity;)V", "hostActivity", "ytgMq", "MY3jR", "home_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HomeFragmentSearchComposeView extends FrameLayout {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final FjjWA4N micIconConfig;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final BcXKTU collapseFraction;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public String storefrontUiType;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public boolean isFromBottomTab;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public net.one97.paytm.homepage.helper.W7Cnq5 eventListener;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public Runnable settingsProbeRunnable;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public SFHomeVM viewModel;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public ComposeView composeView;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final FjjWA4N paytmVoiceSearch;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public FragmentActivity hostActivity;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public boolean isComposeInitialized;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final FjjWA4N isVoiceSearchEnabled;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final FjjWA4N searchPlaceholder;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final FjjWA4N rollerCollapsedOnly;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public int settingsProbeAttempt;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public Function0 micClickListener;
    public static final int lw3QOa = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function2 {
        public final /* synthetic */ boolean gmzPK;
        public final /* synthetic */ Uc.MY3jR njNibPNp;
        public final /* synthetic */ HomeFragmentSearchComposeView vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ HomeFragmentSearchComposeView njNibPNp;
            public final /* synthetic */ boolean vo5p9AUA;

            public MY3jR(HomeFragmentSearchComposeView homeFragmentSearchComposeView, boolean z10) {
                this.njNibPNp = homeFragmentSearchComposeView;
                this.vo5p9AUA = z10;
            }

            public static final boolean dUI84(HomeFragmentSearchComposeView homeFragmentSearchComposeView) {
                LogUtils.e("VOICE_SEARCH", "onTrailingIconClick called");
                Function0<Boolean> micClickListener = homeFragmentSearchComposeView.getMicClickListener();
                if (micClickListener == null) {
                    return true;
                }
                micClickListener.invoke();
                return true;
            }

            public static final Unit oZ7qYn(HomeFragmentSearchComposeView homeFragmentSearchComposeView) {
                LogUtils.e("VOICE_SEARCH", "onLeadingIconClick called");
                net.one97.paytm.homepage.helper.W7Cnq5 eventListener = homeFragmentSearchComposeView.getEventListener();
                if (eventListener != null) {
                    eventListener.oqgjooY();
                }
                return Unit.INSTANCE;
            }

            public static final Unit osx7Pl0E(CWlPQz9u it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                return Unit.INSTANCE;
            }

            public static final Unit rjljd6i(HomeFragmentSearchComposeView homeFragmentSearchComposeView) {
                LogUtils.e("VOICE_SEARCH", "onSearchBarClick called");
                net.one97.paytm.homepage.helper.W7Cnq5 eventListener = homeFragmentSearchComposeView.getEventListener();
                if (eventListener != null) {
                    eventListener.oqgjooY();
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                ivfTYNl((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void ivfTYNl(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1076808513, i10, -1, "net.one97.paytm.searchv2.customview.HomeFragmentSearchComposeView.ComposeContent.<anonymous>.<anonymous> (HomeFragmentSearchComposeView.kt:251)");
                }
                CWlPQz9u cWlPQz9u = new CWlPQz9u("", 0L, (Kuh1mAB7) null, 6, (DefaultConstructorMarker) null);
                BUkEd searchPlaceholder = this.njNibPNp.getSearchPlaceholder();
                boolean zRjljd6i = this.njNibPNp.rjljd6i();
                p046bd.MY3jR micIconConfig = this.njNibPNp.getMicIconConfig();
                sFMiYa.rJCQt16(-949728885);
                Object objSgXstV = sFMiYa.sgXstV();
                androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: net.one97.paytm.searchv2.customview.RFQ3AA8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HomeFragmentSearchComposeView.AAnYcst.MY3jR.osx7Pl0E((CWlPQz9u) obj);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                Function1 function1 = (Function1) objSgXstV;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(-949707683);
                boolean zANB31q = sFMiYa.aNB31q(this.njNibPNp);
                final HomeFragmentSearchComposeView homeFragmentSearchComposeView = this.njNibPNp;
                Object objSgXstV2 = sFMiYa.sgXstV();
                if (zANB31q || objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: net.one97.paytm.searchv2.customview.LNd998w
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(HomeFragmentSearchComposeView.AAnYcst.MY3jR.dUI84(homeFragmentSearchComposeView));
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV2);
                }
                Function0 function0 = (Function0) objSgXstV2;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(-949714294);
                boolean zANB31q2 = sFMiYa.aNB31q(this.njNibPNp);
                final HomeFragmentSearchComposeView homeFragmentSearchComposeView2 = this.njNibPNp;
                Object objSgXstV3 = sFMiYa.sgXstV();
                if (zANB31q2 || objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.searchv2.customview.N1vNRFSd
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return HomeFragmentSearchComposeView.AAnYcst.MY3jR.oZ7qYn(homeFragmentSearchComposeView2);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV3);
                }
                Function0 function2 = (Function0) objSgXstV3;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(-949720760);
                boolean zANB31q3 = sFMiYa.aNB31q(this.njNibPNp);
                final HomeFragmentSearchComposeView homeFragmentSearchComposeView3 = this.njNibPNp;
                Object objSgXstV4 = sFMiYa.sgXstV();
                if (zANB31q3 || objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = new Function0() { // from class: net.one97.paytm.searchv2.customview.XbU7b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return HomeFragmentSearchComposeView.AAnYcst.MY3jR.rjljd6i(homeFragmentSearchComposeView3);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV4);
                }
                sFMiYa.uYRSwDm();
                Q5YIo.z3luKc(cWlPQz9u, function1, null, searchPlaceholder, null, false, false, 0, 0, 0, null, null, null, function0, function2, (Function0) objSgXstV4, zRjljd6i, null, micIconConfig, false, false, null, null, null, 0, null, false, 0L, null, false, this.vo5p9AUA, true, sFMiYa, (BUkEd.eszJ2B0a << 9) | 1769526, p046bd.MY3jR.oZ7qYn << 24, 24576, 48, 1056579476, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }

        public AAnYcst(Uc.MY3jR mY3jR, HomeFragmentSearchComposeView homeFragmentSearchComposeView, boolean z10) {
            this.njNibPNp = mY3jR;
            this.vo5p9AUA = homeFragmentSearchComposeView;
            this.gmzPK = z10;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-301885129, i10, -1, "net.one97.paytm.searchv2.customview.HomeFragmentSearchComposeView.ComposeContent.<anonymous> (HomeFragmentSearchComposeView.kt:250)");
            }
            Xc.XbU7b.rjljd6i(this.njNibPNp, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1076808513, true, new MY3jR(this.vo5p9AUA, this.gmzPK), sFMiYa, 54), sFMiYa, 48);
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
    public static final class RFQ3AA8 implements Function2 {
        public RFQ3AA8() {
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1665016313, i10, -1, "net.one97.paytm.searchv2.customview.HomeFragmentSearchComposeView.initializeCompose.<anonymous>.<anonymous> (HomeFragmentSearchComposeView.kt:202)");
            }
            HomeFragmentSearchComposeView.this.eLbhX59K(sFMiYa, 0);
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

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HomeFragmentSearchComposeView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final float getCollapseFraction() {
        return this.collapseFraction.eszJ2B0a();
    }

    public static final void q1ORKN(HomeFragmentSearchComposeView homeFragmentSearchComposeView) {
        homeFragmentSearchComposeView.settingsProbeRunnable = null;
        homeFragmentSearchComposeView.osx7Pl0E();
    }

    private final void setCollapseFraction(float f10) {
        this.collapseFraction.mTWLV(f10);
    }

    public static final Unit zDWsfFRp(HomeFragmentSearchComposeView homeFragmentSearchComposeView, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        homeFragmentSearchComposeView.eLbhX59K(sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public final void dUI84() {
        Context hostActivity;
        if (this.isComposeInitialized) {
            return;
        }
        if (!oZ7qYn()) {
            qLLw0g();
            return;
        }
        this.settingsProbeAttempt = 0;
        try {
            if (this.hostActivity != null && this.viewModel != null) {
                try {
                    hostActivity = new ContextThemeWrapper(getHostActivity(), getViewModel().getNet.one97.paytm.auth.OAuthDataProviderImpl.IS_DARK_MODE java.lang.String() ? Kc.Lx1jI.Theme_Paytm_Dark_NoActionBar_v3 : Kc.Lx1jI.Theme_Paytm_Light_NoActionBar_v3);
                } catch (Exception e10) {
                    LogUtils.e("HomeFragmentSearchComposeView", "Failed to wrap context with theme, using hostActivity: " + e10.getMessage());
                    hostActivity = getHostActivity();
                }
                ComposeView composeView = new ComposeView(hostActivity, null, 0, 6, null);
                composeView.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
                composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(1665016313, true, new RFQ3AA8()));
                this.composeView = composeView;
                try {
                    addView(composeView);
                    this.isComposeInitialized = true;
                    zPJpxWz("Compose initialized successfully");
                    LogUtils.d("HomeFragmentSearchComposeView", "ComposeView added - parent width: " + getWidth() + ", height: " + getHeight() + ", visibility: " + getVisibility());
                    return;
                } catch (Throwable th2) {
                    th2.getMessage();
                    this.composeView = null;
                    return;
                }
            }
            LogUtils.e("HomeFragmentSearchComposeView", "Cannot initialize Compose: hostActivity or viewModel not initialized");
        } catch (Throwable th3) {
            th3.getMessage();
            this.composeView = null;
            this.isComposeInitialized = false;
        }
    }

    public final void eLbhX59K(androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1941801481);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1941801481, i11, -1, "net.one97.paytm.searchv2.customview.HomeFragmentSearchComposeView.ComposeContent (HomeFragmentSearchComposeView.kt:232)");
            }
            Uc.MY3jR mY3jR = getViewModel().getNet.one97.paytm.auth.OAuthDataProviderImpl.IS_DARK_MODE java.lang.String() ? Uc.MY3jR.PAYTM_DARK_V3 : Uc.MY3jR.PAYTM_LIGHT_V3;
            zPJpxWz("Theme = " + mY3jR + " " + (this.viewModel != null));
            LksRT6.eszJ2B0a(p076cd.AAnYcst.eLbhX59K().zDWsfFRp(getHostActivity()), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-301885129, true, new AAnYcst(mY3jR, this, !getRollerCollapsedOnly() || getCollapseFraction() >= 1.0f), sFMiYaMK94T, 54), sFMiYaMK94T, HTDmd.rjljd6i | 48);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.searchv2.customview.AAnYcst
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HomeFragmentSearchComposeView.zDWsfFRp(this.njNibPNp, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final net.one97.paytm.homepage.helper.W7Cnq5 getEventListener() {
        return this.eventListener;
    }

    public final FragmentActivity getHostActivity() {
        FragmentActivity fragmentActivity = this.hostActivity;
        if (fragmentActivity != null) {
            return fragmentActivity;
        }
        Intrinsics.throwUninitializedPropertyAccessException("hostActivity");
        return null;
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

    public final boolean getRollerCollapsedOnly() {
        return ((Boolean) this.rollerCollapsedOnly.getValue()).booleanValue();
    }

    public final BUkEd getSearchPlaceholder() {
        return (BUkEd) this.searchPlaceholder.getValue();
    }

    public final String getStorefrontUiType() {
        return this.storefrontUiType;
    }

    public final SFHomeVM getViewModel() {
        SFHomeVM sFHomeVM = this.viewModel;
        if (sFHomeVM != null) {
            return sFHomeVM;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final boolean oZ7qYn() {
        try {
            Settings.Global.getFloat(getHostActivity().getContentResolver(), "animator_duration_scale", 1.0f);
            return true;
        } catch (Throwable th2) {
            zPJpxWz("Settings.Global animator scale not readable: " + th2.getMessage());
            return false;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        LogUtils.d("HOME_SEARCH_TAB", "onAttachedToWindow");
        osx7Pl0E();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        Runnable runnable = this.settingsProbeRunnable;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        this.settingsProbeRunnable = null;
        this.settingsProbeAttempt = 0;
        super.onDetachedFromWindow();
        ComposeView composeView = this.composeView;
        if (composeView != null) {
            removeView(composeView);
            this.composeView = null;
            this.isComposeInitialized = false;
        }
    }

    public final void osx7Pl0E() {
        zPJpxWz("isComposeInitialized -> " + this.isComposeInitialized);
        if (this.isComposeInitialized) {
            return;
        }
        if (!isAttachedToWindow()) {
            zPJpxWz("Not attached to window yet, will initialize when attached");
            return;
        }
        if (this.hostActivity == null) {
            zPJpxWz("hostActivity not initialized yet");
            return;
        }
        if (this.viewModel == null) {
            zPJpxWz("viewModel not initialized yet");
        } else if (getHostActivity().isFinishing() || getHostActivity().isDestroyed()) {
            zPJpxWz("hostActivity finishing or destroyed, skipping Compose init");
        } else {
            dUI84();
        }
    }

    public final void qLLw0g() {
        int i10;
        if (this.settingsProbeRunnable == null && (i10 = this.settingsProbeAttempt) < 12) {
            this.settingsProbeAttempt = i10 + 1;
            Runnable runnable = new Runnable() { // from class: net.one97.paytm.searchv2.customview.MY3jR
                @Override // java.lang.Runnable
                public final void run() {
                    HomeFragmentSearchComposeView.q1ORKN(this.njNibPNp);
                }
            };
            this.settingsProbeRunnable = runnable;
            postDelayed(runnable, 32L);
        }
    }

    public final boolean rjljd6i() {
        return ((Boolean) this.isVoiceSearchEnabled.getValue()).booleanValue();
    }

    public final void setEventListener(net.one97.paytm.homepage.helper.W7Cnq5 w7Cnq5) {
        this.eventListener = w7Cnq5;
    }

    public final void setFromBottomTab(boolean z10) {
        this.isFromBottomTab = z10;
    }

    public final void setHostActivity(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "<set-?>");
        this.hostActivity = fragmentActivity;
    }

    public final void setMicClickListener(Function0<Boolean> function0) {
        this.micClickListener = function0;
    }

    public final void setMicIconConfig(p046bd.MY3jR mY3jR) {
        this.micIconConfig.setValue(mY3jR);
    }

    public final void setPaytmVoiceSearch(IY86dI iY86dI) {
        Intrinsics.checkNotNullParameter(iY86dI, "<set-?>");
        this.paytmVoiceSearch.setValue(iY86dI);
    }

    public final void setRollerCollapsedOnly(boolean z10) {
        this.rollerCollapsedOnly.setValue(Boolean.valueOf(z10));
    }

    public final void setSearchPlaceholder(BUkEd bUkEd) {
        Intrinsics.checkNotNullParameter(bUkEd, "<set-?>");
        this.searchPlaceholder.setValue(bUkEd);
    }

    public final void setStorefrontUiType(String str) {
        this.storefrontUiType = str;
    }

    public final void setViewModel(SFHomeVM sFHomeVM) {
        Intrinsics.checkNotNullParameter(sFHomeVM, "<set-?>");
        this.viewModel = sFHomeVM;
    }

    public final void setVoiceSearchEnabled(boolean z10) {
        this.isVoiceSearchEnabled.setValue(Boolean.valueOf(z10));
    }

    public final void uTIfLNK0(float fraction) {
        setCollapseFraction(fraction);
    }

    public final void zPJpxWz(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LogUtils.d("HOME_SEARCH_TAB", msg);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HomeFragmentSearchComposeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ HomeFragmentSearchComposeView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeFragmentSearchComposeView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.searchPlaceholder = AWBQ0Hz.ivfTYNl(new BUkEd.AAnYcst("Search"), null, 2, null);
        Boolean bool = Boolean.FALSE;
        this.isVoiceSearchEnabled = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
        this.paytmVoiceSearch = AWBQ0Hz.ivfTYNl(new IY86dI(null, null, null, 7, null), null, 2, null);
        this.micIconConfig = AWBQ0Hz.ivfTYNl(null, null, 2, null);
        this.rollerCollapsedOnly = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
        this.collapseFraction = IvVqPzQ.eszJ2B0a(0.0f);
    }
}
