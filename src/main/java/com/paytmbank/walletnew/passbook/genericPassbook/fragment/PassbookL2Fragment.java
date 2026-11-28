package com.paytmbank.walletnew.passbook.genericPassbook.fragment;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.D4KLUvX;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.RNKsLmd;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.appbar.AppBarLayout;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.DztMZac;
import com.paytmbank.walletnew.FgkUs1;
import com.paytmbank.walletnew.HdNpBP;
import com.paytmbank.walletnew.HlXaNTZF;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.J5dnx;
import com.paytmbank.walletnew.JO7H6w;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.LShAu;
import com.paytmbank.walletnew.LiQxZ8;
import com.paytmbank.walletnew.Ncz6mJ;
import com.paytmbank.walletnew.NhWfWlu;
import com.paytmbank.walletnew.Rd6mON;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.UyXz6Ev;
import com.paytmbank.walletnew.VxC6IxVA;
import com.paytmbank.walletnew.XrElQq;
import com.paytmbank.walletnew.YgGxq7;
import com.paytmbank.walletnew.ZwLPSrZ;
import com.paytmbank.walletnew.passbook.beans.CJRSubWallet;
import com.paytmbank.walletnew.passbook.genericPassbook.fragment.PassbookL2Fragment;
import com.paytmbank.walletnew.passbook.transactionDetail.PassbookTransactionDetailsActivity;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.passbook.utility.PassbookType;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import com.paytmbank.walletnew.walletwrapper.WalletRoboTextView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0006J\u000f\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u0006J\u000f\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u0006J\u000f\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0006J\u000f\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0006J\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0019\u001a\u00020\t2\u0012\u0010\u0018\u001a\u000e\u0012\b\u0012\u00060\u0016j\u0002`\u0017\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001f\u0010\u0006J\u000f\u0010 \u001a\u00020\tH\u0002¢\u0006\u0004\b \u0010\u0006J\u000f\u0010!\u001a\u00020\tH\u0002¢\u0006\u0004\b!\u0010\u0006J\u000f\u0010\"\u001a\u00020\tH\u0002¢\u0006\u0004\b\"\u0010\u0006J-\u0010)\u001a\u0004\u0018\u00010\u00072\u0006\u0010$\u001a\u00020#2\b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b)\u0010*J\u0015\u0010-\u001a\u00020\t2\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\t¢\u0006\u0004\b/\u0010\u0006J\r\u00100\u001a\u00020\t¢\u0006\u0004\b0\u0010\u0006J\u0017\u00102\u001a\u00020\t2\u0006\u00101\u001a\u00020\u0007H\u0016¢\u0006\u0004\b2\u0010\u000bJ\u000f\u00103\u001a\u00020\tH\u0016¢\u0006\u0004\b3\u0010\u0006J!\u00108\u001a\u00020\t2\b\u00105\u001a\u0004\u0018\u0001042\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\tH\u0016¢\u0006\u0004\b:\u0010\u0006J\u000f\u0010;\u001a\u00020\tH\u0016¢\u0006\u0004\b;\u0010\u0006J)\u0010@\u001a\u00020\t2\u0006\u0010<\u001a\u0002062\u0006\u0010=\u001a\u0002062\b\u0010?\u001a\u0004\u0018\u00010>H\u0016¢\u0006\u0004\b@\u0010AR\u0016\u0010B\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010E\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010H\u001a\u00020G8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010K\u001a\u00020J8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010M\u001a\u00020J8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010LR\u0016\u0010O\u001a\u00020N8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010Q\u001a\u00020N8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bQ\u0010PR\u0016\u0010R\u001a\u00020N8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010PR\u0016\u0010S\u001a\u00020N8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bS\u0010PR\u0016\u0010U\u001a\u00020T8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010W\u001a\u00020T8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bW\u0010VR\u0016\u00105\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u0010XR\u0016\u0010Z\u001a\u00020Y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010]\u001a\u00020\\8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010_\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010a\u001a\u00020N8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\ba\u0010PR\u0016\u0010c\u001a\u00020b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010f\u001a\u00020e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bf\u0010gR\"\u0010h\u001a\u00020J8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bh\u0010L\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\"\u0010m\u001a\u00020\u00078\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010\u000bR\u0016\u0010r\u001a\u00020J8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\br\u0010LR\u0016\u0010t\u001a\u00020s8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bt\u0010uR\u0016\u0010w\u001a\u00020v8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bw\u0010xR\u0016\u0010z\u001a\u00020y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bz\u0010{R\u0016\u0010|\u001a\u00020J8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b|\u0010LR\u0016\u0010}\u001a\u00020s8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b}\u0010uR\u0016\u0010~\u001a\u00020s8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b~\u0010uR\u0016\u0010\u007f\u001a\u00020N8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u007f\u0010PR&\u0010\u0080\u0001\u001a\u00020\u00078\u0006@\u0006X\u0086.¢\u0006\u0015\n\u0005\b\u0080\u0001\u0010n\u001a\u0005\b\u0081\u0001\u0010p\"\u0005\b\u0082\u0001\u0010\u000bR\u001b\u0010\u0083\u0001\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001a\u0010\u0086\u0001\u001a\u00030\u0085\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001a\u0010\u0088\u0001\u001a\u00030\u0085\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0087\u0001R\u001a\u0010\u0089\u0001\u001a\u00030\u0085\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u0087\u0001R\u0019\u0010\u008a\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u001a\u0010\u008c\u0001\u001a\u00030\u0085\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u0087\u0001R\u001a\u0010\u008d\u0001\u001a\u00030\u0085\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u0087\u0001¨\u0006\u008e\u0001"}, d2 = {"Lcom/paytmbank/walletnew/passbook/genericPassbook/fragment/PassbookL2Fragment;", "Lcom/paytmbank/walletnew/LShAu;", "Lcom/paytmbank/walletnew/Ncz6mJ;", "Lcom/google/android/material/appbar/AppBarLayout$N1vNRFSd;", "Lcom/paytmbank/walletnew/YgGxq7$RFQ3AA8;", "<init>", "()V", "Landroid/view/View;", SFConstants.VIEW, "", "initViews", "(Landroid/view/View;)V", "setToolbar", "setAvailableBalanceOnclick", "setToolbarData", "setFilterView", "setAdapter", "Landroidx/fragment/app/Fragment;", "ctaContainerView", "loadCTAView", "(Landroidx/fragment/app/Fragment;)V", "Lcom/paytmbank/walletnew/DztMZac;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRPaytmBankDataModel;", "resource", "routeSingleSessionTimeOut", "(Lcom/paytmbank/walletnew/DztMZac;)V", "", SFConstants.UPI_LITE_BALANCE, "updateBalance", "(Ljava/lang/String;)V", "hideLoadMore", "showLoadMore", "hideScreenLoader", "showScreenLoader", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lcom/paytmbank/walletnew/NhWfWlu;", "dataModel", "updateData", "(Lcom/paytmbank/walletnew/NhWfWlu;)V", "fetchTransactions", "fetchBalance", "viewId", "onClick", "onLoadMore", "Lcom/google/android/material/appbar/AppBarLayout;", "appBarLayout", "", "verticalOffset", "onOffsetChanged", "(Lcom/google/android/material/appbar/AppBarLayout;I)V", "onStop", "onResume", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "mDataModel", "Lcom/paytmbank/walletnew/NhWfWlu;", "Lcom/paytmbank/walletnew/J5dnx;", "mL2EventHandler", "Lcom/paytmbank/walletnew/J5dnx;", "Lcom/paytmbank/walletnew/HlXaNTZF;", "layoutSlideAnimationUtil", "Lcom/paytmbank/walletnew/HlXaNTZF;", "Landroid/widget/LinearLayout;", "llToolbarBalance", "Landroid/widget/LinearLayout;", "llToolbarHeader", "Landroid/widget/TextView;", "tvWalletBalance", "Landroid/widget/TextView;", "toolbarHeaderTitle", "mFilterTitleTv", "toolbarTitle", "Landroid/widget/ImageView;", "toolbarIcon", "Landroid/widget/ImageView;", "mFilterActiveImv", "Lcom/google/android/material/appbar/AppBarLayout;", "Landroidx/appcompat/widget/Toolbar;", "mToolbar", "Landroidx/appcompat/widget/Toolbar;", "Lcom/paytmbank/walletnew/walletwrapper/WalletRoboTextView;", "mFilterView", "Lcom/paytmbank/walletnew/walletwrapper/WalletRoboTextView;", "mFilterSelectedPosition", "I", "mBalanceTitleText", "Landroid/widget/FrameLayout;", "pbBannerContainer", "Landroid/widget/FrameLayout;", "Landroidx/recyclerview/widget/RecyclerView;", "rvPassbookEntries", "Landroidx/recyclerview/widget/RecyclerView;", "filterLayout", "getFilterLayout", "()Landroid/widget/LinearLayout;", "setFilterLayout", "(Landroid/widget/LinearLayout;)V", "layout_transaction_items", "Landroid/view/View;", "getLayout_transaction_items", "()Landroid/view/View;", "setLayout_transaction_items", "transactionContainer", "Lcom/airbnb/lottie/LottieAnimationView;", "loaderBottom", "Lcom/airbnb/lottie/LottieAnimationView;", "Landroid/widget/RelativeLayout;", "rlNoData", "Landroid/widget/RelativeLayout;", "Landroidx/core/widget/NestedScrollView;", "nsvNoDataLayout", "Landroidx/core/widget/NestedScrollView;", "loader_ll", "wallet_loader", "loaderCenter", "tv_toolbar_total_balance", "mView", "getMView", "setMView", "passbookType", "Ljava/lang/Integer;", "", "isAPIFetchTransaction", "Z", "isAPIFetchBalance", "isSessionTimeOutHandled", "mTotalBalance", "Ljava/lang/String;", "isOnStoppedCalled", "isOnActivityResultCalled", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PassbookL2Fragment extends LShAu implements Ncz6mJ, AppBarLayout.N1vNRFSd, YgGxq7.RFQ3AA8 {
    private AppBarLayout appBarLayout;
    public LinearLayout filterLayout;
    private boolean isAPIFetchBalance;
    private boolean isAPIFetchTransaction;
    private boolean isOnActivityResultCalled;
    private boolean isOnStoppedCalled;
    private boolean isSessionTimeOutHandled;
    private HlXaNTZF layoutSlideAnimationUtil;
    public View layout_transaction_items;
    private LinearLayout llToolbarBalance;
    private LinearLayout llToolbarHeader;
    private LottieAnimationView loaderBottom;
    private LottieAnimationView loaderCenter;
    private LinearLayout loader_ll;
    private TextView mBalanceTitleText;
    private NhWfWlu mDataModel;
    private ImageView mFilterActiveImv;
    private int mFilterSelectedPosition;
    private TextView mFilterTitleTv;
    private WalletRoboTextView mFilterView;
    private J5dnx mL2EventHandler;
    private Toolbar mToolbar;
    private String mTotalBalance = "---";
    public View mView;
    private NestedScrollView nsvNoDataLayout;
    private Integer passbookType;
    private FrameLayout pbBannerContainer;
    private RelativeLayout rlNoData;
    private RecyclerView rvPassbookEntries;
    private TextView toolbarHeaderTitle;
    private ImageView toolbarIcon;
    private TextView toolbarTitle;
    private LinearLayout transactionContainer;
    private TextView tvWalletBalance;
    private TextView tv_toolbar_total_balance;
    private LottieAnimationView wallet_loader;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public MY3jR(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fetchBalance$lambda$12(PassbookL2Fragment passbookL2Fragment, DztMZac dztMZac) {
        CJRSubWallet cJRSubWallet;
        LottieAnimationView lottieAnimationView = null;
        if ((dztMZac != null ? dztMZac.eLbhX59K() : null) == Rd6mON.SUCCESS) {
            if ((dztMZac != null ? (PBNetworkDataModel) dztMZac.eszJ2B0a() : null) instanceof FgkUs1) {
                J5dnx j5dnx = passbookL2Fragment.mL2EventHandler;
                if (j5dnx == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mL2EventHandler");
                    j5dnx = null;
                }
                passbookL2Fragment.updateBalance(String.valueOf(j5dnx.eszJ2B0a(dztMZac, passbookL2Fragment.passbookType)));
                NhWfWlu nhWfWlu = passbookL2Fragment.mDataModel;
                if (nhWfWlu == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDataModel");
                    nhWfWlu = null;
                }
                String strOyaOvpOs = nhWfWlu.oyaOvpOs();
                if (strOyaOvpOs == null || strOyaOvpOs.length() == 0) {
                    TextView textView = passbookL2Fragment.toolbarTitle;
                    if (textView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("toolbarTitle");
                        textView = null;
                    }
                    J5dnx j5dnx2 = passbookL2Fragment.mL2EventHandler;
                    if (j5dnx2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mL2EventHandler");
                        j5dnx2 = null;
                    }
                    textView.setText(j5dnx2.zDWsfFRp(dztMZac, passbookL2Fragment.passbookType));
                }
            } else {
                if ((dztMZac != null ? (PBNetworkDataModel) dztMZac.eszJ2B0a() : null) instanceof CJRSubWallet) {
                    passbookL2Fragment.updateBalance(String.valueOf((dztMZac == null || (cJRSubWallet = (CJRSubWallet) dztMZac.eszJ2B0a()) == null) ? null : Double.valueOf(cJRSubWallet.getMBalance())));
                }
            }
        } else {
            if ((dztMZac != null ? dztMZac.eLbhX59K() : null) == Rd6mON.ERROR) {
                passbookL2Fragment.routeSingleSessionTimeOut(dztMZac);
            }
        }
        LinearLayout linearLayout = passbookL2Fragment.loader_ll;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loader_ll");
            linearLayout = null;
        }
        linearLayout.setVisibility(8);
        LottieAnimationView lottieAnimationView2 = passbookL2Fragment.wallet_loader;
        if (lottieAnimationView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wallet_loader");
        } else {
            lottieAnimationView = lottieAnimationView2;
        }
        passbookL2Fragment.showLoader(lottieAnimationView, Boolean.FALSE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fetchTransactions$lambda$11(PassbookL2Fragment passbookL2Fragment, DztMZac dztMZac) {
        NestedScrollView nestedScrollView = null;
        NestedScrollView nestedScrollView2 = null;
        if ((dztMZac != null ? dztMZac.eLbhX59K() : null) == Rd6mON.SUCCESS) {
            NhWfWlu nhWfWlu = passbookL2Fragment.mDataModel;
            if (nhWfWlu == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDataModel");
                nhWfWlu = null;
            }
            nhWfWlu.mK94T();
            NhWfWlu nhWfWlu2 = passbookL2Fragment.mDataModel;
            if (nhWfWlu2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDataModel");
                nhWfWlu2 = null;
            }
            if (nhWfWlu2.n84TFkA9() == 0) {
                RecyclerView recyclerView = passbookL2Fragment.rvPassbookEntries;
                if (recyclerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rvPassbookEntries");
                    recyclerView = null;
                }
                recyclerView.setVisibility(4);
                RelativeLayout relativeLayout = passbookL2Fragment.rlNoData;
                if (relativeLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rlNoData");
                    relativeLayout = null;
                }
                relativeLayout.setVisibility(0);
                NestedScrollView nestedScrollView3 = passbookL2Fragment.nsvNoDataLayout;
                if (nestedScrollView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nsvNoDataLayout");
                } else {
                    nestedScrollView = nestedScrollView3;
                }
                nestedScrollView.setVisibility(0);
            } else {
                RecyclerView recyclerView2 = passbookL2Fragment.rvPassbookEntries;
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rvPassbookEntries");
                    recyclerView2 = null;
                }
                recyclerView2.setVisibility(0);
                RelativeLayout relativeLayout2 = passbookL2Fragment.rlNoData;
                if (relativeLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rlNoData");
                    relativeLayout2 = null;
                }
                relativeLayout2.setVisibility(4);
                NestedScrollView nestedScrollView4 = passbookL2Fragment.nsvNoDataLayout;
                if (nestedScrollView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nsvNoDataLayout");
                } else {
                    nestedScrollView2 = nestedScrollView4;
                }
                nestedScrollView2.setVisibility(8);
            }
        } else {
            if ((dztMZac != null ? dztMZac.eLbhX59K() : null) == Rd6mON.ERROR) {
                passbookL2Fragment.routeSingleSessionTimeOut(dztMZac);
            }
        }
        passbookL2Fragment.hideScreenLoader();
        passbookL2Fragment.hideLoadMore();
        return Unit.INSTANCE;
    }

    private final void hideLoadMore() {
        LottieAnimationView lottieAnimationView = this.loaderBottom;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loaderBottom");
            lottieAnimationView = null;
        }
        showLoader(lottieAnimationView, Boolean.FALSE);
    }

    private final void hideScreenLoader() {
        LottieAnimationView lottieAnimationView = this.loaderCenter;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loaderCenter");
            lottieAnimationView = null;
        }
        showLoader(lottieAnimationView, Boolean.FALSE);
    }

    private final void initViews(View view) {
        Intent intent;
        FragmentActivity activity = getActivity();
        LinearLayout linearLayout = null;
        this.passbookType = (activity == null || (intent = activity.getIntent()) == null) ? null : Integer.valueOf(intent.getIntExtra(CJRConstants.Passbook_TYPE, Integer.MIN_VALUE));
        AppBarLayout appBarLayout = (AppBarLayout) view.findViewById(IN53Wicu.appbar);
        this.appBarLayout = appBarLayout;
        if (appBarLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
            appBarLayout = null;
        }
        appBarLayout.zDWsfFRp(this);
        this.llToolbarBalance = (LinearLayout) view.findViewById(IN53Wicu.ll_toolbar_balance);
        this.llToolbarHeader = (LinearLayout) view.findViewById(IN53Wicu.ll_toolbar_header);
        this.tvWalletBalance = (TextView) view.findViewById(IN53Wicu.tv_wallet_balance);
        this.mFilterView = (WalletRoboTextView) view.findViewById(IN53Wicu.wallet_filter_text);
        this.mToolbar = (Toolbar) view.findViewById(IN53Wicu.toolbar);
        this.toolbarHeaderTitle = (TextView) view.findViewById(IN53Wicu.toolbar_title);
        this.toolbarTitle = (TextView) view.findViewById(IN53Wicu.toolbar_header_title);
        this.toolbarIcon = (ImageView) view.findViewById(IN53Wicu.logo);
        this.mFilterTitleTv = (TextView) view.findViewById(IN53Wicu.filter_title_tv);
        this.mFilterActiveImv = (ImageView) view.findViewById(IN53Wicu.active_imv);
        this.mBalanceTitleText = (TextView) view.findViewById(IN53Wicu.balanceTitleTv);
        this.pbBannerContainer = (FrameLayout) view.findViewById(IN53Wicu.pbBannerContainer);
        setFilterLayout((LinearLayout) view.findViewById(IN53Wicu.filterLayout));
        this.rvPassbookEntries = (RecyclerView) view.findViewById(IN53Wicu.rvPassbookEntries);
        setLayout_transaction_items(view.findViewById(IN53Wicu.layout_transaction_items));
        this.transactionContainer = (LinearLayout) view.findViewById(IN53Wicu.transactionContainer);
        this.loaderBottom = (LottieAnimationView) view.findViewById(IN53Wicu.loaderBottom);
        this.rlNoData = (RelativeLayout) view.findViewById(IN53Wicu.rlNoData);
        this.nsvNoDataLayout = (NestedScrollView) view.findViewById(IN53Wicu.nsvNoDataLayout);
        this.loader_ll = (LinearLayout) view.findViewById(IN53Wicu.loader_ll);
        this.wallet_loader = (LottieAnimationView) view.findViewById(IN53Wicu.wallet_loader);
        this.loaderCenter = (LottieAnimationView) view.findViewById(IN53Wicu.loaderCenter);
        this.tv_toolbar_total_balance = (TextView) view.findViewById(IN53Wicu.tv_toolbar_total_balance);
        setToolbar();
        Context context = view.getContext();
        LinearLayout linearLayout2 = this.llToolbarBalance;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llToolbarBalance");
            linearLayout2 = null;
        }
        LinearLayout linearLayout3 = this.llToolbarHeader;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llToolbarHeader");
        } else {
            linearLayout = linearLayout3;
        }
        this.layoutSlideAnimationUtil = new HlXaNTZF(context, linearLayout2, linearLayout);
    }

    private final void loadCTAView(Fragment ctaContainerView) {
        if (ctaContainerView == null) {
            return;
        }
        getChildFragmentManager().rtsRj().oyaOvpOs(IN53Wicu.ctaContainerLayout, ctaContainerView).qLLw0g();
    }

    private final void routeSingleSessionTimeOut(DztMZac resource) {
        PBNetworkCustomError pBNetworkCustomError = (PBNetworkCustomError) (resource != null ? resource.aXYSYCVY() : null);
        if (this.isAPIFetchBalance) {
            if ((pBNetworkCustomError == null || pBNetworkCustomError.getStatusCode() != -1) && (((pBNetworkCustomError != null && pBNetworkCustomError.getStatusCode() == 410) || ((pBNetworkCustomError != null && pBNetworkCustomError.getStatusCode() == 401) || (pBNetworkCustomError != null && pBNetworkCustomError.getStatusCode() == 403))) && !this.isSessionTimeOutHandled)) {
                this.isSessionTimeOutHandled = true;
                LiQxZ8.eszJ2B0a.aXYSYCVY(getActivity(), PassbookL2Fragment.class.getSimpleName(), null, pBNetworkCustomError, false, true);
                return;
            }
            if (pBNetworkCustomError == null || pBNetworkCustomError.getStatusCode() != -1) {
                if (pBNetworkCustomError == null || pBNetworkCustomError.getStatusCode() != 410) {
                    if (pBNetworkCustomError == null || pBNetworkCustomError.getStatusCode() != 401) {
                        if (pBNetworkCustomError == null || pBNetworkCustomError.getStatusCode() != 403) {
                            LiQxZ8.eszJ2B0a.eLbhX59K(getActivity(), resource != null ? (PBNetworkCustomError) resource.aXYSYCVY() : null, PassbookL2Fragment.class.getSimpleName());
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (this.isAPIFetchTransaction) {
            if ((pBNetworkCustomError == null || pBNetworkCustomError.getStatusCode() != -1) && (((pBNetworkCustomError != null && pBNetworkCustomError.getStatusCode() == 410) || ((pBNetworkCustomError != null && pBNetworkCustomError.getStatusCode() == 401) || (pBNetworkCustomError != null && pBNetworkCustomError.getStatusCode() == 403))) && !this.isSessionTimeOutHandled)) {
                this.isSessionTimeOutHandled = true;
                LiQxZ8.eszJ2B0a.aXYSYCVY(getActivity(), PassbookL2Fragment.class.getSimpleName(), null, pBNetworkCustomError, false, true);
                return;
            }
            if (pBNetworkCustomError == null || pBNetworkCustomError.getStatusCode() != -1) {
                if (pBNetworkCustomError == null || pBNetworkCustomError.getStatusCode() != 410) {
                    if (pBNetworkCustomError == null || pBNetworkCustomError.getStatusCode() != 401) {
                        if (pBNetworkCustomError == null || pBNetworkCustomError.getStatusCode() != 403) {
                            NhWfWlu nhWfWlu = this.mDataModel;
                            if (nhWfWlu == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mDataModel");
                                nhWfWlu = null;
                            }
                            nhWfWlu.q1ORKN(resource != null ? (PBNetworkCustomError) resource.aXYSYCVY() : null);
                        }
                    }
                }
            }
        }
    }

    private final void setAdapter() {
        RecyclerView recyclerView = this.rvPassbookEntries;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvPassbookEntries");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        NhWfWlu nhWfWlu = this.mDataModel;
        if (nhWfWlu == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDataModel");
            nhWfWlu = null;
        }
        RecyclerView recyclerView3 = this.rvPassbookEntries;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvPassbookEntries");
            recyclerView3 = null;
        }
        RecyclerView.GU39Hcg gU39HcgAXYSYCVY = nhWfWlu.aXYSYCVY(this, recyclerView3);
        RecyclerView recyclerView4 = this.rvPassbookEntries;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvPassbookEntries");
        } else {
            recyclerView2 = recyclerView4;
        }
        recyclerView2.setAdapter(gU39HcgAXYSYCVY);
    }

    private final void setAvailableBalanceOnclick() {
        NhWfWlu nhWfWlu = this.mDataModel;
        TextView textView = null;
        if (nhWfWlu == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDataModel");
            nhWfWlu = null;
        }
        TextView textView2 = this.mBalanceTitleText;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBalanceTitleText");
        } else {
            textView = textView2;
        }
        nhWfWlu.qLLw0g(textView);
    }

    private final void setFilterView() {
        NhWfWlu nhWfWlu = this.mDataModel;
        WalletRoboTextView walletRoboTextView = null;
        if (nhWfWlu == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDataModel");
            nhWfWlu = null;
        }
        if (nhWfWlu.mTWLV() != null) {
            getFilterLayout().setVisibility(0);
        }
        WalletRoboTextView walletRoboTextView2 = this.mFilterView;
        if (walletRoboTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFilterView");
        } else {
            walletRoboTextView = walletRoboTextView2;
        }
        walletRoboTextView.setOnClickListener(new View.OnClickListener() { // from class: c9.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PassbookL2Fragment.setFilterView$lambda$10(this.njNibPNp, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setFilterView$lambda$10(final PassbookL2Fragment passbookL2Fragment, View view) {
        FragmentManager supportFragmentManager;
        Integer num = passbookL2Fragment.passbookType;
        NhWfWlu nhWfWlu = null;
        if (num != null) {
            int iIntValue = num.intValue();
            J5dnx j5dnx = passbookL2Fragment.mL2EventHandler;
            if (j5dnx == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mL2EventHandler");
                j5dnx = null;
            }
            j5dnx.ivfTYNl(iIntValue);
        }
        NhWfWlu nhWfWlu2 = passbookL2Fragment.mDataModel;
        if (nhWfWlu2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDataModel");
        } else {
            nhWfWlu = nhWfWlu2;
        }
        Pair pairRJCQt16 = nhWfWlu.rJCQt16();
        ZwLPSrZ zwLPSrZ = new ZwLPSrZ((String) pairRJCQt16.getFirst(), (ArrayList) pairRJCQt16.getSecond(), passbookL2Fragment.mFilterSelectedPosition);
        FragmentActivity activity = passbookL2Fragment.getActivity();
        if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
            zwLPSrZ.show(supportFragmentManager, zwLPSrZ.getTag());
        }
        zwLPSrZ.wPmIc(new ZwLPSrZ.N1vNRFSd() { // from class: c9.MY3jR
            @Override // com.paytmbank.walletnew.ZwLPSrZ.N1vNRFSd
            public final void a(int i10) {
                PassbookL2Fragment.setFilterView$lambda$10$lambda$9(this.eszJ2B0a, i10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setFilterView$lambda$10$lambda$9(final PassbookL2Fragment passbookL2Fragment, int i10) {
        String string;
        Integer num = passbookL2Fragment.passbookType;
        TextView textView = null;
        if (num != null) {
            int iIntValue = num.intValue();
            J5dnx j5dnx = passbookL2Fragment.mL2EventHandler;
            if (j5dnx == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mL2EventHandler");
                j5dnx = null;
            }
            j5dnx.eLbhX59K(iIntValue);
        }
        passbookL2Fragment.mFilterSelectedPosition = i10;
        NhWfWlu nhWfWlu = passbookL2Fragment.mDataModel;
        if (nhWfWlu == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDataModel");
            nhWfWlu = null;
        }
        nhWfWlu.ivfTYNl(i10, new Runnable() { // from class: c9.W7Cnq5
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.fetchTransactions();
            }
        });
        if (i10 == 0) {
            string = passbookL2Fragment.getString(KOcix7AQ.wallet_passbook_wallet_recent);
        } else {
            String string2 = passbookL2Fragment.getString(KOcix7AQ.wallet_passbook_recently);
            NhWfWlu nhWfWlu2 = passbookL2Fragment.mDataModel;
            if (nhWfWlu2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDataModel");
                nhWfWlu2 = null;
            }
            String[] strArrMTWLV = nhWfWlu2.mTWLV();
            string = string2 + " " + (strArrMTWLV != null ? strArrMTWLV[i10] : null);
        }
        Intrinsics.checkNotNull(string);
        ImageView imageView = passbookL2Fragment.mFilterActiveImv;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFilterActiveImv");
            imageView = null;
        }
        imageView.setVisibility(i10 == 0 ? 8 : 0);
        Context context = passbookL2Fragment.getContext();
        TextView textView2 = passbookL2Fragment.mFilterTitleTv;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFilterTitleTv");
        } else {
            textView = textView2;
        }
        new HdNpBP(context, textView).eszJ2B0a(string);
    }

    private final void setToolbar() {
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        AppCompatActivity appCompatActivity = (AppCompatActivity) activity;
        Toolbar toolbar = this.mToolbar;
        Toolbar toolbar2 = null;
        if (toolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mToolbar");
            toolbar = null;
        }
        appCompatActivity.setSupportActionBar(toolbar);
        Toolbar toolbar3 = this.mToolbar;
        if (toolbar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mToolbar");
            toolbar3 = null;
        }
        toolbar3.setNavigationIcon(VxC6IxVA.pb_wallet_arrow_with_tail_left);
        FragmentActivity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        ActionBar supportActionBar = ((AppCompatActivity) activity2).getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.mK94T(false);
        }
        Toolbar toolbar4 = this.mToolbar;
        if (toolbar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mToolbar");
            toolbar4 = null;
        }
        toolbar4.setNavigationOnClickListener(new View.OnClickListener() { // from class: c9.N1vNRFSd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PassbookL2Fragment.setToolbar$lambda$0(this.njNibPNp, view);
            }
        });
        Toolbar toolbar5 = this.mToolbar;
        if (toolbar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mToolbar");
        } else {
            toolbar2 = toolbar5;
        }
        toolbar2.post(new Runnable() { // from class: c9.XbU7b
            @Override // java.lang.Runnable
            public final void run() {
                PassbookL2Fragment.setToolbar$lambda$2(this.njNibPNp);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setToolbar$lambda$0(PassbookL2Fragment passbookL2Fragment, View view) {
        FragmentActivity activity = passbookL2Fragment.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        ((AppCompatActivity) activity).onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setToolbar$lambda$2(PassbookL2Fragment passbookL2Fragment) {
        View view;
        Object next;
        Toolbar toolbar = passbookL2Fragment.mToolbar;
        if (toolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mToolbar");
            toolbar = null;
        }
        Sequence sequenceAXYSYCVY = D4KLUvX.aXYSYCVY(toolbar);
        if (sequenceAXYSYCVY != null) {
            Iterator it2 = sequenceAXYSYCVY.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!(((View) next) instanceof ImageButton));
            view = (View) next;
        } else {
            view = null;
        }
        ImageButton imageButton = view instanceof ImageButton ? (ImageButton) view : null;
        if (imageButton != null) {
            UyXz6Ev.eszJ2B0a(imageButton, passbookL2Fragment.getString(KOcix7AQ.pb_wallet_accessibility_wallet_landing_back_button_desc), passbookL2Fragment.getString(KOcix7AQ.pb_wallet_accessibility_wallet_landing_back_button_action));
        }
    }

    private final void setToolbarData() {
        TextView textView = this.toolbarTitle;
        NhWfWlu nhWfWlu = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarTitle");
            textView = null;
        }
        NhWfWlu nhWfWlu2 = this.mDataModel;
        if (nhWfWlu2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDataModel");
            nhWfWlu2 = null;
        }
        textView.setText(nhWfWlu2.oyaOvpOs());
        ImageView imageView = this.toolbarIcon;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarIcon");
            imageView = null;
        }
        NhWfWlu nhWfWlu3 = this.mDataModel;
        if (nhWfWlu3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDataModel");
        } else {
            nhWfWlu = nhWfWlu3;
        }
        imageView.setImageDrawable(nhWfWlu.rtsRj());
    }

    private final void showLoadMore() {
        LottieAnimationView lottieAnimationView = this.loaderBottom;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loaderBottom");
            lottieAnimationView = null;
        }
        showLoader(lottieAnimationView, Boolean.TRUE);
    }

    private final void showScreenLoader() {
        LottieAnimationView lottieAnimationView = this.loaderCenter;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loaderCenter");
            lottieAnimationView = null;
        }
        showLoader(lottieAnimationView, Boolean.TRUE);
    }

    private final void updateBalance(String balance) {
        String strELbhX59K = PassbookTransactionDetailsActivity.INSTANCE.eLbhX59K(balance);
        if (strELbhX59K == null) {
            strELbhX59K = "";
        }
        this.mTotalBalance = strELbhX59K;
        J5dnx j5dnx = this.mL2EventHandler;
        TextView textView = null;
        if (j5dnx == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mL2EventHandler");
            j5dnx = null;
        }
        String strAXYSYCVY = j5dnx.aXYSYCVY(this.mTotalBalance);
        this.mTotalBalance = strAXYSYCVY;
        XrElQq xrElQq = XrElQq.rtsRj;
        TextView textView2 = this.tvWalletBalance;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvWalletBalance");
        } else {
            textView = textView2;
        }
        xrElQq.p7HVIC(strAXYSYCVY, textView);
    }

    public final void fetchBalance() {
        this.isAPIFetchBalance = true;
        LinearLayout linearLayout = this.loader_ll;
        NhWfWlu nhWfWlu = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loader_ll");
            linearLayout = null;
        }
        linearLayout.setVisibility(0);
        LottieAnimationView lottieAnimationView = this.wallet_loader;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wallet_loader");
            lottieAnimationView = null;
        }
        showLoader(lottieAnimationView, Boolean.TRUE);
        NhWfWlu nhWfWlu2 = this.mDataModel;
        if (nhWfWlu2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDataModel");
        } else {
            nhWfWlu = nhWfWlu2;
        }
        nhWfWlu.uTIfLNK0().observe(this, new MY3jR(new Function1() { // from class: c9.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PassbookL2Fragment.fetchBalance$lambda$12(this.njNibPNp, (DztMZac) obj);
            }
        }));
    }

    public final void fetchTransactions() {
        this.isAPIFetchTransaction = true;
        Integer num = this.passbookType;
        int value = PassbookType.TOLL.getValue();
        NhWfWlu nhWfWlu = null;
        LinearLayout linearLayout = null;
        if (num == null || num.intValue() != value) {
            LottieAnimationView lottieAnimationView = this.loaderBottom;
            if (lottieAnimationView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loaderBottom");
                lottieAnimationView = null;
            }
            if (!isLoaderShowing(lottieAnimationView)) {
                showScreenLoader();
            }
            NhWfWlu nhWfWlu2 = this.mDataModel;
            if (nhWfWlu2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDataModel");
            } else {
                nhWfWlu = nhWfWlu2;
            }
            nhWfWlu.eszJ2B0a(this.mFilterSelectedPosition).observe(this, new MY3jR(new Function1() { // from class: c9.RFQ3AA8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PassbookL2Fragment.fetchTransactions$lambda$11(this.njNibPNp, (DztMZac) obj);
                }
            }));
            return;
        }
        getFilterLayout().setVisibility(8);
        getLayout_transaction_items().setVisibility(8);
        LinearLayout linearLayout2 = this.transactionContainer;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transactionContainer");
        } else {
            linearLayout = linearLayout2;
        }
        linearLayout.setVisibility(0);
        JO7H6w jO7H6w = new JO7H6w();
        Bundle bundle = new Bundle();
        bundle.putString("wallet card type", getString(KOcix7AQ.wallet_passbook_paytm_toll));
        jO7H6w.setArguments(bundle);
        getChildFragmentManager().rtsRj().oyaOvpOs(IN53Wicu.transactionContainer, jO7H6w).qLLw0g();
    }

    public final LinearLayout getFilterLayout() {
        LinearLayout linearLayout = this.filterLayout;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("filterLayout");
        return null;
    }

    public final View getLayout_transaction_items() {
        View view = this.layout_transaction_items;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("layout_transaction_items");
        return null;
    }

    public final View getMView() {
        View view = this.mView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mView");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if ((requestCode == 3 || requestCode == 1234) && resultCode == -1) {
            fetchBalance();
            fetchTransactions();
        }
    }

    public void onClick(View viewId) {
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        Context context = getContext();
        if (context != null) {
            NhWfWlu nhWfWlu = this.mDataModel;
            if (nhWfWlu == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDataModel");
                nhWfWlu = null;
            }
            nhWfWlu.osx7Pl0E(context, viewId);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        setMView(inflater.inflate(UpCEL.wallet_pass_fragment_passbook_l2, container, false));
        initViews(getMView());
        return getMView();
    }

    @Override // com.paytmbank.walletnew.Ncz6mJ, com.paytmbank.walletnew.YgGxq7.RFQ3AA8
    public void onLoadMore() {
        NhWfWlu nhWfWlu = this.mDataModel;
        if (nhWfWlu == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDataModel");
            nhWfWlu = null;
        }
        if (nhWfWlu.bsO5Vo()) {
            showLoadMore();
            fetchTransactions();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.material.appbar.AppBarLayout.AAnYcst
    public void onOffsetChanged(AppBarLayout appBarLayout, int verticalOffset) {
        if (isAdded()) {
            LinearLayout linearLayout = null;
            TextView textView = null;
            if (verticalOffset == 0 || verticalOffset >= -180) {
                LinearLayout linearLayout2 = this.llToolbarBalance;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("llToolbarBalance");
                    linearLayout2 = null;
                }
                linearLayout2.setVisibility(8);
                LinearLayout linearLayout3 = this.llToolbarHeader;
                if (linearLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("llToolbarHeader");
                    linearLayout3 = null;
                }
                if (linearLayout3.getVisibility() == 8) {
                    HlXaNTZF hlXaNTZF = this.layoutSlideAnimationUtil;
                    if (hlXaNTZF == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("layoutSlideAnimationUtil");
                        hlXaNTZF = null;
                    }
                    hlXaNTZF.eLbhX59K();
                    HlXaNTZF hlXaNTZF2 = this.layoutSlideAnimationUtil;
                    if (hlXaNTZF2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("layoutSlideAnimationUtil");
                        hlXaNTZF2 = null;
                    }
                    hlXaNTZF2.aXYSYCVY();
                    LinearLayout linearLayout4 = this.llToolbarHeader;
                    if (linearLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("llToolbarHeader");
                    } else {
                        linearLayout = linearLayout4;
                    }
                    linearLayout.setVisibility(0);
                    return;
                }
                return;
            }
            LinearLayout linearLayout5 = this.llToolbarHeader;
            if (linearLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llToolbarHeader");
                linearLayout5 = null;
            }
            linearLayout5.setVisibility(8);
            LinearLayout linearLayout6 = this.llToolbarBalance;
            if (linearLayout6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llToolbarBalance");
                linearLayout6 = null;
            }
            if (linearLayout6.getVisibility() == 8) {
                HlXaNTZF hlXaNTZF3 = this.layoutSlideAnimationUtil;
                if (hlXaNTZF3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layoutSlideAnimationUtil");
                    hlXaNTZF3 = null;
                }
                hlXaNTZF3.zDWsfFRp();
                HlXaNTZF hlXaNTZF4 = this.layoutSlideAnimationUtil;
                if (hlXaNTZF4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layoutSlideAnimationUtil");
                    hlXaNTZF4 = null;
                }
                hlXaNTZF4.eszJ2B0a();
                LinearLayout linearLayout7 = this.llToolbarBalance;
                if (linearLayout7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("llToolbarBalance");
                    linearLayout7 = null;
                }
                linearLayout7.setVisibility(0);
                TextView textView2 = this.toolbarHeaderTitle;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbarHeaderTitle");
                    textView2 = null;
                }
                NhWfWlu nhWfWlu = this.mDataModel;
                if (nhWfWlu == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDataModel");
                    nhWfWlu = null;
                }
                textView2.setText(getString(nhWfWlu.uYRSwDm()));
                XrElQq xrElQq = XrElQq.rtsRj;
                String str = "₹ " + this.mTotalBalance;
                TextView textView3 = this.tv_toolbar_total_balance;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tv_toolbar_total_balance");
                } else {
                    textView = textView3;
                }
                xrElQq.p7HVIC(str, textView);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.isOnStoppedCalled && this.isSessionTimeOutHandled) {
            this.isSessionTimeOutHandled = false;
            fetchBalance();
            fetchTransactions();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.isOnStoppedCalled = true;
    }

    public final void setFilterLayout(LinearLayout linearLayout) {
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.filterLayout = linearLayout;
    }

    public final void setLayout_transaction_items(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.layout_transaction_items = view;
    }

    public final void setMView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.mView = view;
    }

    public final void updateData(NhWfWlu dataModel) {
        Intrinsics.checkNotNullParameter(dataModel, "dataModel");
        this.mDataModel = dataModel;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.mL2EventHandler = new J5dnx(contextRequireContext);
        NhWfWlu nhWfWlu = this.mDataModel;
        FrameLayout frameLayout = null;
        if (nhWfWlu == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDataModel");
            nhWfWlu = null;
        }
        Fragment fragmentYxejkub = nhWfWlu.yxejkub();
        if (fragmentYxejkub != null) {
            loadCTAView(fragmentYxejkub);
        }
        setAdapter();
        setFilterView();
        fetchBalance();
        fetchTransactions();
        setToolbarData();
        setAvailableBalanceOnclick();
        NhWfWlu nhWfWlu2 = this.mDataModel;
        if (nhWfWlu2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDataModel");
            nhWfWlu2 = null;
        }
        nhWfWlu2.eLbhX59K();
        NhWfWlu nhWfWlu3 = this.mDataModel;
        if (nhWfWlu3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDataModel");
            nhWfWlu3 = null;
        }
        nhWfWlu3.c1pvtY();
        NhWfWlu nhWfWlu4 = this.mDataModel;
        if (nhWfWlu4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDataModel");
            nhWfWlu4 = null;
        }
        nhWfWlu4.eImdmIyv();
        NhWfWlu nhWfWlu5 = this.mDataModel;
        if (nhWfWlu5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDataModel");
            nhWfWlu5 = null;
        }
        FrameLayout frameLayout2 = this.pbBannerContainer;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pbBannerContainer");
        } else {
            frameLayout = frameLayout2;
        }
        nhWfWlu5.zPJpxWz(frameLayout);
    }
}
