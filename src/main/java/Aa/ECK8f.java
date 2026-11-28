package Aa;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class ECK8f extends CWlPQz9u {
    public long kEFka3;

    public ECK8f(VVpVRy vVpVRy, int i10, int i11) {
        super(vVpVRy, i10, i11);
    }

    @Override // Aa.CWlPQz9u, Aa.MY3jR
    public long akPTh9t(int i10) {
        return AL02fFI.qLLw0g(g6RGH0(i10));
    }

    @Override // Aa.CWlPQz9u, Aa.MY3jR
    public void baBvqf(int i10, int i11) {
        AL02fFI.oyaOvpOs(g6RGH0(i10), i11);
    }

    @Override // Aa.CWlPQz9u, Aa.MY3jR
    public byte bzHsCEa(int i10) {
        return AL02fFI.aXYSYCVY(g6RGH0(i10));
    }

    @Override // Aa.CWlPQz9u, Aa.Bv3FS
    public Bv3FS copy(int i10, int i11) {
        return AL02fFI.eszJ2B0a(this, g6RGH0(i10), i10, i11);
    }

    @Override // Aa.CWlPQz9u, Aa.MY3jR
    public short dhljW(int i10) {
        return AL02fFI.yxejkub(g6RGH0(i10));
    }

    public final long g6RGH0(int i10) {
        return this.kEFka3 + ((long) i10);
    }

    @Override // Aa.MY3jR
    public O0DWnU gGesuy64() {
        return p269io.netty.util.internal.U080F.htsFy() ? new VX4rr(this) : super.gGesuy64();
    }

    @Override // Aa.CWlPQz9u, Aa.MY3jR, Aa.Bv3FS
    public byte getByte(int i10) {
        cn2fu(i10);
        return bzHsCEa(i10);
    }

    @Override // Aa.CWlPQz9u, Aa.Bv3FS
    public Bv3FS getBytes(int i10, Bv3FS bv3FS, int i11, int i12) {
        AL02fFI.zDWsfFRp(this, g6RGH0(i10), i10, bv3FS, i11, i12);
        return this;
    }

    @Override // Aa.CWlPQz9u, Aa.MY3jR, Aa.Bv3FS
    public int getInt(int i10) {
        qCP0O(i10, 4);
        return kOOHmYh(i10);
    }

    @Override // Aa.CWlPQz9u, Aa.MY3jR, Aa.Bv3FS
    public long getLong(int i10) {
        qCP0O(i10, 8);
        return akPTh9t(i10);
    }

    @Override // Aa.CWlPQz9u, Aa.MY3jR, Aa.Bv3FS
    public short getShort(int i10) {
        qCP0O(i10, 2);
        return oqgjooY(i10);
    }

    @Override // Aa.CWlPQz9u, Aa.MY3jR, Aa.Bv3FS
    public int getUnsignedMedium(int i10) {
        qCP0O(i10, 3);
        return pXVfQS(i10);
    }

    @Override // Aa.CWlPQz9u, Aa.Bv3FS
    public boolean hasMemoryAddress() {
        return true;
    }

    @Override // Aa.CWlPQz9u
    public void ixFdeR(int i10, ByteBuffer byteBuffer, boolean z10) {
        AL02fFI.ivfTYNl(this, g6RGH0(i10), i10, byteBuffer);
    }

    @Override // Aa.CWlPQz9u, Aa.MY3jR
    public int kOOHmYh(int i10) {
        return AL02fFI.dUI84(g6RGH0(i10));
    }

    @Override // Aa.CWlPQz9u, Aa.Bv3FS
    public long memoryAddress() {
        sgCXktTD();
        return this.kEFka3;
    }

    @Override // Aa.CWlPQz9u, Aa.MY3jR
    public void oFBLnx7(int i10, int i11) {
        AL02fFI.eTQUrp(g6RGH0(i10), i11);
    }

    @Override // Aa.CWlPQz9u, Aa.MY3jR
    public short oqgjooY(int i10) {
        return AL02fFI.uTIfLNK0(g6RGH0(i10));
    }

    @Override // Aa.CWlPQz9u, Aa.MY3jR
    public int pXVfQS(int i10) {
        return AL02fFI.rJCQt16(g6RGH0(i10));
    }

    @Override // Aa.CWlPQz9u, Aa.MY3jR, Aa.Bv3FS
    public Bv3FS setByte(int i10, int i11) {
        cn2fu(i10);
        baBvqf(i10, i11);
        return this;
    }

    @Override // Aa.CWlPQz9u, Aa.Bv3FS
    public Bv3FS setBytes(int i10, Bv3FS bv3FS, int i11, int i12) {
        AL02fFI.bsO5Vo(this, g6RGH0(i10), i10, bv3FS, i11, i12);
        return this;
    }

    @Override // Aa.CWlPQz9u, Aa.MY3jR, Aa.Bv3FS
    public Bv3FS setInt(int i10, int i11) {
        qCP0O(i10, 4);
        zlPyDfl(i10, i11);
        return this;
    }

    @Override // Aa.CWlPQz9u, Aa.MY3jR, Aa.Bv3FS
    public Bv3FS setShort(int i10, int i11) {
        qCP0O(i10, 2);
        oFBLnx7(i10, i11);
        return this;
    }

    @Override // Aa.CWlPQz9u, Aa.MY3jR
    public int wZvYQ(int i10) {
        return AL02fFI.rjljd6i(g6RGH0(i10));
    }

    @Override // Aa.CWlPQz9u
    public final void wzitIAJ8(ByteBuffer byteBuffer, boolean z10) {
        super.wzitIAJ8(byteBuffer, z10);
        this.kEFka3 = p269io.netty.util.internal.U080F.rtsRj(byteBuffer);
    }

    @Override // Aa.CWlPQz9u
    public void yeAakhkZ(int i10, byte[] bArr, int i11, int i12, boolean z10) {
        AL02fFI.osx7Pl0E(this, g6RGH0(i10), i10, bArr, i11, i12);
    }

    @Override // Aa.CWlPQz9u, Aa.MY3jR
    public void zlPyDfl(int i10, int i11) {
        AL02fFI.eImdmIyv(g6RGH0(i10), i11);
    }

    public ECK8f(VVpVRy vVpVRy, int i10, int i11, boolean z10) {
        super(vVpVRy, i10, i11, z10);
    }

    @Override // Aa.CWlPQz9u, Aa.Bv3FS
    public Bv3FS setBytes(int i10, byte[] bArr, int i11, int i12) {
        AL02fFI.c1pvtY(this, g6RGH0(i10), i10, bArr, i11, i12);
        return this;
    }

    @Override // Aa.CWlPQz9u, Aa.Bv3FS
    public Bv3FS setBytes(int i10, ByteBuffer byteBuffer) {
        AL02fFI.sMxPLer(this, g6RGH0(i10), i10, byteBuffer);
        return this;
    }
}
