package coil.decode;

import android.content.Context;
import java.io.Closeable;
import java.io.File;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import p090cr.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Gyx10a {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function0 {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final File invoke() {
            return coil.util.Lx1jI.q1ORKN(this.$context);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final File invoke() {
            return coil.util.Lx1jI.q1ORKN(this.$context);
        }
    }

    public static final VI3TfJlk aXYSYCVY(p090cr.W7Cnq5 w7Cnq5, Context context, VI3TfJlk.MY3jR mY3jR) {
        return new O5Z56VT6(w7Cnq5, new AAnYcst(context), mY3jR);
    }

    public static final VI3TfJlk eLbhX59K(UjGBKKw ujGBKKw, p090cr.Bv3FS bv3FS, String str, Closeable closeable) {
        return new U080F(ujGBKKw, bv3FS, str, closeable, null);
    }

    public static final VI3TfJlk eszJ2B0a(p090cr.W7Cnq5 w7Cnq5, Context context) {
        return new O5Z56VT6(w7Cnq5, new MY3jR(context), null);
    }

    public static /* synthetic */ VI3TfJlk zDWsfFRp(UjGBKKw ujGBKKw, p090cr.Bv3FS bv3FS, String str, Closeable closeable, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            bv3FS = p090cr.Bv3FS.vo5p9AUA;
        }
        if ((i10 & 4) != 0) {
            str = null;
        }
        if ((i10 & 8) != 0) {
            closeable = null;
        }
        return eLbhX59K(ujGBKKw, bv3FS, str, closeable);
    }
}
