package p488pt;

import java.security.KeyFactorySpi;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Set;
import org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter;
import p211gr.JmXmcSi;
import p486pr.VI3TfJlk;
import p696wr.O0DWnU;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MY3jR extends KeyFactorySpi implements AsymmetricKeyInfoConverter {
    public final JmXmcSi aXYSYCVY;
    public final Set eszJ2B0a;

    public MY3jR(JmXmcSi jmXmcSi) {
        this.aXYSYCVY = jmXmcSi;
        this.eszJ2B0a = null;
    }

    @Override // java.security.KeyFactorySpi
    public PrivateKey engineGeneratePrivate(KeySpec keySpec) throws InvalidKeySpecException {
        if (keySpec instanceof PKCS8EncodedKeySpec) {
            try {
                VI3TfJlk vI3TfJlkIvfTYNl = VI3TfJlk.ivfTYNl(((PKCS8EncodedKeySpec) keySpec).getEncoded());
                eszJ2B0a(vI3TfJlkIvfTYNl.qLLw0g().zDWsfFRp());
                return generatePrivate(vI3TfJlkIvfTYNl);
            } catch (Exception e10) {
                throw new InvalidKeySpecException(e10.toString());
            }
        }
        throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
    }

    @Override // java.security.KeyFactorySpi
    public PublicKey engineGeneratePublic(KeySpec keySpec) throws InvalidKeySpecException {
        if (keySpec instanceof X509EncodedKeySpec) {
            try {
                O0DWnU o0DWnUIvfTYNl = O0DWnU.ivfTYNl(((X509EncodedKeySpec) keySpec).getEncoded());
                eszJ2B0a(o0DWnUIvfTYNl.zDWsfFRp().zDWsfFRp());
                return generatePublic(o0DWnUIvfTYNl);
            } catch (Exception e10) {
                throw new InvalidKeySpecException(e10.toString());
            }
        }
        throw new InvalidKeySpecException("Unknown key specification: " + keySpec + ".");
    }

    public final void eszJ2B0a(JmXmcSi jmXmcSi) throws InvalidKeySpecException {
        JmXmcSi jmXmcSi2 = this.aXYSYCVY;
        if (jmXmcSi2 != null) {
            if (jmXmcSi2.mTWLV(jmXmcSi)) {
                return;
            }
            throw new InvalidKeySpecException("incorrect algorithm OID for key: " + jmXmcSi);
        }
        if (this.eszJ2B0a.contains(jmXmcSi)) {
            return;
        }
        throw new InvalidKeySpecException("incorrect algorithm OID for key: " + jmXmcSi);
    }

    public MY3jR(Set set) {
        this.aXYSYCVY = null;
        this.eszJ2B0a = set;
    }
}
