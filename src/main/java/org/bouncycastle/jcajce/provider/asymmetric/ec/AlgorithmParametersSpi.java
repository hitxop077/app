package org.bouncycastle.jcajce.provider.asymmetric.ec;

import com.google.android.exoplayer2.WRf.SMGb;
import java.io.IOException;
import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p211gr.Gyx10a;
import p211gr.JmXmcSi;
import p211gr.ROakya;
import p577ss.LNd998w;
import p577ss.N1vNRFSd;
import p725xr.GU39Hcg;
import p725xr.JQAVH;
import p725xr.RFQ3AA8;
import p725xr.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class AlgorithmParametersSpi extends java.security.AlgorithmParametersSpi {
    private String curveName;
    private ECParameterSpec ecParameterSpec;

    @Override // java.security.AlgorithmParametersSpi
    public byte[] engineGetEncoded() throws IOException {
        return engineGetEncoded("ASN.1");
    }

    @Override // java.security.AlgorithmParametersSpi
    public <T extends AlgorithmParameterSpec> T engineGetParameterSpec(Class<T> cls) throws InvalidParameterSpecException {
        if (ECParameterSpec.class.isAssignableFrom(cls) || cls == AlgorithmParameterSpec.class) {
            return this.ecParameterSpec;
        }
        if (ECGenParameterSpec.class.isAssignableFrom(cls)) {
            String str = this.curveName;
            if (str != null) {
                JmXmcSi namedCurveOid = ECUtil.getNamedCurveOid(str);
                return namedCurveOid != null ? new ECGenParameterSpec(namedCurveOid.d3penA()) : new ECGenParameterSpec(this.curveName);
            }
            JmXmcSi namedCurveOid2 = ECUtil.getNamedCurveOid(EC5Util.convertSpec(this.ecParameterSpec));
            if (namedCurveOid2 != null) {
                return new ECGenParameterSpec(namedCurveOid2.d3penA());
            }
        }
        throw new InvalidParameterSpecException("EC AlgorithmParameters cannot convert to " + cls.getName());
    }

    @Override // java.security.AlgorithmParametersSpi
    public void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
        if (!(algorithmParameterSpec instanceof ECGenParameterSpec)) {
            if (algorithmParameterSpec instanceof ECParameterSpec) {
                this.curveName = algorithmParameterSpec instanceof LNd998w ? ((LNd998w) algorithmParameterSpec).eLbhX59K() : null;
                this.ecParameterSpec = (ECParameterSpec) algorithmParameterSpec;
                return;
            } else {
                throw new InvalidParameterSpecException("AlgorithmParameterSpec class not recognized: " + algorithmParameterSpec.getClass().getName());
            }
        }
        ECGenParameterSpec eCGenParameterSpec = (ECGenParameterSpec) algorithmParameterSpec;
        GU39Hcg domainParametersFromGenSpec = ECUtils.getDomainParametersFromGenSpec(eCGenParameterSpec, BouncyCastleProvider.CONFIGURATION);
        if (domainParametersFromGenSpec != null) {
            this.curveName = eCGenParameterSpec.getName();
            ECParameterSpec eCParameterSpecConvertToSpec = EC5Util.convertToSpec(domainParametersFromGenSpec);
            this.ecParameterSpec = new LNd998w(this.curveName, eCParameterSpecConvertToSpec.getCurve(), eCParameterSpecConvertToSpec.getGenerator(), eCParameterSpecConvertToSpec.getOrder(), BigInteger.valueOf(eCParameterSpecConvertToSpec.getCofactor()));
        } else {
            throw new InvalidParameterSpecException("EC curve name not recognized: " + eCGenParameterSpec.getName());
        }
    }

    @Override // java.security.AlgorithmParametersSpi
    public String engineToString() {
        return "EC Parameters";
    }

    public boolean isASN1FormatString(String str) {
        return str == null || str.equals("ASN.1");
    }

    @Override // java.security.AlgorithmParametersSpi
    public byte[] engineGetEncoded(String str) throws IOException {
        XbU7b xbU7b;
        if (!isASN1FormatString(str)) {
            throw new IOException("Unknown parameters format in AlgorithmParameters object: " + str);
        }
        ECParameterSpec eCParameterSpec = this.ecParameterSpec;
        if (eCParameterSpec == null) {
            xbU7b = new XbU7b((Gyx10a) ROakya.vo5p9AUA);
        } else {
            String str2 = this.curveName;
            if (str2 != null) {
                xbU7b = new XbU7b(ECUtil.getNamedCurveOid(str2));
            } else {
                N1vNRFSd n1vNRFSdConvertSpec = EC5Util.convertSpec(eCParameterSpec);
                xbU7b = new XbU7b(new GU39Hcg(n1vNRFSdConvertSpec.eszJ2B0a(), new JQAVH(n1vNRFSdConvertSpec.aXYSYCVY(), false), n1vNRFSdConvertSpec.zDWsfFRp(), n1vNRFSdConvertSpec.eLbhX59K(), n1vNRFSdConvertSpec.ivfTYNl()));
            }
        }
        return xbU7b.getEncoded();
    }

    @Override // java.security.AlgorithmParametersSpi
    public void engineInit(byte[] bArr) throws IOException {
        engineInit(bArr, "ASN.1");
    }

    @Override // java.security.AlgorithmParametersSpi
    public void engineInit(byte[] bArr, String str) throws IOException {
        if (!isASN1FormatString(str)) {
            throw new IOException(SMGb.LpaxslOK + str);
        }
        XbU7b xbU7bZDWsfFRp = XbU7b.zDWsfFRp(bArr);
        p638us.N1vNRFSd curve = EC5Util.getCurve(BouncyCastleProvider.CONFIGURATION, xbU7bZDWsfFRp);
        if (xbU7bZDWsfFRp.qLLw0g()) {
            JmXmcSi jmXmcSiSgXstV = JmXmcSi.sgXstV(xbU7bZDWsfFRp.ivfTYNl());
            String strIvfTYNl = RFQ3AA8.ivfTYNl(jmXmcSiSgXstV);
            this.curveName = strIvfTYNl;
            if (strIvfTYNl == null) {
                this.curveName = jmXmcSiSgXstV.d3penA();
            }
        }
        this.ecParameterSpec = EC5Util.convertToSpec(xbU7bZDWsfFRp, curve);
    }
}
