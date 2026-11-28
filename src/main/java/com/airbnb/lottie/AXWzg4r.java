package com.airbnb.lottie;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import easypay.manager.Constants;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRAppUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AXWzg4r {
    public static final Map eszJ2B0a = new HashMap();
    public static final Set aXYSYCVY = new HashSet();
    public static final byte[] eLbhX59K = {80, 75, 3, 4};
    public static final byte[] zDWsfFRp = {31, -117, 8};

    /* JADX WARN: Code duplicated, block: B:72:0x014b A[Catch: IOException -> 0x02ae, TryCatch #4 {IOException -> 0x02ae, blocks: (B:7:0x0019, B:9:0x001f, B:12:0x0028, B:14:0x0034, B:75:0x017b, B:15:0x0039, B:17:0x0045, B:18:0x004a, B:20:0x0056, B:21:0x006f, B:24:0x0079, B:26:0x0081, B:28:0x0089, B:31:0x0093, B:33:0x009b, B:36:0x00a4, B:37:0x00a9, B:39:0x00bb, B:41:0x00dc, B:70:0x0141, B:72:0x014b, B:73:0x0168, B:69:0x0120, B:74:0x016c, B:5:0x000f, B:42:0x00e5, B:53:0x0106, B:68:0x011f, B:67:0x011c, B:64:0x0117, B:43:0x00ea, B:52:0x0103, B:63:0x0116, B:62:0x0113), top: B:129:0x000f, inners: #1 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:72:0x014b, please report this as an issue */
    public static Kuh1mAB7 aNB31q(Context context, ZipInputStream zipInputStream, String str) {
        HicDZW hicDZWAXYSYCVY;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        if (str == null) {
            hicDZWAXYSYCVY = null;
        } else {
            try {
                hicDZWAXYSYCVY = h7sblt.W7Cnq5.eLbhX59K().aXYSYCVY(str);
            } catch (IOException e10) {
                return new Kuh1mAB7((Throwable) e10);
            }
        }
        if (hicDZWAXYSYCVY != null) {
            return new Kuh1mAB7(hicDZWAXYSYCVY);
        }
        ZipEntry nextEntry = zipInputStream.getNextEntry();
        HicDZW hicDZW = null;
        while (nextEntry != null) {
            String name = nextEntry.getName();
            if (name.contains("__MACOSX")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().contains(".json")) {
                hicDZW = (HicDZW) sMxPLer(vl88n6.RFQ3AA8.yxejkub(p090cr.ZKBAd.eLbhX59K(p090cr.ZKBAd.zPJpxWz(zipInputStream))), null, false).aXYSYCVY();
            } else if (name.contains(".png") || name.contains(CJRAppUtility.IMAGE_FORMAT_WEBP) || name.contains(".jpg") || name.contains(".jpeg")) {
                String[] strArrSplit = name.split("/");
                map.put(strArrSplit[strArrSplit.length - 1], BitmapFactory.decodeStream(zipInputStream));
            } else if (name.contains(".ttf") || name.contains(".otf")) {
                String[] strArrSplit2 = name.split("/");
                String str2 = strArrSplit2[strArrSplit2.length - 1];
                String str3 = str2.split("\\.")[0];
                if (context == null) {
                    return new Kuh1mAB7((Throwable) new IllegalStateException("Unable to extract font " + str3 + " please pass a non-null Context parameter"));
                }
                File file = new File(context.getCacheDir(), str2);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                        try {
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i10 = zipInputStream.read(bArr);
                                if (i10 == -1) {
                                    break;
                                }
                                fileOutputStream2.write(bArr, 0, i10);
                            }
                            fileOutputStream2.flush();
                            fileOutputStream2.close();
                            fileOutputStream.close();
                        } catch (Throwable th2) {
                            try {
                                fileOutputStream2.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    } catch (Throwable th4) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                        }
                        throw th4;
                    }
                } catch (Throwable th6) {
                    j05nfv3.XbU7b.zDWsfFRp("Unable to save font " + str3 + " to the temporary file: " + str2 + ". ", th6);
                    Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                    if (!file.delete()) {
                        j05nfv3.XbU7b.eLbhX59K("Failed to delete temp font file " + file.getAbsolutePath() + ".");
                    }
                    map2.put(str3, typefaceCreateFromFile);
                    nextEntry = zipInputStream.getNextEntry();
                }
                Typeface typefaceCreateFromFile2 = Typeface.createFromFile(file);
                if (!file.delete()) {
                    j05nfv3.XbU7b.eLbhX59K("Failed to delete temp font file " + file.getAbsolutePath() + ".");
                }
                map2.put(str3, typefaceCreateFromFile2);
            } else {
                zipInputStream.closeEntry();
            }
            nextEntry = zipInputStream.getNextEntry();
        }
        if (hicDZW == null) {
            return new Kuh1mAB7((Throwable) new IllegalArgumentException("Unable to parse composition"));
        }
        for (Map.Entry entry : map.entrySet()) {
            QLaNltKD qLaNltKDUTIfLNK0 = uTIfLNK0(hicDZW, (String) entry.getKey());
            if (qLaNltKDUTIfLNK0 != null) {
                qLaNltKDUTIfLNK0.dUI84(j05nfv3.Bv3FS.uTIfLNK0((Bitmap) entry.getValue(), qLaNltKDUTIfLNK0.osx7Pl0E(), qLaNltKDUTIfLNK0.zDWsfFRp()));
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            boolean z10 = false;
            for (h7sblt.RFQ3AA8 rfq3aa8 : hicDZW.dUI84().values()) {
                if (rfq3aa8.eszJ2B0a().equals(entry2.getKey())) {
                    rfq3aa8.ivfTYNl((Typeface) entry2.getValue());
                    z10 = true;
                }
            }
            if (!z10) {
                j05nfv3.XbU7b.eLbhX59K("Parsed font for " + ((String) entry2.getKey()) + " however it was not found in the animation.");
            }
        }
        if (map.isEmpty()) {
            Iterator it2 = hicDZW.zPJpxWz().entrySet().iterator();
            while (it2.hasNext()) {
                QLaNltKD qLaNltKD = (QLaNltKD) ((Map.Entry) it2.next()).getValue();
                if (qLaNltKD == null) {
                    return null;
                }
                String strELbhX59K = qLaNltKD.eLbhX59K();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = true;
                options.inDensity = Constants.ACTION_NB_PREVIOUS_BTN_CLICKED;
                if (strELbhX59K.startsWith("data:") && strELbhX59K.indexOf("base64,") > 0) {
                    try {
                        byte[] bArrDecode = Base64.decode(strELbhX59K.substring(strELbhX59K.indexOf(44) + 1), 0);
                        qLaNltKD.dUI84(j05nfv3.Bv3FS.uTIfLNK0(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options), qLaNltKD.osx7Pl0E(), qLaNltKD.zDWsfFRp()));
                    } catch (IllegalArgumentException e11) {
                        j05nfv3.XbU7b.zDWsfFRp("data URL did not have correct base64 format.", e11);
                        return null;
                    }
                }
            }
        }
        if (str != null) {
            h7sblt.W7Cnq5.eLbhX59K().zDWsfFRp(str, hicDZW);
        }
        return new Kuh1mAB7(hicDZW);
    }

    public static /* synthetic */ Kuh1mAB7 aXYSYCVY(Context context, String str, String str2) {
        Kuh1mAB7 kuh1mAB7ELbhX59K = N1vNRFSd.zPJpxWz(context).eLbhX59K(context, str, str2);
        if (str2 != null && kuh1mAB7ELbhX59K.aXYSYCVY() != null) {
            h7sblt.W7Cnq5.eLbhX59K().zDWsfFRp(str2, (HicDZW) kuh1mAB7ELbhX59K.aXYSYCVY());
        }
        return kuh1mAB7ELbhX59K;
    }

    public static Kuh1mAB7 bsO5Vo(vl88n6.RFQ3AA8 rfq3aa8, String str, boolean z10) {
        return sMxPLer(rfq3aa8, str, z10);
    }

    public static Kuh1mAB7 c1pvtY(p090cr.Kuh1mAB7 kuh1mAB7, String str) {
        return eImdmIyv(kuh1mAB7, str, true);
    }

    public static ZTkvew3 ceTXybVl(final Context context, final ZipInputStream zipInputStream, final String str) {
        return qLLw0g(str, new Callable() { // from class: com.airbnb.lottie.SFMiYa
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return AXWzg4r.f4bPf(context, zipInputStream, str);
            }
        }, new Runnable() { // from class: com.airbnb.lottie.U080F
            @Override // java.lang.Runnable
            public final void run() {
                j05nfv3.Bv3FS.eLbhX59K(zipInputStream);
            }
        });
    }

    public static ZTkvew3 d3penA(ZipInputStream zipInputStream, String str) {
        return ceTXybVl(null, zipInputStream, str);
    }

    public static Kuh1mAB7 eImdmIyv(p090cr.Kuh1mAB7 kuh1mAB7, String str, boolean z10) {
        return sMxPLer(vl88n6.RFQ3AA8.yxejkub(p090cr.ZKBAd.eLbhX59K(kuh1mAB7)), str, z10);
    }

    public static /* synthetic */ void eLbhX59K(String str, AtomicBoolean atomicBoolean, HicDZW hicDZW) {
        Map map = eszJ2B0a;
        map.remove(str);
        atomicBoolean.set(true);
        if (map.size() == 0) {
            hOK23P5(true);
        }
    }

    public static Kuh1mAB7 eTQUrp(String str, String str2) {
        return c1pvtY(p090cr.ZKBAd.zPJpxWz(new ByteArrayInputStream(str.getBytes())), str2);
    }

    public static Kuh1mAB7 egsKh(Context context, String str, String str2) {
        HicDZW hicDZWAXYSYCVY = str2 == null ? null : h7sblt.W7Cnq5.eLbhX59K().aXYSYCVY(str2);
        if (hicDZWAXYSYCVY != null) {
            return new Kuh1mAB7(hicDZWAXYSYCVY);
        }
        Kuh1mAB7 kuh1mAB7ELbhX59K = N1vNRFSd.zPJpxWz(context).eLbhX59K(context, str, str2);
        if (str2 != null && kuh1mAB7ELbhX59K.aXYSYCVY() != null) {
            h7sblt.W7Cnq5.eLbhX59K().zDWsfFRp(str2, (HicDZW) kuh1mAB7ELbhX59K.aXYSYCVY());
        }
        return kuh1mAB7ELbhX59K;
    }

    public static /* synthetic */ Kuh1mAB7 eszJ2B0a(WeakReference weakReference, Context context, int i10, String str) {
        Context context2 = (Context) weakReference.get();
        if (context2 != null) {
            context = context2;
        }
        return gA0EO(context, i10, str);
    }

    public static Kuh1mAB7 f4bPf(Context context, ZipInputStream zipInputStream, String str) {
        return myMyVU(context, zipInputStream, str, true);
    }

    public static Boolean fIz14cTt(p090cr.W7Cnq5 w7Cnq5) {
        return rrOpSI(w7Cnq5, zDWsfFRp);
    }

    public static ZTkvew3 fk0tr(Context context, String str) {
        return z3luKc(context, str, "url_" + str);
    }

    public static Kuh1mAB7 gA0EO(Context context, int i10, String str) {
        HicDZW hicDZWAXYSYCVY = str == null ? null : h7sblt.W7Cnq5.eLbhX59K().aXYSYCVY(str);
        if (hicDZWAXYSYCVY != null) {
            return new Kuh1mAB7(hicDZWAXYSYCVY);
        }
        try {
            p090cr.W7Cnq5 w7Cnq5ELbhX59K = p090cr.ZKBAd.eLbhX59K(p090cr.ZKBAd.zPJpxWz(context.getResources().openRawResource(i10)));
            if (m7KrVcu(w7Cnq5ELbhX59K).booleanValue()) {
                return f4bPf(context, new ZipInputStream(w7Cnq5ELbhX59K.cSLNcU()), str);
            }
            if (!fIz14cTt(w7Cnq5ELbhX59K).booleanValue()) {
                return n84TFkA9(vl88n6.RFQ3AA8.yxejkub(w7Cnq5ELbhX59K), str);
            }
            try {
                return rtsRj(new GZIPInputStream(w7Cnq5ELbhX59K.cSLNcU()), str);
            } catch (IOException e10) {
                return new Kuh1mAB7((Throwable) e10);
            }
        } catch (Resources.NotFoundException e11) {
            return new Kuh1mAB7((Throwable) e11);
        }
    }

    public static void hOK23P5(boolean z10) {
        ArrayList arrayList = new ArrayList(aXYSYCVY);
        if (arrayList.size() <= 0) {
            return;
        }
        android.support.v4.media.MY3jR.eszJ2B0a(arrayList.get(0));
        throw null;
    }

    public static /* synthetic */ void ivfTYNl(String str, AtomicBoolean atomicBoolean, Throwable th2) {
        Map map = eszJ2B0a;
        map.remove(str);
        atomicBoolean.set(true);
        if (map.size() == 0) {
            hOK23P5(true);
        }
    }

    public static ZTkvew3 jAM6dcNA(final InputStream inputStream, final String str) {
        return qLLw0g(str, new Callable() { // from class: com.airbnb.lottie.Lx1jI
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return AXWzg4r.rtsRj(inputStream, str);
            }
        }, new Runnable() { // from class: com.airbnb.lottie.Bv3FS
            @Override // java.lang.Runnable
            public final void run() {
                j05nfv3.Bv3FS.eLbhX59K(inputStream);
            }
        });
    }

    public static Kuh1mAB7 jdF33N(Context context, int i10) {
        return gA0EO(context, i10, yiLiUsMh(context, i10));
    }

    public static Boolean m7KrVcu(p090cr.W7Cnq5 w7Cnq5) {
        return rrOpSI(w7Cnq5, eLbhX59K);
    }

    public static ZTkvew3 mK94T(final String str, final String str2) {
        return qLLw0g(str2, new Callable() { // from class: com.airbnb.lottie.O5Z56VT6
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return AXWzg4r.eTQUrp(str, str2);
            }
        }, null);
    }

    public static Kuh1mAB7 mTWLV(Context context, String str) {
        return rJCQt16(context, str, "asset_" + str);
    }

    public static Kuh1mAB7 myMyVU(Context context, ZipInputStream zipInputStream, String str, boolean z10) {
        try {
            return aNB31q(context, zipInputStream, str);
        } finally {
            if (z10) {
                j05nfv3.Bv3FS.eLbhX59K(zipInputStream);
            }
        }
    }

    public static Kuh1mAB7 n84TFkA9(vl88n6.RFQ3AA8 rfq3aa8, String str) {
        return bsO5Vo(rfq3aa8, str, true);
    }

    public static ZTkvew3 nyeBEo(Context context, int i10) {
        return wtGiK9b(context, i10, yiLiUsMh(context, i10));
    }

    public static Kuh1mAB7 oyaOvpOs(InputStream inputStream, String str, boolean z10) {
        return eImdmIyv(p090cr.ZKBAd.zPJpxWz(inputStream), str, z10);
    }

    public static void q1ORKN(Context context) {
        eszJ2B0a.clear();
        h7sblt.W7Cnq5.eLbhX59K().eszJ2B0a();
        eaebvt.W7Cnq5 w7Cnq5Rjljd6i = N1vNRFSd.rjljd6i(context);
        if (w7Cnq5Rjljd6i != null) {
            w7Cnq5Rjljd6i.eszJ2B0a();
        }
    }

    public static ZTkvew3 qLLw0g(final String str, Callable callable, Runnable runnable) {
        HicDZW hicDZWAXYSYCVY = str == null ? null : h7sblt.W7Cnq5.eLbhX59K().aXYSYCVY(str);
        ZTkvew3 zTkvew3 = hicDZWAXYSYCVY != null ? new ZTkvew3(hicDZWAXYSYCVY) : null;
        if (str != null) {
            Map map = eszJ2B0a;
            if (map.containsKey(str)) {
                zTkvew3 = (ZTkvew3) map.get(str);
            }
        }
        if (zTkvew3 != null) {
            if (runnable != null) {
                runnable.run();
            }
            return zTkvew3;
        }
        ZTkvew3 zTkvew4 = new ZTkvew3(callable);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            zTkvew4.zDWsfFRp(new YcaGN() { // from class: com.airbnb.lottie.VI3TfJlk
                @Override // com.airbnb.lottie.YcaGN
                public final void onResult(Object obj) {
                    AXWzg4r.eLbhX59K(str, atomicBoolean, (HicDZW) obj);
                }
            });
            zTkvew4.eLbhX59K(new YcaGN() { // from class: com.airbnb.lottie.Gyx10a
                @Override // com.airbnb.lottie.YcaGN
                public final void onResult(Object obj) {
                    AXWzg4r.ivfTYNl(str, atomicBoolean, (Throwable) obj);
                }
            });
            if (!atomicBoolean.get()) {
                Map map2 = eszJ2B0a;
                map2.put(str, zTkvew4);
                if (map2.size() == 1) {
                    hOK23P5(false);
                }
            }
        }
        return zTkvew4;
    }

    public static Kuh1mAB7 rJCQt16(Context context, String str, String str2) {
        HicDZW hicDZWAXYSYCVY = str2 == null ? null : h7sblt.W7Cnq5.eLbhX59K().aXYSYCVY(str2);
        if (hicDZWAXYSYCVY != null) {
            return new Kuh1mAB7(hicDZWAXYSYCVY);
        }
        try {
            p090cr.W7Cnq5 w7Cnq5ELbhX59K = p090cr.ZKBAd.eLbhX59K(p090cr.ZKBAd.zPJpxWz(context.getAssets().open(str)));
            if (m7KrVcu(w7Cnq5ELbhX59K).booleanValue()) {
                return f4bPf(context, new ZipInputStream(w7Cnq5ELbhX59K.cSLNcU()), str2);
            }
            return fIz14cTt(w7Cnq5ELbhX59K).booleanValue() ? rtsRj(new GZIPInputStream(w7Cnq5ELbhX59K.cSLNcU()), str2) : n84TFkA9(vl88n6.RFQ3AA8.yxejkub(w7Cnq5ELbhX59K), str2);
        } catch (IOException e10) {
            return new Kuh1mAB7((Throwable) e10);
        }
    }

    public static Boolean rrOpSI(p090cr.W7Cnq5 w7Cnq5, byte[] bArr) {
        try {
            p090cr.W7Cnq5 w7Cnq5Peek = w7Cnq5.peek();
            for (byte b10 : bArr) {
                if (w7Cnq5Peek.readByte() != b10) {
                    return Boolean.FALSE;
                }
            }
            w7Cnq5Peek.close();
            return Boolean.TRUE;
        } catch (Exception e10) {
            j05nfv3.XbU7b.aXYSYCVY("Failed to check zip file header", e10);
            return Boolean.FALSE;
        } catch (NoSuchMethodError unused) {
            return Boolean.FALSE;
        }
    }

    public static Kuh1mAB7 rtsRj(InputStream inputStream, String str) {
        return oyaOvpOs(inputStream, str, true);
    }

    public static Kuh1mAB7 sMxPLer(vl88n6.RFQ3AA8 rfq3aa8, String str, boolean z10) {
        try {
            HicDZW hicDZWAXYSYCVY = str == null ? null : h7sblt.W7Cnq5.eLbhX59K().aXYSYCVY(str);
            if (hicDZWAXYSYCVY != null) {
                return new Kuh1mAB7(hicDZWAXYSYCVY);
            }
            HicDZW hicDZWEszJ2B0a = hkpzcs0s.XR9Xco.eszJ2B0a(rfq3aa8);
            if (str != null) {
                h7sblt.W7Cnq5.eLbhX59K().zDWsfFRp(str, hicDZWEszJ2B0a);
            }
            return new Kuh1mAB7(hicDZWEszJ2B0a);
        } catch (Exception e10) {
            return new Kuh1mAB7((Throwable) e10);
        } finally {
            if (z10) {
                j05nfv3.Bv3FS.eLbhX59K(rfq3aa8);
            }
        }
    }

    public static boolean sVizei(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    public static Kuh1mAB7 sgXstV(ZipInputStream zipInputStream, String str) {
        return ydGaB1bU(zipInputStream, str, true);
    }

    public static QLaNltKD uTIfLNK0(HicDZW hicDZW, String str) {
        for (QLaNltKD qLaNltKD : hicDZW.zPJpxWz().values()) {
            if (qLaNltKD.eLbhX59K().equals(str)) {
                return qLaNltKD;
            }
        }
        return null;
    }

    public static ZTkvew3 uYRSwDm(Context context, String str) {
        return yxejkub(context, str, "asset_" + str);
    }

    public static ZTkvew3 wtGiK9b(Context context, final int i10, final String str) {
        final WeakReference weakReference = new WeakReference(context);
        final Context applicationContext = context.getApplicationContext();
        return qLLw0g(str, new Callable() { // from class: com.airbnb.lottie.NUIvmoc
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return AXWzg4r.eszJ2B0a(weakReference, applicationContext, i10, str);
            }
        }, null);
    }

    public static Kuh1mAB7 ydGaB1bU(ZipInputStream zipInputStream, String str, boolean z10) {
        return myMyVU(null, zipInputStream, str, z10);
    }

    public static String yiLiUsMh(Context context, int i10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("rawRes");
        sb2.append(sVizei(context) ? "_night_" : "_day_");
        sb2.append(i10);
        return sb2.toString();
    }

    public static ZTkvew3 yxejkub(Context context, final String str, final String str2) {
        final Context applicationContext = context.getApplicationContext();
        return qLLw0g(str2, new Callable() { // from class: com.airbnb.lottie.VVpVRy
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return AXWzg4r.rJCQt16(applicationContext, str, str2);
            }
        }, null);
    }

    public static ZTkvew3 z3luKc(final Context context, final String str, final String str2) {
        return qLLw0g(str2, new Callable() { // from class: com.airbnb.lottie.JQAVH
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return AXWzg4r.aXYSYCVY(context, str, str2);
            }
        }, null);
    }
}
