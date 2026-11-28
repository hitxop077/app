package net.one97.paytm.vipcashback.helper;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.SFEventModel;
import net.one97.paytm.eventflux.model.SFEventType;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class LNd998w implements com.paytm.eventflux.sdk.JQAVH {
    public static final LNd998w njNibPNp = new LNd998w();
    public static final String vo5p9AUA = "CashbackEventFluxPublisher";
    public static final List gmzPK = CollectionsKt.listOf((Object[]) new EventType[]{EventType.STOREFRONT_EVENT, EventType.CASHBACK, EventType.H5_TO_CASHBACK_CARDS, EventType.UPDATE_CASHBACK_SUMMARY_EVENT, EventType.CHAT_EVENT});
    public static final int zYD7SXW6 = 8;

    private final void dUI84() {
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.yxejkub(this, gmzPK);
    }

    private final void oZ7qYn() {
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.bsO5Vo(this);
    }

    public final void aXYSYCVY(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        dUI84();
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.uTIfLNK0(this, EventType.STOREFRONT_EVENT, new SFEventModel(SFEventType.SF_WIDGET_LOCAL_REFRESH.INSTANCE, null, null, null, CuakH3s9.eLbhX59K.qLLw0g(), data, 14, null));
        oZ7qYn();
    }

    public final void eszJ2B0a(com.paytm.eventflux.sdk.HicDZW eventType, p289jd.MY3jR cashbackEventModel) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(cashbackEventModel, "cashbackEventModel");
        dUI84();
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.uTIfLNK0(this, eventType, cashbackEventModel);
        oZ7qYn();
    }

    @Override // com.paytm.eventflux.sdk.JQAVH
    public String getPublisherName() {
        return "Cashback";
    }

    public final void ivfTYNl() {
        dUI84();
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.uTIfLNK0(this, EventType.STOREFRONT_EVENT, new SFEventModel(SFEventType.SF_WIDGET_LOCAL_REFRESH.INSTANCE, null, null, null, CuakH3s9.eLbhX59K.q1ORKN(), "[{\"scratchCardCount\":true}]", 14, null));
        oZ7qYn();
    }

    public final void osx7Pl0E() {
        dUI84();
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.uTIfLNK0(this, EventType.STOREFRONT_EVENT, new SFEventModel(SFEventType.SF_WIDGET_LOCAL_REFRESH.INSTANCE, null, null, null, CuakH3s9.eLbhX59K.q1ORKN(), "[{\"scratchCardReceivedOnPtsEvent\":true}]", 14, null));
        oZ7qYn();
    }

    public final void zDWsfFRp(com.paytm.eventflux.sdk.HicDZW eventType, p289jd.MY3jR scratchCardFluxModel) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(scratchCardFluxModel, "scratchCardFluxModel");
        dUI84();
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.uTIfLNK0(this, eventType, scratchCardFluxModel);
        oZ7qYn();
    }

    public final void eLbhX59K() {
    }
}
