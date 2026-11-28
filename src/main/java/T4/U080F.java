package T4;

import android.content.Context;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class U080F extends SuspendLambda implements Function2 {
    public U4.SFMiYa zzzipaaa;
    public Context zzzipaab;
    public Object zzzipaac;
    public U4.SFMiYa zzzipaad;
    public int zzzipaae;
    public final /* synthetic */ S5.MY3jR zzzipaaf;
    public final /* synthetic */ Context zzzipaag;
    public final /* synthetic */ String zzzipaah;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U080F(S5.MY3jR mY3jR, Context context, String str, Continuation continuation) {
        super(2, continuation);
        this.zzzipaaf = mY3jR;
        this.zzzipaag = context;
        this.zzzipaah = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new U080F(this.zzzipaaf, this.zzzipaag, this.zzzipaah, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((U080F) create((QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x007f A[PHI: r1 r3 r4 r5
  0x007f: PHI (r1v4 U4.SFMiYa) = (r1v2 U4.SFMiYa), (r1v5 U4.SFMiYa) binds: [B:22:0x00d8, B:14:0x0072] A[DONT_GENERATE, DONT_INLINE]
  0x007f: PHI (r3v7 java.lang.String) = (r3v4 java.lang.String), (r3v10 java.lang.String) binds: [B:22:0x00d8, B:14:0x0072] A[DONT_GENERATE, DONT_INLINE]
  0x007f: PHI (r4v3 android.content.Context) = (r4v1 android.content.Context), (r4v5 android.content.Context) binds: [B:22:0x00d8, B:14:0x0072] A[DONT_GENERATE, DONT_INLINE]
  0x007f: PHI (r5v4 U4.SFMiYa) = (r5v2 U4.SFMiYa), (r5v8 U4.SFMiYa) binds: [B:22:0x00d8, B:14:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:30:0x0104 A[PHI: r1 r3 r4
  0x0104: PHI (r1v6 U4.SFMiYa) = (r1v4 U4.SFMiYa), (r1v8 U4.SFMiYa) binds: [B:28:0x0100, B:13:0x0065] A[DONT_GENERATE, DONT_INLINE]
  0x0104: PHI (r3v11 android.content.Context) = (r3v8 android.content.Context), (r3v12 android.content.Context) binds: [B:28:0x0100, B:13:0x0065] A[DONT_GENERATE, DONT_INLINE]
  0x0104: PHI (r4v6 U4.SFMiYa) = (r4v4 U4.SFMiYa), (r4v7 U4.SFMiYa) binds: [B:28:0x0100, B:13:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x0121 A[PHI: r1 r3 r4
  0x0121: PHI (r1v9 U4.SFMiYa) = (r1v6 U4.SFMiYa), (r1v11 U4.SFMiYa) binds: [B:31:0x011d, B:12:0x0058] A[DONT_GENERATE, DONT_INLINE]
  0x0121: PHI (r3v13 android.content.Context) = (r3v11 android.content.Context), (r3v14 android.content.Context) binds: [B:31:0x011d, B:12:0x0058] A[DONT_GENERATE, DONT_INLINE]
  0x0121: PHI (r4v8 U4.SFMiYa) = (r4v6 U4.SFMiYa), (r4v9 U4.SFMiYa) binds: [B:31:0x011d, B:12:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x013e A[PHI: r1 r3 r4
  0x013e: PHI (r1v12 U4.SFMiYa) = (r1v9 U4.SFMiYa), (r1v14 U4.SFMiYa) binds: [B:34:0x013a, B:11:0x004b] A[DONT_GENERATE, DONT_INLINE]
  0x013e: PHI (r3v15 android.content.Context) = (r3v13 android.content.Context), (r3v16 android.content.Context) binds: [B:34:0x013a, B:11:0x004b] A[DONT_GENERATE, DONT_INLINE]
  0x013e: PHI (r4v10 U4.SFMiYa) = (r4v8 U4.SFMiYa), (r4v11 U4.SFMiYa) binds: [B:34:0x013a, B:11:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x015b A[PHI: r1 r3 r4
  0x015b: PHI (r1v15 U4.SFMiYa) = (r1v12 U4.SFMiYa), (r1v17 U4.SFMiYa) binds: [B:37:0x0157, B:10:0x003e] A[DONT_GENERATE, DONT_INLINE]
  0x015b: PHI (r3v17 android.content.Context) = (r3v15 android.content.Context), (r3v18 android.content.Context) binds: [B:37:0x0157, B:10:0x003e] A[DONT_GENERATE, DONT_INLINE]
  0x015b: PHI (r4v12 U4.SFMiYa) = (r4v10 U4.SFMiYa), (r4v13 U4.SFMiYa) binds: [B:37:0x0157, B:10:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:42:0x0178 A[PHI: r1 r3 r4
  0x0178: PHI (r1v18 U4.SFMiYa) = (r1v15 U4.SFMiYa), (r1v20 U4.SFMiYa) binds: [B:40:0x0174, B:9:0x0031] A[DONT_GENERATE, DONT_INLINE]
  0x0178: PHI (r3v19 android.content.Context) = (r3v17 android.content.Context), (r3v20 android.content.Context) binds: [B:40:0x0174, B:9:0x0031] A[DONT_GENERATE, DONT_INLINE]
  0x0178: PHI (r4v14 U4.SFMiYa) = (r4v12 U4.SFMiYa), (r4v15 U4.SFMiYa) binds: [B:40:0x0174, B:9:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:45:0x0195 A[PHI: r1 r3 r4
  0x0195: PHI (r1v21 U4.SFMiYa) = (r1v18 U4.SFMiYa), (r1v23 U4.SFMiYa) binds: [B:43:0x0192, B:8:0x0024] A[DONT_GENERATE, DONT_INLINE]
  0x0195: PHI (r3v21 android.content.Context) = (r3v19 android.content.Context), (r3v22 android.content.Context) binds: [B:43:0x0192, B:8:0x0024] A[DONT_GENERATE, DONT_INLINE]
  0x0195: PHI (r4v16 U4.SFMiYa) = (r4v14 U4.SFMiYa), (r4v17 U4.SFMiYa) binds: [B:43:0x0192, B:8:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x01b2 A[PHI: r1 r3 r4
  0x01b2: PHI (r1v24 U4.SFMiYa) = (r1v21 U4.SFMiYa), (r1v30 U4.SFMiYa) binds: [B:46:0x01af, B:7:0x0017] A[DONT_GENERATE, DONT_INLINE]
  0x01b2: PHI (r3v23 android.content.Context) = (r3v21 android.content.Context), (r3v24 android.content.Context) binds: [B:46:0x01af, B:7:0x0017] A[DONT_GENERATE, DONT_INLINE]
  0x01b2: PHI (r4v18 U4.SFMiYa) = (r4v16 U4.SFMiYa), (r4v21 U4.SFMiYa) binds: [B:46:0x01af, B:7:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:51:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:55:0x01e6  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x01e8, code lost:
    
        if (r8 == r0) goto L57;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            Method dump skipped, instruction units count: 520
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: T4.U080F.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
