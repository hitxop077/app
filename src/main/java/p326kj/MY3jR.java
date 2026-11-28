package p326kj;

import android.content.Context;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;
import net.one97.paytm.pluginupi.common.repository.JQAVH;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import p357lj.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public static volatile MY3jR ivfTYNl;
    public static Context osx7Pl0E;
    public final net.one97.paytm.pluginupi.common.repository.MY3jR aXYSYCVY;
    public final W7Cnq5 eszJ2B0a;
    public static final C1497MY3jR eLbhX59K = new C1497MY3jR(null);
    public static final int zDWsfFRp = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements JQAVH {
        public final /* synthetic */ JQAVH eszJ2B0a;

        public AAnYcst(JQAVH jqavh) {
            this.eszJ2B0a = jqavh;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            this.eszJ2B0a.eszJ2B0a(sFMiYa);
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a.onError(n1vNRFSd);
        }
    }

    /* JADX INFO: renamed from: kj.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1497MY3jR {
        public /* synthetic */ C1497MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MY3jR eszJ2B0a(Context context) {
            MY3jR mY3jR;
            Intrinsics.checkNotNullParameter(context, "context");
            MY3jR mY3jR2 = MY3jR.ivfTYNl;
            if (mY3jR2 != null) {
                return mY3jR2;
            }
            synchronized (this) {
                mY3jR = MY3jR.ivfTYNl;
                if (mY3jR == null) {
                    mY3jR = new MY3jR(W7Cnq5.eLbhX59K.eszJ2B0a(context), net.one97.paytm.pluginupi.common.repository.N1vNRFSd.MY3jR.eLbhX59K(net.one97.paytm.pluginupi.common.repository.N1vNRFSd.q1ORKN, context, null, 2, null), null);
                    MY3jR.osx7Pl0E = context;
                    MY3jR.ivfTYNl = mY3jR;
                }
            }
            return mY3jR;
        }

        public C1497MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements JQAVH {
        public final /* synthetic */ JQAVH aXYSYCVY;

        public RFQ3AA8(JQAVH jqavh) {
            this.aXYSYCVY = jqavh;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            MY3jR.this.aXYSYCVY.dUI84();
            this.aXYSYCVY.eszJ2B0a(sFMiYa);
            net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().gA0EO();
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(N1vNRFSd n1vNRFSd) {
            this.aXYSYCVY.onError(n1vNRFSd);
        }
    }

    public /* synthetic */ MY3jR(W7Cnq5 w7Cnq5, net.one97.paytm.pluginupi.common.repository.MY3jR mY3jR, DefaultConstructorMarker defaultConstructorMarker) {
        this(w7Cnq5, mY3jR);
    }

    public final void dUI84(JQAVH callback, String str, String str2) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.eszJ2B0a.yxejkub(callback, str, str2);
    }

    public final void ivfTYNl(String str, String str2, JQAVH callback, String str3, String str4, String str5, String str6, String str7, String str8) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (str2 != null && StringsKt.contains$default((CharSequence) str2, (CharSequence) SDKConstants.AT_PAYTM, false, 2, (Object) null)) {
            str2 = "";
        }
        this.eszJ2B0a.rjljd6i(str, str2, new AAnYcst(callback), str3, str4, str5, str6, str7, str8);
    }

    public final void osx7Pl0E(JQAVH callback, String str, ArrayList accountRefIds, String str2, boolean z10, String str3, boolean z11) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(accountRefIds, "accountRefIds");
        O0DWnU.eszJ2B0a("UPI_OB", "[link-bank-account] vpa handle -> " + str2);
        if (str2 != null && StringsKt.contains$default((CharSequence) str2, (CharSequence) SDKConstants.AT_PAYTM, false, 2, (Object) null)) {
            str2 = "";
        }
        this.eszJ2B0a.q1ORKN(new RFQ3AA8(callback), str, accountRefIds, str2, z10, str3, z11);
    }

    public MY3jR(W7Cnq5 w7Cnq5, net.one97.paytm.pluginupi.common.repository.MY3jR mY3jR) {
        this.eszJ2B0a = w7Cnq5;
        this.aXYSYCVY = mY3jR;
    }
}
