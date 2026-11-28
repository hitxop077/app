package plmyuea;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w {
    public final String aXYSYCVY;
    public final String[] dUI84;
    public final boolean eLbhX59K;
    public final String eszJ2B0a;
    public final long ivfTYNl;
    public final String oZ7qYn;
    public final W7Cnq5 osx7Pl0E;
    public final HashMap q1ORKN;
    public final HashMap qLLw0g;
    public final String rjljd6i;
    public List uTIfLNK0;
    public final long zDWsfFRp;
    public final LNd998w zPJpxWz;

    public LNd998w(String str, String str2, long j10, long j11, W7Cnq5 w7Cnq5, String[] strArr, String str3, String str4, LNd998w lNd998w) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.rjljd6i = str4;
        this.osx7Pl0E = w7Cnq5;
        this.dUI84 = strArr;
        this.eLbhX59K = str2 != null;
        this.zDWsfFRp = j10;
        this.ivfTYNl = j11;
        this.oZ7qYn = (String) t3jmd7k.MY3jR.ivfTYNl(str3);
        this.zPJpxWz = lNd998w;
        this.qLLw0g = new HashMap();
        this.q1ORKN = new HashMap();
    }

    public static LNd998w eLbhX59K(String str, long j10, long j11, W7Cnq5 w7Cnq5, String[] strArr, String str2, String str3, LNd998w lNd998w) {
        return new LNd998w(str, null, j10, j11, w7Cnq5, strArr, str2, str3, lNd998w);
    }

    public static void ivfTYNl(SpannableStringBuilder spannableStringBuilder) {
        for (MY3jR mY3jR : (MY3jR[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), MY3jR.class)) {
            spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(mY3jR), spannableStringBuilder.getSpanEnd(mY3jR), "");
        }
        for (int i10 = 0; i10 < spannableStringBuilder.length(); i10++) {
            if (spannableStringBuilder.charAt(i10) == ' ') {
                int i11 = i10 + 1;
                int i12 = i11;
                while (i12 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i12) == ' ') {
                    i12++;
                }
                int i13 = i12 - i11;
                if (i13 > 0) {
                    spannableStringBuilder.delete(i10, i13 + i10);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
            spannableStringBuilder.delete(0, 1);
        }
        for (int i14 = 0; i14 < spannableStringBuilder.length() - 1; i14++) {
            if (spannableStringBuilder.charAt(i14) == '\n') {
                int i15 = i14 + 1;
                if (spannableStringBuilder.charAt(i15) == ' ') {
                    spannableStringBuilder.delete(i15, i14 + 2);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
            spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
        }
        for (int i16 = 0; i16 < spannableStringBuilder.length() - 1; i16++) {
            if (spannableStringBuilder.charAt(i16) == ' ') {
                int i17 = i16 + 1;
                if (spannableStringBuilder.charAt(i17) == '\n') {
                    spannableStringBuilder.delete(i16, i17);
                }
            }
        }
        if (spannableStringBuilder.length() <= 0 || spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            return;
        }
        spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
    }

    public static SpannableStringBuilder qLLw0g(String str, Map map) {
        if (!map.containsKey(str)) {
            ce98vs.AAnYcst.C0786AAnYcst c0786AAnYcst = new ce98vs.AAnYcst.C0786AAnYcst();
            c0786AAnYcst.yxejkub(new SpannableStringBuilder());
            map.put(str, c0786AAnYcst);
        }
        return (SpannableStringBuilder) t3jmd7k.MY3jR.ivfTYNl(((ce98vs.AAnYcst.C0786AAnYcst) map.get(str)).ivfTYNl());
    }

    public static LNd998w zDWsfFRp(String str) {
        return new LNd998w(null, XbU7b.aXYSYCVY(str), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    public final void aXYSYCVY(Map map, ce98vs.AAnYcst.C0786AAnYcst c0786AAnYcst, int i10, int i11, int i12) {
        W7Cnq5 w7Cnq5Osx7Pl0E = XbU7b.osx7Pl0E(this.osx7Pl0E, this.dUI84, map);
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) c0786AAnYcst.ivfTYNl();
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder();
            c0786AAnYcst.yxejkub(spannableStringBuilder);
        }
        SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
        if (w7Cnq5Osx7Pl0E != null) {
            XbU7b.eszJ2B0a(spannableStringBuilder2, i10, i11, w7Cnq5Osx7Pl0E, this.zPJpxWz, map, i12);
            if ("p".equals(this.eszJ2B0a)) {
                if (w7Cnq5Osx7Pl0E.qLLw0g() != Float.MAX_VALUE) {
                    c0786AAnYcst.uTIfLNK0((w7Cnq5Osx7Pl0E.qLLw0g() * (-90.0f)) / 100.0f);
                }
                if (w7Cnq5Osx7Pl0E.uTIfLNK0() != null) {
                    c0786AAnYcst.mTWLV(w7Cnq5Osx7Pl0E.uTIfLNK0());
                }
                if (w7Cnq5Osx7Pl0E.oZ7qYn() != null) {
                    c0786AAnYcst.zPJpxWz(w7Cnq5Osx7Pl0E.oZ7qYn());
                }
            }
        }
    }

    public int dUI84() {
        List list = this.uTIfLNK0;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void eszJ2B0a(LNd998w lNd998w) {
        if (this.uTIfLNK0 == null) {
            this.uTIfLNK0 = new ArrayList();
        }
        this.uTIfLNK0.add(lNd998w);
    }

    public final void mTWLV(long j10, boolean z10, String str, Map map) {
        this.qLLw0g.clear();
        this.q1ORKN.clear();
        if ("metadata".equals(this.eszJ2B0a)) {
            return;
        }
        if (!"".equals(this.oZ7qYn)) {
            str = this.oZ7qYn;
        }
        String str2 = str;
        if (this.eLbhX59K && z10) {
            qLLw0g(str2, map).append((CharSequence) t3jmd7k.MY3jR.ivfTYNl(this.aXYSYCVY));
            return;
        }
        if ("br".equals(this.eszJ2B0a) && z10) {
            qLLw0g(str2, map).append('\n');
            return;
        }
        if (uTIfLNK0(j10)) {
            for (Map.Entry entry : map.entrySet()) {
                this.qLLw0g.put((String) entry.getKey(), Integer.valueOf(((CharSequence) t3jmd7k.MY3jR.ivfTYNl(((ce98vs.AAnYcst.C0786AAnYcst) entry.getValue()).ivfTYNl())).length()));
            }
            boolean zEquals = "p".equals(this.eszJ2B0a);
            int i10 = 0;
            while (i10 < dUI84()) {
                osx7Pl0E(i10).mTWLV(j10, z10 || zEquals, str2, map);
                i10++;
                j10 = j10;
                map = map;
            }
            Map map2 = map;
            if (zEquals) {
                XbU7b.eLbhX59K(qLLw0g(str2, map2));
            }
            for (Map.Entry entry2 : map2.entrySet()) {
                this.q1ORKN.put((String) entry2.getKey(), Integer.valueOf(((CharSequence) t3jmd7k.MY3jR.ivfTYNl(((ce98vs.AAnYcst.C0786AAnYcst) entry2.getValue()).ivfTYNl())).length()));
            }
        }
    }

    public List oZ7qYn(long j10, Map map, Map map2, Map map3) {
        List<Pair> arrayList = new ArrayList();
        uYRSwDm(j10, this.oZ7qYn, arrayList);
        TreeMap treeMap = new TreeMap();
        mTWLV(j10, false, this.oZ7qYn, treeMap);
        yxejkub(j10, map, map2, this.oZ7qYn, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair pair : arrayList) {
            String str = (String) map3.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                N1vNRFSd n1vNRFSd = (N1vNRFSd) t3jmd7k.MY3jR.ivfTYNl((N1vNRFSd) map2.get(pair.first));
                arrayList2.add(new ce98vs.AAnYcst.C0786AAnYcst().osx7Pl0E(bitmapDecodeByteArray).qLLw0g(n1vNRFSd.aXYSYCVY).q1ORKN(0).oZ7qYn(n1vNRFSd.eLbhX59K, 0).rjljd6i(n1vNRFSd.ivfTYNl).uYRSwDm(n1vNRFSd.osx7Pl0E).dUI84(n1vNRFSd.dUI84).jAM6dcNA(n1vNRFSd.zPJpxWz).eszJ2B0a());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            N1vNRFSd n1vNRFSd2 = (N1vNRFSd) t3jmd7k.MY3jR.ivfTYNl((N1vNRFSd) map2.get(entry.getKey()));
            ce98vs.AAnYcst.C0786AAnYcst c0786AAnYcst = (ce98vs.AAnYcst.C0786AAnYcst) entry.getValue();
            ivfTYNl((SpannableStringBuilder) t3jmd7k.MY3jR.ivfTYNl(c0786AAnYcst.ivfTYNl()));
            c0786AAnYcst.oZ7qYn(n1vNRFSd2.eLbhX59K, n1vNRFSd2.zDWsfFRp);
            c0786AAnYcst.rjljd6i(n1vNRFSd2.ivfTYNl);
            c0786AAnYcst.qLLw0g(n1vNRFSd2.aXYSYCVY);
            c0786AAnYcst.uYRSwDm(n1vNRFSd2.osx7Pl0E);
            c0786AAnYcst.rJCQt16(n1vNRFSd2.rjljd6i, n1vNRFSd2.oZ7qYn);
            c0786AAnYcst.jAM6dcNA(n1vNRFSd2.zPJpxWz);
            arrayList2.add(c0786AAnYcst.eszJ2B0a());
        }
        return arrayList2;
    }

    public LNd998w osx7Pl0E(int i10) {
        List list = this.uTIfLNK0;
        if (list != null) {
            return (LNd998w) list.get(i10);
        }
        throw new IndexOutOfBoundsException();
    }

    public String[] q1ORKN() {
        return this.dUI84;
    }

    public final void rjljd6i(TreeSet treeSet, boolean z10) {
        boolean zEquals = "p".equals(this.eszJ2B0a);
        boolean zEquals2 = "div".equals(this.eszJ2B0a);
        if (z10 || zEquals || (zEquals2 && this.rjljd6i != null)) {
            long j10 = this.zDWsfFRp;
            if (j10 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j10));
            }
            long j11 = this.ivfTYNl;
            if (j11 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j11));
            }
        }
        if (this.uTIfLNK0 == null) {
            return;
        }
        for (int i10 = 0; i10 < this.uTIfLNK0.size(); i10++) {
            ((LNd998w) this.uTIfLNK0.get(i10)).rjljd6i(treeSet, z10 || zEquals);
        }
    }

    public boolean uTIfLNK0(long j10) {
        long j11 = this.zDWsfFRp;
        if (j11 == -9223372036854775807L && this.ivfTYNl == -9223372036854775807L) {
            return true;
        }
        if (j11 <= j10 && this.ivfTYNl == -9223372036854775807L) {
            return true;
        }
        if (j11 != -9223372036854775807L || j10 >= this.ivfTYNl) {
            return j11 <= j10 && j10 < this.ivfTYNl;
        }
        return true;
    }

    public final void uYRSwDm(long j10, String str, List list) {
        if (!"".equals(this.oZ7qYn)) {
            str = this.oZ7qYn;
        }
        if (uTIfLNK0(j10) && "div".equals(this.eszJ2B0a) && this.rjljd6i != null) {
            list.add(new Pair(str, this.rjljd6i));
            return;
        }
        for (int i10 = 0; i10 < dUI84(); i10++) {
            osx7Pl0E(i10).uYRSwDm(j10, str, list);
        }
    }

    public final void yxejkub(long j10, Map map, Map map2, String str, Map map3) {
        if (uTIfLNK0(j10)) {
            String str2 = "".equals(this.oZ7qYn) ? str : this.oZ7qYn;
            Iterator it2 = this.q1ORKN.entrySet().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it2.next();
                String str3 = (String) entry.getKey();
                int iIntValue = this.qLLw0g.containsKey(str3) ? ((Integer) this.qLLw0g.get(str3)).intValue() : 0;
                int iIntValue2 = ((Integer) entry.getValue()).intValue();
                if (iIntValue != iIntValue2) {
                    aXYSYCVY(map, (ce98vs.AAnYcst.C0786AAnYcst) t3jmd7k.MY3jR.ivfTYNl((ce98vs.AAnYcst.C0786AAnYcst) map3.get(str3)), iIntValue, iIntValue2, ((N1vNRFSd) t3jmd7k.MY3jR.ivfTYNl((N1vNRFSd) map2.get(str2))).zPJpxWz);
                }
            }
            for (int i10 = 0; i10 < dUI84(); i10++) {
                osx7Pl0E(i10).yxejkub(j10, map, map2, str2, map3);
            }
        }
    }

    public long[] zPJpxWz() {
        TreeSet treeSet = new TreeSet();
        int i10 = 0;
        rjljd6i(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it2 = treeSet.iterator();
        while (it2.hasNext()) {
            jArr[i10] = ((Long) it2.next()).longValue();
            i10++;
        }
        return jArr;
    }
}
