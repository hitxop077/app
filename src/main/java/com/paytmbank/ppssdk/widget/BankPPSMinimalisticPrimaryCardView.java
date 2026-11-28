package com.paytmbank.ppssdk.widget;

import M8.DfHk7;
import M8.FjjWA4N;
import M8.KeEzd6Yp;
import M8.Kuh1mAB7;
import M8.PxxW8Q1;
import M8.S9Hj6Bxi;
import M8.SvaBAkIt;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.paytm.utility.imagelib.VVpVRy;
import com.paytmbank.ppssdk.model.BankPPSPostTransactionUIDataModel;
import com.paytmbank.ppssdk.model.BankPPSTxnMeta;
import com.paytmbank.ppssdk.model.BankPPSTxnReferenceInfo;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus;
import com.paytmbank.ppssdk.util.BankMTPpsUtils;
import com.paytmbank.ppssdk.util.BankPpsExtensions;
import com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnEventSharedViewModelBankPPS;
import com.paytmbank.ppssdk.widget.BankPPSMinimalisticPrimaryCardView;
import fc6oya3h.RFQ3AA8;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import n6gcj6.sMYe.vCeOCsg;
import qxqs40.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/paytmbank/ppssdk/widget/BankPPSMinimalisticPrimaryCardView;", "Landroidx/cardview/widget/CardView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/paytmbank/ppssdk/model/BankPPSPostTransactionUIDataModel;", "data", "", "setData", "(Lcom/paytmbank/ppssdk/model/BankPPSPostTransactionUIDataModel;)V", "Lcom/paytmbank/ppssdk/viewmodel/BankPPSPostTxnEventSharedViewModelBankPPS;", "eventViewModel", "setEventViewModel", "(Lcom/paytmbank/ppssdk/viewmodel/BankPPSPostTxnEventSharedViewModelBankPPS;)V", "LM8/FjjWA4N;", "ca3iT", "Lkotlin/Lazy;", "getBinding", "()LM8/FjjWA4N;", "binding", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankPPSMinimalisticPrimaryCardView extends CardView {

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final Lazy binding;
    public BankPPSPostTransactionUIDataModel i2VlO;
    public BankPPSPostTxnEventSharedViewModelBankPPS zigsCJW;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BankPPSMinimalisticPrimaryCardView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final FjjWA4N getBinding() {
        return (FjjWA4N) this.binding.getValue();
    }

    public static final FjjWA4N osx7Pl0E(Context context, BankPPSMinimalisticPrimaryCardView bankPPSMinimalisticPrimaryCardView) {
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        View viewInflate = ((LayoutInflater) systemService).inflate(SvaBAkIt.bank_pps_minimalistic_primary_card_view, (ViewGroup) bankPPSMinimalisticPrimaryCardView, false);
        bankPPSMinimalisticPrimaryCardView.addView(viewInflate);
        int i10 = KeEzd6Yp.RefNumberNe;
        TextView textView = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
        if (textView != null) {
            i10 = KeEzd6Yp.amountTv;
            TextView textView2 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
            if (textView2 != null) {
                i10 = KeEzd6Yp.endGl;
                if (((Guideline) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                    i10 = KeEzd6Yp.header;
                    TextView textView3 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                    if (textView3 != null) {
                        i10 = KeEzd6Yp.inrOnIntlCurrency;
                        TextView textView4 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                        if (textView4 != null) {
                            i10 = KeEzd6Yp.nameInitialsTv;
                            TextView textView5 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                            if (textView5 != null) {
                                i10 = KeEzd6Yp.payeeDetails;
                                if (((ConstraintLayout) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                    i10 = KeEzd6Yp.paymentStatusTv;
                                    TextView textView6 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                    if (textView6 != null) {
                                        i10 = KeEzd6Yp.receiverInstrumentDescTv;
                                        TextView textView7 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                        if (textView7 != null) {
                                            i10 = KeEzd6Yp.receiverIv;
                                            ImageView imageView = (ImageView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                            if (imageView != null) {
                                                i10 = KeEzd6Yp.receiverNameLayout;
                                                if (((LinearLayoutCompat) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                                    i10 = KeEzd6Yp.receiverNameTv;
                                                    TextView textView8 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                                    if (textView8 != null) {
                                                        i10 = KeEzd6Yp.startGl;
                                                        if (((Guideline) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                                            i10 = KeEzd6Yp.timestampTv;
                                                            TextView textView9 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                                            if (textView9 != null) {
                                                                return new FjjWA4N((ConstraintLayout) viewInflate, textView, textView2, textView3, textView4, textView5, textView6, textView7, imageView, textView8, textView9);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i10)));
    }

    public static final void rjljd6i(TextView textView, Drawable drawable, BankPPSMinimalisticPrimaryCardView bankPPSMinimalisticPrimaryCardView) {
        int i10;
        String string;
        if (textView.isAttachedToWindow() && drawable != null) {
            int lineCount = textView.getLineCount();
            if (lineCount <= 0) {
                lineCount = 1;
            }
            int iCoerceAtLeast = RangesKt.coerceAtLeast(((textView.getHeight() > 0 ? textView.getHeight() : textView.getLineHeight() * lineCount) / lineCount) - 5, 1);
            CharSequence text = textView.getText();
            String string2 = (text == null || (string = text.toString()) == null) ? null : StringsKt.trim((CharSequence) string).toString();
            if (string2 == null) {
                string2 = "";
            }
            SpannableString spannableString = new SpannableString(string2 + "  ");
            int lastIndex = StringsKt.getLastIndex(spannableString);
            if (lastIndex < 0 || (i10 = lastIndex + 1) > spannableString.length()) {
                return;
            }
            drawable.setBounds(0, 0, iCoerceAtLeast, iCoerceAtLeast);
            spannableString.setSpan(new ImageSpan(drawable, 0), lastIndex, i10, 17);
            BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = bankPPSMinimalisticPrimaryCardView.zigsCJW;
            if (bankPPSPostTxnEventSharedViewModelBankPPS != null) {
                bankPPSPostTxnEventSharedViewModelBankPPS.saveBankInstrumentDesSpannable(spannableString);
            }
            BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS2 = bankPPSMinimalisticPrimaryCardView.zigsCJW;
            if (bankPPSPostTxnEventSharedViewModelBankPPS2 != null) {
                bankPPSPostTxnEventSharedViewModelBankPPS2.saveBankInstrumentDesString(string2);
            }
            textView.setText(spannableString);
        }
    }

    public static final void zPJpxWz(TextView textView, BankPPSMinimalisticPrimaryCardView bankPPSMinimalisticPrimaryCardView, Drawable drawable) {
        if (textView.isAttachedToWindow()) {
            bankPPSMinimalisticPrimaryCardView.oZ7qYn(drawable, textView);
        }
    }

    public final void dUI84() {
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = this.i2VlO;
        if (bankPPSPostTransactionUIDataModel != null) {
            String currency = bankPPSPostTransactionUIDataModel.getCurrency();
            if (currency == null) {
                currency = "";
            }
            String amountInForeignCurrency = bankPPSPostTransactionUIDataModel.getAmountInForeignCurrency();
            String string = amountInForeignCurrency != null ? StringsKt.trim((CharSequence) amountInForeignCurrency).toString() : null;
            if (string == null) {
                string = "";
            }
            String amountInInr = bankPPSPostTransactionUIDataModel.getAmountInInr();
            String string2 = amountInInr != null ? StringsKt.trim((CharSequence) amountInInr).toString() : null;
            String str = string2 != null ? string2 : "";
            if (string.length() <= 0) {
                getBinding().gmzPK.setText(getContext().getString(DfHk7.bank_pps_rupees_with_amount, str));
                BankPpsExtensions bankPpsExtensions = BankPpsExtensions.INSTANCE;
                TextView inrOnIntlCurrency = getBinding().xINpNt2d;
                Intrinsics.checkNotNullExpressionValue(inrOnIntlCurrency, "inrOnIntlCurrency");
                bankPpsExtensions.gone(inrOnIntlCurrency);
                return;
            }
            getBinding().gmzPK.setText(currency + string);
            getBinding().xINpNt2d.setText(getContext().getString(DfHk7.bank_pps_inr_rupees_with_amount, str));
            BankPpsExtensions bankPpsExtensions2 = BankPpsExtensions.INSTANCE;
            TextView inrOnIntlCurrency2 = getBinding().xINpNt2d;
            Intrinsics.checkNotNullExpressionValue(inrOnIntlCurrency2, "inrOnIntlCurrency");
            bankPpsExtensions2.show(inrOnIntlCurrency2);
        }
    }

    public final void oZ7qYn(final Drawable drawable, final TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        textView.postDelayed(new Runnable() { // from class: R8.Jg4Z0Io9
            @Override // java.lang.Runnable
            public final void run() {
                BankPPSMinimalisticPrimaryCardView.rjljd6i(textView, drawable, this);
            }
        }, 50L);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:96:0x0187  */
    public final void q1ORKN() {
        Context context;
        Object objM429constructorimpl;
        String pcColorCode;
        CharSequence text;
        BankPPSTxnReferenceInfo bankPPSTxnReferenceInfo;
        BankPPSTxnReferenceInfo bankPPSTxnReferenceInfo2;
        BankPPSTxnReferenceInfo bankPPSTxnReferenceInfo3;
        BankPPSTxnReferenceInfo bankPPSTxnReferenceInfo4;
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel;
        String string;
        String receiverInstrumentDesc;
        String receiverInstrumentDesc2;
        String bankInstrumentDesString;
        String receiverInstrumentDesc3;
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel2 = this.i2VlO;
        if (bankPPSPostTransactionUIDataModel2 != null) {
            BankMTPpsUtils bankMTPpsUtils = BankMTPpsUtils.INSTANCE;
            ImageView receiverIv = getBinding().dNE3s;
            Intrinsics.checkNotNullExpressionValue(receiverIv, "receiverIv");
            BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel3 = this.i2VlO;
            String receiversImage = bankPPSPostTransactionUIDataModel3 != null ? bankPPSPostTransactionUIDataModel3.getReceiversImage() : null;
            Context context2 = getContext();
            int i10 = S9Hj6Bxi.bank_pps_profile_logout_pps;
            Drawable drawableOsx7Pl0E = RFQ3AA8.osx7Pl0E(context2, i10);
            Drawable drawableOsx7Pl0E2 = RFQ3AA8.osx7Pl0E(getContext(), i10);
            TextView nameInitialsTv = getBinding().fdmP9GD;
            Intrinsics.checkNotNullExpressionValue(nameInitialsTv, "nameInitialsTv");
            BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel4 = this.i2VlO;
            String receiversName = bankPPSPostTransactionUIDataModel4 != null ? bankPPSPostTransactionUIDataModel4.getReceiversName() : null;
            BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = this.zigsCJW;
            bankMTPpsUtils.loadProfileImage(receiverIv, receiversImage, drawableOsx7Pl0E, drawableOsx7Pl0E2, nameInitialsTv, receiversName, bankPPSPostTxnEventSharedViewModelBankPPS != null ? bankPPSPostTxnEventSharedViewModelBankPPS.getBgColor() : null, (128 & 128) != 0 ? null : null);
            TextView textView = getBinding().i2VlO;
            String receiversName2 = bankPPSPostTransactionUIDataModel2.getReceiversName();
            if (receiversName2 == null) {
                receiversName2 = "";
            }
            textView.setText(receiversName2);
            BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel5 = this.i2VlO;
            String string2 = (bankPPSPostTransactionUIDataModel5 == null || (receiverInstrumentDesc3 = bankPPSPostTransactionUIDataModel5.getReceiverInstrumentDesc()) == null) ? null : StringsKt.trim((CharSequence) receiverInstrumentDesc3).toString();
            if (string2 == null || string2.length() == 0) {
                BankPpsExtensions bankPpsExtensions = BankPpsExtensions.INSTANCE;
                TextView receiverInstrumentDescTv = getBinding().pz7TsV;
                Intrinsics.checkNotNullExpressionValue(receiverInstrumentDescTv, "receiverInstrumentDescTv");
                bankPpsExtensions.gone(receiverInstrumentDescTv);
            } else {
                BankPpsExtensions bankPpsExtensions2 = BankPpsExtensions.INSTANCE;
                TextView receiverInstrumentDescTv2 = getBinding().pz7TsV;
                Intrinsics.checkNotNullExpressionValue(receiverInstrumentDescTv2, "receiverInstrumentDescTv");
                bankPpsExtensions2.show(receiverInstrumentDescTv2);
                BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS2 = this.zigsCJW;
                if ((bankPPSPostTxnEventSharedViewModelBankPPS2 != null ? bankPPSPostTxnEventSharedViewModelBankPPS2.getBankInstrumentDesSpannable() : null) == null) {
                    TextView textView2 = getBinding().pz7TsV;
                    bankPPSPostTransactionUIDataModel = this.i2VlO;
                    if (bankPPSPostTransactionUIDataModel != null || (receiverInstrumentDesc = bankPPSPostTransactionUIDataModel.getReceiverInstrumentDesc()) == null) {
                        string = null;
                    } else {
                        string = StringsKt.trim((CharSequence) receiverInstrumentDesc).toString();
                    }
                    textView2.setText(string);
                    qLLw0g();
                } else {
                    BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS3 = this.zigsCJW;
                    String string3 = (bankPPSPostTxnEventSharedViewModelBankPPS3 == null || (bankInstrumentDesString = bankPPSPostTxnEventSharedViewModelBankPPS3.getBankInstrumentDesString()) == null) ? null : StringsKt.trim((CharSequence) bankInstrumentDesString).toString();
                    BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel6 = this.i2VlO;
                    if (Intrinsics.areEqual(string3, (bankPPSPostTransactionUIDataModel6 == null || (receiverInstrumentDesc2 = bankPPSPostTransactionUIDataModel6.getReceiverInstrumentDesc()) == null) ? null : StringsKt.trim((CharSequence) receiverInstrumentDesc2).toString())) {
                        TextView textView3 = getBinding().pz7TsV;
                        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS4 = this.zigsCJW;
                        textView3.setText(bankPPSPostTxnEventSharedViewModelBankPPS4 != null ? bankPPSPostTxnEventSharedViewModelBankPPS4.getBankInstrumentDesSpannable() : null);
                    } else {
                        TextView textView4 = getBinding().pz7TsV;
                        bankPPSPostTransactionUIDataModel = this.i2VlO;
                        if (bankPPSPostTransactionUIDataModel != null) {
                            string = null;
                        } else {
                            string = null;
                        }
                        textView4.setText(string);
                        qLLw0g();
                    }
                }
            }
            BankPPSTxnMeta bankPPSTxnMeta = bankPPSPostTransactionUIDataModel2.getBankPPSTxnMeta();
            String referenceNo = (bankPPSTxnMeta == null || (bankPPSTxnReferenceInfo4 = bankPPSTxnMeta.getBankPPSTxnReferenceInfo()) == null) ? null : bankPPSTxnReferenceInfo4.getReferenceNo();
            if (referenceNo == null || referenceNo.length() == 0) {
                BankPpsExtensions bankPpsExtensions3 = BankPpsExtensions.INSTANCE;
                TextView RefNumberNe = getBinding().vo5p9AUA;
                Intrinsics.checkNotNullExpressionValue(RefNumberNe, "RefNumberNe");
                bankPpsExtensions3.gone(RefNumberNe);
            } else {
                BankPPSTxnMeta bankPPSTxnMeta2 = bankPPSPostTransactionUIDataModel2.getBankPPSTxnMeta();
                String referenceLabel = (bankPPSTxnMeta2 == null || (bankPPSTxnReferenceInfo3 = bankPPSTxnMeta2.getBankPPSTxnReferenceInfo()) == null) ? null : bankPPSTxnReferenceInfo3.getReferenceLabel();
                if (referenceLabel == null || referenceLabel.length() == 0) {
                    BankPpsExtensions bankPpsExtensions4 = BankPpsExtensions.INSTANCE;
                    TextView RefNumberNe2 = getBinding().vo5p9AUA;
                    Intrinsics.checkNotNullExpressionValue(RefNumberNe2, "RefNumberNe");
                    bankPpsExtensions4.gone(RefNumberNe2);
                } else {
                    TextView textView5 = getBinding().vo5p9AUA;
                    BankPPSTxnMeta bankPPSTxnMeta3 = bankPPSPostTransactionUIDataModel2.getBankPPSTxnMeta();
                    String referenceLabel2 = (bankPPSTxnMeta3 == null || (bankPPSTxnReferenceInfo2 = bankPPSTxnMeta3.getBankPPSTxnReferenceInfo()) == null) ? null : bankPPSTxnReferenceInfo2.getReferenceLabel();
                    BankPPSTxnMeta bankPPSTxnMeta4 = bankPPSPostTransactionUIDataModel2.getBankPPSTxnMeta();
                    textView5.setText(referenceLabel2 + ((bankPPSTxnMeta4 == null || (bankPPSTxnReferenceInfo = bankPPSTxnMeta4.getBankPPSTxnReferenceInfo()) == null) ? null : bankPPSTxnReferenceInfo.getReferenceNo()));
                }
            }
            getBinding().zigsCJW.setText(bankMTPpsUtils.getDateFromMiliSeconds(Long.valueOf(Long.parseLong(bankPPSPostTransactionUIDataModel2.getTimeStamp())), "dd MMM, hh:mm a"));
            TextView textView6 = getBinding().zYD7SXW6;
            Context context3 = getBinding().zYD7SXW6.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            textView6.setText(bankMTPpsUtils.getPrimaryAndSecondaryTxnStatus(context3, bankPPSPostTransactionUIDataModel2.getBankPPSTxnStatus()).getFirst());
            dUI84();
            FjjWA4N binding = getBinding();
            String string4 = (binding == null || (text = binding.gmzPK.getText()) == null) ? null : text.toString();
            if (string4 == null) {
                string4 = "";
            }
            FjjWA4N binding2 = getBinding();
            if (binding2 == null || (context = binding2.gmzPK.getContext()) == null) {
                return;
            }
            String currency = bankPPSPostTransactionUIDataModel2.getCurrency();
            FjjWA4N binding3 = getBinding();
            bankMTPpsUtils.formatAmount(string4, context, currency, binding3 != null ? binding3.gmzPK : null);
            FjjWA4N binding4 = getBinding();
            if (binding4 != null) {
                TextView textView7 = binding4.vskcqLTQ;
                String txnMessage = bankPPSPostTransactionUIDataModel2.getTxnMessage();
                textView7.setText(txnMessage != null ? txnMessage : "");
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel7 = this.i2VlO;
                if (bankPPSPostTransactionUIDataModel7 == null || (pcColorCode = bankPPSPostTransactionUIDataModel7.getPcColorCode()) == null) {
                    pcColorCode = "#ffebef";
                }
                objM429constructorimpl = Result.m429constructorimpl(Integer.valueOf(Color.parseColor(pcColorCode)));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            Integer numValueOf = Integer.valueOf(Color.parseColor("#ffebef"));
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                objM429constructorimpl = numValueOf;
            }
            setCardBackgroundColor(((Number) objM429constructorimpl).intValue());
            TextView textView8 = getBinding().zYD7SXW6;
            BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel8 = this.i2VlO;
            if ((bankPPSPostTransactionUIDataModel8 != null ? bankPPSPostTransactionUIDataModel8.getBankPPSTxnStatus() : null) != BankPPSTxnStatus.FAILURE) {
                textView8.setBackgroundColor(textView8.getResources().getColor(PxxW8Q1.bank_pps_transparent, null));
                textView8.setTextColor(textView8.getResources().getColor(PxxW8Q1.bank_pps_black, null));
            } else {
                textView8.setBackgroundColor(textView8.getResources().getColor(PxxW8Q1.bank_pps_color_fd51549, null));
                textView8.setTextColor(textView8.getResources().getColor(PxxW8Q1.bank_pps_white, null));
            }
        }
    }

    public final void setData(BankPPSPostTransactionUIDataModel data) {
        if (data == null) {
            BankPpsExtensions.INSTANCE.gone(this);
        } else {
            this.i2VlO = data;
            q1ORKN();
        }
    }

    public final void setEventViewModel(BankPPSPostTxnEventSharedViewModelBankPPS eventViewModel) {
        Intrinsics.checkNotNullParameter(eventViewModel, "eventViewModel");
        this.zigsCJW = eventViewModel;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BankPPSMinimalisticPrimaryCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void qLLw0g() {
        Integer receiverInstrumentLogoRes;
        Object objM429constructorimpl;
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = this.i2VlO;
        if (bankPPSPostTransactionUIDataModel == null) {
            return;
        }
        String receiverInstrumentDesc = bankPPSPostTransactionUIDataModel.getReceiverInstrumentDesc();
        String string = receiverInstrumentDesc != null ? StringsKt.trim((CharSequence) receiverInstrumentDesc).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            return;
        }
        final TextView textView = getBinding().pz7TsV;
        Intrinsics.checkNotNullExpressionValue(textView, vCeOCsg.nEsXj);
        Context context = getBinding().njNibPNp.getContext();
        if (bankPPSPostTransactionUIDataModel.getReceiverInstrumentLogoRes() != null && ((receiverInstrumentLogoRes = bankPPSPostTransactionUIDataModel.getReceiverInstrumentLogoRes()) == null || receiverInstrumentLogoRes.intValue() != 0)) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(RFQ3AA8.osx7Pl0E(context, bankPPSPostTransactionUIDataModel.getReceiverInstrumentLogoRes().intValue()));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            final Drawable drawable = (Drawable) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
            if (drawable == null) {
                return;
            }
            textView.post(new Runnable() { // from class: R8.JmXmcSi
                @Override // java.lang.Runnable
                public final void run() {
                    BankPPSMinimalisticPrimaryCardView.zPJpxWz(textView, this, drawable);
                }
            });
            return;
        }
        String receiverInstrumentLogoUrl = bankPPSPostTransactionUIDataModel.getReceiverInstrumentLogoUrl();
        if (receiverInstrumentLogoUrl == null || receiverInstrumentLogoUrl.length() == 0) {
            return;
        }
        VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
        Intrinsics.checkNotNull(context);
        VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = mY3jR.eszJ2B0a(context);
        String receiverInstrumentLogoUrl2 = bankPPSPostTransactionUIDataModel.getReceiverInstrumentLogoUrl();
        Intrinsics.checkNotNull(receiverInstrumentLogoUrl2);
        VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a, receiverInstrumentLogoUrl2, null, 2, null).gbFHS2(null, new Kuh1mAB7(textView, this));
    }

    public /* synthetic */ BankPPSMinimalisticPrimaryCardView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BankPPSMinimalisticPrimaryCardView(final Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.binding = LazyKt.lazy(new Function0() { // from class: R8.AXWzg4r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BankPPSMinimalisticPrimaryCardView.osx7Pl0E(context, this);
            }
        });
    }
}
