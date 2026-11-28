package dwu4u;

import android.content.ContentResolver;
import android.content.Intent;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AXWzg4r {
    public static final String aXYSYCVY;
    public static final Integer[] dUI84;
    public static final List eLbhX59K;
    public static final AXWzg4r eszJ2B0a;
    public static final Map ivfTYNl;
    public static final AtomicBoolean osx7Pl0E;
    public static final List zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends LNd998w {
        @Override // dwu4u.AXWzg4r.LNd998w
        public String aXYSYCVY() {
            return "com.facebook.katana";
        }

        @Override // dwu4u.AXWzg4r.LNd998w
        public void eLbhX59K() {
            if (zDWsfFRp()) {
                AXWzg4r.eLbhX59K();
            }
        }

        public final boolean zDWsfFRp() {
            return ui8rywy.O5Z56VT6.q1ORKN().getApplicationInfo().targetSdkVersion >= 30;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends LNd998w {
        @Override // dwu4u.AXWzg4r.LNd998w
        public String aXYSYCVY() {
            return "com.facebook.arstudio.player";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends LNd998w {
        @Override // dwu4u.AXWzg4r.LNd998w
        public String aXYSYCVY() {
            return "com.facebook.wakizashi";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends LNd998w {
        @Override // dwu4u.AXWzg4r.LNd998w
        public String aXYSYCVY() {
            return "com.facebook.orca";
        }
    }

    static {
        AXWzg4r aXWzg4r = new AXWzg4r();
        eszJ2B0a = aXWzg4r;
        aXYSYCVY = AXWzg4r.class.getName();
        eLbhX59K = aXWzg4r.osx7Pl0E();
        zDWsfFRp = aXWzg4r.ivfTYNl();
        ivfTYNl = aXWzg4r.zDWsfFRp();
        osx7Pl0E = new AtomicBoolean(false);
        dUI84 = new Integer[]{20210906, 20171115, 20170417, 20170411, 20170213, 20161017, 20160327, 20150702, 20150401, 20141218, 20141107, 20141028, 20141001, 20140701, 20140324, 20140313, 20140204, 20131107, 20131024, 20130618, 20130502, 20121101};
    }

    public static final /* synthetic */ TreeSet aXYSYCVY(AXWzg4r aXWzg4r, LNd998w lNd998w) {
        if (btgy23u.MY3jR.zDWsfFRp(AXWzg4r.class)) {
            return null;
        }
        try {
            return aXWzg4r.oZ7qYn(lNd998w);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, AXWzg4r.class);
            return null;
        }
    }

    public static final /* synthetic */ String eLbhX59K() {
        if (btgy23u.MY3jR.zDWsfFRp(AXWzg4r.class)) {
            return null;
        }
        try {
            return aXYSYCVY;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, AXWzg4r.class);
            return null;
        }
    }

    public static final boolean q1ORKN(int i10) {
        if (btgy23u.MY3jR.zDWsfFRp(AXWzg4r.class)) {
            return false;
        }
        try {
            return ArraysKt.contains(dUI84, Integer.valueOf(i10)) && i10 >= 20140701;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, AXWzg4r.class);
            return false;
        }
    }

    public static final boolean qLLw0g(Intent resultIntent) {
        if (btgy23u.MY3jR.zDWsfFRp(AXWzg4r.class)) {
            return false;
        }
        try {
            Intrinsics.checkNotNullParameter(resultIntent, "resultIntent");
            Bundle bundleRjljd6i = rjljd6i(resultIntent);
            Boolean boolValueOf = bundleRjljd6i == null ? null : Boolean.valueOf(bundleRjljd6i.containsKey(AddMoneyConstants.THIRD_PARTY_ERROR));
            return boolValueOf == null ? resultIntent.hasExtra("com.facebook.platform.status.ERROR_TYPE") : boolValueOf.booleanValue();
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, AXWzg4r.class);
            return false;
        }
    }

    public static final Bundle rjljd6i(Intent intent) {
        if (btgy23u.MY3jR.zDWsfFRp(AXWzg4r.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(intent, "intent");
            if (q1ORKN(zPJpxWz(intent))) {
                return intent.getBundleExtra("com.facebook.platform.protocol.BRIDGE_ARGS");
            }
            return null;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, AXWzg4r.class);
            return null;
        }
    }

    public static final void uTIfLNK0() {
        if (btgy23u.MY3jR.zDWsfFRp(AXWzg4r.class)) {
            return;
        }
        try {
            if (osx7Pl0E.compareAndSet(false, true)) {
                ui8rywy.O5Z56VT6.rtsRj().execute(new Runnable() { // from class: dwu4u.O5Z56VT6
                    @Override // java.lang.Runnable
                    public final void run() {
                        AXWzg4r.uYRSwDm();
                    }
                });
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, AXWzg4r.class);
        }
    }

    public static final void uYRSwDm() {
        if (btgy23u.MY3jR.zDWsfFRp(AXWzg4r.class)) {
            return;
        }
        try {
            try {
                Iterator it2 = eLbhX59K.iterator();
                while (it2.hasNext()) {
                    ((LNd998w) it2.next()).eszJ2B0a(true);
                }
                osx7Pl0E.set(false);
            } catch (Throwable th2) {
                osx7Pl0E.set(false);
                throw th2;
            }
        } catch (Throwable th3) {
            btgy23u.MY3jR.aXYSYCVY(th3, AXWzg4r.class);
        }
    }

    public static final int zPJpxWz(Intent intent) {
        if (btgy23u.MY3jR.zDWsfFRp(AXWzg4r.class)) {
            return 0;
        }
        try {
            Intrinsics.checkNotNullParameter(intent, "intent");
            return intent.getIntExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", 0);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, AXWzg4r.class);
            return 0;
        }
    }

    public final Uri dUI84(LNd998w lNd998w) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            Uri uri = Uri.parse("content://" + lNd998w.aXYSYCVY() + ".provider.PlatformProvider/versions");
            Intrinsics.checkNotNullExpressionValue(uri, "parse(CONTENT_SCHEME + appInfo.getPackage() + PLATFORM_PROVIDER_VERSIONS)");
            return uri;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    public final List ivfTYNl() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(new MY3jR());
            arrayListArrayListOf.addAll(osx7Pl0E());
            return arrayListArrayListOf;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    public final TreeSet oZ7qYn(LNd998w lNd998w) {
        Throwable th2;
        Cursor cursor;
        ProviderInfo providerInfoResolveContentProvider;
        Cursor cursorQuery;
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            TreeSet treeSet = new TreeSet();
            ContentResolver contentResolver = ui8rywy.O5Z56VT6.q1ORKN().getContentResolver();
            String[] strArr = {"version"};
            Uri uriDUI84 = dUI84(lNd998w);
            try {
                try {
                    providerInfoResolveContentProvider = ui8rywy.O5Z56VT6.q1ORKN().getPackageManager().resolveContentProvider(Intrinsics.stringPlus(lNd998w.aXYSYCVY(), ".provider.PlatformProvider"), 0);
                } catch (RuntimeException unused) {
                    providerInfoResolveContentProvider = null;
                }
                if (providerInfoResolveContentProvider != null) {
                    try {
                        cursorQuery = contentResolver.query(uriDUI84, strArr, null, null, null);
                    } catch (IllegalArgumentException | NullPointerException | SecurityException unused2) {
                        cursorQuery = null;
                    }
                    if (cursorQuery != null) {
                        while (cursorQuery.moveToNext()) {
                            try {
                                treeSet.add(Integer.valueOf(cursorQuery.getInt(cursorQuery.getColumnIndex("version"))));
                            } catch (Throwable th3) {
                                cursor = cursorQuery;
                                th2 = th3;
                                if (cursor == null) {
                                    throw th2;
                                }
                                cursor.close();
                                throw th2;
                            }
                        }
                    }
                } else {
                    cursorQuery = null;
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return treeSet;
            } catch (Throwable th4) {
                th2 = th4;
                cursor = null;
            }
        } catch (Throwable th5) {
            btgy23u.MY3jR.aXYSYCVY(th5, this);
            return null;
        }
    }

    public final List osx7Pl0E() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            return CollectionsKt.arrayListOf(new AAnYcst(), new N1vNRFSd());
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    public final Map zDWsfFRp() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            HashMap map = new HashMap();
            ArrayList arrayList = new ArrayList();
            arrayList.add(new RFQ3AA8());
            List list = eLbhX59K;
            map.put("com.facebook.platform.action.request.OGACTIONPUBLISH_DIALOG", list);
            map.put("com.facebook.platform.action.request.FEED_DIALOG", list);
            map.put("com.facebook.platform.action.request.LIKE_DIALOG", list);
            map.put("com.facebook.platform.action.request.APPINVITES_DIALOG", list);
            map.put("com.facebook.platform.action.request.MESSAGE_DIALOG", arrayList);
            map.put("com.facebook.platform.action.request.OGMESSAGEPUBLISH_DIALOG", arrayList);
            map.put("com.facebook.platform.action.request.CAMERA_EFFECT", zDWsfFRp);
            map.put("com.facebook.platform.action.request.SHARE_STORY", list);
            return map;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class LNd998w {
        public TreeSet eszJ2B0a;

        public abstract String aXYSYCVY();

        /* JADX WARN: Code duplicated, block: B:14:0x001e A[Catch: all -> 0x001c, TryCatch #0 {all -> 0x001c, blocks: (B:4:0x0003, B:9:0x0013, B:15:0x0026, B:17:0x002a, B:19:0x0030, B:8:0x000b, B:14:0x001e), top: B:24:0x0003 }] */
        public final synchronized void eszJ2B0a(boolean z10) {
            if (z10) {
                this.eszJ2B0a = AXWzg4r.aXYSYCVY(AXWzg4r.eszJ2B0a, this);
            } else {
                try {
                    TreeSet treeSet = this.eszJ2B0a;
                    if (treeSet == null) {
                        this.eszJ2B0a = AXWzg4r.aXYSYCVY(AXWzg4r.eszJ2B0a, this);
                    } else {
                        if (!Intrinsics.areEqual(treeSet == null ? null : Boolean.valueOf(treeSet.isEmpty()), Boolean.FALSE)) {
                            this.eszJ2B0a = AXWzg4r.aXYSYCVY(AXWzg4r.eszJ2B0a, this);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            TreeSet treeSet2 = this.eszJ2B0a;
            if (treeSet2 == null || treeSet2.isEmpty()) {
                eLbhX59K();
            }
        }

        public void eLbhX59K() {
        }
    }
}
