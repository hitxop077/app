package net.one97.paytm.phoenix.data;

import com.google.android.exoplayer2.WRf.SMGb;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B}\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\u007f\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\r\u001a\u00020\b2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001J\u0013\u0010)\u001a\u00020\b2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0017R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\r\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001a¨\u0006."}, d2 = {"Lnet/one97/paytm/phoenix/data/AlertDialogDetails;", "", "title", "", "message", "positiveButtonText", "negativeButtonText", "isCancelable", "", "positiveButtonEnabled", "positiveButtonAction", "Lkotlin/Function0;", "", "negativeButtonEnabled", "negativeButtonAction", "dismissAction", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getPositiveButtonText", "getNegativeButtonText", "()Z", "getPositiveButtonEnabled", "getPositiveButtonAction", "()Lkotlin/jvm/functions/Function0;", "getNegativeButtonEnabled", "getNegativeButtonAction", "getDismissAction", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AlertDialogDetails {
    public static final int $stable = 0;
    private final Function0<Unit> dismissAction;
    private final boolean isCancelable;
    private final String message;
    private final Function0<Unit> negativeButtonAction;
    private final boolean negativeButtonEnabled;
    private final String negativeButtonText;
    private final Function0<Unit> positiveButtonAction;
    private final boolean positiveButtonEnabled;
    private final String positiveButtonText;
    private final String title;

    public AlertDialogDetails() {
        this(null, null, null, null, false, false, null, false, null, null, 1023, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AlertDialogDetails copy$default(AlertDialogDetails alertDialogDetails, String str, String str2, String str3, String str4, boolean z10, boolean z11, Function0 function0, boolean z12, Function0 function1, Function0 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = alertDialogDetails.title;
        }
        if ((i10 & 2) != 0) {
            str2 = alertDialogDetails.message;
        }
        if ((i10 & 4) != 0) {
            str3 = alertDialogDetails.positiveButtonText;
        }
        if ((i10 & 8) != 0) {
            str4 = alertDialogDetails.negativeButtonText;
        }
        if ((i10 & 16) != 0) {
            z10 = alertDialogDetails.isCancelable;
        }
        if ((i10 & 32) != 0) {
            z11 = alertDialogDetails.positiveButtonEnabled;
        }
        if ((i10 & 64) != 0) {
            function0 = alertDialogDetails.positiveButtonAction;
        }
        if ((i10 & 128) != 0) {
            z12 = alertDialogDetails.negativeButtonEnabled;
        }
        if ((i10 & 256) != 0) {
            function1 = alertDialogDetails.negativeButtonAction;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            function2 = alertDialogDetails.dismissAction;
        }
        Function0 function3 = function1;
        Function0 function4 = function2;
        Function0 function5 = function0;
        boolean z13 = z12;
        boolean z14 = z10;
        boolean z15 = z11;
        return alertDialogDetails.copy(str, str2, str3, str4, z14, z15, function5, z13, function3, function4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final Function0<Unit> component10() {
        return this.dismissAction;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPositiveButtonText() {
        return this.positiveButtonText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNegativeButtonText() {
        return this.negativeButtonText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsCancelable() {
        return this.isCancelable;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getPositiveButtonEnabled() {
        return this.positiveButtonEnabled;
    }

    public final Function0<Unit> component7() {
        return this.positiveButtonAction;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getNegativeButtonEnabled() {
        return this.negativeButtonEnabled;
    }

    public final Function0<Unit> component9() {
        return this.negativeButtonAction;
    }

    public final AlertDialogDetails copy(String title, String message, String positiveButtonText, String negativeButtonText, boolean isCancelable, boolean positiveButtonEnabled, Function0<Unit> positiveButtonAction, boolean negativeButtonEnabled, Function0<Unit> negativeButtonAction, Function0<Unit> dismissAction) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(positiveButtonText, "positiveButtonText");
        Intrinsics.checkNotNullParameter(negativeButtonText, "negativeButtonText");
        Intrinsics.checkNotNullParameter(positiveButtonAction, "positiveButtonAction");
        Intrinsics.checkNotNullParameter(negativeButtonAction, "negativeButtonAction");
        Intrinsics.checkNotNullParameter(dismissAction, "dismissAction");
        return new AlertDialogDetails(title, message, positiveButtonText, negativeButtonText, isCancelable, positiveButtonEnabled, positiveButtonAction, negativeButtonEnabled, negativeButtonAction, dismissAction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AlertDialogDetails)) {
            return false;
        }
        AlertDialogDetails alertDialogDetails = (AlertDialogDetails) other;
        return Intrinsics.areEqual(this.title, alertDialogDetails.title) && Intrinsics.areEqual(this.message, alertDialogDetails.message) && Intrinsics.areEqual(this.positiveButtonText, alertDialogDetails.positiveButtonText) && Intrinsics.areEqual(this.negativeButtonText, alertDialogDetails.negativeButtonText) && this.isCancelable == alertDialogDetails.isCancelable && this.positiveButtonEnabled == alertDialogDetails.positiveButtonEnabled && Intrinsics.areEqual(this.positiveButtonAction, alertDialogDetails.positiveButtonAction) && this.negativeButtonEnabled == alertDialogDetails.negativeButtonEnabled && Intrinsics.areEqual(this.negativeButtonAction, alertDialogDetails.negativeButtonAction) && Intrinsics.areEqual(this.dismissAction, alertDialogDetails.dismissAction);
    }

    public final Function0<Unit> getDismissAction() {
        return this.dismissAction;
    }

    public final String getMessage() {
        return this.message;
    }

    public final Function0<Unit> getNegativeButtonAction() {
        return this.negativeButtonAction;
    }

    public final boolean getNegativeButtonEnabled() {
        return this.negativeButtonEnabled;
    }

    public final String getNegativeButtonText() {
        return this.negativeButtonText;
    }

    public final Function0<Unit> getPositiveButtonAction() {
        return this.positiveButtonAction;
    }

    public final boolean getPositiveButtonEnabled() {
        return this.positiveButtonEnabled;
    }

    public final String getPositiveButtonText() {
        return this.positiveButtonText;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((((((((((((((this.title.hashCode() * 31) + this.message.hashCode()) * 31) + this.positiveButtonText.hashCode()) * 31) + this.negativeButtonText.hashCode()) * 31) + Boolean.hashCode(this.isCancelable)) * 31) + Boolean.hashCode(this.positiveButtonEnabled)) * 31) + this.positiveButtonAction.hashCode()) * 31) + Boolean.hashCode(this.negativeButtonEnabled)) * 31) + this.negativeButtonAction.hashCode()) * 31) + this.dismissAction.hashCode();
    }

    public final boolean isCancelable() {
        return this.isCancelable;
    }

    public AlertDialogDetails(String title, String message, String positiveButtonText, String negativeButtonText, boolean z10, boolean z11, Function0<Unit> positiveButtonAction, boolean z12, Function0<Unit> negativeButtonAction, Function0<Unit> dismissAction) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(positiveButtonText, "positiveButtonText");
        Intrinsics.checkNotNullParameter(negativeButtonText, "negativeButtonText");
        Intrinsics.checkNotNullParameter(positiveButtonAction, "positiveButtonAction");
        Intrinsics.checkNotNullParameter(negativeButtonAction, "negativeButtonAction");
        Intrinsics.checkNotNullParameter(dismissAction, "dismissAction");
        this.title = title;
        this.message = message;
        this.positiveButtonText = positiveButtonText;
        this.negativeButtonText = negativeButtonText;
        this.isCancelable = z10;
        this.positiveButtonEnabled = z11;
        this.positiveButtonAction = positiveButtonAction;
        this.negativeButtonEnabled = z12;
        this.negativeButtonAction = negativeButtonAction;
        this.dismissAction = dismissAction;
    }

    public String toString() {
        return "AlertDialogDetails(title=" + this.title + ", message=" + this.message + ", positiveButtonText=" + this.positiveButtonText + ", negativeButtonText=" + this.negativeButtonText + ", isCancelable=" + this.isCancelable + ", positiveButtonEnabled=" + this.positiveButtonEnabled + ", positiveButtonAction=" + this.positiveButtonAction + ", negativeButtonEnabled=" + this.negativeButtonEnabled + ", negativeButtonAction=" + this.negativeButtonAction + SMGb.opZxvXHRObssTW + this.dismissAction + ")";
    }

    public /* synthetic */ AlertDialogDetails(String str, String str2, String str3, String str4, boolean z10, boolean z11, Function0 function0, boolean z12, Function0 function1, Function0 function2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "YES" : str3, (i10 & 8) != 0 ? "NO" : str4, (i10 & 16) != 0 ? true : z10, (i10 & 32) != 0 ? true : z11, (i10 & 64) != 0 ? new Function0() { // from class: Ki.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function0, (i10 & 128) != 0 ? false : z12, (i10 & 256) != 0 ? new Function0() { // from class: Ki.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function1, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? new Function0() { // from class: Ki.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function2);
    }
}
