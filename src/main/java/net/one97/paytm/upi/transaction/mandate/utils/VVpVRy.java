package net.one97.paytm.upi.transaction.mandate.utils;

import android.app.Application;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.upi.transaction.mandate.update.UpdateMandateViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class VVpVRy implements KpPYc30.RFQ3AA8 {
    public final Application aXYSYCVY;
    public final net.one97.paytm.pluginupi.common.repository.HicDZW eLbhX59K;
    public final MandateMpinHelper ivfTYNl;
    public final Ho.AAnYcst zDWsfFRp;

    public VVpVRy(Application application, net.one97.paytm.pluginupi.common.repository.HicDZW upiProfileRepository, Ho.AAnYcst mandateRepository, MandateMpinHelper mpinHelper) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(upiProfileRepository, "upiProfileRepository");
        Intrinsics.checkNotNullParameter(mandateRepository, "mandateRepository");
        Intrinsics.checkNotNullParameter(mpinHelper, "mpinHelper");
        this.aXYSYCVY = application;
        this.eLbhX59K = upiProfileRepository;
        this.zDWsfFRp = mandateRepository;
        this.ivfTYNl = mpinHelper;
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public Q5YIo create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new UpdateMandateViewModel(this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl);
    }
}
