package androidx.compose.foundation.gestures;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Kuh1mAB7 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends RestrictedSuspendLambda implements Function2 {
        final /* synthetic */ Function4<fu36n3.W7Cnq5, fu36n3.W7Cnq5, Float, Float, Unit> $onGesture;
        final /* synthetic */ boolean $panZoomLock;
        float F$0;
        float F$1;
        float F$2;
        int I$0;
        int I$1;
        long J$0;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(boolean z10, Function4<? super fu36n3.W7Cnq5, ? super fu36n3.W7Cnq5, ? super Float, ? super Float, Unit> function4, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$panZoomLock = z10;
            this.$onGesture = function4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = new MY3jR(this.$panZoomLock, this.$onGesture, continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(androidx.compose.ui.input.pointer.AAnYcst aAnYcst, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(aAnYcst, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x00a7  */
        /* JADX WARN: Code duplicated, block: B:22:0x00b5 A[LOOP:0: B:18:0x00a5->B:22:0x00b5, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:74:0x00b8 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:75:0x00b3 A[SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v7, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r7v3, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r7v4 */
        /* JADX WARN: Type inference failed for: r7v5 */
        /* JADX WARN: Type inference failed for: r7v8 */
        /* JADX WARN: Type inference failed for: r8v12 */
        /* JADX WARN: Type inference failed for: r8v3 */
        /* JADX WARN: Type inference failed for: r8v4, types: [int] */
        /* JADX WARN: Type inference failed for: r9v16 */
        /* JADX WARN: Type inference failed for: r9v3 */
        /* JADX WARN: Type inference failed for: r9v4, types: [int] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0093 -> B:17:0x0096). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r25) {
            /*
                Method dump skipped, instruction units count: 426
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.Kuh1mAB7.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final long aXYSYCVY(androidx.compose.ui.input.pointer.U080F u080f, boolean z10) {
        long jELbhX59K = fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K();
        List listELbhX59K = u080f.eLbhX59K();
        int size = listELbhX59K.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            androidx.compose.ui.input.pointer.IMpOqqn iMpOqqn = (androidx.compose.ui.input.pointer.IMpOqqn) listELbhX59K.get(i11);
            if (iMpOqqn.rjljd6i() && iMpOqqn.q1ORKN()) {
                jELbhX59K = fu36n3.W7Cnq5.jAM6dcNA(jELbhX59K, z10 ? iMpOqqn.oZ7qYn() : iMpOqqn.qLLw0g());
                i10++;
            }
        }
        return i10 == 0 ? fu36n3.W7Cnq5.aXYSYCVY.aXYSYCVY() : fu36n3.W7Cnq5.oZ7qYn(jELbhX59K, i10);
    }

    public static final Object dUI84(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, boolean z10, Function4 function4, Continuation continuation) {
        Object objZDWsfFRp = LksRT6.zDWsfFRp(rNKsLmd, new MY3jR(z10, function4, null), continuation);
        return objZDWsfFRp == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZDWsfFRp : Unit.INSTANCE;
    }

    public static final float eLbhX59K(androidx.compose.ui.input.pointer.U080F u080f, boolean z10) {
        long jAXYSYCVY = aXYSYCVY(u080f, z10);
        float fQLLw0g = 0.0f;
        if (fu36n3.W7Cnq5.zPJpxWz(jAXYSYCVY, fu36n3.W7Cnq5.aXYSYCVY.aXYSYCVY())) {
            return 0.0f;
        }
        List listELbhX59K = u080f.eLbhX59K();
        int size = listELbhX59K.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            androidx.compose.ui.input.pointer.IMpOqqn iMpOqqn = (androidx.compose.ui.input.pointer.IMpOqqn) listELbhX59K.get(i11);
            if (iMpOqqn.rjljd6i() && iMpOqqn.q1ORKN()) {
                fQLLw0g += fu36n3.W7Cnq5.qLLw0g(fu36n3.W7Cnq5.rJCQt16(z10 ? iMpOqqn.oZ7qYn() : iMpOqqn.qLLw0g(), jAXYSYCVY));
                i10++;
            }
        }
        return fQLLw0g / i10;
    }

    public static final float eszJ2B0a(long j10) {
        if (fu36n3.W7Cnq5.uTIfLNK0(j10) == 0.0f && fu36n3.W7Cnq5.uYRSwDm(j10) == 0.0f) {
            return 0.0f;
        }
        return ((-((float) Math.atan2(fu36n3.W7Cnq5.uTIfLNK0(j10), fu36n3.W7Cnq5.uYRSwDm(j10)))) * 180.0f) / 3.1415927f;
    }

    public static final float ivfTYNl(androidx.compose.ui.input.pointer.U080F u080f) {
        List listELbhX59K = u080f.eLbhX59K();
        int size = listELbhX59K.size();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int i12 = 1;
            if (i10 >= size) {
                break;
            }
            androidx.compose.ui.input.pointer.IMpOqqn iMpOqqn = (androidx.compose.ui.input.pointer.IMpOqqn) listELbhX59K.get(i10);
            if (!iMpOqqn.q1ORKN() || !iMpOqqn.rjljd6i()) {
                i12 = 0;
            }
            i11 += i12;
            i10++;
        }
        if (i11 < 2) {
            return 0.0f;
        }
        long jAXYSYCVY = aXYSYCVY(u080f, true);
        long jAXYSYCVY2 = aXYSYCVY(u080f, false);
        List listELbhX59K2 = u080f.eLbhX59K();
        int size2 = listELbhX59K2.size();
        float f10 = 0.0f;
        float f11 = 0.0f;
        for (int i13 = 0; i13 < size2; i13++) {
            androidx.compose.ui.input.pointer.IMpOqqn iMpOqqn2 = (androidx.compose.ui.input.pointer.IMpOqqn) listELbhX59K2.get(i13);
            if (iMpOqqn2.rjljd6i() && iMpOqqn2.q1ORKN()) {
                long jOZ7qYn = iMpOqqn2.oZ7qYn();
                long jRJCQt16 = fu36n3.W7Cnq5.rJCQt16(iMpOqqn2.qLLw0g(), jAXYSYCVY2);
                long jRJCQt17 = fu36n3.W7Cnq5.rJCQt16(jOZ7qYn, jAXYSYCVY);
                float fEszJ2B0a = eszJ2B0a(jRJCQt17) - eszJ2B0a(jRJCQt16);
                float fQLLw0g = fu36n3.W7Cnq5.qLLw0g(fu36n3.W7Cnq5.jAM6dcNA(jRJCQt17, jRJCQt16)) / 2.0f;
                if (fEszJ2B0a > 180.0f) {
                    fEszJ2B0a -= 360.0f;
                } else if (fEszJ2B0a < -180.0f) {
                    fEszJ2B0a += 360.0f;
                }
                f11 += fEszJ2B0a * fQLLw0g;
                f10 += fQLLw0g;
            }
        }
        if (f10 == 0.0f) {
            return 0.0f;
        }
        return f11 / f10;
    }

    public static /* synthetic */ Object oZ7qYn(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, boolean z10, Function4 function4, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return dUI84(rNKsLmd, z10, function4, continuation);
    }

    public static final float osx7Pl0E(androidx.compose.ui.input.pointer.U080F u080f) {
        float fELbhX59K = eLbhX59K(u080f, true);
        float fELbhX59K2 = eLbhX59K(u080f, false);
        if (fELbhX59K == 0.0f || fELbhX59K2 == 0.0f) {
            return 1.0f;
        }
        return fELbhX59K / fELbhX59K2;
    }

    public static final long zDWsfFRp(androidx.compose.ui.input.pointer.U080F u080f) {
        long jAXYSYCVY = aXYSYCVY(u080f, true);
        fu36n3.W7Cnq5.MY3jR mY3jR = fu36n3.W7Cnq5.aXYSYCVY;
        return fu36n3.W7Cnq5.zPJpxWz(jAXYSYCVY, mY3jR.aXYSYCVY()) ? mY3jR.eLbhX59K() : fu36n3.W7Cnq5.rJCQt16(jAXYSYCVY, aXYSYCVY(u080f, false));
    }
}
