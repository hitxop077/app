package p747yk;

import android.content.Context;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.repository.HicDZW;
import net.one97.paytm.pluginupi.onboarding.viewmodel.UpiPluginMblCongratsViewModel;
import p630uk.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR implements KpPYc30.RFQ3AA8 {
    public final HicDZW aXYSYCVY;
    public final p420nk.MY3jR eLbhX59K;
    public final Context ivfTYNl;
    public final AAnYcst zDWsfFRp;

    public MY3jR(HicDZW upiProfileRepository, p420nk.MY3jR upiPluginMapperSeedingRepository, AAnYcst upiRegistrationRepository, Context context) {
        Intrinsics.checkNotNullParameter(upiProfileRepository, "upiProfileRepository");
        Intrinsics.checkNotNullParameter(upiPluginMapperSeedingRepository, "upiPluginMapperSeedingRepository");
        Intrinsics.checkNotNullParameter(upiRegistrationRepository, "upiRegistrationRepository");
        Intrinsics.checkNotNullParameter(context, "context");
        this.aXYSYCVY = upiProfileRepository;
        this.eLbhX59K = upiPluginMapperSeedingRepository;
        this.zDWsfFRp = upiRegistrationRepository;
        this.ivfTYNl = context;
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public Q5YIo create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new UpiPluginMblCongratsViewModel(this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl);
    }
}
