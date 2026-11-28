package net.one97.paytm.oauth.utils;

import android.content.Context;
import android.net.Uri;
import android.os.RemoteException;
import android.security.keystore.KeyGenParameterSpec;
import android.text.TextUtils;
import android.util.Base64;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.ProviderException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.homepage.helper.LE.lqJkkIVotwJU;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.oauth.OauthModule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class O0DWnU {
    public static String aXYSYCVY;
    public static boolean eLbhX59K;
    public static final O0DWnU eszJ2B0a = new O0DWnU();
    public static final List zDWsfFRp = CollectionsKt.sortedWith(CollectionsKt.arrayListOf("Authorization", "x-public-key", "x-epoch", "x-latitude", "x-longitude", "userid", p497q7.SFMiYa.ACCESS_TOKEN_EXTRA, "x-device-identifier", "x-device-manufacturer", "x-device-name", "autoReadHash", "session_token", "data", p497q7.SFMiYa.VERIFICATION_TYPE, "sessionToken"), new AAnYcst());
    public static String ivfTYNl = "OAuthCryptoHelper";
    public static int osx7Pl0E = 2;
    public static final Lazy dUI84 = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.oauth.utils.UvR31Td
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return O0DWnU.eLbhX59K();
        }
    });
    public static final int oZ7qYn = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues((String) obj, (String) obj2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(((String) obj).toString(), ((String) obj2).toString());
        }
    }

    public static /* synthetic */ boolean ivfTYNl(O0DWnU o0DWnU, String str, Context context, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            context = null;
        }
        return o0DWnU.zDWsfFRp(str, context);
    }

    public static /* synthetic */ String mTWLV(O0DWnU o0DWnU, String str, Context context, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            context = null;
        }
        return o0DWnU.yxejkub(str, context);
    }

    public static /* synthetic */ PublicKey qLLw0g(O0DWnU o0DWnU, Context context, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            context = null;
        }
        return o0DWnU.zPJpxWz(context);
    }

    public static /* synthetic */ void uYRSwDm(O0DWnU o0DWnU, String str, Context context, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            context = null;
        }
        o0DWnU.uTIfLNK0(str, context);
    }

    public final void aXYSYCVY(String urlWithParams, String httpMethod, HashMap headers, String str) {
        Intrinsics.checkNotNullParameter(urlWithParams, "urlWithParams");
        Intrinsics.checkNotNullParameter(httpMethod, "httpMethod");
        Intrinsics.checkNotNullParameter(headers, "headers");
        headers.put("x-client-signature", dUI84(urlWithParams, httpMethod, headers, str));
    }

    public final String dUI84(String urlWithParams, String httpMethod, HashMap headers, String str) {
        String string;
        Intrinsics.checkNotNullParameter(urlWithParams, "urlWithParams");
        Intrinsics.checkNotNullParameter(httpMethod, "httpMethod");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Uri uri = Uri.parse(StringsKt.trim((CharSequence) urlWithParams).toString());
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        List listSortedWith = CollectionsKt.sortedWith(queryParameterNames, new MY3jR());
        StringBuilder sb2 = new StringBuilder();
        Iterator it2 = listSortedWith.iterator();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            String str2 = "";
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str3 = (String) next;
            if (i11 > 0) {
                sb2.append("&");
            }
            Intrinsics.checkNotNull(str3);
            String string2 = StringsKt.trim((CharSequence) str3).toString();
            String queryParameter = uri.getQueryParameter(str3);
            if (queryParameter != null && (string = StringsKt.trim((CharSequence) queryParameter).toString()) != null) {
                str2 = string;
            }
            sb2.append(string2 + p497q7.SFMiYa.EQUAL_TO + str2);
            i11 = i12;
        }
        StringBuilder sb3 = new StringBuilder();
        Iterator it3 = zDWsfFRp.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            Object next2 = it3.next();
            int i13 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str4 = (String) next2;
            if (!TextUtils.isEmpty((CharSequence) headers.get(str4))) {
                if (i10 > 0) {
                    sb3.append("&");
                }
                String string3 = StringsKt.trim((CharSequence) str4).toString();
                String str5 = (String) headers.get(str4);
                sb3.append(string3 + p497q7.SFMiYa.EQUAL_TO + (str5 != null ? StringsKt.trim((CharSequence) str5).toString() : null));
            }
            i10 = i13;
        }
        String path = uri.getPath();
        if (str == null) {
            str = "";
        }
        String str6 = path + "|" + httpMethod + "|" + ((Object) sb2) + "|" + ((Object) sb3) + "|" + str;
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = str6.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String strMTWLV = mTWLV(this, new Regex("[^\\x00-\\x7F]|[\\p{Cntrl}&&[^\n\t]]|\\p{C}|\\s+").replace(lowerCase, ""), null, 2, null);
        return strMTWLV == null ? "" : strMTWLV;
    }

    public final String oZ7qYn(Context context) {
        if (context == null) {
            context = OauthModule.uTIfLNK0().getApplicationContext();
        }
        String strIQPti = aXYSYCVY;
        if (OAuthUtils.fk0tr()) {
            strIQPti = p497q7.Lx1jI.iQPti(OauthModule.uTIfLNK0().getApplicationContext());
        }
        return "secure." + (context != null ? context.getPackageName() : null) + "." + strIQPti;
    }

    public final KeyStore osx7Pl0E() {
        Object value = dUI84.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (KeyStore) value;
    }

    public final void q1ORKN(String str) {
        uYRSwDm(this, str, null, 2, null);
    }

    public final PrivateKey rjljd6i(Context context) throws NoSuchAlgorithmException {
        try {
            Key key = osx7Pl0E().getKey(oZ7qYn(context), null);
            if (key instanceof PrivateKey) {
                return (PrivateKey) key;
            }
            return null;
        } catch (RemoteException e10) {
            e10.getMessage();
            return null;
        } catch (RuntimeException e11) {
            e11.getMessage();
            return null;
        } catch (KeyStoreException e12) {
            e12.getMessage();
            return null;
        } catch (UnrecoverableKeyException e13) {
            e13.getMessage();
            return null;
        }
    }

    public final void uTIfLNK0(String str, Context context) {
        aXYSYCVY = str;
        try {
            KeyStore keyStoreOsx7Pl0E = osx7Pl0E();
            if (context == null) {
                context = OauthModule.uTIfLNK0().getApplicationContext();
            }
            keyStoreOsx7Pl0E.deleteEntry(oZ7qYn(context));
        } catch (KeyStoreException e10) {
            e10.getMessage();
        }
    }

    public final String yxejkub(String str, Context context) throws NoSuchAlgorithmException {
        PrivateKey privateKeyRjljd6i = rjljd6i(context);
        if (privateKeyRjljd6i == null) {
            return "";
        }
        try {
            Signature signature = Signature.getInstance("SHA256withRSA");
            signature.initSign(privateKeyRjljd6i);
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            signature.update(bytes);
            return Base64.encodeToString(signature.sign(), 2);
        } catch (InvalidKeyException e10) {
            e10.getMessage();
            return "";
        } catch (NoSuchAlgorithmException e11) {
            e11.getMessage();
            return "";
        } catch (SignatureException e12) {
            e12.getMessage();
            return "";
        } catch (Exception e13) {
            e13.getMessage();
            return "";
        }
    }

    public final boolean zDWsfFRp(String mobileNo, Context context) {
        Intrinsics.checkNotNullParameter(mobileNo, "mobileNo");
        aXYSYCVY = mobileNo;
        if (zPJpxWz(context) != null) {
            OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("generate_public_private_key", "Login/Signup", "Key already exists", "", (String) null, 0, (String) null, 112, (DefaultConstructorMarker) null));
            eLbhX59K = true;
            return true;
        }
        eLbhX59K = false;
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
            Intrinsics.checkNotNullExpressionValue(keyPairGenerator, "getInstance(...)");
            KeyGenParameterSpec.Builder builder = new KeyGenParameterSpec.Builder(oZ7qYn(context), 4);
            builder.setCertificateSubject(new X500Principal("CN=Paytm, O=One97 Communications Ltd."));
            builder.setKeySize(EmiUtil.EMI_PLAN_REQUEST_CODE);
            builder.setDigests("SHA-256");
            builder.setSignaturePaddings("PKCS1");
            KeyGenParameterSpec keyGenParameterSpecBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(keyGenParameterSpecBuild, "build(...)");
            keyPairGenerator.initialize(keyGenParameterSpecBuild);
            Intrinsics.checkNotNullExpressionValue(keyPairGenerator.generateKeyPair(), "generateKeyPair(...)");
            OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("generate_public_private_key", "Login/Signup", "Key generated successfully", "", (String) null, 0, (String) null, 112, (DefaultConstructorMarker) null));
            return true;
        } catch (NullPointerException e10) {
            e10.getMessage();
            e10.getMessage();
            OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("generate_public_private_key", "Login/Signup", "NullPointerException", String.valueOf(e10.getMessage()), (String) null, 0, (String) null, 112, (DefaultConstructorMarker) null));
            return false;
        } catch (GeneralSecurityException e11) {
            e11.getMessage();
            e11.getMessage();
            OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("generate_public_private_key", "Login/Signup", "GeneralSecurityException", String.valueOf(e11.getMessage()), (String) null, 0, (String) null, 112, (DefaultConstructorMarker) null));
            return false;
        } catch (ProviderException e12) {
            e12.getMessage();
            e12.getMessage();
            OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("generate_public_private_key", "Login/Signup", "ProviderException", String.valueOf(e12.getMessage()), (String) null, 0, (String) null, 112, (DefaultConstructorMarker) null));
            return false;
        }
    }

    public final PublicKey zPJpxWz(Context context) {
        try {
            KeyStore keyStoreOsx7Pl0E = osx7Pl0E();
            if (context == null) {
                context = OauthModule.uTIfLNK0().getApplicationContext();
            }
            Certificate certificate = keyStoreOsx7Pl0E.getCertificate(oZ7qYn(context));
            if (certificate != null) {
                return certificate.getPublicKey();
            }
            return null;
        } catch (KeyStoreException e10) {
            e10.getMessage();
            return null;
        }
    }

    public static final KeyStore eLbhX59K() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        KeyStore keyStore = KeyStore.getInstance(lqJkkIVotwJU.xDcdCAmZlurjjE);
        keyStore.load(null);
        return keyStore;
    }
}
