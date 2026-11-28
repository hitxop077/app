package p319kc;

import Si.RFQ3AA8;
import android.app.Activity;
import android.content.Context;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.PhoenixHttpProvider;
import okhttp3.OkHttpClient;
import org.json.JSONException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class XbU7b extends N1vNRFSd {
    public OkHttpClient fdmP9GD = new OkHttpClient();
    public Context xINpNt2d;
    public MY3jR zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class AAnYcst implements PhoenixHttpProvider.PhoenixHttpResponseListener {
        public final /* synthetic */ RFQ3AA8 aXYSYCVY;

        public AAnYcst(RFQ3AA8 rfq3aa8) {
            this.aXYSYCVY = rfq3aa8;
        }

        @Override // net.one97.paytm.phoenix.provider.PhoenixHttpProvider.PhoenixHttpResponseListener
        public void onResponse(int i10, String statusMessage, String str, HashMap map) {
            byte[] bytes;
            String strEszJ2B0a;
            Intrinsics.checkNotNullParameter(statusMessage, "statusMessage");
            XbU7b.this.ceTXybVl(new MY3jR(i10, statusMessage, str, map));
            RFQ3AA8 rfq3aa8 = this.aXYSYCVY;
            MY3jR mY3jREgsKh = XbU7b.this.egsKh();
            Integer numValueOf = mY3jREgsKh != null ? Integer.valueOf(mY3jREgsKh.eLbhX59K()) : null;
            MY3jR mY3jREgsKh2 = XbU7b.this.egsKh();
            String strZDWsfFRp = mY3jREgsKh2 != null ? mY3jREgsKh2.zDWsfFRp() : null;
            MY3jR mY3jREgsKh3 = XbU7b.this.egsKh();
            if (mY3jREgsKh3 == null || (strEszJ2B0a = mY3jREgsKh3.eszJ2B0a()) == null) {
                bytes = null;
            } else {
                bytes = strEszJ2B0a.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            }
            MY3jR mY3jREgsKh4 = XbU7b.this.egsKh();
            rfq3aa8.eszJ2B0a(new Wi.AAnYcst(numValueOf, strZDWsfFRp, bytes, mY3jREgsKh4 != null ? mY3jREgsKh4.aXYSYCVY() : null));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR {
        public final String aXYSYCVY;
        public String eLbhX59K;
        public final int eszJ2B0a;
        public HashMap zDWsfFRp;

        public MY3jR(int i10, String str, String str2, HashMap map) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = str;
            this.eLbhX59K = str2;
            this.zDWsfFRp = map;
        }

        public final HashMap aXYSYCVY() {
            return this.zDWsfFRp;
        }

        public final int eLbhX59K() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return this.eszJ2B0a == mY3jR.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp);
        }

        public final String eszJ2B0a() {
            return this.eLbhX59K;
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.eszJ2B0a) * 31;
            String str = this.aXYSYCVY;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.eLbhX59K;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            HashMap map = this.zDWsfFRp;
            return iHashCode3 + (map != null ? map.hashCode() : 0);
        }

        public String toString() {
            return "PBPhoenixHTTPResponse(statusCode=" + this.eszJ2B0a + ", statusMessage=" + this.aXYSYCVY + ", data=" + this.eLbhX59K + ", map=" + this.zDWsfFRp + ")";
        }

        public final String zDWsfFRp() {
            return this.aXYSYCVY;
        }
    }

    public final void ceTXybVl(MY3jR mY3jR) {
        this.zYD7SXW6 = mY3jR;
    }

    public final MY3jR egsKh() {
        return this.zYD7SXW6;
    }

    @Override // p319kc.N1vNRFSd, net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Activity activity = event.getActivity();
        if (activity != null) {
            this.xINpNt2d = activity.getApplicationContext();
        }
        return super.handleEvent(event, bridgeContext);
    }

    @Override // p319kc.N1vNRFSd
    public void mK94T(Wi.MY3jR mY3jR, RFQ3AA8 onHttpCallResponse, Map map) {
        String lowerCase;
        Intrinsics.checkNotNullParameter(onHttpCallResponse, "onHttpCallResponse");
        if (mY3jR != null) {
            W7Cnq5 w7Cnq5 = new W7Cnq5();
            Iterator<String> itKeys = mY3jR.aXYSYCVY().keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    Object objOpt = mY3jR.aXYSYCVY().opt(next);
                    Intrinsics.checkNotNull(objOpt, "null cannot be cast to non-null type kotlin.String");
                    String str = (String) objOpt;
                    Map mapELbhX59K = mY3jR.eLbhX59K();
                    if (mapELbhX59K != null) {
                        mapELbhX59K.put(next, str);
                        Unit unit = Unit.INSTANCE;
                    }
                } catch (JSONException e10) {
                    N1vNRFSd.njNibPNp.aXYSYCVY();
                    e10.getMessage();
                    Unit unit2 = Unit.INSTANCE;
                }
            }
            String strIvfTYNl = mY3jR.ivfTYNl();
            String strEszJ2B0a = mY3jR.eszJ2B0a();
            Map mapELbhX59K2 = mY3jR.eLbhX59K();
            String strZDWsfFRp = mY3jR.zDWsfFRp();
            if (strZDWsfFRp != null) {
                lowerCase = strZDWsfFRp.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            w7Cnq5.performRequest(strIvfTYNl, strEszJ2B0a, mapELbhX59K2, lowerCase, this.xINpNt2d, new AAnYcst(onHttpCallResponse), map);
        }
    }
}
