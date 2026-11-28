package f5zilcb;

import android.app.PendingIntent;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class ZQB7k {
    public static final Uri eszJ2B0a = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").build();

    public static Intent eszJ2B0a(Context context, KpPYc30 kpPYc30) throws ECK8f {
        Bundle bundleCall;
        String strEszJ2B0a = kpPYc30.eszJ2B0a();
        if (strEszJ2B0a == null) {
            return new Intent().setComponent(kpPYc30.eLbhX59K());
        }
        Intent intent = null;
        if (kpPYc30.zDWsfFRp()) {
            Bundle bundle = new Bundle();
            bundle.putString("serviceActionBundleKey", strEszJ2B0a);
            try {
                ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(eszJ2B0a);
                if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                    throw new RemoteException("Failed to acquire ContentProviderClient");
                }
                try {
                    bundleCall = contentProviderClientAcquireUnstableContentProviderClient.call("serviceIntentCall", null, bundle);
                    contentProviderClientAcquireUnstableContentProviderClient.release();
                    if (bundleCall != null) {
                        Intent intent2 = (Intent) bundleCall.getParcelable("serviceResponseIntentKey");
                        if (intent2 != null) {
                            intent = intent2;
                        } else {
                            PendingIntent pendingIntent = (PendingIntent) bundleCall.getParcelable("serviceMissingResolutionIntentKey");
                            if (pendingIntent != null) {
                                new StringBuilder(strEszJ2B0a.length() + 72);
                                throw new ECK8f(new ConnectionResult(25, pendingIntent));
                            }
                        }
                    }
                    if (intent == null) {
                        "Dynamic lookup for intent failed for action: ".concat(strEszJ2B0a);
                    }
                } catch (Throwable th2) {
                    contentProviderClientAcquireUnstableContentProviderClient.release();
                    throw th2;
                }
            } catch (RemoteException e10) {
                e = e10;
                "Dynamic intent resolution failed: ".concat(e.toString());
                bundleCall = null;
            } catch (IllegalArgumentException e11) {
                e = e11;
                "Dynamic intent resolution failed: ".concat(e.toString());
                bundleCall = null;
            }
        }
        return intent == null ? new Intent(strEszJ2B0a).setPackage(kpPYc30.aXYSYCVY()) : intent;
    }
}
