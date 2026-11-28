package net.one97.paytm.nativesdk.paymethods.factory;

import android.content.Context;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import giothpj5.MY3jR;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import net.one97.paytm.nativesdk.paymethods.viewmodel.TranscationViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\f\u001a\u00028\u0000\"\b\b\u0000\u0010\t*\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/factory/TranscationViewModelFactory;", "Landroidx/lifecycle/KpPYc30$RFQ3AA8;", "Landroid/content/Context;", "context", "", "response", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "Landroidx/lifecycle/Q5YIo;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/Q5YIo;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Ljava/lang/String;", "getResponse", "()Ljava/lang/String;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TranscationViewModelFactory implements KpPYc30.RFQ3AA8 {
    public static final int $stable = 8;
    private final Context context;
    private final String response;

    public TranscationViewModelFactory(Context context, String response) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(response, "response");
        this.context = context;
        this.response = response;
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public /* bridge */ /* synthetic */ Q5YIo create(Class cls, MY3jR mY3jR) {
        return super.create(cls, mY3jR);
    }

    public final Context getContext() {
        return this.context;
    }

    public final String getResponse() {
        return this.response;
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public /* bridge */ /* synthetic */ Q5YIo create(KClass kClass, MY3jR mY3jR) {
        return super.create(kClass, mY3jR);
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public <T extends Q5YIo> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(TranscationViewModel.class)) {
            return new TranscationViewModel(this.response);
        }
        throw new RuntimeException("View Model Not Defined");
    }
}
