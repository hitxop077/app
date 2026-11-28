package com.paytmbank.bankmt;

import com.paytmbank.networkmodule.model.PBNetworkDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public interface EY5bX {
    void a();

    void onMoneySent(PBNetworkDataModel pBNetworkDataModel);

    void onSendMoneyRequestComplete();

    void onSendMoneyRequestStart();
}
