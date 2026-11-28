package com.paytmbank.bankmt;

import com.paytm.android.chat.bean.jsonbean.TxNotifyData;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class HTDmd {
    public static final HTDmd eszJ2B0a = new HTDmd();

    public final String aXYSYCVY(Integer num) {
        if (num == null) {
            return "TXN_FAILURE";
        }
        if (num.intValue() == 1) {
            return "TXN_SUCCESS";
        }
        return num.intValue() == 2 ? "TXN_FAILURE" : TxNotifyData.PAYMENT_STATUS_TXN_PENDING;
    }

    public final JnxaAci eszJ2B0a(P2PCheckStatusResponseV2 p2pCheckStatusResponse) {
        List txnList;
        TxnListItemV3 txnListItemV3;
        List txnList2;
        TxnListItemV3 txnListItemV4;
        List txnList3;
        TxnListItemV3 txnListItemV5;
        Intrinsics.checkNotNullParameter(p2pCheckStatusResponse, "p2pCheckStatusResponse");
        O4Wup9pT o4Wup9pT = new O4Wup9pT();
        o4Wup9pT.c(String.valueOf(p2pCheckStatusResponse.getOrderId()));
        HTDmd hTDmd = eszJ2B0a;
        Response response = p2pCheckStatusResponse.getResponse();
        String txnType = null;
        o4Wup9pT.a(hTDmd.aXYSYCVY((response == null || (txnList3 = response.getTxnList()) == null || (txnListItemV5 = (TxnListItemV3) CollectionsKt.getOrNull(txnList3, 0)) == null) ? null : txnListItemV5.getStatus()));
        Response response2 = p2pCheckStatusResponse.getResponse();
        o4Wup9pT.b(String.valueOf((response2 == null || (txnList2 = response2.getTxnList()) == null || (txnListItemV4 = (TxnListItemV3) txnList2.get(0)) == null) ? null : txnListItemV4.getTxnAmount()));
        Response response3 = p2pCheckStatusResponse.getResponse();
        if (response3 != null && (txnList = response3.getTxnList()) != null && (txnListItemV3 = (TxnListItemV3) txnList.get(0)) != null) {
            txnType = txnListItemV3.getTxnType();
        }
        o4Wup9pT.d(String.valueOf(txnType));
        JnxaAci jnxaAci = new JnxaAci();
        jnxaAci.a(o4Wup9pT);
        return jnxaAci;
    }
}
