package p103da;

import java.util.List;
import klo.yui.bnm.NativeInteractor;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.ULong;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.UStringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class LNd998w {
    public static final JQAVH[] eszJ2B0a = JQAVH.values();

    public static GU39Hcg eszJ2B0a(Class clazz, String methodName, String signature, boolean z10, boolean z11) {
        Object objM429constructorimpl;
        Integer intOrNull;
        ULong uLongOrNull;
        Integer intOrNull2;
        ULong uLongOrNull2;
        Integer intOrNull3;
        int iIntValue = 0;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(signature, "signature");
        try {
            Result.Companion companion = Result.INSTANCE;
            String strKxVn7 = NativeInteractor.INSTANCE.kxVn7(clazz, methodName, signature, z10, z11);
            if (strKxVn7 == null) {
                return null;
            }
            if (Intrinsics.areEqual(strKxVn7, "IDX")) {
                return new GU39Hcg(methodName + signature, false, z11, 0, 0L, JQAVH.UNMAPPED, "", "", "", 0L, null, null, false, 7680);
            }
            List listSplit$default = StringsKt.split$default((CharSequence) strKxVn7, new char[]{'\n'}, false, 0, 6, (Object) null);
            String str = methodName + signature;
            boolean zAreEqual = Intrinsics.areEqual(CollectionsKt.getOrNull(listSplit$default, 0), "1");
            String str2 = (String) CollectionsKt.getOrNull(listSplit$default, 1);
            if (str2 != null && (intOrNull3 = StringsKt.toIntOrNull(str2)) != null) {
                iIntValue = intOrNull3.intValue();
            }
            int i10 = iIntValue;
            String str3 = (String) CollectionsKt.getOrNull(listSplit$default, 2);
            long data = 0;
            long data2 = (str3 == null || (uLongOrNull2 = UStringsKt.toULongOrNull(str3, 16)) == null) ? 0L : uLongOrNull2.getData();
            JQAVH[] jqavhArr = eszJ2B0a;
            String str4 = (String) CollectionsKt.getOrNull(listSplit$default, 3);
            int iIntValue2 = -1;
            int iIntValue3 = (str4 == null || (intOrNull2 = StringsKt.toIntOrNull(str4)) == null) ? -1 : intOrNull2.intValue();
            JQAVH jqavh = (iIntValue3 < 0 || iIntValue3 >= jqavhArr.length) ? JQAVH.UNMAPPED : jqavhArr[iIntValue3];
            String str5 = (String) CollectionsKt.getOrNull(listSplit$default, 4);
            String str6 = str5 == null ? "" : str5;
            String str7 = (String) CollectionsKt.getOrNull(listSplit$default, 5);
            String str8 = str7 == null ? "" : str7;
            String str9 = (String) CollectionsKt.getOrNull(listSplit$default, 6);
            String str10 = str9 == null ? "" : str9;
            String str11 = (String) CollectionsKt.getOrNull(listSplit$default, 7);
            if (str11 != null && (uLongOrNull = UStringsKt.toULongOrNull(str11, 16)) != null) {
                data = uLongOrNull.getData();
            }
            long j10 = data;
            String str12 = (String) CollectionsKt.getOrNull(listSplit$default, 8);
            if (str12 != null && (intOrNull = StringsKt.toIntOrNull(str12)) != null) {
                iIntValue2 = intOrNull.intValue();
            }
            JQAVH jqavh2 = (iIntValue2 < 0 || iIntValue2 >= jqavhArr.length) ? JQAVH.AOT_OR_BOOT : jqavhArr[iIntValue2];
            String str13 = (String) CollectionsKt.getOrNull(listSplit$default, 9);
            objM429constructorimpl = Result.m429constructorimpl(new GU39Hcg(str, zAreEqual, z11, i10, data2, jqavh, str6, str8, str10, j10, jqavh2, str13 == null ? "" : str13, Intrinsics.areEqual(CollectionsKt.getOrNull(listSplit$default, 10), "1"), 8192));
            Result.m432exceptionOrNullimpl(objM429constructorimpl);
            return (GU39Hcg) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }
}
