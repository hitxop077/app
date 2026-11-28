package p341l3;

import android.view.LayoutInflater;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class LNd998w {
    public static final Lazy aXYSYCVY(final AppCompatActivity appCompatActivity, final Function1 bindingInflater) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "<this>");
        Intrinsics.checkNotNullParameter(bindingInflater, "bindingInflater");
        return LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0() { // from class: l3.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LNd998w.zDWsfFRp(bindingInflater, appCompatActivity);
            }
        });
    }

    public static final AAnYcst eLbhX59K(Fragment fragment, Function1 viewBindingFactory) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(viewBindingFactory, "viewBindingFactory");
        return new AAnYcst(fragment, viewBindingFactory);
    }

    public static final MY3jR zDWsfFRp(Function1 function1, AppCompatActivity appCompatActivity) {
        LayoutInflater layoutInflater = appCompatActivity.getLayoutInflater();
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "getLayoutInflater(...)");
        return (MY3jR) function1.invoke(layoutInflater);
    }
}
