package Z9;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import klo.yui.bnm.NativeInteractor;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p184g0.JD.AKXHYEfN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class LNd998w {
    public static volatile UWnL2i eszJ2B0a;

    /* JADX WARN: Code duplicated, block: B:16:0x003f A[Catch: all -> 0x0029, TryCatch #1 {all -> 0x0029, blocks: (B:6:0x0019, B:8:0x0021, B:16:0x003f, B:18:0x004d, B:20:0x0058, B:11:0x002b, B:13:0x0035), top: B:28:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x004d A[Catch: all -> 0x0029, TRY_LEAVE, TryCatch #1 {all -> 0x0029, blocks: (B:6:0x0019, B:8:0x0021, B:16:0x003f, B:18:0x004d, B:20:0x0058, B:11:0x002b, B:13:0x0035), top: B:28:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0067 A[EDGE_INSN: B:31:0x0067->B:24:0x0067 BREAK  A[LOOP:0: B:17:0x004b->B:32:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:? A[LOOP:0: B:17:0x004b->B:32:?, LOOP_END, SYNTHETIC] */
    public static VAi7Yi aXYSYCVY(UWnL2i uWnL2i) {
        ArrayList arrayListAXYSYCVY;
        int size;
        int i10;
        DVE5E dve5e = DVE5E.FRESH;
        VAi7Yi vAi7Yi = new VAi7Yi();
        if (!NativeInteractor.INSTANCE.gS12p()) {
            Intrinsics.checkNotNullParameter("skipped: below android 12", "<set-?>");
            vAi7Yi.aXYSYCVY = "skipped: below android 12";
            return vAi7Yi;
        }
        try {
            if (!uWnL2i.aXYSYCVY.isEmpty()) {
                arrayListAXYSYCVY = TjMcvU.aXYSYCVY();
                if (arrayListAXYSYCVY.isEmpty()) {
                    Intrinsics.checkNotNullParameter("cannot read source", "<set-?>");
                    vAi7Yi.aXYSYCVY = "cannot read source";
                } else if (arrayListAXYSYCVY != null) {
                    DVE5E dve5e2 = DVE5E.FRESH;
                    Intrinsics.checkNotNullParameter(dve5e2, "<set-?>");
                    vAi7Yi.eszJ2B0a = dve5e2;
                    size = arrayListAXYSYCVY.size();
                    i10 = 0;
                    while (i10 < size) {
                        Object obj = arrayListAXYSYCVY.get(i10);
                        i10++;
                        try {
                            zDWsfFRp((WLWkA) obj, uWnL2i, vAi7Yi);
                        } catch (Throwable unused) {
                        }
                        if (vAi7Yi.eszJ2B0a == DVE5E.STALE) {
                            break;
                        }
                    }
                }
                return vAi7Yi;
            }
            Intrinsics.checkNotNullParameter("no signature", "<set-?>");
            vAi7Yi.aXYSYCVY = "no signature";
            arrayListAXYSYCVY = null;
            if (arrayListAXYSYCVY != null) {
                DVE5E dve5e3 = DVE5E.FRESH;
                Intrinsics.checkNotNullParameter(dve5e3, "<set-?>");
                vAi7Yi.eszJ2B0a = dve5e3;
                size = arrayListAXYSYCVY.size();
                i10 = 0;
                while (i10 < size) {
                    Object obj2 = arrayListAXYSYCVY.get(i10);
                    i10++;
                    zDWsfFRp((WLWkA) obj2, uWnL2i, vAi7Yi);
                    if (vAi7Yi.eszJ2B0a == DVE5E.STALE) {
                        break;
                        break;
                    }
                }
            }
        } catch (Throwable th2) {
            LogUtil logUtil = LogUtil.INSTANCE;
            th2.toString();
            logUtil.getClass();
        }
        return vAi7Yi;
    }

    public static UWnL2i eszJ2B0a(List methods) {
        Intrinsics.checkNotNullParameter(methods, "methods");
        ArrayList arrayList = new ArrayList();
        for (Object obj : methods) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, "|", null, null, 0, null, I6nB5EO.ihueSqAL, 30, null);
        Regex regex = strJoinToString$default.length() == 0 ? new Regex("(?!)") : new Regex("(" + strJoinToString$default + ")(?![A-Za-z0-9])");
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            byte[] bytes = ((String) obj2).getBytes(Charsets.US_ASCII);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            arrayList2.add(bytes);
        }
        return new UWnL2i(regex, arrayList2);
    }

    public static void zDWsfFRp(WLWkA region, UWnL2i uWnL2i, VAi7Yi vAi7Yi) {
        Regex regex = TjMcvU.eszJ2B0a;
        Intrinsics.checkNotNullParameter(region, "region");
        if (region.eLbhX59K.length() <= 0 || region.eLbhX59K.charAt(0) != 'r') {
            return;
        }
        String str = region.zDWsfFRp;
        Lazy lazy = RFQ3AA8.eszJ2B0a;
        List<String> listSubList = ((List) lazy.getValue()).size() > 2 ? ((List) lazy.getValue()).subList(2, ((List) lazy.getValue()).size()) : CollectionsKt.emptyList();
        if ((listSubList instanceof Collection) && listSubList.isEmpty()) {
            return;
        }
        for (String str2 : listSubList) {
            if (str2.length() > 0 && StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null)) {
                JQAVH jqavhEszJ2B0a = Eu8HaRy.eszJ2B0a(region, uWnL2i);
                if (jqavhEszJ2B0a != null) {
                    int size = jqavhEszJ2B0a.eszJ2B0a.size();
                    uWnL2i.getClass();
                    if (size >= 2) {
                        eLbhX59K(region, jqavhEszJ2B0a, vAi7Yi);
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }

    public static void eLbhX59K(WLWkA wLWkA, JQAVH jqavh, VAi7Yi vAi7Yi) {
        DVE5E dve5e = vAi7Yi.eszJ2B0a;
        DVE5E dve5e2 = DVE5E.STALE;
        if (dve5e == dve5e2) {
            return;
        }
        String str = wLWkA.zDWsfFRp;
        if (str.length() == 0) {
            List list = (List) RFQ3AA8.eszJ2B0a.getValue();
            str = (String) (1 < list.size() ? list.get(1) : "");
        }
        Intrinsics.checkNotNullParameter(dve5e2, "<set-?>");
        vAi7Yi.eszJ2B0a = dve5e2;
        String str2 = "mapping=" + str + AKXHYEfN.SLzHSsP + wLWkA.eLbhX59K + " methods=[" + CollectionsKt.joinToString$default(jqavh.eszJ2B0a, ", ", null, null, 0, null, null, 62, null) + "] (" + jqavh.eszJ2B0a.size() + " distinct) symbols=[" + CollectionsKt.joinToString$default(jqavh.aXYSYCVY, "; ", null, null, 0, null, KvB4f.ihueSqAL, 30, null) + ']';
        Intrinsics.checkNotNullExpressionValue(str2, "toString(...)");
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        vAi7Yi.aXYSYCVY = str2;
        LogUtil logUtil = LogUtil.INSTANCE;
        jqavh.eszJ2B0a.size();
        logUtil.getClass();
    }
}
