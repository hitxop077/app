package Z9;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.KeyguardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.DhcpInfo;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.net.ProxyInfo;
import android.net.TransportInfo;
import android.net.Uri;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.LocaleList;
import android.provider.Settings;
import android.provider.Telephony;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.Gson;
import ebfs.CauUmC6J;
import ebfs.NtODj;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import klo.yui.bnm.NativeInteractor;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.UByte;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.Sequence;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;
import p021ai.protectt.app.security.attestation.AttestationHelper;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.AppProtecttInteractor;
import p021ai.protectt.app.security.main.AppProtecttInteractorContract;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.main.SIEW;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.AttestationResponse;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ChannelDetails;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ClientInfo;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.HarmfulAppInfo;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Language;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Params;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.SessionDetails;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Ncz6mJ {
    public static boolean dUI84;
    public static volatile IFn8JoK eLbhX59K;
    public static boolean ivfTYNl;
    public static final Wl27nX2 jAM6dcNA;
    public static final NtODj mTWLV;
    public static boolean oZ7qYn;
    public static boolean osx7Pl0E;
    public static final Lazy oyaOvpOs;
    public static boolean q1ORKN;
    public static boolean qLLw0g;
    public static final WywG0aI rJCQt16;
    public static final MwFCYRl rjljd6i;
    public static final Lazy rtsRj;
    public static final SimpleDateFormat uTIfLNK0;
    public static volatile String uYRSwDm;
    public static final CauUmC6J yxejkub;
    public static volatile CadWAic zDWsfFRp;
    public static int zPJpxWz;
    public static final Ncz6mJ eszJ2B0a = new Ncz6mJ();
    public static final Object aXYSYCVY = new Object();

    static {
        HashMap map = MwFCYRl.aXYSYCVY;
        rjljd6i = WK4bFH.eszJ2B0a();
        uTIfLNK0 = new SimpleDateFormat("ddMMyyyyHHmmss", Locale.getDefault());
        yxejkub = new CauUmC6J();
        mTWLV = new NtODj();
        rJCQt16 = new WywG0aI();
        jAM6dcNA = new Wl27nX2();
        rtsRj = LazyKt.lazy(W5mV2ako.ihueSqAL);
        oyaOvpOs = LazyKt.lazy(ZwLPSrZ.ihueSqAL);
    }

    public static void aB0u11(int i10, ArrayList listOfPkgName) {
        Intrinsics.checkNotNullParameter(listOfPkgName, "listOfPkgName");
        LogUtil logUtil = LogUtil.INSTANCE;
        String.valueOf(i10);
        logUtil.getClass();
        try {
            if (ANa7XE.hOK23P5()) {
                Integer numValueOf = Integer.valueOf(i10);
                HashMap<Integer, Response> map = N5ObrQe.vSq6IVW;
                if (map.containsKey(numValueOf)) {
                    map.remove(Integer.valueOf(i10));
                }
                if (map.containsKey(Integer.valueOf(i10))) {
                    return;
                }
                Response responseIhueSqAL = NVYHbAY.ihueSqAL(i10);
                Intrinsics.checkNotNull(responseIhueSqAL);
                responseIhueSqAL.setListOfAppPkgName(oZuW0(i10, listOfPkgName));
                responseIhueSqAL.setNavigationIntent(tf9n8a5.ZKBAd.eszJ2B0a(i10, NVYHbAY.yDLVZ()));
                if (N5ObrQe.vBdd.contains(Integer.valueOf(i10))) {
                    return;
                }
                map.put(Integer.valueOf(i10), responseIhueSqAL);
                AppProtecttInteractorContract.SdkCallBacks sdkCallBacks = rjljd6i.eszJ2B0a;
                if (sdkCallBacks != null) {
                    sdkCallBacks.vulnerable(map);
                }
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanUtils", e10.toString(), null, 4, null);
        }
    }

    public static String aNB31q() {
        String str = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(new Date());
        Intrinsics.checkNotNull(str);
        return str;
    }

    public static String aXYSYCVY(String packageName) {
        String installerPackageName;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            ApplicationInfo applicationInfoCNOKsX = cNOKsX(packageName);
            if (applicationInfoCNOKsX == null) {
                return "SAFE";
            }
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                installerPackageName = NVYHbAY.yDLVZ().getPackageManager().getInstallSourceInfo(packageName).getInstallingPackageName();
            } else {
                NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
                installerPackageName = NVYHbAY.yDLVZ().getPackageManager().getInstallerPackageName(packageName);
            }
            if ((applicationInfoCNOKsX.flags & 1) == 1) {
                return "SAFE";
            }
            if (!Intrinsics.areEqual(String.valueOf(installerPackageName), SFConstants.COM_ANDROID_VENDING)) {
                String packageName2 = String.valueOf(installerPackageName);
                Intrinsics.checkNotNullParameter(packageName2, "packageName");
                return CollectionsKt.listOf((Object[]) new String[]{"com.sec.android.app.samsungapps", "com.xiaomi.mipicks", "com.huawei.appmarket", "com.oppo.market", "com.bbk.appstore", "com.oneplus.mall", "com.heytap.market"}).contains(packageName2) ? "SAFE" : String.valueOf(installerPackageName);
            }
            if (i10 >= 30) {
                String initiatingPackageName = NVYHbAY.yDLVZ().getPackageManager().getInstallSourceInfo(NVYHbAY.yDLVZ().getPackageName()).getInitiatingPackageName();
                if (NVYHbAY.yDLVZ().getPackageManager().getInstallSourceInfo(packageName).getInitiatingPackageSigningInfo() == null && Intrinsics.areEqual(initiatingPackageName, "com.android.shell")) {
                    return installerPackageName + "|signatureOfInstaller is null";
                }
            }
            return "SAFE";
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ScanUtils", e10.toString(), e10);
            return "SAFE";
        }
    }

    public static void ajI4U(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new TcB7WRNu(rule, null), 3, null);
    }

    public static String akPTh9t(String packageName) {
        String installerPackageName;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            ApplicationInfo applicationInfoCNOKsX = cNOKsX(packageName);
            if (applicationInfoCNOKsX != null) {
                if (Build.VERSION.SDK_INT >= 30) {
                    NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                    installerPackageName = NVYHbAY.yDLVZ().getPackageManager().getInstallSourceInfo(packageName).getInstallingPackageName();
                } else {
                    NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
                    installerPackageName = NVYHbAY.yDLVZ().getPackageManager().getInstallerPackageName(packageName);
                }
                if ((applicationInfoCNOKsX.flags & 1) != 1) {
                    return String.valueOf(installerPackageName);
                }
            }
            return "SAFE";
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ScanUtils", e10.toString(), e10);
            return "SAFE";
        }
    }

    public static List asrpyB() {
        try {
            List listRjljd6i = vu.U080F.rjljd6i();
            Iterator it2 = listRjljd6i.iterator();
            while (it2.hasNext()) {
                ((SessionDetails) it2.next()).setSessionFlag(p497q7.SFMiYa.STORE_DISCOVERABILITY_OFFLINE);
            }
            SessionDetails sessionDetails = new SessionDetails();
            sessionDetails.setMobileSessionID(vu.U080F.aXYSYCVY("", "app_protectt_uniqueMobileSessionID").toString());
            sessionDetails.setSessionStartTime(aNB31q());
            sessionDetails.setSessionFlag(vu.U080F.aXYSYCVY("online", "app_protectt_threatDetectedFlag").toString());
            sessionDetails.setOfflineSessionResponse(vu.U080F.aXYSYCVY("this is online flow", "app_protectt_threatDetectedReasion").toString());
            ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            sessionDetails.setNetworkSpeed(ANa7XE.eS7gMnr(NVYHbAY.yDLVZ()));
            sessionDetails.setNetworkType(ANa7XE.dUI84(NVYHbAY.yDLVZ()));
            sessionDetails.setApiCallDetails(N5ObrQe.ocNj);
            listRjljd6i.add(sessionDetails);
            return listRjljd6i;
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ScanUtils", "Error: " + e10, e10);
            return null;
        }
    }

    public static String ax4dV(String packageName) {
        String installerPackageName;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            ApplicationInfo applicationInfoCNOKsX = cNOKsX(packageName);
            if (applicationInfoCNOKsX == null) {
                return "SAFE";
            }
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                installerPackageName = NVYHbAY.yDLVZ().getPackageManager().getInstallSourceInfo(packageName).getInstallingPackageName();
            } else {
                NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
                installerPackageName = NVYHbAY.yDLVZ().getPackageManager().getInstallerPackageName(packageName);
            }
            if ((applicationInfoCNOKsX.flags & 1) == 1) {
                return "SAFE";
            }
            if (!Intrinsics.areEqual(String.valueOf(installerPackageName), SFConstants.COM_ANDROID_VENDING)) {
                return Intrinsics.areEqual(String.valueOf(installerPackageName), "android") ? "SAFE" : String.valueOf(installerPackageName);
            }
            if (i10 >= 30) {
                String initiatingPackageName = NVYHbAY.yDLVZ().getPackageManager().getInstallSourceInfo(NVYHbAY.yDLVZ().getPackageName()).getInitiatingPackageName();
                if (NVYHbAY.yDLVZ().getPackageManager().getInstallSourceInfo(packageName).getInitiatingPackageSigningInfo() == null && Intrinsics.areEqual(initiatingPackageName, "com.android.shell")) {
                    return installerPackageName + "|signatureOfInstaller is null";
                }
            }
            return "SAFE";
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ScanUtils", e10.toString(), e10);
            return "SAFE";
        }
    }

    public static String bJd1xA(Context context, String requiredString) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requiredString, "requiredString");
        tf9n8a5.SFMiYa.eszJ2B0a.zDWsfFRp(context);
        if (tf9n8a5.H8UuVVi.aXYSYCVY(requiredString).length() != 0 && !tf9n8a5.H8UuVVi.aXYSYCVY(requiredString).equals(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL)) {
            return tf9n8a5.H8UuVVi.aXYSYCVY(requiredString);
        }
        NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
        if (Intrinsics.areEqual(requiredString, nativeInteractor.str12())) {
            return nativeInteractor.str36();
        }
        if (Intrinsics.areEqual(requiredString, nativeInteractor.str10())) {
            return nativeInteractor.str37();
        }
        if (Intrinsics.areEqual(requiredString, nativeInteractor.str28())) {
            return nativeInteractor.str38();
        }
        if (Intrinsics.areEqual(requiredString, nativeInteractor.str9())) {
            return nativeInteractor.str39();
        }
        if (Intrinsics.areEqual(requiredString, nativeInteractor.str3())) {
            return nativeInteractor.str40();
        }
        return Intrinsics.areEqual(requiredString, nativeInteractor.str307()) ? nativeInteractor.str308() : "";
    }

    public static void baBvqf(Rule ruleObject) {
        Intrinsics.checkNotNullParameter(ruleObject, "ruleObject");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new AM305(ruleObject, null), 2, null);
    }

    public static void bsO5Vo(Response response, Rule rule) {
        Integer vulnerabilityCode;
        Integer vulnerabilityCode2 = response.getVulnerabilityCode();
        if (vulnerabilityCode2 != null && vulnerabilityCode2.intValue() == 215) {
            LogUtil.INSTANCE.getClass();
            p104db.ItX6BnZf itX6BnZf = p104db.ItX6BnZf.zDWsfFRp;
            Intrinsics.checkNotNull(itX6BnZf);
            itX6BnZf.rjljd6i(rule, "SecondScreen");
            return;
        }
        Integer vulnerabilityCode3 = response.getVulnerabilityCode();
        if (vulnerabilityCode3 != null && vulnerabilityCode3.intValue() == 44) {
            ArrayList arrayList = ANa7XE.osx7Pl0E;
            LogUtil logUtil = LogUtil.INSTANCE;
            Objects.toString(arrayList);
            logUtil.getClass();
            mK94T(rule, arrayList);
            return;
        }
        Integer vulnerabilityCode4 = response.getVulnerabilityCode();
        if (vulnerabilityCode4 != null && vulnerabilityCode4.intValue() == 35) {
            ArrayList arrayList2 = ANa7XE.ivfTYNl;
            LogUtil logUtil2 = LogUtil.INSTANCE;
            Objects.toString(arrayList2);
            logUtil2.getClass();
            mK94T(rule, arrayList2);
            return;
        }
        Integer vulnerabilityCode5 = response.getVulnerabilityCode();
        if ((vulnerabilityCode5 == null || vulnerabilityCode5.intValue() != 12) && ((vulnerabilityCode = response.getVulnerabilityCode()) == null || vulnerabilityCode.intValue() != 1089 || Build.VERSION.SDK_INT >= 30)) {
            Ic4QO ic4QO = N5ObrQe.b21f;
            Intrinsics.checkNotNull(ic4QO);
            ic4QO.d3penA(response);
            return;
        }
        LogUtil logUtil3 = LogUtil.INSTANCE;
        Gq.JQAVH jqavh = Gq.MY3jR.zDWsfFRp;
        logUtil3.getClass();
        Integer numValueOf = Integer.valueOf(rule.getRuleid());
        String title = rule.getTitle();
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        String strBJd1xA = bJd1xA(NVYHbAY.yDLVZ(), NativeInteractor.INSTANCE.str9());
        String msg = rule.getMsg();
        String ruleaction = rule.getRuleaction();
        String str = Gq.MY3jR.osx7Pl0E;
        String shortdescription = rule.getShortdescription();
        String recommendation = rule.getRecommendation();
        String redirecturl = rule.getRedirecturl();
        Intrinsics.checkNotNull(redirecturl);
        Response response2 = new Response(numValueOf, title, strBJd1xA, msg, ruleaction, str, shortdescription, recommendation, redirecturl, rule.getForceCloseTime(), rule.getClearDataFlag(), null, rule.getRuleMessage());
        Ic4QO ic4QO2 = N5ObrQe.b21f;
        Intrinsics.checkNotNull(ic4QO2);
        ic4QO2.d3penA(response2);
    }

    public static String bzHsCEa() {
        String str;
        String string = uYRSwDm;
        if (string == null) {
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            string = Settings.Secure.getString(NVYHbAY.yDLVZ().getContentResolver(), "android_id");
            uYRSwDm = string;
        }
        SimpleDateFormat simpleDateFormat = uTIfLNK0;
        synchronized (simpleDateFormat) {
            str = simpleDateFormat.format(new Date());
        }
        return string + "_" + str + "_4.29.3";
    }

    public static void c1pvtY(Rule rule, Activity activity, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(activity, "activity");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new Db8eU7XV(rule, activity, context, null), 2, null);
    }

    public static ApplicationInfo cNOKsX(String str) {
        try {
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            PackageManager packageManager = NVYHbAY.yDLVZ().getPackageManager();
            Intrinsics.checkNotNull(str);
            return packageManager.getPackageInfo(str, 0).applicationInfo;
        } catch (PackageManager.NameNotFoundException e10) {
            LogUtil.INSTANCE.error("ScanUtils", e10.toString(), e10);
            return null;
        }
    }

    public static boolean ceTXybVl(PackageInfo pkgInfo) {
        Intrinsics.checkNotNullParameter(pkgInfo, "pkgInfo");
        ApplicationInfo applicationInfo = pkgInfo.applicationInfo;
        Intrinsics.checkNotNull(applicationInfo);
        return (applicationInfo.flags & 1) != 0;
    }

    public static boolean cn2fu() {
        LogUtil.INSTANCE.getClass();
        qLLw0g = true;
        ChannelDetails channelDetails = N5ObrQe.sf5h;
        ClientInfo clientInfo = N5ObrQe.tJtGp6b;
        if (channelDetails == null || clientInfo == null) {
            return false;
        }
        if (N5ObrQe.m0dJLJ4) {
            n84TFkA9(9002, NativeInteractor.INSTANCE.strSSL());
        }
        if (!Intrinsics.areEqual(channelDetails.getApppackage(), clientInfo.getPackageName())) {
            n84TFkA9(9003, NativeInteractor.INSTANCE.str5());
            return false;
        }
        if (channelDetails.getCliid() != clientInfo.getClientId()) {
            n84TFkA9(9004, NativeInteractor.INSTANCE.str389());
            return false;
        }
        if (channelDetails.getChnid() != clientInfo.getChannelId()) {
            n84TFkA9(9005, NativeInteractor.INSTANCE.str388());
            return false;
        }
        if (!Intrinsics.areEqual(channelDetails.getAppname(), clientInfo.getAppName())) {
            n84TFkA9(9006, NativeInteractor.INSTANCE.str4());
            return false;
        }
        if (!Intrinsics.areEqual(channelDetails.getLicensekey(), clientInfo.getChannelLicenseKey())) {
            n84TFkA9(9007, NativeInteractor.INSTANCE.str6());
            return false;
        }
        if (Intrinsics.areEqual(channelDetails.getPassword(), clientInfo.getPassword())) {
            return true;
        }
        n84TFkA9(9008, NativeInteractor.INSTANCE.str7());
        return false;
    }

    public static final boolean d3penA(String str, String str2) {
        List listSplit$default = StringsKt.split$default((CharSequence) str2, new String[]{"."}, false, 0, 6, (Object) null);
        List listSplit$default2 = StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null);
        int i10 = Integer.parseInt((String) listSplit$default.get(0));
        int i11 = Integer.parseInt((String) listSplit$default2.get(0));
        int i12 = Integer.parseInt((String) listSplit$default.get(1));
        int i13 = Integer.parseInt((String) listSplit$default2.get(1));
        if (str2.equals(str)) {
            return false;
        }
        if (i11 > i10) {
            return true;
        }
        if (((String) listSplit$default2.get(0)).equals(listSplit$default.get(0))) {
            if (i13 > i12) {
                return true;
            }
            if (i13 == i12) {
                if (listSplit$default2.size() == 3 && listSplit$default.size() == 3) {
                    if (Integer.parseInt((String) listSplit$default2.get(2)) > Integer.parseInt((String) listSplit$default.get(2))) {
                        return true;
                    }
                }
                if (listSplit$default2.size() == 3 && listSplit$default.size() == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    public static NetworkCapabilities dUI84(ConnectivityManager connectivityManager) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null) {
                return null;
            }
            Intrinsics.checkNotNull(activeNetwork);
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
            if (networkCapabilities == null || !networkCapabilities.hasTransport(1)) {
                networkCapabilities = null;
            }
            objM429constructorimpl = Result.m429constructorimpl(networkCapabilities);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanUtils", thM432exceptionOrNullimpl.toString(), null, 4, null);
        }
        return (NetworkCapabilities) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
    }

    public static void dhljW(Context mcontext, Rule rule) {
        Intrinsics.checkNotNullParameter(mcontext, "mcontext");
        Intrinsics.checkNotNullParameter(rule, "rule");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new ZTkvew3(rule, mcontext, null), 2, null);
    }

    public static void e13FQ6() {
        Object objM429constructorimpl;
        Object objM429constructorimpl2;
        Object objM429constructorimpl3;
        try {
            Result.Companion companion = Result.INSTANCE;
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Object systemService = NVYHbAY.yDLVZ().getSystemService("connectivity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            objM429constructorimpl = Result.m429constructorimpl((ConnectivityManager) systemService);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = null;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) objM429constructorimpl;
        if (connectivityManager == null) {
            return;
        }
        synchronized (aXYSYCVY) {
            try {
                IFn8JoK iFn8JoK = eLbhX59K;
                if (iFn8JoK != null) {
                    try {
                        connectivityManager.unregisterNetworkCallback(iFn8JoK);
                        objM429constructorimpl2 = Result.m429constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th3) {
                        Result.Companion companion3 = Result.INSTANCE;
                        objM429constructorimpl2 = Result.m429constructorimpl(ResultKt.createFailure(th3));
                    }
                    Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl2);
                    if (thM432exceptionOrNullimpl != null) {
                        LogUtil.error$default(LogUtil.INSTANCE, "ScanUtils", thM432exceptionOrNullimpl.toString(), null, 4, null);
                    }
                    Result.m428boximpl(objM429constructorimpl2);
                }
                eLbhX59K = null;
                CadWAic cadWAic = zDWsfFRp;
                if (cadWAic != null) {
                    try {
                        connectivityManager.unregisterNetworkCallback(cadWAic);
                        objM429constructorimpl3 = Result.m429constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th4) {
                        Result.Companion companion4 = Result.INSTANCE;
                        objM429constructorimpl3 = Result.m429constructorimpl(ResultKt.createFailure(th4));
                    }
                    Throwable thM432exceptionOrNullimpl2 = Result.m432exceptionOrNullimpl(objM429constructorimpl3);
                    if (thM432exceptionOrNullimpl2 != null) {
                        LogUtil.error$default(LogUtil.INSTANCE, "ScanUtils", thM432exceptionOrNullimpl2.toString(), null, 4, null);
                    }
                    Result.m428boximpl(objM429constructorimpl3);
                }
                zDWsfFRp = null;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    public static void eImdmIyv(final Rule ruleItem, String result) {
        xu.N1vNRFSd n1vNRFSd;
        Intrinsics.checkNotNullParameter(ruleItem, "ruleItem");
        Intrinsics.checkNotNullParameter(result, "result");
        try {
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            if (N5ObrQe.wcGR8U != null) {
                AttestationResponse attestationResponse = N5ObrQe.wcGR8U;
                Intrinsics.checkNotNull(attestationResponse);
                if (Intrinsics.areEqual(attestationResponse.getAttestationResInfo(), NativeInteractor.INSTANCE.str305()) && AttestationHelper.INSTANCE.getCertificateException().length() == 0) {
                    return;
                }
            }
            List listSplit$default = StringsKt.split$default((CharSequence) result, new String[]{"|-|"}, false, 0, 6, (Object) null);
            String str = (String) (4 < listSplit$default.size() ? listSplit$default.get(4) : p497q7.SFMiYa.SMS_CONSENT_LIST_V2);
            if (Intrinsics.areEqual(str, p497q7.SFMiYa.SMS_CONSENT_LIST_V2)) {
                ANa7XE.dUI84.clear();
                if (ANa7XE.pGHyP() && (n1vNRFSd = V9.CuakH3s9.pXVfQS) != null && n1vNRFSd.fdmP9GD.size() != 0) {
                    n1vNRFSd.fdmP9GD.clear();
                    Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                    Intrinsics.checkNotNull(currentActivity);
                    currentActivity.runOnUiThread(new Runnable() { // from class: Z9.TEyEX
                        @Override // java.lang.Runnable
                        public final void run() {
                            Ncz6mJ.eLbhX59K(ruleItem);
                        }
                    });
                }
                oyaOvpOs(ruleItem.getRuleid(), ruleItem);
                return;
            }
            ANa7XE.dUI84.clear();
            ArrayList arrayListRD35B = rD35B(str);
            int size = arrayListRD35B.size();
            int i10 = 0;
            int i11 = 0;
            while (i11 < size) {
                Object obj = arrayListRD35B.get(i11);
                i11++;
                String str2 = (String) obj;
                ArrayList arrayList = ANa7XE.dUI84;
                if (!arrayList.contains(str2)) {
                    arrayList.add(str2);
                }
            }
            if (ANa7XE.pGHyP()) {
                final xu.N1vNRFSd n1vNRFSd2 = V9.CuakH3s9.pXVfQS;
                if (n1vNRFSd2 != null) {
                    ArrayList arrayList2 = ANa7XE.dUI84;
                    if (!arrayList2.isEmpty()) {
                        n1vNRFSd2.fdmP9GD.clear();
                        int size2 = arrayList2.size();
                        while (i10 < size2) {
                            Object obj2 = arrayList2.get(i10);
                            i10++;
                            String str3 = (String) obj2;
                            if (!n1vNRFSd2.fdmP9GD.contains(str3)) {
                                n1vNRFSd2.fdmP9GD.add(str3);
                            }
                        }
                        Activity currentActivity2 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                        Intrinsics.checkNotNull(currentActivity2);
                        currentActivity2.runOnUiThread(new Runnable() { // from class: Z9.XVd5q
                            @Override // java.lang.Runnable
                            public final void run() {
                                Ncz6mJ.z3luKc(n1vNRFSd2);
                            }
                        });
                    }
                }
            } else {
                Ic4QO ic4QO = N5ObrQe.b21f;
                Intrinsics.checkNotNull(ic4QO);
                final xu.N1vNRFSd n1vNRFSd3 = ic4QO.q1ORKN;
                if (n1vNRFSd3 != null) {
                    n1vNRFSd3.fdmP9GD.clear();
                    ArrayList arrayList3 = ANa7XE.dUI84;
                    int size3 = arrayList3.size();
                    while (i10 < size3) {
                        Object obj3 = arrayList3.get(i10);
                        i10++;
                        String str4 = (String) obj3;
                        if (!n1vNRFSd3.fdmP9GD.contains(str4)) {
                            n1vNRFSd3.fdmP9GD.add(str4);
                        }
                    }
                    Activity currentActivity3 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                    if (currentActivity3 != null) {
                        currentActivity3.runOnUiThread(new Runnable() { // from class: Z9.FgkUs1
                            @Override // java.lang.Runnable
                            public final void run() {
                                Ncz6mJ.jQ1un5PA(n1vNRFSd3);
                            }
                        });
                    }
                }
            }
            if (ANa7XE.hOK23P5()) {
                aB0u11(ruleItem.getRuleid(), ANa7XE.dUI84);
            }
            NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
            AttestationResponse attestationResponse2 = N5ObrQe.wcGR8U;
            xAepMXB(ruleItem, (attestationResponse2 != null ? attestationResponse2.getAttestationResInfo() : null) + "|" + result);
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanUtils", e10.toString(), null, 4, null);
        }
    }

    public static final void eLbhX59K(Rule ruleItem) {
        Intrinsics.checkNotNullParameter(ruleItem, "$ruleItem");
        if (Intrinsics.areEqual(ruleItem.getRuleaction(), NativeInteractor.INSTANCE.str37())) {
            ArrayList arrayList = V9.CuakH3s9.eLbhX59K;
            V9.D4KLUvX.osx7Pl0E().setVisibility(8);
            ConstraintLayout constraintLayout = V9.CuakH3s9.uYRSwDm;
            if (constraintLayout == null) {
                return;
            }
            constraintLayout.setVisibility(0);
        }
    }

    public static void eTQUrp(final Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            LogUtil logUtil = LogUtil.INSTANCE;
            Objects.toString(activity);
            logUtil.getClass();
            activity.runOnUiThread(new Runnable() { // from class: Z9.IWF8xU2q
                @Override // java.lang.Runnable
                public final void run() {
                    Ncz6mJ.tV9jQB5(activity);
                }
            });
        } catch (Exception e10) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            e10.getMessage();
            logUtil2.getClass();
            Unit.INSTANCE.toString();
        }
    }

    public static final boolean egsKh(Context context) {
        try {
            Object systemService = context.getSystemService("connectivity");
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            LinkProperties linkProperties = connectivityManager != null ? connectivityManager.getLinkProperties(connectivityManager != null ? connectivityManager.getActiveNetwork() : null) : null;
            return (linkProperties != null ? linkProperties.getHttpProxy() : null) != null;
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanUtils", e10.toString(), null, 4, null);
            return false;
        }
    }

    public static void elpzZmY(NetworkCapabilities networkCapabilities) {
        String str;
        try {
            TransportInfo transportInfo = networkCapabilities.getTransportInfo();
            WifiInfo wifiInfo = transportInfo instanceof WifiInfo ? (WifiInfo) transportInfo : null;
            if (wifiInfo == null) {
                LogUtil.INSTANCE.getClass();
                return;
            }
            int currentSecurityType = wifiInfo.getCurrentSecurityType();
            if (currentSecurityType == 0) {
                str = "Open";
            } else if (currentSecurityType == 1) {
                str = "WEP";
            } else if (currentSecurityType == 2) {
                str = "WPA/WPA2-Personal";
            } else if (currentSecurityType == 3) {
                str = "WPA/WPA2-Enterprise";
            } else if (currentSecurityType == 4) {
                str = "WPA3-Personal";
            } else if (currentSecurityType != 6) {
                str = currentSecurityType != 9 ? SDKConstants.UI_LOGGER_TRANACTION_STATUS_UNKNOWN : "WPA3-Enterprise";
            } else {
                str = "Enhanced Open";
            }
            int i10 = 0;
            if (!StringsKt.contains$default((CharSequence) str, (CharSequence) "WPA", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) str, (CharSequence) "WEP", false, 2, (Object) null)) {
                String str2 = "capabilities:" + str;
                ArrayList arrayList = N5ObrQe.jVotww;
                int size = arrayList.size();
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    Rule rule = (Rule) obj;
                    if (Intrinsics.areEqual(rule.getMethodname(), "wifiSecurity")) {
                        xAepMXB(rule, str2);
                        return;
                    }
                }
                return;
            }
            oyaOvpOs(43, null);
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanUtils", e10.toString(), null, 4, null);
        }
    }

    public static CauUmC6J eszJ2B0a() {
        return yxejkub;
    }

    public static String f4bPf(Context application) {
        NetworkCapabilities networkCapabilities;
        Intrinsics.checkNotNullParameter(application, "application");
        try {
            Object systemService = application.getSystemService("connectivity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
                return null;
            }
            if (networkCapabilities.hasTransport(1)) {
                return "wifi";
            }
            if (networkCapabilities.hasTransport(0)) {
                return "mobileData";
            }
            if (networkCapabilities.hasTransport(3)) {
                return "ethernet";
            }
            if (networkCapabilities.hasTransport(2)) {
                return "bluetooth";
            }
            return networkCapabilities.hasTransport(4) ? "VPN" : String.valueOf(networkCapabilities);
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ScanUtils", "Error: " + e10, e10);
            return null;
        }
    }

    public static void fIz14cTt(Rule ruleObject) {
        Intrinsics.checkNotNullParameter(ruleObject, "ruleObject");
        try {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new MY3jR(ruleObject, null), 2, null);
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ScanUtils", e10.toString(), e10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void fk0tr(Ref.ObjectRef errorAlertDialog) {
        Intrinsics.checkNotNullParameter(errorAlertDialog, "$errorAlertDialog");
        AppProtecttInteractor.Companion companion = AppProtecttInteractor.INSTANCE;
        Activity currentActivity = companion.getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity);
        if (currentActivity.isFinishing()) {
            return;
        }
        T t10 = errorAlertDialog.element;
        Intrinsics.checkNotNull(t10);
        ((AlertDialog) t10).show();
        if (((AlertDialog) errorAlertDialog.element).isShowing()) {
            return;
        }
        ((AlertDialog) errorAlertDialog.element).dismiss();
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.HOME");
        intent.addCategory("android.intent.category.DEFAULT");
        intent.setFlags(67108864);
        Activity currentActivity2 = companion.getCurrentActivity();
        if (currentActivity2 != null) {
            currentActivity2.startActivity(intent);
        }
        Iterator<Activity> it2 = companion.getAddRunningActivity().iterator();
        while (it2.hasNext()) {
            it2.next().finish();
        }
        Activity currentActivity3 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
        if (currentActivity3 != null) {
            currentActivity3.finish();
        }
        System.exit(0);
        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }

    public static void gA0EO(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new QeEV5ji(msg, null), 2, null);
    }

    public static NtODj gGesuy64() {
        return mTWLV;
    }

    public static void gOqrBax(Context context, Rule ruleObject) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ruleObject, "ruleObject");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new MNBnd(ruleObject, context, null), 2, null);
    }

    public static void gbFHS2(Rule ruleObject) {
        Intrinsics.checkNotNullParameter(ruleObject, "ruleObject");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new XDcqeica(ruleObject, null), 2, null);
    }

    public static void h50zL1N(Rule mtName) {
        Intrinsics.checkNotNullParameter(mtName, "mtName");
        try {
            AppProtecttInteractor.Companion companion = AppProtecttInteractor.INSTANCE;
            if (companion.getCurrentActivity() != null) {
                if (Build.VERSION.SDK_INT >= 31) {
                    Activity currentActivity = companion.getCurrentActivity();
                    Intrinsics.checkNotNull(currentActivity);
                    currentActivity.getWindow().setHideOverlayWindows(true);
                }
                Activity currentActivity2 = companion.getCurrentActivity();
                Intrinsics.checkNotNull(currentActivity2);
                View rootView = currentActivity2.getWindow().getDecorView().getRootView();
                N5ObrQe.mF08x5 = mtName;
                rootView.setFilterTouchesWhenObscured(true);
                rootView.setOnTouchListener(jAM6dcNA);
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ScanUtils", "detectScreenOverlay::Error: " + e10, e10);
        }
    }

    public static void hFmLjv(Context context, Rule ruleObject) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ruleObject, "ruleObject");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new S9Hj6Bxi(ruleObject, context, null), 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0071  */
    public static void hOK23P5(Rule rule) {
        int[] intArray;
        int[] intArray2;
        Intrinsics.checkNotNullParameter(rule, "rule");
        List<Params> addparmsList = rule.getAddparmsList();
        if (addparmsList != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it2 = addparmsList.iterator();
            while (it2.hasNext()) {
                String addpar1 = ((Params) it2.next()).getAddpar1();
                Integer intOrNull = addpar1 != null ? StringsKt.toIntOrNull(addpar1) : null;
                if (intOrNull != null) {
                    arrayList.add(intOrNull);
                }
            }
            intArray = CollectionsKt.toIntArray(arrayList);
            if (intArray == null) {
                intArray = new int[0];
            }
        } else {
            intArray = new int[0];
        }
        List<Params> addparmsList2 = rule.getAddparmsList();
        if (addparmsList2 != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it3 = addparmsList2.iterator();
            while (it3.hasNext()) {
                String addpar2 = ((Params) it3.next()).getAddpar2();
                Integer intOrNull2 = addpar2 != null ? StringsKt.toIntOrNull(addpar2) : null;
                if (intOrNull2 != null) {
                    arrayList2.add(intOrNull2);
                }
            }
            intArray2 = CollectionsKt.toIntArray(arrayList2);
            if (intArray2 == null) {
                intArray2 = new int[0];
            }
        } else {
            intArray2 = new int[0];
        }
        LogUtil logUtil = LogUtil.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(Arrays.toString(intArray), "toString(...)");
        logUtil.getClass();
        Intrinsics.checkNotNullExpressionValue(Arrays.toString(intArray2), "toString(...)");
        NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
        nativeInteractor.kf27ng(intArray);
        nativeInteractor.pw95dh(intArray2);
    }

    public static void htsFy(Rule rule) {
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        AttestationResponse attestationResponse = N5ObrQe.wcGR8U;
        Intrinsics.checkNotNull(attestationResponse);
        String attestationResInfo = attestationResponse.getAttestationResInfo();
        if (Intrinsics.areEqual(attestationResInfo, NativeInteractor.INSTANCE.str305())) {
            oyaOvpOs(rule.getRuleid(), rule);
            LogUtil.INSTANCE.getClass();
            return;
        }
        LogUtil.INSTANCE.getClass();
        if (attestationResInfo != null && StringsKt.contains$default((CharSequence) attestationResInfo, (CharSequence) "ProviderException", false, 2, (Object) null)) {
            oyaOvpOs(rule.getRuleid(), rule);
            return;
        }
        xAepMXB(rule, attestationResInfo + "#" + ANa7XE.xAepMXB());
    }

    public static String iQPti() {
        String host;
        try {
            ArrayList arrayList = new ArrayList();
            String property = System.getProperty("http.proxyHost");
            if (property != null) {
                arrayList.add(property);
            }
            String property2 = System.getProperty("http.proxyPort");
            if (property2 != null) {
                arrayList.add(property2);
            }
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Object systemService = NVYHbAY.yDLVZ().getSystemService("connectivity");
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            LinkProperties linkProperties = connectivityManager != null ? connectivityManager.getLinkProperties(connectivityManager != null ? connectivityManager.getActiveNetwork() : null) : null;
            ProxyInfo httpProxy = linkProperties != null ? linkProperties.getHttpProxy() : null;
            if (httpProxy != null && (host = httpProxy.getHost()) != null) {
                arrayList.add(host);
            }
            arrayList.add(String.valueOf(httpProxy != null ? Integer.valueOf(httpProxy.getPort()) : null));
            LogUtil logUtil = LogUtil.INSTANCE;
            arrayList.toString();
            logUtil.getClass();
            return arrayList.toString();
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanUtils", e10.toString(), null, 4, null);
            return "";
        }
    }

    public static boolean ivfTYNl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Object systemService = context.getSystemService("location");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.location.LocationManager");
            LocationManager locationManager = (LocationManager) systemService;
            return locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled("network");
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ScanUtils", "Exception :: " + e10.getMessage(), e10);
            return false;
        }
    }

    public static final ZipEntry jAM6dcNA() {
        try {
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            ApplicationInfo applicationInfo = NVYHbAY.yDLVZ().getPackageManager().getApplicationInfo(NVYHbAY.yDLVZ().getPackageName(), 0);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
            return new ZipFile(new File(applicationInfo.sourceDir)).getEntry("META-INF/MANIFEST.MF");
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanUtils", e10.toString(), null, 4, null);
            return null;
        }
    }

    public static void jNLC3lHE(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new FKpFo(rule, null), 2, null);
    }

    public static final void jQ1un5PA(xu.N1vNRFSd it2) {
        Intrinsics.checkNotNullParameter(it2, "$it");
        it2.notifyDataSetChanged();
    }

    public static void jdF33N(NetworkCapabilities networkCapabilities) {
        try {
            TransportInfo transportInfo = networkCapabilities.getTransportInfo();
            WifiInfo wifiInfo = transportInfo instanceof WifiInfo ? (WifiInfo) transportInfo : null;
            if (wifiInfo == null) {
                LogUtil.INSTANCE.getClass();
                return;
            }
            String str = wifiInfo.getCurrentSecurityType() == 0 ? "Open" : "Protected";
            LogUtil.INSTANCE.getClass();
            int i10 = 0;
            if (!StringsKt.contains$default((CharSequence) str, (CharSequence) "Open", false, 2, (Object) null)) {
                oyaOvpOs(1022, null);
                return;
            }
            String str2 = "capabilities:" + str;
            ArrayList arrayList = N5ObrQe.jVotww;
            int size = arrayList.size();
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                Rule rule = (Rule) obj;
                if (Intrinsics.areEqual(rule.getMethodname(), "detectopenwifi")) {
                    xAepMXB(rule, str2);
                    return;
                }
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanUtils", e10.toString(), null, 4, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00a3  */
    public static void k1RnCK1W(Rule rule) {
        Integer numValueOf;
        Integer intOrNull;
        Object obj;
        Intrinsics.checkNotNullParameter(rule, "rule");
        try {
            try {
                try {
                    NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                    int i10 = Settings.System.getInt(NVYHbAY.yDLVZ().getContentResolver(), "screen_off_timeout");
                    numValueOf = i10 > 0 ? Integer.valueOf(i10 / 1000) : null;
                } catch (Exception e10) {
                    LogUtil.INSTANCE.error("ScanUtils", "Failed to read screen timeout", e10);
                }
            } catch (Settings.SettingNotFoundException e11) {
                LogUtil.INSTANCE.error("ScanUtils", "Screen timeout setting not found", e11);
            }
            if (numValueOf == null) {
                xAepMXB(rule, "STO:false|DTS=null");
                return;
            }
            List<Params> addparmsList = rule.getAddparmsList();
            if (addparmsList != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<T> it2 = addparmsList.iterator();
                while (it2.hasNext()) {
                    String addpar1 = ((Params) it2.next()).getAddpar1();
                    String string = addpar1 != null ? StringsKt.trim((CharSequence) addpar1).toString() : null;
                    if (string != null) {
                        arrayList.add(string);
                    }
                }
                int size = arrayList.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size) {
                        obj = null;
                        break;
                    }
                    obj = arrayList.get(i11);
                    i11++;
                    String str = (String) obj;
                    if (!StringsKt.isBlank(str) && !Intrinsics.areEqual(str, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER)) {
                        break;
                    }
                }
                String str2 = (String) obj;
                if (str2 == null || (intOrNull = StringsKt.toIntOrNull(str2)) == null || intOrNull.intValue() <= 0) {
                    intOrNull = null;
                }
            } else {
                intOrNull = null;
            }
            if (intOrNull == null) {
                xAepMXB(rule, "screenTimeout:true|" + numValueOf + "|MS=null");
                return;
            }
            if (numValueOf.intValue() <= intOrNull.intValue()) {
                oyaOvpOs(rule.getRuleid(), null);
                return;
            }
            xAepMXB(rule, "STO:true|" + numValueOf + "|MS:" + intOrNull);
        } catch (Exception e12) {
            LogUtil.INSTANCE.error("ScanUtils", "Failed in screen timeout", e12);
        }
    }

    public static boolean kOOHmYh(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Object systemService = context.getApplicationContext().getSystemService("connectivity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            if (connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork()) != null) {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                Intrinsics.checkNotNull(networkCapabilities);
                if (networkCapabilities.hasTransport(1)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            e10.toString();
            logUtil.getClass();
            return false;
        }
    }

    public static String m7KrVcu() {
        try {
            return vu.U080F.aXYSYCVY("", "app_protectt_dateTimeForRuleConfigAPI").toString() + "|-|" + KeEzd6Yp.qLLw0g;
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanUtils", e10.toString(), null, 4, null);
            return "";
        }
    }

    public static void mK94T(Rule rule, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        Gson gson = new Gson();
        String str = (String) CollectionsKt.first((List) arrayList);
        NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
        HashMap map = (HashMap) gson.fromJson(str, nativeInteractor.getCommonTypeObj());
        ArrayList arrayListSVizei = ANa7XE.sVizei();
        Set setKeySet = map.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        if (arrayListSVizei.contains(CollectionsKt.first(setKeySet))) {
            Integer numValueOf = Integer.valueOf(rule.getRuleid());
            String title = rule.getTitle();
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            String strBJd1xA = bJd1xA(NVYHbAY.yDLVZ(), nativeInteractor.str9());
            String msg = rule.getMsg();
            String ruleaction = rule.getRuleaction();
            String str2 = (String) CollectionsKt.first((List) arrayList);
            String shortdescription = rule.getShortdescription();
            String recommendation = rule.getRecommendation();
            String redirecturl = rule.getRedirecturl();
            Intrinsics.checkNotNull(redirecturl);
            Response response = new Response(numValueOf, title, strBJd1xA, msg, ruleaction, str2, shortdescription, recommendation, redirecturl, rule.getForceCloseTime(), rule.getClearDataFlag(), null, rule.getRuleMessage());
            Ic4QO ic4QO = N5ObrQe.b21f;
            Intrinsics.checkNotNull(ic4QO);
            ic4QO.d3penA(response);
        }
    }

    public static LinkedHashMap mTWLV(Context context, ArrayList packageNames) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageNames, "packageNames");
        PackageManager packageManager = context.getPackageManager();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = packageNames.size();
        int i10 = 0;
        while (i10 < size) {
            int i11 = i10 + 1;
            String str = (String) packageNames.get(i10);
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo(str, 134217728);
                ArrayList arrayList = new ArrayList();
                if (Build.VERSION.SDK_INT >= 28) {
                    SigningInfo signingInfo = packageInfo.signingInfo;
                    Intrinsics.checkNotNull(signingInfo);
                    Signature[] apkContentsSigners = signingInfo.hasMultipleSigners() ? signingInfo.getApkContentsSigners() : signingInfo.getSigningCertificateHistory();
                    Intrinsics.checkNotNull(apkContentsSigners);
                    for (Signature signature : apkContentsSigners) {
                        byte[] byteArray = signature.toByteArray();
                        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                        arrayList.add(uTIfLNK0(byteArray));
                    }
                } else {
                    Signature[] signatureArr = packageInfo.signatures;
                    if (signatureArr != null) {
                        for (Signature signature2 : signatureArr) {
                            byte[] byteArray2 = signature2.toByteArray();
                            Intrinsics.checkNotNullExpressionValue(byteArray2, "toByteArray(...)");
                            arrayList.add(uTIfLNK0(byteArray2));
                        }
                    }
                }
                linkedHashMap.put(str, arrayList);
            } catch (PackageManager.NameNotFoundException e10) {
                LogUtil.error$default(LogUtil.INSTANCE, "ScanUtils", e10.toString(), null, 4, null);
            }
            i10 = i11;
        }
        return linkedHashMap;
    }

    public static void myMyVU(Rule ruleObject) {
        Intrinsics.checkNotNullParameter(ruleObject, "ruleObject");
        Kuh1mAB7 kuh1mAB7 = (Kuh1mAB7) rtsRj.getValue();
        kuh1mAB7.getClass();
        Intrinsics.checkNotNullParameter(ruleObject, "ruleObject");
        kuh1mAB7.dUI84 = ruleObject;
        if (!kuh1mAB7.osx7Pl0E.compareAndSet(false, true)) {
            kuh1mAB7.eLbhX59K.invoke("INTERNET_CALL_MONITOR", "Already monitoring internet call");
            return;
        }
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = kuh1mAB7.rjljd6i;
        if (iDClkQ0 != null) {
            kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        kuh1mAB7.rjljd6i = kotlinx.coroutines.Lx1jI.zDWsfFRp(kuh1mAB7.ivfTYNl, null, null, new EzDLb(kuh1mAB7, null), 3, null);
    }

    public static void n84TFkA9(int i10, final String errorMessage) {
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        SIEW.ihueSqAL(i10, errorMessage);
        Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity);
        currentActivity.runOnUiThread(new Runnable() { // from class: Z9.A1EmNsWL
            @Override // java.lang.Runnable
            public final void run() {
                Ncz6mJ.supclA(errorMessage);
            }
        });
    }

    public static void nZaGFW(Context context) {
        Object objM429constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!kOOHmYh(context)) {
            oyaOvpOs(43, null);
            LogUtil.INSTANCE.getClass();
            return;
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 31) {
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            if (!ivfTYNl(NVYHbAY.yDLVZ())) {
                LogUtil.INSTANCE.getClass();
                return;
            }
            if (fc6oya3h.RFQ3AA8.eszJ2B0a(NVYHbAY.yDLVZ(), "android.permission.ACCESS_FINE_LOCATION") != 0 || fc6oya3h.RFQ3AA8.eszJ2B0a(NVYHbAY.yDLVZ(), "android.permission.ACCESS_COARSE_LOCATION") != 0) {
                LogUtil.INSTANCE.getClass();
                return;
            }
            Context context2 = NVYHbAY.yDLVZ();
            Intrinsics.checkNotNullParameter(context2, "context");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new PGzD6265(context2, null), 3, null);
            return;
        }
        NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
        Context context3 = NVYHbAY.yDLVZ();
        Intrinsics.checkNotNullParameter(context3, "context");
        if (i10 < 31) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            Object systemService = context3.getSystemService("connectivity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            objM429constructorimpl = Result.m429constructorimpl((ConnectivityManager) systemService);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanUtils", thM432exceptionOrNullimpl.toString(), null, 4, null);
            return;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) objM429constructorimpl;
        synchronized (aXYSYCVY) {
            if (zDWsfFRp == null) {
                CadWAic cadWAic = new CadWAic();
                zDWsfFRp = cadWAic;
                try {
                    connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), cadWAic);
                } catch (Exception e10) {
                    zDWsfFRp = null;
                    LogUtil.error$default(LogUtil.INSTANCE, "ScanUtils", e10.toString(), null, 4, null);
                }
            }
            Unit unit = Unit.INSTANCE;
        }
        NetworkCapabilities networkCapabilitiesDUI84 = dUI84(connectivityManager);
        if (networkCapabilitiesDUI84 != null) {
            elpzZmY(networkCapabilitiesDUI84);
        }
    }

    public static void nyeBEo(Context context, Rule rule) {
        Object obj;
        Intrinsics.checkNotNullParameter(rule, "rule");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayListOqgjooY = oqgjooY(context);
            LogUtil logUtil = LogUtil.INSTANCE;
            Objects.toString(arrayListOqgjooY);
            logUtil.getClass();
            if (arrayListOqgjooY.isEmpty()) {
                oyaOvpOs(rule.getRuleid(), rule);
                return;
            }
            List<Params> addparmsList = rule.getAddparmsList();
            if (addparmsList != null && !addparmsList.isEmpty()) {
                List<Params> addparmsList2 = rule.getAddparmsList();
                Intrinsics.checkNotNull(addparmsList2);
                for (Params params : addparmsList2) {
                    if (!CollectionsKt.contains(arrayList, params.getAddpar1())) {
                        String addpar1 = params.getAddpar1();
                        Intrinsics.checkNotNull(addpar1);
                        arrayList.add(addpar1);
                    }
                }
            }
            LogUtil logUtil2 = LogUtil.INSTANCE;
            arrayList.toString();
            logUtil2.getClass();
            ArrayList arrayList2 = new ArrayList();
            int size = arrayListOqgjooY.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj2 = arrayListOqgjooY.get(i10);
                i10++;
                String str = (String) obj2;
                if (!arrayList.isEmpty()) {
                    int size2 = arrayList.size();
                    int i11 = 0;
                    do {
                        if (i11 < size2) {
                            obj = arrayList.get(i11);
                            i11++;
                        }
                    } while (!StringsKt.contains$default((CharSequence) str, (CharSequence) obj, false, 2, (Object) null));
                }
                arrayList2.add(obj2);
            }
            if (arrayList2.isEmpty()) {
                oyaOvpOs(rule.getRuleid(), rule);
                return;
            }
            xAepMXB(rule, arrayListOqgjooY + "||" + arrayList);
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanUtils", e10.toString(), null, 4, null);
        }
    }

    public static boolean o2Yc6s8(String expireDateStr) {
        Intrinsics.checkNotNullParameter(expireDateStr, "expireDateStr");
        try {
            Date date = new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault()).parse(expireDateStr);
            if (date == null) {
                return false;
            }
            Date date2 = new Date();
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            calendar.add(5, -60);
            Date time = calendar.getTime();
            Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
            return date2.compareTo(time) >= 0;
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanUtils", e10.toString(), null, 4, null);
            return true;
        }
    }

    public static boolean oFBLnx7(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            ArrayList arrayList = new ArrayList();
            List<PackageInfo> listOsx7Pl0E = tf9n8a5.O4Wup9pT.eszJ2B0a.osx7Pl0E(context);
            int i10 = 0;
            for (PackageInfo packageInfo : listOsx7Pl0E) {
                if (listOsx7Pl0E.size() == 1 && packageInfo.packageName.equals(context.getPackageName())) {
                    return true;
                }
                if (!ceTXybVl(packageInfo)) {
                    i10++;
                    String packageName = packageInfo.packageName;
                    Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
                    arrayList.add(packageName);
                }
                if (i10 >= 3) {
                    return false;
                }
            }
            if (arrayList.size() == 1 && !ANa7XE.fIz14cTt(context)) {
                LogUtil.INSTANCE.getClass();
                return true;
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ScanUtils", e10.toString(), e10);
        }
        return false;
    }

    public static boolean oG3PNj() {
        try {
            if (Build.VERSION.SDK_INT < 30) {
                return true;
            }
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            return NVYHbAY.yDLVZ().checkCallingOrSelfPermission("android.permission.QUERY_ALL_PACKAGES") == 0;
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanUtils", e10.toString(), null, 4, null);
            return false;
        }
    }

    public static ArrayList oZuW0(int i10, ArrayList listOfPkgName) {
        Intent component;
        Intrinsics.checkNotNullParameter(listOfPkgName, "listOfPkgName");
        ArrayList arrayList = new ArrayList();
        int size = listOfPkgName.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = listOfPkgName.get(i11);
            i11++;
            String packagename = (String) obj;
            ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
            Intrinsics.checkNotNullParameter(packagename, "packagename");
            tf9n8a5.O4Wup9pT o4Wup9pT = tf9n8a5.O4Wup9pT.eszJ2B0a;
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            String strZDWsfFRp = tf9n8a5.O4Wup9pT.zDWsfFRp(NVYHbAY.yDLVZ(), packagename, null, null);
            if (i10 == 35) {
                component = new Intent().setComponent(new ComponentName("com.android.settings", "com.android.settings.DeviceAdminSettings"));
                Intrinsics.checkNotNullExpressionValue(component, "setComponent(...)");
            } else if (i10 != 44) {
                component = new Intent();
                component.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                component.setData(Uri.fromParts(p497q7.SFMiYa.KEY_PACKAGE, packagename, null));
            } else {
                component = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
            }
            arrayList.add(new HarmfulAppInfo(strZDWsfFRp, packagename, component));
        }
        return arrayList;
    }

    public static ArrayList oqgjooY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidCAStore");
            if (keyStore != null) {
                keyStore.load(null, null);
                Enumeration<String> enumerationAliases = keyStore.aliases();
                while (enumerationAliases.hasMoreElements()) {
                    String strNextElement = enumerationAliases.nextElement();
                    Intrinsics.checkNotNull(strNextElement, "null cannot be cast to non-null type kotlin.String");
                    String str = strNextElement;
                    if (!StringsKt.contains$default((CharSequence) str, (CharSequence) "system", false, 2, (Object) null)) {
                        Certificate certificate = keyStore.getCertificate(str);
                        Intrinsics.checkNotNull(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                        arrayList.add(((X509Certificate) certificate).getIssuerDN().getName());
                    }
                }
            }
        } catch (IOException e10) {
            LogUtil.INSTANCE.printException(e10);
        } catch (KeyStoreException e11) {
            LogUtil.INSTANCE.printException(e11);
        } catch (NoSuchAlgorithmException e12) {
            LogUtil.INSTANCE.printException(e12);
        } catch (CertificateException e13) {
            LogUtil.INSTANCE.printException(e13);
        } catch (Exception e14) {
            LogUtil.INSTANCE.printException(e14);
        }
        return arrayList;
    }

    public static Language osx7Pl0E(Response response) {
        String language;
        Intrinsics.checkNotNullParameter(response, "response");
        String str = "";
        if (response.getRuleMessage().isEmpty()) {
            LogUtil.INSTANCE.getClass();
            String vulnerabilityTitle = response.getVulnerabilityTitle();
            if (vulnerabilityTitle == null) {
                vulnerabilityTitle = "";
            }
            String vulnerabilityMessage = response.getVulnerabilityMessage();
            if (vulnerabilityMessage == null) {
                vulnerabilityMessage = "";
            }
            String recommendation = response.getRecommendation();
            if (recommendation == null) {
                recommendation = "";
            }
            String shortdescription = response.getShortdescription();
            return new Language(vulnerabilityTitle, vulnerabilityMessage, recommendation, shortdescription != null ? shortdescription : "");
        }
        if (Boolean.parseBoolean(vu.U080F.aXYSYCVY(Boolean.FALSE, "app_protectt_multi_lang_supported").toString())) {
            Object objAXYSYCVY = vu.U080F.aXYSYCVY("en", "app_protectt_Knwon_User_Language");
            language = objAXYSYCVY instanceof String ? (String) objAXYSYCVY : null;
            if (language == null) {
                language = "en";
            }
        } else {
            try {
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                LocaleList locales = NVYHbAY.yDLVZ().getResources().getConfiguration().getLocales();
                Intrinsics.checkNotNullExpressionValue(locales, "getLocales(...)");
                language = (locales.isEmpty() ? Locale.getDefault() : locales.get(0)).getLanguage();
                Intrinsics.checkNotNull(language);
            } catch (Exception e10) {
                LogUtil.error$default(LogUtil.INSTANCE, "ScanUtils", e10.toString(), null, 4, null);
                language = Locale.getDefault().getLanguage();
                Intrinsics.checkNotNull(language);
            }
        }
        LogUtil.INSTANCE.getClass();
        Language language2 = response.getRuleMessage().get(language);
        Language language3 = response.getRuleMessage().get("en");
        Objects.toString(language2);
        Objects.toString(language3);
        if (language2 != null) {
            String title = language2.getTitle();
            if (title == null) {
                title = response.getVulnerabilityTitle();
            }
            String msg = language2.getMsg();
            if (msg == null) {
                msg = response.getVulnerabilityMessage();
            }
            String recommendation2 = language2.getRecommendation();
            if (recommendation2 == null && (recommendation2 = response.getRecommendation()) == null) {
                recommendation2 = "";
            }
            String shortdescription2 = language2.getShortdescription();
            if (shortdescription2 == null) {
                String shortdescription3 = response.getShortdescription();
                if (shortdescription3 != null) {
                    str = shortdescription3;
                }
            } else {
                str = shortdescription2;
            }
            return new Language(title, msg, recommendation2, str);
        }
        if (language3 == null) {
            String vulnerabilityTitle2 = response.getVulnerabilityTitle();
            if (vulnerabilityTitle2 == null) {
                vulnerabilityTitle2 = "";
            }
            String vulnerabilityMessage2 = response.getVulnerabilityMessage();
            if (vulnerabilityMessage2 == null) {
                vulnerabilityMessage2 = "";
            }
            String recommendation3 = response.getRecommendation();
            if (recommendation3 == null) {
                recommendation3 = "";
            }
            String shortdescription4 = response.getShortdescription();
            return new Language(vulnerabilityTitle2, vulnerabilityMessage2, recommendation3, shortdescription4 != null ? shortdescription4 : "");
        }
        String title2 = language3.getTitle();
        if (title2 == null) {
            title2 = response.getVulnerabilityTitle();
        }
        String msg2 = language3.getMsg();
        if (msg2 == null) {
            msg2 = response.getVulnerabilityMessage();
        }
        String recommendation4 = language3.getRecommendation();
        if (recommendation4 == null && (recommendation4 = response.getRecommendation()) == null) {
            recommendation4 = "";
        }
        String shortdescription5 = language3.getShortdescription();
        if (shortdescription5 == null) {
            String shortdescription6 = response.getShortdescription();
            if (shortdescription6 != null) {
                str = shortdescription6;
            }
        } else {
            str = shortdescription5;
        }
        return new Language(title2, msg2, recommendation4, str);
    }

    public static void oyaOvpOs(int i10, Rule rule) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new LV4CzgpJ(rule, i10, null), 2, null);
    }

    public static void pIeOLUO0(Context context, Rule ruleObject) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ruleObject, "ruleObject");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new W7Cnq5(ruleObject, context, null), 2, null);
    }

    public static void pXVfQS() {
        if (q1ORKN) {
            AppProtecttInteractor.Companion companion = AppProtecttInteractor.INSTANCE;
            Activity currentActivity = companion.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity);
            eTQUrp(currentActivity);
            LogUtil logUtil = LogUtil.INSTANCE;
            Objects.toString(companion.getCurrentActivity());
            logUtil.getClass();
            return;
        }
        AppProtecttInteractor.Companion companion2 = AppProtecttInteractor.INSTANCE;
        Activity currentActivity2 = companion2.getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity2);
        pv6OM(currentActivity2);
        LogUtil logUtil2 = LogUtil.INSTANCE;
        Objects.toString(companion2.getCurrentActivity());
        logUtil2.getClass();
    }

    public static boolean pfHToxF(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Object systemService = context.getSystemService("keyguard");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.KeyguardManager");
            KeyguardManager keyguardManager = (KeyguardManager) systemService;
            LogUtil logUtil = LogUtil.INSTANCE;
            keyguardManager.isDeviceSecure();
            logUtil.getClass();
            boolean zIsDeviceSecure = keyguardManager.isDeviceSecure();
            logUtil.getClass();
            return zIsDeviceSecure;
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ScanUtils", ">>>>>>>>>>>> isDeviceLockCheck: Error: " + e10, e10);
            return false;
        }
    }

    public static void pv6OM(final Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            activity.runOnUiThread(new Runnable() { // from class: Z9.AWBQ0Hz
                @Override // java.lang.Runnable
                public final void run() {
                    Ncz6mJ.yiLiUsMh(activity);
                }
            });
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ScanUtils", e10.toString(), e10);
        }
    }

    public static Triple pwNLHN6() {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            Process processExec = Runtime.getRuntime().exec(new String[]{"/bin/sh", "-c", NativeInteractor.INSTANCE.ps(27)});
            Intrinsics.checkNotNullExpressionValue(processExec, "exec(...)");
            processExec.waitFor();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()), 128);
            String str = null;
            String str2 = null;
            String str3 = null;
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    LogUtil.INSTANCE.getClass();
                    Intrinsics.checkNotNullExpressionValue(stringBuffer.toString(), "toString(...)");
                    return new Triple(str, str2, str3);
                }
                NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
                if (StringsKt.contains$default((CharSequence) line, (CharSequence) nativeInteractor.ps(28), false, 2, (Object) null)) {
                    str = line;
                }
                if (StringsKt.contains$default((CharSequence) line, (CharSequence) nativeInteractor.ps(29), false, 2, (Object) null)) {
                    str2 = line;
                }
                if (StringsKt.contains$default((CharSequence) line, (CharSequence) nativeInteractor.ps(30), false, 2, (Object) null)) {
                    str3 = line;
                }
            }
        } catch (IOException e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            e10.getLocalizedMessage();
            logUtil.getClass();
            return new Triple(null, null, null);
        } catch (Exception e11) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            e11.getLocalizedMessage();
            logUtil2.getClass();
            return new Triple(null, null, null);
        }
    }

    public static String q1ORKN(Signature sig) {
        Intrinsics.checkNotNullParameter(sig, "sig");
        byte[] byteArray = sig.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-512");
            Intrinsics.checkNotNullExpressionValue(messageDigest, "getInstance(...)");
            byte[] bArrDigest = messageDigest.digest(byteArray);
            Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
            StringBuilder sb2 = new StringBuilder();
            int length = bArrDigest.length;
            for (int i10 = 0; i10 < length; i10++) {
                if (i10 != 0) {
                    sb2.append(p497q7.SFMiYa.COLON);
                }
                String hexString = Integer.toHexString(bArrDigest[i10] & UByte.MAX_VALUE);
                if (hexString.length() == 1) {
                    sb2.append("0");
                }
                sb2.append(hexString);
            }
            return sb2.toString();
        } catch (NoSuchAlgorithmException e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanUtils", e10.toString(), null, 4, null);
            return null;
        }
    }

    public static boolean qCP0O(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (!kOOHmYh(context)) {
                return false;
            }
            String str = System.getProperty("http.proxyHost") + p497q7.SFMiYa.COLON + System.getProperty("http.proxyPort");
            LogUtil.INSTANCE.getClass();
            return !Intrinsics.areEqual(str, "null:null");
        } catch (Exception e10) {
            LogUtil.INSTANCE.printException(e10);
            return false;
        }
    }

    public static Object qLLw0g(tf9n8a5.ROakya rOakya) {
        return kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new GOEop(null), rOakya);
    }

    public static void r5PETn(Context context, Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            String defaultSmsPackage = Telephony.Sms.getDefaultSmsPackage(context);
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            PackageManager packageManager = NVYHbAY.yDLVZ().getPackageManager();
            Intrinsics.checkNotNull(defaultSmsPackage);
            PackageInfo packageInfo = packageManager.getPackageInfo(defaultSmsPackage, 0);
            LogUtil logUtil = LogUtil.INSTANCE;
            Intrinsics.checkNotNull(packageInfo);
            ceTXybVl(packageInfo);
            logUtil.getClass();
            if (ceTXybVl(packageInfo)) {
                oyaOvpOs(rule.getRuleid(), rule);
                return;
            }
            String installingPackageName = Build.VERSION.SDK_INT >= 30 ? NVYHbAY.yDLVZ().getPackageManager().getInstallSourceInfo(defaultSmsPackage).getInstallingPackageName() : NVYHbAY.yDLVZ().getPackageManager().getInstallerPackageName(defaultSmsPackage);
            xAepMXB(rule, defaultSmsPackage + "||" + installingPackageName + "||" + ceTXybVl(packageInfo));
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanUtils", "Exception :: " + e10, null, 4, null);
        }
    }

    public static void rCZ0V(Rule ruleObject) {
        Intrinsics.checkNotNullParameter(ruleObject, "ruleObject");
        ((PYjlD) oyaOvpOs.getValue()).aXYSYCVY(ruleObject);
    }

    public static ArrayList rD35B(String str) {
        List listSplit$default = StringsKt.split$default((CharSequence) StringsKt.removeSuffix(StringsKt.removePrefix(StringsKt.trim((CharSequence) str).toString(), (CharSequence) "["), (CharSequence) "]"), new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) StringsKt.split$default((CharSequence) it2.next(), new String[]{p497q7.SFMiYa.COLON}, false, 0, 6, (Object) null).get(0)).toString());
        }
        return new ArrayList(arrayList);
    }

    public static void rE2D9ww(Context context, Rule ruleObject) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ruleObject, "ruleObject");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new XLs0bX(ruleObject, context, null), 2, null);
    }

    public static List rJCQt16(Context context, String packageName) {
        Unit unit;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        PackageManager packageManager = context.getPackageManager();
        ArrayList arrayList = new ArrayList();
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(packageName, 134217728);
            int i10 = 0;
            if (Build.VERSION.SDK_INT < 28) {
                Signature[] signatureArr = packageInfo.signatures;
                if (signatureArr != null && signatureArr.length != 0) {
                    Intrinsics.checkNotNull(signatureArr);
                    int length = signatureArr.length;
                    while (i10 < length) {
                        byte[] byteArray = signatureArr[i10].toByteArray();
                        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                        arrayList.add(uTIfLNK0(byteArray));
                        i10++;
                    }
                }
                return CollectionsKt.emptyList();
            }
            SigningInfo signingInfo = packageInfo.signingInfo;
            if (signingInfo != null) {
                Signature[] apkContentsSigners = signingInfo.hasMultipleSigners() ? signingInfo.getApkContentsSigners() : signingInfo.getSigningCertificateHistory();
                if (apkContentsSigners != null && apkContentsSigners.length != 0) {
                    Intrinsics.checkNotNull(apkContentsSigners);
                    int length2 = apkContentsSigners.length;
                    while (i10 < length2) {
                        byte[] byteArray2 = apkContentsSigners[i10].toByteArray();
                        Intrinsics.checkNotNullExpressionValue(byteArray2, "toByteArray(...)");
                        arrayList.add(uTIfLNK0(byteArray2));
                        i10++;
                    }
                    unit = Unit.INSTANCE;
                }
                return CollectionsKt.emptyList();
            }
            unit = null;
            if (unit == null) {
                return CollectionsKt.emptyList();
            }
            return arrayList;
        } catch (PackageManager.NameNotFoundException unused) {
            return CollectionsKt.emptyList();
        }
    }

    public static Object rjljd6i(Rule rule, tf9n8a5.ROakya rOakya) {
        return kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new PI2oT3rO(rule, null), rOakya);
    }

    public static String rrOpSI(String input) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(input, "input");
        MessageDigest messageDigest = MessageDigest.getInstance(NativeInteractor.INSTANCE.getHashOne());
        byte[] bytes = input.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNull(bArrDigest);
        return ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) RkdvoZ.ihueSqAL, 30, (Object) null);
    }

    public static void rtsRj(int i10) {
        try {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new JYfojWs(i10, null), 2, null);
        } catch (Exception unused) {
            LogUtil.INSTANCE.getClass();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, android.app.AlertDialog] */
    public static void rxiMtKDl(String dialogTitle, String dialogMessage) {
        Intrinsics.checkNotNullParameter(dialogTitle, "dialogTitle");
        Intrinsics.checkNotNullParameter(dialogMessage, "dialogMessage");
        try {
            if (dialogTitle.length() != 0 && dialogMessage.length() != 0) {
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                AppProtecttInteractor.Companion companion = AppProtecttInteractor.INSTANCE;
                ?? Create = new AlertDialog.Builder(companion.getCurrentActivity()).create();
                objectRef.element = Create;
                Create.setTitle(dialogTitle);
                ((AlertDialog) objectRef.element).setMessage(dialogMessage);
                ((AlertDialog) objectRef.element).setCancelable(false);
                ((AlertDialog) objectRef.element).setButton(-1, NativeInteractor.INSTANCE.str2(), new DialogInterface.OnClickListener() { // from class: Z9.DfHk7
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i10) {
                        Ncz6mJ.wtGiK9b(dialogInterface, i10);
                    }
                });
                Activity currentActivity = companion.getCurrentActivity();
                if (currentActivity != null) {
                    currentActivity.runOnUiThread(new Runnable() { // from class: Z9.O4Wup9pT
                        @Override // java.lang.Runnable
                        public final void run() {
                            Ncz6mJ.fk0tr(objectRef);
                        }
                    });
                }
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ScanUtils", String.valueOf(e10.getMessage()), e10);
        }
    }

    public static void sMxPLer(Rule mtName) {
        Intrinsics.checkNotNullParameter(mtName, "mtName");
        try {
            AppProtecttInteractor.Companion companion = AppProtecttInteractor.INSTANCE;
            if (companion.getCurrentActivity() != null) {
                ChannelDetails channelDetails = N5ObrQe.sf5h;
                String apppackage = channelDetails != null ? channelDetails.getApppackage() : null;
                Intrinsics.checkNotNull(apppackage);
                NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
                if (!StringsKt.contains$default((CharSequence) apppackage, (CharSequence) nativeInteractor.pocketPname(), false, 2, (Object) null)) {
                    if (Build.VERSION.SDK_INT >= 31) {
                        Activity currentActivity = companion.getCurrentActivity();
                        Intrinsics.checkNotNull(currentActivity);
                        currentActivity.getWindow().setHideOverlayWindows(true);
                    }
                    N5ObrQe.mF08x5 = mtName;
                    Activity currentActivity2 = companion.getCurrentActivity();
                    Intrinsics.checkNotNull(currentActivity2);
                    View rootView = currentActivity2.getWindow().getDecorView().getRootView();
                    rootView.setOnTouchListener(rJCQt16);
                    rootView.setFilterTouchesWhenObscured(true);
                    return;
                }
                Activity currentActivity3 = companion.getCurrentActivity();
                Intrinsics.checkNotNull(currentActivity3);
                if (Intrinsics.areEqual(currentActivity3.getLocalClassName(), nativeInteractor.whitelistSOverlayActivity1())) {
                    Activity currentActivity4 = companion.getCurrentActivity();
                    Intrinsics.checkNotNull(currentActivity4);
                    if (Intrinsics.areEqual(currentActivity4.getLocalClassName(), nativeInteractor.whitelistSOverlayActivity2())) {
                        LogUtil logUtil = LogUtil.INSTANCE;
                        Activity currentActivity5 = companion.getCurrentActivity();
                        Intrinsics.checkNotNull(currentActivity5);
                        currentActivity5.getLocalClassName();
                        logUtil.getClass();
                        return;
                    }
                }
                if (Build.VERSION.SDK_INT >= 31) {
                    Activity currentActivity6 = companion.getCurrentActivity();
                    Intrinsics.checkNotNull(currentActivity6);
                    currentActivity6.getWindow().setHideOverlayWindows(true);
                }
                N5ObrQe.mF08x5 = mtName;
                Activity currentActivity7 = companion.getCurrentActivity();
                Intrinsics.checkNotNull(currentActivity7);
                View rootView2 = currentActivity7.getWindow().getDecorView().getRootView();
                rootView2.setOnTouchListener(rJCQt16);
                rootView2.setFilterTouchesWhenObscured(true);
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ScanUtils", "detectScreenOverlay::Error: " + e10, e10);
        }
    }

    public static int sVizei(Context context) {
        DhcpInfo dhcpInfo;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Object systemService = context.getApplicationContext().getSystemService("wifi");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.wifi.WifiManager");
            WifiManager wifiManager = (WifiManager) systemService;
            if (wifiManager.isWifiEnabled() && Intrinsics.areEqual(f4bPf(context), "wifi") && (dhcpInfo = wifiManager.getDhcpInfo()) != null) {
                return dhcpInfo.serverAddress != 0 ? 0 : 1;
            }
            return 2;
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanUtils", e10.toString(), null, 4, null);
            return 2;
        }
    }

    public static void sgCXktTD(Rule mtName) {
        Intrinsics.checkNotNullParameter(mtName, "mtName");
        try {
            if (Build.VERSION.SDK_INT >= 31) {
                Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                Intrinsics.checkNotNull(currentActivity);
                currentActivity.getWindow().setHideOverlayWindows(true);
            }
            Activity currentActivity2 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity2);
            View rootView = currentActivity2.getWindow().getDecorView().getRootView();
            Intrinsics.checkNotNullExpressionValue(rootView, "getRootView(...)");
            Sequence<View> allViews = androidx.core.view.FtRxP0tp.getAllViews(rootView);
            N5ObrQe.mF08x5 = mtName;
            for (View view : allViews) {
                view.setFilterTouchesWhenObscured(true);
                view.setOnTouchListener(rJCQt16);
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ScanUtils", "detectScreenOverlay::Error: " + e10, e10);
        }
    }

    public static boolean sgXstV() {
        try {
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            return Settings.Secure.getInt(NVYHbAY.yDLVZ().getContentResolver(), "development_settings_enabled", 0) != 0;
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ScanUtils", ">>>>>>>>>>>> isDeveloperOptionEnableds: Error: " + e10, e10);
            return false;
        }
    }

    public static final void supclA(String alertMessage) {
        Intrinsics.checkNotNullParameter(alertMessage, "$alertMessage");
        rxiMtKDl(NativeInteractor.INSTANCE.str1(), alertMessage);
    }

    public static void sxIF4R1(Context context) {
        Object objM429constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!kOOHmYh(context)) {
            LogUtil.INSTANCE.getClass();
            oyaOvpOs(1022, null);
            return;
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 31) {
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            if (!ivfTYNl(NVYHbAY.yDLVZ())) {
                LogUtil.INSTANCE.getClass();
                return;
            }
            if (fc6oya3h.RFQ3AA8.eszJ2B0a(NVYHbAY.yDLVZ(), "android.permission.ACCESS_FINE_LOCATION") != 0 || fc6oya3h.RFQ3AA8.eszJ2B0a(NVYHbAY.yDLVZ(), "android.permission.ACCESS_COARSE_LOCATION") != 0) {
                LogUtil.INSTANCE.getClass();
                return;
            }
            Context context2 = NVYHbAY.yDLVZ();
            Intrinsics.checkNotNullParameter(context2, "context");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new Bv3FS(context2, null), 3, null);
            return;
        }
        NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
        Context context3 = NVYHbAY.yDLVZ();
        Intrinsics.checkNotNullParameter(context3, "context");
        if (i10 < 31) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            Object systemService = context3.getSystemService("connectivity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            objM429constructorimpl = Result.m429constructorimpl((ConnectivityManager) systemService);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanUtils", thM432exceptionOrNullimpl.toString(), null, 4, null);
            return;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) objM429constructorimpl;
        synchronized (aXYSYCVY) {
            if (eLbhX59K == null) {
                IFn8JoK iFn8JoK = new IFn8JoK();
                eLbhX59K = iFn8JoK;
                try {
                    connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), iFn8JoK);
                } catch (Exception e10) {
                    eLbhX59K = null;
                    LogUtil.error$default(LogUtil.INSTANCE, "ScanUtils", e10.toString(), null, 4, null);
                }
            }
            Unit unit = Unit.INSTANCE;
        }
        NetworkCapabilities networkCapabilitiesDUI84 = dUI84(connectivityManager);
        if (networkCapabilitiesDUI84 != null) {
            jdF33N(networkCapabilitiesDUI84);
        }
    }

    public static final void tV9jQB5(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "$activity");
        activity.getWindow().setFlags(8192, 8192);
    }

    public static String uTIfLNK0(byte[] bArr) {
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArr);
        Intrinsics.checkNotNull(bArrDigest);
        String lowerCase = ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) ZDPWXd.ihueSqAL, 30, (Object) null).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public static ArrayList uYRSwDm(int i10, ArrayList appList) {
        Intent component;
        Intent intent;
        Intrinsics.checkNotNullParameter(appList, "appList");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(appList, 10));
        int size = appList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = appList.get(i11);
            i11++;
            HarmfulAppInfo harmfulAppInfo = (HarmfulAppInfo) obj;
            if (i10 == 35) {
                component = new Intent().setComponent(new ComponentName("com.android.settings", "com.android.settings.DeviceAdminSettings"));
            } else if (i10 != 44) {
                String packageName = harmfulAppInfo.getPackageName();
                component = null;
                if (packageName != null) {
                    Intent intent2 = new Intent();
                    intent2.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent2.setData(Uri.fromParts(p497q7.SFMiYa.KEY_PACKAGE, packageName, null));
                    intent = intent2;
                }
                arrayList.add(HarmfulAppInfo.copy$default(harmfulAppInfo, null, null, intent, 3, null));
            } else {
                component = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
            }
            intent = component;
            arrayList.add(HarmfulAppInfo.copy$default(harmfulAppInfo, null, null, intent, 3, null));
        }
        return (ArrayList) CollectionsKt.toCollection(arrayList, new ArrayList());
    }

    public static String wZvYQ() {
        try {
            ArrayList arrayList = N5ObrQe.fpKzjeE6;
            if (arrayList.isEmpty()) {
                AttestationResponse attestationResponse = N5ObrQe.wcGR8U;
                arrayList.add("BS:-" + (attestationResponse != null ? attestationResponse.getAttestationResInfo() : null));
                if (ANa7XE.oFBLnx7().length() > 0) {
                    arrayList.add(ANa7XE.oFBLnx7());
                }
                if (ANa7XE.osx7Pl0E().length() > 0) {
                    arrayList.add(ANa7XE.osx7Pl0E());
                }
                if (ANa7XE.rD35B().length() > 0) {
                    arrayList.add(ANa7XE.rD35B());
                }
                NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
                if (nativeInteractor.isMagiskMountPathIdentify()) {
                    arrayList.add("MI:-" + nativeInteractor.isMagiskMountPathIdentify());
                }
                if (ANa7XE.fIz14cTt(NVYHbAY.yDLVZ())) {
                    arrayList.add("GP:-" + ANa7XE.fIz14cTt(NVYHbAY.yDLVZ()));
                }
                if (ANa7XE.pwNLHN6(NVYHbAY.yDLVZ()).length() > 0) {
                    String strPwNLHN6 = ANa7XE.pwNLHN6(NVYHbAY.yDLVZ());
                    if (strPwNLHN6.length() == 0) {
                        strPwNLHN6 = "G";
                    }
                    arrayList.add("SE:-" + ((Object) strPwNLHN6));
                }
                if (N5ObrQe.gZeCnsKO.length() > 0) {
                    String str = N5ObrQe.gZeCnsKO;
                    if (str.length() == 0) {
                        str = "NE";
                    }
                    arrayList.add("MA:-" + ((Object) str));
                }
                if (ANa7XE.eLbhX59K()) {
                    arrayList.add("GP:-" + ((String) ANa7XE.mK94T.getValue()));
                }
                arrayList.add("K:-" + nativeInteractor.getKeVersion());
                arrayList.add("AI:-" + AttestationHelper.INSTANCE.resultBuilder());
            }
            LogUtil logUtil = LogUtil.INSTANCE;
            arrayList.toString();
            logUtil.getClass();
            return arrayList.toString();
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ScanUtils", ">>>>>>>>>>>> getDInfo: Error: " + e10, e10);
            return e10.toString();
        }
    }

    public static final void wtGiK9b(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.HOME");
        intent.addCategory("android.intent.category.DEFAULT");
        intent.setFlags(67108864);
        AppProtecttInteractor.Companion companion = AppProtecttInteractor.INSTANCE;
        Activity currentActivity = companion.getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.startActivity(intent);
        }
        Iterator<Activity> it2 = companion.getAddRunningActivity().iterator();
        while (it2.hasNext()) {
            it2.next().finish();
        }
        Activity currentActivity2 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
        if (currentActivity2 != null) {
            currentActivity2.finish();
        }
        System.exit(0);
        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }

    public static void xAepMXB(Rule rule, String resultInfo) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        Intrinsics.checkNotNullParameter(resultInfo, "resultInfo");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new LoWAB(rule, resultInfo, null), 2, null);
    }

    public static void yRhi0ouT(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (uYRSwDm == null) {
                uYRSwDm = Settings.Secure.getString(context.getContentResolver(), "android_id");
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanUtils", e10.toString(), null, 4, null);
        }
    }

    public static boolean ydGaB1bU(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        try {
            if (!StringsKt.contains$default((CharSequence) input, (CharSequence) "L1", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) input, (CharSequence) "L2", false, 2, (Object) null)) {
                NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
                return (Intrinsics.areEqual(nativeInteractor.getDetectIsFridaRunning(), nativeInteractor.getStrF1()) && Intrinsics.areEqual(nativeInteractor.sessionVerify(), "failed") && Intrinsics.areEqual(nativeInteractor.getcheckFopenFlag(), "G") && Intrinsics.areEqual(nativeInteractor.getFridaSoLoadedFlag(), "G")) ? false : true;
            }
            return false;
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanUtils", e10.toString(), null, 4, null);
            return false;
        }
    }

    public static final void yiLiUsMh(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "$activity");
        activity.getWindow().clearFlags(8192);
    }

    public static ArrayList yxejkub(Context context, Activity activity) {
        File[] fileArrListFiles;
        ArrayList arrayList = new ArrayList();
        NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
        if (Intrinsics.areEqual(nativeInteractor.str19(context, activity), nativeInteractor.str20())) {
            String sourceDir = context.getApplicationInfo().sourceDir;
            Intrinsics.checkNotNullExpressionValue(sourceDir, "sourceDir");
            File file = new File(StringsKt.removeSuffix(sourceDir, (CharSequence) "base.apk"));
            if (file.exists() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
                File[] fileArrListFiles2 = file.listFiles();
                Intrinsics.checkNotNull(fileArrListFiles2);
                for (File file2 : fileArrListFiles2) {
                    LogUtil logUtil = LogUtil.INSTANCE;
                    file2.getName();
                    logUtil.getClass();
                    String name = file2.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    arrayList.add(name);
                }
            }
        }
        return arrayList;
    }

    public static final void z3luKc(xu.N1vNRFSd it2) {
        Intrinsics.checkNotNullParameter(it2, "$it");
        it2.notifyDataSetChanged();
    }

    public static void zDWsfFRp(Context context, Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        Intrinsics.checkNotNullParameter(context, "context");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new QGXQfr23(rule, context, null), 2, null);
    }

    public static Object zPJpxWz(Context context, Rule rule, tf9n8a5.ROakya rOakya) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new ZQB7k(rule, context, null), rOakya);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public static String zgyCN88q(Context context) {
        KeyStore keyStore;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (kOOHmYh(context) && (keyStore = KeyStore.getInstance("AndroidCAStore")) != null) {
                keyStore.load(null, null);
                Enumeration<String> enumerationAliases = keyStore.aliases();
                while (enumerationAliases.hasMoreElements()) {
                    String strNextElement = enumerationAliases.nextElement();
                    Intrinsics.checkNotNull(strNextElement, "null cannot be cast to non-null type kotlin.String");
                    String str = strNextElement;
                    if (!StringsKt.contains$default((CharSequence) str, (CharSequence) "system", false, 2, (Object) null)) {
                        Certificate certificate = keyStore.getCertificate(str);
                        Intrinsics.checkNotNull(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                        String name = ((X509Certificate) certificate).getIssuerDN().getName();
                        Intrinsics.checkNotNull(name);
                        return name;
                    }
                }
            }
            return "";
        } catch (IOException e10) {
            LogUtil.INSTANCE.printException(e10);
            return "";
        } catch (KeyStoreException e11) {
            LogUtil.INSTANCE.printException(e11);
            return "";
        } catch (NoSuchAlgorithmException e12) {
            LogUtil.INSTANCE.printException(e12);
            return "";
        } catch (CertificateException e13) {
            LogUtil.INSTANCE.printException(e13);
            return "";
        } catch (Exception e14) {
            LogUtil.INSTANCE.printException(e14);
            return "";
        }
    }

    public static void zlPyDfl(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        try {
            Intrinsics.checkNotNull(info);
            vu.U080F.uTIfLNK0(info, "app_protectt_threatDetectedReasion");
            Intrinsics.checkNotNull(p497q7.SFMiYa.STORE_DISCOVERABILITY_OFFLINE);
            vu.U080F.uTIfLNK0(p497q7.SFMiYa.STORE_DISCOVERABILITY_OFFLINE, "app_protectt_threatDetectedFlag");
            vu.U080F.dUI84(asrpyB());
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ScanUtils", "Error: " + e10, e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object cSo0B(Rule rule, ContinuationImpl continuationImpl) {
        HhNhs hhNhs;
        Ncz6mJ ncz6mJ;
        if (continuationImpl instanceof HhNhs) {
            hhNhs = (HhNhs) continuationImpl;
            int i10 = hhNhs.xqdx76rP;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hhNhs.xqdx76rP = i10 - Integer.MIN_VALUE;
            } else {
                hhNhs = new HhNhs(this, continuationImpl);
            }
        } else {
            hhNhs = new HhNhs(this, continuationImpl);
        }
        Object obj = hhNhs.yDLVZ;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = hhNhs.xqdx76rP;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                tf9n8a5.TEyEX tEyEX = tf9n8a5.TEyEX.eszJ2B0a;
                String str = "unSecureDeviceV2#" + rule.getRuleid();
                hhNhs.ihueSqAL = this;
                hhNhs.zhrt = rule;
                hhNhs.xqdx76rP = 1;
                if (tEyEX.aXYSYCVY(str, hhNhs) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ncz6mJ = this;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                rule = hhNhs.zhrt;
                ncz6mJ = hhNhs.ihueSqAL;
                ResultKt.throwOnFailure(obj);
            }
            AttestationHelper.Companion companion = AttestationHelper.INSTANCE;
            String certificateException = companion.getCertificateException();
            if (certificateException.length() > 0) {
                String str2 = certificateException + "|" + companion.resultBuilder();
                ncz6mJ.getClass();
                xAepMXB(rule, str2);
            } else {
                int ruleid = rule.getRuleid();
                ncz6mJ.getClass();
                oyaOvpOs(ruleid, rule);
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ScanUtils", e10.toString(), e10);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object oZ7qYn(Rule rule, ContinuationImpl continuationImpl) {
        IGmZk iGmZk;
        Ncz6mJ ncz6mJ;
        if (continuationImpl instanceof IGmZk) {
            iGmZk = (IGmZk) continuationImpl;
            int i10 = iGmZk.xqdx76rP;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                iGmZk.xqdx76rP = i10 - Integer.MIN_VALUE;
            } else {
                iGmZk = new IGmZk(this, continuationImpl);
            }
        } else {
            iGmZk = new IGmZk(this, continuationImpl);
        }
        Object obj = iGmZk.yDLVZ;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = iGmZk.xqdx76rP;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                tf9n8a5.TEyEX tEyEX = tf9n8a5.TEyEX.eszJ2B0a;
                String str = "unSecureDevice#" + rule.getRuleid();
                iGmZk.ihueSqAL = this;
                iGmZk.zhrt = rule;
                iGmZk.xqdx76rP = 1;
                if (tEyEX.aXYSYCVY(str, iGmZk) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ncz6mJ = this;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                rule = iGmZk.zhrt;
                ncz6mJ = iGmZk.ihueSqAL;
                ResultKt.throwOnFailure(obj);
            }
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            if (N5ObrQe.wcGR8U != null) {
                ncz6mJ.getClass();
                htsFy(rule);
            } else {
                LogUtil.INSTANCE.getClass();
                Intrinsics.checkNotNullParameter(rule, "rule");
                Intrinsics.checkNotNullParameter("Attestation not happened..", "reason");
                Response response = new Response(Integer.valueOf(rule.getRuleid()), "ERROR", rule.getTitle(), "Attestation not happened..");
                N5ObrQe n5ObrQe = N5ObrQe.jEgI;
                if (n5ObrQe != null) {
                    n5ObrQe.qrcgs(response);
                }
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ScanUtils", e10.toString(), e10);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object u4hrVG5i(Rule rule, ContinuationImpl continuationImpl) {
        ZKBAd zKBAd;
        Ncz6mJ ncz6mJ;
        if (continuationImpl instanceof ZKBAd) {
            zKBAd = (ZKBAd) continuationImpl;
            int i10 = zKBAd.xqdx76rP;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zKBAd.xqdx76rP = i10 - Integer.MIN_VALUE;
            } else {
                zKBAd = new ZKBAd(this, continuationImpl);
            }
        } else {
            zKBAd = new ZKBAd(this, continuationImpl);
        }
        Object obj = zKBAd.yDLVZ;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = zKBAd.xqdx76rP;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                tf9n8a5.TEyEX tEyEX = tf9n8a5.TEyEX.eszJ2B0a;
                String str = "unSecureDeviceV3#" + rule.getRuleid();
                zKBAd.ihueSqAL = this;
                zKBAd.zhrt = rule;
                zKBAd.xqdx76rP = 1;
                if (tEyEX.aXYSYCVY(str, zKBAd) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ncz6mJ = this;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                rule = zKBAd.zhrt;
                ncz6mJ = zKBAd.ihueSqAL;
                ResultKt.throwOnFailure(obj);
            }
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            if (N5ObrQe.wcGR8U == null) {
                Intrinsics.checkNotNullParameter(rule, "rule");
                Intrinsics.checkNotNullParameter("Attestation not happened..", "reason");
                Response response = new Response(Integer.valueOf(rule.getRuleid()), "ERROR", rule.getTitle(), "Attestation not happened..");
                N5ObrQe n5ObrQe = N5ObrQe.jEgI;
                if (n5ObrQe != null) {
                    n5ObrQe.qrcgs(response);
                }
                return Unit.INSTANCE;
            }
            AttestationResponse attestationResponse = N5ObrQe.wcGR8U;
            String attestationResInfo = attestationResponse != null ? attestationResponse.getAttestationResInfo() : null;
            if (attestationResInfo == null || !StringsKt.contains$default((CharSequence) attestationResInfo, (CharSequence) "ProviderException", false, 2, (Object) null)) {
                int ruleid = rule.getRuleid();
                ncz6mJ.getClass();
                oyaOvpOs(ruleid, rule);
            } else {
                String str2 = attestationResInfo + "|" + AttestationHelper.INSTANCE.resultBuilder();
                ncz6mJ.getClass();
                xAepMXB(rule, str2);
            }
            return Unit.INSTANCE;
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ScanUtils", e10.toString(), e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00c0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:24:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:27:0x00d7 A[Catch: Exception -> 0x01e8, TryCatch #0 {Exception -> 0x01e8, blocks: (B:3:0x0015, B:5:0x007f, B:8:0x008a, B:13:0x00a6, B:25:0x00c7, B:27:0x00d7, B:67:0x01a9, B:31:0x00e7, B:33:0x00f1, B:35:0x00fc, B:37:0x0107, B:39:0x0112, B:41:0x011b, B:43:0x0126, B:45:0x0131, B:47:0x0140, B:49:0x014f, B:51:0x0158, B:53:0x0163, B:55:0x016e, B:57:0x0179, B:59:0x0185, B:61:0x0190, B:65:0x019f, B:16:0x00b3), top: B:72:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:31:0x00e7 A[Catch: Exception -> 0x01e8, TryCatch #0 {Exception -> 0x01e8, blocks: (B:3:0x0015, B:5:0x007f, B:8:0x008a, B:13:0x00a6, B:25:0x00c7, B:27:0x00d7, B:67:0x01a9, B:31:0x00e7, B:33:0x00f1, B:35:0x00fc, B:37:0x0107, B:39:0x0112, B:41:0x011b, B:43:0x0126, B:45:0x0131, B:47:0x0140, B:49:0x014f, B:51:0x0158, B:53:0x0163, B:55:0x016e, B:57:0x0179, B:59:0x0185, B:61:0x0190, B:65:0x019f, B:16:0x00b3), top: B:72:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00f1 A[Catch: Exception -> 0x01e8, TryCatch #0 {Exception -> 0x01e8, blocks: (B:3:0x0015, B:5:0x007f, B:8:0x008a, B:13:0x00a6, B:25:0x00c7, B:27:0x00d7, B:67:0x01a9, B:31:0x00e7, B:33:0x00f1, B:35:0x00fc, B:37:0x0107, B:39:0x0112, B:41:0x011b, B:43:0x0126, B:45:0x0131, B:47:0x0140, B:49:0x014f, B:51:0x0158, B:53:0x0163, B:55:0x016e, B:57:0x0179, B:59:0x0185, B:61:0x0190, B:65:0x019f, B:16:0x00b3), top: B:72:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00fc A[Catch: Exception -> 0x01e8, TryCatch #0 {Exception -> 0x01e8, blocks: (B:3:0x0015, B:5:0x007f, B:8:0x008a, B:13:0x00a6, B:25:0x00c7, B:27:0x00d7, B:67:0x01a9, B:31:0x00e7, B:33:0x00f1, B:35:0x00fc, B:37:0x0107, B:39:0x0112, B:41:0x011b, B:43:0x0126, B:45:0x0131, B:47:0x0140, B:49:0x014f, B:51:0x0158, B:53:0x0163, B:55:0x016e, B:57:0x0179, B:59:0x0185, B:61:0x0190, B:65:0x019f, B:16:0x00b3), top: B:72:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0107 A[Catch: Exception -> 0x01e8, TryCatch #0 {Exception -> 0x01e8, blocks: (B:3:0x0015, B:5:0x007f, B:8:0x008a, B:13:0x00a6, B:25:0x00c7, B:27:0x00d7, B:67:0x01a9, B:31:0x00e7, B:33:0x00f1, B:35:0x00fc, B:37:0x0107, B:39:0x0112, B:41:0x011b, B:43:0x0126, B:45:0x0131, B:47:0x0140, B:49:0x014f, B:51:0x0158, B:53:0x0163, B:55:0x016e, B:57:0x0179, B:59:0x0185, B:61:0x0190, B:65:0x019f, B:16:0x00b3), top: B:72:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0112 A[Catch: Exception -> 0x01e8, TryCatch #0 {Exception -> 0x01e8, blocks: (B:3:0x0015, B:5:0x007f, B:8:0x008a, B:13:0x00a6, B:25:0x00c7, B:27:0x00d7, B:67:0x01a9, B:31:0x00e7, B:33:0x00f1, B:35:0x00fc, B:37:0x0107, B:39:0x0112, B:41:0x011b, B:43:0x0126, B:45:0x0131, B:47:0x0140, B:49:0x014f, B:51:0x0158, B:53:0x0163, B:55:0x016e, B:57:0x0179, B:59:0x0185, B:61:0x0190, B:65:0x019f, B:16:0x00b3), top: B:72:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x011b A[Catch: Exception -> 0x01e8, TryCatch #0 {Exception -> 0x01e8, blocks: (B:3:0x0015, B:5:0x007f, B:8:0x008a, B:13:0x00a6, B:25:0x00c7, B:27:0x00d7, B:67:0x01a9, B:31:0x00e7, B:33:0x00f1, B:35:0x00fc, B:37:0x0107, B:39:0x0112, B:41:0x011b, B:43:0x0126, B:45:0x0131, B:47:0x0140, B:49:0x014f, B:51:0x0158, B:53:0x0163, B:55:0x016e, B:57:0x0179, B:59:0x0185, B:61:0x0190, B:65:0x019f, B:16:0x00b3), top: B:72:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0126 A[Catch: Exception -> 0x01e8, TryCatch #0 {Exception -> 0x01e8, blocks: (B:3:0x0015, B:5:0x007f, B:8:0x008a, B:13:0x00a6, B:25:0x00c7, B:27:0x00d7, B:67:0x01a9, B:31:0x00e7, B:33:0x00f1, B:35:0x00fc, B:37:0x0107, B:39:0x0112, B:41:0x011b, B:43:0x0126, B:45:0x0131, B:47:0x0140, B:49:0x014f, B:51:0x0158, B:53:0x0163, B:55:0x016e, B:57:0x0179, B:59:0x0185, B:61:0x0190, B:65:0x019f, B:16:0x00b3), top: B:72:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0131 A[Catch: Exception -> 0x01e8, TryCatch #0 {Exception -> 0x01e8, blocks: (B:3:0x0015, B:5:0x007f, B:8:0x008a, B:13:0x00a6, B:25:0x00c7, B:27:0x00d7, B:67:0x01a9, B:31:0x00e7, B:33:0x00f1, B:35:0x00fc, B:37:0x0107, B:39:0x0112, B:41:0x011b, B:43:0x0126, B:45:0x0131, B:47:0x0140, B:49:0x014f, B:51:0x0158, B:53:0x0163, B:55:0x016e, B:57:0x0179, B:59:0x0185, B:61:0x0190, B:65:0x019f, B:16:0x00b3), top: B:72:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0140 A[Catch: Exception -> 0x01e8, TryCatch #0 {Exception -> 0x01e8, blocks: (B:3:0x0015, B:5:0x007f, B:8:0x008a, B:13:0x00a6, B:25:0x00c7, B:27:0x00d7, B:67:0x01a9, B:31:0x00e7, B:33:0x00f1, B:35:0x00fc, B:37:0x0107, B:39:0x0112, B:41:0x011b, B:43:0x0126, B:45:0x0131, B:47:0x0140, B:49:0x014f, B:51:0x0158, B:53:0x0163, B:55:0x016e, B:57:0x0179, B:59:0x0185, B:61:0x0190, B:65:0x019f, B:16:0x00b3), top: B:72:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x014f A[Catch: Exception -> 0x01e8, TryCatch #0 {Exception -> 0x01e8, blocks: (B:3:0x0015, B:5:0x007f, B:8:0x008a, B:13:0x00a6, B:25:0x00c7, B:27:0x00d7, B:67:0x01a9, B:31:0x00e7, B:33:0x00f1, B:35:0x00fc, B:37:0x0107, B:39:0x0112, B:41:0x011b, B:43:0x0126, B:45:0x0131, B:47:0x0140, B:49:0x014f, B:51:0x0158, B:53:0x0163, B:55:0x016e, B:57:0x0179, B:59:0x0185, B:61:0x0190, B:65:0x019f, B:16:0x00b3), top: B:72:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0158 A[Catch: Exception -> 0x01e8, TryCatch #0 {Exception -> 0x01e8, blocks: (B:3:0x0015, B:5:0x007f, B:8:0x008a, B:13:0x00a6, B:25:0x00c7, B:27:0x00d7, B:67:0x01a9, B:31:0x00e7, B:33:0x00f1, B:35:0x00fc, B:37:0x0107, B:39:0x0112, B:41:0x011b, B:43:0x0126, B:45:0x0131, B:47:0x0140, B:49:0x014f, B:51:0x0158, B:53:0x0163, B:55:0x016e, B:57:0x0179, B:59:0x0185, B:61:0x0190, B:65:0x019f, B:16:0x00b3), top: B:72:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0163 A[Catch: Exception -> 0x01e8, TryCatch #0 {Exception -> 0x01e8, blocks: (B:3:0x0015, B:5:0x007f, B:8:0x008a, B:13:0x00a6, B:25:0x00c7, B:27:0x00d7, B:67:0x01a9, B:31:0x00e7, B:33:0x00f1, B:35:0x00fc, B:37:0x0107, B:39:0x0112, B:41:0x011b, B:43:0x0126, B:45:0x0131, B:47:0x0140, B:49:0x014f, B:51:0x0158, B:53:0x0163, B:55:0x016e, B:57:0x0179, B:59:0x0185, B:61:0x0190, B:65:0x019f, B:16:0x00b3), top: B:72:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x016e A[Catch: Exception -> 0x01e8, TryCatch #0 {Exception -> 0x01e8, blocks: (B:3:0x0015, B:5:0x007f, B:8:0x008a, B:13:0x00a6, B:25:0x00c7, B:27:0x00d7, B:67:0x01a9, B:31:0x00e7, B:33:0x00f1, B:35:0x00fc, B:37:0x0107, B:39:0x0112, B:41:0x011b, B:43:0x0126, B:45:0x0131, B:47:0x0140, B:49:0x014f, B:51:0x0158, B:53:0x0163, B:55:0x016e, B:57:0x0179, B:59:0x0185, B:61:0x0190, B:65:0x019f, B:16:0x00b3), top: B:72:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0179 A[Catch: Exception -> 0x01e8, TryCatch #0 {Exception -> 0x01e8, blocks: (B:3:0x0015, B:5:0x007f, B:8:0x008a, B:13:0x00a6, B:25:0x00c7, B:27:0x00d7, B:67:0x01a9, B:31:0x00e7, B:33:0x00f1, B:35:0x00fc, B:37:0x0107, B:39:0x0112, B:41:0x011b, B:43:0x0126, B:45:0x0131, B:47:0x0140, B:49:0x014f, B:51:0x0158, B:53:0x0163, B:55:0x016e, B:57:0x0179, B:59:0x0185, B:61:0x0190, B:65:0x019f, B:16:0x00b3), top: B:72:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0185 A[Catch: Exception -> 0x01e8, TryCatch #0 {Exception -> 0x01e8, blocks: (B:3:0x0015, B:5:0x007f, B:8:0x008a, B:13:0x00a6, B:25:0x00c7, B:27:0x00d7, B:67:0x01a9, B:31:0x00e7, B:33:0x00f1, B:35:0x00fc, B:37:0x0107, B:39:0x0112, B:41:0x011b, B:43:0x0126, B:45:0x0131, B:47:0x0140, B:49:0x014f, B:51:0x0158, B:53:0x0163, B:55:0x016e, B:57:0x0179, B:59:0x0185, B:61:0x0190, B:65:0x019f, B:16:0x00b3), top: B:72:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0190 A[Catch: Exception -> 0x01e8, TryCatch #0 {Exception -> 0x01e8, blocks: (B:3:0x0015, B:5:0x007f, B:8:0x008a, B:13:0x00a6, B:25:0x00c7, B:27:0x00d7, B:67:0x01a9, B:31:0x00e7, B:33:0x00f1, B:35:0x00fc, B:37:0x0107, B:39:0x0112, B:41:0x011b, B:43:0x0126, B:45:0x0131, B:47:0x0140, B:49:0x014f, B:51:0x0158, B:53:0x0163, B:55:0x016e, B:57:0x0179, B:59:0x0185, B:61:0x0190, B:65:0x019f, B:16:0x00b3), top: B:72:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x019b A[ADDED_TO_REGION] */
    public static void jwHWK(Rule ruleObject) {
        String str;
        String str2;
        boolean z10;
        boolean z11;
        String MANUFACTURER;
        String PRODUCT;
        Intrinsics.checkNotNullParameter(ruleObject, "ruleObject");
        try {
            HashMap map = MwFCYRl.aXYSYCVY;
            WK4bFH.aXYSYCVY(ruleObject.getRuleid());
            String FINGERPRINT = Build.FINGERPRINT;
            String DEVICE = Build.DEVICE;
            String MODEL = Build.MODEL;
            String BRAND = Build.BRAND;
            String str3 = Build.PRODUCT;
            String str4 = Build.MANUFACTURER;
            String HARDWARE = Build.HARDWARE;
            String lowerCase = (FINGERPRINT + " " + DEVICE + " " + MODEL + " " + BRAND + " " + str3 + " " + str4 + " " + HARDWARE).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String radioVersion = Build.getRadioVersion();
            NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
            String strRootOemFromNDK = nativeInteractor.rootOemFromNDK();
            String strSystemPropertyNative = nativeInteractor.systemPropertyNative(nativeInteractor.checkEmulatorUsb());
            if (radioVersion != null && radioVersion.length() != 0) {
                str = str3;
                str2 = str4;
                if (!CollectionsKt.listOf((Object[]) new String[]{"1.0.0.0", "G9300ZCU2API3", "MPSS.AT.2.0.c4.7-00070-8998_GEN_PACK-2.179387.1.214666.1"}).contains(radioVersion)) {
                    z10 = false;
                }
                boolean zAreEqual = Intrinsics.areEqual(strRootOemFromNDK, "NOT GETTING");
                boolean z12 = strSystemPropertyNative.length() == 0 || Intrinsics.areEqual(strSystemPropertyNative, "0");
                if (!z10 && zAreEqual && z12) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
                boolean z13 = z11;
                if (StringsKt.startsWith$default(BRAND, p497q7.SFMiYa.URL_TYPE_GENERIC, false, 2, (Object) null)) {
                    Intrinsics.checkNotNullExpressionValue(DEVICE, "DEVICE");
                    if (!StringsKt.startsWith$default(DEVICE, p497q7.SFMiYa.URL_TYPE_GENERIC, false, 2, (Object) null)) {
                        Intrinsics.checkNotNullExpressionValue(FINGERPRINT, "FINGERPRINT");
                        if (!StringsKt.startsWith$default(FINGERPRINT, p497q7.SFMiYa.URL_TYPE_GENERIC, false, 2, (Object) null)) {
                            Intrinsics.checkNotNullExpressionValue(FINGERPRINT, "FINGERPRINT");
                            if (!StringsKt.startsWith$default(FINGERPRINT, SDKConstants.UNKNOWN, false, 2, (Object) null)) {
                                Intrinsics.checkNotNullExpressionValue(HARDWARE, "HARDWARE");
                                if (!StringsKt.contains$default((CharSequence) HARDWARE, (CharSequence) "goldfish", false, 2, (Object) null)) {
                                    Intrinsics.checkNotNullExpressionValue(HARDWARE, "HARDWARE");
                                    if (!StringsKt.contains$default((CharSequence) HARDWARE, (CharSequence) "ranchu", false, 2, (Object) null)) {
                                        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                                        if (!StringsKt.contains$default((CharSequence) MODEL, (CharSequence) "google_sdk", false, 2, (Object) null)) {
                                            Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                                            if (!StringsKt.contains$default((CharSequence) MODEL, (CharSequence) "Emulator", false, 2, (Object) null)) {
                                                Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                                                if (!StringsKt.contains$default((CharSequence) MODEL, (CharSequence) "Android SDK built for x86", false, 2, (Object) null)) {
                                                    MANUFACTURER = str2;
                                                    Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
                                                    if (!StringsKt.contains$default((CharSequence) MANUFACTURER, (CharSequence) "Genymotion", false, 2, (Object) null)) {
                                                        PRODUCT = str;
                                                        Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                        if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "sdk_google", false, 2, (Object) null)) {
                                                            Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                            if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "google_sdk", false, 2, (Object) null)) {
                                                                Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                                if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "sdk", false, 2, (Object) null)) {
                                                                    Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                                    if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "sdk_x86", false, 2, (Object) null)) {
                                                                        Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                                        if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "sdk_gphone64_arm64", false, 2, (Object) null)) {
                                                                            Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                                            if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "vbox86p", false, 2, (Object) null)) {
                                                                                Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                                                if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "emulator", false, 2, (Object) null)) {
                                                                                    Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                                                    if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "simulator", false, 2, (Object) null) && !z13) {
                                                                                        oyaOvpOs(ruleObject.getRuleid(), ruleObject);
                                                                                        return;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    Intrinsics.checkNotNullExpressionValue(FINGERPRINT, "FINGERPRINT");
                    if (!StringsKt.startsWith$default(FINGERPRINT, p497q7.SFMiYa.URL_TYPE_GENERIC, false, 2, (Object) null)) {
                        Intrinsics.checkNotNullExpressionValue(FINGERPRINT, "FINGERPRINT");
                        if (!StringsKt.startsWith$default(FINGERPRINT, SDKConstants.UNKNOWN, false, 2, (Object) null)) {
                            Intrinsics.checkNotNullExpressionValue(HARDWARE, "HARDWARE");
                            if (!StringsKt.contains$default((CharSequence) HARDWARE, (CharSequence) "goldfish", false, 2, (Object) null)) {
                                Intrinsics.checkNotNullExpressionValue(HARDWARE, "HARDWARE");
                                if (!StringsKt.contains$default((CharSequence) HARDWARE, (CharSequence) "ranchu", false, 2, (Object) null)) {
                                    Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                                    if (!StringsKt.contains$default((CharSequence) MODEL, (CharSequence) "google_sdk", false, 2, (Object) null)) {
                                        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                                        if (!StringsKt.contains$default((CharSequence) MODEL, (CharSequence) "Emulator", false, 2, (Object) null)) {
                                            Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                                            if (!StringsKt.contains$default((CharSequence) MODEL, (CharSequence) "Android SDK built for x86", false, 2, (Object) null)) {
                                                MANUFACTURER = str2;
                                                Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
                                                if (!StringsKt.contains$default((CharSequence) MANUFACTURER, (CharSequence) "Genymotion", false, 2, (Object) null)) {
                                                    PRODUCT = str;
                                                    Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                    if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "sdk_google", false, 2, (Object) null)) {
                                                        Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                        if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "google_sdk", false, 2, (Object) null)) {
                                                            Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                            if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "sdk", false, 2, (Object) null)) {
                                                                Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                                if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "sdk_x86", false, 2, (Object) null)) {
                                                                    Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                                    if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "sdk_gphone64_arm64", false, 2, (Object) null)) {
                                                                        Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                                        if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "vbox86p", false, 2, (Object) null)) {
                                                                            Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                                            if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "emulator", false, 2, (Object) null)) {
                                                                                Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                                                if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "simulator", false, 2, (Object) null)) {
                                                                                    oyaOvpOs(ruleObject.getRuleid(), ruleObject);
                                                                                    return;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                xAepMXB(ruleObject, "radioVersion" + radioVersion + " buildDetails::" + lowerCase + " isEmulaterNDKflag::" + strRootOemFromNDK + " CpuInfo::" + tf9n8a5.Jg4Z0Io9.aXYSYCVY(pJAFbdR.RaPoJxOyfM, false) + " UsbConfigfs::" + strSystemPropertyNative);
            }
            str = str3;
            str2 = str4;
            z10 = true;
            boolean zAreEqual2 = Intrinsics.areEqual(strRootOemFromNDK, "NOT GETTING");
            if (strSystemPropertyNative.length() == 0) {
                if (!z10) {
                    z11 = false;
                } else {
                    z11 = false;
                }
                Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
                boolean z14 = z11;
                if (StringsKt.startsWith$default(BRAND, p497q7.SFMiYa.URL_TYPE_GENERIC, false, 2, (Object) null)) {
                    Intrinsics.checkNotNullExpressionValue(DEVICE, "DEVICE");
                    if (!StringsKt.startsWith$default(DEVICE, p497q7.SFMiYa.URL_TYPE_GENERIC, false, 2, (Object) null)) {
                        Intrinsics.checkNotNullExpressionValue(FINGERPRINT, "FINGERPRINT");
                        if (!StringsKt.startsWith$default(FINGERPRINT, p497q7.SFMiYa.URL_TYPE_GENERIC, false, 2, (Object) null)) {
                            Intrinsics.checkNotNullExpressionValue(FINGERPRINT, "FINGERPRINT");
                            if (!StringsKt.startsWith$default(FINGERPRINT, SDKConstants.UNKNOWN, false, 2, (Object) null)) {
                                Intrinsics.checkNotNullExpressionValue(HARDWARE, "HARDWARE");
                                if (!StringsKt.contains$default((CharSequence) HARDWARE, (CharSequence) "goldfish", false, 2, (Object) null)) {
                                    Intrinsics.checkNotNullExpressionValue(HARDWARE, "HARDWARE");
                                    if (!StringsKt.contains$default((CharSequence) HARDWARE, (CharSequence) "ranchu", false, 2, (Object) null)) {
                                        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                                        if (!StringsKt.contains$default((CharSequence) MODEL, (CharSequence) "google_sdk", false, 2, (Object) null)) {
                                            Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                                            if (!StringsKt.contains$default((CharSequence) MODEL, (CharSequence) "Emulator", false, 2, (Object) null)) {
                                                Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                                                if (!StringsKt.contains$default((CharSequence) MODEL, (CharSequence) "Android SDK built for x86", false, 2, (Object) null)) {
                                                    MANUFACTURER = str2;
                                                    Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
                                                    if (!StringsKt.contains$default((CharSequence) MANUFACTURER, (CharSequence) "Genymotion", false, 2, (Object) null)) {
                                                        PRODUCT = str;
                                                        Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                        if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "sdk_google", false, 2, (Object) null)) {
                                                            Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                            if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "google_sdk", false, 2, (Object) null)) {
                                                                Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                                if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "sdk", false, 2, (Object) null)) {
                                                                    Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                                    if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "sdk_x86", false, 2, (Object) null)) {
                                                                        Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                                        if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "sdk_gphone64_arm64", false, 2, (Object) null)) {
                                                                            Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                                            if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "vbox86p", false, 2, (Object) null)) {
                                                                                Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                                                if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "emulator", false, 2, (Object) null)) {
                                                                                    Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                                                    if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "simulator", false, 2, (Object) null)) {
                                                                                        oyaOvpOs(ruleObject.getRuleid(), ruleObject);
                                                                                        return;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    Intrinsics.checkNotNullExpressionValue(FINGERPRINT, "FINGERPRINT");
                    if (!StringsKt.startsWith$default(FINGERPRINT, p497q7.SFMiYa.URL_TYPE_GENERIC, false, 2, (Object) null)) {
                        Intrinsics.checkNotNullExpressionValue(FINGERPRINT, "FINGERPRINT");
                        if (!StringsKt.startsWith$default(FINGERPRINT, SDKConstants.UNKNOWN, false, 2, (Object) null)) {
                            Intrinsics.checkNotNullExpressionValue(HARDWARE, "HARDWARE");
                            if (!StringsKt.contains$default((CharSequence) HARDWARE, (CharSequence) "goldfish", false, 2, (Object) null)) {
                                Intrinsics.checkNotNullExpressionValue(HARDWARE, "HARDWARE");
                                if (!StringsKt.contains$default((CharSequence) HARDWARE, (CharSequence) "ranchu", false, 2, (Object) null)) {
                                    Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                                    if (!StringsKt.contains$default((CharSequence) MODEL, (CharSequence) "google_sdk", false, 2, (Object) null)) {
                                        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                                        if (!StringsKt.contains$default((CharSequence) MODEL, (CharSequence) "Emulator", false, 2, (Object) null)) {
                                            Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                                            if (!StringsKt.contains$default((CharSequence) MODEL, (CharSequence) "Android SDK built for x86", false, 2, (Object) null)) {
                                                MANUFACTURER = str2;
                                                Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
                                                if (!StringsKt.contains$default((CharSequence) MANUFACTURER, (CharSequence) "Genymotion", false, 2, (Object) null)) {
                                                    PRODUCT = str;
                                                    Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                    if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "sdk_google", false, 2, (Object) null)) {
                                                        Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                        if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "google_sdk", false, 2, (Object) null)) {
                                                            Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                            if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "sdk", false, 2, (Object) null)) {
                                                                Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                                if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "sdk_x86", false, 2, (Object) null)) {
                                                                    Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                                    if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "sdk_gphone64_arm64", false, 2, (Object) null)) {
                                                                        Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                                        if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "vbox86p", false, 2, (Object) null)) {
                                                                            Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                                            if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "emulator", false, 2, (Object) null)) {
                                                                                Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                                                if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "simulator", false, 2, (Object) null)) {
                                                                                    oyaOvpOs(ruleObject.getRuleid(), ruleObject);
                                                                                    return;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                xAepMXB(ruleObject, "radioVersion" + radioVersion + " buildDetails::" + lowerCase + " isEmulaterNDKflag::" + strRootOemFromNDK + " CpuInfo::" + tf9n8a5.Jg4Z0Io9.aXYSYCVY(pJAFbdR.RaPoJxOyfM, false) + " UsbConfigfs::" + strSystemPropertyNative);
            }
            if (!z10) {
                z11 = false;
            } else {
                z11 = false;
            }
            Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
            boolean z15 = z11;
            if (StringsKt.startsWith$default(BRAND, p497q7.SFMiYa.URL_TYPE_GENERIC, false, 2, (Object) null)) {
                Intrinsics.checkNotNullExpressionValue(DEVICE, "DEVICE");
                if (!StringsKt.startsWith$default(DEVICE, p497q7.SFMiYa.URL_TYPE_GENERIC, false, 2, (Object) null)) {
                    Intrinsics.checkNotNullExpressionValue(FINGERPRINT, "FINGERPRINT");
                    if (!StringsKt.startsWith$default(FINGERPRINT, p497q7.SFMiYa.URL_TYPE_GENERIC, false, 2, (Object) null)) {
                        Intrinsics.checkNotNullExpressionValue(FINGERPRINT, "FINGERPRINT");
                        if (!StringsKt.startsWith$default(FINGERPRINT, SDKConstants.UNKNOWN, false, 2, (Object) null)) {
                            Intrinsics.checkNotNullExpressionValue(HARDWARE, "HARDWARE");
                            if (!StringsKt.contains$default((CharSequence) HARDWARE, (CharSequence) "goldfish", false, 2, (Object) null)) {
                                Intrinsics.checkNotNullExpressionValue(HARDWARE, "HARDWARE");
                                if (!StringsKt.contains$default((CharSequence) HARDWARE, (CharSequence) "ranchu", false, 2, (Object) null)) {
                                    Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                                    if (!StringsKt.contains$default((CharSequence) MODEL, (CharSequence) "google_sdk", false, 2, (Object) null)) {
                                        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                                        if (!StringsKt.contains$default((CharSequence) MODEL, (CharSequence) "Emulator", false, 2, (Object) null)) {
                                            Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                                            if (!StringsKt.contains$default((CharSequence) MODEL, (CharSequence) "Android SDK built for x86", false, 2, (Object) null)) {
                                                MANUFACTURER = str2;
                                                Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
                                                if (!StringsKt.contains$default((CharSequence) MANUFACTURER, (CharSequence) "Genymotion", false, 2, (Object) null)) {
                                                    PRODUCT = str;
                                                    Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                    if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "sdk_google", false, 2, (Object) null)) {
                                                        Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                        if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "google_sdk", false, 2, (Object) null)) {
                                                            Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                            if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "sdk", false, 2, (Object) null)) {
                                                                Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                                if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "sdk_x86", false, 2, (Object) null)) {
                                                                    Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                                    if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "sdk_gphone64_arm64", false, 2, (Object) null)) {
                                                                        Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                                        if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "vbox86p", false, 2, (Object) null)) {
                                                                            Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                                            if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "emulator", false, 2, (Object) null)) {
                                                                                Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                                                if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "simulator", false, 2, (Object) null)) {
                                                                                    oyaOvpOs(ruleObject.getRuleid(), ruleObject);
                                                                                    return;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                Intrinsics.checkNotNullExpressionValue(FINGERPRINT, "FINGERPRINT");
                if (!StringsKt.startsWith$default(FINGERPRINT, p497q7.SFMiYa.URL_TYPE_GENERIC, false, 2, (Object) null)) {
                    Intrinsics.checkNotNullExpressionValue(FINGERPRINT, "FINGERPRINT");
                    if (!StringsKt.startsWith$default(FINGERPRINT, SDKConstants.UNKNOWN, false, 2, (Object) null)) {
                        Intrinsics.checkNotNullExpressionValue(HARDWARE, "HARDWARE");
                        if (!StringsKt.contains$default((CharSequence) HARDWARE, (CharSequence) "goldfish", false, 2, (Object) null)) {
                            Intrinsics.checkNotNullExpressionValue(HARDWARE, "HARDWARE");
                            if (!StringsKt.contains$default((CharSequence) HARDWARE, (CharSequence) "ranchu", false, 2, (Object) null)) {
                                Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                                if (!StringsKt.contains$default((CharSequence) MODEL, (CharSequence) "google_sdk", false, 2, (Object) null)) {
                                    Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                                    if (!StringsKt.contains$default((CharSequence) MODEL, (CharSequence) "Emulator", false, 2, (Object) null)) {
                                        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                                        if (!StringsKt.contains$default((CharSequence) MODEL, (CharSequence) "Android SDK built for x86", false, 2, (Object) null)) {
                                            MANUFACTURER = str2;
                                            Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
                                            if (!StringsKt.contains$default((CharSequence) MANUFACTURER, (CharSequence) "Genymotion", false, 2, (Object) null)) {
                                                PRODUCT = str;
                                                Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "sdk_google", false, 2, (Object) null)) {
                                                    Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                    if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "google_sdk", false, 2, (Object) null)) {
                                                        Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                        if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "sdk", false, 2, (Object) null)) {
                                                            Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                            if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "sdk_x86", false, 2, (Object) null)) {
                                                                Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                                if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "sdk_gphone64_arm64", false, 2, (Object) null)) {
                                                                    Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                                    if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "vbox86p", false, 2, (Object) null)) {
                                                                        Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                                        if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "emulator", false, 2, (Object) null)) {
                                                                            Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                                            if (!StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "simulator", false, 2, (Object) null)) {
                                                                                oyaOvpOs(ruleObject.getRuleid(), ruleObject);
                                                                                return;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            xAepMXB(ruleObject, "radioVersion" + radioVersion + " buildDetails::" + lowerCase + " isEmulaterNDKflag::" + strRootOemFromNDK + " CpuInfo::" + tf9n8a5.Jg4Z0Io9.aXYSYCVY(pJAFbdR.RaPoJxOyfM, false) + " UsbConfigfs::" + strSystemPropertyNative);
        } catch (Exception e10) {
            LogUtil.INSTANCE.printException(e10);
        }
    }

    public static boolean pGHyP(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Object systemService = context.getSystemService(jGfEYZZVjlBl.gnahjDebLAPD);
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            return networkCapabilities != null && networkCapabilities.hasTransport(4);
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ScanUtils", String.valueOf(e10.getMessage()), e10);
            return false;
        }
    }
}
