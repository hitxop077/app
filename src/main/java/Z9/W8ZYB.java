package Z9;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class W8ZYB extends SuspendLambda implements Function2 {
    public List ihueSqAL;
    public int jy5Wq;
    public final /* synthetic */ Context qrcgs;
    public final /* synthetic */ Rule xqdx76rP;
    public ApplicationInfo yDLVZ;
    public ArrayList zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W8ZYB(Rule rule, Context context, Continuation continuation) {
        super(2, continuation);
        this.xqdx76rP = rule;
        this.qrcgs = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new W8ZYB(this.xqdx76rP, this.qrcgs, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new W8ZYB(this.xqdx76rP, this.qrcgs, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x010c  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x010e, code lost:
    
        if (r2 == r1) goto L39;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Z9.W8ZYB.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
