package p585t5;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.QLaNltKD;
import p349lb.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AliKj1I extends SuspendLambda implements Function2 {
    public MY3jR zzzipaaa;
    public Context zzzipaab;
    public CJRCommonNetworkCall.VerticalId zzzipaac;
    public Object zzzipaad;
    public Object zzzipaae;
    public Serializable zzzipaaf;
    public boolean zzzipaag;
    public int zzzipaah;
    public int zzzipaai;
    public final /* synthetic */ boolean zzzipaaj;
    public final /* synthetic */ Context zzzipaak;
    public final /* synthetic */ CJRCommonNetworkCall.VerticalId zzzipaal;
    public final /* synthetic */ int zzzipaam;
    public final /* synthetic */ Ref.LongRef zzzipaan;
    public final /* synthetic */ RFQ3AA8.MY3jR zzzipaao;
    public final /* synthetic */ Ref.ObjectRef zzzipaap;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AliKj1I(boolean z10, Context context, CJRCommonNetworkCall.VerticalId verticalId, int i10, Ref.LongRef longRef, RFQ3AA8.MY3jR mY3jR, Ref.ObjectRef objectRef, Continuation continuation) {
        super(2, continuation);
        this.zzzipaaj = z10;
        this.zzzipaak = context;
        this.zzzipaal = verticalId;
        this.zzzipaam = i10;
        this.zzzipaan = longRef;
        this.zzzipaao = mY3jR;
        this.zzzipaap = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AliKj1I(this.zzzipaaj, this.zzzipaak, this.zzzipaal, this.zzzipaam, this.zzzipaan, this.zzzipaao, this.zzzipaap, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AliKj1I) create((QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0279 A[Catch: all -> 0x0069, TRY_ENTER, TryCatch #7 {all -> 0x0069, blocks: (B:13:0x0037, B:112:0x02a3, B:18:0x0064, B:100:0x026b, B:103:0x0279, B:104:0x027d, B:106:0x0283, B:108:0x0289, B:109:0x028d, B:25:0x0081, B:73:0x01e6, B:76:0x01f2, B:80:0x01ff, B:82:0x0210, B:84:0x0214, B:86:0x0239, B:88:0x0240), top: B:125:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:106:0x0283 A[Catch: all -> 0x0069, TryCatch #7 {all -> 0x0069, blocks: (B:13:0x0037, B:112:0x02a3, B:18:0x0064, B:100:0x026b, B:103:0x0279, B:104:0x027d, B:106:0x0283, B:108:0x0289, B:109:0x028d, B:25:0x0081, B:73:0x01e6, B:76:0x01f2, B:80:0x01ff, B:82:0x0210, B:84:0x0214, B:86:0x0239, B:88:0x0240), top: B:125:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0289 A[Catch: all -> 0x0069, TryCatch #7 {all -> 0x0069, blocks: (B:13:0x0037, B:112:0x02a3, B:18:0x0064, B:100:0x026b, B:103:0x0279, B:104:0x027d, B:106:0x0283, B:108:0x0289, B:109:0x028d, B:25:0x0081, B:73:0x01e6, B:76:0x01f2, B:80:0x01ff, B:82:0x0210, B:84:0x0214, B:86:0x0239, B:88:0x0240), top: B:125:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:111:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:126:0x014a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x01f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x003a A[PHI: r0 r3 r5 r6 r7 r8
  0x003a: PHI (r0v4 'e' java.lang.Exception) = (r0v3 'e' java.lang.Exception), (r0v3 'e' java.lang.Exception), (r0v57 'e' java.lang.Exception) binds: [B:105:0x0281, B:110:0x02a0, B:13:0x0037] A[DONT_GENERATE, DONT_INLINE]
  0x003a: PHI (r3v2 java.lang.Object) = (r3v1 java.lang.Object), (r3v1 java.lang.Object), (r3v32 java.lang.Object) binds: [B:105:0x0281, B:110:0x02a0, B:13:0x0037] A[DONT_GENERATE, DONT_INLINE]
  0x003a: PHI (r5v1 t5.RFQ3AA8$MY3jR) = (r5v0 t5.RFQ3AA8$MY3jR), (r5v0 t5.RFQ3AA8$MY3jR), (r5v24 t5.RFQ3AA8$MY3jR) binds: [B:105:0x0281, B:110:0x02a0, B:13:0x0037] A[DONT_GENERATE, DONT_INLINE]
  0x003a: PHI (r6v1 com.paytm.network.CJRCommonNetworkCall$VerticalId) = 
  (r6v0 com.paytm.network.CJRCommonNetworkCall$VerticalId)
  (r6v0 com.paytm.network.CJRCommonNetworkCall$VerticalId)
  (r6v21 com.paytm.network.CJRCommonNetworkCall$VerticalId)
 binds: [B:105:0x0281, B:110:0x02a0, B:13:0x0037] A[DONT_GENERATE, DONT_INLINE]
  0x003a: PHI (r7v1 android.content.Context) = (r7v0 android.content.Context), (r7v0 android.content.Context), (r7v22 android.content.Context) binds: [B:105:0x0281, B:110:0x02a0, B:13:0x0037] A[DONT_GENERATE, DONT_INLINE]
  0x003a: PHI (r8v2 lb.MY3jR) = (r8v0 lb.MY3jR), (r8v0 lb.MY3jR), (r8v22 lb.MY3jR) binds: [B:105:0x0281, B:110:0x02a0, B:13:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x0112  */
    /* JADX WARN: Code duplicated, block: B:49:0x013f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0150 A[Catch: all -> 0x0197, Exception -> 0x019a, TryCatch #2 {Exception -> 0x019a, blocks: (B:52:0x014a, B:54:0x0150, B:55:0x0154, B:57:0x015e, B:58:0x0162, B:61:0x016d, B:69:0x019d), top: B:126:0x014a }] */
    /* JADX WARN: Code duplicated, block: B:57:0x015e A[Catch: all -> 0x0197, Exception -> 0x019a, TryCatch #2 {Exception -> 0x019a, blocks: (B:52:0x014a, B:54:0x0150, B:55:0x0154, B:57:0x015e, B:58:0x0162, B:61:0x016d, B:69:0x019d), top: B:126:0x014a }] */
    /* JADX WARN: Code duplicated, block: B:60:0x016c  */
    /* JADX WARN: Code duplicated, block: B:61:0x016d A[Catch: all -> 0x0197, Exception -> 0x019a, TryCatch #2 {Exception -> 0x019a, blocks: (B:52:0x014a, B:54:0x0150, B:55:0x0154, B:57:0x015e, B:58:0x0162, B:61:0x016d, B:69:0x019d), top: B:126:0x014a }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0192  */
    /* JADX WARN: Code duplicated, block: B:64:0x0194  */
    /* JADX WARN: Code duplicated, block: B:69:0x019d A[Catch: all -> 0x0197, Exception -> 0x019a, TRY_LEAVE, TryCatch #2 {Exception -> 0x019a, blocks: (B:52:0x014a, B:54:0x0150, B:55:0x0154, B:57:0x015e, B:58:0x0162, B:61:0x016d, B:69:0x019d), top: B:126:0x014a }] */
    /* JADX WARN: Code duplicated, block: B:72:0x01de  */
    /* JADX WARN: Code duplicated, block: B:82:0x0210 A[Catch: all -> 0x0069, Exception -> 0x01f7, TRY_ENTER, TRY_LEAVE, TryCatch #6 {Exception -> 0x01f7, blocks: (B:76:0x01f2, B:82:0x0210), top: B:132:0x01f2 }] */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x02c0, code lost:
    
        if (kotlinx.coroutines.HicDZW.dUI84(r0, r9, r20) == r2) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x010e, code lost:
    
        if (kotlinx.coroutines.HicDZW.dUI84(r0, r3, r20) == r2) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0253, code lost:
    
        if (kotlinx.coroutines.HicDZW.dUI84(r0, r13, r20) == r2) goto L114;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 742
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p585t5.AliKj1I.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
