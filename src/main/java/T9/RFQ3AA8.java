package T9;

import android.content.Context;
import com.google.gson.Gson;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.UByte;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RFQ3AA8 {
    public static String aXYSYCVY(LinkedHashMap linkedHashMap) {
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        String str = "";
        if (linkedHashMap != null) {
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str2 = (String) entry.getKey();
                String str3 = (String) entry.getValue();
                linkedHashMap2.put(str2, str3);
                if (!StringsKt.contains$default((CharSequence) str2, (CharSequence) "AndroidManifest.xml", false, 2, (Object) null)) {
                    str = ((Object) str) + str3;
                }
            }
        }
        return U9.MY3jR.aXYSYCVY(str) + "@" + new Gson().toJson(linkedHashMap2);
    }

    public static String eLbhX59K(ZipFile zipFile, ZipEntry zipEntry) throws IOException {
        int i10;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            InputStream inputStream = zipFile.getInputStream(zipEntry);
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i11 = inputStream.read(bArr);
                    if (i11 == -1) {
                        break;
                    }
                    messageDigest.update(bArr, 0, i11);
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(inputStream, null);
                byte[] bArrDigest = messageDigest.digest();
                StringBuilder sb2 = new StringBuilder(bArrDigest.length * 2);
                for (byte b10 : bArrDigest) {
                    sb2.append(String.format("%02x", Integer.valueOf(b10 & UByte.MAX_VALUE)));
                }
                String string = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "bytesToHex(...)");
                return string;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(inputStream, th2);
                    throw th3;
                }
            }
        } catch (NoSuchAlgorithmException e10) {
            LogUtil.INSTANCE.error("MultiDexHasher", e10.toString(), e10);
            return "";
        }
    }

    public static String ivfTYNl(LinkedHashMap linkedHashMap) {
        String str = "";
        if (linkedHashMap != null) {
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str2 = (String) entry.getKey();
                String str3 = (String) entry.getValue();
                if (!StringsKt.contains$default((CharSequence) str2, (CharSequence) "AndroidManifest.xml", false, 2, (Object) null)) {
                    str = ((Object) str) + str3;
                }
            }
        }
        return str;
    }

    public static LinkedHashMap zDWsfFRp(String apkPath) {
        Intrinsics.checkNotNullParameter(apkPath, "apkPath");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        ZipFile zipFile = new ZipFile(apkPath);
        try {
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            Intrinsics.checkNotNullExpressionValue(enumerationEntries, "entries(...)");
            Iterator it2 = CollectionsKt.iterator(enumerationEntries);
            while (it2.hasNext()) {
                ZipEntry zipEntry = (ZipEntry) it2.next();
                if (!zipEntry.isDirectory()) {
                    if (Intrinsics.areEqual(zipEntry.getName(), "AndroidManifest.xml")) {
                        RFQ3AA8 rfq3aa8 = GU39Hcg.eLbhX59K;
                        Intrinsics.checkNotNull(zipEntry);
                        linkedHashMap.put("AndroidManifest.xml", eLbhX59K(zipFile, zipEntry));
                    } else {
                        String name = zipEntry.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        if (GU39Hcg.ivfTYNl.matches(name)) {
                            String name2 = zipEntry.getName();
                            Intrinsics.checkNotNull(zipEntry);
                            arrayList.add(TuplesKt.to(name2, eLbhX59K(zipFile, zipEntry)));
                        }
                    }
                }
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(zipFile, null);
            CollectionsKt.sortWith(arrayList, new LNd998w());
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                Pair pair = (Pair) obj;
                linkedHashMap.put((String) pair.component1(), (String) pair.component2());
            }
            if (!linkedHashMap.containsKey("AndroidManifest.xml")) {
                throw new IllegalStateException("AndroidManifest.xml not found in APK");
            }
            if (linkedHashMap.size() > 1) {
                return linkedHashMap;
            }
            throw new IllegalStateException("No classes*.dex files found in APK");
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                CloseableKt.closeFinally(zipFile, th2);
                throw th3;
            }
        }
    }

    public final GU39Hcg eszJ2B0a(Context context) {
        GU39Hcg gU39Hcg;
        Intrinsics.checkNotNullParameter(context, "context");
        GU39Hcg gU39Hcg2 = GU39Hcg.zDWsfFRp;
        if (gU39Hcg2 != null) {
            return gU39Hcg2;
        }
        synchronized (this) {
            gU39Hcg = GU39Hcg.zDWsfFRp;
            if (gU39Hcg == null) {
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                gU39Hcg = new GU39Hcg(applicationContext);
                GU39Hcg.zDWsfFRp = gU39Hcg;
            }
        }
        return gU39Hcg;
    }
}
