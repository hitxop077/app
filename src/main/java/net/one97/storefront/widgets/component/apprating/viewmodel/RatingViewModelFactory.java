package net.one97.storefront.widgets.component.apprating.viewmodel;

import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import giothpj5.MY3jR;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lnet/one97/storefront/widgets/component/apprating/viewmodel/RatingViewModelFactory;", "Landroidx/lifecycle/KpPYc30$RFQ3AA8;", "<init>", "()V", "Landroidx/lifecycle/Q5YIo;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/Q5YIo;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RatingViewModelFactory implements KpPYc30.RFQ3AA8 {
    public static final int $stable = 0;

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public /* bridge */ /* synthetic */ Q5YIo create(Class cls, MY3jR mY3jR) {
        return super.create(cls, mY3jR);
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public /* bridge */ /* synthetic */ Q5YIo create(KClass kClass, MY3jR mY3jR) {
        return super.create(kClass, mY3jR);
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public <T extends Q5YIo> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(RatingViewModel.class)) {
            return new RatingViewModel();
        }
        throw new IllegalArgumentException("Invalid argument to create viewmodel");
    }
}
