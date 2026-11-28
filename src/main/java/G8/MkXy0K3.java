package G8;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.homepage.helper.LE.lqJkkIVotwJU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class MkXy0K3 {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eLbhX59K(Context context, String eventCategory, String eventAction, String eventLabel, String screen) {
            Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
            Intrinsics.checkNotNullParameter(eventAction, "eventAction");
            Intrinsics.checkNotNullParameter(eventLabel, "eventLabel");
            Intrinsics.checkNotNullParameter(screen, "screen");
            HashMap map = new HashMap();
            map.put("event_category", eventCategory);
            map.put("event_action", eventAction);
            map.put("event_label", eventLabel);
            map.put("device_id", p497q7.Lx1jI.dhljW(context));
            map.put("client_id", p497q7.Lx1jI.bzHsCEa());
            map.put("screen_name", screen);
            map.put("vertical_name", "ppbl");
            H8UuVVi.eLbhX59K("custom_event", map, context);
        }

        public final String eszJ2B0a(String featureType) {
            Intrinsics.checkNotNullParameter(featureType, "featureType");
            if (TextUtils.isEmpty(featureType)) {
                return "";
            }
            if (StringsKt.equals(featureType, "DEVICE_BINDING_PASSBOOK", true)) {
                return "pb_pc_ppbl";
            }
            return StringsKt.equals(featureType, "DEVICE_BINDING_WALLET", true) ? "wa_pc_ppbl" : "";
        }

        public final String ivfTYNl(String featureType) {
            Intrinsics.checkNotNullParameter(featureType, "featureType");
            if (TextUtils.isEmpty(featureType)) {
                return "";
            }
            if (StringsKt.equals(featureType, "DEVICE_BINDING_PASSBOOK", true)) {
                return "passbook passcode ";
            }
            return StringsKt.equals(featureType, "DEVICE_BINDING_WALLET", true) ? "wallet passcode" : "";
        }

        public final String zDWsfFRp(String featureType) {
            Intrinsics.checkNotNullParameter(featureType, "featureType");
            if (TextUtils.isEmpty(featureType)) {
                return "";
            }
            if (StringsKt.equals(featureType, "DEVICE_BINDING_PASSBOOK", true)) {
                return "passbook";
            }
            return StringsKt.equals(featureType, "DEVICE_BINDING_WALLET", true) ? "wallet" : "";
        }

        public MY3jR() {
        }

        public final void aXYSYCVY(Context context, String featureType, String action) {
            String str;
            Intrinsics.checkNotNullParameter(featureType, "featureType");
            Intrinsics.checkNotNullParameter(action, "action");
            String strZDWsfFRp = zDWsfFRp(featureType);
            String strIvfTYNl = ivfTYNl(featureType);
            String strEszJ2B0a = eszJ2B0a(featureType);
            if (TextUtils.isEmpty(strZDWsfFRp)) {
                return;
            }
            if (StringsKt.equals(strZDWsfFRp, "wallet", true)) {
                str = "wa_" + action;
            } else if (StringsKt.equals(strZDWsfFRp, "passbook", true)) {
                str = "pb_" + action;
            } else {
                str = lqJkkIVotwJU.WllhsoFxARcmnzJ;
            }
            String str2 = str;
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            eLbhX59K(context, strEszJ2B0a, str2, strZDWsfFRp, strIvfTYNl);
        }
    }

    public static final void eszJ2B0a(Context context, String str, String str2) {
        eszJ2B0a.aXYSYCVY(context, str, str2);
    }
}
