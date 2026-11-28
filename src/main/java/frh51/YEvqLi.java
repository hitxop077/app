package frh51;

import Z9.ANa7XE;
import Z9.FkAZ9SA;
import Z9.Ic4QO;
import Z9.KeEzd6Yp;
import Z9.MOQYNQe;
import Z9.MwFCYRl;
import Z9.Ncz6mJ;
import Z9.WK4bFH;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import klo.yui.bnm.NativeInteractor;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;
import p043ba.XbU7b;
import tf9n8a5.KPH7ZX6;
import vu.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class YEvqLi extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        try {
            String action = intent.getAction();
            if (Build.VERSION.SDK_INT < 26) {
                if (Intrinsics.areEqual(action, "android.intent.action.ACTION_POWER_CONNECTED")) {
                    LogUtil.INSTANCE.getClass();
                    return;
                } else {
                    if (Intrinsics.areEqual(action, "android.intent.action.ACTION_POWER_DISCONNECTED")) {
                        LogUtil.INSTANCE.getClass();
                        return;
                    }
                    return;
                }
            }
            if (Intrinsics.areEqual(action, "android.hardware.usb.action.USB_STATE")) {
                Bundle extras = intent.getExtras();
                Intrinsics.checkNotNull(extras);
                if (!extras.getBoolean("connected")) {
                    if (XbU7b.eszJ2B0a != null) {
                        LogUtil logUtil = LogUtil.INSTANCE;
                        Response response = XbU7b.eszJ2B0a;
                        Intrinsics.checkNotNull(response);
                        response.getVulnerabilityCode();
                        logUtil.getClass();
                        CopyOnWriteArrayList copyOnWriteArrayList = N5ObrQe.jN7PT;
                        Objects.toString(copyOnWriteArrayList);
                        if (ANa7XE.pGHyP()) {
                            Response response2 = XbU7b.eszJ2B0a;
                            Ic4QO ic4QO = N5ObrQe.b21f;
                            Intrinsics.checkNotNull(ic4QO);
                            Intrinsics.checkNotNull(response2);
                            ic4QO.getClass();
                            Ic4QO.jdF33N(response2);
                            return;
                        }
                        Response response3 = XbU7b.eszJ2B0a;
                        Intrinsics.checkNotNull(response3);
                        if (CollectionsKt.contains(copyOnWriteArrayList, response3.getVulnerabilityCode())) {
                            Response response4 = XbU7b.eszJ2B0a;
                            Intrinsics.checkNotNull(response4);
                            copyOnWriteArrayList.remove(CollectionsKt.lastIndexOf((List<? extends Integer>) copyOnWriteArrayList, response4.getVulnerabilityCode()));
                        }
                        Ic4QO ic4QO2 = N5ObrQe.b21f;
                        Intrinsics.checkNotNull(ic4QO2);
                        ic4QO2.z3luKc(XbU7b.eszJ2B0a);
                        return;
                    }
                    return;
                }
                LogUtil.INSTANCE.getClass();
                if (!Ncz6mJ.sgXstV()) {
                    try {
                        Rule rule = N5ObrQe.b21f != null ? Ic4QO.gA0EO(1042) : null;
                        if (rule != null) {
                            ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
                            Intrinsics.checkNotNullParameter(rule, "rule");
                            Intrinsics.checkNotNullParameter("Receiver", "from");
                            Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new MOQYNQe(rule, "Receiver", null), 2, null);
                        }
                    } catch (Exception e10) {
                        LogUtil logUtil2 = LogUtil.INSTANCE;
                        Response response5 = XbU7b.eszJ2B0a;
                        LogUtil.error$default(logUtil2, "BroReceiver", e10.toString(), null, 4, null);
                    }
                    try {
                        Rule rule2 = N5ObrQe.b21f != null ? Ic4QO.gA0EO(1098) : null;
                        if (rule2 != null) {
                            ANa7XE aNa7XE2 = ANa7XE.eszJ2B0a;
                            Intrinsics.checkNotNullParameter(rule2, "rule");
                            Intrinsics.checkNotNullParameter("Receiver", "from");
                            Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new FkAZ9SA(rule2, "Receiver", null), 2, null);
                            return;
                        }
                        return;
                    } catch (Exception e11) {
                        LogUtil logUtil3 = LogUtil.INSTANCE;
                        Response response6 = XbU7b.eszJ2B0a;
                        LogUtil.error$default(logUtil3, "BroReceiver", e11.toString(), null, 4, null);
                        return;
                    }
                }
                ArrayList arrayList = KeEzd6Yp.zDWsfFRp;
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    Rule rule3 = (Rule) obj;
                    if (Intrinsics.areEqual(rule3.getMethodname(), "detectActiveUSBConnection")) {
                        rule3.setMobileSessionID(U080F.aXYSYCVY("", "app_protectt_uniqueMobileSessionID").toString());
                        rule3.setThreatDateAndTime(Ncz6mJ.aNB31q());
                        rule3.setThreatDetectedFlag(U080F.aXYSYCVY("online", "app_protectt_threatDetectedFlag").toString());
                        Response response7 = XbU7b.eszJ2B0a;
                        String title = rule3.getTitle();
                        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                        String strBJd1xA = Ncz6mJ.bJd1xA(NVYHbAY.yDLVZ(), NativeInteractor.INSTANCE.str9());
                        String msg = rule3.getMsg();
                        String ruleaction = rule3.getRuleaction();
                        String shortdescription = rule3.getShortdescription();
                        Intrinsics.checkNotNull(shortdescription);
                        String recommendation = rule3.getRecommendation();
                        Intrinsics.checkNotNull(recommendation);
                        String redirecturl = rule3.getRedirecturl();
                        Intrinsics.checkNotNull(redirecturl);
                        XbU7b.eszJ2B0a = new Response(45, title, strBJd1xA, msg, ruleaction, shortdescription, recommendation, redirecturl, rule3.getForceCloseTime(), rule3.getClearDataFlag(), null, rule3.getRuleMessage());
                        rule3.setMobileSessionID(U080F.aXYSYCVY("", "app_protectt_uniqueMobileSessionID").toString());
                        rule3.setThreatDateAndTime(Ncz6mJ.aNB31q());
                        rule3.setThreatDetectedFlag(U080F.aXYSYCVY("online", "app_protectt_threatDetectedFlag").toString());
                        rule3.setResult(action);
                        String ruleaction2 = rule3.getRuleaction();
                        Lazy lazy = KPH7ZX6.ivfTYNl;
                        if (!Intrinsics.areEqual(ruleaction2, (String) lazy.getValue()) && Ncz6mJ.sgXstV()) {
                            HashMap map = MwFCYRl.aXYSYCVY;
                            WK4bFH.eszJ2B0a().eLbhX59K(rule3);
                            N5ObrQe n5ObrQe = N5ObrQe.jEgI;
                            if (n5ObrQe != null) {
                                Response response8 = XbU7b.eszJ2B0a;
                                Intrinsics.checkNotNull(response8);
                                n5ObrQe.xqdx76rP(response8);
                                return;
                            }
                            return;
                        }
                        if (Intrinsics.areEqual(rule3.getRuleaction(), (String) lazy.getValue())) {
                            Response response9 = XbU7b.eszJ2B0a;
                            Intrinsics.checkNotNull(response9);
                            Integer vulnerabilityCode = response9.getVulnerabilityCode();
                            Intrinsics.checkNotNull(vulnerabilityCode);
                            vulnerabilityCode.getClass();
                            CopyOnWriteArrayList copyOnWriteArrayList2 = N5ObrQe.jN7PT;
                            if (!copyOnWriteArrayList2.contains(vulnerabilityCode)) {
                                copyOnWriteArrayList2.add(vulnerabilityCode);
                            }
                            HashMap map2 = MwFCYRl.aXYSYCVY;
                            WK4bFH.eszJ2B0a().eLbhX59K(rule3);
                            return;
                        }
                        return;
                    }
                }
            }
        } catch (Exception e12) {
            LogUtil logUtil4 = LogUtil.INSTANCE;
            Response response10 = XbU7b.eszJ2B0a;
            logUtil4.error("BroReceiver", ">>>>>>>>>>>> mUsbReceiver: BroadcastReceiver: Error: " + e12, e12);
        }
    }
}
