package net.one97.paytm.nativesdk.transactionsummary;

import android.app.Application;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import net.one97.paytm.nativesdk.linkPayments.LinkPostViewModel;
import net.one97.paytm.nativesdk.linkPayments.viewmodel.EnterAmountViewModel;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\f\u001a\u00028\u0000\"\b\b\u0000\u0010\t*\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f¨\u0006\u0010"}, d2 = {"Lnet/one97/paytm/nativesdk/transactionsummary/ViewModelFactory;", "Landroidx/lifecycle/KpPYc30$RFQ3AA8;", "Landroid/app/Application;", "context", "Lnet/one97/paytm/nativesdk/paymethods/datasource/NativeSDKRepository;", "repository", "<init>", "(Landroid/app/Application;Lnet/one97/paytm/nativesdk/paymethods/datasource/NativeSDKRepository;)V", "Landroidx/lifecycle/Q5YIo;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/Q5YIo;", "Landroid/app/Application;", "Lnet/one97/paytm/nativesdk/paymethods/datasource/NativeSDKRepository;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ViewModelFactory implements KpPYc30.RFQ3AA8 {
    public static final int $stable = 8;
    private final Application context;
    private final NativeSDKRepository repository;

    public ViewModelFactory(Application context, NativeSDKRepository repository) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.context = context;
        this.repository = repository;
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public /* bridge */ /* synthetic */ Q5YIo create(Class cls, giothpj5.MY3jR mY3jR) {
        return super.create(cls, mY3jR);
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public /* bridge */ /* synthetic */ Q5YIo create(KClass kClass, giothpj5.MY3jR mY3jR) {
        return super.create(kClass, mY3jR);
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public <T extends Q5YIo> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(TxnSummaryVM.class)) {
            return new TxnSummaryVM(this.context, this.repository);
        }
        if (modelClass.isAssignableFrom(EnterAmountViewModel.class)) {
            return new EnterAmountViewModel(this.context, this.repository);
        }
        if (modelClass.isAssignableFrom(LinkPostViewModel.class)) {
            return new LinkPostViewModel(this.context);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
