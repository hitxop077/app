package com.paytmbank.walletnew;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.beans.PBCJRTransaction;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.walletwrapper.WalletRoboTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0017¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u0019\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u0004R$\u0010$\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010.\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010+R\u0016\u00100\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u0010+R\u0016\u00102\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u0010+R\u0016\u00104\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u0010+R\u0016\u00106\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u0010+¨\u00067"}, d2 = {"Lcom/paytmbank/walletnew/VjecUJh;", "Lcom/paytmbank/walletnew/OkJT6HP;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankBottomSheetDialogFragment;", "<init>", "()V", "", "d", "Landroid/view/View;", SFConstants.VIEW, p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "(Landroid/view/View;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/app/Dialog;", "dialog", "", "style", "setupDialog", "(Landroid/app/Dialog;I)V", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "f", "h", "Lcom/paytmbank/walletnew/passbook/beans/PBCJRTransaction;", "njNibPNp", "Lcom/paytmbank/walletnew/passbook/beans/PBCJRTransaction;", "getMTransactionInstance", "()Lcom/paytmbank/walletnew/passbook/beans/PBCJRTransaction;", "setMTransactionInstance", "(Lcom/paytmbank/walletnew/passbook/beans/PBCJRTransaction;)V", "mTransactionInstance", "Landroid/widget/ImageView;", "vo5p9AUA", "Landroid/widget/ImageView;", "ivClose", "Lcom/paytmbank/walletnew/walletwrapper/WalletRoboTextView;", "gmzPK", "Lcom/paytmbank/walletnew/walletwrapper/WalletRoboTextView;", "tvHeader2", "zYD7SXW6", "tvChargesAmount", "xINpNt2d", "tvAmountNetPayable", "fdmP9GD", "saTvHeader", "vskcqLTQ", "tvWalletTxnAmount", "pz7TsV", "tvCharges", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VjecUJh extends OkJT6HP {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public WalletRoboTextView saTvHeader;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public WalletRoboTextView tvHeader2;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public PBCJRTransaction mTransactionInstance;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public WalletRoboTextView tvCharges;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public ImageView ivClose;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public WalletRoboTextView tvWalletTxnAmount;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public WalletRoboTextView tvAmountNetPayable;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public WalletRoboTextView tvChargesAmount;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ClickableSpan {
        public MY3jR() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            PassbookHelper.getImplListener().openWebViewActivity(VjecUJh.this.getContext(), CJRConstants.PASS_CC_RATE_CHARGES_URL, "Rates & Charges");
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            Intrinsics.checkNotNullParameter(ds2, "ds");
            ds2.setUnderlineText(false);
        }
    }

    private final void a(View view) {
        this.ivClose = (ImageView) view.findViewById(IN53Wicu.ivClose);
        this.tvHeader2 = (WalletRoboTextView) view.findViewById(IN53Wicu.tvHeader2);
        this.tvChargesAmount = (WalletRoboTextView) view.findViewById(IN53Wicu.tvChargesAmount);
        this.tvAmountNetPayable = (WalletRoboTextView) view.findViewById(IN53Wicu.tvAmountNetPayable);
        this.saTvHeader = (WalletRoboTextView) view.findViewById(IN53Wicu.saTvHeader);
        this.tvWalletTxnAmount = (WalletRoboTextView) view.findViewById(IN53Wicu.tvWalletTxnAmount);
        this.tvCharges = (WalletRoboTextView) view.findViewById(IN53Wicu.tvCharges);
        try {
            Context context = getContext();
            if (context != null) {
                int iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent);
                Object parent = view.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                ((View) parent).setBackgroundColor(iELbhX59K);
            }
        } catch (Exception unused) {
        }
        h();
        ImageView imageView = this.ivClose;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
            imageView = null;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.EWT8Y3i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VjecUJh.lF33E(this.njNibPNp, view2);
            }
        });
        f();
    }

    private final void d() {
        Euf8CtfI euf8CtfI = Euf8CtfI.eszJ2B0a;
        ImageView imageView = this.ivClose;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
            imageView = null;
        }
        euf8CtfI.eLbhX59K(imageView);
    }

    public static final void lF33E(VjecUJh vjecUJh, View view) {
        vjecUJh.dismiss();
    }

    public final void f() {
        SpannableString spannableString = new SpannableString(getString(KOcix7AQ.wallet_passbook_cc_fee_on_add_money_sub_heading_updated));
        MY3jR mY3jR = new MY3jR();
        String string = getString(KOcix7AQ.wallet_passbook_cc_fee_on_add_money_know_more);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        int length = StringsKt.indexOf$default((CharSequence) spannableString, string, 0, false, 6, (Object) null) < 0 ? spannableString.length() - string.length() : StringsKt.indexOf$default((CharSequence) spannableString, string, 0, false, 6, (Object) null);
        spannableString.setSpan(mY3jR, length, spannableString.length(), 33);
        spannableString.setSpan(new ForegroundColorSpan(fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), GOEop.paytm_blue)), length, spannableString.length(), 33);
        WalletRoboTextView walletRoboTextView = this.tvHeader2;
        WalletRoboTextView walletRoboTextView2 = null;
        if (walletRoboTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvHeader2");
            walletRoboTextView = null;
        }
        walletRoboTextView.setText(spannableString);
        WalletRoboTextView walletRoboTextView3 = this.tvHeader2;
        if (walletRoboTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvHeader2");
        } else {
            walletRoboTextView2 = walletRoboTextView3;
        }
        walletRoboTextView2.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public final void h() {
        String mTxnDescription3;
        String mTxnAmount;
        PBCJRTransaction pBCJRTransaction = this.mTransactionInstance;
        WalletRoboTextView walletRoboTextView = null;
        if (!TextUtils.isEmpty(pBCJRTransaction != null ? pBCJRTransaction.getMTxnDescription3() : null)) {
            WalletRoboTextView walletRoboTextView2 = this.tvChargesAmount;
            if (walletRoboTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvChargesAmount");
                walletRoboTextView2 = null;
            }
            PBCJRTransaction pBCJRTransaction2 = this.mTransactionInstance;
            walletRoboTextView2.setText("₹" + NUIvmoc.eLbhX59K(pBCJRTransaction2 != null ? pBCJRTransaction2.getMTxnDescription3() : null));
        }
        PBCJRTransaction pBCJRTransaction3 = this.mTransactionInstance;
        Double dValueOf = (pBCJRTransaction3 == null || (mTxnAmount = pBCJRTransaction3.getMTxnAmount()) == null) ? null : Double.valueOf(Double.parseDouble(mTxnAmount));
        PBCJRTransaction pBCJRTransaction4 = this.mTransactionInstance;
        Double dValueOf2 = (pBCJRTransaction4 == null || (mTxnDescription3 = pBCJRTransaction4.getMTxnDescription3()) == null) ? null : Double.valueOf(Double.parseDouble(mTxnDescription3));
        if (dValueOf != null && dValueOf2 != null) {
            dValueOf = Double.valueOf(dValueOf.doubleValue() + dValueOf2.doubleValue());
        }
        WalletRoboTextView walletRoboTextView3 = this.tvAmountNetPayable;
        if (walletRoboTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAmountNetPayable");
            walletRoboTextView3 = null;
        }
        walletRoboTextView3.setText("₹" + NUIvmoc.eLbhX59K(String.valueOf(dValueOf)));
        WalletRoboTextView walletRoboTextView4 = this.saTvHeader;
        if (walletRoboTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saTvHeader");
            walletRoboTextView4 = null;
        }
        walletRoboTextView4.setText(getString(KOcix7AQ.wallet_passbook_cc_fee_on_add_money_heading_updated));
        WalletRoboTextView walletRoboTextView5 = this.tvWalletTxnAmount;
        if (walletRoboTextView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvWalletTxnAmount");
            walletRoboTextView5 = null;
        }
        PBCJRTransaction pBCJRTransaction5 = this.mTransactionInstance;
        walletRoboTextView5.setText("₹" + NUIvmoc.eLbhX59K(pBCJRTransaction5 != null ? pBCJRTransaction5.getMTxnAmount() : null));
        WalletRoboTextView walletRoboTextView6 = this.tvCharges;
        if (walletRoboTextView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCharges");
        } else {
            walletRoboTextView = walletRoboTextView6;
        }
        walletRoboTextView.setText(getString(KOcix7AQ.wallet_passbook_cc_fee_on_add_money_charges_updated));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(UpCEL.wallet_pass_bottomsheet_cc_fee_on_add_money, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        a(view);
        d();
    }

    @Override // androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public void setupDialog(Dialog dialog, int style) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.setupDialog(dialog, style);
        Bundle arguments = getArguments();
        this.mTransactionInstance = (PBCJRTransaction) (arguments != null ? arguments.getSerializable(getString(KOcix7AQ.wallet_passbook_transaction)) : null);
        View.inflate(getContext(), UpCEL.wallet_pass_bottomsheet_cc_fee_on_add_money, null);
    }
}
