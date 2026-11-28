package V9;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import klo.yui.bnm.NativeInteractor;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.ranges.RangesKt;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.RuleTiming;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ScanProgress;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class ZIAa4n {
    public static final Lx1jI aXYSYCVY = new Lx1jI();
    public static volatile ZIAa4n eLbhX59K;
    public final AjKBk eszJ2B0a;

    public ZIAa4n(kotlinx.coroutines.QLaNltKD qLaNltKD) {
        RFQ3AA8 rfq3aa8 = RFQ3AA8.ihueSqAL;
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        this.eszJ2B0a = new AjKBk(rfq3aa8, N5ObrQe.mtSuTx, SetsKt.setOf(47));
        kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new JQAVH(this, null), 3, null);
    }

    public static ScanProgress aXYSYCVY(Ctz0A ctz0A) {
        long j10 = ctz0A.eszJ2B0a;
        String strName = ctz0A.eLbhX59K.name();
        Set<Map.Entry> setEntrySet = ctz0A.aXYSYCVY.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10)), 16));
        for (Map.Entry entry : setEntrySet) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            Bv3FS bv3FS = (Bv3FS) entry.getValue();
            int i10 = ((iIntValue * 1327217909) & IntCompanionObject.MAX_VALUE) ^ 1597642697;
            long j11 = j10;
            Pair pair = TuplesKt.to(Integer.valueOf(i10), new RuleTiming(i10, bv3FS.aXYSYCVY.name(), bv3FS.eLbhX59K, bv3FS.zDWsfFRp, bv3FS.ivfTYNl - ctz0A.rjljd6i));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
            j10 = j11;
        }
        return new ScanProgress(j10, strName, linkedHashMap, ctz0A.zDWsfFRp, ctz0A.ivfTYNl, ctz0A.osx7Pl0E, ctz0A.dUI84, ctz0A.oZ7qYn, ctz0A.zPJpxWz - ctz0A.rjljd6i);
    }

    public static void eszJ2B0a(Ctz0A ctz0A) {
        try {
            NativeInteractor.INSTANCE.rt84mp(ctz0A.qLLw0g);
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "KotlinSecurity", "rt84mp: " + e10, null, 4, null);
        }
        N5ObrQe.x2vAwiG2.eLbhX59K(Unit.INSTANCE);
        try {
            N5ObrQe.xsLK.eLbhX59K(aXYSYCVY(ctz0A));
        } catch (Exception e11) {
            LogUtil.INSTANCE.error("KotlinSecurity", "evente emit failed: " + e11, e11);
        }
        LogUtil logUtil = LogUtil.INSTANCE;
        Objects.toString(ctz0A.eLbhX59K);
        logUtil.getClass();
        if (ctz0A.osx7Pl0E > 0) {
            Collection collectionValues = ctz0A.aXYSYCVY.values();
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionValues) {
                if (((Bv3FS) obj).aXYSYCVY == LNd998w.ERROR) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj2 = arrayList.get(i10);
                i10++;
                LogUtil logUtil2 = LogUtil.INSTANCE;
                int i11 = ((Bv3FS) obj2).eszJ2B0a;
                logUtil2.getClass();
            }
        }
    }
}
