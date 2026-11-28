package org.bouncycastle.crypto.ec;

import Or.PGzD6265;
import org.bouncycastle.crypto.JQAVH;
import p638us.HicDZW;
import p638us.N1vNRFSd;
import p638us.RFQ3AA8;

/* JADX INFO: loaded from: classes5.dex */
public class ECElGamalDecryptor implements ECDecryptor {
    private PGzD6265 key;

    @Override // org.bouncycastle.crypto.ec.ECDecryptor
    public HicDZW decrypt(ECPair eCPair) {
        PGzD6265 pGzD6265 = this.key;
        if (pGzD6265 == null) {
            throw new IllegalStateException("ECElGamalDecryptor not initialised");
        }
        N1vNRFSd n1vNRFSdEszJ2B0a = pGzD6265.aXYSYCVY().eszJ2B0a();
        return RFQ3AA8.eszJ2B0a(n1vNRFSdEszJ2B0a, eCPair.getY()).z3luKc(RFQ3AA8.eszJ2B0a(n1vNRFSdEszJ2B0a, eCPair.getX()).eImdmIyv(this.key.eLbhX59K())).eTQUrp();
    }

    @Override // org.bouncycastle.crypto.ec.ECDecryptor
    public void init(JQAVH jqavh) {
        if (!(jqavh instanceof PGzD6265)) {
            throw new IllegalArgumentException("ECPrivateKeyParameters are required for decryption.");
        }
        this.key = (PGzD6265) jqavh;
    }
}
