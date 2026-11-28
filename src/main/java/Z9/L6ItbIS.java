package Z9;

import android.app.Activity;
import android.content.Context;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import klo.yui.bnm.NativeInteractor;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.AppProtecttInteractor;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class L6ItbIS {
    public static final ArrayList aXYSYCVY = new ArrayList();
    public static Context eLbhX59K;
    public static L6ItbIS eszJ2B0a;

    public static final void aXYSYCVY() {
        V9.CuakH3s9 cuakH3s9 = V9.CuakH3s9.rjljd6i;
        Intrinsics.checkNotNull(cuakH3s9);
        cuakH3s9.dhljW();
    }

    public static final void dUI84(HashMap shownRules, final Rule newRule, List scanedRules) {
        Intrinsics.checkNotNullParameter(shownRules, "$shownRules");
        Intrinsics.checkNotNullParameter(newRule, "$newRule");
        Intrinsics.checkNotNullParameter(scanedRules, "$scanedRules");
        if (!ANa7XE.pGHyP()) {
            if (shownRules.containsKey(Integer.valueOf(newRule.getRuleid())) || !scanedRules.contains(Integer.valueOf(newRule.getRuleid())) || Intrinsics.areEqual(newRule.getRuleaction(), (String) tf9n8a5.KPH7ZX6.ivfTYNl.getValue())) {
                return;
            }
            LogUtil logUtil = LogUtil.INSTANCE;
            newRule.getRuleid();
            newRule.getRuleaction();
            logUtil.getClass();
            Ic4QO ic4QO = N5ObrQe.b21f;
            Intrinsics.checkNotNull(ic4QO);
            ic4QO.getClass();
            final Response responseAXYSYCVY = Ic4QO.aXYSYCVY(newRule);
            Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity);
            currentActivity.runOnUiThread(new Runnable() { // from class: Z9.MsY3Fb1M
                @Override // java.lang.Runnable
                public final void run() {
                    L6ItbIS.zDWsfFRp(responseAXYSYCVY);
                }
            });
            return;
        }
        if (shownRules.containsKey(Integer.valueOf(newRule.getRuleid())) || !scanedRules.contains(Integer.valueOf(newRule.getRuleid()))) {
            return;
        }
        LogUtil logUtil2 = LogUtil.INSTANCE;
        newRule.getRuleid();
        newRule.getRuleaction();
        logUtil2.getClass();
        String ruleaction = newRule.getRuleaction();
        NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
        if (Intrinsics.areEqual(ruleaction, nativeInteractor.str37())) {
            Activity currentActivity2 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity2);
            currentActivity2.runOnUiThread(new Runnable() { // from class: Z9.IoNC2g6m
                @Override // java.lang.Runnable
                public final void run() {
                    L6ItbIS.osx7Pl0E(newRule);
                }
            });
        } else if (Intrinsics.areEqual(ruleaction, nativeInteractor.str36())) {
            Activity currentActivity3 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity3);
            currentActivity3.runOnUiThread(new Runnable() { // from class: Z9.KOcix7AQ
                @Override // java.lang.Runnable
                public final void run() {
                    L6ItbIS.mTWLV(newRule);
                }
            });
        } else if (Intrinsics.areEqual(ruleaction, nativeInteractor.str308())) {
            Activity currentActivity4 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity4);
            currentActivity4.runOnUiThread(new Runnable() { // from class: Z9.G3aFYR0
                @Override // java.lang.Runnable
                public final void run() {
                    L6ItbIS.uTIfLNK0(newRule);
                }
            });
        }
    }

    public static final void eLbhX59K(L6ItbIS this$0, HashMap shownRules, Rule newRule) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(shownRules, "$shownRules");
        Intrinsics.checkNotNullParameter(newRule, "$newRule");
        if (ANa7XE.pGHyP()) {
            LogUtil.INSTANCE.getClass();
            Object obj = shownRules.get(Integer.valueOf(newRule.getRuleid()));
            Intrinsics.checkNotNull(obj);
            this$0.getClass();
            ivfTYNl((Response) obj, newRule);
            return;
        }
        LogUtil.INSTANCE.getClass();
        Object obj2 = shownRules.get(Integer.valueOf(newRule.getRuleid()));
        Intrinsics.checkNotNull(obj2);
        this$0.getClass();
        yxejkub((Response) obj2, newRule);
    }

    public static void ivfTYNl(final Response response, final Rule rule) {
        LogUtil logUtil = LogUtil.INSTANCE;
        response.getVulnerabilityActionRequired();
        rule.getRuleaction();
        rule.getRuleid();
        logUtil.getClass();
        String vulnerabilityActionRequired = response.getVulnerabilityActionRequired();
        NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
        if (Intrinsics.areEqual(vulnerabilityActionRequired, nativeInteractor.str37())) {
            V9.IDClkQ0.eszJ2B0a(response, V9.CuakH3s9.zPJpxWz);
            ArrayList arrayList = V9.CuakH3s9.qLLw0g;
            if (CollectionsKt.contains(arrayList, response.getVulnerabilityCode())) {
                TypeIntrinsics.asMutableCollection(arrayList).remove(response.getVulnerabilityCode());
            }
            String ruleaction = rule.getRuleaction();
            if (Intrinsics.areEqual(ruleaction, nativeInteractor.str36())) {
                Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                Intrinsics.checkNotNull(currentActivity);
                currentActivity.runOnUiThread(new Runnable() { // from class: Z9.QZbqw9bE
                    @Override // java.lang.Runnable
                    public final void run() {
                        L6ItbIS.rjljd6i(rule);
                    }
                });
                return;
            } else {
                if (Intrinsics.areEqual(ruleaction, nativeInteractor.str308())) {
                    Activity currentActivity2 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                    Intrinsics.checkNotNull(currentActivity2);
                    currentActivity2.runOnUiThread(new Runnable() { // from class: Z9.U8IuGi0
                        @Override // java.lang.Runnable
                        public final void run() {
                            L6ItbIS.qLLw0g(rule);
                        }
                    });
                    return;
                }
                return;
            }
        }
        if (Intrinsics.areEqual(vulnerabilityActionRequired, nativeInteractor.str36())) {
            N5ObrQe.esfD = false;
            ArrayList arrayList2 = N5ObrQe.gDixC;
            if (CollectionsKt.contains(arrayList2, response.getVulnerabilityCode())) {
                TypeIntrinsics.asMutableCollection(arrayList2).remove(response.getVulnerabilityCode());
            }
            AppProtecttInteractor.Companion companion = AppProtecttInteractor.INSTANCE;
            Activity currentActivity3 = companion.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity3);
            currentActivity3.runOnUiThread(new Runnable() { // from class: Z9.MoZI6DVe
                @Override // java.lang.Runnable
                public final void run() {
                    L6ItbIS.uYRSwDm(response);
                }
            });
            String ruleaction2 = rule.getRuleaction();
            if (!Intrinsics.areEqual(ruleaction2, nativeInteractor.str37())) {
                if (Intrinsics.areEqual(ruleaction2, nativeInteractor.str308())) {
                    Activity currentActivity4 = companion.getCurrentActivity();
                    Intrinsics.checkNotNull(currentActivity4);
                    currentActivity4.runOnUiThread(new Runnable() { // from class: Z9.WU4rYI
                        @Override // java.lang.Runnable
                        public final void run() {
                            L6ItbIS.zPJpxWz(rule);
                        }
                    });
                    return;
                }
                return;
            }
            if (rule.getRuleid() == 215) {
                p104db.ItX6BnZf itX6BnZf = p104db.ItX6BnZf.zDWsfFRp;
                Intrinsics.checkNotNull(itX6BnZf);
                Ic4QO ic4QO = N5ObrQe.b21f;
                Intrinsics.checkNotNull(ic4QO);
                ic4QO.getClass();
                Rule ruleGA0EO = Ic4QO.gA0EO(p497q7.SFMiYa.REQUEST_CODE_PROMO_ADD_MONEY);
                Intrinsics.checkNotNull(ruleGA0EO);
                itX6BnZf.rjljd6i(ruleGA0EO, "SecondScreen");
                return;
            }
            V9.CuakH3s9 cuakH3s9 = V9.CuakH3s9.rjljd6i;
            Intrinsics.checkNotNull(cuakH3s9);
            Ic4QO ic4QO2 = N5ObrQe.b21f;
            Intrinsics.checkNotNull(ic4QO2);
            ic4QO2.getClass();
            cuakH3s9.uYRSwDm(Ic4QO.aXYSYCVY(rule));
            Activity currentActivity5 = companion.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity5);
            currentActivity5.runOnUiThread(new Runnable() { // from class: Z9.YPuLKyXn
                @Override // java.lang.Runnable
                public final void run() {
                    L6ItbIS.aXYSYCVY();
                }
            });
        }
    }

    public static final void mTWLV(Rule newRule) {
        Intrinsics.checkNotNullParameter(newRule, "$newRule");
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        int ruleid = newRule.getRuleid();
        ArrayList arrayList = N5ObrQe.gDixC;
        if (!arrayList.contains(Integer.valueOf(ruleid))) {
            arrayList.add(Integer.valueOf(ruleid));
        }
        V9.CuakH3s9 cuakH3s9 = V9.CuakH3s9.rjljd6i;
        Intrinsics.checkNotNull(cuakH3s9);
        cuakH3s9.qCP0O();
    }

    public static final void osx7Pl0E(Rule newRule) {
        Intrinsics.checkNotNullParameter(newRule, "$newRule");
        V9.CuakH3s9 cuakH3s9 = V9.CuakH3s9.rjljd6i;
        Intrinsics.checkNotNull(cuakH3s9);
        Ic4QO ic4QO = N5ObrQe.b21f;
        Intrinsics.checkNotNull(ic4QO);
        ic4QO.getClass();
        cuakH3s9.uYRSwDm(Ic4QO.aXYSYCVY(newRule));
        V9.CuakH3s9 cuakH3s10 = V9.CuakH3s9.rjljd6i;
        Intrinsics.checkNotNull(cuakH3s10);
        cuakH3s10.qCP0O();
    }

    public static final void q1ORKN(Response response) {
        Intrinsics.checkNotNullParameter(response, "$response");
        Ic4QO ic4QO = N5ObrQe.b21f;
        if (ic4QO != null) {
            ic4QO.d3penA(response);
        }
    }

    public static final void qLLw0g(Rule ids) {
        Intrinsics.checkNotNullParameter(ids, "$ids");
        if (ids.getRuleid() != 215) {
            V9.CuakH3s9 cuakH3s9 = V9.CuakH3s9.rjljd6i;
            Intrinsics.checkNotNull(cuakH3s9);
            Ic4QO ic4QO = N5ObrQe.b21f;
            Intrinsics.checkNotNull(ic4QO);
            ic4QO.getClass();
            cuakH3s9.ax4dV(Ic4QO.aXYSYCVY(ids));
            return;
        }
        p104db.ItX6BnZf itX6BnZf = p104db.ItX6BnZf.zDWsfFRp;
        Intrinsics.checkNotNull(itX6BnZf);
        Ic4QO ic4QO2 = N5ObrQe.b21f;
        Intrinsics.checkNotNull(ic4QO2);
        ic4QO2.getClass();
        Rule ruleGA0EO = Ic4QO.gA0EO(p497q7.SFMiYa.REQUEST_CODE_PROMO_ADD_MONEY);
        Intrinsics.checkNotNull(ruleGA0EO);
        itX6BnZf.rjljd6i(ruleGA0EO, "SecondScreen");
    }

    public static final void rjljd6i(Rule ids) {
        Intrinsics.checkNotNullParameter(ids, "$ids");
        if (ids.getRuleid() == 215) {
            p104db.ItX6BnZf itX6BnZf = p104db.ItX6BnZf.zDWsfFRp;
            Intrinsics.checkNotNull(itX6BnZf);
            Ic4QO ic4QO = N5ObrQe.b21f;
            Intrinsics.checkNotNull(ic4QO);
            ic4QO.getClass();
            Rule ruleGA0EO = Ic4QO.gA0EO(p497q7.SFMiYa.REQUEST_CODE_PROMO_ADD_MONEY);
            Intrinsics.checkNotNull(ruleGA0EO);
            itX6BnZf.rjljd6i(ruleGA0EO, "SecondScreen");
            return;
        }
        BottomSheetDialog bottomSheetDialog = V9.CuakH3s9.osx7Pl0E;
        if (bottomSheetDialog != null) {
            Intrinsics.checkNotNull(bottomSheetDialog);
            if (bottomSheetDialog.isShowing()) {
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                int ruleid = ids.getRuleid();
                ArrayList arrayList = N5ObrQe.gDixC;
                if (arrayList.contains(Integer.valueOf(ruleid))) {
                    return;
                }
                arrayList.add(Integer.valueOf(ruleid));
                return;
            }
        }
        NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
        int ruleid2 = ids.getRuleid();
        ArrayList arrayList2 = N5ObrQe.gDixC;
        if (!arrayList2.contains(Integer.valueOf(ruleid2))) {
            arrayList2.add(Integer.valueOf(ruleid2));
        }
        V9.CuakH3s9 cuakH3s9 = V9.CuakH3s9.rjljd6i;
        Intrinsics.checkNotNull(cuakH3s9);
        Ic4QO ic4QO2 = N5ObrQe.b21f;
        Intrinsics.checkNotNull(ic4QO2);
        ic4QO2.getClass();
        cuakH3s9.pv6OM(Ic4QO.aXYSYCVY(ids));
    }

    public static final void uTIfLNK0(Rule newRule) {
        Intrinsics.checkNotNullParameter(newRule, "$newRule");
        V9.CuakH3s9 cuakH3s9 = V9.CuakH3s9.rjljd6i;
        Intrinsics.checkNotNull(cuakH3s9);
        Ic4QO ic4QO = N5ObrQe.b21f;
        Intrinsics.checkNotNull(ic4QO);
        ic4QO.getClass();
        cuakH3s9.ax4dV(Ic4QO.aXYSYCVY(newRule));
    }

    public static final void uYRSwDm(Response rule) {
        Intrinsics.checkNotNullParameter(rule, "$rule");
        BottomSheetDialog bottomSheetDialog = V9.CuakH3s9.osx7Pl0E;
        if (bottomSheetDialog != null) {
            Intrinsics.checkNotNull(bottomSheetDialog);
            if (bottomSheetDialog.isShowing()) {
                BottomSheetDialog bottomSheetDialog2 = V9.CuakH3s9.osx7Pl0E;
                Intrinsics.checkNotNull(bottomSheetDialog2);
                bottomSheetDialog2.dismiss();
                Integer vulnerabilityCode = rule.getVulnerabilityCode();
                Intrinsics.checkNotNull(vulnerabilityCode);
                vulnerabilityCode.getClass();
                ArrayList arrayList = V9.CuakH3s9.eLbhX59K;
                if (arrayList.contains(vulnerabilityCode)) {
                    arrayList.remove(vulnerabilityCode);
                }
            }
        }
    }

    public static void yxejkub(Response response, Rule rule) {
        Ic4QO ic4QO = N5ObrQe.b21f;
        Intrinsics.checkNotNull(ic4QO);
        Integer vulnerabilityCode = response.getVulnerabilityCode();
        Intrinsics.checkNotNull(vulnerabilityCode);
        ic4QO.ceTXybVl(vulnerabilityCode.intValue());
        if (Intrinsics.areEqual(rule.getRuleaction(), (String) tf9n8a5.KPH7ZX6.ivfTYNl.getValue())) {
            return;
        }
        LogUtil logUtil = LogUtil.INSTANCE;
        response.getVulnerabilityActionRequired();
        rule.getRuleaction();
        logUtil.getClass();
        Ic4QO ic4QO2 = N5ObrQe.b21f;
        Intrinsics.checkNotNull(ic4QO2);
        ic4QO2.getClass();
        final Response responseAXYSYCVY = Ic4QO.aXYSYCVY(rule);
        Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity);
        currentActivity.runOnUiThread(new Runnable() { // from class: Z9.UpCEL
            @Override // java.lang.Runnable
            public final void run() {
                L6ItbIS.q1ORKN(responseAXYSYCVY);
            }
        });
    }

    public static final void zDWsfFRp(Response response) {
        Intrinsics.checkNotNullParameter(response, "$response");
        Ic4QO ic4QO = N5ObrQe.b21f;
        if (ic4QO != null) {
            ic4QO.d3penA(response);
        }
    }

    public static final void zPJpxWz(Rule ids) {
        Intrinsics.checkNotNullParameter(ids, "$ids");
        if (ids.getRuleid() != 215) {
            V9.CuakH3s9 cuakH3s9 = V9.CuakH3s9.rjljd6i;
            Intrinsics.checkNotNull(cuakH3s9);
            Ic4QO ic4QO = N5ObrQe.b21f;
            Intrinsics.checkNotNull(ic4QO);
            ic4QO.getClass();
            cuakH3s9.ax4dV(Ic4QO.aXYSYCVY(ids));
            return;
        }
        p104db.ItX6BnZf itX6BnZf = p104db.ItX6BnZf.zDWsfFRp;
        Intrinsics.checkNotNull(itX6BnZf);
        Ic4QO ic4QO2 = N5ObrQe.b21f;
        Intrinsics.checkNotNull(ic4QO2);
        ic4QO2.getClass();
        Rule ruleGA0EO = Ic4QO.gA0EO(p497q7.SFMiYa.REQUEST_CODE_PROMO_ADD_MONEY);
        Intrinsics.checkNotNull(ruleGA0EO);
        itX6BnZf.rjljd6i(ruleGA0EO, "SecondScreen");
    }

    public final void eszJ2B0a(Rule rule) {
        Activity currentActivity;
        Intrinsics.checkNotNullParameter(rule, "rule");
        Intrinsics.checkNotNullParameter("feature - file", "from");
        LogUtil logUtil = LogUtil.INSTANCE;
        rule.getRuleid();
        logUtil.getClass();
        Context context = eLbhX59K;
        if (context == null || (currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity()) == null) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(tf9n8a5.QChIE25g.njNibPNp, null, null, new Htm2j0A(rule, context, currentActivity, this, null), 3, null);
    }

    public final void oZ7qYn(List response) {
        Intrinsics.checkNotNullParameter(response, "response");
        final CopyOnWriteArrayList copyOnWriteArrayList = N5ObrQe.jN7PT;
        Ic4QO ic4QO = N5ObrQe.b21f;
        Intrinsics.checkNotNull(ic4QO);
        final HashMap map = ic4QO.ivfTYNl;
        Iterator it2 = response.iterator();
        while (it2.hasNext()) {
            final Rule rule = (Rule) it2.next();
            if (copyOnWriteArrayList.contains(Integer.valueOf(rule.getRuleid())) && map.containsKey(Integer.valueOf(rule.getRuleid()))) {
                Object obj = map.get(Integer.valueOf(rule.getRuleid()));
                Intrinsics.checkNotNull(obj);
                if (!Intrinsics.areEqual(((Response) obj).getVulnerabilityActionRequired(), NativeInteractor.INSTANCE.str308())) {
                    Object obj2 = map.get(Integer.valueOf(rule.getRuleid()));
                    Intrinsics.checkNotNull(obj2);
                    if (!Intrinsics.areEqual(((Response) obj2).getVulnerabilityActionRequired(), rule.getRuleaction())) {
                        Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                        Intrinsics.checkNotNull(currentActivity);
                        currentActivity.runOnUiThread(new Runnable() { // from class: Z9.IN53Wicu
                            @Override // java.lang.Runnable
                            public final void run() {
                                L6ItbIS.eLbhX59K(this.njNibPNp, map, rule);
                            }
                        });
                    }
                }
            } else {
                Activity currentActivity2 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                Intrinsics.checkNotNull(currentActivity2);
                currentActivity2.runOnUiThread(new Runnable() { // from class: Z9.BdD6v
                    @Override // java.lang.Runnable
                    public final void run() {
                        L6ItbIS.dUI84(map, rule, copyOnWriteArrayList);
                    }
                });
            }
        }
    }
}
