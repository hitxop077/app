package p760z3;

import O3.RFQ3AA8;
import android.app.Application;
import android.content.Context;
import java.lang.reflect.Method;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pd.PDCommunicatorImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst {
    public static volatile AAnYcst osx7Pl0E;
    public final RFQ3AA8 aXYSYCVY;
    public S3.RFQ3AA8 eLbhX59K;
    public final Application eszJ2B0a;
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public static final int ivfTYNl = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized void aXYSYCVY(Application application, RFQ3AA8 communicator) {
            Intrinsics.checkNotNullParameter(application, "application");
            Intrinsics.checkNotNullParameter(communicator, "communicator");
            if (AAnYcst.osx7Pl0E == null) {
                AAnYcst.osx7Pl0E = new AAnYcst(application, communicator);
            }
        }

        public final synchronized void eLbhX59K(Context context) {
            try {
                if (!zDWsfFRp()) {
                    try {
                        PDCommunicatorImpl.Companion companion = PDCommunicatorImpl.INSTANCE;
                        Method declaredMethod = PDCommunicatorImpl.class.getDeclaredMethod("init", Application.class);
                        Context applicationContext = context != null ? context.getApplicationContext() : null;
                        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
                        declaredMethod.invoke(null, applicationContext);
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }

        public final AAnYcst eszJ2B0a() {
            AAnYcst aAnYcst = AAnYcst.osx7Pl0E;
            if (aAnYcst != null) {
                return aAnYcst;
            }
            throw new IllegalStateException("Did you forgot to call PDApp.init() ?");
        }

        public final boolean zDWsfFRp() {
            return AAnYcst.osx7Pl0E != null;
        }

        public MY3jR() {
        }
    }

    public AAnYcst(Application application, RFQ3AA8 communicator) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        this.eszJ2B0a = application;
        this.aXYSYCVY = communicator;
        this.eLbhX59K = S3.MY3jR.eszJ2B0a().eszJ2B0a(application, communicator);
    }

    public final S3.RFQ3AA8 eLbhX59K() {
        return this.eLbhX59K;
    }

    public final RFQ3AA8 zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
