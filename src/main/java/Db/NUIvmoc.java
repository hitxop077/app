package Db;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class NUIvmoc {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Ab.XbU7b {
        public final Lazy eszJ2B0a;

        public MY3jR(Function0 function0) {
            this.eszJ2B0a = LazyKt.lazy(function0);
        }

        @Override // Ab.XbU7b
        public List dUI84(int i10) {
            return eszJ2B0a().dUI84(i10);
        }

        @Override // Ab.XbU7b
        public int eLbhX59K(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return eszJ2B0a().eLbhX59K(name);
        }

        public final Ab.XbU7b eszJ2B0a() {
            return (Ab.XbU7b) this.eszJ2B0a.getValue();
        }

        @Override // Ab.XbU7b
        public Ab.VVpVRy getKind() {
            return eszJ2B0a().getKind();
        }

        @Override // Ab.XbU7b
        public int ivfTYNl() {
            return eszJ2B0a().ivfTYNl();
        }

        @Override // Ab.XbU7b
        public String oZ7qYn() {
            return eszJ2B0a().oZ7qYn();
        }

        @Override // Ab.XbU7b
        public String osx7Pl0E(int i10) {
            return eszJ2B0a().osx7Pl0E(i10);
        }

        @Override // Ab.XbU7b
        public boolean rjljd6i(int i10) {
            return eszJ2B0a().rjljd6i(i10);
        }

        @Override // Ab.XbU7b
        public Ab.XbU7b zDWsfFRp(int i10) {
            return eszJ2B0a().zDWsfFRp(i10);
        }
    }

    public static final void dUI84(Bb.N1vNRFSd n1vNRFSd) {
        zDWsfFRp(n1vNRFSd);
    }

    public static final O5Z56VT6 ivfTYNl(Bb.XbU7b xbU7b) {
        Intrinsics.checkNotNullParameter(xbU7b, "<this>");
        O5Z56VT6 o5z56vt6 = xbU7b instanceof O5Z56VT6 ? (O5Z56VT6) xbU7b : null;
        if (o5z56vt6 != null) {
            return o5z56vt6;
        }
        throw new IllegalStateException("This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got " + Reflection.getOrCreateKotlinClass(xbU7b.getClass()));
    }

    public static final void oZ7qYn(Bb.XbU7b xbU7b) {
        ivfTYNl(xbU7b);
    }

    public static final Ab.XbU7b osx7Pl0E(Function0 function0) {
        return new MY3jR(function0);
    }

    public static final GU39Hcg zDWsfFRp(Bb.N1vNRFSd n1vNRFSd) {
        Intrinsics.checkNotNullParameter(n1vNRFSd, "<this>");
        GU39Hcg gU39Hcg = n1vNRFSd instanceof GU39Hcg ? (GU39Hcg) n1vNRFSd : null;
        if (gU39Hcg != null) {
            return gU39Hcg;
        }
        throw new IllegalStateException("This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got " + Reflection.getOrCreateKotlinClass(n1vNRFSd.getClass()));
    }
}
