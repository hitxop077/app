package p646v5;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.HicDZW;
import kotlinx.coroutines.MNBnd;
import kotlinx.coroutines.Q5YIo;
import p349lb.MY3jR;
import p585t5.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GU39Hcg {
    public static final GU39Hcg eszJ2B0a = new GU39Hcg();

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object aXYSYCVY(boolean z10, String str, String str2, String str3, Enum r17, Function1 function1, MY3jR mY3jR, Function2 function2, AAnYcst.MY3jR mY3jR2, ContinuationImpl continuationImpl) {
        N1vNRFSd n1vNRFSd;
        Enum r10;
        AAnYcst.MY3jR mY3jR3;
        String str4;
        MY3jR mY3jR4;
        Function1 function3;
        String str5;
        Function2 function4;
        String str6;
        String str7;
        String str8;
        String str9;
        AAnYcst.MY3jR mY3jR5;
        if (continuationImpl instanceof N1vNRFSd) {
            n1vNRFSd = (N1vNRFSd) continuationImpl;
            int i10 = n1vNRFSd.zzzipaak;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                n1vNRFSd.zzzipaak = i10 - Integer.MIN_VALUE;
            } else {
                n1vNRFSd = new N1vNRFSd(this, continuationImpl);
            }
        } else {
            n1vNRFSd = new N1vNRFSd(this, continuationImpl);
        }
        Object obj = n1vNRFSd.zzzipaai;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = n1vNRFSd.zzzipaak;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                if (z10) {
                    n1vNRFSd.zzzipaaa = str;
                    n1vNRFSd.zzzipaab = str2;
                    n1vNRFSd.zzzipaac = str3;
                    r10 = r17;
                    n1vNRFSd.zzzipaad = r10;
                    n1vNRFSd.zzzipaae = function1;
                    n1vNRFSd.zzzipaaf = function2;
                    mY3jR3 = mY3jR2;
                    n1vNRFSd.zzzipaag = mY3jR3;
                    n1vNRFSd.zzzipaah = mY3jR;
                    n1vNRFSd.zzzipaak = 1;
                    if (mY3jR.osx7Pl0E(null, n1vNRFSd) != coroutine_suspended) {
                        str4 = str;
                        mY3jR4 = mY3jR;
                        function3 = function1;
                        str5 = str3;
                        function4 = function2;
                        str6 = str2;
                    }
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            if (i11 == 1) {
                MY3jR mY3jR6 = n1vNRFSd.zzzipaah;
                AAnYcst.MY3jR mY3jR7 = n1vNRFSd.zzzipaag;
                function4 = n1vNRFSd.zzzipaaf;
                function3 = n1vNRFSd.zzzipaae;
                r10 = (Enum) n1vNRFSd.zzzipaad;
                str5 = n1vNRFSd.zzzipaac;
                str6 = n1vNRFSd.zzzipaab;
                String str10 = n1vNRFSd.zzzipaaa;
                ResultKt.throwOnFailure(obj);
                mY3jR4 = mY3jR6;
                str4 = str10;
                mY3jR3 = mY3jR7;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mY3jR5 = (AAnYcst.MY3jR) n1vNRFSd.zzzipaad;
                str8 = n1vNRFSd.zzzipaac;
                str9 = n1vNRFSd.zzzipaab;
                str7 = n1vNRFSd.zzzipaaa;
                ResultKt.throwOnFailure(obj);
            }
            mY3jR5.eszJ2B0a("app_safety", "deviceIntegrity", str7, str9, str8);
            return Unit.INSTANCE;
            function4.invoke(r10, str6);
            Unit unit = Unit.INSTANCE;
            mY3jR4.dUI84(null);
            MNBnd mNBndELbhX59K = Q5YIo.eLbhX59K();
            XbU7b xbU7b = new XbU7b(function3, null);
            n1vNRFSd.zzzipaaa = str4;
            n1vNRFSd.zzzipaab = str6;
            n1vNRFSd.zzzipaac = str5;
            n1vNRFSd.zzzipaad = mY3jR3;
            n1vNRFSd.zzzipaae = null;
            n1vNRFSd.zzzipaaf = null;
            n1vNRFSd.zzzipaag = null;
            n1vNRFSd.zzzipaah = null;
            n1vNRFSd.zzzipaak = 2;
            if (HicDZW.dUI84(mNBndELbhX59K, xbU7b, n1vNRFSd) != coroutine_suspended) {
                str7 = str4;
                str8 = str5;
                str9 = str6;
                mY3jR5 = mY3jR3;
                mY3jR5.eszJ2B0a("app_safety", "deviceIntegrity", str7, str9, str8);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        } catch (Throwable th2) {
            mY3jR4.dUI84(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0199  */
    /* JADX WARN: Code duplicated, block: B:41:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:45:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:46:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:49:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0240, code lost:
    
        if (r11.aXYSYCVY(r7, r12, r2, r0, r10, r9, r8, r6, r1, r3) == r5) goto L52;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object eszJ2B0a(E5.FeatureConfig r21, java.lang.String r22, java.lang.String r23, java.lang.Enum r24, kotlin.jvm.functions.Function2 r25, kotlin.jvm.functions.Function1 r26, p349lb.MY3jR r27, kotlin.jvm.functions.Function2 r28, t5.AAnYcst.MY3jR r29, java.lang.String r30, kotlin.coroutines.Continuation r31) {
        /*
            Method dump skipped, instruction units count: 582
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p646v5.GU39Hcg.eszJ2B0a(E5.AAnYcst, java.lang.String, java.lang.String, java.lang.Enum, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, lb.MY3jR, kotlin.jvm.functions.Function2, t5.AAnYcst$MY3jR, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
