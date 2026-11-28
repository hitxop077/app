package tf9n8a5;

import easypay.manager.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.UByte;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class CWlPQz9u {
    public static Map aXYSYCVY(File file, List algorithms) {
        Intrinsics.checkNotNullParameter(algorithms, "algorithms");
        if (!file.exists() || !file.isFile()) {
            return MapsKt.emptyMap();
        }
        if (file.length() > ((long) Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN) * 1048576) {
            return MapsKt.emptyMap();
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(algorithms, 10)), 16));
            for (Object obj : algorithms) {
                linkedHashMap.put(obj, MessageDigest.getInstance((String) obj));
            }
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[65536];
                while (true) {
                    int i10 = fileInputStream.read(bArr);
                    if (i10 == -1) {
                        break;
                    }
                    Iterator it2 = linkedHashMap.values().iterator();
                    while (it2.hasNext()) {
                        ((MessageDigest) it2.next()).update(bArr, 0, i10);
                    }
                    LogUtil.error$default(LogUtil.INSTANCE, "HashUtil", e.toString(), null, 4, null);
                    return MapsKt.emptyMap();
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(fileInputStream, null);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
                for (Object obj2 : linkedHashMap.entrySet()) {
                    Object key = ((Map.Entry) obj2).getKey();
                    byte[] bArrDigest = ((MessageDigest) ((Map.Entry) obj2).getValue()).digest();
                    Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                    linkedHashMap2.put(key, eszJ2B0a(bArrDigest));
                }
                return linkedHashMap2;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(fileInputStream, th2);
                    throw th3;
                }
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "HashUtil", e10.toString(), null, 4, null);
            return MapsKt.emptyMap();
        } catch (OutOfMemoryError e11) {
            LogUtil.error$default(LogUtil.INSTANCE, "HashUtil", e11.toString(), null, 4, null);
            return MapsKt.emptyMap();
        }
    }

    public static String eszJ2B0a(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (byte b10 : bArr) {
            String string = Integer.toString((b10 & UByte.MAX_VALUE) + 256, CharsKt.checkRadix(16));
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String strSubstring = string.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb2.append(strSubstring);
        }
        String string2 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }
}
