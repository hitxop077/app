package Cp;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.FtRxP0tp;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.v2.features.offerdetail.viewmodel.GameCampainViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class MY3jR {
    public final FragmentActivity eszJ2B0a;

    public MY3jR(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.eszJ2B0a = activity;
    }

    public final Dp.AAnYcst aXYSYCVY(Dp.MY3jR remoteDataSource) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        return new Dp.RFQ3AA8(remoteDataSource);
    }

    public final Dp.MY3jR eLbhX59K(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new Dp.MY3jR(context);
    }

    public final GameCampainViewModel eszJ2B0a() {
        return (GameCampainViewModel) FtRxP0tp.eLbhX59K(this.eszJ2B0a).eszJ2B0a(GameCampainViewModel.class);
    }
}
