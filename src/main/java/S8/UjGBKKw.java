package S8;

import android.app.Application;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import com.paytmbank.upgradeKyc.B;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class UjGBKKw extends KpPYc30.LNd998w {
    public static volatile UjGBKKw ivfTYNl;
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public final Application aXYSYCVY;
    public final S8.MY3jR eLbhX59K;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void aXYSYCVY() {
            UjGBKKw.ivfTYNl = null;
        }

        public final UjGBKKw eszJ2B0a(Application application) {
            UjGBKKw ujGBKKw;
            Intrinsics.checkNotNullParameter(application, "application");
            UjGBKKw ujGBKKw2 = UjGBKKw.ivfTYNl;
            if (ujGBKKw2 != null) {
                return ujGBKKw2;
            }
            synchronized (UjGBKKw.class) {
                ujGBKKw = UjGBKKw.ivfTYNl;
                if (ujGBKKw == null) {
                    ujGBKKw = new UjGBKKw(application, QLaNltKD.eszJ2B0a.eszJ2B0a(application), null);
                    UjGBKKw.ivfTYNl = ujGBKKw;
                }
            }
            return ujGBKKw;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ UjGBKKw(Application application, S8.MY3jR mY3jR, DefaultConstructorMarker defaultConstructorMarker) {
        this(application, mY3jR);
    }

    @Override // androidx.lifecycle.KpPYc30.LNd998w, androidx.lifecycle.KpPYc30.RFQ3AA8
    public Q5YIo create(Class modelClass, giothpj5.MY3jR extras) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        if (modelClass.isAssignableFrom(B.class)) {
            return new B(this.aXYSYCVY, this.eLbhX59K);
        }
        throw new IllegalArgumentException("Unknown viewmodel class " + modelClass.getName());
    }

    public UjGBKKw(Application application, S8.MY3jR mY3jR) {
        this.aXYSYCVY = application;
        this.eLbhX59K = mY3jR;
    }
}
