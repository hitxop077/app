package M8;

import android.app.Application;
import android.content.Context;
import com.paytmbank.ppssdk.di.BankPPSNetworkModule;
import com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnViewModelBankPPS;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class X7A0Z9c implements androidx.lifecycle.KpPYc30.RFQ3AA8 {
    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public final androidx.lifecycle.Q5YIo create(Class modelClass, giothpj5.MY3jR extras) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        Object objEszJ2B0a = extras.eszJ2B0a(androidx.lifecycle.KpPYc30.MY3jR.APPLICATION_KEY);
        if (objEszJ2B0a == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Application application = (Application) objEszJ2B0a;
        BankPPSNetworkModule bankPPSNetworkModule = BankPPSNetworkModule.INSTANCE;
        Context applicationContext = application.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        HhNhs hhNhsProvideUserRegisteredOnWhatsAppUseCase = bankPPSNetworkModule.provideUserRegisteredOnWhatsAppUseCase(applicationContext);
        Context applicationContext2 = application.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
        return new BankPPSPostTxnViewModelBankPPS(hhNhsProvideUserRegisteredOnWhatsAppUseCase, bankPPSNetworkModule.provideDownloadFileUseCase(applicationContext2));
    }
}
