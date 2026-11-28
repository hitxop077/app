package etnl0dm4;

import android.os.Build;
import android.os.StrictMode;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst implements Closeable, AutoCloseable {
    public Writer dNE3s;
    public long fdmP9GD;
    public final File gmzPK;
    public final File njNibPNp;
    public final File vo5p9AUA;
    public final int vskcqLTQ;
    public final int xINpNt2d;
    public final File zYD7SXW6;
    public int zigsCJW;
    public long pz7TsV = 0;
    public final LinkedHashMap i2VlO = new LinkedHashMap(0, 0.75f, true);
    public long ca3iT = 0;
    public final ThreadPoolExecutor bBHqyf = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC1355AAnYcst(null));
    public final Callable xnFvJEz = new MY3jR();

    /* JADX INFO: renamed from: etnl0dm4.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class ThreadFactoryC1355AAnYcst implements ThreadFactory {
        public ThreadFactoryC1355AAnYcst() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }

        public /* synthetic */ ThreadFactoryC1355AAnYcst(MY3jR mY3jR) {
            this();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class LNd998w {
        public final long[] aXYSYCVY;
        public long dUI84;
        public File[] eLbhX59K;
        public final String eszJ2B0a;
        public boolean ivfTYNl;
        public RFQ3AA8 osx7Pl0E;
        public File[] zDWsfFRp;

        public /* synthetic */ LNd998w(AAnYcst aAnYcst, String str, MY3jR mY3jR) {
            this(str);
        }

        public String q1ORKN() {
            StringBuilder sb2 = new StringBuilder();
            for (long j10 : this.aXYSYCVY) {
                sb2.append(' ');
                sb2.append(j10);
            }
            return sb2.toString();
        }

        public File qLLw0g(int i10) {
            return this.zDWsfFRp[i10];
        }

        public final IOException uTIfLNK0(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        public final void uYRSwDm(String[] strArr) throws IOException {
            if (strArr.length != AAnYcst.this.vskcqLTQ) {
                throw uTIfLNK0(strArr);
            }
            for (int i10 = 0; i10 < strArr.length; i10++) {
                try {
                    this.aXYSYCVY[i10] = Long.parseLong(strArr[i10]);
                } catch (NumberFormatException unused) {
                    throw uTIfLNK0(strArr);
                }
            }
        }

        public File zPJpxWz(int i10) {
            return this.eLbhX59K[i10];
        }

        public LNd998w(String str) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = new long[AAnYcst.this.vskcqLTQ];
            this.eLbhX59K = new File[AAnYcst.this.vskcqLTQ];
            this.zDWsfFRp = new File[AAnYcst.this.vskcqLTQ];
            StringBuilder sb2 = new StringBuilder(str);
            sb2.append('.');
            int length = sb2.length();
            for (int i10 = 0; i10 < AAnYcst.this.vskcqLTQ; i10++) {
                sb2.append(i10);
                this.eLbhX59K[i10] = new File(AAnYcst.this.njNibPNp, sb2.toString());
                sb2.append(".tmp");
                this.zDWsfFRp[i10] = new File(AAnYcst.this.njNibPNp, sb2.toString());
                sb2.setLength(length);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Callable {
        public MY3jR() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            synchronized (AAnYcst.this) {
                try {
                    if (AAnYcst.this.dNE3s == null) {
                        return null;
                    }
                    AAnYcst.this.fIz14cTt();
                    if (AAnYcst.this.bsO5Vo()) {
                        AAnYcst.this.z3luKc();
                        AAnYcst.this.zigsCJW = 0;
                    }
                    return null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class N1vNRFSd {
        public final long aXYSYCVY;
        public final long[] eLbhX59K;
        public final String eszJ2B0a;
        public final File[] zDWsfFRp;

        public /* synthetic */ N1vNRFSd(AAnYcst aAnYcst, String str, long j10, File[] fileArr, long[] jArr, MY3jR mY3jR) {
            this(str, j10, fileArr, jArr);
        }

        public File eszJ2B0a(int i10) {
            return this.zDWsfFRp[i10];
        }

        public N1vNRFSd(String str, long j10, File[] fileArr, long[] jArr) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = j10;
            this.zDWsfFRp = fileArr;
            this.eLbhX59K = jArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 {
        public final boolean[] aXYSYCVY;
        public boolean eLbhX59K;
        public final LNd998w eszJ2B0a;

        public /* synthetic */ RFQ3AA8(AAnYcst aAnYcst, LNd998w lNd998w, MY3jR mY3jR) {
            this(lNd998w);
        }

        public void aXYSYCVY() {
            if (this.eLbhX59K) {
                return;
            }
            try {
                eszJ2B0a();
            } catch (IOException unused) {
            }
        }

        public void eszJ2B0a() {
            AAnYcst.this.uYRSwDm(this, false);
        }

        public void ivfTYNl() {
            AAnYcst.this.uYRSwDm(this, true);
            this.eLbhX59K = true;
        }

        public File osx7Pl0E(int i10) {
            File fileQLLw0g;
            synchronized (AAnYcst.this) {
                try {
                    if (this.eszJ2B0a.osx7Pl0E != this) {
                        throw new IllegalStateException();
                    }
                    if (!this.eszJ2B0a.ivfTYNl) {
                        this.aXYSYCVY[i10] = true;
                    }
                    fileQLLw0g = this.eszJ2B0a.qLLw0g(i10);
                    AAnYcst.this.njNibPNp.mkdirs();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return fileQLLw0g;
        }

        public RFQ3AA8(LNd998w lNd998w) {
            this.eszJ2B0a = lNd998w;
            this.aXYSYCVY = lNd998w.ivfTYNl ? null : new boolean[AAnYcst.this.vskcqLTQ];
        }
    }

    public AAnYcst(File file, int i10, int i11, long j10) {
        this.njNibPNp = file;
        this.xINpNt2d = i10;
        this.vo5p9AUA = new File(file, "journal");
        this.gmzPK = new File(file, "journal.tmp");
        this.zYD7SXW6 = new File(file, "journal.bkp");
        this.vskcqLTQ = i11;
        this.fdmP9GD = j10;
    }

    public static void f4bPf(File file, File file2, boolean z10) throws IOException {
        if (z10) {
            rJCQt16(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    public static AAnYcst mK94T(File file, int i10, int i11, long j10) throws IOException {
        if (j10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i11 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                f4bPf(file2, file3, false);
            }
        }
        AAnYcst aAnYcst = new AAnYcst(file, i10, i11, j10);
        if (aAnYcst.vo5p9AUA.exists()) {
            try {
                aAnYcst.jdF33N();
                aAnYcst.eTQUrp();
                return aAnYcst;
            } catch (IOException e10) {
                PrintStream printStream = System.out;
                Objects.toString(file);
                e10.getMessage();
                printStream.getClass();
                aAnYcst.yxejkub();
            }
        }
        file.mkdirs();
        AAnYcst aAnYcst2 = new AAnYcst(file, i10, i11, j10);
        aAnYcst2.z3luKc();
        return aAnYcst2;
    }

    public static void oyaOvpOs(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.flush();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static void rJCQt16(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    public static void uTIfLNK0(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.close();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public final boolean bsO5Vo() {
        int i10 = this.zigsCJW;
        return i10 >= 2000 && i10 >= this.i2VlO.size();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            if (this.dNE3s == null) {
                return;
            }
            for (LNd998w lNd998w : new ArrayList(this.i2VlO.values())) {
                if (lNd998w.osx7Pl0E != null) {
                    lNd998w.osx7Pl0E.eszJ2B0a();
                }
            }
            fIz14cTt();
            uTIfLNK0(this.dNE3s);
            this.dNE3s = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void eTQUrp() throws IOException {
        rJCQt16(this.gmzPK);
        Iterator it2 = this.i2VlO.values().iterator();
        while (it2.hasNext()) {
            LNd998w lNd998w = (LNd998w) it2.next();
            int i10 = 0;
            if (lNd998w.osx7Pl0E == null) {
                while (i10 < this.vskcqLTQ) {
                    this.pz7TsV += lNd998w.aXYSYCVY[i10];
                    i10++;
                }
            } else {
                lNd998w.osx7Pl0E = null;
                while (i10 < this.vskcqLTQ) {
                    rJCQt16(lNd998w.zPJpxWz(i10));
                    rJCQt16(lNd998w.qLLw0g(i10));
                    i10++;
                }
                it2.remove();
            }
        }
    }

    public synchronized boolean egsKh(String str) {
        try {
            q1ORKN();
            LNd998w lNd998w = (LNd998w) this.i2VlO.get(str);
            if (lNd998w != null && lNd998w.osx7Pl0E == null) {
                for (int i10 = 0; i10 < this.vskcqLTQ; i10++) {
                    File fileZPJpxWz = lNd998w.zPJpxWz(i10);
                    if (fileZPJpxWz.exists() && !fileZPJpxWz.delete()) {
                        throw new IOException("failed to delete " + fileZPJpxWz);
                    }
                    this.pz7TsV -= lNd998w.aXYSYCVY[i10];
                    lNd998w.aXYSYCVY[i10] = 0;
                }
                this.zigsCJW++;
                this.dNE3s.append((CharSequence) "REMOVE");
                this.dNE3s.append(' ');
                this.dNE3s.append((CharSequence) str);
                this.dNE3s.append('\n');
                this.i2VlO.remove(str);
                if (bsO5Vo()) {
                    this.bBHqyf.submit(this.xnFvJEz);
                }
                return true;
            }
            return false;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void fIz14cTt() {
        while (this.pz7TsV > this.fdmP9GD) {
            egsKh((String) ((Map.Entry) this.i2VlO.entrySet().iterator().next()).getKey());
        }
    }

    public final void gA0EO(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i10 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i10);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i10);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.i2VlO.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i10, iIndexOf2);
        }
        LNd998w lNd998w = (LNd998w) this.i2VlO.get(strSubstring);
        MY3jR mY3jR = null;
        if (lNd998w == null) {
            lNd998w = new LNd998w(this, strSubstring, mY3jR);
            this.i2VlO.put(strSubstring, lNd998w);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            lNd998w.ivfTYNl = true;
            lNd998w.osx7Pl0E = null;
            lNd998w.uYRSwDm(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            lNd998w.osx7Pl0E = new RFQ3AA8(this, lNd998w, mY3jR);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    public RFQ3AA8 jAM6dcNA(String str) {
        return rtsRj(str, -1L);
    }

    public final void jdF33N() {
        etnl0dm4.RFQ3AA8 rfq3aa8 = new etnl0dm4.RFQ3AA8(new FileInputStream(this.vo5p9AUA), etnl0dm4.LNd998w.eszJ2B0a);
        try {
            String strDUI84 = rfq3aa8.dUI84();
            String strDUI85 = rfq3aa8.dUI84();
            String strDUI86 = rfq3aa8.dUI84();
            String strDUI87 = rfq3aa8.dUI84();
            String strDUI88 = rfq3aa8.dUI84();
            if (!"libcore.io.DiskLruCache".equals(strDUI84) || !"1".equals(strDUI85) || !Integer.toString(this.xINpNt2d).equals(strDUI86) || !Integer.toString(this.vskcqLTQ).equals(strDUI87) || !"".equals(strDUI88)) {
                throw new IOException("unexpected journal header: [" + strDUI84 + ", " + strDUI85 + ", " + strDUI87 + ", " + strDUI88 + "]");
            }
            int i10 = 0;
            while (true) {
                try {
                    gA0EO(rfq3aa8.dUI84());
                    i10++;
                } catch (EOFException unused) {
                    this.zigsCJW = i10 - this.i2VlO.size();
                    if (rfq3aa8.osx7Pl0E()) {
                        z3luKc();
                    } else {
                        this.dNE3s = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.vo5p9AUA, true), etnl0dm4.LNd998w.eszJ2B0a));
                    }
                    etnl0dm4.LNd998w.eszJ2B0a(rfq3aa8);
                    return;
                }
            }
        } catch (Throwable th2) {
            etnl0dm4.LNd998w.eszJ2B0a(rfq3aa8);
            throw th2;
        }
    }

    public synchronized N1vNRFSd n84TFkA9(String str) {
        Throwable th2;
        try {
            try {
                q1ORKN();
                LNd998w lNd998w = (LNd998w) this.i2VlO.get(str);
                if (lNd998w == null) {
                    return null;
                }
                if (!lNd998w.ivfTYNl) {
                    return null;
                }
                for (File file : lNd998w.eLbhX59K) {
                    try {
                        if (!file.exists()) {
                            return null;
                        }
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                }
                this.zigsCJW++;
                this.dNE3s.append((CharSequence) "READ");
                this.dNE3s.append(' ');
                this.dNE3s.append((CharSequence) str);
                this.dNE3s.append('\n');
                if (bsO5Vo()) {
                    this.bBHqyf.submit(this.xnFvJEz);
                }
                return new N1vNRFSd(this, str, lNd998w.dUI84, lNd998w.eLbhX59K, lNd998w.aXYSYCVY, null);
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
            }
        } catch (Throwable th5) {
            th = th5;
            th2 = th;
        }
        throw th2;
    }

    public final void q1ORKN() {
        if (this.dNE3s == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    public final synchronized RFQ3AA8 rtsRj(String str, long j10) {
        q1ORKN();
        LNd998w lNd998w = (LNd998w) this.i2VlO.get(str);
        MY3jR mY3jR = null;
        if (j10 != -1 && (lNd998w == null || lNd998w.dUI84 != j10)) {
            return null;
        }
        if (lNd998w == null) {
            lNd998w = new LNd998w(this, str, mY3jR);
            this.i2VlO.put(str, lNd998w);
        } else if (lNd998w.osx7Pl0E != null) {
            return null;
        }
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(this, lNd998w, mY3jR);
        lNd998w.osx7Pl0E = rfq3aa8;
        this.dNE3s.append((CharSequence) "DIRTY");
        this.dNE3s.append(' ');
        this.dNE3s.append((CharSequence) str);
        this.dNE3s.append('\n');
        oyaOvpOs(this.dNE3s);
        return rfq3aa8;
    }

    public final synchronized void uYRSwDm(RFQ3AA8 rfq3aa8, boolean z10) {
        LNd998w lNd998w = rfq3aa8.eszJ2B0a;
        if (lNd998w.osx7Pl0E != rfq3aa8) {
            throw new IllegalStateException();
        }
        if (z10 && !lNd998w.ivfTYNl) {
            for (int i10 = 0; i10 < this.vskcqLTQ; i10++) {
                if (!rfq3aa8.aXYSYCVY[i10]) {
                    rfq3aa8.eszJ2B0a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i10);
                }
                if (!lNd998w.qLLw0g(i10).exists()) {
                    rfq3aa8.eszJ2B0a();
                    return;
                }
            }
        }
        for (int i11 = 0; i11 < this.vskcqLTQ; i11++) {
            File fileQLLw0g = lNd998w.qLLw0g(i11);
            if (!z10) {
                rJCQt16(fileQLLw0g);
            } else if (fileQLLw0g.exists()) {
                File fileZPJpxWz = lNd998w.zPJpxWz(i11);
                fileQLLw0g.renameTo(fileZPJpxWz);
                long j10 = lNd998w.aXYSYCVY[i11];
                long length = fileZPJpxWz.length();
                lNd998w.aXYSYCVY[i11] = length;
                this.pz7TsV = (this.pz7TsV - j10) + length;
            }
        }
        this.zigsCJW++;
        lNd998w.osx7Pl0E = null;
        if (lNd998w.ivfTYNl || z10) {
            lNd998w.ivfTYNl = true;
            this.dNE3s.append((CharSequence) "CLEAN");
            this.dNE3s.append(' ');
            this.dNE3s.append((CharSequence) lNd998w.eszJ2B0a);
            this.dNE3s.append((CharSequence) lNd998w.q1ORKN());
            this.dNE3s.append('\n');
            if (z10) {
                long j11 = this.ca3iT;
                this.ca3iT = 1 + j11;
                lNd998w.dUI84 = j11;
            }
        } else {
            this.i2VlO.remove(lNd998w.eszJ2B0a);
            this.dNE3s.append((CharSequence) "REMOVE");
            this.dNE3s.append(' ');
            this.dNE3s.append((CharSequence) lNd998w.eszJ2B0a);
            this.dNE3s.append('\n');
        }
        oyaOvpOs(this.dNE3s);
        if (this.pz7TsV > this.fdmP9GD || bsO5Vo()) {
            this.bBHqyf.submit(this.xnFvJEz);
        }
    }

    public void yxejkub() throws IOException {
        close();
        etnl0dm4.LNd998w.aXYSYCVY(this.njNibPNp);
    }

    public final synchronized void z3luKc() {
        try {
            Writer writer = this.dNE3s;
            if (writer != null) {
                uTIfLNK0(writer);
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.gmzPK), etnl0dm4.LNd998w.eszJ2B0a));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write("1");
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.xINpNt2d));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.vskcqLTQ));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (LNd998w lNd998w : this.i2VlO.values()) {
                    if (lNd998w.osx7Pl0E != null) {
                        bufferedWriter.write("DIRTY " + lNd998w.eszJ2B0a + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + lNd998w.eszJ2B0a + lNd998w.q1ORKN() + '\n');
                    }
                }
                uTIfLNK0(bufferedWriter);
                if (this.vo5p9AUA.exists()) {
                    f4bPf(this.vo5p9AUA, this.zYD7SXW6, true);
                }
                f4bPf(this.gmzPK, this.vo5p9AUA, false);
                this.zYD7SXW6.delete();
                this.dNE3s = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.vo5p9AUA, true), etnl0dm4.LNd998w.eszJ2B0a));
            } catch (Throwable th2) {
                uTIfLNK0(bufferedWriter);
                throw th2;
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }
}
