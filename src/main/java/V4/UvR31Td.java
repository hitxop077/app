package V4;

import android.content.Context;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class UvR31Td extends SuspendLambda implements Function2 {
    public Iterator zzzipaaa;
    public RNKsLmd zzzipaab;
    public int zzzipaac;
    public final /* synthetic */ O0DWnU zzzipaad;
    public final /* synthetic */ Context zzzipaae;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UvR31Td(O0DWnU o0DWnU, Context context, Continuation continuation) {
        super(2, continuation);
        this.zzzipaad = o0DWnU;
        this.zzzipaae = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new UvR31Td(this.zzzipaad, this.zzzipaae, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new UvR31Td(this.zzzipaad, this.zzzipaae, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0045  */
    /* JADX WARN: Code duplicated, block: B:31:0x007b A[PHI: r6
  0x007b: PHI (r6v4 java.util.Iterator) = (r6v1 java.util.Iterator), (r6v2 java.util.Iterator), (r6v5 java.util.Iterator), (r6v7 java.util.Iterator) binds: [B:29:0x0074, B:42:0x007b, B:24:0x0061, B:13:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x0088  */
    /* JADX WARN: Code duplicated, block: B:37:0x0093  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0091 -> B:8:0x0017). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x009b -> B:8:0x0017). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r11.zzzipaac
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L33
            if (r1 == r5) goto L27
            if (r1 == r4) goto L21
            if (r1 != r3) goto L19
            java.util.Iterator r1 = r11.zzzipaaa
            kotlin.ResultKt.throwOnFailure(r12)
        L17:
            r6 = r1
            goto L3f
        L19:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L21:
            java.util.Iterator r1 = r11.zzzipaaa
            kotlin.ResultKt.throwOnFailure(r12)
            goto L89
        L27:
            V4.RNKsLmd r1 = r11.zzzipaab
            java.util.Iterator r6 = r11.zzzipaaa
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L31 kotlinx.coroutines.LV4CzgpJ -> L7b
            goto L7b
        L2f:
            r12 = move-exception
            goto L64
        L31:
            r12 = move-exception
            goto L7a
        L33:
            kotlin.ResultKt.throwOnFailure(r12)
            V4.O0DWnU r12 = r11.zzzipaad
            java.util.List r12 = r12.aXYSYCVY
            java.util.Iterator r12 = r12.iterator()
            r6 = r12
        L3f:
            boolean r12 = r6.hasNext()
            if (r12 == 0) goto L9e
            java.lang.Object r12 = r6.next()
            r1 = r12
            V4.RNKsLmd r1 = (V4.RNKsLmd) r1
            V4.O0DWnU r12 = r11.zzzipaad     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L31 kotlinx.coroutines.LV4CzgpJ -> L7b
            long r7 = r12.zDWsfFRp     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L31 kotlinx.coroutines.LV4CzgpJ -> L7b
            V4.QChIE25g r9 = new V4.QChIE25g     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L31 kotlinx.coroutines.LV4CzgpJ -> L7b
            android.content.Context r10 = r11.zzzipaae     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L31 kotlinx.coroutines.LV4CzgpJ -> L7b
            r9.<init>(r1, r10, r12, r2)     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L31 kotlinx.coroutines.LV4CzgpJ -> L7b
            r11.zzzipaaa = r6     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L31 kotlinx.coroutines.LV4CzgpJ -> L7b
            r11.zzzipaab = r1     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L31 kotlinx.coroutines.LV4CzgpJ -> L7b
            r11.zzzipaac = r5     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L31 kotlinx.coroutines.LV4CzgpJ -> L7b
            java.lang.Object r12 = kotlinx.coroutines.PxxW8Q1.eLbhX59K(r7, r9, r11)     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L31 kotlinx.coroutines.LV4CzgpJ -> L7b
            if (r12 != r0) goto L7b
            goto L9d
        L64:
            V4.O0DWnU r7 = r11.zzzipaad
            V4.UjGBKKw r7 = r7.eszJ2B0a
            java.lang.String r1 = r1.aXYSYCVY()
            java.lang.String r12 = r12.getMessage()
            if (r12 != 0) goto L74
            java.lang.String r12 = ""
        L74:
            java.lang.String r8 = "check_error"
            r7.zDWsfFRp(r1, r8, r12)
            goto L7b
        L7a:
            throw r12
        L7b:
            r11.zzzipaaa = r6
            r11.zzzipaab = r2
            r11.zzzipaac = r4
            java.lang.Object r12 = kotlinx.coroutines.DfHk7.eszJ2B0a(r11)
            if (r12 != r0) goto L88
            goto L9d
        L88:
            r1 = r6
        L89:
            V4.O0DWnU r12 = r11.zzzipaad
            long r6 = r12.ivfTYNl
            r8 = 0
            int r12 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r12 <= 0) goto L17
            r11.zzzipaaa = r1
            r11.zzzipaac = r3
            java.lang.Object r12 = kotlinx.coroutines.VX4rr.aXYSYCVY(r6, r11)
            if (r12 != r0) goto L17
        L9d:
            return r0
        L9e:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: V4.UvR31Td.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
