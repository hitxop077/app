package eaebvt;

import android.content.Context;
import android.util.Pair;
import com.airbnb.lottie.AXWzg4r;
import com.airbnb.lottie.HicDZW;
import com.airbnb.lottie.Kuh1mAB7;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipInputStream;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class GU39Hcg {
    public final XbU7b aXYSYCVY;
    public final W7Cnq5 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[RFQ3AA8.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[RFQ3AA8.ZIP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[RFQ3AA8.GZIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public GU39Hcg(W7Cnq5 w7Cnq5, XbU7b xbU7b) {
        this.eszJ2B0a = w7Cnq5;
        this.aXYSYCVY = xbU7b;
    }

    public final Kuh1mAB7 aXYSYCVY(Context context, String str, String str2) {
        j05nfv3.XbU7b.eszJ2B0a("Fetching " + str);
        Closeable closeable = null;
        try {
            try {
                LNd998w lNd998wEszJ2B0a = this.aXYSYCVY.eszJ2B0a(str);
                if (!lNd998wEszJ2B0a.isSuccessful()) {
                    Kuh1mAB7 kuh1mAB7 = new Kuh1mAB7((Throwable) new IllegalArgumentException(lNd998wEszJ2B0a.rxiMtKDl()));
                    try {
                        lNd998wEszJ2B0a.close();
                        return kuh1mAB7;
                    } catch (IOException e10) {
                        j05nfv3.XbU7b.zDWsfFRp("LottieFetchResult close failed ", e10);
                        return kuh1mAB7;
                    }
                }
                Kuh1mAB7 kuh1mAB7IvfTYNl = ivfTYNl(context, str, lNd998wEszJ2B0a.bbHLTg0(), lNd998wEszJ2B0a.hk3cm(), str2);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Completed fetch from network. Success: ");
                sb2.append(kuh1mAB7IvfTYNl.aXYSYCVY() != null);
                j05nfv3.XbU7b.eszJ2B0a(sb2.toString());
                try {
                    lNd998wEszJ2B0a.close();
                    return kuh1mAB7IvfTYNl;
                } catch (IOException e11) {
                    j05nfv3.XbU7b.zDWsfFRp("LottieFetchResult close failed ", e11);
                    return kuh1mAB7IvfTYNl;
                }
            } catch (Exception e12) {
                Kuh1mAB7 kuh1mAB8 = new Kuh1mAB7((Throwable) e12);
                if (0 != 0) {
                    try {
                        closeable.close();
                    } catch (IOException e13) {
                        j05nfv3.XbU7b.zDWsfFRp("LottieFetchResult close failed ", e13);
                    }
                }
                return kuh1mAB8;
            }
        } catch (Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            try {
                closeable.close();
                throw th2;
            } catch (IOException e14) {
                j05nfv3.XbU7b.zDWsfFRp("LottieFetchResult close failed ", e14);
                throw th2;
            }
        }
    }

    public final Kuh1mAB7 dUI84(Context context, String str, InputStream inputStream, String str2) {
        W7Cnq5 w7Cnq5;
        return (str2 == null || (w7Cnq5 = this.eszJ2B0a) == null) ? AXWzg4r.f4bPf(context, new ZipInputStream(inputStream), null) : AXWzg4r.f4bPf(context, new ZipInputStream(new FileInputStream(w7Cnq5.oZ7qYn(str, inputStream, RFQ3AA8.ZIP))), str);
    }

    public Kuh1mAB7 eLbhX59K(Context context, String str, String str2) {
        HicDZW hicDZWEszJ2B0a = eszJ2B0a(context, str, str2);
        if (hicDZWEszJ2B0a != null) {
            return new Kuh1mAB7(hicDZWEszJ2B0a);
        }
        j05nfv3.XbU7b.eszJ2B0a("Animation for " + str + " not found in cache. Fetching from network.");
        return aXYSYCVY(context, str, str2);
    }

    public final HicDZW eszJ2B0a(Context context, String str, String str2) {
        W7Cnq5 w7Cnq5;
        Pair pairAXYSYCVY;
        Kuh1mAB7 kuh1mAB7F4bPf;
        if (str2 == null || (w7Cnq5 = this.eszJ2B0a) == null || (pairAXYSYCVY = w7Cnq5.aXYSYCVY(str)) == null) {
            return null;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) pairAXYSYCVY.first;
        InputStream inputStream = (InputStream) pairAXYSYCVY.second;
        int i10 = MY3jR.eszJ2B0a[rfq3aa8.ordinal()];
        if (i10 == 1) {
            kuh1mAB7F4bPf = AXWzg4r.f4bPf(context, new ZipInputStream(inputStream), str2);
        } else if (i10 != 2) {
            kuh1mAB7F4bPf = AXWzg4r.rtsRj(inputStream, str2);
        } else {
            try {
                kuh1mAB7F4bPf = AXWzg4r.rtsRj(new GZIPInputStream(inputStream), str2);
            } catch (IOException e10) {
                kuh1mAB7F4bPf = new Kuh1mAB7((Throwable) e10);
            }
        }
        if (kuh1mAB7F4bPf.aXYSYCVY() != null) {
            return (HicDZW) kuh1mAB7F4bPf.aXYSYCVY();
        }
        return null;
    }

    public final Kuh1mAB7 ivfTYNl(Context context, String str, InputStream inputStream, String str2, String str3) {
        Kuh1mAB7 kuh1mAB7DUI84;
        RFQ3AA8 rfq3aa8;
        W7Cnq5 w7Cnq5;
        if (str2 == null) {
            str2 = "application/json";
        }
        if (str2.contains("application/zip") || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
            j05nfv3.XbU7b.eszJ2B0a("Handling zip response.");
            RFQ3AA8 rfq3aa9 = RFQ3AA8.ZIP;
            kuh1mAB7DUI84 = dUI84(context, str, inputStream, str3);
            rfq3aa8 = rfq3aa9;
        } else if (str2.contains("application/gzip") || str2.contains("application/x-gzip") || str.split("\\?")[0].endsWith(".tgs")) {
            j05nfv3.XbU7b.eszJ2B0a("Handling gzip response.");
            rfq3aa8 = RFQ3AA8.GZIP;
            kuh1mAB7DUI84 = zDWsfFRp(str, inputStream, str3);
        } else {
            j05nfv3.XbU7b.eszJ2B0a("Received json response.");
            rfq3aa8 = RFQ3AA8.JSON;
            kuh1mAB7DUI84 = osx7Pl0E(str, inputStream, str3);
        }
        if (str3 != null && kuh1mAB7DUI84.aXYSYCVY() != null && (w7Cnq5 = this.eszJ2B0a) != null) {
            w7Cnq5.dUI84(str, rfq3aa8);
        }
        return kuh1mAB7DUI84;
    }

    public final Kuh1mAB7 osx7Pl0E(String str, InputStream inputStream, String str2) {
        W7Cnq5 w7Cnq5;
        return (str2 == null || (w7Cnq5 = this.eszJ2B0a) == null) ? AXWzg4r.rtsRj(inputStream, null) : AXWzg4r.rtsRj(new FileInputStream(w7Cnq5.oZ7qYn(str, inputStream, RFQ3AA8.JSON).getAbsolutePath()), str);
    }

    public final Kuh1mAB7 zDWsfFRp(String str, InputStream inputStream, String str2) {
        W7Cnq5 w7Cnq5;
        return (str2 == null || (w7Cnq5 = this.eszJ2B0a) == null) ? AXWzg4r.rtsRj(new GZIPInputStream(inputStream), null) : AXWzg4r.rtsRj(new GZIPInputStream(new FileInputStream(w7Cnq5.oZ7qYn(str, inputStream, RFQ3AA8.GZIP))), str);
    }
}
