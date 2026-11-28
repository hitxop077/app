package com.paytm.android.pd.common.usecases;

import java.util.Locale;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.chat.moneytransfer.LastMessage;
import p760z3.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class HicDZW implements GU39Hcg {
    public final com.paytm.android.pd.common.manager.utility.MY3jR eszJ2B0a;

    public HicDZW(com.paytm.android.pd.common.manager.utility.MY3jR utility) {
        Intrinsics.checkNotNullParameter(utility, "utility");
        this.eszJ2B0a = utility;
    }

    public final String aXYSYCVY(long j10) {
        if (j10 <= 0) {
            return "";
        }
        L3.MY3jR mY3jRELbhX59K = p761z4.AAnYcst.eLbhX59K(j10);
        if (mY3jRELbhX59K.aXYSYCVY()) {
            return this.eszJ2B0a.getString(VI3TfJlk.pd_at) + " " + mY3jRELbhX59K.eszJ2B0a();
        }
        if (mY3jRELbhX59K.eLbhX59K()) {
            String lowerCase = mY3jRELbhX59K.eszJ2B0a().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return lowerCase;
        }
        return this.eszJ2B0a.getString(VI3TfJlk.pd_on) + " " + mY3jRELbhX59K.eszJ2B0a();
    }

    @Override // com.paytm.android.pd.common.usecases.GU39Hcg
    public Pair eszJ2B0a(LastMessage lastMessage, boolean z10) {
        Pair pair;
        if (lastMessage != null && lastMessage.getIsHidden()) {
            return new Pair("", "");
        }
        if (!(lastMessage instanceof LastMessage.PaymentMessage)) {
            if (!(lastMessage instanceof LastMessage.OtherMessage)) {
                return new Pair("", "");
            }
            LastMessage.OtherMessage otherMessage = (LastMessage.OtherMessage) lastMessage;
            return new Pair(otherMessage.getPreviewText(), otherMessage.getPreviewText());
        }
        LastMessage.PaymentMessage paymentMessage = (LastMessage.PaymentMessage) lastMessage;
        String strOZ7qYn = com.paytm.android.pd.tomobile.HicDZW.eszJ2B0a.oZ7qYn(paymentMessage.getAmount());
        if (paymentMessage.isSender()) {
            int txnStatus = paymentMessage.getTxnStatus();
            if (txnStatus == 0) {
                String strQ1ORKN = this.eszJ2B0a.q1ORKN(VI3TfJlk.pd_last_payment_sent_success_re, strOZ7qYn);
                pair = new Pair(strQ1ORKN, strQ1ORKN);
            } else if (txnStatus != 1) {
                String strQ1ORKN2 = this.eszJ2B0a.q1ORKN(VI3TfJlk.pd_last_payment_sent_pending, strOZ7qYn);
                pair = new Pair(strQ1ORKN2, strQ1ORKN2);
            } else {
                String strQ1ORKN3 = this.eszJ2B0a.q1ORKN(VI3TfJlk.pd_last_payment_sent_failed, strOZ7qYn);
                pair = new Pair(strQ1ORKN3, strQ1ORKN3);
            }
        } else {
            int txnStatus2 = paymentMessage.getTxnStatus();
            if (txnStatus2 == 0) {
                String strQ1ORKN4 = this.eszJ2B0a.q1ORKN(VI3TfJlk.pd_last_payment_received_success_re, strOZ7qYn);
                pair = new Pair(strQ1ORKN4, strQ1ORKN4);
            } else if (txnStatus2 != 1) {
                String strQ1ORKN5 = this.eszJ2B0a.q1ORKN(VI3TfJlk.pd_last_payment_received_pending, strOZ7qYn);
                pair = new Pair(strQ1ORKN5, strQ1ORKN5);
            } else {
                String strQ1ORKN6 = this.eszJ2B0a.q1ORKN(VI3TfJlk.pd_last_payment_received_failed, strOZ7qYn);
                pair = new Pair(strQ1ORKN6, strQ1ORKN6);
            }
        }
        String strZDWsfFRp = (String) pair.component1();
        String str = (String) pair.component2();
        String strAXYSYCVY = aXYSYCVY(paymentMessage.getTxnTimestamp());
        if (z10) {
            strZDWsfFRp = Lx1jI.zDWsfFRp(CollectionsKt.listOf((Object[]) new String[]{strZDWsfFRp, strAXYSYCVY}));
        }
        return new Pair(strZDWsfFRp, Lx1jI.zDWsfFRp(CollectionsKt.listOf((Object[]) new String[]{str, strAXYSYCVY})));
    }
}
