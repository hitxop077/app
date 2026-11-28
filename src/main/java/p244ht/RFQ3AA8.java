package p244ht;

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
import p486pr.VI3TfJlk;
import p488pt.MY3jR;
import p696wr.O0DWnU;

/* JADX INFO: loaded from: classes5.dex */
public class RFQ3AA8 extends MY3jR {
    public static final Set eLbhX59K;

    static {
        HashSet hashSet = new HashSet();
        eLbhX59K = hashSet;
        hashSet.add(p272ir.MY3jR.nMgzJAb);
        hashSet.add(p272ir.MY3jR.wbdsoq);
        hashSet.add(p272ir.MY3jR.rjEcYLh);
        hashSet.add(p272ir.MY3jR.pOWyalWZ);
        hashSet.add(p272ir.MY3jR.cSLNcU);
        hashSet.add(p272ir.MY3jR.hLnhOuCL);
    }

    public RFQ3AA8() {
        super(eLbhX59K);
    }

    @Override // java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (key instanceof MY3jR) {
            if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new PKCS8EncodedKeySpec(key.getEncoded());
            }
        } else {
            if (!(key instanceof AAnYcst)) {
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
        if ((key instanceof MY3jR) || (key instanceof AAnYcst)) {
            return key;
        }
        throw new InvalidKeyException("Unsupported key type");
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    public PrivateKey generatePrivate(VI3TfJlk vI3TfJlk) {
        return new MY3jR(vI3TfJlk);
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    public PublicKey generatePublic(O0DWnU o0DWnU) {
        return new AAnYcst(o0DWnU);
    }
}
