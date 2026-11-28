package p611u0;

import com.google.gsonhtcfix.LNd998w;
import com.google.gsonhtcfix.U080F;
import com.google.gsonhtcfix.VI3TfJlk;
import java.io.IOException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b extends U080F {
    public static final VI3TfJlk aXYSYCVY = new MY3jR();
    public final LNd998w eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements VI3TfJlk {
        @Override // com.google.gsonhtcfix.VI3TfJlk
        public U080F eszJ2B0a(LNd998w lNd998w, p641v0.MY3jR mY3jR) {
            MY3jR mY3jR2 = null;
            if (mY3jR.eLbhX59K() == Object.class) {
                return new XbU7b(lNd998w, mY3jR2);
            }
            return null;
        }
    }

    public /* synthetic */ XbU7b(LNd998w lNd998w, MY3jR mY3jR) {
        this(lNd998w);
    }

    @Override // com.google.gsonhtcfix.U080F
    public void aXYSYCVY(p670w0.MY3jR mY3jR, Object obj) throws IOException {
        if (obj == null) {
            mY3jR.rJCQt16();
            return;
        }
        U080F u080fIvfTYNl = this.eszJ2B0a.ivfTYNl(obj.getClass());
        if (!(u080fIvfTYNl instanceof XbU7b)) {
            u080fIvfTYNl.aXYSYCVY(mY3jR, obj);
        } else {
            mY3jR.dUI84();
            mY3jR.zPJpxWz();
        }
    }

    public XbU7b(LNd998w lNd998w) {
        this.eszJ2B0a = lNd998w;
    }
}
