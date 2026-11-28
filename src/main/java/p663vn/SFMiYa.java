package p663vn;

import android.content.Context;
import android.os.Build;
import com.paytm.utility.permission.VVpVRy;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.smssdk.JQAVH;
import p482pn.SmsNotificationData;
import p692wn.NotificationTemplate;
import ypmo8tp.Jg4Z0Io9;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class SFMiYa {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public final HicDZW aXYSYCVY;
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public SFMiYa(Context context, HicDZW notificationPayloadCreator) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(notificationPayloadCreator, "notificationPayloadCreator");
        this.eszJ2B0a = context;
        this.aXYSYCVY = notificationPayloadCreator;
    }

    public final boolean aXYSYCVY() {
        return eszJ2B0a() && zDWsfFRp(this.eszJ2B0a);
    }

    public final p663vn.MY3jR eLbhX59K(NotificationTemplate notificationTemplate, Map parameters, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(notificationTemplate, "notificationTemplate");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        return this.aXYSYCVY.eLbhX59K(notificationTemplate, parameters, str, str2, str3);
    }

    public final boolean eszJ2B0a() {
        return Jg4Z0Io9.osx7Pl0E(this.eszJ2B0a).eszJ2B0a();
    }

    public final void ivfTYNl(p663vn.MY3jR notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        Objects.toString(notification);
        p056bn.MY3jR mY3jROyaOvpOs = JQAVH.eszJ2B0a.oyaOvpOs();
        String strIvfTYNl = notification.ivfTYNl();
        String strAXYSYCVY = notification.aXYSYCVY();
        String strEszJ2B0a = notification.eszJ2B0a();
        if (strEszJ2B0a == null) {
            strEszJ2B0a = "paytmmp://mobile_prepaid?url=https://catalog.paytm.com/v1/mobile/getproductlist/17";
        }
        String strELbhX59K = notification.eLbhX59K();
        mY3jROyaOvpOs.showNotification(new SmsNotificationData(notification.zDWsfFRp(), strIvfTYNl, strAXYSYCVY, strEszJ2B0a, strELbhX59K));
    }

    public final boolean zDWsfFRp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT >= 33) {
            return VVpVRy.eLbhX59K(context, "android.permission.POST_NOTIFICATIONS");
        }
        return true;
    }
}
