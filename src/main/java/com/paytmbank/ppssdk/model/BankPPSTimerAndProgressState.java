package com.paytmbank.ppssdk.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/paytmbank/ppssdk/model/BankPPSTimerAndProgressState;", "", "<init>", "()V", "EmptyStateBankPPS", "BankPPSTimerStarted", "BankPPSTimerFinished", "PendingProgressBarStateBankPPS", "Lcom/paytmbank/ppssdk/model/BankPPSTimerAndProgressState$BankPPSTimerFinished;", "Lcom/paytmbank/ppssdk/model/BankPPSTimerAndProgressState$BankPPSTimerStarted;", "Lcom/paytmbank/ppssdk/model/BankPPSTimerAndProgressState$EmptyStateBankPPS;", "Lcom/paytmbank/ppssdk/model/BankPPSTimerAndProgressState$PendingProgressBarStateBankPPS;", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BankPPSTimerAndProgressState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/paytmbank/ppssdk/model/BankPPSTimerAndProgressState$BankPPSTimerFinished;", "Lcom/paytmbank/ppssdk/model/BankPPSTimerAndProgressState;", "<init>", "()V", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BankPPSTimerFinished extends BankPPSTimerAndProgressState {
        public static final int $stable = 0;
        public static final BankPPSTimerFinished INSTANCE = new BankPPSTimerFinished();

        private BankPPSTimerFinished() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/paytmbank/ppssdk/model/BankPPSTimerAndProgressState$BankPPSTimerStarted;", "Lcom/paytmbank/ppssdk/model/BankPPSTimerAndProgressState;", "<init>", "()V", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BankPPSTimerStarted extends BankPPSTimerAndProgressState {
        public static final int $stable = 0;
        public static final BankPPSTimerStarted INSTANCE = new BankPPSTimerStarted();

        private BankPPSTimerStarted() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/paytmbank/ppssdk/model/BankPPSTimerAndProgressState$EmptyStateBankPPS;", "Lcom/paytmbank/ppssdk/model/BankPPSTimerAndProgressState;", "<init>", "()V", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class EmptyStateBankPPS extends BankPPSTimerAndProgressState {
        public static final int $stable = 0;
        public static final EmptyStateBankPPS INSTANCE = new EmptyStateBankPPS();

        private EmptyStateBankPPS() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/paytmbank/ppssdk/model/BankPPSTimerAndProgressState$PendingProgressBarStateBankPPS;", "Lcom/paytmbank/ppssdk/model/BankPPSTimerAndProgressState;", "<init>", "()V", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class PendingProgressBarStateBankPPS extends BankPPSTimerAndProgressState {
        public static final int $stable = 0;
        public static final PendingProgressBarStateBankPPS INSTANCE = new PendingProgressBarStateBankPPS();

        private PendingProgressBarStateBankPPS() {
            super(null);
        }
    }

    public /* synthetic */ BankPPSTimerAndProgressState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private BankPPSTimerAndProgressState() {
    }
}
