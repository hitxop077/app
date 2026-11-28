package cy07bgep;

import android.content.Context;
import android.util.Log;
import dc9j3m2.HicDZW;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class LNd998w {
    public final RFQ3AA8.AAnYcst aXYSYCVY;
    public final RFQ3AA8.MY3jR eLbhX59K;
    public final Set eszJ2B0a;
    public boolean ivfTYNl;
    public boolean zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public class AAnYcst implements FilenameFilter {
        public final /* synthetic */ String eszJ2B0a;

        public AAnYcst(String str) {
            this.eszJ2B0a = str;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.startsWith(this.eszJ2B0a);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public class MY3jR implements Runnable {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ Context njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public MY3jR(Context context, String str, String str2, RFQ3AA8.InterfaceC1308RFQ3AA8 interfaceC1308RFQ3AA8) {
            this.njNibPNp = context;
            this.vo5p9AUA = str;
            this.gmzPK = str2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:?, code lost:
        
            throw null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:?, code lost:
        
            throw null;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() throws java.lang.Throwable {
            /*
                r5 = this;
                r0 = 0
                cy07bgep.LNd998w r1 = cy07bgep.LNd998w.this     // Catch: cy07bgep.AAnYcst -> Ld java.lang.UnsatisfiedLinkError -> Le
                android.content.Context r2 = r5.njNibPNp     // Catch: cy07bgep.AAnYcst -> Ld java.lang.UnsatisfiedLinkError -> Le
                java.lang.String r3 = r5.vo5p9AUA     // Catch: cy07bgep.AAnYcst -> Ld java.lang.UnsatisfiedLinkError -> Le
                java.lang.String r4 = r5.gmzPK     // Catch: cy07bgep.AAnYcst -> Ld java.lang.UnsatisfiedLinkError -> Le
                cy07bgep.LNd998w.eszJ2B0a(r1, r2, r3, r4)     // Catch: cy07bgep.AAnYcst -> Ld java.lang.UnsatisfiedLinkError -> Le
                throw r0
            Ld:
                throw r0
            Le:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: cy07bgep.LNd998w.MY3jR.run():void");
        }
    }

    public LNd998w() {
        this(new N1vNRFSd(), new cy07bgep.MY3jR());
    }

    public void aXYSYCVY(Context context, String str, String str2) {
        File fileELbhX59K = eLbhX59K(context);
        File fileZDWsfFRp = zDWsfFRp(context, str, str2);
        File[] fileArrListFiles = fileELbhX59K.listFiles(new AAnYcst(this.aXYSYCVY.ivfTYNl(str)));
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (this.zDWsfFRp || !file.getAbsolutePath().equals(fileZDWsfFRp.getAbsolutePath())) {
                file.delete();
            }
        }
    }

    public final void dUI84(Context context, String str, String str2) throws Throwable {
        LNd998w lNd998w;
        Context context2;
        HicDZW hicDZW;
        if (this.eszJ2B0a.contains(str) && !this.zDWsfFRp) {
            rjljd6i("%s already loaded previously!", str);
            return;
        }
        try {
            this.aXYSYCVY.zDWsfFRp(str);
            this.eszJ2B0a.add(str);
            rjljd6i("%s (%s) was loaded normally!", str, str2);
        } catch (UnsatisfiedLinkError e10) {
            rjljd6i("Loading the library normally failed: %s", Log.getStackTraceString(e10));
            rjljd6i("%s (%s) was not loaded normally, re-linking...", str, str2);
            File fileZDWsfFRp = zDWsfFRp(context, str, str2);
            if (!fileZDWsfFRp.exists() || this.zDWsfFRp) {
                if (this.zDWsfFRp) {
                    rjljd6i("Forcing a re-link of %s (%s)...", str, str2);
                }
                aXYSYCVY(context, str, str2);
                lNd998w = this;
                context2 = context;
                this.eLbhX59K.eszJ2B0a(context2, this.aXYSYCVY.aXYSYCVY(), this.aXYSYCVY.ivfTYNl(str), fileZDWsfFRp, lNd998w);
            } else {
                lNd998w = this;
                context2 = context;
            }
            try {
                if (lNd998w.ivfTYNl) {
                    try {
                        hicDZW = new HicDZW(fileZDWsfFRp);
                        try {
                            List listOsx7Pl0E = hicDZW.osx7Pl0E();
                            hicDZW.close();
                            Iterator it2 = listOsx7Pl0E.iterator();
                            while (it2.hasNext()) {
                                ivfTYNl(context2, lNd998w.aXYSYCVY.eszJ2B0a((String) it2.next()));
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            Throwable th3 = th;
                            if (hicDZW == null) {
                                throw th3;
                            }
                            hicDZW.close();
                            throw th3;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        hicDZW = null;
                    }
                }
            } catch (IOException unused) {
            }
            lNd998w.aXYSYCVY.eLbhX59K(fileZDWsfFRp.getAbsolutePath());
            lNd998w.eszJ2B0a.add(str);
            rjljd6i("%s (%s) was re-linked!", str, str2);
        }
    }

    public File eLbhX59K(Context context) {
        return context.getDir("lib", 0);
    }

    public void ivfTYNl(Context context, String str) {
        osx7Pl0E(context, str, null, null);
    }

    public void osx7Pl0E(Context context, String str, String str2, RFQ3AA8.InterfaceC1308RFQ3AA8 interfaceC1308RFQ3AA8) {
        if (context == null) {
            throw new IllegalArgumentException("Given context is null");
        }
        if (XbU7b.eszJ2B0a(str)) {
            throw new IllegalArgumentException("Given library is either null or empty");
        }
        rjljd6i("Beginning load of %s...", str);
        if (interfaceC1308RFQ3AA8 == null) {
            dUI84(context, str, str2);
        } else {
            new Thread(new MY3jR(context, str, str2, interfaceC1308RFQ3AA8)).start();
        }
    }

    public void rjljd6i(String str, Object... objArr) {
        oZ7qYn(String.format(Locale.US, str, objArr));
    }

    public File zDWsfFRp(Context context, String str, String str2) {
        String strIvfTYNl = this.aXYSYCVY.ivfTYNl(str);
        if (XbU7b.eszJ2B0a(str2)) {
            return new File(eLbhX59K(context), strIvfTYNl);
        }
        return new File(eLbhX59K(context), strIvfTYNl + "." + str2);
    }

    public LNd998w zPJpxWz() {
        this.ivfTYNl = true;
        return this;
    }

    public LNd998w(RFQ3AA8.AAnYcst aAnYcst, RFQ3AA8.MY3jR mY3jR) {
        this.eszJ2B0a = new HashSet();
        if (aAnYcst == null) {
            throw new IllegalArgumentException("Cannot pass null library loader");
        }
        if (mY3jR == null) {
            throw new IllegalArgumentException("Cannot pass null library installer");
        }
        this.aXYSYCVY = aAnYcst;
        this.eLbhX59K = mY3jR;
    }

    public void oZ7qYn(String str) {
    }
}
