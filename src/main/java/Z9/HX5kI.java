package Z9;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import klo.yui.bnm.NativeInteractor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class HX5kI {
    public static final AtomicBoolean eszJ2B0a = new AtomicBoolean(false);
    public static final AtomicBoolean aXYSYCVY = new AtomicBoolean(false);
    public static final kotlinx.coroutines.QLaNltKD eLbhX59K = kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.S104V.aXYSYCVY(null, 1, null).plus(kotlinx.coroutines.Q5YIo.aXYSYCVY()).plus(new Qq2TyU2J(kotlinx.coroutines.QChIE25g.mK94T)));

    public static void aXYSYCVY(Context context, Rule rule) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rule, "rule");
        LogUtil.INSTANCE.getClass();
        boolean z10 = (context.getApplicationInfo().flags & 2) != 0;
        NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
        boolean z11 = nativeInteractor.debuggableRo() == 1;
        if (z10 || z11 || aXYSYCVY.get()) {
            return;
        }
        AtomicBoolean atomicBoolean = eszJ2B0a;
        if (atomicBoolean.compareAndSet(false, true)) {
            if (nativeInteractor.wArm()) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(eLbhX59K, null, null, new JWMyM(rule, null), 3, null);
            } else {
                atomicBoolean.set(false);
            }
        }
    }

    public static boolean eLbhX59K(Rule rule, ArrayList arrayList) {
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            VvllXs vvllXs = (VvllXs) obj;
            if (!vvllXs.osx7Pl0E) {
                Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.xAepMXB(rule, "s=" + vvllXs.eszJ2B0a + " || o=" + vvllXs.eLbhX59K + "(" + vvllXs.aXYSYCVY + ") || p=" + vvllXs.zDWsfFRp + " || u=" + vvllXs.ivfTYNl + " || t=" + vvllXs.dUI84);
                aXYSYCVY.set(true);
                NativeInteractor.INSTANCE.wHalt();
                return true;
            }
            LogUtil.INSTANCE.getClass();
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0108  */
    public static ArrayList eszJ2B0a(String raw) {
        VvllXs vvllXs;
        String str;
        long j10;
        Long longOrNull;
        Long longOrNull2;
        Long longOrNull3;
        Intrinsics.checkNotNullParameter(raw, "raw");
        ArrayList arrayList = new ArrayList();
        for (String str2 : StringsKt.lineSequence(raw)) {
            if (StringsKt.isBlank(str2)) {
                vvllXs = null;
            } else {
                HashMap map = new HashMap();
                for (String str3 : StringsKt.split$default((CharSequence) str2, new char[]{'|'}, false, 0, 6, (Object) null)) {
                    int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str3, '=', 0, false, 6, (Object) null);
                    if (iIndexOf$default >= 0) {
                        String strSubstring = str3.substring(0, iIndexOf$default);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        String strSubstring2 = str3.substring(iIndexOf$default + 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        map.put(strSubstring, strSubstring2);
                    }
                }
                if (Intrinsics.areEqual(map.get("evt"), "1")) {
                    String str4 = (String) map.get("state");
                    if (str4 == null) {
                        str4 = "";
                    }
                    String str5 = (String) map.get("oid");
                    long jLongValue = (str5 == null || (longOrNull3 = StringsKt.toLongOrNull(str5)) == null) ? 0L : longOrNull3.longValue();
                    String str6 = (String) map.get("onm");
                    if (str6 == null) {
                        str6 = "";
                    }
                    String str7 = (String) map.get("oppid");
                    long jLongValue2 = -1;
                    long jLongValue3 = (str7 == null || (longOrNull2 = StringsKt.toLongOrNull(str7)) == null) ? -1L : longOrNull2.longValue();
                    String str8 = (String) map.get("ouid");
                    if (str8 != null && (longOrNull = StringsKt.toLongOrNull(str8)) != null) {
                        jLongValue2 = longOrNull.longValue();
                    }
                    boolean zAreEqual = Intrinsics.areEqual(map.get("ok"), "1");
                    String str9 = (String) map.get("ids");
                    if (str9 == null) {
                        str = "";
                        j10 = jLongValue3;
                    } else {
                        str = str9;
                        j10 = jLongValue3;
                    }
                    vvllXs = new VvllXs(str4, jLongValue, str6, j10, jLongValue2, zAreEqual, str);
                } else {
                    vvllXs = null;
                }
            }
            if (vvllXs != null) {
                arrayList.add(vvllXs);
            }
        }
        return arrayList;
    }
}
