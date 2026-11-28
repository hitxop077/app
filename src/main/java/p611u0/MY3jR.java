package p611u0;

import com.google.gsonhtcfix.LNd998w;
import com.google.gsonhtcfix.U080F;
import com.google.gsonhtcfix.VI3TfJlk;
import com.google.gsonhtcfix.internal.AAnYcst;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR extends U080F {
    public static final VI3TfJlk eLbhX59K = new C2275MY3jR();
    public final U080F aXYSYCVY;
    public final Class eszJ2B0a;

    /* JADX INFO: renamed from: u0.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C2275MY3jR implements VI3TfJlk {
        @Override // com.google.gsonhtcfix.VI3TfJlk
        public U080F eszJ2B0a(LNd998w lNd998w, p641v0.MY3jR mY3jR) {
            Type typeZDWsfFRp = mY3jR.zDWsfFRp();
            if (!(typeZDWsfFRp instanceof GenericArrayType) && (!(typeZDWsfFRp instanceof Class) || !((Class) typeZDWsfFRp).isArray())) {
                return null;
            }
            Type typeRjljd6i = AAnYcst.rjljd6i(typeZDWsfFRp);
            return new MY3jR(lNd998w, lNd998w.osx7Pl0E(p641v0.MY3jR.aXYSYCVY(typeRjljd6i)), AAnYcst.uTIfLNK0(typeRjljd6i));
        }
    }

    public MY3jR(LNd998w lNd998w, U080F u080f, Class cls) {
        this.aXYSYCVY = new JQAVH(lNd998w, u080f, cls);
        this.eszJ2B0a = cls;
    }

    @Override // com.google.gsonhtcfix.U080F
    public void aXYSYCVY(p670w0.MY3jR mY3jR, Object obj) throws IOException {
        if (obj == null) {
            mY3jR.rJCQt16();
            return;
        }
        mY3jR.osx7Pl0E();
        int length = Array.getLength(obj);
        for (int i10 = 0; i10 < length; i10++) {
            this.aXYSYCVY.aXYSYCVY(mY3jR, Array.get(obj, i10));
        }
        mY3jR.rjljd6i();
    }
}
