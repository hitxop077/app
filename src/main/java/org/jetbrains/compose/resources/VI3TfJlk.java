package org.jetbrains.compose.resources;

import androidx.compose.runtime.HUx1xD;
import androidx.compose.ui.platform.CuakH3s9;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KFunction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class VI3TfJlk {
    public static final org.jetbrains.compose.resources.RFQ3AA8 eszJ2B0a = new MY3jR();
    public static final HUx1xD aXYSYCVY = androidx.compose.runtime.LksRT6.osx7Pl0E(AAnYcst.INSTANCE);
    public static KFunction eLbhX59K = N1vNRFSd.INSTANCE;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function0 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final org.jetbrains.compose.resources.RFQ3AA8 invoke() {
            return VI3TfJlk.zDWsfFRp();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((org.jetbrains.compose.resources.LNd998w) obj2).getDpi()), Integer.valueOf(((org.jetbrains.compose.resources.LNd998w) obj).getDpi()));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements org.jetbrains.compose.resources.RFQ3AA8 {
        @Override // org.jetbrains.compose.resources.RFQ3AA8
        public U080F eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            sFMiYa.rJCQt16(1808039825);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1808039825, i10, -1, "org.jetbrains.compose.resources.DefaultComposeEnvironment.<no name provided>.rememberEnvironment (ResourceEnvironment.kt:44)");
            }
            yerx2.LNd998w lNd998wEszJ2B0a = yerx2.LNd998w.aXYSYCVY.eszJ2B0a();
            boolean zEszJ2B0a = androidx.compose.foundation.O5Z56VT6.eszJ2B0a(sFMiYa, 0);
            fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa.gA0EO(CuakH3s9.ivfTYNl());
            sFMiYa.rJCQt16(1697238779);
            boolean zMTWLV = sFMiYa.mTWLV(lNd998wEszJ2B0a) | sFMiYa.rtsRj(zEszJ2B0a) | sFMiYa.mTWLV(lNd998w);
            Object objSgXstV = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new U080F(new JQAVH(lNd998wEszJ2B0a.eszJ2B0a()), new VVpVRy(lNd998wEszJ2B0a.eLbhX59K()), ItX6BnZf.Companion.eszJ2B0a(zEszJ2B0a), org.jetbrains.compose.resources.LNd998w.Companion.eszJ2B0a(lNd998w.getDensity()));
                sFMiYa.z3luKc(objSgXstV);
            }
            U080F u080f = (U080F) objSgXstV;
            sFMiYa.uYRSwDm();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return u080f;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class N1vNRFSd extends FunctionReferenceImpl implements Function0 {
        public static final N1vNRFSd INSTANCE = new N1vNRFSd();

        public N1vNRFSd() {
            super(0, Gyx10a.class, "getSystemEnvironment", "getSystemEnvironment()Lorg/jetbrains/compose/resources/ResourceEnvironment;", 1);
        }

        @Override // kotlin.jvm.functions.Function0
        public final U080F invoke() {
            return Gyx10a.eszJ2B0a();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((org.jetbrains.compose.resources.LNd998w) obj).getDpi()), Integer.valueOf(((org.jetbrains.compose.resources.LNd998w) obj2).getDpi()));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function1 {
        public static final XbU7b INSTANCE = new XbU7b();

        public XbU7b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final CharSequence invoke(NUIvmoc it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            return it2.aXYSYCVY();
        }
    }

    public static final List aXYSYCVY(List list, org.jetbrains.compose.resources.LNd998w lNd998w) {
        List listEmptyList = CollectionsKt.emptyList();
        EnumEntries<org.jetbrains.compose.resources.LNd998w> entries = org.jetbrains.compose.resources.LNd998w.getEntries();
        ArrayList arrayList = new ArrayList();
        for (org.jetbrains.compose.resources.LNd998w lNd998w2 : entries) {
            if (lNd998w2.getDpi() >= lNd998w.getDpi()) {
                arrayList.add(lNd998w2);
            }
        }
        for (org.jetbrains.compose.resources.LNd998w lNd998w3 : CollectionsKt.sortedWith(arrayList, new RFQ3AA8())) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                Set setELbhX59K = ((NUIvmoc) obj).eLbhX59K();
                if (!(setELbhX59K instanceof Collection) || !setELbhX59K.isEmpty()) {
                    Iterator it2 = setELbhX59K.iterator();
                    while (it2.hasNext()) {
                        if (((Bv3FS) it2.next()) == lNd998w3) {
                            arrayList2.add(obj);
                            break;
                        }
                    }
                }
            }
            if (!arrayList2.isEmpty()) {
                listEmptyList = arrayList2;
                break;
            }
            listEmptyList = arrayList2;
        }
        if (!listEmptyList.isEmpty()) {
            return listEmptyList;
        }
        List listMinus = CollectionsKt.minus(org.jetbrains.compose.resources.LNd998w.getEntries(), org.jetbrains.compose.resources.LNd998w.LDPI);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listMinus) {
            if (((org.jetbrains.compose.resources.LNd998w) obj2).getDpi() < lNd998w.getDpi()) {
                arrayList3.add(obj2);
            }
        }
        for (org.jetbrains.compose.resources.LNd998w lNd998w4 : CollectionsKt.sortedWith(arrayList3, new LNd998w())) {
            ArrayList arrayList4 = new ArrayList();
            for (Object obj3 : list) {
                Set setELbhX59K2 = ((NUIvmoc) obj3).eLbhX59K();
                if (!(setELbhX59K2 instanceof Collection) || !setELbhX59K2.isEmpty()) {
                    Iterator it3 = setELbhX59K2.iterator();
                    while (it3.hasNext()) {
                        if (((Bv3FS) it3.next()) == lNd998w4) {
                            arrayList4.add(obj3);
                            break;
                        }
                    }
                }
            }
            if (!arrayList4.isEmpty()) {
                listEmptyList = arrayList4;
                break;
            }
            listEmptyList = arrayList4;
        }
        if (!listEmptyList.isEmpty()) {
            return listEmptyList;
        }
        List list2 = list;
        ArrayList arrayList5 = new ArrayList();
        for (Object obj4 : list2) {
            Set setELbhX59K3 = ((NUIvmoc) obj4).eLbhX59K();
            if (!(setELbhX59K3 instanceof Collection) || !setELbhX59K3.isEmpty()) {
                Iterator it4 = setELbhX59K3.iterator();
                do {
                    if (it4.hasNext()) {
                    }
                } while (!(((Bv3FS) it4.next()) instanceof org.jetbrains.compose.resources.LNd998w));
            }
            arrayList5.add(obj4);
        }
        if (!arrayList5.isEmpty()) {
            return arrayList5;
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj5 : list2) {
            Set setELbhX59K4 = ((NUIvmoc) obj5).eLbhX59K();
            if (!(setELbhX59K4 instanceof Collection) || !setELbhX59K4.isEmpty()) {
                Iterator it5 = setELbhX59K4.iterator();
                while (it5.hasNext()) {
                    if (((Bv3FS) it5.next()) == org.jetbrains.compose.resources.LNd998w.LDPI) {
                        arrayList6.add(obj5);
                        break;
                    }
                }
            }
        }
        return arrayList6;
    }

    public static final U080F dUI84(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(707674437);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(707674437, i10, -1, "org.jetbrains.compose.resources.rememberResourceEnvironment (ResourceEnvironment.kt:73)");
        }
        U080F u080fEszJ2B0a = ((org.jetbrains.compose.resources.RFQ3AA8) sFMiYa.gA0EO(aXYSYCVY)).eszJ2B0a(sFMiYa, 0);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return u080fEszJ2B0a;
    }

    public static final List eLbhX59K(List list, JQAVH jqavh, VVpVRy vVpVRy) {
        Bv3FS bv3FS;
        List list2 = list;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            Set setELbhX59K = ((NUIvmoc) obj).eLbhX59K();
            if (!(setELbhX59K instanceof Collection) || !setELbhX59K.isEmpty()) {
                Iterator it2 = setELbhX59K.iterator();
                while (it2.hasNext()) {
                    if (Intrinsics.areEqual((Bv3FS) it2.next(), jqavh)) {
                        arrayList.add(obj);
                        break;
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            Set setELbhX59K2 = ((NUIvmoc) obj2).eLbhX59K();
            if (!(setELbhX59K2 instanceof Collection) || !setELbhX59K2.isEmpty()) {
                Iterator it3 = setELbhX59K2.iterator();
                while (it3.hasNext()) {
                    if (Intrinsics.areEqual((Bv3FS) it3.next(), vVpVRy)) {
                        arrayList2.add(obj2);
                        break;
                    }
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            return arrayList2;
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : arrayList) {
            Set setELbhX59K3 = ((NUIvmoc) obj3).eLbhX59K();
            if (!(setELbhX59K3 instanceof Collection) || !setELbhX59K3.isEmpty()) {
                Iterator it4 = setELbhX59K3.iterator();
                do {
                    if (it4.hasNext()) {
                    }
                } while (!(((Bv3FS) it4.next()) instanceof VVpVRy));
            }
            arrayList3.add(obj3);
        }
        if (!arrayList3.isEmpty()) {
            return arrayList3;
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj4 : list2) {
            Set setELbhX59K4 = ((NUIvmoc) obj4).eLbhX59K();
            if (!(setELbhX59K4 instanceof Collection) || !setELbhX59K4.isEmpty()) {
                Iterator it5 = setELbhX59K4.iterator();
                do {
                    if (it5.hasNext()) {
                        bv3FS = (Bv3FS) it5.next();
                        if (bv3FS instanceof JQAVH) {
                            break;
                        }
                    }
                } while (!(bv3FS instanceof VVpVRy));
            }
            arrayList4.add(obj4);
        }
        return arrayList4;
    }

    public static final List eszJ2B0a(List list, Bv3FS bv3FS) {
        List list2 = list;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            Set setELbhX59K = ((NUIvmoc) obj).eLbhX59K();
            if (!(setELbhX59K instanceof Collection) || !setELbhX59K.isEmpty()) {
                Iterator it2 = setELbhX59K.iterator();
                while (it2.hasNext()) {
                    if (Intrinsics.areEqual((Bv3FS) it2.next(), bv3FS)) {
                        arrayList.add(obj);
                        break;
                    }
                }
            }
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            Set setELbhX59K2 = ((NUIvmoc) obj2).eLbhX59K();
            if (!(setELbhX59K2 instanceof Collection) || !setELbhX59K2.isEmpty()) {
                Iterator it3 = setELbhX59K2.iterator();
                do {
                    if (it3.hasNext()) {
                    }
                } while (((Bv3FS) it3.next()).getClass() != bv3FS.getClass());
            }
            arrayList2.add(obj2);
        }
        return arrayList2;
    }

    public static final HUx1xD ivfTYNl() {
        return aXYSYCVY;
    }

    public static final NUIvmoc osx7Pl0E(SFMiYa sFMiYa, U080F environment) {
        Intrinsics.checkNotNullParameter(sFMiYa, "<this>");
        Intrinsics.checkNotNullParameter(environment, "environment");
        List listELbhX59K = eLbhX59K(CollectionsKt.toList(sFMiYa.aXYSYCVY()), environment.aXYSYCVY(), environment.eLbhX59K());
        if (listELbhX59K.size() == 1) {
            return (NUIvmoc) CollectionsKt.first(listELbhX59K);
        }
        List listEszJ2B0a = eszJ2B0a(listELbhX59K, environment.zDWsfFRp());
        if (listEszJ2B0a.size() == 1) {
            return (NUIvmoc) CollectionsKt.first(listEszJ2B0a);
        }
        List listAXYSYCVY = aXYSYCVY(listEszJ2B0a, environment.eszJ2B0a());
        if (listAXYSYCVY.size() == 1) {
            return (NUIvmoc) CollectionsKt.first(listAXYSYCVY);
        }
        if (listAXYSYCVY.isEmpty()) {
            throw new IllegalStateException(("Resource with ID='" + sFMiYa.eszJ2B0a() + "' not found").toString());
        }
        throw new IllegalStateException(("Resource with ID='" + sFMiYa.eszJ2B0a() + "' has more than one file: " + CollectionsKt.joinToString$default(listAXYSYCVY, null, null, null, 0, null, XbU7b.INSTANCE, 31, null)).toString());
    }

    public static final org.jetbrains.compose.resources.RFQ3AA8 zDWsfFRp() {
        return eszJ2B0a;
    }
}
