package Ak;

import Ck.W7Cnq5;
import android.content.Context;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;
import net.one97.paytm.pluginupi.common.repository.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public static volatile MY3jR ivfTYNl;
    public final Bk.MY3jR aXYSYCVY;
    public final W7Cnq5 eszJ2B0a;
    public static final C0004MY3jR eLbhX59K = new C0004MY3jR(null);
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

    /* JADX INFO: renamed from: Ak.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0004MY3jR {
        public /* synthetic */ C0004MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MY3jR eszJ2B0a(Context context) {
            MY3jR mY3jR;
            Intrinsics.checkNotNullParameter(context, "context");
            Context applicationContext = context.getApplicationContext();
            MY3jR mY3jR2 = MY3jR.ivfTYNl;
            if (mY3jR2 != null) {
                return mY3jR2;
            }
            synchronized (this) {
                mY3jR = MY3jR.ivfTYNl;
                if (mY3jR == null) {
                    W7Cnq5.MY3jR mY3jR3 = W7Cnq5.aXYSYCVY;
                    Intrinsics.checkNotNull(applicationContext);
                    mY3jR = new MY3jR(mY3jR3.eszJ2B0a(applicationContext), Bk.MY3jR.aXYSYCVY.eszJ2B0a(applicationContext), null);
                    MY3jR.ivfTYNl = mY3jR;
                }
            }
            return mY3jR;
        }

        public C0004MY3jR() {
        }
    }

    public /* synthetic */ MY3jR(W7Cnq5 w7Cnq5, Bk.MY3jR mY3jR, DefaultConstructorMarker defaultConstructorMarker) {
        this(w7Cnq5, mY3jR);
    }

    public final long dUI84() {
        return this.aXYSYCVY.zDWsfFRp();
    }

    public final void eLbhX59K(JQAVH callback, String str, String str2) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.eszJ2B0a.zPJpxWz(new AAnYcst(callback), str, str2);
    }

    public final void ivfTYNl(JQAVH callback, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.eszJ2B0a.mTWLV(callback, str, str2, str3);
    }

    public final void oZ7qYn(int i10, long j10) {
        this.aXYSYCVY.ivfTYNl(i10, j10);
    }

    public final int osx7Pl0E() {
        return this.aXYSYCVY.eLbhX59K();
    }

    public final void zDWsfFRp(JQAVH callback, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.eszJ2B0a.uTIfLNK0(callback, str, str2, str3);
    }

    public MY3jR(W7Cnq5 w7Cnq5, Bk.MY3jR mY3jR) {
        this.eszJ2B0a = w7Cnq5;
        this.aXYSYCVY = mY3jR;
    }
}
