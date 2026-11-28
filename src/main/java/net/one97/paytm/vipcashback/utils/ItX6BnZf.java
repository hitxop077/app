package net.one97.paytm.vipcashback.utils;

import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import net.one97.paytm.common.entity.vipcashback.ScratchCardFluxModel;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.ScratchCardJsonFluxModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class ItX6BnZf implements com.paytm.eventflux.sdk.Lx1jI {
    public static IDClkQ0 gmzPK;
    public static final ItX6BnZf njNibPNp = new ItX6BnZf();
    public static final EventType vo5p9AUA = EventType.H5_TO_CASHBACK_CARDS;
    public static final int zYD7SXW6 = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ivfTYNl(Function1 function1, com.paytm.eventflux.sdk.MY3jR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.eLbhX59K() != vo5p9AUA || !(event.eszJ2B0a() instanceof ScratchCardJsonFluxModel)) {
            return true;
        }
        Gson gson = new Gson();
        com.paytm.eventflux.sdk.GU39Hcg gU39HcgEszJ2B0a = event.eszJ2B0a();
        Intrinsics.checkNotNull(gU39HcgEszJ2B0a, "null cannot be cast to non-null type net.one97.paytm.eventflux.model.ScratchCardJsonFluxModel");
        ScratchCardFluxModel scratchCardFluxModel = (ScratchCardFluxModel) gson.fromJson(((ScratchCardJsonFluxModel) gU39HcgEszJ2B0a).getData(), ScratchCardFluxModel.class);
        if (scratchCardFluxModel == null) {
            return true;
        }
        function1.invoke(scratchCardFluxModel);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean zDWsfFRp(com.paytm.eventflux.sdk.MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return true;
    }

    public final void eLbhX59K(final Function1 getSubscriberEvent) {
        Intrinsics.checkNotNullParameter(getSubscriberEvent, "getSubscriberEvent");
        gmzPK = com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.mTWLV(this, vo5p9AUA, new Function1() { // from class: net.one97.paytm.vipcashback.utils.PGzD6265
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ItX6BnZf.zDWsfFRp((com.paytm.eventflux.sdk.MY3jR) obj));
            }
        }, new Function1() { // from class: net.one97.paytm.vipcashback.utils.AliKj1I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ItX6BnZf.ivfTYNl(getSubscriberEvent, (com.paytm.eventflux.sdk.MY3jR) obj));
            }
        });
    }

    @Override // com.paytm.eventflux.sdk.Lx1jI
    public String getSubscriberName() {
        return CJRCommonNetworkCall.VerticalId.CASHBACK.toString();
    }

    public final void osx7Pl0E() {
        IDClkQ0 iDClkQ0 = gmzPK;
        if (iDClkQ0 != null) {
            if (iDClkQ0 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("job");
                iDClkQ0 = null;
            }
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
    }
}
