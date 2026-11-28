package p444of;

import android.content.Context;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.model.transaction.SourcePayment;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class XbU7b {
    public final Context eszJ2B0a;

    public XbU7b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
    }

    public final Object eszJ2B0a(List instruments, PaymentBaseClass paymentBaseClass, SourcePayment sourcePayment, boolean z10) {
        Intrinsics.checkNotNullParameter(instruments, "instruments");
        Intrinsics.checkNotNullParameter(paymentBaseClass, "paymentBaseClass");
        try {
            return Result.m429constructorimpl(p078cf.XbU7b.eszJ2B0a.oZ7qYn(this.eszJ2B0a, instruments, paymentBaseClass, sourcePayment, z10));
        } catch (Exception e10) {
            Result.Companion companion = Result.INSTANCE;
            return Result.m429constructorimpl(ResultKt.createFailure(e10));
        }
    }
}
