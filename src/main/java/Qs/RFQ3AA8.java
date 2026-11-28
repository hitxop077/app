package Qs;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class RFQ3AA8 extends JQAVH {
    public final long fdmP9GD;
    public final boolean gmzPK;
    public LNd998w pz7TsV;
    public final int vo5p9AUA;
    public long vskcqLTQ;
    public List xINpNt2d;
    public List zYD7SXW6;

    public RFQ3AA8(int i10, List list, List list2, long j10, long j11, boolean z10) {
        super(true);
        this.vskcqLTQ = 0L;
        this.vo5p9AUA = i10;
        this.zYD7SXW6 = Collections.unmodifiableList(list);
        this.xINpNt2d = Collections.unmodifiableList(list2);
        this.vskcqLTQ = j10;
        this.fdmP9GD = j11;
        this.gmzPK = z10;
    }

    public static RFQ3AA8 ivfTYNl(byte[] bArr, byte[] bArr2) throws Throwable {
        RFQ3AA8 rfq3aa8ZDWsfFRp = zDWsfFRp(bArr);
        rfq3aa8ZDWsfFRp.pz7TsV = LNd998w.aXYSYCVY(bArr2);
        return rfq3aa8ZDWsfFRp;
    }

    public static RFQ3AA8 q1ORKN(RFQ3AA8 rfq3aa8) {
        try {
            return zDWsfFRp(rfq3aa8.getEncoded());
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage(), e10);
        }
    }

    public static RFQ3AA8 zDWsfFRp(Object obj) throws Throwable {
        Throwable th2;
        if (obj instanceof RFQ3AA8) {
            return (RFQ3AA8) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            if (dataInputStream.readInt() != 0) {
                throw new IllegalStateException("unknown version for hss private key");
            }
            int i10 = dataInputStream.readInt();
            long j10 = dataInputStream.readLong();
            long j11 = dataInputStream.readLong();
            boolean z10 = dataInputStream.readBoolean();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i11 = 0; i11 < i10; i11++) {
                arrayList.add(Lx1jI.rjljd6i(obj));
            }
            for (int i12 = 0; i12 < i10 - 1; i12++) {
                arrayList2.add(VVpVRy.eszJ2B0a(obj));
            }
            return new RFQ3AA8(i10, arrayList, arrayList2, j10, j11, z10);
        }
        if (!(obj instanceof byte[])) {
            if (obj instanceof InputStream) {
                return zDWsfFRp(yt.AAnYcst.zDWsfFRp((InputStream) obj));
            }
            throw new IllegalArgumentException("cannot parse " + obj);
        }
        DataInputStream dataInputStream2 = null;
        try {
            DataInputStream dataInputStream3 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
            try {
                RFQ3AA8 rfq3aa8ZDWsfFRp = zDWsfFRp(dataInputStream3);
                dataInputStream3.close();
                return rfq3aa8ZDWsfFRp;
            } catch (Throwable th3) {
                th2 = th3;
                dataInputStream2 = dataInputStream3;
                if (dataInputStream2 == null) {
                    throw th2;
                }
                dataInputStream2.close();
                throw th2;
            }
        } catch (Throwable th4) {
            th2 = th4;
        }
    }

    public RFQ3AA8 aXYSYCVY(int i10) {
        RFQ3AA8 rfq3aa8Q1ORKN;
        synchronized (this) {
            try {
                long j10 = i10;
                if (qLLw0g() < j10) {
                    throw new IllegalArgumentException("usageCount exceeds usages remaining in current leaf");
                }
                long j11 = this.vskcqLTQ;
                this.vskcqLTQ = j10 + j11;
                rfq3aa8Q1ORKN = q1ORKN(new RFQ3AA8(this.vo5p9AUA, new ArrayList(osx7Pl0E()), new ArrayList(zPJpxWz()), j11, j11 + j10, true));
                uTIfLNK0();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return rfq3aa8Q1ORKN;
    }

    public Object clone() {
        return q1ORKN(this);
    }

    public int dUI84() {
        return this.vo5p9AUA;
    }

    public synchronized long eLbhX59K() {
        return this.vskcqLTQ;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
        if (this.vo5p9AUA == rfq3aa8.vo5p9AUA && this.gmzPK == rfq3aa8.gmzPK && this.fdmP9GD == rfq3aa8.fdmP9GD && this.vskcqLTQ == rfq3aa8.vskcqLTQ && this.zYD7SXW6.equals(rfq3aa8.zYD7SXW6)) {
            return this.xINpNt2d.equals(rfq3aa8.xINpNt2d);
        }
        return false;
    }

    @Override // Qs.JQAVH, wt.N1vNRFSd
    public synchronized byte[] getEncoded() {
        MY3jR mY3jREszJ2B0a;
        try {
            mY3jREszJ2B0a = MY3jR.osx7Pl0E().rjljd6i(0).rjljd6i(this.vo5p9AUA).zPJpxWz(this.vskcqLTQ).zPJpxWz(this.fdmP9GD).eszJ2B0a(this.gmzPK);
            Iterator it2 = this.zYD7SXW6.iterator();
            while (it2.hasNext()) {
                mY3jREszJ2B0a.eLbhX59K((Lx1jI) it2.next());
            }
            Iterator it3 = this.xINpNt2d.iterator();
            while (it3.hasNext()) {
                mY3jREszJ2B0a.eLbhX59K((VVpVRy) it3.next());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return mY3jREszJ2B0a.aXYSYCVY();
    }

    public int hashCode() {
        int iHashCode = ((((((this.vo5p9AUA * 31) + (this.gmzPK ? 1 : 0)) * 31) + this.zYD7SXW6.hashCode()) * 31) + this.xINpNt2d.hashCode()) * 31;
        long j10 = this.fdmP9GD;
        int i10 = (iHashCode + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.vskcqLTQ;
        return i10 + ((int) (j11 ^ (j11 >>> 32)));
    }

    public synchronized LNd998w oZ7qYn() {
        return new LNd998w(this.vo5p9AUA, rjljd6i().uYRSwDm());
    }

    public synchronized List osx7Pl0E() {
        return this.zYD7SXW6;
    }

    public long qLLw0g() {
        return this.fdmP9GD - this.vskcqLTQ;
    }

    public Lx1jI rjljd6i() {
        return (Lx1jI) this.zYD7SXW6.get(0);
    }

    public void uTIfLNK0() {
        boolean z10;
        List listOsx7Pl0E = osx7Pl0E();
        int size = listOsx7Pl0E.size();
        long[] jArr = new long[size];
        long jELbhX59K = eLbhX59K();
        for (int size2 = listOsx7Pl0E.size() - 1; size2 >= 0; size2--) {
            SFMiYa sFMiYaYxejkub = ((Lx1jI) listOsx7Pl0E.get(size2)).yxejkub();
            jArr[size2] = ((long) ((1 << sFMiYaYxejkub.eLbhX59K()) - 1)) & jELbhX59K;
            jELbhX59K >>>= sFMiYaYxejkub.eLbhX59K();
        }
        Lx1jI[] lx1jIArr = (Lx1jI[]) listOsx7Pl0E.toArray(new Lx1jI[listOsx7Pl0E.size()]);
        List list = this.xINpNt2d;
        VVpVRy[] vVpVRyArr = (VVpVRy[]) list.toArray(new VVpVRy[list.size()]);
        Lx1jI lx1jIRjljd6i = rjljd6i();
        if (lx1jIArr[0].oZ7qYn() - 1 != jArr[0]) {
            lx1jIArr[0] = GU39Hcg.eszJ2B0a(lx1jIRjljd6i.yxejkub(), lx1jIRjljd6i.uTIfLNK0(), (int) jArr[0], lx1jIRjljd6i.dUI84(), lx1jIRjljd6i.qLLw0g());
            z10 = true;
        } else {
            z10 = false;
        }
        int i10 = 1;
        while (i10 < size) {
            int i11 = i10 - 1;
            Lx1jI lx1jI = lx1jIArr[i11];
            int iZDWsfFRp = lx1jI.uTIfLNK0().zDWsfFRp();
            byte[] bArr = new byte[16];
            byte[] bArr2 = new byte[iZDWsfFRp];
            Gyx10a gyx10a = new Gyx10a(lx1jI.dUI84(), lx1jI.qLLw0g(), AAnYcst.eLbhX59K(lx1jI.uTIfLNK0()));
            gyx10a.ivfTYNl((int) jArr[i11]);
            gyx10a.zDWsfFRp(-2);
            gyx10a.eszJ2B0a(bArr2, true);
            byte[] bArr3 = new byte[iZDWsfFRp];
            gyx10a.eszJ2B0a(bArr3, false);
            System.arraycopy(bArr3, 0, bArr, 0, 16);
            boolean z11 = i10 >= size + (-1) ? jArr[i10] == ((long) lx1jIArr[i10].oZ7qYn()) : jArr[i10] == ((long) (lx1jIArr[i10].oZ7qYn() - 1));
            if (wt.MY3jR.eLbhX59K(bArr, lx1jIArr[i10].dUI84()) && wt.MY3jR.eLbhX59K(bArr2, lx1jIArr[i10].qLLw0g())) {
                if (!z11) {
                    lx1jIArr[i10] = GU39Hcg.eszJ2B0a(((Lx1jI) listOsx7Pl0E.get(i10)).yxejkub(), ((Lx1jI) listOsx7Pl0E.get(i10)).uTIfLNK0(), (int) jArr[i10], bArr, bArr2);
                }
                i10++;
            } else {
                Lx1jI lx1jIEszJ2B0a = GU39Hcg.eszJ2B0a(((Lx1jI) listOsx7Pl0E.get(i10)).yxejkub(), ((Lx1jI) listOsx7Pl0E.get(i10)).uTIfLNK0(), (int) jArr[i10], bArr, bArr2);
                lx1jIArr[i10] = lx1jIEszJ2B0a;
                vVpVRyArr[i11] = GU39Hcg.eLbhX59K(lx1jIArr[i11], lx1jIEszJ2B0a.uYRSwDm().eLbhX59K());
            }
            z10 = true;
            i10++;
        }
        if (z10) {
            uYRSwDm(lx1jIArr, vVpVRyArr);
        }
    }

    public void uYRSwDm(Lx1jI[] lx1jIArr, VVpVRy[] vVpVRyArr) {
        synchronized (this) {
            this.zYD7SXW6 = Collections.unmodifiableList(Arrays.asList(lx1jIArr));
            this.xINpNt2d = Collections.unmodifiableList(Arrays.asList(vVpVRyArr));
        }
    }

    public synchronized List zPJpxWz() {
        return this.xINpNt2d;
    }
}
