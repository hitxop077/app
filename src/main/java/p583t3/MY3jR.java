package p583t3;

import android.content.Intent;
import android.os.Bundle;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.coroutines.Continuation;
import net.one97.paytm.common.entity.chat.content.model.EPCChannelFishnetOptions;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatBankBeneficiary;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import p553s3.BankIfscDetails;
import p553s3.ValidateVpaResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface MY3jR {

    /* JADX INFO: renamed from: t3.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC2254MY3jR {
        void aXYSYCVY(com.paytm.android.ebd.utils.MY3jR mY3jR);

        void eLbhX59K();

        void eszJ2B0a(IJRPaytmDataModel iJRPaytmDataModel);
    }

    Object aXYSYCVY(String str, Continuation continuation);

    p553s3.MY3jR dUI84(Intent intent);

    Object eLbhX59K(String str, String str2, String str3, InterfaceC2254MY3jR interfaceC2254MY3jR, Continuation continuation);

    Object eszJ2B0a(ChatBankBeneficiary chatBankBeneficiary, Continuation continuation);

    p553s3.MY3jR oZ7qYn(Bundle bundle);

    BankIfscDetails oyaOvpOs(Intent intent);

    Object qLLw0g(ChatPayeeUser chatPayeeUser, EPCChannelFishnetOptions ePCChannelFishnetOptions, Continuation continuation);

    ValidateVpaResponse rjljd6i(IJRPaytmDataModel iJRPaytmDataModel);
}
