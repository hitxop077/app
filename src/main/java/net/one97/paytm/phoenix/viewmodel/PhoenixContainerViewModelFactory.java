package net.one97.paytm.phoenix.viewmodel;

import android.os.Bundle;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import net.one97.paytm.phoenix.util.ContainerType;
import net.one97.paytm.phoenix.util.YcaGN;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\f\u001a\u00028\u0000\"\b\b\u0000\u0010\t*\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0012"}, d2 = {"Lnet/one97/paytm/phoenix/viewmodel/PhoenixContainerViewModelFactory;", "Landroidx/lifecycle/KpPYc30$RFQ3AA8;", "Landroid/os/Bundle;", ScanNPayPaymentsConstants.KEY_BUNDLE, "Lnet/one97/paytm/phoenix/util/ContainerType;", "containerType", "<init>", "(Landroid/os/Bundle;Lnet/one97/paytm/phoenix/util/ContainerType;)V", "Landroidx/lifecycle/Q5YIo;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/Q5YIo;", "Landroid/os/Bundle;", "getBundle", "()Landroid/os/Bundle;", "Lnet/one97/paytm/phoenix/util/ContainerType;", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoenixContainerViewModelFactory implements KpPYc30.RFQ3AA8 {
    public static final int $stable = 8;
    private final Bundle bundle;
    private final ContainerType containerType;

    public PhoenixContainerViewModelFactory(Bundle bundle, ContainerType containerType) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(containerType, "containerType");
        this.bundle = bundle;
        this.containerType = containerType;
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public /* bridge */ /* synthetic */ Q5YIo create(Class cls, giothpj5.MY3jR mY3jR) {
        return super.create(cls, mY3jR);
    }

    public final Bundle getBundle() {
        return this.bundle;
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public /* bridge */ /* synthetic */ Q5YIo create(KClass kClass, giothpj5.MY3jR mY3jR) {
        return super.create(kClass, mY3jR);
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public <T extends Q5YIo> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(PhoenixViewModel.class)) {
            YcaGN.eszJ2B0a.eszJ2B0a("PhoenixContainerViewModelFactory", "created new instance of PhoenixViewModel");
            return new PhoenixViewModel(new Yi.O5Z56VT6(this.bundle, this.containerType));
        }
        throw new IllegalArgumentException("Unable to construct viewmodel");
    }
}
