package Op;

import android.content.Context;
import com.paytm.eventflux.sdk.GU39Hcg;
import com.paytm.eventflux.sdk.Lx1jI;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.chat.ChatEnrichedData;
import net.one97.paytm.eventflux.model.chat.ChatEventModel;
import net.one97.paytm.eventflux.model.chat.ChatPaymentEventEnrichData;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.vipcashback.helper.CuakH3s9;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class XbU7b implements Lx1jI {
    public static IDClkQ0 vskcqLTQ;
    public static final XbU7b njNibPNp = new XbU7b();
    public static final String vo5p9AUA = "PaymentEventService";
    public static final String gmzPK = "socket";
    public static final String zYD7SXW6 = "emqx";
    public static final EventType xINpNt2d = EventType.CHAT_EVENT;
    public static final Set fdmP9GD = new LinkedHashSet();
    public static final int pz7TsV = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean dUI84(com.paytm.eventflux.sdk.MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return true;
    }

    private final void eLbhX59K(String str) {
        try {
            String buildType = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getBuildType();
            if (buildType != null) {
                int iHashCode = buildType.hashCode();
                if (iHashCode == -1897523141) {
                    buildType.equals(SDKConstants.KEY_STAGING_API);
                } else if (iHashCode == 95458899) {
                    buildType.equals("debug");
                } else {
                    if (iHashCode != 547382528) {
                        return;
                    }
                    buildType.equals("launchtime");
                }
            }
        } catch (Exception unused) {
        }
    }

    public static final boolean oZ7qYn(com.paytm.eventflux.sdk.MY3jR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.eLbhX59K() != xINpNt2d || !(event.eszJ2B0a() instanceof ChatEventModel)) {
            return true;
        }
        XbU7b xbU7b = njNibPNp;
        xbU7b.eLbhX59K("Payment Logs : Received Chat Event Model " + event.eszJ2B0a());
        GU39Hcg gU39HcgEszJ2B0a = event.eszJ2B0a();
        Intrinsics.checkNotNull(gU39HcgEszJ2B0a, "null cannot be cast to non-null type net.one97.paytm.eventflux.model.chat.ChatEventModel");
        ChatEventModel chatEventModel = (ChatEventModel) gU39HcgEszJ2B0a;
        ChatEnrichedData enrichedData = chatEventModel.getEnrichedData();
        ChatPaymentEventEnrichData paymentEventEnrichData = enrichedData != null ? enrichedData.getPaymentEventEnrichData() : null;
        boolean zIsReceiveMoneyEvent = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().isReceiveMoneyEvent(chatEventModel);
        xbU7b.eLbhX59K("Payment Logs : Source : " + chatEventModel.getSource());
        xbU7b.eLbhX59K("Payment Logs : bck : " + chatEventModel.getBck());
        xbU7b.eLbhX59K("Payment Logs : Payment Status : " + (paymentEventEnrichData != null ? paymentEventEnrichData.getRawStatus() : null));
        xbU7b.eLbhX59K("Payment Logs : txnUniqueKey : " + (paymentEventEnrichData != null ? paymentEventEnrichData.getTxnUniqueKey() : null));
        String txnUniqueKey = paymentEventEnrichData != null ? paymentEventEnrichData.getTxnUniqueKey() : null;
        Set set = fdmP9GD;
        xbU7b.eLbhX59K("Payment Logs : TxnId case : " + txnUniqueKey + " Duplicate Txn Id case : " + CollectionsKt.contains(set, paymentEventEnrichData != null ? paymentEventEnrichData.getTxnUniqueKey() : null));
        xbU7b.eLbhX59K("----------------------------------------------------------------");
        if (!xbU7b.ivfTYNl(chatEventModel.getSource()) || !zIsReceiveMoneyEvent) {
            return true;
        }
        String txnUniqueKey2 = paymentEventEnrichData != null ? paymentEventEnrichData.getTxnUniqueKey() : null;
        if (txnUniqueKey2 == null || txnUniqueKey2.length() == 0 || CollectionsKt.contains(set, paymentEventEnrichData.getTxnUniqueKey())) {
            return true;
        }
        xbU7b.eLbhX59K(" Received money all validation check passed");
        String txnUniqueKey3 = paymentEventEnrichData.getTxnUniqueKey();
        if (txnUniqueKey3 == null) {
            return true;
        }
        set.add(txnUniqueKey3);
        net.one97.paytm.vipcashback.helper.LNd998w.njNibPNp.aXYSYCVY(xbU7b.zDWsfFRp(txnUniqueKey3));
        return true;
    }

    @Override // com.paytm.eventflux.sdk.Lx1jI
    public String getSubscriberName() {
        return "TRANSACTION_EVENTS_SUMMARY";
    }

    public final boolean ivfTYNl(String str) {
        return Intrinsics.areEqual(str, gmzPK) || Intrinsics.areEqual(str, zYD7SXW6);
    }

    public final void osx7Pl0E(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            vskcqLTQ = com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.mTWLV(this, xINpNt2d, new Function1() { // from class: Op.LNd998w
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(XbU7b.dUI84((com.paytm.eventflux.sdk.MY3jR) obj));
                }
            }, new Function1() { // from class: Op.N1vNRFSd
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(XbU7b.oZ7qYn((com.paytm.eventflux.sdk.MY3jR) obj));
                }
            });
        } catch (Exception e10) {
            eLbhX59K("Exception occurred " + e10.getStackTrace());
        }
    }

    public final void rjljd6i() {
        IDClkQ0 iDClkQ0 = vskcqLTQ;
        if (iDClkQ0 != null) {
            if (iDClkQ0 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("job");
                iDClkQ0 = null;
            }
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        fdmP9GD.clear();
    }

    public final String zDWsfFRp(String str) {
        try {
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            CuakH3s9.MY3jR mY3jR = CuakH3s9.eLbhX59K;
            jSONObject.put(mY3jR.oZ7qYn(), str);
            jSONObject.put(mY3jR.osx7Pl0E(), mY3jR.dUI84());
            jSONArray.put(jSONObject);
            String string = jSONArray.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        } catch (Exception e10) {
            e10.getLocalizedMessage();
            return "";
        }
    }
}
