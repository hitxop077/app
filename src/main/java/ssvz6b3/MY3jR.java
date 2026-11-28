package ssvz6b3;

import android.content.Context;
import android.content.pm.PackageManager;
import androidx.camera.view.H8UuVVi;
import arfdww15.Ctz0A;
import arfdww15.Qq2TyU2J;
import fe6rs.AL02fFI;
import fe6rs.ECK8f;
import fe6rs.EY5bX;
import fe6rs.TPlO3;
import fe6rs.VX4rr;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR {
    public static final AtomicReference ivfTYNl = new AtomicReference(null);
    public final EY5bX aXYSYCVY;
    public final Set eLbhX59K = new HashSet();
    public final XbU7b eszJ2B0a;
    public final AAnYcst zDWsfFRp;

    public MY3jR(Context context) {
        try {
            XbU7b xbU7b = new XbU7b(context);
            this.eszJ2B0a = xbU7b;
            this.zDWsfFRp = new AAnYcst(xbU7b);
            this.aXYSYCVY = new EY5bX(context);
        } catch (PackageManager.NameNotFoundException e10) {
            throw new Qq2TyU2J("Failed to initialize FileStorage", e10);
        }
    }

    public static boolean aXYSYCVY(Context context) {
        if (q1ORKN()) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) ivfTYNl.get();
        if (mY3jR != null) {
            return mY3jR.zDWsfFRp.aXYSYCVY(context, mY3jR.oZ7qYn());
        }
        if (context.getApplicationContext() != null) {
            eszJ2B0a(context.getApplicationContext());
        }
        return eszJ2B0a(context);
    }

    public static boolean dUI84() {
        return ivfTYNl.get() != null;
    }

    public static boolean eszJ2B0a(Context context) {
        return qLLw0g(context, false);
    }

    public static boolean osx7Pl0E(Context context) {
        return qLLw0g(context, true);
    }

    public static boolean q1ORKN() {
        return false;
    }

    public static boolean qLLw0g(Context context, boolean z10) {
        boolean z11;
        final Context context2;
        if (q1ORKN()) {
            return false;
        }
        AtomicReference atomicReference = ivfTYNl;
        MY3jR mY3jR = new MY3jR(context);
        while (true) {
            if (H8UuVVi.eszJ2B0a(atomicReference, null, mY3jR)) {
                z11 = true;
                break;
            }
            if (atomicReference.get() != null) {
                z11 = false;
                break;
            }
        }
        MY3jR mY3jR2 = (MY3jR) ivfTYNl.get();
        if (z11) {
            context2 = context;
            ECK8f.INSTANCE.zzb(new arfdww15.Bv3FS(context2, N1vNRFSd.eszJ2B0a(), new arfdww15.SFMiYa(context, mY3jR2.eszJ2B0a, new arfdww15.HicDZW()), mY3jR2.eszJ2B0a, new AXWzg4r()));
            AL02fFI.aXYSYCVY(new Gyx10a(mY3jR2));
            N1vNRFSd.eszJ2B0a().execute(new Runnable() { // from class: ssvz6b3.VI3TfJlk
                @Override // java.lang.Runnable
                public final void run() {
                    Context context3 = context2;
                    AtomicReference atomicReference2 = MY3jR.ivfTYNl;
                    try {
                        TPlO3.dUI84(context3).eLbhX59K(true);
                    } catch (SecurityException unused) {
                    }
                }
            });
        } else {
            context2 = context;
        }
        try {
            mY3jR2.zPJpxWz(context2, z10);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final Set oZ7qYn() {
        HashSet hashSet;
        synchronized (this.eLbhX59K) {
            hashSet = new HashSet(this.eLbhX59K);
        }
        return hashSet;
    }

    public final void rjljd6i(Set set) throws IOException {
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            XbU7b.q1ORKN(this.eszJ2B0a.dUI84((String) it2.next()));
        }
        this.aXYSYCVY.aXYSYCVY();
    }

    public final synchronized void zPJpxWz(Context context, boolean z10) {
        ZipFile zipFile;
        try {
            if (z10) {
                this.eszJ2B0a.qLLw0g();
            } else {
                N1vNRFSd.eszJ2B0a().execute(new NUIvmoc(this));
            }
            String packageName = context.getPackageName();
            try {
                String[] strArr = context.getPackageManager().getPackageInfo(packageName, 0).splitNames;
                List<String> arrayList = strArr == null ? new ArrayList() : Arrays.asList(strArr);
                Set<JmXmcSi> setZPJpxWz = this.eszJ2B0a.zPJpxWz();
                Set setEszJ2B0a = this.aXYSYCVY.eszJ2B0a();
                HashSet hashSet = new HashSet();
                Iterator it2 = setZPJpxWz.iterator();
                while (it2.hasNext()) {
                    String strAXYSYCVY = ((JmXmcSi) it2.next()).aXYSYCVY();
                    if (arrayList.contains(strAXYSYCVY) || setEszJ2B0a.contains(VX4rr.aXYSYCVY(strAXYSYCVY))) {
                        hashSet.add(strAXYSYCVY);
                        it2.remove();
                    }
                }
                if (z10) {
                    rjljd6i(hashSet);
                } else if (!hashSet.isEmpty()) {
                    N1vNRFSd.eszJ2B0a().execute(new O5Z56VT6(this, hashSet));
                }
                HashSet hashSet2 = new HashSet();
                Iterator it3 = setZPJpxWz.iterator();
                while (it3.hasNext()) {
                    String strAXYSYCVY2 = ((JmXmcSi) it3.next()).aXYSYCVY();
                    if (!VX4rr.ivfTYNl(strAXYSYCVY2)) {
                        hashSet2.add(strAXYSYCVY2);
                    }
                }
                for (String str : arrayList) {
                    if (!VX4rr.ivfTYNl(str)) {
                        hashSet2.add(str);
                    }
                }
                HashSet<JmXmcSi> hashSet3 = new HashSet(setZPJpxWz.size());
                for (JmXmcSi jmXmcSi : setZPJpxWz) {
                    String strAXYSYCVY3 = jmXmcSi.aXYSYCVY();
                    Ctz0A ctz0A = VX4rr.eLbhX59K;
                    if (strAXYSYCVY3.startsWith("config.") || hashSet2.contains(VX4rr.aXYSYCVY(jmXmcSi.aXYSYCVY()))) {
                        hashSet3.add(jmXmcSi);
                    }
                }
                U080F u080f = new U080F(this.eszJ2B0a);
                arfdww15.U080F u080fEszJ2B0a = arfdww15.VI3TfJlk.eszJ2B0a();
                ClassLoader classLoader = context.getClassLoader();
                if (z10) {
                    u080fEszJ2B0a.eszJ2B0a(classLoader, u080f.eLbhX59K());
                } else {
                    Iterator it4 = hashSet3.iterator();
                    while (it4.hasNext()) {
                        Set setAXYSYCVY = u080f.aXYSYCVY((JmXmcSi) it4.next());
                        if (setAXYSYCVY == null) {
                            it4.remove();
                        } else {
                            u080fEszJ2B0a.eszJ2B0a(classLoader, setAXYSYCVY);
                        }
                    }
                }
                HashSet hashSet4 = new HashSet();
                for (JmXmcSi jmXmcSi2 : hashSet3) {
                    try {
                        zipFile = new ZipFile(jmXmcSi2.eszJ2B0a());
                        try {
                            ZipEntry entry = zipFile.getEntry("classes.dex");
                            zipFile.close();
                            if (entry == null || u080fEszJ2B0a.aXYSYCVY(classLoader, this.eszJ2B0a.eszJ2B0a(jmXmcSi2.aXYSYCVY()), jmXmcSi2.eszJ2B0a(), z10)) {
                                hashSet4.add(jmXmcSi2.eszJ2B0a());
                            } else {
                                "split was not installed ".concat(jmXmcSi2.eszJ2B0a().toString());
                            }
                        } catch (IOException e10) {
                            e = e10;
                            if (zipFile != null) {
                                try {
                                    zipFile.close();
                                } catch (IOException e11) {
                                    try {
                                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(e, e11);
                                    } catch (Exception unused) {
                                    }
                                }
                            }
                            throw e;
                        }
                    } catch (IOException e12) {
                        e = e12;
                        zipFile = null;
                    }
                }
                this.zDWsfFRp.eszJ2B0a(context, hashSet4);
                HashSet hashSet5 = new HashSet();
                for (JmXmcSi jmXmcSi3 : hashSet3) {
                    if (hashSet4.contains(jmXmcSi3.eszJ2B0a())) {
                        jmXmcSi3.aXYSYCVY();
                        hashSet5.add(jmXmcSi3.aXYSYCVY());
                    } else {
                        jmXmcSi3.aXYSYCVY();
                    }
                }
                synchronized (this.eLbhX59K) {
                    this.eLbhX59K.addAll(hashSet5);
                }
            } catch (PackageManager.NameNotFoundException e13) {
                throw new IOException(String.format("Cannot load data for application '%s'", packageName), e13);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
