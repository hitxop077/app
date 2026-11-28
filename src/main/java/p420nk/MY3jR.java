package p420nk;

import android.content.Context;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;
import net.one97.paytm.pluginupi.common.repository.JQAVH;
import p327kk.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public static volatile MY3jR ivfTYNl;
    public final W7Cnq5 aXYSYCVY;
    public final Context eszJ2B0a;
    public static final C2134MY3jR eLbhX59K = new C2134MY3jR(null);
    public static final int zDWsfFRp = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements JQAVH {
        public final /* synthetic */ p296jk.MY3jR eszJ2B0a;

        public AAnYcst(p296jk.MY3jR mY3jR) {
            this.eszJ2B0a = mY3jR;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (!(sFMiYa instanceof net.one97.paytm.pluginupi.common.model.AAnYcst)) {
                this.eszJ2B0a.eszJ2B0a(Hj.JQAVH.ERROR, null);
                return;
            }
            if (!(sFMiYa instanceof p358lk.MY3jR)) {
                this.eszJ2B0a.eszJ2B0a(Hj.JQAVH.ERROR, null);
                return;
            }
            p358lk.MY3jR mY3jR = (p358lk.MY3jR) sFMiYa;
            if (mY3jR.isSuccess()) {
                this.eszJ2B0a.aXYSYCVY(mY3jR);
                return;
            }
            N1vNRFSd n1vNRFSd = new N1vNRFSd();
            n1vNRFSd.setmErrorCode(mY3jR.getRespCode());
            this.eszJ2B0a.eszJ2B0a(Hj.JQAVH.ERROR, n1vNRFSd);
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a.eszJ2B0a(Hj.JQAVH.ERROR, n1vNRFSd);
        }
    }

    /* JADX INFO: renamed from: nk.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2134MY3jR {
        public /* synthetic */ C2134MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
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
                    mY3jR = new MY3jR(context, W7Cnq5.zDWsfFRp.eszJ2B0a(context), null);
                    MY3jR.ivfTYNl = mY3jR;
                }
            }
            return mY3jR;
        }

        public C2134MY3jR() {
        }
    }

    public /* synthetic */ MY3jR(Context context, W7Cnq5 w7Cnq5, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, w7Cnq5);
    }

    public final void eLbhX59K(p296jk.MY3jR listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.aXYSYCVY.rjljd6i(new AAnYcst(listener));
    }

    public MY3jR(Context context, W7Cnq5 w7Cnq5) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = w7Cnq5;
    }
}
