package p485pq;

import android.app.Application;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.deeplink.ChatDeepLinkHandler;
import net.one97.paytm.wallet.viewmodel.ChatChannelViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class MY3jR implements KpPYc30.RFQ3AA8 {
    public final Application aXYSYCVY;

    public MY3jR(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.aXYSYCVY = application;
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public Q5YIo create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(ChatChannelViewModel.class)) {
            return new ChatChannelViewModel(ChatDeepLinkHandler.uTIfLNK0(this.aXYSYCVY));
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
