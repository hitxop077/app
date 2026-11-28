package net.one97.paytm.moneytransfer.eas.helper;

import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.utility.UPICheckBalanceWrapper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class RFQ3AA8 extends Throwable {
    public static final int $stable = 0;
    private final UPICheckBalanceWrapper.UPICheckBalanceErrorEnum error;
    private final String instrumentId;

    public RFQ3AA8(UPICheckBalanceWrapper.UPICheckBalanceErrorEnum error, String str) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.error = error;
        this.instrumentId = str;
    }

    public final UPICheckBalanceWrapper.UPICheckBalanceErrorEnum getError() {
        return this.error;
    }

    public final String getInstrumentId() {
        return this.instrumentId;
    }
}
