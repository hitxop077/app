package net.one97.paytm.utils;

import android.content.Context;
import android.content.Intent;
import android.widget.LinearLayout;
import java.util.HashMap;
import net.one97.paytm.AJRYoutubeVideoPlay;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class HUwff {
    public static Intent aXYSYCVY(Context context) {
        return net.one97.paytm.deeplink.H8UuVVi.aXYSYCVY(context, "net.one97.paytm.o2o.events.activity.EventsVerticalActivity", null);
    }

    public static String eLbhX59K() {
        return "net.one97.paytm.o2o.events.activity.EventsVerticalActivity";
    }

    public static String eszJ2B0a() {
        return "net.one97.paytm.dynamic.module.movie.EventInitActivity";
    }

    public static String ivfTYNl() {
        return "net.one97.paytm.dynamic.module.movie.MovieInitActivity";
    }

    public static void oZ7qYn(String str, String str2) {
        p594te.MY3jR.q1ORKN(str, str2);
    }

    public static String osx7Pl0E() {
        return AJRYoutubeVideoPlay.class.getName();
    }

    public static void rjljd6i(String str) {
        p594te.MY3jR.mK94T(str);
    }

    public static Intent zDWsfFRp(Context context, String str) {
        HashMap map = new HashMap();
        map.put("orderItemId", str);
        return net.one97.paytm.deeplink.H8UuVVi.aXYSYCVY(context, "net.one97.paytm.dynamic.module.movie.EventInitActivity", map);
    }

    public static void dUI84(LinearLayout linearLayout, Context context) {
    }
}
