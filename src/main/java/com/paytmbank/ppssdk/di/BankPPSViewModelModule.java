package com.paytmbank.ppssdk.di;

import M8.X7A0Z9c;
import androidx.lifecycle.KpPYc30;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/paytmbank/ppssdk/di/BankPPSViewModelModule;", "", "<init>", "()V", "Landroidx/lifecycle/KpPYc30$RFQ3AA8;", "bankPPSPostTxnViewModelFactory", "Landroidx/lifecycle/KpPYc30$RFQ3AA8;", "getBankPPSPostTxnViewModelFactory", "()Landroidx/lifecycle/KpPYc30$RFQ3AA8;", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankPPSViewModelModule {
    public static final BankPPSViewModelModule INSTANCE = new BankPPSViewModelModule();
    private static final KpPYc30.RFQ3AA8 bankPPSPostTxnViewModelFactory = new X7A0Z9c();
    public static final int $stable = 8;

    private BankPPSViewModelModule() {
    }

    public final KpPYc30.RFQ3AA8 getBankPPSPostTxnViewModelFactory() {
        return bankPPSPostTxnViewModelFactory;
    }
}
