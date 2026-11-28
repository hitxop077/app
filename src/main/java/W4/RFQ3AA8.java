package W4;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 implements AAnYcst {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public final ThreadPoolExecutor eszJ2B0a = new ThreadPoolExecutor(3, 10, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    @Override // W4.AAnYcst
    public void aXYSYCVY() {
        try {
            new X4.AAnYcst(p128e5.XbU7b.aXYSYCVY.eszJ2B0a().eLbhX59K()).aXYSYCVY();
        } catch (p159f5.MY3jR e10) {
            if (e10.getMessage() != null) {
                e10.getMessage();
            }
            e10.getMessage();
        } catch (Exception e11) {
            e11.getMessage();
        }
    }

    public final void eLbhX59K(Runnable runnable) {
        this.eszJ2B0a.execute(runnable);
    }

    @Override // W4.AAnYcst
    public void eszJ2B0a(p281j5.AAnYcst aAnYcst) {
        try {
            e5.XbU7b.MY3jR mY3jR = p128e5.XbU7b.aXYSYCVY;
            eLbhX59K(new p374m5.MY3jR(aAnYcst, mY3jR.eszJ2B0a().eLbhX59K(), mY3jR.eszJ2B0a().eszJ2B0a()));
        } catch (p159f5.MY3jR e10) {
            if (e10.getMessage() != null) {
                e10.getMessage();
            }
            e10.getMessage();
        } catch (Exception e11) {
            e11.getMessage();
        }
    }
}
