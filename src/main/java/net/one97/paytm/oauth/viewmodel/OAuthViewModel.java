package net.one97.paytm.oauth.viewmodel;

import android.app.Application;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ZKBAd;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.oauth.viewmodel.OAuthViewModel;
import p261ig.JmXmcSi;
import p475pg.U080F;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ9\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t0\b2\b\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t0\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0013\u0010\u0014R!\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR!\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u001aR!\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0018\u001a\u0004\b!\u0010\u001a¨\u0006#"}, d2 = {"Lnet/one97/paytm/oauth/viewmodel/OAuthViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", SFMiYa.AUTH_CODE_EXTRA, "Landroidx/lifecycle/ZKBAd;", "Lig/JmXmcSi;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "n40GqHTQ", "(Ljava/lang/String;)Landroidx/lifecycle/ZKBAd;", "authenticationId", "stateToken", "countryCode", "mdZSo", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroidx/lifecycle/ZKBAd;", "authenticationValueType", "pRC4y", "(Ljava/lang/String;Ljava/lang/String;)Landroidx/lifecycle/ZKBAd;", "Landroidx/lifecycle/AfGFIA;", "Lpg/Jg4Z0Io9;", "njNibPNp", "Lkotlin/Lazy;", "vZ7b2", "()Landroidx/lifecycle/AfGFIA;", "simpleLoginSuccessLiveData", "vo5p9AUA", "vY04b", "deviceBindingSuccessLiveData", "Lpg/LksRT6;", "gmzPK", "i8UtiT", "replaceFragmentLiveData", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OAuthViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Lazy replaceFragmentLiveData;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Lazy simpleLoginSuccessLiveData;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Lazy deviceBindingSuccessLiveData;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends p445og.MY3jR {
        public final /* synthetic */ AfGFIA vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(AfGFIA afGFIA) {
            super("oauthV2authorizeSv1");
            this.vo5p9AUA = afGFIA;
        }

        @Override // p445og.MY3jR
        public void aXYSYCVY(String str, IJRPaytmDataModel iJRPaytmDataModel) {
            this.vo5p9AUA.setValue(JmXmcSi.osx7Pl0E(iJRPaytmDataModel, str));
        }

        @Override // p445og.MY3jR
        public void eszJ2B0a(String str, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            this.vo5p9AUA.setValue(JmXmcSi.aXYSYCVY(new U080F(i10, iJRPaytmDataModel, networkCustomError), networkCustomError, str));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends p445og.MY3jR {
        public final /* synthetic */ AfGFIA vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(AfGFIA afGFIA) {
            super("oauthauthorizeinitSv1");
            this.vo5p9AUA = afGFIA;
        }

        @Override // p445og.MY3jR
        public void aXYSYCVY(String str, IJRPaytmDataModel iJRPaytmDataModel) {
            this.vo5p9AUA.setValue(JmXmcSi.osx7Pl0E(iJRPaytmDataModel, str));
        }

        @Override // p445og.MY3jR
        public void eszJ2B0a(String str, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            this.vo5p9AUA.setValue(JmXmcSi.aXYSYCVY(new U080F(i10, iJRPaytmDataModel, networkCustomError), networkCustomError, str));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends p445og.MY3jR {
        public final /* synthetic */ AfGFIA vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(AfGFIA afGFIA) {
            super("oauthTokenV3");
            this.vo5p9AUA = afGFIA;
        }

        @Override // p445og.MY3jR
        public void aXYSYCVY(String str, IJRPaytmDataModel iJRPaytmDataModel) {
            this.vo5p9AUA.setValue(JmXmcSi.osx7Pl0E(iJRPaytmDataModel, str));
        }

        @Override // p445og.MY3jR
        public void eszJ2B0a(String str, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            this.vo5p9AUA.postValue(JmXmcSi.aXYSYCVY(new U080F(i10, iJRPaytmDataModel, networkCustomError), networkCustomError, str));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OAuthViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.simpleLoginSuccessLiveData = LazyKt.lazy(new Function0() { // from class: Bg.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OAuthViewModel.p5ixf7A();
            }
        });
        this.deviceBindingSuccessLiveData = LazyKt.lazy(new Function0() { // from class: Bg.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OAuthViewModel.ueK9oLv();
            }
        });
        this.replaceFragmentLiveData = LazyKt.lazy(new Function0() { // from class: Bg.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OAuthViewModel.hk3cm();
            }
        });
    }

    public static final AfGFIA hk3cm() {
        return new AfGFIA();
    }

    public static final AfGFIA p5ixf7A() {
        return new AfGFIA();
    }

    public static final AfGFIA ueK9oLv() {
        return new AfGFIA();
    }

    public final AfGFIA i8UtiT() {
        return (AfGFIA) this.replaceFragmentLiveData.getValue();
    }

    public final ZKBAd mdZSo(String authenticationId, String stateToken, String countryCode) {
        AfGFIA afGFIA = new AfGFIA();
        p323kg.RFQ3AA8.dUI84(new MY3jR(afGFIA), authenticationId, stateToken, countryCode);
        return afGFIA;
    }

    public final ZKBAd n40GqHTQ(String authCode) {
        Intrinsics.checkNotNullParameter(authCode, "authCode");
        AfGFIA afGFIA = new AfGFIA();
        p323kg.RFQ3AA8.oyaOvpOs(authCode, new RFQ3AA8(afGFIA));
        return afGFIA;
    }

    public final ZKBAd pRC4y(String authenticationValueType, String stateToken) {
        AfGFIA afGFIA = new AfGFIA();
        p323kg.RFQ3AA8.oZ7qYn(new AAnYcst(afGFIA), authenticationValueType, stateToken);
        return afGFIA;
    }

    public final AfGFIA vY04b() {
        return (AfGFIA) this.deviceBindingSuccessLiveData.getValue();
    }

    public final AfGFIA vZ7b2() {
        return (AfGFIA) this.simpleLoginSuccessLiveData.getValue();
    }
}
