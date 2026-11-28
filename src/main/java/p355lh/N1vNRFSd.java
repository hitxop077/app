package p355lh;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.passbook.utility.BgOcqi;
import net.one97.paytm.passbook.utility.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class N1vNRFSd {
    public static boolean ivfTYNl;
    public static MY3jR osx7Pl0E;
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();
    public static final Lazy aXYSYCVY = LazyKt.lazy(new Function0() { // from class: lh.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Long.valueOf(N1vNRFSd.ivfTYNl());
        }
    });
    public static final Lazy eLbhX59K = LazyKt.lazy(new Function0() { // from class: lh.RFQ3AA8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Long.valueOf(N1vNRFSd.osx7Pl0E());
        }
    });
    public static final Lazy zDWsfFRp = LazyKt.lazy(new Function0() { // from class: lh.LNd998w
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return N1vNRFSd.uTIfLNK0();
        }
    });
    public static final p355lh.MY3jR dUI84 = new p355lh.MY3jR();
    public static final int oZ7qYn = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        TxnSwipeItem("txn_swipe_item"),
        MonthlySpend("monthly_spend"),
        ThreeDotMenu("three_dot_menu");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String label;

        MY3jR(String str) {
            this.label = str;
        }

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }

        public final String getLabel() {
            return this.label;
        }
    }

    public static final long ivfTYNl() {
        return GTMLoader.eszJ2B0a.jdF33N();
    }

    public static final long osx7Pl0E() {
        return GTMLoader.eszJ2B0a.gA0EO();
    }

    public static final List uTIfLNK0() {
        List listSplit$default = StringsKt.split$default((CharSequence) GTMLoader.eszJ2B0a.wtGiK9b(), new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) it2.next()).toString());
        }
        return arrayList;
    }

    public final long dUI84() {
        return ((Number) aXYSYCVY.getValue()).longValue();
    }

    public final long oZ7qYn() {
        return ((Number) eLbhX59K.getValue()).longValue();
    }

    public final void q1ORKN(MY3jR feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        Objects.toString(osx7Pl0E);
        Objects.toString(feature);
        dUI84.zDWsfFRp(feature);
        yxejkub(feature);
    }

    public final void qLLw0g(MY3jR feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        Objects.toString(osx7Pl0E);
        Objects.toString(feature);
        ivfTYNl = true;
        yxejkub(feature);
    }

    public final List rjljd6i() {
        return (List) zDWsfFRp.getValue();
    }

    public final boolean uYRSwDm(MY3jR feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        Objects.toString(feature);
        boolean z10 = !ivfTYNl && osx7Pl0E == feature;
        if (z10) {
            ivfTYNl = true;
        }
        return z10;
    }

    public final void yxejkub(MY3jR mY3jR) {
        Objects.toString(osx7Pl0E);
        Objects.toString(mY3jR);
        p355lh.MY3jR mY3jR2 = dUI84;
        mY3jR2.eLbhX59K(mY3jR, BgOcqi.eszJ2B0a.eszJ2B0a() + ((mY3jR2.aXYSYCVY(mY3jR) ? oZ7qYn() : dUI84()) * 60000));
        Objects.toString(mY3jR);
    }

    public final MY3jR zDWsfFRp() {
        Objects.toString(osx7Pl0E);
        if (ivfTYNl) {
            return null;
        }
        for (String str : rjljd6i()) {
            MY3jR mY3jR = MY3jR.TxnSwipeItem;
            if (!Intrinsics.areEqual(str, mY3jR.getLabel())) {
                mY3jR = MY3jR.MonthlySpend;
                if (!Intrinsics.areEqual(str, mY3jR.getLabel())) {
                    mY3jR = MY3jR.ThreeDotMenu;
                    if (!Intrinsics.areEqual(str, mY3jR.getLabel())) {
                        mY3jR = null;
                    }
                }
            }
            if (mY3jR != null) {
                long jEszJ2B0a = dUI84.eszJ2B0a(mY3jR);
                if (jEszJ2B0a == -1 || BgOcqi.eszJ2B0a.eszJ2B0a() >= jEszJ2B0a) {
                    mY3jR.toString();
                    return mY3jR;
                }
            }
        }
        return null;
    }

    public final void zPJpxWz() {
        MY3jR mY3jRZDWsfFRp = !ivfTYNl ? zDWsfFRp() : null;
        osx7Pl0E = mY3jRZDWsfFRp;
        List listRjljd6i = rjljd6i();
        dUI84();
        oZ7qYn();
        Objects.toString(mY3jRZDWsfFRp);
        Objects.toString(listRjljd6i);
    }
}
