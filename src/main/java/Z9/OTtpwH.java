package Z9;

import android.content.Context;
import android.content.pm.PackageInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Params;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class OTtpwH {
    public static final OTtpwH eszJ2B0a = new OTtpwH();
    public static final Map aXYSYCVY = MapsKt.mapOf(TuplesKt.to("HX1", 1), TuplesKt.to("HX2", 2), TuplesKt.to("HX3", 4), TuplesKt.to("HX4", 256), TuplesKt.to("nlink", 8), TuplesKt.to("match_any_user", 16), TuplesKt.to("mx6", 32));
    public static final Map eLbhX59K = MapsKt.mapOf(TuplesKt.to("CIP", 64), TuplesKt.to("PID", 128));
    public static final kotlinx.coroutines.QLaNltKD zDWsfFRp = kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.S104V.aXYSYCVY(null, 1, null).plus(kotlinx.coroutines.Q5YIo.aXYSYCVY()).plus(new LuF0Mbnr(kotlinx.coroutines.QChIE25g.mK94T)));
    public static final AtomicBoolean ivfTYNl = new AtomicBoolean(false);

    public static void eLbhX59K(Context context, Rule rule) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rule, "rule");
        if (ivfTYNl.compareAndSet(false, true)) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(zDWsfFRp, null, null, new ANdw3bYe(rule, context, null), 3, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
    public static int eszJ2B0a(Rule rule) {
        ?? entries;
        Integer num;
        Intrinsics.checkNotNullParameter(rule, "rule");
        List<Params> addparmsList = rule.getAddparmsList();
        if (addparmsList != null) {
            entries = new ArrayList();
            Iterator it2 = addparmsList.iterator();
            while (it2.hasNext()) {
                String addpar1 = ((Params) it2.next()).getAddpar1();
                if (addpar1 != null) {
                    entries.add(addpar1);
                }
            }
        } else {
            entries = 0;
        }
        if (entries == 0) {
            entries = CollectionsKt.emptyList();
        }
        Intrinsics.checkNotNullParameter(entries, "entries");
        ArrayList arrayList = new ArrayList();
        for (Object obj : entries) {
            String str = (String) obj;
            if (!StringsKt.isBlank(str) && !Intrinsics.areEqual(str, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER)) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i10 = 0;
        int iIntValue = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            List listSplit$default = StringsKt.split$default((CharSequence) obj2, new String[]{"+=+"}, false, 0, 6, (Object) null);
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it3 = listSplit$default.iterator();
            while (it3.hasNext()) {
                arrayList2.add(StringsKt.trim((CharSequence) it3.next()).toString());
            }
            if (arrayList2.size() >= 2 && (num = (Integer) aXYSYCVY.get(arrayList2.get(0))) != null) {
                int iIntValue2 = num.intValue();
                String str2 = (String) arrayList2.get(1);
                if (Intrinsics.areEqual(str2, "1") || StringsKt.equals(str2, "true", true)) {
                    if (iIntValue2 == 2) {
                        if (arrayList2.size() == 3) {
                            Map map = eLbhX59K;
                            String upperCase = ((String) arrayList2.get(2)).toUpperCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                            Integer num2 = (Integer) map.get(upperCase);
                            if (num2 != null) {
                                iIntValue = iIntValue | iIntValue2 | num2.intValue();
                            }
                        }
                    } else if (arrayList2.size() == 2) {
                        iIntValue |= iIntValue2;
                    }
                }
            }
        }
        return iIntValue;
    }

    public static final String[] zDWsfFRp(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (true) {
            Object obj = null;
            if (!it2.hasNext()) {
                break;
            }
            String str = ((PackageInfo) it2.next()).packageName;
            if (str != null) {
                Intrinsics.checkNotNull(str);
                if (str.length() > 0) {
                    obj = str;
                }
            }
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        Object[] array = CollectionsKt.distinct(arrayList).toArray(new String[0]);
        return (String[]) (((String[]) array).length != 0 ? array : null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object aXYSYCVY(Context context, int i10, ContinuationImpl continuationImpl) throws Throwable {
        GU39Hcg gU39Hcg;
        if (continuationImpl instanceof GU39Hcg) {
            gU39Hcg = (GU39Hcg) continuationImpl;
            int i11 = gU39Hcg.yDLVZ;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                gU39Hcg.yDLVZ = i11 - Integer.MIN_VALUE;
            } else {
                gU39Hcg = new GU39Hcg(this, continuationImpl);
            }
        } else {
            gU39Hcg = new GU39Hcg(this, continuationImpl);
        }
        Object objAXYSYCVY = gU39Hcg.ihueSqAL;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = gU39Hcg.yDLVZ;
        try {
            if (i12 == 0) {
                ResultKt.throwOnFailure(objAXYSYCVY);
                if ((i10 & 259) == 0) {
                    return null;
                }
                tf9n8a5.O4Wup9pT o4Wup9pT = tf9n8a5.O4Wup9pT.eszJ2B0a;
                gU39Hcg.yDLVZ = 1;
                objAXYSYCVY = o4Wup9pT.aXYSYCVY(context, gU39Hcg);
                if (objAXYSYCVY == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objAXYSYCVY);
            }
            if (((List) objAXYSYCVY).isEmpty()) {
                objAXYSYCVY = null;
            }
            return (List) objAXYSYCVY;
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            e10.toString();
            logUtil.getClass();
            return null;
        }
    }
}
