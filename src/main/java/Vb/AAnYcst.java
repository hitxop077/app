package Vb;

import Ac.HicDZW;
import Yb.ItemTable;
import android.content.Context;
import android.os.Looper;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.appManager.utility.AppManagerHelper;
import p369m0.Gyx10a;
import p369m0.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst {
    public static final MY3jR dUI84 = new MY3jR(null);
    public Yb.MY3jR aXYSYCVY;
    public final JQAVH eLbhX59K;
    public final Context eszJ2B0a;
    public final Lazy ivfTYNl;
    public boolean osx7Pl0E;
    public final Map zDWsfFRp;

    /* JADX INFO: renamed from: Vb.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public enum EnumC0211AAnYcst {
        FIREBASE,
        APP_MANAGER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<EnumC0211AAnYcst> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public AAnYcst(Context context, Yb.MY3jR mY3jR, JQAVH mFirebaseRemoteConfig, Map hardCoreAppKeys) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mFirebaseRemoteConfig, "mFirebaseRemoteConfig");
        Intrinsics.checkNotNullParameter(hardCoreAppKeys, "hardCoreAppKeys");
        this.eszJ2B0a = context;
        this.aXYSYCVY = mY3jR;
        this.eLbhX59K = mFirebaseRemoteConfig;
        this.zDWsfFRp = hardCoreAppKeys;
        this.ivfTYNl = LazyKt.lazy(new Function0() { // from class: Vb.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AAnYcst.aXYSYCVY();
            }
        });
        this.osx7Pl0E = true;
    }

    public static final Xb.MY3jR aXYSYCVY() {
        return Xb.MY3jR.eLbhX59K.eszJ2B0a();
    }

    public final Xb.MY3jR dUI84() {
        return (Xb.MY3jR) this.ivfTYNl.getValue();
    }

    public final void eLbhX59K(String str) {
        if (this.osx7Pl0E) {
            if (mTWLV() && Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
                throw new IllegalAccessError("KEY: " + str + " cannot be fetched from AppManager during App Launch");
            }
            HicDZW.zDWsfFRp(new IllegalAccessError("MISSING_KEY: " + str + "  | Thread: " + Thread.currentThread().getName()));
        }
    }

    public final s0.AAnYcst.N1vNRFSd ivfTYNl(Context context) throws IOException {
        InputStream inputStreamOpen = context.getAssets().open(AppManagerHelper.getImplListener().getLocalBinaryRawFileName());
        Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
        return p015ac.MY3jR.eszJ2B0a.aXYSYCVY(ByteStreamsKt.readBytes(inputStreamOpen), context);
    }

    public final boolean jAM6dcNA(Long l10) {
        long jZDWsfFRp = Zb.MY3jR.eszJ2B0a.zDWsfFRp(this.eszJ2B0a);
        Yb.MY3jR mY3jR = this.aXYSYCVY;
        return (mY3jR != null && mY3jR.eszJ2B0a() == 0) || Intrinsics.compare(jZDWsfFRp, (long) (-1)) == 0 || l10 == null || l10.longValue() > jZDWsfFRp;
    }

    public final boolean mTWLV() {
        return AppManagerHelper.getImplListener().isDebug();
    }

    public final Integer oZ7qYn(String key, Integer num) throws Tb.AAnYcst {
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            try {
                if (!rJCQt16()) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Gyx10a gyx10aMTWLV = this.eLbhX59K.mTWLV(key);
                    if (gyx10aMTWLV.aXYSYCVY() == 0) {
                        gyx10aMTWLV = null;
                    }
                    Integer numValueOf = gyx10aMTWLV != null ? Integer.valueOf((int) gyx10aMTWLV.eszJ2B0a()) : null;
                    if (numValueOf != null) {
                        AppManagerHelper.getImplListener().sendKeyIODataToLogger(EnumC0211AAnYcst.FIREBASE, key, "integer", System.currentTimeMillis() - jCurrentTimeMillis, "new");
                        return numValueOf;
                    }
                    str = key;
                    Object obj = this.zDWsfFRp.get(str);
                    if (obj instanceof Integer) {
                        return (Integer) obj;
                    }
                    if (obj instanceof Long) {
                        return Integer.valueOf((int) ((Number) obj).longValue());
                    }
                    if (obj instanceof String) {
                        return Integer.valueOf(Integer.parseInt((String) obj));
                    }
                    eLbhX59K(str);
                    Tb.AAnYcst aAnYcst = new Tb.AAnYcst("Config resolution failed for key=" + key, e);
                    if (mTWLV()) {
                        throw aAnYcst;
                    }
                    HicDZW.zDWsfFRp(aAnYcst);
                    return num;
                }
                str = key;
                String strUTIfLNK0 = uTIfLNK0(str, "integer");
                Integer numValueOf2 = strUTIfLNK0 != null ? Integer.valueOf(Integer.parseInt(strUTIfLNK0)) : null;
                return numValueOf2 == null ? num : numValueOf2;
            } catch (Exception e10) {
                e = e10;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    public final Boolean osx7Pl0E(String key, Boolean bool) throws IOException {
        String str;
        String strZDWsfFRp;
        Intrinsics.checkNotNullParameter(key, "key");
        if (rJCQt16()) {
            str = key;
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Gyx10a gyx10aMTWLV = this.eLbhX59K.mTWLV(key);
            if (gyx10aMTWLV.aXYSYCVY() == 0) {
                gyx10aMTWLV = null;
            }
            Boolean boolValueOf = (gyx10aMTWLV == null || (strZDWsfFRp = gyx10aMTWLV.zDWsfFRp()) == null) ? null : Boolean.valueOf(Boolean.parseBoolean(strZDWsfFRp));
            if (boolValueOf != null) {
                AppManagerHelper.getImplListener().sendKeyIODataToLogger(EnumC0211AAnYcst.FIREBASE, key, "boolean", System.currentTimeMillis() - jCurrentTimeMillis, "new");
                return boolValueOf;
            }
            str = key;
            Object obj = this.zDWsfFRp.get(str);
            if (obj instanceof Boolean) {
                return (Boolean) obj;
            }
            if (obj instanceof String) {
                return Boolean.valueOf(Boolean.parseBoolean((String) obj));
            }
            eLbhX59K(str);
        }
        String strUTIfLNK0 = uTIfLNK0(str, "boolean");
        Boolean boolValueOf2 = strUTIfLNK0 != null ? Boolean.valueOf(Boolean.parseBoolean(strUTIfLNK0)) : null;
        return boolValueOf2 == null ? bool : boolValueOf2;
    }

    public final void oyaOvpOs(Yb.MY3jR appManagerDao) {
        Intrinsics.checkNotNullParameter(appManagerDao, "appManagerDao");
        this.aXYSYCVY = appManagerDao;
    }

    public final String q1ORKN(String str) throws IOException {
        List listIvfTYNl;
        ItemTable itemTable;
        Yb.MY3jR mY3jR = this.aXYSYCVY;
        String value = (mY3jR == null || (listIvfTYNl = mY3jR.ivfTYNl(str)) == null || (itemTable = (ItemTable) CollectionsKt.firstOrNull(listIvfTYNl)) == null) ? null : itemTable.getValue();
        if (value != null) {
            return value;
        }
        s0.AAnYcst.N1vNRFSd n1vNRFSdIvfTYNl = ivfTYNl(this.eszJ2B0a);
        s0.AAnYcst.W7Cnq5 w7Cnq5OZ7qYn = n1vNRFSdIvfTYNl != null ? n1vNRFSdIvfTYNl.oZ7qYn(str) : null;
        if (w7Cnq5OZ7qYn == null || w7Cnq5OZ7qYn.yxejkub()) {
            return null;
        }
        return w7Cnq5OZ7qYn.oZ7qYn();
    }

    public final String qLLw0g(String str, String str2) throws IOException {
        String strUTIfLNK0 = uTIfLNK0(str, "string");
        return strUTIfLNK0 == null ? str2 : strUTIfLNK0;
    }

    public final boolean rJCQt16() {
        return AppManagerHelper.getImplListener().isStaging();
    }

    public final Long rjljd6i(String key, Long l10) throws Tb.AAnYcst {
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            try {
                if (!rJCQt16()) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Gyx10a gyx10aMTWLV = this.eLbhX59K.mTWLV(key);
                    if (gyx10aMTWLV.aXYSYCVY() == 0) {
                        gyx10aMTWLV = null;
                    }
                    Long lValueOf = gyx10aMTWLV != null ? Long.valueOf(gyx10aMTWLV.eszJ2B0a()) : null;
                    if (lValueOf != null) {
                        AppManagerHelper.getImplListener().sendKeyIODataToLogger(EnumC0211AAnYcst.FIREBASE, key, "long", System.currentTimeMillis() - jCurrentTimeMillis, "new");
                        return lValueOf;
                    }
                    str = key;
                    Object obj = this.zDWsfFRp.get(str);
                    if (obj instanceof Long) {
                        return (Long) obj;
                    }
                    if (obj instanceof Integer) {
                        return Long.valueOf(((Number) obj).intValue());
                    }
                    if (obj instanceof String) {
                        return Long.valueOf(Long.parseLong((String) obj));
                    }
                    eLbhX59K(str);
                    Tb.AAnYcst aAnYcst = new Tb.AAnYcst("Config resolution failed for key=" + key, e);
                    if (mTWLV()) {
                        throw aAnYcst;
                    }
                    HicDZW.zDWsfFRp(aAnYcst);
                    return l10;
                }
                str = key;
                String strUTIfLNK0 = uTIfLNK0(str, "long");
                Long lValueOf2 = strUTIfLNK0 != null ? Long.valueOf(Long.parseLong(strUTIfLNK0)) : null;
                return lValueOf2 == null ? l10 : lValueOf2;
            } catch (Exception e10) {
                e = e10;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    public final void rtsRj(boolean z10) {
        this.osx7Pl0E = z10;
    }

    public final String uTIfLNK0(String str, String str2) throws IOException {
        String str3;
        String strOZ7qYn;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (mTWLV()) {
            tggxc6x.MY3jR.osx7Pl0E().eLbhX59K();
        }
        if (this.osx7Pl0E) {
            String strQ1ORKN = q1ORKN(str);
            AppManagerHelper.getImplListener().sendKeyIODataToLogger(EnumC0211AAnYcst.APP_MANAGER, str, str2, System.currentTimeMillis() - jCurrentTimeMillis, "app_launch");
            return strQ1ORKN;
        }
        if (dUI84().q1ORKN()) {
            strOZ7qYn = q1ORKN(str);
            str3 = str;
        } else {
            str3 = str;
            strOZ7qYn = dUI84().oZ7qYn(str3);
        }
        AppManagerHelper.getImplListener().sendKeyIODataToLogger(EnumC0211AAnYcst.APP_MANAGER, str3, str2, System.currentTimeMillis() - jCurrentTimeMillis, "new");
        return strOZ7qYn;
    }

    public final void uYRSwDm(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (mTWLV()) {
            Zb.MY3jR mY3jR = Zb.MY3jR.eszJ2B0a;
            if (!mY3jR.eszJ2B0a(context)) {
                Yb.MY3jR mY3jR2 = this.aXYSYCVY;
                if (mY3jR2 != null) {
                    mY3jR2.osx7Pl0E();
                }
                mY3jR.osx7Pl0E(context);
            }
        }
        LNd998w.MY3jR mY3jR3 = LNd998w.dUI84;
        mY3jR3.aXYSYCVY(true);
        long localRawFileVersion = AppManagerHelper.getImplListener().getLocalRawFileVersion();
        if (jAM6dcNA(Long.valueOf(localRawFileVersion))) {
            s0.AAnYcst.N1vNRFSd n1vNRFSdIvfTYNl = ivfTYNl(context);
            if (n1vNRFSdIvfTYNl != null) {
                List listEszJ2B0a = p015ac.MY3jR.eszJ2B0a.eszJ2B0a(n1vNRFSdIvfTYNl);
                Yb.MY3jR mY3jR4 = this.aXYSYCVY;
                if (mY3jR4 != null) {
                    ItemTable[] itemTableArr = (ItemTable[]) listEszJ2B0a.toArray(new ItemTable[0]);
                    mY3jR4.aXYSYCVY((ItemTable[]) Arrays.copyOf(itemTableArr, itemTableArr.length));
                }
                dUI84().zPJpxWz(n1vNRFSdIvfTYNl);
                Zb.MY3jR.eszJ2B0a.zPJpxWz(context, localRawFileVersion);
            }
        } else {
            Yb.MY3jR mY3jR5 = this.aXYSYCVY;
            List data = mY3jR5 != null ? mY3jR5.getData() : null;
            if (data == null) {
                data = CollectionsKt.emptyList();
            }
            dUI84().rjljd6i(data);
        }
        mY3jR3.aXYSYCVY(false);
    }

    public final boolean yxejkub() {
        return this.osx7Pl0E;
    }

    public final String zDWsfFRp(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        return qLLw0g(key, str);
    }

    public final String zPJpxWz(String key, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(key, "key");
        if (rJCQt16()) {
            str2 = key;
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Gyx10a gyx10aMTWLV = this.eLbhX59K.mTWLV(key);
            if (gyx10aMTWLV.aXYSYCVY() == 0) {
                gyx10aMTWLV = null;
            }
            String strZDWsfFRp = gyx10aMTWLV != null ? gyx10aMTWLV.zDWsfFRp() : null;
            if (strZDWsfFRp != null) {
                str2 = key;
                AppManagerHelper.getImplListener().sendKeyIODataToLogger(EnumC0211AAnYcst.FIREBASE, str2, "string", System.currentTimeMillis() - jCurrentTimeMillis, "new");
                if (strZDWsfFRp.length() > 0) {
                    return strZDWsfFRp;
                }
            } else {
                str2 = key;
            }
            Object obj = this.zDWsfFRp.get(str2);
            if (obj instanceof String) {
                return (String) obj;
            }
            eLbhX59K(str2);
        }
        return qLLw0g(str2, str);
    }
}
