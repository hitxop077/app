package net.one97.paytm.recharge.model.v4;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000e\u001a\u00020\u000fj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u0010"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/ErrorAction;", "", "<init>", "(Ljava/lang/String;I)V", "OPERATOR_LIST", "BROWSE_PLAN", "NO_ACTION", "Action_ProceedOnValidationBlock", "OPEN_MULTI_PRODUCT", "PROCEED_FOR_CHECKOUT", "CHANGE_PAYTYPE", "PROCEED_WITH_CUSTOM_AMOUNT", "NAVIGATE_TO_BROWSE_PLAN", "BACK_TO_PREV_SCREEN", "getLabel", "", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum ErrorAction {
    OPERATOR_LIST,
    BROWSE_PLAN,
    NO_ACTION,
    Action_ProceedOnValidationBlock,
    OPEN_MULTI_PRODUCT,
    PROCEED_FOR_CHECKOUT,
    CHANGE_PAYTYPE,
    PROCEED_WITH_CUSTOM_AMOUNT,
    NAVIGATE_TO_BROWSE_PLAN,
    BACK_TO_PREV_SCREEN;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ErrorAction.values().length];
            try {
                iArr[ErrorAction.OPERATOR_LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ErrorAction.CHANGE_PAYTYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ErrorAction.PROCEED_WITH_CUSTOM_AMOUNT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ErrorAction.NAVIGATE_TO_BROWSE_PLAN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<ErrorAction> getEntries() {
        return $ENTRIES;
    }

    public final String getLabel() {
        int i10 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i10 == 1) {
            return "change_operator";
        }
        if (i10 != 2) {
            return (i10 == 3 || i10 == 4) ? "invalid_plan" : "";
        }
        return "change_paytype";
    }
}
