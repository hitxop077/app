package com.paytm.sprint.sdk.sdui.theme;

import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.IvVqPzQ;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import r0kc3.RR.HKdYpEQOaC;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0014J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0014J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0014J\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0014J\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0014J\u0010\u0010!\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0014J\u0010\u0010#\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u0014J\u0010\u0010%\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u0014J\u0010\u0010'\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b&\u0010\u0014J\u0010\u0010)\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\u0014J\u0010\u0010+\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b*\u0010\u0014J\u0010\u0010-\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b,\u0010\u0014J\u0010\u0010/\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b.\u0010\u0014J\u009c\u0001\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b0\u00101J\u0010\u00104\u001a\u000203HÖ\u0001¢\u0006\u0004\b4\u00105J\u0010\u00107\u001a\u000206HÖ\u0001¢\u0006\u0004\b7\u00108J\u001a\u0010;\u001a\u00020:2\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b;\u0010<R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010=\u001a\u0004\b>\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010=\u001a\u0004\b?\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010=\u001a\u0004\b@\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010=\u001a\u0004\bA\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010=\u001a\u0004\bB\u0010\u0014R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010=\u001a\u0004\bC\u0010\u0014R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010=\u001a\u0004\bD\u0010\u0014R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010=\u001a\u0004\bE\u0010\u0014R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010=\u001a\u0004\bF\u0010\u0014R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010=\u001a\u0004\bG\u0010\u0014R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010=\u001a\u0004\bH\u0010\u0014R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010=\u001a\u0004\bI\u0010\u0014R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010=\u001a\u0004\bJ\u0010\u0014R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010=\u001a\u0004\bK\u0010\u0014¨\u0006L"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/theme/SDUIColorsCompose;", "", "Landroidx/compose/ui/graphics/ANa7XE;", "primary", Ac.RFQ3AA8.GTM_EVENT_LABEL_ACCOUNT_TYPE_SECONDARY, "background", "surface", AddMoneyConstants.THIRD_PARTY_ERROR, "success", "warning", "onPrimary", "onSecondary", "onBackground", "onSurface", "onError", "border", "disabled", "<init>", "(JJJJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1-0d7_KjU", "()J", "component1", "component2-0d7_KjU", "component2", "component3-0d7_KjU", "component3", "component4-0d7_KjU", "component4", "component5-0d7_KjU", "component5", "component6-0d7_KjU", "component6", "component7-0d7_KjU", "component7", "component8-0d7_KjU", "component8", "component9-0d7_KjU", "component9", "component10-0d7_KjU", "component10", "component11-0d7_KjU", "component11", "component12-0d7_KjU", "component12", "component13-0d7_KjU", "component13", "component14-0d7_KjU", "component14", "copy-dVHXu7A", "(JJJJJJJJJJJJJJ)Lcom/paytm/sprint/sdk/sdui/theme/SDUIColorsCompose;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "J", "getPrimary-0d7_KjU", "getSecondary-0d7_KjU", "getBackground-0d7_KjU", "getSurface-0d7_KjU", "getError-0d7_KjU", "getSuccess-0d7_KjU", "getWarning-0d7_KjU", "getOnPrimary-0d7_KjU", "getOnSecondary-0d7_KjU", "getOnBackground-0d7_KjU", "getOnSurface-0d7_KjU", "getOnError-0d7_KjU", "getBorder-0d7_KjU", "getDisabled-0d7_KjU", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SDUIColorsCompose {
    public static final int $stable = 0;
    private final long background;
    private final long border;
    private final long disabled;
    private final long error;
    private final long onBackground;
    private final long onError;
    private final long onPrimary;
    private final long onSecondary;
    private final long onSurface;
    private final long primary;
    private final long secondary;
    private final long success;
    private final long surface;
    private final long warning;

    public /* synthetic */ SDUIColorsCompose(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23);
    }

    /* JADX INFO: renamed from: copy-dVHXu7A$default, reason: not valid java name */
    public static /* synthetic */ SDUIColorsCompose m379copydVHXu7A$default(SDUIColorsCompose sDUIColorsCompose, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, int i10, Object obj) {
        long j24;
        long j25;
        long j26 = (i10 & 1) != 0 ? sDUIColorsCompose.primary : j10;
        long j27 = (i10 & 2) != 0 ? sDUIColorsCompose.secondary : j11;
        long j28 = (i10 & 4) != 0 ? sDUIColorsCompose.background : j12;
        long j29 = (i10 & 8) != 0 ? sDUIColorsCompose.surface : j13;
        long j30 = (i10 & 16) != 0 ? sDUIColorsCompose.error : j14;
        long j31 = (i10 & 32) != 0 ? sDUIColorsCompose.success : j15;
        long j32 = (i10 & 64) != 0 ? sDUIColorsCompose.warning : j16;
        long j33 = j26;
        long j34 = (i10 & 128) != 0 ? sDUIColorsCompose.onPrimary : j17;
        long j35 = (i10 & 256) != 0 ? sDUIColorsCompose.onSecondary : j18;
        long j36 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? sDUIColorsCompose.onBackground : j19;
        long j37 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? sDUIColorsCompose.onSurface : j20;
        long j38 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? sDUIColorsCompose.onError : j21;
        long j39 = (i10 & 4096) != 0 ? sDUIColorsCompose.border : j22;
        if ((i10 & 8192) != 0) {
            j25 = j39;
            j24 = sDUIColorsCompose.disabled;
        } else {
            j24 = j23;
            j25 = j39;
        }
        return sDUIColorsCompose.m394copydVHXu7A(j33, j27, j28, j29, j30, j31, j32, j34, j35, j36, j37, j38, j25, j24);
    }

    /* JADX INFO: renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
    public final long getPrimary() {
        return this.primary;
    }

    /* JADX INFO: renamed from: component10-0d7_KjU, reason: not valid java name and from getter */
    public final long getOnBackground() {
        return this.onBackground;
    }

    /* JADX INFO: renamed from: component11-0d7_KjU, reason: not valid java name and from getter */
    public final long getOnSurface() {
        return this.onSurface;
    }

    /* JADX INFO: renamed from: component12-0d7_KjU, reason: not valid java name and from getter */
    public final long getOnError() {
        return this.onError;
    }

    /* JADX INFO: renamed from: component13-0d7_KjU, reason: not valid java name and from getter */
    public final long getBorder() {
        return this.border;
    }

    /* JADX INFO: renamed from: component14-0d7_KjU, reason: not valid java name and from getter */
    public final long getDisabled() {
        return this.disabled;
    }

    /* JADX INFO: renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
    public final long getSecondary() {
        return this.secondary;
    }

    /* JADX INFO: renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
    public final long getBackground() {
        return this.background;
    }

    /* JADX INFO: renamed from: component4-0d7_KjU, reason: not valid java name and from getter */
    public final long getSurface() {
        return this.surface;
    }

    /* JADX INFO: renamed from: component5-0d7_KjU, reason: not valid java name and from getter */
    public final long getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component6-0d7_KjU, reason: not valid java name and from getter */
    public final long getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component7-0d7_KjU, reason: not valid java name and from getter */
    public final long getWarning() {
        return this.warning;
    }

    /* JADX INFO: renamed from: component8-0d7_KjU, reason: not valid java name and from getter */
    public final long getOnPrimary() {
        return this.onPrimary;
    }

    /* JADX INFO: renamed from: component9-0d7_KjU, reason: not valid java name and from getter */
    public final long getOnSecondary() {
        return this.onSecondary;
    }

    /* JADX INFO: renamed from: copy-dVHXu7A, reason: not valid java name */
    public final SDUIColorsCompose m394copydVHXu7A(long primary, long secondary, long background, long surface, long error, long success, long warning, long onPrimary, long onSecondary, long onBackground, long onSurface, long onError, long border, long disabled) {
        return new SDUIColorsCompose(primary, secondary, background, surface, error, success, warning, onPrimary, onSecondary, onBackground, onSurface, onError, border, disabled, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIColorsCompose)) {
            return false;
        }
        SDUIColorsCompose sDUIColorsCompose = (SDUIColorsCompose) other;
        return ANa7XE.yxejkub(this.primary, sDUIColorsCompose.primary) && ANa7XE.yxejkub(this.secondary, sDUIColorsCompose.secondary) && ANa7XE.yxejkub(this.background, sDUIColorsCompose.background) && ANa7XE.yxejkub(this.surface, sDUIColorsCompose.surface) && ANa7XE.yxejkub(this.error, sDUIColorsCompose.error) && ANa7XE.yxejkub(this.success, sDUIColorsCompose.success) && ANa7XE.yxejkub(this.warning, sDUIColorsCompose.warning) && ANa7XE.yxejkub(this.onPrimary, sDUIColorsCompose.onPrimary) && ANa7XE.yxejkub(this.onSecondary, sDUIColorsCompose.onSecondary) && ANa7XE.yxejkub(this.onBackground, sDUIColorsCompose.onBackground) && ANa7XE.yxejkub(this.onSurface, sDUIColorsCompose.onSurface) && ANa7XE.yxejkub(this.onError, sDUIColorsCompose.onError) && ANa7XE.yxejkub(this.border, sDUIColorsCompose.border) && ANa7XE.yxejkub(this.disabled, sDUIColorsCompose.disabled);
    }

    /* JADX INFO: renamed from: getBackground-0d7_KjU, reason: not valid java name */
    public final long m395getBackground0d7_KjU() {
        return this.background;
    }

    /* JADX INFO: renamed from: getBorder-0d7_KjU, reason: not valid java name */
    public final long m396getBorder0d7_KjU() {
        return this.border;
    }

    /* JADX INFO: renamed from: getDisabled-0d7_KjU, reason: not valid java name */
    public final long m397getDisabled0d7_KjU() {
        return this.disabled;
    }

    /* JADX INFO: renamed from: getError-0d7_KjU, reason: not valid java name */
    public final long m398getError0d7_KjU() {
        return this.error;
    }

    /* JADX INFO: renamed from: getOnBackground-0d7_KjU, reason: not valid java name */
    public final long m399getOnBackground0d7_KjU() {
        return this.onBackground;
    }

    /* JADX INFO: renamed from: getOnError-0d7_KjU, reason: not valid java name */
    public final long m400getOnError0d7_KjU() {
        return this.onError;
    }

    /* JADX INFO: renamed from: getOnPrimary-0d7_KjU, reason: not valid java name */
    public final long m401getOnPrimary0d7_KjU() {
        return this.onPrimary;
    }

    /* JADX INFO: renamed from: getOnSecondary-0d7_KjU, reason: not valid java name */
    public final long m402getOnSecondary0d7_KjU() {
        return this.onSecondary;
    }

    /* JADX INFO: renamed from: getOnSurface-0d7_KjU, reason: not valid java name */
    public final long m403getOnSurface0d7_KjU() {
        return this.onSurface;
    }

    /* JADX INFO: renamed from: getPrimary-0d7_KjU, reason: not valid java name */
    public final long m404getPrimary0d7_KjU() {
        return this.primary;
    }

    /* JADX INFO: renamed from: getSecondary-0d7_KjU, reason: not valid java name */
    public final long m405getSecondary0d7_KjU() {
        return this.secondary;
    }

    /* JADX INFO: renamed from: getSuccess-0d7_KjU, reason: not valid java name */
    public final long m406getSuccess0d7_KjU() {
        return this.success;
    }

    /* JADX INFO: renamed from: getSurface-0d7_KjU, reason: not valid java name */
    public final long m407getSurface0d7_KjU() {
        return this.surface;
    }

    /* JADX INFO: renamed from: getWarning-0d7_KjU, reason: not valid java name */
    public final long m408getWarning0d7_KjU() {
        return this.warning;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((ANa7XE.n84TFkA9(this.primary) * 31) + ANa7XE.n84TFkA9(this.secondary)) * 31) + ANa7XE.n84TFkA9(this.background)) * 31) + ANa7XE.n84TFkA9(this.surface)) * 31) + ANa7XE.n84TFkA9(this.error)) * 31) + ANa7XE.n84TFkA9(this.success)) * 31) + ANa7XE.n84TFkA9(this.warning)) * 31) + ANa7XE.n84TFkA9(this.onPrimary)) * 31) + ANa7XE.n84TFkA9(this.onSecondary)) * 31) + ANa7XE.n84TFkA9(this.onBackground)) * 31) + ANa7XE.n84TFkA9(this.onSurface)) * 31) + ANa7XE.n84TFkA9(this.onError)) * 31) + ANa7XE.n84TFkA9(this.border)) * 31) + ANa7XE.n84TFkA9(this.disabled);
    }

    private SDUIColorsCompose(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23) {
        this.primary = j10;
        this.secondary = j11;
        this.background = j12;
        this.surface = j13;
        this.error = j14;
        this.success = j15;
        this.warning = j16;
        this.onPrimary = j17;
        this.onSecondary = j18;
        this.onBackground = j19;
        this.onSurface = j20;
        this.onError = j21;
        this.border = j22;
        this.disabled = j23;
    }

    public String toString() {
        return "SDUIColorsCompose(primary=" + ANa7XE.bsO5Vo(this.primary) + ", secondary=" + ANa7XE.bsO5Vo(this.secondary) + ", background=" + ANa7XE.bsO5Vo(this.background) + ", surface=" + ANa7XE.bsO5Vo(this.surface) + ", error=" + ANa7XE.bsO5Vo(this.error) + ", success=" + ANa7XE.bsO5Vo(this.success) + HKdYpEQOaC.XDnm + ANa7XE.bsO5Vo(this.warning) + ", onPrimary=" + ANa7XE.bsO5Vo(this.onPrimary) + ", onSecondary=" + ANa7XE.bsO5Vo(this.onSecondary) + ", onBackground=" + ANa7XE.bsO5Vo(this.onBackground) + ", onSurface=" + ANa7XE.bsO5Vo(this.onSurface) + ", onError=" + ANa7XE.bsO5Vo(this.onError) + ", border=" + ANa7XE.bsO5Vo(this.border) + ", disabled=" + ANa7XE.bsO5Vo(this.disabled) + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SDUIColorsCompose(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        long jZDWsfFRp = (i10 & 1) != 0 ? IvVqPzQ.zDWsfFRp(4278237429L) : j10;
        long jZDWsfFRp2 = (i10 & 2) != 0 ? IvVqPzQ.zDWsfFRp(4285231744L) : j11;
        long jDUI84 = (i10 & 4) != 0 ? ANa7XE.aXYSYCVY.dUI84() : j12;
        long jZDWsfFRp3 = (i10 & 8) != 0 ? IvVqPzQ.zDWsfFRp(4294572795L) : j13;
        long jZDWsfFRp4 = (i10 & 16) != 0 ? IvVqPzQ.zDWsfFRp(4293870660L) : j14;
        long jZDWsfFRp5 = (i10 & 32) != 0 ? IvVqPzQ.zDWsfFRp(4279286145L) : j15;
        long jZDWsfFRp6 = (i10 & 64) != 0 ? IvVqPzQ.zDWsfFRp(4294286859L) : j16;
        long jDUI85 = (i10 & 128) != 0 ? ANa7XE.aXYSYCVY.dUI84() : j17;
        this(jZDWsfFRp, jZDWsfFRp2, jDUI84, jZDWsfFRp3, jZDWsfFRp4, jZDWsfFRp5, jZDWsfFRp6, jDUI85, (i10 & 256) != 0 ? ANa7XE.aXYSYCVY.dUI84() : j18, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? IvVqPzQ.zDWsfFRp(4280232247L) : j19, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? IvVqPzQ.zDWsfFRp(4281811281L) : j20, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? ANa7XE.aXYSYCVY.dUI84() : j21, (i10 & 4096) != 0 ? IvVqPzQ.zDWsfFRp(4293257195L) : j22, (i10 & 8192) != 0 ? IvVqPzQ.zDWsfFRp(4288455599L) : j23, null);
    }
}
