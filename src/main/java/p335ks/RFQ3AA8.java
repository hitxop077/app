package p335ks;

import java.io.IOException;
import java.security.PrivateKey;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.bouncycastle.jcajce.provider.asymmetric.compositesignatures.CompositeSignaturesConstants;
import org.bouncycastle.jcajce.provider.asymmetric.compositesignatures.KeyFactorySpi;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encoding;
import p211gr.FjjWA4N;
import p211gr.JmXmcSi;
import p211gr.W7Cnq5;
import p486pr.VI3TfJlk;
import p696wr.AAnYcst;
import wt.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class RFQ3AA8 implements PrivateKey {
    private JmXmcSi algorithmIdentifier;
    private final List<PrivateKey> keys;

    public RFQ3AA8(JmXmcSi jmXmcSi, PrivateKey... privateKeyArr) {
        this.algorithmIdentifier = jmXmcSi;
        if (privateKeyArr == null || privateKeyArr.length == 0) {
            throw new IllegalArgumentException("at least one private key must be provided for the composite private key");
        }
        ArrayList arrayList = new ArrayList(privateKeyArr.length);
        for (PrivateKey privateKey : privateKeyArr) {
            arrayList.add(privateKey);
        }
        this.keys = Collections.unmodifiableList(arrayList);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof RFQ3AA8) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            if (rfq3aa8.getAlgorithmIdentifier().mTWLV(this.algorithmIdentifier) && this.keys.equals(rfq3aa8.keys)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return CompositeSignaturesConstants.ASN1IdentifierAlgorithmNameMap.get(this.algorithmIdentifier).getId();
    }

    public JmXmcSi getAlgorithmIdentifier() {
        return this.algorithmIdentifier;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        W7Cnq5 w7Cnq5 = new W7Cnq5();
        for (int i10 = 0; i10 < this.keys.size(); i10++) {
            w7Cnq5.eszJ2B0a(VI3TfJlk.ivfTYNl(this.keys.get(i10).getEncoded()));
        }
        try {
            return new VI3TfJlk(new AAnYcst(this.algorithmIdentifier), new FjjWA4N(w7Cnq5)).eLbhX59K(ASN1Encoding.DER);
        } catch (IOException e10) {
            throw new IllegalStateException("unable to encode composite private key: " + e10.getMessage());
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public List<PrivateKey> getPrivateKeys() {
        return this.keys;
    }

    public int hashCode() {
        return this.keys.hashCode();
    }

    public RFQ3AA8(VI3TfJlk vI3TfJlk) {
        try {
            if (!Arrays.asList(CompositeSignaturesConstants.supportedIdentifiers).contains(vI3TfJlk.qLLw0g().zDWsfFRp())) {
                throw new IllegalStateException("Unable to create CompositePrivateKey from PrivateKeyInfo");
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) new KeyFactorySpi().generatePrivate(vI3TfJlk);
            if (rfq3aa8 == null) {
                throw new IllegalStateException("Unable to create CompositePrivateKey from PrivateKeyInfo");
            }
            this.keys = rfq3aa8.getPrivateKeys();
            this.algorithmIdentifier = rfq3aa8.getAlgorithmIdentifier();
        } catch (IOException e10) {
            throw XbU7b.eszJ2B0a(e10.getMessage(), e10);
        }
    }

    public RFQ3AA8(PrivateKey... privateKeyArr) {
        this(p181fs.RFQ3AA8.sVizei, privateKeyArr);
    }
}
