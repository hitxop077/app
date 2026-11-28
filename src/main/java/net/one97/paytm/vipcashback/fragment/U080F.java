package net.one97.paytm.vipcashback.fragment;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.vipcashback.MerchantCashBackMyOfferModel;
import net.one97.paytm.common.entity.vipcashback.MerchantCashbackOffer;
import net.one97.paytm.common.entity.vipcashback.MerchantGameItem;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.vipcashback.activity.MerchantCashbackOfferDetailActivity;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.paytm.vipcashback.viewmodel.MerchantMyOfferViewModel;
import net.one97.paytm.vipcashback.widget.WrapContentLinearLayoutManager;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 s2\u00020\u00012\u00020\u0002:\u0001tB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ3\u0010\u0011\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0019\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010\u001e\u001a\u00020\u00072\b\b\u0002\u0010\u001b\u001a\u00020\u00052\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001b\u0010 \u001a\u00020\u00072\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010#\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b#\u0010$J-\u0010)\u001a\u0004\u0018\u00010\u000e2\u0006\u0010&\u001a\u00020%2\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010\"\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b)\u0010*J!\u0010+\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\"\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0007H\u0014¢\u0006\u0004\b-\u0010\u0004J\u0017\u0010.\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b.\u0010\tJ\u0015\u0010/\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0005¢\u0006\u0004\b/\u0010\tJ\u0015\u00100\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0005¢\u0006\u0004\b0\u0010\tJ\u0019\u00103\u001a\u00020\u00072\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b3\u00104J)\u00109\u001a\u00020\u00072\u0006\u00105\u001a\u00020\u00132\b\u00106\u001a\u0004\u0018\u0001012\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020\u0007¢\u0006\u0004\b;\u0010\u0004J\r\u0010<\u001a\u00020\u0007¢\u0006\u0004\b<\u0010\u0004J\r\u0010=\u001a\u00020\u0007¢\u0006\u0004\b=\u0010\u0004J\r\u0010>\u001a\u00020\u0007¢\u0006\u0004\b>\u0010\u0004J\u000f\u0010?\u001a\u00020\u0007H\u0016¢\u0006\u0004\b?\u0010\u0004J)\u0010B\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010@\u001a\u00020\u00132\b\u0010A\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u0007H\u0016¢\u0006\u0004\bD\u0010\u0004R\u0018\u0010H\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010K\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010O\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010S\u001a\u00020P8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bQ\u0010RR&\u0010X\u001a\u0012\u0012\u0004\u0012\u00020\n0Tj\b\u0012\u0004\u0012\u00020\n`U8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bV\u0010WR\u0018\u0010\\\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010^\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010JR\u0016\u0010b\u001a\u00020_8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010f\u001a\u00020c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010j\u001a\u00020g8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bh\u0010iR\u0016\u0010n\u001a\u00020k8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bl\u0010mR\u0016\u0010r\u001a\u00020o8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bp\u0010q¨\u0006u"}, d2 = {"Lnet/one97/paytm/vipcashback/fragment/U080F;", "Lnet/one97/paytm/vipcashback/fragment/N1vNRFSd;", "Lcom/paytm/network/listener/PaytmCommonApiListener;", "<init>", "()V", "", "show", "", "ujRx4Hw0", "(Z)V", "Lnet/one97/paytm/common/entity/vipcashback/MerchantGameItem;", "merchantGameItem", "", "action", "Landroid/view/View;", SFConstants.VIEW, "transition_string", "iQdQxA", "(Lnet/one97/paytm/common/entity/vipcashback/MerchantGameItem;Ljava/lang/String;Landroid/view/View;Ljava/lang/String;)V", "", CJRWalletConstants.REQUEST_CODE, "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "Landroid/os/Bundle;", "toBundle", "wfoNLtWI", "(Ljava/lang/Integer;Landroid/content/Intent;Landroid/os/Bundle;)V", "showLoader", "offersTag", "isFreshCall", "verQq", "(ZLjava/lang/String;Z)V", "dtqdTx", "(Ljava/lang/String;)V", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "initUI", "wPmIc", "zHXKq7", "ii763sXT", "Lcom/paytm/network/model/IJRPaytmDataModel;", "response", "onApiSuccess", "(Lcom/paytm/network/model/IJRPaytmDataModel;)V", "p0", "p1", "Lcom/paytm/network/model/NetworkCustomError;", "p2", "handleErrorCode", "(ILcom/paytm/network/model/IJRPaytmDataModel;Lcom/paytm/network/model/NetworkCustomError;)V", "showProgress", "zPJpxWz", "oTNo2", "rVUZ0kT", "onDestroyView", SDKConstants.GA_KEY_RESULT_CODE, "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onResume", "Lnet/one97/paytm/vipcashback/viewmodel/MerchantMyOfferViewModel;", "dNE3s", "Lnet/one97/paytm/vipcashback/viewmodel/MerchantMyOfferViewModel;", "mMerchantOffersViewModel", "i2VlO", "Z", "isDataLoaded", "Lnet/one97/paytm/vipcashback/adapter/JQAVH;", "zigsCJW", "Lnet/one97/paytm/vipcashback/adapter/JQAVH;", "mMerchantCashbackOffersListAdapter", "LZp/RFQ3AA8;", "ca3iT", "LZp/RFQ3AA8;", "myOfferVIPCashbackDataModel", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "bBHqyf", "Ljava/util/ArrayList;", "mMerchantGameArrayList", "Landroid/os/Handler;", "xnFvJEz", "Landroid/os/Handler;", "mHandler", "cOkM2", "isGASent", "Landroidx/recyclerview/widget/RecyclerView;", "sRtu3PUY", "Landroidx/recyclerview/widget/RecyclerView;", "rvOffers", "Landroid/widget/LinearLayout;", "ytgMq", "Landroid/widget/LinearLayout;", "layoutNoData", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;", "lw3QOa", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;", "swipeRefresh", "Landroid/widget/RelativeLayout;", "qLTwSRg", "Landroid/widget/RelativeLayout;", "fakeHeaderView", "Lcom/airbnb/lottie/LottieAnimationView;", "kEFka3", "Lcom/airbnb/lottie/LottieAnimationView;", "loader", "nhkrxQ", "MY3jR", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class U080F extends N1vNRFSd implements PaytmCommonApiListener {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public ArrayList mMerchantGameArrayList;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public boolean isGASent;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public Zp.RFQ3AA8 myOfferVIPCashbackDataModel;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public MerchantMyOfferViewModel mMerchantOffersViewModel;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public boolean isDataLoaded;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public LottieAnimationView loader;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public SwipeRefreshLayout swipeRefresh;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public RelativeLayout fakeHeaderView;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public RecyclerView rvOffers;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public Handler mHandler;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public LinearLayout layoutNoData;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public net.one97.paytm.vipcashback.adapter.JQAVH mMerchantCashbackOffersListAdapter;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int gzG2nSGx = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements net.one97.paytm.vipcashback.adapter.JQAVH.RFQ3AA8 {
        public AAnYcst() {
        }

        public static final void rjljd6i(U080F u080f, int i10, MerchantGameItem merchantGameItem, net.one97.paytm.vipcashback.helper.XbU7b xbU7b) {
            net.one97.paytm.vipcashback.adapter.JQAVH jqavh = null;
            if (xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) {
                Object objEszJ2B0a = ((net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) xbU7b).eszJ2B0a();
                if (objEszJ2B0a instanceof MerchantCashBackMyOfferModel) {
                    MerchantCashBackMyOfferModel merchantCashBackMyOfferModel = (MerchantCashBackMyOfferModel) objEszJ2B0a;
                    if (merchantCashBackMyOfferModel.getStatus() != 1 || merchantCashBackMyOfferModel.getData() == null) {
                        return;
                    }
                    net.one97.paytm.vipcashback.adapter.JQAVH jqavh2 = u080f.mMerchantCashbackOffersListAdapter;
                    if (jqavh2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
                    } else {
                        jqavh = jqavh2;
                    }
                    MerchantGameItem data = merchantCashBackMyOfferModel.getData();
                    Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
                    jqavh.akPTh9t(i10, data);
                    return;
                }
                return;
            }
            if (xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.AAnYcst) {
                merchantGameItem.setGameStatus(Zp.RFQ3AA8.GU39Hcg.eszJ2B0a.eszJ2B0a());
                net.one97.paytm.vipcashback.adapter.JQAVH jqavh3 = u080f.mMerchantCashbackOffersListAdapter;
                if (jqavh3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
                } else {
                    jqavh = jqavh3;
                }
                jqavh.notifyItemChanged(i10);
                return;
            }
            if (xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.N1vNRFSd) {
                CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                Context context = u080f.getContext();
                Intrinsics.checkNotNull(context);
                companion.pwNLHN6(context, ((net.one97.paytm.vipcashback.helper.XbU7b.N1vNRFSd) xbU7b).eszJ2B0a(), false);
                return;
            }
            if (xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.MY3jR) {
                merchantGameItem.setGameStatus(Zp.RFQ3AA8.GU39Hcg.eszJ2B0a.osx7Pl0E());
                net.one97.paytm.vipcashback.adapter.JQAVH jqavh4 = u080f.mMerchantCashbackOffersListAdapter;
                if (jqavh4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
                } else {
                    jqavh = jqavh4;
                }
                jqavh.notifyItemChanged(i10);
                CommonMethods.Companion companion2 = CommonMethods.eszJ2B0a;
                NetworkCustomError networkCustomErrorEszJ2B0a = ((net.one97.paytm.vipcashback.helper.XbU7b.MY3jR) xbU7b).eszJ2B0a();
                Intrinsics.checkNotNull(networkCustomErrorEszJ2B0a);
                FragmentActivity activity = u080f.getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                CommonMethods.Companion.e13FQ6(companion2, networkCustomErrorEszJ2B0a, (AppCompatActivity) activity, Boolean.FALSE, null, 8, null);
            }
        }

        public static final void zPJpxWz(U080F u080f, int i10) {
            View view;
            RecyclerView recyclerView = u080f.rvOffers;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvOffers");
                recyclerView = null;
            }
            RecyclerView.GMtmhHQ gMtmhHQFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i10);
            if (gMtmhHQFindViewHolderForAdapterPosition == null || (view = gMtmhHQFindViewHolderForAdapterPosition.itemView) == null) {
                return;
            }
            view.performClick();
        }

        @Override // net.one97.paytm.vipcashback.adapter.JQAVH.RFQ3AA8
        public void aXYSYCVY(final int i10) {
            Handler handler = U080F.this.mHandler;
            if (handler != null) {
                final U080F u080f = U080F.this;
                handler.postDelayed(new Runnable() { // from class: net.one97.paytm.vipcashback.fragment.Gyx10a
                    @Override // java.lang.Runnable
                    public final void run() {
                        U080F.AAnYcst.zPJpxWz(u080f, i10);
                    }
                }, 500L);
            }
        }

        @Override // net.one97.paytm.vipcashback.adapter.JQAVH.RFQ3AA8
        public void eLbhX59K(NetworkCustomError error) {
            Intrinsics.checkNotNullParameter(error, "error");
            if (N1vNRFSd.INSTANCE.eszJ2B0a()) {
                return;
            }
            U080F.this.zECWbFJ(error);
        }

        @Override // net.one97.paytm.vipcashback.adapter.JQAVH.RFQ3AA8
        public void eszJ2B0a(final int i10, final MerchantGameItem merchantGameItem) {
            androidx.lifecycle.ZKBAd zKBAdWsnPLH;
            Intrinsics.checkNotNullParameter(merchantGameItem, "merchantGameItem");
            MerchantMyOfferViewModel merchantMyOfferViewModel = U080F.this.mMerchantOffersViewModel;
            if (merchantMyOfferViewModel == null || (zKBAdWsnPLH = merchantMyOfferViewModel.wsnPLH(merchantGameItem)) == null) {
                return;
            }
            final U080F u080f = U080F.this;
            zKBAdWsnPLH.observe(u080f, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.vipcashback.fragment.VI3TfJlk
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    U080F.AAnYcst.rjljd6i(u080f, i10, merchantGameItem, (net.one97.paytm.vipcashback.helper.XbU7b) obj);
                }
            });
        }

        @Override // net.one97.paytm.vipcashback.adapter.JQAVH.RFQ3AA8
        public void ivfTYNl(MerchantGameItem merchantGameItem, String action, View transitionView, String string) {
            Intrinsics.checkNotNullParameter(merchantGameItem, "merchantGameItem");
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(transitionView, "transitionView");
            Intrinsics.checkNotNullParameter(string, "string");
            U080F.this.iQdQxA(merchantGameItem, action, transitionView, string);
        }

        @Override // net.one97.paytm.vipcashback.adapter.JQAVH.RFQ3AA8
        public void onItemClick(View view, int i10) {
            p411nc.MY3jR campaign;
            Intrinsics.checkNotNullParameter(view, "view");
            net.one97.paytm.vipcashback.adapter.JQAVH jqavh = U080F.this.mMerchantCashbackOffersListAdapter;
            if (jqavh == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
                jqavh = null;
            }
            MerchantGameItem merchantGameItemRrOpSI = jqavh.rrOpSI(i10);
            if (merchantGameItemRrOpSI != null && (campaign = merchantGameItemRrOpSI.getCampaign()) != null) {
                campaign.setMyOffersListPosition(i10);
            }
            U080F u080f = U080F.this;
            String strAXYSYCVY = MerchantCashbackOfferDetailActivity.INSTANCE.aXYSYCVY();
            String string = U080F.this.getString(Mp.HicDZW.transition_cashback_icon);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            u080f.iQdQxA(merchantGameItemRrOpSI, strAXYSYCVY, view, string);
        }

        @Override // net.one97.paytm.vipcashback.adapter.JQAVH.RFQ3AA8
        public void osx7Pl0E() throws UnsupportedEncodingException {
            net.one97.paytm.vipcashback.adapter.JQAVH jqavh = U080F.this.mMerchantCashbackOffersListAdapter;
            Zp.RFQ3AA8 rfq3aa8 = null;
            if (jqavh == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
                jqavh = null;
            }
            jqavh.supclA(true);
            Zp.RFQ3AA8 rfq3aa9 = U080F.this.myOfferVIPCashbackDataModel;
            if (rfq3aa9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("myOfferVIPCashbackDataModel");
            } else {
                rfq3aa8 = rfq3aa9;
            }
            rfq3aa8.uTIfLNK0(1);
            U080F u080f = U080F.this;
            u080f.dtqdTx(u080f.getOfferTagVal());
        }

        @Override // net.one97.paytm.vipcashback.adapter.JQAVH.RFQ3AA8
        public void zDWsfFRp(boolean z10) {
            if (z10) {
                if ("paytm".equals(net.one97.paytm.vipcashback.helper.N1vNRFSd.zDWsfFRp().aXYSYCVY())) {
                    U080F.this.ujRx4Hw0(true);
                    return;
                } else {
                    U080F.this.ujRx4Hw0(true);
                    return;
                }
            }
            LinearLayout linearLayout = U080F.this.layoutNoData;
            RecyclerView recyclerView = null;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutNoData");
                linearLayout = null;
            }
            linearLayout.setVisibility(0);
            LinearLayout linearLayout2 = U080F.this.layoutNoData;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutNoData");
                linearLayout2 = null;
            }
            ((TextView) linearLayout2.findViewById(Mp.W7Cnq5.noOfferTV)).setText(U080F.this.getString(Mp.HicDZW.no_active_offers));
            LottieAnimationView lottieAnimationView = U080F.this.loader;
            if (lottieAnimationView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loader");
                lottieAnimationView = null;
            }
            net.one97.paytm.common.widgets.MY3jR.aXYSYCVY(lottieAnimationView);
            RecyclerView recyclerView2 = U080F.this.rvOffers;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvOffers");
            } else {
                recyclerView = recyclerView2;
            }
            recyclerView.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.vipcashback.fragment.U080F$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final U080F eszJ2B0a(boolean z10, boolean z11, String str) {
            U080F u080f = new U080F();
            Bundle bundle = new Bundle();
            bundle.putBoolean("KEY_IS_FROM_DRAWER", z10);
            bundle.putBoolean("LOAD_ON_CREATE_DATA", z11);
            bundle.putString("OFFER_TAG", str);
            u080f.setArguments(bundle);
            return u080f;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends RecyclerView.AXWzg4r {
        public final /* synthetic */ U080F aXYSYCVY;
        public final /* synthetic */ TextView eLbhX59K;
        public final /* synthetic */ WrapContentLinearLayoutManager eszJ2B0a;

        public RFQ3AA8(WrapContentLinearLayoutManager wrapContentLinearLayoutManager, U080F u080f, TextView textView) {
            this.eszJ2B0a = wrapContentLinearLayoutManager;
            this.aXYSYCVY = u080f;
            this.eLbhX59K = textView;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i10, i11);
            int iFindFirstCompletelyVisibleItemPosition = this.eszJ2B0a.findFirstCompletelyVisibleItemPosition();
            RelativeLayout relativeLayout = null;
            net.one97.paytm.vipcashback.adapter.JQAVH jqavh = null;
            if (iFindFirstCompletelyVisibleItemPosition <= 0) {
                RelativeLayout relativeLayout2 = this.aXYSYCVY.fakeHeaderView;
                if (relativeLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fakeHeaderView");
                } else {
                    relativeLayout = relativeLayout2;
                }
                relativeLayout.setVisibility(4);
                return;
            }
            RelativeLayout relativeLayout3 = this.aXYSYCVY.fakeHeaderView;
            if (relativeLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fakeHeaderView");
                relativeLayout3 = null;
            }
            relativeLayout3.setVisibility(0);
            net.one97.paytm.vipcashback.adapter.JQAVH jqavh2 = this.aXYSYCVY.mMerchantCashbackOffersListAdapter;
            if (jqavh2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
            } else {
                jqavh = jqavh2;
            }
            if (iFindFirstCompletelyVisibleItemPosition >= jqavh.sVizei()) {
                this.eLbhX59K.setText(this.aXYSYCVY.getString(Mp.HicDZW.cashback_active_heading));
            } else {
                this.eLbhX59K.setText(this.aXYSYCVY.getString(Mp.HicDZW.cashback_new_heading));
            }
        }
    }

    public static final void aDAs2Wj(U080F u080f) throws UnsupportedEncodingException {
        u080f.zHXKq7(false);
    }

    public static final Unit k5jtefQd(U080F u080f) throws UnsupportedEncodingException {
        net.one97.paytm.vipcashback.adapter.JQAVH jqavh = u080f.mMerchantCashbackOffersListAdapter;
        net.one97.paytm.vipcashback.adapter.JQAVH jqavh2 = null;
        if (jqavh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
            jqavh = null;
        }
        if (jqavh.jNLC3lHE()) {
            u080f.dtqdTx(u080f.getOfferTagVal());
        } else {
            net.one97.paytm.vipcashback.adapter.JQAVH jqavh3 = u080f.mMerchantCashbackOffersListAdapter;
            if (jqavh3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
            } else {
                jqavh2 = jqavh3;
            }
            if (!jqavh2.yiLiUsMh()) {
                l67YuttP(u080f, true, u080f.getOfferTagVal(), false, 4, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void l67YuttP(U080F u080f, boolean z10, String str, boolean z11, int i10, Object obj) throws UnsupportedEncodingException {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        u080f.verQq(z10, str, z11);
    }

    public final void dtqdTx(String offersTag) throws UnsupportedEncodingException {
        Zp.RFQ3AA8 rfq3aa8 = this.myOfferVIPCashbackDataModel;
        if (rfq3aa8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myOfferVIPCashbackDataModel");
            rfq3aa8 = null;
        }
        String tag = getTAG();
        Intrinsics.checkNotNullExpressionValue(tag, "<get-TAG>(...)");
        CJRCommonNetworkCall cJRCommonNetworkCallZDWsfFRp = rfq3aa8.zDWsfFRp(this, offersTag, tag, true);
        if (p497q7.Lx1jI.eGN7m5(getMContext())) {
            showProgress();
            cJRCommonNetworkCallZDWsfFRp.performNetworkRequest();
        } else {
            zPJpxWz();
            tGEOvI2(cJRCommonNetworkCallZDWsfFRp);
        }
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void handleErrorCode(int p10, IJRPaytmDataModel p11, NetworkCustomError p12) {
        Intrinsics.checkNotNullParameter(p12, "p2");
        zPJpxWz();
        if (N1vNRFSd.INSTANCE.eszJ2B0a()) {
            return;
        }
        zECWbFJ(p12);
    }

    public final void iQdQxA(MerchantGameItem merchantGameItem, String action, View view, String transition_string) {
        Integer num;
        Intent intent = new Intent(getActivity(), (Class<?>) MerchantCashbackOfferDetailActivity.class);
        intent.putExtra("offer", merchantGameItem);
        intent.putExtra("IS_FROM_DRAWER", N1vNRFSd.INSTANCE.eszJ2B0a());
        intent.putExtra("action", action);
        if (Intrinsics.areEqual(action, MerchantCashbackOfferDetailActivity.INSTANCE.eszJ2B0a())) {
            num = 1;
        } else {
            num = Zp.RFQ3AA8.GU39Hcg.eszJ2B0a.osx7Pl0E().equals(merchantGameItem != null ? merchantGameItem.getGameStatus() : null) ? 2 : null;
        }
        if (view == null || TextUtils.isEmpty(transition_string)) {
            wfoNLtWI(num, intent, null);
            return;
        }
        Context mContext = getMContext();
        Intrinsics.checkNotNull(mContext, "null cannot be cast to non-null type android.app.Activity");
        ypmo8tp.N1vNRFSd n1vNRFSdAXYSYCVY = ypmo8tp.N1vNRFSd.aXYSYCVY((Activity) mContext, view, transition_string);
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdAXYSYCVY, "makeSceneTransitionAnimation(...)");
        try {
            wfoNLtWI(num, intent, n1vNRFSdAXYSYCVY.eLbhX59K());
        } catch (Exception unused) {
            wfoNLtWI(num, intent, null);
        }
    }

    public final void ii763sXT(boolean showLoader) throws UnsupportedEncodingException {
        net.one97.paytm.vipcashback.adapter.JQAVH jqavh = this.mMerchantCashbackOffersListAdapter;
        net.one97.paytm.vipcashback.adapter.JQAVH jqavh2 = null;
        if (jqavh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
            jqavh = null;
        }
        jqavh.supclA(false);
        net.one97.paytm.vipcashback.adapter.JQAVH jqavh3 = this.mMerchantCashbackOffersListAdapter;
        if (jqavh3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
            jqavh3 = null;
        }
        jqavh3.gbFHS2(false);
        net.one97.paytm.vipcashback.adapter.JQAVH jqavh4 = this.mMerchantCashbackOffersListAdapter;
        if (jqavh4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
            jqavh4 = null;
        }
        jqavh4.aNB31q();
        net.one97.paytm.vipcashback.adapter.JQAVH jqavh5 = this.mMerchantCashbackOffersListAdapter;
        if (jqavh5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
            jqavh5 = null;
        }
        jqavh5.notifyDataSetChanged();
        net.one97.paytm.vipcashback.adapter.JQAVH jqavh6 = this.mMerchantCashbackOffersListAdapter;
        if (jqavh6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
        } else {
            jqavh2 = jqavh6;
        }
        jqavh2.baBvqf(showLoader);
        verQq(showLoader, getOfferTagVal(), true);
    }

    @Override // net.one97.paytm.vipcashback.fragment.N1vNRFSd
    public void initUI() throws UnsupportedEncodingException {
        RecyclerView recyclerView;
        ArrayList arrayList;
        Application application;
        this.myOfferVIPCashbackDataModel = new Zp.RFQ3AA8(true);
        this.mMerchantGameArrayList = new ArrayList();
        this.mHandler = new Handler();
        FragmentActivity activity = getActivity();
        if (activity != null && (application = activity.getApplication()) != null) {
            this.mMerchantOffersViewModel = (MerchantMyOfferViewModel) androidx.lifecycle.FtRxP0tp.aXYSYCVY(this, new p210gq.MY3jR(application, new String[0])).eszJ2B0a(MerchantMyOfferViewModel.class);
        }
        WrapContentLinearLayoutManager wrapContentLinearLayoutManager = new WrapContentLinearLayoutManager(getMContext());
        RecyclerView recyclerView2 = this.rvOffers;
        RecyclerView recyclerView3 = null;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvOffers");
            recyclerView2 = null;
        }
        recyclerView2.setLayoutManager(wrapContentLinearLayoutManager);
        RecyclerView recyclerView4 = this.rvOffers;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvOffers");
            recyclerView4 = null;
        }
        Context mContext = getMContext();
        Intrinsics.checkNotNull(mContext);
        Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(mContext, net.one97.paytm.common.widgets.Gyx10a.divider);
        Intrinsics.checkNotNull(drawableOsx7Pl0E);
        recyclerView4.addItemDecoration(new p241hq.MY3jR(drawableOsx7Pl0E, 0, 2, null));
        Context mContext2 = getMContext();
        Intrinsics.checkNotNull(mContext2);
        AAnYcst aAnYcst = new AAnYcst();
        RecyclerView recyclerView5 = this.rvOffers;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvOffers");
            recyclerView = null;
        } else {
            recyclerView = recyclerView5;
        }
        ArrayList arrayList2 = this.mMerchantGameArrayList;
        if (arrayList2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMerchantGameArrayList");
            arrayList = null;
        } else {
            arrayList = arrayList2;
        }
        this.mMerchantCashbackOffersListAdapter = new net.one97.paytm.vipcashback.adapter.JQAVH(mContext2, aAnYcst, recyclerView, arrayList, N1vNRFSd.INSTANCE.eszJ2B0a(), getOfferTagVal(), getLoadOnCreate());
        RecyclerView recyclerView6 = this.rvOffers;
        if (recyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvOffers");
            recyclerView6 = null;
        }
        net.one97.paytm.vipcashback.adapter.JQAVH jqavh = this.mMerchantCashbackOffersListAdapter;
        if (jqavh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
            jqavh = null;
        }
        recyclerView6.setAdapter(jqavh);
        SwipeRefreshLayout swipeRefreshLayout = this.swipeRefresh;
        if (swipeRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
            swipeRefreshLayout = null;
        }
        swipeRefreshLayout.setColorSchemeResources(Mp.LNd998w.cashback_paytm_blue);
        SwipeRefreshLayout swipeRefreshLayout2 = this.swipeRefresh;
        if (swipeRefreshLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
            swipeRefreshLayout2 = null;
        }
        swipeRefreshLayout2.setOnRefreshListener(new SwipeRefreshLayout.JQAVH() { // from class: net.one97.paytm.vipcashback.fragment.SFMiYa
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.JQAVH
            public final void gOqrBax() throws UnsupportedEncodingException {
                U080F.aDAs2Wj(this.njNibPNp);
            }
        });
        SwipeRefreshLayout swipeRefreshLayout3 = this.swipeRefresh;
        if (swipeRefreshLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
            swipeRefreshLayout3 = null;
        }
        swipeRefreshLayout3.setEnabled(true);
        ujRx4Hw0(false);
        if (!TextUtils.isEmpty(getOfferTagVal())) {
            zHXKq7(true);
        } else if (getLoadOnCreate() && !this.isDataLoaded) {
            zHXKq7(true);
            this.isDataLoaded = true;
        }
        RelativeLayout relativeLayout = this.fakeHeaderView;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fakeHeaderView");
            relativeLayout = null;
        }
        TextView textView = (TextView) relativeLayout.findViewById(Mp.W7Cnq5.tv_heading);
        RecyclerView recyclerView7 = this.rvOffers;
        if (recyclerView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvOffers");
        } else {
            recyclerView3 = recyclerView7;
        }
        recyclerView3.addOnScrollListener(new RFQ3AA8(wrapContentLinearLayoutManager, this, textView));
    }

    public final void oTNo2() {
        net.one97.paytm.vipcashback.adapter.JQAVH jqavh = this.mMerchantCashbackOffersListAdapter;
        if (jqavh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
            jqavh = null;
        }
        jqavh.mK94T(null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        net.one97.paytm.vipcashback.adapter.JQAVH jqavh = null;
        if (requestCode == 1 && resultCode == MerchantCashbackOfferDetailActivity.INSTANCE.eLbhX59K()) {
            Serializable serializableExtra = data != null ? data.getSerializableExtra("offer") : null;
            Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type net.one97.paytm.common.entity.vipcashback.MerchantGameItem");
            MerchantGameItem merchantGameItem = (MerchantGameItem) serializableExtra;
            net.one97.paytm.vipcashback.adapter.JQAVH jqavh2 = this.mMerchantCashbackOffersListAdapter;
            if (jqavh2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
            } else {
                jqavh = jqavh2;
            }
            jqavh.kOOHmYh(0, merchantGameItem);
            return;
        }
        if (requestCode == 2 && resultCode == MerchantCashbackOfferDetailActivity.INSTANCE.eLbhX59K()) {
            Serializable serializableExtra2 = data != null ? data.getSerializableExtra("offer") : null;
            Intrinsics.checkNotNull(serializableExtra2, "null cannot be cast to non-null type net.one97.paytm.common.entity.vipcashback.MerchantGameItem");
            MerchantGameItem merchantGameItem2 = (MerchantGameItem) serializableExtra2;
            net.one97.paytm.vipcashback.adapter.JQAVH jqavh3 = this.mMerchantCashbackOffersListAdapter;
            if (jqavh3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
            } else {
                jqavh = jqavh3;
            }
            jqavh.wZvYQ(merchantGameItem2.getCampaign().getMyOffersListPosition(), merchantGameItem2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x007e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0082  */
    /* JADX WARN: Code duplicated, block: B:39:0x008c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0090  */
    /* JADX WARN: Code duplicated, block: B:44:0x0099  */
    /* JADX WARN: Code duplicated, block: B:46:0x009d  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:95:0x0140  */
    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void onApiSuccess(IJRPaytmDataModel response) throws UnsupportedEncodingException {
        net.one97.paytm.vipcashback.adapter.JQAVH jqavh;
        net.one97.paytm.vipcashback.adapter.JQAVH jqavh2;
        net.one97.paytm.vipcashback.adapter.JQAVH jqavh3;
        Zp.RFQ3AA8 rfq3aa8;
        net.one97.paytm.vipcashback.adapter.JQAVH jqavh4;
        net.one97.paytm.vipcashback.adapter.JQAVH jqavh5;
        ArrayList<MerchantGameItem> supercashList;
        if (isAdded()) {
            zPJpxWz();
            SwipeRefreshLayout swipeRefreshLayout = null;
            net.one97.paytm.vipcashback.adapter.JQAVH jqavh6 = null;
            if (response == null || !(response instanceof MerchantCashbackOffer)) {
                net.one97.paytm.vipcashback.adapter.JQAVH jqavh7 = this.mMerchantCashbackOffersListAdapter;
                if (jqavh7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
                    jqavh7 = null;
                }
                jqavh7.bzHsCEa();
                net.one97.paytm.vipcashback.adapter.JQAVH jqavh8 = this.mMerchantCashbackOffersListAdapter;
                if (jqavh8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
                    jqavh8 = null;
                }
                jqavh8.gOqrBax();
            } else {
                net.one97.paytm.vipcashback.adapter.JQAVH jqavh9 = this.mMerchantCashbackOffersListAdapter;
                if (jqavh9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
                    jqavh9 = null;
                }
                jqavh9.oFBLnx7(false);
                MerchantCashbackOffer merchantCashbackOffer = (MerchantCashbackOffer) response;
                if (merchantCashbackOffer.getStatus() == 1 && merchantCashbackOffer.getData() != null) {
                    boolean zHasExpiredOffers = merchantCashbackOffer.getData().hasExpiredOffers();
                    MerchantCashbackOffer.Data data = merchantCashbackOffer.getData();
                    if ((data != null ? data.getSupercashList() : null) == null) {
                        jqavh = this.mMerchantCashbackOffersListAdapter;
                        if (jqavh == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
                            jqavh = null;
                        }
                        if (jqavh.jNLC3lHE()) {
                            jqavh2 = this.mMerchantCashbackOffersListAdapter;
                            if (jqavh2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
                                jqavh2 = null;
                            }
                            jqavh2.gOqrBax();
                        } else {
                            jqavh3 = this.mMerchantCashbackOffersListAdapter;
                            if (jqavh3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
                                jqavh3 = null;
                            }
                            jqavh3.bzHsCEa();
                            if (!zHasExpiredOffers) {
                                jqavh5 = this.mMerchantCashbackOffersListAdapter;
                                if (jqavh5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
                                    jqavh5 = null;
                                }
                                jqavh5.gOqrBax();
                            }
                            rfq3aa8 = this.myOfferVIPCashbackDataModel;
                            if (rfq3aa8 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("myOfferVIPCashbackDataModel");
                                rfq3aa8 = null;
                            }
                            if (rfq3aa8.oZ7qYn() == 1 && zHasExpiredOffers) {
                                jqavh4 = this.mMerchantCashbackOffersListAdapter;
                                if (jqavh4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
                                } else {
                                    jqavh6 = jqavh4;
                                }
                                jqavh6.supclA(true);
                                dtqdTx(getOfferTagVal());
                                return;
                            }
                        }
                    } else {
                        MerchantCashbackOffer.Data data2 = merchantCashbackOffer.getData();
                        Boolean boolValueOf = (data2 == null || (supercashList = data2.getSupercashList()) == null) ? null : Boolean.valueOf(supercashList.isEmpty());
                        Intrinsics.checkNotNull(boolValueOf);
                        if (boolValueOf.booleanValue()) {
                            jqavh = this.mMerchantCashbackOffersListAdapter;
                            if (jqavh == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
                                jqavh = null;
                            }
                            if (jqavh.jNLC3lHE()) {
                                jqavh3 = this.mMerchantCashbackOffersListAdapter;
                                if (jqavh3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
                                    jqavh3 = null;
                                }
                                jqavh3.bzHsCEa();
                                if (!zHasExpiredOffers) {
                                    jqavh5 = this.mMerchantCashbackOffersListAdapter;
                                    if (jqavh5 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
                                        jqavh5 = null;
                                    }
                                    jqavh5.gOqrBax();
                                }
                                rfq3aa8 = this.myOfferVIPCashbackDataModel;
                                if (rfq3aa8 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("myOfferVIPCashbackDataModel");
                                    rfq3aa8 = null;
                                }
                                if (rfq3aa8.oZ7qYn() == 1) {
                                    jqavh4 = this.mMerchantCashbackOffersListAdapter;
                                    if (jqavh4 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
                                    } else {
                                        jqavh6 = jqavh4;
                                    }
                                    jqavh6.supclA(true);
                                    dtqdTx(getOfferTagVal());
                                    return;
                                }
                            } else {
                                jqavh2 = this.mMerchantCashbackOffersListAdapter;
                                if (jqavh2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
                                    jqavh2 = null;
                                }
                                jqavh2.gOqrBax();
                            }
                        } else {
                            net.one97.paytm.vipcashback.adapter.JQAVH jqavh10 = this.mMerchantCashbackOffersListAdapter;
                            if (jqavh10 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
                                jqavh10 = null;
                            }
                            ArrayList<MerchantGameItem> supercashList2 = merchantCashbackOffer.getData().getSupercashList();
                            Intrinsics.checkNotNullExpressionValue(supercashList2, "getSupercashList(...)");
                            jqavh10.sgXstV(supercashList2);
                        }
                    }
                    net.one97.paytm.vipcashback.adapter.JQAVH jqavh11 = this.mMerchantCashbackOffersListAdapter;
                    if (jqavh11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
                        jqavh11 = null;
                    }
                    if (jqavh11.jNLC3lHE()) {
                        Zp.RFQ3AA8 rfq3aa9 = this.myOfferVIPCashbackDataModel;
                        if (rfq3aa9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("myOfferVIPCashbackDataModel");
                            rfq3aa9 = null;
                        }
                        rfq3aa9.uTIfLNK0(rfq3aa9.rjljd6i() + 1);
                    } else {
                        Zp.RFQ3AA8 rfq3aa10 = this.myOfferVIPCashbackDataModel;
                        if (rfq3aa10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("myOfferVIPCashbackDataModel");
                            rfq3aa10 = null;
                        }
                        rfq3aa10.q1ORKN(rfq3aa10.oZ7qYn() + 1);
                    }
                    if (merchantCashbackOffer.getData().isNext()) {
                        rVUZ0kT();
                    } else if (zHasExpiredOffers) {
                        net.one97.paytm.vipcashback.adapter.JQAVH jqavh12 = this.mMerchantCashbackOffersListAdapter;
                        if (jqavh12 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
                            jqavh12 = null;
                        }
                        if (jqavh12.jNLC3lHE()) {
                            oTNo2();
                        } else {
                            net.one97.paytm.vipcashback.adapter.JQAVH jqavh13 = this.mMerchantCashbackOffersListAdapter;
                            if (jqavh13 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
                                jqavh13 = null;
                            }
                            jqavh13.gbFHS2(true);
                            net.one97.paytm.vipcashback.adapter.JQAVH jqavh14 = this.mMerchantCashbackOffersListAdapter;
                            if (jqavh14 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
                                jqavh14 = null;
                            }
                            net.one97.paytm.vipcashback.adapter.JQAVH jqavh15 = this.mMerchantCashbackOffersListAdapter;
                            if (jqavh15 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
                                jqavh15 = null;
                            }
                            jqavh14.notifyItemInserted(jqavh15.getItemCount() - 1);
                        }
                    } else {
                        oTNo2();
                    }
                } else if (merchantCashbackOffer.getErrors() == null || merchantCashbackOffer.getErrors().size() <= 0) {
                    net.one97.paytm.vipcashback.adapter.JQAVH jqavh16 = this.mMerchantCashbackOffersListAdapter;
                    if (jqavh16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
                        jqavh16 = null;
                    }
                    jqavh16.bzHsCEa();
                    net.one97.paytm.vipcashback.adapter.JQAVH jqavh17 = this.mMerchantCashbackOffersListAdapter;
                    if (jqavh17 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
                        jqavh17 = null;
                    }
                    jqavh17.gOqrBax();
                } else {
                    CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                    p411nc.SFMiYa sFMiYa = merchantCashbackOffer.getErrors().get(0);
                    Intrinsics.checkNotNullExpressionValue(sFMiYa, "get(...)");
                    zECWbFJ(companion.cn2fu(sFMiYa));
                }
            }
            SwipeRefreshLayout swipeRefreshLayout2 = this.swipeRefresh;
            if (swipeRefreshLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
            } else {
                swipeRefreshLayout = swipeRefreshLayout2;
            }
            swipeRefreshLayout.setEnabled(true);
        }
    }

    @Override // net.one97.paytm.vipcashback.fragment.N1vNRFSd, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        N1vNRFSd.Companion companion = N1vNRFSd.INSTANCE;
        Bundle arguments = getArguments();
        companion.aXYSYCVY(arguments != null ? arguments.getBoolean("KEY_IS_FROM_DRAWER") : false);
        Bundle arguments2 = getArguments();
        oXxpXY(arguments2 != null ? arguments2.getBoolean("LOAD_ON_CREATE_DATA") : false);
        Bundle arguments3 = getArguments();
        oBgel(arguments3 != null ? arguments3.getString("OFFER_TAG") : null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(Mp.GU39Hcg.fragment_merchant_cashback, (ViewGroup) null, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        net.one97.paytm.vipcashback.adapter.JQAVH jqavh = this.mMerchantCashbackOffersListAdapter;
        if (jqavh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
            jqavh = null;
        }
        jqavh.fIz14cTt();
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.isGASent) {
            return;
        }
        net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().sendOpenScreenWithDeviceInfo("/cashback-offers/merchant", CommonUtility.eszJ2B0a.bzHsCEa(), getMActivity());
        this.isGASent = true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.rvOffers = (RecyclerView) view.findViewById(Mp.W7Cnq5.rv_offers);
        this.layoutNoData = (LinearLayout) view.findViewById(Mp.W7Cnq5.layoutNoData);
        this.swipeRefresh = (SwipeRefreshLayout) view.findViewById(Mp.W7Cnq5.swipeRefresh);
        this.fakeHeaderView = (RelativeLayout) view.findViewById(Mp.W7Cnq5.fake_header_view);
        this.loader = (LottieAnimationView) view.findViewById(Mp.W7Cnq5.loader);
    }

    public final void rVUZ0kT() {
        net.one97.paytm.vipcashback.adapter.JQAVH jqavh = this.mMerchantCashbackOffersListAdapter;
        if (jqavh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
            jqavh = null;
        }
        jqavh.mK94T(new Function0() { // from class: net.one97.paytm.vipcashback.fragment.VVpVRy
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return U080F.k5jtefQd(this.njNibPNp);
            }
        });
    }

    public final void showProgress() {
        net.one97.paytm.vipcashback.adapter.JQAVH jqavh = this.mMerchantCashbackOffersListAdapter;
        if (jqavh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
            jqavh = null;
        }
        jqavh.nyeBEo();
    }

    public final void ujRx4Hw0(boolean show) {
        RelativeLayout relativeLayout = null;
        if (show) {
            LottieAnimationView lottieAnimationView = this.loader;
            if (lottieAnimationView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loader");
                lottieAnimationView = null;
            }
            net.one97.paytm.common.widgets.MY3jR.aXYSYCVY(lottieAnimationView);
            RecyclerView recyclerView = this.rvOffers;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvOffers");
                recyclerView = null;
            }
            recyclerView.setVisibility(0);
            RelativeLayout relativeLayout2 = this.fakeHeaderView;
            if (relativeLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fakeHeaderView");
            } else {
                relativeLayout = relativeLayout2;
            }
            relativeLayout.setVisibility(8);
            return;
        }
        LottieAnimationView lottieAnimationView2 = this.loader;
        if (lottieAnimationView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loader");
            lottieAnimationView2 = null;
        }
        net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(lottieAnimationView2);
        RecyclerView recyclerView2 = this.rvOffers;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvOffers");
            recyclerView2 = null;
        }
        recyclerView2.setVisibility(4);
        RelativeLayout relativeLayout3 = this.fakeHeaderView;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fakeHeaderView");
        } else {
            relativeLayout = relativeLayout3;
        }
        relativeLayout.setVisibility(8);
    }

    public final void verQq(boolean showLoader, String offersTag, boolean isFreshCall) throws UnsupportedEncodingException {
        Zp.RFQ3AA8 rfq3aa8;
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        View view = getView();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        companion.iQPti((ViewGroup) view);
        Zp.RFQ3AA8 rfq3aa9 = this.myOfferVIPCashbackDataModel;
        net.one97.paytm.vipcashback.adapter.JQAVH jqavh = null;
        SwipeRefreshLayout swipeRefreshLayout = null;
        if (rfq3aa9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myOfferVIPCashbackDataModel");
            rfq3aa8 = null;
        } else {
            rfq3aa8 = rfq3aa9;
        }
        String tag = getTAG();
        Intrinsics.checkNotNullExpressionValue(tag, "<get-TAG>(...)");
        CJRCommonNetworkCall cJRCommonNetworkCallAXYSYCVY = rfq3aa8.aXYSYCVY(this, offersTag, tag, true, isFreshCall);
        if (p497q7.Lx1jI.eGN7m5(getMContext())) {
            if (showLoader) {
                showProgress();
            }
            if (this.swipeRefresh == null) {
                Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
            }
            SwipeRefreshLayout swipeRefreshLayout2 = this.swipeRefresh;
            if (swipeRefreshLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
                swipeRefreshLayout2 = null;
            }
            if (!swipeRefreshLayout2.rjljd6i()) {
                SwipeRefreshLayout swipeRefreshLayout3 = this.swipeRefresh;
                if (swipeRefreshLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
                } else {
                    swipeRefreshLayout = swipeRefreshLayout3;
                }
                swipeRefreshLayout.setEnabled(false);
            }
            cJRCommonNetworkCallAXYSYCVY.performNetworkRequest();
            return;
        }
        zPJpxWz();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        View view2 = getView();
        Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
        companion.yeAakhkZ(contextRequireContext, (ViewGroup) view2, cJRCommonNetworkCallAXYSYCVY);
        net.one97.paytm.vipcashback.adapter.JQAVH jqavh2 = this.mMerchantCashbackOffersListAdapter;
        if (jqavh2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
            jqavh2 = null;
        }
        jqavh2.oFBLnx7(true);
        net.one97.paytm.vipcashback.adapter.JQAVH jqavh3 = this.mMerchantCashbackOffersListAdapter;
        if (jqavh3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
        } else {
            jqavh = jqavh3;
        }
        jqavh.notifyDataSetChanged();
        ujRx4Hw0(true);
    }

    @Override // net.one97.paytm.vipcashback.fragment.N1vNRFSd
    public void wPmIc(boolean showLoader) throws UnsupportedEncodingException {
        if (this.isDataLoaded) {
            return;
        }
        zHXKq7(showLoader);
    }

    public final void wfoNLtWI(Integer requestCode, Intent intent, Bundle toBundle) {
        if (requestCode != null) {
            startActivityForResult(intent, requestCode.intValue(), toBundle);
        } else {
            startActivity(intent, toBundle);
        }
    }

    public final void zHXKq7(boolean showLoader) throws UnsupportedEncodingException {
        ii763sXT(showLoader);
    }

    public final void zPJpxWz() {
        SwipeRefreshLayout swipeRefreshLayout = this.swipeRefresh;
        if (swipeRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
            swipeRefreshLayout = null;
        }
        swipeRefreshLayout.setRefreshing(false);
        net.one97.paytm.vipcashback.adapter.JQAVH jqavh = this.mMerchantCashbackOffersListAdapter;
        if (jqavh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMerchantCashbackOffersListAdapter");
            jqavh = null;
        }
        net.one97.paytm.vipcashback.adapter.AAnYcst.n84TFkA9(jqavh, false, 1, null);
    }
}
