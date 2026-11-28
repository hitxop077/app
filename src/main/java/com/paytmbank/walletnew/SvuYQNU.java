package com.paytmbank.walletnew;

import com.paytmbank.networkmodule.PBCommonNetworkCall;
import java.util.Objects;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.ProfileState;
import net.one97.paytm.eventflux.model.UpiProfileEventFluxModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class SvuYQNU implements com.paytm.eventflux.sdk.Lx1jI {
    public static UHllT gmzPK;
    public static final SvuYQNU njNibPNp = new SvuYQNU();
    public static final String vo5p9AUA = SvuYQNU.class.getSimpleName();

    public static final boolean eLbhX59K(com.paytm.eventflux.sdk.MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return true;
    }

    public static final boolean zDWsfFRp(com.paytm.eventflux.sdk.MY3jR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        com.paytm.eventflux.sdk.GU39Hcg gU39HcgEszJ2B0a = event.eszJ2B0a();
        if (!(gU39HcgEszJ2B0a instanceof UpiProfileEventFluxModel)) {
            Objects.toString(gU39HcgEszJ2B0a);
            return true;
        }
        UHllT uHllT = gmzPK;
        if (uHllT != null) {
            uHllT.aJzbOa5L(gU39HcgEszJ2B0a);
        }
        ProfileState profileState = ((UpiProfileEventFluxModel) gU39HcgEszJ2B0a).getProfileState();
        Objects.toString(profileState);
        if (profileState instanceof ProfileState.UpiWalletAdded) {
            boolean value = ((ProfileState.UpiWalletAdded) profileState).getValue();
            UHllT uHllT2 = gmzPK;
            if (uHllT2 == null) {
                return true;
            }
            uHllT2.pIeOLUO0(value);
            return true;
        }
        if (!(profileState instanceof ProfileState.UpiWalletRemoved)) {
            return true;
        }
        boolean value2 = ((ProfileState.UpiWalletRemoved) profileState).getValue();
        UHllT uHllT3 = gmzPK;
        if (uHllT3 == null) {
            return true;
        }
        uHllT3.h8vFiYqL(value2);
        return true;
    }

    public final void aXYSYCVY(UHllT listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        gmzPK = listener;
    }

    public final kotlinx.coroutines.IDClkQ0 eszJ2B0a() {
        return com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.rJCQt16(this, CollectionsKt.listOf(EventType.UPI_PROFILE_CHANGE_EVENT), new Function1() { // from class: com.paytmbank.walletnew.LoWAB
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(SvuYQNU.eLbhX59K((com.paytm.eventflux.sdk.MY3jR) obj));
            }
        }, new Function1() { // from class: com.paytmbank.walletnew.QBYFX
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(SvuYQNU.zDWsfFRp((com.paytm.eventflux.sdk.MY3jR) obj));
            }
        });
    }

    @Override // com.paytm.eventflux.sdk.Lx1jI
    public String getSubscriberName() {
        return PBCommonNetworkCall.VerticalId.PB_OAUTH.toString();
    }
}
