package com.paytmbank.ppssdk.widget;

import M8.AfGFIA;
import M8.DfHk7;
import M8.KeEzd6Yp;
import M8.MHwrO;
import M8.S9Hj6Bxi;
import M8.SvaBAkIt;
import M8.UvR31Td;
import M8.VaiTyLF;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.paytmbank.ppssdk.helper.BankPPSMtPPSGTMHelper;
import com.paytmbank.ppssdk.model.BankPPSPostTransactionUIDataModel;
import com.paytmbank.ppssdk.model.BankPPSShareReceipt;
import com.paytmbank.ppssdk.model.BankPPSTxnMeta;
import com.paytmbank.ppssdk.model.BankPPSTxnReferenceInfo;
import com.paytmbank.ppssdk.model.ppsEnum.BanKPPSBottomLogoType;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSSourceVertical;
import com.paytmbank.ppssdk.util.BankMTPpsConstants;
import com.paytmbank.ppssdk.util.BankMTPpsUtils;
import com.paytmbank.ppssdk.util.BankPPSEnglishNumberToWords;
import com.paytmbank.ppssdk.util.BankPpsExtensions;
import com.paytmbank.ppssdk.widget.BankPPSShareView;
import fc6oya3h.RFQ3AA8;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import qxqs40.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/paytmbank/ppssdk/widget/BankPPSShareView;", "Landroidx/cardview/widget/CardView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/paytmbank/ppssdk/model/BankPPSPostTransactionUIDataModel;", "data", "", "setData", "(Lcom/paytmbank/ppssdk/model/BankPPSPostTransactionUIDataModel;)V", "Lcom/paytmbank/ppssdk/model/BankPPSShareReceipt;", "bankPPSShareReceiptData", "setPayerData", "(Lcom/paytmbank/ppssdk/model/BankPPSShareReceipt;)V", "LM8/MHwrO;", "zigsCJW", "Lkotlin/Lazy;", "getBinding", "()LM8/MHwrO;", "binding", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankPPSShareView extends CardView {
    public BankPPSPostTransactionUIDataModel i2VlO;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final Lazy binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BankPPSShareView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MHwrO getBinding() {
        return (MHwrO) this.binding.getValue();
    }

    public static final MHwrO osx7Pl0E(Context context, BankPPSShareView bankPPSShareView) {
        View viewEszJ2B0a;
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        View viewInflate = ((LayoutInflater) systemService).inflate(SvaBAkIt.bank_pps_success_share_layout, (ViewGroup) bankPPSShareView, false);
        bankPPSShareView.addView(viewInflate);
        int i10 = KeEzd6Yp.amountBarrier;
        if (((Barrier) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
            i10 = KeEzd6Yp.amountInWordsTv;
            TextView textView = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
            if (textView != null) {
                i10 = KeEzd6Yp.amountTv;
                TextView textView2 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                if (textView2 != null && (viewEszJ2B0a = AAnYcst.eszJ2B0a(viewInflate, (i10 = KeEzd6Yp.bottomLines))) != null) {
                    int i11 = KeEzd6Yp.rel_light_blue;
                    if (AAnYcst.eszJ2B0a(viewEszJ2B0a, i11) == null) {
                        throw new NullPointerException("Missing required view with ID: ".concat(viewEszJ2B0a.getResources().getResourceName(i11)));
                    }
                    i10 = KeEzd6Yp.commentTv;
                    TextView textView3 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                    if (textView3 != null) {
                        i10 = KeEzd6Yp.dateTimeTv;
                        TextView textView4 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                        if (textView4 != null) {
                            i10 = KeEzd6Yp.divider;
                            if (AAnYcst.eszJ2B0a(viewInflate, i10) != null) {
                                i10 = KeEzd6Yp.endFortyVerticalGl;
                                if (((Guideline) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                    i10 = KeEzd6Yp.endTenPerGl;
                                    if (((Guideline) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                        i10 = KeEzd6Yp.endVerticalGl;
                                        if (((Guideline) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                            i10 = KeEzd6Yp.fromTv;
                                            if (((TextView) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                                i10 = KeEzd6Yp.paytmLogoIv;
                                                ImageView imageView = (ImageView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                                if (imageView != null) {
                                                    i10 = KeEzd6Yp.receiptOutletView;
                                                    if (AAnYcst.eszJ2B0a(viewInflate, i10) != null) {
                                                        i10 = KeEzd6Yp.receiptView;
                                                        if (((BankPPSPaperCutReceiptView) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                                            i10 = KeEzd6Yp.receiverInitialsTv;
                                                            TextView textView5 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                                            if (textView5 != null) {
                                                                i10 = KeEzd6Yp.receiverInstrumentDesTv;
                                                                TextView textView6 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                                                if (textView6 != null) {
                                                                    i10 = KeEzd6Yp.receiverInstrumentLogoIv;
                                                                    ImageView imageView2 = (ImageView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                                                    if (imageView2 != null) {
                                                                        i10 = KeEzd6Yp.receiverNameTv;
                                                                        TextView textView7 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                                                        if (textView7 != null) {
                                                                            i10 = KeEzd6Yp.referenceIdTv;
                                                                            TextView textView8 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                                                            if (textView8 != null) {
                                                                                i10 = KeEzd6Yp.senderInitialsTv;
                                                                                TextView textView9 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                                                                if (textView9 != null) {
                                                                                    i10 = KeEzd6Yp.senderInstrumentDesTv;
                                                                                    TextView textView10 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                                                                    if (textView10 != null) {
                                                                                        i10 = KeEzd6Yp.senderInstrumentLogoIv;
                                                                                        ImageView imageView3 = (ImageView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                                                                        if (imageView3 != null) {
                                                                                            i10 = KeEzd6Yp.senderNameTv;
                                                                                            TextView textView11 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                                                                            if (textView11 != null) {
                                                                                                i10 = KeEzd6Yp.shareableSuccessCl;
                                                                                                if (((ConstraintLayout) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                                                                                    ScrollView scrollView = (ScrollView) viewInflate;
                                                                                                    i10 = KeEzd6Yp.spacer;
                                                                                                    if (AAnYcst.eszJ2B0a(viewInflate, i10) != null) {
                                                                                                        i10 = KeEzd6Yp.startFortyVerticalGl;
                                                                                                        if (((Guideline) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                                                                                            i10 = KeEzd6Yp.startTenPerGl;
                                                                                                            if (((Guideline) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                                                                                                i10 = KeEzd6Yp.startVerticalGl;
                                                                                                                if (((Guideline) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                                                                                                    i10 = KeEzd6Yp.statusIv;
                                                                                                                    if (((ImageView) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                                                                                                        i10 = KeEzd6Yp.successCv;
                                                                                                                        if (((CardView) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                                                                                                            i10 = KeEzd6Yp.successMsgTv;
                                                                                                                            if (((TextView) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                                                                                                                i10 = KeEzd6Yp.toTv;
                                                                                                                                if (((TextView) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                                                                                                                    i10 = KeEzd6Yp.txtPoweredBylogo;
                                                                                                                                    TextView textView12 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                                                                                                                    if (textView12 != null) {
                                                                                                                                        return new MHwrO(scrollView, textView, textView2, textView3, textView4, imageView, textView5, textView6, imageView2, textView7, textView8, textView9, textView10, imageView3, textView11, textView12);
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
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i10)));
    }

    public final void oZ7qYn() {
        String str;
        HashMap<String, String> extraInfo;
        String receiversImage;
        Integer receiverInstrumentLogoRes;
        ArrayList<String> bottomLogos;
        ArrayList<String> bottomLogos2;
        ArrayList<String> bottomLogos3;
        BankPPSTxnReferenceInfo bankPPSTxnReferenceInfo;
        setVisibility(4);
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = this.i2VlO;
        if (bankPPSPostTransactionUIDataModel != null) {
            MHwrO binding = getBinding();
            Context context = getBinding().fdmP9GD.getContext();
            if (context != null) {
                if (bankPPSPostTransactionUIDataModel.getSource() == BankPPSSourceVertical.P2P || bankPPSPostTransactionUIDataModel.getSource() == BankPPSSourceVertical.WALLET) {
                    BankMTPpsUtils bankMTPpsUtils = BankMTPpsUtils.INSTANCE;
                    UvR31Td uvR31Td = UvR31Td.PPBL_PAYTM_COLORED;
                    ImageView paytmLogoIv = getBinding().fdmP9GD;
                    Intrinsics.checkNotNullExpressionValue(paytmLogoIv, "paytmLogoIv");
                    bankMTPpsUtils.renderLogofromUrl(context, uvR31Td, paytmLogoIv);
                } else {
                    BankMTPpsUtils bankMTPpsUtils2 = BankMTPpsUtils.INSTANCE;
                    UvR31Td uvR31Td2 = UvR31Td.PAYTM_COLORED;
                    ImageView paytmLogoIv2 = getBinding().fdmP9GD;
                    Intrinsics.checkNotNullExpressionValue(paytmLogoIv2, "paytmLogoIv");
                    bankMTPpsUtils2.renderLogofromUrl(context, uvR31Td2, paytmLogoIv2);
                }
            }
            binding.gmzPK.setText(getContext().getString(DfHk7.bank_pps_rupees_with_amount, bankPPSPostTransactionUIDataModel.getAmountInInr()));
            TextView textView = binding.vo5p9AUA;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = getContext().getString(DfHk7.bank_pps_amount_in_words_placeholder);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str2 = String.format(string, Arrays.copyOf(new Object[]{BankPPSEnglishNumberToWords.INSTANCE.convert(bankPPSPostTransactionUIDataModel.getAmountInInr())}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            textView.setText(str2);
            BankMTPpsUtils bankMTPpsUtils3 = BankMTPpsUtils.INSTANCE;
            String string2 = getBinding().gmzPK.getText().toString();
            Context context2 = getBinding().gmzPK.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            String str3 = null;
            bankMTPpsUtils3.formatAmount(string2, context2, null, getBinding().gmzPK);
            TextView textView2 = binding.i2VlO;
            BankPpsExtensions bankPpsExtensions = BankPpsExtensions.INSTANCE;
            textView2.setText(bankPpsExtensions.toCamelCase(bankPPSPostTransactionUIDataModel.getReceiversName()));
            TextView receiverInstrumentDesTv = binding.pz7TsV;
            Intrinsics.checkNotNullExpressionValue(receiverInstrumentDesTv, "receiverInstrumentDesTv");
            bankPpsExtensions.setOrHideText(receiverInstrumentDesTv, bankPPSPostTransactionUIDataModel.getReceiverInstrumentDesc());
            if (!TextUtils.isEmpty(bankPPSPostTransactionUIDataModel.getTxnMessage()) && !StringsKt.equals(bankPPSPostTransactionUIDataModel.getTxnMessage(), "NA", true)) {
                str = "\"" + bankPPSPostTransactionUIDataModel.getTxnMessage() + "\"";
            } else if (!TextUtils.isEmpty(bankPPSPostTransactionUIDataModel.getTxnMessage()) || TextUtils.isEmpty(bankPPSPostTransactionUIDataModel.getCommentMessage())) {
                str = "";
            } else {
                str = "\"" + bankPPSPostTransactionUIDataModel.getCommentMessage() + "\"";
            }
            if (str.length() == 0) {
                TextView commentTv = binding.zYD7SXW6;
                Intrinsics.checkNotNullExpressionValue(commentTv, "commentTv");
                bankPpsExtensions.gone(commentTv);
            } else {
                binding.zYD7SXW6.setText(str);
                TextView commentTv2 = binding.zYD7SXW6;
                Intrinsics.checkNotNullExpressionValue(commentTv2, "commentTv");
                bankPpsExtensions.show(commentTv2);
            }
            binding.xINpNt2d.setText(bankMTPpsUtils3.getDateFromMiliSeconds(Long.valueOf(Long.parseLong(bankPPSPostTransactionUIDataModel.getTimeStamp())), "dd MMM yyyy , hh:mm aa"));
            BankPPSTxnMeta bankPPSTxnMeta = bankPPSPostTransactionUIDataModel.getBankPPSTxnMeta();
            if (bankPPSTxnMeta != null && (bankPPSTxnReferenceInfo = bankPPSTxnMeta.getBankPPSTxnReferenceInfo()) != null) {
                binding.zigsCJW.setText(bankMTPpsUtils3.formatReferenceNumberToPartiallyBold(bankPPSTxnReferenceInfo.getReferenceLabel(), bankPPSTxnReferenceInfo.getReferenceNo()));
            }
            String receiverInstrumentLogoUrl = bankPPSPostTransactionUIDataModel.getReceiverInstrumentLogoUrl();
            if (receiverInstrumentLogoUrl == null || receiverInstrumentLogoUrl.length() == 0) {
                if (bankPPSPostTransactionUIDataModel.getReceiverInstrumentLogoRes() != null && ((receiverInstrumentLogoRes = bankPPSPostTransactionUIDataModel.getReceiverInstrumentLogoRes()) == null || receiverInstrumentLogoRes.intValue() != 0)) {
                    Integer receiverInstrumentLogoRes2 = bankPPSPostTransactionUIDataModel.getReceiverInstrumentLogoRes();
                    ImageView receiverInstrumentLogoIv = binding.dNE3s;
                    Intrinsics.checkNotNullExpressionValue(receiverInstrumentLogoIv, "receiverInstrumentLogoIv");
                    bankMTPpsUtils3.loadImage(receiverInstrumentLogoRes2, receiverInstrumentLogoIv);
                } else if (bankPPSPostTransactionUIDataModel.getSource() != BankPPSSourceVertical.P2M || (receiversImage = bankPPSPostTransactionUIDataModel.getReceiversImage()) == null || receiversImage.length() == 0) {
                    ImageView receiverInstrumentLogoIv2 = getBinding().dNE3s;
                    Intrinsics.checkNotNullExpressionValue(receiverInstrumentLogoIv2, "receiverInstrumentLogoIv");
                    BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel2 = this.i2VlO;
                    String receiverInstrumentLogoUrl2 = bankPPSPostTransactionUIDataModel2 != null ? bankPPSPostTransactionUIDataModel2.getReceiverInstrumentLogoUrl() : null;
                    Context context3 = getContext();
                    int i10 = S9Hj6Bxi.bank_pps_profile_logout_pps;
                    Drawable drawableOsx7Pl0E = RFQ3AA8.osx7Pl0E(context3, i10);
                    Drawable drawableOsx7Pl0E2 = RFQ3AA8.osx7Pl0E(getContext(), i10);
                    TextView receiverInitialsTv = getBinding().vskcqLTQ;
                    Intrinsics.checkNotNullExpressionValue(receiverInitialsTv, "receiverInitialsTv");
                    BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel3 = this.i2VlO;
                    String receiversName = bankPPSPostTransactionUIDataModel3 != null ? bankPPSPostTransactionUIDataModel3.getReceiversName() : null;
                    BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel4 = this.i2VlO;
                    if (bankPPSPostTransactionUIDataModel4 != null && (extraInfo = bankPPSPostTransactionUIDataModel4.getExtraInfo()) != null) {
                        str3 = extraInfo.get("profile_bg_color");
                    }
                    bankMTPpsUtils3.loadProfileImage(receiverInstrumentLogoIv2, receiverInstrumentLogoUrl2, drawableOsx7Pl0E, drawableOsx7Pl0E2, receiverInitialsTv, receiversName, str3, (128 & 128) != 0 ? null : null);
                } else {
                    String receiversImage2 = bankPPSPostTransactionUIDataModel.getReceiversImage();
                    if (receiversImage2 != null) {
                        ImageView receiverInstrumentLogoIv3 = binding.dNE3s;
                        Intrinsics.checkNotNullExpressionValue(receiverInstrumentLogoIv3, "receiverInstrumentLogoIv");
                        bankMTPpsUtils3.loadImage(receiversImage2, receiverInstrumentLogoIv3);
                    }
                }
            } else if (bankPPSPostTransactionUIDataModel.getReceiverInstrumentLogoUrl() != null) {
                String receiverInstrumentLogoUrl3 = bankPPSPostTransactionUIDataModel.getReceiverInstrumentLogoUrl();
                ImageView receiverInstrumentLogoIv4 = binding.dNE3s;
                Intrinsics.checkNotNullExpressionValue(receiverInstrumentLogoIv4, "receiverInstrumentLogoIv");
                bankMTPpsUtils3.loadImage(receiverInstrumentLogoUrl3, receiverInstrumentLogoIv4);
            }
            if (!BankPPSMtPPSGTMHelper.INSTANCE.showLogoPostPostPaymentScreen()) {
                TextView txtPoweredBylogo = getBinding().sRtu3PUY;
                Intrinsics.checkNotNullExpressionValue(txtPoweredBylogo, "txtPoweredBylogo");
                bankPpsExtensions.gone(txtPoweredBylogo);
                return;
            }
            BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel5 = this.i2VlO;
            if (bankPPSPostTransactionUIDataModel5 != null && (bottomLogos3 = bankPPSPostTransactionUIDataModel5.getBottomLogos()) != null && bottomLogos3.contains("PPBL")) {
                rjljd6i(BanKPPSBottomLogoType.PPBL);
                return;
            }
            BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel6 = this.i2VlO;
            if (bankPPSPostTransactionUIDataModel6 != null && (bottomLogos2 = bankPPSPostTransactionUIDataModel6.getBottomLogos()) != null && bottomLogos2.contains("PPBL_UPI")) {
                rjljd6i(BanKPPSBottomLogoType.PPBL_UPI);
                return;
            }
            BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel7 = this.i2VlO;
            if (bankPPSPostTransactionUIDataModel7 != null && (bottomLogos = bankPPSPostTransactionUIDataModel7.getBottomLogos()) != null && bottomLogos.contains("PPBL_UPI_RUPAY")) {
                rjljd6i(BanKPPSBottomLogoType.PPBL_UPI_RUPAY);
                return;
            }
            TextView txtPoweredBylogo2 = getBinding().sRtu3PUY;
            Intrinsics.checkNotNullExpressionValue(txtPoweredBylogo2, "txtPoweredBylogo");
            bankPpsExtensions.gone(txtPoweredBylogo2);
        }
    }

    public final void rjljd6i(BanKPPSBottomLogoType banKPPSBottomLogoType) {
        Context context;
        MHwrO binding = getBinding();
        if (binding == null || (context = binding.sRtu3PUY.getContext()) == null) {
            return;
        }
        AfGFIA.aXYSYCVY(context, BankMTPpsUtils.INSTANCE.getLogoUrlFromBottomLogoType(banKPPSBottomLogoType), new VaiTyLF(this));
    }

    public final void setData(BankPPSPostTransactionUIDataModel data) {
        if (data == null) {
            BankPpsExtensions.INSTANCE.gone(this);
        } else {
            this.i2VlO = data;
            oZ7qYn();
        }
    }

    public final void setPayerData(BankPPSShareReceipt bankPPSShareReceiptData) {
        if (bankPPSShareReceiptData != null) {
            MHwrO binding = getBinding();
            TextView textView = binding.cOkM2;
            BankPpsExtensions bankPpsExtensions = BankPpsExtensions.INSTANCE;
            textView.setText(bankPpsExtensions.toCamelCase(bankPPSShareReceiptData.getSenderName()));
            TextView senderInstrumentDesTv = binding.bBHqyf;
            Intrinsics.checkNotNullExpressionValue(senderInstrumentDesTv, "senderInstrumentDesTv");
            bankPpsExtensions.setOrHideText(senderInstrumentDesTv, bankPPSShareReceiptData.getSenderInstrumentDesc());
            BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = this.i2VlO;
            if ((bankPPSPostTransactionUIDataModel != null ? bankPPSPostTransactionUIDataModel.getSource() : null) == BankPPSSourceVertical.P2M) {
                BankMTPpsUtils bankMTPpsUtils = BankMTPpsUtils.INSTANCE;
                ImageView senderInstrumentLogoIv = getBinding().xnFvJEz;
                Intrinsics.checkNotNullExpressionValue(senderInstrumentLogoIv, "senderInstrumentLogoIv");
                String senderLogoURL = bankPPSShareReceiptData.getSenderLogoURL();
                Drawable drawableOsx7Pl0E = RFQ3AA8.osx7Pl0E(getContext(), S9Hj6Bxi.bank_pps_profile_logout_pps);
                Drawable drawableOsx7Pl0E2 = RFQ3AA8.osx7Pl0E(getContext(), S9Hj6Bxi.bank_pps_bg_bank_pps_primary_white_btn);
                TextView senderInitialsTv = getBinding().ca3iT;
                Intrinsics.checkNotNullExpressionValue(senderInitialsTv, "senderInitialsTv");
                bankMTPpsUtils.loadProfileImage(senderInstrumentLogoIv, senderLogoURL, drawableOsx7Pl0E, drawableOsx7Pl0E2, senderInitialsTv, bankPPSShareReceiptData.getSenderName(), null, (128 & 128) != 0 ? null : null);
                return;
            }
            String senderIfsc = bankPPSShareReceiptData.getSenderIfsc();
            if (senderIfsc == null || senderIfsc.length() == 0) {
                return;
            }
            BankMTPpsUtils bankMTPpsUtils2 = BankMTPpsUtils.INSTANCE;
            ImageView senderInstrumentLogoIv2 = binding.xnFvJEz;
            Intrinsics.checkNotNullExpressionValue(senderInstrumentLogoIv2, "senderInstrumentLogoIv");
            String senderIfsc2 = bankPPSShareReceiptData.getSenderIfsc();
            if (senderIfsc2 == null) {
                senderIfsc2 = "";
            }
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            bankMTPpsUtils2.setBankIconForReceipt(senderInstrumentLogoIv2, senderIfsc2, context, BankMTPpsConstants.BANK_PPS_SCREEN_NAME);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BankPPSShareView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ BankPPSShareView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BankPPSShareView(final Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.binding = LazyKt.lazy(new Function0() { // from class: R8.XR9Xco
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BankPPSShareView.osx7Pl0E(context, this);
            }
        });
    }
}
