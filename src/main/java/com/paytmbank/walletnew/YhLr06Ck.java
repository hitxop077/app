package com.paytmbank.walletnew;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.paytmbank.walletnew.walletwrapper.WalletRoboTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0013\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0017¢\u0006\u0004\b\u0019\u0010\u001aR$\u0010\"\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010)R\u0016\u0010.\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010)¨\u0006/"}, d2 = {"Lcom/paytmbank/walletnew/YhLr06Ck;", "Lcom/paytmbank/walletnew/OkJT6HP;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankBottomSheetDialogFragment;", "<init>", "()V", "", "d", "Landroid/view/View;", SFConstants.VIEW, p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "(Landroid/view/View;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "dialog", "", "style", "setupDialog", "(Landroid/app/Dialog;I)V", "Lcom/paytmbank/walletnew/PRSqf;", "njNibPNp", "Lcom/paytmbank/walletnew/PRSqf;", "getBalanceBreakupModel", "()Lcom/paytmbank/walletnew/PRSqf;", "setBalanceBreakupModel", "(Lcom/paytmbank/walletnew/PRSqf;)V", "balanceBreakupModel", "Landroid/widget/ImageView;", "vo5p9AUA", "Landroid/widget/ImageView;", "ivClose", "Lcom/paytmbank/walletnew/walletwrapper/WalletRoboTextView;", "gmzPK", "Lcom/paytmbank/walletnew/walletwrapper/WalletRoboTextView;", "tvAmountAvailable", "zYD7SXW6", "tvAmountOnHold", "xINpNt2d", "tvAmountTotalBalance", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class YhLr06Ck extends OkJT6HP {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public WalletRoboTextView tvAmountAvailable;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public BalanceBreakupModel balanceBreakupModel;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public ImageView ivClose;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public WalletRoboTextView tvAmountTotalBalance;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public WalletRoboTextView tvAmountOnHold;

    private final void a(View view) {
        this.ivClose = (ImageView) view.findViewById(IN53Wicu.ivClose);
        this.tvAmountAvailable = (WalletRoboTextView) view.findViewById(IN53Wicu.tvAmountAvailable);
        this.tvAmountOnHold = (WalletRoboTextView) view.findViewById(IN53Wicu.tvAmountOnHold);
        this.tvAmountTotalBalance = (WalletRoboTextView) view.findViewById(IN53Wicu.tvAmountTotalBalance);
        ImageView imageView = this.ivClose;
        WalletRoboTextView walletRoboTextView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
            imageView = null;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.OvBPg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                YhLr06Ck.lF33E(this.njNibPNp, view2);
            }
        });
        if (this.balanceBreakupModel != null) {
            WalletRoboTextView walletRoboTextView2 = this.tvAmountAvailable;
            if (walletRoboTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvAmountAvailable");
                walletRoboTextView2 = null;
            }
            int i10 = KOcix7AQ.wallet_passbook_rs;
            String string = getString(i10);
            BalanceBreakupModel balanceBreakupModel = this.balanceBreakupModel;
            Intrinsics.checkNotNull(balanceBreakupModel);
            walletRoboTextView2.setText(string + F2eIDhA8.aXYSYCVY(balanceBreakupModel.getAvailableForPayment()));
            WalletRoboTextView walletRoboTextView3 = this.tvAmountOnHold;
            if (walletRoboTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvAmountOnHold");
                walletRoboTextView3 = null;
            }
            String string2 = getString(i10);
            BalanceBreakupModel balanceBreakupModel2 = this.balanceBreakupModel;
            Intrinsics.checkNotNull(balanceBreakupModel2);
            walletRoboTextView3.setText(string2 + F2eIDhA8.aXYSYCVY(balanceBreakupModel2.getOnHold()));
            WalletRoboTextView walletRoboTextView4 = this.tvAmountTotalBalance;
            if (walletRoboTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvAmountTotalBalance");
            } else {
                walletRoboTextView = walletRoboTextView4;
            }
            String string3 = getString(i10);
            BalanceBreakupModel balanceBreakupModel3 = this.balanceBreakupModel;
            Intrinsics.checkNotNull(balanceBreakupModel3);
            walletRoboTextView.setText(string3 + F2eIDhA8.aXYSYCVY(balanceBreakupModel3.getTotalBalance()));
        }
    }

    private final void d() {
        Euf8CtfI euf8CtfI = Euf8CtfI.eszJ2B0a;
        ImageView imageView = this.ivClose;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
            imageView = null;
        }
        euf8CtfI.eszJ2B0a(imageView);
    }

    public static final void lF33E(YhLr06Ck yhLr06Ck, View view) {
        yhLr06Ck.dismiss();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(UpCEL.wallet_fragment_bottom_sheet_balance_breakup, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        this.balanceBreakupModel = (BalanceBreakupModel) (arguments != null ? arguments.getSerializable(getString(KOcix7AQ.wallet_passbook_balance_breakup)) : null);
        d();
        a(view);
    }

    @Override // androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public void setupDialog(Dialog dialog, int style) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.setupDialog(dialog, style);
        View viewInflate = View.inflate(getContext(), UpCEL.wallet_fragment_bottom_sheet_balance_breakup, null);
        dialog.setContentView(viewInflate);
        try {
            Context context = getContext();
            if (context != null) {
                int iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent);
                Object parent = viewInflate.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                ((View) parent).setBackgroundColor(iELbhX59K);
            }
        } catch (Exception unused) {
        }
    }
}
