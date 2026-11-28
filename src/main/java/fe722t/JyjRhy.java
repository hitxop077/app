package fe722t;

import android.content.Context;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import app.metrics.analytics.NativeCrypto;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JyjRhy {
    public static volatile boolean aXYSYCVY;
    public static volatile Map eLbhX59K;
    public static final JyjRhy eszJ2B0a = new JyjRhy();
    public static volatile SecretKey ivfTYNl;
    public static volatile KeyStore osx7Pl0E;
    public static volatile Map zDWsfFRp;

    public static String aXYSYCVY(String str, SecretKey secretKey) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        Cipher cipher = Cipher.getInstance((String) NativeCrypto.dUI84.getValue());
        cipher.init(1, secretKey);
        byte[] iv = cipher.getIV();
        byte[] bArrDoFinal = cipher.doFinal(str.getBytes(Charsets.UTF_8));
        byte[] bArr = new byte[iv.length + bArrDoFinal.length];
        System.arraycopy(iv, 0, bArr, 0, iv.length);
        System.arraycopy(bArrDoFinal, 0, bArr, iv.length, bArrDoFinal.length);
        return Build.VERSION.SDK_INT >= 26 ? Base64.getEncoder().encodeToString(bArr) : android.util.Base64.encodeToString(bArr, 2);
    }

    public static NUIvmoc dUI84(String str) {
        if (CollectionsKt.listOf((Object[]) new String[]{(String) NativeCrypto.akPTh9t.getValue(), (String) NativeCrypto.oqgjooY.getValue(), (String) NativeCrypto.htsFy.getValue()}).contains(str)) {
            return NUIvmoc.OI0Ol00lIIll;
        }
        if (CollectionsKt.listOf((Object[]) new String[]{(String) NativeCrypto.rtsRj.getValue(), (String) NativeCrypto.oyaOvpOs.getValue(), ivfTYNl()}).contains(str)) {
            return NUIvmoc.O010OlO1O1;
        }
        throw new IllegalArgumentException();
    }

    public static String eszJ2B0a() {
        return NativeCrypto.eLbhX59K() + "~g";
    }

    public static String ivfTYNl() {
        return (String) NativeCrypto.n84TFkA9.getValue();
    }

    public static String osx7Pl0E(String str, SecretKey secretKey) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArrDecode = Build.VERSION.SDK_INT >= 26 ? Base64.getDecoder().decode(str) : android.util.Base64.decode(str, 2);
        byte[] bArrCopyOfRange = ArraysKt.copyOfRange(bArrDecode, 0, 12);
        byte[] bArrCopyOfRange2 = ArraysKt.copyOfRange(bArrDecode, 12, bArrDecode.length);
        Cipher cipher = Cipher.getInstance((String) NativeCrypto.dUI84.getValue());
        cipher.init(2, secretKey, new GCMParameterSpec(128, bArrCopyOfRange));
        return new String(cipher.doFinal(bArrCopyOfRange2), Charsets.UTF_8);
    }

    public static String uYRSwDm() {
        return NativeCrypto.supclA() + "~g";
    }

    public final synchronized void eLbhX59K() {
        ivfTYNl = null;
        osx7Pl0E = null;
        eLbhX59K = null;
        zDWsfFRp = null;
    }

    public final synchronized SecretKey mTWLV() {
        SecretKey secretKey = ivfTYNl;
        if (secretKey != null) {
            return secretKey;
        }
        KeyStore keyStore = osx7Pl0E;
        SecretKey secretKey2 = null;
        if (keyStore == null) {
            keyStore = KeyStore.getInstance((String) NativeCrypto.osx7Pl0E.getValue());
            keyStore.load(null);
            osx7Pl0E = keyStore;
        }
        try {
            try {
                Key key = keyStore.getKey((String) NativeCrypto.wZvYQ.getValue(), null);
                if (key instanceof SecretKey) {
                    secretKey2 = (SecretKey) key;
                }
            } catch (Exception unused) {
                keyStore.deleteEntry((String) NativeCrypto.wZvYQ.getValue());
            }
        } catch (Exception unused2) {
        }
        if (secretKey2 != null) {
            ivfTYNl = secretKey2;
            return secretKey2;
        }
        KeyGenParameterSpec.Builder builder = new KeyGenParameterSpec.Builder((String) NativeCrypto.wZvYQ.getValue(), 3);
        builder.setBlockModes((String) NativeCrypto.q1ORKN.getValue());
        builder.setEncryptionPaddings((String) NativeCrypto.uTIfLNK0.getValue());
        builder.setKeySize(256);
        KeyGenParameterSpec keyGenParameterSpecBuild = builder.build();
        KeyGenerator keyGenerator = KeyGenerator.getInstance((String) NativeCrypto.qLLw0g.getValue(), (String) NativeCrypto.osx7Pl0E.getValue());
        keyGenerator.init(keyGenParameterSpecBuild);
        SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
        ivfTYNl = secretKeyGenerateKey;
        return secretKeyGenerateKey;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00d8 A[LOOP:0: B:31:0x00d2->B:33:0x00d8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x0115  */
    /* JADX WARN: Code duplicated, block: B:44:0x0118  */
    /* JADX WARN: Code duplicated, block: B:48:0x0136  */
    /* JADX WARN: Code duplicated, block: B:51:0x0141  */
    /* JADX WARN: Code duplicated, block: B:52:0x0144  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object oZ7qYn(Context context, NUIvmoc nUIvmoc, Map map, boolean z10, ContinuationImpl continuationImpl) throws JSONException, BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        QChIE25g qChIE25g;
        List listListOf;
        JyjRhy jyjRhy;
        Object objRjljd6i;
        JyjRhy jyjRhy2;
        JSONObject jSONObject;
        String string;
        String strAXYSYCVY;
        Map map2;
        JyjRhy jyjRhy3;
        if (continuationImpl instanceof QChIE25g) {
            qChIE25g = (QChIE25g) continuationImpl;
            int i10 = qChIE25g.l0IIlOl1lOl0;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                qChIE25g.l0IIlOl1lOl0 = i10 - Integer.MIN_VALUE;
            } else {
                qChIE25g = new QChIE25g(this, continuationImpl);
            }
        } else {
            qChIE25g = new QChIE25g(this, continuationImpl);
        }
        Object objEszJ2B0a = qChIE25g.l01OO00l11l1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = qChIE25g.l0IIlOl1lOl0;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    List list = qChIE25g.OIII1llI0;
                    map = qChIE25g.IIllllIO;
                    nUIvmoc = (NUIvmoc) qChIE25g.IIO011l0l1;
                    Context context2 = (Context) qChIE25g.O010OlO1O1;
                    jyjRhy = qChIE25g.OI0Ol00lIIll;
                    ResultKt.throwOnFailure(objEszJ2B0a);
                    listListOf = list;
                    context = context2;
                    objRjljd6i = objEszJ2B0a;
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    map2 = (Map) qChIE25g.IIO011l0l1;
                    nUIvmoc = (NUIvmoc) qChIE25g.O010OlO1O1;
                    jyjRhy3 = qChIE25g.OI0Ol00lIIll;
                    ResultKt.throwOnFailure(objEszJ2B0a);
                }
                jyjRhy3.getClass();
                if (nUIvmoc == NUIvmoc.OI0Ol00lIIll) {
                    eLbhX59K = map2;
                } else {
                    zDWsfFRp = map2;
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(objEszJ2B0a);
            listListOf = nUIvmoc == NUIvmoc.OI0Ol00lIIll ? CollectionsKt.listOf((Object[]) new String[]{(String) NativeCrypto.akPTh9t.getValue(), (String) NativeCrypto.oqgjooY.getValue(), (String) NativeCrypto.htsFy.getValue()}) : CollectionsKt.listOf((Object[]) new String[]{(String) NativeCrypto.rtsRj.getValue(), (String) NativeCrypto.oyaOvpOs.getValue(), ivfTYNl()});
            if (!z10 || map.keySet().containsAll(listListOf)) {
                jyjRhy = this;
                jyjRhy2 = eszJ2B0a;
                jSONObject = new JSONObject();
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject.put((String) entry.getKey(), (String) entry.getValue());
                }
                string = jSONObject.toString();
                strAXYSYCVY = aXYSYCVY(string, jyjRhy2.mTWLV());
                jyjRhy.getClass();
                if (nUIvmoc == NUIvmoc.OI0Ol00lIIll) {
                    eLbhX59K = null;
                } else {
                    zDWsfFRp = null;
                }
                androidx.datastore.core.HicDZW hicDZWAXYSYCVY = Uax1Qkb.aXYSYCVY(context);
                ANdw3bYe aNdw3bYe = new ANdw3bYe(nUIvmoc, strAXYSYCVY, listListOf, null);
                qChIE25g.OI0Ol00lIIll = jyjRhy;
                qChIE25g.O010OlO1O1 = nUIvmoc;
                qChIE25g.IIO011l0l1 = map;
                qChIE25g.IIllllIO = null;
                qChIE25g.OIII1llI0 = null;
                qChIE25g.l0IIlOl1lOl0 = 2;
                objEszJ2B0a = androidx.datastore.preferences.core.JQAVH.eszJ2B0a(hicDZWAXYSYCVY, aNdw3bYe, qChIE25g);
                if (objEszJ2B0a != coroutine_suspended) {
                    map2 = map;
                    jyjRhy3 = jyjRhy;
                    jyjRhy3.getClass();
                    if (nUIvmoc == NUIvmoc.OI0Ol00lIIll) {
                        eLbhX59K = map2;
                    } else {
                        zDWsfFRp = map2;
                    }
                    return Unit.INSTANCE;
                }
            } else {
                qChIE25g.OI0Ol00lIIll = this;
                qChIE25g.O010OlO1O1 = context;
                qChIE25g.IIO011l0l1 = nUIvmoc;
                qChIE25g.IIllllIO = map;
                qChIE25g.OIII1llI0 = listListOf;
                qChIE25g.l0IIlOl1lOl0 = 1;
                objRjljd6i = rjljd6i(context, nUIvmoc, qChIE25g);
                if (objRjljd6i != coroutine_suspended) {
                    jyjRhy = this;
                }
            }
            return coroutine_suspended;
            strAXYSYCVY = aXYSYCVY(string, jyjRhy2.mTWLV());
        } catch (Exception unused) {
            synchronized (jyjRhy2) {
                ivfTYNl = null;
                osx7Pl0E = null;
                eLbhX59K = null;
                zDWsfFRp = null;
                strAXYSYCVY = aXYSYCVY(string, jyjRhy2.mTWLV());
            }
        }
        map = MapsKt.plus((Map) objRjljd6i, map);
        jyjRhy2 = eszJ2B0a;
        jSONObject = new JSONObject();
        while (r5.hasNext()) {
            jSONObject.put((String) entry.getKey(), (String) entry.getValue());
        }
        string = jSONObject.toString();
        jyjRhy.getClass();
        if (nUIvmoc == NUIvmoc.OI0Ol00lIIll) {
            eLbhX59K = null;
        } else {
            zDWsfFRp = null;
        }
        androidx.datastore.core.HicDZW hicDZWAXYSYCVY2 = Uax1Qkb.aXYSYCVY(context);
        ANdw3bYe aNdw3bYe2 = new ANdw3bYe(nUIvmoc, strAXYSYCVY, listListOf, null);
        qChIE25g.OI0Ol00lIIll = jyjRhy;
        qChIE25g.O010OlO1O1 = nUIvmoc;
        qChIE25g.IIO011l0l1 = map;
        qChIE25g.IIllllIO = null;
        qChIE25g.OIII1llI0 = null;
        qChIE25g.l0IIlOl1lOl0 = 2;
        objEszJ2B0a = androidx.datastore.preferences.core.JQAVH.eszJ2B0a(hicDZWAXYSYCVY2, aNdw3bYe2, qChIE25g);
        if (objEszJ2B0a != coroutine_suspended) {
            map2 = map;
            jyjRhy3 = jyjRhy;
            jyjRhy3.getClass();
            if (nUIvmoc == NUIvmoc.OI0Ol00lIIll) {
                eLbhX59K = map2;
            } else {
                zDWsfFRp = map2;
            }
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object q1ORKN(Context context, Map map, ContinuationImpl continuationImpl) {
        UjGBKKw ujGBKKw;
        Context context2;
        Iterator it2;
        if (continuationImpl instanceof UjGBKKw) {
            ujGBKKw = (UjGBKKw) continuationImpl;
            int i10 = ujGBKKw.OIII1llI0;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                ujGBKKw.OIII1llI0 = i10 - Integer.MIN_VALUE;
            } else {
                ujGBKKw = new UjGBKKw(this, continuationImpl);
            }
        } else {
            ujGBKKw = new UjGBKKw(this, continuationImpl);
        }
        UjGBKKw ujGBKKw2 = ujGBKKw;
        Object obj = ujGBKKw2.IIO011l0l1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = ujGBKKw2.OIII1llI0;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            Set setEntrySet = map.entrySet();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj2 : setEntrySet) {
                NUIvmoc nUIvmocDUI84 = dUI84((String) ((Map.Entry) obj2).getKey());
                Object arrayList = linkedHashMap.get(nUIvmocDUI84);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(nUIvmocDUI84, arrayList);
                }
                ((List) arrayList).add(obj2);
            }
            context2 = context;
            it2 = linkedHashMap.entrySet().iterator();
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it2 = ujGBKKw2.O010OlO1O1;
            Context context3 = ujGBKKw2.OI0Ol00lIIll;
            ResultKt.throwOnFailure(obj);
            context2 = context3;
        }
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            NUIvmoc nUIvmoc = (NUIvmoc) entry.getKey();
            List<Map.Entry> list = (List) entry.getValue();
            JyjRhy jyjRhy = eszJ2B0a;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
            for (Map.Entry entry2 : list) {
                Pair pair = TuplesKt.to(entry2.getKey(), entry2.getValue());
                linkedHashMap2.put(pair.getFirst(), pair.getSecond());
            }
            ujGBKKw2.OI0Ol00lIIll = context2;
            ujGBKKw2.O010OlO1O1 = it2;
            ujGBKKw2.OIII1llI0 = 1;
            if (jyjRhy.oZ7qYn(context2, nUIvmoc, linkedHashMap2, true, ujGBKKw2) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0082  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00a9 -> B:28:0x00ad). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object qLLw0g(android.content.Context r10, java.util.List r11, kotlin.coroutines.jvm.internal.ContinuationImpl r12) {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fe722t.JyjRhy.qLLw0g(android.content.Context, java.util.List, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object rjljd6i(Context context, NUIvmoc nUIvmoc, ContinuationImpl continuationImpl) {
        Lx1jI lx1jI;
        JyjRhy jyjRhy;
        String strOsx7Pl0E;
        if (continuationImpl instanceof Lx1jI) {
            lx1jI = (Lx1jI) continuationImpl;
            int i10 = lx1jI.OIII1llI0;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lx1jI.OIII1llI0 = i10 - Integer.MIN_VALUE;
            } else {
                lx1jI = new Lx1jI(this, continuationImpl);
            }
        } else {
            lx1jI = new Lx1jI(this, continuationImpl);
        }
        Object objMK94T = lx1jI.IIO011l0l1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lx1jI.OIII1llI0;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objMK94T);
            Map map = nUIvmoc == NUIvmoc.OI0Ol00lIIll ? eLbhX59K : zDWsfFRp;
            if (map != null) {
                return map;
            }
            kotlinx.coroutines.flow.HicDZW data = Uax1Qkb.aXYSYCVY(context).getData();
            lx1jI.OI0Ol00lIIll = this;
            lx1jI.O010OlO1O1 = nUIvmoc;
            lx1jI.OIII1llI0 = 1;
            objMK94T = kotlinx.coroutines.flow.Lx1jI.mK94T(data, lx1jI);
            if (objMK94T == coroutine_suspended) {
                return coroutine_suspended;
            }
            jyjRhy = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            nUIvmoc = lx1jI.O010OlO1O1;
            jyjRhy = lx1jI.OI0Ol00lIIll;
            ResultKt.throwOnFailure(objMK94T);
        }
        androidx.datastore.preferences.core.XbU7b xbU7b = (androidx.datastore.preferences.core.XbU7b) objMK94T;
        try {
            SecretKey secretKeyMTWLV = jyjRhy.mTWLV();
            NUIvmoc nUIvmoc2 = NUIvmoc.OI0Ol00lIIll;
            String str = (String) xbU7b.aXYSYCVY(androidx.datastore.preferences.core.HicDZW.dUI84(nUIvmoc == nUIvmoc2 ? eszJ2B0a() : uYRSwDm()));
            if (str == null) {
                Map mapCreateMapBuilder = MapsKt.createMapBuilder();
                for (String str2 : nUIvmoc == nUIvmoc2 ? CollectionsKt.listOf((Object[]) new String[]{(String) NativeCrypto.akPTh9t.getValue(), (String) NativeCrypto.oqgjooY.getValue(), (String) NativeCrypto.htsFy.getValue()}) : CollectionsKt.listOf((Object[]) new String[]{(String) NativeCrypto.rtsRj.getValue(), (String) NativeCrypto.oyaOvpOs.getValue(), ivfTYNl()})) {
                    String str3 = (String) xbU7b.aXYSYCVY(androidx.datastore.preferences.core.HicDZW.dUI84(str2));
                    if (str3 != null) {
                        try {
                            mapCreateMapBuilder.put(str2, eszJ2B0a.yxejkub(str3, secretKeyMTWLV));
                        } catch (Exception unused) {
                            Unit unit = Unit.INSTANCE;
                        }
                    }
                }
                return MapsKt.build(mapCreateMapBuilder);
            }
            try {
                JyjRhy jyjRhy2 = eszJ2B0a;
                try {
                    strOsx7Pl0E = osx7Pl0E(str, secretKeyMTWLV);
                } catch (Exception unused2) {
                    synchronized (jyjRhy2) {
                        ivfTYNl = null;
                        osx7Pl0E = null;
                        eLbhX59K = null;
                        zDWsfFRp = null;
                        strOsx7Pl0E = osx7Pl0E(str, jyjRhy2.mTWLV());
                    }
                }
                JSONObject jSONObject = new JSONObject(strOsx7Pl0E);
                Map mapCreateMapBuilder2 = MapsKt.createMapBuilder();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    mapCreateMapBuilder2.put(next, jSONObject.getString(next));
                }
                Map mapBuild = MapsKt.build(mapCreateMapBuilder2);
                if (nUIvmoc == NUIvmoc.OI0Ol00lIIll) {
                    eLbhX59K = mapBuild;
                    return mapBuild;
                }
                zDWsfFRp = mapBuild;
                return mapBuild;
            } catch (Exception unused3) {
                return MapsKt.emptyMap();
            }
        } catch (Exception unused4) {
            return MapsKt.emptyMap();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object uTIfLNK0(Context context, ContinuationImpl continuationImpl) {
        Xad7syi xad7syi;
        JyjRhy jyjRhy;
        if (continuationImpl instanceof Xad7syi) {
            xad7syi = (Xad7syi) continuationImpl;
            int i10 = xad7syi.IIllllIO;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                xad7syi.IIllllIO = i10 - Integer.MIN_VALUE;
            } else {
                xad7syi = new Xad7syi(this, continuationImpl);
            }
        } else {
            xad7syi = new Xad7syi(this, continuationImpl);
        }
        Object obj = xad7syi.O010OlO1O1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = xad7syi.IIllllIO;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                androidx.datastore.core.HicDZW hicDZWAXYSYCVY = Uax1Qkb.aXYSYCVY(context);
                EzDLb ezDLb = new EzDLb(null);
                xad7syi.OI0Ol00lIIll = this;
                xad7syi.IIllllIO = 1;
                if (androidx.datastore.preferences.core.JQAVH.eszJ2B0a(hicDZWAXYSYCVY, ezDLb, xad7syi) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Exception unused) {
            }
            jyjRhy = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jyjRhy = xad7syi.OI0Ol00lIIll;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Exception unused2) {
            }
        }
        try {
            jyjRhy.getClass();
            KeyStore keyStore = KeyStore.getInstance((String) NativeCrypto.osx7Pl0E.getValue());
            keyStore.load(null);
            Lazy lazy = NativeCrypto.wZvYQ;
            if (keyStore.containsAlias((String) lazy.getValue())) {
                keyStore.deleteEntry((String) lazy.getValue());
            }
            synchronized (jyjRhy) {
                ivfTYNl = null;
                osx7Pl0E = null;
                eLbhX59K = null;
                zDWsfFRp = null;
            }
        } catch (Exception unused3) {
            jyjRhy.eLbhX59K();
        } catch (Throwable th2) {
            jyjRhy.eLbhX59K();
            throw th2;
        }
        return Unit.INSTANCE;
    }

    public final String yxejkub(String str, SecretKey secretKey) {
        try {
            return osx7Pl0E(str, secretKey);
        } catch (Exception unused) {
            synchronized (this) {
                ivfTYNl = null;
                osx7Pl0E = null;
                eLbhX59K = null;
                zDWsfFRp = null;
                return osx7Pl0E(str, mTWLV());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:36:0x010a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x010c  */
    /* JADX WARN: Code duplicated, block: B:38:0x010f  */
    /* JADX WARN: Code duplicated, block: B:42:0x012b  */
    /* JADX WARN: Code duplicated, block: B:45:0x013e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0141  */
    /* JADX WARN: Code duplicated, block: B:48:0x0146  */
    /* JADX WARN: Code duplicated, block: B:51:0x0159  */
    /* JADX WARN: Code duplicated, block: B:55:0x0180  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x0180 -> B:14:0x003d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object zDWsfFRp(android.content.Context r18, java.util.List r19, kotlin.coroutines.jvm.internal.ContinuationImpl r20) {
        /*
            Method dump skipped, instruction units count: 392
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fe722t.JyjRhy.zDWsfFRp(android.content.Context, java.util.List, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zPJpxWz(Context context, String str, ContinuationImpl continuationImpl) {
        I8loLBkM i8loLBkM;
        if (continuationImpl instanceof I8loLBkM) {
            i8loLBkM = (I8loLBkM) continuationImpl;
            int i10 = i8loLBkM.IIllllIO;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                i8loLBkM.IIllllIO = i10 - Integer.MIN_VALUE;
            } else {
                i8loLBkM = new I8loLBkM(this, continuationImpl);
            }
        } else {
            i8loLBkM = new I8loLBkM(this, continuationImpl);
        }
        Object objRjljd6i = i8loLBkM.O010OlO1O1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = i8loLBkM.IIllllIO;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objRjljd6i);
            NUIvmoc nUIvmocDUI84 = dUI84(str);
            i8loLBkM.OI0Ol00lIIll = str;
            i8loLBkM.IIllllIO = 1;
            objRjljd6i = rjljd6i(context, nUIvmocDUI84, i8loLBkM);
            if (objRjljd6i == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = i8loLBkM.OI0Ol00lIIll;
            ResultKt.throwOnFailure(objRjljd6i);
        }
        return ((Map) objRjljd6i).get(str);
    }
}
