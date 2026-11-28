package L0;

import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.SparseArray;
import com.google.android.gms.internal.mlkit_vision_text_common.BYxfGM7;
import com.google.android.gms.internal.mlkit_vision_text_common.QChIE25g;
import com.google.android.gms.internal.mlkit_vision_text_common.RNKsLmd;
import com.google.android.gms.internal.mlkit_vision_text_common.T1nRB;
import com.google.android.gms.internal.mlkit_vision_text_common.VaWqGHV;
import com.google.android.gms.internal.mlkit_vision_text_common.Wg91SLQ;
import com.google.android.gms.internal.mlkit_vision_text_common.ZTkvew3;
import com.google.android.gms.internal.mlkit_vision_text_common.zzf;
import com.google.android.gms.internal.mlkit_vision_text_common.zzl;
import com.google.android.gms.internal.mlkit_vision_text_common.zzr;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class VVpVRy {
    public static final VaWqGHV eszJ2B0a = VaWqGHV.eszJ2B0a("\n");
    public static final Comparator aXYSYCVY = new Comparator() { // from class: L0.GU39Hcg
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            VaWqGHV vaWqGHV = VVpVRy.eszJ2B0a;
            return ((Integer) ((Map.Entry) obj).getValue()).compareTo((Integer) ((Map.Entry) obj2).getValue());
        }
    };

    public static String aXYSYCVY(List list) {
        HashMap map = new HashMap();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String strAXYSYCVY = ((K0.MY3jR.AAnYcst) it2.next()).aXYSYCVY();
            map.put(strAXYSYCVY, Integer.valueOf((map.containsKey(strAXYSYCVY) ? ((Integer) map.get(strAXYSYCVY)).intValue() : 0) + 1));
        }
        Set setEntrySet = map.entrySet();
        if (setEntrySet.isEmpty()) {
            return "und";
        }
        String str = (String) ((Map.Entry) Collections.max(setEntrySet, aXYSYCVY)).getKey();
        return !BYxfGM7.aXYSYCVY(str) ? str : "und";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static K0.MY3jR eszJ2B0a(zzl[] zzlVarArr, final Matrix matrix) {
        SparseArray sparseArray = new SparseArray();
        int i10 = 0;
        for (zzl zzlVar : zzlVarArr) {
            SparseArray sparseArray2 = (SparseArray) sparseArray.get(zzlVar.i2VlO);
            if (sparseArray2 == null) {
                sparseArray2 = new SparseArray();
                sparseArray.append(zzlVar.i2VlO, sparseArray2);
            }
            sparseArray2.append(zzlVar.zigsCJW, zzlVar);
        }
        RNKsLmd rNKsLmd = new RNKsLmd();
        int i11 = 0;
        while (i11 < sparseArray.size()) {
            SparseArray sparseArray3 = (SparseArray) sparseArray.valueAt(i11);
            RNKsLmd rNKsLmd2 = new RNKsLmd();
            for (int i12 = i10; i12 < sparseArray3.size(); i12++) {
                rNKsLmd2.eszJ2B0a((zzl) sparseArray3.valueAt(i12));
            }
            QChIE25g qChIE25gAXYSYCVY = rNKsLmd2.aXYSYCVY();
            List listEszJ2B0a = ZTkvew3.eszJ2B0a(qChIE25gAXYSYCVY, new T1nRB() { // from class: L0.JQAVH
                @Override // com.google.android.gms.internal.mlkit_vision_text_common.T1nRB
                public final Object aXYSYCVY(Object obj) {
                    zzl zzlVar2 = (zzl) obj;
                    VaWqGHV vaWqGHV = VVpVRy.eszJ2B0a;
                    List listAXYSYCVY = N1vNRFSd.aXYSYCVY(zzlVar2.vo5p9AUA);
                    String str = BYxfGM7.aXYSYCVY(zzlVar2.xINpNt2d) ? "" : zzlVar2.xINpNt2d;
                    Rect rectEszJ2B0a = N1vNRFSd.eszJ2B0a(listAXYSYCVY);
                    String str2 = BYxfGM7.aXYSYCVY(zzlVar2.vskcqLTQ) ? "und" : zzlVar2.vskcqLTQ;
                    final Matrix matrix2 = matrix;
                    return new K0.MY3jR.AAnYcst(str, rectEszJ2B0a, listAXYSYCVY, str2, matrix2, ZTkvew3.eszJ2B0a(Arrays.asList(zzlVar2.njNibPNp), new T1nRB() { // from class: L0.Bv3FS
                        @Override // com.google.android.gms.internal.mlkit_vision_text_common.T1nRB
                        public final Object aXYSYCVY(Object obj2) {
                            zzr zzrVar = (zzr) obj2;
                            VaWqGHV vaWqGHV2 = VVpVRy.eszJ2B0a;
                            List listAXYSYCVY2 = N1vNRFSd.aXYSYCVY(zzrVar.vo5p9AUA);
                            return new K0.MY3jR.C0102MY3jR(BYxfGM7.aXYSYCVY(zzrVar.zYD7SXW6) ? "" : zzrVar.zYD7SXW6, N1vNRFSd.eszJ2B0a(listAXYSYCVY2), listAXYSYCVY2, BYxfGM7.aXYSYCVY(zzrVar.fdmP9GD) ? "und" : zzrVar.fdmP9GD, matrix2, zzrVar.xINpNt2d, zzrVar.vo5p9AUA.xINpNt2d, QChIE25g.zzh());
                        }
                    }), zzlVar2.fdmP9GD, zzlVar2.vo5p9AUA.xINpNt2d);
                }
            });
            zzf zzfVar = ((zzl) qChIE25gAXYSYCVY.get(i10)).vo5p9AUA;
            Wg91SLQ wg91SLQListIterator = qChIE25gAXYSYCVY.listIterator(i10);
            int iMax = Integer.MIN_VALUE;
            int iMin = Integer.MAX_VALUE;
            int iMin2 = Integer.MAX_VALUE;
            int iMax2 = Integer.MIN_VALUE;
            while (wg91SLQListIterator.hasNext()) {
                zzf zzfVar2 = ((zzl) wg91SLQListIterator.next()).vo5p9AUA;
                int i13 = -zzfVar.njNibPNp;
                int i14 = -zzfVar.vo5p9AUA;
                int i15 = i10;
                double dSin = Math.sin(Math.toRadians(zzfVar.xINpNt2d));
                SparseArray sparseArray4 = sparseArray;
                int i16 = i11;
                double dCos = Math.cos(Math.toRadians(zzfVar.xINpNt2d));
                Point[] pointArr = new Point[4];
                Point point = new Point(zzfVar2.njNibPNp, zzfVar2.vo5p9AUA);
                pointArr[i15] = point;
                point.offset(i13, i14);
                Point point2 = pointArr[i15];
                int i17 = point2.x;
                Wg91SLQ wg91SLQ = wg91SLQListIterator;
                int i18 = point2.y;
                int i19 = (int) ((((double) i17) * dCos) + (((double) i18) * dSin));
                point2.x = i19;
                int i20 = (int) ((((double) (-i17)) * dSin) + (((double) i18) * dCos));
                point2.y = i20;
                pointArr[1] = new Point(zzfVar2.gmzPK + i19, i20);
                pointArr[2] = new Point(zzfVar2.gmzPK + i19, zzfVar2.zYD7SXW6 + i20);
                pointArr[3] = new Point(i19, i20 + zzfVar2.zYD7SXW6);
                for (int i21 = i15; i21 < 4; i21++) {
                    Point point3 = pointArr[i21];
                    iMin = Math.min(iMin, point3.x);
                    iMax = Math.max(iMax, point3.x);
                    iMin2 = Math.min(iMin2, point3.y);
                    iMax2 = Math.max(iMax2, point3.y);
                }
                wg91SLQListIterator = wg91SLQ;
                i10 = i15;
                sparseArray = sparseArray4;
                i11 = i16;
            }
            SparseArray sparseArray5 = sparseArray;
            int i22 = i11;
            int i23 = i10;
            int i24 = zzfVar.njNibPNp;
            int i25 = zzfVar.vo5p9AUA;
            double dSin2 = Math.sin(Math.toRadians(zzfVar.xINpNt2d));
            double dCos2 = Math.cos(Math.toRadians(zzfVar.xINpNt2d));
            Point[] pointArr2 = {new Point(iMin, iMin2), new Point(iMax, iMin2), new Point(iMax, iMax2), new Point(iMin, iMax2)};
            int i26 = i23;
            while (i26 < 4) {
                Point point4 = pointArr2[i26];
                int i27 = point4.x;
                int i28 = point4.y;
                double d10 = dSin2;
                point4.x = (int) ((((double) i27) * dCos2) - (((double) i28) * d10));
                point4.y = (int) ((((double) i27) * d10) + (((double) i28) * dCos2));
                point4.offset(i24, i25);
                i26++;
                dSin2 = d10;
            }
            List listAsList = Arrays.asList(pointArr2);
            rNKsLmd.eszJ2B0a(new K0.MY3jR.N1vNRFSd(eszJ2B0a.aXYSYCVY(ZTkvew3.eszJ2B0a(listEszJ2B0a, new T1nRB() { // from class: L0.Lx1jI
                @Override // com.google.android.gms.internal.mlkit_vision_text_common.T1nRB
                public final Object aXYSYCVY(Object obj) {
                    return ((K0.MY3jR.AAnYcst) obj).osx7Pl0E();
                }
            })), N1vNRFSd.eszJ2B0a(listAsList), listAsList, aXYSYCVY(listEszJ2B0a), matrix, listEszJ2B0a));
            i11 = i22 + 1;
            i10 = i23;
            sparseArray = sparseArray5;
        }
        QChIE25g qChIE25gAXYSYCVY2 = rNKsLmd.aXYSYCVY();
        return new K0.MY3jR(eszJ2B0a.aXYSYCVY(ZTkvew3.eszJ2B0a(qChIE25gAXYSYCVY2, new T1nRB() { // from class: L0.HicDZW
            @Override // com.google.android.gms.internal.mlkit_vision_text_common.T1nRB
            public final Object aXYSYCVY(Object obj) {
                return ((K0.MY3jR.N1vNRFSd) obj).ivfTYNl();
            }
        })), qChIE25gAXYSYCVY2);
    }
}
