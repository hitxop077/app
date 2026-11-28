package p269io.ktor.utils.io;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import p709xa.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class JQAVH {
    public static final Object eszJ2B0a(HicDZW hicDZW, Continuation continuation) {
        XbU7b.jAM6dcNA(hicDZW);
        MY3jR mY3jR = hicDZW instanceof MY3jR ? (MY3jR) hicDZW : null;
        if ((mY3jR == null || !mY3jR.yxejkub()) && RFQ3AA8.eLbhX59K(hicDZW.zDWsfFRp()) < 1048576) {
            return Unit.INSTANCE;
        }
        Object objEszJ2B0a = hicDZW.eszJ2B0a(continuation);
        return objEszJ2B0a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEszJ2B0a : Unit.INSTANCE;
    }
}
