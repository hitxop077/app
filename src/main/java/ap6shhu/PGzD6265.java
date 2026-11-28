package ap6shhu;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class PGzD6265 {
    public int aXYSYCVY;
    public int eLbhX59K = 0;
    public final Context eszJ2B0a;

    public PGzD6265(Context context) {
        this.eszJ2B0a = context;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0041 A[Catch: all -> 0x003f, TryCatch #0 {all -> 0x003f, blocks: (B:3:0x0001, B:7:0x0007, B:12:0x001f, B:14:0x0026, B:16:0x0038, B:26:0x005b, B:21:0x0041, B:23:0x0054, B:29:0x005f, B:33:0x0067), top: B:38:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0065  */
    /* JADX WARN: Code duplicated, block: B:32:0x0066  */
    public final synchronized int aXYSYCVY() {
        List<ResolveInfo> listQueryBroadcastReceivers;
        try {
            int i10 = this.eLbhX59K;
            if (i10 != 0) {
                return i10;
            }
            Context context = this.eszJ2B0a;
            PackageManager packageManager = context.getPackageManager();
            if (d3ujkzn.LNd998w.eszJ2B0a(context).aXYSYCVY("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
                return 0;
            }
            int i11 = 1;
            if (an89d.U080F.zPJpxWz()) {
                Intent intent = new Intent("com.google.iid.TOKEN_REQUEST");
                intent.setPackage("com.google.android.gms");
                listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
                if (listQueryBroadcastReceivers != null) {
                }
                if (true != an89d.U080F.zPJpxWz()) {
                    i11 = 2;
                }
                this.eLbhX59K = i11;
                return i11;
            }
            Intent intent2 = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent2.setPackage("com.google.android.gms");
            List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent2, 0);
            if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                Intent intent3 = new Intent("com.google.iid.TOKEN_REQUEST");
                intent3.setPackage("com.google.android.gms");
                listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent3, 0);
                if (listQueryBroadcastReceivers != null || listQueryBroadcastReceivers.isEmpty()) {
                    if (true != an89d.U080F.zPJpxWz()) {
                        i11 = 2;
                    }
                    this.eLbhX59K = i11;
                    return i11;
                }
                i11 = 2;
            }
            this.eLbhX59K = i11;
            return i11;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized int eszJ2B0a() {
        PackageInfo packageInfoIvfTYNl;
        if (this.aXYSYCVY == 0) {
            try {
                packageInfoIvfTYNl = d3ujkzn.LNd998w.eszJ2B0a(this.eszJ2B0a).ivfTYNl("com.google.android.gms", 0);
            } catch (PackageManager.NameNotFoundException e10) {
                "Failed to find package ".concat(e10.toString());
                packageInfoIvfTYNl = null;
            }
            if (packageInfoIvfTYNl != null) {
                this.aXYSYCVY = packageInfoIvfTYNl.versionCode;
            }
        }
        return this.aXYSYCVY;
    }
}
