package tf9n8a5;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.io.FileInputStream;
import klo.yui.bnm.NativeInteractor;
import kotlin.collections.ArraysKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class VaiTyLF {
    public static void eszJ2B0a(Context application) {
        String string = "";
        Intrinsics.checkNotNullParameter(application, "application");
        if (Build.VERSION.SDK_INT >= 28) {
            string = Application.getProcessName();
            Intrinsics.checkNotNullExpressionValue(string, "getProcessName(...)");
        } else {
            try {
                byte[] bArr = new byte[256];
                FileInputStream fileInputStream = new FileInputStream("/proc/self/cmdline");
                try {
                    int i10 = fileInputStream.read(bArr);
                    CloseableKt.closeFinally(fileInputStream, null);
                    if (i10 > 0) {
                        int i11 = 0;
                        while (i11 < i10 && bArr[i11] != 0) {
                            i11++;
                        }
                        string = StringsKt.trim((CharSequence) new String(bArr, 0, i11, Charsets.UTF_8)).toString();
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(fileInputStream, th2);
                        throw th3;
                    }
                }
            } catch (Exception e10) {
                LogUtil.INSTANCE.error("ProcessGuard", "cmdline read failed", e10);
            }
        }
        if (string.length() == 0 || !Intrinsics.areEqual(string, application.getPackageName())) {
            LogUtil.INSTANCE.getClass();
            return;
        }
        boolean zDUI84 = d3p77zx.MY3jR.ivfTYNl(application).dUI84(ProcessLifecycleInitializer.class);
        LogUtil.INSTANCE.getClass();
        if (zDUI84) {
            return;
        }
        try {
            StackTraceElement[] stackTrace = new Throwable("sx-caller-trace").getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
            StackTraceElement stackTraceElement = (StackTraceElement) ArraysKt.firstOrNull(stackTrace);
            if (stackTraceElement != null) {
                stackTraceElement.getClassName();
            }
            if (stackTraceElement != null) {
                stackTraceElement.getMethodName();
            }
            if (stackTraceElement != null) {
                stackTraceElement.getFileName();
            }
            if (stackTraceElement != null) {
                stackTraceElement.getLineNumber();
            }
            ThreadsKt.thread$default(false, true, null, null, 0, p133ea.RFQ3AA8.ihueSqAL, 29, null);
        } catch (Throwable unused) {
        }
        Z9.Ncz6mJ ncz6mJ = Z9.Ncz6mJ.eszJ2B0a;
        Z9.Ncz6mJ.gA0EO(NativeInteractor.INSTANCE.ps(10));
    }
}
