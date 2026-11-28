package p335ks;

import java.io.IOException;
import java.security.PublicKey;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.bouncycastle.jcajce.provider.asymmetric.compositesignatures.CompositeSignaturesConstants;
import org.bouncycastle.jcajce.provider.asymmetric.compositesignatures.KeyFactorySpi;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encoding;
import p181fs.RFQ3AA8;
import p211gr.FjjWA4N;
import p211gr.JmXmcSi;
import p211gr.W7Cnq5;
import p696wr.AAnYcst;
import p696wr.O0DWnU;

/* JADX INFO: loaded from: classes5.dex */
public class LNd998w implements PublicKey {
    private final JmXmcSi algorithmIdentifier;
    private final List<PublicKey> keys;

    public LNd998w(JmXmcSi jmXmcSi, PublicKey... publicKeyArr) {
        this.algorithmIdentifier = jmXmcSi;
        if (publicKeyArr == null || publicKeyArr.length == 0) {
            throw new IllegalArgumentException("at least one public key must be provided for the composite public key");
        }
        ArrayList arrayList = new ArrayList(publicKeyArr.length);
        for (PublicKey publicKey : publicKeyArr) {
            arrayList.add(publicKey);
        }
        this.keys = Collections.unmodifiableList(arrayList);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof LNd998w) {
            LNd998w lNd998w = (LNd998w) obj;
            if (lNd998w.getAlgorithmIdentifier().mTWLV(this.algorithmIdentifier) && this.keys.equals(lNd998w.keys)) {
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
            w7Cnq5.eszJ2B0a(this.algorithmIdentifier.mTWLV(RFQ3AA8.sVizei) ? O0DWnU.ivfTYNl(this.keys.get(i10).getEncoded()) : O0DWnU.ivfTYNl(this.keys.get(i10).getEncoded()).dUI84());
        }
        try {
            return new O0DWnU(new AAnYcst(this.algorithmIdentifier), new FjjWA4N(w7Cnq5)).eLbhX59K(ASN1Encoding.DER);
        } catch (IOException e10) {
            throw new IllegalStateException("unable to encode composite public key: " + e10.getMessage());
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public List<PublicKey> getPublicKeys() {
        return this.keys;
    }

    public int hashCode() {
        return this.keys.hashCode();
    }

    public LNd998w(O0DWnU o0DWnU) {
        try {
            if (!Arrays.asList(CompositeSignaturesConstants.supportedIdentifiers).contains(o0DWnU.zDWsfFRp().zDWsfFRp())) {
                throw new IllegalStateException("unable to create CompositePublicKey from SubjectPublicKeyInfo");
            }
            LNd998w lNd998w = (LNd998w) new KeyFactorySpi().generatePublic(o0DWnU);
            if (lNd998w == null) {
                throw new IllegalStateException("unable to create CompositePublicKey from SubjectPublicKeyInfo");
            }
            this.keys = lNd998w.getPublicKeys();
            this.algorithmIdentifier = lNd998w.getAlgorithmIdentifier();
        } catch (IOException e10) {
            throw new IllegalStateException(e10.getMessage(), e10);
        }
    }

    public LNd998w(PublicKey... publicKeyArr) {
        this(RFQ3AA8.sVizei, publicKeyArr);
    }
}
