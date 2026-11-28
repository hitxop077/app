package fe6rs;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import arfdww15.Ctz0A;
import arfdww15.ROakya;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GMtmhHQ {
    public static final Ctz0A eLbhX59K = new Ctz0A("SplitInstallService");
    public static final Intent zDWsfFRp = new Intent("com.google.android.play.core.splitinstall.BIND_SPLIT_INSTALL_SERVICE").setPackage(SFConstants.COM_ANDROID_VENDING);
    public arfdww15.W7Cnq5 aXYSYCVY;
    public final String eszJ2B0a;

    public GMtmhHQ(Context context, String str) {
        this.eszJ2B0a = str;
        if (arfdww15.Kuh1mAB7.eszJ2B0a(context)) {
            this.aXYSYCVY = new arfdww15.W7Cnq5(arfdww15.CWlPQz9u.eszJ2B0a(context), eLbhX59K, "SplitInstallService", zDWsfFRp, NUIvmoc.eszJ2B0a, null);
        }
    }

    public static /* bridge */ /* synthetic */ Bundle aXYSYCVY(ROakya rOakya) {
        Bundle bundleQ1ORKN = q1ORKN();
        bundleQ1ORKN.putParcelableArrayList("event_timestamps", new ArrayList<>(rOakya.eszJ2B0a()));
        return bundleQ1ORKN;
    }

    public static Bundle q1ORKN() {
        Bundle bundle = new Bundle();
        bundle.putInt("playcore_version_code", 11004);
        return bundle;
    }

    public static /* bridge */ /* synthetic */ ArrayList qLLw0g(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            Bundle bundle = new Bundle();
            bundle.putString("module_name", str);
            arrayList.add(bundle);
        }
        return arrayList;
    }

    public static Task uTIfLNK0() {
        eLbhX59K.aXYSYCVY("onError(%d)", -14);
        return a4dh7ol.Lx1jI.ivfTYNl(new MY3jR(-14));
    }

    public static /* bridge */ /* synthetic */ ArrayList zPJpxWz(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            Bundle bundle = new Bundle();
            bundle.putString("language", str);
            arrayList.add(bundle);
        }
        return arrayList;
    }

    public final Task dUI84(Collection collection, Collection collection2, ROakya rOakya) {
        if (this.aXYSYCVY == null) {
            return uTIfLNK0();
        }
        eLbhX59K.zDWsfFRp("startInstall(%s,%s)", collection, collection2);
        a4dh7ol.HicDZW hicDZW = new a4dh7ol.HicDZW();
        this.aXYSYCVY.rtsRj(new O5Z56VT6(this, hicDZW, collection, collection2, rOakya, hicDZW), hicDZW);
        return hicDZW.eszJ2B0a();
    }

    public final Task eLbhX59K(int i10) {
        if (this.aXYSYCVY == null) {
            return uTIfLNK0();
        }
        eLbhX59K.zDWsfFRp("cancelInstall(%d)", Integer.valueOf(i10));
        a4dh7ol.HicDZW hicDZW = new a4dh7ol.HicDZW();
        this.aXYSYCVY.rtsRj(new XR9Xco(this, hicDZW, i10, hicDZW), hicDZW);
        return hicDZW.eszJ2B0a();
    }

    public final Task ivfTYNl(List list) {
        if (this.aXYSYCVY == null) {
            return uTIfLNK0();
        }
        eLbhX59K.zDWsfFRp("deferredUninstall(%s)", list);
        a4dh7ol.HicDZW hicDZW = new a4dh7ol.HicDZW();
        this.aXYSYCVY.rtsRj(new AXWzg4r(this, hicDZW, list, hicDZW), hicDZW);
        return hicDZW.eszJ2B0a();
    }

    public final Task osx7Pl0E() {
        if (this.aXYSYCVY == null) {
            return uTIfLNK0();
        }
        eLbhX59K.zDWsfFRp("getSessionStates", new Object[0]);
        a4dh7ol.HicDZW hicDZW = new a4dh7ol.HicDZW();
        this.aXYSYCVY.rtsRj(new Jg4Z0Io9(this, hicDZW, hicDZW), hicDZW);
        return hicDZW.eszJ2B0a();
    }

    public final Task zDWsfFRp(List list) {
        if (this.aXYSYCVY == null) {
            return uTIfLNK0();
        }
        eLbhX59K.zDWsfFRp("deferredInstall(%s)", list);
        a4dh7ol.HicDZW hicDZW = new a4dh7ol.HicDZW();
        this.aXYSYCVY.rtsRj(new JmXmcSi(this, hicDZW, list, hicDZW), hicDZW);
        return hicDZW.eszJ2B0a();
    }
}
