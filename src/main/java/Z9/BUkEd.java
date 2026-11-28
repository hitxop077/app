package Z9;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.provider.ThreatDetectionStatus;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Params;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class BUkEd {
    public static final kotlinx.coroutines.QLaNltKD eszJ2B0a = kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.S104V.aXYSYCVY(null, 1, null).plus(kotlinx.coroutines.Q5YIo.aXYSYCVY()).plus(new LDeUE(kotlinx.coroutines.QChIE25g.mK94T)));
    public static final RVm1H aXYSYCVY = new RVm1H(false, 0, 0, 0, "", "");
    public static final AtomicBoolean eLbhX59K = new AtomicBoolean(false);
    public static final ConcurrentHashMap.KeySetView zDWsfFRp = ConcurrentHashMap.newKeySet();

    public static String aXYSYCVY(Rule rule, N5eB4Pb config, RVm1H result) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(result, "result");
        String str = result.ivfTYNl;
        if (StringsKt.isBlank(str)) {
            str = "no_result";
        }
        boolean zEquals = StringsKt.equals(ThreatDetectionStatus.VULN_ACTION_LOG, rule.getRuleaction(), true);
        if (!config.ivfTYNl || !zEquals || !zDWsfFRp.add(str)) {
            return null;
        }
        return "Status: " + str + " || Size: " + result.zDWsfFRp;
    }

    public static void eLbhX59K(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(eszJ2B0a, null, null, new XbU7b(rule, null), 3, null);
    }

    public static RVm1H eszJ2B0a(String raw) {
        int i10;
        Integer intOrNull;
        Integer intOrNull2;
        Integer intOrNull3;
        Intrinsics.checkNotNullParameter(raw, "raw");
        if (StringsKt.isBlank(raw)) {
            return aXYSYCVY;
        }
        Map map = MapsKt.toMap(SequencesKt.mapNotNull(StringsKt.lineSequence(raw), B7bW3g.ihueSqAL));
        boolean zAreEqual = Intrinsics.areEqual(map.get("found"), "true");
        String str = (String) map.get("orphan_count");
        int iIntValue = 0;
        int iIntValue2 = (str == null || (intOrNull3 = StringsKt.toIntOrNull(str)) == null) ? 0 : intOrNull3.intValue();
        String str2 = (String) map.get("allowed_count");
        int iIntValue3 = (str2 == null || (intOrNull2 = StringsKt.toIntOrNull(str2)) == null) ? 0 : intOrNull2.intValue();
        String str3 = (String) map.get("size");
        if (str3 != null && (intOrNull = StringsKt.toIntOrNull(str3)) != null) {
            iIntValue = intOrNull.intValue();
        }
        String str4 = (String) map.get("status");
        String str5 = "";
        if (str4 == null) {
            str4 = "";
        }
        String str6 = (String) map.get("detail");
        if (str6 == null) {
            i10 = iIntValue3;
        } else {
            i10 = iIntValue3;
            str5 = str6;
        }
        return new RVm1H(zAreEqual, iIntValue2, i10, iIntValue, str4, str5);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static N5eB4Pb zDWsfFRp(Rule rule) {
        boolean z10;
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(rule, "rule");
        ArrayList arrayList = new ArrayList();
        List<Params> addparmsList = rule.getAddparmsList();
        String str4 = "libc.so";
        String str5 = "_ZL7g_array.0";
        String str6 = "_ZL7g_array.1";
        if (addparmsList != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it2 = addparmsList.iterator();
            while (it2.hasNext()) {
                String addpar1 = ((Params) it2.next()).getAddpar1();
                if (addpar1 != null) {
                    arrayList2.add(addpar1);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList2.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList2.get(i10);
                i10++;
                String str7 = (String) obj;
                if (!StringsKt.isBlank(str7) && !Intrinsics.areEqual(str7, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER)) {
                    arrayList3.add(obj);
                }
            }
            int size2 = arrayList3.size();
            int i11 = 0;
            boolean z11 = false;
            while (i11 < size2) {
                Object obj2 = arrayList3.get(i11);
                i11++;
                List listSplit$default = StringsKt.split$default((CharSequence) obj2, new String[]{"+=+"}, false, 2, 2, (Object) null);
                if (listSplit$default.size() == 2) {
                    String string = StringsKt.trim((CharSequence) listSplit$default.get(1)).toString();
                    if (!StringsKt.isBlank(string)) {
                        String string2 = StringsKt.trim((CharSequence) listSplit$default.get(0)).toString();
                        switch (string2.hashCode()) {
                            case -736823971:
                                if (string2.equals("report_status")) {
                                    if (Intrinsics.areEqual(string, "1") || StringsKt.equals(string, "true", true)) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                }
                                break;
                            case -505666847:
                                if (string2.equals("sym_array")) {
                                    str5 = string;
                                }
                                break;
                            case 107141:
                                if (string2.equals("lib")) {
                                    str4 = string;
                                }
                                break;
                            case 92906313:
                                if (string2.equals("allow")) {
                                    arrayList.add(string);
                                }
                                break;
                            case 1785331321:
                                if (string2.equals("sym_size")) {
                                    str6 = string;
                                }
                                break;
                        }
                    }
                }
            }
            z10 = z11;
            str3 = str5;
            str = str6;
            str2 = str4;
        } else {
            z10 = false;
            str = "_ZL7g_array.1";
            str2 = "libc.so";
            str3 = "_ZL7g_array.0";
        }
        return new N5eB4Pb(str2, str3, str, arrayList, z10);
    }
}
