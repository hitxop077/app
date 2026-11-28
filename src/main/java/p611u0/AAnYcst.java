package p611u0;

import com.google.gsonhtcfix.LNd998w;
import com.google.gsonhtcfix.U080F;
import com.google.gsonhtcfix.VI3TfJlk;
import com.google.gsonhtcfix.internal.RFQ3AA8;
import com.google.gsonhtcfix.internal.W7Cnq5;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst implements VI3TfJlk {
    public final RFQ3AA8 njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends U080F {
        public final W7Cnq5 aXYSYCVY;
        public final U080F eszJ2B0a;

        public MY3jR(LNd998w lNd998w, Type type, U080F u080f, W7Cnq5 w7Cnq5) {
            this.eszJ2B0a = new JQAVH(lNd998w, u080f, type);
            this.aXYSYCVY = w7Cnq5;
        }

        @Override // com.google.gsonhtcfix.U080F
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public void aXYSYCVY(p670w0.MY3jR mY3jR, Collection collection) throws IOException {
            if (collection == null) {
                mY3jR.rJCQt16();
                return;
            }
            mY3jR.osx7Pl0E();
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                this.eszJ2B0a.aXYSYCVY(mY3jR, it2.next());
            }
            mY3jR.rjljd6i();
        }
    }

    public AAnYcst(RFQ3AA8 rfq3aa8) {
        this.njNibPNp = rfq3aa8;
    }

    @Override // com.google.gsonhtcfix.VI3TfJlk
    public U080F eszJ2B0a(LNd998w lNd998w, p641v0.MY3jR mY3jR) {
        Type typeZDWsfFRp = mY3jR.zDWsfFRp();
        Class clsELbhX59K = mY3jR.eLbhX59K();
        if (!Collection.class.isAssignableFrom(clsELbhX59K)) {
            return null;
        }
        Type typeZPJpxWz = com.google.gsonhtcfix.internal.AAnYcst.zPJpxWz(typeZDWsfFRp, clsELbhX59K);
        return new MY3jR(lNd998w, typeZPJpxWz, lNd998w.osx7Pl0E(p641v0.MY3jR.aXYSYCVY(typeZPJpxWz)), this.njNibPNp.eszJ2B0a(mY3jR));
    }
}
