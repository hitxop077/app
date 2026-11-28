package com.paytm.android.pd.tomobilenew.repo;

import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.chat.moneytransfer.LastMessage;
import p497q7.SFMiYa;
import p524r4.CachedSuggestion;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class JQAVH {
    public static final String aXYSYCVY(long j10) {
        long j11 = j10 / ((long) 3600);
        if (j11 < 1) {
            return "<1h";
        }
        if (j11 < 6) {
            return "1-6h";
        }
        if (j11 < 24) {
            return "6-24h";
        }
        if (j11 < 72) {
            return "1-3d";
        }
        return j11 < 168 ? "3-7d" : ">7d";
    }

    public static final CachedSuggestion eLbhX59K(p524r4.HicDZW hicDZW, int i10) {
        Intrinsics.checkNotNullParameter(hicDZW, "<this>");
        String constructedFromSource = hicDZW.getConstructedFromSource();
        String identifier = hicDZW.getIdentifier();
        String ruleID = hicDZW.getRuleID();
        String experimentID = hicDZW.getExperimentID();
        String customType = hicDZW.getCustomType();
        String displayName = hicDZW.getDisplayName();
        String imageURL = hicDZW.getImageURL();
        String deeplink = hicDZW.getDeeplink();
        String combinedRuleIds = hicDZW.getCombinedRuleIds();
        boolean zAreEqual = Intrinsics.areEqual(hicDZW.isChannelPinned(), Boolean.TRUE);
        LastMessage lastMessage = hicDZW.getLastMessage();
        LastMessage.PaymentMessage paymentMessage = lastMessage instanceof LastMessage.PaymentMessage ? (LastMessage.PaymentMessage) lastMessage : null;
        boolean z10 = false;
        if (paymentMessage != null && !paymentMessage.isSender()) {
            z10 = true;
        }
        return new CachedSuggestion(constructedFromSource, i10, identifier, ruleID, experimentID, customType, displayName, imageURL, deeplink, combinedRuleIds, zAreEqual, z10, hicDZW.getRemType(), hicDZW.getReminderType());
    }

    public static final String eszJ2B0a(long j10) {
        if (j10 < 60) {
            return j10 + "s";
        }
        if (j10 < 3600) {
            return (j10 / ((long) 60)) + SFMiYa.CHANNELS_MERCHANT_TYPE;
        }
        long j11 = 3600;
        return (j10 / j11) + "h" + ((j10 % j11) / ((long) 60)) + SFMiYa.CHANNELS_MERCHANT_TYPE;
    }
}
