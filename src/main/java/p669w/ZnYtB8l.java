package p669w;

import C.N1vNRFSd;
import D.AAnYcst;
import E.JQAVH;
import F.LNd998w;
import a4dh7ol.Lx1jI;
import a4dh7ol.RFQ3AA8;
import android.app.ApplicationExitInfo;
import android.content.Context;
import com.google.android.gms.tasks.Task;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import java.util.concurrent.Executor;
import p579t.W7Cnq5;
import p698x.XbU7b;
import p727y.U080F;
import p756z.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class ZnYtB8l {
    public final N1vNRFSd aXYSYCVY;
    public final XbU7b dUI84;
    public final AAnYcst eLbhX59K;
    public final PGzD6265 eszJ2B0a;
    public final U080F ivfTYNl;
    public final I1KGSb0S osx7Pl0E;
    public final p727y.N1vNRFSd zDWsfFRp;

    public ZnYtB8l(PGzD6265 pGzD6265, N1vNRFSd n1vNRFSd, AAnYcst aAnYcst, p727y.N1vNRFSd n1vNRFSd2, U080F u080f, I1KGSb0S i1KGSb0S, XbU7b xbU7b) {
        this.eszJ2B0a = pGzD6265;
        this.aXYSYCVY = n1vNRFSd;
        this.eLbhX59K = aAnYcst;
        this.zDWsfFRp = n1vNRFSd2;
        this.ivfTYNl = u080f;
        this.osx7Pl0E = i1KGSb0S;
        this.dUI84 = xbU7b;
    }

    public static ZKBAd.MY3jR dUI84(ApplicationExitInfo applicationExitInfo) {
        String strOZ7qYn = null;
        try {
            InputStream traceInputStream = applicationExitInfo.getTraceInputStream();
            if (traceInputStream != null) {
                strOZ7qYn = oZ7qYn(traceInputStream);
            }
        } catch (IOException e10) {
            W7Cnq5.osx7Pl0E().qLLw0g("Could not get input trace in application exit info: " + applicationExitInfo.toString() + " Error: " + e10);
        }
        return ZKBAd.MY3jR.eszJ2B0a().eLbhX59K(applicationExitInfo.getImportance()).ivfTYNl(applicationExitInfo.getProcessName()).dUI84(applicationExitInfo.getReason()).rjljd6i(applicationExitInfo.getTimestamp()).zDWsfFRp(applicationExitInfo.getPid()).osx7Pl0E(applicationExitInfo.getPss()).oZ7qYn(applicationExitInfo.getRss()).zPJpxWz(strOZ7qYn).eszJ2B0a();
    }

    public static /* synthetic */ void eszJ2B0a(ZnYtB8l znYtB8l, ZKBAd.N1vNRFSd.LNd998w lNd998w, String str, boolean z10) {
        znYtB8l.getClass();
        W7Cnq5.osx7Pl0E().aXYSYCVY("disk worker: log non-fatal event to persistence");
        znYtB8l.aXYSYCVY.sMxPLer(lNd998w, str, z10);
    }

    public static String oZ7qYn(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 == -1) {
                return byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
            }
            byteArrayOutputStream.write(bArr, 0, i10);
        }
    }

    public static ZnYtB8l rjljd6i(Context context, I1KGSb0S i1KGSb0S, C.W7Cnq5 w7Cnq5, MY3jR mY3jR, p727y.N1vNRFSd n1vNRFSd, U080F u080f, LNd998w lNd998w, JQAVH jqavh, QLaNltKD qLaNltKD, VVpVRy vVpVRy, XbU7b xbU7b) {
        return new ZnYtB8l(new PGzD6265(context, i1KGSb0S, mY3jR, lNd998w, jqavh), new N1vNRFSd(w7Cnq5, jqavh, vVpVRy), AAnYcst.aXYSYCVY(context, jqavh, qLaNltKD), n1vNRFSd, u080f, i1KGSb0S, xbU7b);
    }

    public static List uYRSwDm(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(ZKBAd.RFQ3AA8.eszJ2B0a().aXYSYCVY((String) entry.getKey()).eLbhX59K((String) entry.getValue()).eszJ2B0a());
        }
        Collections.sort(arrayList, new Comparator() { // from class: w.VX4rr
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((ZKBAd.RFQ3AA8) obj).aXYSYCVY().compareTo(((ZKBAd.RFQ3AA8) obj2).aXYSYCVY());
            }
        });
        return Collections.unmodifiableList(arrayList);
    }

    public void bsO5Vo(String str, List list, p727y.N1vNRFSd n1vNRFSd, U080F u080f) {
        ApplicationExitInfo applicationExitInfoUTIfLNK0 = uTIfLNK0(str, list);
        if (applicationExitInfoUTIfLNK0 == null) {
            W7Cnq5.osx7Pl0E().rjljd6i("No relevant ApplicationExitInfo occurred during session: " + str);
            return;
        }
        ZKBAd.N1vNRFSd.LNd998w lNd998wELbhX59K = this.eszJ2B0a.eLbhX59K(dUI84(applicationExitInfoUTIfLNK0));
        W7Cnq5.osx7Pl0E().aXYSYCVY("Persisting anr for session " + str);
        this.aXYSYCVY.sMxPLer(osx7Pl0E(zDWsfFRp(lNd998wELbhX59K, n1vNRFSd, u080f), u080f), str, true);
    }

    public Task c1pvtY(Executor executor) {
        return eImdmIyv(executor, null);
    }

    public Task eImdmIyv(Executor executor, String str) {
        List<AliKj1I> listN84TFkA9 = this.aXYSYCVY.n84TFkA9();
        ArrayList arrayList = new ArrayList();
        for (AliKj1I aliKj1I : listN84TFkA9) {
            if (str == null || str.equals(aliKj1I.zDWsfFRp())) {
                arrayList.add(this.eLbhX59K.eLbhX59K(zPJpxWz(aliKj1I), str != null).qLLw0g(executor, new RFQ3AA8() { // from class: w.ZQB7k
                    @Override // a4dh7ol.RFQ3AA8
                    public final Object eszJ2B0a(Task task) {
                        return Boolean.valueOf(this.eszJ2B0a.jAM6dcNA(task));
                    }
                }));
            }
        }
        return Lx1jI.dUI84(arrayList);
    }

    public final ZKBAd.N1vNRFSd.LNd998w ivfTYNl(ZKBAd.N1vNRFSd.LNd998w lNd998w) {
        return osx7Pl0E(zDWsfFRp(lNd998w, this.zDWsfFRp, this.ivfTYNl), this.ivfTYNl);
    }

    public final boolean jAM6dcNA(Task task) {
        if (!task.jAM6dcNA()) {
            W7Cnq5.osx7Pl0E().q1ORKN("Crashlytics report could not be enqueued to DataTransport", task.uTIfLNK0());
            return false;
        }
        AliKj1I aliKj1I = (AliKj1I) task.uYRSwDm();
        W7Cnq5.osx7Pl0E().aXYSYCVY("Crashlytics report successfully enqueued to DataTransport: " + aliKj1I.zDWsfFRp());
        File fileELbhX59K = aliKj1I.eLbhX59K();
        if (fileELbhX59K.delete()) {
            W7Cnq5.osx7Pl0E().aXYSYCVY("Deleted report file: " + fileELbhX59K.getPath());
            return true;
        }
        W7Cnq5.osx7Pl0E().qLLw0g("Crashlytics could not delete report file: " + fileELbhX59K.getPath());
        return true;
    }

    public SortedSet mTWLV() {
        return this.aXYSYCVY.mTWLV();
    }

    public void n84TFkA9(Throwable th2, Thread thread, String str, long j10) {
        W7Cnq5.osx7Pl0E().rjljd6i("Persisting non-fatal event for session " + str);
        rtsRj(th2, thread, str, AddMoneyConstants.THIRD_PARTY_ERROR, j10, false);
    }

    public final ZKBAd.N1vNRFSd.LNd998w osx7Pl0E(ZKBAd.N1vNRFSd.LNd998w lNd998w, U080F u080f) {
        List listRjljd6i = u080f.rjljd6i();
        if (listRjljd6i.isEmpty()) {
            return lNd998w;
        }
        ZKBAd.N1vNRFSd.LNd998w.AAnYcst aAnYcstOZ7qYn = lNd998w.oZ7qYn();
        aAnYcstOZ7qYn.ivfTYNl(ZKBAd.N1vNRFSd.LNd998w.XbU7b.eszJ2B0a().aXYSYCVY(listRjljd6i).eszJ2B0a());
        return aAnYcstOZ7qYn.eszJ2B0a();
    }

    public void oyaOvpOs(Throwable th2, Thread thread, String str, long j10) {
        W7Cnq5.osx7Pl0E().rjljd6i("Persisting fatal event for session " + str);
        rtsRj(th2, thread, str, "crash", j10, true);
    }

    public void q1ORKN(long j10, String str) {
        this.aXYSYCVY.qLLw0g(str, j10);
    }

    public void qLLw0g(String str, List list, ZKBAd.MY3jR mY3jR) {
        W7Cnq5.osx7Pl0E().aXYSYCVY("SessionReportingCoordinator#finalizeSessionWithNativeEvent");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ZKBAd.LNd998w.AAnYcst aAnYcstAXYSYCVY = ((UvR31Td) it2.next()).aXYSYCVY();
            if (aAnYcstAXYSYCVY != null) {
                arrayList.add(aAnYcstAXYSYCVY);
            }
        }
        this.aXYSYCVY.q1ORKN(str, ZKBAd.LNd998w.eszJ2B0a().aXYSYCVY(Collections.unmodifiableList(arrayList)).eszJ2B0a(), mY3jR);
    }

    public void rJCQt16(String str, long j10) {
        this.aXYSYCVY.c1pvtY(this.eszJ2B0a.ivfTYNl(str, j10));
    }

    public final void rtsRj(Throwable th2, Thread thread, final String str, String str2, long j10, boolean z10) {
        final boolean zEquals = str2.equals("crash");
        final ZKBAd.N1vNRFSd.LNd998w lNd998wIvfTYNl = ivfTYNl(this.eszJ2B0a.zDWsfFRp(th2, thread, str2, j10, 4, 8, z10));
        if (z10) {
            this.aXYSYCVY.sMxPLer(lNd998wIvfTYNl, str, zEquals);
        } else {
            this.dUI84.aXYSYCVY.zDWsfFRp(new Runnable() { // from class: w.AL02fFI
                @Override // java.lang.Runnable
                public final void run() {
                    ZnYtB8l.eszJ2B0a(this.njNibPNp, lNd998wIvfTYNl, str, zEquals);
                }
            });
        }
    }

    public void sMxPLer() {
        this.aXYSYCVY.rjljd6i();
    }

    public final ApplicationExitInfo uTIfLNK0(String str, List list) {
        long jRJCQt16 = this.aXYSYCVY.rJCQt16(str);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ApplicationExitInfo applicationExitInfoEszJ2B0a = androidx.work.impl.utils.JQAVH.eszJ2B0a(it2.next());
            if (applicationExitInfoEszJ2B0a.getTimestamp() < jRJCQt16) {
                return null;
            }
            if (applicationExitInfoEszJ2B0a.getReason() == 6) {
                return applicationExitInfoEszJ2B0a;
            }
        }
        return null;
    }

    public boolean yxejkub() {
        return this.aXYSYCVY.jAM6dcNA();
    }

    public final ZKBAd.N1vNRFSd.LNd998w zDWsfFRp(ZKBAd.N1vNRFSd.LNd998w lNd998w, p727y.N1vNRFSd n1vNRFSd, U080F u080f) {
        ZKBAd.N1vNRFSd.LNd998w.AAnYcst aAnYcstOZ7qYn = lNd998w.oZ7qYn();
        String strELbhX59K = n1vNRFSd.eLbhX59K();
        if (strELbhX59K != null) {
            aAnYcstOZ7qYn.zDWsfFRp(ZKBAd.N1vNRFSd.LNd998w.AbstractC2374LNd998w.eszJ2B0a().aXYSYCVY(strELbhX59K).eszJ2B0a());
        } else {
            W7Cnq5.osx7Pl0E().rjljd6i("No log data to include with this event.");
        }
        List listUYRSwDm = uYRSwDm(u080f.dUI84());
        List listUYRSwDm2 = uYRSwDm(u080f.oZ7qYn());
        if (!listUYRSwDm.isEmpty() || !listUYRSwDm2.isEmpty()) {
            aAnYcstOZ7qYn.aXYSYCVY(lNd998w.aXYSYCVY().rjljd6i().ivfTYNl(listUYRSwDm).dUI84(listUYRSwDm2).eszJ2B0a());
        }
        return aAnYcstOZ7qYn.eszJ2B0a();
    }

    public final AliKj1I zPJpxWz(AliKj1I aliKj1I) {
        if (aliKj1I.aXYSYCVY().oZ7qYn() != null && aliKj1I.aXYSYCVY().dUI84() != null) {
            return aliKj1I;
        }
        RNKsLmd rNKsLmdZDWsfFRp = this.osx7Pl0E.zDWsfFRp(true);
        return AliKj1I.eszJ2B0a(aliKj1I.aXYSYCVY().oyaOvpOs(rNKsLmdZDWsfFRp.aXYSYCVY()).rtsRj(rNKsLmdZDWsfFRp.eszJ2B0a()), aliKj1I.zDWsfFRp(), aliKj1I.eLbhX59K());
    }
}
