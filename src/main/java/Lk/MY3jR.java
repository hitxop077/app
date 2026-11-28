package Lk;

import Kk.RFQ3AA8;
import android.content.Context;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.repository.JQAVH;
import net.one97.paytm.pluginupi.common.repository.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public static volatile MY3jR osx7Pl0E;
    public final RFQ3AA8 aXYSYCVY;
    public final N1vNRFSd eLbhX59K;
    public final Context eszJ2B0a;
    public static final C0115MY3jR zDWsfFRp = new C0115MY3jR(null);
    public static final int ivfTYNl = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements JQAVH {
        public final /* synthetic */ JQAVH aXYSYCVY;

        public AAnYcst(JQAVH jqavh) {
            this.aXYSYCVY = jqavh;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            MY3jR.this.eLbhX59K.pGHyP(true);
            net.one97.paytm.pluginupi.eventflux.RFQ3AA8.eszJ2B0a.zDWsfFRp();
            this.aXYSYCVY.eszJ2B0a(sFMiYa);
            net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().gA0EO();
            MY3jR.this.eLbhX59K.oZ7qYn(null, MY3jR.class.getSimpleName(), MY3jR.class.getSimpleName());
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            this.aXYSYCVY.onError(n1vNRFSd);
        }
    }

    /* JADX INFO: renamed from: Lk.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0115MY3jR {
        public /* synthetic */ C0115MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MY3jR eszJ2B0a(Context context) {
            MY3jR mY3jR;
            Intrinsics.checkNotNullParameter(context, "context");
            MY3jR mY3jR2 = MY3jR.osx7Pl0E;
            if (mY3jR2 != null) {
                return mY3jR2;
            }
            synchronized (this) {
                mY3jR = MY3jR.osx7Pl0E;
                if (mY3jR == null) {
                    mY3jR = new MY3jR(context, RFQ3AA8.aXYSYCVY.eszJ2B0a(context), N1vNRFSd.MY3jR.eLbhX59K(N1vNRFSd.q1ORKN, context, null, 2, null), null);
                    MY3jR.osx7Pl0E = mY3jR;
                }
            }
            return mY3jR;
        }

        public C0115MY3jR() {
        }
    }

    public /* synthetic */ MY3jR(Context context, RFQ3AA8 rfq3aa8, N1vNRFSd n1vNRFSd, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, rfq3aa8, n1vNRFSd);
    }

    public final void zDWsfFRp(JQAVH callback, List accrefIds) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(accrefIds, "accrefIds");
        this.aXYSYCVY.ivfTYNl(new AAnYcst(callback), accrefIds);
    }

    public MY3jR(Context context, RFQ3AA8 rfq3aa8, N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = rfq3aa8;
        this.eLbhX59K = n1vNRFSd;
    }
}
