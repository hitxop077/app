package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Objects;
import java.util.concurrent.Executor;
import okhttp3.Request;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class HicDZW extends N1vNRFSd.MY3jR {
    public final Executor eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements LNd998w {
        public final Executor njNibPNp;
        public final LNd998w vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements XbU7b {
            public final /* synthetic */ XbU7b njNibPNp;

            public MY3jR(XbU7b xbU7b) {
                this.njNibPNp = xbU7b;
            }

            public static /* synthetic */ void zDWsfFRp(MY3jR mY3jR, XbU7b xbU7b, ZKBAd zKBAd) {
                if (AAnYcst.this.vo5p9AUA.isCanceled()) {
                    xbU7b.aXYSYCVY(AAnYcst.this, new IOException("Canceled"));
                } else {
                    xbU7b.eLbhX59K(AAnYcst.this, zKBAd);
                }
            }

            @Override // retrofit2.XbU7b
            public void aXYSYCVY(LNd998w lNd998w, final Throwable th2) {
                Executor executor = AAnYcst.this.njNibPNp;
                final XbU7b xbU7b = this.njNibPNp;
                executor.execute(new Runnable() { // from class: retrofit2.Lx1jI
                    @Override // java.lang.Runnable
                    public final void run() {
                        xbU7b.aXYSYCVY(HicDZW.AAnYcst.this, th2);
                    }
                });
            }

            @Override // retrofit2.XbU7b
            public void eLbhX59K(LNd998w lNd998w, final ZKBAd zKBAd) {
                Executor executor = AAnYcst.this.njNibPNp;
                final XbU7b xbU7b = this.njNibPNp;
                executor.execute(new Runnable() { // from class: retrofit2.JQAVH
                    @Override // java.lang.Runnable
                    public final void run() {
                        HicDZW.AAnYcst.MY3jR.zDWsfFRp(this.njNibPNp, xbU7b, zKBAd);
                    }
                });
            }
        }

        public AAnYcst(Executor executor, LNd998w lNd998w) {
            this.njNibPNp = executor;
            this.vo5p9AUA = lNd998w;
        }

        @Override // retrofit2.LNd998w
        public void cancel() {
            this.vo5p9AUA.cancel();
        }

        @Override // retrofit2.LNd998w
        public ZKBAd execute() {
            return this.vo5p9AUA.execute();
        }

        @Override // retrofit2.LNd998w
        public boolean isCanceled() {
            return this.vo5p9AUA.isCanceled();
        }

        @Override // retrofit2.LNd998w
        public Request request() {
            return this.vo5p9AUA.request();
        }

        @Override // retrofit2.LNd998w
        public void zlPyDfl(XbU7b xbU7b) {
            Objects.requireNonNull(xbU7b, "callback == null");
            this.vo5p9AUA.zlPyDfl(new MY3jR(xbU7b));
        }

        @Override // retrofit2.LNd998w
        public LNd998w clone() {
            return new AAnYcst(this.njNibPNp, this.vo5p9AUA.clone());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements N1vNRFSd {
        public final /* synthetic */ Executor aXYSYCVY;
        public final /* synthetic */ Type eszJ2B0a;

        public MY3jR(Type type, Executor executor) {
            this.eszJ2B0a = type;
            this.aXYSYCVY = executor;
        }

        @Override // retrofit2.N1vNRFSd
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public LNd998w aXYSYCVY(LNd998w lNd998w) {
            Executor executor = this.aXYSYCVY;
            return executor == null ? lNd998w : new AAnYcst(executor, lNd998w);
        }

        @Override // retrofit2.N1vNRFSd
        public Type eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    public HicDZW(Executor executor) {
        this.eszJ2B0a = executor;
    }

    @Override // retrofit2.N1vNRFSd.MY3jR
    public N1vNRFSd eszJ2B0a(Type type, Annotation[] annotationArr, EY5bX eY5bX) {
        if (N1vNRFSd.MY3jR.eLbhX59K(type) != LNd998w.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            return new MY3jR(I1KGSb0S.dUI84(0, (ParameterizedType) type), I1KGSb0S.q1ORKN(annotationArr, AfGFIA.class) ? null : this.eszJ2B0a);
        }
        throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
    }
}
