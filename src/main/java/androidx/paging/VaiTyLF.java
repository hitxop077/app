package androidx.paging;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VaiTyLF {
    public final kotlinx.coroutines.H8UuVVi aXYSYCVY;
    public final p349lb.MY3jR eLbhX59K;
    public final Function4 eszJ2B0a;
    public final Object[] ivfTYNl;
    public final kotlinx.coroutines.H8UuVVi[] zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VaiTyLF.this.eszJ2B0a(0, null, this);
        }
    }

    public VaiTyLF(Function4 send) {
        Intrinsics.checkNotNullParameter(send, "send");
        this.eszJ2B0a = send;
        this.aXYSYCVY = kotlinx.coroutines.RkdvoZ.aXYSYCVY(null, 1, null);
        this.eLbhX59K = p349lb.W7Cnq5.aXYSYCVY(false, 1, null);
        kotlinx.coroutines.H8UuVVi[] h8UuVViArr = new kotlinx.coroutines.H8UuVVi[2];
        for (int i10 = 0; i10 < 2; i10++) {
            h8UuVViArr[i10] = kotlinx.coroutines.RkdvoZ.aXYSYCVY(null, 1, null);
        }
        this.zDWsfFRp = h8UuVViArr;
        Object[] objArr = new Object[2];
        for (int i11 = 0; i11 < 2; i11++) {
            objArr[i11] = Gyx10a.eszJ2B0a;
        }
        this.ivfTYNl = objArr;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b3 A[Catch: all -> 0x00bf, TryCatch #1 {all -> 0x00bf, blocks: (B:34:0x00ac, B:36:0x00b3, B:43:0x00c3, B:45:0x00cb, B:48:0x00d5, B:50:0x00d9, B:54:0x00e3, B:52:0x00de, B:53:0x00e1, B:39:0x00bd), top: B:66:0x00ac }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00bd A[Catch: all -> 0x00bf, LOOP:0: B:35:0x00b1->B:39:0x00bd, LOOP_END, TryCatch #1 {all -> 0x00bf, blocks: (B:34:0x00ac, B:36:0x00b3, B:43:0x00c3, B:45:0x00cb, B:48:0x00d5, B:50:0x00d9, B:54:0x00e3, B:52:0x00de, B:53:0x00e1, B:39:0x00bd), top: B:66:0x00ac }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00cb A[Catch: all -> 0x00bf, TryCatch #1 {all -> 0x00bf, blocks: (B:34:0x00ac, B:36:0x00b3, B:43:0x00c3, B:45:0x00cb, B:48:0x00d5, B:50:0x00d9, B:54:0x00e3, B:52:0x00de, B:53:0x00e1, B:39:0x00bd), top: B:66:0x00ac }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d5 A[Catch: all -> 0x00bf, LOOP:1: B:44:0x00c9->B:48:0x00d5, LOOP_END, TryCatch #1 {all -> 0x00bf, blocks: (B:34:0x00ac, B:36:0x00b3, B:43:0x00c3, B:45:0x00cb, B:48:0x00d5, B:50:0x00d9, B:54:0x00e3, B:52:0x00de, B:53:0x00e1, B:39:0x00bd), top: B:66:0x00ac }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00d9 A[Catch: all -> 0x00bf, TryCatch #1 {all -> 0x00bf, blocks: (B:34:0x00ac, B:36:0x00b3, B:43:0x00c3, B:45:0x00cb, B:48:0x00d5, B:50:0x00d9, B:54:0x00e3, B:52:0x00de, B:53:0x00e1, B:39:0x00bd), top: B:66:0x00ac }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00de A[Catch: all -> 0x00bf, TryCatch #1 {all -> 0x00bf, blocks: (B:34:0x00ac, B:36:0x00b3, B:43:0x00c3, B:45:0x00cb, B:48:0x00d5, B:50:0x00d9, B:54:0x00e3, B:52:0x00de, B:53:0x00e1, B:39:0x00bd), top: B:66:0x00ac }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00e1 A[Catch: all -> 0x00bf, TryCatch #1 {all -> 0x00bf, blocks: (B:34:0x00ac, B:36:0x00b3, B:43:0x00c3, B:45:0x00cb, B:48:0x00d5, B:50:0x00d9, B:54:0x00e3, B:52:0x00de, B:53:0x00e1, B:39:0x00bd), top: B:66:0x00ac }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0086, code lost:
    
        if (r2.rjljd6i(r4) == r5) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object eszJ2B0a(int r17, java.lang.Object r18, kotlin.coroutines.Continuation r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.VaiTyLF.eszJ2B0a(int, java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
