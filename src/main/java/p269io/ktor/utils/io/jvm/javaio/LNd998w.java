package p269io.ktor.utils.io.jvm.javaio;

import java.io.OutputStream;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class LNd998w {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LNd998w.eszJ2B0a(null, null, 0L, this);
        }
    }

    public static /* synthetic */ Object aXYSYCVY(p269io.ktor.utils.io.LNd998w lNd998w, OutputStream outputStream, long j10, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = LongCompanionObject.MAX_VALUE;
        }
        return eszJ2B0a(lNd998w, outputStream, j10, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0053  */
    /* JADX WARN: Code duplicated, block: B:21:0x005d  */
    /* JADX WARN: Code duplicated, block: B:23:0x006d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x006e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0077  */
    /* JADX WARN: Code duplicated, block: B:28:0x0097  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x006e -> B:25:0x0072). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0077 -> B:27:0x0078). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:21:0x005d
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object eszJ2B0a(p269io.ktor.utils.io.LNd998w r16, java.io.OutputStream r17, long r18, kotlin.coroutines.Continuation r20) {
        /*
            r0 = r18
            r2 = r20
            boolean r3 = r2 instanceof io.ktor.utils.io.jvm.javaio.LNd998w.MY3jR
            if (r3 == 0) goto L17
            r3 = r2
            io.ktor.utils.io.jvm.javaio.LNd998w$MY3jR r3 = (io.ktor.utils.io.jvm.javaio.LNd998w.MY3jR) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L17
            int r4 = r4 - r5
            r3.label = r4
            goto L1c
        L17:
            io.ktor.utils.io.jvm.javaio.LNd998w$MY3jR r3 = new io.ktor.utils.io.jvm.javaio.LNd998w$MY3jR
            r3.<init>(r2)
        L1c:
            java.lang.Object r2 = r3.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r5 = r3.label
            r6 = 1
            if (r5 == 0) goto L40
            if (r5 != r6) goto L37
            long r0 = r3.J$0
            java.lang.Object r5 = r3.L$1
            java.io.OutputStream r5 = (java.io.OutputStream) r5
            java.lang.Object r7 = r3.L$0
            io.ktor.utils.io.LNd998w r7 = (p269io.ktor.utils.io.LNd998w) r7
            kotlin.ResultKt.throwOnFailure(r2)
            goto L72
        L37:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r1 = 0
            java.lang.String r1 = p012a8.QSF.unxpZGuGQEiNMG.iyZPRGlx
            r0.<init>(r1)
            throw r0
        L40:
            kotlin.ResultKt.throwOnFailure(r2)
            r7 = 0
            int r2 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r2 < 0) goto L9c
            r0 = r16
            r1 = r17
        L4d:
            boolean r2 = r0.zPJpxWz()
            if (r2 != 0) goto L97
            tb.Gyx10a r2 = r0.rjljd6i()
            boolean r2 = r2.d3penA()
            if (r2 == 0) goto L77
            r3.L$0 = r0
            r3.L$1 = r1
            r3.J$0 = r7
            r3.label = r6
            r2 = 0
            r5 = 0
            java.lang.Object r2 = io.ktor.utils.io.LNd998w.AAnYcst.eszJ2B0a(r0, r2, r3, r6, r5)
            if (r2 != r4) goto L6e
            return r4
        L6e:
            r5 = r1
            r14 = r7
            r7 = r0
            r0 = r14
        L72:
            r14 = r0
            r0 = r7
            r7 = r14
            r9 = r5
            goto L78
        L77:
            r9 = r1
        L78:
            tb.Gyx10a r1 = r0.rjljd6i()
            tb.MY3jR r1 = r1.zDWsfFRp()
            long r1 = r1.rjljd6i()
            long r1 = r1 + r7
            tb.Gyx10a r5 = r0.rjljd6i()
            tb.MY3jR r8 = r5.zDWsfFRp()
            r12 = 2
            r13 = 0
            r10 = 0
            p591tb.AAnYcst.aXYSYCVY(r8, r9, r10, r12, r13)
            r7 = r1
            r1 = r9
            goto L4d
        L97:
            java.lang.Long r0 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r7)
            return r0
        L9c:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Limit shouldn't be negative: "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p269io.ktor.utils.io.jvm.javaio.LNd998w.eszJ2B0a(io.ktor.utils.io.LNd998w, java.io.OutputStream, long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
