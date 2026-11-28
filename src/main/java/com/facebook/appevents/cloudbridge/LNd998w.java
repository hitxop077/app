package com.facebook.appevents.cloudbridge;

import android.content.SharedPreferences;
import com.facebook.GraphRequest;
import dwu4u.Gyx10a;
import dwu4u.RkdvoZ;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ExceptionsKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ui8rywy.IMpOqqn;
import ui8rywy.ItX6BnZf;
import ui8rywy.O5Z56VT6;
import ui8rywy.PGzD6265;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w {
    public static boolean eLbhX59K;
    public static final LNd998w eszJ2B0a = new LNd998w();
    public static final String aXYSYCVY = LNd998w.class.getCanonicalName();

    public static final void aXYSYCVY() {
        try {
            GraphRequest graphRequest = new GraphRequest(null, Intrinsics.stringPlus(O5Z56VT6.uTIfLNK0(), "/cloudbridge_settings"), null, PGzD6265.GET, new GraphRequest.AAnYcst() { // from class: com.facebook.appevents.cloudbridge.RFQ3AA8
                @Override // com.facebook.GraphRequest.AAnYcst
                public final void eszJ2B0a(IMpOqqn iMpOqqn) {
                    LNd998w.eLbhX59K(iMpOqqn);
                }
            }, null, 32, null);
            Gyx10a.MY3jR mY3jR = Gyx10a.ivfTYNl;
            ItX6BnZf itX6BnZf = ItX6BnZf.APP_EVENTS;
            String str = aXYSYCVY;
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            mY3jR.eLbhX59K(itX6BnZf, str, " \n\nCreating Graph Request: \n=============\n%s\n\n ", graphRequest);
            graphRequest.q1ORKN();
        } catch (JSONException e10) {
            Gyx10a.MY3jR mY3jR2 = Gyx10a.ivfTYNl;
            ItX6BnZf itX6BnZf2 = ItX6BnZf.APP_EVENTS;
            String str2 = aXYSYCVY;
            if (str2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            mY3jR2.eLbhX59K(itX6BnZf2, str2, " \n\nGraph Request Exception: \n=============\n%s\n\n ", ExceptionsKt.stackTraceToString(e10));
        }
    }

    public static final void eLbhX59K(IMpOqqn response) {
        Intrinsics.checkNotNullParameter(response, "response");
        eszJ2B0a.zDWsfFRp(response);
    }

    public static final Map ivfTYNl() {
        if (btgy23u.MY3jR.zDWsfFRp(LNd998w.class)) {
            return null;
        }
        try {
            SharedPreferences sharedPreferences = O5Z56VT6.q1ORKN().getSharedPreferences("com.facebook.sdk.CloudBridgeSavedCredentials", 0);
            if (sharedPreferences == null) {
                return null;
            }
            U080F u080f = U080F.DATASETID;
            String string = sharedPreferences.getString(u080f.getRawValue(), null);
            U080F u080f2 = U080F.URL;
            String string2 = sharedPreferences.getString(u080f2.getRawValue(), null);
            U080F u080f3 = U080F.ACCESSKEY;
            String string3 = sharedPreferences.getString(u080f3.getRawValue(), null);
            if (string != null && !StringsKt.isBlank(string) && string2 != null && !StringsKt.isBlank(string2) && string3 != null && !StringsKt.isBlank(string3)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(u080f2.getRawValue(), string2);
                linkedHashMap.put(u080f.getRawValue(), string);
                linkedHashMap.put(u080f3.getRawValue(), string3);
                Gyx10a.ivfTYNl.eLbhX59K(ItX6BnZf.APP_EVENTS, aXYSYCVY.toString(), " \n\nLoading Cloudbridge settings from saved Prefs: \n================\n DATASETID: %s\n URL: %s \n ACCESSKEY: %s \n\n ", string, string2, string3);
                return linkedHashMap;
            }
            return null;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, LNd998w.class);
            return null;
        }
    }

    public final void dUI84(Map map) {
        SharedPreferences sharedPreferences = O5Z56VT6.q1ORKN().getSharedPreferences("com.facebook.sdk.CloudBridgeSavedCredentials", 0);
        if (sharedPreferences == null) {
            return;
        }
        if (map == null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.clear();
            editorEdit.apply();
            return;
        }
        U080F u080f = U080F.DATASETID;
        Object obj = map.get(u080f.getRawValue());
        U080F u080f2 = U080F.URL;
        Object obj2 = map.get(u080f2.getRawValue());
        U080F u080f3 = U080F.ACCESSKEY;
        Object obj3 = map.get(u080f3.getRawValue());
        if (obj == null || obj2 == null || obj3 == null) {
            return;
        }
        SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
        editorEdit2.putString(u080f.getRawValue(), obj.toString());
        editorEdit2.putString(u080f2.getRawValue(), obj2.toString());
        editorEdit2.putString(u080f3.getRawValue(), obj3.toString());
        editorEdit2.apply();
        Gyx10a.ivfTYNl.eLbhX59K(ItX6BnZf.APP_EVENTS, aXYSYCVY.toString(), " \n\nSaving Cloudbridge settings from saved Prefs: \n================\n DATASETID: %s\n URL: %s \n ACCESSKEY: %s \n\n ", obj, obj2, obj3);
    }

    public final boolean osx7Pl0E() {
        return eLbhX59K;
    }

    public final void zDWsfFRp(IMpOqqn response) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.aXYSYCVY() != null) {
            Gyx10a.MY3jR mY3jR = Gyx10a.ivfTYNl;
            ItX6BnZf itX6BnZf = ItX6BnZf.APP_EVENTS;
            String str = aXYSYCVY;
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            mY3jR.eLbhX59K(itX6BnZf, str, " \n\nGraph Response Error: \n================\nResponse Error: %s\nResponse Error Exception: %s\n\n ", response.aXYSYCVY().toString(), String.valueOf(response.aXYSYCVY().getException()));
            Map mapIvfTYNl = ivfTYNl();
            if (mapIvfTYNl != null) {
                URL url = new URL(String.valueOf(mapIvfTYNl.get(U080F.URL.getRawValue())));
                W7Cnq5 w7Cnq5 = W7Cnq5.eszJ2B0a;
                W7Cnq5.zDWsfFRp(String.valueOf(mapIvfTYNl.get(U080F.DATASETID.getRawValue())), url.getProtocol() + "://" + ((Object) url.getHost()), String.valueOf(mapIvfTYNl.get(U080F.ACCESSKEY.getRawValue())));
                eLbhX59K = true;
                return;
            }
            return;
        }
        Gyx10a.MY3jR mY3jR2 = Gyx10a.ivfTYNl;
        ItX6BnZf itX6BnZf2 = ItX6BnZf.APP_EVENTS;
        String TAG = aXYSYCVY;
        if (TAG == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        mY3jR2.eLbhX59K(itX6BnZf2, TAG, " \n\nGraph Response Received: \n================\n%s\n\n ", response);
        JSONObject jSONObjectELbhX59K = response.eLbhX59K();
        try {
            RkdvoZ rkdvoZ = RkdvoZ.eszJ2B0a;
            Object obj = jSONObjectELbhX59K == null ? null : jSONObjectELbhX59K.get("data");
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type org.json.JSONArray");
            }
            Map mapUYRSwDm = RkdvoZ.uYRSwDm(new JSONObject((String) CollectionsKt.firstOrNull(RkdvoZ.uTIfLNK0((JSONArray) obj))));
            String str2 = (String) mapUYRSwDm.get(U080F.URL.getRawValue());
            String str3 = (String) mapUYRSwDm.get(U080F.DATASETID.getRawValue());
            String str4 = (String) mapUYRSwDm.get(U080F.ACCESSKEY.getRawValue());
            if (str2 == null || str3 == null || str4 == null) {
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                mY3jR2.aXYSYCVY(itX6BnZf2, TAG, "CloudBridge Settings API response doesn't have valid data");
                return;
            }
            try {
                W7Cnq5.zDWsfFRp(str3, str2, str4);
                dUI84(mapUYRSwDm);
                U080F u080f = U080F.ENABLED;
                if (mapUYRSwDm.get(u080f.getRawValue()) != null) {
                    Object obj2 = mapUYRSwDm.get(u080f.getRawValue());
                    if (obj2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                    zBooleanValue = ((Boolean) obj2).booleanValue();
                } else {
                    zBooleanValue = false;
                }
                eLbhX59K = zBooleanValue;
            } catch (MalformedURLException e10) {
                Gyx10a.MY3jR mY3jR3 = Gyx10a.ivfTYNl;
                ItX6BnZf itX6BnZf3 = ItX6BnZf.APP_EVENTS;
                String TAG2 = aXYSYCVY;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                mY3jR3.eLbhX59K(itX6BnZf3, TAG2, "CloudBridge Settings API response doesn't have valid url\n %s ", ExceptionsKt.stackTraceToString(e10));
            }
        } catch (NullPointerException e11) {
            Gyx10a.MY3jR mY3jR4 = Gyx10a.ivfTYNl;
            ItX6BnZf itX6BnZf4 = ItX6BnZf.APP_EVENTS;
            String TAG3 = aXYSYCVY;
            Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
            mY3jR4.eLbhX59K(itX6BnZf4, TAG3, "CloudBridge Settings API response is not a valid json: \n%s ", ExceptionsKt.stackTraceToString(e11));
        } catch (JSONException e12) {
            Gyx10a.MY3jR mY3jR5 = Gyx10a.ivfTYNl;
            ItX6BnZf itX6BnZf5 = ItX6BnZf.APP_EVENTS;
            String TAG4 = aXYSYCVY;
            Intrinsics.checkNotNullExpressionValue(TAG4, "TAG");
            mY3jR5.eLbhX59K(itX6BnZf5, TAG4, "CloudBridge Settings API response is not a valid json: \n%s ", ExceptionsKt.stackTraceToString(e12));
        }
    }
}
