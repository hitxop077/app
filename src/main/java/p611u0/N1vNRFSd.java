package p611u0;

import com.google.gsonhtcfix.Bv3FS;
import com.google.gsonhtcfix.LNd998w;
import com.google.gsonhtcfix.U080F;
import com.google.gsonhtcfix.VI3TfJlk;
import com.google.gsonhtcfix.internal.AAnYcst;
import com.google.gsonhtcfix.internal.HicDZW;
import com.google.gsonhtcfix.internal.RFQ3AA8;
import com.google.gsonhtcfix.internal.W7Cnq5;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd implements VI3TfJlk {
    public final RFQ3AA8 njNibPNp;
    public final boolean vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends U080F {
        public final U080F aXYSYCVY;
        public final W7Cnq5 eLbhX59K;
        public final U080F eszJ2B0a;

        public MY3jR(LNd998w lNd998w, Type type, U080F u080f, Type type2, U080F u080f2, W7Cnq5 w7Cnq5) {
            this.eszJ2B0a = new JQAVH(lNd998w, u080f, type);
            this.aXYSYCVY = new JQAVH(lNd998w, u080f2, type2);
            this.eLbhX59K = w7Cnq5;
        }

        public final String eLbhX59K(com.google.gsonhtcfix.W7Cnq5 w7Cnq5) {
            if (!w7Cnq5.q1ORKN()) {
                if (w7Cnq5.dUI84()) {
                    return SFMiYa.ORDER_SUMMARY_STATUS_NULL;
                }
                throw new AssertionError();
            }
            Bv3FS bv3FSZDWsfFRp = w7Cnq5.zDWsfFRp();
            if (bv3FSZDWsfFRp.wtGiK9b()) {
                return String.valueOf(bv3FSZDWsfFRp.sMxPLer());
            }
            if (bv3FSZDWsfFRp.eImdmIyv()) {
                return Boolean.toString(bv3FSZDWsfFRp.yxejkub());
            }
            if (bv3FSZDWsfFRp.egsKh()) {
                return bv3FSZDWsfFRp.c1pvtY();
            }
            throw new AssertionError();
        }

        @Override // com.google.gsonhtcfix.U080F
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public void aXYSYCVY(p670w0.MY3jR mY3jR, Map map) throws IOException {
            if (map == null) {
                mY3jR.rJCQt16();
                return;
            }
            if (!N1vNRFSd.this.vo5p9AUA) {
                mY3jR.dUI84();
                for (Map.Entry entry : map.entrySet()) {
                    mY3jR.uYRSwDm(String.valueOf(entry.getKey()));
                    this.aXYSYCVY.aXYSYCVY(mY3jR, entry.getValue());
                }
                mY3jR.zPJpxWz();
                return;
            }
            ArrayList arrayList = new ArrayList(map.size());
            ArrayList arrayList2 = new ArrayList(map.size());
            int i10 = 0;
            boolean z10 = false;
            for (Map.Entry entry2 : map.entrySet()) {
                com.google.gsonhtcfix.W7Cnq5 w7Cnq5EszJ2B0a = this.eszJ2B0a.eszJ2B0a(entry2.getKey());
                arrayList.add(w7Cnq5EszJ2B0a);
                arrayList2.add(entry2.getValue());
                z10 |= w7Cnq5EszJ2B0a.ivfTYNl() || w7Cnq5EszJ2B0a.qLLw0g();
            }
            if (!z10) {
                mY3jR.dUI84();
                while (i10 < arrayList.size()) {
                    mY3jR.uYRSwDm(eLbhX59K((com.google.gsonhtcfix.W7Cnq5) arrayList.get(i10)));
                    this.aXYSYCVY.aXYSYCVY(mY3jR, arrayList2.get(i10));
                    i10++;
                }
                mY3jR.zPJpxWz();
                return;
            }
            mY3jR.osx7Pl0E();
            while (i10 < arrayList.size()) {
                mY3jR.osx7Pl0E();
                HicDZW.eszJ2B0a((com.google.gsonhtcfix.W7Cnq5) arrayList.get(i10), mY3jR);
                this.aXYSYCVY.aXYSYCVY(mY3jR, arrayList2.get(i10));
                mY3jR.rjljd6i();
                i10++;
            }
            mY3jR.rjljd6i();
        }
    }

    public N1vNRFSd(RFQ3AA8 rfq3aa8, boolean z10) {
        this.njNibPNp = rfq3aa8;
        this.vo5p9AUA = z10;
    }

    public final U080F eLbhX59K(LNd998w lNd998w, Type type) {
        return (type == Boolean.TYPE || type == Boolean.class) ? Lx1jI.osx7Pl0E : lNd998w.osx7Pl0E(p641v0.MY3jR.aXYSYCVY(type));
    }

    @Override // com.google.gsonhtcfix.VI3TfJlk
    public U080F eszJ2B0a(LNd998w lNd998w, p641v0.MY3jR mY3jR) {
        Type typeZDWsfFRp = mY3jR.zDWsfFRp();
        if (!Map.class.isAssignableFrom(mY3jR.eLbhX59K())) {
            return null;
        }
        Type[] typeArrQ1ORKN = AAnYcst.q1ORKN(typeZDWsfFRp, AAnYcst.uTIfLNK0(typeZDWsfFRp));
        return new MY3jR(lNd998w, typeArrQ1ORKN[0], eLbhX59K(lNd998w, typeArrQ1ORKN[0]), typeArrQ1ORKN[1], lNd998w.osx7Pl0E(p641v0.MY3jR.aXYSYCVY(typeArrQ1ORKN[1])), this.njNibPNp.eszJ2B0a(mY3jR));
    }
}
