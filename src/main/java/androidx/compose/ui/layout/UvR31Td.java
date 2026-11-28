package androidx.compose.ui.layout;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface UvR31Td {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static int aXYSYCVY(UvR31Td uvR31Td, NUIvmoc nUIvmoc, List list, int i10) {
            return UvR31Td.super.maxIntrinsicWidth(nUIvmoc, list, i10);
        }

        public static int eLbhX59K(UvR31Td uvR31Td, NUIvmoc nUIvmoc, List list, int i10) {
            return UvR31Td.super.minIntrinsicHeight(nUIvmoc, list, i10);
        }

        public static int eszJ2B0a(UvR31Td uvR31Td, NUIvmoc nUIvmoc, List list, int i10) {
            return UvR31Td.super.maxIntrinsicHeight(nUIvmoc, list, i10);
        }

        public static int zDWsfFRp(UvR31Td uvR31Td, NUIvmoc nUIvmoc, List list, int i10) {
            return UvR31Td.super.minIntrinsicWidth(nUIvmoc, list, i10);
        }
    }

    default int maxIntrinsicHeight(NUIvmoc nUIvmoc, List list, int i10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new VVpVRy((Gyx10a) list.get(i11), O5Z56VT6.Max, AXWzg4r.Height));
        }
        return mo12measure3p2s80s(new JmXmcSi(nUIvmoc, nUIvmoc.getLayoutDirection()), arrayList, fxz8mb.RFQ3AA8.aXYSYCVY(0, i10, 0, 0, 13, null)).getHeight();
    }

    default int maxIntrinsicWidth(NUIvmoc nUIvmoc, List list, int i10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new VVpVRy((Gyx10a) list.get(i11), O5Z56VT6.Max, AXWzg4r.Width));
        }
        return mo12measure3p2s80s(new JmXmcSi(nUIvmoc, nUIvmoc.getLayoutDirection()), arrayList, fxz8mb.RFQ3AA8.aXYSYCVY(0, 0, 0, i10, 7, null)).getWidth();
    }

    /* JADX INFO: renamed from: measure-3p2s80s */
    O0DWnU mo12measure3p2s80s(QLaNltKD qLaNltKD, List list, long j10);

    default int minIntrinsicHeight(NUIvmoc nUIvmoc, List list, int i10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new VVpVRy((Gyx10a) list.get(i11), O5Z56VT6.Min, AXWzg4r.Height));
        }
        return mo12measure3p2s80s(new JmXmcSi(nUIvmoc, nUIvmoc.getLayoutDirection()), arrayList, fxz8mb.RFQ3AA8.aXYSYCVY(0, i10, 0, 0, 13, null)).getHeight();
    }

    default int minIntrinsicWidth(NUIvmoc nUIvmoc, List list, int i10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new VVpVRy((Gyx10a) list.get(i11), O5Z56VT6.Min, AXWzg4r.Width));
        }
        return mo12measure3p2s80s(new JmXmcSi(nUIvmoc, nUIvmoc.getLayoutDirection()), arrayList, fxz8mb.RFQ3AA8.aXYSYCVY(0, 0, 0, i10, 7, null)).getWidth();
    }
}
