package Mi;

import com.paytm.eventflux.sdk.JQAVH;
import kotlin.collections.CollectionsKt;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.PhoenixContainerEventModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR implements JQAVH {
    public static final MY3jR njNibPNp = new MY3jR();

    public final void aXYSYCVY(String str, String str2, String str3, Integer num) {
        eszJ2B0a(EventType.PHOENIX_ERROR_SCREEN_SHOWN, new PhoenixContainerEventModel(str, str2, null, str3, num, 4, null));
    }

    public final void eLbhX59K(String str, String str2, String str3) {
        eszJ2B0a(EventType.PHOENIX_LANDING_PAGE_LOADED, new PhoenixContainerEventModel(str, str2, str3, null, null, 24, null));
    }

    public final void eszJ2B0a(EventType eventType, PhoenixContainerEventModel phoenixContainerEventModel) {
        com.paytm.eventflux.sdk.N1vNRFSd n1vNRFSd = com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a;
        n1vNRFSd.yxejkub(this, CollectionsKt.listOf(eventType));
        n1vNRFSd.uTIfLNK0(this, eventType, phoenixContainerEventModel);
        eventType.name();
    }

    @Override // com.paytm.eventflux.sdk.JQAVH
    public String getPublisherName() {
        return "PHOENIX_CONTAINER";
    }
}
