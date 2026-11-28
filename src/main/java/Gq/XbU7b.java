package Gq;

import Z9.Ncz6mJ;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.Display;
import java.util.concurrent.atomic.AtomicBoolean;
import klo.yui.bnm.NativeInteractor;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.YcaGN;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;
import tf9n8a5.ROakya;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class XbU7b {
    public static Rule aXYSYCVY;
    public static DisplayManager eLbhX59K;
    public static Context eszJ2B0a;
    public static final Handler zDWsfFRp = new Handler(Looper.getMainLooper());
    public static final QLaNltKD ivfTYNl = YcaGN.eszJ2B0a(S104V.aXYSYCVY(null, 1, null).plus(Q5YIo.aXYSYCVY()));
    public static final AtomicBoolean osx7Pl0E = new AtomicBoolean(false);
    public static final AtomicBoolean dUI84 = new AtomicBoolean(false);
    public static final AtomicBoolean oZ7qYn = new AtomicBoolean(false);
    public static final GU39Hcg rjljd6i = new GU39Hcg();

    public static Object aXYSYCVY(Context context, Rule rule, ROakya rOakya) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new HicDZW(rule, context, null), rOakya);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public static String eLbhX59K(Display display) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        display.getRealMetrics(displayMetrics);
        return display + ", DisplayMetrics{density=" + displayMetrics.density + ", width=" + displayMetrics.widthPixels + ", height=" + displayMetrics.heightPixels + ", scaledDensity=" + displayMetrics.scaledDensity + ", xdpi=" + displayMetrics.xdpi + ", ydpi=" + displayMetrics.ydpi + "}, isValid=" + display.isValid();
    }

    public static final Response eszJ2B0a() {
        Rule rule = null;
        if (Build.VERSION.SDK_INT < 30) {
            Rule rule2 = aXYSYCVY;
            if (rule2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rule");
                rule2 = null;
            }
            Integer numValueOf = Integer.valueOf(rule2.getRuleid());
            Rule rule3 = aXYSYCVY;
            if (rule3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rule");
                rule3 = null;
            }
            String title = rule3.getTitle();
            Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            String strBJd1xA = Ncz6mJ.bJd1xA(NVYHbAY.yDLVZ(), NativeInteractor.INSTANCE.str9());
            Rule rule4 = aXYSYCVY;
            if (rule4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rule");
                rule4 = null;
            }
            String msg = rule4.getMsg();
            Rule rule5 = aXYSYCVY;
            if (rule5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rule");
                rule5 = null;
            }
            String ruleaction = rule5.getRuleaction();
            String str = MY3jR.osx7Pl0E;
            Rule rule6 = aXYSYCVY;
            if (rule6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rule");
                rule6 = null;
            }
            String shortdescription = rule6.getShortdescription();
            Rule rule7 = aXYSYCVY;
            if (rule7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rule");
                rule7 = null;
            }
            String recommendation = rule7.getRecommendation();
            Rule rule8 = aXYSYCVY;
            if (rule8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rule");
                rule8 = null;
            }
            String redirecturl = rule8.getRedirecturl();
            Intrinsics.checkNotNull(redirecturl);
            Rule rule9 = aXYSYCVY;
            if (rule9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rule");
                rule9 = null;
            }
            int forceCloseTime = rule9.getForceCloseTime();
            Rule rule10 = aXYSYCVY;
            if (rule10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rule");
                rule10 = null;
            }
            boolean clearDataFlag = rule10.getClearDataFlag();
            Rule rule11 = aXYSYCVY;
            if (rule11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rule");
            } else {
                rule = rule11;
            }
            return new Response(numValueOf, title, strBJd1xA, msg, ruleaction, str, shortdescription, recommendation, redirecturl, forceCloseTime, clearDataFlag, null, rule.getRuleMessage());
        }
        MY3jR.osx7Pl0E = null;
        Rule rule12 = aXYSYCVY;
        if (rule12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rule");
            rule12 = null;
        }
        Integer numValueOf2 = Integer.valueOf(rule12.getRuleid());
        Rule rule13 = aXYSYCVY;
        if (rule13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rule");
            rule13 = null;
        }
        String title2 = rule13.getTitle();
        Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
        NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
        String strBJd1xA2 = Ncz6mJ.bJd1xA(NVYHbAY.yDLVZ(), NativeInteractor.INSTANCE.str9());
        Rule rule14 = aXYSYCVY;
        if (rule14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rule");
            rule14 = null;
        }
        String msg2 = rule14.getMsg();
        Rule rule15 = aXYSYCVY;
        if (rule15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rule");
            rule15 = null;
        }
        String ruleaction2 = rule15.getRuleaction();
        Rule rule16 = aXYSYCVY;
        if (rule16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rule");
            rule16 = null;
        }
        String shortdescription2 = rule16.getShortdescription();
        Rule rule17 = aXYSYCVY;
        if (rule17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rule");
            rule17 = null;
        }
        String recommendation2 = rule17.getRecommendation();
        Rule rule18 = aXYSYCVY;
        if (rule18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rule");
            rule18 = null;
        }
        String redirecturl2 = rule18.getRedirecturl();
        Intrinsics.checkNotNull(redirecturl2);
        Rule rule19 = aXYSYCVY;
        if (rule19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rule");
            rule19 = null;
        }
        int forceCloseTime2 = rule19.getForceCloseTime();
        Rule rule20 = aXYSYCVY;
        if (rule20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rule");
            rule20 = null;
        }
        boolean clearDataFlag2 = rule20.getClearDataFlag();
        Rule rule21 = aXYSYCVY;
        if (rule21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rule");
        } else {
            rule = rule21;
        }
        return new Response(numValueOf2, title2, strBJd1xA2, msg2, ruleaction2, shortdescription2, recommendation2, redirecturl2, forceCloseTime2, clearDataFlag2, null, rule.getRuleMessage());
    }

    public static void zDWsfFRp() {
        Display display;
        if (!dUI84.get() || oZ7qYn.get()) {
            return;
        }
        DisplayManager displayManager = eLbhX59K;
        if (displayManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("displayManager");
            displayManager = null;
        }
        Display[] displays = displayManager.getDisplays();
        Intrinsics.checkNotNullExpressionValue(displays, "getDisplays(...)");
        int length = displays.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                display = null;
                break;
            }
            display = displays[i10];
            Intrinsics.checkNotNull(display);
            if (display.getDisplayId() != 0 && display.getState() == 2 && (display.getFlags() & 8) != 0 && (display.getFlags() & 2) == 0) {
                String name = display.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (!StringsKt.contains((CharSequence) name, (CharSequence) "overlay", true)) {
                    String name2 = display.getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                    if (!StringsKt.contains((CharSequence) name2, (CharSequence) "emulator", true)) {
                        break;
                    }
                } else {
                    continue;
                }
            }
            i10++;
        }
        if (display == null || !oZ7qYn.compareAndSet(false, true)) {
            return;
        }
        Lx1jI.zDWsfFRp(ivfTYNl, null, null, new LNd998w(eLbhX59K(display), null), 3, null);
    }
}
