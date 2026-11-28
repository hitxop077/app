package com.facebook;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Pair;
import com.facebook.GraphRequest;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Yul.fsCaRAQgJwKsm;
import com.paytmbank.walletnew.passbook.utility.PassbookAppUtils;
import dwu4u.Gyx10a;
import dwu4u.Jg4Z0Io9;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;
import ui8rywy.AfGFIA;
import ui8rywy.EY5bX;
import ui8rywy.HicDZW;
import ui8rywy.IMpOqqn;
import ui8rywy.ItX6BnZf;
import ui8rywy.LksRT6;
import ui8rywy.O5Z56VT6;
import ui8rywy.PGzD6265;
import ui8rywy.Qq2TyU2J;
import ui8rywy.RkdvoZ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GraphRequest {
    public static final Pattern jAM6dcNA;
    public static final String mTWLV;
    public static String rJCQt16;
    public static volatile String rtsRj;
    public static final RFQ3AA8 uYRSwDm = new RFQ3AA8(null);
    public static final String yxejkub = GraphRequest.class.getSimpleName();
    public String aXYSYCVY;
    public Bundle dUI84;
    public JSONObject eLbhX59K;
    public AccessToken eszJ2B0a;
    public String ivfTYNl;
    public Object oZ7qYn;
    public boolean osx7Pl0E;
    public boolean q1ORKN;
    public PGzD6265 qLLw0g;
    public String rjljd6i;
    public String uTIfLNK0;
    public String zDWsfFRp;
    public AAnYcst zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface AAnYcst {
        void eszJ2B0a(IMpOqqn iMpOqqn);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface LNd998w {
        void eszJ2B0a(JSONObject jSONObject, IMpOqqn iMpOqqn);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class MY3jR {
        public final Object aXYSYCVY;
        public final GraphRequest eszJ2B0a;

        public MY3jR(GraphRequest request, Object obj) {
            Intrinsics.checkNotNullParameter(request, "request");
            this.eszJ2B0a = request;
            this.aXYSYCVY = obj;
        }

        public final Object aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final GraphRequest eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface N1vNRFSd {
        void eszJ2B0a(String str, String str2);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u0000 \u001a*\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u00012\u00020\u0001:\u0001\u001bB\u0011\b\u0012\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0019\u001a\u0004\u0018\u00018\u00008\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/facebook/GraphRequest$ParcelableResourceWithMimeType;", "Landroid/os/Parcelable;", "RESOURCE", "Landroid/os/Parcel;", "source", "<init>", "(Landroid/os/Parcel;)V", "", "describeContents", "()I", "out", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "", "njNibPNp", "Ljava/lang/String;", "eszJ2B0a", "()Ljava/lang/String;", SFMiYa.KEY_CONTACT_MIMETYPE, "vo5p9AUA", "Landroid/os/Parcelable;", "aXYSYCVY", "()Landroid/os/Parcelable;", "resource", "gmzPK", "AAnYcst", "facebook-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class ParcelableResourceWithMimeType<RESOURCE extends Parcelable> implements Parcelable {

        /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
        public final String mimeType;

        /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
        public final Parcelable resource;
        public static final Parcelable.Creator<ParcelableResourceWithMimeType<?>> CREATOR = new MY3jR();

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public ParcelableResourceWithMimeType[] newArray(int i10) {
                return new ParcelableResourceWithMimeType[i10];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public ParcelableResourceWithMimeType createFromParcel(Parcel source) {
                Intrinsics.checkNotNullParameter(source, "source");
                return new ParcelableResourceWithMimeType(source, null);
            }
        }

        public /* synthetic */ ParcelableResourceWithMimeType(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
            this(parcel);
        }

        /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
        public final Parcelable getResource() {
            return this.resource;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 1;
        }

        /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
        public final String getMimeType() {
            return this.mimeType;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel out, int flags) {
            Intrinsics.checkNotNullParameter(out, "out");
            out.writeString(this.mimeType);
            out.writeParcelable(this.resource, flags);
        }

        public ParcelableResourceWithMimeType(Parcel parcel) {
            this.mimeType = parcel.readString();
            this.resource = parcel.readParcelable(O5Z56VT6.q1ORKN().getClassLoader());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class RFQ3AA8 {
        public /* synthetic */ RFQ3AA8(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final void egsKh(ArrayList callbacks, RkdvoZ requests) {
            Intrinsics.checkNotNullParameter(callbacks, "$callbacks");
            Intrinsics.checkNotNullParameter(requests, "$requests");
            Iterator it2 = callbacks.iterator();
            while (it2.hasNext()) {
                Pair pair = (Pair) it2.next();
                AAnYcst aAnYcst = (AAnYcst) pair.first;
                Object obj = pair.second;
                Intrinsics.checkNotNullExpressionValue(obj, "pair.second");
                aAnYcst.eszJ2B0a((IMpOqqn) obj);
            }
            Iterator it3 = requests.eImdmIyv().iterator();
            while (it3.hasNext()) {
                ((RkdvoZ.MY3jR) it3.next()).eszJ2B0a(requests);
            }
        }

        public static final void mK94T(LNd998w lNd998w, IMpOqqn response) {
            Intrinsics.checkNotNullParameter(response, "response");
            if (lNd998w == null) {
                return;
            }
            lNd998w.eszJ2B0a(response.eLbhX59K(), response);
        }

        public final void aNB31q(RkdvoZ requests) {
            Intrinsics.checkNotNullParameter(requests, "requests");
            Iterator<E> it2 = requests.iterator();
            while (it2.hasNext()) {
                GraphRequest graphRequest = (GraphRequest) it2.next();
                if (PGzD6265.GET == graphRequest.oyaOvpOs()) {
                    dwu4u.RkdvoZ rkdvoZ = dwu4u.RkdvoZ.eszJ2B0a;
                    if (dwu4u.RkdvoZ.bzHsCEa(graphRequest.n84TFkA9().getString("fields"))) {
                        Gyx10a.MY3jR mY3jR = Gyx10a.ivfTYNl;
                        ItX6BnZf itX6BnZf = ItX6BnZf.DEVELOPER_ERRORS;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("GET requests for /");
                        String strJAM6dcNA = graphRequest.jAM6dcNA();
                        if (strJAM6dcNA == null) {
                            strJAM6dcNA = "";
                        }
                        sb2.append(strJAM6dcNA);
                        sb2.append(" should contain an explicit \"fields\" parameter.");
                        mY3jR.eszJ2B0a(itX6BnZf, 5, "Request", sb2.toString());
                    }
                }
            }
        }

        public final boolean bsO5Vo(Object obj) {
            return (obj instanceof Bitmap) || (obj instanceof byte[]) || (obj instanceof Uri) || (obj instanceof ParcelFileDescriptor) || (obj instanceof ParcelableResourceWithMimeType);
        }

        public final GraphRequest c1pvtY(AccessToken accessToken, String str, AAnYcst aAnYcst) {
            return new GraphRequest(accessToken, str, null, null, aAnYcst, null, 32, null);
        }

        public final void ceTXybVl(Map map, XbU7b xbU7b) throws IOException {
            for (Map.Entry entry : map.entrySet()) {
                if (GraphRequest.uYRSwDm.bsO5Vo(((MY3jR) entry.getValue()).aXYSYCVY())) {
                    xbU7b.zPJpxWz((String) entry.getKey(), ((MY3jR) entry.getValue()).aXYSYCVY(), ((MY3jR) entry.getValue()).eszJ2B0a());
                }
            }
        }

        public final void d3penA(Bundle bundle, XbU7b xbU7b, GraphRequest graphRequest) throws IOException {
            for (String key : bundle.keySet()) {
                Object obj = bundle.get(key);
                if (sMxPLer(obj)) {
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    xbU7b.zPJpxWz(key, obj, graphRequest);
                }
            }
        }

        public final HttpURLConnection dUI84(URL url) {
            URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection());
            if (uRLConnection == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;
            httpURLConnection.setRequestProperty("User-Agent", jAM6dcNA());
            httpURLConnection.setRequestProperty("Accept-Language", Locale.getDefault().toString());
            httpURLConnection.setChunkedStreamingMode(0);
            return httpURLConnection;
        }

        public final GraphRequest eImdmIyv(AccessToken accessToken, final LNd998w lNd998w) {
            return new GraphRequest(accessToken, "me", null, null, new AAnYcst(lNd998w) { // from class: ui8rywy.XR9Xco
                @Override // com.facebook.GraphRequest.AAnYcst
                public final void eszJ2B0a(IMpOqqn iMpOqqn) {
                    GraphRequest.RFQ3AA8.mK94T(null, iMpOqqn);
                }
            }, null, 32, null);
        }

        public final GraphRequest eTQUrp(AccessToken accessToken, String str, JSONObject jSONObject, AAnYcst aAnYcst) {
            GraphRequest graphRequest = new GraphRequest(accessToken, str, null, PGzD6265.POST, aAnYcst, null, 32, null);
            graphRequest.fk0tr(jSONObject);
            return graphRequest;
        }

        public final void f4bPf(XbU7b xbU7b, Collection collection, Map map) throws JSONException, IOException {
            JSONArray jSONArray = new JSONArray();
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                ((GraphRequest) it2.next()).wtGiK9b(jSONArray, map);
            }
            xbU7b.q1ORKN("batch", jSONArray, collection);
        }

        public final void fk0tr(RkdvoZ rkdvoZ, Gyx10a gyx10a, int i10, URL url, OutputStream outputStream, boolean z10) throws JSONException, IOException {
            XbU7b xbU7b = new XbU7b(outputStream, gyx10a, z10);
            if (i10 != 1) {
                String strMTWLV = mTWLV(rkdvoZ);
                if (strMTWLV.length() == 0) {
                    throw new HicDZW("App ID was not specified at the request or Settings.");
                }
                xbU7b.eszJ2B0a("batch_app_id", strMTWLV);
                HashMap map = new HashMap();
                f4bPf(xbU7b, rkdvoZ, map);
                if (gyx10a != null) {
                    gyx10a.aXYSYCVY("  Attachments:\n");
                }
                ceTXybVl(map, xbU7b);
                return;
            }
            GraphRequest graphRequestMTWLV = rkdvoZ.get(0);
            HashMap map2 = new HashMap();
            for (String key : graphRequestMTWLV.n84TFkA9().keySet()) {
                Object obj = graphRequestMTWLV.n84TFkA9().get(key);
                if (bsO5Vo(obj)) {
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    map2.put(key, new MY3jR(graphRequestMTWLV, obj));
                }
            }
            if (gyx10a != null) {
                gyx10a.aXYSYCVY("  Parameters:\n");
            }
            d3penA(graphRequestMTWLV.n84TFkA9(), xbU7b, graphRequestMTWLV);
            if (gyx10a != null) {
                gyx10a.aXYSYCVY("  Attachments:\n");
            }
            ceTXybVl(map2, xbU7b);
            JSONObject jSONObjectRJCQt16 = graphRequestMTWLV.rJCQt16();
            if (jSONObjectRJCQt16 != null) {
                String path = url.getPath();
                Intrinsics.checkNotNullExpressionValue(path, "url.path");
                jdF33N(jSONObjectRJCQt16, path, xbU7b);
            }
        }

        public final void gA0EO(String str, Object obj, N1vNRFSd n1vNRFSd, boolean z10) {
            Class<?> cls = obj.getClass();
            if (JSONObject.class.isAssignableFrom(cls)) {
                JSONObject jSONObject = (JSONObject) obj;
                if (z10) {
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                        String str2 = String.format("%s[%s]", Arrays.copyOf(new Object[]{str, next}, 2));
                        Intrinsics.checkNotNullExpressionValue(str2, "java.lang.String.format(format, *args)");
                        Object objOpt = jSONObject.opt(next);
                        Intrinsics.checkNotNullExpressionValue(objOpt, "jsonObject.opt(propertyName)");
                        gA0EO(str2, objOpt, n1vNRFSd, z10);
                    }
                    return;
                }
                if (jSONObject.has("id")) {
                    String strOptString = jSONObject.optString("id");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(\"id\")");
                    gA0EO(str, strOptString, n1vNRFSd, z10);
                    return;
                } else if (jSONObject.has("url")) {
                    String strOptString2 = jSONObject.optString("url");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "jsonObject.optString(\"url\")");
                    gA0EO(str, strOptString2, n1vNRFSd, z10);
                    return;
                } else {
                    if (jSONObject.has("fbsdk:create_object")) {
                        String string = jSONObject.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "jsonObject.toString()");
                        gA0EO(str, string, n1vNRFSd, z10);
                        return;
                    }
                    return;
                }
            }
            if (!JSONArray.class.isAssignableFrom(cls)) {
                if (String.class.isAssignableFrom(cls) || Number.class.isAssignableFrom(cls) || Boolean.class.isAssignableFrom(cls)) {
                    n1vNRFSd.eszJ2B0a(str, obj.toString());
                    return;
                }
                if (Date.class.isAssignableFrom(cls)) {
                    String str3 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format((Date) obj);
                    Intrinsics.checkNotNullExpressionValue(str3, "iso8601DateFormat.format(date)");
                    n1vNRFSd.eszJ2B0a(str, str3);
                    return;
                }
                dwu4u.RkdvoZ rkdvoZ = dwu4u.RkdvoZ.eszJ2B0a;
                dwu4u.RkdvoZ.akPTh9t(GraphRequest.yxejkub, "The type of property " + str + " in the graph object is unknown. It won't be sent in the request.");
                return;
            }
            JSONArray jSONArray = (JSONArray) obj;
            int length = jSONArray.length();
            if (length <= 0) {
                return;
            }
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                String str4 = String.format(Locale.ROOT, "%s[%d]", Arrays.copyOf(new Object[]{str, Integer.valueOf(i10)}, 2));
                Intrinsics.checkNotNullExpressionValue(str4, "java.lang.String.format(locale, format, *args)");
                Object objOpt2 = jSONArray.opt(i10);
                Intrinsics.checkNotNullExpressionValue(objOpt2, "jsonArray.opt(i)");
                gA0EO(str4, objOpt2, n1vNRFSd, z10);
                if (i11 >= length) {
                    return;
                } else {
                    i10 = i11;
                }
            }
        }

        public final String jAM6dcNA() {
            if (GraphRequest.rtsRj == null) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("%s.%s", Arrays.copyOf(new Object[]{"FBAndroidSDK", "17.0.2"}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
                GraphRequest.rtsRj = str;
                String strEszJ2B0a = dwu4u.SFMiYa.eszJ2B0a();
                if (!dwu4u.RkdvoZ.bzHsCEa(strEszJ2B0a)) {
                    String str2 = String.format(Locale.ROOT, "%s/%s", Arrays.copyOf(new Object[]{GraphRequest.rtsRj, strEszJ2B0a}, 2));
                    Intrinsics.checkNotNullExpressionValue(str2, "java.lang.String.format(locale, format, *args)");
                    GraphRequest.rtsRj = str2;
                }
            }
            return GraphRequest.rtsRj;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0023  */
        public final void jdF33N(JSONObject jSONObject, String str, N1vNRFSd n1vNRFSd) {
            boolean z10;
            if (n84TFkA9(str)) {
                int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, SFMiYa.COLON, 0, false, 6, (Object) null);
                int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) str, "?", 0, false, 6, (Object) null);
                if (iIndexOf$default <= 3 || (iIndexOf$default2 != -1 && iIndexOf$default >= iIndexOf$default2)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } else {
                z10 = false;
            }
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                Object value = jSONObject.opt(key);
                boolean z11 = z10 && StringsKt.equals(key, "image", true);
                Intrinsics.checkNotNullExpressionValue(key, "key");
                Intrinsics.checkNotNullExpressionValue(value, "value");
                gA0EO(key, value, n1vNRFSd, z11);
            }
        }

        public final String mTWLV(RkdvoZ rkdvoZ) {
            String strSMxPLer = rkdvoZ.sMxPLer();
            if (strSMxPLer != null && !rkdvoZ.isEmpty()) {
                return strSMxPLer;
            }
            Iterator<E> it2 = rkdvoZ.iterator();
            while (it2.hasNext()) {
                AccessToken accessTokenUTIfLNK0 = ((GraphRequest) it2.next()).uTIfLNK0();
                if (accessTokenUTIfLNK0 != null) {
                    return accessTokenUTIfLNK0.getApplicationId();
                }
            }
            String str = GraphRequest.rJCQt16;
            return (str == null || str.length() <= 0) ? O5Z56VT6.uTIfLNK0() : str;
        }

        /* JADX WARN: Code duplicated, block: B:39:0x00fd  */
        /* JADX WARN: Code duplicated, block: B:53:? A[SYNTHETIC] */
        public final void myMyVU(RkdvoZ requests, HttpURLConnection connection) throws Throwable {
            Throwable th2;
            URL url;
            OutputStream qq2TyU2J;
            RkdvoZ rkdvoZ;
            Intrinsics.checkNotNullParameter(requests, "requests");
            Intrinsics.checkNotNullParameter(connection, "connection");
            Gyx10a gyx10a = new Gyx10a(ItX6BnZf.REQUESTS, "Request");
            int size = requests.size();
            boolean zOyaOvpOs = oyaOvpOs(requests);
            OutputStream outputStream = null;
            PGzD6265 pGzD6265OyaOvpOs = size == 1 ? requests.get(0).oyaOvpOs() : null;
            if (pGzD6265OyaOvpOs == null) {
                pGzD6265OyaOvpOs = PGzD6265.POST;
            }
            connection.setRequestMethod(pGzD6265OyaOvpOs.name());
            sgXstV(connection, zOyaOvpOs);
            URL url2 = connection.getURL();
            gyx10a.aXYSYCVY("Request:\n");
            gyx10a.zDWsfFRp("Id", requests.nyeBEo());
            Intrinsics.checkNotNullExpressionValue(url2, "url");
            gyx10a.zDWsfFRp(PassbookAppUtils.TYPE_URL, url2);
            Object requestMethod = connection.getRequestMethod();
            Intrinsics.checkNotNullExpressionValue(requestMethod, "connection.requestMethod");
            gyx10a.zDWsfFRp("Method", requestMethod);
            Object requestProperty = connection.getRequestProperty("User-Agent");
            Intrinsics.checkNotNullExpressionValue(requestProperty, "connection.getRequestProperty(\"User-Agent\")");
            gyx10a.zDWsfFRp("User-Agent", requestProperty);
            Object requestProperty2 = connection.getRequestProperty("Content-Type");
            Intrinsics.checkNotNullExpressionValue(requestProperty2, "connection.getRequestProperty(\"Content-Type\")");
            gyx10a.zDWsfFRp("Content-Type", requestProperty2);
            connection.setConnectTimeout(requests.egsKh());
            connection.setReadTimeout(requests.egsKh());
            if (pGzD6265OyaOvpOs != PGzD6265.POST) {
                gyx10a.ivfTYNl();
                return;
            }
            connection.setDoOutput(true);
            try {
                OutputStream bufferedOutputStream = new BufferedOutputStream(connection.getOutputStream());
                if (zOyaOvpOs) {
                    try {
                        bufferedOutputStream = new GZIPOutputStream(bufferedOutputStream);
                    } catch (Throwable th3) {
                        th2 = th3;
                        outputStream = bufferedOutputStream;
                        if (outputStream == null) {
                            throw th2;
                        }
                        outputStream.close();
                        throw th2;
                    }
                }
                try {
                    if (rtsRj(requests)) {
                        EY5bX eY5bX = new EY5bX(requests.c1pvtY());
                        fk0tr(requests, null, size, url2, eY5bX, zOyaOvpOs);
                        url = url2;
                        OutputStream outputStream2 = bufferedOutputStream;
                        try {
                            qq2TyU2J = new Qq2TyU2J(outputStream2, requests, eY5bX.dUI84(), eY5bX.osx7Pl0E());
                            zOyaOvpOs = zOyaOvpOs;
                            size = size;
                            rkdvoZ = requests;
                        } catch (Throwable th4) {
                            th = th4;
                            outputStream = outputStream2;
                            th2 = th;
                            if (outputStream == null) {
                                throw th2;
                            }
                            outputStream.close();
                            throw th2;
                        }
                    } else {
                        url = url2;
                        qq2TyU2J = bufferedOutputStream;
                        rkdvoZ = requests;
                    }
                    try {
                        fk0tr(rkdvoZ, gyx10a, size, url, qq2TyU2J, zOyaOvpOs);
                        qq2TyU2J.close();
                        gyx10a.ivfTYNl();
                    } catch (Throwable th5) {
                        th = th5;
                        outputStream = qq2TyU2J;
                        th2 = th;
                        if (outputStream == null) {
                            throw th2;
                        }
                        outputStream.close();
                        throw th2;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    outputStream = bufferedOutputStream;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        }

        public final boolean n84TFkA9(String str) {
            Matcher matcher = GraphRequest.jAM6dcNA.matcher(str);
            if (matcher.matches()) {
                str = matcher.group(1);
                Intrinsics.checkNotNullExpressionValue(str, "matcher.group(1)");
            }
            return StringsKt.startsWith$default(str, "me/", false, 2, (Object) null) || StringsKt.startsWith$default(str, "/me/", false, 2, (Object) null);
        }

        public final GraphRequest nyeBEo(AccessToken accessToken, String str, Bundle bundle, AAnYcst aAnYcst) {
            return new GraphRequest(accessToken, str, bundle, PGzD6265.POST, aAnYcst, null, 32, null);
        }

        public final IMpOqqn oZ7qYn(GraphRequest request) {
            Intrinsics.checkNotNullParameter(request, "request");
            List listQLLw0g = qLLw0g(request);
            if (listQLLw0g.size() == 1) {
                return (IMpOqqn) listQLLw0g.get(0);
            }
            throw new HicDZW("invalid state: expected a single response");
        }

        public final boolean oyaOvpOs(RkdvoZ rkdvoZ) {
            Iterator<E> it2 = rkdvoZ.iterator();
            while (it2.hasNext()) {
                GraphRequest graphRequest = (GraphRequest) it2.next();
                Iterator<String> it3 = graphRequest.n84TFkA9().keySet().iterator();
                while (it3.hasNext()) {
                    if (bsO5Vo(graphRequest.n84TFkA9().get(it3.next()))) {
                        return false;
                    }
                }
            }
            return true;
        }

        public final LksRT6 q1ORKN(Collection requests) {
            Intrinsics.checkNotNullParameter(requests, "requests");
            return uTIfLNK0(new RkdvoZ(requests));
        }

        public final List qLLw0g(GraphRequest... requests) {
            Intrinsics.checkNotNullParameter(requests, "requests");
            return rjljd6i(ArraysKt.toList(requests));
        }

        public final String rJCQt16() {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("multipart/form-data; boundary=%s", Arrays.copyOf(new Object[]{GraphRequest.mTWLV}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
            return str;
        }

        public final List rjljd6i(Collection requests) {
            Intrinsics.checkNotNullParameter(requests, "requests");
            return zPJpxWz(new RkdvoZ(requests));
        }

        public final boolean rtsRj(RkdvoZ rkdvoZ) {
            for (RkdvoZ.MY3jR mY3jR : rkdvoZ.eImdmIyv()) {
            }
            Iterator<E> it2 = rkdvoZ.iterator();
            while (it2.hasNext()) {
                ((GraphRequest) it2.next()).yxejkub();
            }
            return false;
        }

        public final boolean sMxPLer(Object obj) {
            return (obj instanceof String) || (obj instanceof Boolean) || (obj instanceof Number) || (obj instanceof Date);
        }

        public final void sgXstV(HttpURLConnection httpURLConnection, boolean z10) {
            if (!z10) {
                httpURLConnection.setRequestProperty("Content-Type", rJCQt16());
            } else {
                httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
            }
        }

        public final LksRT6 uTIfLNK0(RkdvoZ requests) {
            Intrinsics.checkNotNullParameter(requests, "requests");
            dwu4u.IMpOqqn.osx7Pl0E(requests, "requests");
            LksRT6 lksRT6 = new LksRT6(requests);
            lksRT6.executeOnExecutor(O5Z56VT6.rtsRj(), new Void[0]);
            return lksRT6;
        }

        public final LksRT6 uYRSwDm(GraphRequest... requests) {
            Intrinsics.checkNotNullParameter(requests, "requests");
            return q1ORKN(ArraysKt.toList(requests));
        }

        public final HttpURLConnection ydGaB1bU(RkdvoZ requests) throws Throwable {
            Intrinsics.checkNotNullParameter(requests, "requests");
            aNB31q(requests);
            try {
                HttpURLConnection httpURLConnectionDUI84 = null;
                try {
                    httpURLConnectionDUI84 = dUI84(requests.size() == 1 ? new URL(requests.get(0).c1pvtY()) : new URL(Jg4Z0Io9.eLbhX59K()));
                    myMyVU(requests, httpURLConnectionDUI84);
                    return httpURLConnectionDUI84;
                } catch (IOException e10) {
                    dwu4u.RkdvoZ.rJCQt16(httpURLConnectionDUI84);
                    throw new HicDZW("could not construct request body", e10);
                } catch (JSONException e11) {
                    dwu4u.RkdvoZ.rJCQt16(httpURLConnectionDUI84);
                    throw new HicDZW("could not construct request body", e11);
                }
            } catch (MalformedURLException e12) {
                throw new HicDZW("could not construct URL for request", e12);
            }
        }

        public final List yxejkub(HttpURLConnection connection, RkdvoZ requests) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            Intrinsics.checkNotNullParameter(requests, "requests");
            List listOsx7Pl0E = IMpOqqn.rjljd6i.osx7Pl0E(connection, requests);
            dwu4u.RkdvoZ.rJCQt16(connection);
            int size = requests.size();
            if (size == listOsx7Pl0E.size()) {
                z3luKc(requests, listOsx7Pl0E);
                ui8rywy.XbU7b.osx7Pl0E.ivfTYNl().oZ7qYn();
                return listOsx7Pl0E;
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.US, "Received %d responses while expecting %d", Arrays.copyOf(new Object[]{Integer.valueOf(listOsx7Pl0E.size()), Integer.valueOf(size)}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(locale, format, *args)");
            throw new HicDZW(str);
        }

        public final void z3luKc(final RkdvoZ requests, List responses) {
            Intrinsics.checkNotNullParameter(requests, "requests");
            Intrinsics.checkNotNullParameter(responses, "responses");
            int size = requests.size();
            final ArrayList arrayList = new ArrayList();
            if (size > 0) {
                int i10 = 0;
                while (true) {
                    int i11 = i10 + 1;
                    GraphRequest graphRequestMTWLV = requests.get(i10);
                    if (graphRequestMTWLV.yxejkub() != null) {
                        arrayList.add(new Pair(graphRequestMTWLV.yxejkub(), responses.get(i10)));
                    }
                    if (i11 >= size) {
                        break;
                    } else {
                        i10 = i11;
                    }
                }
            }
            if (arrayList.size() > 0) {
                Runnable runnable = new Runnable() { // from class: ui8rywy.H8UuVVi
                    @Override // java.lang.Runnable
                    public final void run() {
                        GraphRequest.RFQ3AA8.egsKh(arrayList, requests);
                    }
                };
                Handler handlerC1pvtY = requests.c1pvtY();
                if ((handlerC1pvtY == null ? null : Boolean.valueOf(handlerC1pvtY.post(runnable))) == null) {
                    runnable.run();
                }
            }
        }

        public final List zPJpxWz(RkdvoZ requests) throws Throwable {
            Exception exc;
            HttpURLConnection httpURLConnectionYdGaB1bU;
            List listYxejkub;
            Intrinsics.checkNotNullParameter(requests, "requests");
            dwu4u.IMpOqqn.osx7Pl0E(requests, "requests");
            HttpURLConnection httpURLConnection = null;
            try {
                httpURLConnectionYdGaB1bU = ydGaB1bU(requests);
                exc = null;
            } catch (Exception e10) {
                exc = e10;
                httpURLConnectionYdGaB1bU = null;
            } catch (Throwable th2) {
                th = th2;
                dwu4u.RkdvoZ.rJCQt16(httpURLConnection);
                throw th;
            }
            try {
                if (httpURLConnectionYdGaB1bU != null) {
                    listYxejkub = yxejkub(httpURLConnectionYdGaB1bU, requests);
                } else {
                    List listEszJ2B0a = IMpOqqn.rjljd6i.eszJ2B0a(requests.wtGiK9b(), null, new HicDZW(exc));
                    z3luKc(requests, listEszJ2B0a);
                    listYxejkub = listEszJ2B0a;
                }
                dwu4u.RkdvoZ.rJCQt16(httpURLConnectionYdGaB1bU);
                return listYxejkub;
            } catch (Throwable th3) {
                th = th3;
                httpURLConnection = httpURLConnectionYdGaB1bU;
                dwu4u.RkdvoZ.rJCQt16(httpURLConnection);
                throw th;
            }
        }

        public RFQ3AA8() {
        }

        public final String wtGiK9b(Object obj) {
            if (obj instanceof String) {
                return (String) obj;
            }
            if ((obj instanceof Boolean) || (obj instanceof Number)) {
                return obj.toString();
            }
            if (!(obj instanceof Date)) {
                throw new IllegalArgumentException(fsCaRAQgJwKsm.zRsCJVjddj);
            }
            String str = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format((Date) obj);
            Intrinsics.checkNotNullExpressionValue(str, "iso8601DateFormat.format(value)");
            return str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class W7Cnq5 implements N1vNRFSd {
        public final /* synthetic */ ArrayList eszJ2B0a;

        public W7Cnq5(ArrayList arrayList) {
            this.eszJ2B0a = arrayList;
        }

        @Override // com.facebook.GraphRequest.N1vNRFSd
        public void eszJ2B0a(String key, String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            ArrayList arrayList = this.eszJ2B0a;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.US, "%s=%s", Arrays.copyOf(new Object[]{key, URLEncoder.encode(value, "UTF-8")}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(locale, format, *args)");
            arrayList.add(str);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements N1vNRFSd {
        public final Gyx10a aXYSYCVY;
        public boolean eLbhX59K;
        public final OutputStream eszJ2B0a;
        public final boolean zDWsfFRp;

        public XbU7b(OutputStream outputStream, Gyx10a gyx10a, boolean z10) {
            Intrinsics.checkNotNullParameter(outputStream, "outputStream");
            this.eszJ2B0a = outputStream;
            this.aXYSYCVY = gyx10a;
            this.eLbhX59K = true;
            this.zDWsfFRp = z10;
        }

        public final RuntimeException aXYSYCVY() {
            return new IllegalArgumentException("value is not a supported type.");
        }

        public final void dUI84(String key, Uri contentUri, String str) throws IOException {
            int iMTWLV;
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(contentUri, "contentUri");
            if (str == null) {
                str = "content/unknown";
            }
            osx7Pl0E(key, key, str);
            if (this.eszJ2B0a instanceof EY5bX) {
                ((EY5bX) this.eszJ2B0a).ivfTYNl(dwu4u.RkdvoZ.c1pvtY(contentUri));
                iMTWLV = 0;
            } else {
                InputStream inputStreamOpenInputStream = O5Z56VT6.q1ORKN().getContentResolver().openInputStream(contentUri);
                dwu4u.RkdvoZ rkdvoZ = dwu4u.RkdvoZ.eszJ2B0a;
                iMTWLV = dwu4u.RkdvoZ.mTWLV(inputStreamOpenInputStream, this.eszJ2B0a);
            }
            rjljd6i("", new Object[0]);
            qLLw0g();
            Gyx10a gyx10a = this.aXYSYCVY;
            if (gyx10a == null) {
                return;
            }
            String strStringPlus = Intrinsics.stringPlus("    ", key);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str2 = String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(iMTWLV)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "java.lang.String.format(locale, format, *args)");
            gyx10a.zDWsfFRp(strStringPlus, str2);
        }

        public final void eLbhX59K(String format, Object... args) throws IOException {
            Intrinsics.checkNotNullParameter(format, "format");
            Intrinsics.checkNotNullParameter(args, "args");
            if (this.zDWsfFRp) {
                OutputStream outputStream = this.eszJ2B0a;
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                Locale locale = Locale.US;
                Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
                String str = String.format(locale, format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(locale, format, *args)");
                String strEncode = URLEncoder.encode(str, "UTF-8");
                Intrinsics.checkNotNullExpressionValue(strEncode, "encode(String.format(Locale.US, format, *args), \"UTF-8\")");
                byte[] bytes = strEncode.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
                outputStream.write(bytes);
                return;
            }
            if (this.eLbhX59K) {
                OutputStream outputStream2 = this.eszJ2B0a;
                Charset charset = Charsets.UTF_8;
                byte[] bytes2 = "--".getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes2, "(this as java.lang.String).getBytes(charset)");
                outputStream2.write(bytes2);
                OutputStream outputStream3 = this.eszJ2B0a;
                String str2 = GraphRequest.mTWLV;
                if (str2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                byte[] bytes3 = str2.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes3, "(this as java.lang.String).getBytes(charset)");
                outputStream3.write(bytes3);
                OutputStream outputStream4 = this.eszJ2B0a;
                byte[] bytes4 = "\r\n".getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes4, "(this as java.lang.String).getBytes(charset)");
                outputStream4.write(bytes4);
                this.eLbhX59K = false;
            }
            OutputStream outputStream5 = this.eszJ2B0a;
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            Object[] objArrCopyOf2 = Arrays.copyOf(args, args.length);
            String str3 = String.format(format, Arrays.copyOf(objArrCopyOf2, objArrCopyOf2.length));
            Intrinsics.checkNotNullExpressionValue(str3, "java.lang.String.format(format, *args)");
            byte[] bytes5 = str3.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes5, "(this as java.lang.String).getBytes(charset)");
            outputStream5.write(bytes5);
        }

        @Override // com.facebook.GraphRequest.N1vNRFSd
        public void eszJ2B0a(String key, String value) throws IOException {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            osx7Pl0E(key, null, null);
            rjljd6i(SDKConstants.Amount_KEY, value);
            qLLw0g();
            Gyx10a gyx10a = this.aXYSYCVY;
            if (gyx10a == null) {
                return;
            }
            gyx10a.zDWsfFRp(Intrinsics.stringPlus("    ", key), value);
        }

        public final void ivfTYNl(String key, byte[] bytes) throws IOException {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            osx7Pl0E(key, key, "content/unknown");
            this.eszJ2B0a.write(bytes);
            rjljd6i("", new Object[0]);
            qLLw0g();
            Gyx10a gyx10a = this.aXYSYCVY;
            if (gyx10a == null) {
                return;
            }
            String strStringPlus = Intrinsics.stringPlus("    ", key);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(bytes.length)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(locale, format, *args)");
            gyx10a.zDWsfFRp(strStringPlus, str);
        }

        public final void oZ7qYn(String key, ParcelFileDescriptor descriptor, String str) throws IOException {
            int iMTWLV;
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            if (str == null) {
                str = "content/unknown";
            }
            osx7Pl0E(key, key, str);
            OutputStream outputStream = this.eszJ2B0a;
            if (outputStream instanceof EY5bX) {
                ((EY5bX) outputStream).ivfTYNl(descriptor.getStatSize());
                iMTWLV = 0;
            } else {
                ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(descriptor);
                dwu4u.RkdvoZ rkdvoZ = dwu4u.RkdvoZ.eszJ2B0a;
                iMTWLV = dwu4u.RkdvoZ.mTWLV(autoCloseInputStream, this.eszJ2B0a);
            }
            rjljd6i("", new Object[0]);
            qLLw0g();
            Gyx10a gyx10a = this.aXYSYCVY;
            if (gyx10a == null) {
                return;
            }
            String strStringPlus = Intrinsics.stringPlus("    ", key);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str2 = String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(iMTWLV)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "java.lang.String.format(locale, format, *args)");
            gyx10a.zDWsfFRp(strStringPlus, str2);
        }

        public final void osx7Pl0E(String str, String str2, String str3) throws IOException {
            if (this.zDWsfFRp) {
                OutputStream outputStream = this.eszJ2B0a;
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str4 = String.format("%s=", Arrays.copyOf(new Object[]{str}, 1));
                Intrinsics.checkNotNullExpressionValue(str4, "java.lang.String.format(format, *args)");
                byte[] bytes = str4.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
                outputStream.write(bytes);
                return;
            }
            eLbhX59K("Content-Disposition: form-data; name=\"%s\"", str);
            if (str2 != null) {
                eLbhX59K("; filename=\"%s\"", str2);
            }
            rjljd6i("", new Object[0]);
            if (str3 != null) {
                rjljd6i("%s: %s", "Content-Type", str3);
            }
            rjljd6i("", new Object[0]);
        }

        public final void q1ORKN(String key, JSONArray requestJsonArray, Collection requests) throws JSONException, IOException {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(requestJsonArray, "requestJsonArray");
            Intrinsics.checkNotNullParameter(requests, "requests");
            Closeable closeable = this.eszJ2B0a;
            if (!(closeable instanceof AfGFIA)) {
                String string = requestJsonArray.toString();
                Intrinsics.checkNotNullExpressionValue(string, "requestJsonArray.toString()");
                eszJ2B0a(key, string);
                return;
            }
            AfGFIA afGFIA = (AfGFIA) closeable;
            osx7Pl0E(key, null, null);
            eLbhX59K("[", new Object[0]);
            Iterator it2 = requests.iterator();
            int i10 = 0;
            while (it2.hasNext()) {
                int i11 = i10 + 1;
                GraphRequest graphRequest = (GraphRequest) it2.next();
                JSONObject jSONObject = requestJsonArray.getJSONObject(i10);
                afGFIA.eszJ2B0a(graphRequest);
                if (i10 > 0) {
                    eLbhX59K(",%s", jSONObject.toString());
                } else {
                    eLbhX59K(SDKConstants.Amount_KEY, jSONObject.toString());
                }
                i10 = i11;
            }
            eLbhX59K("]", new Object[0]);
            Gyx10a gyx10a = this.aXYSYCVY;
            if (gyx10a == null) {
                return;
            }
            String strStringPlus = Intrinsics.stringPlus("    ", key);
            String string2 = requestJsonArray.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "requestJsonArray.toString()");
            gyx10a.zDWsfFRp(strStringPlus, string2);
        }

        public final void qLLw0g() throws IOException {
            if (!this.zDWsfFRp) {
                rjljd6i("--%s", GraphRequest.mTWLV);
                return;
            }
            OutputStream outputStream = this.eszJ2B0a;
            byte[] bytes = "&".getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
            outputStream.write(bytes);
        }

        public final void rjljd6i(String format, Object... args) throws IOException {
            Intrinsics.checkNotNullParameter(format, "format");
            Intrinsics.checkNotNullParameter(args, "args");
            eLbhX59K(format, Arrays.copyOf(args, args.length));
            if (this.zDWsfFRp) {
                return;
            }
            eLbhX59K("\r\n", new Object[0]);
        }

        public final void zDWsfFRp(String key, Bitmap bitmap) throws IOException {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            osx7Pl0E(key, key, "image/png");
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, this.eszJ2B0a);
            rjljd6i("", new Object[0]);
            qLLw0g();
            Gyx10a gyx10a = this.aXYSYCVY;
            if (gyx10a == null) {
                return;
            }
            gyx10a.zDWsfFRp(Intrinsics.stringPlus("    ", key), "<Image>");
        }

        public final void zPJpxWz(String key, Object obj, GraphRequest graphRequest) throws IOException {
            Intrinsics.checkNotNullParameter(key, "key");
            Closeable closeable = this.eszJ2B0a;
            if (closeable instanceof AfGFIA) {
                ((AfGFIA) closeable).eszJ2B0a(graphRequest);
            }
            RFQ3AA8 rfq3aa8 = GraphRequest.uYRSwDm;
            if (rfq3aa8.sMxPLer(obj)) {
                eszJ2B0a(key, rfq3aa8.wtGiK9b(obj));
                return;
            }
            if (obj instanceof Bitmap) {
                zDWsfFRp(key, (Bitmap) obj);
                return;
            }
            if (obj instanceof byte[]) {
                ivfTYNl(key, (byte[]) obj);
                return;
            }
            if (obj instanceof Uri) {
                dUI84(key, (Uri) obj, null);
                return;
            }
            if (obj instanceof ParcelFileDescriptor) {
                oZ7qYn(key, (ParcelFileDescriptor) obj, null);
                return;
            }
            if (!(obj instanceof ParcelableResourceWithMimeType)) {
                throw aXYSYCVY();
            }
            ParcelableResourceWithMimeType parcelableResourceWithMimeType = (ParcelableResourceWithMimeType) obj;
            Parcelable resource = parcelableResourceWithMimeType.getResource();
            String mimeType = parcelableResourceWithMimeType.getMimeType();
            if (resource instanceof ParcelFileDescriptor) {
                oZ7qYn(key, (ParcelFileDescriptor) resource, mimeType);
            } else {
                if (!(resource instanceof Uri)) {
                    throw aXYSYCVY();
                }
                dUI84(key, (Uri) resource, mimeType);
            }
        }
    }

    static {
        char[] charArray = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "(this as java.lang.String).toCharArray()");
        StringBuilder sb2 = new StringBuilder();
        SecureRandom secureRandom = new SecureRandom();
        int iNextInt = secureRandom.nextInt(11) + 30;
        if (iNextInt > 0) {
            int i10 = 0;
            do {
                i10++;
                sb2.append(charArray[secureRandom.nextInt(charArray.length)]);
            } while (i10 < iNextInt);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "buffer.toString()");
        mTWLV = string;
        jAM6dcNA = Pattern.compile("^/?v\\d+\\.\\d+/(.*)");
    }

    public /* synthetic */ GraphRequest(AccessToken accessToken, String str, Bundle bundle, PGzD6265 pGzD6265, AAnYcst aAnYcst, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : accessToken, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : bundle, (i10 & 8) != 0 ? null : pGzD6265, (i10 & 16) != 0 ? null : aAnYcst, (i10 & 32) != 0 ? null : str2);
    }

    public static final void aXYSYCVY(AAnYcst aAnYcst, IMpOqqn response) {
        int length;
        Intrinsics.checkNotNullParameter(response, "response");
        JSONObject jSONObjectELbhX59K = response.eLbhX59K();
        JSONObject jSONObjectOptJSONObject = jSONObjectELbhX59K == null ? null : jSONObjectELbhX59K.optJSONObject("__debug__");
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject == null ? null : jSONObjectOptJSONObject.optJSONArray("messages");
        if (jSONArrayOptJSONArray != null && (length = jSONArrayOptJSONArray.length()) > 0) {
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i10);
                String strOptString = jSONObjectOptJSONObject2 == null ? null : jSONObjectOptJSONObject2.optString("message");
                String strOptString2 = jSONObjectOptJSONObject2 == null ? null : jSONObjectOptJSONObject2.optString("type");
                String strOptString3 = jSONObjectOptJSONObject2 == null ? null : jSONObjectOptJSONObject2.optString("link");
                if (strOptString != null && strOptString2 != null) {
                    ItX6BnZf itX6BnZf = ItX6BnZf.GRAPH_API_DEBUG_INFO;
                    if (Intrinsics.areEqual(strOptString2, "warning")) {
                        itX6BnZf = ItX6BnZf.GRAPH_API_DEBUG_WARNING;
                    }
                    if (!dwu4u.RkdvoZ.bzHsCEa(strOptString3)) {
                        strOptString = ((Object) strOptString) + " Link: " + ((Object) strOptString3);
                    }
                    Gyx10a.MY3jR mY3jR = Gyx10a.ivfTYNl;
                    String TAG = yxejkub;
                    Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                    mY3jR.aXYSYCVY(itX6BnZf, TAG, strOptString);
                }
                if (i11 >= length) {
                    break;
                } else {
                    i10 = i11;
                }
            }
        }
        if (aAnYcst == null) {
            return;
        }
        aAnYcst.eszJ2B0a(response);
    }

    public static final GraphRequest nyeBEo(AccessToken accessToken, String str, JSONObject jSONObject, AAnYcst aAnYcst) {
        return uYRSwDm.eTQUrp(accessToken, str, jSONObject, aAnYcst);
    }

    public final String bsO5Vo() {
        if (this.uTIfLNK0 != null) {
            throw new HicDZW("Can't override URL for a batch request");
        }
        String strEImdmIyv = eImdmIyv(Jg4Z0Io9.eLbhX59K());
        rjljd6i();
        Uri uri = Uri.parse(zPJpxWz(strEImdmIyv, true));
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%s?%s", Arrays.copyOf(new Object[]{uri.getPath(), uri.getQuery()}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
        return str;
    }

    public final String c1pvtY() {
        String strZDWsfFRp;
        String str = this.uTIfLNK0;
        if (str != null) {
            return String.valueOf(str);
        }
        String str2 = this.aXYSYCVY;
        if (this.qLLw0g == PGzD6265.POST && str2 != null && StringsKt.endsWith$default(str2, "/videos", false, 2, (Object) null)) {
            strZDWsfFRp = Jg4Z0Io9.ivfTYNl();
        } else {
            Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
            strZDWsfFRp = Jg4Z0Io9.zDWsfFRp(O5Z56VT6.bsO5Vo());
        }
        String strEImdmIyv = eImdmIyv(strZDWsfFRp);
        rjljd6i();
        return zPJpxWz(strEImdmIyv, false);
    }

    public final void ceTXybVl(Object obj) {
        this.oZ7qYn = obj;
    }

    public final boolean d3penA() {
        String strUYRSwDm = uYRSwDm();
        boolean zContains$default = strUYRSwDm == null ? false : StringsKt.contains$default((CharSequence) strUYRSwDm, (CharSequence) "|", false, 2, (Object) null);
        if (strUYRSwDm == null || !StringsKt.startsWith$default(strUYRSwDm, "IG", false, 2, (Object) null) || zContains$default || !mK94T()) {
            return (eTQUrp() || zContains$default) ? false : true;
        }
        return true;
    }

    public final String eImdmIyv(String str) {
        if (!eTQUrp()) {
            str = Jg4Z0Io9.aXYSYCVY();
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format("%s/%s", Arrays.copyOf(new Object[]{str, rtsRj()}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "java.lang.String.format(format, *args)");
        return str2;
    }

    public final boolean eTQUrp() {
        if (Intrinsics.areEqual(O5Z56VT6.bsO5Vo(), "instagram.com")) {
            return !mK94T();
        }
        return true;
    }

    public final void egsKh(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<set-?>");
        this.dUI84 = bundle;
    }

    public final void fk0tr(JSONObject jSONObject) {
        this.eLbhX59K = jSONObject;
    }

    public final void gA0EO(boolean z10) {
        this.q1ORKN = z10;
    }

    public final String jAM6dcNA() {
        return this.aXYSYCVY;
    }

    public final void jdF33N(final AAnYcst aAnYcst) {
        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
        if (O5Z56VT6.gA0EO(ItX6BnZf.GRAPH_API_DEBUG_INFO) || O5Z56VT6.gA0EO(ItX6BnZf.GRAPH_API_DEBUG_WARNING)) {
            this.zPJpxWz = new AAnYcst() { // from class: ui8rywy.Jg4Z0Io9
                @Override // com.facebook.GraphRequest.AAnYcst
                public final void eszJ2B0a(IMpOqqn iMpOqqn) {
                    GraphRequest.aXYSYCVY(aAnYcst, iMpOqqn);
                }
            };
        } else {
            this.zPJpxWz = aAnYcst;
        }
    }

    public final boolean mK94T() {
        if (this.aXYSYCVY == null) {
            return false;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("^/?");
        sb2.append(O5Z56VT6.uTIfLNK0());
        sb2.append("/?.*");
        return this.q1ORKN || Pattern.matches(sb2.toString(), this.aXYSYCVY) || Pattern.matches("^/?app/?.*", this.aXYSYCVY);
    }

    public final String mTWLV() {
        String strUTIfLNK0 = O5Z56VT6.uTIfLNK0();
        String strRJCQt16 = O5Z56VT6.rJCQt16();
        if (strUTIfLNK0.length() <= 0 || strRJCQt16.length() <= 0) {
            dwu4u.RkdvoZ rkdvoZ = dwu4u.RkdvoZ.eszJ2B0a;
            dwu4u.RkdvoZ.akPTh9t(yxejkub, "Warning: Request without access token missing application ID or client token.");
            return null;
        }
        return strUTIfLNK0 + '|' + strRJCQt16;
    }

    public final Bundle n84TFkA9() {
        return this.dUI84;
    }

    public final PGzD6265 oyaOvpOs() {
        return this.qLLw0g;
    }

    public final LksRT6 q1ORKN() {
        return uYRSwDm.uYRSwDm(this);
    }

    public final IMpOqqn qLLw0g() {
        return uYRSwDm.oZ7qYn(this);
    }

    public final JSONObject rJCQt16() {
        return this.eLbhX59K;
    }

    public final void rjljd6i() {
        Bundle bundle = this.dUI84;
        if (d3penA()) {
            bundle.putString(SFMiYa.ACCESS_TOKEN_EXTRA, mTWLV());
        } else {
            String strUYRSwDm = uYRSwDm();
            if (strUYRSwDm != null) {
                bundle.putString(SFMiYa.ACCESS_TOKEN_EXTRA, strUYRSwDm);
            }
        }
        if (!bundle.containsKey(SFMiYa.ACCESS_TOKEN_EXTRA)) {
            dwu4u.RkdvoZ rkdvoZ = dwu4u.RkdvoZ.eszJ2B0a;
            dwu4u.RkdvoZ.bzHsCEa(O5Z56VT6.rJCQt16());
        }
        bundle.putString("sdk", "android");
        bundle.putString("format", "json");
        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
        if (O5Z56VT6.gA0EO(ItX6BnZf.GRAPH_API_DEBUG_INFO)) {
            bundle.putString("debug", SFMiYa.KEY_SEATS_INFO);
        } else if (O5Z56VT6.gA0EO(ItX6BnZf.GRAPH_API_DEBUG_WARNING)) {
            bundle.putString("debug", "warning");
        }
    }

    public final String rtsRj() {
        if (jAM6dcNA.matcher(this.aXYSYCVY).matches()) {
            return this.aXYSYCVY;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%s/%s", Arrays.copyOf(new Object[]{this.rjljd6i, this.aXYSYCVY}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
        return str;
    }

    public final Object sMxPLer() {
        return this.oZ7qYn;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("{Request: ");
        sb2.append(" accessToken: ");
        Object obj = this.eszJ2B0a;
        if (obj == null) {
            obj = SFMiYa.ORDER_SUMMARY_STATUS_NULL;
        }
        sb2.append(obj);
        sb2.append(", graphPath: ");
        sb2.append(this.aXYSYCVY);
        sb2.append(", graphObject: ");
        sb2.append(this.eLbhX59K);
        sb2.append(", httpMethod: ");
        sb2.append(this.qLLw0g);
        sb2.append(", parameters: ");
        sb2.append(this.dUI84);
        sb2.append("}");
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder()\n        .append(\"{Request: \")\n        .append(\" accessToken: \")\n        .append(if (accessToken == null) \"null\" else accessToken)\n        .append(\", graphPath: \")\n        .append(graphPath)\n        .append(\", graphObject: \")\n        .append(graphObject)\n        .append(\", httpMethod: \")\n        .append(httpMethod)\n        .append(\", parameters: \")\n        .append(parameters)\n        .append(\"}\")\n        .toString()");
        return string;
    }

    public final AccessToken uTIfLNK0() {
        return this.eszJ2B0a;
    }

    public final String uYRSwDm() {
        AccessToken accessToken = this.eszJ2B0a;
        if (accessToken != null) {
            if (!this.dUI84.containsKey(SFMiYa.ACCESS_TOKEN_EXTRA)) {
                String token = accessToken.getToken();
                Gyx10a.ivfTYNl.zDWsfFRp(token);
                return token;
            }
        } else if (!this.dUI84.containsKey(SFMiYa.ACCESS_TOKEN_EXTRA)) {
            return mTWLV();
        }
        return this.dUI84.getString(SFMiYa.ACCESS_TOKEN_EXTRA);
    }

    public final void wtGiK9b(JSONArray jSONArray, Map map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String str = this.zDWsfFRp;
        if (str != null) {
            jSONObject.put("name", str);
            jSONObject.put("omit_response_on_success", this.osx7Pl0E);
        }
        String str2 = this.ivfTYNl;
        if (str2 != null) {
            jSONObject.put("depends_on", str2);
        }
        String strBsO5Vo = bsO5Vo();
        jSONObject.put("relative_url", strBsO5Vo);
        jSONObject.put("method", this.qLLw0g);
        AccessToken accessToken = this.eszJ2B0a;
        if (accessToken != null) {
            Gyx10a.ivfTYNl.zDWsfFRp(accessToken.getToken());
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it2 = this.dUI84.keySet().iterator();
        while (it2.hasNext()) {
            Object obj = this.dUI84.get(it2.next());
            if (uYRSwDm.bsO5Vo(obj)) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str3 = String.format(Locale.ROOT, "%s%d", Arrays.copyOf(new Object[]{"file", Integer.valueOf(map.size())}, 2));
                Intrinsics.checkNotNullExpressionValue(str3, "java.lang.String.format(locale, format, *args)");
                arrayList.add(str3);
                map.put(str3, new MY3jR(this, obj));
            }
        }
        if (!arrayList.isEmpty()) {
            jSONObject.put("attached_files", TextUtils.join(",", arrayList));
        }
        JSONObject jSONObject2 = this.eLbhX59K;
        if (jSONObject2 != null) {
            ArrayList arrayList2 = new ArrayList();
            uYRSwDm.jdF33N(jSONObject2, strBsO5Vo, new W7Cnq5(arrayList2));
            jSONObject.put(ScanNPayPaymentsConstants.BODY, TextUtils.join("&", arrayList2));
        }
        jSONArray.put(jSONObject);
    }

    public final AAnYcst yxejkub() {
        return this.zPJpxWz;
    }

    public final void z3luKc(PGzD6265 pGzD6265) {
        if (this.uTIfLNK0 != null && pGzD6265 != PGzD6265.GET) {
            throw new HicDZW("Can't change HTTP method on request with overridden URL.");
        }
        if (pGzD6265 == null) {
            pGzD6265 = PGzD6265.GET;
        }
        this.qLLw0g = pGzD6265;
    }

    public final String zPJpxWz(String str, boolean z10) {
        if (!z10 && this.qLLw0g == PGzD6265.POST) {
            return str;
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        for (String str2 : this.dUI84.keySet()) {
            Object obj = this.dUI84.get(str2);
            if (obj == null) {
                obj = "";
            }
            RFQ3AA8 rfq3aa8 = uYRSwDm;
            if (rfq3aa8.sMxPLer(obj)) {
                builderBuildUpon.appendQueryParameter(str2, rfq3aa8.wtGiK9b(obj).toString());
            } else if (this.qLLw0g != PGzD6265.GET) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str3 = String.format(Locale.US, "Unsupported parameter type for GET request: %s", Arrays.copyOf(new Object[]{obj.getClass().getSimpleName()}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "java.lang.String.format(locale, format, *args)");
                throw new IllegalArgumentException(str3);
            }
        }
        String string = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string, "uriBuilder.toString()");
        return string;
    }

    public GraphRequest(AccessToken accessToken, String str, Bundle bundle, PGzD6265 pGzD6265, AAnYcst aAnYcst, String str2) {
        this.osx7Pl0E = true;
        this.eszJ2B0a = accessToken;
        this.aXYSYCVY = str;
        this.rjljd6i = str2;
        jdF33N(aAnYcst);
        z3luKc(pGzD6265);
        if (bundle != null) {
            this.dUI84 = new Bundle(bundle);
        } else {
            this.dUI84 = new Bundle();
        }
        if (this.rjljd6i == null) {
            this.rjljd6i = O5Z56VT6.n84TFkA9();
        }
    }
}
