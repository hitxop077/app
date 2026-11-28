package net.one97.paytm.nativesdk.instruments.giftVoucher;

import android.app.Application;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import giothpj5.MY3jR;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import net.one97.paytm.nativesdk.common.model.PaymentModes;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\f\u001a\u00028\u0000\"\b\b\u0000\u0010\t*\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/giftVoucher/GiftVoucherViewModelFactory;", "Landroidx/lifecycle/KpPYc30$RFQ3AA8;", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "paymentModes", "Landroid/app/Application;", "context", "<init>", "(Lnet/one97/paytm/nativesdk/common/model/PaymentModes;Landroid/app/Application;)V", "Landroidx/lifecycle/Q5YIo;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/Q5YIo;", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "getPaymentModes", "()Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "Landroid/app/Application;", "getContext", "()Landroid/app/Application;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GiftVoucherViewModelFactory implements KpPYc30.RFQ3AA8 {
    public static final int $stable = 8;
    private final Application context;
    private final PaymentModes paymentModes;

    public GiftVoucherViewModelFactory(PaymentModes paymentModes, Application context) {
        Intrinsics.checkNotNullParameter(paymentModes, "paymentModes");
        Intrinsics.checkNotNullParameter(context, "context");
        this.paymentModes = paymentModes;
        this.context = context;
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public /* bridge */ /* synthetic */ Q5YIo create(Class cls, MY3jR mY3jR) {
        return super.create(cls, mY3jR);
    }

    public final Application getContext() {
        return this.context;
    }

    public final PaymentModes getPaymentModes() {
        return this.paymentModes;
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public /* bridge */ /* synthetic */ Q5YIo create(KClass kClass, MY3jR mY3jR) {
        return super.create(kClass, mY3jR);
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public <T extends Q5YIo> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(GiftVoucherViewModel.class)) {
            return new GiftVoucherViewModel(this.paymentModes, this.context);
        }
        throw new RuntimeException("View Model Not Defined");
    }
}
