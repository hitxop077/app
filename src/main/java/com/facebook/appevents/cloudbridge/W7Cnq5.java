package com.facebook.appevents.cloudbridge;

import com.facebook.GraphRequest;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import dwu4u.Gyx10a;
import dwu4u.RkdvoZ;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ui8rywy.ItX6BnZf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class W7Cnq5 {
    public static List ivfTYNl;
    public static int osx7Pl0E;
    public static MY3jR zDWsfFRp;
    public static final W7Cnq5 eszJ2B0a = new W7Cnq5();
    public static final HashSet aXYSYCVY = SetsKt.hashSetOf(200, 202);
    public static final HashSet eLbhX59K = SetsKt.hashSetOf(503, 504, 429);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function2 {
        final /* synthetic */ List<Map<String, Object>> $processedEvents;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(List<? extends Map<String, ? extends Object>> list) {
            super(2);
            this.$processedEvents = list;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invoke$lambda-0, reason: not valid java name */
        public static final void m318invoke$lambda0(Integer num, List processedEvents) {
            Intrinsics.checkNotNullParameter(processedEvents, "$processedEvents");
            if (CollectionsKt.contains(W7Cnq5.aXYSYCVY, num)) {
                return;
            }
            W7Cnq5.eszJ2B0a.dUI84(num, processedEvents, 5);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((String) obj, (Integer) obj2);
            return Unit.INSTANCE;
        }

        public final void invoke(String str, final Integer num) {
            RkdvoZ rkdvoZ = RkdvoZ.eszJ2B0a;
            final List<Map<String, Object>> list = this.$processedEvents;
            RkdvoZ.e13FQ6(new Runnable() { // from class: com.facebook.appevents.cloudbridge.GU39Hcg
                @Override // java.lang.Runnable
                public final void run() {
                    W7Cnq5.AAnYcst.m318invoke$lambda0(num, list);
                }
            });
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final String eszJ2B0a;

        public MY3jR(String datasetID, String cloudBridgeURL, String accessKey) {
            Intrinsics.checkNotNullParameter(datasetID, "datasetID");
            Intrinsics.checkNotNullParameter(cloudBridgeURL, "cloudBridgeURL");
            Intrinsics.checkNotNullParameter(accessKey, "accessKey");
            this.eszJ2B0a = datasetID;
            this.aXYSYCVY = cloudBridgeURL;
            this.eLbhX59K = accessKey;
        }

        public final String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final String eLbhX59K() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K);
        }

        public final String eszJ2B0a() {
            return this.eLbhX59K;
        }

        public int hashCode() {
            return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode();
        }

        public String toString() {
            return "CloudBridgeCredentials(datasetID=" + this.eszJ2B0a + ", cloudBridgeURL=" + this.aXYSYCVY + ", accessKey=" + this.eLbhX59K + ')';
        }
    }

    public static final void q1ORKN(final GraphRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        RkdvoZ rkdvoZ = RkdvoZ.eszJ2B0a;
        RkdvoZ.e13FQ6(new Runnable() { // from class: com.facebook.appevents.cloudbridge.XbU7b
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                W7Cnq5.uTIfLNK0(request);
            }
        });
    }

    public static final void uTIfLNK0(GraphRequest request) throws JSONException {
        Intrinsics.checkNotNullParameter(request, "$request");
        String strJAM6dcNA = request.jAM6dcNA();
        List listSplit$default = strJAM6dcNA == null ? null : StringsKt.split$default((CharSequence) strJAM6dcNA, new String[]{"/"}, false, 0, 6, (Object) null);
        if (listSplit$default == null || listSplit$default.size() != 2) {
            Gyx10a.ivfTYNl.eLbhX59K(ItX6BnZf.DEVELOPER_ERRORS, "CAPITransformerWebRequests", "\n GraphPathComponents Error when logging: \n%s", request);
            return;
        }
        try {
            W7Cnq5 w7Cnq5 = eszJ2B0a;
            String str = w7Cnq5.ivfTYNl().aXYSYCVY() + "/capi/" + w7Cnq5.ivfTYNl().eLbhX59K() + Ac.RFQ3AA8.GTM_KEY_EVENT_HOME_SCREEN;
            List listQLLw0g = w7Cnq5.qLLw0g(request);
            if (listQLLw0g == null) {
                return;
            }
            w7Cnq5.eLbhX59K(listQLLw0g);
            int iMin = Math.min(w7Cnq5.osx7Pl0E().size(), 10);
            List listSlice = CollectionsKt.slice(w7Cnq5.osx7Pl0E(), new IntRange(0, iMin - 1));
            w7Cnq5.osx7Pl0E().subList(0, iMin).clear();
            JSONArray jSONArray = new JSONArray((Collection) listSlice);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("data", jSONArray);
            linkedHashMap.put("accessKey", w7Cnq5.ivfTYNl().eszJ2B0a());
            JSONObject jSONObject = new JSONObject(linkedHashMap);
            Gyx10a.MY3jR mY3jR = Gyx10a.ivfTYNl;
            ItX6BnZf itX6BnZf = ItX6BnZf.APP_EVENTS;
            String string = jSONObject.toString(2);
            Intrinsics.checkNotNullExpressionValue(string, "jsonBodyStr.toString(2)");
            mY3jR.eLbhX59K(itX6BnZf, "CAPITransformerWebRequests", "\nTransformed_CAPI_JSON:\nURL: %s\nFROM=========\n%s\n>>>>>>TO>>>>>>\n%s\n=============\n", str, request, string);
            w7Cnq5.oZ7qYn(str, "POST", jSONObject.toString(), MapsKt.mapOf(TuplesKt.to("Content-Type", "application/json")), 60000, new AAnYcst(listSlice));
        } catch (UninitializedPropertyAccessException e10) {
            Gyx10a.ivfTYNl.eLbhX59K(ItX6BnZf.DEVELOPER_ERRORS, "CAPITransformerWebRequests", "\n Credentials not initialized Error when logging: \n%s", e10);
        }
    }

    public static final void zDWsfFRp(String datasetID, String url, String accessKey) {
        Intrinsics.checkNotNullParameter(datasetID, "datasetID");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(accessKey, "accessKey");
        Gyx10a.ivfTYNl.eLbhX59K(ItX6BnZf.APP_EVENTS, "CAPITransformerWebRequests", " \n\nCloudbridge Configured: \n================\ndatasetID: %s\nurl: %s\naccessKey: %s\n\n", datasetID, url, accessKey);
        W7Cnq5 w7Cnq5 = eszJ2B0a;
        w7Cnq5.rjljd6i(new MY3jR(datasetID, url, accessKey));
        w7Cnq5.zPJpxWz(new ArrayList());
    }

    public final void dUI84(Integer num, List processedEvents, int i10) {
        Intrinsics.checkNotNullParameter(processedEvents, "processedEvents");
        if (CollectionsKt.contains(eLbhX59K, num)) {
            if (osx7Pl0E >= i10) {
                osx7Pl0E().clear();
                osx7Pl0E = 0;
            } else {
                osx7Pl0E().addAll(0, processedEvents);
                osx7Pl0E++;
            }
        }
    }

    public final void eLbhX59K(List list) {
        if (list != null) {
            osx7Pl0E().addAll(list);
        }
        int iMax = Math.max(0, osx7Pl0E().size() - 1000);
        if (iMax > 0) {
            zPJpxWz(TypeIntrinsics.asMutableList(CollectionsKt.drop(osx7Pl0E(), iMax)));
        }
    }

    public final MY3jR ivfTYNl() {
        MY3jR mY3jR = zDWsfFRp;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("credentials");
        throw null;
    }

    public final void oZ7qYn(String urlStr, String requestMethod, String str, Map map, int i10, Function2 function2) {
        Set<String> setKeySet;
        Intrinsics.checkNotNullParameter(urlStr, "urlStr");
        Intrinsics.checkNotNullParameter(requestMethod, "requestMethod");
        try {
            URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(new URL(urlStr).openConnection());
            if (uRLConnection == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;
            httpURLConnection.setRequestMethod(requestMethod);
            if (map != null && (setKeySet = map.keySet()) != null) {
                for (String str2 : setKeySet) {
                    httpURLConnection.setRequestProperty(str2, (String) map.get(str2));
                }
            }
            httpURLConnection.setDoOutput(httpURLConnection.getRequestMethod().equals("POST") || httpURLConnection.getRequestMethod().equals("PUT"));
            httpURLConnection.setConnectTimeout(i10);
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(bufferedOutputStream, "UTF-8"));
            bufferedWriter.write(str);
            bufferedWriter.flush();
            bufferedWriter.close();
            bufferedOutputStream.close();
            StringBuilder sb2 = new StringBuilder();
            if (aXYSYCVY.contains(Integer.valueOf(httpURLConnection.getResponseCode()))) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), "UTF-8"));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        } else {
                            sb2.append(line);
                        }
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            CloseableKt.closeFinally(bufferedReader, th2);
                            throw th3;
                        }
                    }
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(bufferedReader, null);
            }
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "connResponseSB.toString()");
            Gyx10a.ivfTYNl.eLbhX59K(ItX6BnZf.APP_EVENTS, "CAPITransformerWebRequests", "\nResponse Received: \n%s\n%s", string, Integer.valueOf(httpURLConnection.getResponseCode()));
            if (function2 != null) {
                function2.invoke(string, Integer.valueOf(httpURLConnection.getResponseCode()));
            }
        } catch (UnknownHostException e10) {
            Gyx10a.ivfTYNl.eLbhX59K(ItX6BnZf.APP_EVENTS, "CAPITransformerWebRequests", "Connection failed, retrying: \n%s", e10.toString());
            if (function2 != null) {
                function2.invoke(null, 503);
            }
        } catch (IOException e11) {
            Gyx10a.ivfTYNl.eLbhX59K(ItX6BnZf.DEVELOPER_ERRORS, "CAPITransformerWebRequests", "Send to server failed: \n%s", e11.toString());
        }
    }

    public final List osx7Pl0E() {
        List list = ivfTYNl;
        if (list != null) {
            return list;
        }
        Intrinsics.throwUninitializedPropertyAccessException("transformedEvents");
        throw null;
    }

    public final List qLLw0g(GraphRequest graphRequest) {
        JSONObject jSONObjectRJCQt16 = graphRequest.rJCQt16();
        if (jSONObjectRJCQt16 == null) {
            return null;
        }
        Map mutableMap = MapsKt.toMutableMap(RkdvoZ.uYRSwDm(jSONObjectRJCQt16));
        Object objSMxPLer = graphRequest.sMxPLer();
        if (objSMxPLer == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Any");
        }
        mutableMap.put("custom_events", objSMxPLer);
        StringBuilder sb2 = new StringBuilder();
        for (String str : mutableMap.keySet()) {
            sb2.append(str);
            sb2.append(" : ");
            sb2.append(mutableMap.get(str));
            sb2.append(System.getProperty("line.separator"));
        }
        Gyx10a.ivfTYNl.eLbhX59K(ItX6BnZf.APP_EVENTS, "CAPITransformerWebRequests", "\nGraph Request data: \n\n%s \n\n", sb2);
        return N1vNRFSd.eszJ2B0a.ivfTYNl(mutableMap);
    }

    public final void rjljd6i(MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<set-?>");
        zDWsfFRp = mY3jR;
    }

    public final void zPJpxWz(List list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        ivfTYNl = list;
    }
}
