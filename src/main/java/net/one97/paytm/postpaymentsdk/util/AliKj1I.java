package net.one97.paytm.postpaymentsdk.util;

import android.content.Context;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener;
import net.one97.paytm.postpaymentsdk.helper.PostPaymentAppCommunicator;
import net.one97.paytm.postpaymentsdk.model.CTA;
import net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel;
import net.one97.paytm.postpaymentsdk.model.p002enum.TransactionStatus;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AliKj1I {
    public static final AliKj1I eszJ2B0a = new AliKj1I();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final String eszJ2B0a;
        public final String ivfTYNl;
        public final String zDWsfFRp;

        public AAnYcst(String cm2, String cm1, String cm3, String cm4, String em2) {
            Intrinsics.checkNotNullParameter(cm2, "cm");
            Intrinsics.checkNotNullParameter(cm1, "cm1");
            Intrinsics.checkNotNullParameter(cm3, "cm2");
            Intrinsics.checkNotNullParameter(cm4, "cm3");
            Intrinsics.checkNotNullParameter(em2, "em");
            this.eszJ2B0a = cm2;
            this.aXYSYCVY = cm1;
            this.eLbhX59K = cm3;
            this.zDWsfFRp = cm4;
            this.ivfTYNl = em2;
        }

        public final String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final String eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, aAnYcst.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, aAnYcst.ivfTYNl);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode();
        }

        public final String ivfTYNl() {
            return this.ivfTYNl;
        }

        public String toString() {
            return "PpsVerdictLine(cm=" + this.eszJ2B0a + ", cm1=" + this.aXYSYCVY + ", cm2=" + this.eLbhX59K + ", cm3=" + this.zDWsfFRp + ", em=" + this.ivfTYNl + ")";
        }

        public final String zDWsfFRp() {
            return this.zDWsfFRp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        UPDATE_UI_DATA("update_ui_data"),
        SILENT_ENRICH("silent_enrich"),
        ANIMATION_TICK("animation_tick"),
        ANIMATION_DISMISS("animation_dismiss");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String token;

        MY3jR(String str) {
            this.token = str;
        }

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }

        public final String getToken() {
            return this.token;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[TransactionStatus.values().length];
            try {
                iArr[TransactionStatus.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TransactionStatus.FAILURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TransactionStatus.DEEMED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TransactionStatus.PENDING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TransactionStatus.PROCESSING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[MY3jR.values().length];
            try {
                iArr2[MY3jR.SILENT_ENRICH.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[MY3jR.ANIMATION_TICK.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[MY3jR.UPDATE_UI_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[MY3jR.ANIMATION_DISMISS.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            aXYSYCVY = iArr2;
        }
    }

    public static /* synthetic */ void zDWsfFRp(AliKj1I aliKj1I, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel, MY3jR mY3jR, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        aliKj1I.eLbhX59K(postPaymentTransactionUIDataModel, mY3jR, z10);
    }

    public final String aXYSYCVY(TransactionStatus transactionStatus) {
        int i10 = RFQ3AA8.eszJ2B0a[transactionStatus.ordinal()];
        if (i10 == 1) {
            return "success";
        }
        if (i10 == 2 || i10 == 3) {
            return "fail";
        }
        if (i10 == 4) {
            return "pending";
        }
        if (i10 == 5) {
            return "processing";
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void eLbhX59K(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel, MY3jR event, boolean z10) {
        Context applicationContext;
        Intrinsics.checkNotNullParameter(event, "event");
        if (postPaymentTransactionUIDataModel == null) {
            return;
        }
        try {
            IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
            if (ppsListener != null && (applicationContext = ppsListener.getApplicationContext()) != null) {
                AAnYcst aAnYcstEszJ2B0a = eszJ2B0a(postPaymentTransactionUIDataModel, event, z10);
                net.one97.paytm.postpaymentsdk.util.RFQ3AA8.eszJ2B0a.ivfTYNl(applicationContext, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_UI_UPDATE, aAnYcstEszJ2B0a.eszJ2B0a(), aAnYcstEszJ2B0a.aXYSYCVY(), aAnYcstEszJ2B0a.eLbhX59K(), aAnYcstEszJ2B0a.zDWsfFRp(), aAnYcstEszJ2B0a.ivfTYNl(), postPaymentTransactionUIDataModel);
            }
        } catch (Exception unused) {
        }
    }

    public final AAnYcst eszJ2B0a(PostPaymentTransactionUIDataModel model, MY3jR event, boolean z10) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(event, "event");
        String txnId = model.getTxnId();
        if (txnId == null) {
            txnId = "";
        }
        String str = txnId;
        String strOsx7Pl0E = osx7Pl0E(model.getTxnStatus());
        ArrayList<CTA> ctaList = model.getCtaList();
        return new AAnYcst(str, strOsx7Pl0E, (ctaList == null || ctaList.isEmpty()) ? "cta_not_exist" : "cta_exist", ivfTYNl(model.getTxnStatus(), event, z10), "post_payment_verdict|" + event.getToken());
    }

    public final String ivfTYNl(TransactionStatus transactionStatus, MY3jR mY3jR, boolean z10) {
        int i10 = RFQ3AA8.aXYSYCVY[mY3jR.ordinal()];
        if (i10 == 1 || i10 == 2) {
            return "rive";
        }
        if (i10 == 3) {
            return z10 ? "rive" : aXYSYCVY(transactionStatus);
        }
        if (i10 == 4) {
            return aXYSYCVY(transactionStatus);
        }
        throw new NoWhenBranchMatchedException();
    }

    public final String osx7Pl0E(TransactionStatus transactionStatus) {
        int i10 = RFQ3AA8.eszJ2B0a[transactionStatus.ordinal()];
        if (i10 == 1) {
            return "success";
        }
        if (i10 == 2 || i10 == 3) {
            return "fail";
        }
        if (i10 == 4 || i10 == 5) {
            return "pending";
        }
        throw new NoWhenBranchMatchedException();
    }
}
