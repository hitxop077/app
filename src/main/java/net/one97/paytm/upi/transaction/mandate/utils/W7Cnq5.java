package net.one97.paytm.upi.transaction.mandate.utils;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.upi.transaction.mandate.confirmation.viewmodel.MandateConfirmationViewModel;
import net.one97.paytm.upi.transaction.mandate.p2p.CreateMandateViewModel;
import net.one97.paytm.upi.transaction.mandate.update.UpdateMandateViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class W7Cnq5 extends KpPYc30.LNd998w {
    public final Application aXYSYCVY;

    public W7Cnq5(Application app2) {
        Intrinsics.checkNotNullParameter(app2, "app");
        this.aXYSYCVY = app2;
    }

    @Override // androidx.lifecycle.KpPYc30.LNd998w, androidx.lifecycle.KpPYc30.RFQ3AA8
    public Q5YIo create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(MandateConfirmationViewModel.class)) {
            Application application = this.aXYSYCVY;
            net.one97.paytm.pluginupi.common.repository.HicDZW hicDZWOZ7qYn = Vj.MY3jR.oZ7qYn(application.getApplicationContext());
            Intrinsics.checkNotNullExpressionValue(hicDZWOZ7qYn, "provideUpiProfileRepository(...)");
            Ho.AAnYcst aAnYcstAXYSYCVY = Rn.MY3jR.aXYSYCVY(this.aXYSYCVY.getApplicationContext());
            Intrinsics.checkNotNullExpressionValue(aAnYcstAXYSYCVY, "provideUpiMandateRepository(...)");
            p148ep.AAnYcst aAnYcstZDWsfFRp = Rn.MY3jR.zDWsfFRp(this.aXYSYCVY.getApplicationContext());
            Intrinsics.checkNotNullExpressionValue(aAnYcstZDWsfFRp, "provideUpiRequestMoneyRepository(...)");
            Context applicationContext = this.aXYSYCVY.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            return new MandateConfirmationViewModel(application, hicDZWOZ7qYn, aAnYcstAXYSYCVY, aAnYcstZDWsfFRp, new MandateMpinHelper(applicationContext));
        }
        if (!modelClass.isAssignableFrom(UpdateMandateViewModel.class)) {
            if (!modelClass.isAssignableFrom(CreateMandateViewModel.class)) {
                throw new IllegalStateException("no matching class found for this factory");
            }
            net.one97.paytm.pluginupi.common.repository.HicDZW hicDZWOZ7qYn2 = Vj.MY3jR.oZ7qYn(this.aXYSYCVY.getApplicationContext());
            Intrinsics.checkNotNullExpressionValue(hicDZWOZ7qYn2, "provideUpiProfileRepository(...)");
            return new CreateMandateViewModel(hicDZWOZ7qYn2);
        }
        Application application2 = this.aXYSYCVY;
        net.one97.paytm.pluginupi.common.repository.HicDZW hicDZWOZ7qYn3 = Vj.MY3jR.oZ7qYn(application2.getApplicationContext());
        Intrinsics.checkNotNullExpressionValue(hicDZWOZ7qYn3, "provideUpiProfileRepository(...)");
        Ho.AAnYcst aAnYcstAXYSYCVY2 = Rn.MY3jR.aXYSYCVY(this.aXYSYCVY.getApplicationContext());
        Intrinsics.checkNotNullExpressionValue(aAnYcstAXYSYCVY2, "provideUpiMandateRepository(...)");
        Context applicationContext2 = this.aXYSYCVY.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
        return new UpdateMandateViewModel(application2, hicDZWOZ7qYn3, aAnYcstAXYSYCVY2, new MandateMpinHelper(applicationContext2));
    }
}
