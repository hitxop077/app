package arfdww15;

import android.content.Context;
import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Bv3FS implements fe6rs.O0DWnU {
    public final ssvz6b3.XbU7b aXYSYCVY;
    public final SFMiYa eLbhX59K;
    public final Context eszJ2B0a;
    public final ssvz6b3.AXWzg4r ivfTYNl;
    public final Executor zDWsfFRp;

    public Bv3FS(Context context, Executor executor, SFMiYa sFMiYa, ssvz6b3.XbU7b xbU7b, ssvz6b3.AXWzg4r aXWzg4r) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = xbU7b;
        this.eLbhX59K = sFMiYa;
        this.zDWsfFRp = executor;
        this.ivfTYNl = aXWzg4r;
    }

    public static /* bridge */ /* synthetic */ void eLbhX59K(Bv3FS bv3FS, List list, fe6rs.QChIE25g qChIE25g) {
        Integer numIvfTYNl = bv3FS.ivfTYNl(list);
        if (numIvfTYNl == null) {
            return;
        }
        if (numIvfTYNl.intValue() == 0) {
            qChIE25g.eszJ2B0a();
        } else {
            qChIE25g.rjljd6i(numIvfTYNl.intValue());
        }
    }

    public static /* bridge */ /* synthetic */ void zDWsfFRp(Bv3FS bv3FS, fe6rs.QChIE25g qChIE25g) {
        try {
            if (ssvz6b3.MY3jR.osx7Pl0E(CWlPQz9u.eszJ2B0a(bv3FS.eszJ2B0a))) {
                qChIE25g.zza();
            } else {
                qChIE25g.rjljd6i(-12);
            }
        } catch (Exception unused) {
            qChIE25g.rjljd6i(-12);
        }
    }

    @Override // fe6rs.O0DWnU
    public final void eszJ2B0a(List list, fe6rs.QChIE25g qChIE25g) {
        if (!ssvz6b3.MY3jR.dUI84()) {
            throw new IllegalStateException("Ingestion should only be called in SplitCompat mode.");
        }
        this.zDWsfFRp.execute(new Lx1jI(this, list, qChIE25g));
    }

    public final Integer ivfTYNl(List list) {
        FileLock fileLockTryLock;
        int i10;
        try {
            FileChannel channel = new RandomAccessFile(this.aXYSYCVY.zDWsfFRp(), "rw").getChannel();
            Integer numValueOf = null;
            try {
                try {
                    fileLockTryLock = channel.tryLock();
                } catch (Throwable th2) {
                    if (channel != null) {
                        try {
                            channel.close();
                        } catch (Throwable th3) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                        }
                    }
                    throw th2;
                }
            } catch (OverlappingFileLockException unused) {
                fileLockTryLock = null;
            }
            if (fileLockTryLock != null) {
                try {
                    Iterator it2 = list.iterator();
                    while (true) {
                        i10 = 0;
                        if (!it2.hasNext()) {
                            break;
                        }
                        Intent intent = (Intent) it2.next();
                        String stringExtra = intent.getStringExtra("split_id");
                        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = this.eszJ2B0a.getContentResolver().openAssetFileDescriptor(intent.getData(), "r");
                        try {
                            File fileIvfTYNl = this.aXYSYCVY.ivfTYNl(stringExtra);
                            if ((fileIvfTYNl.exists() && fileIvfTYNl.length() != assetFileDescriptorOpenAssetFileDescriptor.getLength()) || !fileIvfTYNl.exists()) {
                                if (!this.aXYSYCVY.dUI84(stringExtra).exists()) {
                                    BufferedInputStream bufferedInputStream = new BufferedInputStream(assetFileDescriptorOpenAssetFileDescriptor.createInputStream());
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(fileIvfTYNl);
                                        try {
                                            byte[] bArr = new byte[4096];
                                            while (true) {
                                                int i11 = bufferedInputStream.read(bArr);
                                                if (i11 <= 0) {
                                                    break;
                                                }
                                                fileOutputStream.write(bArr, 0, i11);
                                                try {
                                                    bufferedInputStream.close();
                                                } catch (Throwable th4) {
                                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th4);
                                                }
                                                throw th;
                                            }
                                            fileOutputStream.close();
                                            bufferedInputStream.close();
                                        } catch (Throwable th5) {
                                            try {
                                                fileOutputStream.close();
                                            } catch (Throwable th6) {
                                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th5, th6);
                                            }
                                            throw th5;
                                        }
                                    } catch (Throwable th7) {
                                        bufferedInputStream.close();
                                        throw th7;
                                    }
                                }
                            }
                            if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                                assetFileDescriptorOpenAssetFileDescriptor.close();
                            }
                        } catch (Throwable th8) {
                            if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                                try {
                                    assetFileDescriptorOpenAssetFileDescriptor.close();
                                } catch (Throwable th9) {
                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th8, th9);
                                }
                            }
                            throw th8;
                        }
                    }
                    File[] fileArrListFiles = this.aXYSYCVY.aXYSYCVY().listFiles();
                    try {
                        if (this.eLbhX59K.eLbhX59K(fileArrListFiles) && this.eLbhX59K.eszJ2B0a(fileArrListFiles)) {
                            File[] fileArrListFiles2 = this.aXYSYCVY.aXYSYCVY().listFiles();
                            Arrays.sort(fileArrListFiles2);
                            int length = fileArrListFiles2.length;
                            while (true) {
                                length--;
                                if (length < 0) {
                                    break;
                                }
                                ssvz6b3.XbU7b.uTIfLNK0(fileArrListFiles2[length]);
                                File file = fileArrListFiles2[length];
                                file.renameTo(this.aXYSYCVY.osx7Pl0E(file));
                            }
                        } else {
                            i10 = -11;
                        }
                    } catch (Exception unused2) {
                    }
                } catch (IOException | Exception unused3) {
                    i10 = -13;
                }
                numValueOf = Integer.valueOf(i10);
                fileLockTryLock.release();
            }
            if (channel != null) {
                channel.close();
            }
            return numValueOf;
        } catch (Exception unused4) {
            return -13;
        }
    }
}
