package p624ud;

import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import p466p6.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();
    public static final HashMap aXYSYCVY = new HashMap();
    public static final int eLbhX59K = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void eszJ2B0a(String str, InterfaceC2281RFQ3AA8 interfaceC2281RFQ3AA8);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements p496q6.RFQ3AA8 {
        public final /* synthetic */ MY3jR eszJ2B0a;

        public LNd998w(MY3jR mY3jR) {
            this.eszJ2B0a = mY3jR;
        }

        @Override // p496q6.RFQ3AA8
        public void eszJ2B0a(JQAVH paytmLocation) {
            Intrinsics.checkNotNullParameter(paytmLocation, "paytmLocation");
            Float latitude = paytmLocation.getLatitude();
            Double dValueOf = latitude != null ? Double.valueOf(latitude.floatValue()) : null;
            Float longitude = paytmLocation.getLongitude();
            Double dValueOf2 = longitude != null ? Double.valueOf(longitude.floatValue()) : null;
            Long l10 = paytmLocation.getNet.one97.paytm.scanner.database.PaytmDbTables$EventLogColumns.COLUMN_TIME java.lang.String();
            if (dValueOf == null || dValueOf2 == null || l10 == null) {
                return;
            }
            this.eszJ2B0a.eszJ2B0a(dValueOf.doubleValue(), dValueOf2.doubleValue(), l10.longValue());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eszJ2B0a(double d10, double d11, long j10);
    }

    /* JADX INFO: renamed from: ud.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC2281RFQ3AA8 {
        void onResult(Object obj);
    }

    public final void aXYSYCVY(MY3jR callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        p066c2.MY3jR.ivfTYNl(new LNd998w(callback));
    }

    public final Object eLbhX59K(String verticalName, String key, InterfaceC2281RFQ3AA8 callback) {
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(callback, "callback");
        AAnYcst aAnYcst = (AAnYcst) aXYSYCVY.get(verticalName);
        if (aAnYcst == null) {
            return null;
        }
        aAnYcst.eszJ2B0a(key, callback);
        return Unit.INSTANCE;
    }

    public final void eszJ2B0a(String verticalName, AAnYcst verticalDataProvider) {
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        Intrinsics.checkNotNullParameter(verticalDataProvider, "verticalDataProvider");
        aXYSYCVY.put(verticalName, verticalDataProvider);
    }
}
