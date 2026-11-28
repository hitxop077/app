package p173fk;

import android.content.Context;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;
import net.one97.paytm.pluginupi.common.repository.JQAVH;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import p204gk.W7Cnq5;
import p235hk.CreateMapperStatusModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public static volatile MY3jR ivfTYNl;
    public final W7Cnq5 aXYSYCVY;
    public final Context eszJ2B0a;
    public static final C1370MY3jR eLbhX59K = new C1370MY3jR(null);
    public static final int zDWsfFRp = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements JQAVH {
        public final /* synthetic */ JQAVH eszJ2B0a;

        public AAnYcst(JQAVH jqavh) {
            this.eszJ2B0a = jqavh;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (sFMiYa instanceof CreateMapperStatusModel) {
                this.eszJ2B0a.eszJ2B0a(sFMiYa);
            } else {
                this.eszJ2B0a.onError(new N1vNRFSd("Error in response"));
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a.onError(n1vNRFSd);
        }
    }

    /* JADX INFO: renamed from: fk.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1370MY3jR {
        public /* synthetic */ C1370MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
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
                    mY3jR = new MY3jR(context, W7Cnq5.osx7Pl0E.eszJ2B0a(context), null);
                    MY3jR.ivfTYNl = mY3jR;
                }
            }
            return mY3jR;
        }

        public C1370MY3jR() {
        }
    }

    public /* synthetic */ MY3jR(Context context, W7Cnq5 w7Cnq5, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, w7Cnq5);
    }

    public static /* synthetic */ void zDWsfFRp(MY3jR mY3jR, String str, String str2, String str3, JQAVH jqavh, String str4, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            str4 = PostPaymentConstants.MANDATE_SUBTYPE_CREATE;
        }
        mY3jR.eLbhX59K(str, str2, str3, jqavh, str4);
    }

    public final void eLbhX59K(String vpa, String str, String str2, JQAVH listener, String operationType) {
        Intrinsics.checkNotNullParameter(vpa, "vpa");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(operationType, "operationType");
        this.aXYSYCVY.rjljd6i(new AAnYcst(listener), vpa, str, str2, operationType);
    }

    public MY3jR(Context context, W7Cnq5 w7Cnq5) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = w7Cnq5;
    }
}
