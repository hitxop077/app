package net.one97.paytm.phoenix.util;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.Patterns;
import android.util.SparseArray;
import android.view.View;
import android.view.Window;
import android.webkit.MimeTypeMap;
import android.webkit.URLUtil;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.AddressDialog.PhoenixSaveAddressActivity;
import net.one97.paytm.phoenix.PhoenixManager;
import net.one97.paytm.phoenix.analytics.PhoenixLaunchAnalytics;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.data.UrlRedirectionData;
import net.one97.paytm.phoenix.provider.PhoenixAnalyticsEventProvider;
import net.one97.paytm.phoenix.provider.PhoenixDomainControlPermissionProvider;
import net.one97.paytm.phoenix.provider.PhoenixGtmDataProvider;
import net.one97.paytm.phoenix.ui.PhoenixActivity;
import net.one97.paytm.phoenix.ui.PhoenixContainerActivity;
import net.one97.paytm.phoenix.ui.PhoenixDialogActivity;
import net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.uA.lkIInf;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class PhoenixCommonUtils {
    public static boolean aXYSYCVY;
    public static RFQ3AA8 ivfTYNl;
    public static boolean qLLw0g;
    public static final PhoenixCommonUtils eszJ2B0a = new PhoenixCommonUtils();
    public static String eLbhX59K = "H5";
    public static String zDWsfFRp = "";
    public static MY3jR osx7Pl0E = MY3jR.verify;
    public static LNd998w dUI84 = LNd998w.verify;
    public static AAnYcst oZ7qYn = AAnYcst.showPromoList;
    public static String rjljd6i = "";
    public static Map zPJpxWz = new LinkedHashMap();
    public static String q1ORKN = "";
    public static String uTIfLNK0 = "";
    public static final Lazy uYRSwDm = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.util.Jg4Z0Io9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PhoenixCommonUtils.oqgjooY();
        }
    });
    public static final SparseArray yxejkub = new SparseArray();
    public static final int mTWLV = 8;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public enum AAnYcst {
        showPromoList,
        promoListVerifyCompleted,
        clearPromo;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<AAnYcst> getEntries() {
            return $ENTRIES;
        }

        @Override // java.lang.Enum
        public String toString() {
            return super.toString();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public enum LNd998w {
        verify,
        secondVerify,
        clearPromo;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<LNd998w> getEntries() {
            return $ENTRIES;
        }

        @Override // java.lang.Enum
        public String toString() {
            return super.toString();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public enum MY3jR {
        verify,
        checkout,
        updateConvenienceFee;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }

        @Override // java.lang.Enum
        public String toString() {
            return super.toString();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ String $domain;
        final /* synthetic */ String $eventName;
        final /* synthetic */ Yi.O5Z56VT6.MY3jR $phoenixPageData;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(String str, Yi.O5Z56VT6.MY3jR mY3jR, String str2, String str3, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$domain = str;
            this.$phoenixPageData = mY3jR;
            this.$eventName = str2;
            this.$url = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new N1vNRFSd(this.$domain, this.$phoenixPageData, this.$eventName, this.$url, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            new net.one97.paytm.phoenix.util.RFQ3AA8().zDWsfFRp(this.$domain, this.$phoenixPageData.fk0tr(), this.$phoenixPageData.wtGiK9b(), this.$eventName, this.$url);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public interface RFQ3AA8 {

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes11.dex */
        public static final class MY3jR {
            public static /* synthetic */ void eszJ2B0a(RFQ3AA8 rfq3aa8, String str, Si.NUIvmoc nUIvmoc, int i10, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendError");
                }
                if ((i10 & 2) != 0) {
                    nUIvmoc = null;
                }
                rfq3aa8.eszJ2B0a(str, nUIvmoc);
            }
        }

        void aXYSYCVY();

        void eLbhX59K(PhoenixSaveAddressActivity phoenixSaveAddressActivity, Object obj);

        void eszJ2B0a(String str, Si.NUIvmoc nUIvmoc);

        void zDWsfFRp(Di.JQAVH jqavh);
    }

    public static /* synthetic */ void ajI4U(PhoenixCommonUtils phoenixCommonUtils, Context context, String str, Bundle bundle, Integer num, PhoenixLaunchAnalytics phoenixLaunchAnalytics, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = "";
        }
        String str2 = str;
        if ((i10 & 8) != 0) {
            num = 0;
        }
        phoenixCommonUtils.e13FQ6(context, str2, bundle, num, phoenixLaunchAnalytics);
    }

    public static final void bJd1xA(Context context, DialogInterface dialogInterface, int i10) {
        Si.MY3jR.eLbhX59K(dialogInterface, context instanceof Activity ? (Activity) context : null);
    }

    public static /* synthetic */ void cSo0B(PhoenixCommonUtils phoenixCommonUtils, Context context, String str, String str2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        phoenixCommonUtils.o2Yc6s8(context, str, str2);
    }

    public static final HashMap oqgjooY() {
        return new HashMap();
    }

    public static final void rCZ0V(Context context) {
        String str = UvR31Td.osx7Pl0E(context) + "/phoenix_container";
        UvR31Td.zPJpxWz(str, false);
        UvR31Td.qLLw0g(str + "/phoenixCache", false, 2, null);
        UvR31Td.qLLw0g(str + "/geolocation", false, 2, null);
    }

    public static /* synthetic */ HashMap uTIfLNK0(PhoenixCommonUtils phoenixCommonUtils, String str, String str2, String str3, String str4, String str5, String str6, ContainerType containerType, int i10, Object obj) {
        if ((i10 & 32) != 0) {
            str6 = null;
        }
        return phoenixCommonUtils.q1ORKN(str, str2, str3, str4, str5, str6, containerType);
    }

    public static final synchronized String yiLiUsMh(Context context, int i10) {
        Object obj;
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            SparseArray sparseArray = yxejkub;
            if (sparseArray.get(i10) == null) {
                Resources resources = context.getResources();
                Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                sparseArray.put(i10, zgyCN88q(resources, i10));
            }
            obj = sparseArray.get(i10);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        } catch (Throwable th2) {
            throw th2;
        }
        return (String) obj;
    }

    public static final String zgyCN88q(Resources resources, int i10) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            InputStream inputStreamOpenRawResource = resources.openRawResource(i10);
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenRawResource));
                StringBuilder sb2 = new StringBuilder();
                for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                    sb2.append(line);
                    sb2.append('\n');
                }
                String string = sb2.toString();
                CloseableKt.closeFinally(inputStreamOpenRawResource, null);
                objM429constructorimpl = Result.m429constructorimpl(string);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(inputStreamOpenRawResource, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th4));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = "";
        }
        return (String) objM429constructorimpl;
    }

    public final void aB0u11(MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<set-?>");
        osx7Pl0E = mY3jR;
    }

    public final Map aNB31q() {
        return zPJpxWz;
    }

    public final boolean akPTh9t(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Build.VERSION.SDK_INT >= 29 || fc6oya3h.RFQ3AA8.eszJ2B0a(context, "android.permission.WRITE_EXTERNAL_STORAGE") == 0;
    }

    public final void asrpyB(Yi.O5Z56VT6.MY3jR phoenixPageData, Context viewContext, String str, String eventName, String str2) {
        Intrinsics.checkNotNullParameter(phoenixPageData, "phoenixPageData");
        Intrinsics.checkNotNullParameter(viewContext, "viewContext");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new N1vNRFSd(str, phoenixPageData, eventName, str2, null), 3, null);
    }

    public final void ax4dV(Yi.O5Z56VT6.MY3jR phoenixContainerData, String str, net.one97.paytm.phoenix.N1vNRFSd n1vNRFSd) {
        String targetDomain;
        String baseDomain;
        Intrinsics.checkNotNullParameter(phoenixContainerData, "phoenixContainerData");
        net.one97.paytm.phoenix.analytics.W7Cnq5 w7Cnq5 = new net.one97.paytm.phoenix.analytics.W7Cnq5("Mini App Redirection", "Mini App - Redirection Successful", phoenixContainerData.aNB31q());
        w7Cnq5.aXYSYCVY("Redirection Successful");
        UrlRedirectionData urlRedirectionDataGGesuy64 = phoenixContainerData.gGesuy64();
        if (urlRedirectionDataGGesuy64 != null && (baseDomain = urlRedirectionDataGGesuy64.getBaseDomain()) != null) {
            w7Cnq5.eLbhX59K(baseDomain);
        }
        UrlRedirectionData urlRedirectionDataGGesuy65 = phoenixContainerData.gGesuy64();
        if (urlRedirectionDataGGesuy65 != null && (targetDomain = urlRedirectionDataGGesuy65.getTargetDomain()) != null) {
            w7Cnq5.osx7Pl0E(targetDomain);
        }
        w7Cnq5.oZ7qYn("Not Whitelisted");
        w7Cnq5.rjljd6i(phoenixContainerData.fk0tr());
        w7Cnq5.zPJpxWz(phoenixContainerData.wtGiK9b());
        if (str == null) {
            str = "";
        }
        w7Cnq5.dUI84(str);
        if (n1vNRFSd != null) {
            n1vNRFSd.dUI84(w7Cnq5);
        }
    }

    public final boolean baBvqf() {
        return qLLw0g;
    }

    public final PackageInfo bsO5Vo() {
        if (Build.VERSION.SDK_INT >= 26) {
            return WebView.getCurrentWebViewPackage();
        }
        return null;
    }

    public final String bzHsCEa(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return gA0EO().containsKey(key) ? (String) gA0EO().get(key) : "";
    }

    public final String c1pvtY(int i10) {
        switch (i10) {
            case 1:
            case 2:
                return "Incorrect Deeplink/AID does not exist";
            case 3:
            default:
                return "Unknown error";
            case 4:
                return "Url Loading Failed";
            case 5:
                return "Network Error";
            case 6:
                return "GetAppDetails API Failed/Server Error";
            case 7:
                return "Timeout Error";
            case 8:
                return "Ssl_Error";
        }
    }

    public final void cNOKsX(boolean z10) {
        qLLw0g = z10;
    }

    public final String ceTXybVl(Uri url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(url.toString());
        if (fileExtensionFromUrl == null) {
            return null;
        }
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        String lowerCase = fileExtensionFromUrl.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return singleton.getMimeTypeFromExtension(lowerCase);
    }

    public final boolean cn2fu() {
        return aXYSYCVY;
    }

    public final String d3penA() {
        return q1ORKN;
    }

    public final void dUI84(Bundle bundleToSend) {
        Intrinsics.checkNotNullParameter(bundleToSend, "bundleToSend");
        osx7Pl0E(bundleToSend, yxejkub());
    }

    public final boolean dhljW(Yi.O5Z56VT6.MY3jR phoenixContainerData) {
        Intrinsics.checkNotNullParameter(phoenixContainerData, "phoenixContainerData");
        return (phoenixContainerData.gA0EO() || phoenixContainerData.jwHWK().isEmpty()) ? false : true;
    }

    public final void e13FQ6(Context context, String url, Bundle bundleToSend, Integer num, PhoenixLaunchAnalytics phoenixLaunchAnalytics) {
        Context context2;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundleToSend, "bundleToSend");
        if (context == null) {
            Context contextWithTracking = PhoenixManager.getContextWithTracking();
            if (contextWithTracking == null) {
                return;
            } else {
                context2 = contextWithTracking;
            }
        } else {
            context2 = context;
        }
        if (Build.VERSION.SDK_INT < 26) {
            PhoenixActivity.INSTANCE.aXYSYCVY(context2, url, bundleToSend, num, phoenixLaunchAnalytics);
            return;
        }
        if (rjljd6i(context, phoenixLaunchAnalytics)) {
            PhoenixActivity.INSTANCE.aXYSYCVY(context2, url, bundleToSend, num, phoenixLaunchAnalytics);
            return;
        }
        Intent intent = new Intent(context2, (Class<?>) PhoenixDialogActivity.class);
        if (!(context2 instanceof Activity)) {
            intent.addFlags(268435456);
        }
        context2.startActivity(intent);
    }

    public final String[] eImdmIyv() {
        return new String[]{"paytmPayment"};
    }

    public final MY3jR eTQUrp() {
        return osx7Pl0E;
    }

    public final String egsKh() {
        return "javascript: (function clearStorage() {try {window.localStorage.clear();window.sessionStorage.clear();var e = document.cookie.split(\";\");for (var i = 0; i < e.length; i++) {document.cookie = e[i] + \"=;expires=\" + new Date(0).toUTCString()}window.indexedDB && window.indexedDB.databases().then((e => {e.map((e => {window.indexedDB.deleteDatabase(e.name)}))})); \"serviceWorker\" in navigator && navigator.serviceWorker.getRegistrations().then((function (e) {if (void 0 !== e)for (let n of e) n.unregister()}));return true;} catch (ex) {return false;}})();";
    }

    public final String f4bPf(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (Intrinsics.areEqual(uri.getScheme(), "content")) {
            return MimeTypeMap.getSingleton().getExtensionFromMimeType(context.getContentResolver().getType(uri));
        }
        String path = uri.getPath();
        if (path == null) {
            path = "";
        }
        return MimeTypeMap.getFileExtensionFromUrl(Uri.fromFile(new File(path)).toString());
    }

    public final RFQ3AA8 fIz14cTt() {
        return ivfTYNl;
    }

    public final int fk0tr(Context context, int i10, int i11) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            return Yc.N1vNRFSd.eszJ2B0a.ivfTYNl(context, i10, "");
        } catch (Exception e10) {
            YcaGN.eszJ2B0a.aXYSYCVY("PhoenixCommonUtils", String.valueOf(e10.getMessage()));
            return i11;
        }
    }

    public final HashMap gA0EO() {
        return (HashMap) uYRSwDm.getValue();
    }

    public final String gGesuy64(String injectedAt) {
        Intrinsics.checkNotNullParameter(injectedAt, "injectedAt");
        uTIfLNK0 = injectedAt;
        return injectedAt;
    }

    public final String gOqrBax(H5Event event, Yi.O5Z56VT6.MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(event, "event");
        ArrayList arrayList = new ArrayList();
        String bridgeName = event.getBridgeName();
        String str = null;
        if (bridgeName == null || bridgeName.length() <= 0) {
            bridgeName = null;
        }
        if (bridgeName != null) {
            arrayList.add(bridgeName);
        }
        String strFk0tr = mY3jR != null ? mY3jR.fk0tr() : null;
        if (strFk0tr == null || strFk0tr.length() <= 0) {
            strFk0tr = null;
        }
        if (strFk0tr != null) {
            arrayList.add(strFk0tr);
        }
        String strSgXstV = mY3jR != null ? mY3jR.sgXstV() : null;
        if (strSgXstV != null && strSgXstV.length() > 0) {
            str = strSgXstV;
        }
        if (str != null) {
            arrayList.add(str);
        }
        return CollectionsKt.joinToString$default(arrayList, "|", null, null, 0, null, null, 62, null);
    }

    public final boolean gbFHS2(Context context) {
        if (context == null) {
            return false;
        }
        try {
            Object systemService = context.getSystemService("connectivity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                return activeNetworkInfo.isConnected();
            }
            return false;
        } catch (Exception e10) {
            String message = e10.getMessage();
            if (message == null) {
                return false;
            }
            YcaGN.eszJ2B0a.aXYSYCVY("PhoenixCommonUtils", message);
            return false;
        }
    }

    public final int hOK23P5(boolean z10) {
        if (!z10) {
            return net.one97.paytm.phoenix.H8UuVVi.Theme_Phoenix_Light_Transparent;
        }
        if (z10) {
            return net.one97.paytm.phoenix.H8UuVVi.Theme_Phoenix_Dark_Transparent;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final boolean htsFy(Yi.O5Z56VT6.MY3jR phoenixContainerData) {
        Intrinsics.checkNotNullParameter(phoenixContainerData, "phoenixContainerData");
        UrlRedirectionData urlRedirectionDataGGesuy64 = phoenixContainerData.gGesuy64();
        String currentUrl = urlRedirectionDataGGesuy64 != null ? urlRedirectionDataGGesuy64.getCurrentUrl() : null;
        String strSMxPLer = sMxPLer(currentUrl);
        String strValueOf = phoenixContainerData.jwHWK().containsKey(strSMxPLer) ? String.valueOf(phoenixContainerData.jwHWK().get(strSMxPLer)) : null;
        if (strValueOf == null || !StringsKt.equals(strValueOf, "Not Whitelisted", true)) {
            YcaGN.eszJ2B0a.eszJ2B0a("Domain whitelisting", "isBridgeAccessAllowed : true , current url: " + currentUrl);
            return true;
        }
        YcaGN.eszJ2B0a.eszJ2B0a("Domain whitelisting", "isBridgeAccessAllowed : false , current url: " + currentUrl);
        return false;
    }

    public final void iQPti(Activity activity, HashMap map) {
        if (map != null) {
            O0DWnU.eszJ2B0a.aXYSYCVY(map);
        }
    }

    public final void ivfTYNl(JSONObject data, Bundle bundle) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        try {
            Iterator<String> itKeys = data.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = data.opt(next);
                if (objOpt instanceof Boolean) {
                    bundle.putBoolean(next, ((Boolean) objOpt).booleanValue());
                } else if (objOpt instanceof Byte) {
                    bundle.putByte(next, ((Number) objOpt).byteValue());
                } else if (objOpt instanceof Character) {
                    bundle.putChar(next, ((Character) objOpt).charValue());
                } else if (objOpt instanceof Short) {
                    bundle.putShort(next, ((Number) objOpt).shortValue());
                } else if (objOpt instanceof Integer) {
                    bundle.putInt(next, ((Number) objOpt).intValue());
                } else if (objOpt instanceof Long) {
                    bundle.putLong(next, ((Number) objOpt).longValue());
                } else if (objOpt instanceof Float) {
                    bundle.putFloat(next, ((Number) objOpt).floatValue());
                } else if (objOpt instanceof Double) {
                    bundle.putDouble(next, ((Number) objOpt).doubleValue());
                } else if (objOpt instanceof BigDecimal) {
                    bundle.putDouble(next, ((BigDecimal) objOpt).doubleValue());
                } else if (objOpt instanceof String) {
                    bundle.putString(next, (String) objOpt);
                } else if (objOpt instanceof CharSequence) {
                    bundle.putCharSequence(next, (CharSequence) objOpt);
                } else if (objOpt instanceof JSONArray) {
                    bundle.putString(next, ((JSONArray) objOpt).toString());
                } else if (objOpt instanceof JSONObject) {
                    bundle.putString(next, ((JSONObject) objOpt).toString());
                }
            }
        } catch (Exception e10) {
            YcaGN.eszJ2B0a.aXYSYCVY("PhoenixCommonUtils", String.valueOf(e10.getMessage()));
        }
    }

    public final String jAM6dcNA() {
        net.one97.paytm.phoenix.analytics.JQAVH jqavh = net.one97.paytm.phoenix.analytics.JQAVH.eszJ2B0a;
        if (jqavh.ivfTYNl() != null) {
            String str = Calendar.getInstance().getTime().getTime() + "_" + jqavh.ivfTYNl();
            if (str != null) {
                return str;
            }
        }
        return String.valueOf(Calendar.getInstance().getTime().getTime());
    }

    public final String jNLC3lHE(String str) {
        String strReplace$default = str != null ? StringsKt.replace$default(str, "paytmmp://mini-app?", "", false, 4, (Object) null) : null;
        List<String> listSplit$default = strReplace$default != null ? StringsKt.split$default((CharSequence) strReplace$default, new String[]{"&"}, false, 0, 6, (Object) null) : null;
        if (!TypeIntrinsics.isMutableList(listSplit$default)) {
            listSplit$default = null;
        }
        if (listSplit$default == null) {
            return "";
        }
        String strRemoveSuffix = "";
        for (String str2 : listSplit$default) {
            if (StringsKt.startsWith$default(str2, "source=", false, 2, (Object) null)) {
                try {
                    String strSubstring = str2.substring(7, str2.length());
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    strRemoveSuffix = StringsKt.removeSuffix(StringsKt.removePrefix(strSubstring, (CharSequence) "\""), (CharSequence) "\"");
                } catch (Exception e10) {
                    YcaGN.eszJ2B0a.oZ7qYn("PhoenixCommonUtils", "extractDeepLinkFromData: substring failed", e10);
                }
            }
        }
        return strRemoveSuffix;
    }

    public final PhoenixGtmDataProvider jdF33N() {
        Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixGtmDataProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return (PhoenixGtmDataProvider) jqavhAXYSYCVY.eszJ2B0a(name);
    }

    public final void jwHWK(String key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        gA0EO().put(key, String.valueOf(obj));
    }

    public final void k1RnCK1W(String str, String appUniqueId, String str2, boolean z10, String eventLabel4, ContainerType containerType) {
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        Intrinsics.checkNotNullParameter(eventLabel4, "eventLabel4");
        Intrinsics.checkNotNullParameter(containerType, "containerType");
        net.one97.paytm.phoenix.analytics.W7Cnq5 w7Cnq5 = new net.one97.paytm.phoenix.analytics.W7Cnq5("Mini App Redirection", "Mini App - Page Load Whitelisting Check", containerType);
        w7Cnq5.aXYSYCVY("Page Load Whitelisting Check");
        String strSMxPLer = sMxPLer(str);
        if (strSMxPLer != null) {
            w7Cnq5.eLbhX59K(strSMxPLer);
        }
        w7Cnq5.oZ7qYn(eventLabel4);
        w7Cnq5.rjljd6i(appUniqueId);
        if (str2 == null) {
            str2 = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
        }
        w7Cnq5.qLLw0g(str2);
        w7Cnq5.zPJpxWz(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL);
        if (z10) {
            w7Cnq5.q1ORKN("Push WIndow");
        }
        net.one97.paytm.phoenix.analytics.JQAVH.eszJ2B0a.dUI84(w7Cnq5);
    }

    public final String kOOHmYh() {
        return zDWsfFRp;
    }

    public final int m7KrVcu(boolean z10) {
        if (Build.VERSION.SDK_INT < 29) {
            return net.one97.paytm.phoenix.H8UuVVi.Theme_Phoenix_Light;
        }
        if (!z10) {
            return net.one97.paytm.phoenix.H8UuVVi.Theme_Phoenix_Light;
        }
        if (z10) {
            return net.one97.paytm.phoenix.H8UuVVi.Theme_Phoenix_Dark;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final String mK94T() {
        return rjljd6i;
    }

    public final boolean mTWLV(String urlOrAssetPath) {
        Intrinsics.checkNotNullParameter(urlOrAssetPath, "urlOrAssetPath");
        return StringsKt.startsWith$default(StringsKt.trim((CharSequence) urlOrAssetPath).toString(), "http://", false, 2, (Object) null) || StringsKt.startsWith$default(StringsKt.trim((CharSequence) urlOrAssetPath).toString(), "https://", false, 2, (Object) null);
    }

    public final String myMyVU(String base64PDf) {
        Intrinsics.checkNotNullParameter(base64PDf, "base64PDf");
        return (String) StringsKt.split$default((CharSequence) StringsKt.split$default((CharSequence) base64PDf, new String[]{";"}, false, 0, 6, (Object) null).get(0), new String[]{p497q7.SFMiYa.COLON}, false, 0, 6, (Object) null).get(1);
    }

    public final String n84TFkA9(View view, int i10, String defaultColor) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(defaultColor, "defaultColor");
        try {
            return "#" + Integer.toHexString(Yc.XbU7b.eszJ2B0a.eLbhX59K(view, i10));
        } catch (Exception e10) {
            YcaGN.eszJ2B0a.aXYSYCVY("PhoenixCommonUtils", String.valueOf(e10.getMessage()));
            return defaultColor;
        }
    }

    public final void nZaGFW(boolean z10) {
        aXYSYCVY = z10;
    }

    public final AAnYcst nyeBEo() {
        return oZ7qYn;
    }

    public final void o2Yc6s8(final Context context, String message, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(message, "message");
        androidx.appcompat.app.AAnYcst aAnYcstCreate = new androidx.appcompat.app.AAnYcst.MY3jR(context, Uc.AAnYcst.eszJ2B0a(context)).osx7Pl0E(message).setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.phoenix.util.H8UuVVi
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                PhoenixCommonUtils.bJd1xA(context, dialogInterface, i10);
            }
        }).create();
        Intrinsics.checkNotNullExpressionValue(aAnYcstCreate, "create(...)");
        if (TextUtils.isEmpty(str)) {
            aAnYcstCreate.requestWindowFeature(1);
        } else {
            aAnYcstCreate.setTitle(str);
        }
        aAnYcstCreate.show();
    }

    public final boolean oFBLnx7(String appType) {
        Intrinsics.checkNotNullParameter(appType, "appType");
        return StringsKt.equals(appType, "EXTERNAL_TRANSACTIONAL", true) || StringsKt.equals(appType, "EXTERNAL_NON_TRANSACTIONAL", true);
    }

    public final void oG3PNj(RFQ3AA8 rfq3aa8) {
        ivfTYNl = rfq3aa8;
    }

    public final void oZ7qYn(String methodName, int i10) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        zsspz4.MY3jR.eszJ2B0a("Android_Profiling_Phoenix_" + methodName, i10);
    }

    public final List oZuW0(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            return (List) new Gson().fromJson(data, new TypeToken<List<? extends String>>() { // from class: net.one97.paytm.phoenix.util.PhoenixCommonUtils$stringToListOfString$1
            }.getType());
        } catch (Exception e10) {
            YcaGN.eszJ2B0a.aXYSYCVY("PhoenixCommonUtils", e10.getMessage());
            return null;
        }
    }

    public final void osx7Pl0E(Bundle bundleToSend, Map defaultStartupParamMap) {
        Object obj;
        Intrinsics.checkNotNullParameter(bundleToSend, "bundleToSend");
        Intrinsics.checkNotNullParameter(defaultStartupParamMap, "defaultStartupParamMap");
        Bundle bundle = bundleToSend.getBundle("sParams");
        Set<String> setKeySet = defaultStartupParamMap.keySet();
        ArrayList<Pair> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(setKeySet, 10));
        for (String str : setKeySet) {
            if (bundle == null || (obj = bundle.get(str)) == null) {
                obj = bundleToSend.get(str);
            }
            Object obj2 = defaultStartupParamMap.get(str);
            if (obj == null) {
                obj = obj2;
            }
            arrayList.add(TuplesKt.to(str, obj));
        }
        for (Pair pair : arrayList) {
            String str2 = (String) pair.component1();
            Object objComponent2 = pair.component2();
            if (objComponent2 instanceof String) {
                bundleToSend.putString(str2, (String) objComponent2);
            } else if (objComponent2 instanceof Boolean) {
                bundleToSend.putBoolean(str2, ((Boolean) objComponent2).booleanValue());
            } else if (objComponent2 instanceof Integer) {
                bundleToSend.putInt(str2, ((Number) objComponent2).intValue());
            } else if (objComponent2 instanceof Float) {
                bundleToSend.putFloat(str2, ((Number) objComponent2).floatValue());
            } else if (objComponent2 instanceof Long) {
                bundleToSend.putLong(str2, ((Number) objComponent2).longValue());
            } else if (objComponent2 instanceof Double) {
                bundleToSend.putDouble(str2, ((Number) objComponent2).doubleValue());
            } else if (objComponent2 instanceof Byte) {
                bundleToSend.putByte(str2, ((Number) objComponent2).byteValue());
            } else if (objComponent2 instanceof Character) {
                bundleToSend.putChar(str2, ((Character) objComponent2).charValue());
            } else if (objComponent2 instanceof Short) {
                bundleToSend.putShort(str2, ((Number) objComponent2).shortValue());
            } else {
                if (objComponent2 != null) {
                    throw new UnsupportedOperationException("This type of data is not being handled!");
                }
                YcaGN.eszJ2B0a.aXYSYCVY("PhoenixManager", "This " + str2 + " has empty " + objComponent2);
            }
        }
    }

    public final String oyaOvpOs(Context context, int i10, String defaultColor) {
        Intrinsics.checkNotNullParameter(defaultColor, "defaultColor");
        try {
            return "#" + Integer.toHexString(Yc.XbU7b.eszJ2B0a.aXYSYCVY(context, i10, ""));
        } catch (Exception e10) {
            YcaGN.eszJ2B0a.aXYSYCVY("PhoenixCommonUtils", String.valueOf(e10.getMessage()));
            return defaultColor;
        }
    }

    public final void pGHyP(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        new Thread(new Runnable() { // from class: net.one97.paytm.phoenix.util.XR9Xco
            @Override // java.lang.Runnable
            public final void run() {
                PhoenixCommonUtils.rCZ0V(context);
            }
        }).start();
    }

    public final void pIeOLUO0(Yi.O5Z56VT6.MY3jR phoenixContainerData, String eventAction, String screenName, String eventLabel4, net.one97.paytm.phoenix.N1vNRFSd n1vNRFSd) {
        String targetDomain;
        String baseDomain;
        Intrinsics.checkNotNullParameter(phoenixContainerData, "phoenixContainerData");
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(eventLabel4, "eventLabel4");
        net.one97.paytm.phoenix.analytics.W7Cnq5 w7Cnq5 = new net.one97.paytm.phoenix.analytics.W7Cnq5("Mini App Redirection", screenName, phoenixContainerData.aNB31q());
        w7Cnq5.aXYSYCVY(eventAction);
        UrlRedirectionData urlRedirectionDataGGesuy64 = phoenixContainerData.gGesuy64();
        if (urlRedirectionDataGGesuy64 != null && (baseDomain = urlRedirectionDataGGesuy64.getBaseDomain()) != null) {
            w7Cnq5.eLbhX59K(baseDomain);
        }
        UrlRedirectionData urlRedirectionDataGGesuy65 = phoenixContainerData.gGesuy64();
        if (urlRedirectionDataGGesuy65 != null && (targetDomain = urlRedirectionDataGGesuy65.getTargetDomain()) != null) {
            w7Cnq5.osx7Pl0E(targetDomain);
        }
        w7Cnq5.oZ7qYn(eventLabel4);
        w7Cnq5.rjljd6i(phoenixContainerData.fk0tr());
        w7Cnq5.zPJpxWz(phoenixContainerData.wtGiK9b());
        if (n1vNRFSd != null) {
            n1vNRFSd.dUI84(w7Cnq5);
        }
    }

    public final boolean pXVfQS(Bundle bundle) {
        return !(bundle != null ? bundle.getBoolean("isFromDeeplink") : true);
    }

    public final void pfHToxF(Dialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Window window = dialog.getWindow();
        if (window != null) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            window.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            GradientDrawable gradientDrawable = new GradientDrawable();
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(0);
            gradientDrawable2.setColor(-1);
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, gradientDrawable2});
            layerDrawable.setLayerInsetTop(1, displayMetrics.heightPixels);
            window.setBackgroundDrawable(layerDrawable);
        }
    }

    public final HashMap q1ORKN(String str, String str2, String str3, String str4, String str5, String str6, ContainerType containerType) {
        HashMap map = new HashMap();
        map.put("flowName", str);
        map.put("screenName", str2);
        map.put("categoryId", str3);
        map.put("mid", str4);
        map.put("uri", str5);
        map.put("customMessage1", str6);
        map.put(p497q7.SFMiYa.KEY_RESPONSE_TYPE, net.one97.paytm.phoenix.util.LNd998w.eszJ2B0a(containerType));
        return map;
    }

    public final boolean qCP0O(String urlString) {
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        try {
            return URLUtil.isValidUrl(urlString) && Patterns.WEB_URL.matcher(urlString).matches();
        } catch (MalformedURLException unused) {
        }
    }

    public final String qLLw0g(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        String string = json.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strEncodeToString = Base64.encodeToString(bytes, 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    public final void r5PETn(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        zDWsfFRp = data;
    }

    public final void rD35B(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (Xi.AAnYcst.eszJ2B0a.zPJpxWz()) {
            throw new RuntimeException(message);
        }
    }

    public final void rE2D9ww(String mimeTypeFromBase64) {
        Intrinsics.checkNotNullParameter(mimeTypeFromBase64, "mimeTypeFromBase64");
        q1ORKN = mimeTypeFromBase64;
    }

    public final void rJCQt16(String methodName, int i10) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        zsspz4.MY3jR.zDWsfFRp("Android_Profiling_Phoenix_" + methodName, i10);
    }

    public final boolean rjljd6i(Context context, PhoenixLaunchAnalytics phoenixLaunchAnalytics) {
        try {
            PackageInfo packageInfoBsO5Vo = bsO5Vo();
            if (phoenixLaunchAnalytics != null) {
                phoenixLaunchAnalytics.pXVfQS(packageInfoBsO5Vo != null ? packageInfoBsO5Vo.packageName : null);
            }
            YcaGN ycaGN = YcaGN.eszJ2B0a;
            ycaGN.eszJ2B0a("PhoenixCommonUtils", "WebView package name: " + (packageInfoBsO5Vo != null ? packageInfoBsO5Vo.packageName : null));
            if (packageInfoBsO5Vo == null) {
                ycaGN.eszJ2B0a("PhoenixCommonUtils", "WebView package not available - check 1");
                if (phoenixLaunchAnalytics != null) {
                    phoenixLaunchAnalytics.sVizei("WebView Unavailable - check 1");
                }
                return false;
            }
            if (Xi.AAnYcst.eszJ2B0a.rjljd6i() || zPJpxWz(context, phoenixLaunchAnalytics)) {
                return true;
            }
            ycaGN.eszJ2B0a("PhoenixCommonUtils", "Google WebView not available - check 2");
            if (phoenixLaunchAnalytics != null) {
                phoenixLaunchAnalytics.sVizei("Google WebView Unavailable - check 2");
            }
            return false;
        } catch (Throwable th2) {
            YcaGN ycaGN2 = YcaGN.eszJ2B0a;
            ycaGN2.aXYSYCVY("PhoenixCommonUtils", String.valueOf(th2.getMessage()));
            ycaGN2.eszJ2B0a("PhoenixCommonUtils", "web view package not available");
            if (phoenixLaunchAnalytics != null) {
                phoenixLaunchAnalytics.sVizei("WebView check exception");
            }
            PhoenixAnalyticsEventProvider phoenixAnalyticsEventProvider = (PhoenixAnalyticsEventProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixAnalyticsEventProvider.class.getName());
            if (phoenixAnalyticsEventProvider != null) {
                phoenixAnalyticsEventProvider.paytmCrashlyticsLogException(th2);
            }
            return false;
        }
    }

    public final String rrOpSI(int i10) {
        if (i10 == net.one97.paytm.phoenix.H8UuVVi.Theme_Phoenix_Light) {
            return "R.style.Theme_Phoenix_Light";
        }
        if (i10 == net.one97.paytm.phoenix.H8UuVVi.Theme_Phoenix_Dark) {
            return "R.style.Theme_Phoenix_Dark";
        }
        if (i10 == net.one97.paytm.phoenix.H8UuVVi.Theme_Phoenix_Light_Transparent) {
            return "R.style.Theme_Phoenix_Light_Transparent";
        }
        return i10 == net.one97.paytm.phoenix.H8UuVVi.Theme_Phoenix_Dark_Transparent ? "R.style.Theme_Phoenix_Dark_Transparent" : SDKConstants.UI_LOGGER_TRANACTION_STATUS_UNKNOWN;
    }

    public final String rtsRj(String blobUrl) {
        Intrinsics.checkNotNullParameter(blobUrl, "blobUrl");
        if (!StringsKt.startsWith$default(blobUrl, "blob", false, 2, (Object) null)) {
            return "javascript: console.log('It is not a Blob URL');";
        }
        return "javascript: var xhr = new XMLHttpRequest();xhr.open('GET', '" + blobUrl + "', true);xhr.responseType = 'blob';xhr.onload = function(e) {    if (this.status == 200) {        var blobPdf = this.response;        var reader = new FileReader();        reader.readAsDataURL(blobPdf);        reader.onloadend = function() {            base64data = reader.result;            console.log(base64data);            if (window.PhoenixListenerBridge) {              PhoenixListenerBridge.postMessage('phoenix_blob' + base64data);            } else if (window.PhoenixNativeBridge) {              PhoenixNativeBridge.postMessage('phoenix_blob' + base64data);            }        }    }};xhr.send();";
    }

    public final String sMxPLer(String str) {
        String strSubstring;
        if (str != null && StringsKt.startsWith$default(str, "www.", false, 2, (Object) null)) {
            str = "http://" + str;
        }
        YcaGN.eszJ2B0a.eszJ2B0a("PhoenixCommonUtils", "URL " + str);
        try {
            strSubstring = new URI(str).getHost();
        } catch (URISyntaxException unused) {
            YcaGN.eszJ2B0a.eszJ2B0a("PhoenixCommonUtils:", "URIException");
            strSubstring = "";
        }
        YcaGN.eszJ2B0a.eszJ2B0a("PhoenixCommonUtils:Domain:" + strSubstring, "");
        if (strSubstring == null) {
            return null;
        }
        if (StringsKt.startsWith$default(strSubstring, "www.", false, 2, (Object) null)) {
            strSubstring = strSubstring.substring(4);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        return strSubstring;
    }

    public final String sVizei() {
        return uTIfLNK0;
    }

    public final void sgCXktTD(AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(aAnYcst, "<set-?>");
        oZ7qYn = aAnYcst;
    }

    public final Boolean sgXstV(FragmentActivity fragmentActivity) {
        if (fragmentActivity != null) {
            return Boolean.valueOf(fragmentActivity.isInMultiWindowMode());
        }
        return null;
    }

    public final boolean supclA(Activity context, String paytmAppPackage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(paytmAppPackage, "paytmAppPackage");
        try {
            PackageManager packageManager = context.getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
            packageManager.getPackageInfo(paytmAppPackage, 0);
            return true;
        } catch (Exception e10) {
            Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
            String name = PhoenixAnalyticsEventProvider.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            PhoenixAnalyticsEventProvider phoenixAnalyticsEventProvider = (PhoenixAnalyticsEventProvider) jqavhAXYSYCVY.eszJ2B0a(name);
            if (phoenixAnalyticsEventProvider != null) {
                phoenixAnalyticsEventProvider.paytmCrashlyticsLogException(e10);
            }
            return false;
        }
    }

    public final void u4hrVG5i(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        rjljd6i = str;
    }

    public final void uYRSwDm(String mapName, String str) {
        Intrinsics.checkNotNullParameter(mapName, "mapName");
        zPJpxWz.put(mapName, str);
    }

    public final boolean wZvYQ(String str, String appUniqueId, PhoenixDomainControlPermissionProvider phoenixDomainControlPermissionProvider, Activity activity) {
        Object objM429constructorimpl;
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        boolean z10 = false;
        if (phoenixDomainControlPermissionProvider != null && phoenixDomainControlPermissionProvider.canUrlSchemeRedirectToExternalApp(appUniqueId, str)) {
            z10 = true;
        }
        YcaGN.eszJ2B0a.eszJ2B0a("PhoenixCommonUtils", "externalDeeplinkRedirectionCase: " + str + ", " + z10);
        if (z10 && activity != null && str != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Si.MY3jR.yxejkub(activity, str);
                objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
            if (thM432exceptionOrNullimpl != null) {
                YcaGN.eszJ2B0a.aXYSYCVY("PhoenixCommonUtils", "Error while starting activity for external deeplink: " + thM432exceptionOrNullimpl.getMessage());
                PhoenixAnalyticsEventProvider phoenixAnalyticsEventProvider = (PhoenixAnalyticsEventProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixAnalyticsEventProvider.class.getName());
                if (phoenixAnalyticsEventProvider != null) {
                    phoenixAnalyticsEventProvider.paytmCrashlyticsLogException(thM432exceptionOrNullimpl);
                }
            }
        }
        return z10;
    }

    public final LNd998w wtGiK9b() {
        return dUI84;
    }

    public final void yRhi0ouT(Context context, String str, String str2, Bundle bundle, PhoenixLaunchAnalytics phoenixLaunchAnalytics, String appUniqueId, List list, List list2, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        if (Build.VERSION.SDK_INT < 26) {
            PhoenixContainerActivity.INSTANCE.eszJ2B0a(context, str, str2, bundle, phoenixLaunchAnalytics, appUniqueId, list, list2, z10);
            return;
        }
        if (rjljd6i(context, phoenixLaunchAnalytics)) {
            PhoenixContainerActivity.INSTANCE.eszJ2B0a(context, str, str2, bundle, phoenixLaunchAnalytics, appUniqueId, list, list2, z10);
            return;
        }
        Intent intent = new Intent(context, (Class<?>) PhoenixDialogActivity.class);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    public final String ydGaB1bU(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return gbFHS2(context) ? "online" : p497q7.SFMiYa.STORE_DISCOVERABILITY_OFFLINE;
    }

    public final Map yxejkub() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("defaultTitle", "");
        Boolean bool = Boolean.TRUE;
        linkedHashMap.put("showTitleBar", bool);
        Boolean bool2 = Boolean.FALSE;
        linkedHashMap.put("showLoading", bool2);
        linkedHashMap.put("backBehavior", "back");
        linkedHashMap.put("showProgress", bool);
        linkedHashMap.put("landscape", "");
        linkedHashMap.put("pullRefresh", bool2);
        linkedHashMap.put("canPullDown", bool);
        linkedHashMap.put("paytmShowTitleBar", bool);
        linkedHashMap.put("showCrossButton", bool2);
        linkedHashMap.put("renderWithinSafeArea", bool);
        linkedHashMap.put("renderScreenFromBottom", bool2);
        linkedHashMap.put("showMenuButton", bool);
        linkedHashMap.put("showStatusBar", bool);
        linkedHashMap.put("overrideCrossToBack", bool2);
        linkedHashMap.put("showTitleLoading", bool2);
        linkedHashMap.put("appIconUrl", "");
        linkedHashMap.put("showBackButton", bool);
        linkedHashMap.put("enableCropper", bool2);
        return linkedHashMap;
    }

    public final int z3luKc(View view, int i10, int i11) {
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            return Yc.N1vNRFSd.eszJ2B0a.osx7Pl0E(view, i10);
        } catch (Exception e10) {
            YcaGN.eszJ2B0a.aXYSYCVY("PhoenixCommonUtils", String.valueOf(e10.getMessage()));
            return i11;
        }
    }

    public final void zDWsfFRp(Bundle bundle, JSONObject json) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(json, "json");
        try {
            Set<String> setKeySet = bundle.keySet();
            if (setKeySet == null || (r0 = setKeySet.iterator()) == null) {
                return;
            }
            for (String str : setKeySet) {
                Object obj = bundle.get(str);
                if (obj instanceof Map) {
                    json.put(str, new JSONObject((Map) obj));
                } else {
                    json.put(str, bundle.get(str));
                }
            }
        } catch (JSONException e10) {
            YcaGN.eszJ2B0a.aXYSYCVY("PhoenixCommonUtils", String.valueOf(e10.getMessage()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0019  */
    public final boolean zPJpxWz(Context context, PhoenixLaunchAnalytics phoenixLaunchAnalytics) {
        PackageInfo packageInfo;
        if (Build.VERSION.SDK_INT < 26) {
            return true;
        }
        if (context != null) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null) {
                    packageInfo = packageManager.getPackageInfo("com.google.android.webview", 0);
                } else {
                    packageInfo = null;
                }
            } catch (Throwable th2) {
                YcaGN ycaGN = YcaGN.eszJ2B0a;
                ycaGN.aXYSYCVY("PhoenixCommonUtils", String.valueOf(th2.getMessage()));
                ycaGN.eszJ2B0a("PhoenixCommonUtils", "web view package not available");
                if (phoenixLaunchAnalytics != null) {
                    phoenixLaunchAnalytics.sVizei("WebView check exception");
                }
                PhoenixAnalyticsEventProvider phoenixAnalyticsEventProvider = (PhoenixAnalyticsEventProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixAnalyticsEventProvider.class.getName());
                if (phoenixAnalyticsEventProvider == null) {
                    return false;
                }
                phoenixAnalyticsEventProvider.paytmCrashlyticsLogException(th2);
                return false;
            }
        } else {
            packageInfo = null;
        }
        return packageInfo != null;
    }

    public final boolean zlPyDfl(String key, Bundle bundle) {
        Bundle bundle2;
        Bundle bundle3;
        Intrinsics.checkNotNullParameter(key, "key");
        if (bundle != null && bundle.containsKey(key)) {
            if (bundle != null) {
                return bundle.getBoolean(key);
            }
            return false;
        }
        if (bundle == null || !bundle.containsKey("sParams") || bundle == null || (bundle2 = bundle.getBundle("sParams")) == null || !bundle2.containsKey(key) || bundle == null || (bundle3 = bundle.getBundle("sParams")) == null) {
            return false;
        }
        return bundle3.getBoolean(key);
    }

    public final void pv6OM(LNd998w lNd998w) {
        Intrinsics.checkNotNullParameter(lNd998w, lkIInf.mQxCOAUcTxjs);
        dUI84 = lNd998w;
    }
}
