package u7rjw8k1;

import androidx.navigation.NavControllerViewModel;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class QChIE25g {
    public static final androidx.lifecycle.KpPYc30.RFQ3AA8 eszJ2B0a;

    static {
        giothpj5.RFQ3AA8 rfq3aa8 = new giothpj5.RFQ3AA8();
        rfq3aa8.eszJ2B0a(Reflection.getOrCreateKotlinClass(NavControllerViewModel.class), new Function1() { // from class: u7rjw8k1.UjGBKKw
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QChIE25g.aXYSYCVY((giothpj5.MY3jR) obj);
            }
        });
        eszJ2B0a = rfq3aa8.aXYSYCVY();
    }

    public static final NavControllerViewModel aXYSYCVY(giothpj5.MY3jR initializer) {
        Intrinsics.checkNotNullParameter(initializer, "$this$initializer");
        return new NavControllerViewModel();
    }
}
