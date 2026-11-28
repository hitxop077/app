package p603tn;

import Ac.HicDZW;
import android.content.Context;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.smssdk.JQAVH;
import p663vn.N1vNRFSd;
import p663vn.SFMiYa;
import p692wn.NotificationTemplate;
import p692wn.Template;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst {
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public final SFMiYa aXYSYCVY;
    public final N1vNRFSd eLbhX59K;
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public AAnYcst(Context context, SFMiYa ruNotificationManager, N1vNRFSd notificationImageUrlExtractor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ruNotificationManager, "ruNotificationManager");
        Intrinsics.checkNotNullParameter(notificationImageUrlExtractor, "notificationImageUrlExtractor");
        this.eszJ2B0a = context;
        this.aXYSYCVY = ruNotificationManager;
        this.eLbhX59K = notificationImageUrlExtractor;
    }

    public final boolean aXYSYCVY(Template template) {
        return template.getNotification() != null;
    }

    public final Pair eLbhX59K(p603tn.MY3jR smsData) {
        Intrinsics.checkNotNullParameter(smsData, "smsData");
        if (!this.aXYSYCVY.aXYSYCVY()) {
            return new Pair(Boolean.FALSE, "Notification not enabled");
        }
        smsData.getTemplateId();
        try {
            Map mapEszJ2B0a = p633un.AAnYcst.eszJ2B0a.eszJ2B0a(smsData.getTemplate()).eszJ2B0a(smsData.getSmsBody());
            Objects.toString(mapEszJ2B0a);
            String strEszJ2B0a = !StringsKt.contains$default((CharSequence) JQAVH.eszJ2B0a.oyaOvpOs().getStringFromGTM("sms_show_op_logo_templates", "90_low_data_alert,100_low_data_alert"), (CharSequence) smsData.getTemplateId(), false, 2, (Object) null) ? null : this.eLbhX59K.eszJ2B0a(smsData);
            SFMiYa sFMiYa = this.aXYSYCVY;
            NotificationTemplate notification = smsData.getTemplate().getNotification();
            Intrinsics.checkNotNull(notification);
            p663vn.MY3jR mY3jRELbhX59K = sFMiYa.eLbhX59K(notification, mapEszJ2B0a, strEszJ2B0a, smsData.getReceiverNumber(), smsData.getReceiverOperator());
            Objects.toString(mY3jRELbhX59K);
            this.aXYSYCVY.ivfTYNl(mY3jRELbhX59K);
            return new Pair(Boolean.TRUE, null);
        } catch (IllegalStateException e10) {
            return new Pair(Boolean.FALSE, e10.getMessage());
        } catch (Exception e11) {
            HicDZW.zDWsfFRp(e11);
            return new Pair(Boolean.FALSE, e11.getMessage());
        }
    }

    public final boolean eszJ2B0a(p603tn.MY3jR smsData, Map map) {
        Intrinsics.checkNotNullParameter(smsData, "smsData");
        if (!JQAVH.eszJ2B0a.oyaOvpOs().getBooleanFromGTM("enableRuAlertingSystem", false)) {
            return false;
        }
        Template template = map != null ? (Template) map.get(smsData.getTemplateId()) : null;
        if (template == null) {
            return false;
        }
        smsData.setTemplate(template);
        return aXYSYCVY(template);
    }
}
