package vu;

import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import klo.yui.bnm.NativeInteractor;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.BlackListAppInfo;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class MY3jR {
    public static final Object aXYSYCVY = new Object();
    public static final ArrayList eLbhX59K = new ArrayList();
    public static volatile HashMap eszJ2B0a;

    public static List aXYSYCVY() {
        try {
            return CollectionsKt.toMutableList((Collection) XbU7b.zPJpxWz("abl:").keySet());
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            e10.toString();
            logUtil.getClass();
            return new ArrayList();
        }
    }

    public static HashMap dUI84() {
        HashMap map;
        HashMap map2 = new HashMap();
        String str = "";
        try {
            try {
                String strDUI84 = XbU7b.dUI84("rule:ruleConfigResponse");
                if (strDUI84 != null) {
                    str = strDUI84;
                }
            } catch (Exception e10) {
                LogUtil.error$default(LogUtil.INSTANCE, "PrefRepository", e10.toString(), null, 4, null);
            }
            String string = str.toString();
            if (string.length() <= 0 || (map = (HashMap) new Gson().fromJson(string, NativeInteractor.INSTANCE.getRuleTypeObj())) == null) {
                map = map2;
            }
            if (!map.isEmpty()) {
                eszJ2B0a = map;
            }
            return map;
        } catch (Exception e11) {
            LogUtil logUtil = LogUtil.INSTANCE;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(e11);
            LogUtil.error$default(logUtil, "PrefRepository", sb2.toString(), null, 4, null);
            return map2;
        }
    }

    public static void eLbhX59K(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        try {
            XbU7b xbU7b = XbU7b.eszJ2B0a;
            String key = "vuln:" + rule.getRuleid() + "||" + rule.getMobileSessionID();
            Intrinsics.checkNotNullParameter(key, "key");
            XbU7b.eLbhX59K.remove(key);
            if (LksRT6.zDWsfFRp()) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(XbU7b.zDWsfFRp, null, null, new NUIvmoc(key, null), 3, null);
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "PrefRepository", e10.toString(), null, 4, null);
        }
    }

    public static BlackListAppInfo eszJ2B0a(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            XbU7b xbU7b = XbU7b.eszJ2B0a;
            String strDUI84 = XbU7b.dUI84("abl:" + key);
            if (strDUI84 == null) {
                strDUI84 = "";
            }
            if (strDUI84.length() == 0) {
                return null;
            }
            return (BlackListAppInfo) new Gson().fromJson(strDUI84, NativeInteractor.INSTANCE.getBlackListAppInfoTypeObj());
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "PrefRepository", e10.toString(), null, 4, null);
            return null;
        }
    }

    public static void ivfTYNl(ArrayList response) {
        Intrinsics.checkNotNullParameter(response, "response");
        String string = U080F.aXYSYCVY("", "app_protectt_uniqueMobileSessionID").toString();
        XbU7b xbU7b = XbU7b.eszJ2B0a;
        String json = new Gson().toJson(response);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        XbU7b.q1ORKN("skip:" + string, json);
    }

    public static ArrayList oZ7qYn() {
        ArrayList arrayList = new ArrayList();
        try {
            Iterator it2 = XbU7b.zPJpxWz("skip:").values().iterator();
            while (it2.hasNext()) {
                Object objFromJson = new Gson().fromJson((String) it2.next(), NativeInteractor.INSTANCE.getSkipRuleTypeObj());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                arrayList.addAll((Collection) objFromJson);
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "PrefRepository", e10.toString(), null, 4, null);
        }
        return arrayList;
    }

    public static ArrayList osx7Pl0E() {
        ArrayList arrayList = new ArrayList();
        try {
            Iterator it2 = XbU7b.zPJpxWz("locden:").values().iterator();
            while (it2.hasNext()) {
                Object objFromJson = new Gson().fromJson((String) it2.next(), NativeInteractor.INSTANCE.getSkipRuleTypeObj());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                arrayList.addAll((Collection) objFromJson);
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "PrefRepository", e10.toString(), null, 4, null);
        }
        return arrayList;
    }

    public static List rjljd6i() {
        ArrayList arrayList = new ArrayList();
        try {
            Iterator it2 = XbU7b.zPJpxWz("vuln:").values().iterator();
            while (it2.hasNext()) {
                try {
                    arrayList.add(new Gson().fromJson((String) it2.next(), Rule.class));
                } catch (Exception e10) {
                    LogUtil.error$default(LogUtil.INSTANCE, "PrefRepository", e10.toString(), null, 4, null);
                }
            }
        } catch (Exception e11) {
            LogUtil.error$default(LogUtil.INSTANCE, "PrefRepository", e11.toString(), null, 4, null);
        }
        return CollectionsKt.toMutableList((Collection) arrayList);
    }

    public static void zDWsfFRp(Rule rule, String str) {
        try {
            String json = new Gson().toJson(rule);
            XbU7b xbU7b = XbU7b.eszJ2B0a;
            Intrinsics.checkNotNull(json);
            XbU7b.q1ORKN("vuln:" + str, json);
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "PrefRepository", e10.toString(), null, 4, null);
        }
    }

    public static void zPJpxWz(ArrayList response) {
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            String string = U080F.aXYSYCVY("", "app_protectt_uniqueMobileSessionID").toString();
            XbU7b xbU7b = XbU7b.eszJ2B0a;
            String json = new Gson().toJson(response);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            XbU7b.q1ORKN("locden:" + string, json);
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "PrefRepository", e10.toString(), null, 4, null);
        }
    }
}
