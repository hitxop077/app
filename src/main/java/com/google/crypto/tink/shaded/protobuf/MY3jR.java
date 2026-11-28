package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR implements QLaNltKD {
    protected int memoizedHashCode = 0;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AbstractC0883MY3jR implements QLaNltKD.MY3jR {
        public static PNhZ1c uTIfLNK0(QLaNltKD qLaNltKD) {
            return new PNhZ1c(qLaNltKD);
        }

        public abstract AbstractC0883MY3jR rjljd6i(MY3jR mY3jR);

        @Override // com.google.crypto.tink.shaded.protobuf.QLaNltKD.MY3jR
        /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
        public AbstractC0883MY3jR mtvoSHYx(QLaNltKD qLaNltKD) {
            if (eszJ2B0a().getClass().isInstance(qLaNltKD)) {
                return rjljd6i((MY3jR) qLaNltKD);
            }
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
    }

    public abstract int dUI84();

    @Override // com.google.crypto.tink.shaded.protobuf.QLaNltKD
    public HicDZW ivfTYNl() {
        try {
            HicDZW.GU39Hcg gU39HcgNewCodedBuilder = HicDZW.newCodedBuilder(aXYSYCVY());
            oZ7qYn(gU39HcgNewCodedBuilder.aXYSYCVY());
            return gU39HcgNewCodedBuilder.eszJ2B0a();
        } catch (IOException e10) {
            throw new RuntimeException(zPJpxWz("ByteString"), e10);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.QLaNltKD
    public byte[] osx7Pl0E() {
        try {
            byte[] bArr = new byte[aXYSYCVY()];
            Bv3FS bv3FSGOqrBax = Bv3FS.gOqrBax(bArr);
            oZ7qYn(bv3FSGOqrBax);
            bv3FSGOqrBax.zDWsfFRp();
            return bArr;
        } catch (IOException e10) {
            throw new RuntimeException(zPJpxWz("byte array"), e10);
        }
    }

    public abstract void q1ORKN(int i10);

    public PNhZ1c qLLw0g() {
        return new PNhZ1c(this);
    }

    public int rjljd6i(CuakH3s9 cuakH3s9) {
        int iDUI84 = dUI84();
        if (iDUI84 != -1) {
            return iDUI84;
        }
        int iOsx7Pl0E = cuakH3s9.osx7Pl0E(this);
        q1ORKN(iOsx7Pl0E);
        return iOsx7Pl0E;
    }

    public final String zPJpxWz(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }
}
