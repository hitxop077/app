package Mt;

import Rt.XbU7b;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.util.Hashtable;
import java.util.Properties;
import java.util.Vector;
import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;
import p346l8.IjfY.LwAUqfUpxBRxY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class MY3jR {
    public Properties aXYSYCVY;
    public Kt.MY3jR eLbhX59K = null;
    public Hashtable eszJ2B0a = new Hashtable();
    public static final String[] zDWsfFRp = {"com.ibm.ssl.protocol", "com.ibm.ssl.contextProvider", "com.ibm.ssl.keyStore", "com.ibm.ssl.keyStorePassword", "com.ibm.ssl.keyStoreType", "com.ibm.ssl.keyStoreProvider", "com.ibm.ssl.keyManager", "com.ibm.ssl.trustStore", "com.ibm.ssl.trustStorePassword", "com.ibm.ssl.trustStoreType", "com.ibm.ssl.trustStoreProvider", "com.ibm.ssl.trustManager", "com.ibm.ssl.enabledCipherSuites", "com.ibm.ssl.clientAuthentication"};
    public static final byte[] ivfTYNl = {-99, -89, -39, ByteCompanionObject.MIN_VALUE, 5, -72, -119, -100};

    public static String bsO5Vo(char[] cArr) {
        if (cArr == null) {
            return null;
        }
        byte[] bArrSMxPLer = sMxPLer(cArr);
        for (int i10 = 0; i10 < bArrSMxPLer.length; i10++) {
            byte b10 = bArrSMxPLer[i10];
            byte[] bArr = ivfTYNl;
            bArrSMxPLer[i10] = (byte) ((b10 ^ bArr[i10 % bArr.length]) & 255);
        }
        return "{xor}" + new String(AAnYcst.aXYSYCVY(bArrSMxPLer));
    }

    public static char[] c1pvtY(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        char[] cArr = new char[bArr.length / 2];
        int i10 = 0;
        int i11 = 0;
        while (i10 < bArr.length) {
            int i12 = i10 + 1;
            int i13 = bArr[i10] & UByte.MAX_VALUE;
            i10 += 2;
            cArr[i11] = (char) (i13 + ((bArr[i12] & UByte.MAX_VALUE) << 8));
            i11++;
        }
        return cArr;
    }

    public static String[] eImdmIyv(String str) {
        if (str == null) {
            return null;
        }
        Vector vector = new Vector();
        int iIndexOf = str.indexOf(44);
        int i10 = 0;
        while (iIndexOf > -1) {
            vector.add(str.substring(i10, iIndexOf));
            i10 = iIndexOf + 1;
            iIndexOf = str.indexOf(44, i10);
        }
        vector.add(str.substring(i10));
        String[] strArr = new String[vector.size()];
        vector.toArray(strArr);
        return strArr;
    }

    public static byte[] sMxPLer(char[] cArr) {
        if (cArr == null) {
            return null;
        }
        byte[] bArr = new byte[cArr.length * 2];
        int i10 = 0;
        int i11 = 0;
        while (i10 < cArr.length) {
            int i12 = i11 + 1;
            char c10 = cArr[i10];
            bArr[i11] = (byte) (c10 & 255);
            i11 += 2;
            i10++;
            bArr[i12] = (byte) ((c10 >> '\b') & 255);
        }
        return bArr;
    }

    public static char[] zDWsfFRp(String str) {
        if (str == null) {
            return null;
        }
        try {
            byte[] bArrEszJ2B0a = AAnYcst.eszJ2B0a(str.substring(5));
            for (int i10 = 0; i10 < bArrEszJ2B0a.length; i10++) {
                byte b10 = bArrEszJ2B0a[i10];
                byte[] bArr = ivfTYNl;
                bArrEszJ2B0a[i10] = (byte) ((b10 ^ bArr[i10 % bArr.length]) & 255);
            }
            return c1pvtY(bArrEszJ2B0a);
        } catch (Exception unused) {
            return null;
        }
    }

    public final void aXYSYCVY(Properties properties) {
        String property = properties.getProperty("com.ibm.ssl.keyStorePassword");
        if (property != null && !property.startsWith("{xor}")) {
            properties.put("com.ibm.ssl.keyStorePassword", bsO5Vo(property.toCharArray()));
        }
        String property2 = properties.getProperty("com.ibm.ssl.trustStorePassword");
        if (property2 == null || property2.startsWith("{xor}")) {
            return;
        }
        properties.put("com.ibm.ssl.trustStorePassword", bsO5Vo(property2.toCharArray()));
    }

    public String dUI84(String str) {
        return qLLw0g(str, "com.ibm.ssl.keyManager", "ssl.KeyManagerFactory.algorithm");
    }

    public SSLSocketFactory eLbhX59K(String str) throws XbU7b {
        SSLContext sSLContextUTIfLNK0 = uTIfLNK0(str);
        Kt.MY3jR mY3jR = this.eLbhX59K;
        if (mY3jR != null) {
            mY3jR.fine("org.eclipse.paho.mqttv5.client.internal.security.SSLSocketFactoryFactory", "createSocketFactory", "12020", new Object[]{str != null ? str : "null (broker defaults)", ivfTYNl(str) != null ? qLLw0g(str, "com.ibm.ssl.enabledCipherSuites", null) : "null (using platform-enabled cipher suites)"});
        }
        return sSLContextUTIfLNK0.getSocketFactory();
    }

    public final void eszJ2B0a(Properties properties) {
        for (String str : properties.keySet()) {
            if (!n84TFkA9(str)) {
                throw new IllegalArgumentException(String.valueOf(str) + " is not a valid IBM SSL property key.");
            }
        }
    }

    public String[] ivfTYNl(String str) {
        return eImdmIyv(qLLw0g(str, "com.ibm.ssl.enabledCipherSuites", null));
    }

    public String jAM6dcNA(String str) {
        return qLLw0g(str, "com.ibm.ssl.trustStoreProvider", null);
    }

    public String mTWLV(String str) {
        return qLLw0g(str, "com.ibm.ssl.trustStore", "javax.net.ssl.trustStore");
    }

    public final boolean n84TFkA9(String str) {
        String[] strArr;
        int i10 = 0;
        while (true) {
            strArr = zDWsfFRp;
            if (i10 >= strArr.length || strArr[i10].equals(str)) {
                break;
            }
            i10++;
        }
        return i10 < strArr.length;
    }

    public char[] oZ7qYn(String str) {
        String strQLLw0g = qLLw0g(str, "com.ibm.ssl.keyStorePassword", "javax.net.ssl.keyStorePassword");
        if (strQLLw0g != null) {
            return strQLLw0g.startsWith("{xor}") ? zDWsfFRp(strQLLw0g) : strQLLw0g.toCharArray();
        }
        return null;
    }

    public String osx7Pl0E(String str) {
        return qLLw0g(str, "com.ibm.ssl.contextProvider", null);
    }

    public void oyaOvpOs(Properties properties, String str) {
        eszJ2B0a(properties);
        Properties properties2 = new Properties();
        properties2.putAll(properties);
        aXYSYCVY(properties2);
        if (str != null) {
            this.eszJ2B0a.put(str, properties2);
        } else {
            this.aXYSYCVY = properties2;
        }
    }

    public final String q1ORKN(String str, String str2) {
        String property = null;
        Properties properties = str != null ? (Properties) this.eszJ2B0a.get(str) : null;
        if (properties != null && (property = properties.getProperty(str2)) != null) {
            return property;
        }
        Properties properties2 = this.aXYSYCVY;
        return properties2 != null ? properties2.getProperty(str2) : property;
    }

    public final String qLLw0g(String str, String str2, String str3) {
        String strQ1ORKN = q1ORKN(str, str2);
        return (strQ1ORKN == null && str3 != null) ? System.getProperty(str3) : strQ1ORKN;
    }

    public char[] rJCQt16(String str) {
        String strQLLw0g = qLLw0g(str, "com.ibm.ssl.trustStorePassword", "javax.net.ssl.trustStorePassword");
        if (strQLLw0g != null) {
            return strQLLw0g.startsWith("{xor}") ? zDWsfFRp(strQLLw0g) : strQLLw0g.toCharArray();
        }
        return null;
    }

    public String rjljd6i(String str) {
        return qLLw0g(str, "com.ibm.ssl.keyStoreProvider", null);
    }

    public String rtsRj(String str) {
        return qLLw0g(str, "com.ibm.ssl.trustStoreType", null);
    }

    public String uYRSwDm(String str) {
        return qLLw0g(str, "com.ibm.ssl.protocol", null);
    }

    public String yxejkub(String str) {
        return qLLw0g(str, "com.ibm.ssl.trustManager", "ssl.TrustManagerFactory.algorithm");
    }

    public String zPJpxWz(String str) {
        return qLLw0g(str, "com.ibm.ssl.keyStoreType", "javax.net.ssl.keyStoreType");
    }

    public final SSLContext uTIfLNK0(String str) throws XbU7b {
        KeyManager[] keyManagers;
        TrustManager[] trustManagers;
        String strUYRSwDm = uYRSwDm(str);
        if (strUYRSwDm == null) {
            strUYRSwDm = "TLS";
        }
        Kt.MY3jR mY3jR = this.eLbhX59K;
        if (mY3jR != null) {
            mY3jR.fine("org.eclipse.paho.mqttv5.client.internal.security.SSLSocketFactoryFactory", "getSSLContext", "12000", new Object[]{str != null ? str : "null (broker defaults)", strUYRSwDm});
        }
        String strOsx7Pl0E = osx7Pl0E(str);
        try {
            SSLContext sSLContext = strOsx7Pl0E == null ? SSLContext.getInstance(strUYRSwDm) : SSLContext.getInstance(strUYRSwDm, strOsx7Pl0E);
            Kt.MY3jR mY3jR2 = this.eLbhX59K;
            if (mY3jR2 != null) {
                mY3jR2.fine("org.eclipse.paho.mqttv5.client.internal.security.SSLSocketFactoryFactory", "getSSLContext", "12001", new Object[]{str != null ? str : "null (broker defaults)", sSLContext.getProvider().getName()});
            }
            String strQLLw0g = qLLw0g(str, "com.ibm.ssl.keyStore", null);
            if (strQLLw0g == null) {
                strQLLw0g = qLLw0g(str, "com.ibm.ssl.keyStore", "javax.net.ssl.keyStore");
            }
            Kt.MY3jR mY3jR3 = this.eLbhX59K;
            String str2 = LwAUqfUpxBRxY.QwNpVG;
            if (mY3jR3 != null) {
                mY3jR3.fine("org.eclipse.paho.mqttv5.client.internal.security.SSLSocketFactoryFactory", "getSSLContext", "12004", new Object[]{str != null ? str : "null (broker defaults)", strQLLw0g != null ? strQLLw0g : str2});
            }
            char[] cArrOZ7qYn = oZ7qYn(str);
            Kt.MY3jR mY3jR4 = this.eLbhX59K;
            if (mY3jR4 != null) {
                mY3jR4.fine("org.eclipse.paho.mqttv5.client.internal.security.SSLSocketFactoryFactory", "getSSLContext", "12005", new Object[]{str != null ? str : "null (broker defaults)", cArrOZ7qYn != null ? bsO5Vo(cArrOZ7qYn) : str2});
            }
            String strZPJpxWz = zPJpxWz(str);
            if (strZPJpxWz == null) {
                strZPJpxWz = KeyStore.getDefaultType();
            }
            Kt.MY3jR mY3jR5 = this.eLbhX59K;
            if (mY3jR5 != null) {
                mY3jR5.fine("org.eclipse.paho.mqttv5.client.internal.security.SSLSocketFactoryFactory", "getSSLContext", "12006", new Object[]{str != null ? str : "null (broker defaults)", strZPJpxWz != null ? strZPJpxWz : str2});
            }
            String defaultAlgorithm = KeyManagerFactory.getDefaultAlgorithm();
            String strRjljd6i = rjljd6i(str);
            String strDUI84 = dUI84(str);
            if (strDUI84 != null) {
                defaultAlgorithm = strDUI84;
            }
            if (strQLLw0g == null || strZPJpxWz == null || defaultAlgorithm == null) {
                keyManagers = null;
            } else {
                try {
                    KeyStore keyStore = KeyStore.getInstance(strZPJpxWz);
                    keyStore.load(new FileInputStream(strQLLw0g), cArrOZ7qYn);
                    KeyManagerFactory keyManagerFactory = strRjljd6i != null ? KeyManagerFactory.getInstance(defaultAlgorithm, strRjljd6i) : KeyManagerFactory.getInstance(defaultAlgorithm);
                    Kt.MY3jR mY3jR6 = this.eLbhX59K;
                    if (mY3jR6 != null) {
                        mY3jR6.fine("org.eclipse.paho.mqttv5.client.internal.security.SSLSocketFactoryFactory", "getSSLContext", "12010", new Object[]{str != null ? str : "null (broker defaults)", defaultAlgorithm});
                        this.eLbhX59K.fine("org.eclipse.paho.mqttv5.client.internal.security.SSLSocketFactoryFactory", "getSSLContext", "12009", new Object[]{str != null ? str : "null (broker defaults)", keyManagerFactory.getProvider().getName()});
                    }
                    keyManagerFactory.init(keyStore, cArrOZ7qYn);
                    keyManagers = keyManagerFactory.getKeyManagers();
                } catch (FileNotFoundException e10) {
                    throw new XbU7b(e10);
                } catch (IOException e11) {
                    throw new XbU7b(e11);
                } catch (KeyStoreException e12) {
                    throw new XbU7b(e12);
                } catch (UnrecoverableKeyException e13) {
                    throw new XbU7b(e13);
                } catch (CertificateException e14) {
                    throw new XbU7b(e14);
                }
            }
            String strMTWLV = mTWLV(str);
            Kt.MY3jR mY3jR7 = this.eLbhX59K;
            if (mY3jR7 != null) {
                mY3jR7.fine("org.eclipse.paho.mqttv5.client.internal.security.SSLSocketFactoryFactory", "getSSLContext", "12011", new Object[]{str != null ? str : "null (broker defaults)", strMTWLV != null ? strMTWLV : str2});
            }
            char[] cArrRJCQt16 = rJCQt16(str);
            Kt.MY3jR mY3jR8 = this.eLbhX59K;
            if (mY3jR8 != null) {
                mY3jR8.fine("org.eclipse.paho.mqttv5.client.internal.security.SSLSocketFactoryFactory", "getSSLContext", "12012", new Object[]{str != null ? str : "null (broker defaults)", cArrRJCQt16 != null ? bsO5Vo(cArrRJCQt16) : str2});
            }
            String strRtsRj = rtsRj(str);
            if (strRtsRj == null) {
                strRtsRj = KeyStore.getDefaultType();
            }
            Kt.MY3jR mY3jR9 = this.eLbhX59K;
            if (mY3jR9 != null) {
                String str3 = str != null ? str : "null (broker defaults)";
                if (strRtsRj != null) {
                    str2 = strRtsRj;
                }
                mY3jR9.fine("org.eclipse.paho.mqttv5.client.internal.security.SSLSocketFactoryFactory", "getSSLContext", "12013", new Object[]{str3, str2});
            }
            String defaultAlgorithm2 = TrustManagerFactory.getDefaultAlgorithm();
            String strJAM6dcNA = jAM6dcNA(str);
            String strYxejkub = yxejkub(str);
            if (strYxejkub != null) {
                defaultAlgorithm2 = strYxejkub;
            }
            if (strMTWLV == null || strRtsRj == null || defaultAlgorithm2 == null) {
                trustManagers = null;
            } else {
                try {
                    KeyStore keyStore2 = KeyStore.getInstance(strRtsRj);
                    keyStore2.load(new FileInputStream(strMTWLV), cArrRJCQt16);
                    TrustManagerFactory trustManagerFactory = strJAM6dcNA != null ? TrustManagerFactory.getInstance(defaultAlgorithm2, strJAM6dcNA) : TrustManagerFactory.getInstance(defaultAlgorithm2);
                    Kt.MY3jR mY3jR10 = this.eLbhX59K;
                    if (mY3jR10 != null) {
                        mY3jR10.fine("org.eclipse.paho.mqttv5.client.internal.security.SSLSocketFactoryFactory", "getSSLContext", "12017", new Object[]{str != null ? str : "null (broker defaults)", defaultAlgorithm2});
                        Kt.MY3jR mY3jR11 = this.eLbhX59K;
                        if (str == null) {
                            str = "null (broker defaults)";
                        }
                        mY3jR11.fine("org.eclipse.paho.mqttv5.client.internal.security.SSLSocketFactoryFactory", "getSSLContext", "12016", new Object[]{str, trustManagerFactory.getProvider().getName()});
                    }
                    trustManagerFactory.init(keyStore2);
                    trustManagers = trustManagerFactory.getTrustManagers();
                } catch (FileNotFoundException e15) {
                    throw new XbU7b(e15);
                } catch (IOException e16) {
                    throw new XbU7b(e16);
                } catch (KeyStoreException e17) {
                    throw new XbU7b(e17);
                } catch (CertificateException e18) {
                    throw new XbU7b(e18);
                }
            }
            sSLContext.init(keyManagers, trustManagers, null);
            return sSLContext;
        } catch (KeyManagementException e19) {
            throw new XbU7b(e19);
        } catch (NoSuchAlgorithmException e20) {
            throw new XbU7b(e20);
        } catch (NoSuchProviderException e21) {
            throw new XbU7b(e21);
        }
    }
}
