package T1;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.ads.utils.AdsSignalEventLogger;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public static volatile LNd998w zDWsfFRp;
    public final Handler eszJ2B0a = new Handler(Looper.getMainLooper());
    public final HashMap aXYSYCVY = new HashMap();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final RFQ3AA8 aXYSYCVY;
        public final V1.MY3jR.RFQ3AA8 eszJ2B0a;

        public AAnYcst(V1.MY3jR.RFQ3AA8 adType, p006a2.MY3jR mY3jR, RFQ3AA8 rfq3aa8) {
            Intrinsics.checkNotNullParameter(adType, "adType");
            this.eszJ2B0a = adType;
            this.aXYSYCVY = rfq3aa8;
        }

        public final p006a2.MY3jR aXYSYCVY() {
            return null;
        }

        public final RFQ3AA8 eLbhX59K() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return this.eszJ2B0a == aAnYcst.eszJ2B0a && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY);
        }

        public final V1.MY3jR.RFQ3AA8 eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() * 961;
            RFQ3AA8 rfq3aa8 = this.aXYSYCVY;
            return iHashCode + (rfq3aa8 == null ? 0 : rfq3aa8.hashCode());
        }

        public String toString() {
            return "PaytmAdSessionImpressionType(adType=" + this.eszJ2B0a + ", paytmAdSession=" + ((Object) null) + ", signalEventInfo=" + this.aXYSYCVY + ")";
        }

        public final p006a2.MY3jR zDWsfFRp() {
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final LNd998w eszJ2B0a() {
            LNd998w lNd998w;
            LNd998w lNd998w2 = LNd998w.zDWsfFRp;
            if (lNd998w2 != null) {
                return lNd998w2;
            }
            synchronized (this) {
                lNd998w = LNd998w.zDWsfFRp;
                if (lNd998w == null) {
                    lNd998w = new LNd998w();
                    LNd998w.zDWsfFRp = lNd998w;
                }
            }
            return lNd998w;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public final int aXYSYCVY;
        public final String eLbhX59K;
        public final String eszJ2B0a;
        public final String ivfTYNl;
        public final String zDWsfFRp;

        public RFQ3AA8(String screenName, int i10, String bannerId, String adsSelectionId, String viewPosition) {
            Intrinsics.checkNotNullParameter(screenName, "screenName");
            Intrinsics.checkNotNullParameter(bannerId, "bannerId");
            Intrinsics.checkNotNullParameter(adsSelectionId, "adsSelectionId");
            Intrinsics.checkNotNullParameter(viewPosition, "viewPosition");
            this.eszJ2B0a = screenName;
            this.aXYSYCVY = i10;
            this.eLbhX59K = bannerId;
            this.zDWsfFRp = adsSelectionId;
            this.ivfTYNl = viewPosition;
        }

        public final String aXYSYCVY() {
            return this.eLbhX59K;
        }

        public final String eLbhX59K() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RFQ3AA8)) {
                return false;
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && this.aXYSYCVY == rfq3aa8.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, rfq3aa8.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, rfq3aa8.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, rfq3aa8.ivfTYNl);
        }

        public final String eszJ2B0a() {
            return this.zDWsfFRp;
        }

        public int hashCode() {
            return (((((((this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode();
        }

        public final String ivfTYNl() {
            return this.ivfTYNl;
        }

        public String toString() {
            return "SignalEventInfo(screenName=" + this.eszJ2B0a + ", viewId=" + this.aXYSYCVY + ", bannerId=" + this.eLbhX59K + ", adsSelectionId=" + this.zDWsfFRp + ", viewPosition=" + this.ivfTYNl + ")";
        }

        public final int zDWsfFRp() {
            return this.aXYSYCVY;
        }
    }

    public static final void dUI84(RFQ3AA8 rfq3aa8, p006a2.MY3jR mY3jR) {
        HashMap map = new HashMap();
        map.put("screen_name", rfq3aa8.eLbhX59K());
        map.put("view_id", Integer.valueOf(rfq3aa8.zDWsfFRp()));
        map.put("banner_id", rfq3aa8.aXYSYCVY());
        map.put("ads_selection_id", rfq3aa8.eszJ2B0a());
        map.put(SFConstants.VIEW_POSITION, rfq3aa8.ivfTYNl());
        map.put("event_action", AdsSignalEventLogger.OM_SESSION_FINISH);
        map.put("event_label", String.valueOf((Object) null));
        Z1.MY3jR.eszJ2B0a.eszJ2B0a(map);
    }

    public static final void oZ7qYn(Context context, String str) {
        V1.LNd998w lNd998wELbhX59K = V1.LNd998w.uTIfLNK0.eLbhX59K(context);
        if (lNd998wELbhX59K != null) {
            lNd998wELbhX59K.qLLw0g(str, V1.MY3jR.RFQ3AA8.BANNER);
        }
    }

    public final void osx7Pl0E(final Context applicationContext) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        try {
            if (this.aXYSYCVY.isEmpty()) {
                return;
            }
            Iterator it2 = this.aXYSYCVY.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                final String str = (String) entry.getKey();
                AAnYcst aAnYcst = (AAnYcst) entry.getValue();
                V1.MY3jR.RFQ3AA8 rfq3aa8EszJ2B0a = aAnYcst.eszJ2B0a();
                aAnYcst.aXYSYCVY();
                final RFQ3AA8 rfq3aa8ELbhX59K = aAnYcst.eLbhX59K();
                final p006a2.MY3jR mY3jR = null;
                if (rfq3aa8ELbhX59K != null) {
                    this.eszJ2B0a.post(new Runnable(mY3jR) { // from class: T1.MY3jR
                        @Override // java.lang.Runnable
                        public final void run() {
                            LNd998w.dUI84(this.njNibPNp, null);
                        }
                    });
                }
                if (rfq3aa8EszJ2B0a == V1.MY3jR.RFQ3AA8.BANNER) {
                    this.eszJ2B0a.post(new Runnable() { // from class: T1.AAnYcst
                        @Override // java.lang.Runnable
                        public final void run() {
                            LNd998w.oZ7qYn(applicationContext, str);
                        }
                    });
                    it2.remove();
                } else {
                    this.eszJ2B0a.post(new Runnable(mY3jR) { // from class: T1.RFQ3AA8
                        @Override // java.lang.Runnable
                        public final void run() {
                            LNd998w.rjljd6i(null);
                        }
                    });
                    it2.remove();
                }
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void q1ORKN(String adId, AAnYcst paytmAdSessionImpressionType) {
        Intrinsics.checkNotNullParameter(adId, "adId");
        Intrinsics.checkNotNullParameter(paytmAdSessionImpressionType, "paytmAdSessionImpressionType");
        this.aXYSYCVY.put(adId, paytmAdSessionImpressionType);
    }

    public final boolean qLLw0g(String adId) {
        Intrinsics.checkNotNullParameter(adId, "adId");
        return this.aXYSYCVY.containsKey(adId);
    }

    public final p006a2.MY3jR zPJpxWz(String adId) {
        Intrinsics.checkNotNullParameter(adId, "adId");
        AAnYcst aAnYcst = (AAnYcst) this.aXYSYCVY.get(adId);
        if (aAnYcst != null) {
            aAnYcst.zDWsfFRp();
        }
        return null;
    }

    public static final void rjljd6i(p006a2.MY3jR mY3jR) {
    }
}
