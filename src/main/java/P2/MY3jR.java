package P2;

import com.paytm.android.chat.bean.CtaType;
import net.one97.paytm.common.entity.moneytransfer.requestmoney.CollectRequestType;
import net.one97.paytm.common.entity.moneytransfer.requestmoney.RequestMoneyError;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKPostPaymentResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface MY3jR {
    void aXYSYCVY(MTSDKPostPaymentResponse mTSDKPostPaymentResponse, CollectRequestType collectRequestType, CtaType ctaType);

    void eLbhX59K(RequestMoneyError requestMoneyError, String str, CollectRequestType collectRequestType, CtaType ctaType);

    void eszJ2B0a(CtaType ctaType);

    void zDWsfFRp(CtaType ctaType);
}
