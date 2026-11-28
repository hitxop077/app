package Lp;

import android.content.Context;
import android.util.Base64;
import easypay.manager.Constants;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class MY3jR {
    public static byte[] aXYSYCVY(byte[] bArr, byte[] bArr2) throws InvalidKeySpecException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        PrivateKey privateKeyGeneratePrivate = KeyFactory.getInstance("EC").generatePrivate(new PKCS8EncodedKeySpec(bArr2));
        Signature signature = Signature.getInstance("SHA256withECDSA");
        signature.initSign(privateKeyGeneratePrivate);
        signature.update(bArr);
        return signature.sign();
    }

    public static String eLbhX59K(String str, String str2, String str3) {
        return eszJ2B0a(str, str2, str3);
    }

    public static String eszJ2B0a(String str, String str2, String str3) {
        try {
            String str4 = str + str2;
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(Base64.decode(str3, 0)));
            Cipher cipher = Cipher.getInstance(Constants.ALGTHM_CBC_PAD_AES);
            cipher.init(1, publicKeyGeneratePublic);
            return new String(Base64.encode(cipher.doFinal(str4.getBytes()), 0));
        } catch (GeneralSecurityException e10) {
            e10.getMessage();
            return null;
        }
    }

    public static String ivfTYNl(Context context, String str) {
        String str2 = "";
        try {
            String str3 = new String(Base64.encode(aXYSYCVY(str.getBytes("UTF-8"), Base64.decode(RFQ3AA8.eLbhX59K() ? "VVR" : zDWsfFRp(context), 0)), 0));
            try {
                return str3.replace("\n", "");
            } catch (Exception e10) {
                e = e10;
                str2 = str3;
                e.getMessage();
                return str2;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x004f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static String zDWsfFRp(Context context) {
        try {
            InputStream inputStreamOpen = context.getAssets().open("test_ap.cer");
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, "UTF-8"));
                try {
                    StringBuilder sb2 = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        sb2.append(line);
                        if (inputStreamOpen != null) {
                            try {
                                inputStreamOpen.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                    String strReplace = sb2.toString().replace("-----BEGIN PRIVATE KEY-----", "").replace("-----END PRIVATE KEY-----", "");
                    bufferedReader.close();
                    if (inputStreamOpen != null) {
                        inputStreamOpen.close();
                    }
                    return strReplace;
                } catch (Throwable th3) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (Throwable th5) {
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
                throw th5;
            }
        } catch (IOException e10) {
            e10.getMessage();
            return null;
        } catch (Exception e11) {
            e11.getMessage();
            return null;
        }
    }
}
