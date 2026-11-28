package dagger.hilt.android.lifecycle;

import androidx.lifecycle.Q5YIo;
import dagger.hilt.android.internal.lifecycle.HiltViewModelFactory;
import giothpj5.LNd998w;
import giothpj5.MY3jR;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0005\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000*\u00020\u00072\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"VMF", "Lgiothpj5/MY3jR;", "Lkotlin/Function1;", "Landroidx/lifecycle/Q5YIo;", "callback", "withCreationCallback", "(Lgiothpj5/MY3jR;Lkotlin/jvm/functions/Function1;)Lgiothpj5/MY3jR;", "Lgiothpj5/LNd998w;", "addCreationCallback", "(Lgiothpj5/LNd998w;Lkotlin/jvm/functions/Function1;)Lgiothpj5/MY3jR;", "hilt-android_main_java_dagger_hilt_android_lifecycle-hilt_view_model_extensions_internal_kt"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HiltViewModelExtensions {
    public static final <VMF> MY3jR addCreationCallback(LNd998w lNd998w, final Function1<? super VMF, ? extends Q5YIo> callback) {
        Intrinsics.checkNotNullParameter(lNd998w, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        MY3jR.RFQ3AA8 CREATION_CALLBACK_KEY = HiltViewModelFactory.CREATION_CALLBACK_KEY;
        Intrinsics.checkNotNullExpressionValue(CREATION_CALLBACK_KEY, "CREATION_CALLBACK_KEY");
        lNd998w.eLbhX59K(CREATION_CALLBACK_KEY, new Function1<Object, Q5YIo>() { // from class: dagger.hilt.android.lifecycle.HiltViewModelExtensions$addCreationCallback$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function1
            public final Q5YIo invoke(Object obj) {
                return callback.invoke((VMF) obj);
            }
        });
        return lNd998w;
    }

    public static final <VMF> MY3jR withCreationCallback(MY3jR mY3jR, Function1<? super VMF, ? extends Q5YIo> callback) {
        Intrinsics.checkNotNullParameter(mY3jR, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return addCreationCallback(new LNd998w(mY3jR), callback);
    }
}
