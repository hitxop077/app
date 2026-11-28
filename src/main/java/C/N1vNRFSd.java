package C;

import E.JQAVH;
import hby71.NwCF.cGjUweLtXwkulA;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;
import net.one97.storefront.utils.GAUtil;
import p669w.AliKj1I;
import p669w.VVpVRy;
import p727y.U080F;
import p756z.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class N1vNRFSd {
    public final W7Cnq5 aXYSYCVY;
    public final JQAVH eLbhX59K;
    public final AtomicInteger eszJ2B0a = new AtomicInteger(0);
    public final VVpVRy zDWsfFRp;
    public static final Charset ivfTYNl = Charset.forName("UTF-8");
    public static final int osx7Pl0E = 15;
    public static final A.JQAVH dUI84 = new A.JQAVH();
    public static final Comparator oZ7qYn = new Comparator() { // from class: C.MY3jR
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ((File) obj2).getName().compareTo(((File) obj).getName());
        }
    };
    public static final FilenameFilter rjljd6i = new FilenameFilter() { // from class: C.AAnYcst
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith(GAUtil.EVENT);
        }
    };

    public N1vNRFSd(W7Cnq5 w7Cnq5, JQAVH jqavh, VVpVRy vVpVRy) {
        this.aXYSYCVY = w7Cnq5;
        this.eLbhX59K = jqavh;
        this.zDWsfFRp = vVpVRy;
    }

    public static int bsO5Vo(File file, File file2) {
        return yxejkub(file.getName()).compareTo(yxejkub(file2.getName()));
    }

    public static String eImdmIyv(File file) throws IOException {
        byte[] bArr = new byte[8192];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int i10 = fileInputStream.read(bArr);
                if (i10 <= 0) {
                    String str = new String(byteArrayOutputStream.toByteArray(), ivfTYNl);
                    fileInputStream.close();
                    return str;
                }
                byteArrayOutputStream.write(bArr, 0, i10);
            } catch (Throwable th2) {
                try {
                    fileInputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    public static void gA0EO(File file, String str, long j10) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), ivfTYNl);
        try {
            outputStreamWriter.write(str);
            file.setLastModified(oZ7qYn(j10));
            outputStreamWriter.close();
        } catch (Throwable th2) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public static void jdF33N(File file, String str) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), ivfTYNl);
        try {
            outputStreamWriter.write(str);
            outputStreamWriter.close();
        } catch (Throwable th2) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public static long oZ7qYn(long j10) {
        return j10 * 1000;
    }

    public static int osx7Pl0E(List list, int i10) {
        int size = list.size();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            File file = (File) it2.next();
            if (size <= i10) {
                break;
            }
            W7Cnq5.n84TFkA9(file);
            size--;
        }
        return size;
    }

    public static boolean oyaOvpOs(File file, String str) {
        return str.startsWith(GAUtil.EVENT) && !str.endsWith("_");
    }

    public static boolean rtsRj(String str) {
        return str.startsWith(GAUtil.EVENT) && str.endsWith("_");
    }

    public static String uTIfLNK0(int i10, boolean z10) {
        return GAUtil.EVENT + String.format(Locale.US, "%010d", Integer.valueOf(i10)) + (z10 ? "_" : "");
    }

    public static String yxejkub(String str) {
        return str.substring(0, osx7Pl0E);
    }

    public void c1pvtY(ZKBAd zKBAd) {
        ZKBAd.N1vNRFSd n1vNRFSdUYRSwDm = zKBAd.uYRSwDm();
        if (n1vNRFSdUYRSwDm == null) {
            p579t.W7Cnq5.osx7Pl0E().aXYSYCVY("Could not get session for report");
            return;
        }
        String strRjljd6i = n1vNRFSdUYRSwDm.rjljd6i();
        try {
            jdF33N(this.aXYSYCVY.rJCQt16(strRjljd6i, "report"), dUI84.sgXstV(zKBAd));
            gA0EO(this.aXYSYCVY.rJCQt16(strRjljd6i, "start-time"), "", n1vNRFSdUYRSwDm.q1ORKN());
        } catch (IOException e10) {
            p579t.W7Cnq5.osx7Pl0E().eLbhX59K("Could not persist report for session " + strRjljd6i, e10);
        }
    }

    public final void dUI84() {
        int i10 = this.eLbhX59K.eszJ2B0a().eszJ2B0a.aXYSYCVY;
        List listUYRSwDm = uYRSwDm();
        int size = listUYRSwDm.size();
        if (size <= i10) {
            return;
        }
        Iterator it2 = listUYRSwDm.subList(i10, size).iterator();
        while (it2.hasNext()) {
            ((File) it2.next()).delete();
        }
    }

    public final SortedSet ivfTYNl(String str) {
        this.aXYSYCVY.zDWsfFRp();
        SortedSet sortedSetMTWLV = mTWLV();
        if (str != null) {
            sortedSetMTWLV.remove(str);
        }
        if (sortedSetMTWLV.size() > 8) {
            while (sortedSetMTWLV.size() > 8) {
                String str2 = (String) sortedSetMTWLV.last();
                p579t.W7Cnq5.osx7Pl0E().aXYSYCVY("Removing session over cap: " + str2);
                this.aXYSYCVY.ivfTYNl(str2);
                sortedSetMTWLV.remove(str2);
            }
        }
        return sortedSetMTWLV;
    }

    public boolean jAM6dcNA() {
        return (this.aXYSYCVY.yxejkub().isEmpty() && this.aXYSYCVY.uTIfLNK0().isEmpty() && this.aXYSYCVY.zPJpxWz().isEmpty()) ? false : true;
    }

    public final void mK94T(File file, ZKBAd.LNd998w lNd998w, String str, ZKBAd.MY3jR mY3jR) {
        String strZDWsfFRp = this.zDWsfFRp.zDWsfFRp(str);
        try {
            A.JQAVH jqavh = dUI84;
            jdF33N(this.aXYSYCVY.rjljd6i(str), jqavh.sgXstV(jqavh.myMyVU(eImdmIyv(file)).n84TFkA9(lNd998w).rJCQt16(mY3jR).mTWLV(strZDWsfFRp)));
        } catch (IOException e10) {
            p579t.W7Cnq5.osx7Pl0E().q1ORKN("Could not synthesize final native report file for " + file, e10);
        }
    }

    public SortedSet mTWLV() {
        return new TreeSet(this.aXYSYCVY.osx7Pl0E()).descendingSet();
    }

    public List n84TFkA9() {
        List<File> listUYRSwDm = uYRSwDm();
        ArrayList arrayList = new ArrayList();
        for (File file : listUYRSwDm) {
            try {
                arrayList.add(AliKj1I.eszJ2B0a(dUI84.myMyVU(eImdmIyv(file)), file.getName(), file));
            } catch (IOException e10) {
                p579t.W7Cnq5.osx7Pl0E().q1ORKN("Could not load report file " + file + "; deleting", e10);
                file.delete();
            }
        }
        return arrayList;
    }

    public final void nyeBEo(File file, List list, long j10, boolean z10, String str, String str2) {
        try {
            A.JQAVH jqavh = dUI84;
            ZKBAd zKBAdJAM6dcNA = jqavh.myMyVU(eImdmIyv(file)).bsO5Vo(j10, z10, str).mTWLV(str2).jAM6dcNA(list);
            ZKBAd.N1vNRFSd n1vNRFSdUYRSwDm = zKBAdJAM6dcNA.uYRSwDm();
            if (n1vNRFSdUYRSwDm == null) {
                return;
            }
            p579t.W7Cnq5.osx7Pl0E().aXYSYCVY("appQualitySessionId: " + str2);
            jdF33N(z10 ? this.aXYSYCVY.q1ORKN(n1vNRFSdUYRSwDm.rjljd6i()) : this.aXYSYCVY.uYRSwDm(n1vNRFSdUYRSwDm.rjljd6i()), jqavh.sgXstV(zKBAdJAM6dcNA));
        } catch (IOException e10) {
            p579t.W7Cnq5.osx7Pl0E().q1ORKN("Could not synthesize final report file for " + file, e10);
        }
    }

    public void q1ORKN(String str, ZKBAd.LNd998w lNd998w, ZKBAd.MY3jR mY3jR) {
        File fileRJCQt16 = this.aXYSYCVY.rJCQt16(str, "report");
        p579t.W7Cnq5.osx7Pl0E().aXYSYCVY("Writing native session report for " + str + " to file: " + fileRJCQt16);
        mK94T(fileRJCQt16, lNd998w, str, mY3jR);
    }

    public void qLLw0g(String str, long j10) {
        for (String str2 : ivfTYNl(str)) {
            p579t.W7Cnq5.osx7Pl0E().rjljd6i("Finalizing report for session " + str2);
            eTQUrp(str2, j10);
            this.aXYSYCVY.ivfTYNl(str2);
        }
        dUI84();
    }

    public long rJCQt16(String str) {
        return this.aXYSYCVY.rJCQt16(str, "start-time").lastModified();
    }

    public void rjljd6i() {
        zPJpxWz(this.aXYSYCVY.yxejkub());
        zPJpxWz(this.aXYSYCVY.uTIfLNK0());
        zPJpxWz(this.aXYSYCVY.zPJpxWz());
    }

    public void sMxPLer(ZKBAd.N1vNRFSd.LNd998w lNd998w, String str, boolean z10) {
        int i10 = this.eLbhX59K.eszJ2B0a().eszJ2B0a.eszJ2B0a;
        try {
            jdF33N(this.aXYSYCVY.rJCQt16(str, uTIfLNK0(this.eszJ2B0a.getAndIncrement(), z10)), dUI84.qLLw0g(lNd998w));
        } catch (IOException e10) {
            p579t.W7Cnq5.osx7Pl0E().q1ORKN("Could not persist event for session " + str, e10);
        }
        wtGiK9b(str, i10);
    }

    public final List uYRSwDm() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.aXYSYCVY.uTIfLNK0());
        arrayList.addAll(this.aXYSYCVY.zPJpxWz());
        Comparator comparator = oZ7qYn;
        Collections.sort(arrayList, comparator);
        List listYxejkub = this.aXYSYCVY.yxejkub();
        Collections.sort(listYxejkub, comparator);
        arrayList.addAll(listYxejkub);
        return arrayList;
    }

    public final int wtGiK9b(String str, int i10) {
        List listJAM6dcNA = this.aXYSYCVY.jAM6dcNA(str, new FilenameFilter() { // from class: C.RFQ3AA8
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str2) {
                return N1vNRFSd.oyaOvpOs(file, str2);
            }
        });
        Collections.sort(listJAM6dcNA, new Comparator() { // from class: C.LNd998w
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return N1vNRFSd.bsO5Vo((File) obj, (File) obj2);
            }
        });
        return osx7Pl0E(listJAM6dcNA, i10);
    }

    public final void zPJpxWz(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ((File) it2.next()).delete();
        }
    }

    public final void eTQUrp(String str, long j10) {
        boolean z10;
        List listJAM6dcNA = this.aXYSYCVY.jAM6dcNA(str, rjljd6i);
        if (listJAM6dcNA.isEmpty()) {
            p579t.W7Cnq5.osx7Pl0E().rjljd6i("Session " + str + " has no events.");
            return;
        }
        Collections.sort(listJAM6dcNA);
        ArrayList arrayList = new ArrayList();
        Iterator it2 = listJAM6dcNA.iterator();
        loop0: while (true) {
            z10 = false;
            while (true) {
                if (!it2.hasNext()) {
                    break loop0;
                }
                File file = (File) it2.next();
                try {
                    arrayList.add(dUI84.zPJpxWz(eImdmIyv(file)));
                    if (z10 || rtsRj(file.getName())) {
                        z10 = true;
                    }
                } catch (IOException e10) {
                    p579t.W7Cnq5.osx7Pl0E().q1ORKN("Could not add event to report for " + file, e10);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            nyeBEo(this.aXYSYCVY.rJCQt16(str, "report"), arrayList, j10, z10, U080F.q1ORKN(str, this.aXYSYCVY), this.zDWsfFRp.zDWsfFRp(str));
        } else {
            p579t.W7Cnq5.osx7Pl0E().qLLw0g(cGjUweLtXwkulA.fFZWhNB + str);
        }
    }
}
