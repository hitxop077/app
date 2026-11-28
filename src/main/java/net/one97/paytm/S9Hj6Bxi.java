package net.one97.paytm;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.instrumentation.broadcast.InstrumentationBroadcast;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class S9Hj6Bxi implements Xd.MY3jR {
    public static String ivfTYNl;
    public static S9Hj6Bxi osx7Pl0E;
    public final Context eszJ2B0a;
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final int eLbhX59K = 8;
    public static String zDWsfFRp = "JacocoReportGenerator";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final S9Hj6Bxi eszJ2B0a(Context context) {
            S9Hj6Bxi s9Hj6Bxi;
            Intrinsics.checkNotNullParameter(context, "context");
            synchronized (this) {
                s9Hj6Bxi = S9Hj6Bxi.osx7Pl0E;
                if (s9Hj6Bxi == null) {
                    s9Hj6Bxi = new S9Hj6Bxi(context);
                    S9Hj6Bxi.osx7Pl0E = s9Hj6Bxi;
                }
            }
            return s9Hj6Bxi;
        }

        public MY3jR() {
        }
    }

    public S9Hj6Bxi(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
        dUI84();
    }

    @Override // Xd.MY3jR
    public void aXYSYCVY() throws Throwable {
        ivfTYNl();
    }

    public final void dUI84() {
        try {
            InstrumentationBroadcast instrumentationBroadcast = new InstrumentationBroadcast();
            instrumentationBroadcast.eszJ2B0a(this);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("net.one97.paytm.END.INSTRUMENTATION");
            intentFilter.addAction("net.one97.paytm.DELETE.EC.FILE");
            if (Build.VERSION.SDK_INT >= 26) {
                this.eszJ2B0a.registerReceiver(instrumentationBroadcast, intentFilter, AddMoneyConstants.PERMISSION_STRING_COMMON_RECEIVER, null, 4);
            } else {
                this.eszJ2B0a.registerReceiver(instrumentationBroadcast, intentFilter, AddMoneyConstants.PERMISSION_STRING_COMMON_RECEIVER, null);
            }
        } catch (Exception e10) {
            e10.toString();
        }
    }

    @Override // Xd.MY3jR
    public boolean eszJ2B0a() {
        ivfTYNl = this.eszJ2B0a.getFilesDir().getPath() + "/coverage.ec";
        File file = new File(ivfTYNl);
        if (file.exists()) {
            return file.delete();
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0061 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void ivfTYNl() throws Throwable {
        FileOutputStream fileOutputStream;
        Throwable th2;
        Exception e10;
        osx7Pl0E();
        System.out.getClass();
        try {
            fileOutputStream = new FileOutputStream(osx7Pl0E(), true);
            try {
                try {
                    Object objInvoke = Class.forName("org.jacoco.agent.rt.RT").getMethod("getAgent", null).invoke(null, null);
                    Object objInvoke2 = objInvoke.getClass().getMethod("getExecutionData", Boolean.TYPE).invoke(objInvoke, Boolean.FALSE);
                    Intrinsics.checkNotNull(objInvoke2, "null cannot be cast to non-null type kotlin.ByteArray");
                    fileOutputStream.write((byte[]) objInvoke2);
                } catch (Throwable th3) {
                    th2 = th3;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused) {
                        }
                    }
                    throw th2;
                }
            } catch (Exception e11) {
                e10 = e11;
                e10.toString();
                if (fileOutputStream == null) {
                    return;
                }
            }
        } catch (Exception e12) {
            fileOutputStream = null;
            e10 = e12;
        } catch (Throwable th4) {
            fileOutputStream = null;
            th2 = th4;
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
            throw th2;
        }
        try {
            fileOutputStream.close();
        } catch (IOException unused2) {
        }
    }

    public final String osx7Pl0E() {
        ivfTYNl = this.eszJ2B0a.getFilesDir().getPath() + "/coverage.ec";
        File file = new File(ivfTYNl);
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e10) {
                e10.toString();
            }
        }
        return ivfTYNl;
    }
}
