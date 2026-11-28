package p021ai.protectt.app.security.attestation;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.cert.CertificateParsingException;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.internal.LongCompanionObject;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Boolean;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encodable;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Enumerated;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1InputStream;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Integer;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1OctetString;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Primitive;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Sequence;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Set;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.DEROctetString;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Asn1Utils {
    private static int bigIntegerToInt(BigInteger bigInteger) throws CertificateParsingException {
        if (bigInteger.compareTo(BigInteger.valueOf(2147483647L)) > 0 || bigInteger.compareTo(BigInteger.ZERO) < 0) {
            throw new CertificateParsingException("INTEGER out of bounds");
        }
        return bigInteger.intValue();
    }

    private static long bigIntegerToLong(BigInteger bigInteger) throws CertificateParsingException {
        if (bigInteger.compareTo(BigInteger.valueOf(LongCompanionObject.MAX_VALUE)) > 0 || bigInteger.compareTo(BigInteger.ZERO) < 0) {
            throw new CertificateParsingException("INTEGER out of bounds");
        }
        return bigInteger.longValue();
    }

    public static ASN1Encodable getAsn1EncodableFromBytes(byte[] bArr) throws CertificateParsingException {
        try {
            ASN1InputStream aSN1InputStream = new ASN1InputStream(bArr);
            try {
                ASN1Primitive object = aSN1InputStream.readObject();
                aSN1InputStream.close();
                return object;
            } catch (Throwable th2) {
                try {
                    aSN1InputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IOException e10) {
            throw new CertificateParsingException("Failed to parse Encodable", e10);
        }
    }

    public static ASN1Sequence getAsn1SequenceFromBytes(byte[] bArr) throws CertificateParsingException {
        try {
            ASN1InputStream aSN1InputStream = new ASN1InputStream(bArr);
            try {
                ASN1Sequence asn1SequenceFromStream = getAsn1SequenceFromStream(aSN1InputStream);
                aSN1InputStream.close();
                return asn1SequenceFromStream;
            } catch (Throwable th2) {
                try {
                    aSN1InputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IOException e10) {
            throw new CertificateParsingException("Failed to parse SEQUENCE", e10);
        }
    }

    public static ASN1Sequence getAsn1SequenceFromStream(ASN1InputStream aSN1InputStream) throws CertificateParsingException, IOException {
        ASN1Primitive object = aSN1InputStream.readObject();
        if (!(object instanceof ASN1OctetString)) {
            throw new CertificateParsingException("Expected octet stream, found ".concat(object.getClass().getName()));
        }
        ASN1InputStream aSN1InputStream2 = new ASN1InputStream(((ASN1OctetString) object).getOctets());
        try {
            ASN1Primitive object2 = aSN1InputStream2.readObject();
            if (!(object2 instanceof ASN1Sequence)) {
                throw new CertificateParsingException("Expected sequence, found ".concat(object2.getClass().getName()));
            }
            ASN1Sequence aSN1Sequence = (ASN1Sequence) object2;
            aSN1InputStream2.close();
            return aSN1Sequence;
        } catch (Throwable th2) {
            try {
                aSN1InputStream2.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public static boolean getBooleanFromAsn1(ASN1Encodable aSN1Encodable) throws CertificateParsingException {
        if (!(aSN1Encodable instanceof ASN1Boolean)) {
            throw new CertificateParsingException("Expected boolean, found ".concat(aSN1Encodable.getClass().getName()));
        }
        ASN1Boolean aSN1Boolean = (ASN1Boolean) aSN1Encodable;
        if (aSN1Boolean.equals((ASN1Primitive) ASN1Boolean.TRUE)) {
            return true;
        }
        if (aSN1Boolean.equals((ASN1Primitive) ASN1Boolean.FALSE)) {
            return false;
        }
        throw new CertificateParsingException("DER-encoded boolean values must contain either 0x00 or 0xFF");
    }

    public static byte[] getByteArrayFromAsn1(ASN1Encodable aSN1Encodable) throws CertificateParsingException {
        if (aSN1Encodable == null || !(aSN1Encodable instanceof DEROctetString)) {
            throw new CertificateParsingException("Expected DEROctetString");
        }
        return ((ASN1OctetString) aSN1Encodable).getOctets();
    }

    public static Date getDateFromAsn1(ASN1Primitive aSN1Primitive) throws CertificateParsingException {
        return new Date(getLongFromAsn1(aSN1Primitive).longValue());
    }

    public static int getIntegerFromAsn1(ASN1Encodable aSN1Encodable) throws CertificateParsingException {
        if (aSN1Encodable instanceof ASN1Integer) {
            return bigIntegerToInt(((ASN1Integer) aSN1Encodable).getValue());
        }
        if (aSN1Encodable instanceof ASN1Enumerated) {
            return bigIntegerToInt(((ASN1Enumerated) aSN1Encodable).getValue());
        }
        throw new CertificateParsingException("Integer value expected, " + aSN1Encodable.getClass().getName() + " found.");
    }

    public static Set<Integer> getIntegersFromAsn1Set(ASN1Encodable aSN1Encodable) throws CertificateParsingException {
        if (!(aSN1Encodable instanceof ASN1Set)) {
            throw new CertificateParsingException("Expected set, found ".concat(aSN1Encodable.getClass().getName()));
        }
        HashSet hashSet = new HashSet();
        Enumeration objects = ((ASN1Set) aSN1Encodable).getObjects();
        while (objects.hasMoreElements()) {
            hashSet.add(Integer.valueOf(getIntegerFromAsn1((ASN1Integer) objects.nextElement())));
        }
        return MY3jR.eszJ2B0a(hashSet);
    }

    public static Long getLongFromAsn1(ASN1Encodable aSN1Encodable) throws CertificateParsingException {
        if (aSN1Encodable instanceof ASN1Integer) {
            return Long.valueOf(bigIntegerToLong(((ASN1Integer) aSN1Encodable).getValue()));
        }
        throw new CertificateParsingException("Integer value expected, " + aSN1Encodable.getClass().getName() + " found.");
    }

    public static String getStringFromAsn1OctetStreamAssumingUTF8(ASN1Encodable aSN1Encodable) throws CertificateParsingException, UnsupportedEncodingException {
        if (aSN1Encodable instanceof ASN1OctetString) {
            return new String(((ASN1OctetString) aSN1Encodable).getOctets(), StandardCharsets.UTF_8);
        }
        throw new CertificateParsingException("Expected octet string, found ".concat(aSN1Encodable.getClass().getName()));
    }
}
