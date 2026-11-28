package com.paytmbank.walletnew;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.IAddMoneyListener;
import java.text.DecimalFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.EMIConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001d\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004B;\b\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0003\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0017¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001fR\"\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001b\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u001fR\"\u0010\t\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001b\u001a\u0004\b'\u0010\u001d\"\u0004\b(\u0010\u001fR\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b\r\u0010+\"\u0004\b,\u0010-R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u00064"}, d2 = {"Lcom/paytmbank/walletnew/KD75itm;", "Lcom/paytmbank/walletnew/OkJT6HP;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankBottomSheetDialogFragment;", "<init>", "()V", "", "price", EMIConstants.TOTAL_PRICE, "charges", "chargesPercent", "Lcom/paytmbank/walletnew/FsJiNjAN;", "gstMetaData", "", "isSuccessState", "(DDDDLcom/paytmbank/walletnew/FsJiNjAN;Z)V", "Landroid/app/Dialog;", "dialog", "", "style", "", "setupDialog", "(Landroid/app/Dialog;I)V", "value", "", "lF33E", "(D)Ljava/lang/String;", "njNibPNp", p497q7.SFMiYa.DEBIT_BANK, "getPrice", "()D", "setPrice", "(D)V", "vo5p9AUA", "getTotalPrice", "setTotalPrice", "gmzPK", "getCharges", "setCharges", "zYD7SXW6", "getChargesPercent", "setChargesPercent", "xINpNt2d", "Z", "()Z", "setSuccessState", "(Z)V", "fdmP9GD", "Lcom/paytmbank/walletnew/FsJiNjAN;", "getGstMetaData", "()Lcom/paytmbank/walletnew/FsJiNjAN;", "setGstMetaData", "(Lcom/paytmbank/walletnew/FsJiNjAN;)V", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KD75itm extends OkJT6HP {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public FsJiNjAN gstMetaData;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public double charges;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public double price;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public double totalPrice;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public boolean isSuccessState;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public double chargesPercent;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ClickableSpan {
        public final /* synthetic */ String vo5p9AUA;

        public MY3jR(String str) {
            this.vo5p9AUA = str;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View textView) {
            Intrinsics.checkNotNullParameter(textView, "textView");
            IAddMoneyListener addMoneyListener = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener();
            Context context = KD75itm.this.getContext();
            Intrinsics.checkNotNull(context);
            Intent aJREmbedWebViewIntent = addMoneyListener.getAJREmbedWebViewIntent(context);
            aJREmbedWebViewIntent.putExtra("url", this.vo5p9AUA);
            FragmentActivity activity = KD75itm.this.getActivity();
            if (activity != null) {
                activity.startActivity(aJREmbedWebViewIntent);
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            Intrinsics.checkNotNullParameter(ds2, "ds");
            super.updateDrawState(ds2);
            ds2.setUnderlineText(false);
            ds2.setColor(Color.parseColor("#00b9f5"));
        }
    }

    public KD75itm() {
    }

    public static final void wPmIc(KD75itm kD75itm, View view) {
        kD75itm.dismiss();
    }

    public final String lF33E(double value) {
        String str = new DecimalFormat("########.##").format(value);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Override // androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public void setupDialog(Dialog dialog, int style) {
        LPLdLt lPLdLt;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.setupDialog(dialog, style);
        View viewInflate = View.inflate(getContext(), UpCEL.addmoney_bottomsheet_cc_fee_on_add_money, null);
        String stringfromGTM = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.ADD_MONEY_TO_WALLET_CC_FEE_LINK, CJRConstants.PASS_CC_RATE_CHARGES_URL);
        String string = getString(KOcix7AQ.uam_gv_know_more);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = getString(KOcix7AQ.am_charges_sub_header_text) + " " + string;
        TextView textView = (TextView) viewInflate.findViewById(IN53Wicu.tvSubHeader);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        SpannableString spannableString = new SpannableString(str);
        MY3jR mY3jR = new MY3jR(stringfromGTM);
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, string, 0, false, 6, (Object) null);
        int length = string.length() + iIndexOf$default;
        if (iIndexOf$default > -1 && length > -1) {
            spannableString.setSpan(mY3jR, iIndexOf$default, length, 33);
        }
        textView.setText(spannableString);
        FsJiNjAN fsJiNjAN = this.gstMetaData;
        if (fsJiNjAN != null && (lPLdLt = fsJiNjAN.f2356b) != null) {
            TextView textView2 = (TextView) viewInflate.findViewById(IN53Wicu.tvConvenienceFeeAmount);
            int i10 = KOcix7AQ.uam_rs_amount;
            String baseConvFees = lPLdLt.f2657c;
            Intrinsics.checkNotNullExpressionValue(baseConvFees, "baseConvFees");
            textView2.setText(getString(i10, lF33E(Double.parseDouble(baseConvFees))));
            TextView textView3 = (TextView) viewInflate.findViewById(IN53Wicu.tvCGSTAmount);
            String cgst = lPLdLt.f2655a;
            Intrinsics.checkNotNullExpressionValue(cgst, "cgst");
            textView3.setText(getString(i10, lF33E(Double.parseDouble(cgst))));
            TextView textView4 = (TextView) viewInflate.findViewById(IN53Wicu.tvSGSTAmount);
            String sgst = lPLdLt.f2656b;
            Intrinsics.checkNotNullExpressionValue(sgst, "sgst");
            textView4.setText(getString(i10, lF33E(Double.parseDouble(sgst))));
            TextView textView5 = (TextView) viewInflate.findViewById(IN53Wicu.TotalCharges);
            String baseConvFees2 = lPLdLt.f2657c;
            Intrinsics.checkNotNullExpressionValue(baseConvFees2, "baseConvFees");
            double d10 = Double.parseDouble(baseConvFees2);
            String sgst2 = lPLdLt.f2656b;
            Intrinsics.checkNotNullExpressionValue(sgst2, "sgst");
            double d11 = d10 + Double.parseDouble(sgst2);
            String cgst2 = lPLdLt.f2655a;
            Intrinsics.checkNotNullExpressionValue(cgst2, "cgst");
            textView5.setText(getString(i10, lF33E(d11 + Double.parseDouble(cgst2))));
        }
        ((TextView) viewInflate.findViewById(IN53Wicu.tvConvenienceFee)).setText(getString(KOcix7AQ.am_convenience_fee));
        ((TextView) viewInflate.findViewById(IN53Wicu.tvCGST)).setText(getString(KOcix7AQ.am_cgst));
        ((TextView) viewInflate.findViewById(IN53Wicu.tvSGST)).setText(getString(KOcix7AQ.am_sgst));
        ((TextView) viewInflate.findViewById(IN53Wicu.tvTotalCharges)).setText(getString(KOcix7AQ.am_total_charges));
        dialog.setContentView(viewInflate);
        Object parent = viewInflate.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        ((View) parent).setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), R.color.transparent));
        ((ImageView) viewInflate.findViewById(IN53Wicu.ivClose)).setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.F1rMnt8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KD75itm.wPmIc(this.njNibPNp, view);
            }
        });
    }

    public KD75itm(double d10, double d11, double d12, double d13, FsJiNjAN fsJiNjAN, boolean z10) {
        this();
        this.price = d10;
        this.totalPrice = d11;
        this.charges = d12;
        this.chargesPercent = d13;
        this.gstMetaData = fsJiNjAN;
        this.isSuccessState = z10;
    }
}
