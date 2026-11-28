package net.one97.paytm.landingpage.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.homepage.helper.ItX6BnZf;
import net.one97.paytm.homepage.helper.Jg4Z0Io9;
import net.one97.paytm.phoenix.ui.PhoenixActivity;
import net.one97.storefront.modal.SanitizedResponseModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class LNd998w implements Ed.RFQ3AA8 {
    public static final LNd998w eszJ2B0a = new LNd998w();

    @Override // Ed.RFQ3AA8
    public void aXYSYCVY(String eventName, Map payload, Ed.LNd998w platformContext) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(platformContext, "platformContext");
        Context contextRjljd6i = rjljd6i();
        if (contextRjljd6i == null && (contextRjljd6i = platformContext.eszJ2B0a()) == null) {
            return;
        }
        HashMap map = new HashMap(payload);
        net.one97.paytm.gtm.LNd998w.xtDvlagA("custom_event", map, contextRjljd6i, 0, false);
        eszJ2B0a("Fire pulse: " + map);
    }

    @Override // Ed.RFQ3AA8
    public Dd.N1vNRFSd dUI84(Ed.LNd998w platformContext) {
        ItX6BnZf itX6BnZfYdGaB1bU;
        SanitizedResponseModel previousSanitizeModel;
        String string;
        Intrinsics.checkNotNullParameter(platformContext, "platformContext");
        String str = "";
        Dd.N1vNRFSd n1vNRFSd = new Dd.N1vNRFSd("", "");
        Context contextELbhX59K = platformContext.eLbhX59K();
        if (contextELbhX59K != null) {
            Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
            HashMap mapFk0tr = jg4Z0Io9.fk0tr();
            if (mapFk0tr.containsKey(-1)) {
                itX6BnZfYdGaB1bU = jg4Z0Io9.ydGaB1bU(-1);
            } else {
                itX6BnZfYdGaB1bU = mapFk0tr.containsKey(0) ? jg4Z0Io9.ydGaB1bU(0) : null;
            }
            if (itX6BnZfYdGaB1bU != null && (previousSanitizeModel = itX6BnZfYdGaB1bU.uTIfLNK0(contextELbhX59K, "v1", null).getPreviousSanitizeModel()) != null) {
                String verticalName = previousSanitizeModel.getVerticalName();
                if (verticalName == null) {
                    verticalName = "";
                }
                Long pageId = previousSanitizeModel.getPageId();
                if (pageId != null && (string = pageId.toString()) != null) {
                    str = string;
                }
                return new Dd.N1vNRFSd(verticalName, str);
            }
        }
        return n1vNRFSd;
    }

    @Override // Ed.RFQ3AA8
    public void eLbhX59K(Ed.LNd998w platformContext) {
        Intrinsics.checkNotNullParameter(platformContext, "platformContext");
        Context contextELbhX59K = platformContext.eLbhX59K();
        if (contextELbhX59K == null) {
            return;
        }
        aedbszp.MY3jR.aXYSYCVY(contextELbhX59K).zDWsfFRp(new Intent("app_reset_tag"));
        eszJ2B0a("Resetting home via broadcast: app_reset_tag");
    }

    @Override // Ed.RFQ3AA8
    public void eszJ2B0a(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // Ed.RFQ3AA8
    public String ivfTYNl(Ed.LNd998w platformContext, String key, String defaultValue) {
        Intrinsics.checkNotNullParameter(platformContext, "platformContext");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        return GTMLoader.pGHyP().kHUok5hr(key, "");
    }

    public final void oZ7qYn(CJRJarvisApplication cjrJarvisApplication, boolean z10, boolean z11, boolean z12, long j10, Activity currentActivity) {
        Pi.MY3jR mY3jRYfybksym;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN;
        String strFk0tr;
        Intrinsics.checkNotNullParameter(cjrJarvisApplication, "cjrJarvisApplication");
        Intrinsics.checkNotNullParameter(currentActivity, "currentActivity");
        Context applicationContext = cjrJarvisApplication.getApplicationContext();
        if (applicationContext != null) {
            try {
                Ed.LNd998w lNd998wEszJ2B0a = Ed.N1vNRFSd.eszJ2B0a(applicationContext, z10, z11, z12);
                PhoenixActivity phoenixActivity = currentActivity instanceof PhoenixActivity ? (PhoenixActivity) currentActivity : null;
                String str = (phoenixActivity == null || (mY3jRYfybksym = phoenixActivity.yfybksym()) == null || (mY3jRDUI84 = mY3jRYfybksym.dUI84()) == null || (mY3jRQ1ORKN = mY3jRDUI84.q1ORKN()) == null || (strFk0tr = mY3jRQ1ORKN.fk0tr()) == null) ? "" : strFk0tr;
                long jCurrentTimeMillis = System.currentTimeMillis();
                String simpleName = Reflection.getOrCreateKotlinClass(currentActivity.getClass()).getSimpleName();
                Cd.LNd998w.eszJ2B0a.eszJ2B0a(this).eszJ2B0a(new Dd.MY3jR(lNd998wEszJ2B0a, j10, jCurrentTimeMillis, simpleName == null ? "" : simpleName, str));
            } catch (Exception unused) {
            }
        }
    }

    @Override // Ed.RFQ3AA8
    public void osx7Pl0E(String reason, Ed.LNd998w platformContext) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(platformContext, "platformContext");
        eszJ2B0a("Reset BG Time: " + reason);
        CJRJarvisApplication.INSTANCE.aXYSYCVY().resetLastBGTIme(reason);
    }

    public final Context rjljd6i() {
        return CJRJarvisApplication.INSTANCE.aXYSYCVY();
    }

    @Override // Ed.RFQ3AA8
    public long zDWsfFRp(Ed.LNd998w platformContext, String key, long j10) {
        Intrinsics.checkNotNullParameter(platformContext, "platformContext");
        Intrinsics.checkNotNullParameter(key, "key");
        return GTMLoader.pGHyP().r5PETn(key, j10);
    }
}
