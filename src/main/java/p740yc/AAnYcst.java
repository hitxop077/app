package p740yc;

import android.content.Context;
import android.content.res.Resources;
import net.one97.paytm.homepage.utils.Lx1jI;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.SFJsonObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public interface AAnYcst {
    public static final Long eszJ2B0a = 60000L;
    public static final Long aXYSYCVY = 500L;
    public static final Long eLbhX59K = -1L;
    public static final Long zDWsfFRp = 0L;

    /* JADX INFO: renamed from: yc.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public enum EnumC2360AAnYcst {
        PAY,
        DECLINE,
        BLOCK
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum LNd998w {
        COLLECT(1),
        PAYMENTNOTIFICATION(2),
        POPUP_REMINDER(3);

        private final int value;

        LNd998w(int i10) {
            this.value = i10;
        }

        public int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public enum MY3jR {
        DARK_DOODLE_HOME,
        DOODLE_HOME,
        DARK_DOODLE_BOTTOM_HOME,
        DOODLE_BOTTOM_HOME;

        public boolean hasCamera() {
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface N1vNRFSd {
        public static final Long eszJ2B0a = 200L;
        public static final Long aXYSYCVY = 500L;
        public static final Long eLbhX59K = 10000L;

        /* JADX INFO: renamed from: yc.AAnYcst$N1vNRFSd$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public enum EnumC2361AAnYcst {
            LANDING,
            SEARCH,
            NO_RESULT
        }

        /* JADX INFO: compiled from: Obfuscated */
        public enum MY3jR {
            SUGGESTION_TYPE_FIXED("fixed"),
            SUGGESTION_TYPE_PARTIAL("partial_roller"),
            SUGGESTION_TYPE_FULL("full_roller");

            private final String value;

            MY3jR(String str) {
                this.value = str;
            }

            public String getValue() {
                return this.value;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public enum RFQ3AA8 {
        HOMESETTLE,
        ONRESUME,
        ONEVENTFLUX
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public enum W7Cnq5 {
        DEFAULT(0),
        KYC_NAME(1),
        BANK_ACCOUNT_NAME(2),
        ACCOUNT_PHONE_NUMBER(3);

        private final int value;

        W7Cnq5(int i10) {
            this.value = i10;
        }

        public int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public interface XbU7b {
        static SFJsonObject eszJ2B0a(Context context) {
            Resources resources = context.getResources();
            SFJsonObject sFJsonObject = new SFJsonObject();
            sFJsonObject.put("wTopBottomMargin", Integer.valueOf(Lx1jI.yxejkub(context, resources.getDimension(R.dimen.wTopBottomMargin))));
            sFJsonObject.put("wLeftRightMargin", Integer.valueOf(Lx1jI.yxejkub(context, resources.getDimension(R.dimen.wLeftRightMargin))));
            sFJsonObject.put("wTopBottomPadding", Integer.valueOf(Lx1jI.yxejkub(context, resources.getDimension(R.dimen.wTopBottomPadding))));
            sFJsonObject.put("wLeftRightPadding", Integer.valueOf(Lx1jI.yxejkub(context, resources.getDimension(R.dimen.wLeftRightPadding))));
            sFJsonObject.put("wTopBottomItemSpacing", Integer.valueOf(Lx1jI.yxejkub(context, resources.getDimension(R.dimen.wTopBottomItemSpacing))));
            sFJsonObject.put("wLeftRightItemSpacing", Integer.valueOf(Lx1jI.yxejkub(context, resources.getDimension(R.dimen.wLeftRightItemSpacing))));
            sFJsonObject.put("wTopBottomNonBorderedNonBannerMargin", Integer.valueOf(Lx1jI.yxejkub(context, resources.getDimension(R.dimen.wTopBottomNonBorderedNonBannerMargin))));
            return sFJsonObject;
        }
    }
}
