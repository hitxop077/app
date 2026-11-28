package p556s6;

import android.app.Application;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import com.paytm.paymentsettings.common.data.MY3jR;
import com.paytm.paymentsettings.merchantSubscriptions.viewmodel.ActiveSubscriptionViewModel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst implements KpPYc30.RFQ3AA8 {
    public final MY3jR aXYSYCVY;
    public final Application eLbhX59K;
    public final String zDWsfFRp;

    public AAnYcst(MY3jR repository, Application application, String str) {
        Intrinsics.checkParameterIsNotNull(repository, "repository");
        Intrinsics.checkParameterIsNotNull(application, "application");
        this.aXYSYCVY = repository;
        this.eLbhX59K = application;
        this.zDWsfFRp = str;
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public Q5YIo create(Class modelClass) {
        Intrinsics.checkParameterIsNotNull(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(ActiveSubscriptionViewModel.class)) {
            return new ActiveSubscriptionViewModel(this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
