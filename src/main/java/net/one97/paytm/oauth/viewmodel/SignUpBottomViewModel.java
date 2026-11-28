package net.one97.paytm.oauth.viewmodel;

import android.app.Application;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ZKBAd;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.oauth.fragment.EY5bX;
import p261ig.JmXmcSi;
import p323kg.RFQ3AA8;
import p475pg.U080F;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lnet/one97/paytm/oauth/viewmodel/SignUpBottomViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Landroidx/lifecycle/ZKBAd;", "Lig/JmXmcSi;", "", "hdY4U1I", "()Landroidx/lifecycle/ZKBAd;", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SignUpBottomViewModel extends AndroidViewModel {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements PaytmCommonApiListener {
        public final /* synthetic */ AfGFIA njNibPNp;

        public MY3jR(AfGFIA afGFIA) {
            this.njNibPNp = afGFIA;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkError) {
            Intrinsics.checkNotNullParameter(networkError, "networkError");
            this.njNibPNp.postValue(JmXmcSi.eszJ2B0a(new U080F(i10, iJRPaytmDataModel), networkError));
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            this.njNibPNp.setValue(JmXmcSi.ivfTYNl(model));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SignUpBottomViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
    }

    public final ZKBAd hdY4U1I() {
        AfGFIA afGFIA = new AfGFIA();
        CJRCommonNetworkCall cJRCommonNetworkCallBsO5Vo = RFQ3AA8.bsO5Vo(new MY3jR(afGFIA), EY5bX.class.getName());
        if (!Lx1jI.eGN7m5(getApplication())) {
            afGFIA.setValue(JmXmcSi.zDWsfFRp(cJRCommonNetworkCallBsO5Vo, null));
            return afGFIA;
        }
        if (cJRCommonNetworkCallBsO5Vo != null) {
            cJRCommonNetworkCallBsO5Vo.performNetworkRequest();
        }
        return afGFIA;
    }
}
