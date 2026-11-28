package com.paytm.onboarding.helper;

import com.paytmbank.walletnew.utilitycommon.GAConstants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.modal.sfcommon.OnBoardingAid;
import net.one97.storefront.modal.sfcommon.OnboardingExperiments;
import net.one97.storefront.utils.GAUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class GU39Hcg {
    public final String aXYSYCVY(OnboardingExperiments onboardingExperiments) {
        StringBuilder sb2 = new StringBuilder();
        if (onboardingExperiments != null) {
            sb2.append(onboardingExperiments.getExpName());
            sb2.append(",");
            sb2.append(onboardingExperiments.getExpId());
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void dUI84(Integer num, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, NUIvmoc medium, OnboardingExperiments onboardingExperiments, com.paytm.onboarding.AAnYcst aAnYcst, String appVersion) {
        List listDUI84;
        List listDUI85;
        Intrinsics.checkNotNullParameter(medium, "medium");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        HashMap map = new HashMap();
        StringBuilder sb2 = new StringBuilder();
        map.put("event_label", eszJ2B0a(num, z10, z11, z12, z13, z14));
        map.put("event_label2", medium.getValue());
        StringsKt.clear(sb2);
        if (aAnYcst != null && (listDUI85 = aAnYcst.dUI84()) != null) {
            sb2.append(listDUI85.size());
        }
        map.put("event_label5", aXYSYCVY(onboardingExperiments));
        StringsKt.clear(sb2);
        sb2.append("[");
        AAnYcst aAnYcst2 = (aAnYcst == null || (listDUI84 = aAnYcst.dUI84()) == null) ? null : (AAnYcst) CollectionsKt.lastOrNull(listDUI84);
        if (aAnYcst != null) {
            try {
                List<AAnYcst> listDUI86 = aAnYcst.dUI84();
                if (listDUI86 != null) {
                    for (AAnYcst aAnYcst3 : listDUI86) {
                        if (aAnYcst3 != null) {
                            sb2.append("(");
                            sb2.append(eLbhX59K(aAnYcst3));
                            sb2.append(",");
                            sb2.append(zDWsfFRp(aAnYcst3));
                            sb2.append(")");
                            if (Intrinsics.areEqual(aAnYcst3, aAnYcst2)) {
                                continue;
                            } else {
                                sb2.append(",");
                            }
                        }
                    }
                }
            } catch (Exception e10) {
                Ac.HicDZW.zDWsfFRp(e10);
                Ac.HicDZW.eLbhX59K("Onboarding: PulseEventHelper : " + e10.getMessage());
            }
        }
        sb2.append("]");
        map.put("event_label6", sb2.toString());
        if (aAnYcst != null) {
        }
        map.toString();
        oZ7qYn("Onboarding_Experiment_Complete", "onboarding", map, appVersion);
    }

    public final String eLbhX59K(AAnYcst aAnYcst) {
        String strAXYSYCVY;
        return (aAnYcst == null || (strAXYSYCVY = aAnYcst.aXYSYCVY()) == null) ? "" : strAXYSYCVY;
    }

    public final String eszJ2B0a(Integer num, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        StringBuilder sb2 = new StringBuilder();
        if (z11) {
            str = "new";
        } else {
            if (z11) {
                throw new NoWhenBranchMatchedException();
            }
            str = "returning";
        }
        sb2.append(str);
        sb2.append(",");
        if (z10) {
            str2 = "kyc_yes";
        } else {
            if (z10) {
                throw new NoWhenBranchMatchedException();
            }
            str2 = "kyc_no";
        }
        sb2.append(str2);
        sb2.append(",");
        if (z12) {
            str3 = "ft_yes";
        } else {
            if (z12) {
                throw new NoWhenBranchMatchedException();
            }
            str3 = "ft_no";
        }
        sb2.append(str3);
        sb2.append(",");
        if (z13) {
            str4 = "upi_yes";
        } else {
            if (z13) {
                throw new NoWhenBranchMatchedException();
            }
            str4 = "upi_no";
        }
        sb2.append(str4);
        sb2.append(",");
        if (z14) {
            str5 = "bank_yes";
        } else {
            if (z14) {
                throw new NoWhenBranchMatchedException();
            }
            str5 = "bank_no";
        }
        sb2.append(str5);
        sb2.append(",");
        if (num != null) {
            sb2.append(num.intValue());
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void ivfTYNl(Integer num, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, NUIvmoc medium, OnboardingExperiments onboardingExperiments, com.paytm.onboarding.AAnYcst aAnYcst, Map map, String appVersion) {
        String strIvfTYNl;
        OnBoardingAid onBoardingAidOsx7Pl0E;
        Intrinsics.checkNotNullParameter(medium, "medium");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        HashMap map2 = new HashMap();
        map2.put("event_label", eszJ2B0a(num, z10, z11, z12, z13, z14));
        map2.put("event_label2", medium.getValue());
        StringBuilder sb2 = new StringBuilder();
        if (aAnYcst != null && (strIvfTYNl = aAnYcst.ivfTYNl()) != null && (onBoardingAidOsx7Pl0E = aAnYcst.osx7Pl0E(strIvfTYNl)) != null) {
            sb2.append(onBoardingAidOsx7Pl0E.getName());
        }
        map2.put("event_label3", sb2.toString());
        map2.put("event_label5", aXYSYCVY(onboardingExperiments));
        if (map != null) {
        }
        map2.toString();
        oZ7qYn("Onboarding_Experiment_Started", "onboarding", map2, appVersion);
    }

    public final void oZ7qYn(String eventAction, String eventCategory, Map payload, String appVersion) {
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        payload.put("event_action", eventAction);
        payload.put("event_category", eventCategory);
        payload.put(GAUtil.EVENT, "custom_event");
        payload.put("appVersion", appVersion);
        p066c2.MY3jR.qLLw0g(new p466p6.Lx1jI(GAUtil.KEY_CUSTOM_EVENT, payload, 0));
    }

    public final void osx7Pl0E(Integer num, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, NUIvmoc medium, OnboardingExperiments onboardingExperiments, com.paytm.onboarding.AAnYcst aAnYcst, String appVersion) {
        List listDUI84;
        String strIvfTYNl;
        OnBoardingAid onBoardingAidOsx7Pl0E;
        List listDUI85;
        AAnYcst aAnYcst2;
        Intrinsics.checkNotNullParameter(medium, "medium");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        HashMap map = new HashMap();
        StringBuilder sb2 = new StringBuilder();
        map.put("event_label", eszJ2B0a(num, z10, z11, z12, z13, z14));
        map.put("event_label2", medium.getValue());
        if (aAnYcst != null && (listDUI85 = aAnYcst.dUI84()) != null && (aAnYcst2 = (AAnYcst) CollectionsKt.last(listDUI85)) != null) {
            map.put(GAConstants.PULSE_HC1, String.valueOf(aAnYcst2.ivfTYNl()));
            sb2.append(aAnYcst2.aXYSYCVY());
            sb2.append(",");
            sb2.append(aAnYcst2.zDWsfFRp());
        }
        if (aAnYcst != null && (strIvfTYNl = aAnYcst.ivfTYNl()) != null && (onBoardingAidOsx7Pl0E = aAnYcst.osx7Pl0E(strIvfTYNl)) != null) {
            sb2.append(",");
            sb2.append(onBoardingAidOsx7Pl0E.getName());
        }
        map.put("event_label3", sb2.toString());
        StringsKt.clear(sb2);
        if (aAnYcst != null && (listDUI84 = aAnYcst.dUI84()) != null) {
            sb2.append(listDUI84.size());
        }
        map.put("event_label4", sb2.toString());
        map.put("event_label5", aXYSYCVY(onboardingExperiments));
        map.toString();
        oZ7qYn("Onboarding_Step_Complete", "onboarding", map, appVersion);
    }

    public final String zDWsfFRp(AAnYcst aAnYcst) {
        String strZDWsfFRp;
        return (aAnYcst == null || (strZDWsfFRp = aAnYcst.zDWsfFRp()) == null) ? "" : strZDWsfFRp;
    }
}
