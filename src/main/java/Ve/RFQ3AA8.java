package Ve;

import com.paytm.eventflux.sdk.GU39Hcg;
import com.paytm.eventflux.sdk.HicDZW;
import com.paytm.eventflux.sdk.Lx1jI;
import com.paytm.eventflux.sdk.N1vNRFSd;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import net.one97.paytm.eventflux.EventType;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class RFQ3AA8 implements Lx1jI {
    public final List njNibPNp = CollectionsKt.listOf((Object[]) new EventType[]{EventType.UPI_PROFILE_CHANGE_EVENT, EventType.KYC_DATA_UPDATE, EventType.H5_TO_NATIVE_FLOW, EventType.LITE_BALANCE_REFRESH, EventType.BIO_AUTH_DEREGISTER});
    public static final MY3jR vo5p9AUA = new MY3jR(null);
    public static final int gmzPK = 8;
    public static final Lazy zYD7SXW6 = LazyKt.lazy(new Function0() { // from class: Ve.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RFQ3AA8.zDWsfFRp();
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void eszJ2B0a(GU39Hcg gU39Hcg, HicDZW hicDZW);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RFQ3AA8 eszJ2B0a() {
            return (RFQ3AA8) RFQ3AA8.zYD7SXW6.getValue();
        }

        public MY3jR() {
        }
    }

    public static final boolean dUI84(RFQ3AA8 rfq3aa8, AAnYcst aAnYcst, com.paytm.eventflux.sdk.MY3jR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        rfq3aa8.ivfTYNl("UPI Profile Change Event Received = type -> " + event.eLbhX59K() + " | data -> " + event.eszJ2B0a());
        GU39Hcg gU39HcgEszJ2B0a = event.eszJ2B0a();
        if (gU39HcgEszJ2B0a == null) {
            return true;
        }
        aAnYcst.eszJ2B0a(gU39HcgEszJ2B0a, event.eLbhX59K());
        return true;
    }

    public static final RFQ3AA8 zDWsfFRp() {
        return new RFQ3AA8();
    }

    @Override // com.paytm.eventflux.sdk.Lx1jI
    public String getSubscriberName() {
        return CJRCommonNetworkCall.VerticalId.TPAP_UPI.toString();
    }

    public final IDClkQ0 osx7Pl0E(final AAnYcst callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ivfTYNl("Subscribing for UPI Profile Change Events");
        return N1vNRFSd.rtsRj(N1vNRFSd.eszJ2B0a, this, this.njNibPNp, null, new Function1() { // from class: Ve.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(RFQ3AA8.dUI84(this.njNibPNp, callback, (com.paytm.eventflux.sdk.MY3jR) obj));
            }
        }, 4, null);
    }

    private final void ivfTYNl(String str) {
    }
}
