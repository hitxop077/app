package ui8rywy;

import com.facebook.AccessToken;
import com.facebook.FacebookRequestError;
import com.facebook.GraphRequest;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class IMpOqqn {
    public static final MY3jR rjljd6i = new MY3jR(null);
    public static final String zPJpxWz = IMpOqqn.class.getCanonicalName();
    public final HttpURLConnection aXYSYCVY;
    public final JSONObject dUI84;
    public final String eLbhX59K;
    public final GraphRequest eszJ2B0a;
    public final JSONArray ivfTYNl;
    public final JSONArray oZ7qYn;
    public final FacebookRequestError osx7Pl0E;
    public final JSONObject zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final IMpOqqn aXYSYCVY(GraphRequest graphRequest, HttpURLConnection httpURLConnection, Object NULL, Object obj) throws JSONException {
            if (NULL instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) NULL;
                FacebookRequestError facebookRequestErrorEszJ2B0a = FacebookRequestError.INSTANCE.eszJ2B0a(jSONObject, obj, httpURLConnection);
                if (facebookRequestErrorEszJ2B0a != null) {
                    String unused = IMpOqqn.zPJpxWz;
                    facebookRequestErrorEszJ2B0a.toString();
                    if (facebookRequestErrorEszJ2B0a.getErrorCode() == 190) {
                        dwu4u.RkdvoZ rkdvoZ = dwu4u.RkdvoZ.eszJ2B0a;
                        if (dwu4u.RkdvoZ.hOK23P5(graphRequest.uTIfLNK0())) {
                            if (facebookRequestErrorEszJ2B0a.getSubErrorCode() != 493) {
                                AccessToken.INSTANCE.oZ7qYn(null);
                            } else {
                                AccessToken.Companion companion = AccessToken.INSTANCE;
                                AccessToken accessTokenIvfTYNl = companion.ivfTYNl();
                                if (Intrinsics.areEqual(accessTokenIvfTYNl != null ? Boolean.valueOf(accessTokenIvfTYNl.uYRSwDm()) : null, Boolean.FALSE)) {
                                    companion.zDWsfFRp();
                                }
                            }
                        }
                    }
                    return new IMpOqqn(graphRequest, httpURLConnection, facebookRequestErrorEszJ2B0a);
                }
                Object objSgXstV = dwu4u.RkdvoZ.sgXstV(jSONObject, ScanNPayPaymentsConstants.BODY, "FACEBOOK_NON_JSON_RESULT");
                if (objSgXstV instanceof JSONObject) {
                    JSONObject jSONObject2 = (JSONObject) objSgXstV;
                    return new IMpOqqn(graphRequest, httpURLConnection, jSONObject2.toString(), jSONObject2);
                }
                if (objSgXstV instanceof JSONArray) {
                    JSONArray jSONArray = (JSONArray) objSgXstV;
                    return new IMpOqqn(graphRequest, httpURLConnection, jSONArray.toString(), jSONArray);
                }
                NULL = JSONObject.NULL;
                Intrinsics.checkNotNullExpressionValue(NULL, "NULL");
            }
            if (NULL == JSONObject.NULL) {
                return new IMpOqqn(graphRequest, httpURLConnection, NULL.toString(), (JSONObject) null);
            }
            throw new HicDZW(Intrinsics.stringPlus("Got unexpected object type in response, class: ", NULL.getClass().getSimpleName()));
        }

        public final List eLbhX59K(HttpURLConnection httpURLConnection, List list, Object obj) {
            Object obj2;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            int i10 = 0;
            if (size == 1) {
                GraphRequest graphRequest = (GraphRequest) list.get(0);
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(ScanNPayPaymentsConstants.BODY, obj);
                    jSONObject.put("code", httpURLConnection == null ? 200 : httpURLConnection.getResponseCode());
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(jSONObject);
                    obj2 = jSONArray;
                } catch (IOException e10) {
                    arrayList.add(new IMpOqqn(graphRequest, httpURLConnection, new FacebookRequestError(httpURLConnection, e10)));
                    obj2 = obj;
                } catch (JSONException e11) {
                    arrayList.add(new IMpOqqn(graphRequest, httpURLConnection, new FacebookRequestError(httpURLConnection, e11)));
                    obj2 = obj;
                }
            } else {
                obj2 = obj;
            }
            if (obj2 instanceof JSONArray) {
                JSONArray jSONArray2 = (JSONArray) obj2;
                if (jSONArray2.length() == size) {
                    int length = jSONArray2.length();
                    if (length > 0) {
                        while (true) {
                            int i11 = i10 + 1;
                            GraphRequest graphRequest2 = (GraphRequest) list.get(i10);
                            try {
                                Object obj3 = ((JSONArray) obj2).get(i10);
                                Intrinsics.checkNotNullExpressionValue(obj3, "obj");
                                arrayList.add(aXYSYCVY(graphRequest2, httpURLConnection, obj3, obj));
                            } catch (JSONException e12) {
                                arrayList.add(new IMpOqqn(graphRequest2, httpURLConnection, new FacebookRequestError(httpURLConnection, e12)));
                            } catch (HicDZW e13) {
                                arrayList.add(new IMpOqqn(graphRequest2, httpURLConnection, new FacebookRequestError(httpURLConnection, e13)));
                            }
                            if (i11 >= length) {
                                break;
                            }
                            i10 = i11;
                        }
                    }
                    return arrayList;
                }
            }
            throw new HicDZW("Unexpected number of results");
        }

        public final List eszJ2B0a(List requests, HttpURLConnection httpURLConnection, HicDZW hicDZW) {
            Intrinsics.checkNotNullParameter(requests, "requests");
            List list = requests;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(new IMpOqqn((GraphRequest) it2.next(), httpURLConnection, new FacebookRequestError(httpURLConnection, hicDZW)));
            }
            return arrayList;
        }

        public final List ivfTYNl(String responseString, HttpURLConnection httpURLConnection, RkdvoZ requests) throws JSONException {
            Intrinsics.checkNotNullParameter(responseString, "responseString");
            Intrinsics.checkNotNullParameter(requests, "requests");
            Object resultObject = new JSONTokener(responseString).nextValue();
            Intrinsics.checkNotNullExpressionValue(resultObject, "resultObject");
            List listELbhX59K = eLbhX59K(httpURLConnection, requests, resultObject);
            dwu4u.Gyx10a.ivfTYNl.eLbhX59K(ItX6BnZf.REQUESTS, "Response", "Response\n  Id: %s\n  Size: %d\n  Responses:\n%s\n", requests.nyeBEo(), Integer.valueOf(responseString.length()), listELbhX59K);
            return listELbhX59K;
        }

        public final List osx7Pl0E(HttpURLConnection connection, RkdvoZ requests) {
            List listEszJ2B0a;
            Intrinsics.checkNotNullParameter(connection, "connection");
            Intrinsics.checkNotNullParameter(requests, "requests");
            try {
                try {
                    try {
                        if (!O5Z56VT6.nyeBEo()) {
                            String unused = IMpOqqn.zPJpxWz;
                            throw new HicDZW("GraphRequest can't be used when Facebook SDK isn't fully initialized");
                        }
                        InputStream errorStream = connection.getResponseCode() >= 400 ? connection.getErrorStream() : connection.getInputStream();
                        List listZDWsfFRp = zDWsfFRp(errorStream, connection, requests);
                        dwu4u.RkdvoZ.rjljd6i(errorStream);
                        return listZDWsfFRp;
                    } catch (Exception e10) {
                        dwu4u.Gyx10a.ivfTYNl.eLbhX59K(ItX6BnZf.REQUESTS, "Response", "Response <Error>: %s", e10);
                        listEszJ2B0a = eszJ2B0a(requests, connection, new HicDZW(e10));
                        dwu4u.RkdvoZ.rjljd6i(null);
                        return listEszJ2B0a;
                    }
                } catch (HicDZW e11) {
                    dwu4u.Gyx10a.ivfTYNl.eLbhX59K(ItX6BnZf.REQUESTS, "Response", "Response <Error>: %s", e11);
                    listEszJ2B0a = eszJ2B0a(requests, connection, e11);
                    dwu4u.RkdvoZ.rjljd6i(null);
                    return listEszJ2B0a;
                }
            } catch (Throwable th2) {
                dwu4u.RkdvoZ.rjljd6i(null);
                throw th2;
            }
        }

        public final List zDWsfFRp(InputStream inputStream, HttpURLConnection httpURLConnection, RkdvoZ requests) throws Throwable {
            Intrinsics.checkNotNullParameter(requests, "requests");
            String strPXVfQS = dwu4u.RkdvoZ.pXVfQS(inputStream);
            dwu4u.Gyx10a.ivfTYNl.eLbhX59K(ItX6BnZf.INCLUDE_RAW_RESPONSES, "Response", "Response (raw)\n  Size: %d\n  Response:\n%s\n", Integer.valueOf(strPXVfQS.length()), strPXVfQS);
            return ivfTYNl(strPXVfQS, httpURLConnection, requests);
        }

        public MY3jR() {
        }
    }

    public IMpOqqn(GraphRequest request, HttpURLConnection httpURLConnection, String str, JSONObject jSONObject, JSONArray jSONArray, FacebookRequestError facebookRequestError) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.eszJ2B0a = request;
        this.aXYSYCVY = httpURLConnection;
        this.eLbhX59K = str;
        this.zDWsfFRp = jSONObject;
        this.ivfTYNl = jSONArray;
        this.osx7Pl0E = facebookRequestError;
        this.dUI84 = jSONObject;
        this.oZ7qYn = jSONArray;
    }

    public final FacebookRequestError aXYSYCVY() {
        return this.osx7Pl0E;
    }

    public final JSONObject eLbhX59K() {
        return this.zDWsfFRp;
    }

    public String toString() {
        String str;
        try {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Locale locale = Locale.US;
            HttpURLConnection httpURLConnection = this.aXYSYCVY;
            str = String.format(locale, "%d", Arrays.copyOf(new Object[]{Integer.valueOf(httpURLConnection == null ? 200 : httpURLConnection.getResponseCode())}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(locale, format, *args)");
        } catch (IOException unused) {
            str = SDKConstants.UNKNOWN;
        }
        String str2 = "{Response:  responseCode: " + str + ", graphObject: " + this.zDWsfFRp + ", error: " + this.osx7Pl0E + "}";
        Intrinsics.checkNotNullExpressionValue(str2, "StringBuilder()\n        .append(\"{Response: \")\n        .append(\" responseCode: \")\n        .append(responseCode)\n        .append(\", graphObject: \")\n        .append(graphObject)\n        .append(\", error: \")\n        .append(error)\n        .append(\"}\")\n        .toString()");
        return str2;
    }

    public final JSONObject zDWsfFRp() {
        return this.dUI84;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IMpOqqn(GraphRequest request, HttpURLConnection httpURLConnection, String rawResponse, JSONObject jSONObject) {
        this(request, httpURLConnection, rawResponse, jSONObject, null, null);
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(rawResponse, "rawResponse");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IMpOqqn(GraphRequest request, HttpURLConnection httpURLConnection, String rawResponse, JSONArray graphObjects) {
        this(request, httpURLConnection, rawResponse, null, graphObjects, null);
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(rawResponse, "rawResponse");
        Intrinsics.checkNotNullParameter(graphObjects, "graphObjects");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IMpOqqn(GraphRequest request, HttpURLConnection httpURLConnection, FacebookRequestError error) {
        this(request, httpURLConnection, null, null, null, error);
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(error, "error");
    }
}
