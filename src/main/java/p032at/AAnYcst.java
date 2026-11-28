package p032at;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Map;
import java.util.TreeMap;
import p211gr.JmXmcSi;
import wt.HicDZW;

/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst implements Serializable {
    private static final long serialVersionUID = -3464451825208522308L;
    private final Map<Integer, MY3jR> bdsState = new TreeMap();
    private transient long maxIndex;

    public AAnYcst(long j10) {
        this.maxIndex = j10;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.maxIndex = objectInputStream.available() != 0 ? objectInputStream.readLong() : 0L;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeLong(this.maxIndex);
    }

    public MY3jR get(int i10) {
        return this.bdsState.get(HicDZW.ivfTYNl(i10));
    }

    public long getMaxIndex() {
        return this.maxIndex;
    }

    public boolean isEmpty() {
        return this.bdsState.isEmpty();
    }

    public void put(int i10, MY3jR mY3jR) {
        this.bdsState.put(HicDZW.ivfTYNl(i10), mY3jR);
    }

    public MY3jR update(int i10, byte[] bArr, byte[] bArr2, JQAVH jqavh) {
        return this.bdsState.put(HicDZW.ivfTYNl(i10), this.bdsState.get(HicDZW.ivfTYNl(i10)).getNextState(bArr, bArr2, jqavh));
    }

    public void updateState(NUIvmoc nUIvmoc, long j10, byte[] bArr, byte[] bArr2) {
        H8UuVVi h8UuVViOZ7qYn = nUIvmoc.oZ7qYn();
        int iAXYSYCVY = h8UuVViOZ7qYn.aXYSYCVY();
        long jZPJpxWz = IMpOqqn.zPJpxWz(j10, iAXYSYCVY);
        int iRjljd6i = IMpOqqn.rjljd6i(j10, iAXYSYCVY);
        JQAVH jqavh = (JQAVH) ((JQAVH.AAnYcst) new JQAVH.AAnYcst().oZ7qYn(jZPJpxWz)).mTWLV(iRjljd6i).q1ORKN();
        int i10 = (1 << iAXYSYCVY) - 1;
        if (iRjljd6i < i10) {
            if (get(0) == null || iRjljd6i == 0) {
                put(0, new MY3jR(h8UuVViOZ7qYn, bArr, bArr2, jqavh));
            }
            update(0, bArr, bArr2, jqavh);
        }
        for (int i11 = 1; i11 < nUIvmoc.aXYSYCVY(); i11++) {
            int iRjljd6i2 = IMpOqqn.rjljd6i(jZPJpxWz, iAXYSYCVY);
            jZPJpxWz = IMpOqqn.zPJpxWz(jZPJpxWz, iAXYSYCVY);
            JQAVH jqavh2 = (JQAVH) ((JQAVH.AAnYcst) ((JQAVH.AAnYcst) new JQAVH.AAnYcst().dUI84(i11)).oZ7qYn(jZPJpxWz)).mTWLV(iRjljd6i2).q1ORKN();
            if (this.bdsState.get(Integer.valueOf(i11)) == null || IMpOqqn.uYRSwDm(j10, iAXYSYCVY, i11)) {
                this.bdsState.put(Integer.valueOf(i11), new MY3jR(h8UuVViOZ7qYn, bArr, bArr2, jqavh2));
            }
            if (iRjljd6i2 < i10 && IMpOqqn.uTIfLNK0(j10, iAXYSYCVY, i11)) {
                update(i11, bArr, bArr2, jqavh2);
            }
        }
    }

    public AAnYcst withWOTSDigest(JmXmcSi jmXmcSi) {
        AAnYcst aAnYcst = new AAnYcst(this.maxIndex);
        for (Integer num : this.bdsState.keySet()) {
            aAnYcst.bdsState.put(num, this.bdsState.get(num).withWOTSDigest(jmXmcSi));
        }
        return aAnYcst;
    }

    public AAnYcst(AAnYcst aAnYcst, long j10) {
        for (Integer num : aAnYcst.bdsState.keySet()) {
            this.bdsState.put(num, new MY3jR(aAnYcst.bdsState.get(num)));
        }
        this.maxIndex = j10;
    }

    public AAnYcst(NUIvmoc nUIvmoc, long j10, byte[] bArr, byte[] bArr2) {
        this.maxIndex = (1 << nUIvmoc.eszJ2B0a()) - 1;
        for (long j11 = 0; j11 < j10; j11++) {
            updateState(nUIvmoc, j11, bArr, bArr2);
        }
    }
}
