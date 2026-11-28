package klo.yui.bnm;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Process;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import p021ai.protectt.app.security.NVYHbAY;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class IsolatedService extends Service {
    public final NVYHbAY njNibPNp = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends NVYHbAY {
        public MY3jR() {
        }

        /* JADX WARN: Code duplicated, block: B:54:0x00be A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARN: Type inference failed for: r1v5 */
        /* JADX WARN: Type inference failed for: r1v8, types: [java.io.BufferedReader] */
        @Override // p021ai.protectt.app.security.AObltwY7
        public boolean isMagiskPresent() throws Throwable {
            Throwable th2;
            ?? r10;
            IOException e10;
            BufferedReader bufferedReader;
            LogUtil logUtil = LogUtil.INSTANCE;
            Process.myPid();
            logUtil.getClass();
            Process.myUid();
            StringBuilder sb2 = new StringBuilder();
            NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
            sb2.append(nativeInteractor.m2Str());
            sb2.append(Process.myPid());
            sb2.append(nativeInteractor.m3Str());
            File file = new File(sb2.toString());
            boolean z10 = false;
            try {
                try {
                    try {
                        FileInputStream fileInputStream = new FileInputStream(file);
                        bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
                        int i10 = 0;
                        while (true) {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null || i10 != 0) {
                                    break;
                                }
                                for (String str : NativeInteractor.INSTANCE.m1Str()) {
                                    if (line.contains(str)) {
                                        i10++;
                                        break;
                                    }
                                }
                            } catch (IOException e11) {
                                e10 = e11;
                                LogUtil.INSTANCE.error("DetectIsolated", "Exception IIsolatedService :: " + e10.getMessage(), e10);
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                return false;
                            }
                        }
                        bufferedReader.close();
                        fileInputStream.close();
                        IsolatedService.eszJ2B0a(fileInputStream);
                        if (i10 <= 0) {
                            NativeInteractor nativeInteractor2 = NativeInteractor.INSTANCE;
                            if (nativeInteractor2.isMagiskMountPathIdentify() || nativeInteractor2.getMinf()) {
                            }
                            bufferedReader.close();
                            return z10;
                        }
                        z10 = true;
                        bufferedReader.close();
                        return z10;
                    } catch (IOException e12) {
                        e10 = e12;
                        bufferedReader = null;
                    } catch (Throwable th3) {
                        th2 = th3;
                        r10 = 0;
                        if (r10 != 0) {
                            try {
                                r10.close();
                            } catch (Exception e13) {
                                LogUtil.INSTANCE.error("DetectIsolated", e13.toString(), null);
                            }
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    r10 = file;
                    if (r10 != 0) {
                        r10.close();
                    }
                    throw th2;
                }
            } catch (Exception e14) {
                LogUtil.INSTANCE.error("DetectIsolated", e14.toString(), null);
            }
        }
    }

    public static void eszJ2B0a(FileInputStream fileInputStream) {
        if (fileInputStream != null) {
            try {
                fileInputStream.close();
            } catch (IOException e10) {
                LogUtil.INSTANCE.error(RkpDetection.RKP_TAG, e10.toString(), e10);
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.njNibPNp;
    }
}
