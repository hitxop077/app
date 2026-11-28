package H9;

import I9.AAnYcst;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.travel.train.model.irctc.request.CJRTrainIrctcBackOptionsApiRequest;
import com.travel.train.model.irctc.request.CJRTrainIrctcChangeUserIdApiRequest;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class MY3jR implements AAnYcst {
    public static final C0068MY3jR aXYSYCVY = new C0068MY3jR(null);
    public static volatile MY3jR eLbhX59K;
    public final AAnYcst eszJ2B0a;

    /* JADX INFO: renamed from: H9.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0068MY3jR {
        public /* synthetic */ C0068MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MY3jR eszJ2B0a(AAnYcst trainRemoteDataSource) {
            MY3jR mY3jR;
            Intrinsics.checkNotNullParameter(trainRemoteDataSource, "trainRemoteDataSource");
            MY3jR mY3jR2 = MY3jR.eLbhX59K;
            if (mY3jR2 != null) {
                return mY3jR2;
            }
            synchronized (this) {
                mY3jR = new MY3jR(trainRemoteDataSource);
                MY3jR.eLbhX59K = mY3jR;
            }
            return mY3jR;
        }

        public C0068MY3jR() {
        }
    }

    public MY3jR(AAnYcst trainRemoteDataSource) {
        Intrinsics.checkNotNullParameter(trainRemoteDataSource, "trainRemoteDataSource");
        this.eszJ2B0a = trainRemoteDataSource;
    }

    public static final MY3jR rjljd6i(AAnYcst aAnYcst) {
        return aXYSYCVY.eszJ2B0a(aAnYcst);
    }

    @Override // I9.AAnYcst
    public void aXYSYCVY(PaytmCommonApiListener onApiSuccess, PaytmCommonApiListener handleErrorCode, HashMap headers) {
        Intrinsics.checkNotNullParameter(onApiSuccess, "onApiSuccess");
        Intrinsics.checkNotNullParameter(handleErrorCode, "handleErrorCode");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.eszJ2B0a.aXYSYCVY(onApiSuccess, handleErrorCode, headers);
    }

    @Override // I9.AAnYcst
    public void eLbhX59K(String apiUrl, HashMap headers, CJRTrainIrctcBackOptionsApiRequest requestBody, PaytmCommonApiListener paytmCommonApiListener) {
        Intrinsics.checkNotNullParameter(apiUrl, "apiUrl");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        Intrinsics.checkNotNullParameter(paytmCommonApiListener, "paytmCommonApiListener");
        this.eszJ2B0a.eLbhX59K(apiUrl, headers, requestBody, paytmCommonApiListener);
    }

    @Override // I9.AAnYcst
    public void eszJ2B0a(String irctcUserId, PaytmCommonApiListener paytmCommonApiListener) {
        Intrinsics.checkNotNullParameter(irctcUserId, "irctcUserId");
        Intrinsics.checkNotNullParameter(paytmCommonApiListener, "paytmCommonApiListener");
        this.eszJ2B0a.eszJ2B0a(irctcUserId, paytmCommonApiListener);
    }

    @Override // I9.AAnYcst
    public void ivfTYNl(String irctcUserId, String emailOrMobile, boolean z10, PaytmCommonApiListener paytmCommonApiListener) {
        Intrinsics.checkNotNullParameter(irctcUserId, "irctcUserId");
        Intrinsics.checkNotNullParameter(emailOrMobile, "emailOrMobile");
        Intrinsics.checkNotNullParameter(paytmCommonApiListener, "paytmCommonApiListener");
        this.eszJ2B0a.ivfTYNl(irctcUserId, emailOrMobile, z10, paytmCommonApiListener);
    }

    @Override // I9.AAnYcst
    public void osx7Pl0E(PaytmCommonApiListener onApiSuccess, PaytmCommonApiListener handleErrorCode, HashMap headers) {
        Intrinsics.checkNotNullParameter(onApiSuccess, "onApiSuccess");
        Intrinsics.checkNotNullParameter(handleErrorCode, "handleErrorCode");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.eszJ2B0a.osx7Pl0E(onApiSuccess, handleErrorCode, headers);
    }

    @Override // I9.AAnYcst
    public void zDWsfFRp(String apiUrl, HashMap headers, CJRTrainIrctcChangeUserIdApiRequest requestBody, PaytmCommonApiListener paytmCommonApiListener) {
        Intrinsics.checkNotNullParameter(apiUrl, "apiUrl");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        Intrinsics.checkNotNullParameter(paytmCommonApiListener, "paytmCommonApiListener");
        this.eszJ2B0a.zDWsfFRp(apiUrl, headers, requestBody, paytmCommonApiListener);
    }
}
