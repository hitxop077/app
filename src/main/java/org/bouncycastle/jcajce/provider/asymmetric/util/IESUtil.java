package org.bouncycastle.jcajce.provider.asymmetric.util;

import org.bouncycastle.crypto.N1vNRFSd;
import org.bouncycastle.crypto.W7Cnq5;
import p577ss.VI3TfJlk;

/* JADX INFO: loaded from: classes5.dex */
public class IESUtil {
    public static VI3TfJlk guessParameterSpec(W7Cnq5 w7Cnq5, byte[] bArr) {
        if (w7Cnq5 == null) {
            return new VI3TfJlk(null, null, 128);
        }
        N1vNRFSd n1vNRFSdZDWsfFRp = w7Cnq5.zDWsfFRp();
        if (n1vNRFSdZDWsfFRp.getAlgorithmName().equals("DES") || n1vNRFSdZDWsfFRp.getAlgorithmName().equals("RC2") || n1vNRFSdZDWsfFRp.getAlgorithmName().equals("RC5-32") || n1vNRFSdZDWsfFRp.getAlgorithmName().equals("RC5-64")) {
            return new VI3TfJlk(null, null, 64, 64, bArr);
        }
        if (n1vNRFSdZDWsfFRp.getAlgorithmName().equals("SKIPJACK")) {
            return new VI3TfJlk(null, null, 80, 80, bArr);
        }
        return n1vNRFSdZDWsfFRp.getAlgorithmName().equals("GOST28147") ? new VI3TfJlk(null, null, 256, 256, bArr) : new VI3TfJlk(null, null, 128, 128, bArr);
    }
}
