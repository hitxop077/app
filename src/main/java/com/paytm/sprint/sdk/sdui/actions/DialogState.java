package com.paytm.sprint.sdk.sdui.actions;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bHÆ\u0003JI\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/DialogState;", "", "title", "", "message", "confirmText", "cancelText", "onResult", "Lkotlin/Function1;", "", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getConfirmText", "getCancelText", "getOnResult", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DialogState {
    public static final int $stable = 0;
    private final String cancelText;
    private final String confirmText;
    private final String message;
    private final Function1<Boolean, Unit> onResult;
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public DialogState(String title, String message, String confirmText, String str, Function1<? super Boolean, Unit> onResult) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(confirmText, "confirmText");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        this.title = title;
        this.message = message;
        this.confirmText = confirmText;
        this.cancelText = str;
        this.onResult = onResult;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DialogState copy$default(DialogState dialogState, String str, String str2, String str3, String str4, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = dialogState.title;
        }
        if ((i10 & 2) != 0) {
            str2 = dialogState.message;
        }
        if ((i10 & 4) != 0) {
            str3 = dialogState.confirmText;
        }
        if ((i10 & 8) != 0) {
            str4 = dialogState.cancelText;
        }
        if ((i10 & 16) != 0) {
            function1 = dialogState.onResult;
        }
        Function1 function2 = function1;
        String str5 = str3;
        return dialogState.copy(str, str2, str5, str4, function2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getConfirmText() {
        return this.confirmText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCancelText() {
        return this.cancelText;
    }

    public final Function1<Boolean, Unit> component5() {
        return this.onResult;
    }

    public final DialogState copy(String title, String message, String confirmText, String cancelText, Function1<? super Boolean, Unit> onResult) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(confirmText, "confirmText");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        return new DialogState(title, message, confirmText, cancelText, onResult);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DialogState)) {
            return false;
        }
        DialogState dialogState = (DialogState) other;
        return Intrinsics.areEqual(this.title, dialogState.title) && Intrinsics.areEqual(this.message, dialogState.message) && Intrinsics.areEqual(this.confirmText, dialogState.confirmText) && Intrinsics.areEqual(this.cancelText, dialogState.cancelText) && Intrinsics.areEqual(this.onResult, dialogState.onResult);
    }

    public final String getCancelText() {
        return this.cancelText;
    }

    public final String getConfirmText() {
        return this.confirmText;
    }

    public final String getMessage() {
        return this.message;
    }

    public final Function1<Boolean, Unit> getOnResult() {
        return this.onResult;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((((this.title.hashCode() * 31) + this.message.hashCode()) * 31) + this.confirmText.hashCode()) * 31;
        String str = this.cancelText;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.onResult.hashCode();
    }

    public String toString() {
        return "DialogState(title=" + this.title + ", message=" + this.message + ", confirmText=" + this.confirmText + ", cancelText=" + this.cancelText + ", onResult=" + this.onResult + ")";
    }
}
