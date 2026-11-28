package cy07bgep;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR implements RFQ3AA8.MY3jR {

    /* JADX INFO: renamed from: cy07bgep.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static class C1307MY3jR {
        public ZipEntry aXYSYCVY;
        public ZipFile eszJ2B0a;

        public C1307MY3jR(ZipFile zipFile, ZipEntry zipEntry) {
            this.eszJ2B0a = zipFile;
            this.aXYSYCVY = zipEntry;
        }
    }

    public final void aXYSYCVY(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public final long eLbhX59K(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[4096];
        long j10 = 0;
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 == -1) {
                outputStream.flush();
                return j10;
            }
            outputStream.write(bArr, 0, i10);
            j10 += (long) i10;
        }
    }

    @Override // cy07bgep.RFQ3AA8.MY3jR
    public void eszJ2B0a(Context context, String[] strArr, String str, File file, LNd998w lNd998w) throws Throwable {
        String[] strArrIvfTYNl;
        ZipFile zipFile;
        FileOutputStream fileOutputStream;
        InputStream inputStream;
        C1307MY3jR c1307MY3jR = null;
        Closeable closeable = null;
        try {
            C1307MY3jR c1307MY3jRZDWsfFRp = zDWsfFRp(context, strArr, str, lNd998w);
            try {
                if (c1307MY3jRZDWsfFRp == null) {
                    try {
                        strArrIvfTYNl = ivfTYNl(context, str);
                    } catch (Exception e10) {
                        strArrIvfTYNl = new String[]{e10.toString()};
                    }
                    throw new AAnYcst(str, strArr, strArrIvfTYNl);
                }
                int i10 = 0;
                while (true) {
                    int i11 = i10 + 1;
                    try {
                        if (i10 >= 5) {
                            lNd998w.oZ7qYn("FATAL! Couldn't extract the library from the APK!");
                            zipFile = c1307MY3jRZDWsfFRp.eszJ2B0a;
                            if (zipFile != null) {
                                break;
                            } else {
                                return;
                            }
                        }
                        lNd998w.rjljd6i("Found %s! Extracting...", str);
                        try {
                            if (file.exists() || file.createNewFile()) {
                                try {
                                    inputStream = c1307MY3jRZDWsfFRp.eszJ2B0a.getInputStream(c1307MY3jRZDWsfFRp.aXYSYCVY);
                                    try {
                                        fileOutputStream = new FileOutputStream(file);
                                        try {
                                            long jELbhX59K = eLbhX59K(inputStream, fileOutputStream);
                                            fileOutputStream.getFD().sync();
                                            if (jELbhX59K == file.length()) {
                                                aXYSYCVY(inputStream);
                                                aXYSYCVY(fileOutputStream);
                                                file.setReadable(true, false);
                                                file.setExecutable(true, false);
                                                file.setWritable(true);
                                                zipFile = c1307MY3jRZDWsfFRp.eszJ2B0a;
                                                if (zipFile != null) {
                                                    break;
                                                } else {
                                                    return;
                                                }
                                            }
                                            aXYSYCVY(inputStream);
                                            aXYSYCVY(fileOutputStream);
                                        } catch (FileNotFoundException unused) {
                                            aXYSYCVY(inputStream);
                                        } catch (IOException unused2) {
                                            aXYSYCVY(inputStream);
                                        } catch (Throwable th2) {
                                            th = th2;
                                            closeable = inputStream;
                                            aXYSYCVY(closeable);
                                            aXYSYCVY(fileOutputStream);
                                            throw th;
                                        }
                                    } catch (FileNotFoundException unused3) {
                                        fileOutputStream = null;
                                    } catch (IOException unused4) {
                                        fileOutputStream = null;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        fileOutputStream = null;
                                    }
                                } catch (FileNotFoundException unused5) {
                                    inputStream = null;
                                    fileOutputStream = null;
                                } catch (IOException unused6) {
                                    inputStream = null;
                                    fileOutputStream = null;
                                } catch (Throwable th4) {
                                    th = th4;
                                    fileOutputStream = null;
                                }
                            }
                        } catch (IOException unused7) {
                        }
                        i10 = i11;
                    } catch (IOException unused8) {
                        return;
                    }
                }
                zipFile.close();
            } catch (Throwable th5) {
                th = th5;
                c1307MY3jR = c1307MY3jRZDWsfFRp;
                if (c1307MY3jR != null) {
                    try {
                        ZipFile zipFile2 = c1307MY3jR.eszJ2B0a;
                        if (zipFile2 != null) {
                            zipFile2.close();
                        }
                    } catch (IOException unused9) {
                    }
                }
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    public final String[] ivfTYNl(Context context, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("lib");
        char c10 = File.separatorChar;
        sb2.append(c10);
        sb2.append("([^\\");
        sb2.append(c10);
        sb2.append("]*)");
        sb2.append(c10);
        sb2.append(str);
        Pattern patternCompile = Pattern.compile(sb2.toString());
        HashSet hashSet = new HashSet();
        for (String str2 : osx7Pl0E(context)) {
            try {
                Enumeration<? extends ZipEntry> enumerationEntries = new ZipFile(new File(str2), 1).entries();
                while (enumerationEntries.hasMoreElements()) {
                    Matcher matcher = patternCompile.matcher(enumerationEntries.nextElement().getName());
                    if (matcher.matches()) {
                        hashSet.add(matcher.group(1));
                    }
                }
            } catch (IOException unused) {
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    public final String[] osx7Pl0E(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr == null || strArr.length == 0) {
            return new String[]{applicationInfo.sourceDir};
        }
        String[] strArr2 = new String[strArr.length + 1];
        strArr2[0] = applicationInfo.sourceDir;
        System.arraycopy(strArr, 0, strArr2, 1, strArr.length);
        return strArr2;
    }

    public final C1307MY3jR zDWsfFRp(Context context, String[] strArr, String str, LNd998w lNd998w) {
        String[] strArrOsx7Pl0E = osx7Pl0E(context);
        int length = strArrOsx7Pl0E.length;
        int i10 = 0;
        while (true) {
            ZipFile zipFile = null;
            if (i10 >= length) {
                return null;
            }
            String str2 = strArrOsx7Pl0E[i10];
            int i11 = 0;
            while (true) {
                int i12 = i11 + 1;
                if (i11 >= 5) {
                    break;
                }
                try {
                    zipFile = new ZipFile(new File(str2), 1);
                    break;
                } catch (IOException unused) {
                    i11 = i12;
                }
            }
            if (zipFile != null) {
                int i13 = 0;
                while (true) {
                    int i14 = i13 + 1;
                    if (i13 >= 5) {
                        try {
                            zipFile.close();
                            break;
                        } catch (IOException unused2) {
                            break;
                        }
                    }
                    for (String str3 : strArr) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("lib");
                        char c10 = File.separatorChar;
                        sb2.append(c10);
                        sb2.append(str3);
                        sb2.append(c10);
                        sb2.append(str);
                        String string = sb2.toString();
                        lNd998w.rjljd6i("Looking for %s in APK %s...", string, str2);
                        ZipEntry entry = zipFile.getEntry(string);
                        if (entry != null) {
                            return new C1307MY3jR(zipFile, entry);
                        }
                    }
                    i13 = i14;
                }
            }
            i10++;
        }
    }
}
