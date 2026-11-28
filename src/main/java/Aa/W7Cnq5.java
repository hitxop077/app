package Aa;

import java.nio.ByteOrder;
import kotlin.UShort;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class W7Cnq5 extends O0DWnU {
    public final boolean gmzPK;
    public final MY3jR zYD7SXW6;

    public W7Cnq5(MY3jR mY3jR) {
        super(mY3jR);
        this.zYD7SXW6 = mY3jR;
        this.gmzPK = p269io.netty.util.internal.U080F.nyeBEo == (order() == ByteOrder.BIG_ENDIAN);
    }

    public abstract void akPTh9t(MY3jR mY3jR, int i10, int i11);

    public abstract int bzHsCEa(MY3jR mY3jR, int i10);

    @Override // Aa.O0DWnU, Aa.Bv3FS
    public final int getInt(int i10) {
        this.zYD7SXW6.qCP0O(i10, 4);
        int iBzHsCEa = bzHsCEa(this.zYD7SXW6, i10);
        return this.gmzPK ? iBzHsCEa : Integer.reverseBytes(iBzHsCEa);
    }

    @Override // Aa.O0DWnU, Aa.Bv3FS
    public final long getLong(int i10) {
        this.zYD7SXW6.qCP0O(i10, 8);
        long jKOOHmYh = kOOHmYh(this.zYD7SXW6, i10);
        return this.gmzPK ? jKOOHmYh : Long.reverseBytes(jKOOHmYh);
    }

    @Override // Aa.O0DWnU, Aa.Bv3FS
    public final short getShort(int i10) {
        this.zYD7SXW6.qCP0O(i10, 2);
        short sWZvYQ = wZvYQ(this.zYD7SXW6, i10);
        return this.gmzPK ? sWZvYQ : Short.reverseBytes(sWZvYQ);
    }

    @Override // Aa.O0DWnU, Aa.Bv3FS
    public final long getUnsignedInt(int i10) {
        return ((long) getInt(i10)) & 4294967295L;
    }

    @Override // Aa.O0DWnU, Aa.Bv3FS
    public final int getUnsignedShort(int i10) {
        return getShort(i10) & UShort.MAX_VALUE;
    }

    public abstract long kOOHmYh(MY3jR mY3jR, int i10);

    public abstract void oqgjooY(MY3jR mY3jR, int i10, short s10);

    @Override // Aa.O0DWnU, Aa.Bv3FS
    public final Bv3FS setInt(int i10, int i11) {
        this.zYD7SXW6.qCP0O(i10, 4);
        MY3jR mY3jR = this.zYD7SXW6;
        if (!this.gmzPK) {
            i11 = Integer.reverseBytes(i11);
        }
        akPTh9t(mY3jR, i10, i11);
        return this;
    }

    @Override // Aa.O0DWnU, Aa.Bv3FS
    public final Bv3FS setShort(int i10, int i11) {
        this.zYD7SXW6.qCP0O(i10, 2);
        MY3jR mY3jR = this.zYD7SXW6;
        short sReverseBytes = (short) i11;
        if (!this.gmzPK) {
            sReverseBytes = Short.reverseBytes(sReverseBytes);
        }
        oqgjooY(mY3jR, i10, sReverseBytes);
        return this;
    }

    public abstract short wZvYQ(MY3jR mY3jR, int i10);

    @Override // Aa.O0DWnU, Aa.Bv3FS
    public final Bv3FS writeInt(int i10) {
        this.zYD7SXW6.nZaGFW(4);
        MY3jR mY3jR = this.zYD7SXW6;
        int i11 = mY3jR.vo5p9AUA;
        if (!this.gmzPK) {
            i10 = Integer.reverseBytes(i10);
        }
        akPTh9t(mY3jR, i11, i10);
        this.zYD7SXW6.vo5p9AUA += 4;
        return this;
    }

    @Override // Aa.O0DWnU, Aa.Bv3FS
    public final Bv3FS writeShort(int i10) {
        this.zYD7SXW6.nZaGFW(2);
        MY3jR mY3jR = this.zYD7SXW6;
        int i11 = mY3jR.vo5p9AUA;
        short sReverseBytes = (short) i10;
        if (!this.gmzPK) {
            sReverseBytes = Short.reverseBytes(sReverseBytes);
        }
        oqgjooY(mY3jR, i11, sReverseBytes);
        this.zYD7SXW6.vo5p9AUA += 2;
        return this;
    }
}
