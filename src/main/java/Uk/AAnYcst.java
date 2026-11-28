package Uk;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();
    public static final KpPYc30.RFQ3AA8 aXYSYCVY = new MY3jR();
    public static final int eLbhX59K = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements KpPYc30.RFQ3AA8 {
        @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
        public Q5YIo create(Class modelClass, giothpj5.MY3jR extras) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(extras, "extras");
            Object objEszJ2B0a = extras.eszJ2B0a(KpPYc30.MY3jR.APPLICATION_KEY);
            if (objEszJ2B0a == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Uk.MY3jR mY3jR = Uk.MY3jR.eszJ2B0a;
            Context applicationContext = ((Application) objEszJ2B0a).getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            return new PostPaymentViewModel(mY3jR.aXYSYCVY(applicationContext));
        }
    }

    public final KpPYc30.RFQ3AA8 eszJ2B0a() {
        return aXYSYCVY;
    }
}
