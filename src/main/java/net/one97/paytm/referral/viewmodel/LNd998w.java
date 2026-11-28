package net.one97.paytm.referral.viewmodel;

import android.app.Application;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.coins.viewmodel.PaytmCoinsViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class LNd998w extends KpPYc30.LNd998w {
    public final Application aXYSYCVY;
    public final p691wm.LNd998w eLbhX59K;
    public final net.one97.paytm.coins.repository.AAnYcst zDWsfFRp;

    public LNd998w(Application application, p691wm.LNd998w repository, net.one97.paytm.coins.repository.AAnYcst coinRepository) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(coinRepository, "coinRepository");
        this.aXYSYCVY = application;
        this.eLbhX59K = repository;
        this.zDWsfFRp = coinRepository;
    }

    @Override // androidx.lifecycle.KpPYc30.LNd998w, androidx.lifecycle.KpPYc30.RFQ3AA8
    public Q5YIo create(Class modelClass, giothpj5.MY3jR extras) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        if (modelClass.isAssignableFrom(ContactReferralViewModel.class)) {
            return new ContactReferralViewModel(this.eLbhX59K);
        }
        if (modelClass.isAssignableFrom(ReferralDashboardViewModel.class)) {
            return new ReferralDashboardViewModel(this.eLbhX59K);
        }
        if (modelClass.isAssignableFrom(PaytmCoinsViewModel.class)) {
            return new PaytmCoinsViewModel(this.zDWsfFRp);
        }
        throw new IllegalArgumentException("Unknown viewmodel class " + modelClass.getName());
    }
}
