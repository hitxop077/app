package p104db;

import V9.CuakH3s9;
import V9.D4KLUvX;
import Z9.ANa7XE;
import Z9.Ic4QO;
import Z9.MwFCYRl;
import Z9.Ncz6mJ;
import Z9.WK4bFH;
import android.app.Activity;
import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import klo.yui.bnm.NativeInteractor;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.AppProtecttInteractor;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;
import p497q7.SFMiYa;
import pu.MY3jR;
import tf9n8a5.KPH7ZX6;
import vu.U080F;
import xu.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class ItX6BnZf {
    public static String dUI84 = "";
    public static boolean ivfTYNl;
    public static boolean osx7Pl0E;
    public static ItX6BnZf zDWsfFRp;
    public final U080F aXYSYCVY;
    public final MY3jR eLbhX59K;
    public final MwFCYRl eszJ2B0a;
    public static final ArrayList oZ7qYn = new ArrayList();
    public static ArrayList rjljd6i = new ArrayList();
    public static ArrayList zPJpxWz = new ArrayList();

    public ItX6BnZf(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        HashMap map = MwFCYRl.aXYSYCVY;
        this.eszJ2B0a = WK4bFH.eszJ2B0a();
        this.aXYSYCVY = U080F.eszJ2B0a;
        if (MY3jR.eLbhX59K == null) {
            MY3jR.eLbhX59K = new MY3jR();
        }
        MY3jR mY3jR = MY3jR.eLbhX59K;
        Intrinsics.checkNotNull(mY3jR);
        this.eLbhX59K = mY3jR;
    }

    public static String eLbhX59K(ArrayList arrayList, String str, String str2, String str3) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            String str4 = (String) obj;
            if (str4 != null && !StringsKt.isBlank(str4)) {
                arrayList2.add(obj);
            }
        }
        if (str != null && str.length() != 0 && arrayList2.contains(str)) {
            return "HOne-" + str;
        }
        if (str2 != null && str2.length() != 0 && arrayList2.contains(str2)) {
            return "HTwo-" + str2;
        }
        if (str3 == null || str3.length() == 0 || !arrayList2.contains(str3)) {
            return "";
        }
        return "HThree-" + str3;
    }

    public static final void qLLw0g(String info) {
        Intrinsics.checkNotNullParameter(info, "$info");
        if (ANa7XE.pGHyP()) {
            LogUtil.INSTANCE.getClass();
            N1vNRFSd n1vNRFSd = CuakH3s9.akPTh9t;
            if (n1vNRFSd == null) {
                ArrayList arrayList = CuakH3s9.rCZ0V;
                Objects.toString(arrayList);
                if (arrayList.contains(info)) {
                    return;
                }
                arrayList.add(info);
                return;
            }
            Intrinsics.checkNotNull(n1vNRFSd);
            ArrayList arrayList2 = n1vNRFSd.fdmP9GD;
            if (arrayList2.contains(info)) {
                return;
            }
            arrayList2.toString();
            D4KLUvX.aXYSYCVY(info);
            N1vNRFSd n1vNRFSd2 = CuakH3s9.akPTh9t;
            Intrinsics.checkNotNull(n1vNRFSd2);
            n1vNRFSd2.notifyDataSetChanged();
            return;
        }
        Ic4QO ic4QO = N5ObrQe.b21f;
        Intrinsics.checkNotNull(ic4QO);
        if (ic4QO.oZ7qYn == null) {
            return;
        }
        Ic4QO ic4QO2 = N5ObrQe.b21f;
        Intrinsics.checkNotNull(ic4QO2);
        N1vNRFSd n1vNRFSd3 = ic4QO2.oZ7qYn;
        Intrinsics.checkNotNull(n1vNRFSd3);
        if (n1vNRFSd3.fdmP9GD.contains(info)) {
            return;
        }
        Ic4QO ic4QO3 = N5ObrQe.b21f;
        Intrinsics.checkNotNull(ic4QO3);
        ic4QO3.eImdmIyv(info);
        Ic4QO ic4QO4 = N5ObrQe.b21f;
        Intrinsics.checkNotNull(ic4QO4);
        N1vNRFSd n1vNRFSd4 = ic4QO4.oZ7qYn;
        Intrinsics.checkNotNull(n1vNRFSd4);
        n1vNRFSd4.notifyDataSetChanged();
    }

    public final void dUI84(Rule rule, ArrayList arrayList, List list) {
        LogUtil.INSTANCE.getClass();
        if (ivfTYNl) {
            return;
        }
        ivfTYNl = true;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new ZKBAd(list, this, arrayList, rule, null), 2, null);
    }

    public final String eszJ2B0a() {
        this.aXYSYCVY.getClass();
        String string = U080F.aXYSYCVY("", "app_protectt_BlockListApp").toString();
        if (string.length() > 0) {
            LogUtil.INSTANCE.getClass();
            Object obj = StringsKt.split$default((CharSequence) string, new String[]{"||"}, false, 0, 6, (Object) null).get(0);
            this.aXYSYCVY.getClass();
            if (!Intrinsics.areEqual(obj, U080F.aXYSYCVY("", "app_protectt_uniqueMobileSessionID").toString())) {
                return "HashValue Results:" + string;
            }
        }
        return "";
    }

    public final void ivfTYNl(Rule rule, final String str) {
        String strAXYSYCVY = aXYSYCVY("");
        if (strAXYSYCVY.length() > 0 && !Intrinsics.areEqual(strAXYSYCVY, SFMiYa.SMS_CONSENT_LIST_V2)) {
            zPJpxWz(rule, strAXYSYCVY);
        }
        String ruleaction = rule.getRuleaction();
        Lazy lazy = KPH7ZX6.ivfTYNl;
        if (Intrinsics.areEqual(ruleaction, (String) lazy.getValue()) || N5ObrQe.vBdd.contains(Integer.valueOf(rule.getRuleid())) || N5ObrQe.jN7PT.contains(Integer.valueOf(rule.getRuleid()))) {
            if (Intrinsics.areEqual(rule.getRuleaction(), (String) lazy.getValue())) {
                CopyOnWriteArrayList copyOnWriteArrayList = N5ObrQe.jN7PT;
                if (!copyOnWriteArrayList.contains(Integer.valueOf(rule.getRuleid()))) {
                    int ruleid = rule.getRuleid();
                    if (copyOnWriteArrayList.contains(Integer.valueOf(ruleid))) {
                        return;
                    }
                    copyOnWriteArrayList.add(Integer.valueOf(ruleid));
                    return;
                }
            }
            Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity);
            currentActivity.runOnUiThread(new Runnable() { // from class: db.AliKj1I
                @Override // java.lang.Runnable
                public final void run() {
                    ItX6BnZf.qLLw0g(str);
                }
            });
            return;
        }
        ArrayList arrayList = CuakH3s9.rCZ0V;
        if (!arrayList.contains(str)) {
            arrayList.add(str);
        }
        Integer numValueOf = Integer.valueOf(rule.getRuleid());
        String title = rule.getTitle();
        Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
        String strBJd1xA = Ncz6mJ.bJd1xA(NVYHbAY.yDLVZ(), NativeInteractor.INSTANCE.str9());
        String msg = rule.getMsg();
        String ruleaction2 = rule.getRuleaction();
        String shortdescription = rule.getShortdescription();
        String recommendation = rule.getRecommendation();
        String redirecturl = rule.getRedirecturl();
        Intrinsics.checkNotNull(redirecturl);
        Response response = new Response(numValueOf, title, strBJd1xA, msg, ruleaction2, str, shortdescription, recommendation, redirecturl, rule.getForceCloseTime(), rule.getClearDataFlag(), null, rule.getRuleMessage());
        N5ObrQe n5ObrQe = N5ObrQe.jEgI;
        if (n5ObrQe != null) {
            n5ObrQe.xqdx76rP(response);
        }
    }

    public final void oZ7qYn(ArrayList arrayList, ArrayList arrayList2, Rule rule) {
        try {
            LogUtil logUtil = LogUtil.INSTANCE;
            Objects.toString(N5ObrQe.zdpdaY);
            logUtil.getClass();
            rjljd6i(rule, "onResume");
            Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new RNKsLmd(this, arrayList, rule, arrayList2, null), 2, null);
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("AppBlockListing", e10.toString(), e10);
        }
    }

    public final void osx7Pl0E(Rule rule, String str, String str2) {
        Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new Bv3FS(str, rule, str2, this, null), 2, null);
    }

    public final void rjljd6i(Rule rule, String from) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        Intrinsics.checkNotNullParameter(from, "from");
        int i10 = 0;
        if (!N5ObrQe.zdpdaY.isEmpty()) {
            ArrayList arrayList = N5ObrQe.zdpdaY;
            int size = arrayList.size();
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                osx7Pl0E(rule, (String) obj, from);
            }
            return;
        }
        String ruleaction = rule.getRuleaction();
        NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
        if ((Intrinsics.areEqual(ruleaction, nativeInteractor.str37()) || Intrinsics.areEqual(rule.getRuleaction(), nativeInteractor.str36()) || Intrinsics.areEqual(rule.getRuleaction(), nativeInteractor.str308())) && Intrinsics.areEqual(from, "SecondScreen")) {
            ArrayList arrayList2 = CuakH3s9.rCZ0V;
            if (arrayList2.isEmpty()) {
                return;
            }
            int size2 = arrayList2.size();
            while (i10 < size2) {
                Object obj2 = arrayList2.get(i10);
                i10++;
                osx7Pl0E(rule, (String) obj2, from);
            }
        }
    }

    public final void zDWsfFRp(Rule ruleObject) {
        Intrinsics.checkNotNullParameter(ruleObject, "ruleObject");
        if (dUI84.length() == 0 && eszJ2B0a().length() > 0) {
            dUI84 = eszJ2B0a();
            this.aXYSYCVY.getClass();
            Intrinsics.checkNotNullParameter("", "appName");
            U080F.uTIfLNK0("", "app_protectt_BlockListApp");
        }
        if (N5ObrQe.vBdd.contains(Integer.valueOf(ruleObject.getRuleid()))) {
            return;
        }
        if (Intrinsics.areEqual(ruleObject.getRuleaction(), (String) KPH7ZX6.ivfTYNl.getValue()) && N5ObrQe.jN7PT.contains(Integer.valueOf(ruleObject.getRuleid()))) {
            return;
        }
        Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new AXWzg4r(ruleObject, this, null), 2, null);
    }

    public final void zPJpxWz(Rule rule, String str) {
        if (str.length() <= 0 || Intrinsics.areEqual(str, SFMiYa.SMS_CONSENT_LIST_V2)) {
            LogUtil.INSTANCE.getClass();
            return;
        }
        LogUtil.INSTANCE.getClass();
        this.aXYSYCVY.getClass();
        rule.setMobileSessionID(U080F.aXYSYCVY("", "app_protectt_uniqueMobileSessionID").toString());
        rule.setThreatDateAndTime(Ncz6mJ.aNB31q());
        this.aXYSYCVY.getClass();
        rule.setThreatDetectedFlag(U080F.aXYSYCVY("online", "app_protectt_threatDetectedFlag").toString());
        if (dUI84.length() > 0) {
            rule.setResult(str + "|-|" + dUI84);
        } else {
            rule.setResult(str);
        }
        this.eszJ2B0a.eLbhX59K(rule);
    }

    public final String aXYSYCVY(String str) {
        ArrayList arrayList = oZ7qYn;
        if (!arrayList.contains(str) && str.length() > 0) {
            arrayList.add(str);
            this.aXYSYCVY.getClass();
            String appName = U080F.aXYSYCVY("", "app_protectt_uniqueMobileSessionID").toString() + "||" + arrayList;
            this.aXYSYCVY.getClass();
            Intrinsics.checkNotNullParameter(appName, "appName");
            U080F.uTIfLNK0(appName, aOrlEQzSQza.mULJcCMOAg);
        }
        if (arrayList.isEmpty()) {
            return "";
        }
        String string = arrayList.toString();
        Intrinsics.checkNotNull(string);
        return string;
    }
}
