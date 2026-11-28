package mf6yt;

import a3q01h.VVpVRy;
import a3q01h.W7Cnq5;
import a3q01h.XbU7b;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.appsflyer.AdRevenueScheme;
import hd07qwtb.GU39Hcg;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import osy4tr7p.AXWzg4r;
import osy4tr7p.Gyx10a;
import osy4tr7p.H8UuVVi;
import osy4tr7p.Jg4Z0Io9;
import osy4tr7p.JmXmcSi;
import osy4tr7p.NUIvmoc;
import osy4tr7p.O5Z56VT6;
import osy4tr7p.SFMiYa;
import osy4tr7p.U080F;
import osy4tr7p.VI3TfJlk;
import osy4tr7p.XR9Xco;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w implements VVpVRy {
    public final ConnectivityManager aXYSYCVY;
    public final int dUI84;
    public final Context eLbhX59K;
    public final I.MY3jR eszJ2B0a;
    public final ksex6.MY3jR ivfTYNl;
    public final ksex6.MY3jR osx7Pl0E;
    public final URL zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final URL aXYSYCVY;
        public final long eLbhX59K;
        public final int eszJ2B0a;

        public AAnYcst(int i10, URL url, long j10) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = url;
            this.eLbhX59K = j10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final SFMiYa aXYSYCVY;
        public final String eLbhX59K;
        public final URL eszJ2B0a;

        public MY3jR(URL url, SFMiYa sFMiYa, String str) {
            this.eszJ2B0a = url;
            this.aXYSYCVY = sFMiYa;
            this.eLbhX59K = str;
        }

        public MY3jR eszJ2B0a(URL url) {
            return new MY3jR(url, this.aXYSYCVY, this.eLbhX59K);
        }
    }

    public LNd998w(Context context, ksex6.MY3jR mY3jR, ksex6.MY3jR mY3jR2, int i10) {
        this.eszJ2B0a = SFMiYa.aXYSYCVY();
        this.eLbhX59K = context;
        this.aXYSYCVY = (ConnectivityManager) context.getSystemService("connectivity");
        this.zDWsfFRp = uYRSwDm(mf6yt.MY3jR.eLbhX59K);
        this.ivfTYNl = mY3jR2;
        this.osx7Pl0E = mY3jR;
        this.dUI84 = i10;
    }

    public static int dUI84(NetworkInfo networkInfo) {
        if (networkInfo == null) {
            return XR9Xco.AAnYcst.UNKNOWN_MOBILE_SUBTYPE.getValue();
        }
        int subtype = networkInfo.getSubtype();
        if (subtype == -1) {
            return XR9Xco.AAnYcst.COMBINED.getValue();
        }
        if (XR9Xco.AAnYcst.forNumber(subtype) != null) {
            return subtype;
        }
        return 0;
    }

    public static int oZ7qYn(NetworkInfo networkInfo) {
        return networkInfo == null ? XR9Xco.RFQ3AA8.NONE.getValue() : networkInfo.getType();
    }

    public static String osx7Pl0E(Context context) {
        String simOperator = qLLw0g(context).getSimOperator();
        return simOperator != null ? simOperator : "";
    }

    public static long q1ORKN() {
        Calendar.getInstance();
        return TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
    }

    public static TelephonyManager qLLw0g(Context context) {
        return (TelephonyManager) context.getSystemService(HicDZW.KEY_PHONE);
    }

    public static int rjljd6i(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e10) {
            ofx4z1.MY3jR.zDWsfFRp("CctTransportBackend", "Unable to find version code for package", e10);
            return -1;
        }
    }

    public static InputStream uTIfLNK0(InputStream inputStream, String str) {
        return "gzip".equals(str) ? new GZIPInputStream(inputStream) : inputStream;
    }

    public static URL uYRSwDm(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e10) {
            throw new IllegalArgumentException("Invalid url: " + str, e10);
        }
    }

    public static /* synthetic */ MY3jR zDWsfFRp(MY3jR mY3jR, AAnYcst aAnYcst) {
        URL url = aAnYcst.aXYSYCVY;
        if (url == null) {
            return null;
        }
        ofx4z1.MY3jR.aXYSYCVY("CctTransportBackend", "Following redirect to: %s", url);
        return mY3jR.eszJ2B0a(aAnYcst.aXYSYCVY);
    }

    @Override // a3q01h.VVpVRy
    public hd07qwtb.HicDZW aXYSYCVY(hd07qwtb.HicDZW hicDZW) {
        NetworkInfo activeNetworkInfo = this.aXYSYCVY.getActiveNetworkInfo();
        return hicDZW.mTWLV().eszJ2B0a("sdk-version", Build.VERSION.SDK_INT).eLbhX59K("model", Build.MODEL).eLbhX59K("hardware", Build.HARDWARE).eLbhX59K(p497q7.SFMiYa.COUNTLY_KEY_DEVICE, Build.DEVICE).eLbhX59K("product", Build.PRODUCT).eLbhX59K("os-uild", Build.ID).eLbhX59K(p497q7.SFMiYa.KEY_MANUFACTURER, Build.MANUFACTURER).eLbhX59K("fingerprint", Build.FINGERPRINT).aXYSYCVY("tz-offset", q1ORKN()).eszJ2B0a("net-type", oZ7qYn(activeNetworkInfo)).eszJ2B0a("mobile-subtype", dUI84(activeNetworkInfo)).eLbhX59K(AdRevenueScheme.COUNTRY, Locale.getDefault().getCountry()).eLbhX59K("locale", Locale.getDefault().getLanguage()).eLbhX59K("mcc_mnc", osx7Pl0E(this.eLbhX59K)).eLbhX59K("application_build", Integer.toString(rjljd6i(this.eLbhX59K))).zDWsfFRp();
    }

    @Override // a3q01h.VVpVRy
    public W7Cnq5 eszJ2B0a(XbU7b xbU7b) {
        SFMiYa sFMiYaZPJpxWz = zPJpxWz(xbU7b);
        URL urlUYRSwDm = this.zDWsfFRp;
        String strZDWsfFRp = null;
        if (xbU7b.eLbhX59K() != null) {
            try {
                mf6yt.MY3jR mY3jRELbhX59K = mf6yt.MY3jR.eLbhX59K(xbU7b.eLbhX59K());
                strZDWsfFRp = mY3jRELbhX59K.zDWsfFRp() != null ? mY3jRELbhX59K.zDWsfFRp() : null;
                if (mY3jRELbhX59K.ivfTYNl() != null) {
                    urlUYRSwDm = uYRSwDm(mY3jRELbhX59K.ivfTYNl());
                }
            } catch (IllegalArgumentException unused) {
                return W7Cnq5.eszJ2B0a();
            }
        }
        try {
            AAnYcst aAnYcst = (AAnYcst) g96z1.AAnYcst.eszJ2B0a(5, new MY3jR(urlUYRSwDm, sFMiYaZPJpxWz, strZDWsfFRp), new g96z1.MY3jR() { // from class: mf6yt.AAnYcst
                @Override // g96z1.MY3jR
                public final Object apply(Object obj) {
                    return this.eszJ2B0a.ivfTYNl((LNd998w.MY3jR) obj);
                }
            }, new g96z1.RFQ3AA8() { // from class: mf6yt.RFQ3AA8
                @Override // g96z1.RFQ3AA8
                public final Object eszJ2B0a(Object obj, Object obj2) {
                    return LNd998w.zDWsfFRp((LNd998w.MY3jR) obj, (LNd998w.AAnYcst) obj2);
                }
            });
            int i10 = aAnYcst.eszJ2B0a;
            if (i10 == 200) {
                return W7Cnq5.ivfTYNl(aAnYcst.eLbhX59K);
            }
            if (i10 < 500 && i10 != 404) {
                return i10 == 400 ? W7Cnq5.zDWsfFRp() : W7Cnq5.eszJ2B0a();
            }
            return W7Cnq5.osx7Pl0E();
        } catch (IOException e10) {
            ofx4z1.MY3jR.zDWsfFRp("CctTransportBackend", "Could not make request to the backend", e10);
            return W7Cnq5.osx7Pl0E();
        }
    }

    public final AAnYcst ivfTYNl(MY3jR mY3jR) throws IOException {
        ofx4z1.MY3jR.osx7Pl0E("CctTransportBackend", "Making request to: %s", mY3jR.eszJ2B0a);
        HttpURLConnection httpURLConnection = (HttpURLConnection) mY3jR.eszJ2B0a.openConnection();
        httpURLConnection.setConnectTimeout(SDKConstants.DEFAULT_TIMEOUT);
        httpURLConnection.setReadTimeout(this.dUI84);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", String.format("datatransport/%s android/", "3.3.0"));
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = mY3jR.eLbhX59K;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    this.eszJ2B0a.eszJ2B0a(mY3jR.aXYSYCVY, new BufferedWriter(new OutputStreamWriter(gZIPOutputStream)));
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    ofx4z1.MY3jR.osx7Pl0E("CctTransportBackend", "Status Code: %d", Integer.valueOf(responseCode));
                    ofx4z1.MY3jR.aXYSYCVY("CctTransportBackend", "Content-Type: %s", httpURLConnection.getHeaderField("Content-Type"));
                    ofx4z1.MY3jR.aXYSYCVY("CctTransportBackend", "Content-Encoding: %s", httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new AAnYcst(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new AAnYcst(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream inputStreamUTIfLNK0 = uTIfLNK0(inputStream, httpURLConnection.getHeaderField("Content-Encoding"));
                        try {
                            AAnYcst aAnYcst = new AAnYcst(responseCode, null, Jg4Z0Io9.aXYSYCVY(new BufferedReader(new InputStreamReader(inputStreamUTIfLNK0))).eLbhX59K());
                            if (inputStreamUTIfLNK0 != null) {
                                inputStreamUTIfLNK0.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return aAnYcst;
                        } catch (Throwable th2) {
                            if (inputStreamUTIfLNK0 != null) {
                                try {
                                    inputStreamUTIfLNK0.close();
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                }
                            }
                            throw th2;
                        }
                    } catch (Throwable th4) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th5) {
                                th4.addSuppressed(th5);
                            }
                        }
                        throw th4;
                    }
                } catch (Throwable th6) {
                    try {
                        gZIPOutputStream.close();
                    } catch (Throwable th7) {
                        th6.addSuppressed(th7);
                    }
                    throw th6;
                }
            } catch (Throwable th8) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th9) {
                        th8.addSuppressed(th9);
                    }
                }
                throw th8;
            }
        } catch (I.RFQ3AA8 e10) {
            e = e10;
            ofx4z1.MY3jR.zDWsfFRp("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new AAnYcst(400, null, 0L);
        } catch (ConnectException e11) {
            e = e11;
            ofx4z1.MY3jR.zDWsfFRp("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new AAnYcst(500, null, 0L);
        } catch (UnknownHostException e12) {
            e = e12;
            ofx4z1.MY3jR.zDWsfFRp("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new AAnYcst(500, null, 0L);
        } catch (IOException e13) {
            e = e13;
            ofx4z1.MY3jR.zDWsfFRp("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new AAnYcst(400, null, 0L);
        }
    }

    public final SFMiYa zPJpxWz(XbU7b xbU7b) {
        AXWzg4r.MY3jR mY3jRQ1ORKN;
        HashMap map = new HashMap();
        for (hd07qwtb.HicDZW hicDZW : xbU7b.aXYSYCVY()) {
            String strUYRSwDm = hicDZW.uYRSwDm();
            if (map.containsKey(strUYRSwDm)) {
                ((List) map.get(strUYRSwDm)).add(hicDZW);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(hicDZW);
                map.put(strUYRSwDm, arrayList);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            hd07qwtb.HicDZW hicDZW2 = (hd07qwtb.HicDZW) ((List) entry.getValue()).get(0);
            JmXmcSi.MY3jR mY3jRAXYSYCVY = JmXmcSi.eszJ2B0a().osx7Pl0E(H8UuVVi.DEFAULT).dUI84(this.osx7Pl0E.eszJ2B0a()).oZ7qYn(this.ivfTYNl.eszJ2B0a()).aXYSYCVY(U080F.eszJ2B0a().eLbhX59K(U080F.AAnYcst.ANDROID_FIREBASE).aXYSYCVY(osy4tr7p.MY3jR.eszJ2B0a().uTIfLNK0(Integer.valueOf(hicDZW2.rjljd6i("sdk-version"))).zPJpxWz(hicDZW2.aXYSYCVY("model")).osx7Pl0E(hicDZW2.aXYSYCVY("hardware")).zDWsfFRp(hicDZW2.aXYSYCVY(p497q7.SFMiYa.COUNTLY_KEY_DEVICE)).q1ORKN(hicDZW2.aXYSYCVY("product")).qLLw0g(hicDZW2.aXYSYCVY("os-uild")).oZ7qYn(hicDZW2.aXYSYCVY(p497q7.SFMiYa.KEY_MANUFACTURER)).ivfTYNl(hicDZW2.aXYSYCVY("fingerprint")).eLbhX59K(hicDZW2.aXYSYCVY(AdRevenueScheme.COUNTRY)).dUI84(hicDZW2.aXYSYCVY("locale")).rjljd6i(hicDZW2.aXYSYCVY("mcc_mnc")).aXYSYCVY(hicDZW2.aXYSYCVY("application_build")).eszJ2B0a()).eszJ2B0a());
            try {
                mY3jRAXYSYCVY.rjljd6i(Integer.parseInt((String) entry.getKey()));
            } catch (NumberFormatException unused) {
                mY3jRAXYSYCVY.zPJpxWz((String) entry.getKey());
            }
            ArrayList arrayList3 = new ArrayList();
            for (hd07qwtb.HicDZW hicDZW3 : (List) entry.getValue()) {
                GU39Hcg gU39HcgIvfTYNl = hicDZW3.ivfTYNl();
                qszy7qz.RFQ3AA8 rfq3aa8AXYSYCVY = gU39HcgIvfTYNl.aXYSYCVY();
                if (rfq3aa8AXYSYCVY.equals(qszy7qz.RFQ3AA8.aXYSYCVY("proto"))) {
                    mY3jRQ1ORKN = AXWzg4r.q1ORKN(gU39HcgIvfTYNl.eszJ2B0a());
                } else if (rfq3aa8AXYSYCVY.equals(qszy7qz.RFQ3AA8.aXYSYCVY("json"))) {
                    mY3jRQ1ORKN = AXWzg4r.qLLw0g(new String(gU39HcgIvfTYNl.eszJ2B0a(), Charset.forName("UTF-8")));
                } else {
                    ofx4z1.MY3jR.dUI84("CctTransportBackend", "Received event of unsupported encoding %s. Skipping...", rfq3aa8AXYSYCVY);
                }
                mY3jRQ1ORKN.zDWsfFRp(hicDZW3.osx7Pl0E()).ivfTYNl(hicDZW3.yxejkub()).zPJpxWz(hicDZW3.zPJpxWz("tz-offset")).dUI84(XR9Xco.eszJ2B0a().eLbhX59K(XR9Xco.RFQ3AA8.forNumber(hicDZW3.rjljd6i("net-type"))).aXYSYCVY(XR9Xco.AAnYcst.forNumber(hicDZW3.rjljd6i("mobile-subtype"))).eszJ2B0a());
                if (hicDZW3.zDWsfFRp() != null) {
                    mY3jRQ1ORKN.eLbhX59K(hicDZW3.zDWsfFRp());
                }
                if (hicDZW3.q1ORKN() != null) {
                    mY3jRQ1ORKN.aXYSYCVY(VI3TfJlk.eszJ2B0a().aXYSYCVY(O5Z56VT6.eszJ2B0a().aXYSYCVY(NUIvmoc.eszJ2B0a().aXYSYCVY(hicDZW3.q1ORKN()).eszJ2B0a()).eszJ2B0a()).eLbhX59K(VI3TfJlk.AAnYcst.EVENT_OVERRIDE).eszJ2B0a());
                }
                if (hicDZW3.dUI84() != null || hicDZW3.oZ7qYn() != null) {
                    Gyx10a.MY3jR mY3jREszJ2B0a = Gyx10a.eszJ2B0a();
                    if (hicDZW3.dUI84() != null) {
                        mY3jREszJ2B0a.aXYSYCVY(hicDZW3.dUI84());
                    }
                    if (hicDZW3.oZ7qYn() != null) {
                        mY3jREszJ2B0a.eLbhX59K(hicDZW3.oZ7qYn());
                    }
                    mY3jRQ1ORKN.osx7Pl0E(mY3jREszJ2B0a.eszJ2B0a());
                }
                arrayList3.add(mY3jRQ1ORKN.eszJ2B0a());
            }
            mY3jRAXYSYCVY.eLbhX59K(arrayList3);
            arrayList2.add(mY3jRAXYSYCVY.eszJ2B0a());
        }
        return SFMiYa.eszJ2B0a(arrayList2);
    }

    public LNd998w(Context context, ksex6.MY3jR mY3jR, ksex6.MY3jR mY3jR2) {
        this(context, mY3jR, mY3jR2, 130000);
    }
}
