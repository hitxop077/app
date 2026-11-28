package M7;

import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p497q7.FtRxP0tp;
import p497q7.KpPYc30;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class HicDZW {
    public static final MY3jR eszJ2B0a = new MY3jR(null);
    public static final String aXYSYCVY = HicDZW.class.getSimpleName();
    public static final Lazy eLbhX59K = LazyKt.lazy(new Function0() { // from class: M7.GU39Hcg
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HicDZW.zDWsfFRp();
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void dUI84(MY3jR mY3jR, String str, String str2, String str3, String str4, String str5, int i10, int i11, String str6, int i12, Object obj) {
            if ((i12 & 2) != 0) {
                str2 = null;
            }
            if ((i12 & 128) != 0) {
                str6 = null;
            }
            mY3jR.osx7Pl0E(str, str2, str3, str4, str5, i10, i11, str6);
        }

        public final W7Cnq5 aXYSYCVY(int i10) {
            if (i10 <= 2) {
                return (W7Cnq5) eLbhX59K().get(i10 - 1);
            }
            Ac.HicDZW.zDWsfFRp(new Exception("PDS Round number getting exceeded than maximum allowed."));
            return (W7Cnq5) CollectionsKt.last(eLbhX59K());
        }

        public final List eLbhX59K() {
            return (List) HicDZW.eLbhX59K.getValue();
        }

        public final boolean eszJ2B0a(LNd998w lNd998w) {
            ArrayList<String> normal;
            ArrayList<String> mandatory;
            boolean z10 = true;
            LandingScreen landingScreen = ((W7Cnq5) eLbhX59K().get(1)).ivfTYNl().getLandingScreen();
            if (landingScreen == null) {
                HicDZW.eszJ2B0a.zDWsfFRp();
                return false;
            }
            ArrayList<String> overruled = landingScreen.getOverruled();
            if ((overruled == null || !overruled.contains(lNd998w.name())) && (((normal = landingScreen.getNormal()) == null || !normal.contains(lNd998w.name())) && ((mandatory = landingScreen.getMandatory()) == null || !mandatory.contains(lNd998w.name())))) {
                z10 = false;
            }
            zDWsfFRp();
            lNd998w.name();
            return z10;
        }

        public final boolean ivfTYNl(int i10, LNd998w popupId) {
            Intrinsics.checkNotNullParameter(popupId, "popupId");
            zDWsfFRp();
            popupId.name();
            if (i10 < 2) {
                return eszJ2B0a(popupId);
            }
            zDWsfFRp();
            return false;
        }

        public final void osx7Pl0E(String eventAction, String str, String screenName, String verticalName, String popupName, int i10, int i11, String str2) {
            Intrinsics.checkNotNullParameter(eventAction, "eventAction");
            Intrinsics.checkNotNullParameter(screenName, "screenName");
            Intrinsics.checkNotNullParameter(verticalName, "verticalName");
            Intrinsics.checkNotNullParameter(popupName, "popupName");
            ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(String.valueOf(i10), String.valueOf(i11));
            if (str2 != null) {
                arrayListArrayListOf.add(str2);
            }
            KpPYc30 kpPYc30ELbhX59K = FtRxP0tp.eLbhX59K();
            if (kpPYc30ELbhX59K != null) {
                kpPYc30ELbhX59K.aXYSYCVY(null, popupName, eventAction, str, arrayListArrayListOf, screenName, verticalName, null);
            }
        }

        public final String zDWsfFRp() {
            return HicDZW.aXYSYCVY;
        }

        public MY3jR() {
        }
    }

    public static final List zDWsfFRp() {
        return CollectionsKt.listOf((Object[]) new W7Cnq5[]{new W7Cnq5("pds_priority_config_android", "{\"landingScreen\": {\"normal\": [\"AUTH_SET_PASSWORD\", \"SMS_CONSENT_NUDGE\", \"AUTH_SIM_CHANGE\", \"AUTH_SECURITY_SHIELD\", \"AUTH_SIGNUP_REMINDER\", \"DEFAULT\"],\"mandatory\": [\"PUSH_NOTIFICATION\", \"MANDATORY_SECURITY_SHIELD\"], \"overruled\":[\"SF_POWERED_INTERSTITIAL_WIDGET\"],\"cache_wait_time\":500,\"network_wait_time\":200}}"), new W7Cnq5("pdsConfigAndroidV2", "{\"landingScreen\":{\"overruled\":[\"SF_POWERED_INTERSTITIAL_WIDGET\"],\"cache_wait_time\":300}}")});
    }
}
