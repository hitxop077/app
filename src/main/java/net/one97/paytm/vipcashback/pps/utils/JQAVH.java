package net.one97.paytm.vipcashback.pps.utils;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import net.one97.paytm.eventflux.EventType;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class JQAVH implements com.paytm.eventflux.sdk.Lx1jI {
    public static IDClkQ0 gmzPK;
    public static final JQAVH njNibPNp = new JQAVH();
    public static final EventType vo5p9AUA = EventType.CASHBACK;
    public static final int zYD7SXW6 = 8;

    public static final boolean ivfTYNl(Function1 function1, com.paytm.eventflux.sdk.MY3jR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.eLbhX59K() != vo5p9AUA || !(event.eszJ2B0a() instanceof p289jd.MY3jR)) {
            return true;
        }
        com.paytm.eventflux.sdk.GU39Hcg gU39HcgEszJ2B0a = event.eszJ2B0a();
        p289jd.MY3jR mY3jR = gU39HcgEszJ2B0a instanceof p289jd.MY3jR ? (p289jd.MY3jR) gU39HcgEszJ2B0a : null;
        if (mY3jR == null || !Intrinsics.areEqual(mY3jR.getCashbackEventType(), p289jd.AAnYcst.C1473AAnYcst.aXYSYCVY)) {
            return true;
        }
        com.paytm.eventflux.sdk.GU39Hcg gU39HcgEszJ2B0a2 = event.eszJ2B0a();
        Intrinsics.checkNotNull(gU39HcgEszJ2B0a2, "null cannot be cast to non-null type net.one97.paytm.eventflux.model.CashbackEventFluxModel");
        String scratchCardIds = ((p289jd.MY3jR) gU39HcgEszJ2B0a2).getScratchCardIds();
        if (scratchCardIds == null || scratchCardIds.length() == 0) {
            return true;
        }
        function1.invoke(scratchCardIds);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean zDWsfFRp(com.paytm.eventflux.sdk.MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return true;
    }

    public final void eLbhX59K(final Function1 getSubscriberEvent) {
        Intrinsics.checkNotNullParameter(getSubscriberEvent, "getSubscriberEvent");
        gmzPK = com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.mTWLV(this, vo5p9AUA, new Function1() { // from class: net.one97.paytm.vipcashback.pps.utils.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(JQAVH.zDWsfFRp((com.paytm.eventflux.sdk.MY3jR) obj));
            }
        }, new Function1() { // from class: net.one97.paytm.vipcashback.pps.utils.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(JQAVH.ivfTYNl(getSubscriberEvent, (com.paytm.eventflux.sdk.MY3jR) obj));
            }
        });
    }

    @Override // com.paytm.eventflux.sdk.Lx1jI
    public String getSubscriberName() {
        return "Growth";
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
