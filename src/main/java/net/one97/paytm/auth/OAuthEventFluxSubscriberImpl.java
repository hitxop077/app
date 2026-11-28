package net.one97.paytm.auth;

import com.paytm.eventflux.sdk.GU39Hcg;
import com.paytm.eventflux.sdk.HicDZW;
import com.paytm.eventflux.sdk.Lx1jI;
import com.paytm.eventflux.sdk.MY3jR;
import com.paytm.eventflux.sdk.N1vNRFSd;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import net.one97.paytm.auth.OAuthEventFluxSubscriberImpl;
import net.one97.paytm.eventflux.EventType;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lnet/one97/paytm/auth/OAuthEventFluxSubscriberImpl;", "Lcom/paytm/eventflux/sdk/Lx1jI;", "<init>", "()V", "", "getSubscriberName", "()Ljava/lang/String;", "Lkotlinx/coroutines/IDClkQ0;", SFMiYa.AUTOMATIC_SUBSCRIBE, "()Lkotlinx/coroutines/IDClkQ0;", RkpDetection.RKP_TAG, "Ljava/lang/String;", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OAuthEventFluxSubscriberImpl implements Lx1jI {
    public static final int $stable = 0;
    private final String TAG = OAuthEventFluxSubscriberImpl.class.getSimpleName();

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean subscribe$lambda$0(MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean subscribe$lambda$1(OAuthEventFluxSubscriberImpl oAuthEventFluxSubscriberImpl, MY3jR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        GU39Hcg gU39HcgEszJ2B0a = event.eszJ2B0a();
        if (!(gU39HcgEszJ2B0a instanceof p289jd.GU39Hcg)) {
            return true;
        }
        String str = oAuthEventFluxSubscriberImpl.TAG;
        HicDZW hicDZWELbhX59K = event.eLbhX59K();
        ((p289jd.GU39Hcg) gU39HcgEszJ2B0a).getStatus();
        Objects.toString(hicDZWELbhX59K);
        return true;
    }

    @Override // com.paytm.eventflux.sdk.Lx1jI
    public String getSubscriberName() {
        return CJRCommonNetworkCall.VerticalId.AUTH.toString();
    }

    public final IDClkQ0 subscribe() {
        return N1vNRFSd.eszJ2B0a.rJCQt16(this, CollectionsKt.listOf(EventType.OAUTH_USER_LOGGED_IN), new Function1() { // from class: dc.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(OAuthEventFluxSubscriberImpl.subscribe$lambda$0((MY3jR) obj));
            }
        }, new Function1() { // from class: dc.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(OAuthEventFluxSubscriberImpl.subscribe$lambda$1(this.njNibPNp, (MY3jR) obj));
            }
        });
    }
}
