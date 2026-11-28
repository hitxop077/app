package com.paytmbank.walletnew.gv.contract;

import com.paytmbank.walletnew.utilitycommon.common.paymethodresponse.CJPayMethodResponse;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lcom/paytmbank/walletnew/gv/contract/FetchPaymentListener;", "", "onRequestStart", "", "onRequestEnd", "onPaymentOptionsError", "onPaymentOptionsReceived", "cjPayMethodResponse", "Lcom/paytmbank/walletnew/utilitycommon/common/paymethodresponse/CJPayMethodResponse;", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface FetchPaymentListener {
    void onPaymentOptionsError();

    void onPaymentOptionsReceived(CJPayMethodResponse cjPayMethodResponse);

    void onRequestEnd();

    void onRequestStart();
}
