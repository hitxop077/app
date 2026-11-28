package p021ai.protectt.app.security.attestation.bouncycastle.asn1;

import java.util.Date;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class DERUTCTime extends ASN1UTCTime {
    public DERUTCTime(byte[] bArr) {
        super(bArr);
    }

    public DERUTCTime(Date date) {
        super(date);
    }

    public DERUTCTime(String str) {
        super(str);
    }
}
