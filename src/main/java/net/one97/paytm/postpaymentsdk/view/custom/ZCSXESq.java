package net.one97.paytm.postpaymentsdk.view.custom;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.postpaymentsdk.model.CTA;
import net.one97.paytm.postpaymentsdk.model.InternationalTxnDetails;
import net.one97.paytm.postpaymentsdk.model.MetaInfo;
import net.one97.paytm.postpaymentsdk.model.PaymentBreakupCard;
import net.one97.paytm.postpaymentsdk.model.PaymentBreakupNote;
import net.one97.paytm.postpaymentsdk.model.PaymentBreakupRow;
import net.one97.paytm.postpaymentsdk.model.PaymentSummaryCard;
import net.one97.paytm.postpaymentsdk.model.PaymentSummarySection;
import net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel;
import net.one97.paytm.postpaymentsdk.model.TxnMeta;
import net.one97.paytm.postpaymentsdk.model.TxnReferenceInfo;
import net.one97.paytm.postpaymentsdk.model.p002enum.TransactionStatus;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class ZCSXESq {
    public static final ZCSXESq eszJ2B0a = new ZCSXESq();

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[TransactionStatus.values().length];
            try {
                iArr[TransactionStatus.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TransactionStatus.FAILURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TransactionStatus.PENDING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TransactionStatus.PROCESSING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TransactionStatus.DEEMED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            eszJ2B0a = iArr;
        }
    }

    public final String aXYSYCVY(Context context, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        TxnMeta txnMeta;
        String txnStatusHeader;
        ArrayList<TxnMeta> txnMeta2 = postPaymentTransactionUIDataModel.getTxnMeta();
        if (txnMeta2 != null && (txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) txnMeta2)) != null && (txnStatusHeader = txnMeta.getTxnStatusHeader()) != null) {
            if (StringsKt.isBlank(txnStatusHeader)) {
                txnStatusHeader = null;
            }
            if (txnStatusHeader != null) {
                return txnStatusHeader;
            }
        }
        int i10 = MY3jR.eszJ2B0a[postPaymentTransactionUIDataModel.getTxnStatus().ordinal()];
        if (i10 == 1) {
            String string = context.getString(Sk.GU39Hcg.pps_primary_card_revamp_status_paid_successfully);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (i10 == 2) {
            String string2 = context.getString(Sk.GU39Hcg.pps_timeline_status_failed);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        if (i10 == 3) {
            String string3 = context.getString(Sk.GU39Hcg.pps_timeline_status_pending);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        }
        if (i10 == 4) {
            String string4 = context.getString(Sk.GU39Hcg.processing_title);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            return string4;
        }
        if (i10 != 5) {
            String string5 = context.getString(Sk.GU39Hcg.pps_primary_card_revamp_status_paid_successfully);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            return string5;
        }
        String string6 = context.getString(Sk.GU39Hcg.pps_payment_successful);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        return string6;
    }

    /* JADX WARN: Code duplicated, block: B:151:0x0231  */
    /* JADX WARN: Code duplicated, block: B:196:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:198:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:199:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:210:0x030e A[PHI: r5
  0x030e: PHI (r5v30 java.lang.String) = (r5v18 java.lang.String), (r5v33 java.lang.String) binds: [B:212:0x0325, B:208:0x030b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:211:0x0311  */
    /* JADX WARN: Code duplicated, block: B:213:0x0327  */
    /* JADX WARN: Code duplicated, block: B:221:0x0342  */
    /* JADX WARN: Code duplicated, block: B:229:0x036b  */
    /* JADX WARN: Code duplicated, block: B:232:0x0379  */
    /* JADX WARN: Code duplicated, block: B:233:0x037c  */
    /* JADX WARN: Code duplicated, block: B:236:0x038c  */
    /* JADX WARN: Code duplicated, block: B:237:0x0397  */
    /* JADX WARN: Code duplicated, block: B:240:0x039f  */
    /* JADX WARN: Code duplicated, block: B:241:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:244:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:250:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:259:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:267:0x0401  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ee  */
    public final Kzoay5 eszJ2B0a(Context context, PostPaymentTransactionUIDataModel data, boolean z10, boolean z11) {
        PaymentSummaryCard paymentSummaryCardAXYSYCVY;
        PaymentBreakupCard paymentBreakupCard;
        String string;
        String string2;
        String string3;
        String str;
        String str2;
        String str3;
        String string4;
        String timestamp;
        String dateFromMiliSeconds;
        String str4;
        String receiverInstrumentLogoUrl;
        String str5;
        HashMap<String, String> extraInfo;
        String str6;
        boolean z12;
        HashMap<String, String> extraInfo2;
        String str7;
        HashMap<String, String> extraInfo3;
        String str8;
        List ctaList;
        boolean z13;
        String str9;
        String payerLogoUrl;
        String str10;
        String string5;
        String payeeBankUrl;
        String string6;
        String str11;
        String string7;
        String currency;
        String string8;
        String string9;
        String referenceLabel;
        AjKBk ajKBk;
        TxnMeta txnMeta;
        TxnMeta txnMeta2;
        String subtitle;
        String tag;
        PaymentBreakupNote note;
        String text;
        String value;
        List listEmptyList;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        PaymentSummaryCard paymentSummaryCardXaBTL6e = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a.xaBTL6e(data.getPaymentSummaryCard());
        if (paymentSummaryCardXaBTL6e != null) {
            List sections = paymentSummaryCardXaBTL6e.getSections();
            if (sections != null) {
                listEmptyList = new ArrayList();
                for (Object obj : sections) {
                    List rows = ((PaymentSummarySection) obj).getRows();
                    if (!(rows == null || rows.isEmpty())) {
                        listEmptyList.add(obj);
                    }
                }
            } else {
                listEmptyList = null;
            }
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            List list = listEmptyList;
            paymentSummaryCardAXYSYCVY = list.isEmpty() ? null : PaymentSummaryCard.aXYSYCVY(paymentSummaryCardXaBTL6e, null, null, null, null, list, 15, null);
        } else {
            paymentSummaryCardAXYSYCVY = null;
        }
        PaymentBreakupCard paymentBreakupCardFxjjp3L = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a.fxjjp3L(data.getPaymentBreakupCard());
        if (paymentBreakupCardFxjjp3L == null) {
            paymentBreakupCard = null;
        } else {
            String title = paymentBreakupCardFxjjp3L.getTitle();
            if ((title == null || StringsKt.isBlank(title)) && ((tag = paymentBreakupCardFxjjp3L.getTag()) == null || StringsKt.isBlank(tag))) {
                List rows2 = paymentBreakupCardFxjjp3L.getRows();
                if (rows2 != null) {
                    List list2 = rows2;
                    if ((list2 instanceof Collection) && list2.isEmpty()) {
                        note = paymentBreakupCardFxjjp3L.getNote();
                        if (note != null) {
                            text = note.getText();
                        } else {
                            text = null;
                        }
                        if (text != null) {
                        }
                        paymentBreakupCard = null;
                    } else {
                        Iterator it2 = list2.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                PaymentBreakupRow paymentBreakupRow = (PaymentBreakupRow) it2.next();
                                String label = paymentBreakupRow.getLabel();
                                if ((label == null || StringsKt.isBlank(label)) && ((value = paymentBreakupRow.getValue()) == null || StringsKt.isBlank(value))) {
                                }
                            } else {
                                note = paymentBreakupCardFxjjp3L.getNote();
                                if (note != null) {
                                    text = note.getText();
                                } else {
                                    text = null;
                                }
                                if (text != null || StringsKt.isBlank(text)) {
                                    paymentBreakupCard = null;
                                }
                            }
                        }
                    }
                } else {
                    note = paymentBreakupCardFxjjp3L.getNote();
                    if (note != null) {
                        text = note.getText();
                    } else {
                        text = null;
                    }
                    if (text != null) {
                    }
                    paymentBreakupCard = null;
                }
            }
            paymentBreakupCard = paymentBreakupCardFxjjp3L;
        }
        if (paymentSummaryCardXaBTL6e == null || (subtitle = paymentSummaryCardXaBTL6e.getSubtitle()) == null || (string = StringsKt.trim((CharSequence) subtitle).toString()) == null || string.length() <= 0) {
            string = null;
        }
        String receiverInstrumentDesc = data.getReceiverInstrumentDesc();
        if (receiverInstrumentDesc == null || (string2 = StringsKt.trim((CharSequence) receiverInstrumentDesc).toString()) == null || string2.length() <= 0) {
            string2 = null;
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{data.getReceiverTitlePrefix(), data.getReceiversName()}), " ", null, null, 0, null, null, 62, null);
        String str12 = string == null ? Wk.MY3jR.eszJ2B0a.bJd1xA(context) ? string2 : null : string;
        ArrayList<TxnMeta> txnMeta3 = data.getTxnMeta();
        TxnReferenceInfo txnReferenceInfo = (txnMeta3 == null || (txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) txnMeta3)) == null) ? null : txnMeta2.getTxnReferenceInfo();
        Intrinsics.checkNotNullExpressionValue(context.getString(Sk.GU39Hcg.pps_ref_no), "getString(...)");
        String refRrn = data.getRefRrn();
        if (refRrn == null || (string3 = StringsKt.trim((CharSequence) refRrn).toString()) == null || string3.length() <= 0) {
            string3 = null;
        }
        Pair pairLAA5v0F = string3 != null ? net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a.lAA5v0F(string3, "") : null;
        String str13 = pairLAA5v0F != null ? (String) pairLAA5v0F.getFirst() : null;
        String str14 = pairLAA5v0F != null ? (String) pairLAA5v0F.getSecond() : null;
        ArrayList<TxnMeta> txnMeta4 = data.getTxnMeta();
        List<MetaInfo> metaInfo = (txnMeta4 == null || (txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) txnMeta4)) == null) ? null : txnMeta.getMetaInfo();
        if (metaInfo == null) {
            metaInfo = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (MetaInfo metaInfo2 : metaInfo) {
            String label2 = metaInfo2.getLabel();
            String string10 = label2 != null ? StringsKt.trim((CharSequence) label2).toString() : null;
            if (string10 == null) {
                string10 = "";
            }
            if (string10.length() == 0) {
                ajKBk = null;
            } else {
                String label3 = metaInfo2.getLabel();
                CTA cta = metaInfo2.getCta();
                ajKBk = new AjKBk(label3, cta != null ? cta.getLabel() : null);
            }
            if (ajKBk != null) {
                arrayList.add(ajKBk);
            }
        }
        if (txnReferenceInfo == null || (referenceLabel = txnReferenceInfo.getReferenceLabel()) == null) {
            str = str13;
        } else {
            if (StringsKt.isBlank(referenceLabel)) {
                referenceLabel = null;
            }
            if (referenceLabel == null) {
                str = str13;
            } else {
                str = referenceLabel;
            }
        }
        String commentMessage = data.getCommentMessage();
        String str15 = (commentMessage == null || (string9 = StringsKt.trim((CharSequence) commentMessage).toString()) == null || string9.length() <= 0) ? null : string9;
        boolean z14 = (paymentSummaryCardAXYSYCVY == null && str14 == null && arrayList.isEmpty() && str15 == null) ? false : true;
        Integer numGUh8W = Wk.MY3jR.eszJ2B0a.xAepMXB(context) ? net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a.gUh8W(context, data.getVerifiedMerchantLogo()) : null;
        String amountInForeignCurrency = data.getAmountInForeignCurrency();
        String string11 = amountInForeignCurrency != null ? StringsKt.trim((CharSequence) amountInForeignCurrency).toString() : null;
        boolean z15 = string11 == null || string11.length() == 0;
        boolean z16 = !z15;
        if (!z15) {
            if (string11 == null) {
                str2 = "";
            }
            if (!z15 || (currency = data.getCurrency()) == null || (string8 = StringsKt.trim((CharSequence) currency).toString()) == null || string8.length() <= 0) {
                str3 = null;
            } else {
                str3 = string8;
            }
            if (z15) {
                string4 = null;
            } else {
                string4 = context.getString(Sk.GU39Hcg.rupees_with_amount, StringsKt.trim((CharSequence) data.getAmountInInr()).toString());
            }
            timestamp = data.getTimestamp();
            if (timestamp != null || (dateFromMiliSeconds = StringsKt.trim((CharSequence) timestamp).toString()) == null) {
                net.one97.paytm.postpaymentsdk.util.O5Z56VT6 o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                dateFromMiliSeconds = o5z56vt6.getDateFromMiliSeconds(Long.valueOf(o5z56vt6.lLajV96G(data.getTimeStamp())), "dd MMM, hh:mm a");
                if (dateFromMiliSeconds == null) {
                    str4 = "";
                } else {
                    str4 = dateFromMiliSeconds;
                }
            } else {
                if (dateFromMiliSeconds.length() <= 0) {
                    dateFromMiliSeconds = null;
                }
                if (dateFromMiliSeconds == null) {
                    net.one97.paytm.postpaymentsdk.util.O5Z56VT6 o5z56vt7 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                    dateFromMiliSeconds = o5z56vt7.getDateFromMiliSeconds(Long.valueOf(o5z56vt7.lLajV96G(data.getTimeStamp())), "dd MMM, hh:mm a");
                    if (dateFromMiliSeconds == null) {
                        str4 = "";
                    } else {
                        str4 = dateFromMiliSeconds;
                    }
                } else {
                    str4 = dateFromMiliSeconds;
                }
            }
            receiverInstrumentLogoUrl = data.getReceiverInstrumentLogoUrl();
            if (receiverInstrumentLogoUrl != null || (string7 = StringsKt.trim((CharSequence) receiverInstrumentLogoUrl).toString()) == null || string7.length() <= 0) {
                str5 = null;
            } else {
                str5 = string7;
            }
            Integer numGUh8W2 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a.gUh8W(context, data.getReceiverInstrumentLogoRes());
            InternationalTxnDetails intTxnDetails = data.getIntTxnDetails();
            extraInfo = data.getExtraInfo();
            if (extraInfo != null || (str11 = extraInfo.get("convenience_fee_hint")) == null || StringsKt.isBlank(str11)) {
                str6 = null;
            } else {
                str6 = str11;
            }
            String strAXYSYCVY = aXYSYCVY(context, data);
            if (data.getTxnStatus() == TransactionStatus.SUCCESS) {
                z12 = true;
            } else {
                z12 = false;
            }
            String receiversImage = data.getReceiversImage();
            String receiversName = data.getReceiversName();
            extraInfo2 = data.getExtraInfo();
            if (extraInfo2 != null) {
                str7 = extraInfo2.get("profile_bg_color");
            } else {
                str7 = null;
            }
            extraInfo3 = data.getExtraInfo();
            if (extraInfo3 != null) {
                str8 = extraInfo3.get(PostPaymentConstants.KEY_PROFILE_TEXT_COLOR);
            } else {
                str8 = null;
            }
            ctaList = data.getCtaList();
            if (ctaList == null) {
                ctaList = CollectionsKt.emptyList();
            }
            List list3 = ctaList;
            if (data.isUPILiteExpEnabled() || data.getTxnStatus() == TransactionStatus.PROCESSING) {
                z13 = false;
            } else {
                z13 = true;
            }
            if (paymentSummaryCardXaBTL6e != null || (payeeBankUrl = paymentSummaryCardXaBTL6e.getPayeeBankUrl()) == null || (string6 = StringsKt.trim((CharSequence) payeeBankUrl).toString()) == null || string6.length() <= 0) {
                str9 = null;
            } else {
                str9 = string6;
            }
            payerLogoUrl = data.getPayerLogoUrl();
            if (payerLogoUrl != null || (string5 = StringsKt.trim((CharSequence) payerLogoUrl).toString()) == null || string5.length() <= 0) {
                str10 = null;
            } else {
                str10 = string5;
            }
            return new Kzoay5(strJoinToString$default, str12, str5, numGUh8W2, str2, z16, str3, string4, intTxnDetails, str6, strAXYSYCVY, z12, str4, str13, str14, numGUh8W, receiversImage, receiversName, str7, str8, list3, z10, z11, z13, str, str14, arrayList, str15, paymentSummaryCardAXYSYCVY, paymentBreakupCard, str9, str10, z14);
        }
        string11 = context.getString(Sk.GU39Hcg.rupees_with_unicode_amount, StringsKt.trim((CharSequence) data.getAmountInInr()).toString());
        Intrinsics.checkNotNull(string11);
        str2 = string11;
        if (z15) {
            str3 = null;
        } else {
            str3 = null;
        }
        if (z15) {
            string4 = context.getString(Sk.GU39Hcg.rupees_with_amount, StringsKt.trim((CharSequence) data.getAmountInInr()).toString());
        } else {
            string4 = null;
        }
        timestamp = data.getTimestamp();
        if (timestamp != null) {
            net.one97.paytm.postpaymentsdk.util.O5Z56VT6 o5z56vt8 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
            dateFromMiliSeconds = o5z56vt8.getDateFromMiliSeconds(Long.valueOf(o5z56vt8.lLajV96G(data.getTimeStamp())), "dd MMM, hh:mm a");
            if (dateFromMiliSeconds == null) {
                str4 = "";
            } else {
                str4 = dateFromMiliSeconds;
            }
        } else {
            net.one97.paytm.postpaymentsdk.util.O5Z56VT6 o5z56vt9 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
            dateFromMiliSeconds = o5z56vt9.getDateFromMiliSeconds(Long.valueOf(o5z56vt9.lLajV96G(data.getTimeStamp())), "dd MMM, hh:mm a");
            if (dateFromMiliSeconds == null) {
                str4 = "";
            } else {
                str4 = dateFromMiliSeconds;
            }
        }
        receiverInstrumentLogoUrl = data.getReceiverInstrumentLogoUrl();
        if (receiverInstrumentLogoUrl != null) {
            str5 = null;
        } else {
            str5 = null;
        }
        Integer numGUh8W3 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a.gUh8W(context, data.getReceiverInstrumentLogoRes());
        InternationalTxnDetails intTxnDetails2 = data.getIntTxnDetails();
        extraInfo = data.getExtraInfo();
        if (extraInfo != null) {
            str6 = null;
        } else {
            str6 = null;
        }
        String strAXYSYCVY2 = aXYSYCVY(context, data);
        if (data.getTxnStatus() == TransactionStatus.SUCCESS) {
            z12 = true;
        } else {
            z12 = false;
        }
        String receiversImage2 = data.getReceiversImage();
        String receiversName2 = data.getReceiversName();
        extraInfo2 = data.getExtraInfo();
        if (extraInfo2 != null) {
            str7 = extraInfo2.get("profile_bg_color");
        } else {
            str7 = null;
        }
        extraInfo3 = data.getExtraInfo();
        if (extraInfo3 != null) {
            str8 = extraInfo3.get(PostPaymentConstants.KEY_PROFILE_TEXT_COLOR);
        } else {
            str8 = null;
        }
        ctaList = data.getCtaList();
        if (ctaList == null) {
            ctaList = CollectionsKt.emptyList();
        }
        List list4 = ctaList;
        if (data.isUPILiteExpEnabled()) {
            z13 = false;
        } else {
            z13 = false;
        }
        if (paymentSummaryCardXaBTL6e != null) {
            str9 = null;
        } else {
            str9 = null;
        }
        payerLogoUrl = data.getPayerLogoUrl();
        if (payerLogoUrl != null) {
            str10 = null;
        } else {
            str10 = null;
        }
        return new Kzoay5(strJoinToString$default, str12, str5, numGUh8W3, str2, z16, str3, string4, intTxnDetails2, str6, strAXYSYCVY2, z12, str4, str13, str14, numGUh8W, receiversImage2, receiversName2, str7, str8, list4, z10, z11, z13, str, str14, arrayList, str15, paymentSummaryCardAXYSYCVY, paymentBreakupCard, str9, str10, z14);
    }
}
