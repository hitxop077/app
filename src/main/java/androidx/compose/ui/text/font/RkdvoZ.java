package androidx.compose.ui.text.font;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RkdvoZ {
    public final List eszJ2B0a(List list, ZKBAd zKBAd, int i10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            Object obj = list.get(i12);
            U080F u080f = (U080F) obj;
            if (Intrinsics.areEqual(u080f.aXYSYCVY(), zKBAd) && IMpOqqn.osx7Pl0E(u080f.eLbhX59K(), i10)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(list.size());
        int size2 = list.size();
        for (int i13 = 0; i13 < size2; i13++) {
            Object obj2 = list.get(i13);
            if (IMpOqqn.osx7Pl0E(((U080F) obj2).eLbhX59K(), i10)) {
                arrayList2.add(obj2);
            }
        }
        if (!arrayList2.isEmpty()) {
            list = arrayList2;
        }
        List list2 = list;
        ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
        ZKBAd zKBAd2 = null;
        if (zKBAd.compareTo(mY3jR.zPJpxWz()) < 0) {
            int size3 = list2.size();
            ZKBAd zKBAd3 = null;
            for (int i14 = 0; i14 < size3; i14++) {
                ZKBAd zKBAdAXYSYCVY = ((U080F) list2.get(i14)).aXYSYCVY();
                if (zKBAdAXYSYCVY.compareTo(zKBAd) >= 0) {
                    if (zKBAdAXYSYCVY.compareTo(zKBAd) <= 0) {
                        zKBAd3 = zKBAdAXYSYCVY;
                        zKBAd2 = zKBAd3;
                        break;
                    }
                    if (zKBAd3 == null || zKBAdAXYSYCVY.compareTo(zKBAd3) < 0) {
                        zKBAd3 = zKBAdAXYSYCVY;
                    }
                } else if (zKBAd2 == null || zKBAdAXYSYCVY.compareTo(zKBAd2) > 0) {
                    zKBAd2 = zKBAdAXYSYCVY;
                }
            }
            if (zKBAd2 != null) {
                zKBAd3 = zKBAd2;
            }
            ArrayList arrayList3 = new ArrayList(list2.size());
            int size4 = list2.size();
            while (i11 < size4) {
                Object obj3 = list2.get(i11);
                if (Intrinsics.areEqual(((U080F) obj3).aXYSYCVY(), zKBAd3)) {
                    arrayList3.add(obj3);
                }
                i11++;
            }
            return arrayList3;
        }
        if (zKBAd.compareTo(mY3jR.qLLw0g()) > 0) {
            int size5 = list2.size();
            ZKBAd zKBAd4 = null;
            for (int i15 = 0; i15 < size5; i15++) {
                ZKBAd zKBAdAXYSYCVY2 = ((U080F) list2.get(i15)).aXYSYCVY();
                if (zKBAdAXYSYCVY2.compareTo(zKBAd) >= 0) {
                    if (zKBAdAXYSYCVY2.compareTo(zKBAd) <= 0) {
                        zKBAd4 = zKBAdAXYSYCVY2;
                        zKBAd2 = zKBAd4;
                        break;
                    }
                    if (zKBAd4 == null || zKBAdAXYSYCVY2.compareTo(zKBAd4) < 0) {
                        zKBAd4 = zKBAdAXYSYCVY2;
                    }
                } else if (zKBAd2 == null || zKBAdAXYSYCVY2.compareTo(zKBAd2) > 0) {
                    zKBAd2 = zKBAdAXYSYCVY2;
                }
            }
            if (zKBAd4 == null) {
                zKBAd4 = zKBAd2;
            }
            ArrayList arrayList4 = new ArrayList(list2.size());
            int size6 = list2.size();
            while (i11 < size6) {
                Object obj4 = list2.get(i11);
                if (Intrinsics.areEqual(((U080F) obj4).aXYSYCVY(), zKBAd4)) {
                    arrayList4.add(obj4);
                }
                i11++;
            }
            return arrayList4;
        }
        ZKBAd zKBAdQLLw0g = mY3jR.qLLw0g();
        int size7 = list2.size();
        ZKBAd zKBAd5 = null;
        ZKBAd zKBAd6 = null;
        for (int i16 = 0; i16 < size7; i16++) {
            ZKBAd zKBAdAXYSYCVY3 = ((U080F) list2.get(i16)).aXYSYCVY();
            if (zKBAdQLLw0g == null || zKBAdAXYSYCVY3.compareTo(zKBAdQLLw0g) <= 0) {
                if (zKBAdAXYSYCVY3.compareTo(zKBAd) >= 0) {
                    if (zKBAdAXYSYCVY3.compareTo(zKBAd) <= 0) {
                        zKBAd5 = zKBAdAXYSYCVY3;
                        zKBAd6 = zKBAd5;
                        break;
                    }
                    if (zKBAd6 == null || zKBAdAXYSYCVY3.compareTo(zKBAd6) < 0) {
                        zKBAd6 = zKBAdAXYSYCVY3;
                    }
                } else if (zKBAd5 == null || zKBAdAXYSYCVY3.compareTo(zKBAd5) > 0) {
                    zKBAd5 = zKBAdAXYSYCVY3;
                }
            }
        }
        if (zKBAd6 != null) {
            zKBAd5 = zKBAd6;
        }
        ArrayList arrayList5 = new ArrayList(list2.size());
        int size8 = list2.size();
        for (int i17 = 0; i17 < size8; i17++) {
            Object obj5 = list2.get(i17);
            if (Intrinsics.areEqual(((U080F) obj5).aXYSYCVY(), zKBAd5)) {
                arrayList5.add(obj5);
            }
        }
        if (!arrayList5.isEmpty()) {
            return arrayList5;
        }
        ZKBAd zKBAdQLLw0g2 = ZKBAd.vo5p9AUA.qLLw0g();
        int size9 = list2.size();
        ZKBAd zKBAd7 = null;
        for (int i18 = 0; i18 < size9; i18++) {
            ZKBAd zKBAdAXYSYCVY4 = ((U080F) list2.get(i18)).aXYSYCVY();
            if (zKBAdQLLw0g2 == null || zKBAdAXYSYCVY4.compareTo(zKBAdQLLw0g2) >= 0) {
                if (zKBAdAXYSYCVY4.compareTo(zKBAd) >= 0) {
                    if (zKBAdAXYSYCVY4.compareTo(zKBAd) <= 0) {
                        zKBAd2 = zKBAdAXYSYCVY4;
                        zKBAd7 = zKBAd2;
                        break;
                    }
                    if (zKBAd7 == null || zKBAdAXYSYCVY4.compareTo(zKBAd7) < 0) {
                        zKBAd7 = zKBAdAXYSYCVY4;
                    }
                } else if (zKBAd2 == null || zKBAdAXYSYCVY4.compareTo(zKBAd2) > 0) {
                    zKBAd2 = zKBAdAXYSYCVY4;
                }
            }
        }
        if (zKBAd7 != null) {
            zKBAd2 = zKBAd7;
        }
        ArrayList arrayList6 = new ArrayList(list2.size());
        int size10 = list2.size();
        while (i11 < size10) {
            Object obj6 = list2.get(i11);
            if (Intrinsics.areEqual(((U080F) obj6).aXYSYCVY(), zKBAd2)) {
                arrayList6.add(obj6);
            }
            i11++;
        }
        return arrayList6;
    }
}
