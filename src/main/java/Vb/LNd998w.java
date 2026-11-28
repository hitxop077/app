package Vb;

import android.content.Context;
import java.lang.ref.SoftReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.appManager.storage.db.AppManagerDb;
import p369m0.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class LNd998w {
    public static final MY3jR dUI84 = new MY3jR(null);
    public static SoftReference oZ7qYn = new SoftReference(new HashSet());
    public final JQAVH aXYSYCVY;
    public final Map eLbhX59K;
    public final Context eszJ2B0a;
    public Yb.MY3jR ivfTYNl;
    public AppManagerDb osx7Pl0E;
    public final Lazy zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void aXYSYCVY(boolean z10) {
            synchronized (LNd998w.oZ7qYn) {
                try {
                    HashSet hashSet = (HashSet) LNd998w.oZ7qYn.get();
                    if (hashSet != null) {
                        Iterator it2 = hashSet.iterator();
                        while (it2.hasNext()) {
                            ((Ub.AAnYcst) it2.next()).eszJ2B0a(z10);
                        }
                        Unit unit = Unit.INSTANCE;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public final void eLbhX59K(boolean z10) {
            synchronized (LNd998w.oZ7qYn) {
                try {
                    HashSet hashSet = (HashSet) LNd998w.oZ7qYn.get();
                    if (hashSet != null) {
                        Iterator it2 = hashSet.iterator();
                        while (it2.hasNext()) {
                            ((Ub.AAnYcst) it2.next()).aXYSYCVY(z10);
                        }
                        Unit unit = Unit.INSTANCE;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public final void eszJ2B0a(Ub.AAnYcst aAnYcst) {
            synchronized (LNd998w.oZ7qYn) {
                if (aAnYcst != null) {
                    HashSet hashSet = (HashSet) LNd998w.oZ7qYn.get();
                    if (hashSet != null) {
                        hashSet.add(aAnYcst);
                    }
                }
            }
        }

        public final void zDWsfFRp(Ub.AAnYcst aAnYcst) {
            synchronized (LNd998w.oZ7qYn) {
                if (aAnYcst != null) {
                    HashSet hashSet = (HashSet) LNd998w.oZ7qYn.get();
                    if (hashSet != null) {
                        hashSet.remove(aAnYcst);
                    }
                }
            }
        }

        public MY3jR() {
        }
    }

    public LNd998w(Context context, JQAVH mFirebaseRemoteConfig, Map coreAppKeys) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mFirebaseRemoteConfig, "mFirebaseRemoteConfig");
        Intrinsics.checkNotNullParameter(coreAppKeys, "coreAppKeys");
        this.eszJ2B0a = context;
        this.aXYSYCVY = mFirebaseRemoteConfig;
        this.eLbhX59K = coreAppKeys;
        this.zDWsfFRp = LazyKt.lazy(new Function0() { // from class: Vb.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LNd998w.eLbhX59K(this.njNibPNp);
            }
        });
    }

    public static final AAnYcst eLbhX59K(LNd998w lNd998w) {
        return new AAnYcst(lNd998w.eszJ2B0a, null, lNd998w.aXYSYCVY, lNd998w.eLbhX59K);
    }

    public final Integer dUI84(String key, Integer num) {
        Intrinsics.checkNotNullParameter(key, "key");
        return osx7Pl0E().oZ7qYn(key, num);
    }

    public final Boolean ivfTYNl(String key, Boolean bool) {
        Intrinsics.checkNotNullParameter(key, "key");
        return osx7Pl0E().osx7Pl0E(key, bool);
    }

    public final Long oZ7qYn(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return rjljd6i(key, null);
    }

    public final AAnYcst osx7Pl0E() {
        return (AAnYcst) this.zDWsfFRp.getValue();
    }

    public final void q1ORKN() {
        uTIfLNK0(AppManagerDb.jAM6dcNA(this.eszJ2B0a));
        this.ivfTYNl = zDWsfFRp().rJCQt16();
        AAnYcst aAnYcstOsx7Pl0E = osx7Pl0E();
        Yb.MY3jR mY3jR = this.ivfTYNl;
        if (mY3jR == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appDao");
            mY3jR = null;
        }
        aAnYcstOsx7Pl0E.oyaOvpOs(mY3jR);
    }

    public final String qLLw0g(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        return osx7Pl0E().zDWsfFRp(key, str);
    }

    public final Long rjljd6i(String key, Long l10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return osx7Pl0E().rjljd6i(key, l10);
    }

    public final void uTIfLNK0(AppManagerDb appManagerDb) {
        Intrinsics.checkNotNullParameter(appManagerDb, "<set-?>");
        this.osx7Pl0E = appManagerDb;
    }

    public final AppManagerDb zDWsfFRp() {
        AppManagerDb appManagerDb = this.osx7Pl0E;
        if (appManagerDb != null) {
            return appManagerDb;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appDbManager");
        return null;
    }

    public final String zPJpxWz(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        return osx7Pl0E().zPJpxWz(key, str);
    }
}
