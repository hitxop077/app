package gr61j;

import android.view.View;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class U080F {
    public static final MY3jR osx7Pl0E = new MY3jR(null);
    public List aXYSYCVY;
    public final List eLbhX59K;
    public List eszJ2B0a;
    public final List ivfTYNl;
    public final List zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public U080F eszJ2B0a;

        public final void aXYSYCVY(U080F u080f) {
            this.eszJ2B0a = u080f;
        }

        public final U080F eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AAnYcst aXYSYCVY(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            View viewELbhX59K = eLbhX59K(view);
            int i10 = VI3TfJlk.metricsStateHolder;
            Object tag = viewELbhX59K.getTag(i10);
            if (tag == null) {
                tag = new AAnYcst();
                viewELbhX59K.setTag(i10, tag);
            }
            return (AAnYcst) tag;
        }

        public final View eLbhX59K(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            ViewParent parent = view.getParent();
            while (parent instanceof View) {
                view = parent;
                parent = view.getParent();
            }
            return view;
        }

        public final AAnYcst eszJ2B0a(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            AAnYcst aAnYcstAXYSYCVY = aXYSYCVY(view);
            if (aAnYcstAXYSYCVY.eszJ2B0a() == null) {
                aAnYcstAXYSYCVY.aXYSYCVY(new U080F(null));
            }
            return aAnYcstAXYSYCVY;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public long aXYSYCVY;
        public Gyx10a eLbhX59K;
        public long eszJ2B0a;

        public RFQ3AA8(long j10, long j11, Gyx10a state) {
            Intrinsics.checkNotNullParameter(state, "state");
            this.eszJ2B0a = j10;
            this.aXYSYCVY = j11;
            this.eLbhX59K = state;
        }

        public final long aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final long eLbhX59K() {
            return this.aXYSYCVY;
        }

        public final Gyx10a eszJ2B0a() {
            return this.eLbhX59K;
        }

        public final void ivfTYNl(long j10) {
            this.eszJ2B0a = j10;
        }

        public final void osx7Pl0E(long j10) {
            this.aXYSYCVY = j10;
        }

        public final void zDWsfFRp(Gyx10a gyx10a) {
            Intrinsics.checkNotNullParameter(gyx10a, "<set-?>");
            this.eLbhX59K = gyx10a;
        }
    }

    public /* synthetic */ U080F(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final void aXYSYCVY() {
        synchronized (this.aXYSYCVY) {
            try {
                for (int size = this.aXYSYCVY.size() - 1; -1 < size; size--) {
                    if (((RFQ3AA8) this.aXYSYCVY.get(size)).eLbhX59K() != -1) {
                        dUI84((RFQ3AA8) this.aXYSYCVY.remove(size));
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void dUI84(RFQ3AA8 stateData) {
        Intrinsics.checkNotNullParameter(stateData, "stateData");
        synchronized (this.ivfTYNl) {
            try {
                this.ivfTYNl.add(stateData);
            } catch (OutOfMemoryError unused) {
                this.ivfTYNl.clear();
                this.ivfTYNl.add(stateData);
            }
        }
    }

    public final void eLbhX59K(long j10, long j11, List frameStates) {
        Intrinsics.checkNotNullParameter(frameStates, "frameStates");
        synchronized (this.aXYSYCVY) {
            frameStates.clear();
            eszJ2B0a(j10, j11, frameStates, this.eszJ2B0a);
            eszJ2B0a(j10, j11, frameStates, this.aXYSYCVY);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void eszJ2B0a(long j10, long j11, List list, List list2) {
        int size = list2.size() - 1;
        if (size >= 0) {
            while (true) {
                int i10 = size - 1;
                RFQ3AA8 rfq3aa8 = (RFQ3AA8) list2.get(size);
                if (rfq3aa8.eLbhX59K() > 0 && rfq3aa8.eLbhX59K() < j10) {
                    dUI84((RFQ3AA8) list2.remove(size));
                } else if (rfq3aa8.aXYSYCVY() < j11) {
                    this.eLbhX59K.add(rfq3aa8);
                    if (Intrinsics.areEqual(list2, this.aXYSYCVY) && rfq3aa8.eLbhX59K() == -1) {
                        rfq3aa8.osx7Pl0E(System.nanoTime());
                    }
                }
                if (i10 < 0) {
                    break;
                } else {
                    size = i10;
                }
            }
        }
        if (this.eLbhX59K.size() > 0) {
            int size2 = this.eLbhX59K.size();
            for (int i11 = 0; i11 < size2; i11++) {
                if (!this.zDWsfFRp.contains(Integer.valueOf(i11))) {
                    RFQ3AA8 rfq3aa9 = (RFQ3AA8) this.eLbhX59K.get(i11);
                    int size3 = this.eLbhX59K.size();
                    for (int i12 = i11 + 1; i12 < size3; i12++) {
                        RFQ3AA8 rfq3aa10 = (RFQ3AA8) this.eLbhX59K.get(i12);
                        if (Intrinsics.areEqual(rfq3aa9.eszJ2B0a().eszJ2B0a(), rfq3aa10.eszJ2B0a().eszJ2B0a())) {
                            if (rfq3aa9.aXYSYCVY() < rfq3aa10.aXYSYCVY()) {
                                this.zDWsfFRp.add(Integer.valueOf(i11));
                            } else {
                                this.zDWsfFRp.add(Integer.valueOf(i12));
                            }
                        }
                    }
                }
            }
            for (int size4 = this.zDWsfFRp.size() - 1; -1 < size4; size4--) {
                this.eLbhX59K.remove(((Number) this.zDWsfFRp.get(size4)).intValue());
            }
            int size5 = this.eLbhX59K.size();
            for (int i13 = 0; i13 < size5; i13++) {
                list.add(((RFQ3AA8) this.eLbhX59K.get(i13)).eszJ2B0a());
            }
            this.eLbhX59K.clear();
            this.zDWsfFRp.clear();
        }
    }

    public final void ivfTYNl(String str, List list, long j10) {
        synchronized (this.aXYSYCVY) {
            try {
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    RFQ3AA8 rfq3aa8 = (RFQ3AA8) list.get(i10);
                    if (Intrinsics.areEqual(rfq3aa8.eszJ2B0a().eszJ2B0a(), str) && rfq3aa8.eLbhX59K() < 0) {
                        rfq3aa8.osx7Pl0E(j10);
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void osx7Pl0E(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        synchronized (this.aXYSYCVY) {
            long jNanoTime = System.nanoTime();
            ivfTYNl(key, this.eszJ2B0a, jNanoTime);
            this.eszJ2B0a.add(zDWsfFRp(jNanoTime, -1L, new Gyx10a(key, value)));
        }
    }

    public final RFQ3AA8 zDWsfFRp(long j10, long j11, Gyx10a state) {
        Intrinsics.checkNotNullParameter(state, "state");
        synchronized (this.ivfTYNl) {
            if (this.ivfTYNl.isEmpty()) {
                return new RFQ3AA8(j10, j11, state);
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.ivfTYNl.remove(0);
            rfq3aa8.ivfTYNl(j10);
            rfq3aa8.osx7Pl0E(j11);
            rfq3aa8.zDWsfFRp(state);
            return rfq3aa8;
        }
    }

    public U080F() {
        this.eszJ2B0a = new ArrayList();
        this.aXYSYCVY = new ArrayList();
        this.eLbhX59K = new ArrayList();
        this.zDWsfFRp = new ArrayList();
        this.ivfTYNl = new ArrayList();
    }
}
