package p583t3;

import O3.RFQ3AA8;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.paytm.android.pd.common.network.MY3jR;
import com.paytm.android.pd.common.network.N1vNRFSd;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.chat.content.model.EPCChannelFishnetOptions;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatBankBeneficiary;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;
import p497q7.LNd998w;
import p497q7.SFMiYa;
import p553s3.BankIfscDetails;
import p553s3.ValidateVpaResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst implements MY3jR {
    public final RFQ3AA8 aXYSYCVY;
    public final MY3jR eLbhX59K;
    public final Context eszJ2B0a;
    public final String zDWsfFRp;

    public AAnYcst(Context context, RFQ3AA8 communicator, MY3jR api) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        Intrinsics.checkNotNullParameter(api, "api");
        this.eszJ2B0a = context;
        this.aXYSYCVY = communicator;
        this.eLbhX59K = api;
        this.zDWsfFRp = "MTEnterBankDetails";
    }

    @Override // p583t3.MY3jR
    public Object aXYSYCVY(String str, Continuation continuation) {
        return LNd998w.dhljW(this.eszJ2B0a) ? this.eLbhX59K.rtsRj(str, continuation) : new N1vNRFSd.MY3jR(SFMiYa.NETWORK_ERROR_CODE, "No Internet", null, 4, null);
    }

    @Override // p583t3.MY3jR
    public Object eLbhX59K(String str, String str2, String str3, MY3jR.InterfaceC2254MY3jR interfaceC2254MY3jR, Continuation continuation) {
        if (LNd998w.dhljW(this.eszJ2B0a)) {
            Object objMTWLV = this.eLbhX59K.mTWLV(zDWsfFRp(), str, str2, str3, interfaceC2254MY3jR, continuation);
            return objMTWLV == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMTWLV : Unit.INSTANCE;
        }
        interfaceC2254MY3jR.eLbhX59K();
        return Unit.INSTANCE;
    }

    @Override // p583t3.MY3jR
    public Object eszJ2B0a(ChatBankBeneficiary chatBankBeneficiary, Continuation continuation) {
        return this.aXYSYCVY.gGesuy64(this.eszJ2B0a, chatBankBeneficiary, continuation);
    }

    @Override // p583t3.MY3jR
    public p553s3.MY3jR oZ7qYn(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return this.aXYSYCVY.oZ7qYn(bundle);
    }

    @Override // p583t3.MY3jR
    public BankIfscDetails oyaOvpOs(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        return this.aXYSYCVY.oyaOvpOs(intent);
    }

    @Override // p583t3.MY3jR
    public Object qLLw0g(ChatPayeeUser chatPayeeUser, EPCChannelFishnetOptions ePCChannelFishnetOptions, Continuation continuation) {
        return this.aXYSYCVY.dhljW(this.eszJ2B0a, chatPayeeUser, ePCChannelFishnetOptions, continuation);
    }

    @Override // p583t3.MY3jR
    public ValidateVpaResponse rjljd6i(IJRPaytmDataModel iJRPaytmDataModel) {
        return this.aXYSYCVY.rjljd6i(iJRPaytmDataModel);
    }

    public String zDWsfFRp() {
        return this.zDWsfFRp;
    }

    @Override // p583t3.MY3jR
    public p553s3.MY3jR dUI84(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, aOrlEQzSQza.gYcSxsBd);
        return this.aXYSYCVY.dUI84(intent);
    }
}
