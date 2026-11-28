package isp3n1;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst implements Closeable, AutoCloseable {
    public final FileLock fdmP9GD;
    public final File gmzPK;
    public final File njNibPNp;
    public final long vo5p9AUA;
    public final FileChannel xINpNt2d;
    public final RandomAccessFile zYD7SXW6;

    /* JADX INFO: renamed from: isp3n1.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C1461AAnYcst extends File {
        public long crc;

        public C1461AAnYcst(File file, String str) {
            super(file, str);
            this.crc = -1L;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements FileFilter {
        public MY3jR() {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return !file.getName().equals("MultiDex.lock");
        }
    }

    public AAnYcst(File file, File file2) throws Throwable {
        file.getPath();
        file2.getPath();
        this.njNibPNp = file;
        this.gmzPK = file2;
        this.vo5p9AUA = rjljd6i(file);
        File file3 = new File(file2, "MultiDex.lock");
        RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "rw");
        this.zYD7SXW6 = randomAccessFile;
        try {
            FileChannel channel = randomAccessFile.getChannel();
            this.xINpNt2d = channel;
            try {
                file3.getPath();
                this.fdmP9GD = channel.lock();
                file3.getPath();
            } catch (IOException e10) {
                e = e10;
                ivfTYNl(this.xINpNt2d);
                throw e;
            } catch (Error e11) {
                e = e11;
                ivfTYNl(this.xINpNt2d);
                throw e;
            } catch (RuntimeException e12) {
                e = e12;
                ivfTYNl(this.xINpNt2d);
                throw e;
            }
        } catch (IOException e13) {
            e = e13;
            ivfTYNl(this.zYD7SXW6);
            throw e;
        } catch (Error e14) {
            e = e14;
            ivfTYNl(this.zYD7SXW6);
            throw e;
        } catch (RuntimeException e15) {
            e = e15;
            ivfTYNl(this.zYD7SXW6);
            throw e;
        }
    }

    public static SharedPreferences dUI84(Context context) {
        return context.getSharedPreferences("multidex.version", 4);
    }

    public static void ivfTYNl(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException unused) {
        }
    }

    public static long oZ7qYn(File file) {
        long jLastModified = file.lastModified();
        return jLastModified == -1 ? jLastModified - 1 : jLastModified;
    }

    public static void osx7Pl0E(ZipFile zipFile, ZipEntry zipEntry, File file, String str) throws IOException {
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        File fileCreateTempFile = File.createTempFile("tmp-" + str, ".zip", file.getParentFile());
        fileCreateTempFile.getPath();
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(fileCreateTempFile)));
            try {
                ZipEntry zipEntry2 = new ZipEntry("classes.dex");
                zipEntry2.setTime(zipEntry.getTime());
                zipOutputStream.putNextEntry(zipEntry2);
                byte[] bArr = new byte[SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE];
                for (int i10 = inputStream.read(bArr); i10 != -1; i10 = inputStream.read(bArr)) {
                    zipOutputStream.write(bArr, 0, i10);
                }
                zipOutputStream.closeEntry();
                zipOutputStream.close();
                if (!fileCreateTempFile.setReadOnly()) {
                    throw new IOException("Failed to mark readonly \"" + fileCreateTempFile.getAbsolutePath() + "\" (tmp of \"" + file.getAbsolutePath() + "\")");
                }
                file.getPath();
                if (fileCreateTempFile.renameTo(file)) {
                    ivfTYNl(inputStream);
                    fileCreateTempFile.delete();
                    return;
                }
                throw new IOException("Failed to rename \"" + fileCreateTempFile.getAbsolutePath() + "\" to \"" + file.getAbsolutePath() + "\"");
            } catch (Throwable th2) {
                zipOutputStream.close();
                throw th2;
            }
        } catch (Throwable th3) {
            ivfTYNl(inputStream);
            fileCreateTempFile.delete();
            throw th3;
        }
    }

    public static long rjljd6i(File file) throws IOException {
        long jELbhX59K = RFQ3AA8.eLbhX59K(file);
        return jELbhX59K == -1 ? jELbhX59K - 1 : jELbhX59K;
    }

    public static void uYRSwDm(Context context, String str, long j10, long j11, List list) {
        SharedPreferences.Editor editorEdit = dUI84(context).edit();
        editorEdit.putLong(str + "timestamp", j10);
        editorEdit.putLong(str + "crc", j11);
        editorEdit.putInt(str + "dex.number", list.size() + 1);
        Iterator it2 = list.iterator();
        int i10 = 2;
        while (it2.hasNext()) {
            C1461AAnYcst c1461AAnYcst = (C1461AAnYcst) it2.next();
            editorEdit.putLong(str + "dex.crc." + i10, c1461AAnYcst.crc);
            editorEdit.putLong(str + "dex.time." + i10, c1461AAnYcst.lastModified());
            i10++;
        }
        editorEdit.commit();
    }

    public static boolean zPJpxWz(Context context, File file, long j10, String str) {
        SharedPreferences sharedPreferencesDUI84 = dUI84(context);
        if (sharedPreferencesDUI84.getLong(str + "timestamp", -1L) != oZ7qYn(file)) {
            return true;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("crc");
        return sharedPreferencesDUI84.getLong(sb2.toString(), -1L) != j10;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.fdmP9GD.release();
        this.xINpNt2d.close();
        this.zYD7SXW6.close();
    }

    public final void eszJ2B0a() {
        File[] fileArrListFiles = this.gmzPK.listFiles(new MY3jR());
        if (fileArrListFiles == null) {
            this.gmzPK.getPath();
            return;
        }
        for (File file : fileArrListFiles) {
            file.getPath();
            file.length();
            if (file.delete()) {
                file.getPath();
            } else {
                file.getPath();
            }
        }
    }

    public final List q1ORKN(Context context, String str) throws IOException {
        String str2 = this.njNibPNp.getName() + ".classes";
        SharedPreferences sharedPreferencesDUI84 = dUI84(context);
        int i10 = sharedPreferencesDUI84.getInt(str + "dex.number", 1);
        ArrayList arrayList = new ArrayList(i10 + (-1));
        int i11 = 2;
        while (i11 <= i10) {
            C1461AAnYcst c1461AAnYcst = new C1461AAnYcst(this.gmzPK, str2 + i11 + ".zip");
            if (!c1461AAnYcst.isFile()) {
                throw new IOException("Missing extracted secondary dex file '" + c1461AAnYcst.getPath() + "'");
            }
            c1461AAnYcst.crc = rjljd6i(c1461AAnYcst);
            long j10 = sharedPreferencesDUI84.getLong(str + "dex.crc." + i11, -1L);
            long j11 = sharedPreferencesDUI84.getLong(str + "dex.time." + i11, -1L);
            long jLastModified = c1461AAnYcst.lastModified();
            if (j11 == jLastModified) {
                String str3 = str2;
                SharedPreferences sharedPreferences = sharedPreferencesDUI84;
                if (j10 == c1461AAnYcst.crc) {
                    arrayList.add(c1461AAnYcst);
                    i11++;
                    sharedPreferencesDUI84 = sharedPreferences;
                    str2 = str3;
                }
            }
            throw new IOException("Invalid extracted dex: " + c1461AAnYcst + " (key \"" + str + "\"), expected modification time: " + j11 + ", modification time: " + jLastModified + ", expected crc: " + j10 + ", file crc: " + c1461AAnYcst.crc);
        }
        return arrayList;
    }

    public List qLLw0g(Context context, String str, boolean z10) {
        List listUTIfLNK0;
        List listQ1ORKN;
        this.njNibPNp.getPath();
        if (!this.fdmP9GD.isValid()) {
            throw new IllegalStateException("MultiDexExtractor was closed");
        }
        if (!z10 && !zPJpxWz(context, this.njNibPNp, this.vo5p9AUA, str)) {
            try {
                listQ1ORKN = q1ORKN(context, str);
            } catch (IOException unused) {
                listUTIfLNK0 = uTIfLNK0();
                uYRSwDm(context, str, oZ7qYn(this.njNibPNp), this.vo5p9AUA, listUTIfLNK0);
                listQ1ORKN = listUTIfLNK0;
            }
            listQ1ORKN.size();
            return listQ1ORKN;
        }
        listUTIfLNK0 = uTIfLNK0();
        uYRSwDm(context, str, oZ7qYn(this.njNibPNp), this.vo5p9AUA, listUTIfLNK0);
        listQ1ORKN = listUTIfLNK0;
        listQ1ORKN.size();
        return listQ1ORKN;
    }

    public final List uTIfLNK0() {
        String str = this.njNibPNp.getName() + ".classes";
        eszJ2B0a();
        ArrayList arrayList = new ArrayList();
        ZipFile zipFile = new ZipFile(this.njNibPNp);
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("classes");
            int i10 = 2;
            sb2.append(2);
            sb2.append(".dex");
            ZipEntry entry = zipFile.getEntry(sb2.toString());
            while (entry != null) {
                C1461AAnYcst c1461AAnYcst = new C1461AAnYcst(this.gmzPK, str + i10 + ".zip");
                arrayList.add(c1461AAnYcst);
                c1461AAnYcst.toString();
                int i11 = 0;
                boolean z10 = false;
                while (i11 < 3 && !z10) {
                    i11++;
                    osx7Pl0E(zipFile, entry, c1461AAnYcst, str);
                    try {
                        c1461AAnYcst.crc = rjljd6i(c1461AAnYcst);
                        z10 = true;
                    } catch (IOException unused) {
                        c1461AAnYcst.getAbsolutePath();
                        z10 = false;
                    }
                    c1461AAnYcst.getAbsolutePath();
                    c1461AAnYcst.length();
                    if (!z10) {
                        c1461AAnYcst.delete();
                        if (c1461AAnYcst.exists()) {
                            c1461AAnYcst.getPath();
                        }
                    }
                }
                if (!z10) {
                    throw new IOException("Could not create zip file " + c1461AAnYcst.getAbsolutePath() + " for secondary dex (" + i10 + ")");
                }
                i10++;
                entry = zipFile.getEntry("classes" + i10 + ".dex");
            }
            try {
                zipFile.close();
            } catch (IOException unused2) {
            }
            return arrayList;
        } catch (Throwable th2) {
            try {
                zipFile.close();
            } catch (IOException unused3) {
            }
            throw th2;
        }
    }
}
