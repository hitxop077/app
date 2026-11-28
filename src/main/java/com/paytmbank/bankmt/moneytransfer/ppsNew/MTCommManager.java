package com.paytmbank.bankmt.moneytransfer.ppsNew;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.addmoney.bankmoneytransfer.BankMTCommunicator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0006\u0010\u000b\u001a\u00020\bJ\u0006\u0010\f\u001a\u00020\bR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/paytmbank/bankmt/moneytransfer/ppsNew/MTCommManager;", "", "<init>", "()V", "mtCommunicator", "Lcom/paytmbank/bankmt/moneytransfer/ppsNew/BankMTInterface;", "getMTCommunicator", "initMTCommunicator", "", "isSampleApp", "", "initData", "initDataSample", "bankmoneytransfer_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MTCommManager {
    public static final MTCommManager INSTANCE = new MTCommManager();
    private static volatile BankMTInterface mtCommunicator;

    private MTCommManager() {
    }

    @JvmStatic
    public static final BankMTInterface getMTCommunicator() {
        if (mtCommunicator == null) {
            synchronized (MTCommManager.class) {
                try {
                    if (mtCommunicator == null) {
                        INSTANCE.initMTCommunicator(false);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return mtCommunicator;
    }

    private final void initMTCommunicator(boolean isSampleApp) {
        if (mtCommunicator == null) {
            try {
                if (isSampleApp) {
                    BankMTCommunicator.Companion companion = BankMTCommunicator.INSTANCE;
                } else {
                    BankMTCommunicator.Companion companion2 = BankMTCommunicator.INSTANCE;
                }
                Object objNewInstance = BankMTCommunicator.class.newInstance();
                Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface");
                mtCommunicator = (BankMTInterface) objNewInstance;
            } catch (Exception e10) {
                e10.toString();
            } catch (Throwable th2) {
                th2.toString();
            }
        }
    }

    public final void initData() {
        initMTCommunicator(false);
    }

    public final void initDataSample() {
        initMTCommunicator(true);
    }
}
