package org.bouncycastle.jcajce.provider.symmetric.util;

import Or.Db8eU7XV;
import Or.VX4rr;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.interfaces.PBEKey;
import javax.crypto.spec.PBEKeySpec;
import javax.security.auth.Destroyable;
import org.bouncycastle.crypto.JQAVH;
import org.bouncycastle.crypto.RNKsLmd;
import p211gr.JmXmcSi;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class BCPBEKey implements PBEKey, Destroyable {
    String algorithm;
    int digest;
    private final AtomicBoolean hasBeenDestroyed;
    private final int iterationCount;
    int ivSize;
    int keySize;
    JmXmcSi oid;
    private final JQAVH param;
    private final char[] password;
    private final byte[] salt;
    boolean tryWrong;
    int type;

    public BCPBEKey(String str, JmXmcSi jmXmcSi, int i10, int i11, int i12, int i13, PBEKeySpec pBEKeySpec, JQAVH jqavh) {
        this.hasBeenDestroyed = new AtomicBoolean(false);
        this.tryWrong = false;
        this.algorithm = str;
        this.oid = jmXmcSi;
        this.type = i10;
        this.digest = i11;
        this.keySize = i12;
        this.ivSize = i13;
        this.password = pBEKeySpec.getPassword();
        this.iterationCount = pBEKeySpec.getIterationCount();
        this.salt = pBEKeySpec.getSalt();
        this.param = jqavh;
    }

    public static void checkDestroyed(Destroyable destroyable) {
        if (destroyable.isDestroyed()) {
            throw new IllegalStateException("key has been destroyed");
        }
    }

    @Override // javax.security.auth.Destroyable
    public void destroy() {
        if (this.hasBeenDestroyed.getAndSet(true)) {
            return;
        }
        char[] cArr = this.password;
        if (cArr != null) {
            MY3jR.nyeBEo(cArr, (char) 0);
        }
        byte[] bArr = this.salt;
        if (bArr != null) {
            MY3jR.mK94T(bArr, (byte) 0);
        }
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        String str = this.algorithm;
        checkDestroyed(this);
        return str;
    }

    public int getDigest() {
        int i10 = this.digest;
        checkDestroyed(this);
        return i10;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        byte[] bArrPKCS5PasswordToUTF8Bytes;
        JQAVH jqavhAXYSYCVY = this.param;
        if (jqavhAXYSYCVY != null) {
            if (jqavhAXYSYCVY instanceof Db8eU7XV) {
                jqavhAXYSYCVY = ((Db8eU7XV) jqavhAXYSYCVY).aXYSYCVY();
            }
            bArrPKCS5PasswordToUTF8Bytes = ((VX4rr) jqavhAXYSYCVY).aXYSYCVY();
        } else {
            int i10 = this.type;
            if (i10 == 2) {
                bArrPKCS5PasswordToUTF8Bytes = RNKsLmd.PKCS12PasswordToBytes(this.password);
            } else {
                bArrPKCS5PasswordToUTF8Bytes = i10 == 5 ? RNKsLmd.PKCS5PasswordToUTF8Bytes(this.password) : RNKsLmd.PKCS5PasswordToBytes(this.password);
            }
        }
        checkDestroyed(this);
        return bArrPKCS5PasswordToUTF8Bytes;
    }

    @Override // java.security.Key
    public String getFormat() {
        checkDestroyed(this);
        return "RAW";
    }

    @Override // javax.crypto.interfaces.PBEKey
    public int getIterationCount() {
        int i10 = this.iterationCount;
        checkDestroyed(this);
        return i10;
    }

    public int getIvSize() {
        int i10 = this.ivSize;
        checkDestroyed(this);
        return i10;
    }

    public int getKeySize() {
        int i10 = this.keySize;
        checkDestroyed(this);
        return i10;
    }

    public JmXmcSi getOID() {
        JmXmcSi jmXmcSi = this.oid;
        checkDestroyed(this);
        return jmXmcSi;
    }

    public JQAVH getParam() {
        JQAVH jqavh = this.param;
        checkDestroyed(this);
        return jqavh;
    }

    @Override // javax.crypto.interfaces.PBEKey
    public char[] getPassword() {
        char[] cArrZPJpxWz = MY3jR.zPJpxWz(this.password);
        checkDestroyed(this);
        if (cArrZPJpxWz != null) {
            return cArrZPJpxWz;
        }
        throw new IllegalStateException("no password available");
    }

    @Override // javax.crypto.interfaces.PBEKey
    public byte[] getSalt() {
        byte[] bArrOZ7qYn = MY3jR.oZ7qYn(this.salt);
        checkDestroyed(this);
        return bArrOZ7qYn;
    }

    public int getType() {
        int i10 = this.type;
        checkDestroyed(this);
        return i10;
    }

    @Override // javax.security.auth.Destroyable
    public boolean isDestroyed() {
        return this.hasBeenDestroyed.get();
    }

    public void setTryWrongPKCS12Zero(boolean z10) {
        this.tryWrong = z10;
    }

    public boolean shouldTryWrongPKCS12() {
        return this.tryWrong;
    }

    public BCPBEKey(String str, JQAVH jqavh) {
        this.hasBeenDestroyed = new AtomicBoolean(false);
        this.tryWrong = false;
        this.algorithm = str;
        this.param = jqavh;
        this.password = null;
        this.iterationCount = -1;
        this.salt = null;
    }
}
