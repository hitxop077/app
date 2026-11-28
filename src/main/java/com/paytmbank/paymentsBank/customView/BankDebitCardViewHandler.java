package com.paytmbank.paymentsBank.customView;

import G8.ROakya;
import android.os.CountDownTimer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class BankDebitCardViewHandler {
    private static final long COUNT_DOWN_INTERVAL = 500;
    private static final long REFRESH_CARD_TIMER = 120000;
    private static ROakya mCardDetailModel;
    private static CountDownTimer mCountDownTimer;
    private static DebitCardState mCurrentCardState = DebitCardState.MASKED_CARD;
    private static long mCountTimer = 0;

    public static void cancelTimer() {
        CountDownTimer countDownTimer = mCountDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            mCountDownTimer = null;
            mCountTimer = 0L;
        }
    }

    public static void setCurrentCardState(DebitCardState debitCardState) {
        mCurrentCardState = debitCardState;
    }
}
