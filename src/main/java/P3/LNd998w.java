package P3;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w implements MY3jR {
    public final Q3.MY3jR eszJ2B0a;

    public LNd998w(Q3.MY3jR reminderDao) {
        Intrinsics.checkNotNullParameter(reminderDao, "reminderDao");
        this.eszJ2B0a = reminderDao;
    }

    @Override // P3.MY3jR
    public HicDZW eLbhX59K() {
        return this.eszJ2B0a.zDWsfFRp();
    }

    @Override // P3.MY3jR
    public Object eszJ2B0a(String str, String str2, Continuation continuation) {
        return this.eszJ2B0a.oZ7qYn(str, str2, continuation);
    }

    @Override // P3.MY3jR
    public Object jAM6dcNA(Continuation continuation) {
        return this.eszJ2B0a.ivfTYNl(continuation);
    }

    @Override // P3.MY3jR
    public HicDZW mTWLV() {
        return this.eszJ2B0a.osx7Pl0E();
    }

    @Override // P3.MY3jR
    public Object oZ7qYn(Continuation continuation) {
        Object objAXYSYCVY = this.eszJ2B0a.aXYSYCVY(System.currentTimeMillis(), continuation);
        return objAXYSYCVY == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAXYSYCVY : Unit.INSTANCE;
    }

    @Override // P3.MY3jR
    public Object q1ORKN(Continuation continuation) {
        Object objEszJ2B0a = this.eszJ2B0a.eszJ2B0a(continuation);
        return objEszJ2B0a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEszJ2B0a : Unit.INSTANCE;
    }

    @Override // P3.MY3jR
    public Object rJCQt16(Continuation continuation) {
        return this.eszJ2B0a.dUI84();
    }

    @Override // P3.MY3jR
    public Object rtsRj(String str, Continuation continuation) {
        Object objELbhX59K = this.eszJ2B0a.eLbhX59K(str, continuation);
        return objELbhX59K == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objELbhX59K : Unit.INSTANCE;
    }

    @Override // P3.MY3jR
    public Object yxejkub(List list, Continuation continuation) {
        Object objQLLw0g = this.eszJ2B0a.qLLw0g(list, continuation);
        return objQLLw0g == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objQLLw0g : Unit.INSTANCE;
    }
}
