package com.paytm.onboarding;

import com.paytm.onboarding.helper.SFMiYa;
import com.paytm.onboarding.helper.U080F;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.uA.lkIInf;
import net.one97.storefront.modal.sfcommon.OnBoardingAction;
import net.one97.storefront.modal.sfcommon.OnBoardingAid;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst {
    public final Map aXYSYCVY;
    public OnBoardingAction dUI84;
    public String eLbhX59K;
    public final Map eszJ2B0a;
    public final Function1 ivfTYNl;
    public final List oZ7qYn;
    public SFMiYa osx7Pl0E;
    public long qLLw0g;
    public String rjljd6i;
    public final Function1 zDWsfFRp;
    public final long zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[U080F.values().length];
            try {
                iArr[U080F.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[U080F.FAILURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[U080F.SKIPPED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[U080F.AUTOSKIP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
        }
    }

    public AAnYcst(Map map, Map map2, String str, Function1 deeplinkHandler, Function1 event) {
        Intrinsics.checkNotNullParameter(deeplinkHandler, "deeplinkHandler");
        Intrinsics.checkNotNullParameter(event, "event");
        this.eszJ2B0a = map;
        this.aXYSYCVY = map2;
        this.eLbhX59K = str;
        this.zDWsfFRp = deeplinkHandler;
        this.ivfTYNl = event;
        this.osx7Pl0E = SFMiYa.INIT;
        this.oZ7qYn = new ArrayList();
        this.zPJpxWz = System.currentTimeMillis();
        this.qLLw0g = System.currentTimeMillis();
    }

    public final List dUI84() {
        return this.oZ7qYn;
    }

    public final void eLbhX59K() {
        rjljd6i();
        this.zDWsfFRp.invoke("paytmmp://homepage_primary");
    }

    public final void eszJ2B0a() {
        this.ivfTYNl.invoke(com.paytm.onboarding.helper.MY3jR.Start);
        oZ7qYn();
    }

    public final String ivfTYNl() {
        return this.eLbhX59K;
    }

    public final void oZ7qYn() {
        String str;
        try {
            this.rjljd6i = null;
            this.qLLw0g = System.currentTimeMillis();
            this.osx7Pl0E = SFMiYa.STEP_START;
            String str2 = this.eLbhX59K;
            if (str2 != null) {
                Map map = this.eszJ2B0a;
                this.dUI84 = map != null ? (OnBoardingAction) map.get(str2) : null;
                OnBoardingAid onBoardingAidOsx7Pl0E = osx7Pl0E(str2);
                if (onBoardingAidOsx7Pl0E != null) {
                    String link = onBoardingAidOsx7Pl0E.getLink();
                    this.rjljd6i = link;
                    if (StringsKt.equals$default(link, "paytmmp://home", false, 2, null)) {
                        this.rjljd6i = "paytmmp://homepage_primary";
                    }
                }
            }
            String str3 = this.eLbhX59K;
            if (str3 == null || str3.length() == 0 || (str = this.rjljd6i) == null || str.length() == 0 || StringsKt.equals$default(this.rjljd6i, "paytmmp://homepage_primary", false, 2, null)) {
                throw new IllegalStateException("curr key or active deeplink cannot be null");
            }
            String str4 = this.rjljd6i;
            if (str4 != null ? ((Boolean) this.zDWsfFRp.invoke(str4)).booleanValue() : false) {
                return;
            }
            aXYSYCVY(U080F.AUTOSKIP);
        } catch (Exception unused) {
            eLbhX59K();
        }
    }

    public final OnBoardingAid osx7Pl0E(String key) {
        OnBoardingAction onBoardingAction;
        String aid;
        Map map;
        Intrinsics.checkNotNullParameter(key, "key");
        Map map2 = this.eszJ2B0a;
        if (map2 == null || (onBoardingAction = (OnBoardingAction) map2.get(key)) == null || (aid = onBoardingAction.getAid()) == null || (map = this.aXYSYCVY) == null) {
            return null;
        }
        return (OnBoardingAid) map.get(aid);
    }

    public final void rjljd6i() {
        this.osx7Pl0E = SFMiYa.FINISHED;
        this.ivfTYNl.invoke(com.paytm.onboarding.helper.MY3jR.Finish);
    }

    public final long zDWsfFRp() {
        return this.zPJpxWz;
    }

    public final void aXYSYCVY(U080F status) {
        String onSuccess;
        OnBoardingAid onBoardingAid;
        String name;
        String str = lkIInf.CjkxNKTtoz;
        Intrinsics.checkNotNullParameter(status, "status");
        SFMiYa sFMiYa = this.osx7Pl0E;
        Objects.toString(status);
        Objects.toString(sFMiYa);
        if (this.osx7Pl0E == SFMiYa.FINISHED) {
            return;
        }
        try {
            this.osx7Pl0E = SFMiYa.STEP_COMPLETE;
            OnBoardingAction onBoardingAction = this.dUI84;
            if (onBoardingAction != null) {
                String str2 = this.eLbhX59K;
                int i10 = MY3jR.eszJ2B0a[status.ordinal()];
                if (i10 == 1) {
                    onSuccess = onBoardingAction.getOnSuccess();
                } else if (i10 != 2) {
                    if (i10 != 3 && i10 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    onSuccess = onBoardingAction.getOnSkip();
                } else {
                    onSuccess = onBoardingAction.getOnFailed();
                }
                this.eLbhX59K = onSuccess;
                Map map = this.aXYSYCVY;
                String str3 = (map == null || (onBoardingAid = (OnBoardingAid) map.get(onBoardingAction.getAid())) == null || (name = onBoardingAid.getName()) == null) ? "" : name;
                String str4 = str2 == null ? "" : str2;
                List list = this.oZ7qYn;
                Intrinsics.checkNotNull(list, "null cannot be cast to non-null type java.util.ArrayList<com.paytm.onboarding.helper.ExpResult>");
                ArrayList arrayList = (ArrayList) list;
                String str5 = this.eLbhX59K;
                String str6 = str5 == null ? "" : str5;
                String lowerCase = status.name().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                arrayList.add(new com.paytm.onboarding.helper.AAnYcst(str4, str6, str3, lowerCase, System.currentTimeMillis() - this.qLLw0g));
                if (!StringsKt.equals$default(this.rjljd6i, str, false, 2, null)) {
                    this.ivfTYNl.invoke(com.paytm.onboarding.helper.MY3jR.StepComplete);
                }
                String str7 = this.rjljd6i;
                if (str7 != null && str7.length() != 0 && !StringsKt.equals$default(this.rjljd6i, str, false, 2, null)) {
                    oZ7qYn();
                    return;
                }
                throw new IllegalStateException("active deeplink is : " + this.rjljd6i);
            }
        } catch (Exception unused) {
            eLbhX59K();
        }
    }
}
