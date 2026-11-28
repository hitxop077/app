package com.paytmbank.walletnew.p2b.listener;

import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\t"}, d2 = {"Lcom/paytmbank/walletnew/p2b/listener/P2bAddMoneyInteractionListener;", "", "onAddMoneyVerifyResponse", "", "var1", "", "onAddMoneyInvalidAmountEntered", "onAddMoneyRequestStart", "onAddMoneyRequestComplete", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface P2bAddMoneyInteractionListener {
    void onAddMoneyInvalidAmountEntered(String var1);

    void onAddMoneyRequestComplete();

    void onAddMoneyRequestStart();

    void onAddMoneyVerifyResponse(String var1);
}
