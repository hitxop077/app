package p152et;

import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashSet;
import java.util.Set;
import p211gr.JmXmcSi;
import p486pr.VI3TfJlk;
import p696wr.O0DWnU;

/* JADX INFO: loaded from: classes5.dex */
public class RFQ3AA8 extends p488pt.MY3jR {
    public static final Set eLbhX59K;

    public static class AAnYcst extends RFQ3AA8 {
        public AAnYcst() {
            super(p272ir.MY3jR.tLvuDX9);
        }
    }

    public static class MY3jR extends RFQ3AA8 {
        public MY3jR() {
            super(p272ir.MY3jR.pCNha);
        }
    }

    /* JADX INFO: renamed from: et.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    public static class C1352RFQ3AA8 extends RFQ3AA8 {
        public C1352RFQ3AA8() {
            super(p272ir.MY3jR.dSqtT);
        }
    }

    static {
        HashSet hashSet = new HashSet();
        eLbhX59K = hashSet;
        hashSet.add(p272ir.MY3jR.pCNha);
        hashSet.add(p272ir.MY3jR.tLvuDX9);
        hashSet.add(p272ir.MY3jR.dSqtT);
        hashSet.add(p272ir.MY3jR.owktvLvb);
        hashSet.add(p272ir.MY3jR.jAMNa31d);
        hashSet.add(p272ir.MY3jR.iH2Sq1o7);
    }

    public RFQ3AA8() {
        super(eLbhX59K);
    }

    @Override // java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (key instanceof p152et.MY3jR) {
            if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new PKCS8EncodedKeySpec(key.getEncoded());
            }
        } else {
            if (!(key instanceof p152et.AAnYcst)) {
                throw new InvalidKeySpecException("Unsupported key type: " + key.getClass() + ".");
            }
            if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new X509EncodedKeySpec(key.getEncoded());
            }
        }
        throw new InvalidKeySpecException("Unknown key specification: " + cls + ".");
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        if ((key instanceof p152et.MY3jR) || (key instanceof p152et.AAnYcst)) {
            return key;
        }
        throw new InvalidKeyException("Unsupported key type");
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    public PrivateKey generatePrivate(VI3TfJlk vI3TfJlk) {
        return new p152et.MY3jR(vI3TfJlk);
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    public PublicKey generatePublic(O0DWnU o0DWnU) {
        return new p152et.AAnYcst(o0DWnU);
    }

    public RFQ3AA8(JmXmcSi jmXmcSi) {
        super(jmXmcSi);
    }
}
