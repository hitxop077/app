package net.one97.paytm.moneytransfer.base.helper;

import android.content.Context;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.moneytransfer.MoneyTransferImplProvider;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class SvaBAkIt {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final int eLbhX59K = 8;
    public static Ce.MY3jR ivfTYNl;
    public static SvaBAkIt zDWsfFRp;
    public RFQ3AA8 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SvaBAkIt aXYSYCVY() {
            if (SvaBAkIt.zDWsfFRp == null) {
                try {
                    MoneyTransferImplProvider.Companion companion = MoneyTransferImplProvider.INSTANCE;
                    Object objNewInstance = MoneyTransferImplProvider.class.newInstance();
                    Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type net.one97.paytm.moneytransfer.base.helper.IMTListener");
                    zDWsfFRp((RFQ3AA8) objNewInstance);
                } catch (Exception e10) {
                    net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
                }
            }
            SvaBAkIt svaBAkIt = SvaBAkIt.zDWsfFRp;
            Intrinsics.checkNotNull(svaBAkIt);
            return svaBAkIt;
        }

        public final RFQ3AA8 eLbhX59K() {
            RFQ3AA8 rfq3aa8 = aXYSYCVY().eszJ2B0a;
            if (rfq3aa8 != null) {
                return rfq3aa8;
            }
            Intrinsics.throwUninitializedPropertyAccessException("IMTListener");
            return null;
        }

        public final Ce.MY3jR eszJ2B0a() {
            Ce.MY3jR mY3jR = SvaBAkIt.ivfTYNl;
            if (mY3jR != null) {
                return mY3jR;
            }
            Intrinsics.throwUninitializedPropertyAccessException("appComponent");
            return null;
        }

        public final void ivfTYNl(RFQ3AA8 rfq3aa8) {
            try {
                net.one97.paytm.moneytransfer.base.helper.MY3jR.aXYSYCVY.eszJ2B0a(rfq3aa8.getApplication());
            } catch (Exception e10) {
                net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
            }
        }

        public final void osx7Pl0E() {
            Ce.AAnYcst.C0018AAnYcst c0018AAnYcstEszJ2B0a = Ce.AAnYcst.eszJ2B0a();
            SvaBAkIt svaBAkIt = SvaBAkIt.zDWsfFRp;
            Intrinsics.checkNotNull(svaBAkIt);
            RFQ3AA8 rfq3aa8 = svaBAkIt.eszJ2B0a;
            RFQ3AA8 rfq3aa9 = null;
            if (rfq3aa8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("IMTListener");
                rfq3aa8 = null;
            }
            Context applicationContext = rfq3aa8.getApplicationContext();
            SvaBAkIt svaBAkIt2 = SvaBAkIt.zDWsfFRp;
            Intrinsics.checkNotNull(svaBAkIt2);
            RFQ3AA8 rfq3aa10 = svaBAkIt2.eszJ2B0a;
            if (rfq3aa10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("IMTListener");
            } else {
                rfq3aa9 = rfq3aa10;
            }
            SvaBAkIt.ivfTYNl = c0018AAnYcstEszJ2B0a.eszJ2B0a(new De.MY3jR(applicationContext, rfq3aa9.getApplication())).aXYSYCVY();
        }

        public final void zDWsfFRp(RFQ3AA8 listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            if (SvaBAkIt.zDWsfFRp == null) {
                SvaBAkIt.zDWsfFRp = new SvaBAkIt();
                SvaBAkIt svaBAkIt = SvaBAkIt.zDWsfFRp;
                Intrinsics.checkNotNull(svaBAkIt);
                svaBAkIt.eszJ2B0a = listener;
            }
            osx7Pl0E();
            ivfTYNl(listener);
        }

        public MY3jR() {
        }
    }

    public static final RFQ3AA8 dUI84() {
        return aXYSYCVY.eLbhX59K();
    }
}
