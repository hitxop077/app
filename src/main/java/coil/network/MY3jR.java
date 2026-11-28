package coil.network;

import coil.util.Lx1jI;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import okhttp3.CacheControl;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.Response;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR {
    public final Lazy aXYSYCVY;
    public final long eLbhX59K;
    public final Lazy eszJ2B0a;
    public final boolean ivfTYNl;
    public final Headers osx7Pl0E;
    public final long zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function0 {
        public AAnYcst() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final MediaType invoke() {
            String str = MY3jR.this.zDWsfFRp().get("Content-Type");
            if (str != null) {
                return MediaType.INSTANCE.parse(str);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: coil.network.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0809MY3jR extends Lambda implements Function0 {
        public C0809MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final CacheControl invoke() {
            return CacheControl.INSTANCE.parse(MY3jR.this.zDWsfFRp());
        }
    }

    public MY3jR(p090cr.W7Cnq5 w7Cnq5) {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.eszJ2B0a = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new C0809MY3jR());
        this.aXYSYCVY = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new AAnYcst());
        this.eLbhX59K = Long.parseLong(w7Cnq5.lAA5v0F());
        this.zDWsfFRp = Long.parseLong(w7Cnq5.lAA5v0F());
        this.ivfTYNl = Integer.parseInt(w7Cnq5.lAA5v0F()) > 0;
        int i10 = Integer.parseInt(w7Cnq5.lAA5v0F());
        Headers.Builder builder = new Headers.Builder();
        for (int i11 = 0; i11 < i10; i11++) {
            Lx1jI.aXYSYCVY(builder, w7Cnq5.lAA5v0F());
        }
        this.osx7Pl0E = builder.build();
    }

    public final MediaType aXYSYCVY() {
        return (MediaType) this.aXYSYCVY.getValue();
    }

    public final void dUI84(p090cr.XbU7b xbU7b) {
        xbU7b.cNOKsX(this.eLbhX59K).bJd1xA(10);
        xbU7b.cNOKsX(this.zDWsfFRp).bJd1xA(10);
        xbU7b.cNOKsX(this.ivfTYNl ? 1L : 0L).bJd1xA(10);
        xbU7b.cNOKsX(this.osx7Pl0E.size()).bJd1xA(10);
        int size = this.osx7Pl0E.size();
        for (int i10 = 0; i10 < size; i10++) {
            xbU7b.p5ixf7A(this.osx7Pl0E.name(i10)).p5ixf7A(": ").p5ixf7A(this.osx7Pl0E.value(i10)).bJd1xA(10);
        }
    }

    public final long eLbhX59K() {
        return this.zDWsfFRp;
    }

    public final CacheControl eszJ2B0a() {
        return (CacheControl) this.eszJ2B0a.getValue();
    }

    public final long ivfTYNl() {
        return this.eLbhX59K;
    }

    public final boolean osx7Pl0E() {
        return this.ivfTYNl;
    }

    public final Headers zDWsfFRp() {
        return this.osx7Pl0E;
    }

    public MY3jR(Response response) {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.eszJ2B0a = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new C0809MY3jR());
        this.aXYSYCVY = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new AAnYcst());
        this.eLbhX59K = response.sentRequestAtMillis();
        this.zDWsfFRp = response.receivedResponseAtMillis();
        this.ivfTYNl = response.handshake() != null;
        this.osx7Pl0E = response.headers();
    }
}
