package M8;

import android.content.Context;
import com.paytmbank.ppssdk.fileDownload.BankPPSFileDownloadUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class JH85XRg6 extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f320b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JH85XRg6(Context context, String str, Continuation continuation) {
        super(2, continuation);
        this.f319a = context;
        this.f320b = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new JH85XRg6(this.f319a, this.f320b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new JH85XRg6(this.f319a, this.f320b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        BankPPSFileDownloadUtils bankPPSFileDownloadUtils = BankPPSFileDownloadUtils.INSTANCE;
        Context context = this.f319a;
        Intrinsics.checkNotNull(context);
        bankPPSFileDownloadUtils.deleteFile(context, this.f320b);
        return Unit.INSTANCE;
    }
}
