package Kl;

import com.google.gson.Gson;
import com.paytm.eventflux.sdk.HicDZW;
import com.paytm.eventflux.sdk.JQAVH;
import com.paytm.eventflux.sdk.N1vNRFSd;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.SFEventModel;
import p451om.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR implements JQAVH {
    public final String njNibPNp;
    public final String vo5p9AUA = "EventFluxPublisherImpl";
    public final List gmzPK = CollectionsKt.listOf(EventType.STOREFRONT_EVENT);

    public MY3jR(String str) {
        this.njNibPNp = str;
    }

    private final void eLbhX59K() {
        N1vNRFSd.eszJ2B0a.yxejkub(this, this.gmzPK);
    }

    public final void aXYSYCVY(HicDZW sfEventType, SFEventModel sfEventModel) {
        Intrinsics.checkNotNullParameter(sfEventType, "sfEventType");
        Intrinsics.checkNotNullParameter(sfEventModel, "sfEventModel");
        eLbhX59K();
        N1vNRFSd.eszJ2B0a.uTIfLNK0(this, sfEventType, sfEventModel);
        eszJ2B0a(sfEventType, sfEventModel);
    }

    public final void eszJ2B0a(HicDZW hicDZW, SFEventModel sFEventModel) {
        String strValueOf;
        try {
            EventType eventType = hicDZW instanceof EventType ? (EventType) hicDZW : null;
            if (eventType == null || (strValueOf = eventType.name()) == null) {
                strValueOf = String.valueOf(hicDZW.getValue());
            }
            Ac.HicDZW.eLbhX59K("Recharges: Publishing Event=" + strValueOf + " SFEventType=" + sFEventModel.getSfEventType().getType() + " Publisher=" + getPublisherName() + " Payload=" + new Gson().toJson(sFEventModel));
        } catch (Throwable unused) {
        }
    }

    @Override // com.paytm.eventflux.sdk.JQAVH
    public String getPublisherName() {
        String str = this.njNibPNp;
        return str == null ? XbU7b.RECHARGES.getValue() : str;
    }

    public final void zDWsfFRp() {
        N1vNRFSd.eszJ2B0a.bsO5Vo(this);
    }
}
