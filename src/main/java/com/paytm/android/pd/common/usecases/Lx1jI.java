package com.paytm.android.pd.common.usecases;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.chat.moneytransfer.LastMessage;
import net.one97.paytm.common.entity.chat.moneytransfer.TintedDrawable;
import p497q7.ZQB7k;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class Lx1jI {
    public static final boolean aXYSYCVY(long j10, int i10, long j11) {
        return j11 - j10 > TimeUnit.DAYS.toMillis((long) i10);
    }

    public static /* synthetic */ boolean dUI84(boolean z10, Long l10, int i10, boolean z11, long j10, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            z11 = false;
        }
        boolean z12 = z11;
        if ((i11 & 16) != 0) {
            j10 = ZQB7k.eszJ2B0a.ivfTYNl();
        }
        return osx7Pl0E(z10, l10, i10, z12, j10);
    }

    public static final boolean eLbhX59K(LastMessage lastMessage) {
        LastMessage.PaymentMessage paymentMessage = lastMessage instanceof LastMessage.PaymentMessage ? (LastMessage.PaymentMessage) lastMessage : null;
        return paymentMessage != null && paymentMessage.getTxnStatus() == 0;
    }

    public static final Long ivfTYNl(LastMessage lastMessage) {
        if (lastMessage instanceof LastMessage.PaymentMessage) {
            return Long.valueOf(((LastMessage.PaymentMessage) lastMessage).getTxnTimestamp());
        }
        if (lastMessage instanceof LastMessage.OtherMessage) {
            return Long.valueOf(((LastMessage.OtherMessage) lastMessage).getTimestamp());
        }
        if (lastMessage == null) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final TintedDrawable oZ7qYn(LastMessage.PaymentMessage paymentMessage, O3.RFQ3AA8 communicator) {
        Intrinsics.checkNotNullParameter(paymentMessage, "<this>");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        if (eLbhX59K(paymentMessage)) {
            return null;
        }
        return communicator.sgCXktTD(paymentMessage.getPrefixIcon());
    }

    public static final boolean osx7Pl0E(boolean z10, Long l10, int i10, boolean z11, long j10) {
        if (z11) {
            return false;
        }
        if (z10) {
            return l10 != null && l10.longValue() > 0 && aXYSYCVY(l10.longValue(), i10, j10);
        }
        return true;
    }

    public static final String zDWsfFRp(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.joinToString$default(arrayList, " ", null, null, 0, null, null, 62, null);
    }
}
