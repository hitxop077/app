package besgcl9a;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.FacebookRequestError;
import com.facebook.GraphRequest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.json.JSONArray;
import org.json.JSONException;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class VVpVRy {
    public static ScheduledFuture osx7Pl0E;
    public static final VVpVRy eszJ2B0a = new VVpVRy();
    public static final String aXYSYCVY = VVpVRy.class.getName();
    public static final int eLbhX59K = 100;
    public static volatile N1vNRFSd zDWsfFRp = new N1vNRFSd();
    public static final ScheduledExecutorService ivfTYNl = Executors.newSingleThreadScheduledExecutor();
    public static final Runnable dUI84 = new Runnable() { // from class: besgcl9a.W7Cnq5
        @Override // java.lang.Runnable
        public final void run() {
            VVpVRy.yxejkub();
        }
    };

    public static final void dUI84(final MY3jR accessTokenAppId, final LNd998w appEvent) {
        if (btgy23u.MY3jR.zDWsfFRp(VVpVRy.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(accessTokenAppId, "accessTokenAppId");
            Intrinsics.checkNotNullParameter(appEvent, "appEvent");
            ivfTYNl.execute(new Runnable() { // from class: besgcl9a.GU39Hcg
                @Override // java.lang.Runnable
                public final void run() {
                    VVpVRy.oZ7qYn(accessTokenAppId, appEvent);
                }
            });
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, VVpVRy.class);
        }
    }

    public static final void jAM6dcNA(MY3jR accessTokenAppId, RNKsLmd appEvents) {
        if (btgy23u.MY3jR.zDWsfFRp(VVpVRy.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(accessTokenAppId, "$accessTokenAppId");
            Intrinsics.checkNotNullParameter(appEvents, "$appEvents");
            SFMiYa.eszJ2B0a(accessTokenAppId, appEvents);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, VVpVRy.class);
        }
    }

    public static final Set mTWLV() {
        if (btgy23u.MY3jR.zDWsfFRp(VVpVRy.class)) {
            return null;
        }
        try {
            return zDWsfFRp.osx7Pl0E();
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, VVpVRy.class);
            return null;
        }
    }

    public static final void oZ7qYn(MY3jR accessTokenAppId, LNd998w appEvent) {
        if (btgy23u.MY3jR.zDWsfFRp(VVpVRy.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(accessTokenAppId, "$accessTokenAppId");
            Intrinsics.checkNotNullParameter(appEvent, "$appEvent");
            zDWsfFRp.eszJ2B0a(accessTokenAppId, appEvent);
            if (U080F.aXYSYCVY.eLbhX59K() != U080F.AAnYcst.EXPLICIT_ONLY && zDWsfFRp.zDWsfFRp() > eLbhX59K) {
                uYRSwDm(GMtmhHQ.EVENT_THRESHOLD);
            } else if (osx7Pl0E == null) {
                osx7Pl0E = ivfTYNl.schedule(dUI84, 15L, TimeUnit.SECONDS);
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, VVpVRy.class);
        }
    }

    public static final void oyaOvpOs() {
        if (btgy23u.MY3jR.zDWsfFRp(VVpVRy.class)) {
            return;
        }
        try {
            SFMiYa sFMiYa = SFMiYa.eszJ2B0a;
            SFMiYa.aXYSYCVY(zDWsfFRp);
            zDWsfFRp = new N1vNRFSd();
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, VVpVRy.class);
        }
    }

    public static final void q1ORKN(final GMtmhHQ reason) {
        if (btgy23u.MY3jR.zDWsfFRp(VVpVRy.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(reason, "reason");
            ivfTYNl.execute(new Runnable() { // from class: besgcl9a.HicDZW
                @Override // java.lang.Runnable
                public final void run() {
                    VVpVRy.uTIfLNK0(reason);
                }
            });
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, VVpVRy.class);
        }
    }

    public static final List qLLw0g(N1vNRFSd appEventCollection, EY5bX flushResults) {
        if (btgy23u.MY3jR.zDWsfFRp(VVpVRy.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(appEventCollection, "appEventCollection");
            Intrinsics.checkNotNullParameter(flushResults, "flushResults");
            boolean zSMxPLer = ui8rywy.O5Z56VT6.sMxPLer(ui8rywy.O5Z56VT6.q1ORKN());
            ArrayList arrayList = new ArrayList();
            for (MY3jR mY3jR : appEventCollection.osx7Pl0E()) {
                RNKsLmd rNKsLmdELbhX59K = appEventCollection.eLbhX59K(mY3jR);
                if (rNKsLmdELbhX59K == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                GraphRequest graphRequestRjljd6i = rjljd6i(mY3jR, rNKsLmdELbhX59K, zSMxPLer, flushResults);
                if (graphRequestRjljd6i != null) {
                    arrayList.add(graphRequestRjljd6i);
                    if (com.facebook.appevents.cloudbridge.LNd998w.eszJ2B0a.osx7Pl0E()) {
                        com.facebook.appevents.cloudbridge.W7Cnq5.q1ORKN(graphRequestRjljd6i);
                    }
                }
            }
            return arrayList;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, VVpVRy.class);
            return null;
        }
    }

    public static final void rJCQt16(final MY3jR accessTokenAppId, GraphRequest request, ui8rywy.IMpOqqn response, final RNKsLmd appEvents, EY5bX flushState) {
        String string;
        if (btgy23u.MY3jR.zDWsfFRp(VVpVRy.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(accessTokenAppId, "accessTokenAppId");
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(response, "response");
            Intrinsics.checkNotNullParameter(appEvents, "appEvents");
            Intrinsics.checkNotNullParameter(flushState, "flushState");
            FacebookRequestError facebookRequestErrorAXYSYCVY = response.aXYSYCVY();
            String str = "Success";
            ZKBAd zKBAd = ZKBAd.SUCCESS;
            if (facebookRequestErrorAXYSYCVY != null) {
                if (facebookRequestErrorAXYSYCVY.getErrorCode() == -1) {
                    str = "Failed: No Connectivity";
                    zKBAd = ZKBAd.NO_CONNECTIVITY;
                } else {
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    str = String.format("Failed:\n  Response: %s\n  Error %s", Arrays.copyOf(new Object[]{response.toString(), facebookRequestErrorAXYSYCVY.toString()}, 2));
                    Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
                    zKBAd = ZKBAd.SERVER_ERROR;
                }
            }
            ui8rywy.O5Z56VT6 o5z56vt6 = ui8rywy.O5Z56VT6.eszJ2B0a;
            if (ui8rywy.O5Z56VT6.gA0EO(ui8rywy.ItX6BnZf.APP_EVENTS)) {
                try {
                    string = new JSONArray((String) request.sMxPLer()).toString(2);
                    Intrinsics.checkNotNullExpressionValue(string, "{\n            val jsonArray = JSONArray(eventsJsonString)\n            jsonArray.toString(2)\n          }");
                } catch (JSONException unused) {
                    string = "<Can't encode events for debug logging>";
                }
                dwu4u.Gyx10a.MY3jR mY3jR = dwu4u.Gyx10a.ivfTYNl;
                ui8rywy.ItX6BnZf itX6BnZf = ui8rywy.ItX6BnZf.APP_EVENTS;
                String TAG = aXYSYCVY;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                mY3jR.eLbhX59K(itX6BnZf, TAG, "Flush completed\nParams: %s\n  Result: %s\n  Events JSON: %s", String.valueOf(request.rJCQt16()), str, string);
            }
            appEvents.aXYSYCVY(facebookRequestErrorAXYSYCVY != null);
            ZKBAd zKBAd2 = ZKBAd.NO_CONNECTIVITY;
            if (zKBAd == zKBAd2) {
                ui8rywy.O5Z56VT6.rtsRj().execute(new Runnable() { // from class: besgcl9a.Bv3FS
                    @Override // java.lang.Runnable
                    public final void run() {
                        VVpVRy.jAM6dcNA(accessTokenAppId, appEvents);
                    }
                });
            }
            if (zKBAd == ZKBAd.SUCCESS || flushState.aXYSYCVY() == zKBAd2) {
                return;
            }
            flushState.zDWsfFRp(zKBAd);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, VVpVRy.class);
        }
    }

    public static final GraphRequest rjljd6i(final MY3jR accessTokenAppId, final RNKsLmd appEvents, boolean z10, final EY5bX flushState) {
        if (btgy23u.MY3jR.zDWsfFRp(VVpVRy.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(accessTokenAppId, "accessTokenAppId");
            Intrinsics.checkNotNullParameter(appEvents, "appEvents");
            Intrinsics.checkNotNullParameter(flushState, "flushState");
            String applicationId = accessTokenAppId.getApplicationId();
            dwu4u.GU39Hcg gU39HcgRJCQt16 = dwu4u.Bv3FS.rJCQt16(applicationId, false);
            GraphRequest.RFQ3AA8 rfq3aa8 = GraphRequest.uYRSwDm;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%s/activities", Arrays.copyOf(new Object[]{applicationId}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
            final GraphRequest graphRequestETQUrp = rfq3aa8.eTQUrp(null, str, null, null);
            graphRequestETQUrp.gA0EO(true);
            Bundle bundleN84TFkA9 = graphRequestETQUrp.n84TFkA9();
            if (bundleN84TFkA9 == null) {
                bundleN84TFkA9 = new Bundle();
            }
            bundleN84TFkA9.putString(p497q7.SFMiYa.ACCESS_TOKEN_EXTRA, accessTokenAppId.getAccessTokenString());
            String strZDWsfFRp = Qq2TyU2J.aXYSYCVY.zDWsfFRp();
            if (strZDWsfFRp != null) {
                bundleN84TFkA9.putString("device_token", strZDWsfFRp);
            }
            String strQLLw0g = NUIvmoc.eLbhX59K.qLLw0g();
            if (strQLLw0g != null) {
                bundleN84TFkA9.putString("install_referrer", strQLLw0g);
            }
            graphRequestETQUrp.egsKh(bundleN84TFkA9);
            int iIvfTYNl = appEvents.ivfTYNl(graphRequestETQUrp, ui8rywy.O5Z56VT6.q1ORKN(), gU39HcgRJCQt16 != null ? gU39HcgRJCQt16.mTWLV() : false, z10);
            if (iIvfTYNl == 0) {
                return null;
            }
            flushState.eLbhX59K(flushState.eszJ2B0a() + iIvfTYNl);
            graphRequestETQUrp.jdF33N(new GraphRequest.AAnYcst() { // from class: besgcl9a.JQAVH
                @Override // com.facebook.GraphRequest.AAnYcst
                public final void eszJ2B0a(ui8rywy.IMpOqqn iMpOqqn) {
                    VVpVRy.zPJpxWz(accessTokenAppId, graphRequestETQUrp, appEvents, flushState, iMpOqqn);
                }
            });
            return graphRequestETQUrp;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, VVpVRy.class);
            return null;
        }
    }

    public static final void rtsRj() {
        if (btgy23u.MY3jR.zDWsfFRp(VVpVRy.class)) {
            return;
        }
        try {
            ivfTYNl.execute(new Runnable() { // from class: besgcl9a.Lx1jI
                @Override // java.lang.Runnable
                public final void run() {
                    VVpVRy.oyaOvpOs();
                }
            });
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, VVpVRy.class);
        }
    }

    public static final void uTIfLNK0(GMtmhHQ reason) {
        if (btgy23u.MY3jR.zDWsfFRp(VVpVRy.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(reason, "$reason");
            uYRSwDm(reason);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, VVpVRy.class);
        }
    }

    public static final void uYRSwDm(GMtmhHQ reason) {
        if (btgy23u.MY3jR.zDWsfFRp(VVpVRy.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(reason, "reason");
            zDWsfFRp.aXYSYCVY(XbU7b.eszJ2B0a());
            try {
                EY5bX eY5bXN84TFkA9 = n84TFkA9(reason, zDWsfFRp);
                if (eY5bXN84TFkA9 != null) {
                    Intent intent = new Intent("com.facebook.sdk.APP_EVENTS_FLUSHED");
                    intent.putExtra("com.facebook.sdk.APP_EVENTS_NUM_EVENTS_FLUSHED", eY5bXN84TFkA9.eszJ2B0a());
                    intent.putExtra("com.facebook.sdk.APP_EVENTS_FLUSH_RESULT", eY5bXN84TFkA9.aXYSYCVY());
                    aedbszp.MY3jR.aXYSYCVY(ui8rywy.O5Z56VT6.q1ORKN()).zDWsfFRp(intent);
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, VVpVRy.class);
        }
    }

    public static final void yxejkub() {
        if (btgy23u.MY3jR.zDWsfFRp(VVpVRy.class)) {
            return;
        }
        try {
            osx7Pl0E = null;
            if (U080F.aXYSYCVY.eLbhX59K() != U080F.AAnYcst.EXPLICIT_ONLY) {
                uYRSwDm(GMtmhHQ.TIMER);
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, VVpVRy.class);
        }
    }

    public static final void zPJpxWz(MY3jR accessTokenAppId, GraphRequest postRequest, RNKsLmd appEvents, EY5bX flushState, ui8rywy.IMpOqqn response) {
        if (btgy23u.MY3jR.zDWsfFRp(VVpVRy.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(accessTokenAppId, "$accessTokenAppId");
            Intrinsics.checkNotNullParameter(postRequest, "$postRequest");
            Intrinsics.checkNotNullParameter(appEvents, "$appEvents");
            Intrinsics.checkNotNullParameter(flushState, "$flushState");
            Intrinsics.checkNotNullParameter(response, "response");
            rJCQt16(accessTokenAppId, postRequest, response, appEvents, flushState);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, VVpVRy.class);
        }
    }

    public static final EY5bX n84TFkA9(GMtmhHQ reason, N1vNRFSd appEventCollection) {
        if (btgy23u.MY3jR.zDWsfFRp(VVpVRy.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(reason, "reason");
            Intrinsics.checkNotNullParameter(appEventCollection, "appEventCollection");
            EY5bX eY5bX = new EY5bX();
            List listQLLw0g = qLLw0g(appEventCollection, eY5bX);
            if (listQLLw0g.isEmpty()) {
                return null;
            }
            dwu4u.Gyx10a.MY3jR mY3jR = dwu4u.Gyx10a.ivfTYNl;
            ui8rywy.ItX6BnZf itX6BnZf = ui8rywy.ItX6BnZf.APP_EVENTS;
            String TAG = aXYSYCVY;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            mY3jR.eLbhX59K(itX6BnZf, TAG, pJAFbdR.PSTIdsAVjToE, Integer.valueOf(eY5bX.eszJ2B0a()), reason.toString());
            Iterator it2 = listQLLw0g.iterator();
            while (it2.hasNext()) {
                ((GraphRequest) it2.next()).qLLw0g();
            }
            return eY5bX;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, VVpVRy.class);
            return null;
        }
    }
}
