package vu;

import android.content.Context;
import android.util.Base64;
import java.io.File;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.YcaGN;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class XbU7b {
    public static androidx.datastore.core.HicDZW aXYSYCVY;
    public static volatile boolean ivfTYNl;
    public static volatile boolean osx7Pl0E;
    public static final XbU7b eszJ2B0a = new XbU7b();
    public static final ConcurrentHashMap eLbhX59K = new ConcurrentHashMap();
    public static final QLaNltKD zDWsfFRp = YcaGN.eszJ2B0a(S104V.aXYSYCVY(null, 1, null).plus(Q5YIo.aXYSYCVY()));

    public static String dUI84(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        ConcurrentHashMap concurrentHashMap = eLbhX59K;
        String str = (String) concurrentHashMap.get(key);
        if (str != null || ivfTYNl) {
            return str;
        }
        oZ7qYn();
        return (String) concurrentHashMap.get(key);
    }

    public static void eLbhX59K() {
        byte[] bArrDecode;
        try {
            QLaNltKD qLaNltKD = zDWsfFRp;
            String str = (String) kotlinx.coroutines.HicDZW.ivfTYNl(qLaNltKD.getCoroutineContext(), new Lx1jI(null));
            if (str == null || str.length() == 0) {
                byte[] bArr = new byte[16];
                new SecureRandom().nextBytes(bArr);
                String strEncodeToString = Base64.encodeToString(bArr, 2);
                Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
                kotlinx.coroutines.HicDZW.ivfTYNl(qLaNltKD.getCoroutineContext(), new JmXmcSi(strEncodeToString, null));
                bArrDecode = bArr;
            } else {
                bArrDecode = Base64.decode(str, 2);
                Intrinsics.checkNotNull(bArrDecode);
            }
            LksRT6.eszJ2B0a.eLbhX59K(bArrDecode);
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "SecureDataStore", "crypto configure failed: " + e10, null, 4, null);
        }
    }

    public static void ivfTYNl(String prefix) {
        int i10;
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        oZ7qYn();
        Set setKeySet = eLbhX59K.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = setKeySet.iterator();
        while (true) {
            i10 = 0;
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            String str = (String) next;
            Intrinsics.checkNotNull(str);
            if (StringsKt.startsWith$default(str, prefix, false, 2, (Object) null)) {
                arrayList.add(next);
            }
        }
        int size = arrayList.size();
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            eLbhX59K.remove((String) obj);
        }
        if (LksRT6.zDWsfFRp()) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(zDWsfFRp, null, null, new AXWzg4r(prefix, arrayList, null), 3, null);
        }
    }

    public static void oZ7qYn() {
        if (ivfTYNl || aXYSYCVY == null) {
            return;
        }
        try {
            kotlinx.coroutines.HicDZW.ivfTYNl(zDWsfFRp.getCoroutineContext(), new HicDZW(null));
            ivfTYNl = true;
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "SecureDataStore", "ensureHydrated failed: " + e10, null, 4, null);
        }
    }

    public static boolean osx7Pl0E(String str, String str2) {
        try {
            Pair pairIvfTYNl = LksRT6.ivfTYNl(str2);
            eLbhX59K.put((String) pairIvfTYNl.component1(), (String) pairIvfTYNl.component2());
            return true;
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "SecureDataStore", "skip unreadable entry: " + e10 + " | token=" + str + " | " + LksRT6.eszJ2B0a(str2), null, 4, null);
            return false;
        }
    }

    public static void q1ORKN(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        eLbhX59K.put(key, value);
        if (LksRT6.zDWsfFRp()) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(zDWsfFRp, null, null, new N1vNRFSd(key, value, null), 3, null);
        }
    }

    public static void qLLw0g() {
        try {
            kotlinx.coroutines.HicDZW.ivfTYNl(zDWsfFRp.getCoroutineContext(), new XR9Xco(LksRT6.osx7Pl0E("main:app_protectt_d_id"), null));
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "SecureDataStore", "drop D_ID failed: " + e10, null, 4, null);
        }
    }

    public static File rjljd6i(Context context) {
        File file = new File(context.getNoBackupFilesDir(), "protectt_secure_store.preferences_pb");
        File fileEszJ2B0a = androidx.datastore.preferences.AAnYcst.eszJ2B0a(context, "protectt_secure_store");
        if (fileEszJ2B0a.exists()) {
            try {
                if (file.exists()) {
                    fileEszJ2B0a.delete();
                    return file;
                }
                if (fileEszJ2B0a.renameTo(file) || (FilesKt.copyTo$default(fileEszJ2B0a, file, false, 0, 6, null).exists() && fileEszJ2B0a.delete())) {
                    osx7Pl0E = true;
                    return file;
                }
            } catch (Exception e10) {
                LogUtil.error$default(LogUtil.INSTANCE, "SecureDataStore", "move store to no_backup failed: " + e10, null, 4, null);
            }
        }
        return file;
    }

    public static void zDWsfFRp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (aXYSYCVY != null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        androidx.datastore.preferences.core.N1vNRFSd n1vNRFSd = androidx.datastore.preferences.core.N1vNRFSd.eszJ2B0a;
        QLaNltKD qLaNltKD = zDWsfFRp;
        aXYSYCVY = androidx.datastore.preferences.core.N1vNRFSd.eLbhX59K(n1vNRFSd, null, null, qLaNltKD, new GU39Hcg(applicationContext), 3, null);
        eLbhX59K();
        if (!LksRT6.zDWsfFRp()) {
            ivfTYNl = true;
            LogUtil.error$default(LogUtil.INSTANCE, "SecureDataStore", "crypto unavailable; SecureDataStore running cache-only", null, 4, null);
            return;
        }
        if (osx7Pl0E) {
            qLLw0g();
        }
        if (aXYSYCVY == null) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new VVpVRy(null), 3, null);
    }

    public static LinkedHashMap zPJpxWz(String prefix) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        oZ7qYn();
        ConcurrentHashMap concurrentHashMap = eLbhX59K;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            if (StringsKt.startsWith$default((String) entry.getKey(), prefix, false, 2, (Object) null)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(StringsKt.removePrefix((String) entry2.getKey(), (CharSequence) prefix), entry2.getValue());
        }
        return linkedHashMap2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00cd, code lost:
    
        if (r7.eszJ2B0a(r2, r0) == r1) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object aXYSYCVY(kotlin.coroutines.jvm.internal.ContinuationImpl r13) {
        /*
            Method dump skipped, instruction units count: 250
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vu.XbU7b.aXYSYCVY(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eszJ2B0a(List list, ContinuationImpl continuationImpl) {
        W7Cnq5 w7Cnq5;
        if (continuationImpl instanceof W7Cnq5) {
            w7Cnq5 = (W7Cnq5) continuationImpl;
            int i10 = w7Cnq5.jy5Wq;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                w7Cnq5.jy5Wq = i10 - Integer.MIN_VALUE;
            } else {
                w7Cnq5 = new W7Cnq5(this, continuationImpl);
            }
        } else {
            w7Cnq5 = new W7Cnq5(this, continuationImpl);
        }
        Object obj = w7Cnq5.zhrt;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = w7Cnq5.jy5Wq;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.datastore.core.HicDZW hicDZW = aXYSYCVY;
                if (hicDZW == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.ENTITY_TYPE_STORE);
                    hicDZW = null;
                }
                LNd998w lNd998w = new LNd998w(list, null);
                w7Cnq5.ihueSqAL = list;
                w7Cnq5.jy5Wq = 1;
                if (androidx.datastore.preferences.core.JQAVH.eszJ2B0a(hicDZW, lNd998w, w7Cnq5) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = w7Cnq5.ihueSqAL;
                ResultKt.throwOnFailure(obj);
            }
            LogUtil logUtil = LogUtil.INSTANCE;
            list.size();
            logUtil.getClass();
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "SecureDataStore", "purge dead entries failed: " + e10, null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
