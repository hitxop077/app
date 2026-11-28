package coil;

import android.content.Context;
import coil.memory.MemoryCache;
import coil.util.AXWzg4r;
import coil.util.HicDZW;
import coil.util.VI3TfJlk;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface N1vNRFSd {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final Context eszJ2B0a;
        public azd8af.RFQ3AA8 aXYSYCVY = HicDZW.aXYSYCVY();
        public Lazy eLbhX59K = null;
        public Lazy zDWsfFRp = null;
        public Lazy ivfTYNl = null;
        public coil.RFQ3AA8.InterfaceC0793RFQ3AA8 osx7Pl0E = null;
        public coil.AAnYcst dUI84 = null;
        public VI3TfJlk oZ7qYn = new VI3TfJlk(false, false, false, 0, null, 31, null);

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends Lambda implements Function0 {
            public AAnYcst() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final coil.disk.MY3jR invoke() {
                return AXWzg4r.eszJ2B0a.eszJ2B0a(MY3jR.this.eszJ2B0a);
            }
        }

        /* JADX INFO: renamed from: coil.N1vNRFSd$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0792MY3jR extends Lambda implements Function0 {
            public C0792MY3jR() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final MemoryCache invoke() {
                return new MemoryCache.MY3jR(MY3jR.this.eszJ2B0a).eszJ2B0a();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends Lambda implements Function0 {
            public static final RFQ3AA8 INSTANCE = new RFQ3AA8();

            public RFQ3AA8() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final OkHttpClient invoke() {
                return new OkHttpClient();
            }
        }

        public MY3jR(Context context) {
            this.eszJ2B0a = context.getApplicationContext();
        }

        public final N1vNRFSd aXYSYCVY() {
            Context context = this.eszJ2B0a;
            azd8af.RFQ3AA8 rfq3aa8 = this.aXYSYCVY;
            Lazy lazy = this.eLbhX59K;
            if (lazy == null) {
                lazy = LazyKt.lazy(new C0792MY3jR());
            }
            Lazy lazy2 = this.zDWsfFRp;
            if (lazy2 == null) {
                lazy2 = LazyKt.lazy(new AAnYcst());
            }
            Lazy lazy3 = this.ivfTYNl;
            if (lazy3 == null) {
                lazy3 = LazyKt.lazy(RFQ3AA8.INSTANCE);
            }
            coil.RFQ3AA8.InterfaceC0793RFQ3AA8 interfaceC0793RFQ3AA8 = this.osx7Pl0E;
            if (interfaceC0793RFQ3AA8 == null) {
                interfaceC0793RFQ3AA8 = coil.RFQ3AA8.InterfaceC0793RFQ3AA8.aXYSYCVY;
            }
            coil.AAnYcst aAnYcst = this.dUI84;
            if (aAnYcst == null) {
                aAnYcst = new coil.AAnYcst();
            }
            return new W7Cnq5(context, rfq3aa8, lazy, lazy2, lazy3, interfaceC0793RFQ3AA8, aAnYcst, this.oZ7qYn, null);
        }
    }

    azd8af.RFQ3AA8 aXYSYCVY();

    MemoryCache eLbhX59K();

    AAnYcst getComponents();

    Object zDWsfFRp(azd8af.W7Cnq5 w7Cnq5, Continuation continuation);
}
