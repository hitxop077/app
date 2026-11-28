package net.one97.paytm.utils;

import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.eventflux.model.chat.ChatEnrichedData;
import net.one97.paytm.eventflux.model.chat.ChatEventModel;
import net.one97.paytm.eventflux.model.chat.ChatEventType;
import net.one97.paytm.eventflux.model.chat.ChatPaymentEventEnrichData;
import net.one97.paytm.eventflux.model.chat.ChatPaymentStatus;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class FsJiNjAN {
    public static final boolean eszJ2B0a(ChatEventModel chatEventModel) {
        ChatEnrichedData enrichedData;
        ChatPaymentEventEnrichData paymentEventEnrichData;
        Intrinsics.checkNotNullParameter(chatEventModel, "<this>");
        ChatEnrichedData enrichedData2 = chatEventModel.getEnrichedData();
        ChatPaymentStatus paymentStatus = null;
        if ((enrichedData2 != null ? enrichedData2.getEventType() : null) != ChatEventType.PAYMENT || (enrichedData = chatEventModel.getEnrichedData()) == null || enrichedData.isCurrentUserSender()) {
            return false;
        }
        ChatEnrichedData enrichedData3 = chatEventModel.getEnrichedData();
        if (enrichedData3 != null && (paymentEventEnrichData = enrichedData3.getPaymentEventEnrichData()) != null) {
            paymentStatus = paymentEventEnrichData.getPaymentStatus();
        }
        return paymentStatus == ChatPaymentStatus.SUCCESS && Intrinsics.areEqual(chatEventModel.getBck(), "8_11");
    }
}
