package com.paytmbank.bankmt.moneytransfer.ppsNew.activity;

import Ac.RFQ3AA8;
import M8.S9Hj6Bxi;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import com.paytmbank.bankmt.AjKBk;
import com.paytmbank.bankmt.FjpcyPCD;
import com.paytmbank.bankmt.MNBnd;
import com.paytmbank.bankmt.NUIvmoc;
import com.paytmbank.bankmt.P2PPostPaymentDataModel;
import com.paytmbank.bankmt.moneytransfer.BankMtNavigator;
import com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface;
import com.paytmbank.ppssdk.model.BankPPPSMetaInfo;
import com.paytmbank.ppssdk.model.BankPPSCTA;
import com.paytmbank.ppssdk.model.BankPPSPostTransactionUIDataModel;
import com.paytmbank.ppssdk.model.BankPPSPostTxnAnalyticsDataModel;
import com.paytmbank.ppssdk.model.BankPPSSFEventsMeta;
import com.paytmbank.ppssdk.model.BankPPSTimeline;
import com.paytmbank.ppssdk.model.BankPPSTxnMeta;
import com.paytmbank.ppssdk.model.BankPPSTxnReferenceInfo;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSCTAAction;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSCTATheme;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSCTAType;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSPaymentInstrumentType;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSSourceVertical;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSTimeLineNodeStatus;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSUITheme;
import com.paytmbank.walletnew.utilitycommon.common.model.ContactDetail;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    /* JADX INFO: renamed from: com.paytmbank.bankmt.moneytransfer.ppsNew.activity.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public enum EnumC1263MY3jR {
        NO_LOADER(1),
        CLOCK_LOADER(2),
        ICON_LOADER(3);


        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ EnumEntries f1669f = EnumEntriesKt.enumEntries(a());

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1670a;

        EnumC1263MY3jR(int i10) {
            this.f1670a = i10;
        }

        public final int b() {
            return this.f1670a;
        }
    }

    public static /* synthetic */ String dUI84(MY3jR mY3jR, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return mY3jR.zPJpxWz(z10);
    }

    public static final String oZ7qYn(String amount) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        try {
            if (StringsKt.contains$default((CharSequence) amount, (CharSequence) ".", false, 2, (Object) null)) {
                double d10 = Double.parseDouble(amount);
                Math.abs(d10);
                if (Lx1jI.lRish(Double.valueOf(d10))) {
                    amount = String.valueOf((long) d10);
                }
            }
        } catch (Exception unused) {
        }
        String strAsrpyB = Lx1jI.asrpyB(amount);
        Intrinsics.checkNotNullExpressionValue(strAsrpyB, "getFormattedAmount(...)");
        return strAsrpyB;
    }

    public final BankPPSCTA aXYSYCVY() {
        return new BankPPSCTA("33", "Check Balance", BankPPSCTAType.DEFAULT, "CHECK_BALANCE", BankPPSCTATheme.CIRCULAR_RECT_HALLOW, "");
    }

    public final BankPPSPostTransactionUIDataModel eLbhX59K(BankPPSPostTransactionUIDataModel postTransactionUIDataModel, String receiverPhoneNumber, String refId, String amount, Long l10) {
        Intrinsics.checkNotNullParameter(postTransactionUIDataModel, "postTransactionUIDataModel");
        Intrinsics.checkNotNullParameter(receiverPhoneNumber, "receiverPhoneNumber");
        Intrinsics.checkNotNullParameter(refId, "refId");
        Intrinsics.checkNotNullParameter(amount, "amount");
        new HashMap();
        return new BankPPSPostTransactionUIDataModel(BankPPSSourceVertical.P2M, postTransactionUIDataModel.getTxnId(), refId, postTransactionUIDataModel.getReceiversName(), postTransactionUIDataModel.getReceiversImage(), null, FjpcyPCD.eszJ2B0a.zDWsfFRp(receiverPhoneNumber), "", Integer.valueOf(S9Hj6Bxi.bank_pps_ic_wallet_pps), rJCQt16(postTransactionUIDataModel.getAmountInInr(), amount), "", "", String.valueOf(l10), true, BankPPSTxnStatus.PENDING, null, "#FFF8E1", "PAYMENT UNDER PROCESS", "Your payment request is taking more time than usual.\nWe will notify you whether this payment is successful or failed as soon as we get a response.\nTill then, please don't make another payment as money could get deducted twice.", true, null, null, null, null, Boolean.FALSE, null, null, postTransactionUIDataModel.getCompleteOrderId(), false, null, null, false, 0.0f, false, null, null, BankPPSPaymentInstrumentType.PpblNetbanking, Integer.MIN_VALUE, 7, null);
    }

    public final float eszJ2B0a(Context context) {
        return Settings.System.getInt(context != null ? context.getContentResolver() : null, "screen_brightness", 0) / 255;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final BankPPSPaymentInstrumentType ivfTYNl(String str, boolean z10) {
        if (z10) {
            return BankPPSPaymentInstrumentType.UpiCC;
        }
        if (str == null) {
            return null;
        }
        switch (str.hashCode()) {
            case -2019126977:
                if (str.equals("UPI_LITE")) {
                    return BankPPSPaymentInstrumentType.UpiLite;
                }
                return null;
            case -1289483976:
                if (!str.equals(ScanNPayPaymentsConstants.SAVED_CREDIT_CARD)) {
                    return null;
                }
                return BankPPSPaymentInstrumentType.CardPostpayEmiNB;
            case -1289483945:
                if (!str.equals(ScanNPayPaymentsConstants.SAVED_DEBIT_CARD)) {
                    return null;
                }
                return BankPPSPaymentInstrumentType.CardPostpayEmiNB;
            case -250353122:
                if (!str.equals("PAYTM_DIGITAL_CREDIT")) {
                    return null;
                }
                return BankPPSPaymentInstrumentType.CardPostpayEmiNB;
            case 84238:
                if (!str.equals("UPI")) {
                    return null;
                }
                return BankPPSPaymentInstrumentType.Upi;
            case 100545:
                if (!str.equals(ScanNPayPaymentsConstants.EMI)) {
                    return null;
                }
                return BankPPSPaymentInstrumentType.CardPostpayEmiNB;
            case 2462282:
                if (str.equals("PPBL")) {
                    return BankPPSPaymentInstrumentType.PpblNetbanking;
                }
                return null;
            case 378796732:
                if (!str.equals("BALANCE")) {
                    return null;
                }
                return BankPPSPaymentInstrumentType.Upi;
            case 1280945827:
                if (!str.equals("DEBIT_CARD")) {
                    return null;
                }
                return BankPPSPaymentInstrumentType.CardPostpayEmiNB;
            case 1878720662:
                if (!str.equals("CREDIT_CARD")) {
                    return null;
                }
                return BankPPSPaymentInstrumentType.CardPostpayEmiNB;
            case 2134027076:
                if (!str.equals("NET_BANKING")) {
                    return null;
                }
                return BankPPSPaymentInstrumentType.CardPostpayEmiNB;
            default:
                return null;
        }
    }

    public final void jAM6dcNA(Activity activity, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (str == null || str.length() == 0) {
            return;
        }
        Intent intentQ1ORKN = FjpcyPCD.q1ORKN(activity);
        intentQ1ORKN.putExtra("mid", str);
        intentQ1ORKN.putExtra("merchant_name", str2);
        intentQ1ORKN.putExtra("merchant_logo", str3);
        intentQ1ORKN.putExtra(ScanNPayPaymentsConstants.IS_MOBILE_NUMBER_REPEAT_PAYMENT, true);
        intentQ1ORKN.putExtra("p2m_initiation_point", AjKBk.POST_PAYMENT);
        activity.startActivity(intentQ1ORKN);
        uYRSwDm(RFQ3AA8.GTM_EVENT_OFFLINE_PAYMENTS_VERTICAL_NAME, "post_payment_repeat_payment_clicked", activity, "home/pay-send/payment-success");
    }

    public final String mTWLV() {
        BankMTInterface bankMTInterfaceEszJ2B0a = NUIvmoc.eszJ2B0a();
        String stringFromGTM = bankMTInterfaceEszJ2B0a != null ? bankMTInterfaceEszJ2B0a.getStringFromGTM("bank_mt_sf_containers_visibility") : null;
        return (stringFromGTM == null || StringsKt.isBlank(stringFromGTM)) ? "{\"data\": [{\"status\": \"Success\",\"value\": true},{\"status\": \"Failure\",\"value\": true},{\"status\": \"Pending\",\"value\": true},{\"status\": \"Deemed\",\"value\": true},{\"status\": \"Processing\",\"value\": false}]}" : stringFromGTM;
    }

    public final Map n84TFkA9(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            str = "3500:100,2800:90,2200:80,1800:70,1200:60,800:50,500:40,200:25";
        }
        String str2 = str;
        HashMap map = new HashMap();
        try {
            for (String str3 : (String[]) StringsKt.split$default((CharSequence) str2, new String[]{","}, false, 0, 6, (Object) null).toArray(new String[0])) {
                String[] strArr = (String[]) StringsKt.split$default((CharSequence) str3, new String[]{SFMiYa.COLON}, false, 0, 6, (Object) null).toArray(new String[0]);
                map.put(Integer.valueOf(Integer.parseInt(strArr[0])), Integer.valueOf(strArr[1]));
            }
        } catch (Exception unused) {
        }
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0039, code lost:
    
        if (r3.equals("BALANCE") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0042, code lost:
    
        if (r3.equals("PPBL") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (r3.equals("UPI") != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        if (r3.equals("PAYTM_DIGITAL_CREDIT") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005d, code lost:
    
        if (r3.equals("UPI_LITE") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0078, code lost:
    
        return com.paytmbank.bankmt.NUIvmoc.q1ORKN(r2) + " " + r4;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String osx7Pl0E(android.content.Context r2, java.lang.String r3, java.lang.String r4, java.lang.String r5) {
        /*
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            if (r5 == 0) goto L20
            boolean r0 = kotlin.text.StringsKt.isBlank(r5)
            if (r0 == 0) goto Le
            goto L20
        Le:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r5)
            java.lang.String r5 = "'s"
            r2.append(r5)
            java.lang.String r2 = r2.toString()
            goto L26
        L20:
            int r5 = com.paytmbank.bankmt.Kuh1mAB7.bank_mt_p2m_your
            java.lang.String r2 = r2.getString(r5)
        L26:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            if (r3 == 0) goto L79
            int r5 = r3.hashCode()
            switch(r5) {
                case -2019126977: goto L57;
                case -250353122: goto L4e;
                case 84238: goto L45;
                case 2462282: goto L3c;
                case 378796732: goto L33;
                default: goto L32;
            }
        L32:
            goto L79
        L33:
            java.lang.String r5 = "BALANCE"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L60
            goto L79
        L3c:
            java.lang.String r5 = "PPBL"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L60
            goto L79
        L45:
            java.lang.String r5 = "UPI"
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L79
            goto L60
        L4e:
            java.lang.String r5 = "PAYTM_DIGITAL_CREDIT"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L60
            goto L79
        L57:
            java.lang.String r5 = "UPI_LITE"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L60
            goto L79
        L60:
            java.lang.String r2 = com.paytmbank.bankmt.NUIvmoc.q1ORKN(r2)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            java.lang.String r2 = " "
            r3.append(r2)
            r3.append(r4)
            java.lang.String r2 = r3.toString()
            return r2
        L79:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytmbank.bankmt.moneytransfer.ppsNew.activity.MY3jR.osx7Pl0E(android.content.Context, java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0058  */
    /* JADX WARN: Code duplicated, block: B:36:0x009f  */
    public final boolean oyaOvpOs(String str) {
        JSONObject jSONObject;
        boolean z10 = false;
        if (str == null || StringsKt.isBlank(str)) {
            return false;
        }
        Object obj = null;
        try {
            try {
                new Regex("\\s+").replace(mTWLV(), " ");
                Object objNextValue = new JSONTokener(new Regex("\\s+").replace(mTWLV(), " ")).nextValue();
                Intrinsics.checkNotNull(objNextValue, "null cannot be cast to non-null type org.json.JSONObject");
                jSONObject = (JSONObject) objNextValue;
            } catch (Exception unused) {
                Object objNextValue2 = new JSONTokener("{\"data\": [{\"status\": \"Success\",\"value\": true},{\"status\": \"Failure\",\"value\": true},{\"status\": \"Pending\",\"value\": true},{\"status\": \"Deemed\",\"value\": true},{\"status\": \"Processing\",\"value\": false}]}").nextValue();
                Intrinsics.checkNotNull(objNextValue2, "null cannot be cast to non-null type org.json.JSONObject");
                jSONObject = (JSONObject) objNextValue2;
                try {
                    jSONObject.toString();
                } catch (Exception e10) {
                    e = e10;
                    if (e.getMessage() == null) {
                        e.getLocalizedMessage();
                    }
                }
            }
        } catch (Exception e11) {
            e = e11;
            jSONObject = null;
            if (e.getMessage() == null) {
                e.getLocalizedMessage();
            }
        }
        if (jSONObject != null) {
            try {
                obj = jSONObject.get("data");
            } catch (Exception e12) {
                e = e12;
                if (e.getMessage() == null) {
                    e.getLocalizedMessage();
                }
                return z10;
            }
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONArray");
        JSONArray jSONArray = (JSONArray) obj;
        int length = jSONArray.length();
        boolean z11 = false;
        for (int i10 = 0; i10 < length; i10++) {
            try {
                if (jSONArray.getJSONObject(i10).get("status").equals(NUIvmoc.q1ORKN(str))) {
                    z11 = jSONArray.getJSONObject(i10).getBoolean("value");
                }
            } catch (Exception e13) {
                e = e13;
                z10 = z11;
                if (e.getMessage() == null) {
                    e.getLocalizedMessage();
                }
                return z10;
            }
        }
        return z11;
    }

    public final void q1ORKN(Activity activity, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intentQ1ORKN = FjpcyPCD.q1ORKN(activity);
        intentQ1ORKN.putExtra("scan_result", str);
        if (str3 != null && !StringsKt.isBlank(str3)) {
            intentQ1ORKN.putExtra("amount", str3);
        }
        if (str2 != null && !StringsKt.isBlank(str2)) {
            intentQ1ORKN.putExtra("comment", str2);
        }
        intentQ1ORKN.setFlags(536870912);
        intentQ1ORKN.putExtra("is_from_repeat_payment", true);
        intentQ1ORKN.putExtra("p2m_initiation_point", AjKBk.POST_PAYMENT);
        activity.startActivity(intentQ1ORKN);
        uYRSwDm(RFQ3AA8.GTM_EVENT_OFFLINE_PAYMENTS_VERTICAL_NAME, "post_payment_repeat_payment_clicked", activity, "home/pay-send/payment-success");
    }

    public final void qLLw0g(Activity activity, P2PPostPaymentDataModel dataModel) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(dataModel, "dataModel");
        BankMtNavigator bankMtNavigator = BankMtNavigator.INSTANCE;
        ContactDetail contactDetail = new ContactDetail(dataModel.getName(), null, null, null, null, null, dataModel.getPhoneNumber(), 0, null, null, null, 1982, null);
        contactDetail.setImageUrl(dataModel.getMerchantLogo());
        contactDetail.setLastTxnAmount(dataModel.getAmount());
        Unit unit = Unit.INSTANCE;
        Intent intentForMoneyTransfer = bankMtNavigator.getIntentForMoneyTransfer(activity, 0, contactDetail);
        intentForMoneyTransfer.setFlags(536870912);
        intentForMoneyTransfer.putExtra("is_from_repeat_payment", true);
        activity.startActivity(intentForMoneyTransfer);
    }

    public final String rJCQt16(String str, String str2) {
        return (str == null || StringsKt.isBlank(str)) ? str2 : str;
    }

    public final String rjljd6i(String str, String str2) {
        return (str == null || str.length() == 0) ? str2 : str;
    }

    public final void rtsRj(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        MNBnd.eszJ2B0a().eszJ2B0a(MNBnd.MY3jR.Tprocess, System.currentTimeMillis(), status);
        MNBnd.eszJ2B0a().eszJ2B0a(MNBnd.MY3jR.Tpayment, System.currentTimeMillis(), status);
        MNBnd.aXYSYCVY();
    }

    public final void uTIfLNK0(Activity activity, String str, boolean z10) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intentQ1ORKN = FjpcyPCD.q1ORKN(activity);
        intentQ1ORKN.putExtra("scan_result", str);
        intentQ1ORKN.setFlags(536870912);
        intentQ1ORKN.putExtra("is_from_repeat_payment", true);
        intentQ1ORKN.putExtra("isAllInOneQr", true);
        intentQ1ORKN.putExtra(ScanNPayPaymentsConstants.IS_UPI_ONLY_USER, z10);
        intentQ1ORKN.putExtra("p2m_initiation_point", AjKBk.POST_PAYMENT);
        activity.startActivity(intentQ1ORKN);
        uYRSwDm(RFQ3AA8.GTM_EVENT_OFFLINE_PAYMENTS_VERTICAL_NAME, "post_payment_repeat_payment_clicked", activity, "home/pay-send/payment-success");
    }

    public final BankPPSPostTransactionUIDataModel yxejkub(BankPPSPostTransactionUIDataModel postTransactionUIDataModel, String receiverPhoneNumber, String refId, String str, String amount, Long l10) {
        Intrinsics.checkNotNullParameter(postTransactionUIDataModel, "postTransactionUIDataModel");
        Intrinsics.checkNotNullParameter(receiverPhoneNumber, "receiverPhoneNumber");
        Intrinsics.checkNotNullParameter(refId, "refId");
        Intrinsics.checkNotNullParameter(amount, "amount");
        BankPPSSourceVertical bankPPSSourceVertical = BankPPSSourceVertical.P2P;
        String txnId = postTransactionUIDataModel.getTxnId();
        String orderId = postTransactionUIDataModel.getOrderId();
        String strRjljd6i = rjljd6i(postTransactionUIDataModel.getReceiversName(), receiverPhoneNumber);
        if (strRjljd6i == null) {
            strRjljd6i = "";
        }
        String str2 = strRjljd6i;
        String receiversImage = postTransactionUIDataModel.getReceiversImage();
        String strZDWsfFRp = FjpcyPCD.eszJ2B0a.zDWsfFRp(receiverPhoneNumber);
        Integer numValueOf = Integer.valueOf(S9Hj6Bxi.bank_pps_ic_wallet_pps);
        String strRJCQt16 = rJCQt16(postTransactionUIDataModel.getAmountInInr(), amount);
        String strValueOf = String.valueOf(l10);
        BankPPSTxnStatus bankPPSTxnStatus = BankPPSTxnStatus.SUCCESS;
        String commentMessage = postTransactionUIDataModel.getCommentMessage();
        String txnMessage = postTransactionUIDataModel.getTxnMessage();
        BankPPSTxnReferenceInfo bankPPSTxnReferenceInfo = new BankPPSTxnReferenceInfo(refId, "You can check the status of this payment in your passbook.", "Wallet Ref No.", "", null, true, null);
        ArrayList arrayList = new ArrayList();
        BankPPSTimeLineNodeStatus bankPPSTimeLineNodeStatus = BankPPSTimeLineNodeStatus.SUCCESS;
        BankPPSTxnMeta bankPPSTxnMeta = new BankPPSTxnMeta("Payment Details", bankPPSTxnReferenceInfo, arrayList, CollectionsKt.arrayListOf(new BankPPSTimeline("", "Payment initiated by You", "Transaction has been initiated successfully.", null, bankPPSTimeLineNodeStatus), new BankPPSTimeline("", "Money transferred from your Wallet", "Amount has been debited from the sender's account.", CollectionsKt.arrayListOf(aXYSYCVY()), bankPPSTimeLineNodeStatus), new BankPPSTimeline("", "Money sent to " + postTransactionUIDataModel.getReceiversName() + "'s wallet", "Amount has been successfully credited to the recipient's wallet.", null, bankPPSTimeLineNodeStatus)), BankPPSUITheme.UNIFIEDSHEET);
        ArrayList<BankPPSCTA> bankPPSCTAList = postTransactionUIDataModel.getBankPPSCTAList();
        ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf("PPBL");
        Boolean bool = Boolean.TRUE;
        BankPPSPostTxnAnalyticsDataModel bankPPSPostTxnAnalyticsDataModel = new BankPPSPostTxnAnalyticsDataModel(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map2.put("timestamp", "2022-06-01 23:23:23");
        map2.put("unique_id", "#######");
        map2.put("custId_2", "123456");
        Unit unit = Unit.INSTANCE;
        return new BankPPSPostTransactionUIDataModel(bankPPSSourceVertical, txnId, orderId, str2, receiversImage, null, strZDWsfFRp, "", numValueOf, strRJCQt16, "", "", strValueOf, true, bankPPSTxnStatus, commentMessage, "#def6ff", "", txnMessage, true, "", bankPPSTxnMeta, bankPPSCTAList, arrayListArrayListOf, bool, null, bankPPSPostTxnAnalyticsDataModel, "12235235235", false, map, new BankPPSSFEventsMeta(0, bool, map2), false, 0.22f, false, null, null, BankPPSPaymentInstrumentType.PpblNetbanking, 0, 4, null);
    }

    public final BankPPSPostTransactionUIDataModel zDWsfFRp(BankPPSPostTransactionUIDataModel postTransactionUIDataModel, String receiverPhoneNumber, String statusMessage, String refId, String amount, Long l10) {
        Intrinsics.checkNotNullParameter(postTransactionUIDataModel, "postTransactionUIDataModel");
        Intrinsics.checkNotNullParameter(receiverPhoneNumber, "receiverPhoneNumber");
        Intrinsics.checkNotNullParameter(statusMessage, "statusMessage");
        Intrinsics.checkNotNullParameter(refId, "refId");
        Intrinsics.checkNotNullParameter(amount, "amount");
        HashMap map = new HashMap();
        map.put("profile_bg_color", null);
        BankPPSSourceVertical bankPPSSourceVertical = BankPPSSourceVertical.P2M;
        String txnId = postTransactionUIDataModel.getTxnId();
        String orderId = postTransactionUIDataModel.getOrderId();
        String receiversName = postTransactionUIDataModel.getReceiversName();
        String receiversImage = postTransactionUIDataModel.getReceiversImage();
        String strZDWsfFRp = FjpcyPCD.eszJ2B0a.zDWsfFRp(receiverPhoneNumber);
        Integer numValueOf = Integer.valueOf(S9Hj6Bxi.bank_pps_ic_wallet_pps);
        String strRJCQt16 = rJCQt16(postTransactionUIDataModel.getAmountInInr(), amount);
        String strValueOf = String.valueOf(l10);
        BankPPSTxnStatus bankPPSTxnStatus = BankPPSTxnStatus.FAILURE;
        String commentMessage = postTransactionUIDataModel.getCommentMessage();
        if (commentMessage == null) {
            commentMessage = "This is comment message";
        }
        return new BankPPSPostTransactionUIDataModel(bankPPSSourceVertical, txnId, orderId, receiversName, receiversImage, null, strZDWsfFRp, null, numValueOf, strRJCQt16, "", "", strValueOf, true, bankPPSTxnStatus, commentMessage, "#ffebef", "Transaction Failed", statusMessage, false, null, new BankPPSTxnMeta("Status: Failed", new BankPPSTxnReferenceInfo(refId, "You can check the status of this payment with your bank (HDFC Bank) using this UPI Ref. Id", "Wallet Ref. No:", "PTSNu77788", "UMN:", true, null, 64, null), CollectionsKt.arrayListOf(new BankPPPSMetaInfo("<font color = \"#21C17A\">Don't worry, money has NOT been deducted from your account. </font>", null), new BankPPPSMetaInfo("Remember PIN of your other bank account?", new BankPPSCTA(BankPPSCTAAction.PAY_FROM_OTHER_ACCOUNT_CTA_ACTION, "Pay from another account", BankPPSCTAType.DEFAULT, BankPPSCTAAction.PAY_FROM_OTHER_ACCOUNT_CTA_ACTION, BankPPSCTATheme.CIRCULAR_RECT_HALLOW, "SECONDARY_CARD"))), null, BankPPSUITheme.MINIMILISTIC), null, CollectionsKt.arrayListOf("PPBL"), Boolean.FALSE, null, null, "2345236346346", false, map, null, false, 0.0f, false, null, null, BankPPSPaymentInstrumentType.PpblNetbanking, Integer.MIN_VALUE, 7, null);
    }

    public final String zPJpxWz(boolean z10) {
        if (z10) {
            BankMTInterface bankMTInterfaceEszJ2B0a = NUIvmoc.eszJ2B0a();
            String strIvfTYNl = bankMTInterfaceEszJ2B0a != null ? NUIvmoc.ivfTYNl(bankMTInterfaceEszJ2B0a, "bankMTP2mStorefrontProcessingSFUrl", "https://storefront.paytmbank.com/v2/h/android-pg-p2m") : null;
            if (strIvfTYNl != null) {
                return strIvfTYNl.length() == 0 ? "https://storefront.paytmbank.com/v2/h/android-pg-p2m" : strIvfTYNl;
            }
            return null;
        }
        BankMTInterface bankMTInterfaceEszJ2B0a2 = NUIvmoc.eszJ2B0a();
        String strIvfTYNl2 = bankMTInterfaceEszJ2B0a2 != null ? NUIvmoc.ivfTYNl(bankMTInterfaceEszJ2B0a2, "bankMTP2mNavbarSFUrl", "https://storefront.paytmbank.com/v2/h/scan-pay-post-txn-page") : null;
        if (strIvfTYNl2 != null) {
            return strIvfTYNl2.length() == 0 ? "https://storefront.paytmbank.com/v2/h/scan-pay-post-txn-page" : strIvfTYNl2;
        }
        return null;
    }

    public final void uYRSwDm(String str, String str2, Context context, String str3) {
    }
}
