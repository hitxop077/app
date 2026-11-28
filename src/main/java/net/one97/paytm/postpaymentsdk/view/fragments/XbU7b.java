package net.one97.paytm.postpaymentsdk.view.fragments;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.ui.platform.A1EmNsWL;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener;
import net.one97.paytm.postpaymentsdk.helper.PostPaymentAppCommunicator;
import net.one97.paytm.postpaymentsdk.model.CTA;
import net.one97.paytm.postpaymentsdk.model.InternationalTxnDetails;
import net.one97.paytm.postpaymentsdk.model.PostPaymentMandateInfoDataModel;
import net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel;
import net.one97.paytm.postpaymentsdk.model.TxnMeta;
import net.one97.paytm.postpaymentsdk.model.TxnReferenceInfo;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentSDKUITheme;
import net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentAnalyticsViewModel;
import net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentEventSharedViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 K2\u00020\u0001:\u0001LB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\u001c2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001f\u0010\u0003J\u001d\u0010$\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%R\u0014\u0010)\u001a\u00020&8\u0002X\u0082D¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010+\u001a\u00020&8\u0002X\u0082D¢\u0006\u0006\n\u0004\b*\u0010(R\u0014\u0010-\u001a\u00020&8\u0002X\u0082D¢\u0006\u0006\n\u0004\b,\u0010(R\u0014\u0010/\u001a\u00020&8\u0002X\u0082D¢\u0006\u0006\n\u0004\b.\u0010(R*\u00105\u001a\u0016\u0012\u0004\u0012\u000201\u0018\u000100j\n\u0012\u0004\u0012\u000201\u0018\u0001`28\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00107\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u0010(R\u0016\u0010;\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010C\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010J\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bH\u0010I¨\u0006O²\u0006\f\u0010N\u001a\u00020M8\nX\u008a\u0084\u0002"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/view/fragments/XbU7b;", "Lcom/google/android/material/bottomsheet/RFQ3AA8;", "<init>", "()V", "", "getIntentData", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "getTheme", "()I", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onPause", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Landroidx/fragment/app/VVpVRy;", "dialogFragment", "eKMa02P", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/VVpVRy;)V", "", "njNibPNp", "Ljava/lang/String;", "TXN_META_DATA", "vo5p9AUA", "FORMATTED_DATE", "gmzPK", "IS_DIALOG_CANCELABLE", "zYD7SXW6", "POST_UI_MODEL", "Ljava/util/ArrayList;", "Lnet/one97/paytm/postpaymentsdk/model/TxnMeta;", "Lkotlin/collections/ArrayList;", "xINpNt2d", "Ljava/util/ArrayList;", "txnMetaData", "fdmP9GD", "formatedDate", "", "vskcqLTQ", "Z", "isDialogCancelable", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;", "pz7TsV", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;", "postUiModel", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentEventSharedViewModel;", "dNE3s", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentEventSharedViewModel;", "eventViewModel", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentAnalyticsViewModel;", "i2VlO", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentAnalyticsViewModel;", "analyticsViewModel", "zigsCJW", "Landroid/content/Context;", "mContext", "ca3iT", "MY3jR", "LZk/LNd998w;", "balanceState", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class XbU7b extends com.google.android.material.bottomsheet.RFQ3AA8 {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public PostPaymentEventSharedViewModel eventViewModel;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public String formatedDate;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public PostPaymentAnalyticsViewModel analyticsViewModel;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public PostPaymentTransactionUIDataModel postUiModel;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public ArrayList txnMetaData;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public Context mContext;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int bBHqyf = 8;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final String TXN_META_DATA = "TXN_META_DATA";

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final String FORMATTED_DATE = "FORMATTED_DATE";

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final String IS_DIALOG_CANCELABLE = "IS_DIALOG_CANCELABLE";

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final String POST_UI_MODEL = "POST_UI_MODEL";

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public boolean isDialogCancelable = true;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function2 {
        public final /* synthetic */ ComposeView vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ QwG7ExJ gmzPK;
            public final /* synthetic */ ArrayList njNibPNp;
            public final /* synthetic */ XbU7b vo5p9AUA;
            public final /* synthetic */ PostPaymentEventSharedViewModel xINpNt2d;
            public final /* synthetic */ ComposeView zYD7SXW6;

            /* JADX INFO: renamed from: net.one97.paytm.postpaymentsdk.view.fragments.XbU7b$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1937MY3jR implements net.one97.paytm.postpaymentsdk.util.AAnYcst {
                public final /* synthetic */ ComposeView aXYSYCVY;
                public final /* synthetic */ PostPaymentEventSharedViewModel eLbhX59K;
                public final /* synthetic */ XbU7b eszJ2B0a;

                public C1937MY3jR(XbU7b xbU7b, ComposeView composeView, PostPaymentEventSharedViewModel postPaymentEventSharedViewModel) {
                    this.eszJ2B0a = xbU7b;
                    this.aXYSYCVY = composeView;
                    this.eLbhX59K = postPaymentEventSharedViewModel;
                }

                @Override // net.one97.paytm.postpaymentsdk.util.AAnYcst
                public void aXYSYCVY(boolean z10) {
                    PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = this.eszJ2B0a.analyticsViewModel;
                    if (postPaymentAnalyticsViewModel != null) {
                        Context context = this.eszJ2B0a.mContext;
                        if (context == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mContext");
                            context = null;
                        }
                        postPaymentAnalyticsViewModel.znIff(context, this.eszJ2B0a.postUiModel, z10);
                    }
                }

                @Override // net.one97.paytm.postpaymentsdk.util.AAnYcst
                public void dUI84(CTA cta, int i10, String str) {
                    Intrinsics.checkNotNullParameter(cta, "cta");
                    String deeplink = cta.getDeeplink();
                    if (deeplink == null || deeplink.length() == 0) {
                        oZ7qYn();
                        return;
                    }
                    if (!Intrinsics.areEqual(cta.getDeeplink(), "CHECK_BALANCE")) {
                        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.eszJ2B0a.postUiModel;
                        if (postPaymentTransactionUIDataModel != null) {
                            postPaymentTransactionUIDataModel.getTxnStatus();
                        }
                        XbU7b xbU7b = this.eszJ2B0a;
                        ComposeView composeView = this.aXYSYCVY;
                        PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = xbU7b.analyticsViewModel;
                        if (postPaymentAnalyticsViewModel != null) {
                            Context context = composeView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            postPaymentAnalyticsViewModel.fxjjp3L(cta, context, xbU7b.postUiModel, str == null ? "bottomsheet_timeline_cta_clicked" : str, i10);
                        }
                        this.eLbhX59K.ctaClicked$PaytmPps_release(cta);
                        return;
                    }
                    p297jl.XbU7b.eszJ2B0a.eszJ2B0a(cta);
                    PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel2 = this.eszJ2B0a.postUiModel;
                    if (postPaymentTransactionUIDataModel2 != null) {
                        postPaymentTransactionUIDataModel2.getTxnStatus();
                    }
                    XbU7b xbU7b2 = this.eszJ2B0a;
                    ComposeView composeView2 = this.aXYSYCVY;
                    PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel2 = xbU7b2.analyticsViewModel;
                    if (postPaymentAnalyticsViewModel2 != null) {
                        Context context2 = composeView2.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        PostPaymentAnalyticsViewModel.xaBTL6e(postPaymentAnalyticsViewModel2, cta, context2, xbU7b2.postUiModel, "bottomsheet_timeline_cta_clicked", 0, 16, null);
                    }
                    PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.eszJ2B0a.eventViewModel;
                    if (postPaymentEventSharedViewModel != null) {
                        postPaymentEventSharedViewModel.ctaClicked$PaytmPps_release(cta);
                    }
                }

                @Override // net.one97.paytm.postpaymentsdk.util.AAnYcst
                public void eLbhX59K() {
                    FragmentActivity activity;
                    IPostPaymentListener ppsListener;
                    PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = this.eszJ2B0a.analyticsViewModel;
                    if (postPaymentAnalyticsViewModel != null) {
                        Context context = this.eszJ2B0a.mContext;
                        if (context == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mContext");
                            context = null;
                        }
                        postPaymentAnalyticsViewModel.kYt7w(context, this.eszJ2B0a.postUiModel);
                    }
                    String strGOqrBax = Wk.MY3jR.eszJ2B0a.gOqrBax();
                    if (!net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a.n40GqHTQ(strGOqrBax) || (activity = this.eszJ2B0a.getActivity()) == null || (ppsListener = PostPaymentAppCommunicator.getPpsListener()) == null) {
                        return;
                    }
                    ppsListener.checkDeepLinking(activity, strGOqrBax);
                }

                @Override // net.one97.paytm.postpaymentsdk.util.AAnYcst
                public void eszJ2B0a() {
                    PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = this.eszJ2B0a.analyticsViewModel;
                    if (postPaymentAnalyticsViewModel != null) {
                        Context context = this.eszJ2B0a.mContext;
                        if (context == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mContext");
                            context = null;
                        }
                        postPaymentAnalyticsViewModel.bbHLTg0(context, this.eszJ2B0a.postUiModel);
                    }
                }

                @Override // net.one97.paytm.postpaymentsdk.util.AAnYcst
                public void ivfTYNl(String primaryLanguage, String secondaryLanguage) {
                    Intrinsics.checkNotNullParameter(primaryLanguage, "primaryLanguage");
                    Intrinsics.checkNotNullParameter(secondaryLanguage, "secondaryLanguage");
                    PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = this.eszJ2B0a.analyticsViewModel;
                    if (postPaymentAnalyticsViewModel != null) {
                        Context context = this.aXYSYCVY.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        postPaymentAnalyticsViewModel.m8rcW6(context, this.eszJ2B0a.postUiModel, primaryLanguage, secondaryLanguage);
                    }
                }

                @Override // net.one97.paytm.postpaymentsdk.util.AAnYcst
                public void oZ7qYn() {
                    PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = this.eszJ2B0a.analyticsViewModel;
                    if (postPaymentAnalyticsViewModel != null) {
                        Context context = this.aXYSYCVY.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        postPaymentAnalyticsViewModel.t6NhO2(context, this.eszJ2B0a.postUiModel);
                    }
                    XbU7b xbU7b = this.eszJ2B0a;
                    FragmentManager parentFragmentManager = xbU7b.getParentFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "getParentFragmentManager(...)");
                    xbU7b.eKMa02P(parentFragmentManager, this.eszJ2B0a);
                }

                @Override // net.one97.paytm.postpaymentsdk.util.AAnYcst
                public void osx7Pl0E() {
                    PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = this.eszJ2B0a.analyticsViewModel;
                    if (postPaymentAnalyticsViewModel != null) {
                        Context context = this.eszJ2B0a.mContext;
                        if (context == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mContext");
                            context = null;
                        }
                        postPaymentAnalyticsViewModel.rOicYIrx(context, this.eszJ2B0a.postUiModel);
                    }
                }

                @Override // net.one97.paytm.postpaymentsdk.util.AAnYcst
                public void q1ORKN() {
                    PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = this.eszJ2B0a.analyticsViewModel;
                    if (postPaymentAnalyticsViewModel != null) {
                        Context context = this.eszJ2B0a.mContext;
                        if (context == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mContext");
                            context = null;
                        }
                        postPaymentAnalyticsViewModel.kHUok5hr(context, this.eszJ2B0a.postUiModel);
                    }
                }

                @Override // net.one97.paytm.postpaymentsdk.util.AAnYcst
                public void qLLw0g(String info) {
                    ArrayList<TxnMeta> txnMeta;
                    TxnMeta txnMeta2;
                    TxnReferenceInfo txnReferenceInfo;
                    Intrinsics.checkNotNullParameter(info, "info");
                    PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.eszJ2B0a.eventViewModel;
                    if (postPaymentEventSharedViewModel != null) {
                        postPaymentEventSharedViewModel.copyTextToClipBoard(info);
                    }
                    PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.eszJ2B0a.postUiModel;
                    if (postPaymentTransactionUIDataModel != null) {
                        postPaymentTransactionUIDataModel.getTxnStatus();
                    }
                    XbU7b xbU7b = this.eszJ2B0a;
                    ComposeView composeView = this.aXYSYCVY;
                    PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel2 = xbU7b.postUiModel;
                    if (StringsKt.equals(info, (postPaymentTransactionUIDataModel2 == null || (txnMeta = postPaymentTransactionUIDataModel2.getTxnMeta()) == null || (txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) txnMeta)) == null || (txnReferenceInfo = txnMeta2.getTxnReferenceInfo()) == null) ? null : txnReferenceInfo.getUmnNo(), true)) {
                        PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = xbU7b.analyticsViewModel;
                        if (postPaymentAnalyticsViewModel != null) {
                            Context context = composeView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            postPaymentAnalyticsViewModel.rjEcYLh(context, xbU7b.postUiModel);
                            return;
                        }
                        return;
                    }
                    PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel2 = xbU7b.analyticsViewModel;
                    if (postPaymentAnalyticsViewModel2 != null) {
                        Context context2 = composeView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        postPaymentAnalyticsViewModel2.wbdsoq(context2, xbU7b.postUiModel);
                    }
                }

                @Override // net.one97.paytm.postpaymentsdk.util.AAnYcst
                public void rjljd6i(String primaryLanguage, String secondaryLanguage, int i10) {
                    Intrinsics.checkNotNullParameter(primaryLanguage, "primaryLanguage");
                    Intrinsics.checkNotNullParameter(secondaryLanguage, "secondaryLanguage");
                    PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = this.eszJ2B0a.analyticsViewModel;
                    if (postPaymentAnalyticsViewModel != null) {
                        Context context = this.aXYSYCVY.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        postPaymentAnalyticsViewModel.hOufK(context, this.eszJ2B0a.postUiModel, primaryLanguage, secondaryLanguage, i10);
                    }
                }

                @Override // net.one97.paytm.postpaymentsdk.util.AAnYcst
                public void zDWsfFRp() {
                    PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = this.eszJ2B0a.analyticsViewModel;
                    if (postPaymentAnalyticsViewModel != null) {
                        Context context = this.eszJ2B0a.mContext;
                        if (context == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mContext");
                            context = null;
                        }
                        postPaymentAnalyticsViewModel.eGN7m5(context, this.eszJ2B0a.postUiModel);
                    }
                }

                @Override // net.one97.paytm.postpaymentsdk.util.AAnYcst
                public void zPJpxWz() {
                    PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = this.eszJ2B0a.analyticsViewModel;
                    if (postPaymentAnalyticsViewModel != null) {
                        Context context = this.eszJ2B0a.mContext;
                        if (context == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mContext");
                            context = null;
                        }
                        postPaymentAnalyticsViewModel.mO2eijT(context, this.eszJ2B0a.postUiModel);
                    }
                }
            }

            public MY3jR(ArrayList arrayList, XbU7b xbU7b, QwG7ExJ qwG7ExJ, ComposeView composeView, PostPaymentEventSharedViewModel postPaymentEventSharedViewModel) {
                this.njNibPNp = arrayList;
                this.vo5p9AUA = xbU7b;
                this.gmzPK = qwG7ExJ;
                this.zYD7SXW6 = composeView;
                this.xINpNt2d = postPaymentEventSharedViewModel;
            }

            /* JADX WARN: Code duplicated, block: B:41:0x009b  */
            public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                String str;
                boolean z10;
                PostPaymentMandateInfoDataModel mandateInfo;
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1770602334, i10, -1, "net.one97.paytm.postpaymentsdk.view.fragments.MinimalisticBSDialogFragment.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MinimalisticBSDialogFragment.kt:140)");
                }
                ArrayList arrayList = this.njNibPNp;
                String str2 = this.vo5p9AUA.formatedDate;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("formatedDate");
                    str = null;
                } else {
                    str = str2;
                }
                Zk.LNd998w lNd998wELbhX59K = AAnYcst.eLbhX59K(this.gmzPK);
                PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.vo5p9AUA.postUiModel;
                InternationalTxnDetails intTxnDetails = postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getIntTxnDetails() : null;
                PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel2 = this.vo5p9AUA.postUiModel;
                C1937MY3jR c1937MY3jR = new C1937MY3jR(this.vo5p9AUA, this.zYD7SXW6, this.xINpNt2d);
                PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel3 = this.vo5p9AUA.postUiModel;
                String txnId = postPaymentTransactionUIDataModel3 != null ? postPaymentTransactionUIDataModel3.getTxnId() : null;
                PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel4 = this.vo5p9AUA.postUiModel;
                if ((postPaymentTransactionUIDataModel4 != null ? postPaymentTransactionUIDataModel4.getMandateInfo() : null) == null) {
                    z10 = false;
                } else {
                    PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel5 = this.vo5p9AUA.postUiModel;
                    ArrayList itemList = (postPaymentTransactionUIDataModel5 == null || (mandateInfo = postPaymentTransactionUIDataModel5.getMandateInfo()) == null) ? null : mandateInfo.getItemList();
                    if (itemList == null || itemList.isEmpty()) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                }
                boolean z11 = z10;
                PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel6 = this.vo5p9AUA.postUiModel;
                GU39Hcg.aXYSYCVY(arrayList, str, lNd998wELbhX59K, intTxnDetails, postPaymentTransactionUIDataModel2, c1937MY3jR, txnId, z11, postPaymentTransactionUIDataModel6 != null ? postPaymentTransactionUIDataModel6.getMandateInfo() : null, sFMiYa, 0, 0);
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

        public AAnYcst(ComposeView composeView) {
            this.vo5p9AUA = composeView;
        }

        public static final Zk.LNd998w eLbhX59K(QwG7ExJ qwG7ExJ) {
            return (Zk.LNd998w) qwG7ExJ.getValue();
        }

        public final void aXYSYCVY(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-752007632, i10, -1, "net.one97.paytm.postpaymentsdk.view.fragments.MinimalisticBSDialogFragment.onCreateView.<anonymous>.<anonymous> (MinimalisticBSDialogFragment.kt:133)");
            }
            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = XbU7b.this.eventViewModel;
            if (postPaymentEventSharedViewModel != null) {
                XbU7b xbU7b = XbU7b.this;
                ComposeView composeView = this.vo5p9AUA;
                sFMiYa.rJCQt16(-1713025556);
                Object objSgXstV = sFMiYa.sgXstV();
                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = postPaymentEventSharedViewModel.getBalanceState();
                    sFMiYa.z3luKc(objSgXstV);
                }
                sFMiYa.uYRSwDm();
                QwG7ExJ qwG7ExJEszJ2B0a = SvaBAkIt.eszJ2B0a((kotlinx.coroutines.flow.Qq2TyU2J) objSgXstV, Zk.LNd998w.AAnYcst.aXYSYCVY, null, sFMiYa, 48, 2);
                ArrayList arrayList = xbU7b.txnMetaData;
                sFMiYa.rJCQt16(-701682570);
                if (arrayList != null) {
                    Xc.XbU7b.zPJpxWz(true, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1770602334, true, new MY3jR(arrayList, xbU7b, qwG7ExJEszJ2B0a, composeView, postPaymentEventSharedViewModel), sFMiYa, 54), sFMiYa, 54);
                }
                sFMiYa.uYRSwDm();
            }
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

    /* JADX INFO: renamed from: net.one97.paytm.postpaymentsdk.view.fragments.XbU7b$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final XbU7b eszJ2B0a(String str, ArrayList txnMetaDta, boolean z10, PostPaymentTransactionUIDataModel data) {
            Intrinsics.checkNotNullParameter(txnMetaDta, "txnMetaDta");
            Intrinsics.checkNotNullParameter(data, "data");
            XbU7b xbU7b = new XbU7b();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList(xbU7b.TXN_META_DATA, txnMetaDta);
            bundle.putString(xbU7b.FORMATTED_DATE, str);
            bundle.putBoolean(xbU7b.IS_DIALOG_CANCELABLE, z10);
            bundle.putParcelable(xbU7b.POST_UI_MODEL, data);
            xbU7b.setArguments(bundle);
            return xbU7b;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ XbU7b njNibPNp;

            public MY3jR(XbU7b xbU7b) {
                this.njNibPNp = xbU7b;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Zk.LNd998w lNd998w, Continuation continuation) {
                PostPaymentEventSharedViewModel postPaymentEventSharedViewModel;
                if ((lNd998w instanceof Zk.LNd998w.C0262LNd998w) && (postPaymentEventSharedViewModel = this.njNibPNp.eventViewModel) != null) {
                    postPaymentEventSharedViewModel.changeBalanceState(Zk.LNd998w.AAnYcst.aXYSYCVY);
                }
                return Unit.INSTANCE;
            }
        }

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return XbU7b.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.flow.Qq2TyU2J balanceState;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = XbU7b.this.eventViewModel;
                if (postPaymentEventSharedViewModel == null || (balanceState = postPaymentEventSharedViewModel.getBalanceState()) == null) {
                    return Unit.INSTANCE;
                }
                MY3jR mY3jR = new MY3jR(XbU7b.this);
                this.label = 1;
                if (balanceState.collect(mY3jR, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void getIntentData() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.txnMetaData = arguments.getParcelableArrayList(this.TXN_META_DATA);
            this.formatedDate = arguments.getString(this.FORMATTED_DATE, "");
            this.isDialogCancelable = arguments.getBoolean(this.IS_DIALOG_CANCELABLE, true);
            this.postUiModel = (PostPaymentTransactionUIDataModel) arguments.getParcelable(this.POST_UI_MODEL);
        }
    }

    public static final void nZA6mbkU(XbU7b xbU7b, BottomSheetDialog bottomSheetDialog, DialogInterface dialogInterface) {
        Window window;
        if (xbU7b.isAdded()) {
            Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
            FrameLayout frameLayout = (FrameLayout) ((BottomSheetDialog) dialogInterface).findViewById(g13xi.W7Cnq5.design_bottom_sheet);
            if (frameLayout != null) {
                if (xbU7b.getContext() != null) {
                    frameLayout.setBackgroundColor(p205gl.O5Z56VT6.cn2fu());
                }
                BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
                Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
                bottomSheetBehaviorFrom.setState(3);
                bottomSheetBehaviorFrom.setFitToContents(true);
                bottomSheetBehaviorFrom.setHideable(true);
                bottomSheetBehaviorFrom.setSkipCollapsed(true);
                bottomSheetBehaviorFrom.setDraggable(true);
                xbU7b.setCancelable(xbU7b.isDialogCancelable);
            }
            bottomSheetDialog.setCanceledOnTouchOutside(xbU7b.isDialogCancelable);
            Context context = xbU7b.getContext();
            if (context == null || (window = bottomSheetDialog.getWindow()) == null) {
                return;
            }
            window.setNavigationBarColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a.jG8vLKI(context, Kc.AAnYcst.surface2)));
        }
    }

    public final void eKMa02P(FragmentManager fragmentManager, androidx.fragment.app.VVpVRy dialogFragment) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(dialogFragment, "dialogFragment");
        if (fragmentManager.ixFdeR()) {
            dialogFragment.dismissAllowingStateLoss();
        } else {
            dialogFragment.dismiss();
        }
    }

    @Override // androidx.fragment.app.VVpVRy
    public int getTheme() {
        return Sk.HicDZW.Theme_NoWiredStrapInNavigationBar;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.mContext = context;
        super.onAttach(context);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.eventViewModel = (PostPaymentEventSharedViewModel) new androidx.lifecycle.KpPYc30(fragmentActivityRequireActivity).eszJ2B0a(PostPaymentEventSharedViewModel.class);
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
        this.analyticsViewModel = (PostPaymentAnalyticsViewModel) new androidx.lifecycle.KpPYc30(fragmentActivityRequireActivity2).eszJ2B0a(PostPaymentAnalyticsViewModel.class);
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        TxnMeta txnMeta;
        super.onCreate(savedInstanceState);
        getIntentData();
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.postUiModel;
        if (postPaymentTransactionUIDataModel != null) {
            postPaymentTransactionUIDataModel.getTxnStatus();
        }
        PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = this.analyticsViewModel;
        if (postPaymentAnalyticsViewModel != null) {
            Context context = this.mContext;
            PostPaymentSDKUITheme uiTheme = null;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context = null;
            }
            PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel2 = this.postUiModel;
            ArrayList arrayList = this.txnMetaData;
            if (arrayList != null && (txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList)) != null) {
                uiTheme = txnMeta.getUiTheme();
            }
            postPaymentAnalyticsViewModel.zY0gbzI(context, postPaymentTransactionUIDataModel2, uiTheme == PostPaymentSDKUITheme.MINIMILISTIC);
        }
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        final BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: net.one97.paytm.postpaymentsdk.view.fragments.N1vNRFSd
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                XbU7b.nZA6mbkU(this.eszJ2B0a, bottomSheetDialog, dialogInterface);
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
        androidx.lifecycle.RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        composeView.setViewCompositionStrategy(new A1EmNsWL.LNd998w(viewLifecycleOwner));
        composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-752007632, true, new AAnYcst(composeView)));
        return composeView;
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.eventViewModel;
        if (postPaymentEventSharedViewModel != null) {
            postPaymentEventSharedViewModel.showBottomSheet$PaytmPps_release(false);
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new RFQ3AA8(null), 3, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        Dialog dialog;
        Window window;
        super.onPause();
        if (getDialog() == null || (dialog = getDialog()) == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setWindowAnimations(-1);
    }
}
