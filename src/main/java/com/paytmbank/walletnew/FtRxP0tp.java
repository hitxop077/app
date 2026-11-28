package com.paytmbank.walletnew;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.CJRWalletUtility;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0004R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\u001fR\u0018\u0010&\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010\u001fR\u0018\u0010(\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010\u001fR\u0018\u0010*\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010\u001fR\u0018\u0010,\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010\u001fR\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103¨\u00065"}, d2 = {"Lcom/paytmbank/walletnew/FtRxP0tp;", "Lcom/paytmbank/walletnew/OkJT6HP;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankBottomSheetDialogFragment;", "<init>", "()V", "Landroid/view/View;", SFConstants.VIEW, "", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "(Landroid/view/View;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "layoutDest", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "f", p497q7.SFMiYa.CHANNELS_MERCHANT_TYPE, "n", "", "d", "()Z", "h", "Lcom/paytmbank/walletnew/x0;", "njNibPNp", "Lcom/paytmbank/walletnew/x0;", "viewModel", "Landroid/widget/TextView;", "vo5p9AUA", "Landroid/widget/TextView;", "mReadMoreTv", "gmzPK", "mProceedTv", "zYD7SXW6", "mTextGv1", "xINpNt2d", "mTextGv2", "fdmP9GD", "mTextdesc", "vskcqLTQ", "mOrText", "pz7TsV", "mTryText", "Landroid/widget/ImageView;", "dNE3s", "Landroid/widget/ImageView;", "mKnowMore", "", "i2VlO", "Ljava/lang/String;", "mAmount", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FtRxP0tp extends OkJT6HP {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public ImageView mKnowMore;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public TextView mTextdesc;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public TextView mProceedTv;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public String mAmount;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public x0 viewModel;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public TextView mTryText;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public TextView mReadMoreTv;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public TextView mOrText;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public TextView mTextGv2;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public TextView mTextGv1;

    private final void a(View view) {
        x0 x0Var = null;
        this.mReadMoreTv = view != null ? (TextView) view.findViewById(IN53Wicu.tv_readmore) : null;
        this.mTextGv1 = view != null ? (TextView) view.findViewById(IN53Wicu.tv_gv_text1) : null;
        this.mOrText = view != null ? (TextView) view.findViewById(IN53Wicu.tv_or) : null;
        this.mTextGv2 = view != null ? (TextView) view.findViewById(IN53Wicu.tv_gv_text2) : null;
        this.mTextdesc = view != null ? (TextView) view.findViewById(IN53Wicu.tv_desc) : null;
        this.mProceedTv = view != null ? (TextView) view.findViewById(IN53Wicu.tv_proceed) : null;
        this.mTryText = view != null ? (TextView) view.findViewById(IN53Wicu.tv_try_with_lower_amount) : null;
        this.mKnowMore = view != null ? (ImageView) view.findViewById(IN53Wicu.ic_recommend) : null;
        TextView textView = this.mTryText;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.IJQvNt
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    FtRxP0tp.lF33E(this.njNibPNp, view2);
                }
            });
        }
        TextView textView2 = this.mProceedTv;
        if (textView2 != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.D4KLUvX
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    FtRxP0tp.wPmIc(this.njNibPNp, view2);
                }
            });
        }
        n();
        if (d()) {
            TextView textView3 = this.mTryText;
            if (textView3 != null) {
                int i10 = KOcix7AQ.try_less_amount;
                x0 x0Var2 = this.viewModel;
                if (x0Var2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    x0Var = x0Var2;
                }
                textView3.setText(getString(i10, p497q7.Lx1jI.asrpyB(String.valueOf(x0Var.f65E22u()))));
            }
            TextView textView4 = this.mTextdesc;
            if (textView4 != null) {
                textView4.setText(getString(KOcix7AQ.gv_recommend_title_descr, "10000"));
            }
        } else {
            TextView textView5 = this.mTextdesc;
            if (textView5 != null) {
                textView5.setText(getString(KOcix7AQ.gv_recommend_rbi_descr2));
            }
            TextView textView6 = this.mTryText;
            if (textView6 != null) {
                textView6.setText(getString(KOcix7AQ.now_acivate_wallet_2));
            }
        }
        TextView textView7 = this.mReadMoreTv;
        if (textView7 != null) {
            textView7.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.KpPYc30
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    FtRxP0tp.dxmdhl6(this.njNibPNp, view2);
                }
            });
        }
        h();
    }

    public static final void dxmdhl6(FtRxP0tp ftRxP0tp, View view) {
        TextView textView = ftRxP0tp.mTextGv1;
        if (textView == null || textView.getVisibility() != 0) {
            ftRxP0tp.m();
        } else {
            ftRxP0tp.n();
        }
    }

    public static final void lF33E(FtRxP0tp ftRxP0tp, View view) {
        if (!ftRxP0tp.d()) {
            ftRxP0tp.f();
            return;
        }
        if (ftRxP0tp.getParentFragment() instanceof c7) {
            Fragment parentFragment = ftRxP0tp.getParentFragment();
            Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type com.paytmbank.walletnew.walletlanding.view.SFWalletLandingFragment");
            ((c7) parentFragment).uGqEAGg();
        }
        ftRxP0tp.dismiss();
    }

    public static final void wPmIc(FtRxP0tp ftRxP0tp, View view) {
        x0 x0Var = ftRxP0tp.viewModel;
        if (x0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            x0Var = null;
        }
        x0Var.zY0gbzI().postValue(null);
        ftRxP0tp.dismiss();
    }

    public final boolean d() {
        String walletGrade;
        if (getActivity() != null) {
            CJRWalletUtility cJRWalletUtility = CJRWalletUtility.INSTANCE;
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            walletGrade = cJRWalletUtility.getWalletGrade(activity);
        } else {
            walletGrade = "";
        }
        return (com.paytmbank.walletnew.utilitycommon.XbU7b.zPJpxWz() || walletGrade.equals("Non Wallet Account")) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f() {
        if (getActivity() == null) {
            return;
        }
        CJRWalletUtility cJRWalletUtility = CJRWalletUtility.INSTANCE;
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        String walletGrade = cJRWalletUtility.getWalletGrade(activity);
        boolean zZPJpxWz = com.paytmbank.walletnew.utilitycommon.XbU7b.zPJpxWz();
        if (zZPJpxWz || walletGrade.equals("Non Wallet Account")) {
            if (!zZPJpxWz) {
                new TPlO3().show(getChildFragmentManager(), TPlO3.class.getName());
                return;
            }
            Context context = getContext();
            if (context != null) {
                Context context2 = getContext();
                String[] strArr = new String[4];
                strArr[0] = com.paytmbank.walletnew.utilitycommon.XbU7b.oZ7qYn();
                strArr[1] = "";
                strArr[2] = "";
                x0 x0Var = this.viewModel;
                if (x0Var == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    x0Var = null;
                }
                strArr[3] = x0Var.hE6Cgm().get();
                MkXy0K3.zDWsfFRp(context2, "add_money", "add_money_wallet_activate", AddMoneyConstants.ADD_MONEY_SCREEN_FLOW_NAME, CollectionsKt.arrayListOf(strArr), "");
                AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
                String stringfromGTM = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.WALLET_ACTIVATE_MIN_KYC_DEEPLINK, "paytmmp://min_kyc?featuretype=popup");
                if (stringfromGTM.length() > 0) {
                    companion.getAddMoneyListener().checkDeepLinking(context, stringfromGTM);
                }
            }
        }
    }

    public final void h() {
        ImageView imageView = this.mKnowMore;
        if (imageView != null) {
            String stringfromGTM = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.WALLET_GV_KNOW_MORE_LOGO_URL_2, AddMoneyConstants.WALLET_GV_KNOW_MORE_LOGO_URL_2);
            if (TextUtils.isEmpty(stringfromGTM)) {
                return;
            }
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), stringfromGTM, null, 2, null), imageView, null, 2, null);
        }
    }

    public final void m() {
        TextView textView;
        TextView textView2 = this.mReadMoreTv;
        if (textView2 != null) {
            textView2.setText(getString(KOcix7AQ.read_less));
        }
        TextView textView3 = this.mTextGv1;
        if (textView3 != null) {
            textView3.setVisibility(0);
        }
        TextView textView4 = this.mTextGv2;
        if (textView4 != null) {
            textView4.setVisibility(0);
        }
        Context context = getContext();
        if (context == null || (textView = this.mReadMoreTv) == null) {
            return;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, fc6oya3h.RFQ3AA8.osx7Pl0E(context, VxC6IxVA.chevron_up), (Drawable) null);
    }

    public final void n() {
        TextView textView;
        TextView textView2 = this.mTextdesc;
        if (textView2 != null) {
            textView2.setText(getString(KOcix7AQ.gv_recommend_title_descr, "10000"));
        }
        TextView textView3 = this.mReadMoreTv;
        if (textView3 != null) {
            textView3.setText(getString(KOcix7AQ.read_more));
        }
        TextView textView4 = this.mTextGv1;
        if (textView4 != null) {
            textView4.setVisibility(8);
        }
        TextView textView5 = this.mTextGv2;
        if (textView5 != null) {
            textView5.setVisibility(8);
        }
        Context context = getContext();
        if (context == null || (textView = this.mReadMoreTv) == null) {
            return;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, fc6oya3h.RFQ3AA8.osx7Pl0E(context, VxC6IxVA.chevron_down), (Drawable) null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup layoutDest, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(UpCEL.layout_new_add_money_gv_bottom_sheet, (ViewGroup) null);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            PUGL0nwi.MY3jR mY3jR = PUGL0nwi.zDWsfFRp;
            FragmentActivity activity2 = getActivity();
            this.viewModel = (x0) new androidx.lifecycle.KpPYc30(activity, mY3jR.eszJ2B0a(activity2 != null ? activity2.getApplication() : null, this)).eszJ2B0a(x0.class);
        }
        Bundle arguments = getArguments();
        this.mAmount = arguments != null ? arguments.getString("amount") : null;
        a(viewInflate);
        return viewInflate;
    }
}
