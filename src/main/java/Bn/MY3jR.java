package Bn;

import An.UpiSmsActionItem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.smssdk.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR {
    public static long aXYSYCVY;
    public static final MY3jR eszJ2B0a = new MY3jR();

    public static /* synthetic */ void dUI84(MY3jR mY3jR, String str, ArrayList arrayList, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            arrayList = null;
        }
        mY3jR.osx7Pl0E(str, arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0035  */
    public final List aXYSYCVY(List actionItemList) {
        String lowerCase;
        Intrinsics.checkNotNullParameter(actionItemList, "actionItemList");
        List list = actionItemList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String actionType = ((UpiSmsActionItem) it2.next()).getActionType();
            if (actionType != null) {
                lowerCase = actionType.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (lowerCase == null) {
                    lowerCase = "";
                }
            } else {
                lowerCase = "";
            }
            arrayList.add(lowerCase);
        }
        return arrayList;
    }

    public final void eLbhX59K(HashMap resultMap, List actionTypes) {
        Intrinsics.checkNotNullParameter(resultMap, "resultMap");
        Intrinsics.checkNotNullParameter(actionTypes, "actionTypes");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        int i10 = 0;
        for (Map.Entry entry : resultMap.entrySet()) {
            String str = (String) entry.getKey();
            HashMap map = (HashMap) entry.getValue();
            arrayList.add(str);
            int i11 = 0;
            for (Map.Entry entry2 : map.entrySet()) {
                String str2 = (String) entry2.getKey();
                int iIntValue = ((Number) entry2.getValue()).intValue();
                arrayList2.add(str2);
                arrayList3.add(String.valueOf(iIntValue));
                i10 += iIntValue;
                i11 += iIntValue;
            }
            arrayList4.add(String.valueOf(i11));
        }
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(String.valueOf(i10));
        arrayList5.add(CollectionsKt.joinToString$default(arrayList2, ",", null, null, 0, null, null, 62, null));
        arrayList5.add(CollectionsKt.joinToString$default(arrayList3, ",", null, null, 0, null, null, 62, null));
        arrayList5.add(CollectionsKt.joinToString$default(arrayList4, ",", null, null, 0, null, null, 62, null));
        arrayList5.add(String.valueOf(System.currentTimeMillis() - aXYSYCVY));
        arrayList5.add(CollectionsKt.joinToString$default(actionTypes, ",", null, null, 0, null, null, 62, null));
        osx7Pl0E("sms_data_shared", arrayList5);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0035  */
    public final List eszJ2B0a(List actionItemList) {
        String lowerCase;
        Intrinsics.checkNotNullParameter(actionItemList, "actionItemList");
        List list = actionItemList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String actionLabel = ((UpiSmsActionItem) it2.next()).getActionLabel();
            if (actionLabel != null) {
                lowerCase = actionLabel.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (lowerCase == null) {
                    lowerCase = "";
                }
            } else {
                lowerCase = "";
            }
            arrayList.add(lowerCase);
        }
        return arrayList;
    }

    public final void ivfTYNl(boolean z10, List actionTypes) {
        Intrinsics.checkNotNullParameter(actionTypes, "actionTypes");
        osx7Pl0E("sms_parser_status", CollectionsKt.arrayListOf(z10 ? "success" : "failure", CollectionsKt.joinToString$default(actionTypes, ",", null, null, 0, null, null, 62, null)));
    }

    public final void osx7Pl0E(String str, ArrayList arrayList) {
        JQAVH.eszJ2B0a.oyaOvpOs().sendPulseEvent("sms_parser_in_ob_h5", str, arrayList, null, null, "SMS");
    }

    public final void zDWsfFRp() {
        aXYSYCVY = System.currentTimeMillis();
        dUI84(this, "sms_parser_invoked", null, 2, null);
    }
}
