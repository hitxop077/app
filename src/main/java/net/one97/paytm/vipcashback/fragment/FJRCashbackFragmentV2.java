package net.one97.paytm.vipcashback.fragment;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.google.firebase.remoteconfig.ktx.rt.DxFIWmn;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.design.element.PaytmBrandBandView;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.vipcashback.activity.AJRVIPCashBackActivity;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 c2\u00020\u00012\u00020\u0002:\u0001dB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0004J!\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u0017\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0005¢\u0006\u0004\b \u0010\u0007J\r\u0010!\u001a\u00020\u0011¢\u0006\u0004\b!\u0010\u0004J\r\u0010\"\u001a\u00020\u0011¢\u0006\u0004\b\"\u0010\u0004J\r\u0010#\u001a\u00020\u0011¢\u0006\u0004\b#\u0010\u0004J\u0015\u0010%\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u0005¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0005¢\u0006\u0004\b'\u0010\u0007J\u0017\u0010)\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u000eH\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0011H\u0002¢\u0006\u0004\b+\u0010\u0004J\u000f\u0010,\u001a\u00020\u0011H\u0002¢\u0006\u0004\b,\u0010\u0004J\u000f\u0010-\u001a\u00020\u0011H\u0002¢\u0006\u0004\b-\u0010\u0004J\u0017\u00100\u001a\u00020/2\u0006\u0010.\u001a\u00020\u001bH\u0002¢\u0006\u0004\b0\u00101R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00108\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010:\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00107R\u0016\u0010=\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u001a\u0010A\u001a\u00020\u001b8\u0006X\u0086D¢\u0006\f\n\u0004\b>\u00107\u001a\u0004\b?\u0010@R\u001a\u0010D\u001a\u00020\u001b8\u0006X\u0086D¢\u0006\f\n\u0004\bB\u00107\u001a\u0004\bC\u0010@R\u0016\u0010H\u001a\u00020E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010L\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010P\u001a\u00020M8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010R\u001a\u00020M8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bQ\u0010OR\u0016\u0010V\u001a\u00020S8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010X\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bW\u0010KR\u0016\u0010\\\u001a\u00020Y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bZ\u0010[R$\u0010b\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010*¨\u0006e"}, d2 = {"Lnet/one97/paytm/vipcashback/fragment/FJRCashbackFragmentV2;", "Lsd/HicDZW;", "Lnc/VI3TfJlk;", "<init>", "()V", "", "mEx3H", "()Z", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "zECWbFJ", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "loadData", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "", "selectedFrag", "otherFrag", "oXxpXY", "(Ljava/lang/String;Ljava/lang/String;)V", "onBackPressed", "yhZm6", "ncaY0ovd", "eKMa02P", "showHeading", "oBgel", "(Z)V", "lF33E", "root", "zQo6G", "(Landroid/view/View;)V", "wPmIc", "dxmdhl6", "fNlKEW8", Item.KEY_TAG, "Landroidx/fragment/app/Fragment;", "k1LND7E1", "(Ljava/lang/String;)Landroidx/fragment/app/Fragment;", "Landroidx/appcompat/app/AppCompatActivity;", "njNibPNp", "Landroidx/appcompat/app/AppCompatActivity;", "mActivity", "vo5p9AUA", "Ljava/lang/String;", "mExtraScreen", "gmzPK", "offerTag", "zYD7SXW6", "Z", "isPersonalViewSelected", "xINpNt2d", "getSCRATCH_CARD_FRAG_TAG", "()Ljava/lang/String;", "SCRATCH_CARD_FRAG_TAG", "fdmP9GD", "getMERCHANt_FRAG_TAG", "MERCHANt_FRAG_TAG", "", "vskcqLTQ", "I", "tabIndex", "Landroid/widget/ImageView;", "pz7TsV", "Landroid/widget/ImageView;", "backArrow", "Landroidx/constraintlayout/widget/ConstraintLayout;", "dNE3s", "Landroidx/constraintlayout/widget/ConstraintLayout;", "landingFragLayout", "i2VlO", "headerLayout", "Lnet/one97/paytm/design/element/PaytmBrandBandView;", "zigsCJW", "Lnet/one97/paytm/design/element/PaytmBrandBandView;", "stripLayout", "ca3iT", "headerImage", "Landroid/widget/TextView;", "bBHqyf", "Landroid/widget/TextView;", "fragmentHeading", "xnFvJEz", "Landroid/view/View;", "getPreInflateScratchCardHomeFragment", "()Landroid/view/View;", "kizXFy", "preInflateScratchCardHomeFragment", "cOkM2", "MY3jR", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FJRCashbackFragmentV2 extends p562sd.HicDZW implements p411nc.VI3TfJlk {

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int sRtu3PUY = 8;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public TextView fragmentHeading;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public ImageView headerImage;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public ConstraintLayout landingFragLayout;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String offerTag;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public ConstraintLayout headerLayout;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public AppCompatActivity mActivity;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public ImageView backArrow;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String mExtraScreen;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public int tabIndex;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public View preInflateScratchCardHomeFragment;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public boolean isPersonalViewSelected;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public PaytmBrandBandView stripLayout;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final String SCRATCH_CARD_FRAG_TAG = "scratch_card_home";

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final String MERCHANt_FRAG_TAG = "merchant_cashback";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ String $otherFrag;
        final /* synthetic */ String $selectedFrag;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String str, String str2, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$selectedFrag = str;
            this.$otherFrag = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = FJRCashbackFragmentV2.this.new AAnYcst(this.$selectedFrag, this.$otherFrag, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
            FJRCashbackFragmentV2 fJRCashbackFragmentV2 = FJRCashbackFragmentV2.this;
            String str = this.$selectedFrag;
            String str2 = this.$otherFrag;
            synchronized (qLaNltKD) {
                try {
                    FragmentActivity activity = fJRCashbackFragmentV2.getActivity();
                    if (activity != null && !activity.isFinishing() && fJRCashbackFragmentV2.isAdded() && !fJRCashbackFragmentV2.isDetached()) {
                        FragmentManager childFragmentManager = fJRCashbackFragmentV2.getChildFragmentManager();
                        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                        Fragment fragmentIQPti = childFragmentManager.iQPti(str);
                        if (fragmentIQPti != null) {
                            childFragmentManager.rtsRj().wtGiK9b(fragmentIQPti).qLLw0g();
                        } else {
                            childFragmentManager.rtsRj().n84TFkA9(Mp.W7Cnq5.fragmentContainer, fJRCashbackFragmentV2.k1LND7E1(str), str).qLLw0g();
                        }
                        Fragment fragmentIQPti2 = childFragmentManager.iQPti(str2);
                        if (fragmentIQPti2 != null) {
                            childFragmentManager.rtsRj().rJCQt16(fragmentIQPti2).qLLw0g();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.vipcashback.fragment.FJRCashbackFragmentV2$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final FJRCashbackFragmentV2 eszJ2B0a(boolean z10, String str, View view) {
            FJRCashbackFragmentV2 fJRCashbackFragmentV2 = new FJRCashbackFragmentV2();
            Bundle bundle = new Bundle();
            bundle.putBoolean("LOAD_ON_CREATE_DATA", z10);
            bundle.putString("screen", str);
            fJRCashbackFragmentV2.setArguments(bundle);
            fJRCashbackFragmentV2.kizXFy(view);
            return fJRCashbackFragmentV2;
        }

        public Companion() {
        }
    }

    private final boolean mEx3H() {
        try {
            net.one97.paytm.vipcashback.helper.HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
            if (hicDZWELbhX59K != null) {
                return hicDZWELbhX59K.isDarkModeEnabled();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static final void tGEOvI2(FJRCashbackFragmentV2 fJRCashbackFragmentV2, View view) {
        fJRCashbackFragmentV2.zECWbFJ();
    }

    public final void dxmdhl6() {
        this.isPersonalViewSelected = true;
        if (this.headerImage == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerImage");
        }
        p587t7.MY3jR mY3jR = p587t7.MY3jR.eszJ2B0a;
        ImageView imageView = this.headerImage;
        PaytmBrandBandView paytmBrandBandView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerImage");
            imageView = null;
        }
        mY3jR.eLbhX59K("cashback_logo.webp", imageView, Integer.valueOf(Mp.XbU7b.cashback_placeholder));
        fNlKEW8();
        PaytmBrandBandView paytmBrandBandView2 = this.stripLayout;
        if (paytmBrandBandView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stripLayout");
        } else {
            paytmBrandBandView = paytmBrandBandView2;
        }
        paytmBrandBandView.setVisibility(8);
        oXxpXY(this.SCRATCH_CARD_FRAG_TAG, this.MERCHANt_FRAG_TAG);
    }

    public final void eKMa02P() {
        Fragment fragmentIQPti;
        if (isAdded() && (fragmentIQPti = getChildFragmentManager().iQPti(this.SCRATCH_CARD_FRAG_TAG)) != null && (fragmentIQPti instanceof net.one97.paytm.v2.features.cashbacklanding.ui.SFMiYa)) {
            Fragment fragmentIQPti2 = getChildFragmentManager().iQPti(this.SCRATCH_CARD_FRAG_TAG);
            Intrinsics.checkNotNull(fragmentIQPti2, "null cannot be cast to non-null type net.one97.paytm.v2.features.cashbacklanding.ui.ScratchCardHomeFragment");
            ((net.one97.paytm.v2.features.cashbacklanding.ui.SFMiYa) fragmentIQPti2).hKDYFgjB();
        }
    }

    public final void fNlKEW8() {
        int iELbhX59K;
        int iELbhX59K2;
        View viewFindViewById;
        boolean zMEx3H = mEx3H();
        ImageView imageView = null;
        if (zMEx3H) {
            try {
                Yc.XbU7b xbU7b = Yc.XbU7b.eszJ2B0a;
                ConstraintLayout constraintLayout = this.landingFragLayout;
                if (constraintLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("landingFragLayout");
                    constraintLayout = null;
                }
                iELbhX59K = xbU7b.eLbhX59K(constraintLayout, Mp.RFQ3AA8.surface4);
            } catch (Exception unused) {
                iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), Mp.LNd998w.color_101010);
            }
        } else {
            iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), net.one97.paytm.vipcashback.activity.AAnYcst.eszJ2B0a(false));
        }
        ConstraintLayout constraintLayout2 = this.landingFragLayout;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("landingFragLayout");
            constraintLayout2 = null;
        }
        constraintLayout2.setBackgroundColor(iELbhX59K);
        ConstraintLayout constraintLayout3 = this.headerLayout;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerLayout");
            constraintLayout3 = null;
        }
        constraintLayout3.setBackgroundColor(iELbhX59K);
        ConstraintLayout constraintLayout4 = this.headerLayout;
        if (constraintLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerLayout");
            constraintLayout4 = null;
        }
        View viewFindViewById2 = constraintLayout4.findViewById(Mp.W7Cnq5.header_parent);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setBackgroundColor(iELbhX59K);
        }
        View view = getView();
        if (view != null && (viewFindViewById = view.findViewById(Mp.W7Cnq5.fragmentContainer)) != null) {
            viewFindViewById.setBackgroundColor(iELbhX59K);
        }
        if (zMEx3H) {
            try {
                Yc.XbU7b xbU7b2 = Yc.XbU7b.eszJ2B0a;
                ConstraintLayout constraintLayout5 = this.landingFragLayout;
                if (constraintLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("landingFragLayout");
                    constraintLayout5 = null;
                }
                iELbhX59K2 = xbU7b2.eLbhX59K(constraintLayout5, Mp.RFQ3AA8.textNeutralStrong);
            } catch (Exception unused2) {
                iELbhX59K2 = fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), Mp.LNd998w.white);
            }
            TextView textView = this.fragmentHeading;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fragmentHeading");
                textView = null;
            }
            textView.setTextColor(iELbhX59K2);
            ImageView imageView2 = this.backArrow;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("backArrow");
            } else {
                imageView = imageView2;
            }
            imageView.setColorFilter(iELbhX59K2);
        }
    }

    public final void kizXFy(View view) {
        this.preInflateScratchCardHomeFragment = view;
    }

    public final boolean lF33E() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getBoolean("isCashbackFromTabKey", false);
        }
        return false;
    }

    public final void ncaY0ovd() {
        Fragment fragmentIQPti;
        if (p497q7.Lx1jI.eGN7m5(getActivity()) && (fragmentIQPti = getChildFragmentManager().iQPti(this.SCRATCH_CARD_FRAG_TAG)) != null && (fragmentIQPti instanceof net.one97.paytm.v2.features.cashbacklanding.ui.SFMiYa)) {
            Fragment fragmentIQPti2 = getChildFragmentManager().iQPti(this.SCRATCH_CARD_FRAG_TAG);
            Intrinsics.checkNotNull(fragmentIQPti2, "null cannot be cast to non-null type net.one97.paytm.v2.features.cashbacklanding.ui.ScratchCardHomeFragment");
            ((net.one97.paytm.v2.features.cashbacklanding.ui.SFMiYa) fragmentIQPti2).bbm3Ae8Q();
        }
    }

    public final void oBgel(boolean showHeading) {
        ImageView imageView = null;
        if (showHeading) {
            TextView textView = this.fragmentHeading;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fragmentHeading");
                textView = null;
            }
            textView.setVisibility(0);
            ImageView imageView2 = this.headerImage;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerImage");
            } else {
                imageView = imageView2;
            }
            imageView.setVisibility(4);
            return;
        }
        TextView textView2 = this.fragmentHeading;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentHeading");
            textView2 = null;
        }
        textView2.setVisibility(8);
        ImageView imageView3 = this.headerImage;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerImage");
        } else {
            imageView = imageView3;
        }
        imageView.setVisibility(0);
    }

    public final void oXxpXY(String selectedFrag, String otherFrag) {
        Intrinsics.checkNotNullParameter(selectedFrag, "selectedFrag");
        Intrinsics.checkNotNullParameter(otherFrag, "otherFrag");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.eLbhX59K()), null, null, new AAnYcst(selectedFrag, otherFrag, null), 3, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        ssvz6b3.MY3jR.aXYSYCVY(context);
        if (context instanceof AppCompatActivity) {
            this.mActivity = (AppCompatActivity) context;
        }
    }

    public final boolean onBackPressed() {
        Fragment fragmentIQPti = getChildFragmentManager().iQPti(this.SCRATCH_CARD_FRAG_TAG);
        if (fragmentIQPti == null || !(fragmentIQPti instanceof net.one97.paytm.v2.features.cashbacklanding.ui.SFMiYa)) {
            return false;
        }
        return ((net.one97.paytm.v2.features.cashbacklanding.ui.SFMiYa) fragmentIQPti).onBackPressed();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(Mp.GU39Hcg.fragment_cashback_landing, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate);
        zQo6G(viewInflate);
        Bundle arguments = getArguments();
        this.mExtraScreen = arguments != null ? arguments.getString("screen") : null;
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intent intent;
        Intent intent2;
        Intent intent3;
        Intent intent4;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(Mp.W7Cnq5.headerLayout);
        this.headerLayout = constraintLayout;
        TextView textView = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerLayout");
            constraintLayout = null;
        }
        this.backArrow = (ImageView) constraintLayout.findViewById(Mp.W7Cnq5.backArrow);
        this.landingFragLayout = (ConstraintLayout) view.findViewById(Mp.W7Cnq5.landingFragLayout);
        this.stripLayout = (PaytmBrandBandView) view.findViewById(Mp.W7Cnq5.stripLayout);
        ConstraintLayout constraintLayout2 = this.headerLayout;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerLayout");
            constraintLayout2 = null;
        }
        this.headerImage = (ImageView) constraintLayout2.findViewById(Mp.W7Cnq5.headerImage);
        ConstraintLayout constraintLayout3 = this.headerLayout;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerLayout");
            constraintLayout3 = null;
        }
        this.fragmentHeading = (TextView) constraintLayout3.findViewById(Mp.W7Cnq5.fragmentHeading);
        if (!mEx3H()) {
            ImageView imageView = this.backArrow;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("backArrow");
                imageView = null;
            }
            ImageView imageView2 = this.backArrow;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("backArrow");
                imageView2 = null;
            }
            imageView.setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(imageView2.getContext(), Mp.LNd998w.color_1d252d));
        }
        AppCompatActivity appCompatActivity = this.mActivity;
        if (appCompatActivity != null && (intent3 = appCompatActivity.getIntent()) != null && intent3.hasExtra(p497q7.SFMiYa.CASHBACK_OFFER_TAG)) {
            AppCompatActivity appCompatActivity2 = this.mActivity;
            this.offerTag = (appCompatActivity2 == null || (intent4 = appCompatActivity2.getIntent()) == null) ? null : intent4.getStringExtra(p497q7.SFMiYa.CASHBACK_OFFER_TAG);
        }
        String str = this.mExtraScreen;
        if (str != null ? str.equals("homescreenMerchant") : false) {
            AppCompatActivity appCompatActivity3 = this.mActivity;
            if ((appCompatActivity3 == null || (intent2 = appCompatActivity3.getIntent()) == null || !intent2.hasExtra("KEY_FRAGMENT")) ? false : true) {
                AppCompatActivity appCompatActivity4 = this.mActivity;
                if ((appCompatActivity4 == null || (intent = appCompatActivity4.getIntent()) == null || intent.getIntExtra("KEY_FRAGMENT", 0) != 1) ? false : true) {
                    this.tabIndex = 1;
                }
            }
        }
        CommonUtility.eszJ2B0a.u4hrVG5i(false);
        if ((Intrinsics.areEqual(net.one97.paytm.vipcashback.helper.N1vNRFSd.zDWsfFRp().aXYSYCVY(), "p4b") && "homescreenMerchant".equals(this.mExtraScreen)) || Intrinsics.areEqual(this.mExtraScreen, "homescreenMerchant")) {
            wPmIc();
        } else {
            dxmdhl6();
        }
        ImageView imageView3 = this.backArrow;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backArrow");
            imageView3 = null;
        }
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.fragment.XbU7b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                FJRCashbackFragmentV2.tGEOvI2(this.njNibPNp, view2);
            }
        });
        if (lF33E()) {
            ImageView imageView4 = this.backArrow;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("backArrow");
                imageView4 = null;
            }
            imageView4.setVisibility(4);
            TextView textView2 = this.fragmentHeading;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fragmentHeading");
                textView2 = null;
            }
            ViewGroup.LayoutParams layoutParams = textView2.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            ConstraintLayout constraintLayout4 = this.headerLayout;
            if (constraintLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerLayout");
                constraintLayout4 = null;
            }
            layoutParams2.oyaOvpOs = constraintLayout4.getId();
            textView2.setLayoutParams(layoutParams2);
            TextView textView3 = this.fragmentHeading;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fragmentHeading");
            } else {
                textView = textView3;
            }
            ViewGroup.LayoutParams layoutParams3 = textView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ((ConstraintLayout.LayoutParams) layoutParams3).setMarginStart(p497q7.Lx1jI.bsO5Vo(16));
        }
    }

    public final void wPmIc() {
        this.isPersonalViewSelected = false;
        ConstraintLayout constraintLayout = this.landingFragLayout;
        PaytmBrandBandView paytmBrandBandView = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("landingFragLayout");
            constraintLayout = null;
        }
        constraintLayout.setBackgroundColor(getResources().getColor(Mp.LNd998w.scratch_card_bg_color));
        ConstraintLayout constraintLayout2 = this.headerLayout;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerLayout");
            constraintLayout2 = null;
        }
        constraintLayout2.setVisibility(8);
        PaytmBrandBandView paytmBrandBandView2 = this.stripLayout;
        if (paytmBrandBandView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stripLayout");
        } else {
            paytmBrandBandView = paytmBrandBandView2;
        }
        paytmBrandBandView.setVisibility(0);
        CommonUtility.eszJ2B0a.u4hrVG5i(true);
        oXxpXY(this.MERCHANt_FRAG_TAG, this.SCRATCH_CARD_FRAG_TAG);
    }

    public final void yhZm6() {
        Fragment fragmentIQPti = getChildFragmentManager().iQPti(this.SCRATCH_CARD_FRAG_TAG);
        if (fragmentIQPti == null || !(fragmentIQPti instanceof net.one97.paytm.v2.features.cashbacklanding.ui.SFMiYa)) {
            return;
        }
        Fragment fragmentIQPti2 = getChildFragmentManager().iQPti(this.SCRATCH_CARD_FRAG_TAG);
        Intrinsics.checkNotNull(fragmentIQPti2, "null cannot be cast to non-null type net.one97.paytm.v2.features.cashbacklanding.ui.ScratchCardHomeFragment");
        ((net.one97.paytm.v2.features.cashbacklanding.ui.SFMiYa) fragmentIQPti2).gOqrBax();
    }

    public final void zECWbFJ() {
        AppCompatActivity appCompatActivity = this.mActivity;
        if (!(appCompatActivity instanceof AJRVIPCashBackActivity) || appCompatActivity == null) {
            return;
        }
        appCompatActivity.onBackPressed();
    }

    public final void zQo6G(View root) {
        int iELbhX59K;
        if (mEx3H()) {
            try {
                iELbhX59K = Yc.XbU7b.eszJ2B0a.eLbhX59K(root, Mp.RFQ3AA8.surface4);
            } catch (Exception unused) {
                iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(root.getContext(), Mp.LNd998w.color_101010);
            }
            root.setBackgroundColor(iELbhX59K);
            View viewFindViewById = root.findViewById(Mp.W7Cnq5.headerLayout);
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundColor(iELbhX59K);
            }
            View viewFindViewById2 = root.findViewById(Mp.W7Cnq5.header_parent);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setBackgroundColor(iELbhX59K);
            }
            View viewFindViewById3 = root.findViewById(Mp.W7Cnq5.fragmentContainer);
            if (viewFindViewById3 != null) {
                viewFindViewById3.setBackgroundColor(iELbhX59K);
            }
        }
    }

    public final Fragment k1LND7E1(String tag) {
        if (Intrinsics.areEqual(tag, this.MERCHANt_FRAG_TAG)) {
            return ZKBAd.INSTANCE.eszJ2B0a(false, true, this.tabIndex, this.offerTag);
        }
        boolean zAreEqual = Intrinsics.areEqual(tag, this.SCRATCH_CARD_FRAG_TAG);
        String str = DxFIWmn.MVQlNKdSRx;
        if (zAreEqual) {
            net.one97.paytm.v2.features.cashbacklanding.ui.SFMiYa.Companion companion = net.one97.paytm.v2.features.cashbacklanding.ui.SFMiYa.INSTANCE;
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            FragmentManager parentFragmentManager = getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, str);
            return companion.eszJ2B0a((AppCompatActivity) activity, contextRequireContext, parentFragmentManager, this.preInflateScratchCardHomeFragment);
        }
        net.one97.paytm.v2.features.cashbacklanding.ui.SFMiYa.Companion companion2 = net.one97.paytm.v2.features.cashbacklanding.ui.SFMiYa.INSTANCE;
        FragmentActivity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        FragmentManager parentFragmentManager2 = getParentFragmentManager();
        Intrinsics.checkNotNullExpressionValue(parentFragmentManager2, str);
        return companion2.eszJ2B0a((AppCompatActivity) activity2, contextRequireContext2, parentFragmentManager2, this.preInflateScratchCardHomeFragment);
    }

    @Override // p411nc.VI3TfJlk
    public void loadData() {
    }
}
