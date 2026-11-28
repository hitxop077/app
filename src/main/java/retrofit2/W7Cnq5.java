package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class W7Cnq5 extends N1vNRFSd.MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends CompletableFuture {
        public final LNd998w njNibPNp;

        public AAnYcst(LNd998w lNd998w) {
            this.njNibPNp = lNd998w;
        }

        @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
        public boolean cancel(boolean z10) {
            if (z10) {
                this.njNibPNp.cancel();
            }
            return super.cancel(z10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements N1vNRFSd {
        public final Type eszJ2B0a;

        /* JADX INFO: renamed from: retrofit2.W7Cnq5$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class C2220MY3jR implements XbU7b {
            public final CompletableFuture njNibPNp;

            public C2220MY3jR(CompletableFuture completableFuture) {
                this.njNibPNp = completableFuture;
            }

            @Override // retrofit2.XbU7b
            public void aXYSYCVY(LNd998w lNd998w, Throwable th2) {
                this.njNibPNp.completeExceptionally(th2);
            }

            @Override // retrofit2.XbU7b
            public void eLbhX59K(LNd998w lNd998w, ZKBAd zKBAd) {
                if (zKBAd.zDWsfFRp()) {
                    this.njNibPNp.complete(zKBAd.eszJ2B0a());
                } else {
                    this.njNibPNp.completeExceptionally(new NUIvmoc(zKBAd));
                }
            }
        }

        public MY3jR(Type type) {
            this.eszJ2B0a = type;
        }

        @Override // retrofit2.N1vNRFSd
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public CompletableFuture aXYSYCVY(LNd998w lNd998w) {
            AAnYcst aAnYcst = new AAnYcst(lNd998w);
            lNd998w.zlPyDfl(new C2220MY3jR(aAnYcst));
            return aAnYcst;
        }

        @Override // retrofit2.N1vNRFSd
        public Type eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements N1vNRFSd {
        public final Type eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements XbU7b {
            public final CompletableFuture njNibPNp;

            public MY3jR(CompletableFuture completableFuture) {
                this.njNibPNp = completableFuture;
            }

            @Override // retrofit2.XbU7b
            public void aXYSYCVY(LNd998w lNd998w, Throwable th2) {
                this.njNibPNp.completeExceptionally(th2);
            }

            @Override // retrofit2.XbU7b
            public void eLbhX59K(LNd998w lNd998w, ZKBAd zKBAd) {
                this.njNibPNp.complete(zKBAd);
            }
        }

        public RFQ3AA8(Type type) {
            this.eszJ2B0a = type;
        }

        @Override // retrofit2.N1vNRFSd
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public CompletableFuture aXYSYCVY(LNd998w lNd998w) {
            AAnYcst aAnYcst = new AAnYcst(lNd998w);
            lNd998w.zlPyDfl(new MY3jR(aAnYcst));
            return aAnYcst;
        }

        @Override // retrofit2.N1vNRFSd
        public Type eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    @Override // retrofit2.N1vNRFSd.MY3jR
    public N1vNRFSd eszJ2B0a(Type type, Annotation[] annotationArr, EY5bX eY5bX) {
        if (N1vNRFSd.MY3jR.eLbhX59K(type) != CompletableFuture.class) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
        }
        Type typeAXYSYCVY = N1vNRFSd.MY3jR.aXYSYCVY(0, (ParameterizedType) type);
        if (N1vNRFSd.MY3jR.eLbhX59K(typeAXYSYCVY) != ZKBAd.class) {
            return new MY3jR(typeAXYSYCVY);
        }
        if (typeAXYSYCVY instanceof ParameterizedType) {
            return new RFQ3AA8(N1vNRFSd.MY3jR.aXYSYCVY(0, (ParameterizedType) typeAXYSYCVY));
        }
        throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
    }
}
