package V4;

import android.content.Context;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import androidx.compose.ui.graphics.vector.aVy.lOwuPvixBgDWa;
import com.paytm.network.CJRCommonNetworkCall;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.Principal;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.security.spec.ECGenParameterSpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class UjGBKKw {
    public static final CJRCommonNetworkCall.VerticalId aXYSYCVY = CJRCommonNetworkCall.VerticalId.JARVIS;
    public static final List eLbhX59K = CollectionsKt.listOf((Object[]) new String[]{"Google", SDKConstants.OS_TYPE, "AOSP"});
    public static volatile String zDWsfFRp;
    public final S5.MY3jR eszJ2B0a;

    public UjGBKKw(S5.MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String aXYSYCVY(String path, final String token) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(token, "token");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        ivfTYNl(path, new Function1() { // from class: V4.I1KGSb0S
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(UjGBKKw.dUI84(token, objectRef, (String) obj));
            }
        });
        return (String) objectRef.element;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean dUI84(String str, Ref.ObjectRef objectRef, String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        if (!StringsKt.contains((CharSequence) line, (CharSequence) str, true)) {
            return false;
        }
        objectRef.element = line;
        return true;
    }

    public static Set eLbhX59K(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Signature[] signatureArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures;
            if (signatureArr != null) {
                ArrayList arrayList = new ArrayList(signatureArr.length);
                for (Signature signature : signatureArr) {
                    arrayList.add(String.valueOf(Arrays.hashCode(signature.toByteArray())));
                }
                Set set = CollectionsKt.toSet(arrayList);
                if (set != null) {
                    return set;
                }
            }
            return SetsKt.emptySet();
        } catch (Throwable unused) {
            return SetsKt.emptySet();
        }
    }

    public static int eszJ2B0a() {
        try {
            return Build.VERSION.SDK_INT;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static void ivfTYNl(String path, Function1 visitor) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(path, "path");
        try {
            File file = new File(path);
            if (file.exists()) {
                ArrayList arrayList = new ArrayList(64);
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), Charsets.UTF_8), 8192);
                try {
                    int length = 0;
                    for (String line = bufferedReader.readLine(); line != null && arrayList.size() < 512 && length < 65536; line = bufferedReader.readLine()) {
                        arrayList.add(line);
                        length += line.length() + 1;
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(bufferedReader, null);
                    listEmptyList = arrayList;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(bufferedReader, th2);
                        throw th3;
                    }
                }
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
        } catch (Throwable unused) {
            listEmptyList = CollectionsKt.emptyList();
        }
        Iterator it2 = listEmptyList.iterator();
        while (it2.hasNext() && !((Boolean) visitor.invoke((String) it2.next())).booleanValue()) {
        }
    }

    public static String oZ7qYn() {
        try {
            String str = Build.FINGERPRINT;
            return str == null ? "" : str;
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String q1ORKN(Context context) {
        Principal subjectDN;
        String str = "";
        Intrinsics.checkNotNullParameter(context, "context");
        String str2 = zDWsfFRp;
        if (str2 != null) {
            return str2;
        }
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC", "AndroidKeyStore");
            KeyGenParameterSpec.Builder algorithmParameterSpec = new KeyGenParameterSpec.Builder("paytm_exp_attest_probe", 4).setAlgorithmParameterSpec(new ECGenParameterSpec("secp256r1"));
            byte[] bytes = "paytm_probe".getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            KeyGenParameterSpec keyGenParameterSpecBuild = algorithmParameterSpec.setAttestationChallenge(bytes).build();
            Intrinsics.checkNotNullExpressionValue(keyGenParameterSpecBuild, "build(...)");
            keyPairGenerator.initialize(keyGenParameterSpecBuild);
            keyPairGenerator.generateKeyPair();
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            String name = null;
            keyStore.load(null);
            Certificate[] certificateChain = keyStore.getCertificateChain("paytm_exp_attest_probe");
            keyStore.deleteEntry("paytm_exp_attest_probe");
            Certificate certificate = certificateChain != null ? (Certificate) ArraysKt.lastOrNull(certificateChain) : null;
            X509Certificate x509Certificate = certificate instanceof X509Certificate ? (X509Certificate) certificate : null;
            if (x509Certificate != null && (subjectDN = x509Certificate.getSubjectDN()) != null) {
                name = subjectDN.getName();
            }
            if (name == null) {
                name = "";
            }
            if (name.length() > 0) {
                List list = eLbhX59K;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (StringsKt.contains((CharSequence) name, (CharSequence) it2.next(), true)) {
                        }
                    }
                }
                str = "root_subject=" + name;
            }
        } catch (Throwable unused) {
        }
        zDWsfFRp = str;
        return str;
    }

    public static String qLLw0g() {
        try {
            String str = Build.TAGS;
            return str == null ? "" : str;
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String rjljd6i(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        try {
            File file = new File(path);
            if (!file.exists()) {
                return "";
            }
            char[] cArr = new char[4096];
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), Charsets.UTF_8), 8192);
            try {
                int i10 = bufferedReader.read(cArr, 0, 4096);
                String str = i10 <= 0 ? "" : new String(cArr, 0, i10);
                CloseableKt.closeFinally(bufferedReader, null);
                return str;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(bufferedReader, th2);
                    throw th3;
                }
            }
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String uTIfLNK0(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            Object objInvoke = Class.forName("android.os.SystemProperties").getMethod(CJRConstants.KEY_ACTION_GET, String.class).invoke(null, key);
            String str = objInvoke instanceof String ? (String) objInvoke : null;
            return str == null ? "" : str;
        } catch (Throwable unused) {
            return "";
        }
    }

    public static Set zPJpxWz(Context context) {
        Signature[] apkContentsSigners;
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT < 28) {
            return SetsKt.emptySet();
        }
        try {
            SigningInfo signingInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 134217728).signingInfo;
            if (signingInfo != null && (apkContentsSigners = signingInfo.getApkContentsSigners()) != null) {
                ArrayList arrayList = new ArrayList(apkContentsSigners.length);
                for (Signature signature : apkContentsSigners) {
                    arrayList.add(String.valueOf(Arrays.hashCode(signature.toByteArray())));
                }
                Set set = CollectionsKt.toSet(arrayList);
                if (set != null) {
                    return set;
                }
            }
            return SetsKt.emptySet();
        } catch (Throwable unused) {
            return SetsKt.emptySet();
        }
    }

    public final void zDWsfFRp(String uri, String customMessage, String errorMessage) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(customMessage, "customMessage");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        S5.MY3jR mY3jR = this.eszJ2B0a;
        if (mY3jR == null) {
            return;
        }
        mY3jR.aXYSYCVY(uri, customMessage, "Non Blocker", errorMessage, 0, 0L);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("event_label", uri);
        linkedHashMap.put("event_label2", customMessage);
        linkedHashMap.put("event_label3", errorMessage);
        linkedHashMap.put("vertical_name", aXYSYCVY);
        this.eszJ2B0a.eszJ2B0a("NativeIntegrity", linkedHashMap);
        U4.LNd998w.aXYSYCVY(uri, customMessage);
    }

    public static boolean osx7Pl0E(String str) {
        Intrinsics.checkNotNullParameter(str, lOwuPvixBgDWa.dHCRujvhmoO);
        try {
            return new File(str).exists();
        } catch (Throwable unused) {
            return false;
        }
    }
}
