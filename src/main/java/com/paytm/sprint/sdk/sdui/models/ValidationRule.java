package com.paytm.sprint.sdk.sdui.models;

import Ab.XbU7b;
import Bb.LNd998w;
import Cb.FjjWA4N;
import Cb.Q5YIo;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p739yb.AAnYcst;
import p739yb.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@SFMiYa
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\"\b\u0087\b\u0018\u0000 52\u00020\u0001:\u000265B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nBI\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001aJ\u0010\u0010\u001d\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJB\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u001aJ\u0010\u0010#\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010&\u001a\u00020\u00062\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010(\u0012\u0004\b*\u0010+\u001a\u0004\b)\u0010\u001aR \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010(\u0012\u0004\b-\u0010+\u001a\u0004\b,\u0010\u001aR \u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010(\u0012\u0004\b/\u0010+\u001a\u0004\b.\u0010\u001aR \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u00100\u0012\u0004\b2\u0010+\u001a\u0004\b1\u0010\u001eR \u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u00100\u0012\u0004\b4\u0010+\u001a\u0004\b3\u0010\u001e¨\u00067"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/models/ValidationRule;", "", "", "field", "regex", "errorMessage", "", "validateOnInput", "validateOnClick", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/models/ValidationRule;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Z", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)Lcom/paytm/sprint/sdk/sdui/models/ValidationRule;", "toString", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getField", "getField$annotations", "()V", "getRegex", "getRegex$annotations", "getErrorMessage", "getErrorMessage$annotations", "Z", "getValidateOnInput", "getValidateOnInput$annotations", "getValidateOnClick", "getValidateOnClick$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ValidationRule {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String errorMessage;
    private final String field;
    private final String regex;
    private final boolean validateOnClick;
    private final boolean validateOnInput;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/models/ValidationRule$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/models/ValidationRule;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final AAnYcst serializer() {
            return ValidationRule$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ ValidationRule(int i10, String str, String str2, String str3, boolean z10, boolean z11, FjjWA4N fjjWA4N) {
        if (7 != (i10 & 7)) {
            Q5YIo.eszJ2B0a(i10, 7, ValidationRule$$serializer.INSTANCE.getDescriptor());
        }
        this.field = str;
        this.regex = str2;
        this.errorMessage = str3;
        if ((i10 & 8) == 0) {
            this.validateOnInput = true;
        } else {
            this.validateOnInput = z10;
        }
        if ((i10 & 16) == 0) {
            this.validateOnClick = false;
        } else {
            this.validateOnClick = z11;
        }
    }

    public static /* synthetic */ ValidationRule copy$default(ValidationRule validationRule, String str, String str2, String str3, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = validationRule.field;
        }
        if ((i10 & 2) != 0) {
            str2 = validationRule.regex;
        }
        if ((i10 & 4) != 0) {
            str3 = validationRule.errorMessage;
        }
        if ((i10 & 8) != 0) {
            z10 = validationRule.validateOnInput;
        }
        if ((i10 & 16) != 0) {
            z11 = validationRule.validateOnClick;
        }
        boolean z12 = z11;
        String str4 = str3;
        return validationRule.copy(str, str2, str4, z10, z12);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$sprint_sdk_release(ValidationRule self, LNd998w output, XbU7b serialDesc) {
        output.c1pvtY(serialDesc, 0, self.field);
        output.c1pvtY(serialDesc, 1, self.regex);
        output.c1pvtY(serialDesc, 2, self.errorMessage);
        if (output.rtsRj(serialDesc, 3) || !self.validateOnInput) {
            output.nyeBEo(serialDesc, 3, self.validateOnInput);
        }
        if (output.rtsRj(serialDesc, 4) || self.validateOnClick) {
            output.nyeBEo(serialDesc, 4, self.validateOnClick);
        }
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getField() {
        return this.field;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRegex() {
        return this.regex;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getValidateOnInput() {
        return this.validateOnInput;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getValidateOnClick() {
        return this.validateOnClick;
    }

    public final ValidationRule copy(String field, String regex, String errorMessage, boolean validateOnInput, boolean validateOnClick) {
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(regex, "regex");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        return new ValidationRule(field, regex, errorMessage, validateOnInput, validateOnClick);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ValidationRule)) {
            return false;
        }
        ValidationRule validationRule = (ValidationRule) other;
        return Intrinsics.areEqual(this.field, validationRule.field) && Intrinsics.areEqual(this.regex, validationRule.regex) && Intrinsics.areEqual(this.errorMessage, validationRule.errorMessage) && this.validateOnInput == validationRule.validateOnInput && this.validateOnClick == validationRule.validateOnClick;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getField() {
        return this.field;
    }

    public final String getRegex() {
        return this.regex;
    }

    public final boolean getValidateOnClick() {
        return this.validateOnClick;
    }

    public final boolean getValidateOnInput() {
        return this.validateOnInput;
    }

    public int hashCode() {
        return (((((((this.field.hashCode() * 31) + this.regex.hashCode()) * 31) + this.errorMessage.hashCode()) * 31) + Boolean.hashCode(this.validateOnInput)) * 31) + Boolean.hashCode(this.validateOnClick);
    }

    public String toString() {
        return "ValidationRule(field=" + this.field + ", regex=" + this.regex + ", errorMessage=" + this.errorMessage + ", validateOnInput=" + this.validateOnInput + ", validateOnClick=" + this.validateOnClick + ")";
    }

    public ValidationRule(String field, String regex, String errorMessage, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(regex, "regex");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.field = field;
        this.regex = regex;
        this.errorMessage = errorMessage;
        this.validateOnInput = z10;
        this.validateOnClick = z11;
    }

    public /* synthetic */ ValidationRule(String str, String str2, String str3, boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i10 & 8) != 0 ? true : z10, (i10 & 16) != 0 ? false : z11);
    }

    public static /* synthetic */ void getErrorMessage$annotations() {
    }

    public static /* synthetic */ void getField$annotations() {
    }

    public static /* synthetic */ void getRegex$annotations() {
    }

    public static /* synthetic */ void getValidateOnClick$annotations() {
    }

    public static /* synthetic */ void getValidateOnInput$annotations() {
    }
}
