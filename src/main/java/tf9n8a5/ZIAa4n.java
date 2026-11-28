package tf9n8a5;

import com.google.gson.Gson;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ChannelDetails;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.RulesConfigResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class ZIAa4n {
    public static final char[] eLbhX59K;
    public static final Gson eszJ2B0a = new Gson();
    public static final kotlinx.coroutines.QLaNltKD aXYSYCVY = kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY().plus(kotlinx.coroutines.S104V.aXYSYCVY(null, 1, null)));

    static {
        char[] charArray = "0123456789abcdef".toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        eLbhX59K = charArray;
    }

    public static RulesConfigResponse aXYSYCVY(InputStream inputStream) {
        List<Rule> ruleList;
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        try {
            try {
                byte[] bytes = ByteStreamsKt.readBytes(inputStream);
                CloseableKt.closeFinally(inputStream, null);
                if (bytes.length == 0) {
                    LogUtil.error$default(LogUtil.INSTANCE, "FeatureFileDecrypt", "Input stream was empty", null, 4, null);
                    return null;
                }
                String strOsx7Pl0E = osx7Pl0E(bytes);
                String strIvfTYNl = ivfTYNl();
                boolean z10 = true;
                boolean z11 = strIvfTYNl == null || strIvfTYNl.length() == 0;
                if (z11 || Intrinsics.areEqual(strOsx7Pl0E, strIvfTYNl)) {
                    z10 = false;
                }
                if (N5ObrQe.ewJcJR && !z11 && !z10) {
                    RulesConfigResponse rulesConfigResponseEszJ2B0a = eszJ2B0a();
                    if (rulesConfigResponseEszJ2B0a.getChannelDtls() != null && (ruleList = rulesConfigResponseEszJ2B0a.getRuleList()) != null && !ruleList.isEmpty()) {
                        LogUtil.INSTANCE.getClass();
                        return rulesConfigResponseEszJ2B0a;
                    }
                    LogUtil.INSTANCE.getClass();
                    return eLbhX59K(bytes);
                }
                LogUtil.INSTANCE.getClass();
                zDWsfFRp(strOsx7Pl0E);
                return eLbhX59K(bytes);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(inputStream, th2);
                    throw th3;
                }
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "FeatureFileDecrypt", "verifyJsonDecrypt failed: " + e10.getMessage(), null, 4, null);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003b  */
    /* JADX WARN: Code duplicated, block: B:13:0x0044  */
    /* JADX WARN: Code duplicated, block: B:15:0x005d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0077  */
    /* JADX WARN: Code duplicated, block: B:21:0x008f  */
    /* JADX WARN: Code duplicated, block: B:23:0x009e A[RETURN] */
    public static RulesConfigResponse eLbhX59K(byte[] bArr) {
        RulesConfigResponse rulesConfigResponse;
        ChannelDetails channelDtls;
        List<Rule> ruleList;
        String lastrulemodified;
        byte[] bArrELbhX59K = MHwrO.eLbhX59K(bArr);
        if (bArrELbhX59K != null) {
            String str = new String(bArrELbhX59K, Charsets.UTF_8);
            if (StringsKt.isBlank(str)) {
                LogUtil.error$default(LogUtil.INSTANCE, "FeatureFileDecrypt", "Decrypted content is blank", null, 4, null);
            } else {
                rulesConfigResponse = (RulesConfigResponse) eszJ2B0a.fromJson(str, RulesConfigResponse.class);
            }
            if (rulesConfigResponse != null) {
                return null;
            }
            N5ObrQe.wETBUi = true;
            channelDtls = rulesConfigResponse.getChannelDtls();
            if (channelDtls != null) {
                vu.U080F.aXYSYCVY = null;
                String json = new Gson().toJson(channelDtls);
                Intrinsics.checkNotNull(json);
                vu.U080F.uTIfLNK0(json, "app_protectt_imageFileChannelDetials_v2");
                lastrulemodified = channelDtls.getLastrulemodified();
                if (lastrulemodified != null) {
                    Intrinsics.checkNotNull(lastrulemodified);
                    vu.U080F.uTIfLNK0(lastrulemodified, "app_protectt_dateTimeForRuleConfigAPI");
                }
                if (vu.U080F.aXYSYCVY("", "app_protectt_Language_List").toString().length() == 0) {
                    LogUtil logUtil = LogUtil.INSTANCE;
                    channelDtls.getLangCode();
                    logUtil.getClass();
                    String langCode = channelDtls.getLangCode();
                    Intrinsics.checkNotNull(langCode);
                    vu.U080F.uTIfLNK0(langCode, "app_protectt_Language_List");
                }
            }
            ruleList = rulesConfigResponse.getRuleList();
            if (ruleList != null) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(aXYSYCVY, null, null, new ECK8f(ruleList, null), 3, null);
            }
            return rulesConfigResponse;
        }
        LogUtil.error$default(LogUtil.INSTANCE, "FeatureFileDecrypt", "Decryption returned null", null, 4, null);
        rulesConfigResponse = null;
        if (rulesConfigResponse != null) {
            return null;
        }
        N5ObrQe.wETBUi = true;
        channelDtls = rulesConfigResponse.getChannelDtls();
        if (channelDtls != null) {
            vu.U080F.aXYSYCVY = null;
            String json2 = new Gson().toJson(channelDtls);
            Intrinsics.checkNotNull(json2);
            vu.U080F.uTIfLNK0(json2, "app_protectt_imageFileChannelDetials_v2");
            lastrulemodified = channelDtls.getLastrulemodified();
            if (lastrulemodified != null) {
                Intrinsics.checkNotNull(lastrulemodified);
                vu.U080F.uTIfLNK0(lastrulemodified, "app_protectt_dateTimeForRuleConfigAPI");
            }
            if (vu.U080F.aXYSYCVY("", "app_protectt_Language_List").toString().length() == 0) {
                LogUtil logUtil2 = LogUtil.INSTANCE;
                channelDtls.getLangCode();
                logUtil2.getClass();
                String langCode2 = channelDtls.getLangCode();
                Intrinsics.checkNotNull(langCode2);
                vu.U080F.uTIfLNK0(langCode2, "app_protectt_Language_List");
            }
        }
        ruleList = rulesConfigResponse.getRuleList();
        if (ruleList != null) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(aXYSYCVY, null, null, new ECK8f(ruleList, null), 3, null);
        }
        return rulesConfigResponse;
    }

    public static RulesConfigResponse eszJ2B0a() {
        Collection collectionValues;
        ChannelDetails channelDetails = vu.U080F.aXYSYCVY;
        List<Rule> list = null;
        if (channelDetails == null) {
            try {
                channelDetails = (ChannelDetails) new Gson().fromJson(vu.U080F.aXYSYCVY("", "app_protectt_imageFileChannelDetials_v2").toString(), ChannelDetails.class);
                vu.U080F.aXYSYCVY = channelDetails;
            } catch (Exception e10) {
                LogUtil logUtil = LogUtil.INSTANCE;
                String name = vu.U080F.class.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                logUtil.error(name, e10.toString(), e10);
                channelDetails = null;
            }
        }
        zu.D4KLUvX d4KLUvX = N5ObrQe.fih7CMk;
        if (d4KLUvX != null && (collectionValues = d4KLUvX.eszJ2B0a().values()) != null) {
            list = CollectionsKt.toList(collectionValues);
        }
        RulesConfigResponse rulesConfigResponse = new RulesConfigResponse(null, false, null, null, null, null, null, 127, null);
        rulesConfigResponse.setRuleList(list);
        rulesConfigResponse.setChannelDtls(channelDetails);
        return rulesConfigResponse;
    }

    public static String ivfTYNl() {
        vu.XbU7b xbU7b = vu.XbU7b.eszJ2B0a;
        String strDUI84 = vu.XbU7b.dUI84("feat:F_HASH");
        if (strDUI84 == null) {
            return null;
        }
        return strDUI84;
    }

    public static String osx7Pl0E(byte[] bArr) {
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArr);
        StringBuilder sb2 = new StringBuilder(bArrDigest.length * 2);
        Intrinsics.checkNotNull(bArrDigest);
        for (byte b10 : bArrDigest) {
            char[] cArr = eLbhX59K;
            sb2.append(cArr[(b10 >>> 4) & 15]);
            sb2.append(cArr[b10 & 15]);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static void zDWsfFRp(String str) {
        vu.XbU7b xbU7b = vu.XbU7b.eszJ2B0a;
        vu.XbU7b.q1ORKN("feat:F_HASH", str);
    }
}
