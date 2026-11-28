package p673w3;

import com.google.common.reflect.XbU7b;
import com.google.gson.Gson;
import com.paytm.android.chat.Bv3FS;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p644v3.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd implements p673w3.MY3jR {
    public final Gson aXYSYCVY;
    public final Lazy eLbhX59K;
    public final AAnYcst eszJ2B0a;
    public final Lazy ivfTYNl;
    public final Lazy zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends XbU7b {
    }

    public N1vNRFSd(AAnYcst communicator) {
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        this.eszJ2B0a = communicator;
        this.aXYSYCVY = new Gson();
        this.eLbhX59K = LazyKt.lazy(new Function0() { // from class: w3.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return N1vNRFSd.rjljd6i(this.njNibPNp);
            }
        });
        this.zDWsfFRp = LazyKt.lazy(new Function0() { // from class: w3.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return N1vNRFSd.dUI84(this.njNibPNp);
            }
        });
        this.ivfTYNl = LazyKt.lazy(new Function0() { // from class: w3.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return N1vNRFSd.oZ7qYn(this.njNibPNp);
            }
        });
    }

    public static final String dUI84(N1vNRFSd n1vNRFSd) {
        return n1vNRFSd.zPJpxWz("emqxBrokerUrl", StringsKt.contains$default((CharSequence) n1vNRFSd.eszJ2B0a.n84TFkA9(), (CharSequence) SDKConstants.KEY_STAGING_API, false, 2, (Object) null) ? "wss://emqx-cluster.paytmdgt.io:443" : "wss://daakiya.paytm.com:443");
    }

    public static final EMQXConnConfig oZ7qYn(N1vNRFSd n1vNRFSd) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            MY3jR mY3jR = new MY3jR();
            String strZDWsfFRp = n1vNRFSd.eszJ2B0a.zDWsfFRp("mqttConnConfig", null);
            objM429constructorimpl = Result.m429constructorimpl((strZDWsfFRp == null || StringsKt.isBlank(strZDWsfFRp)) ? null : n1vNRFSd.aXYSYCVY.fromJson(strZDWsfFRp, mY3jR.getType()));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = null;
        }
        return (EMQXConnConfig) (objM429constructorimpl != null ? objM429constructorimpl : null);
    }

    public static final String rjljd6i(N1vNRFSd n1vNRFSd) {
        return n1vNRFSd.zPJpxWz("emqxTokenUrl", StringsKt.contains$default((CharSequence) n1vNRFSd.eszJ2B0a.n84TFkA9(), (CharSequence) SDKConstants.KEY_STAGING_API, false, 2, (Object) null) ? "https://digitalapiproxy-staging.paytm.com/daak/v1/mqtt/auth" : "https://digitalapiproxy.paytm.com/daak/v1/mqtt/auth");
    }

    @Override // p673w3.MY3jR
    public EMQXConnConfig aXYSYCVY() {
        return (EMQXConnConfig) this.ivfTYNl.getValue();
    }

    @Override // p673w3.MY3jR
    public String eLbhX59K() {
        return (String) this.zDWsfFRp.getValue();
    }

    @Override // p673w3.MY3jR
    public String eszJ2B0a() {
        return (String) this.eLbhX59K.getValue();
    }

    public final String zPJpxWz(String str, String str2) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(this.eszJ2B0a.zDWsfFRp(str, str2));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = null;
        }
        String strGA0EO = Bv3FS.gA0EO((String) objM429constructorimpl);
        return strGA0EO == null ? str2 : strGA0EO;
    }
}
