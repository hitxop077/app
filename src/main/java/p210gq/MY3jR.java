package p210gq;

import android.app.Application;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.v2.features.merchantvoucher.AAnYcst;
import net.one97.paytm.vipcashback.viewmodel.MerchantMyOfferViewModel;
import net.one97.paytm.vipcashback.viewmodel.MyVoucherDetailsViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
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
        if (!modelClass.isAssignableFrom(MyVoucherDetailsViewModel.class)) {
            return modelClass.isAssignableFrom(MerchantMyOfferViewModel.class) ? new MerchantMyOfferViewModel(new AAnYcst()) : (Q5YIo) modelClass;
        }
        Application application = this.aXYSYCVY;
        String str = this.eLbhX59K[0];
        Intrinsics.checkNotNull(str);
        String str2 = this.eLbhX59K[1];
        Intrinsics.checkNotNull(str2);
        String[] strArr = this.eLbhX59K;
        return new MyVoucherDetailsViewModel(application, str, str2, strArr[2], strArr[3]);
    }
}
