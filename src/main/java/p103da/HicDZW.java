package p103da;

import java.util.ArrayList;
import java.util.List;
import klo.yui.bnm.NativeInteractor;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class HicDZW {
    public static XbU7b eszJ2B0a() {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            String strQk3v7 = NativeInteractor.INSTANCE.qk3v7();
            if (strQk3v7 == null) {
                return null;
            }
            List listSplit$default = StringsKt.split$default((CharSequence) strQk3v7, new char[]{'\n'}, false, 0, 6, (Object) null);
            boolean zAreEqual = Intrinsics.areEqual(CollectionsKt.getOrNull(listSplit$default, 0), "1");
            List listDrop = CollectionsKt.drop(listSplit$default, 1);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listDrop) {
                if (!StringsKt.isBlank((String) obj)) {
                    arrayList.add(obj);
                }
            }
            objM429constructorimpl = Result.m429constructorimpl(new XbU7b(zAreEqual, CollectionsKt.joinToString$default(arrayList, "; ", null, null, 0, null, null, 62, null)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        return (XbU7b) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
    }
}
