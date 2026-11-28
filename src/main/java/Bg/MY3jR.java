package Bg;

import android.app.Application;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.oauth.viewmodel.OAuthViewModel;
import net.one97.paytm.oauth.viewmodel.SignUpBottomViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class MY3jR implements KpPYc30.RFQ3AA8 {
    public final Application aXYSYCVY;
    public final String[] eLbhX59K;

    public MY3jR(Application application, String... params) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(params, "params");
        this.aXYSYCVY = application;
        this.eLbhX59K = params;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public Q5YIo create(Class modelClass, giothpj5.MY3jR extras) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        if (modelClass.isAssignableFrom(SignUpBottomViewModel.class)) {
            return new SignUpBottomViewModel(this.aXYSYCVY);
        }
        return modelClass.isAssignableFrom(OAuthViewModel.class) ? new OAuthViewModel(this.aXYSYCVY) : (Q5YIo) modelClass;
    }
}
