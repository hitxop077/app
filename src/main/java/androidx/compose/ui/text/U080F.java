package androidx.compose.ui.text;

import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class U080F implements Jg4Z0Io9 {
    public final List aXYSYCVY;
    public final Lazy eLbhX59K;
    public final LNd998w eszJ2B0a;
    public final List ivfTYNl;
    public final Lazy zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function0 {
        public AAnYcst() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            Object obj;
            Jg4Z0Io9 jg4Z0Io9AXYSYCVY;
            List listOsx7Pl0E = U080F.this.osx7Pl0E();
            if (listOsx7Pl0E.isEmpty()) {
                obj = null;
            } else {
                Object obj2 = listOsx7Pl0E.get(0);
                float fEszJ2B0a = ((JmXmcSi) obj2).aXYSYCVY().eszJ2B0a();
                int lastIndex = CollectionsKt.getLastIndex(listOsx7Pl0E);
                int i10 = 1;
                if (1 <= lastIndex) {
                    while (true) {
                        Object obj3 = listOsx7Pl0E.get(i10);
                        float fEszJ2B0a2 = ((JmXmcSi) obj3).aXYSYCVY().eszJ2B0a();
                        if (Float.compare(fEszJ2B0a, fEszJ2B0a2) < 0) {
                            obj2 = obj3;
                            fEszJ2B0a = fEszJ2B0a2;
                        }
                        if (i10 == lastIndex) {
                            break;
                        }
                        i10++;
                    }
                }
                obj = obj2;
            }
            JmXmcSi jmXmcSi = (JmXmcSi) obj;
            return Float.valueOf((jmXmcSi == null || (jg4Z0Io9AXYSYCVY = jmXmcSi.aXYSYCVY()) == null) ? 0.0f : jg4Z0Io9AXYSYCVY.eszJ2B0a());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            Object obj;
            Jg4Z0Io9 jg4Z0Io9AXYSYCVY;
            List listOsx7Pl0E = U080F.this.osx7Pl0E();
            if (listOsx7Pl0E.isEmpty()) {
                obj = null;
            } else {
                Object obj2 = listOsx7Pl0E.get(0);
                float fAXYSYCVY = ((JmXmcSi) obj2).aXYSYCVY().aXYSYCVY();
                int lastIndex = CollectionsKt.getLastIndex(listOsx7Pl0E);
                int i10 = 1;
                if (1 <= lastIndex) {
                    while (true) {
                        Object obj3 = listOsx7Pl0E.get(i10);
                        float fAXYSYCVY2 = ((JmXmcSi) obj3).aXYSYCVY().aXYSYCVY();
                        if (Float.compare(fAXYSYCVY, fAXYSYCVY2) < 0) {
                            obj2 = obj3;
                            fAXYSYCVY = fAXYSYCVY2;
                        }
                        if (i10 == lastIndex) {
                            break;
                        }
                        i10++;
                    }
                }
                obj = obj2;
            }
            JmXmcSi jmXmcSi = (JmXmcSi) obj;
            return Float.valueOf((jmXmcSi == null || (jg4Z0Io9AXYSYCVY = jmXmcSi.aXYSYCVY()) == null) ? 0.0f : jg4Z0Io9AXYSYCVY.aXYSYCVY());
        }
    }

    public U080F(LNd998w lNd998w, ZTkvew3 zTkvew3, List list, fxz8mb.LNd998w lNd998w2, androidx.compose.ui.text.font.VI3TfJlk.AAnYcst aAnYcst) {
        this.eszJ2B0a = lNd998w;
        this.aXYSYCVY = list;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.eLbhX59K = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new AAnYcst());
        this.zDWsfFRp = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new MY3jR());
        LksRT6 lksRT6ANB31q = zTkvew3.aNB31q();
        List listUTIfLNK0 = N1vNRFSd.uTIfLNK0(lNd998w, lksRT6ANB31q);
        ArrayList arrayList = new ArrayList(listUTIfLNK0.size());
        int size = listUTIfLNK0.size();
        for (int i10 = 0; i10 < size; i10++) {
            LNd998w.RFQ3AA8 rfq3aa8 = (LNd998w.RFQ3AA8) listUTIfLNK0.get(i10);
            LNd998w lNd998wUYRSwDm = N1vNRFSd.uYRSwDm(lNd998w, rfq3aa8.osx7Pl0E(), rfq3aa8.zDWsfFRp());
            arrayList.add(new JmXmcSi(XR9Xco.eszJ2B0a(lNd998wUYRSwDm.qLLw0g(), zTkvew3.f4bPf(oZ7qYn((LksRT6) rfq3aa8.ivfTYNl(), lksRT6ANB31q)), lNd998wUYRSwDm.dUI84(), VI3TfJlk.aXYSYCVY(dUI84(), rfq3aa8.osx7Pl0E(), rfq3aa8.zDWsfFRp()), lNd998w2, aAnYcst), rfq3aa8.osx7Pl0E(), rfq3aa8.zDWsfFRp()));
        }
        this.ivfTYNl = arrayList;
    }

    @Override // androidx.compose.ui.text.Jg4Z0Io9
    public float aXYSYCVY() {
        return ((Number) this.zDWsfFRp.getValue()).floatValue();
    }

    public final List dUI84() {
        return this.aXYSYCVY;
    }

    @Override // androidx.compose.ui.text.Jg4Z0Io9
    public boolean eLbhX59K() {
        List list = this.ivfTYNl;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((JmXmcSi) list.get(i10)).aXYSYCVY().eLbhX59K()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.text.Jg4Z0Io9
    public float eszJ2B0a() {
        return ((Number) this.eLbhX59K.getValue()).floatValue();
    }

    public final LNd998w ivfTYNl() {
        return this.eszJ2B0a;
    }

    public final LksRT6 oZ7qYn(LksRT6 lksRT6, LksRT6 lksRT7) {
        return !androidx.compose.ui.text.style.Bv3FS.zPJpxWz(lksRT6.rjljd6i(), androidx.compose.ui.text.style.Bv3FS.aXYSYCVY.osx7Pl0E()) ? lksRT6 : LksRT6.aXYSYCVY(lksRT6, 0, lksRT7.rjljd6i(), 0L, null, null, null, 0, 0, null, 509, null);
    }

    public final List osx7Pl0E() {
        return this.ivfTYNl;
    }
}
