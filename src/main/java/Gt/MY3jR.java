package Gt;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class MY3jR extends Ft.MY3jR {
    public final LNd998w aXYSYCVY;
    public final AtomicInteger eszJ2B0a;

    /* JADX INFO: renamed from: Gt.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class C0065MY3jR {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eLbhX59K;
        public static final /* synthetic */ int[] eszJ2B0a;
        public static final /* synthetic */ int[] zDWsfFRp;

        static {
            int[] iArr = new int[Ft.MY3jR.AAnYcst.values().length];
            zDWsfFRp = iArr;
            try {
                iArr[Ft.MY3jR.AAnYcst.CRONET_SOURCE_STATICALLY_LINKED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                zDWsfFRp[Ft.MY3jR.AAnYcst.CRONET_SOURCE_PLAY_SERVICES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                zDWsfFRp[Ft.MY3jR.AAnYcst.CRONET_SOURCE_FALLBACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                zDWsfFRp[Ft.MY3jR.AAnYcst.CRONET_SOURCE_PLATFORM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                zDWsfFRp[Ft.MY3jR.AAnYcst.CRONET_SOURCE_UNSPECIFIED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[Ft.RFQ3AA8.values().length];
            eLbhX59K = iArr2;
            try {
                iArr2[Ft.RFQ3AA8.SUCCEEDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                eLbhX59K[Ft.RFQ3AA8.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                eLbhX59K[Ft.RFQ3AA8.CANCELLED.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            int[] iArr3 = new int[Ft.MY3jR.C0050MY3jR.EnumC0051MY3jR.values().length];
            aXYSYCVY = iArr3;
            try {
                iArr3[Ft.MY3jR.C0050MY3jR.EnumC0051MY3jR.API.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                aXYSYCVY[Ft.MY3jR.C0050MY3jR.EnumC0051MY3jR.IMPL.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            int[] iArr4 = new int[Ft.AAnYcst.values().length];
            eszJ2B0a = iArr4;
            try {
                iArr4[Ft.AAnYcst.NETWORK.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                eszJ2B0a[Ft.AAnYcst.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public MY3jR(int i10) {
        this(new LNd998w(i10));
    }

    public static int aXYSYCVY(Ft.MY3jR.C0050MY3jR.EnumC0051MY3jR enumC0051MY3jR) {
        int i10 = C0065MY3jR.aXYSYCVY[enumC0051MY3jR.ordinal()];
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2) {
                return 0;
            }
        }
        return i11;
    }

    public static int eLbhX59K(Ft.MY3jR.AAnYcst aAnYcst) {
        int i10 = C0065MY3jR.zDWsfFRp[aAnYcst.ordinal()];
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2) {
                i11 = 3;
                if (i10 != 3) {
                    i11 = 4;
                    if (i10 != 4) {
                        return 0;
                    }
                }
            }
        }
        return i11;
    }

    @Override // Ft.MY3jR
    public void eszJ2B0a(Ft.MY3jR.C0050MY3jR c0050MY3jR) {
        Ct.MY3jR mY3jREszJ2B0a = Ct.MY3jR.eszJ2B0a("CronetLoggerImpl#logCronetEngineBuilderInitializedInfo");
        try {
            long j10 = c0050MY3jR.eszJ2B0a;
            int iAXYSYCVY = aXYSYCVY(c0050MY3jR.aXYSYCVY);
            int i10 = c0050MY3jR.eLbhX59K;
            int iELbhX59K = eLbhX59K(c0050MY3jR.zDWsfFRp);
            int value = RFQ3AA8.fromBoolean(c0050MY3jR.ivfTYNl).getValue();
            int iAXYSYCVY2 = c0050MY3jR.osx7Pl0E.aXYSYCVY();
            int iELbhX59K2 = c0050MY3jR.osx7Pl0E.eLbhX59K();
            int iEszJ2B0a = c0050MY3jR.osx7Pl0E.eszJ2B0a();
            int iZDWsfFRp = c0050MY3jR.osx7Pl0E.zDWsfFRp();
            Ft.MY3jR.RFQ3AA8 rfq3aa8 = c0050MY3jR.dUI84;
            int iAXYSYCVY3 = rfq3aa8 == null ? -1 : rfq3aa8.aXYSYCVY();
            Ft.MY3jR.RFQ3AA8 rfq3aa9 = c0050MY3jR.dUI84;
            int iELbhX59K3 = rfq3aa9 == null ? -1 : rfq3aa9.eLbhX59K();
            Ft.MY3jR.RFQ3AA8 rfq3aa10 = c0050MY3jR.dUI84;
            int iEszJ2B0a2 = rfq3aa10 == null ? -1 : rfq3aa10.eszJ2B0a();
            Ft.MY3jR.RFQ3AA8 rfq3aa11 = c0050MY3jR.dUI84;
            AAnYcst.eszJ2B0a(762, j10, iAXYSYCVY, i10, iELbhX59K, value, iAXYSYCVY2, iELbhX59K2, iEszJ2B0a, iZDWsfFRp, iAXYSYCVY3, iELbhX59K3, iEszJ2B0a2, rfq3aa11 == null ? -1 : rfq3aa11.zDWsfFRp(), c0050MY3jR.oZ7qYn);
            if (mY3jREszJ2B0a != null) {
                mY3jREszJ2B0a.close();
            }
        } catch (Throwable th2) {
            if (mY3jREszJ2B0a == null) {
                throw th2;
            }
            try {
                mY3jREszJ2B0a.close();
                throw th2;
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
                throw th2;
            }
        }
    }

    public MY3jR(LNd998w lNd998w) {
        this.eszJ2B0a = new AtomicInteger();
        this.aXYSYCVY = lNd998w;
    }
}
