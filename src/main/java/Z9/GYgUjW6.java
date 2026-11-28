package Z9;

import android.content.Context;
import android.os.Bundle;
import android.provider.Settings;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class GYgUjW6 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Context ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GYgUjW6(Context context, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GYgUjW6(this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new GYgUjW6(this.ihueSqAL, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            Bundle bundle = new Bundle();
            bundle.putInt(XcQi3GR2.aXYSYCVY, XcQi3GR2.eszJ2B0a());
            Bundle bundleCall = this.ihueSqAL.getContentResolver().call(Settings.Secure.CONTENT_URI, XcQi3GR2.eszJ2B0a, "android_id", bundle);
            if (bundleCall != null) {
                return bundleCall.getString(XcQi3GR2.eLbhX59K);
            }
            return null;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }
}
