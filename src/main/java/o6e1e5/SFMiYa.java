package o6e1e5;

import android.graphics.Rect;
import android.util.Pair;
import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.CkUmZ9;
import androidx.camera.core.impl.D4KLUvX;
import androidx.camera.core.impl.GAJbYy;
import androidx.camera.core.impl.GMtmhHQ;
import androidx.camera.core.impl.Ncz6mJ;
import androidx.camera.core.impl.RNKsLmd;
import androidx.camera.core.impl.S9Hj6Bxi;
import androidx.camera.core.impl.SvaBAkIt;
import androidx.camera.core.impl.UjGBKKw;
import irvr1b.RkdvoZ;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import nuw20tz.AfGFIA;
import nuw20tz.HUwff;
import nuw20tz.Sk4GIh;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class SFMiYa implements VVpVRy {
    public final CkUmZ9 eLbhX59K;
    public RNKsLmd zDWsfFRp;

    public SFMiYa(CkUmZ9 useCaseConfigFactory, RNKsLmd rNKsLmd) {
        Intrinsics.checkNotNullParameter(useCaseConfigFactory, "useCaseConfigFactory");
        this.eLbhX59K = useCaseConfigFactory;
        this.zDWsfFRp = rNKsLmd;
    }

    @Override // o6e1e5.VVpVRy
    public void aXYSYCVY(RNKsLmd cameraDeviceSurfaceManager) {
        Intrinsics.checkNotNullParameter(cameraDeviceSurfaceManager, "cameraDeviceSurfaceManager");
        this.zDWsfFRp = cameraDeviceSurfaceManager;
    }

    public final Pair eLbhX59K(int i10, UjGBKKw ujGBKKw, List list) {
        ArrayList arrayList = new ArrayList();
        String strIvfTYNl = ujGBKKw.ivfTYNl();
        Intrinsics.checkNotNullExpressionValue(strIvfTYNl, "getCameraId(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Sk4GIh sk4GIh = (Sk4GIh) it2.next();
            GAJbYy gAJbYyDUI84 = sk4GIh.dUI84();
            if (gAJbYyDUI84 == null) {
                throw new IllegalArgumentException("Attached stream spec cannot be null for already attached use cases.");
            }
            RNKsLmd rNKsLmd = this.zDWsfFRp;
            if (rNKsLmd == null) {
                throw new IllegalStateException("Required value was null.");
            }
            int iMTWLV = sk4GIh.mTWLV();
            Size sizeOZ7qYn = sk4GIh.oZ7qYn();
            if (sizeOZ7qYn == null) {
                throw new IllegalArgumentException("Attached surface resolution cannot be null for already attached use cases.");
            }
            S9Hj6Bxi s9Hj6BxiEszJ2B0a = rNKsLmd.eszJ2B0a(i10, strIvfTYNl, iMTWLV, sizeOZ7qYn, sk4GIh.q1ORKN().bzHsCEa());
            Intrinsics.checkNotNullExpressionValue(s9Hj6BxiEszJ2B0a, "transformSurfaceConfig(...)");
            int iMTWLV2 = sk4GIh.mTWLV();
            Size sizeOZ7qYn2 = sk4GIh.oZ7qYn();
            Intrinsics.checkNotNull(sizeOZ7qYn2);
            AfGFIA afGFIAAXYSYCVY = gAJbYyDUI84.aXYSYCVY();
            List listRCZ0V = n71byuu.W7Cnq5.rCZ0V(sk4GIh);
            D4KLUvX d4KLUvXZDWsfFRp = gAJbYyDUI84.zDWsfFRp();
            int iQ1ORKN = sk4GIh.q1ORKN().q1ORKN(0);
            Range rangeFIz14cTt = sk4GIh.q1ORKN().fIz14cTt(GAJbYy.eszJ2B0a);
            if (rangeFIz14cTt == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            androidx.camera.core.impl.XbU7b xbU7bEszJ2B0a = androidx.camera.core.impl.XbU7b.eszJ2B0a(s9Hj6BxiEszJ2B0a, iMTWLV2, sizeOZ7qYn2, afGFIAAXYSYCVY, listRCZ0V, d4KLUvXZDWsfFRp, iQ1ORKN, rangeFIz14cTt, sk4GIh.q1ORKN().hOK23P5());
            Intrinsics.checkNotNullExpressionValue(xbU7bEszJ2B0a, "create(...)");
            arrayList.add(xbU7bEszJ2B0a);
            linkedHashMap2.put(xbU7bEszJ2B0a, sk4GIh);
            linkedHashMap.put(sk4GIh, gAJbYyDUI84);
        }
        return new Pair(linkedHashMap, linkedHashMap2);
    }

    @Override // o6e1e5.VVpVRy
    public Bv3FS eszJ2B0a(int i10, UjGBKKw cameraInfoInternal, List newUseCases, List attachedUseCases, GMtmhHQ cameraConfig, int i11, Range targetFrameRate, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(cameraInfoInternal, "cameraInfoInternal");
        Intrinsics.checkNotNullParameter(newUseCases, "newUseCases");
        Intrinsics.checkNotNullParameter(attachedUseCases, "attachedUseCases");
        Intrinsics.checkNotNullParameter(cameraConfig, "cameraConfig");
        Intrinsics.checkNotNullParameter(targetFrameRate, "targetFrameRate");
        Pair pairELbhX59K = eLbhX59K(i10, cameraInfoInternal, attachedUseCases);
        Object second = pairELbhX59K.second;
        Intrinsics.checkNotNullExpressionValue(second, "second");
        Map mapF4bPf = XbU7b.f4bPf(newUseCases, cameraConfig.zPJpxWz(), this.eLbhX59K, i11, targetFrameRate);
        Intrinsics.checkNotNullExpressionValue(mapF4bPf, "getConfigs(...)");
        Bv3FS bv3FSZDWsfFRp = zDWsfFRp(i10, cameraInfoInternal, newUseCases, (Map) second, mapF4bPf, z10, z11);
        Object first = pairELbhX59K.first;
        Intrinsics.checkNotNullExpressionValue(first, "first");
        return new Bv3FS(MapsKt.plus((Map) first, bv3FSZDWsfFRp.aXYSYCVY()), bv3FSZDWsfFRp.eszJ2B0a());
    }

    public final Bv3FS zDWsfFRp(int i10, UjGBKKw ujGBKKw, List list, Map map, Map map2, boolean z10, boolean z11) {
        int iELbhX59K;
        Rect rectMTWLV;
        U080F u080f;
        Iterator it2;
        String strIvfTYNl = ujGBKKw.ivfTYNl();
        Intrinsics.checkNotNullExpressionValue(strIvfTYNl, "getCameraId(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (list.isEmpty()) {
            iELbhX59K = IntCompanionObject.MAX_VALUE;
        } else {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            try {
                rectMTWLV = ujGBKKw.mTWLV();
                loop0: while (true) {
                    boolean z12 = false;
                    while (true) {
                        if (!it2.hasNext()) {
                            RNKsLmd rNKsLmd = this.zDWsfFRp;
                            if (rNKsLmd == null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            SvaBAkIt svaBAkItZDWsfFRp = rNKsLmd.zDWsfFRp(i10, strIvfTYNl, new ArrayList(map.keySet()), linkedHashMap3, z12, XbU7b.hOK23P5(list), z10, z11);
                            Intrinsics.checkNotNullExpressionValue(svaBAkItZDWsfFRp, "getSuggestedStreamSpecs(...)");
                            Map mapEszJ2B0a = svaBAkItZDWsfFRp.eszJ2B0a();
                            Map mapAXYSYCVY = svaBAkItZDWsfFRp.aXYSYCVY();
                            iELbhX59K = svaBAkItZDWsfFRp.eLbhX59K();
                            for (Map.Entry entry : linkedHashMap2.entrySet()) {
                                Object value = entry.getValue();
                                Object obj = mapEszJ2B0a.get(entry.getKey());
                                if (obj == null) {
                                    throw new IllegalArgumentException("Required value was null.");
                                }
                                linkedHashMap.put(value, obj);
                            }
                            for (Map.Entry entry2 : mapAXYSYCVY.entrySet()) {
                                if (map.containsKey(entry2.getKey())) {
                                    Object obj2 = map.get(entry2.getKey());
                                    if (obj2 == null) {
                                        throw new IllegalArgumentException("Required value was null.");
                                    }
                                    linkedHashMap.put(obj2, entry2.getValue());
                                }
                            }
                            break loop0;
                        }
                        Sk4GIh sk4GIh = (Sk4GIh) it2.next();
                        Object obj3 = map2.get(sk4GIh);
                        if (obj3 == null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        XbU7b.AAnYcst aAnYcst = (XbU7b.AAnYcst) obj3;
                        Ncz6mJ ncz6mJCeTXybVl = sk4GIh.ceTXybVl(ujGBKKw, aAnYcst.eszJ2B0a, aAnYcst.aXYSYCVY);
                        Intrinsics.checkNotNullExpressionValue(ncz6mJCeTXybVl, "mergeConfigs(...)");
                        linkedHashMap2.put(ncz6mJCeTXybVl, sk4GIh);
                        List listUTIfLNK0 = u080f.uTIfLNK0(ncz6mJCeTXybVl);
                        Intrinsics.checkNotNullExpressionValue(listUTIfLNK0, "getSortedSupportedOutputSizes(...)");
                        linkedHashMap3.put(ncz6mJCeTXybVl, listUTIfLNK0);
                        if ((sk4GIh instanceof HUwff) || (sk4GIh instanceof n71byuu.W7Cnq5)) {
                            if (ncz6mJCeTXybVl.n84TFkA9() == 2) {
                                z12 = true;
                            }
                        }
                    }
                }
            } catch (NullPointerException unused) {
                rectMTWLV = null;
            }
            u080f = new U080F(ujGBKKw, rectMTWLV != null ? RkdvoZ.uTIfLNK0(rectMTWLV) : null);
            it2 = list.iterator();
        }
        return new Bv3FS(linkedHashMap, iELbhX59K);
    }
}
