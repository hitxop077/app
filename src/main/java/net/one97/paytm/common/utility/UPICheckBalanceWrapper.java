package net.one97.paytm.common.utility;

import android.app.Activity;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0005\u0005\u0006\u0007\b\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\n"}, d2 = {"Lnet/one97/paytm/common/utility/UPICheckBalanceWrapper;", "", "<init>", "()V", "Companion", "MY3jR", "UPICheckBalanceListener", "AAnYcst", "RFQ3AA8", "UPICheckBalanceErrorEnum", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UPICheckBalanceWrapper {
    public static final int CL_DEVICE_ERR0R_CODE = 7;
    public static final int ERROR_BACK_PRESSED_CODE = 6;
    public static final int ERROR_UNDEFINED_CODE = 2;
    public static final int INCORRECT_MPIN_CODE = 0;
    public static final int INCORRECT_MPIN_TOO_MANY_TIMES_CODE = 5;
    public static final int NO_NETWORK_CODE = 3;
    public static final int SESSION_TIMEOUT_CODE = 4;
    public static final int UNABLE_TO_CHECK_BALANCE_CODE = 1;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final String aXYSYCVY;
        public final UPICheckBalanceErrorEnum eszJ2B0a;

        public AAnYcst(UPICheckBalanceErrorEnum errorType, String str) {
            Intrinsics.checkNotNullParameter(errorType, "errorType");
            this.eszJ2B0a = errorType;
            this.aXYSYCVY = str;
        }

        public final UPICheckBalanceErrorEnum aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return this.eszJ2B0a == aAnYcst.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY);
        }

        public final String eszJ2B0a(Activity context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String str = this.aXYSYCVY;
            return str == null ? this.eszJ2B0a.getErrorMessage(context) : str;
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() * 31;
            String str = this.aXYSYCVY;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "UPICheckBalanceErrorInfo(errorType=" + this.eszJ2B0a + ", backendMessage=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 extends UPICheckBalanceListener {
        void w3z30k(AAnYcst aAnYcst);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H&j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\u0012"}, d2 = {"Lnet/one97/paytm/common/utility/UPICheckBalanceWrapper$UPICheckBalanceErrorEnum;", "", "<init>", "(Ljava/lang/String;I)V", "INCORRECT_MPIN", "UNABLE_TO_CHECK_BALANCE", "ERROR_UNDEFINED", "NO_NETWORK", "SESSION_TIMEOUT", "INCORRECT_MPIN_TOO_MANY_TIMES", CJRConstants.ERROR_CB_BACK_PRESSED, "CL_DEVICE_ERR0R", "getErrorCode", "", "getErrorMessage", "", "context", "Landroid/app/Activity;", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class UPICheckBalanceErrorEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ UPICheckBalanceErrorEnum[] $VALUES;
        public static final UPICheckBalanceErrorEnum INCORRECT_MPIN = new LNd998w("INCORRECT_MPIN", 0);
        public static final UPICheckBalanceErrorEnum UNABLE_TO_CHECK_BALANCE = new GU39Hcg("UNABLE_TO_CHECK_BALANCE", 1);
        public static final UPICheckBalanceErrorEnum ERROR_UNDEFINED = new RFQ3AA8("ERROR_UNDEFINED", 2);
        public static final UPICheckBalanceErrorEnum NO_NETWORK = new XbU7b("NO_NETWORK", 3);
        public static final UPICheckBalanceErrorEnum SESSION_TIMEOUT = new W7Cnq5("SESSION_TIMEOUT", 4);
        public static final UPICheckBalanceErrorEnum INCORRECT_MPIN_TOO_MANY_TIMES = new N1vNRFSd("INCORRECT_MPIN_TOO_MANY_TIMES", 5);
        public static final UPICheckBalanceErrorEnum ERROR_BACK_PRESSED = new AAnYcst(CJRConstants.ERROR_CB_BACK_PRESSED, 6);
        public static final UPICheckBalanceErrorEnum CL_DEVICE_ERR0R = new MY3jR("CL_DEVICE_ERR0R", 7);

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends UPICheckBalanceErrorEnum {
            public AAnYcst(String str, int i10) {
                super(str, i10, null);
            }

            @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceErrorEnum
            public int getErrorCode() {
                return 6;
            }

            @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceErrorEnum
            public String getErrorMessage(Activity context) {
                Intrinsics.checkNotNullParameter(context, "context");
                String string = context.getString(Fc.MY3jR.upi_back_pressed_mpin_screen);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class GU39Hcg extends UPICheckBalanceErrorEnum {
            public GU39Hcg(String str, int i10) {
                super(str, i10, null);
            }

            @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceErrorEnum
            public int getErrorCode() {
                return 1;
            }

            @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceErrorEnum
            public String getErrorMessage(Activity context) {
                Intrinsics.checkNotNullParameter(context, "context");
                String string = context.getString(Fc.MY3jR.upi_check_balance_error);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w extends UPICheckBalanceErrorEnum {
            public LNd998w(String str, int i10) {
                super(str, i10, null);
            }

            @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceErrorEnum
            public int getErrorCode() {
                return 0;
            }

            @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceErrorEnum
            public String getErrorMessage(Activity context) {
                Intrinsics.checkNotNullParameter(context, "context");
                String string = context.getString(Fc.MY3jR.upi_incorrect_mpin);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends UPICheckBalanceErrorEnum {
            public MY3jR(String str, int i10) {
                super(str, i10, null);
            }

            @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceErrorEnum
            public int getErrorCode() {
                return 7;
            }

            @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceErrorEnum
            public String getErrorMessage(Activity context) {
                Intrinsics.checkNotNullParameter(context, "context");
                String string = context.getString(Fc.MY3jR.upi_cl_device_error);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class N1vNRFSd extends UPICheckBalanceErrorEnum {
            public N1vNRFSd(String str, int i10) {
                super(str, i10, null);
            }

            @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceErrorEnum
            public int getErrorCode() {
                return 5;
            }

            @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceErrorEnum
            public String getErrorMessage(Activity context) {
                Intrinsics.checkNotNullParameter(context, "context");
                String string = context.getString(Fc.MY3jR.upi_incorrect_mpin_many_times);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends UPICheckBalanceErrorEnum {
            public RFQ3AA8(String str, int i10) {
                super(str, i10, null);
            }

            @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceErrorEnum
            public int getErrorCode() {
                return 2;
            }

            @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceErrorEnum
            public String getErrorMessage(Activity context) {
                Intrinsics.checkNotNullParameter(context, "context");
                String string = context.getString(Fc.MY3jR.upi_some_went_wrong);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class W7Cnq5 extends UPICheckBalanceErrorEnum {
            public W7Cnq5(String str, int i10) {
                super(str, i10, null);
            }

            @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceErrorEnum
            public int getErrorCode() {
                return 4;
            }

            @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceErrorEnum
            public String getErrorMessage(Activity context) {
                Intrinsics.checkNotNullParameter(context, "context");
                String string = context.getString(Fc.MY3jR.upi_session_time_out_msg);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class XbU7b extends UPICheckBalanceErrorEnum {
            public XbU7b(String str, int i10) {
                super(str, i10, null);
            }

            @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceErrorEnum
            public int getErrorCode() {
                return 3;
            }

            @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceErrorEnum
            public String getErrorMessage(Activity context) {
                Intrinsics.checkNotNullParameter(context, "context");
                String string = context.getString(Fc.MY3jR.upi_no_internet);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
        }

        private static final /* synthetic */ UPICheckBalanceErrorEnum[] $values() {
            return new UPICheckBalanceErrorEnum[]{INCORRECT_MPIN, UNABLE_TO_CHECK_BALANCE, ERROR_UNDEFINED, NO_NETWORK, SESSION_TIMEOUT, INCORRECT_MPIN_TOO_MANY_TIMES, ERROR_BACK_PRESSED, CL_DEVICE_ERR0R};
        }

        static {
            UPICheckBalanceErrorEnum[] uPICheckBalanceErrorEnumArr$values = $values();
            $VALUES = uPICheckBalanceErrorEnumArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(uPICheckBalanceErrorEnumArr$values);
        }

        public /* synthetic */ UPICheckBalanceErrorEnum(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i10);
        }

        public static EnumEntries<UPICheckBalanceErrorEnum> getEntries() {
            return $ENTRIES;
        }

        public static UPICheckBalanceErrorEnum valueOf(String str) {
            return (UPICheckBalanceErrorEnum) Enum.valueOf(UPICheckBalanceErrorEnum.class, str);
        }

        public static UPICheckBalanceErrorEnum[] values() {
            return (UPICheckBalanceErrorEnum[]) $VALUES.clone();
        }

        public abstract int getErrorCode();

        public abstract String getErrorMessage(Activity context);

        private UPICheckBalanceErrorEnum(String str, int i10) {
            super(str, i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J$\u0010\u0005\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u0007H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&¨\u0006\r"}, d2 = {"Lnet/one97/paytm/common/utility/UPICheckBalanceWrapper$UPICheckBalanceListener;", "", "onRequestStart", "", "onRequestEnd", "onFetchBalanceSuccess", "totalBalance", "", PayUtility.AVAILABLE_BALANCE, CJRConstants.PASS_ACCT_TYPE, "onError", "errorUPI", "Lnet/one97/paytm/common/utility/UPICheckBalanceWrapper$UPICheckBalanceErrorEnum;", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface UPICheckBalanceListener {
        void onError(UPICheckBalanceErrorEnum errorUPI);

        void onFetchBalanceSuccess(String totalBalance, String availableBalance, String accountType);

        void onRequestEnd();

        void onRequestStart();
    }
}
