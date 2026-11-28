package tf9n8a5;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.content.res.Resources;
import android.os.Build;
import android.provider.Settings;
import com.google.gson.Gson;
import com.paytm.network.utils.RedirectTrail;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.regex.Pattern;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import klo.yui.bnm.NativeInteractor;
import kotlin.UByte;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.common.helper.LoggingServiceUtil;
import p021ai.protectt.app.security.main.AppProtecttInteractor;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ChannelDetails;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.RulesConfigResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AliKj1I {
    public static Context aXYSYCVY;
    public static AliKj1I eszJ2B0a;

    public static String dUI84() {
        String string = vu.U080F.aXYSYCVY("", "app_protectt_Device_Info_v2").toString();
        if (StringsKt.contains$default((CharSequence) string, (CharSequence) "L1", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) string, (CharSequence) "L2", false, 2, (Object) null)) {
            return "0c03058694";
        }
        if (StringsKt.contains$default((CharSequence) string, (CharSequence) "L3", false, 2, (Object) null)) {
            return "fd5b396c4c";
        }
        if (StringsKt.contains$default((CharSequence) string, (CharSequence) "L4", false, 2, (Object) null)) {
            return "551135b416";
        }
        return StringsKt.contains$default((CharSequence) string, (CharSequence) "L5", false, 2, (Object) null) ? "2692dafa94" : "b4fe3d529d";
    }

    public static String eLbhX59K(File file) throws Throwable {
        FileInputStream fileInputStream;
        int i10;
        try {
            try {
                Intrinsics.checkNotNull(file);
                if (!file.exists()) {
                    return "";
                }
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                fileInputStream = new FileInputStream(file);
                try {
                    byte[] bArr = new byte[RedirectTrail.MAX_SERIALIZED_LEN];
                    Ref.IntRef intRef = new Ref.IntRef();
                    while (true) {
                        int i11 = fileInputStream.read(bArr);
                        intRef.element = i11;
                        if (i11 == -1) {
                            break;
                        }
                        messageDigest.update(bArr, 0, i11);
                    }
                    byte[] bArrDigest = messageDigest.digest();
                    messageDigest.update(bArrDigest);
                    StringBuilder sb2 = new StringBuilder();
                    for (byte b10 : bArrDigest) {
                        String string = Integer.toString(b10 + UByte.MIN_VALUE, 16);
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        String strSubstring = string.substring(1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        sb2.append(strSubstring);
                    }
                    String string2 = sb2.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    fileInputStream.close();
                    return string2;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e10) {
                LogUtil.INSTANCE.error("NDKTrustInteractor", e10.toString(), e10);
                return "";
            }
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
        th = th3;
        fileInputStream = null;
        if (fileInputStream != null) {
            fileInputStream.close();
        }
        throw th;
    }

    public static String eszJ2B0a() {
        if (N5ObrQe.drc1I == null) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String strSubstring = StringsKt.replace$default(string, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, "", false, 4, (Object) null).substring(0, 16);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            N5ObrQe.drc1I = strSubstring;
        }
        String str = N5ObrQe.drc1I;
        Intrinsics.checkNotNull(str);
        return str;
    }

    public static String mTWLV(String res) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        Intrinsics.checkNotNullParameter(res, "res");
        List listSplit$default = StringsKt.split$default((CharSequence) res, new String[]{"|"}, false, 0, 6, (Object) null);
        String getTrustpublickey = NativeInteractor.INSTANCE.getGetTrustpublickey();
        if (getTrustpublickey.length() == 0) {
            Context context = aXYSYCVY;
            Intrinsics.checkNotNull(context);
            getTrustpublickey = oZ7qYn(context);
        }
        return listSplit$default.get(0) + "|" + p164fa.AAnYcst.ivfTYNl((String) listSplit$default.get(1), p164fa.AAnYcst.osx7Pl0E(getTrustpublickey));
    }

    public static String oZ7qYn(Context context) {
        int identifier;
        Object next;
        File file = new File(context.getDir("dex", 0), "details.json");
        try {
            try {
                AppProtecttInteractor.Companion companion = AppProtecttInteractor.INSTANCE;
                if (StringsKt.equals(companion.getBaseAppFlavors(), "nonprod", true)) {
                    Resources resources = context.getResources();
                    NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
                    identifier = resources.getIdentifier(nativeInteractor.str22(), nativeInteractor.str27(), context.getPackageName());
                } else if (StringsKt.equals(companion.getBaseAppFlavors(), "prod", true)) {
                    Resources resources2 = context.getResources();
                    NativeInteractor nativeInteractor2 = NativeInteractor.INSTANCE;
                    identifier = resources2.getIdentifier(nativeInteractor2.str25(), nativeInteractor2.str27(), context.getPackageName());
                } else {
                    identifier = 0;
                }
                InputStream inputStreamOpenRawResource = context.getResources().openRawResource(identifier);
                Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new ByteArrayInputStream(MHwrO.eLbhX59K(MHwrO.aXYSYCVY(inputStreamOpenRawResource))));
                bufferedInputStream.available();
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                byte[] bArr = new byte[8192];
                Ref.IntRef intRef = new Ref.IntRef();
                while (true) {
                    int i10 = bufferedInputStream.read(bArr);
                    intRef.element = i10;
                    if (i10 == -1) {
                        break;
                    }
                    bufferedOutputStream.write(bArr, 0, i10);
                }
                bufferedOutputStream.close();
                bufferedInputStream.close();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), Charsets.UTF_8), 8192);
                try {
                    String text = TextStreamsKt.readText(bufferedReader);
                    Object obj = null;
                    CloseableKt.closeFinally(bufferedReader, null);
                    RulesConfigResponse rulesConfigResponse = (RulesConfigResponse) new Gson().fromJson(text, RulesConfigResponse.class);
                    List<Rule> ruleList = rulesConfigResponse.getRuleList();
                    Intrinsics.checkNotNull(ruleList);
                    Iterator<T> it2 = ruleList.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (((Rule) next).getRuleid() != 1004);
                    Rule rule = (Rule) next;
                    NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                    ChannelDetails channelDtls = rulesConfigResponse.getChannelDtls();
                    Intrinsics.checkNotNull(channelDtls);
                    String cloudprojectnum = channelDtls.getCloudprojectnum();
                    Intrinsics.checkNotNullParameter(cloudprojectnum, "<set-?>");
                    N5ObrQe.uNh1 = cloudprojectnum;
                    LogUtil logUtil = LogUtil.INSTANCE;
                    NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
                    Objects.toString(rule);
                    logUtil.getClass();
                    if (rule != null) {
                        N5ObrQe.uNh1.getClass();
                    }
                    List<Rule> ruleList2 = rulesConfigResponse.getRuleList();
                    Intrinsics.checkNotNull(ruleList2);
                    for (Object obj2 : ruleList2) {
                        if (((Rule) obj2).getRuleid() == 1006) {
                            obj = obj2;
                            break;
                        }
                    }
                    Rule rule2 = (Rule) obj;
                    NVYHbAY nVYHbAY3 = N5ObrQe.zhrt;
                    N5ObrQe.mKiB = Boolean.valueOf(rule2 != null);
                    if (rulesConfigResponse.getChannelDtls() == null) {
                        if (!file.exists()) {
                            return "";
                        }
                        file.delete();
                        return "";
                    }
                    NativeInteractor nativeInteractor3 = NativeInteractor.INSTANCE;
                    ChannelDetails channelDtls2 = rulesConfigResponse.getChannelDtls();
                    Intrinsics.checkNotNull(channelDtls2);
                    String exttrustpublickey = channelDtls2.getExttrustpublickey();
                    Intrinsics.checkNotNull(exttrustpublickey);
                    nativeInteractor3.setGetTrustpublickey(exttrustpublickey);
                    ChannelDetails channelDtls3 = rulesConfigResponse.getChannelDtls();
                    Intrinsics.checkNotNull(channelDtls3);
                    String exttrustpublickey2 = channelDtls3.getExttrustpublickey();
                    Intrinsics.checkNotNull(exttrustpublickey2);
                    if (file.exists()) {
                        file.delete();
                    }
                    return exttrustpublickey2;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(bufferedReader, th2);
                        throw th3;
                    }
                }
            } catch (IOException e10) {
                LogUtil.INSTANCE.error("NDKTrustInteractor", "Exception :: " + e10.getMessage(), e10);
                if (!file.exists()) {
                    return "";
                }
            }
        } catch (Throwable th4) {
            if (file.exists()) {
                file.delete();
            }
            throw th4;
        }
    }

    public static void osx7Pl0E(Context context) throws Throwable {
        Boolean boolValueOf;
        String strReplace$default;
        boolean z10;
        try {
            String sourceDir = context.getApplicationInfo().sourceDir;
            Intrinsics.checkNotNullExpressionValue(sourceDir, "sourceDir");
            File file = new File(StringsKt.removeSuffix(sourceDir, (CharSequence) "base.apk"));
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                int length = fileArrListFiles.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        z10 = false;
                        break;
                    }
                    File file2 = fileArrListFiles[i10];
                    String name = file2.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (StringsKt.startsWith$default(name, "split", false, 2, (Object) null)) {
                        String name2 = file2.getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                        if (StringsKt.endsWith$default(name2, ".apk", false, 2, (Object) null)) {
                            z10 = true;
                            break;
                        }
                    }
                    i10++;
                }
                boolValueOf = Boolean.valueOf(z10);
            } else {
                boolValueOf = null;
            }
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue()) {
                File[] fileArrListFiles2 = file.listFiles();
                Intrinsics.checkNotNull(fileArrListFiles2);
                for (File file3 : fileArrListFiles2) {
                    String[] strArr = Build.SUPPORTED_ABIS;
                    String str = strArr[0];
                    Intrinsics.checkNotNullExpressionValue(str, "get(...)");
                    if (StringsKt.contains$default((CharSequence) str, (CharSequence) Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, false, 2, (Object) null)) {
                        String str2 = strArr[0];
                        Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
                        strReplace$default = StringsKt.replace$default(str2, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, "_", false, 4, (Object) null);
                    } else {
                        strReplace$default = strArr[0];
                        Intrinsics.checkNotNull(strReplace$default);
                    }
                    String name3 = file3.getName();
                    Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                    if (StringsKt.startsWith$default(name3, "split", false, 2, (Object) null)) {
                        String name4 = file3.getName();
                        Intrinsics.checkNotNullExpressionValue(name4, "getName(...)");
                        if (StringsKt.endsWith$default(name4, ".apk", false, 2, (Object) null)) {
                            String name5 = file3.getName();
                            Intrinsics.checkNotNullExpressionValue(name5, "getName(...)");
                            if (StringsKt.contains$default((CharSequence) name5, (CharSequence) strReplace$default, false, 2, (Object) null)) {
                                eLbhX59K(new File(file3.getAbsolutePath()));
                                return;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("NDKTrustInteractor", "Exception :: " + e10.getMessage(), e10);
        }
    }

    public static void q1ORKN(Context context) throws Throwable {
        try {
            String sourceDir = context.getApplicationInfo().sourceDir;
            Intrinsics.checkNotNullExpressionValue(sourceDir, "sourceDir");
            File[] fileArrListFiles = new File(StringsKt.removeSuffix(sourceDir, (CharSequence) "base.apk") + "lib").listFiles();
            Intrinsics.checkNotNull(fileArrListFiles);
            for (File file : fileArrListFiles) {
                File[] fileArrListFiles2 = file.listFiles();
                Intrinsics.checkNotNull(fileArrListFiles2);
                if (fileArrListFiles2.length != 0) {
                    File[] fileArrListFiles3 = file.listFiles();
                    Intrinsics.checkNotNull(fileArrListFiles3);
                    String strELbhX59K = "";
                    String strELbhX59K2 = "";
                    for (File file2 : fileArrListFiles3) {
                        if (file2.getName().equals("libitsobciw.so")) {
                            strELbhX59K = eLbhX59K(new File(file2.getAbsolutePath()));
                        }
                        if (file2.getName().equals("libhxzimxwy.so")) {
                            strELbhX59K2 = eLbhX59K(new File(file2.getAbsolutePath()));
                        }
                    }
                    Intrinsics.checkNotNullExpressionValue(U9.MY3jR.aXYSYCVY(strELbhX59K + strELbhX59K2), "getSha256Hash(...)");
                    return;
                }
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("NDKTrustInteractor", "Exception :: " + e10.getMessage(), e10);
        }
    }

    public static String qLLw0g(Context context, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        int i10 = Settings.Global.getInt(context.getContentResolver(), "auto_time", 0);
        if (!StringsKt.contains$default((CharSequence) str, (CharSequence) "@", false, 2, (Object) null)) {
            return "@" + jCurrentTimeMillis + "|" + i10;
        }
        return "@" + jCurrentTimeMillis + "|" + i10 + "|" + StringsKt.split$default((CharSequence) str, new String[]{"@"}, false, 0, 6, (Object) null).get(1);
    }

    public static String uTIfLNK0() {
        if (N5ObrQe.wiUay == null) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            N5ObrQe.wiUay = StringsKt.replace$default(string, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, "", false, 4, (Object) null);
        }
        String str = N5ObrQe.wiUay;
        Intrinsics.checkNotNull(str);
        return str;
    }

    public static String uYRSwDm(Context context) {
        try {
            if (Build.VERSION.SDK_INT < 28) {
                Signature[] signatureArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures;
                Intrinsics.checkNotNull(signatureArr);
                if (signatureArr.length <= 0) {
                    return "";
                }
                String charsString = signatureArr[0].toCharsString();
                Intrinsics.checkNotNullExpressionValue(charsString, "toCharsString(...)");
                return charsString;
            }
            SigningInfo signingInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 134217728).signingInfo;
            Intrinsics.checkNotNull(signingInfo);
            Signature[] signingCertificateHistory = signingInfo.getSigningCertificateHistory();
            Intrinsics.checkNotNull(signingCertificateHistory);
            if (signingCertificateHistory.length <= 0) {
                return "";
            }
            String charsString2 = signingCertificateHistory[0].toCharsString();
            Intrinsics.checkNotNullExpressionValue(charsString2, "toCharsString(...)");
            return charsString2;
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            e10.toString();
            logUtil.getClass();
            return "";
        }
    }

    public static String yxejkub(Context context, String nonce) {
        boolean zPartOneGenR;
        boolean zYdGaB1bU;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        try {
            String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
            NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
            String hashOP = nativeInteractor.getHashOP(nonce, String.valueOf(Z9.Ncz6mJ.qCP0O(context)));
            String hashOP2 = nativeInteractor.getHashOP(nonce, String.valueOf(Z9.Ncz6mJ.pGHyP(context)));
            PackageManager packageManager = context.getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
            String packageName = context.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            ArrayList arrayListEszJ2B0a = T9.AAnYcst.eszJ2B0a(packageManager, packageName);
            Intrinsics.checkNotNull(arrayListEszJ2B0a);
            String strValueOf = String.valueOf(arrayListEszJ2B0a.get(0));
            String hashOP3 = nativeInteractor.getHashOP(nonce, nativeInteractor.getAppState(context));
            String hashOP4 = nativeInteractor.getHashOP(nonce, String.valueOf(Z9.Ncz6mJ.zgyCN88q(context).length() > 0));
            String hashOP5 = nativeInteractor.getHashOP(nonce, String.valueOf((N5ObrQe.moak7X0 && AppProtecttInteractor.INSTANCE.getTriggerCheck()) ? false : true));
            Intrinsics.checkNotNullParameter(context, "<set-?>");
            N5ObrQe.lDX89 = context;
            aXYSYCVY = context;
            HashMap map = vu.MY3jR.eszJ2B0a;
            Intrinsics.checkNotNullParameter(context, "context");
            vu.XbU7b.zDWsfFRp(context);
            String string2 = vu.U080F.aXYSYCVY("", "app_protectt_Device_Info_v2").toString();
            if (string2.length() > 0) {
                zPartOneGenR = LoggingServiceUtil.INSTANCE.partOneGenR(string2, context);
                zYdGaB1bU = Z9.Ncz6mJ.ydGaB1bU(string2);
            } else {
                zPartOneGenR = LoggingServiceUtil.INSTANCE.partOneGenR(vu.U080F.aXYSYCVY("", "app_protectt_Device_Info_v2").toString(), context);
                zYdGaB1bU = Z9.Ncz6mJ.ydGaB1bU(vu.U080F.aXYSYCVY("", "app_protectt_Device_Info_v2").toString());
            }
            String str = string + "#" + nativeInteractor.getHashOP(nonce, String.valueOf(zPartOneGenR)) + "#" + nativeInteractor.getHashOP(nonce, String.valueOf(zYdGaB1bU)) + "#" + hashOP3 + "#" + hashOP4 + "#" + hashOP + "#" + hashOP2 + "#" + strValueOf + "#" + dUI84() + "#" + hashOP5;
            LogUtil.INSTANCE.getClass();
            return str;
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(e10);
            LogUtil.error$default(logUtil, "NDKTrustInteractor", sb2.toString(), null, 4, null);
            return "NA";
        }
    }

    public static String zDWsfFRp(String str) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        String getTrustpublickey = NativeInteractor.INSTANCE.getGetTrustpublickey();
        if (getTrustpublickey.length() == 0) {
            Context context = aXYSYCVY;
            Intrinsics.checkNotNull(context);
            getTrustpublickey = oZ7qYn(context);
        }
        String strEszJ2B0a = QKCGraM.eszJ2B0a(getTrustpublickey, str);
        Intrinsics.checkNotNullExpressionValue(strEszJ2B0a, "getRsa(...)");
        return strEszJ2B0a;
    }

    public static String zPJpxWz() {
        try {
            return vu.U080F.aXYSYCVY("", "app_protectt_Device_Info").toString();
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "NDKTrustInteractor", e10.toString(), null, 4, null);
            return null;
        }
    }

    public final synchronized String aXYSYCVY(Context context, String input) {
        try {
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                try {
                    aXYSYCVY = context;
                    String strRjljd6i = rjljd6i(context, input);
                    String strQuote = Pattern.quote("|");
                    Intrinsics.checkNotNullExpressionValue(strQuote, "quote(...)");
                    String[] strArr = (String[]) new Regex(strQuote).split(strRjljd6i, 0).toArray(new String[0]);
                    String strZPJpxWz = zPJpxWz();
                    LogUtil.INSTANCE.getClass();
                    if (strZPJpxWz != null && strZPJpxWz.length() != 0) {
                        return strArr[0] + "|" + zDWsfFRp(strArr[1]) + "|" + zDWsfFRp(uTIfLNK0() + "#" + eszJ2B0a() + qLLw0g(context, input)) + "|" + zDWsfFRp(strZPJpxWz);
                    }
                    return strArr[0] + "|" + zDWsfFRp(strArr[1]) + "|" + zDWsfFRp(uTIfLNK0() + "#" + eszJ2B0a() + qLLw0g(context, input)) + "|" + zDWsfFRp("NA");
                } catch (Exception e10) {
                    LogUtil.INSTANCE.error("NDKTrustInteractor", "Exception :: " + e10.getMessage(), e10);
                    return "NA";
                }
            } catch (UnsatisfiedLinkError e11) {
                LogUtil.error$default(LogUtil.INSTANCE, "NDKTrustInteractor", "Exception :: " + e11.getMessage(), null, 4, null);
                return "NA";
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized String ivfTYNl(String input, Context context, String flavor) {
        String strAXYSYCVY;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(flavor, "flavor");
        try {
            aXYSYCVY = context;
            AppProtecttInteractor.INSTANCE.setBaseAppFlavors(flavor);
            String strELbhX59K = T9.GU39Hcg.eLbhX59K.eszJ2B0a(context).eLbhX59K();
            String strUYRSwDm = uYRSwDm(context);
            Z9.Ncz6mJ ncz6mJ = Z9.Ncz6mJ.eszJ2B0a;
            String strRrOpSI = Z9.Ncz6mJ.rrOpSI(strUYRSwDm + strELbhX59K);
            LogUtil.INSTANCE.getClass();
            String str = strRrOpSI + "|" + input;
            NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
            strAXYSYCVY = p164fa.AAnYcst.aXYSYCVY(str, nativeInteractor.getTIkey(), nativeInteractor.getTIIv());
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "NDKTrustInteractor", e10.toString(), null, 4, null);
            return "";
        }
        return strAXYSYCVY + "|" + Z9.Ncz6mJ.rrOpSI(strAXYSYCVY);
    }

    public final synchronized String rjljd6i(Context context, String input) {
        boolean zBooleanValue;
        String strAXYSYCVY;
        String strAXYSYCVY2;
        try {
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                String strYxejkub = yxejkub(context, input);
                try {
                    Boolean bool = N5ObrQe.mKiB;
                    if (bool == null) {
                        oZ7qYn(context);
                        Boolean bool2 = N5ObrQe.mKiB;
                        Intrinsics.checkNotNull(bool2);
                        zBooleanValue = bool2.booleanValue();
                    } else {
                        Intrinsics.checkNotNull(bool);
                        zBooleanValue = bool.booleanValue();
                    }
                } catch (Exception e10) {
                    LogUtil.error$default(LogUtil.INSTANCE, "NDKTrustInteractor", e10.toString(), null, 4, null);
                    zBooleanValue = true;
                }
                if (zBooleanValue) {
                    String strUYRSwDm = uYRSwDm(context);
                    String str = (String) StringsKt.split$default((CharSequence) T9.GU39Hcg.eLbhX59K.eszJ2B0a(context).eszJ2B0a(), new String[]{"@"}, false, 0, 6, (Object) null).get(0);
                    q1ORKN(context);
                    osx7Pl0E(context);
                    if (strUYRSwDm.length() == 0) {
                        strUYRSwDm = "";
                    }
                    if (str.length() == 0) {
                        str = "";
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append((Object) strUYRSwDm);
                    sb2.append((Object) str);
                    String string = sb2.toString();
                    LogUtil.INSTANCE.getClass();
                    strAXYSYCVY = U9.MY3jR.aXYSYCVY(string);
                    Intrinsics.checkNotNullExpressionValue(strAXYSYCVY, "getSha256Hash(...)");
                } else {
                    strAXYSYCVY = "NA";
                }
                LogUtil.INSTANCE.getClass();
                strAXYSYCVY2 = new U9.AAnYcst().aXYSYCVY(strAXYSYCVY + "|" + input + "|" + strYxejkub, uTIfLNK0(), eszJ2B0a());
            } catch (Exception e11) {
                LogUtil.INSTANCE.error("NDKTrustInteractor", e11.toString(), e11);
                return "";
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return strAXYSYCVY2 + "|" + U9.MY3jR.aXYSYCVY(strAXYSYCVY2);
    }
}
