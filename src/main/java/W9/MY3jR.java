package W9;

import X9.HicDZW;
import android.app.Activity;
import android.app.Application;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks2;
import android.content.ContentProvider;
import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class MY3jR {
    public static void aXYSYCVY(Service service) {
        HicDZW.eLbhX59K(service, "service");
        ComponentCallbacks2 application = service.getApplication();
        if (!(application instanceof RFQ3AA8)) {
            throw new RuntimeException(String.format("%s does not implement %s", application.getClass().getCanonicalName(), RFQ3AA8.class.getCanonicalName()));
        }
        ivfTYNl(service, (RFQ3AA8) application);
    }

    public static void eLbhX59K(BroadcastReceiver broadcastReceiver, Context context) {
        HicDZW.eLbhX59K(broadcastReceiver, "broadcastReceiver");
        HicDZW.eLbhX59K(context, "context");
        ComponentCallbacks2 componentCallbacks2 = (Application) context.getApplicationContext();
        if (!(componentCallbacks2 instanceof RFQ3AA8)) {
            throw new RuntimeException(String.format("%s does not implement %s", componentCallbacks2.getClass().getCanonicalName(), RFQ3AA8.class.getCanonicalName()));
        }
        ivfTYNl(broadcastReceiver, (RFQ3AA8) componentCallbacks2);
    }

    public static void eszJ2B0a(Activity activity) {
        HicDZW.eLbhX59K(activity, "activity");
        ComponentCallbacks2 application = activity.getApplication();
        if (!(application instanceof RFQ3AA8)) {
            throw new RuntimeException(String.format("%s does not implement %s", application.getClass().getCanonicalName(), RFQ3AA8.class.getCanonicalName()));
        }
        ivfTYNl(activity, (RFQ3AA8) application);
    }

    public static void ivfTYNl(Object obj, RFQ3AA8 rfq3aa8) {
        rfq3aa8.eszJ2B0a();
        HicDZW.zDWsfFRp(null, "%s.androidInjector() returned null", rfq3aa8.getClass());
        throw null;
    }

    public static void zDWsfFRp(ContentProvider contentProvider) {
        HicDZW.eLbhX59K(contentProvider, "contentProvider");
        ComponentCallbacks2 componentCallbacks2 = (Application) contentProvider.getContext().getApplicationContext();
        if (!(componentCallbacks2 instanceof RFQ3AA8)) {
            throw new RuntimeException(String.format("%s does not implement %s", componentCallbacks2.getClass().getCanonicalName(), RFQ3AA8.class.getCanonicalName()));
        }
        ivfTYNl(contentProvider, (RFQ3AA8) componentCallbacks2);
    }
}
