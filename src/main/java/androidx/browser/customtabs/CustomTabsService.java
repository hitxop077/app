package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.browser.customtabs.CustomTabsService;
import androidx.collection.ZQB7k;
import java.util.List;
import java.util.NoSuchElementException;
import vtiwnr1.Bv3FS;
import vtiwnr1.SFMiYa;
import vtiwnr1.U080F;
import vtiwnr1.VVpVRy;
import vtiwnr1.W7Cnq5;
import xxi6q.AAnYcst;
import xxi6q.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class CustomTabsService extends Service {
    public final ZQB7k njNibPNp = new ZQB7k();
    public RFQ3AA8.MY3jR vo5p9AUA = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends RFQ3AA8.MY3jR {
        public MY3jR() {
        }

        public final PendingIntent ahxwvx7(Bundle bundle) {
            if (bundle == null) {
                return null;
            }
            PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("android.support.customtabs.extra.SESSION_ID");
            bundle.remove("android.support.customtabs.extra.SESSION_ID");
            return pendingIntent;
        }

        @Override // xxi6q.RFQ3AA8
        public boolean c1pvtY(AAnYcst aAnYcst) {
            return mbqfW(aAnYcst, null);
        }

        @Override // xxi6q.RFQ3AA8
        public boolean cSo0B(xxi6q.MY3jR mY3jR, Bundle bundle) {
            final bcrv9z.AAnYcst aAnYcst = new bcrv9z.AAnYcst(mY3jR, ahxwvx7(bundle));
            try {
                IBinder.DeathRecipient deathRecipient = new IBinder.DeathRecipient() { // from class: vtiwnr1.HicDZW
                    @Override // android.os.IBinder.DeathRecipient
                    public final void binderDied() {
                        CustomTabsService.this.eszJ2B0a(aAnYcst);
                    }
                };
                synchronized (CustomTabsService.this.njNibPNp) {
                    mY3jR.asBinder().linkToDeath(deathRecipient, 0);
                    CustomTabsService.this.njNibPNp.put(mY3jR.asBinder(), deathRecipient);
                }
                return CustomTabsService.this.zPJpxWz(aAnYcst);
            } catch (RemoteException unused) {
                return false;
            }
        }

        @Override // xxi6q.RFQ3AA8
        public boolean elpzZmY(AAnYcst aAnYcst, Uri uri, int i10, Bundle bundle) {
            return CustomTabsService.this.rjljd6i(new Bv3FS(aAnYcst, ahxwvx7(bundle)), uri, i10, bundle);
        }

        @Override // xxi6q.RFQ3AA8
        public boolean g6RGH0(AAnYcst aAnYcst, int i10, Uri uri, Bundle bundle) {
            return CustomTabsService.this.yxejkub(new Bv3FS(aAnYcst, ahxwvx7(bundle)), i10, uri, bundle);
        }

        @Override // xxi6q.RFQ3AA8
        public boolean hykDcAq(AAnYcst aAnYcst, Uri uri, Bundle bundle, List list) {
            return CustomTabsService.this.ivfTYNl(new Bv3FS(aAnYcst, ahxwvx7(bundle)), uri, bundle, list);
        }

        @Override // xxi6q.RFQ3AA8
        public Bundle ixFdeR(String str, Bundle bundle) {
            return CustomTabsService.this.eLbhX59K(str, bundle);
        }

        @Override // xxi6q.RFQ3AA8
        public void kOOHmYh(AAnYcst aAnYcst, Uri uri, Bundle bundle) {
            CustomTabsService.this.oZ7qYn(new Bv3FS(aAnYcst, ahxwvx7(bundle)), W7Cnq5.eszJ2B0a(new Object[]{uri}), U080F.eszJ2B0a(bundle));
        }

        public final boolean mbqfW(AAnYcst aAnYcst, PendingIntent pendingIntent) {
            final Bv3FS bv3FS = new Bv3FS(aAnYcst, pendingIntent);
            try {
                IBinder.DeathRecipient deathRecipient = new IBinder.DeathRecipient() { // from class: vtiwnr1.GU39Hcg
                    @Override // android.os.IBinder.DeathRecipient
                    public final void binderDied() {
                        CustomTabsService.this.aXYSYCVY(bv3FS);
                    }
                };
                synchronized (CustomTabsService.this.njNibPNp) {
                    aAnYcst.asBinder().linkToDeath(deathRecipient, 0);
                    CustomTabsService.this.njNibPNp.put(aAnYcst.asBinder(), deathRecipient);
                }
                return CustomTabsService.this.osx7Pl0E(bv3FS);
            } catch (RemoteException unused) {
                return false;
            }
        }

        public final Uri mnnFu(Bundle bundle) {
            if (bundle == null) {
                return null;
            }
            return Build.VERSION.SDK_INT >= 33 ? (Uri) vtiwnr1.MY3jR.eszJ2B0a(bundle, "target_origin", Uri.class) : (Uri) bundle.getParcelable("target_origin");
        }

        @Override // xxi6q.RFQ3AA8
        public boolean nyeBEo(AAnYcst aAnYcst, Uri uri, Bundle bundle) {
            return CustomTabsService.this.q1ORKN(new Bv3FS(aAnYcst, ahxwvx7(bundle)), uri, mnnFu(bundle), bundle);
        }

        @Override // xxi6q.RFQ3AA8
        public int osx7Pl0E() {
            return 1;
        }

        @Override // xxi6q.RFQ3AA8
        public boolean owktvLvb(AAnYcst aAnYcst, Bundle bundle) {
            return mbqfW(aAnYcst, ahxwvx7(bundle));
        }

        @Override // xxi6q.RFQ3AA8
        public boolean oyaOvpOs(AAnYcst aAnYcst, Uri uri) {
            return CustomTabsService.this.q1ORKN(new Bv3FS(aAnYcst, null), uri, null, new Bundle());
        }

        @Override // xxi6q.RFQ3AA8
        public void pjLCAo(AAnYcst aAnYcst, List list, Bundle bundle) {
            CustomTabsService.this.oZ7qYn(new Bv3FS(aAnYcst, ahxwvx7(bundle)), list, U080F.eszJ2B0a(bundle));
        }

        @Override // xxi6q.RFQ3AA8
        public boolean rE2D9ww(AAnYcst aAnYcst, IBinder iBinder, Bundle bundle) {
            return CustomTabsService.this.uTIfLNK0(new Bv3FS(aAnYcst, ahxwvx7(bundle)), SFMiYa.eszJ2B0a(iBinder), bundle);
        }

        @Override // xxi6q.RFQ3AA8
        public boolean t6NhO2(AAnYcst aAnYcst, Bundle bundle) {
            return CustomTabsService.this.uYRSwDm(new Bv3FS(aAnYcst, ahxwvx7(bundle)), bundle);
        }

        @Override // xxi6q.RFQ3AA8
        public int tV9jQB5(AAnYcst aAnYcst, String str, Bundle bundle) {
            return CustomTabsService.this.dUI84(new Bv3FS(aAnYcst, ahxwvx7(bundle)), str, bundle);
        }

        @Override // xxi6q.RFQ3AA8
        public boolean vBYu1(AAnYcst aAnYcst, Bundle bundle) {
            return CustomTabsService.this.zDWsfFRp(new Bv3FS(aAnYcst, ahxwvx7(bundle)), bundle);
        }

        @Override // xxi6q.RFQ3AA8
        public boolean yRhi0ouT(long j10) {
            return CustomTabsService.this.mTWLV(j10);
        }
    }

    public boolean aXYSYCVY(Bv3FS bv3FS) {
        try {
            synchronized (this.njNibPNp) {
                try {
                    IBinder iBinderEszJ2B0a = bv3FS.eszJ2B0a();
                    if (iBinderEszJ2B0a == null) {
                        return false;
                    }
                    iBinderEszJ2B0a.unlinkToDeath((IBinder.DeathRecipient) this.njNibPNp.get(iBinderEszJ2B0a), 0);
                    this.njNibPNp.remove(iBinderEszJ2B0a);
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (NoSuchElementException unused) {
            return false;
        }
    }

    public abstract int dUI84(Bv3FS bv3FS, String str, Bundle bundle);

    public abstract Bundle eLbhX59K(String str, Bundle bundle);

    public boolean eszJ2B0a(bcrv9z.AAnYcst aAnYcst) {
        try {
            synchronized (this.njNibPNp) {
                try {
                    IBinder iBinderEszJ2B0a = aAnYcst.eszJ2B0a();
                    if (iBinderEszJ2B0a == null) {
                        return false;
                    }
                    iBinderEszJ2B0a.unlinkToDeath((IBinder.DeathRecipient) this.njNibPNp.get(iBinderEszJ2B0a), 0);
                    this.njNibPNp.remove(iBinderEszJ2B0a);
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (NoSuchElementException unused) {
            return false;
        }
    }

    public abstract boolean ivfTYNl(Bv3FS bv3FS, Uri uri, Bundle bundle, List list);

    public abstract boolean mTWLV(long j10);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.vo5p9AUA;
    }

    public abstract boolean osx7Pl0E(Bv3FS bv3FS);

    public boolean q1ORKN(Bv3FS bv3FS, Uri uri, Uri uri2, Bundle bundle) {
        return qLLw0g(bv3FS, uri);
    }

    public abstract boolean qLLw0g(Bv3FS bv3FS, Uri uri);

    public abstract boolean rjljd6i(Bv3FS bv3FS, Uri uri, int i10, Bundle bundle);

    public boolean uTIfLNK0(Bv3FS bv3FS, VVpVRy vVpVRy, Bundle bundle) {
        return false;
    }

    public abstract boolean uYRSwDm(Bv3FS bv3FS, Bundle bundle);

    public abstract boolean yxejkub(Bv3FS bv3FS, int i10, Uri uri, Bundle bundle);

    public boolean zDWsfFRp(Bv3FS bv3FS, Bundle bundle) {
        return false;
    }

    public boolean zPJpxWz(bcrv9z.AAnYcst aAnYcst) {
        return false;
    }

    public void oZ7qYn(Bv3FS bv3FS, List list, U080F u080f) {
    }
}
