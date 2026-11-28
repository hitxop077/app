package Dj;

import Fj.W7Cnq5;
import Mj.UpiSinglePspBankAccount;
import android.content.Context;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;
import net.one97.paytm.pluginupi.common.repository.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst implements Dj.MY3jR {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final int eLbhX59K = 8;
    public static AAnYcst zDWsfFRp;
    public final W7Cnq5 eszJ2B0a;

    /* JADX INFO: renamed from: Dj.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0030AAnYcst implements JQAVH {
        public final /* synthetic */ JQAVH eszJ2B0a;

        public C0030AAnYcst(JQAVH jqavh) {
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AAnYcst eszJ2B0a(Context mContext) {
            AAnYcst aAnYcst;
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            AAnYcst aAnYcst2 = AAnYcst.zDWsfFRp;
            if (aAnYcst2 != null) {
                return aAnYcst2;
            }
            synchronized (this) {
                aAnYcst = AAnYcst.zDWsfFRp;
                if (aAnYcst == null) {
                    aAnYcst = new AAnYcst(W7Cnq5.oZ7qYn.eszJ2B0a(mContext));
                    AAnYcst.zDWsfFRp = aAnYcst;
                }
            }
            return aAnYcst;
        }

        public MY3jR() {
        }
    }

    public AAnYcst(W7Cnq5 upiPluginCheckBalanceRemoteDataSource) {
        Intrinsics.checkNotNullParameter(upiPluginCheckBalanceRemoteDataSource, "upiPluginCheckBalanceRemoteDataSource");
        this.eszJ2B0a = upiPluginCheckBalanceRemoteDataSource;
    }

    @Override // Dj.MY3jR
    public void eszJ2B0a(String txnId, Ej.N1vNRFSd userUpiDetailsPlugin, UpiSinglePspBankAccount upiProfileDefaultBank, JQAVH callback, String str, String str2) {
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(userUpiDetailsPlugin, "userUpiDetailsPlugin");
        Intrinsics.checkNotNullParameter(upiProfileDefaultBank, "upiProfileDefaultBank");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.eszJ2B0a.zPJpxWz(txnId, userUpiDetailsPlugin, upiProfileDefaultBank, new C0030AAnYcst(callback), str, str2);
    }
}
