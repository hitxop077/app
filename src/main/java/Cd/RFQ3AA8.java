package Cd;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class RFQ3AA8 implements N1vNRFSd {
    public final Ed.RFQ3AA8 aXYSYCVY;
    public final AAnYcst eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Dd.RFQ3AA8.values().length];
            try {
                iArr[Dd.RFQ3AA8.RESET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Dd.RFQ3AA8.SKIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    public RFQ3AA8(AAnYcst manager, Ed.RFQ3AA8 provider) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.eszJ2B0a = manager;
        this.aXYSYCVY = provider;
    }

    public final void aXYSYCVY(Dd.MY3jR mY3jR) {
        Collection collectionEmptyList;
        Collection collectionEmptyList2;
        Ed.MY3jR mY3jR2 = Ed.MY3jR.eszJ2B0a;
        String strAXYSYCVY = mY3jR2.aXYSYCVY(mY3jR.ivfTYNl(), this.aXYSYCVY);
        String strEszJ2B0a = mY3jR2.eszJ2B0a(mY3jR.ivfTYNl(), this.aXYSYCVY);
        long jELbhX59K = mY3jR2.eLbhX59K(mY3jR.ivfTYNl(), this.aXYSYCVY);
        long jELbhX59K2 = mY3jR.eLbhX59K() - mY3jR.zDWsfFRp();
        if (strAXYSYCVY.length() > 0) {
            List listSplit$default = StringsKt.split$default((CharSequence) strAXYSYCVY, new String[]{","}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it2 = listSplit$default.iterator();
            while (it2.hasNext()) {
                arrayList.add(StringsKt.trim((CharSequence) it2.next()).toString());
            }
            collectionEmptyList = new ArrayList();
            for (Object obj : arrayList) {
                if (((String) obj).length() > 0) {
                    collectionEmptyList.add(obj);
                }
            }
        } else {
            collectionEmptyList = CollectionsKt.emptyList();
        }
        if (strEszJ2B0a.length() > 0) {
            List listSplit$default2 = StringsKt.split$default((CharSequence) strEszJ2B0a, new String[]{","}, false, 0, 6, (Object) null);
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default2, 10));
            Iterator it3 = listSplit$default2.iterator();
            while (it3.hasNext()) {
                arrayList2.add(StringsKt.trim((CharSequence) it3.next()).toString());
            }
            collectionEmptyList2 = new ArrayList();
            for (Object obj2 : arrayList2) {
                if (((String) obj2).length() > 0) {
                    collectionEmptyList2.add(obj2);
                }
            }
        } else {
            collectionEmptyList2 = CollectionsKt.emptyList();
        }
        this.aXYSYCVY.eszJ2B0a("[AppReset] Reset Config Summary: pages=" + collectionEmptyList + ", aids=" + collectionEmptyList2 + ", windowTime=" + jELbhX59K + "ms, elapsedTime=" + jELbhX59K2 + "ms");
    }

    @Override // Cd.N1vNRFSd
    public void eszJ2B0a(Dd.MY3jR context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.aXYSYCVY.eszJ2B0a("[AppReset] Entry: AppResetContext(isFirstLaunch=" + context.ivfTYNl().osx7Pl0E() + ", hasAfterHomeSettleExecuted=" + context.ivfTYNl().zDWsfFRp() + ", isDeepLinkLaunch=" + context.ivfTYNl().ivfTYNl() + ", lastBackgroundTime=" + context.zDWsfFRp() + ", currentTime=" + context.eLbhX59K() + ", currentPageName=" + context.aXYSYCVY() + ", aid=" + context.eszJ2B0a() + ")");
        Dd.AAnYcst aAnYcstOsx7Pl0E = this.eszJ2B0a.osx7Pl0E(context);
        Ed.RFQ3AA8 rfq3aa8 = this.aXYSYCVY;
        Dd.RFQ3AA8 rfq3aa8AXYSYCVY = aAnYcstOsx7Pl0E.aXYSYCVY();
        String strEszJ2B0a = aAnYcstOsx7Pl0E.eszJ2B0a();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[AppReset] Decision: ");
        sb2.append(rfq3aa8AXYSYCVY);
        sb2.append(" - ");
        sb2.append(strEszJ2B0a);
        rfq3aa8.eszJ2B0a(sb2.toString());
        aXYSYCVY(context);
        int i10 = MY3jR.eszJ2B0a[aAnYcstOsx7Pl0E.aXYSYCVY().ordinal()];
        if (i10 == 1) {
            this.aXYSYCVY.eszJ2B0a("[AppReset] Action: Executing reset to home");
            this.aXYSYCVY.eLbhX59K(context.ivfTYNl());
            Dd.N1vNRFSd n1vNRFSdDUI84 = this.aXYSYCVY.dUI84(context.ivfTYNl());
            if (n1vNRFSdDUI84 != null) {
                Map mapEszJ2B0a = Cd.MY3jR.eszJ2B0a.eszJ2B0a(n1vNRFSdDUI84.aXYSYCVY(), n1vNRFSdDUI84.eszJ2B0a());
                this.aXYSYCVY.eszJ2B0a("[AppReset] Analytics: Sending event 'home_reset' with payload: " + mapEszJ2B0a);
                this.aXYSYCVY.aXYSYCVY("home_reset", mapEszJ2B0a, context.ivfTYNl());
            } else {
                this.aXYSYCVY.eszJ2B0a("[AppReset] Analytics: Skipping - home data not available");
            }
        } else {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            this.aXYSYCVY.eszJ2B0a("[AppReset] Action: Skipping reset");
        }
        this.aXYSYCVY.osx7Pl0E("Natural Reset", context.ivfTYNl());
    }
}
