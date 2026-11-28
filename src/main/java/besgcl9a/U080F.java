package besgcl9a;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.facebook.AccessToken;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class U080F {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final String eLbhX59K = U080F.class.getCanonicalName();
    public final NUIvmoc eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        AUTO,
        EXPLICIT_ONLY;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static AAnYcst[] valuesCustom() {
            AAnYcst[] aAnYcstArrValuesCustom = values();
            return (AAnYcst[]) Arrays.copyOf(aAnYcstArrValuesCustom, aAnYcstArrValuesCustom.length);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String aXYSYCVY(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return NUIvmoc.eLbhX59K.rjljd6i(context);
        }

        public final void dUI84() {
            NUIvmoc.eLbhX59K.rtsRj();
        }

        public final AAnYcst eLbhX59K() {
            return NUIvmoc.eLbhX59K.zPJpxWz();
        }

        public final void eszJ2B0a(Application application, String str) {
            Intrinsics.checkNotNullParameter(application, "application");
            NUIvmoc.eLbhX59K.osx7Pl0E(application, str);
        }

        public final void ivfTYNl(Context context, String str) {
            Intrinsics.checkNotNullParameter(context, "context");
            NUIvmoc.eLbhX59K.uTIfLNK0(context, str);
        }

        public final U080F osx7Pl0E(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new U080F(context, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0);
        }

        public final String zDWsfFRp() {
            return RFQ3AA8.aXYSYCVY();
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ U080F(Context context, String str, AccessToken accessToken, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, accessToken);
    }

    public static final String aXYSYCVY(Context context) {
        return aXYSYCVY.aXYSYCVY(context);
    }

    public final void eLbhX59K(String str, Bundle bundle) {
        this.eszJ2B0a.q1ORKN(str, bundle);
    }

    public final void eszJ2B0a() {
        this.eszJ2B0a.zPJpxWz();
    }

    public U080F(Context context, String str, AccessToken accessToken) {
        this.eszJ2B0a = new NUIvmoc(context, str, accessToken);
    }
}
