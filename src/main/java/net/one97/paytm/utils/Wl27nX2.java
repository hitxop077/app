package net.one97.paytm.utils;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import net.one97.paytm.finance.JarvisFinanceHelper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class Wl27nX2 {
    public static String aXYSYCVY = "com.travel.travels.activity.AJRTravelReferralHomeActivity";
    public static String dUI84 = "com.travel.bus.orders.activity.BusOrderSummary";
    public static String eLbhX59K = "com.travel.travels.activity.AJRTravelsHomeActivity";
    public static String eszJ2B0a = "com.travel.travels.activity.AJRReferDeepLinkActivity";
    public static String ivfTYNl = "com.travel.train.activity.AJRTrainOrderStatus";
    public static String oZ7qYn = "com.travel.flight.flightorder.activity.FlightOrderSummary";
    public static String osx7Pl0E = "com.travel.train.activity.AJRTravelEmbedWebView";
    public static String q1ORKN = "com.travel.AJRTravelContactUs";
    public static String qLLw0g = "net.one97.paytm.hotel4.view.ui.activity.AJRHotelsBookingStatusNew";
    public static String rjljd6i = "com.travel.train.activity.AJRTrainOrderSummaryNew";
    public static String zDWsfFRp = "com.travel.bus.busticket.activity.AJRBusTicketsHomePAge";
    public static String zPJpxWz = "com.finance.weex.AJRWeexActivity";

    public static Intent aXYSYCVY(Context context) {
        return uYRSwDm(context, zDWsfFRp);
    }

    public static Intent dUI84(Context context) {
        return uYRSwDm(context, rjljd6i);
    }

    public static String eLbhX59K() {
        return eszJ2B0a;
    }

    public static String ivfTYNl() {
        return ivfTYNl;
    }

    public static Intent jAM6dcNA(Context context) {
        return uYRSwDm(context, q1ORKN);
    }

    public static Intent mTWLV(Context context) {
        return uYRSwDm(context, oZ7qYn);
    }

    public static String oZ7qYn() {
        return osx7Pl0E;
    }

    public static Intent osx7Pl0E(Context context) {
        return uYRSwDm(context, ivfTYNl);
    }

    public static String q1ORKN() {
        return zPJpxWz;
    }

    public static Intent qLLw0g(Context context) {
        return uYRSwDm(context, eLbhX59K);
    }

    public static Intent rJCQt16(Context context) {
        return uYRSwDm(context, qLLw0g);
    }

    public static Intent rjljd6i(Context context) {
        return uYRSwDm(context, aXYSYCVY);
    }

    public static Intent uTIfLNK0(Context context) {
        return JarvisFinanceHelper.getInstance().getFinanceAccessProviderListener().getForexOrderSummaryIntent(context);
    }

    public static Intent uYRSwDm(Context context, String str) {
        return !TextUtils.isEmpty(str) ? net.one97.paytm.deeplink.Ctz0A.eszJ2B0a.rjljd6i(context, new net.one97.paytm.deeplink.YcaGN(str, "flight_dynamic")) : new Intent();
    }

    public static Intent yxejkub(Context context) {
        return uYRSwDm(context, dUI84);
    }

    public static String zDWsfFRp() {
        return aXYSYCVY;
    }

    public static String zPJpxWz() {
        return eLbhX59K;
    }

    public static void eszJ2B0a(Context context) {
    }

    public static void rtsRj(Context context) {
    }
}
