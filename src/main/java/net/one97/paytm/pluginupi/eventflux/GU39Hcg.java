package net.one97.paytm.pluginupi.eventflux;

import com.google.gson.Gson;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.PassbookEventFluxGenericModel;
import net.one97.paytm.eventflux.model.SFEventModel;
import net.one97.paytm.eventflux.model.SFEventType;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.lite.UPILiteSDKInteractor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class GU39Hcg implements com.paytm.eventflux.sdk.JQAVH {
    public static final List gmzPK;
    public static final GU39Hcg njNibPNp;
    public static String vo5p9AUA;
    public static final int zYD7SXW6;

    static {
        GU39Hcg gU39Hcg = new GU39Hcg();
        njNibPNp = gU39Hcg;
        vo5p9AUA = "TPAP_MONEYTRANSFER";
        gmzPK = CollectionsKt.listOf((Object[]) new EventType[]{EventType.STOREFRONT_EVENT, EventType.KYC_ONBOARDING, EventType.UPI_ONBOARDING, EventType.H5_TO_ONBOARDING_JSON, EventType.UPI_PROFILE_CHANGE_EVENT, EventType.LITE_BALANCE_REFRESH, EventType.PPS_TO_PASSBOOK_EVENT, EventType.H5_UPI_PLUGIN_SDK_LITE_ONBOARDED, EventType.NATIVE_TO_H5_FLOW, EventType.MT_OFFLINE_TRANSACTION_STATUS_EVENT, EventType.BIO_AUTH_DEREGISTER});
        gU39Hcg.uTIfLNK0();
        zYD7SXW6 = 8;
    }

    public final SFEventModel aXYSYCVY(String sTxnId, String sfMetaId) {
        Intrinsics.checkNotNullParameter(sTxnId, "sTxnId");
        Intrinsics.checkNotNullParameter(sfMetaId, "sfMetaId");
        return new SFEventModel(SFEventType.SF_REMINDER_REMOVE_ITEM.INSTANCE, null, null, sTxnId, null, sfMetaId, 22, null);
    }

    public final void dUI84(Object eventValue) {
        Intrinsics.checkNotNullParameter(eventValue, "eventValue");
        if (eventValue instanceof p289jd.RFQ3AA8) {
            ivfTYNl(EventType.H5_UPI_PLUGIN_SDK_LITE_ONBOARDED, (com.paytm.eventflux.sdk.GU39Hcg) eventValue);
        }
    }

    public final void eLbhX59K(Object eventValue) {
        Intrinsics.checkNotNullParameter(eventValue, "eventValue");
        if (eventValue instanceof com.paytm.eventflux.sdk.GU39Hcg) {
            ivfTYNl(EventType.STOREFRONT_EVENT, (com.paytm.eventflux.sdk.GU39Hcg) eventValue);
        }
    }

    public final SFEventModel eszJ2B0a(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return new SFEventModel(SFEventType.SF_WIDGET_REFRESH.INSTANCE, null, null, null, tag, null, 46, null);
    }

    @Override // com.paytm.eventflux.sdk.JQAVH
    public String getPublisherName() {
        return vo5p9AUA;
    }

    public final void ivfTYNl(EventType eventType, com.paytm.eventflux.sdk.GU39Hcg eventValue) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventValue, "eventValue");
        O0DWnU.eszJ2B0a(UPILiteSDKInteractor.eszJ2B0a.o2Yc6s8(), GU39Hcg.class.getSimpleName() + "eventFired");
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.uTIfLNK0(this, eventType, eventValue);
    }

    public final void oZ7qYn() {
        ivfTYNl(EventType.STOREFRONT_EVENT, new SFEventModel(SFEventType.SF_WIDGET_REFRESH.INSTANCE, null, null, null, "upi_lite", null, 46, null));
    }

    public final void osx7Pl0E(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        MY3jR mY3jR = new MY3jR();
        mY3jR.eszJ2B0a(source);
        ivfTYNl(EventType.LITE_BALANCE_REFRESH, mY3jR);
    }

    public final void q1ORKN(EventType eventType, Object eventValue) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventValue, "eventValue");
        boolean z10 = eventValue instanceof com.paytm.eventflux.sdk.GU39Hcg;
        if (!z10 || !gmzPK.contains(eventType)) {
            if (z10) {
                O0DWnU.eszJ2B0a("EventFlux", "publishEventFlux() -  eventType is not supported");
                return;
            } else {
                O0DWnU.eszJ2B0a("EventFlux", "publishEventFlux() -  incorrect event type");
                return;
            }
        }
        ivfTYNl(eventType, (com.paytm.eventflux.sdk.GU39Hcg) eventValue);
        O0DWnU.eszJ2B0a("EventFlux", "publishEventFlux() - publised ->  " + eventType + " | " + eventValue);
    }

    public final void qLLw0g(Object eventValue) {
        Intrinsics.checkNotNullParameter(eventValue, "eventValue");
        if (eventValue instanceof com.paytm.eventflux.sdk.GU39Hcg) {
            ivfTYNl(EventType.STOREFRONT_EVENT, (com.paytm.eventflux.sdk.GU39Hcg) eventValue);
        }
    }

    public final void rjljd6i(EventType eventType, com.paytm.eventflux.sdk.GU39Hcg eventValue) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventValue, "eventValue");
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.uTIfLNK0(this, eventType, eventValue);
        O0DWnU.eszJ2B0a("UpiEventFluxPublisherImpl", GU39Hcg.class.getSimpleName() + "eventFired");
    }

    public final void uTIfLNK0() {
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.yxejkub(this, gmzPK);
    }

    public final void zDWsfFRp(PassbookEventFluxGenericModel contract) {
        Intrinsics.checkNotNullParameter(contract, "contract");
        try {
            new Gson().toJson(contract);
        } catch (Exception unused) {
        }
        ivfTYNl(EventType.PPS_TO_PASSBOOK_EVENT, contract);
    }

    public final void zPJpxWz(Object eventValue) {
        Intrinsics.checkNotNullParameter(eventValue, "eventValue");
        if (eventValue instanceof com.paytm.eventflux.sdk.GU39Hcg) {
            ivfTYNl(EventType.UPI_PROFILE_CHANGE_EVENT, (com.paytm.eventflux.sdk.GU39Hcg) eventValue);
        }
    }
}
