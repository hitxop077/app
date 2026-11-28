package androidx.room;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class TPlO3 {
    public static final Object aXYSYCVY(XR9Xco xR9Xco, String str, Continuation continuation) {
        Object objAXYSYCVY = xR9Xco.aXYSYCVY(str, new Function1() { // from class: androidx.room.Db8eU7XV
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TPlO3.eLbhX59K((subv8.LNd998w) obj));
            }
        }, continuation);
        return objAXYSYCVY == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAXYSYCVY : Unit.INSTANCE;
    }

    public static final boolean eLbhX59K(subv8.LNd998w it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2.iQJlO();
    }
}
