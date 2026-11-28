package com.paytmbank.bankmt;

import android.content.Context;
import android.content.Intent;
import com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.ppssdk.model.BankPPSCTA;
import com.paytmbank.ppssdk.model.BankPPSTimeline;
import com.paytmbank.ppssdk.model.BankPPSTxnReferenceInfo;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSCTATheme;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSCTAType;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSTimeLineNodeStatus;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.wallet.CJRSendMoneyToMerchantResponse;
import net.one97.paytm.common.entity.wallet.CJRSendMoneyToMerchantResponseModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class IDClkQ0 {
    public static final IDClkQ0 eszJ2B0a = new IDClkQ0();

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[S104V.values().length];
            try {
                iArr[S104V.PROCESSING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[S104V.PENDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[S104V.DEEMED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[S104V.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[BankPPSTxnStatus.values().length];
            try {
                iArr2[BankPPSTxnStatus.PENDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[BankPPSTxnStatus.PROCESSING.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[BankPPSTxnStatus.DEEMED.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[BankPPSTxnStatus.SUCCESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[BankPPSTxnStatus.FAILURE.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            aXYSYCVY = iArr2;
        }
    }

    public static final ArrayList uTIfLNK0(P2PPostPaymentDataModel model, Context context) {
        String string;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        String strSupclA = p497q7.Lx1jI.supclA(NUIvmoc.zPJpxWz());
        if (strSupclA == null || StringsKt.isBlank(strSupclA)) {
            strSupclA = context.getString(Kuh1mAB7.bank_mt_p2m_you);
        }
        String string2 = context.getString(Kuh1mAB7.bank_mt_payment_started_by, NUIvmoc.q1ORKN(strSupclA));
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = context.getString(Kuh1mAB7.bank_mt_p2m_deduct_money_from_paymode, com.paytmbank.bankmt.moneytransfer.ppsNew.activity.MY3jR.eszJ2B0a.osx7Pl0E(context, model.j(), model.getDeductedFromText(), p497q7.Lx1jI.supclA(NUIvmoc.zPJpxWz())));
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        int i10 = Kuh1mAB7.bank_mt_payment_confirmation_sent_to_MERCHANT;
        String strE = model.e();
        String string4 = context.getString(i10, strE != null ? NUIvmoc.q1ORKN(strE) : null);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        BankMTInterface bankMTInterfaceEszJ2B0a = NUIvmoc.eszJ2B0a();
        if (Intrinsics.areEqual(bankMTInterfaceEszJ2B0a != null ? Boolean.valueOf(bankMTInterfaceEszJ2B0a.getBooleanFromGTM("bank_mt_is_merchant_can_see_the_payment_text_enabled", false)) : null, Boolean.TRUE)) {
            int i11 = Kuh1mAB7.bank_mt_wallet_p2m_timeline_confirmation_text;
            String strE2 = model.e();
            string = context.getString(i11, strE2 != null ? NUIvmoc.q1ORKN(strE2) : null);
        } else {
            string = "";
        }
        BankPPSTimeLineNodeStatus bankPPSTimeLineNodeStatus = BankPPSTimeLineNodeStatus.SUCCESS;
        arrayList.add(new BankPPSTimeline(null, string2, null, null, bankPPSTimeLineNodeStatus));
        arrayList.add(new BankPPSTimeline(null, string3, null, eszJ2B0a.zDWsfFRp(model, context), bankPPSTimeLineNodeStatus));
        arrayList.add(new BankPPSTimeline(null, string4, string, null, bankPPSTimeLineNodeStatus));
        return arrayList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        if (r5.equals("TXN_FAILURE") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0030, code lost:
    
        if (r5.equals("TXN_SUCCESS") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0039, code lost:
    
        if (r5.equals("PENDING") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
    
        if (r5.equals("FAILURE") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0047, code lost:
    
        return com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus.FAILURE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004e, code lost:
    
        if (r5.equals("SUCCESS") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0053, code lost:
    
        return com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus.SUCCESS;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005a, code lost:
    
        if (r5.equals(com.paytm.android.chat.bean.jsonbean.TxNotifyData.PAYMENT_STATUS_TXN_PENDING) == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x007c, code lost:
    
        r5 = com.paytmbank.bankmt.IDClkQ0.MY3jR.eszJ2B0a[r6.ordinal()];
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0084, code lost:
    
        if (r5 == 1) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0086, code lost:
    
        if (r5 == 2) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0088, code lost:
    
        if (r5 == 3) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x008c, code lost:
    
        return com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus.DEEMED;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x008f, code lost:
    
        return com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus.DEEMED;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0092, code lost:
    
        return com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus.PENDING;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0095, code lost:
    
        return com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus.PROCESSING;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus aXYSYCVY(com.paytmbank.bankmt.P2PPostPaymentDataModel r5, com.paytmbank.bankmt.S104V r6) {
        /*
            r4 = this;
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.paytmbank.bankmt.FtzTzIH2 r5 = r5.getTxnInfo()
            if (r5 == 0) goto L96
            java.lang.String r5 = r5.getTxnStatus()
            if (r5 == 0) goto L96
            int r0 = r5.hashCode()
            r1 = 3
            r2 = 2
            r3 = 1
            switch(r0) {
                case -1882253182: goto L54;
                case -1149187101: goto L48;
                case -368591510: goto L3c;
                case 35394935: goto L33;
                case 1228132078: goto L2a;
                case 2008727669: goto L21;
                default: goto L20;
            }
        L20:
            goto L5c
        L21:
            java.lang.String r0 = "TXN_FAILURE"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L45
            goto L5c
        L2a:
            java.lang.String r0 = "TXN_SUCCESS"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L51
            goto L5c
        L33:
            java.lang.String r0 = "PENDING"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L7c
            goto L5c
        L3c:
            java.lang.String r0 = "FAILURE"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L45
            goto L5c
        L45:
            com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus r5 = com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus.FAILURE
            return r5
        L48:
            java.lang.String r0 = "SUCCESS"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L51
            goto L5c
        L51:
            com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus r5 = com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus.SUCCESS
            return r5
        L54:
            java.lang.String r0 = "TXN_PENDING"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L7c
        L5c:
            int[] r5 = com.paytmbank.bankmt.IDClkQ0.MY3jR.eszJ2B0a
            int r6 = r6.ordinal()
            r5 = r5[r6]
            if (r5 == r3) goto L79
            if (r5 == r2) goto L76
            if (r5 == r1) goto L73
            r6 = 4
            if (r5 == r6) goto L70
            com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus r5 = com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus.FAILURE
            return r5
        L70:
            com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus r5 = com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus.FAILURE
            return r5
        L73:
            com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus r5 = com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus.DEEMED
            return r5
        L76:
            com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus r5 = com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus.PENDING
            return r5
        L79:
            com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus r5 = com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus.PROCESSING
            return r5
        L7c:
            int[] r5 = com.paytmbank.bankmt.IDClkQ0.MY3jR.eszJ2B0a
            int r6 = r6.ordinal()
            r5 = r5[r6]
            if (r5 == r3) goto L93
            if (r5 == r2) goto L90
            if (r5 == r1) goto L8d
            com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus r5 = com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus.DEEMED
            return r5
        L8d:
            com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus r5 = com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus.DEEMED
            return r5
        L90:
            com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus r5 = com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus.PENDING
            return r5
        L93:
            com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus r5 = com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus.PROCESSING
            return r5
        L96:
            com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus r5 = com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus.FAILURE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytmbank.bankmt.IDClkQ0.aXYSYCVY(com.paytmbank.bankmt.FjjWA4N, com.paytmbank.bankmt.S104V):com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus");
    }

    public final void dUI84(GAJbYy gAJbYy, P2PPostPaymentDataModel p2PPostPaymentDataModel) {
        S9Hj6Bxi fastForwardResponseDetail = gAJbYy.getFastForwardResponseDetail();
        if (fastForwardResponseDetail != null) {
            String orderId = fastForwardResponseDetail.getOrderId();
            XR9Xco xR9Xco = gAJbYy.getNet.one97.paytm.scanner.utils.ScanNPayPaymentsConstants.HEAD java.lang.String();
            String mid = xR9Xco != null ? xR9Xco.getMid() : null;
            String txnId = fastForwardResponseDetail.getTxnId();
            if (txnId == null) {
                txnId = fastForwardResponseDetail.getOrderId();
            }
            String str = txnId;
            String txnAmount = fastForwardResponseDetail.getTxnAmount();
            XR9Xco xR9Xco2 = gAJbYy.getNet.one97.paytm.scanner.utils.ScanNPayPaymentsConstants.HEAD java.lang.String();
            String responseTimestamp = xR9Xco2 != null ? xR9Xco2.getResponseTimestamp() : null;
            IWF8xU2q iWF8xU2q = fastForwardResponseDetail.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_INFO java.lang.String();
            String resultMsg = iWF8xU2q != null ? iWF8xU2q.getResultMsg() : null;
            IWF8xU2q iWF8xU2q2 = fastForwardResponseDetail.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_INFO java.lang.String();
            String resultStatus = iWF8xU2q2 != null ? iWF8xU2q2.getResultStatus() : null;
            String str2 = fastForwardResponseDetail.getNet.one97.paytm.scanner.utils.ScanNPayPaymentsConstants.KEY_PRN java.lang.String();
            D4KLUvX merchantInfo = fastForwardResponseDetail.getMerchantInfo();
            String currentTxnCount = merchantInfo != null ? merchantInfo.getCurrentTxnCount() : null;
            D4KLUvX merchantInfo2 = fastForwardResponseDetail.getMerchantInfo();
            String mccCode = merchantInfo2 != null ? merchantInfo2.getMccCode() : null;
            IWF8xU2q iWF8xU2q3 = fastForwardResponseDetail.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_INFO java.lang.String();
            p2PPostPaymentDataModel.a(new P2PTxnInfo(mid, orderId, mccCode, str, null, responseTimestamp, txnAmount, resultStatus, currentTxnCount, resultMsg, str2, null, null, iWF8xU2q3 != null ? iWF8xU2q3.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_CODE java.lang.String() : null, 6160, null));
        }
    }

    public final String eLbhX59K(Context context, BankPPSTxnStatus status) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(status, "status");
        int i10 = MY3jR.aXYSYCVY[status.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            return "#" + Integer.toHexString(fc6oya3h.RFQ3AA8.eLbhX59K(context, QLaNltKD.bank_mt_wallet_pending_card_bg) & 16777215);
        }
        if (i10 == 4) {
            return "#" + Integer.toHexString(fc6oya3h.RFQ3AA8.eLbhX59K(context, QLaNltKD.bank_mt_wallet_success_card_bg) & 16777215);
        }
        if (i10 != 5) {
            return "#" + Integer.toHexString(fc6oya3h.RFQ3AA8.eLbhX59K(context, QLaNltKD.bank_mt_wallet_failure_card_bg) & 16777215);
        }
        return "#" + Integer.toHexString(fc6oya3h.RFQ3AA8.eLbhX59K(context, QLaNltKD.bank_mt_wallet_failure_card_bg) & 16777215);
    }

    public final BankPPSCTA eszJ2B0a(Context context) {
        String string = context.getString(Kuh1mAB7.bank_mt_p2p_post_success_wallet_balance);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new BankPPSCTA("33", string, BankPPSCTAType.DEFAULT, "CHECK_BALANCE", BankPPSCTATheme.CIRCULAR_RECT_HALLOW, "");
    }

    public final void ivfTYNl(Intent intent, P2PPostPaymentDataModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        uYRSwDm(intent, model);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0038  */
    public final void oZ7qYn(JnxaAci jnxaAci, P2PPostPaymentDataModel p2PPostPaymentDataModel, Context context) {
        String pcfAmount;
        Object objValueOf;
        String string;
        String strA;
        O4Wup9pT response = jnxaAci.getResponse();
        if (response != null) {
            P2PTxnInfo txnInfo = p2PPostPaymentDataModel.getTxnInfo();
            if (txnInfo != null) {
                txnInfo.c(response.getOrderid());
                txnInfo.g(response.getTxnamount());
                txnInfo.e(response.getNet.one97.paytm.scanner.utils.ScanNPayPaymentsConstants.KEY_PRN java.lang.String());
                RkdvoZ rkdvoZ = jnxaAci.getNet.one97.paytm.scanner.utils.ScanNPayPaymentsConstants.HEAD java.lang.String();
                if (rkdvoZ == null || (strA = rkdvoZ.a()) == null) {
                    objValueOf = Long.valueOf(System.currentTimeMillis());
                } else {
                    int length = strA.length();
                    objValueOf = strA;
                    if (length <= 0) {
                        objValueOf = null;
                    }
                    if (objValueOf == null) {
                        objValueOf = Long.valueOf(System.currentTimeMillis());
                    }
                }
                txnInfo.i(objValueOf.toString());
                txnInfo.d(response.getNet.one97.paytm.scanner.utils.ScanNPayPaymentsConstants.PAYMENT_MODE java.lang.String());
                txnInfo.j(response.getStatus());
                txnInfo.f(response.getRespcode());
                String status = response.getStatus();
                if (status == null || status.length() == 0) {
                    string = context.getString(Kuh1mAB7.bank_mt_payment_pending_desc_msg);
                } else {
                    MkXy0K3 bankResultInfo = response.getBankResultInfo();
                    if (bankResultInfo == null || (string = bankResultInfo.getBankResultMsg()) == null) {
                        if (Intrinsics.areEqual(response.getRespcode(), "334")) {
                            string = context.getString(Kuh1mAB7.bank_mt_orderId_is_invalid_msg);
                        } else {
                            String respmsg = response.getRespmsg();
                            if (respmsg == null || respmsg.length() == 0) {
                                IWF8xU2q iWF8xU2q = response.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_INFO java.lang.String();
                                string = iWF8xU2q != null ? iWF8xU2q.getResultMsg() : null;
                            } else {
                                string = response.getRespmsg();
                            }
                        }
                    }
                }
                txnInfo.a(string);
                txnInfo.h(response.getCurrentTxnCount());
            }
            p2PPostPaymentDataModel.r();
            p2PPostPaymentDataModel.getIsPcf();
            response.getPcfAmount();
            if (p2PPostPaymentDataModel.getIsPcf() || (pcfAmount = response.getPcfAmount()) == null || pcfAmount.length() == 0) {
                return;
            }
            String pcfAmount2 = response.getPcfAmount();
            Double doubleOrNull = pcfAmount2 != null ? StringsKt.toDoubleOrNull(pcfAmount2) : null;
            String txnamount = response.getTxnamount();
            Double[] dArr = {doubleOrNull, txnamount != null ? StringsKt.toDoubleOrNull(txnamount) : null};
            for (int i10 = 0; i10 < 2; i10++) {
                if (dArr[i10] == null) {
                    p2PPostPaymentDataModel.r();
                }
            }
            List listFilterNotNull = ArraysKt.filterNotNull(dArr);
            double dDoubleValue = ((Number) listFilterNotNull.get(0)).doubleValue();
            double dDoubleValue2 = ((Number) listFilterNotNull.get(1)).doubleValue();
            P2PTxnInfo txnInfo2 = p2PPostPaymentDataModel.getTxnInfo();
            if (txnInfo2 != null) {
                txnInfo2.g(String.valueOf(dDoubleValue2 + dDoubleValue));
            }
            p2PPostPaymentDataModel.r();
        }
    }

    public final void osx7Pl0E(P2PTxnInfo p2PTxnInfo, String str) {
        if (str != null) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(new Regex("\\\\").replace(str, "")).optJSONObject("merchantInfo");
                if (jSONObjectOptJSONObject != null) {
                    if (!jSONObjectOptJSONObject.isNull("currentTxnCount") && p2PTxnInfo != null) {
                        p2PTxnInfo.h(jSONObjectOptJSONObject.optString("currentTxnCount"));
                    }
                    if (jSONObjectOptJSONObject.isNull("mccCode") || p2PTxnInfo == null) {
                        return;
                    }
                    p2PTxnInfo.b(jSONObjectOptJSONObject.optString("mccCode"));
                }
            } catch (Exception unused) {
            }
        }
    }

    public final void q1ORKN(CJRSendMoneyToMerchantResponseModel cJRSendMoneyToMerchantResponseModel, P2PPostPaymentDataModel p2PPostPaymentDataModel) {
        CJRSendMoneyToMerchantResponse response = cJRSendMoneyToMerchantResponseModel.getResponse();
        if (response != null) {
            p2PPostPaymentDataModel.a(new P2PTxnInfo(null, cJRSendMoneyToMerchantResponseModel.getOrderId(), null, response.getWalletSystemTxnId(), response.getWalletSystemTxnId(), response.getTimestamp(), response.getTxnAmount(), cJRSendMoneyToMerchantResponseModel.getStatus(), null, null, null, response.getPccCode(), null, null, 14085, null));
        }
    }

    public final void qLLw0g(IJRDataModel iJRDataModel, P2PPostPaymentDataModel model, Context context) {
        String payResponse;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(context, "context");
        if (iJRDataModel instanceof TEyEX) {
            rjljd6i((TEyEX) iJRDataModel, model);
        } else if (iJRDataModel instanceof GAJbYy) {
            dUI84((GAJbYy) iJRDataModel, model);
        } else if (iJRDataModel instanceof JnxaAci) {
            oZ7qYn((JnxaAci) iJRDataModel, model, context);
        } else if (iJRDataModel instanceof CJRSendMoneyToMerchantResponseModel) {
            q1ORKN((CJRSendMoneyToMerchantResponseModel) iJRDataModel, model);
        }
        if (iJRDataModel != null || (payResponse = model.getPayResponse()) == null || payResponse.length() == 0) {
            return;
        }
        String payResponse2 = model.getPayResponse();
        Intrinsics.checkNotNull(payResponse2);
        zPJpxWz(payResponse2, model);
    }

    public final void rjljd6i(TEyEX tEyEX, P2PPostPaymentDataModel p2PPostPaymentDataModel) {
        Jg4Z0Io9 txnInfo;
        String str;
        CkUmZ9 ckUmZ9;
        Jg4Z0Io9 txnInfo2;
        String pcfAmount;
        MkXy0K3 bankResultInfo;
        AWBQ0Hz aWBQ0Hz = tEyEX.getNet.one97.paytm.scanner.utils.ScanNPayPaymentsConstants.BODY java.lang.String();
        if (aWBQ0Hz == null || (txnInfo = aWBQ0Hz.getTxnInfo()) == null) {
            return;
        }
        String orderid = txnInfo.getORDERID();
        String mid = txnInfo.getMID();
        String txnid = txnInfo.getTXNID();
        String txnamount = txnInfo.getTXNAMOUNT();
        RkdvoZ rkdvoZ = tEyEX.getNet.one97.paytm.scanner.utils.ScanNPayPaymentsConstants.HEAD java.lang.String();
        String additional_param = null;
        String strA = rkdvoZ != null ? rkdvoZ.a() : null;
        AWBQ0Hz aWBQ0Hz2 = tEyEX.getNet.one97.paytm.scanner.utils.ScanNPayPaymentsConstants.BODY java.lang.String();
        if (aWBQ0Hz2 == null || (bankResultInfo = aWBQ0Hz2.getBankResultInfo()) == null || (resultMsg = bankResultInfo.getBankResultMsg()) == null) {
            AWBQ0Hz aWBQ0Hz3 = tEyEX.getNet.one97.paytm.scanner.utils.ScanNPayPaymentsConstants.BODY java.lang.String();
            if (aWBQ0Hz3 == null || (ckUmZ9 = aWBQ0Hz3.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_INFO java.lang.String()) == null) {
                str = null;
            } else {
                String resultMsg = ckUmZ9.getResultMsg();
                str = resultMsg;
            }
        } else {
            str = resultMsg;
        }
        p2PPostPaymentDataModel.a(new P2PTxnInfo(mid, orderid, null, txnid, null, strA, txnamount, txnInfo.getSTATUS(), null, str, txnInfo.getPRN(), null, txnInfo.getPAYMENTMODE(), txnInfo.getRESPCODE(), 2324, null));
        p2PPostPaymentDataModel.r();
        p2PPostPaymentDataModel.getIsPcf();
        txnInfo.getPcfAmount();
        if (!p2PPostPaymentDataModel.getIsPcf() && (pcfAmount = txnInfo.getPcfAmount()) != null && pcfAmount.length() != 0) {
            String pcfAmount2 = txnInfo.getPcfAmount();
            Double doubleOrNull = pcfAmount2 != null ? StringsKt.toDoubleOrNull(pcfAmount2) : null;
            String txnamount2 = txnInfo.getTXNAMOUNT();
            Double[] dArr = {doubleOrNull, txnamount2 != null ? StringsKt.toDoubleOrNull(txnamount2) : null};
            int i10 = 0;
            while (true) {
                if (i10 >= 2) {
                    List listFilterNotNull = ArraysKt.filterNotNull(dArr);
                    double dDoubleValue = ((Number) listFilterNotNull.get(0)).doubleValue();
                    double dDoubleValue2 = ((Number) listFilterNotNull.get(1)).doubleValue();
                    P2PTxnInfo txnInfo3 = p2PPostPaymentDataModel.getTxnInfo();
                    if (txnInfo3 == null) {
                        break;
                    }
                    txnInfo3.g(String.valueOf(dDoubleValue2 + dDoubleValue));
                    break;
                }
                if (dArr[i10] == null) {
                    break;
                } else {
                    i10++;
                }
            }
            p2PPostPaymentDataModel.r();
        }
        IDClkQ0 iDClkQ0 = eszJ2B0a;
        P2PTxnInfo txnInfo4 = p2PPostPaymentDataModel.getTxnInfo();
        AWBQ0Hz aWBQ0Hz4 = tEyEX.getNet.one97.paytm.scanner.utils.ScanNPayPaymentsConstants.BODY java.lang.String();
        if (aWBQ0Hz4 != null && (txnInfo2 = aWBQ0Hz4.getTxnInfo()) != null) {
            additional_param = txnInfo2.getADDITIONAL_PARAM();
        }
        iDClkQ0.osx7Pl0E(txnInfo4, additional_param);
    }

    public final void uYRSwDm(Intent intent, P2PPostPaymentDataModel p2PPostPaymentDataModel) {
        if (intent != null) {
            p2PPostPaymentDataModel.n(intent.getBooleanExtra("isOnlyMidFlow", false));
            p2PPostPaymentDataModel.q(intent.getStringExtra(ScanNPayPaymentsConstants.KEY_PHONE_NO));
            p2PPostPaymentDataModel.k(intent.getStringExtra("name"));
            p2PPostPaymentDataModel.b(intent.getStringExtra("amount"));
            p2PPostPaymentDataModel.o(intent.getBooleanExtra("is_pcf", false));
            p2PPostPaymentDataModel.a(intent.getDoubleExtra("pcf_amount", 0.0d));
            p2PPostPaymentDataModel.e(intent.getBooleanExtra(ScanNPayPaymentsConstants.IS_EMI_MODE, false));
            p2PPostPaymentDataModel.g(intent.getStringExtra(ScanNPayPaymentsConstants.EMI_MESSAGE));
            p2PPostPaymentDataModel.d(intent.getStringExtra("comment"));
            p2PPostPaymentDataModel.p(intent.getStringExtra("pay_mode"));
            p2PPostPaymentDataModel.w(intent.getStringExtra("unique_identifier"));
            p2PPostPaymentDataModel.a(intent.getBooleanExtra("isAddNdPayRecentPayMode", false));
            p2PPostPaymentDataModel.a(Integer.valueOf(intent.getIntExtra("launchFrom", RFQ3AA8.PAY.b())));
            p2PPostPaymentDataModel.l(intent.getStringExtra("order_id"));
            p2PPostPaymentDataModel.t(intent.getStringExtra("ref_id"));
            p2PPostPaymentDataModel.j(intent.getStringExtra("mid"));
            p2PPostPaymentDataModel.e(intent.getStringExtra(ScanNPayPaymentsConstants.KEY_DEDUCTED_FROM_TEXT));
            Serializable serializableExtra = intent.getSerializableExtra(ScanNPayPaymentsConstants.P2M_PAYMENT_STARTED_TIMESTAMP);
            p2PPostPaymentDataModel.a(serializableExtra instanceof Long ? (Long) serializableExtra : null);
            p2PPostPaymentDataModel.x(intent.getStringExtra(ScanNPayPaymentsConstants.P2M_MERCHANT_VERIFIED_NAME));
            p2PPostPaymentDataModel.f(intent.getStringExtra("key_display_color_hex"));
            p2PPostPaymentDataModel.a(intent.getStringExtra(ScanNPayPaymentsConstants.KEY_UPI_LITE_ACCREFID));
            Serializable serializableExtra2 = intent.getSerializableExtra(ScanNPayPaymentsConstants.KEY_BUNDLE);
            p2PPostPaymentDataModel.a(serializableExtra2 instanceof IJRDataModel ? (IJRDataModel) serializableExtra2 : null);
            p2PPostPaymentDataModel.h(intent.getBooleanExtra("is_from_deeplink", false));
            p2PPostPaymentDataModel.l(intent.getBooleanExtra(ScanNPayPaymentsConstants.KEY_OFFLINE_PG, false));
            p2PPostPaymentDataModel.d(intent.getBooleanExtra(ScanNPayPaymentsConstants.KEY_BACKPRESS_OFFLINE_PG, false));
            p2PPostPaymentDataModel.h(intent.getStringExtra("merchant_logo"));
            p2PPostPaymentDataModel.i(intent.getBooleanExtra(ScanNPayPaymentsConstants.IS_FROM_MOBILE_NUMBER, false));
            p2PPostPaymentDataModel.r(intent.getBooleanExtra("is_static_qr_repeat_payment_eligible", false));
            p2PPostPaymentDataModel.t(intent.getBooleanExtra("is_upi_instant", false));
            p2PPostPaymentDataModel.q(intent.getBooleanExtra("is_static_qr", false));
            p2PPostPaymentDataModel.u(intent.getStringExtra("scan_result"));
            p2PPostPaymentDataModel.getScanResult();
            p2PPostPaymentDataModel.k(intent.getBooleanExtra("is_link_based_payment", false));
            p2PPostPaymentDataModel.m(intent.getBooleanExtra("isFromOfflineUPIDeepLink", false));
            p2PPostPaymentDataModel.f(intent.getBooleanExtra("is_from_app_evoke", false));
            p2PPostPaymentDataModel.g(intent.getBooleanExtra("is_from_chat", false));
            p2PPostPaymentDataModel.o(intent.getStringExtra(ScanNPayPaymentsConstants.KEY_PAY_RESPONSE));
            p2PPostPaymentDataModel.j(intent.getBooleanExtra(ScanNPayPaymentsConstants.IS_FROM_RECENT, false));
            p2PPostPaymentDataModel.c(intent.getBooleanExtra("isAutoFlashTxn", false));
            p2PPostPaymentDataModel.p(intent.getBooleanExtra(ScanNPayPaymentsConstants.IS_SINGLE_API, false));
            p2PPostPaymentDataModel.b(intent.getBooleanExtra(ScanNPayPaymentsConstants.IS_AMOUNT_ALREADY_PRESENT, false));
            p2PPostPaymentDataModel.s(intent.getStringExtra("qrScanTime"));
            p2PPostPaymentDataModel.v(intent.getStringExtra("suggestedInstrument"));
            p2PPostPaymentDataModel.m(intent.getStringExtra("pay_mode_load_time"));
            p2PPostPaymentDataModel.n(intent.getStringExtra("pay_mode_type"));
            p2PPostPaymentDataModel.r(intent.getStringExtra("qr_code_id"));
            p2PPostPaymentDataModel.i(intent.getStringExtra("MERCHANT_VPA"));
            p2PPostPaymentDataModel.c(intent.getStringExtra(ScanNPayPaymentsConstants.BANK_LOGO_URL));
        }
    }

    public final BankPPSTxnReferenceInfo yxejkub(P2PPostPaymentDataModel model, Context context) {
        String str;
        String string;
        BankMTInterface bankMTInterfaceEszJ2B0a;
        BankMTInterface bankMTInterfaceEszJ2B0a2;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(context, "context");
        String strI = model.i();
        String strI2 = model.i();
        if (strI2 == null || strI2.length() == 0) {
            P2PTxnInfo txnInfo = model.getTxnInfo();
            String walletSystemTxnId = txnInfo != null ? txnInfo.getWalletSystemTxnId() : null;
            if (walletSystemTxnId == null || walletSystemTxnId.length() == 0) {
                str = "";
            } else {
                string = context.getString(Kuh1mAB7.bank_mt_p2m_wallet_txn_id_v3);
                P2PTxnInfo txnInfo2 = model.getTxnInfo();
                if (txnInfo2 != null) {
                    strI = txnInfo2.getWalletSystemTxnId();
                    str = string;
                } else {
                    str = string;
                    strI = null;
                }
            }
        } else {
            string = context.getString(Kuh1mAB7.bank_mt_order_txn_id);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (strI2.length() > 8) {
                String strSubstring = strI2.substring(0, 8);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String strSubstring2 = strI2.substring(8);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                strI = strSubstring + " " + strSubstring2;
                str = string;
            } else {
                str = string;
                strI = strI2;
            }
        }
        if (strI == null) {
            try {
                Context contextZPJpxWz = NUIvmoc.zPJpxWz();
                if (contextZPJpxWz != null && (bankMTInterfaceEszJ2B0a2 = NUIvmoc.eszJ2B0a()) != null) {
                    bankMTInterfaceEszJ2B0a2.sendHawkeyeCustomMessage(contextZPJpxWz, "PTC_TO_PPS_SDK_Checking_Reference_Number", "PostPaymentScreen", model.toString(), PBCommonNetworkCall.VerticalId.PB_MONEY_TRANSFER);
                }
            } catch (Exception e10) {
                Context contextZPJpxWz2 = NUIvmoc.zPJpxWz();
                if (contextZPJpxWz2 != null && (bankMTInterfaceEszJ2B0a = NUIvmoc.eszJ2B0a()) != null) {
                    String message = e10.getMessage();
                    if (message == null) {
                        message = e10.getLocalizedMessage();
                    }
                    String str2 = message;
                    Intrinsics.checkNotNull(str2);
                    bankMTInterfaceEszJ2B0a.sendHawkeyeCustomMessage(contextZPJpxWz2, "PTC_TO_PPS_SDK", "PostPaymentScreen", str2, PBCommonNetworkCall.VerticalId.PB_MONEY_TRANSFER);
                }
            }
        }
        return new BankPPSTxnReferenceInfo(strI == null ? "" : strI, "", str, null, null, !(strI == null || strI.length() == 0), null, 88, null);
    }

    public final ArrayList zDWsfFRp(P2PPostPaymentDataModel p2PPostPaymentDataModel, Context context) {
        String strJ = p2PPostPaymentDataModel.j();
        if (strJ == null) {
            return null;
        }
        int iHashCode = strJ.hashCode();
        if (iHashCode != -795192327) {
            if (iHashCode != -250353122) {
                if (iHashCode != 2462282) {
                    if (iHashCode != 378796732 || !strJ.equals("BALANCE")) {
                        return null;
                    }
                } else if (!strJ.equals("PPBL")) {
                    return null;
                }
            } else if (!strJ.equals("PAYTM_DIGITAL_CREDIT")) {
                return null;
            }
        } else if (!strJ.equals("wallet")) {
            return null;
        }
        return CollectionsKt.arrayListOf(eszJ2B0a(context));
    }

    public final void zPJpxWz(String str, P2PPostPaymentDataModel p2PPostPaymentDataModel) {
        P2PTxnInfo txnInfo;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString(SDKConstants.TXN_ID);
            p2PPostPaymentDataModel.a(new P2PTxnInfo(jSONObject.optString("MID"), jSONObject.optString("ORDERID"), null, strOptString, null, null, jSONObject.optString(SDKConstants.AI_TXN_AMOUNT), jSONObject.optString("STATUS"), null, jSONObject.optString(SDKConstants.RESPMSG), null, null, null, jSONObject.optString(SDKConstants.GA_RESPCODE), 7476, null));
            if (!jSONObject.isNull("PRN") && (txnInfo = p2PPostPaymentDataModel.getTxnInfo()) != null) {
                txnInfo.e(jSONObject.optString("PRN"));
            }
            eszJ2B0a.osx7Pl0E(p2PPostPaymentDataModel.getTxnInfo(), jSONObject.optString("ADDITIONAL_PARAM"));
        } catch (Exception unused) {
        }
    }
}
