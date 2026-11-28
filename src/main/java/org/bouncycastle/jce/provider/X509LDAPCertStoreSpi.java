package org.bouncycastle.jce.provider;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.cert.CRLSelector;
import java.security.cert.CertSelector;
import java.security.cert.CertStoreException;
import java.security.cert.CertStoreParameters;
import java.security.cert.CertStoreSpi;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509CertSelector;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Properties;
import java.util.Set;
import javax.naming.NamingException;
import javax.naming.directory.DirContext;
import javax.naming.directory.SearchControls;
import javax.security.auth.x500.X500Principal;
import ku.XbU7b;
import p211gr.U080F;
import p487ps.LNd998w;
import p497q7.SFMiYa;
import p696wr.VI3TfJlk;
import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public class X509LDAPCertStoreSpi extends CertStoreSpi {
    private static String[] FILTER_ESCAPE_TABLE = new String[93];
    private static String LDAP_PROVIDER = null;
    private static String REFERRALS_IGNORE = null;
    private static final String SEARCH_SECURITY_LEVEL = "none";
    private static final String URL_CONTEXT_PREFIX = "com.sun.jndi.url";
    private LNd998w params;

    static {
        char c10 = 0;
        while (true) {
            String[] strArr = FILTER_ESCAPE_TABLE;
            if (c10 >= strArr.length) {
                strArr[42] = "\\2a";
                strArr[40] = "\\28";
                strArr[41] = "\\29";
                strArr[92] = "\\5c";
                strArr[0] = "\\00";
                LDAP_PROVIDER = "com.sun.jndi.ldap.LdapCtxFactory";
                REFERRALS_IGNORE = "ignore";
                return;
            }
            strArr[c10] = String.valueOf(c10);
            c10 = (char) (c10 + 1);
        }
    }

    public X509LDAPCertStoreSpi(CertStoreParameters certStoreParameters) throws InvalidAlgorithmParameterException {
        super(certStoreParameters);
        throw new InvalidAlgorithmParameterException(X509LDAPCertStoreSpi.class.getName() + ": parameter must be a " + LNd998w.class.getName() + " object\n" + certStoreParameters.toString());
    }

    private Set certSubjectSerialSearch(X509CertSelector x509CertSelector, String[] strArr, String str, String str2) throws CertStoreException {
        String name;
        String string;
        HashSet hashSet = new HashSet();
        try {
            if (x509CertSelector.getSubjectAsBytes() == null && x509CertSelector.getSubjectAsString() == null && x509CertSelector.getCertificate() == null) {
                hashSet.addAll(search(str, XbU7b.ANY_MARKER, strArr));
                return hashSet;
            }
            if (x509CertSelector.getCertificate() != null) {
                name = x509CertSelector.getCertificate().getSubjectX500Principal().getName("RFC1779");
                string = x509CertSelector.getCertificate().getSerialNumber().toString();
            } else {
                name = x509CertSelector.getSubjectAsBytes() != null ? new X500Principal(x509CertSelector.getSubjectAsBytes()).getName("RFC1779") : x509CertSelector.getSubjectAsString();
                string = null;
            }
            hashSet.addAll(search(str, XbU7b.ANY_MARKER + parseDN(name, str2) + XbU7b.ANY_MARKER, strArr));
            if (string == null) {
                return hashSet;
            }
            throw null;
        } catch (IOException e10) {
            throw new CertStoreException("exception processing selector: " + e10);
        }
    }

    private DirContext connectLDAP() throws NamingException {
        Properties properties = new Properties();
        properties.setProperty("java.naming.factory.initial", LDAP_PROVIDER);
        properties.setProperty("java.naming.batchsize", "0");
        throw null;
    }

    private String filterEncode(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder(str.length() * 2);
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            String[] strArr = FILTER_ESCAPE_TABLE;
            if (cCharAt < strArr.length) {
                sb2.append(strArr[cCharAt]);
            } else {
                sb2.append(cCharAt);
            }
        }
        return sb2.toString();
    }

    private Set getCACertificates(X509CertSelector x509CertSelector) throws CertStoreException {
        throw null;
    }

    private Set getCrossCertificates(X509CertSelector x509CertSelector) throws CertStoreException {
        throw null;
    }

    private Set getEndCertificates(X509CertSelector x509CertSelector) throws CertStoreException {
        throw null;
    }

    private String parseDN(String str, String str2) {
        String strSubstring = str.substring(AXWzg4r.oZ7qYn(str).indexOf(AXWzg4r.oZ7qYn(str2)) + str2.length());
        int iIndexOf = strSubstring.indexOf(44);
        if (iIndexOf == -1) {
            iIndexOf = strSubstring.length();
        }
        while (strSubstring.charAt(iIndexOf - 1) == '\\') {
            iIndexOf = strSubstring.indexOf(44, iIndexOf + 1);
            if (iIndexOf == -1) {
                iIndexOf = strSubstring.length();
            }
        }
        String strSubstring2 = strSubstring.substring(0, iIndexOf);
        String strSubstring3 = strSubstring2.substring(strSubstring2.indexOf(61) + 1);
        if (strSubstring3.charAt(0) == ' ') {
            strSubstring3 = strSubstring3.substring(1);
        }
        if (strSubstring3.startsWith("\"")) {
            strSubstring3 = strSubstring3.substring(1);
        }
        if (strSubstring3.endsWith("\"")) {
            strSubstring3 = strSubstring3.substring(0, strSubstring3.length() - 1);
        }
        return filterEncode(strSubstring3);
    }

    private Set search(String str, String str2, String[] strArr) throws Throwable {
        String str3 = str + SFMiYa.EQUAL_TO + str2;
        DirContext dirContext = null;
        if (str == null) {
            str3 = null;
        }
        HashSet hashSet = new HashSet();
        try {
            try {
                DirContext dirContextConnectLDAP = connectLDAP();
                try {
                    SearchControls searchControls = new SearchControls();
                    searchControls.setSearchScope(2);
                    searchControls.setCountLimit(0L);
                    if (strArr.length <= 0) {
                        if (dirContextConnectLDAP != null) {
                            try {
                                dirContextConnectLDAP.close();
                            } catch (Exception unused) {
                            }
                        }
                        return hashSet;
                    }
                    String[] strArr2 = {strArr[0]};
                    searchControls.setReturningAttributes(strArr2);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("(&(");
                    sb2.append(str3);
                    sb2.append(")(");
                    sb2.append(strArr2[0]);
                    sb2.append("=*))");
                    if (str3 != null) {
                        throw null;
                    }
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("(");
                    sb3.append(strArr2[0]);
                    sb3.append("=*)");
                    throw null;
                } catch (Exception e10) {
                    e = e10;
                    dirContext = dirContextConnectLDAP;
                    throw new CertStoreException("Error getting results from LDAP directory " + e);
                } catch (Throwable th2) {
                    th = th2;
                    dirContext = dirContextConnectLDAP;
                    if (dirContext != null) {
                        try {
                            dirContext.close();
                        } catch (Exception unused2) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    @Override // java.security.cert.CertStoreSpi
    public Collection engineGetCRLs(CRLSelector cRLSelector) throws CertStoreException {
        throw null;
    }

    @Override // java.security.cert.CertStoreSpi
    public Collection engineGetCertificates(CertSelector certSelector) throws CertStoreException {
        if (!(certSelector instanceof X509CertSelector)) {
            throw new CertStoreException("selector is not a X509CertSelector");
        }
        X509CertSelector x509CertSelector = (X509CertSelector) certSelector;
        HashSet hashSet = new HashSet();
        Set<byte[]> endCertificates = getEndCertificates(x509CertSelector);
        endCertificates.addAll(getCACertificates(x509CertSelector));
        endCertificates.addAll(getCrossCertificates(x509CertSelector));
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509", BouncyCastleProvider.PROVIDER_NAME);
            for (byte[] bArr : endCertificates) {
                if (bArr != null && bArr.length != 0) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(bArr);
                    try {
                        VI3TfJlk vI3TfJlkIvfTYNl = VI3TfJlk.ivfTYNl(new U080F(bArr).uTIfLNK0());
                        arrayList.clear();
                        if (vI3TfJlkIvfTYNl.zDWsfFRp() != null) {
                            arrayList.add(vI3TfJlkIvfTYNl.zDWsfFRp().getEncoded());
                        }
                        if (vI3TfJlkIvfTYNl.dUI84() != null) {
                            arrayList.add(vI3TfJlkIvfTYNl.dUI84().getEncoded());
                        }
                    } catch (IOException | IllegalArgumentException unused) {
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        try {
                            Certificate certificateGenerateCertificate = certificateFactory.generateCertificate(new ByteArrayInputStream((byte[]) it2.next()));
                            if (x509CertSelector.match(certificateGenerateCertificate)) {
                                hashSet.add(certificateGenerateCertificate);
                            }
                        } catch (Exception unused2) {
                        }
                    }
                }
            }
            return hashSet;
        } catch (Exception e10) {
            throw new CertStoreException("certificate cannot be constructed from LDAP result: " + e10);
        }
    }
}
