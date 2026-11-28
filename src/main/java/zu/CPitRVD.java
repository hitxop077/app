package zu;

import Z9.C5n1dZn;
import Z9.Ic4QO;
import Z9.KeEzd6Yp;
import Z9.Ncz6mJ;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.util.Base64;
import com.android.volley.NetworkResponse;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.BaseHttpStack;
import com.android.volley.toolbox.Volley;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import klo.yui.bnm.NativeInteractor;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.CommonRequest;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.RefreshToken;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.AppProtecttInteractorContract;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class CPitRVD {
    public static RequestQueue aXYSYCVY;
    public static String eLbhX59K;
    public static final CPitRVD eszJ2B0a = new CPitRVD();
    public static boolean zDWsfFRp;

    public static final void aXYSYCVY(int i10, RefreshToken refreshToken) {
        NativeInteractor.INSTANCE.setGetNetworkAddress(refreshToken.getNetworkAddress());
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        long serverCurrentTimestamp = refreshToken.getServerCurrentTimestamp();
        N5ObrQe.m4aa5ctU = serverCurrentTimestamp;
        if (i10 != 41 || serverCurrentTimestamp == 0) {
            return;
        }
        Ic4QO ic4QO = N5ObrQe.b21f;
        Intrinsics.checkNotNull(ic4QO);
        ic4QO.getClass();
        Rule ruleObject = Ic4QO.gA0EO(41);
        if (ruleObject != null) {
            Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
            Context context = NVYHbAY.yDLVZ();
            Intrinsics.checkNotNullParameter(ruleObject, "ruleObject");
            Intrinsics.checkNotNullParameter(context, "context");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new C5n1dZn(ruleObject, null), 2, null);
        }
    }

    public static void dUI84(String str) {
        String str2 = eLbhX59K;
        Intrinsics.checkNotNull(str2);
        if (!StringsKt.contains$default((CharSequence) str2, (CharSequence) "handshake", false, 2, (Object) null)) {
            String str3 = eLbhX59K;
            Intrinsics.checkNotNull(str3);
            if (!StringsKt.contains$default((CharSequence) str3, (CharSequence) FtzTzIH2.eszJ2B0a, false, 2, (Object) null)) {
                String str4 = eLbhX59K;
                Intrinsics.checkNotNull(str4);
                if (!StringsKt.contains$default((CharSequence) str4, (CharSequence) "doAffirmation", false, 2, (Object) null)) {
                    LogUtil.INSTANCE.getClass();
                    return;
                }
            }
        }
        LogUtil.INSTANCE.getClass();
        if (!Boolean.parseBoolean(vu.U080F.aXYSYCVY(Boolean.FALSE, "app_protectt_handshake").toString())) {
            AL02fFI aL02fFI = N5ObrQe.hVQe;
            if (aL02fFI != null) {
                aL02fFI.eszJ2B0a();
                return;
            }
            return;
        }
        AL02fFI aL02fFI2 = N5ObrQe.hVQe;
        if (aL02fFI2 != null) {
            aL02fFI2.zDWsfFRp(NativeInteractor.INSTANCE.getGetpublickey(), str + "|" + eLbhX59K);
        }
    }

    public static void eLbhX59K(int i10, String str, String str2) {
        try {
            Ic4QO ic4QO = N5ObrQe.b21f;
            Intrinsics.checkNotNull(ic4QO);
            ic4QO.getClass();
            Rule rule = Ic4QO.gA0EO(i10);
            if (rule != null) {
                Z9.ANa7XE aNa7XE = Z9.ANa7XE.eszJ2B0a;
                String resultInfo = str + "|" + (Z9.ANa7XE.eS7gMnr(NVYHbAY.yDLVZ()) + "|" + Z9.ANa7XE.dUI84(NVYHbAY.yDLVZ())) + "|" + str2;
                LogUtil.INSTANCE.getClass();
                Intrinsics.checkNotNullParameter(rule, "rule");
                Intrinsics.checkNotNullParameter(resultInfo, "resultInfo");
                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new V9.LzHtV(rule, resultInfo, null), 2, null);
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "NetworkCallSingleton", e10.toString(), null, 4, null);
        }
    }

    public static void eszJ2B0a() {
        try {
            CommonRequest commonRequest = new CommonRequest();
            commonRequest.setJwtRequest(MkXy0K3.eLbhX59K != null ? MkXy0K3.eLbhX59K() : null);
            Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
            final int i10 = 41;
            Jg4Z0Io9.rjljd6i(commonRequest, new Response.Listener() { // from class: zu.VaiTyLF
                @Override // com.android.volley.Response.Listener
                public final void onResponse(Object obj) {
                    CPitRVD.aXYSYCVY(i10, (RefreshToken) obj);
                }
            }, new Response.ErrorListener() { // from class: zu.ROakya
                @Override // com.android.volley.Response.ErrorListener
                public final void onErrorResponse(VolleyError volleyError) {
                    CPitRVD.osx7Pl0E(volleyError);
                }
            });
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            e10.toString();
            logUtil.getClass();
        }
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [T, javax.net.ssl.SSLSocketFactory] */
    public static RequestQueue jAM6dcNA(Context context) {
        try {
            TrustManager[] trustManagerArr = {new HicDZW(context)};
            SSLContext sSLContext = SSLContext.getInstance("TLSV1.2");
            sSLContext.init(null, trustManagerArr, null);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = sSLContext.getSocketFactory();
            return Volley.newRequestQueue(context, (BaseHttpStack) new IGmZk(objectRef, context));
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("NetworkCallSingleton", "getPinnedRequestQueue" + e10, e10);
            return null;
        }
    }

    public static boolean mTWLV(X509Certificate[] x509CertificateArr, List list) throws NoSuchAlgorithmException {
        String str;
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        int length = x509CertificateArr.length;
        int i10 = 0;
        while (true) {
            boolean z10 = true;
            if (i10 >= length) {
                return true;
            }
            X509Certificate x509Certificate = x509CertificateArr[i10];
            N5ObrQe.bjuYH = true;
            String strEncodeToString = Base64.encodeToString(messageDigest.digest(x509Certificate.getPublicKey().getEncoded()), 2);
            LogUtil.INSTANCE.getClass();
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it2 = list.iterator();
                do {
                    if (!it2.hasNext()) {
                        z10 = false;
                        break;
                    }
                    str = (String) it2.next();
                    Intrinsics.checkNotNull(strEncodeToString);
                } while (!StringsKt.contains$default((CharSequence) str, (CharSequence) strEncodeToString, false, 2, (Object) null));
            } else {
                z10 = false;
                break;
            }
            if (!z10) {
                LogUtil.INSTANCE.getClass();
            }
            if (!z10) {
                return false;
            }
            i10++;
        }
    }

    public static void oZ7qYn(BgOcqi authListener) {
        Intrinsics.checkNotNullParameter(authListener, "authListener");
        Intrinsics.checkNotNullParameter("ID2", "from");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new CWlPQz9u(1003, "ID2", authListener, null), 2, null);
    }

    public static final void osx7Pl0E(VolleyError volleyError) {
        LogUtil.error$default(LogUtil.INSTANCE, "NetworkCallSingleton", volleyError.toString(), null, 4, null);
    }

    public static final boolean q1ORKN(Context context) {
        NetworkCapabilities networkCapabilities;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        Network activeNetwork = connectivityManager != null ? connectivityManager.getActiveNetwork() : null;
        return activeNetwork != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) != null && networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16);
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [T, javax.net.ssl.SSLSocketFactory] */
    public static RequestQueue rJCQt16(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            TrustManager[] trustManagerArr = {new VVpVRy()};
            SSLContext sSLContext = SSLContext.getInstance("TLSV1.2");
            sSLContext.init(null, trustManagerArr, null);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = sSLContext.getSocketFactory();
            return Volley.newRequestQueue(context, (BaseHttpStack) new IMpOqqn(objectRef));
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("NetworkCallSingleton", "GetPinnedRequestQueue" + e10, e10);
            return null;
        }
    }

    public static void rjljd6i(BgOcqi bgOcqi, VolleyError volleyError) {
        NetworkResponse networkResponse;
        if (volleyError != null) {
            try {
                networkResponse = volleyError.networkResponse;
            } catch (Exception e10) {
                LogUtil.error$default(LogUtil.INSTANCE, "NetworkCallSingleton", e10.toString(), null, 4, null);
                return;
            }
        } else {
            networkResponse = null;
        }
        Intrinsics.checkNotNull(networkResponse);
        if (networkResponse.statusCode == 401) {
            bgOcqi.aXYSYCVY(401, "fromToken:-" + volleyError);
        }
    }

    public static /* synthetic */ boolean uTIfLNK0(CPitRVD cPitRVD, X509Certificate[] x509CertificateArr, String str, List list, int i10) {
        if ((i10 & 2) != 0) {
            str = "";
        }
        if ((i10 & 4) != 0) {
            list = CollectionsKt.emptyList();
        }
        boolean z10 = (i10 & 8) != 0;
        cPitRVD.getClass();
        return yxejkub(x509CertificateArr, str, list, z10);
    }

    public static boolean uYRSwDm(X509Certificate[] x509CertificateArr, String str) {
        List listSplit$default = StringsKt.contains$default((CharSequence) str, (CharSequence) "#", false, 2, (Object) null) ? StringsKt.split$default((CharSequence) str, new String[]{"#"}, false, 0, 6, (Object) null) : CollectionsKt.listOf(str);
        for (X509Certificate x509Certificate : x509CertificateArr) {
            N5ObrQe.bjuYH = true;
            String lowerCase = x509Certificate.getPublicKey().toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!(listSplit$default instanceof Collection) || !listSplit$default.isEmpty()) {
                Iterator it2 = listSplit$default.iterator();
                while (it2.hasNext()) {
                    String lowerCase2 = ((String) it2.next()).toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) lowerCase2, false, 2, (Object) null)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean yxejkub(X509Certificate[] x509CertificateArr, String str, List list, boolean z10) {
        try {
            LogUtil.INSTANCE.getClass();
            return z10 ? uYRSwDm(x509CertificateArr, str) : mTWLV(x509CertificateArr, list);
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("NetworkCallSingleton", e10.toString(), e10);
            return true;
        }
    }

    public static void zDWsfFRp(Context context, String info) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(info, "info");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new SFMiYa(context, info, null), 2, null);
    }

    public static final void zPJpxWz(boolean z10) {
        try {
            AppProtecttInteractorContract.PlayIntegrity playIntegrity = AL02fFI.eLbhX59K;
            if (playIntegrity != null) {
                playIntegrity.forceRetry(z10);
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "NetworkCallSingleton", e10.toString(), null, 4, null);
        }
    }

    public final void ivfTYNl(Context context, X509Certificate[] x509CertificateArr) {
        KeEzd6Yp.yxejkub = x509CertificateArr;
        if (!N5ObrQe.k5fMb4) {
            if (Intrinsics.areEqual(KeEzd6Yp.oZ7qYn, Boolean.FALSE)) {
                LogUtil.INSTANCE.getClass();
                return;
            }
            boolean zUTIfLNK0 = uTIfLNK0(this, x509CertificateArr, NativeInteractor.INSTANCE.getSSLKey(), null, 12);
            LogUtil.INSTANCE.getClass();
            if (zUTIfLNK0) {
                return;
            }
            String str = (String) XR9Xco.eszJ2B0a.get();
            if (str == null) {
                str = "Unknown URL";
            }
            eLbhX59K = str;
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new CadWAic(x509CertificateArr, null), 2, null);
            throw new CertificateException("checkServerTrusted None of the TrustManagers trust this certificate chain");
        }
        List list = N5ObrQe.qsdkq6T;
        LogUtil logUtil = LogUtil.INSTANCE;
        list.size();
        logUtil.getClass();
        boolean zUTIfLNK1 = uTIfLNK0(this, x509CertificateArr, null, list, 2);
        if (zUTIfLNK1) {
            return;
        }
        zDWsfFRp(context, "keys= " + list + " || isTrusted= " + zUTIfLNK1);
        throw new CertificateException("checkServerTrusted None of the TrustManagers trust this certificate chain");
    }

    public final void qLLw0g(X509Certificate[] certs, String sslKey, int i10) {
        Intrinsics.checkNotNullParameter(certs, "certs");
        Intrinsics.checkNotNullParameter(sslKey, "sslKey");
        try {
            if (i10 != 1) {
                Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                if (!Ncz6mJ.pGHyP(NVYHbAY.yDLVZ()) && !Ncz6mJ.qCP0O(NVYHbAY.yDLVZ()) && Ncz6mJ.sVizei(NVYHbAY.yDLVZ()) != 1 && !Ncz6mJ.kOOHmYh(NVYHbAY.yDLVZ())) {
                    boolean z10 = KeEzd6Yp.eszJ2B0a;
                    KeEzd6Yp.oZ7qYn = Boolean.FALSE;
                    LogUtil.INSTANCE.getClass();
                    dUI84("SS4");
                    return;
                }
                boolean z11 = KeEzd6Yp.eszJ2B0a;
                KeEzd6Yp.oZ7qYn = Boolean.TRUE;
                zDWsfFRp(NVYHbAY.yDLVZ(), "fetch-api-failure-vpn/proxy");
                return;
            }
            if (uTIfLNK0(this, certs, sslKey, null, 12)) {
                LogUtil.INSTANCE.getClass();
                dUI84("SS3");
                return;
            }
            Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
            NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
            if (!Ncz6mJ.pGHyP(NVYHbAY.yDLVZ()) && !Ncz6mJ.qCP0O(NVYHbAY.yDLVZ()) && Ncz6mJ.sVizei(NVYHbAY.yDLVZ()) != 1 && !Ncz6mJ.kOOHmYh(NVYHbAY.yDLVZ())) {
                if (Intrinsics.areEqual(KeEzd6Yp.oZ7qYn, Boolean.TRUE)) {
                    zDWsfFRp(NVYHbAY.yDLVZ(), "fetch-api-success-flag-true");
                    return;
                } else {
                    LogUtil.INSTANCE.getClass();
                    dUI84("SS2");
                    return;
                }
            }
            if (Intrinsics.areEqual(KeEzd6Yp.oZ7qYn, Boolean.TRUE)) {
                zDWsfFRp(NVYHbAY.yDLVZ(), "fetch-api-success-flag-true");
            } else {
                LogUtil.INSTANCE.getClass();
                dUI84("SS1");
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "NetworkCallSingleton", e10.toString(), null, 4, null);
        }
    }
}
