package iwt6f;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;
import ui8rywy.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public static Application.ActivityLifecycleCallbacks dUI84;
    public static Boolean ivfTYNl;
    public static Intent oZ7qYn;
    public static ServiceConnection osx7Pl0E;
    public static Object rjljd6i;
    public static Boolean zDWsfFRp;
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static final String aXYSYCVY = MY3jR.class.getCanonicalName();
    public static final AtomicBoolean eLbhX59K = new AtomicBoolean(false);

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class AAnYcst implements Application.ActivityLifecycleCallbacks {
        public static final void dUI84() {
            Context contextQ1ORKN = O5Z56VT6.q1ORKN();
            HicDZW hicDZW = HicDZW.eszJ2B0a;
            ArrayList arrayListRjljd6i = HicDZW.rjljd6i(contextQ1ORKN, MY3jR.rjljd6i);
            if (arrayListRjljd6i.isEmpty()) {
                arrayListRjljd6i = HicDZW.dUI84(contextQ1ORKN, MY3jR.rjljd6i);
            }
            MY3jR.eszJ2B0a.osx7Pl0E(contextQ1ORKN, arrayListRjljd6i, false);
        }

        public static final void osx7Pl0E() {
            Context contextQ1ORKN = O5Z56VT6.q1ORKN();
            HicDZW hicDZW = HicDZW.eszJ2B0a;
            ArrayList arrayListRjljd6i = HicDZW.rjljd6i(contextQ1ORKN, MY3jR.rjljd6i);
            MY3jR mY3jR = MY3jR.eszJ2B0a;
            mY3jR.osx7Pl0E(contextQ1ORKN, arrayListRjljd6i, false);
            mY3jR.osx7Pl0E(contextQ1ORKN, HicDZW.zPJpxWz(contextQ1ORKN, MY3jR.rjljd6i), true);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            try {
                O5Z56VT6.rtsRj().execute(new Runnable() { // from class: iwt6f.RFQ3AA8
                    @Override // java.lang.Runnable
                    public final void run() {
                        MY3jR.AAnYcst.osx7Pl0E();
                    }
                });
            } catch (Exception unused) {
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(outState, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            try {
                if (Intrinsics.areEqual(MY3jR.ivfTYNl, Boolean.TRUE) && Intrinsics.areEqual(activity.getLocalClassName(), "com.android.billingclient.api.ProxyBillingActivity")) {
                    O5Z56VT6.rtsRj().execute(new Runnable() { // from class: iwt6f.AAnYcst
                        @Override // java.lang.Runnable
                        public final void run() {
                            MY3jR.AAnYcst.dUI84();
                        }
                    });
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: iwt6f.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class ServiceConnectionC1463MY3jR implements ServiceConnection {
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(service, "service");
            MY3jR mY3jR = MY3jR.eszJ2B0a;
            HicDZW hicDZW = HicDZW.eszJ2B0a;
            MY3jR.rjljd6i = HicDZW.eszJ2B0a(O5Z56VT6.q1ORKN(), service);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            Intrinsics.checkNotNullParameter(name, "name");
        }
    }

    public static final void dUI84() {
        MY3jR mY3jR = eszJ2B0a;
        mY3jR.ivfTYNl();
        if (!Intrinsics.areEqual(zDWsfFRp, Boolean.FALSE) && hby71.JQAVH.eLbhX59K()) {
            mY3jR.oZ7qYn();
        }
    }

    public final void ivfTYNl() {
        if (zDWsfFRp != null) {
            return;
        }
        Boolean boolValueOf = Boolean.valueOf(VVpVRy.eszJ2B0a("com.android.vending.billing.IInAppBillingService$Stub") != null);
        zDWsfFRp = boolValueOf;
        if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
            return;
        }
        ivfTYNl = Boolean.valueOf(VVpVRy.eszJ2B0a("com.android.billingclient.api.ProxyBillingActivity") != null);
        HicDZW.aXYSYCVY();
        Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND").setPackage(SFConstants.COM_ANDROID_VENDING);
        Intrinsics.checkNotNullExpressionValue(intent, "Intent(\"com.android.vending.billing.InAppBillingService.BIND\")\n            .setPackage(\"com.android.vending\")");
        oZ7qYn = intent;
        osx7Pl0E = new ServiceConnectionC1463MY3jR();
        dUI84 = new AAnYcst();
    }

    public final void oZ7qYn() {
        if (eLbhX59K.compareAndSet(false, true)) {
            Context contextQ1ORKN = O5Z56VT6.q1ORKN();
            if (contextQ1ORKN instanceof Application) {
                Application application = (Application) contextQ1ORKN;
                Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = dUI84;
                if (activityLifecycleCallbacks == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("callbacks");
                    throw null;
                }
                application.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
                Intent intent = oZ7qYn;
                if (intent == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(SDKConstants.PUSH_FROM_INTENT);
                    throw null;
                }
                ServiceConnection serviceConnection = osx7Pl0E;
                if (serviceConnection != null) {
                    contextQ1ORKN.bindService(intent, serviceConnection, 1);
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("serviceConnection");
                    throw null;
                }
            }
        }
    }

    public final void osx7Pl0E(Context context, ArrayList arrayList, boolean z10) {
        if (arrayList.isEmpty()) {
            return;
        }
        HashMap map = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            String purchase = (String) it2.next();
            try {
                String sku = new JSONObject(purchase).getString(SFMiYa.FAV_PRODUCT_ID);
                Intrinsics.checkNotNullExpressionValue(sku, "sku");
                Intrinsics.checkNotNullExpressionValue(purchase, "purchase");
                map.put(sku, purchase);
                arrayList2.add(sku);
            } catch (JSONException unused) {
            }
        }
        HicDZW hicDZW = HicDZW.eszJ2B0a;
        for (Map.Entry entry : HicDZW.qLLw0g(context, arrayList2, rjljd6i, z10).entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            String str3 = (String) map.get(str);
            if (str3 != null) {
                hby71.JQAVH.osx7Pl0E(str3, str2, z10);
            }
        }
    }
}
