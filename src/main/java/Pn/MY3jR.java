package Pn;

import android.content.Context;
import android.text.TextUtils;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.concurrent.CountDownLatch;
import net.one97.paytm.common.entity.auth.WebLogin;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.utils.CPitRVD;
import net.one97.paytm.utils.O0DWnU;
import p475pg.Qq2TyU2J;
import p475pg.TrustLoginAuthCodeModel;
import p497q7.LNd998w;
import p497q7.N1vNRFSd;
import p497q7.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements PaytmCommonApiListener {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ TrustLoginAuthCodeModel[] njNibPNp;
        public final /* synthetic */ Context vo5p9AUA;
        public final /* synthetic */ CountDownLatch zYD7SXW6;

        public AAnYcst(TrustLoginAuthCodeModel[] trustLoginAuthCodeModelArr, Context context, String str, CountDownLatch countDownLatch) {
            this.njNibPNp = trustLoginAuthCodeModelArr;
            this.vo5p9AUA = context;
            this.gmzPK = str;
            this.zYD7SXW6 = countDownLatch;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            if (i10 == 410) {
                this.njNibPNp[0] = new TrustLoginAuthCodeModel(null, true);
            }
            this.zYD7SXW6.countDown();
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            Qq2TyU2J qq2TyU2J = (Qq2TyU2J) iJRPaytmDataModel;
            if (qq2TyU2J != null && WebLogin.RESPONSE_CODE_SUCCESS.equals(qq2TyU2J.getResponseCode()) && !TextUtils.isEmpty(qq2TyU2J.getData())) {
                this.njNibPNp[0] = new TrustLoginAuthCodeModel(qq2TyU2J.getData(), false);
                CPitRVD.aXYSYCVY(this.vo5p9AUA.getApplicationContext()).wtGiK9b(LNd998w.gOqrBax(this.vo5p9AUA) + this.gmzPK + "-AuthCode", qq2TyU2J.getData(), true);
            }
            this.zYD7SXW6.countDown();
        }
    }

    /* JADX INFO: renamed from: Pn.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C0160MY3jR implements PaytmCommonApiListener {
        public final /* synthetic */ boolean[] njNibPNp;
        public final /* synthetic */ CountDownLatch vo5p9AUA;

        public C0160MY3jR(boolean[] zArr, CountDownLatch countDownLatch) {
            this.njNibPNp = zArr;
            this.vo5p9AUA = countDownLatch;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            this.vo5p9AUA.countDown();
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            Qq2TyU2J qq2TyU2J = (Qq2TyU2J) iJRPaytmDataModel;
            if (qq2TyU2J != null && WebLogin.RESPONSE_CODE_SUCCESS.equals(qq2TyU2J.getResponseCode()) && qq2TyU2J.getIsRequestorClient()) {
                this.njNibPNp[0] = true;
            }
            this.vo5p9AUA.countDown();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements XbU7b {
        public final /* synthetic */ CountDownLatch aXYSYCVY;
        public final /* synthetic */ boolean[] eszJ2B0a;

        public RFQ3AA8(boolean[] zArr, CountDownLatch countDownLatch) {
            this.eszJ2B0a = zArr;
            this.aXYSYCVY = countDownLatch;
        }

        @Override // p497q7.XbU7b
        public void onFailure(N1vNRFSd n1vNRFSd) {
            this.aXYSYCVY.countDown();
        }

        @Override // p497q7.XbU7b
        public void onSuccess(boolean z10) {
            this.eszJ2B0a[0] = true;
            this.aXYSYCVY.countDown();
        }
    }

    public static String aXYSYCVY(Context context, String str) {
        TrustLoginAuthCodeModel trustLoginAuthCodeModelELbhX59K;
        TrustLoginAuthCodeModel trustLoginAuthCodeModelELbhX59K2 = eLbhX59K(context, str);
        if (trustLoginAuthCodeModelELbhX59K2 == null || TextUtils.isEmpty(trustLoginAuthCodeModelELbhX59K2.getAuthCode())) {
            return (trustLoginAuthCodeModelELbhX59K2 == null || !trustLoginAuthCodeModelELbhX59K2.getIsTokenExpired() || !zDWsfFRp() || (trustLoginAuthCodeModelELbhX59K = eLbhX59K(context, str)) == null) ? "" : trustLoginAuthCodeModelELbhX59K.getAuthCode();
        }
        return trustLoginAuthCodeModelELbhX59K2.getAuthCode();
    }

    public static TrustLoginAuthCodeModel eLbhX59K(Context context, String str) {
        TrustLoginAuthCodeModel[] trustLoginAuthCodeModelArr = {null};
        CountDownLatch countDownLatch = new CountDownLatch(1);
        try {
            OauthModule.dUI84(new AAnYcst(trustLoginAuthCodeModelArr, context, str, countDownLatch), str, O0DWnU.oZ7qYn(context));
            countDownLatch.await();
        } catch (InterruptedException unused) {
            countDownLatch.countDown();
        }
        return trustLoginAuthCodeModelArr[0];
    }

    public static boolean eszJ2B0a(Context context, String str) {
        boolean[] zArr = {false};
        CountDownLatch countDownLatch = new CountDownLatch(1);
        try {
            OauthModule.zPJpxWz(new C0160MY3jR(zArr, countDownLatch), str);
            countDownLatch.await();
        } catch (InterruptedException unused) {
            zArr[0] = false;
            countDownLatch.countDown();
        }
        return zArr[0];
    }

    public static boolean zDWsfFRp() {
        boolean[] zArr = {false};
        CountDownLatch countDownLatch = new CountDownLatch(1);
        try {
            OauthModule.rJCQt16(new RFQ3AA8(zArr, countDownLatch), CJRCommonNetworkCall.VerticalId.AUTH.name());
            countDownLatch.await();
        } catch (InterruptedException unused) {
            countDownLatch.countDown();
        }
        return zArr[0];
    }
}
