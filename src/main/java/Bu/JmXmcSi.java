package Bu;

import V9.CuakH3s9;
import com.aa.util.encryption.AESHelper;
import java.security.KeyFactory;
import java.util.ArrayList;
import javax.crypto.Cipher;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class JmXmcSi extends SuspendLambda implements Function2 {
    public /* synthetic */ Object ihueSqAL;

    public JmXmcSi(Continuation continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        JmXmcSi jmXmcSi = new JmXmcSi(continuation);
        jmXmcSi.ihueSqAL = obj;
        return jmXmcSi;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        JmXmcSi jmXmcSi = new JmXmcSi((Continuation) obj2);
        jmXmcSi.ihueSqAL = (kotlinx.coroutines.QLaNltKD) obj;
        return jmXmcSi.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            Result.Companion companion = Result.INSTANCE;
            Cipher.getInstance(AESHelper.AES_GCM_ALGORITHM);
            Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");
            KeyFactory.getInstance("RSA");
            ArrayList arrayList = CuakH3s9.eLbhX59K;
            Result.m429constructorimpl(CuakH3s9.class);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        return Unit.INSTANCE;
    }
}
