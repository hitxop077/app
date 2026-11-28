package p043ba;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR extends SuspendLambda implements Function2 {
    public final /* synthetic */ Rule g7XfShe;
    public int ihueSqAL;
    public Ref.ObjectRef jy5Wq;
    public int qrcgs;
    public StringBuffer xqdx76rP;
    public Object yDLVZ;
    public ArrayList zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MY3jR(Rule rule, Continuation continuation) {
        super(2, continuation);
        this.g7XfShe = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MY3jR(this.g7XfShe, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new MY3jR(this.g7XfShe, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:45:0x0100 A[Catch: Exception -> 0x0021, PHI: r3 r6 r9 r10 r11 r12
  0x0100: PHI (r3v11 int) = (r3v10 int), (r3v23 int) binds: [B:43:0x00fd, B:17:0x003b] A[DONT_GENERATE, DONT_INLINE]
  0x0100: PHI (r6v8 java.lang.StringBuffer) = (r6v7 java.lang.StringBuffer), (r6v20 java.lang.StringBuffer) binds: [B:43:0x00fd, B:17:0x003b] A[DONT_GENERATE, DONT_INLINE]
  0x0100: PHI (r9v10 java.util.ArrayList) = (r9v9 java.util.ArrayList), (r9v20 java.util.ArrayList) binds: [B:43:0x00fd, B:17:0x003b] A[DONT_GENERATE, DONT_INLINE]
  0x0100: PHI (r10v6 kotlin.jvm.internal.Ref$ObjectRef) = (r10v5 kotlin.jvm.internal.Ref$ObjectRef), (r10v11 kotlin.jvm.internal.Ref$ObjectRef) binds: [B:43:0x00fd, B:17:0x003b] A[DONT_GENERATE, DONT_INLINE]
  0x0100: PHI (r11v5 java.io.BufferedReader) = (r11v4 java.io.BufferedReader), (r11v8 java.io.BufferedReader) binds: [B:43:0x00fd, B:17:0x003b] A[DONT_GENERATE, DONT_INLINE]
  0x0100: PHI (r12v3 java.lang.Object) = (r12v2 java.lang.Object), (r12v9 java.lang.Object) binds: [B:43:0x00fd, B:17:0x003b] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0021, blocks: (B:9:0x001c, B:52:0x0135, B:54:0x013b, B:68:0x0173, B:71:0x017a, B:72:0x018c, B:74:0x01a8, B:79:0x01b2, B:55:0x0146, B:57:0x014d, B:59:0x0156, B:62:0x015d, B:64:0x0168, B:16:0x0038, B:45:0x0100, B:47:0x0107, B:42:0x00e4, B:48:0x0117, B:19:0x004b, B:41:0x00c8, B:22:0x0054, B:37:0x00ab, B:25:0x005e, B:27:0x0064, B:33:0x0086), top: B:84:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0107 A[Catch: Exception -> 0x0021, TryCatch #0 {Exception -> 0x0021, blocks: (B:9:0x001c, B:52:0x0135, B:54:0x013b, B:68:0x0173, B:71:0x017a, B:72:0x018c, B:74:0x01a8, B:79:0x01b2, B:55:0x0146, B:57:0x014d, B:59:0x0156, B:62:0x015d, B:64:0x0168, B:16:0x0038, B:45:0x0100, B:47:0x0107, B:42:0x00e4, B:48:0x0117, B:19:0x004b, B:41:0x00c8, B:22:0x0054, B:37:0x00ab, B:25:0x005e, B:27:0x0064, B:33:0x0086), top: B:84:0x000e }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v2, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00fd -> B:45:0x0100). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 530
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p043ba.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
