package sctyryv;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import androidx.collection.H8UuVVi;
import androidx.collection.ZQB7k;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import xg1i86h.Jg4Z0Io9;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class XbU7b {
    public static final H8UuVVi eszJ2B0a = new H8UuVVi(16);
    public static final ExecutorService aXYSYCVY = GU39Hcg.eszJ2B0a("fonts-androidx", 10, ModuleDescriptor.MODULE_VERSION);
    public static final Object eLbhX59K = new Object();
    public static final ZQB7k zDWsfFRp = new ZQB7k();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements wodoxfe.MY3jR {
        public final /* synthetic */ sctyryv.MY3jR eszJ2B0a;

        public AAnYcst(sctyryv.MY3jR mY3jR) {
            this.eszJ2B0a = mY3jR;
        }

        @Override // wodoxfe.MY3jR
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void accept(N1vNRFSd n1vNRFSd) {
            if (n1vNRFSd == null) {
                n1vNRFSd = new N1vNRFSd(-3);
            }
            this.eszJ2B0a.aXYSYCVY(n1vNRFSd);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements wodoxfe.MY3jR {
        public final /* synthetic */ String eszJ2B0a;

        public LNd998w(String str) {
            this.eszJ2B0a = str;
        }

        @Override // wodoxfe.MY3jR
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void accept(N1vNRFSd n1vNRFSd) {
            synchronized (XbU7b.eLbhX59K) {
                try {
                    ZQB7k zQB7k = XbU7b.zDWsfFRp;
                    ArrayList arrayList = (ArrayList) zQB7k.get(this.eszJ2B0a);
                    if (arrayList == null) {
                        return;
                    }
                    zQB7k.remove(this.eszJ2B0a);
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        ((wodoxfe.MY3jR) arrayList.get(i10)).accept(n1vNRFSd);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Callable {
        public final /* synthetic */ sctyryv.N1vNRFSd gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ Context vo5p9AUA;
        public final /* synthetic */ int zYD7SXW6;

        public MY3jR(String str, Context context, sctyryv.N1vNRFSd n1vNRFSd, int i10) {
            this.njNibPNp = str;
            this.vo5p9AUA = context;
            this.gmzPK = n1vNRFSd;
            this.zYD7SXW6 = i10;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public N1vNRFSd call() {
            return XbU7b.eLbhX59K(this.njNibPNp, this.vo5p9AUA, vtiwnr1.W7Cnq5.eszJ2B0a(new Object[]{this.gmzPK}), this.zYD7SXW6);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements Callable {
        public final /* synthetic */ List gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ Context vo5p9AUA;
        public final /* synthetic */ int zYD7SXW6;

        public RFQ3AA8(String str, Context context, List list, int i10) {
            this.njNibPNp = str;
            this.vo5p9AUA = context;
            this.gmzPK = list;
            this.zYD7SXW6 = i10;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public N1vNRFSd call() {
            try {
                return XbU7b.eLbhX59K(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6);
            } catch (Throwable unused) {
                return new N1vNRFSd(-3);
            }
        }
    }

    public static int aXYSYCVY(W7Cnq5.MY3jR mY3jR) {
        int i10 = 1;
        if (mY3jR.ivfTYNl() != 0) {
            return mY3jR.ivfTYNl() != 1 ? -3 : -2;
        }
        W7Cnq5.AAnYcst[] aAnYcstArrELbhX59K = mY3jR.eLbhX59K();
        if (aAnYcstArrELbhX59K != null && aAnYcstArrELbhX59K.length != 0) {
            i10 = 0;
            for (W7Cnq5.AAnYcst aAnYcst : aAnYcstArrELbhX59K) {
                int iAXYSYCVY = aAnYcst.aXYSYCVY();
                if (iAXYSYCVY != 0) {
                    if (iAXYSYCVY < 0) {
                        return -3;
                    }
                    return iAXYSYCVY;
                }
            }
        }
        return i10;
    }

    public static N1vNRFSd eLbhX59K(String str, Context context, List list, int i10) {
        zsspz4.MY3jR.eLbhX59K("getFontSync");
        try {
            H8UuVVi h8UuVVi = eszJ2B0a;
            Typeface typeface = (Typeface) h8UuVVi.zDWsfFRp(str);
            if (typeface != null) {
                N1vNRFSd n1vNRFSd = new N1vNRFSd(typeface);
                zsspz4.MY3jR.osx7Pl0E();
                return n1vNRFSd;
            }
            try {
                W7Cnq5.MY3jR mY3jRIvfTYNl = sctyryv.LNd998w.ivfTYNl(context, list, null);
                int iAXYSYCVY = aXYSYCVY(mY3jRIvfTYNl);
                if (iAXYSYCVY != 0) {
                    N1vNRFSd n1vNRFSd2 = new N1vNRFSd(iAXYSYCVY);
                    zsspz4.MY3jR.osx7Pl0E();
                    return n1vNRFSd2;
                }
                Typeface typefaceAXYSYCVY = (!mY3jRIvfTYNl.osx7Pl0E() || Build.VERSION.SDK_INT < 29) ? Jg4Z0Io9.aXYSYCVY(context, null, mY3jRIvfTYNl.eLbhX59K(), i10) : Jg4Z0Io9.eLbhX59K(context, null, mY3jRIvfTYNl.zDWsfFRp(), i10);
                if (typefaceAXYSYCVY == null) {
                    N1vNRFSd n1vNRFSd3 = new N1vNRFSd(-3);
                    zsspz4.MY3jR.osx7Pl0E();
                    return n1vNRFSd3;
                }
                h8UuVVi.osx7Pl0E(str, typefaceAXYSYCVY);
                N1vNRFSd n1vNRFSd4 = new N1vNRFSd(typefaceAXYSYCVY);
                zsspz4.MY3jR.osx7Pl0E();
                return n1vNRFSd4;
            } catch (PackageManager.NameNotFoundException unused) {
                N1vNRFSd n1vNRFSd5 = new N1vNRFSd(-1);
                zsspz4.MY3jR.osx7Pl0E();
                return n1vNRFSd5;
            }
        } catch (Throwable th2) {
            zsspz4.MY3jR.osx7Pl0E();
            throw th2;
        }
    }

    public static String eszJ2B0a(List list, int i10) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < list.size(); i11++) {
            sb2.append(((sctyryv.N1vNRFSd) list.get(i11)).zDWsfFRp());
            sb2.append(Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER);
            sb2.append(i10);
            if (i11 < list.size() - 1) {
                sb2.append(";");
            }
        }
        return sb2.toString();
    }

    public static Typeface ivfTYNl(Context context, sctyryv.N1vNRFSd n1vNRFSd, sctyryv.MY3jR mY3jR, int i10, int i11) {
        String strEszJ2B0a = eszJ2B0a(vtiwnr1.W7Cnq5.eszJ2B0a(new Object[]{n1vNRFSd}), i10);
        Typeface typeface = (Typeface) eszJ2B0a.zDWsfFRp(strEszJ2B0a);
        if (typeface != null) {
            mY3jR.aXYSYCVY(new N1vNRFSd(typeface));
            return typeface;
        }
        if (i11 == -1) {
            N1vNRFSd n1vNRFSdELbhX59K = eLbhX59K(strEszJ2B0a, context, vtiwnr1.W7Cnq5.eszJ2B0a(new Object[]{n1vNRFSd}), i10);
            mY3jR.aXYSYCVY(n1vNRFSdELbhX59K);
            return n1vNRFSdELbhX59K.eszJ2B0a;
        }
        try {
            N1vNRFSd n1vNRFSd2 = (N1vNRFSd) GU39Hcg.zDWsfFRp(aXYSYCVY, new MY3jR(strEszJ2B0a, context, n1vNRFSd, i10), i11);
            mY3jR.aXYSYCVY(n1vNRFSd2);
            return n1vNRFSd2.eszJ2B0a;
        } catch (InterruptedException unused) {
            mY3jR.aXYSYCVY(new N1vNRFSd(-3));
            return null;
        }
    }

    public static Typeface zDWsfFRp(Context context, List list, int i10, Executor executor, sctyryv.MY3jR mY3jR) {
        String strEszJ2B0a = eszJ2B0a(list, i10);
        Typeface typeface = (Typeface) eszJ2B0a.zDWsfFRp(strEszJ2B0a);
        if (typeface != null) {
            mY3jR.aXYSYCVY(new N1vNRFSd(typeface));
            return typeface;
        }
        AAnYcst aAnYcst = new AAnYcst(mY3jR);
        synchronized (eLbhX59K) {
            try {
                ZQB7k zQB7k = zDWsfFRp;
                ArrayList arrayList = (ArrayList) zQB7k.get(strEszJ2B0a);
                if (arrayList != null) {
                    arrayList.add(aAnYcst);
                    return null;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(aAnYcst);
                zQB7k.put(strEszJ2B0a, arrayList2);
                RFQ3AA8 rfq3aa8 = new RFQ3AA8(strEszJ2B0a, context, list, i10);
                if (executor == null) {
                    executor = aXYSYCVY;
                }
                GU39Hcg.eLbhX59K(executor, rfq3aa8, new LNd998w(strEszJ2B0a));
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd {
        public final int aXYSYCVY;
        public final Typeface eszJ2B0a;

        public N1vNRFSd(int i10) {
            this.eszJ2B0a = null;
            this.aXYSYCVY = i10;
        }

        public boolean eszJ2B0a() {
            return this.aXYSYCVY == 0;
        }

        public N1vNRFSd(Typeface typeface) {
            this.eszJ2B0a = typeface;
            this.aXYSYCVY = 0;
        }
    }
}
