package d8h6an;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import arfdww15.AL02fFI;
import arfdww15.BgOcqi;
import arfdww15.FjjWA4N;
import arfdww15.ZQB7k;
import arfdww15.ZTkvew3;
import com.google.android.gms.tasks.Task;
import fe6rs.CWlPQz9u;
import fe6rs.ECK8f;
import fe6rs.UvR31Td;
import fe6rs.VX4rr;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MY3jR implements fe6rs.AAnYcst {
    public static final long mTWLV = TimeUnit.SECONDS.toMillis(1);
    public static final /* synthetic */ int rJCQt16 = 0;
    public final Context aXYSYCVY;
    public final FjjWA4N dUI84;
    public final VX4rr eLbhX59K;
    public final Handler eszJ2B0a;
    public final BgOcqi ivfTYNl;
    public final Executor oZ7qYn;
    public final FjjWA4N osx7Pl0E;
    public final Set q1ORKN;
    public final AtomicReference qLLw0g;
    public final UvR31Td rjljd6i;
    public final Set uTIfLNK0;
    public final AtomicBoolean uYRSwDm;
    public final Lx1jI yxejkub;
    public final AL02fFI zDWsfFRp;
    public final File zPJpxWz;

    public MY3jR(Context context, File file, VX4rr vX4rr, AL02fFI aL02fFI) {
        Executor executorEszJ2B0a = ssvz6b3.N1vNRFSd.eszJ2B0a();
        BgOcqi bgOcqi = new BgOcqi(context);
        Lx1jI lx1jI = new Object() { // from class: d8h6an.Lx1jI
        };
        this.eszJ2B0a = new Handler(Looper.getMainLooper());
        this.qLLw0g = new AtomicReference();
        this.q1ORKN = Collections.synchronizedSet(new HashSet());
        this.uTIfLNK0 = Collections.synchronizedSet(new HashSet());
        this.uYRSwDm = new AtomicBoolean(false);
        this.aXYSYCVY = context;
        this.zPJpxWz = file;
        this.eLbhX59K = vX4rr;
        this.zDWsfFRp = aL02fFI;
        this.oZ7qYn = executorEszJ2B0a;
        this.ivfTYNl = bgOcqi;
        this.yxejkub = lx1jI;
        this.dUI84 = new FjjWA4N();
        this.osx7Pl0E = new FjjWA4N();
        this.rjljd6i = ECK8f.INSTANCE;
    }

    public static String oyaOvpOs(String str) {
        return str.split("\\.config\\.", 2)[0];
    }

    @Override // fe6rs.AAnYcst
    public final Task aXYSYCVY(List list) {
        return a4dh7ol.Lx1jI.ivfTYNl(new fe6rs.MY3jR(-5));
    }

    public final void bsO5Vo(final fe6rs.N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a.post(new Runnable() { // from class: d8h6an.W7Cnq5
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.q1ORKN(n1vNRFSd);
            }
        });
    }

    public final boolean c1pvtY(final int i10, final int i11, final Long l10, final Long l11, final List list, final Integer num, final List list2) {
        fe6rs.N1vNRFSd n1vNRFSdRtsRj = rtsRj(new O5Z56VT6() { // from class: d8h6an.GU39Hcg
            @Override // d8h6an.O5Z56VT6
            public final fe6rs.N1vNRFSd eszJ2B0a(fe6rs.N1vNRFSd n1vNRFSd) {
                Integer num2 = num;
                int i12 = i10;
                int i13 = i11;
                Long l12 = l10;
                Long l13 = l11;
                List listOsx7Pl0E = list;
                List listIvfTYNl = list2;
                int i14 = MY3jR.rJCQt16;
                fe6rs.N1vNRFSd n1vNRFSdAXYSYCVY = n1vNRFSd == null ? fe6rs.N1vNRFSd.aXYSYCVY(0, 0, 0, 0L, 0L, new ArrayList(), new ArrayList()) : n1vNRFSd;
                int iOZ7qYn = num2 == null ? n1vNRFSdAXYSYCVY.oZ7qYn() : num2.intValue();
                long jEszJ2B0a = l12 == null ? n1vNRFSdAXYSYCVY.eszJ2B0a() : l12.longValue();
                long jZPJpxWz = l13 == null ? n1vNRFSdAXYSYCVY.zPJpxWz() : l13.longValue();
                if (listOsx7Pl0E == null) {
                    listOsx7Pl0E = n1vNRFSdAXYSYCVY.osx7Pl0E();
                }
                if (listIvfTYNl == null) {
                    listIvfTYNl = n1vNRFSdAXYSYCVY.ivfTYNl();
                }
                return fe6rs.N1vNRFSd.aXYSYCVY(iOZ7qYn, i12, i13, jEszJ2B0a, jZPJpxWz, listOsx7Pl0E, listIvfTYNl);
            }
        });
        if (n1vNRFSdRtsRj == null) {
            return false;
        }
        bsO5Vo(n1vNRFSdRtsRj);
        return true;
    }

    @Override // fe6rs.AAnYcst
    public final boolean dUI84(fe6rs.N1vNRFSd n1vNRFSd, Activity activity, int i10) {
        return false;
    }

    @Override // fe6rs.AAnYcst
    public final Task eLbhX59K(List list) {
        return a4dh7ol.Lx1jI.ivfTYNl(new fe6rs.MY3jR(-5));
    }

    @Override // fe6rs.AAnYcst
    public final void eszJ2B0a(fe6rs.XbU7b xbU7b) {
        this.dUI84.eszJ2B0a(xbU7b);
    }

    @Override // fe6rs.AAnYcst
    public final Task ivfTYNl() {
        fe6rs.N1vNRFSd n1vNRFSdJAM6dcNA = jAM6dcNA();
        return a4dh7ol.Lx1jI.osx7Pl0E(n1vNRFSdJAM6dcNA != null ? Collections.singletonList(n1vNRFSdJAM6dcNA) : Collections.EMPTY_LIST);
    }

    public final fe6rs.N1vNRFSd jAM6dcNA() {
        return (fe6rs.N1vNRFSd) this.qLLw0g.get();
    }

    public final Task mTWLV(final int i10) {
        rtsRj(new O5Z56VT6() { // from class: d8h6an.Gyx10a
            @Override // d8h6an.O5Z56VT6
            public final fe6rs.N1vNRFSd eszJ2B0a(fe6rs.N1vNRFSd n1vNRFSd) {
                int i11 = i10;
                int i12 = MY3jR.rJCQt16;
                if (n1vNRFSd == null) {
                    return null;
                }
                return fe6rs.N1vNRFSd.aXYSYCVY(n1vNRFSd.oZ7qYn(), 6, i11, n1vNRFSd.eszJ2B0a(), n1vNRFSd.zPJpxWz(), n1vNRFSd.osx7Pl0E(), n1vNRFSd.ivfTYNl());
            }
        });
        return a4dh7ol.Lx1jI.ivfTYNl(new fe6rs.MY3jR(i10));
    }

    public final void n84TFkA9(List list, List list2, List list3, long j10, boolean z10) {
        this.rjljd6i.zza().eszJ2B0a(list, new NUIvmoc(this, list2, list3, j10, z10, list));
    }

    @Override // fe6rs.AAnYcst
    public final Set oZ7qYn() {
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.eLbhX59K.eLbhX59K());
        hashSet.addAll(this.q1ORKN);
        return hashSet;
    }

    @Override // fe6rs.AAnYcst
    public final Task osx7Pl0E(fe6rs.LNd998w lNd998w) {
        Integer numEszJ2B0a;
        int i10;
        File[] fileArr;
        try {
            final fe6rs.LNd998w lNd998w2 = lNd998w;
            fe6rs.N1vNRFSd n1vNRFSdRtsRj = rtsRj(new O5Z56VT6() { // from class: d8h6an.Bv3FS
                @Override // d8h6an.O5Z56VT6
                public final fe6rs.N1vNRFSd eszJ2B0a(final fe6rs.N1vNRFSd n1vNRFSd) {
                    final fe6rs.LNd998w lNd998w3 = lNd998w2;
                    return (fe6rs.N1vNRFSd) ZQB7k.zzc(new Callable() { // from class: d8h6an.U080F
                        @Override // java.util.concurrent.Callable
                        public final Object call() throws fe6rs.MY3jR {
                            fe6rs.N1vNRFSd n1vNRFSd2 = n1vNRFSd;
                            fe6rs.LNd998w lNd998w4 = lNd998w3;
                            int i11 = MY3jR.rJCQt16;
                            if (n1vNRFSd2 == null || n1vNRFSd2.zDWsfFRp()) {
                                return fe6rs.N1vNRFSd.aXYSYCVY(n1vNRFSd2 != null ? 1 + n1vNRFSd2.oZ7qYn() : 1, 1, 0, 0L, 0L, lNd998w4.aXYSYCVY(), new ArrayList());
                            }
                            throw new fe6rs.MY3jR(-1);
                        }
                    });
                }
            });
            if (n1vNRFSdRtsRj == null) {
                return mTWLV(-100);
            }
            int iOZ7qYn = n1vNRFSdRtsRj.oZ7qYn();
            final ArrayList arrayList = new ArrayList();
            Iterator it2 = lNd998w2.eszJ2B0a().iterator();
            while (it2.hasNext()) {
                arrayList.add(((Locale) it2.next()).getLanguage());
            }
            HashSet hashSet = new HashSet();
            final ArrayList arrayList2 = new ArrayList();
            File[] fileArrListFiles = this.zPJpxWz.listFiles(new FileFilter() { // from class: d8h6an.VVpVRy
                @Override // java.io.FileFilter
                public final boolean accept(File file) {
                    int i11 = MY3jR.rJCQt16;
                    return file.getName().endsWith(".apk");
                }
            });
            if (fileArrListFiles == null) {
                return mTWLV(-5);
            }
            int i11 = 0;
            long length = 0;
            while (i11 < fileArrListFiles.length) {
                File file = fileArrListFiles[i11];
                String strEszJ2B0a = ZTkvew3.eszJ2B0a(file);
                String strOyaOvpOs = oyaOvpOs(strEszJ2B0a);
                hashSet.add(strEszJ2B0a);
                if (lNd998w2.aXYSYCVY().contains(strOyaOvpOs)) {
                    String strOyaOvpOs2 = oyaOvpOs(strEszJ2B0a);
                    HashSet<String> hashSet2 = new HashSet(this.ivfTYNl.eszJ2B0a());
                    Map mapEszJ2B0a = rJCQt16().eszJ2B0a(Arrays.asList(strOyaOvpOs2));
                    HashSet hashSet3 = new HashSet();
                    Iterator it3 = mapEszJ2B0a.values().iterator();
                    while (it3.hasNext()) {
                        hashSet3.addAll((Set) it3.next());
                    }
                    HashSet hashSet4 = new HashSet();
                    for (String str : hashSet2) {
                        int i12 = iOZ7qYn;
                        if (str.contains("_")) {
                            str = str.split("_", -1)[0];
                        }
                        hashSet4.add(str);
                        fileArrListFiles = fileArrListFiles;
                        iOZ7qYn = i12;
                    }
                    i10 = iOZ7qYn;
                    fileArr = fileArrListFiles;
                    hashSet4.addAll(this.uTIfLNK0);
                    hashSet4.addAll(arrayList);
                    HashSet hashSet5 = new HashSet();
                    for (Map.Entry entry : mapEszJ2B0a.entrySet()) {
                        if (hashSet4.contains(entry.getKey())) {
                            hashSet5.addAll((Collection) entry.getValue());
                        }
                    }
                    if (!hashSet3.contains(strEszJ2B0a) || hashSet5.contains(strEszJ2B0a)) {
                        length += file.length();
                        arrayList2.add(file);
                        break;
                    }
                    i11++;
                    lNd998w2 = lNd998w;
                    fileArrListFiles = fileArr;
                    iOZ7qYn = i10;
                } else {
                    i10 = iOZ7qYn;
                    fileArr = fileArrListFiles;
                }
                List<Locale> listEszJ2B0a = lNd998w.eszJ2B0a();
                ArrayList arrayList3 = new ArrayList(this.q1ORKN);
                arrayList3.addAll(Arrays.asList("", "base"));
                Map mapEszJ2B0a2 = rJCQt16().eszJ2B0a(arrayList3);
                for (Locale locale : listEszJ2B0a) {
                    if (mapEszJ2B0a2.containsKey(locale.getLanguage()) && ((Set) mapEszJ2B0a2.get(locale.getLanguage())).contains(strEszJ2B0a)) {
                        length += file.length();
                        arrayList2.add(file);
                        break;
                        break;
                    }
                }
                i11++;
                lNd998w2 = lNd998w;
                fileArrListFiles = fileArr;
                iOZ7qYn = i10;
            }
            int i13 = iOZ7qYn;
            hashSet.toString();
            String.valueOf(lNd998w.aXYSYCVY());
            if (lNd998w.aXYSYCVY().size() != 1 || (numEszJ2B0a = (Integer) ((Jg4Z0Io9) this.zDWsfFRp.zza()).aXYSYCVY().get(lNd998w.aXYSYCVY().get(0))) == null) {
                numEszJ2B0a = ((Jg4Z0Io9) this.zDWsfFRp.zza()).eszJ2B0a();
            }
            if (numEszJ2B0a != null) {
                return mTWLV(numEszJ2B0a.intValue());
            }
            if (!hashSet.containsAll(new HashSet(lNd998w.aXYSYCVY()))) {
                return mTWLV(-2);
            }
            Long lValueOf = Long.valueOf(length);
            List listAXYSYCVY = lNd998w.aXYSYCVY();
            Integer numValueOf = Integer.valueOf(i13);
            c1pvtY(1, 0, 0L, lValueOf, listAXYSYCVY, numValueOf, arrayList);
            this.oZ7qYn.execute(new Runnable() { // from class: d8h6an.SFMiYa
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.uYRSwDm(arrayList2, arrayList);
                }
            });
            return a4dh7ol.Lx1jI.osx7Pl0E(numValueOf);
        } catch (ZQB7k e10) {
            return mTWLV(((fe6rs.MY3jR) e10.zzb(fe6rs.MY3jR.class)).getErrorCode());
        }
    }

    public final /* synthetic */ void q1ORKN(fe6rs.N1vNRFSd n1vNRFSd) {
        this.osx7Pl0E.aXYSYCVY(n1vNRFSd);
        this.dUI84.aXYSYCVY(n1vNRFSd);
    }

    public final /* synthetic */ void qLLw0g(final long j10, final List list, final List list2, final List list3) {
        long jMin = 0;
        for (int i10 = 0; i10 < 3; i10++) {
            jMin = Math.min(j10, jMin + (j10 / 3));
            c1pvtY(2, 0, Long.valueOf(jMin), Long.valueOf(j10), null, null, null);
            SystemClock.sleep(mTWLV);
            fe6rs.N1vNRFSd n1vNRFSdJAM6dcNA = jAM6dcNA();
            if (n1vNRFSdJAM6dcNA.rjljd6i() == 9 || n1vNRFSdJAM6dcNA.rjljd6i() == 7 || n1vNRFSdJAM6dcNA.rjljd6i() == 6) {
                return;
            }
        }
        this.oZ7qYn.execute(new Runnable() { // from class: d8h6an.XbU7b
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.uTIfLNK0(list, list2, list3, j10);
            }
        });
    }

    public final CWlPQz9u rJCQt16() {
        try {
            CWlPQz9u cWlPQz9uEszJ2B0a = this.eLbhX59K.eszJ2B0a(this.aXYSYCVY.getPackageManager().getPackageInfo(this.aXYSYCVY.getPackageName(), 128).applicationInfo.metaData);
            if (cWlPQz9uEszJ2B0a != null) {
                return cWlPQz9uEszJ2B0a;
            }
            throw new IllegalStateException("Language information could not be found. Make sure you are using the target application context, not the tests context, and the app is built as a bundle.");
        } catch (PackageManager.NameNotFoundException e10) {
            throw new IllegalStateException("App is not found in PackageManager", e10);
        }
    }

    public final synchronized fe6rs.N1vNRFSd rtsRj(O5Z56VT6 o5z56vt6) {
        fe6rs.N1vNRFSd n1vNRFSdJAM6dcNA = jAM6dcNA();
        fe6rs.N1vNRFSd n1vNRFSdEszJ2B0a = o5z56vt6.eszJ2B0a(n1vNRFSdJAM6dcNA);
        AtomicReference atomicReference = this.qLLw0g;
        while (!androidx.camera.view.H8UuVVi.eszJ2B0a(atomicReference, n1vNRFSdJAM6dcNA, n1vNRFSdEszJ2B0a)) {
            if (atomicReference.get() != n1vNRFSdJAM6dcNA) {
                return null;
            }
        }
        return n1vNRFSdEszJ2B0a;
    }

    public final void sMxPLer(List list, List list2, long j10) {
        this.q1ORKN.addAll(list);
        this.uTIfLNK0.addAll(list2);
        Long lValueOf = Long.valueOf(j10);
        c1pvtY(5, 0, lValueOf, lValueOf, null, null, null);
    }

    public final /* synthetic */ void uTIfLNK0(List list, List list2, List list3, long j10) {
        if (this.uYRSwDm.get()) {
            c1pvtY(6, -6, null, null, null, null, null);
        } else if (this.rjljd6i.zza() != null) {
            n84TFkA9(list, list2, list3, j10, false);
        } else {
            sMxPLer(list2, list3, j10);
        }
    }

    public final /* synthetic */ void uYRSwDm(List list, final List list2) {
        final ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            File file = (File) it2.next();
            String strEszJ2B0a = ZTkvew3.eszJ2B0a(file);
            Uri uriFromFile = Uri.fromFile(file);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(uriFromFile, this.aXYSYCVY.getContentResolver().getType(uriFromFile));
            intent.addFlags(1);
            intent.putExtra("module_name", oyaOvpOs(strEszJ2B0a));
            intent.putExtra("split_id", strEszJ2B0a);
            arrayList.add(intent);
            arrayList2.add(oyaOvpOs(ZTkvew3.eszJ2B0a(file)));
        }
        fe6rs.N1vNRFSd n1vNRFSdJAM6dcNA = jAM6dcNA();
        if (n1vNRFSdJAM6dcNA == null) {
            return;
        }
        final long jZPJpxWz = n1vNRFSdJAM6dcNA.zPJpxWz();
        this.oZ7qYn.execute(new Runnable() { // from class: d8h6an.JQAVH
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.qLLw0g(jZPJpxWz, arrayList, arrayList2, list2);
            }
        });
    }

    @Override // fe6rs.AAnYcst
    public final Task zDWsfFRp(final int i10) {
        try {
            fe6rs.N1vNRFSd n1vNRFSdRtsRj = rtsRj(new O5Z56VT6() { // from class: d8h6an.HicDZW
                @Override // d8h6an.O5Z56VT6
                public final fe6rs.N1vNRFSd eszJ2B0a(final fe6rs.N1vNRFSd n1vNRFSd) {
                    final int i11 = i10;
                    return (fe6rs.N1vNRFSd) ZQB7k.zzc(new Callable() { // from class: d8h6an.VI3TfJlk
                        @Override // java.util.concurrent.Callable
                        public final Object call() throws fe6rs.MY3jR {
                            int iRjljd6i;
                            fe6rs.N1vNRFSd n1vNRFSd2 = n1vNRFSd;
                            int i12 = i11;
                            int i13 = MY3jR.rJCQt16;
                            if (n1vNRFSd2 != null && i12 == n1vNRFSd2.oZ7qYn() && ((iRjljd6i = n1vNRFSd2.rjljd6i()) == 1 || iRjljd6i == 2 || iRjljd6i == 8 || iRjljd6i == 9 || iRjljd6i == 7)) {
                                return fe6rs.N1vNRFSd.aXYSYCVY(i12, 7, n1vNRFSd2.eLbhX59K(), n1vNRFSd2.eszJ2B0a(), n1vNRFSd2.zPJpxWz(), n1vNRFSd2.osx7Pl0E(), n1vNRFSd2.ivfTYNl());
                            }
                            throw new fe6rs.MY3jR(-3);
                        }
                    });
                }
            });
            if (n1vNRFSdRtsRj != null) {
                bsO5Vo(n1vNRFSdRtsRj);
            }
            return a4dh7ol.Lx1jI.osx7Pl0E(null);
        } catch (ZQB7k e10) {
            return a4dh7ol.Lx1jI.ivfTYNl(e10.zzb(fe6rs.MY3jR.class));
        }
    }
}
