package p592tc;

import Mp.GU39Hcg;
import Mp.XbU7b;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.RNKsLmd;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.utility.imagelib.VVpVRy;
import com.paytmbank.walletnew.utilitycommon.GAConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.coins.viewmodel.PaytmCoinsViewModel;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.vipcashback.helper.HicDZW;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;
import p562sd.W7Cnq5;
import p653vc.N1vNRFSd;
import p682wc.LNd998w;
import p682wc.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\tJ\u001f\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0004J\u0019\u0010\u001b\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010!\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b!\u0010\"J!\u0010#\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b%\u0010\tJ\u000f\u0010&\u001a\u00020\u0007H\u0001¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\u0007H\u0001¢\u0006\u0004\b'\u0010\u0004J\u0017\u0010(\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b(\u0010\tJ\u0017\u0010)\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b)\u0010\tJ\u000f\u0010*\u001a\u00020\u0007H\u0001¢\u0006\u0004\b*\u0010\u0004J\u001f\u0010+\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\rH\u0001¢\u0006\u0004\b+\u0010\u0014J\u000f\u0010,\u001a\u00020\u0007H\u0001¢\u0006\u0004\b,\u0010\u0004J\u000f\u0010-\u001a\u00020\u0007H\u0001¢\u0006\u0004\b-\u0010\u0004J\u000f\u0010.\u001a\u00020\u0007H\u0001¢\u0006\u0004\b.\u0010\u0004J\u000f\u0010/\u001a\u00020\u0007H\u0001¢\u0006\u0004\b/\u0010\u0004J\u0019\u00101\u001a\u00020\u00072\b\u00100\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b1\u0010\tJ\u0019\u00103\u001a\u0002022\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0007H\u0016¢\u0006\u0004\b5\u0010\u0004J)\u0010;\u001a\u00020\u00072\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u0002062\b\u0010:\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\b;\u0010<R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010D\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010H\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010L\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010P\u001a\u00020M8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010R\u001a\u00020M8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bQ\u0010OR\u0016\u0010T\u001a\u00020M8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bS\u0010OR\u0016\u0010V\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010GR\u0016\u0010Z\u001a\u00020W8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010]\u001a\u00020\u00058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b[\u0010\\¨\u0006^"}, d2 = {"Ltc/JQAVH;", "Lsd/W7Cnq5;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "Landroid/view/View;", SFConstants.VIEW, "", "kNsovV", "(Landroid/view/View;)V", "nZA6mbkU", "ncaY0ovd", "aDAs2Wj", "", "gPR8wSDL", "()Ljava/lang/String;", "dtqdTx", "l67YuttP", SFMiYa.KEY_CONTACT_IMAGEURL, "oTNo2", "(Landroid/view/View;Ljava/lang/String;)V", "iQdQxA", "ujRx4Hw0", "egPsQi", "wfoNLtWI", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "zHXKq7", "verQq", "xUx1Ru", "bbm3Ae8Q", "xdu68", "rVUZ0kT", "bPMWP", "awwDYus", "sxFvHXY", "eKMa02P", "kizXFy", "v", "onClick", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onDestroyView", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lvc/N1vNRFSd;", "njNibPNp", "Lvc/N1vNRFSd;", "loyaltyModel", "Lnet/one97/paytm/coins/viewmodel/PaytmCoinsViewModel;", "vo5p9AUA", "Lnet/one97/paytm/coins/viewmodel/PaytmCoinsViewModel;", "viewModel", "Landroidx/appcompat/widget/AppCompatImageView;", "gmzPK", "Landroidx/appcompat/widget/AppCompatImageView;", "dismissSheet", "Landroidx/appcompat/widget/AppCompatButton;", "zYD7SXW6", "Landroidx/appcompat/widget/AppCompatButton;", "acbTransactionActionButton", "Landroidx/appcompat/widget/AppCompatTextView;", "xINpNt2d", "Landroidx/appcompat/widget/AppCompatTextView;", "tvTransactionPoints", "fdmP9GD", "tvTransactionDetails", "vskcqLTQ", "tvTransactionExtraInfo", "pz7TsV", "acivTransactionIcon", "Landroidx/constraintlayout/widget/ConstraintLayout;", "dNE3s", "Landroidx/constraintlayout/widget/ConstraintLayout;", "clViewDetails", "i2VlO", "Landroid/view/View;", "bottomSpacer", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JQAVH extends W7Cnq5 implements View.OnClickListener {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public ConstraintLayout clViewDetails;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public AppCompatTextView tvTransactionDetails;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public AppCompatImageView dismissSheet;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public View bottomSpacer;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public N1vNRFSd loyaltyModel;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public AppCompatImageView acivTransactionIcon;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public PaytmCoinsViewModel viewModel;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public AppCompatTextView tvTransactionExtraInfo;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public AppCompatTextView tvTransactionPoints;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public AppCompatButton acbTransactionActionButton;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public AAnYcst(Function1 function) {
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends BottomSheetBehavior.W7Cnq5 {
        public final /* synthetic */ BottomSheetBehavior eszJ2B0a;

        public MY3jR(BottomSheetBehavior bottomSheetBehavior) {
            this.eszJ2B0a = bottomSheetBehavior;
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onSlide(View bottomSheet, float f10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onStateChanged(View bottomSheet, int i10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            if (i10 == 1) {
                this.eszJ2B0a.setState(3);
            }
        }
    }

    public static final Unit b2Rm3GCi(JQAVH jqavh, NetworkCustomError networkCustomError) {
        if (networkCustomError.getStatusCode() == 410 || networkCustomError.getStatusCode() == 401 || networkCustomError.getStatusCode() == 403) {
            HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
            FragmentActivity activity = jqavh.getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            hicDZWELbhX59K.showSessionTimeOutAlert((AppCompatActivity) activity, null, null, new NetworkCustomError(), false, true);
        } else {
            jqavh.iQdQxA();
            jqavh.ujRx4Hw0();
        }
        return Unit.INSTANCE;
    }

    public static final void cHqesYC(JQAVH jqavh, View view) {
        net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().checkDeepLinking(jqavh.getContext(), Tp.N1vNRFSd.eszJ2B0a.baBvqf());
    }

    public static final void eLTtT(JQAVH jqavh, View view) {
        net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().checkDeepLinking(jqavh.getContext(), jqavh.getString(Mp.HicDZW.coin_gv_paytm_passbook_deeplink));
    }

    public static final void eYV4OT(JQAVH jqavh, View view) {
        jqavh.wfoNLtWI();
    }

    public static final void ii763sXT(JQAVH jqavh, View view) {
        net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().checkDeepLinking(jqavh.getContext(), Tp.N1vNRFSd.eszJ2B0a.pXVfQS());
    }

    public static final void k5jtefQd(JQAVH jqavh, View view) {
        jqavh.wfoNLtWI();
    }

    public static final Unit nixfT0(JQAVH jqavh, View view, CJROrderSummary cJROrderSummary) {
        Map<String, String> rechargeConfiguration;
        String str = null;
        ArrayList<CJROrderedCart> orderedCartList = cJROrderSummary != null ? cJROrderSummary.getOrderedCartList() : null;
        if (orderedCartList == null || orderedCartList.size() <= 0) {
            jqavh.iQdQxA();
            jqavh.ujRx4Hw0();
            return Unit.INSTANCE;
        }
        CJROrderedCart cJROrderedCart = orderedCartList.get(0);
        CJROrderSummaryProductDetail productDetail = cJROrderedCart != null ? cJROrderedCart.getProductDetail() : null;
        if (productDetail == null) {
            jqavh.ujRx4Hw0();
        } else {
            String name = productDetail.getName();
            if (name != null) {
                ((AppCompatTextView) view.findViewById(Mp.W7Cnq5.actvTransactionTitle)).setText(name);
            }
            String imageUrl = productDetail.getImageUrl();
            if (imageUrl == null || imageUrl.length() == 0) {
                imageUrl = Tp.N1vNRFSd.eszJ2B0a.dhljW();
            }
            Context context = jqavh.getContext();
            if (context != null) {
                VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(context), imageUrl, null, 2, null);
                int i10 = XbU7b.voucher_deal_placeholder;
                VVpVRy.MY3jR.C1237MY3jR c1237MY3jROZ7qYn = c1237MY3jRU4hrVG5i.aB0u11(Integer.valueOf(i10)).zPJpxWz(Integer.valueOf(i10)).oZ7qYn();
                AppCompatImageView appCompatImageView = jqavh.acivTransactionIcon;
                if (appCompatImageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("acivTransactionIcon");
                    appCompatImageView = null;
                }
                VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jROZ7qYn, appCompatImageView, null, 2, null);
            }
        }
        if (cJROrderedCart != null && (rechargeConfiguration = cJROrderedCart.getRechargeConfiguration()) != null) {
            str = rechargeConfiguration.get("pointsOrderSummary");
        }
        if (Intrinsics.areEqual(str, GAConstants.GV)) {
            jqavh.egPsQi();
        } else {
            jqavh.iQdQxA();
        }
        return Unit.INSTANCE;
    }

    public static final void y2LsG(JQAVH jqavh, View view) {
        jqavh.wfoNLtWI();
    }

    public static final void zqnm7T(DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        FrameLayout frameLayout = (FrameLayout) ((BottomSheetDialog) dialogInterface).findViewById(g13xi.W7Cnq5.design_bottom_sheet);
        Intrinsics.checkNotNull(frameLayout);
        BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
        bottomSheetBehaviorFrom.setState(3);
        bottomSheetBehaviorFrom.addBottomSheetCallback(new MY3jR(bottomSheetBehaviorFrom));
    }

    public final void aDAs2Wj() {
        String accountingAmount;
        try {
            AppCompatTextView appCompatTextView = this.tvTransactionPoints;
            if (appCompatTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTransactionPoints");
                appCompatTextView = null;
            }
            int i10 = Mp.HicDZW.coins_closing_balance_points;
            N1vNRFSd n1vNRFSd = this.loyaltyModel;
            if (n1vNRFSd == null || (accountingAmount = n1vNRFSd.getAccountingAmount()) == null) {
                accountingAmount = "0";
            }
            appCompatTextView.setText(getString(i10, LNd998w.eszJ2B0a(Double.parseDouble(accountingAmount))));
        } catch (NumberFormatException unused) {
            AppCompatTextView appCompatTextView2 = this.tvTransactionPoints;
            if (appCompatTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTransactionPoints");
                appCompatTextView2 = null;
            }
            int i11 = Mp.HicDZW.coins_closing_balance_points;
            N1vNRFSd n1vNRFSd2 = this.loyaltyModel;
            appCompatTextView2.setText(getString(i11, n1vNRFSd2 != null ? n1vNRFSd2.getAccountingAmount() : null));
        }
    }

    public final void awwDYus() {
        AppCompatButton appCompatButton = this.acbTransactionActionButton;
        View view = null;
        if (appCompatButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("acbTransactionActionButton");
            appCompatButton = null;
        }
        appCompatButton.setVisibility(8);
        AppCompatTextView appCompatTextView = this.tvTransactionDetails;
        if (appCompatTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTransactionDetails");
            appCompatTextView = null;
        }
        appCompatTextView.setText(getString(Mp.HicDZW.expired_label));
        AppCompatTextView appCompatTextView2 = this.tvTransactionPoints;
        if (appCompatTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTransactionPoints");
            appCompatTextView2 = null;
        }
        AppCompatTextView appCompatTextView3 = this.tvTransactionPoints;
        if (appCompatTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTransactionPoints");
            appCompatTextView3 = null;
        }
        appCompatTextView2.setText("- " + ((Object) appCompatTextView3.getText()));
        String strF4bPf = Tp.N1vNRFSd.eszJ2B0a.f4bPf();
        if (strF4bPf != null && strF4bPf.length() != 0) {
            AppCompatTextView appCompatTextView4 = this.tvTransactionExtraInfo;
            if (appCompatTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTransactionExtraInfo");
                appCompatTextView4 = null;
            }
            appCompatTextView4.setVisibility(0);
            AppCompatTextView appCompatTextView5 = this.tvTransactionExtraInfo;
            if (appCompatTextView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTransactionExtraInfo");
                appCompatTextView5 = null;
            }
            appCompatTextView5.setText(strF4bPf);
        }
        ConstraintLayout constraintLayout = this.clViewDetails;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clViewDetails");
            constraintLayout = null;
        }
        constraintLayout.setVisibility(8);
        View view2 = this.bottomSpacer;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSpacer");
        } else {
            view = view2;
        }
        view.setVisibility(0);
    }

    public final void bPMWP(View view, String imageUrl) {
        p653vc.LNd998w extendInfo;
        String merchantTransId;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        ConstraintLayout constraintLayout = this.clViewDetails;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clViewDetails");
            constraintLayout = null;
        }
        constraintLayout.setVisibility(0);
        View view2 = this.bottomSpacer;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSpacer");
            view2 = null;
        }
        view2.setVisibility(8);
        AppCompatTextView appCompatTextView = this.tvTransactionExtraInfo;
        if (appCompatTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTransactionExtraInfo");
            appCompatTextView = null;
        }
        appCompatTextView.setVisibility(8);
        AppCompatButton appCompatButton = this.acbTransactionActionButton;
        if (appCompatButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("acbTransactionActionButton");
            appCompatButton = null;
        }
        appCompatButton.setVisibility(8);
        AppCompatTextView appCompatTextView2 = this.tvTransactionDetails;
        if (appCompatTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTransactionDetails");
            appCompatTextView2 = null;
        }
        appCompatTextView2.setText(getString(Mp.HicDZW.redeemded));
        AppCompatTextView appCompatTextView3 = this.tvTransactionPoints;
        if (appCompatTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTransactionPoints");
            appCompatTextView3 = null;
        }
        AppCompatTextView appCompatTextView4 = this.tvTransactionPoints;
        if (appCompatTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTransactionPoints");
            appCompatTextView4 = null;
        }
        appCompatTextView3.setText("- " + ((Object) appCompatTextView4.getText()));
        ((AppCompatTextView) view.findViewById(Mp.W7Cnq5.actvTransactionDetailsCTA)).setVisibility(8);
        ((AppCompatTextView) view.findViewById(Mp.W7Cnq5.actvTransactionSubtitle)).setVisibility(0);
        ((AppCompatTextView) view.findViewById(Mp.W7Cnq5.actvTransactionTitle)).setVisibility(0);
        N1vNRFSd n1vNRFSd = this.loyaltyModel;
        if (n1vNRFSd == null || (extendInfo = n1vNRFSd.getExtendInfo()) == null || (merchantTransId = extendInfo.getMerchantTransId()) == null || merchantTransId.length() <= 0) {
            iQdQxA();
            ujRx4Hw0();
        } else {
            PaytmCoinsViewModel paytmCoinsViewModel = this.viewModel;
            if (paytmCoinsViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paytmCoinsViewModel = null;
            }
            paytmCoinsViewModel.hOufK(merchantTransId);
        }
        Context context = getContext();
        if (context != null) {
            VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(context), imageUrl, null, 2, null);
            int i10 = XbU7b.voucher_deal_placeholder;
            VVpVRy.MY3jR.C1237MY3jR c1237MY3jROZ7qYn = c1237MY3jRU4hrVG5i.aB0u11(Integer.valueOf(i10)).zPJpxWz(Integer.valueOf(i10)).oZ7qYn();
            AppCompatImageView appCompatImageView = this.acivTransactionIcon;
            if (appCompatImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("acivTransactionIcon");
                appCompatImageView = null;
            }
            VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jROZ7qYn, appCompatImageView, null, 2, null);
        }
    }

    public final void bbm3Ae8Q(final View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        PaytmCoinsViewModel paytmCoinsViewModel = this.viewModel;
        if (paytmCoinsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paytmCoinsViewModel = null;
        }
        paytmCoinsViewModel.getRedeemOrderSummary().observe(this, new AAnYcst(new Function1() { // from class: tc.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return JQAVH.nixfT0(this.njNibPNp, view, (CJROrderSummary) obj);
            }
        }));
    }

    public final void dtqdTx() {
        p653vc.LNd998w extendInfo;
        p653vc.LNd998w extendInfo2;
        p653vc.LNd998w extendInfo3;
        p653vc.LNd998w extendInfo4;
        N1vNRFSd n1vNRFSd = this.loyaltyModel;
        String offerName = null;
        String merchantName = (n1vNRFSd == null || (extendInfo4 = n1vNRFSd.getExtendInfo()) == null) ? null : extendInfo4.getMerchantName();
        if (merchantName != null && merchantName.length() != 0) {
            AppCompatTextView appCompatTextView = this.tvTransactionDetails;
            if (appCompatTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTransactionDetails");
                appCompatTextView = null;
            }
            int i10 = Mp.HicDZW.coins_points_received;
            N1vNRFSd n1vNRFSd2 = this.loyaltyModel;
            if (n1vNRFSd2 != null && (extendInfo3 = n1vNRFSd2.getExtendInfo()) != null) {
                offerName = extendInfo3.getMerchantName();
            }
            appCompatTextView.setText(getString(i10, offerName));
            return;
        }
        N1vNRFSd n1vNRFSd3 = this.loyaltyModel;
        String offerName2 = (n1vNRFSd3 == null || (extendInfo2 = n1vNRFSd3.getExtendInfo()) == null) ? null : extendInfo2.getOfferName();
        if (offerName2 == null || offerName2.length() == 0) {
            return;
        }
        AppCompatTextView appCompatTextView2 = this.tvTransactionDetails;
        if (appCompatTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTransactionDetails");
            appCompatTextView2 = null;
        }
        int i11 = Mp.HicDZW.coins_points_received;
        N1vNRFSd n1vNRFSd4 = this.loyaltyModel;
        if (n1vNRFSd4 != null && (extendInfo = n1vNRFSd4.getExtendInfo()) != null) {
            offerName = extendInfo.getOfferName();
        }
        appCompatTextView2.setText(getString(i11, offerName));
    }

    public final void eKMa02P() {
        AppCompatTextView appCompatTextView = this.tvTransactionPoints;
        AppCompatButton appCompatButton = null;
        if (appCompatTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTransactionPoints");
            appCompatTextView = null;
        }
        AppCompatTextView appCompatTextView2 = this.tvTransactionPoints;
        if (appCompatTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTransactionPoints");
            appCompatTextView2 = null;
        }
        appCompatTextView.setText("- " + ((Object) appCompatTextView2.getText()));
        AppCompatTextView appCompatTextView3 = this.tvTransactionDetails;
        if (appCompatTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTransactionDetails");
            appCompatTextView3 = null;
        }
        appCompatTextView3.setText(getString(Mp.HicDZW.coins_debit_account_type));
        AppCompatTextView appCompatTextView4 = this.tvTransactionExtraInfo;
        if (appCompatTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTransactionExtraInfo");
            appCompatTextView4 = null;
        }
        appCompatTextView4.setVisibility(8);
        ConstraintLayout constraintLayout = this.clViewDetails;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clViewDetails");
            constraintLayout = null;
        }
        constraintLayout.setVisibility(8);
        View view = this.bottomSpacer;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSpacer");
            view = null;
        }
        view.setVisibility(0);
        AppCompatButton appCompatButton2 = this.acbTransactionActionButton;
        if (appCompatButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("acbTransactionActionButton");
        } else {
            appCompatButton = appCompatButton2;
        }
        appCompatButton.setVisibility(8);
    }

    public final void egPsQi() {
        ConstraintLayout constraintLayout = this.clViewDetails;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clViewDetails");
            constraintLayout = null;
        }
        constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: tc.HicDZW
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                JQAVH.eLTtT(this.njNibPNp, view);
            }
        });
    }

    public final String gPR8wSDL() {
        p653vc.LNd998w extendInfo;
        String offerIconImage;
        N1vNRFSd n1vNRFSd = this.loyaltyModel;
        String string = "";
        if (n1vNRFSd != null && (extendInfo = n1vNRFSd.getExtendInfo()) != null && (offerIconImage = extendInfo.getOfferIconImage()) != null && URLUtil.isValidUrl(offerIconImage)) {
            string = StringsKt.trim((CharSequence) offerIconImage).toString();
        }
        return string.length() == 0 ? Tp.N1vNRFSd.eszJ2B0a.dhljW() : string;
    }

    public final void iQdQxA() {
        ConstraintLayout constraintLayout = this.clViewDetails;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clViewDetails");
            constraintLayout = null;
        }
        constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: tc.XbU7b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                JQAVH.ii763sXT(this.njNibPNp, view);
            }
        });
    }

    public final void kNsovV(View view) {
        nZA6mbkU();
        ncaY0ovd(view);
        aDAs2Wj();
        String strGPR8wSDL = gPR8wSDL();
        dtqdTx();
        l67YuttP(view);
        oTNo2(view, strGPR8wSDL);
    }

    public final void kizXFy() {
        AppCompatTextView appCompatTextView = this.tvTransactionPoints;
        AppCompatButton appCompatButton = null;
        if (appCompatTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTransactionPoints");
            appCompatTextView = null;
        }
        AppCompatTextView appCompatTextView2 = this.tvTransactionPoints;
        if (appCompatTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTransactionPoints");
            appCompatTextView2 = null;
        }
        appCompatTextView.setText("+ " + ((Object) appCompatTextView2.getText()));
        AppCompatTextView appCompatTextView3 = this.tvTransactionDetails;
        if (appCompatTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTransactionDetails");
            appCompatTextView3 = null;
        }
        CharSequence text = appCompatTextView3.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        if (text.length() == 0) {
            AppCompatTextView appCompatTextView4 = this.tvTransactionDetails;
            if (appCompatTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTransactionDetails");
                appCompatTextView4 = null;
            }
            appCompatTextView4.setText(getString(Mp.HicDZW.coins_credit_account_type));
        }
        AppCompatTextView appCompatTextView5 = this.tvTransactionExtraInfo;
        if (appCompatTextView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTransactionExtraInfo");
            appCompatTextView5 = null;
        }
        appCompatTextView5.setText(getString(Mp.HicDZW.coins_pts_credited_on));
        ConstraintLayout constraintLayout = this.clViewDetails;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clViewDetails");
            constraintLayout = null;
        }
        constraintLayout.setVisibility(8);
        View view = this.bottomSpacer;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSpacer");
            view = null;
        }
        view.setVisibility(0);
        AppCompatButton appCompatButton2 = this.acbTransactionActionButton;
        if (appCompatButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("acbTransactionActionButton");
        } else {
            appCompatButton = appCompatButton2;
        }
        appCompatButton.setVisibility(8);
    }

    public final void l67YuttP(View view) {
        String accountingTimestamp;
        N1vNRFSd n1vNRFSd = this.loyaltyModel;
        if (n1vNRFSd == null || (accountingTimestamp = n1vNRFSd.getAccountingTimestamp()) == null) {
            return;
        }
        ((AppCompatTextView) view.findViewById(Mp.W7Cnq5.tvTransactionDate)).setText(RFQ3AA8.eszJ2B0a.eszJ2B0a(accountingTimestamp, "yyyy-MM-dd HH:mm:ss", SDKConstants.PAYMENT_SUCCESS_TIME_FORMAT_WITH_YEAR));
    }

    public final void nZA6mbkU() {
        N1vNRFSd n1vNRFSd;
        p653vc.LNd998w extendInfo;
        String txnId;
        N1vNRFSd n1vNRFSd2;
        p653vc.LNd998w extendInfo2;
        String streamSource;
        N1vNRFSd n1vNRFSd3;
        p653vc.LNd998w extendInfo3;
        String txnDate;
        p653vc.LNd998w extendInfo4;
        View view = null;
        if (!TextUtils.isEmpty(Tp.N1vNRFSd.eszJ2B0a.oFBLnx7()) && (n1vNRFSd = this.loyaltyModel) != null && (extendInfo = n1vNRFSd.getExtendInfo()) != null && (txnId = extendInfo.getTxnId()) != null && txnId.length() > 0 && (n1vNRFSd2 = this.loyaltyModel) != null && (extendInfo2 = n1vNRFSd2.getExtendInfo()) != null && (streamSource = extendInfo2.getStreamSource()) != null && streamSource.length() > 0 && (n1vNRFSd3 = this.loyaltyModel) != null && (extendInfo3 = n1vNRFSd3.getExtendInfo()) != null && (txnDate = extendInfo3.getTxnDate()) != null && txnDate.length() > 0) {
            N1vNRFSd n1vNRFSd4 = this.loyaltyModel;
            if (Intrinsics.areEqual("UPI", (n1vNRFSd4 == null || (extendInfo4 = n1vNRFSd4.getExtendInfo()) == null) ? null : extendInfo4.getStreamSource())) {
                ConstraintLayout constraintLayout = this.clViewDetails;
                if (constraintLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clViewDetails");
                    constraintLayout = null;
                }
                constraintLayout.setVisibility(0);
                View view2 = this.bottomSpacer;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomSpacer");
                } else {
                    view = view2;
                }
                view.setVisibility(8);
                return;
            }
        }
        ConstraintLayout constraintLayout2 = this.clViewDetails;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clViewDetails");
            constraintLayout2 = null;
        }
        constraintLayout2.setVisibility(8);
        View view3 = this.bottomSpacer;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSpacer");
        } else {
            view = view3;
        }
        view.setVisibility(0);
    }

    public final void ncaY0ovd(View view) {
        Context context = getContext();
        if (context != null) {
            VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(context), "https://assetscdn.paytm.com/images/promo-engine/prod/promo_seller_panel_uploads/Cashback%20points%20icon.png", null, 2, null), (ImageView) view.findViewById(Mp.W7Cnq5.acivCoinImage), null, 2, null);
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(Mp.W7Cnq5.clTransactionDetails);
        Context context2 = getContext();
        constraintLayout.setBackground(context2 != null ? CommonMethods.eszJ2B0a.oqgjooY(context2, Mp.LNd998w.color_F5F9FE, 20.0f, 20.0f) : null);
        AppCompatButton appCompatButton = this.acbTransactionActionButton;
        if (appCompatButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("acbTransactionActionButton");
            appCompatButton = null;
        }
        Context context3 = getContext();
        appCompatButton.setBackground(context3 != null ? CommonMethods.eszJ2B0a.oqgjooY(context3, Mp.LNd998w.color_00B8F5, 20.0f, 20.0f) : null);
        ConstraintLayout constraintLayout2 = this.clViewDetails;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clViewDetails");
            constraintLayout2 = null;
        }
        Context context4 = getContext();
        constraintLayout2.setBackground(context4 != null ? CommonMethods.Companion.dhljW(CommonMethods.eszJ2B0a, context4, Mp.LNd998w.white, 0, 20.0f, 20.0f, 20.0f, 20.0f, 3, Mp.LNd998w.color_EEEEEE, 4, null) : null);
    }

    public final void oTNo2(View view, String imageUrl) {
        N1vNRFSd n1vNRFSd = this.loyaltyModel;
        if (Intrinsics.areEqual("REWARD", n1vNRFSd != null ? n1vNRFSd.getTransactionType() : null)) {
            xdu68(view);
            return;
        }
        N1vNRFSd n1vNRFSd2 = this.loyaltyModel;
        if (Intrinsics.areEqual("REFUND", n1vNRFSd2 != null ? n1vNRFSd2.getTransactionType() : null)) {
            rVUZ0kT();
            return;
        }
        N1vNRFSd n1vNRFSd3 = this.loyaltyModel;
        if (Intrinsics.areEqual("PAY", n1vNRFSd3 != null ? n1vNRFSd3.getTransactionType() : null)) {
            bPMWP(view, imageUrl);
            return;
        }
        N1vNRFSd n1vNRFSd4 = this.loyaltyModel;
        if (Intrinsics.areEqual("EXPIRY", n1vNRFSd4 != null ? n1vNRFSd4.getTransactionType() : null)) {
            awwDYus();
            return;
        }
        N1vNRFSd n1vNRFSd5 = this.loyaltyModel;
        if (Intrinsics.areEqual("PENDING", n1vNRFSd5 != null ? n1vNRFSd5.getTransactionType() : null)) {
            sxFvHXY();
            return;
        }
        N1vNRFSd n1vNRFSd6 = this.loyaltyModel;
        if (Intrinsics.areEqual(SFMiYa.DEBIT_UPI, n1vNRFSd6 != null ? n1vNRFSd6.getAccountingType() : null)) {
            eKMa02P();
            return;
        }
        N1vNRFSd n1vNRFSd7 = this.loyaltyModel;
        if (Intrinsics.areEqual("CREDIT", n1vNRFSd7 != null ? n1vNRFSd7.getAccountingType() : null)) {
            kizXFy();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        p653vc.LNd998w extendInfo;
        String merchantTransId;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 3) {
            if (resultCode != -1) {
                if (resultCode != 0) {
                    return;
                }
                dismiss();
                return;
            }
            N1vNRFSd n1vNRFSd = this.loyaltyModel;
            if (n1vNRFSd == null || (extendInfo = n1vNRFSd.getExtendInfo()) == null || (merchantTransId = extendInfo.getMerchantTransId()) == null) {
                return;
            }
            if (merchantTransId.length() <= 0) {
                iQdQxA();
                ujRx4Hw0();
                return;
            }
            PaytmCoinsViewModel paytmCoinsViewModel = this.viewModel;
            if (paytmCoinsViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paytmCoinsViewModel = null;
            }
            paytmCoinsViewModel.hOufK(merchantTransId);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        Integer numValueOf = v10 != null ? Integer.valueOf(v10.getId()) : null;
        int i10 = Mp.W7Cnq5.dismissSheet;
        if (numValueOf != null && numValueOf.intValue() == i10) {
            dismiss();
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(0, Mp.JQAVH.referral_bottom_sheet_theme);
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        this.viewModel = (PaytmCoinsViewModel) net.one97.paytm.referral.utility.RFQ3AA8.eLbhX59K((AppCompatActivity) activity, PaytmCoinsViewModel.class);
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        net.one97.paytm.vipcashback.utils.LNd998w lNd998w = net.one97.paytm.vipcashback.utils.LNd998w.eszJ2B0a;
        lNd998w.osx7Pl0E(requireActivity().getCurrentFocus());
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        lNd998w.eLbhX59K(bottomSheetDialog);
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: tc.RFQ3AA8
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                JQAVH.zqnm7T(dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateView(inflater, container, savedInstanceState);
        return inflater.inflate(GU39Hcg.bottomsheet_transaction_details, container, false);
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        PaytmCoinsViewModel paytmCoinsViewModel = this.viewModel;
        if (paytmCoinsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paytmCoinsViewModel = null;
        }
        paytmCoinsViewModel.zqwV0();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("loyalty_model_key") : null;
        this.loyaltyModel = serializable instanceof N1vNRFSd ? (N1vNRFSd) serializable : null;
        zHXKq7(view);
        verQq();
        xUx1Ru();
        bbm3Ae8Q(view);
        if (this.loyaltyModel != null) {
            kNsovV(view);
        } else {
            dismiss();
        }
    }

    public final void rVUZ0kT() {
        AppCompatTextView appCompatTextView = this.tvTransactionDetails;
        AppCompatButton appCompatButton = null;
        if (appCompatTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTransactionDetails");
            appCompatTextView = null;
        }
        CharSequence text = appCompatTextView.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        if (text.length() == 0) {
            AppCompatTextView appCompatTextView2 = this.tvTransactionDetails;
            if (appCompatTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTransactionDetails");
                appCompatTextView2 = null;
            }
            appCompatTextView2.setVisibility(8);
        }
        ConstraintLayout constraintLayout = this.clViewDetails;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clViewDetails");
            constraintLayout = null;
        }
        constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: tc.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                JQAVH.k5jtefQd(this.njNibPNp, view);
            }
        });
        AppCompatTextView appCompatTextView3 = this.tvTransactionExtraInfo;
        if (appCompatTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTransactionExtraInfo");
            appCompatTextView3 = null;
        }
        appCompatTextView3.setText(getString(Mp.HicDZW.cashback_redeemed_extra_info));
        AppCompatButton appCompatButton2 = this.acbTransactionActionButton;
        if (appCompatButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("acbTransactionActionButton");
        } else {
            appCompatButton = appCompatButton2;
        }
        appCompatButton.setVisibility(8);
    }

    public final void sxFvHXY() {
        String redemptionText;
        AppCompatTextView appCompatTextView = this.tvTransactionDetails;
        ConstraintLayout constraintLayout = null;
        if (appCompatTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTransactionDetails");
            appCompatTextView = null;
        }
        CharSequence text = appCompatTextView.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        if (text.length() == 0) {
            AppCompatTextView appCompatTextView2 = this.tvTransactionDetails;
            if (appCompatTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTransactionDetails");
                appCompatTextView2 = null;
            }
            appCompatTextView2.setVisibility(8);
        }
        AppCompatTextView appCompatTextView3 = this.tvTransactionExtraInfo;
        if (appCompatTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTransactionExtraInfo");
            appCompatTextView3 = null;
        }
        N1vNRFSd n1vNRFSd = this.loyaltyModel;
        if (n1vNRFSd == null || (redemptionText = n1vNRFSd.getRedemptionText()) == null) {
            redemptionText = "";
        }
        appCompatTextView3.setText(redemptionText);
        AppCompatButton appCompatButton = this.acbTransactionActionButton;
        if (appCompatButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("acbTransactionActionButton");
            appCompatButton = null;
        }
        appCompatButton.setVisibility(8);
        ConstraintLayout constraintLayout2 = this.clViewDetails;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clViewDetails");
        } else {
            constraintLayout = constraintLayout2;
        }
        constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: tc.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                JQAVH.eYV4OT(this.njNibPNp, view);
            }
        });
    }

    public final void ujRx4Hw0() {
        String strDhljW = Tp.N1vNRFSd.eszJ2B0a.dhljW();
        Context context = getContext();
        if (context != null) {
            VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(context), strDhljW, null, 2, null);
            int i10 = XbU7b.voucher_deal_placeholder;
            VVpVRy.MY3jR.C1237MY3jR c1237MY3jROZ7qYn = c1237MY3jRU4hrVG5i.aB0u11(Integer.valueOf(i10)).zPJpxWz(Integer.valueOf(i10)).oZ7qYn();
            AppCompatImageView appCompatImageView = this.acivTransactionIcon;
            if (appCompatImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("acivTransactionIcon");
                appCompatImageView = null;
            }
            VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jROZ7qYn, appCompatImageView, null, 2, null);
        }
    }

    public final void wfoNLtWI() {
        String txnDate;
        p653vc.LNd998w extendInfo;
        p653vc.LNd998w extendInfo2;
        p653vc.LNd998w extendInfo3;
        RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
        N1vNRFSd n1vNRFSd = this.loyaltyModel;
        if (n1vNRFSd == null || (extendInfo3 = n1vNRFSd.getExtendInfo()) == null || (txnDate = extendInfo3.getTxnDate()) == null) {
            txnDate = "";
        }
        long jELbhX59K = rfq3aa8.eLbhX59K("yyyy-MM-dd", txnDate);
        String strOFBLnx7 = Tp.N1vNRFSd.eszJ2B0a.oFBLnx7();
        N1vNRFSd n1vNRFSd2 = this.loyaltyModel;
        String streamSource = null;
        String txnId = (n1vNRFSd2 == null || (extendInfo2 = n1vNRFSd2.getExtendInfo()) == null) ? null : extendInfo2.getTxnId();
        N1vNRFSd n1vNRFSd3 = this.loyaltyModel;
        if (n1vNRFSd3 != null && (extendInfo = n1vNRFSd3.getExtendInfo()) != null) {
            streamSource = extendInfo.getStreamSource();
        }
        net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().checkDeepLinking(getContext(), strOFBLnx7 + txnId + ":tDate:" + jELbhX59K + "&streamSource=" + streamSource + "&openSource=Loyalty");
    }

    public final void xUx1Ru() {
        PaytmCoinsViewModel paytmCoinsViewModel = this.viewModel;
        if (paytmCoinsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paytmCoinsViewModel = null;
        }
        paytmCoinsViewModel.getNetworkCustomError().observe(this, new AAnYcst(new Function1() { // from class: tc.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return JQAVH.b2Rm3GCi(this.njNibPNp, (NetworkCustomError) obj);
            }
        }));
    }

    public final void xdu68(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        AppCompatTextView appCompatTextView = this.tvTransactionDetails;
        ConstraintLayout constraintLayout = null;
        if (appCompatTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTransactionDetails");
            appCompatTextView = null;
        }
        CharSequence text = appCompatTextView.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        if (text.length() == 0) {
            AppCompatTextView appCompatTextView2 = this.tvTransactionDetails;
            if (appCompatTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTransactionDetails");
                appCompatTextView2 = null;
            }
            appCompatTextView2.setVisibility(8);
        }
        AppCompatTextView appCompatTextView3 = this.tvTransactionExtraInfo;
        if (appCompatTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTransactionExtraInfo");
            appCompatTextView3 = null;
        }
        appCompatTextView3.setVisibility(8);
        ((AppCompatTextView) view.findViewById(Mp.W7Cnq5.actvTransactionDetailsCTA)).setVisibility(0);
        AppCompatTextView appCompatTextView4 = this.tvTransactionPoints;
        if (appCompatTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTransactionPoints");
            appCompatTextView4 = null;
        }
        AppCompatTextView appCompatTextView5 = this.tvTransactionPoints;
        if (appCompatTextView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTransactionPoints");
            appCompatTextView5 = null;
        }
        appCompatTextView4.setText("+ " + ((Object) appCompatTextView5.getText()));
        AppCompatButton appCompatButton = this.acbTransactionActionButton;
        if (appCompatButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("acbTransactionActionButton");
            appCompatButton = null;
        }
        appCompatButton.setText(Tp.N1vNRFSd.eszJ2B0a.zlPyDfl());
        AppCompatButton appCompatButton2 = this.acbTransactionActionButton;
        if (appCompatButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("acbTransactionActionButton");
            appCompatButton2 = null;
        }
        appCompatButton2.setOnClickListener(new View.OnClickListener() { // from class: tc.W7Cnq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                JQAVH.cHqesYC(this.njNibPNp, view2);
            }
        });
        ConstraintLayout constraintLayout2 = this.clViewDetails;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clViewDetails");
        } else {
            constraintLayout = constraintLayout2;
        }
        constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: tc.GU39Hcg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                JQAVH.y2LsG(this.njNibPNp, view2);
            }
        });
    }

    public final void zHXKq7(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.dismissSheet = (AppCompatImageView) view.findViewById(Mp.W7Cnq5.dismissSheet);
        this.acbTransactionActionButton = (AppCompatButton) view.findViewById(Mp.W7Cnq5.acbTransactionActionButton);
        this.tvTransactionPoints = (AppCompatTextView) view.findViewById(Mp.W7Cnq5.tvTransactionPoints);
        this.tvTransactionDetails = (AppCompatTextView) view.findViewById(Mp.W7Cnq5.tvTransactionDetails);
        this.tvTransactionExtraInfo = (AppCompatTextView) view.findViewById(Mp.W7Cnq5.tvTransactionExtraInfo);
        this.acivTransactionIcon = (AppCompatImageView) view.findViewById(Mp.W7Cnq5.acivTransactionIcon);
        this.clViewDetails = (ConstraintLayout) view.findViewById(Mp.W7Cnq5.clViewDetails);
        this.bottomSpacer = view.findViewById(Mp.W7Cnq5.bottomSpacer);
    }

    public final void verQq() {
        AppCompatImageView appCompatImageView = this.dismissSheet;
        ConstraintLayout constraintLayout = null;
        if (appCompatImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dismissSheet");
            appCompatImageView = null;
        }
        appCompatImageView.setOnClickListener(this);
        ConstraintLayout constraintLayout2 = this.clViewDetails;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(lLImZ.MYywpmILOy);
        } else {
            constraintLayout = constraintLayout2;
        }
        constraintLayout.setOnClickListener(this);
    }
}
