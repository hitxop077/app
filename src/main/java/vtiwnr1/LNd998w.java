package vtiwnr1;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class LNd998w {
    public final ComponentName aXYSYCVY;
    public final Context eLbhX59K;
    public final xxi6q.RFQ3AA8 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends xxi6q.AAnYcst.MY3jR {
        public Handler njNibPNp = new Handler(Looper.getMainLooper());
        public final /* synthetic */ vtiwnr1.RFQ3AA8 vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public class AAnYcst implements Runnable {
            public final /* synthetic */ int njNibPNp;
            public final /* synthetic */ Bundle vo5p9AUA;

            public AAnYcst(int i10, Bundle bundle) {
                this.njNibPNp = i10;
                this.vo5p9AUA = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                MY3jR.this.vo5p9AUA.onNavigationEvent(this.njNibPNp, this.vo5p9AUA);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class GU39Hcg implements Runnable {
            public final /* synthetic */ Bundle njNibPNp;

            public GU39Hcg(Bundle bundle) {
                this.njNibPNp = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                MY3jR.this.vo5p9AUA.onWarmupCompleted(this.njNibPNp);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class HicDZW implements Runnable {
            public final /* synthetic */ Bundle fdmP9GD;
            public final /* synthetic */ int gmzPK;
            public final /* synthetic */ int njNibPNp;
            public final /* synthetic */ int vo5p9AUA;
            public final /* synthetic */ int xINpNt2d;
            public final /* synthetic */ int zYD7SXW6;

            public HicDZW(int i10, int i11, int i12, int i13, int i14, Bundle bundle) {
                this.njNibPNp = i10;
                this.vo5p9AUA = i11;
                this.gmzPK = i12;
                this.zYD7SXW6 = i13;
                this.xINpNt2d = i14;
                this.fdmP9GD = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                MY3jR.this.vo5p9AUA.onActivityLayout(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class JQAVH implements Runnable {
            public final /* synthetic */ Bundle njNibPNp;

            public JQAVH(Bundle bundle) {
                this.njNibPNp = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                MY3jR.this.vo5p9AUA.onMinimized(this.njNibPNp);
            }
        }

        /* JADX INFO: renamed from: vtiwnr1.LNd998w$MY3jR$LNd998w, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class RunnableC2302LNd998w implements Runnable {
            public final /* synthetic */ Bundle njNibPNp;

            public RunnableC2302LNd998w(Bundle bundle) {
                this.njNibPNp = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                MY3jR.this.vo5p9AUA.onMessageChannelReady(this.njNibPNp);
            }
        }

        /* JADX INFO: renamed from: vtiwnr1.LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class RunnableC2303MY3jR implements Runnable {
            public final /* synthetic */ Bundle njNibPNp;

            public RunnableC2303MY3jR(Bundle bundle) {
                this.njNibPNp = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                MY3jR.this.vo5p9AUA.onUnminimized(this.njNibPNp);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class N1vNRFSd implements Runnable {
            public final /* synthetic */ String njNibPNp;
            public final /* synthetic */ Bundle vo5p9AUA;

            public N1vNRFSd(String str, Bundle bundle) {
                this.njNibPNp = str;
                this.vo5p9AUA = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                MY3jR.this.vo5p9AUA.onPostMessage(this.njNibPNp, this.vo5p9AUA);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class RFQ3AA8 implements Runnable {
            public final /* synthetic */ String njNibPNp;
            public final /* synthetic */ Bundle vo5p9AUA;

            public RFQ3AA8(String str, Bundle bundle) {
                this.njNibPNp = str;
                this.vo5p9AUA = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                MY3jR.this.vo5p9AUA.extraCallback(this.njNibPNp, this.vo5p9AUA);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class W7Cnq5 implements Runnable {
            public final /* synthetic */ Bundle gmzPK;
            public final /* synthetic */ int njNibPNp;
            public final /* synthetic */ int vo5p9AUA;

            public W7Cnq5(int i10, int i11, Bundle bundle) {
                this.njNibPNp = i10;
                this.vo5p9AUA = i11;
                this.gmzPK = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                MY3jR.this.vo5p9AUA.onActivityResized(this.njNibPNp, this.vo5p9AUA, this.gmzPK);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class XbU7b implements Runnable {
            public final /* synthetic */ boolean gmzPK;
            public final /* synthetic */ int njNibPNp;
            public final /* synthetic */ Uri vo5p9AUA;
            public final /* synthetic */ Bundle zYD7SXW6;

            public XbU7b(int i10, Uri uri, boolean z10, Bundle bundle) {
                this.njNibPNp = i10;
                this.vo5p9AUA = uri;
                this.gmzPK = z10;
                this.zYD7SXW6 = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                MY3jR.this.vo5p9AUA.onRelationshipValidationResult(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6);
            }
        }

        public MY3jR(vtiwnr1.RFQ3AA8 rfq3aa8) {
            this.vo5p9AUA = rfq3aa8;
        }

        @Override // xxi6q.AAnYcst
        public void eImdmIyv(int i10, int i11, int i12, int i13, int i14, Bundle bundle) {
            if (this.vo5p9AUA == null) {
                return;
            }
            this.njNibPNp.post(new HicDZW(i10, i11, i12, i13, i14, bundle));
        }

        @Override // xxi6q.AAnYcst
        public void eeGvX4e(int i10, Uri uri, boolean z10, Bundle bundle) {
            if (this.vo5p9AUA == null) {
                return;
            }
            this.njNibPNp.post(new XbU7b(i10, uri, z10, bundle));
        }

        @Override // xxi6q.AAnYcst
        public Bundle f4bPf(String str, Bundle bundle) {
            vtiwnr1.RFQ3AA8 rfq3aa8 = this.vo5p9AUA;
            if (rfq3aa8 == null) {
                return null;
            }
            return rfq3aa8.extraCallbackWithResult(str, bundle);
        }

        @Override // xxi6q.AAnYcst
        public void gUh8W(String str, Bundle bundle) {
            if (this.vo5p9AUA == null) {
                return;
            }
            this.njNibPNp.post(new N1vNRFSd(str, bundle));
        }

        @Override // xxi6q.AAnYcst
        public void iQJlO(String str, Bundle bundle) {
            if (this.vo5p9AUA == null) {
                return;
            }
            this.njNibPNp.post(new RFQ3AA8(str, bundle));
        }

        @Override // xxi6q.AAnYcst
        public void kYt7w(Bundle bundle) {
            if (this.vo5p9AUA == null) {
                return;
            }
            this.njNibPNp.post(new RunnableC2302LNd998w(bundle));
        }

        @Override // xxi6q.AAnYcst
        public void lAA5v0F(Bundle bundle) {
            if (this.vo5p9AUA == null) {
                return;
            }
            this.njNibPNp.post(new RunnableC2303MY3jR(bundle));
        }

        @Override // xxi6q.AAnYcst
        public void oG3PNj(int i10, Bundle bundle) {
            if (this.vo5p9AUA == null) {
                return;
            }
            this.njNibPNp.post(new AAnYcst(i10, bundle));
        }

        @Override // xxi6q.AAnYcst
        public int osx7Pl0E() {
            return 1;
        }

        @Override // xxi6q.AAnYcst
        public void xaBTL6e(Bundle bundle) {
            if (this.vo5p9AUA == null) {
                return;
            }
            this.njNibPNp.post(new JQAVH(bundle));
        }

        @Override // xxi6q.AAnYcst
        public void yRR2N(Bundle bundle) {
            if (this.vo5p9AUA == null) {
                return;
            }
            this.njNibPNp.post(new GU39Hcg(bundle));
        }

        @Override // xxi6q.AAnYcst
        public void zgyCN88q(int i10, int i11, Bundle bundle) {
            if (this.vo5p9AUA == null) {
                return;
            }
            this.njNibPNp.post(new W7Cnq5(i10, i11, bundle));
        }
    }

    public LNd998w(xxi6q.RFQ3AA8 rfq3aa8, ComponentName componentName, Context context) {
        this.eszJ2B0a = rfq3aa8;
        this.aXYSYCVY = componentName;
        this.eLbhX59K = context;
    }

    public static boolean aXYSYCVY(Context context, String str, JQAVH jqavh) {
        jqavh.setApplicationContext(context.getApplicationContext());
        Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Service Intents must be explicit");
        }
        intent.setPackage(str);
        return context.bindService(intent, jqavh, 1);
    }

    public static boolean eszJ2B0a(Context context, String str, JQAVH jqavh) {
        jqavh.setApplicationContext(context.getApplicationContext());
        Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Service Intents must be explicit");
        }
        intent.setPackage(str);
        return context.bindService(intent, jqavh, 33);
    }

    public static String ivfTYNl(Context context, List list) {
        return osx7Pl0E(context, list, false);
    }

    public static String osx7Pl0E(Context context, List list, boolean z10) {
        ResolveInfo resolveInfoResolveActivity;
        PackageManager packageManager = context.getPackageManager();
        List<String> arrayList = list == null ? new ArrayList() : list;
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://"));
        if (!z10 && (resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0)) != null) {
            String str = resolveInfoResolveActivity.activityInfo.packageName;
            ArrayList arrayList2 = new ArrayList(arrayList.size() + 1);
            arrayList2.add(str);
            if (list != null) {
                arrayList2.addAll(list);
            }
            arrayList = arrayList2;
        }
        Intent intent2 = new Intent("android.support.customtabs.action.CustomTabsService");
        for (String str2 : arrayList) {
            intent2.setPackage(str2);
            if (packageManager.resolveService(intent2, 0) != null) {
                return str2;
            }
        }
        return null;
    }

    public static PendingIntent zDWsfFRp(Context context, int i10) {
        return PendingIntent.getActivity(context, i10, new Intent(), 67108864);
    }

    public Lx1jI dUI84(RFQ3AA8 rfq3aa8) {
        return rjljd6i(rfq3aa8, null);
    }

    public final xxi6q.AAnYcst.MY3jR eLbhX59K(RFQ3AA8 rfq3aa8) {
        return new MY3jR(rfq3aa8);
    }

    public Lx1jI oZ7qYn(RFQ3AA8 rfq3aa8, int i10) {
        return rjljd6i(rfq3aa8, zDWsfFRp(this.eLbhX59K, i10));
    }

    public final Lx1jI rjljd6i(RFQ3AA8 rfq3aa8, PendingIntent pendingIntent) {
        boolean zC1pvtY;
        xxi6q.AAnYcst.MY3jR mY3jRELbhX59K = eLbhX59K(rfq3aa8);
        try {
            if (pendingIntent != null) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
                zC1pvtY = this.eszJ2B0a.owktvLvb(mY3jRELbhX59K, bundle);
            } else {
                zC1pvtY = this.eszJ2B0a.c1pvtY(mY3jRELbhX59K);
            }
            if (zC1pvtY) {
                return new Lx1jI(this.eszJ2B0a, mY3jRELbhX59K, this.aXYSYCVY, pendingIntent);
            }
            return null;
        } catch (RemoteException unused) {
            return null;
        }
    }

    public boolean zPJpxWz(long j10) {
        try {
            return this.eszJ2B0a.yRhi0ouT(j10);
        } catch (RemoteException unused) {
            return false;
        }
    }
}
