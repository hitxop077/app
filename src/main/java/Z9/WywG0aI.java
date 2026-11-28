package Z9;

import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.google.gson.Gson;
import java.util.concurrent.CopyOnWriteArrayList;
import klo.yui.bnm.NativeInteractor;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class WywG0aI implements View.OnTouchListener {
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View v10, MotionEvent event) {
        Intrinsics.checkNotNullParameter(v10, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Object systemService = NVYHbAY.yDLVZ().getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            if (((InputMethodManager) systemService).isAcceptingText()) {
                LogUtil logUtil = LogUtil.INSTANCE;
                Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                logUtil.getClass();
                return false;
            }
            LogUtil logUtil2 = LogUtil.INSTANCE;
            Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
            event.getFlags();
            logUtil2.getClass();
            if (event.getFlags() != 2) {
                return false;
            }
            Rule rule = N5ObrQe.mF08x5;
            if ((rule != null ? rule.getResult() : null) != null) {
                return false;
            }
            Rule rule2 = N5ObrQe.mF08x5;
            if (rule2 == null) {
                return true;
            }
            Intrinsics.checkNotNull(rule2);
            rule2.setMobileSessionID(vu.U080F.aXYSYCVY("", "app_protectt_uniqueMobileSessionID").toString());
            Rule rule3 = N5ObrQe.mF08x5;
            Intrinsics.checkNotNull(rule3);
            rule3.setThreatDateAndTime(Ncz6mJ.aNB31q());
            Rule rule4 = N5ObrQe.mF08x5;
            Intrinsics.checkNotNull(rule4);
            rule4.setThreatDetectedFlag(vu.U080F.aXYSYCVY("online", "app_protectt_threatDetectedFlag").toString());
            Rule rule5 = N5ObrQe.mF08x5;
            Intrinsics.checkNotNull(rule5);
            Integer numValueOf = Integer.valueOf(rule5.getRuleid());
            Rule rule6 = N5ObrQe.mF08x5;
            Intrinsics.checkNotNull(rule6);
            String title = rule6.getTitle();
            String strBJd1xA = Ncz6mJ.bJd1xA(NVYHbAY.yDLVZ(), NativeInteractor.INSTANCE.str9());
            Rule rule7 = N5ObrQe.mF08x5;
            Intrinsics.checkNotNull(rule7);
            String msg = rule7.getMsg();
            Rule rule8 = N5ObrQe.mF08x5;
            Intrinsics.checkNotNull(rule8);
            String ruleaction = rule8.getRuleaction();
            Rule rule9 = N5ObrQe.mF08x5;
            Intrinsics.checkNotNull(rule9);
            String shortdescription = rule9.getShortdescription();
            Intrinsics.checkNotNull(shortdescription);
            Rule rule10 = N5ObrQe.mF08x5;
            Intrinsics.checkNotNull(rule10);
            String recommendation = rule10.getRecommendation();
            Intrinsics.checkNotNull(recommendation);
            Rule rule11 = N5ObrQe.mF08x5;
            Intrinsics.checkNotNull(rule11);
            String redirecturl = rule11.getRedirecturl();
            Intrinsics.checkNotNull(redirecturl);
            Rule rule12 = N5ObrQe.mF08x5;
            Intrinsics.checkNotNull(rule12);
            int forceCloseTime = rule12.getForceCloseTime();
            Rule rule13 = N5ObrQe.mF08x5;
            Intrinsics.checkNotNull(rule13);
            boolean clearDataFlag = rule13.getClearDataFlag();
            Rule rule14 = N5ObrQe.mF08x5;
            Intrinsics.checkNotNull(rule14);
            Response response = new Response(numValueOf, title, strBJd1xA, msg, ruleaction, shortdescription, recommendation, redirecturl, forceCloseTime, clearDataFlag, null, rule14.getRuleMessage());
            String json = new Gson().toJson(response);
            Rule rule15 = N5ObrQe.mF08x5;
            Intrinsics.checkNotNull(rule15);
            rule15.setResult(json);
            Rule rule16 = N5ObrQe.mF08x5;
            Intrinsics.checkNotNull(rule16);
            String ruleaction2 = rule16.getRuleaction();
            Lazy lazy = tf9n8a5.KPH7ZX6.ivfTYNl;
            if (!Intrinsics.areEqual(ruleaction2, (String) lazy.getValue()) && !CollectionsKt.contains(N5ObrQe.vBdd, response.getVulnerabilityCode()) && !CollectionsKt.contains(N5ObrQe.jN7PT, response.getVulnerabilityCode())) {
                MwFCYRl mwFCYRl = Ncz6mJ.rjljd6i;
                Rule rule17 = N5ObrQe.mF08x5;
                Intrinsics.checkNotNull(rule17);
                mwFCYRl.eLbhX59K(rule17);
                N5ObrQe n5ObrQe = N5ObrQe.jEgI;
                if (n5ObrQe == null) {
                    return true;
                }
                n5ObrQe.xqdx76rP(response);
                return true;
            }
            Rule rule18 = N5ObrQe.mF08x5;
            Intrinsics.checkNotNull(rule18);
            if (!Intrinsics.areEqual(rule18.getRuleaction(), (String) lazy.getValue())) {
                return true;
            }
            Integer vulnerabilityCode = response.getVulnerabilityCode();
            Intrinsics.checkNotNull(vulnerabilityCode);
            vulnerabilityCode.getClass();
            CopyOnWriteArrayList copyOnWriteArrayList = N5ObrQe.jN7PT;
            if (!copyOnWriteArrayList.contains(vulnerabilityCode)) {
                copyOnWriteArrayList.add(vulnerabilityCode);
            }
            MwFCYRl mwFCYRl2 = Ncz6mJ.rjljd6i;
            Rule rule19 = N5ObrQe.mF08x5;
            Intrinsics.checkNotNull(rule19);
            mwFCYRl2.eLbhX59K(rule19);
            return true;
        } catch (Exception e10) {
            LogUtil logUtil3 = LogUtil.INSTANCE;
            Ncz6mJ ncz6mJ3 = Ncz6mJ.eszJ2B0a;
            logUtil3.error("ScanUtils", "filterTouchListener" + e10, e10);
            return false;
        }
    }
}
