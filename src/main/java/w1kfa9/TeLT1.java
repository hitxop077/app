package w1kfa9;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class TeLT1 {
    public static final androidx.camera.core.impl.D4KLUvX.MY3jR aXYSYCVY;
    public static final Map eLbhX59K;
    public static final TeLT1 eszJ2B0a = new TeLT1();
    public static final Map zDWsfFRp;

    static {
        Class cls = Long.TYPE;
        Intrinsics.checkNotNull(cls);
        androidx.camera.core.impl.D4KLUvX.MY3jR mY3jREszJ2B0a = androidx.camera.core.impl.D4KLUvX.MY3jR.eszJ2B0a("camera2.streamSpec.streamUseCase", cls);
        Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a, "create(...)");
        aXYSYCVY = mY3jREszJ2B0a;
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            androidx.camera.core.impl.CkUmZ9.AAnYcst aAnYcst = androidx.camera.core.impl.CkUmZ9.AAnYcst.PREVIEW;
            androidx.camera.core.impl.CkUmZ9.AAnYcst aAnYcst2 = androidx.camera.core.impl.CkUmZ9.AAnYcst.METERING_REPEATING;
            androidx.camera.core.impl.CkUmZ9.AAnYcst aAnYcst3 = androidx.camera.core.impl.CkUmZ9.AAnYcst.IMAGE_ANALYSIS;
            mapCreateMapBuilder.put(4L, SetsKt.setOf((Object[]) new androidx.camera.core.impl.CkUmZ9.AAnYcst[]{aAnYcst, aAnYcst2, aAnYcst3}));
            mapCreateMapBuilder.put(1L, SetsKt.setOf((Object[]) new androidx.camera.core.impl.CkUmZ9.AAnYcst[]{aAnYcst, aAnYcst2, aAnYcst3}));
            mapCreateMapBuilder.put(2L, SetsKt.setOf(androidx.camera.core.impl.CkUmZ9.AAnYcst.IMAGE_CAPTURE));
            mapCreateMapBuilder.put(3L, SetsKt.setOf(androidx.camera.core.impl.CkUmZ9.AAnYcst.VIDEO_CAPTURE));
        }
        eLbhX59K = MapsKt.build(mapCreateMapBuilder);
        Map mapCreateMapBuilder2 = MapsKt.createMapBuilder();
        if (i10 >= 33) {
            androidx.camera.core.impl.CkUmZ9.AAnYcst aAnYcst4 = androidx.camera.core.impl.CkUmZ9.AAnYcst.PREVIEW;
            androidx.camera.core.impl.CkUmZ9.AAnYcst aAnYcst5 = androidx.camera.core.impl.CkUmZ9.AAnYcst.IMAGE_CAPTURE;
            androidx.camera.core.impl.CkUmZ9.AAnYcst aAnYcst6 = androidx.camera.core.impl.CkUmZ9.AAnYcst.VIDEO_CAPTURE;
            mapCreateMapBuilder2.put(4L, SetsKt.setOf((Object[]) new androidx.camera.core.impl.CkUmZ9.AAnYcst[]{aAnYcst4, aAnYcst5, aAnYcst6}));
            mapCreateMapBuilder2.put(3L, SetsKt.setOf((Object[]) new androidx.camera.core.impl.CkUmZ9.AAnYcst[]{aAnYcst4, aAnYcst6}));
        }
        zDWsfFRp = MapsKt.build(mapCreateMapBuilder2);
    }

    public static final boolean eLbhX59K(androidx.camera.camera2.internal.compat.GMtmhHQ characteristicsCompat, List surfaceConfigs) {
        long[] jArr;
        Intrinsics.checkNotNullParameter(characteristicsCompat, "characteristicsCompat");
        Intrinsics.checkNotNullParameter(surfaceConfigs, "surfaceConfigs");
        if (Build.VERSION.SDK_INT < 33 || (jArr = (long[]) characteristicsCompat.eszJ2B0a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES)) == null || jArr.length == 0) {
            return false;
        }
        HashSet hashSet = new HashSet();
        for (long j10 : jArr) {
            hashSet.add(Long.valueOf(j10));
        }
        Iterator it2 = surfaceConfigs.iterator();
        while (it2.hasNext()) {
            if (!hashSet.contains(Long.valueOf(((androidx.camera.core.impl.S9Hj6Bxi) it2.next()).rjljd6i().getValue()))) {
                return false;
            }
        }
        return true;
    }

    public static final boolean eszJ2B0a(Map surfaceConfigIndexAttachedSurfaceInfoMap, Map surfaceConfigIndexUseCaseConfigMap, List surfaceConfigsWithStreamUseCase) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(surfaceConfigIndexAttachedSurfaceInfoMap, "surfaceConfigIndexAttachedSurfaceInfoMap");
        Intrinsics.checkNotNullParameter(surfaceConfigIndexUseCaseConfigMap, "surfaceConfigIndexUseCaseConfigMap");
        Intrinsics.checkNotNullParameter(surfaceConfigsWithStreamUseCase, "surfaceConfigsWithStreamUseCase");
        int size = surfaceConfigsWithStreamUseCase.size();
        for (int i10 = 0; i10 < size; i10++) {
            long value = ((androidx.camera.core.impl.S9Hj6Bxi) surfaceConfigsWithStreamUseCase.get(i10)).rjljd6i().getValue();
            if (surfaceConfigIndexAttachedSurfaceInfoMap.containsKey(Integer.valueOf(i10))) {
                androidx.camera.core.impl.XbU7b xbU7b = (androidx.camera.core.impl.XbU7b) surfaceConfigIndexAttachedSurfaceInfoMap.get(Integer.valueOf(i10));
                TeLT1 teLT1 = eszJ2B0a;
                Intrinsics.checkNotNull(xbU7b);
                androidx.camera.core.impl.CkUmZ9.AAnYcst aAnYcst = xbU7b.aXYSYCVY().size() == 1 ? (androidx.camera.core.impl.CkUmZ9.AAnYcst) xbU7b.aXYSYCVY().get(0) : androidx.camera.core.impl.CkUmZ9.AAnYcst.STREAM_SHARING;
                Intrinsics.checkNotNull(aAnYcst);
                List listAXYSYCVY = xbU7b.aXYSYCVY();
                Intrinsics.checkNotNullExpressionValue(listAXYSYCVY, "getCaptureTypes(...)");
                if (!teLT1.dUI84(aAnYcst, value, listAXYSYCVY)) {
                    return false;
                }
            } else {
                if (!surfaceConfigIndexUseCaseConfigMap.containsKey(Integer.valueOf(i10))) {
                    throw new AssertionError("SurfaceConfig does not map to any use case");
                }
                Object obj = surfaceConfigIndexUseCaseConfigMap.get(Integer.valueOf(i10));
                Intrinsics.checkNotNull(obj);
                androidx.camera.core.impl.Ncz6mJ ncz6mJ = (androidx.camera.core.impl.Ncz6mJ) obj;
                TeLT1 teLT2 = eszJ2B0a;
                androidx.camera.core.impl.CkUmZ9.AAnYcst aAnYcstJNLC3lHE = ncz6mJ.jNLC3lHE();
                Intrinsics.checkNotNullExpressionValue(aAnYcstJNLC3lHE, "getCaptureType(...)");
                if (ncz6mJ.jNLC3lHE() == androidx.camera.core.impl.CkUmZ9.AAnYcst.STREAM_SHARING) {
                    listEmptyList = ((n71byuu.HicDZW) ncz6mJ).dhljW();
                    Intrinsics.checkNotNullExpressionValue(listEmptyList, "getCaptureTypes(...)");
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                }
                if (!teLT2.dUI84(aAnYcstJNLC3lHE, value, listEmptyList)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static final n0wir8t.MY3jR ivfTYNl(androidx.camera.core.impl.Ncz6mJ useCaseConfig) {
        Intrinsics.checkNotNullParameter(useCaseConfig, "useCaseConfig");
        androidx.camera.core.impl.B7jyquGm b7jyquGmZlPyDfl = androidx.camera.core.impl.B7jyquGm.zlPyDfl();
        Intrinsics.checkNotNullExpressionValue(b7jyquGmZlPyDfl, "create(...)");
        androidx.camera.core.impl.D4KLUvX.MY3jR mY3jR = n0wir8t.MY3jR.m7KrVcu;
        if (useCaseConfig.ivfTYNl(mY3jR)) {
            b7jyquGmZlPyDfl.f4bPf(mY3jR, useCaseConfig.eszJ2B0a(mY3jR));
        }
        androidx.camera.core.impl.D4KLUvX.MY3jR mY3jR2 = androidx.camera.core.impl.Ncz6mJ.gA0EO;
        if (useCaseConfig.ivfTYNl(mY3jR2)) {
            b7jyquGmZlPyDfl.f4bPf(mY3jR2, useCaseConfig.eszJ2B0a(mY3jR2));
        }
        androidx.camera.core.impl.D4KLUvX.MY3jR mY3jR3 = androidx.camera.core.impl.IvVqPzQ.sVizei;
        if (useCaseConfig.ivfTYNl(mY3jR3)) {
            b7jyquGmZlPyDfl.f4bPf(mY3jR3, useCaseConfig.eszJ2B0a(mY3jR3));
        }
        androidx.camera.core.impl.D4KLUvX.MY3jR mY3jR4 = androidx.camera.core.impl.IDClkQ0.zPJpxWz;
        if (useCaseConfig.ivfTYNl(mY3jR4)) {
            b7jyquGmZlPyDfl.f4bPf(mY3jR4, useCaseConfig.eszJ2B0a(mY3jR4));
        }
        return new n0wir8t.MY3jR(b7jyquGmZlPyDfl);
    }

    public static final boolean oZ7qYn(androidx.camera.camera2.internal.compat.GMtmhHQ characteristicsCompat) {
        long[] jArr;
        Intrinsics.checkNotNullParameter(characteristicsCompat, "characteristicsCompat");
        return (Build.VERSION.SDK_INT < 33 || (jArr = (long[]) characteristicsCompat.eszJ2B0a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES)) == null || jArr.length == 0) ? false : true;
    }

    public static final void q1ORKN(Map suggestedStreamSpecMap, Map attachedSurfaceStreamSpecMap, Map surfaceConfigIndexAttachedSurfaceInfoMap, Map surfaceConfigIndexUseCaseConfigMap, List surfaceConfigsWithStreamUseCase) {
        Intrinsics.checkNotNullParameter(suggestedStreamSpecMap, "suggestedStreamSpecMap");
        Intrinsics.checkNotNullParameter(attachedSurfaceStreamSpecMap, "attachedSurfaceStreamSpecMap");
        Intrinsics.checkNotNullParameter(surfaceConfigIndexAttachedSurfaceInfoMap, "surfaceConfigIndexAttachedSurfaceInfoMap");
        Intrinsics.checkNotNullParameter(surfaceConfigIndexUseCaseConfigMap, "surfaceConfigIndexUseCaseConfigMap");
        Intrinsics.checkNotNullParameter(surfaceConfigsWithStreamUseCase, "surfaceConfigsWithStreamUseCase");
        int size = surfaceConfigsWithStreamUseCase.size();
        for (int i10 = 0; i10 < size; i10++) {
            long value = ((androidx.camera.core.impl.S9Hj6Bxi) surfaceConfigsWithStreamUseCase.get(i10)).rjljd6i().getValue();
            if (surfaceConfigIndexAttachedSurfaceInfoMap.containsKey(Integer.valueOf(i10))) {
                androidx.camera.core.impl.XbU7b xbU7b = (androidx.camera.core.impl.XbU7b) surfaceConfigIndexAttachedSurfaceInfoMap.get(Integer.valueOf(i10));
                Intrinsics.checkNotNull(xbU7b);
                androidx.camera.core.impl.D4KLUvX d4KLUvXIvfTYNl = xbU7b.ivfTYNl();
                TeLT1 teLT1 = eszJ2B0a;
                Intrinsics.checkNotNull(d4KLUvXIvfTYNl);
                androidx.camera.core.impl.D4KLUvX d4KLUvXOsx7Pl0E = teLT1.osx7Pl0E(d4KLUvXIvfTYNl, Long.valueOf(value));
                if (d4KLUvXOsx7Pl0E != null) {
                    attachedSurfaceStreamSpecMap.put(xbU7b, xbU7b.qLLw0g(d4KLUvXOsx7Pl0E));
                }
            } else {
                if (!surfaceConfigIndexUseCaseConfigMap.containsKey(Integer.valueOf(i10))) {
                    throw new AssertionError("SurfaceConfig does not map to any use case");
                }
                Object obj = surfaceConfigIndexUseCaseConfigMap.get(Integer.valueOf(i10));
                Intrinsics.checkNotNull(obj);
                androidx.camera.core.impl.Ncz6mJ ncz6mJ = (androidx.camera.core.impl.Ncz6mJ) obj;
                androidx.camera.core.impl.GAJbYy gAJbYy = (androidx.camera.core.impl.GAJbYy) suggestedStreamSpecMap.get(ncz6mJ);
                Intrinsics.checkNotNull(gAJbYy);
                androidx.camera.core.impl.D4KLUvX d4KLUvXZDWsfFRp = gAJbYy.zDWsfFRp();
                TeLT1 teLT2 = eszJ2B0a;
                Intrinsics.checkNotNull(d4KLUvXZDWsfFRp);
                androidx.camera.core.impl.D4KLUvX d4KLUvXOsx7Pl0E2 = teLT2.osx7Pl0E(d4KLUvXZDWsfFRp, Long.valueOf(value));
                if (d4KLUvXOsx7Pl0E2 != null) {
                    androidx.camera.core.impl.GAJbYy gAJbYyEszJ2B0a = gAJbYy.rjljd6i().zDWsfFRp(d4KLUvXOsx7Pl0E2).eszJ2B0a();
                    Intrinsics.checkNotNullExpressionValue(gAJbYyEszJ2B0a, "build(...)");
                    suggestedStreamSpecMap.put(ncz6mJ, gAJbYyEszJ2B0a);
                }
            }
        }
    }

    public static final boolean qLLw0g(androidx.camera.camera2.internal.compat.GMtmhHQ characteristicsCompat, List attachedSurfaces, Map suggestedStreamSpecMap, Map attachedSurfaceStreamSpecMap) {
        Intrinsics.checkNotNullParameter(characteristicsCompat, "characteristicsCompat");
        Intrinsics.checkNotNullParameter(attachedSurfaces, "attachedSurfaces");
        Intrinsics.checkNotNullParameter(suggestedStreamSpecMap, "suggestedStreamSpecMap");
        Intrinsics.checkNotNullParameter(attachedSurfaceStreamSpecMap, "attachedSurfaceStreamSpecMap");
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        ArrayList<androidx.camera.core.impl.Ncz6mJ> arrayList = new ArrayList(suggestedStreamSpecMap.keySet());
        Iterator it2 = attachedSurfaces.iterator();
        while (it2.hasNext()) {
            wodoxfe.HicDZW.dUI84(((androidx.camera.core.impl.XbU7b) it2.next()).ivfTYNl());
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            wodoxfe.HicDZW.dUI84(((androidx.camera.core.impl.GAJbYy) wodoxfe.HicDZW.dUI84(suggestedStreamSpecMap.get((androidx.camera.core.impl.Ncz6mJ) it3.next()))).zDWsfFRp());
        }
        long[] jArr = (long[]) characteristicsCompat.eszJ2B0a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES);
        if (jArr != null && jArr.length != 0) {
            HashSet hashSet = new HashSet();
            for (long j10 : jArr) {
                hashSet.add(Long.valueOf(j10));
            }
            if (eszJ2B0a.rjljd6i(attachedSurfaces, arrayList, hashSet)) {
                Iterator it4 = attachedSurfaces.iterator();
                while (it4.hasNext()) {
                    androidx.camera.core.impl.XbU7b xbU7b = (androidx.camera.core.impl.XbU7b) it4.next();
                    androidx.camera.core.impl.D4KLUvX d4KLUvXIvfTYNl = xbU7b.ivfTYNl();
                    TeLT1 teLT1 = eszJ2B0a;
                    Intrinsics.checkNotNull(d4KLUvXIvfTYNl);
                    androidx.camera.core.impl.D4KLUvX d4KLUvXOsx7Pl0E = teLT1.osx7Pl0E(d4KLUvXIvfTYNl, (Long) d4KLUvXIvfTYNl.eszJ2B0a(n0wir8t.MY3jR.m7KrVcu));
                    if (d4KLUvXOsx7Pl0E != null) {
                        attachedSurfaceStreamSpecMap.put(xbU7b, xbU7b.qLLw0g(d4KLUvXOsx7Pl0E));
                    }
                }
                for (androidx.camera.core.impl.Ncz6mJ ncz6mJ : arrayList) {
                    androidx.camera.core.impl.GAJbYy gAJbYy = (androidx.camera.core.impl.GAJbYy) suggestedStreamSpecMap.get(ncz6mJ);
                    Intrinsics.checkNotNull(gAJbYy);
                    androidx.camera.core.impl.D4KLUvX d4KLUvXZDWsfFRp = gAJbYy.zDWsfFRp();
                    TeLT1 teLT2 = eszJ2B0a;
                    Intrinsics.checkNotNull(d4KLUvXZDWsfFRp);
                    androidx.camera.core.impl.D4KLUvX d4KLUvXOsx7Pl0E2 = teLT2.osx7Pl0E(d4KLUvXZDWsfFRp, (Long) d4KLUvXZDWsfFRp.eszJ2B0a(n0wir8t.MY3jR.m7KrVcu));
                    if (d4KLUvXOsx7Pl0E2 != null) {
                        suggestedStreamSpecMap.put(ncz6mJ, gAJbYy.rjljd6i().zDWsfFRp(d4KLUvXOsx7Pl0E2).eszJ2B0a());
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static final void uTIfLNK0(Collection sessionConfigs, Collection useCaseConfigs, Map streamUseCaseMap) {
        Intrinsics.checkNotNullParameter(sessionConfigs, "sessionConfigs");
        Intrinsics.checkNotNullParameter(useCaseConfigs, "useCaseConfigs");
        Intrinsics.checkNotNullParameter(streamUseCaseMap, "streamUseCaseMap");
        ArrayList arrayList = new ArrayList(useCaseConfigs);
        Iterator it2 = sessionConfigs.iterator();
        while (it2.hasNext()) {
            androidx.camera.core.impl.EzDLb ezDLb = (androidx.camera.core.impl.EzDLb) it2.next();
            androidx.camera.core.impl.D4KLUvX d4KLUvXDUI84 = ezDLb.dUI84();
            androidx.camera.core.impl.D4KLUvX.MY3jR mY3jR = aXYSYCVY;
            if (d4KLUvXDUI84.ivfTYNl(mY3jR) && ezDLb.yxejkub().size() != 1) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("SessionConfig has stream use case but also contains %d surfaces, abort populateSurfaceToStreamUseCaseMapping().", Arrays.copyOf(new Object[]{Integer.valueOf(ezDLb.yxejkub().size())}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                nuw20tz.BcXKTU.eLbhX59K("StreamUseCaseUtil", str);
                return;
            }
            if (ezDLb.dUI84().ivfTYNl(mY3jR)) {
                Iterator it3 = sessionConfigs.iterator();
                int i10 = 0;
                while (it3.hasNext()) {
                    androidx.camera.core.impl.EzDLb ezDLb2 = (androidx.camera.core.impl.EzDLb) it3.next();
                    if (((androidx.camera.core.impl.Ncz6mJ) arrayList.get(i10)).jNLC3lHE() == androidx.camera.core.impl.CkUmZ9.AAnYcst.METERING_REPEATING) {
                        List listYxejkub = ezDLb2.yxejkub();
                        Intrinsics.checkNotNullExpressionValue(listYxejkub, "getSurfaces(...)");
                        wodoxfe.HicDZW.zPJpxWz(!listYxejkub.isEmpty(), "MeteringRepeating should contain a surface");
                        streamUseCaseMap.put(ezDLb2.yxejkub().get(0), 1L);
                    } else {
                        androidx.camera.core.impl.D4KLUvX d4KLUvXDUI85 = ezDLb2.dUI84();
                        androidx.camera.core.impl.D4KLUvX.MY3jR mY3jR2 = aXYSYCVY;
                        if (d4KLUvXDUI85.ivfTYNl(mY3jR2)) {
                            List listYxejkub2 = ezDLb2.yxejkub();
                            Intrinsics.checkNotNullExpressionValue(listYxejkub2, "getSurfaces(...)");
                            if (!listYxejkub2.isEmpty()) {
                                Object obj = ezDLb2.yxejkub().get(0);
                                Object objEszJ2B0a = ezDLb2.dUI84().eszJ2B0a(mY3jR2);
                                Intrinsics.checkNotNull(objEszJ2B0a);
                                streamUseCaseMap.put(obj, objEszJ2B0a);
                            }
                        }
                    }
                    i10++;
                }
                break;
            }
        }
        nuw20tz.BcXKTU.eszJ2B0a("StreamUseCaseUtil", "populateSurfaceToStreamUseCaseMapping() - streamUseCaseMap = " + streamUseCaseMap);
    }

    public static final boolean uYRSwDm(JYfojWs.LNd998w featureSettings) {
        Intrinsics.checkNotNullParameter(featureSettings, "featureSettings");
        return featureSettings.eszJ2B0a() == 0 && featureSettings.aXYSYCVY() == 8 && !featureSettings.osx7Pl0E();
    }

    public static final boolean zDWsfFRp(List attachedSurfaces, List newUseCaseConfigs) {
        Intrinsics.checkNotNullParameter(attachedSurfaces, "attachedSurfaces");
        Intrinsics.checkNotNullParameter(newUseCaseConfigs, "newUseCaseConfigs");
        Iterator it2 = attachedSurfaces.iterator();
        while (it2.hasNext()) {
            androidx.camera.core.impl.XbU7b xbU7b = (androidx.camera.core.impl.XbU7b) it2.next();
            List listAXYSYCVY = xbU7b.aXYSYCVY();
            Intrinsics.checkNotNullExpressionValue(listAXYSYCVY, "getCaptureTypes(...)");
            androidx.camera.core.impl.CkUmZ9.AAnYcst aAnYcst = (androidx.camera.core.impl.CkUmZ9.AAnYcst) listAXYSYCVY.get(0);
            TeLT1 teLT1 = eszJ2B0a;
            androidx.camera.core.impl.D4KLUvX d4KLUvXIvfTYNl = xbU7b.ivfTYNl();
            Intrinsics.checkNotNull(d4KLUvXIvfTYNl);
            Intrinsics.checkNotNull(aAnYcst);
            if (teLT1.zPJpxWz(d4KLUvXIvfTYNl, aAnYcst)) {
                return true;
            }
        }
        Iterator it3 = newUseCaseConfigs.iterator();
        while (it3.hasNext()) {
            androidx.camera.core.impl.Ncz6mJ ncz6mJ = (androidx.camera.core.impl.Ncz6mJ) it3.next();
            TeLT1 teLT2 = eszJ2B0a;
            androidx.camera.core.impl.CkUmZ9.AAnYcst aAnYcstJNLC3lHE = ncz6mJ.jNLC3lHE();
            Intrinsics.checkNotNullExpressionValue(aAnYcstJNLC3lHE, "getCaptureType(...)");
            if (teLT2.zPJpxWz(ncz6mJ, aAnYcstJNLC3lHE)) {
                return true;
            }
        }
        return false;
    }

    public final boolean aXYSYCVY(Set set, Set set2) {
        Iterator it2 = set2.iterator();
        while (it2.hasNext()) {
            if (!set.contains(Long.valueOf(((Number) it2.next()).longValue()))) {
                return false;
            }
        }
        return true;
    }

    public final boolean dUI84(androidx.camera.core.impl.CkUmZ9.AAnYcst aAnYcst, long j10, List list) {
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        if (aAnYcst != androidx.camera.core.impl.CkUmZ9.AAnYcst.STREAM_SHARING) {
            Map map = eLbhX59K;
            if (map.containsKey(Long.valueOf(j10))) {
                Object obj = map.get(Long.valueOf(j10));
                Intrinsics.checkNotNull(obj);
                if (((Set) obj).contains(aAnYcst)) {
                    return true;
                }
            }
            return false;
        }
        Map map2 = zDWsfFRp;
        if (!map2.containsKey(Long.valueOf(j10))) {
            return false;
        }
        Object obj2 = map2.get(Long.valueOf(j10));
        Intrinsics.checkNotNull(obj2);
        Set set = (Set) obj2;
        if (list.size() != set.size()) {
            return false;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            if (!set.contains((androidx.camera.core.impl.CkUmZ9.AAnYcst) it2.next())) {
                return false;
            }
        }
        return true;
    }

    public final androidx.camera.core.impl.D4KLUvX osx7Pl0E(androidx.camera.core.impl.D4KLUvX d4KLUvX, Long l10) {
        androidx.camera.core.impl.D4KLUvX.MY3jR mY3jR = aXYSYCVY;
        if (d4KLUvX.ivfTYNl(mY3jR) && Intrinsics.areEqual(d4KLUvX.eszJ2B0a(mY3jR), l10)) {
            return null;
        }
        androidx.camera.core.impl.B7jyquGm b7jyquGmOFBLnx7 = androidx.camera.core.impl.B7jyquGm.oFBLnx7(d4KLUvX);
        Intrinsics.checkNotNullExpressionValue(b7jyquGmOFBLnx7, "from(...)");
        b7jyquGmOFBLnx7.f4bPf(mY3jR, l10);
        return new n0wir8t.MY3jR(b7jyquGmOFBLnx7);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0028  */
    public final boolean rjljd6i(List list, List list2, Set set) {
        boolean z10;
        boolean z11;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it2 = list.iterator();
        if (it2.hasNext()) {
            androidx.camera.core.impl.XbU7b xbU7b = (androidx.camera.core.impl.XbU7b) it2.next();
            androidx.camera.core.impl.D4KLUvX d4KLUvXIvfTYNl = xbU7b.ivfTYNl();
            Intrinsics.checkNotNull(d4KLUvXIvfTYNl);
            androidx.camera.core.impl.D4KLUvX.MY3jR mY3jR = n0wir8t.MY3jR.m7KrVcu;
            if (d4KLUvXIvfTYNl.ivfTYNl(mY3jR)) {
                androidx.camera.core.impl.D4KLUvX d4KLUvXIvfTYNl2 = xbU7b.ivfTYNl();
                Intrinsics.checkNotNull(d4KLUvXIvfTYNl2);
                Object objEszJ2B0a = d4KLUvXIvfTYNl2.eszJ2B0a(mY3jR);
                Intrinsics.checkNotNull(objEszJ2B0a);
                if (((Number) objEszJ2B0a).longValue() == 0) {
                    z11 = true;
                    z10 = false;
                } else {
                    z10 = true;
                    z11 = false;
                }
            } else {
                z11 = true;
                z10 = false;
            }
        } else {
            z10 = false;
            z11 = false;
        }
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            androidx.camera.core.impl.Ncz6mJ ncz6mJ = (androidx.camera.core.impl.Ncz6mJ) it3.next();
            androidx.camera.core.impl.D4KLUvX.MY3jR mY3jR2 = n0wir8t.MY3jR.m7KrVcu;
            if (ncz6mJ.ivfTYNl(mY3jR2)) {
                Object objEszJ2B0a2 = ncz6mJ.eszJ2B0a(mY3jR2);
                Intrinsics.checkNotNull(objEszJ2B0a2);
                long jLongValue = ((Number) objEszJ2B0a2).longValue();
                if (jLongValue != 0) {
                    if (z11) {
                        yxejkub();
                    }
                    linkedHashSet.add(Long.valueOf(jLongValue));
                    z10 = true;
                } else if (z10) {
                    yxejkub();
                }
            } else if (z10) {
                yxejkub();
            }
            z11 = true;
        }
        return !z11 && aXYSYCVY(set, linkedHashSet);
    }

    public final void yxejkub() {
        throw new IllegalArgumentException("Either all use cases must have non-default stream use case assigned or none should have it");
    }

    public final boolean zPJpxWz(androidx.camera.core.impl.D4KLUvX d4KLUvX, androidx.camera.core.impl.CkUmZ9.AAnYcst aAnYcst) {
        Object objZDWsfFRp = d4KLUvX.zDWsfFRp(androidx.camera.core.impl.Ncz6mJ.gA0EO, Boolean.FALSE);
        Intrinsics.checkNotNull(objZDWsfFRp);
        if (((Boolean) objZDWsfFRp).booleanValue()) {
            return false;
        }
        androidx.camera.core.impl.D4KLUvX.MY3jR mY3jR = androidx.camera.core.impl.IvVqPzQ.sVizei;
        if (!d4KLUvX.ivfTYNl(mY3jR)) {
            return false;
        }
        Object objEszJ2B0a = d4KLUvX.eszJ2B0a(mY3jR);
        Intrinsics.checkNotNull(objEszJ2B0a);
        return DVb0tc.aXYSYCVY(aAnYcst, ((Number) objEszJ2B0a).intValue()) == 5;
    }
}
