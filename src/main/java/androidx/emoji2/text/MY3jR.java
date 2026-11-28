package androidx.emoji2.text;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import wodoxfe.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public Signature[] aXYSYCVY(PackageManager packageManager, String str) {
            return packageManager.getPackageInfo(str, 64).signatures;
        }

        public abstract List eLbhX59K(PackageManager packageManager, Intent intent, int i10);

        public abstract ProviderInfo eszJ2B0a(ResolveInfo resolveInfo);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w extends RFQ3AA8 {
        @Override // androidx.emoji2.text.MY3jR.AAnYcst
        public Signature[] aXYSYCVY(PackageManager packageManager, String str) {
            return packageManager.getPackageInfo(str, 64).signatures;
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C0597MY3jR {
        public final AAnYcst eszJ2B0a;

        public C0597MY3jR(AAnYcst aAnYcst) {
            this.eszJ2B0a = aAnYcst == null ? ivfTYNl() : aAnYcst;
        }

        public static AAnYcst ivfTYNl() {
            return Build.VERSION.SDK_INT >= 28 ? new LNd998w() : new RFQ3AA8();
        }

        public final List aXYSYCVY(Signature[] signatureArr) {
            ArrayList arrayList = new ArrayList();
            for (Signature signature : signatureArr) {
                arrayList.add(signature.toByteArray());
            }
            return Collections.singletonList(arrayList);
        }

        public final ProviderInfo dUI84(PackageManager packageManager) {
            Iterator it2 = this.eszJ2B0a.eLbhX59K(packageManager, new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
            while (it2.hasNext()) {
                ProviderInfo providerInfoEszJ2B0a = this.eszJ2B0a.eszJ2B0a((ResolveInfo) it2.next());
                if (osx7Pl0E(providerInfoEszJ2B0a)) {
                    return providerInfoEszJ2B0a;
                }
            }
            return null;
        }

        public androidx.emoji2.text.RFQ3AA8.AbstractC0599RFQ3AA8 eLbhX59K(Context context) {
            return eszJ2B0a(context, oZ7qYn(context));
        }

        public final androidx.emoji2.text.RFQ3AA8.AbstractC0599RFQ3AA8 eszJ2B0a(Context context, sctyryv.N1vNRFSd n1vNRFSd) {
            if (n1vNRFSd == null) {
                return null;
            }
            return new N1vNRFSd(context, n1vNRFSd);
        }

        public sctyryv.N1vNRFSd oZ7qYn(Context context) {
            PackageManager packageManager = context.getPackageManager();
            HicDZW.oZ7qYn(packageManager, "Package manager required to locate emoji font provider");
            ProviderInfo providerInfoDUI84 = dUI84(packageManager);
            if (providerInfoDUI84 == null) {
                return null;
            }
            try {
                return zDWsfFRp(providerInfoDUI84, packageManager);
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }

        public final boolean osx7Pl0E(ProviderInfo providerInfo) {
            ApplicationInfo applicationInfo;
            return (providerInfo == null || (applicationInfo = providerInfo.applicationInfo) == null || (applicationInfo.flags & 1) != 1) ? false : true;
        }

        public final sctyryv.N1vNRFSd zDWsfFRp(ProviderInfo providerInfo, PackageManager packageManager) {
            String str = providerInfo.authority;
            String str2 = providerInfo.packageName;
            return new sctyryv.N1vNRFSd(str, str2, "emojicompat-emoji-font", aXYSYCVY(this.eszJ2B0a.aXYSYCVY(packageManager, str2)));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 extends AAnYcst {
        @Override // androidx.emoji2.text.MY3jR.AAnYcst
        public List eLbhX59K(PackageManager packageManager, Intent intent, int i10) {
            return packageManager.queryIntentContentProviders(intent, i10);
        }

        @Override // androidx.emoji2.text.MY3jR.AAnYcst
        public ProviderInfo eszJ2B0a(ResolveInfo resolveInfo) {
            return resolveInfo.providerInfo;
        }
    }

    public static N1vNRFSd eszJ2B0a(Context context) {
        return (N1vNRFSd) new C0597MY3jR(null).eLbhX59K(context);
    }
}
