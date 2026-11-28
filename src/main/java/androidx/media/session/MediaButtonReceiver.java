package androidx.media.session;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.view.KeyEvent;
import fc6oya3h.RFQ3AA8;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class MediaButtonReceiver extends BroadcastReceiver {

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends MediaBrowserCompat.AAnYcst {
        public final Context eLbhX59K;
        public final BroadcastReceiver.PendingResult ivfTYNl;
        public MediaBrowserCompat osx7Pl0E;
        public final Intent zDWsfFRp;

        public MY3jR(Context context, Intent intent, BroadcastReceiver.PendingResult pendingResult) {
            this.eLbhX59K = context;
            this.zDWsfFRp = intent;
            this.ivfTYNl = pendingResult;
        }

        @Override // android.support.v4.media.MediaBrowserCompat.AAnYcst
        public void aXYSYCVY() {
            ivfTYNl();
        }

        @Override // android.support.v4.media.MediaBrowserCompat.AAnYcst
        public void eLbhX59K() {
            ivfTYNl();
        }

        @Override // android.support.v4.media.MediaBrowserCompat.AAnYcst
        public void eszJ2B0a() {
            new MediaControllerCompat(this.eLbhX59K, this.osx7Pl0E.eLbhX59K()).eszJ2B0a((KeyEvent) this.zDWsfFRp.getParcelableExtra("android.intent.extra.KEY_EVENT"));
            ivfTYNl();
        }

        public final void ivfTYNl() {
            this.osx7Pl0E.aXYSYCVY();
            this.ivfTYNl.finish();
        }

        public void osx7Pl0E(MediaBrowserCompat mediaBrowserCompat) {
            this.osx7Pl0E = mediaBrowserCompat;
        }
    }

    public static ComponentName eszJ2B0a(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent(str);
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
        if (listQueryIntentServices.size() == 1) {
            ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
            return new ComponentName(serviceInfo.packageName, serviceInfo.name);
        }
        if (listQueryIntentServices.isEmpty()) {
            return null;
        }
        throw new IllegalStateException("Expected 1 service that handles " + str + ", found " + listQueryIntentServices.size());
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null || !"android.intent.action.MEDIA_BUTTON".equals(intent.getAction()) || !intent.hasExtra("android.intent.extra.KEY_EVENT")) {
            Objects.toString(intent);
            return;
        }
        ComponentName componentNameEszJ2B0a = eszJ2B0a(context, "android.intent.action.MEDIA_BUTTON");
        if (componentNameEszJ2B0a != null) {
            intent.setComponent(componentNameEszJ2B0a);
            RFQ3AA8.jAM6dcNA(context, intent);
            return;
        }
        ComponentName componentNameEszJ2B0a2 = eszJ2B0a(context, "android.media.browse.MediaBrowserService");
        if (componentNameEszJ2B0a2 == null) {
            throw new IllegalStateException("Could not find any Service that handles android.intent.action.MEDIA_BUTTON or implements a media browser service.");
        }
        BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
        Context applicationContext = context.getApplicationContext();
        MY3jR mY3jR = new MY3jR(applicationContext, intent, pendingResultGoAsync);
        MediaBrowserCompat mediaBrowserCompat = new MediaBrowserCompat(applicationContext, componentNameEszJ2B0a2, mY3jR, null);
        mY3jR.osx7Pl0E(mediaBrowserCompat);
        mediaBrowserCompat.eszJ2B0a();
    }
}
