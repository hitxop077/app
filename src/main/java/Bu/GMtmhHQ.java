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
public final class GMtmhHQ extends SuspendLambda implements Function2 {
    public /* synthetic */ Object ihueSqAL;

    public GMtmhHQ(Continuation continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        GMtmhHQ gMtmhHQ = new GMtmhHQ(continuation);
        gMtmhHQ.ihueSqAL = obj;
        return gMtmhHQ;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        GMtmhHQ gMtmhHQ = new GMtmhHQ((Continuation) obj2);
        gMtmhHQ.ihueSqAL = (kotlinx.coroutines.QLaNltKD) obj;
        return gMtmhHQ.invokeSuspend(Unit.INSTANCE);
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
