package ohz1s7;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Lx1jI implements ce98vs.W7Cnq5 {
    public final long[] gmzPK;
    public final List njNibPNp;
    public final long[] vo5p9AUA;

    public Lx1jI(List list) {
        this.njNibPNp = Collections.unmodifiableList(new ArrayList(list));
        this.vo5p9AUA = new long[list.size() * 2];
        for (int i10 = 0; i10 < list.size(); i10++) {
            N1vNRFSd n1vNRFSd = (N1vNRFSd) list.get(i10);
            int i11 = i10 * 2;
            long[] jArr = this.vo5p9AUA;
            jArr[i11] = n1vNRFSd.aXYSYCVY;
            jArr[i11 + 1] = n1vNRFSd.eLbhX59K;
        }
        long[] jArr2 = this.vo5p9AUA;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.gmzPK = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    @Override // ce98vs.W7Cnq5
    public int dUI84(long j10) {
        int iIvfTYNl = YcaGN.ivfTYNl(this.gmzPK, j10, false, false);
        if (iIvfTYNl < this.gmzPK.length) {
            return iIvfTYNl;
        }
        return -1;
    }

    @Override // ce98vs.W7Cnq5
    public long eszJ2B0a(int i10) {
        t3jmd7k.MY3jR.eszJ2B0a(i10 >= 0);
        t3jmd7k.MY3jR.eszJ2B0a(i10 < this.gmzPK.length);
        return this.gmzPK[i10];
    }

    @Override // ce98vs.W7Cnq5
    public List oZ7qYn(long j10) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < this.njNibPNp.size(); i10++) {
            long[] jArr = this.vo5p9AUA;
            int i11 = i10 * 2;
            if (jArr[i11] <= j10 && j10 < jArr[i11 + 1]) {
                N1vNRFSd n1vNRFSd = (N1vNRFSd) this.njNibPNp.get(i10);
                ce98vs.AAnYcst aAnYcst = n1vNRFSd.eszJ2B0a;
                if (aAnYcst.xINpNt2d == -3.4028235E38f) {
                    arrayList2.add(n1vNRFSd);
                } else {
                    arrayList.add(aAnYcst);
                }
            }
        }
        Collections.sort(arrayList2, new Comparator() { // from class: ohz1s7.JQAVH
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Long.compare(((N1vNRFSd) obj).aXYSYCVY, ((N1vNRFSd) obj2).aXYSYCVY);
            }
        });
        for (int i12 = 0; i12 < arrayList2.size(); i12++) {
            arrayList.add(((N1vNRFSd) arrayList2.get(i12)).eszJ2B0a.aXYSYCVY().oZ7qYn((-1) - i12, 1).eszJ2B0a());
        }
        return arrayList;
    }

    @Override // ce98vs.W7Cnq5
    public int osx7Pl0E() {
        return this.gmzPK.length;
    }
}
