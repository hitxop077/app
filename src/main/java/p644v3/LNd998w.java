package p644v3;

import D7.GU39Hcg;
import D7.HicDZW;
import D7.RFQ3AA8;
import Rt.AAnYcst;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w {
    public final boolean aXYSYCVY;
    public RFQ3AA8 eLbhX59K;
    public final boolean eszJ2B0a;
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public static final int ivfTYNl = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public LNd998w(boolean z10, boolean z11) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = z11;
    }

    public final void aXYSYCVY() {
        if (this.eszJ2B0a) {
            RFQ3AA8 rfq3aa8 = this.eLbhX59K;
            if (rfq3aa8 != null) {
                rfq3aa8.osx7Pl0E();
            }
            RFQ3AA8 rfq3aa8AXYSYCVY = RFQ3AA8.rjljd6i.aXYSYCVY(new GU39Hcg("SocketComparison", "TimeTakenToConnectMQTT"));
            this.eLbhX59K = rfq3aa8AXYSYCVY;
            if (rfq3aa8AXYSYCVY != null) {
                rfq3aa8AXYSYCVY.uTIfLNK0("SocketComparison_TimeTakenToConnectMQTT");
            }
        }
    }

    public final void eLbhX59K(Throwable th2) {
        RFQ3AA8 rfq3aa8 = this.eLbhX59K;
        if (rfq3aa8 != null) {
            Map mapZDWsfFRp = th2 != null ? zDWsfFRp(th2) : null;
            if (mapZDWsfFRp != null) {
                for (Map.Entry entry : mapZDWsfFRp.entrySet()) {
                    rfq3aa8.aXYSYCVY((String) entry.getKey(), (String) entry.getValue());
                }
                rfq3aa8.aXYSYCVY("status", SDKConstants.FALSE);
            } else {
                rfq3aa8.aXYSYCVY("status", "true");
            }
            RFQ3AA8 rfq3aa9 = this.eLbhX59K;
            if (rfq3aa9 != null) {
                eszJ2B0a(rfq3aa9);
            }
            this.eLbhX59K = null;
        }
    }

    public final void eszJ2B0a(RFQ3AA8 rfq3aa8) {
        HicDZW hicDZWDUI84;
        HicDZW hicDZWDUI85;
        if (rfq3aa8 != null) {
            rfq3aa8.eszJ2B0a(true);
        }
        if (this.aXYSYCVY) {
            String strAXYSYCVY = null;
            Long lValueOf = rfq3aa8 != null ? Long.valueOf(rfq3aa8.rjljd6i()) : null;
            String strELbhX59K = (rfq3aa8 == null || (hicDZWDUI85 = rfq3aa8.dUI84()) == null) ? null : hicDZWDUI85.eLbhX59K();
            if (rfq3aa8 != null && (hicDZWDUI84 = rfq3aa8.dUI84()) != null) {
                strAXYSYCVY = hicDZWDUI84.aXYSYCVY();
            }
            RFQ3AA8.aXYSYCVY(RFQ3AA8.eszJ2B0a, "EMQXTraces", "Trace: Time taken for " + strELbhX59K + "_" + strAXYSYCVY + " is " + lValueOf + "ms", null, 4, null);
        }
    }

    public final Map zDWsfFRp(Throwable th2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!(th2 instanceof AAnYcst)) {
            linkedHashMap.put("message", String.valueOf(th2 != null ? th2.getMessage() : null));
            return linkedHashMap;
        }
        AAnYcst aAnYcst = (AAnYcst) th2;
        linkedHashMap.put("responseCode", String.valueOf(aAnYcst.getReasonCode()));
        linkedHashMap.put("message", String.valueOf(aAnYcst.getMessage()));
        return linkedHashMap;
    }
}
