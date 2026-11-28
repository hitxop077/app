package com.paytm.sprint.sdk;

import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.cache.CacheType;
import com.paytm.sprint.sdk.debug.SprintDebugState;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytm.sprint.sdk.monitoring.RenderCycle;
import com.paytm.sprint.sdk.sdui.engine.LayoutComponent;
import com.paytm.sprint.sdk.sdui.render.UiRenderNode;
import com.paytm.sprint.sdk.sdui.theme.SDUIThemeData;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BÇ\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eB¿\u0001\b\u0017\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003¢\u0006\u0004\b\u001d\u0010\u001fJ¾\u0001\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u0003H\u0007J\t\u00109\u001a\u00020\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010=\u001a\u00020\u000bHÆ\u0003J\t\u0010>\u001a\u00020\rHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0003HÆ\u0003J\t\u0010J\u001a\u00020\u001cHÆ\u0003JÉ\u0001\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u001cHÆ\u0001J\u0013\u0010K\u001a\u00020\u00032\b\u0010L\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010M\u001a\u00020NHÖ\u0001J\t\u0010O\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010 R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b/\u0010.R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010 R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010 R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010 R\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010 R\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010 R\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010 R\u0011\u0010\u0019\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010 R\u0011\u0010\u001a\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010 R\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b6\u00107¨\u0006P"}, d2 = {"Lcom/paytm/sprint/sdk/SprintScreenUiState;", "", "isLoading", "", "errorMessage", "", "component", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "uiRenderRoot", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;", "renderCycle", "Lcom/paytm/sprint/sdk/monitoring/RenderCycle;", "theme", "Lcom/paytm/sprint/sdk/sdui/theme/SDUIThemeData;", "chrome", "Lcom/paytm/sprint/sdk/SprintScreenChrome;", "cacheLayoutType", "Lcom/paytm/sprint/sdk/cache/CacheType;", "cacheDataType", "cacheLayoutFailed", "cacheDataFailed", "networkLayoutFailed", "networkDataFailed", "cacheRenderSkipped", "networkCycleSkipped", "isDebugMode", "isRetryable", "debugState", "Lcom/paytm/sprint/sdk/debug/SprintDebugState;", "<init>", "(ZLjava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;Lcom/paytm/sprint/sdk/monitoring/RenderCycle;Lcom/paytm/sprint/sdk/sdui/theme/SDUIThemeData;Lcom/paytm/sprint/sdk/SprintScreenChrome;Lcom/paytm/sprint/sdk/cache/CacheType;Lcom/paytm/sprint/sdk/cache/CacheType;ZZZZZZZZLcom/paytm/sprint/sdk/debug/SprintDebugState;)V", "(ZLjava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;Lcom/paytm/sprint/sdk/monitoring/RenderCycle;Lcom/paytm/sprint/sdk/sdui/theme/SDUIThemeData;Lcom/paytm/sprint/sdk/SprintScreenChrome;Lcom/paytm/sprint/sdk/cache/CacheType;Lcom/paytm/sprint/sdk/cache/CacheType;ZZZZZZZZ)V", "()Z", "getErrorMessage", "()Ljava/lang/String;", "getComponent", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getUiRenderRoot", "()Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;", "getRenderCycle", "()Lcom/paytm/sprint/sdk/monitoring/RenderCycle;", "getTheme", "()Lcom/paytm/sprint/sdk/sdui/theme/SDUIThemeData;", "getChrome", "()Lcom/paytm/sprint/sdk/SprintScreenChrome;", "getCacheLayoutType", "()Lcom/paytm/sprint/sdk/cache/CacheType;", "getCacheDataType", "getCacheLayoutFailed", "getCacheDataFailed", "getNetworkLayoutFailed", "getNetworkDataFailed", "getCacheRenderSkipped", "getNetworkCycleSkipped", "getDebugState", "()Lcom/paytm/sprint/sdk/debug/SprintDebugState;", "copy", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SprintScreenUiState {
    public static final int $stable = 0;
    private final boolean cacheDataFailed;
    private final CacheType cacheDataType;
    private final boolean cacheLayoutFailed;
    private final CacheType cacheLayoutType;
    private final boolean cacheRenderSkipped;
    private final SprintScreenChrome chrome;
    private final LayoutComponent component;
    private final SprintDebugState debugState;
    private final String errorMessage;
    private final boolean isDebugMode;
    private final boolean isLoading;
    private final boolean isRetryable;
    private final boolean networkCycleSkipped;
    private final boolean networkDataFailed;
    private final boolean networkLayoutFailed;
    private final RenderCycle renderCycle;
    private final SDUIThemeData theme;
    private final UiRenderNode uiRenderRoot;

    public SprintScreenUiState() {
        this(false, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, false, null, 262143, null);
    }

    public static /* synthetic */ SprintScreenUiState copy$default(SprintScreenUiState sprintScreenUiState, boolean z10, String str, LayoutComponent layoutComponent, UiRenderNode uiRenderNode, RenderCycle renderCycle, SDUIThemeData sDUIThemeData, SprintScreenChrome sprintScreenChrome, CacheType cacheType, CacheType cacheType2, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, SprintDebugState sprintDebugState, int i10, Object obj) {
        SprintDebugState sprintDebugState2;
        boolean z19;
        boolean z20 = (i10 & 1) != 0 ? sprintScreenUiState.isLoading : z10;
        String str2 = (i10 & 2) != 0 ? sprintScreenUiState.errorMessage : str;
        LayoutComponent layoutComponent2 = (i10 & 4) != 0 ? sprintScreenUiState.component : layoutComponent;
        UiRenderNode uiRenderNode2 = (i10 & 8) != 0 ? sprintScreenUiState.uiRenderRoot : uiRenderNode;
        RenderCycle renderCycle2 = (i10 & 16) != 0 ? sprintScreenUiState.renderCycle : renderCycle;
        SDUIThemeData sDUIThemeData2 = (i10 & 32) != 0 ? sprintScreenUiState.theme : sDUIThemeData;
        SprintScreenChrome sprintScreenChrome2 = (i10 & 64) != 0 ? sprintScreenUiState.chrome : sprintScreenChrome;
        CacheType cacheType3 = (i10 & 128) != 0 ? sprintScreenUiState.cacheLayoutType : cacheType;
        CacheType cacheType4 = (i10 & 256) != 0 ? sprintScreenUiState.cacheDataType : cacheType2;
        boolean z21 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? sprintScreenUiState.cacheLayoutFailed : z11;
        boolean z22 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? sprintScreenUiState.cacheDataFailed : z12;
        boolean z23 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? sprintScreenUiState.networkLayoutFailed : z13;
        boolean z24 = (i10 & 4096) != 0 ? sprintScreenUiState.networkDataFailed : z14;
        boolean z25 = (i10 & 8192) != 0 ? sprintScreenUiState.cacheRenderSkipped : z15;
        boolean z26 = z20;
        boolean z27 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? sprintScreenUiState.networkCycleSkipped : z16;
        boolean z28 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? sprintScreenUiState.isDebugMode : z17;
        boolean z29 = (i10 & 65536) != 0 ? sprintScreenUiState.isRetryable : z18;
        if ((i10 & 131072) != 0) {
            z19 = z29;
            sprintDebugState2 = sprintScreenUiState.debugState;
        } else {
            sprintDebugState2 = sprintDebugState;
            z19 = z29;
        }
        return sprintScreenUiState.copy(z26, str2, layoutComponent2, uiRenderNode2, renderCycle2, sDUIThemeData2, sprintScreenChrome2, cacheType3, cacheType4, z21, z22, z23, z24, z25, z27, z28, z19, sprintDebugState2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getCacheLayoutFailed() {
        return this.cacheLayoutFailed;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getCacheDataFailed() {
        return this.cacheDataFailed;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getNetworkLayoutFailed() {
        return this.networkLayoutFailed;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getNetworkDataFailed() {
        return this.networkDataFailed;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getCacheRenderSkipped() {
        return this.cacheRenderSkipped;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getNetworkCycleSkipped() {
        return this.networkCycleSkipped;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getIsDebugMode() {
        return this.isDebugMode;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getIsRetryable() {
        return this.isRetryable;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final SprintDebugState getDebugState() {
        return this.debugState;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LayoutComponent getComponent() {
        return this.component;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final UiRenderNode getUiRenderRoot() {
        return this.uiRenderRoot;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final RenderCycle getRenderCycle() {
        return this.renderCycle;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final SDUIThemeData getTheme() {
        return this.theme;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final SprintScreenChrome getChrome() {
        return this.chrome;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CacheType getCacheLayoutType() {
        return this.cacheLayoutType;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final CacheType getCacheDataType() {
        return this.cacheDataType;
    }

    public final SprintScreenUiState copy(boolean isLoading, String errorMessage, LayoutComponent component, UiRenderNode uiRenderRoot, RenderCycle renderCycle, SDUIThemeData theme, SprintScreenChrome chrome, CacheType cacheLayoutType, CacheType cacheDataType, boolean cacheLayoutFailed, boolean cacheDataFailed, boolean networkLayoutFailed, boolean networkDataFailed, boolean cacheRenderSkipped, boolean networkCycleSkipped, boolean isDebugMode, boolean isRetryable, SprintDebugState debugState) {
        Intrinsics.checkNotNullParameter(renderCycle, "renderCycle");
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(debugState, "debugState");
        return new SprintScreenUiState(isLoading, errorMessage, component, uiRenderRoot, renderCycle, theme, chrome, cacheLayoutType, cacheDataType, cacheLayoutFailed, cacheDataFailed, networkLayoutFailed, networkDataFailed, cacheRenderSkipped, networkCycleSkipped, isDebugMode, isRetryable, debugState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SprintScreenUiState)) {
            return false;
        }
        SprintScreenUiState sprintScreenUiState = (SprintScreenUiState) other;
        return this.isLoading == sprintScreenUiState.isLoading && Intrinsics.areEqual(this.errorMessage, sprintScreenUiState.errorMessage) && Intrinsics.areEqual(this.component, sprintScreenUiState.component) && Intrinsics.areEqual(this.uiRenderRoot, sprintScreenUiState.uiRenderRoot) && this.renderCycle == sprintScreenUiState.renderCycle && Intrinsics.areEqual(this.theme, sprintScreenUiState.theme) && Intrinsics.areEqual(this.chrome, sprintScreenUiState.chrome) && this.cacheLayoutType == sprintScreenUiState.cacheLayoutType && this.cacheDataType == sprintScreenUiState.cacheDataType && this.cacheLayoutFailed == sprintScreenUiState.cacheLayoutFailed && this.cacheDataFailed == sprintScreenUiState.cacheDataFailed && this.networkLayoutFailed == sprintScreenUiState.networkLayoutFailed && this.networkDataFailed == sprintScreenUiState.networkDataFailed && this.cacheRenderSkipped == sprintScreenUiState.cacheRenderSkipped && this.networkCycleSkipped == sprintScreenUiState.networkCycleSkipped && this.isDebugMode == sprintScreenUiState.isDebugMode && this.isRetryable == sprintScreenUiState.isRetryable && Intrinsics.areEqual(this.debugState, sprintScreenUiState.debugState);
    }

    public final boolean getCacheDataFailed() {
        return this.cacheDataFailed;
    }

    public final CacheType getCacheDataType() {
        return this.cacheDataType;
    }

    public final boolean getCacheLayoutFailed() {
        return this.cacheLayoutFailed;
    }

    public final CacheType getCacheLayoutType() {
        return this.cacheLayoutType;
    }

    public final boolean getCacheRenderSkipped() {
        return this.cacheRenderSkipped;
    }

    public final SprintScreenChrome getChrome() {
        return this.chrome;
    }

    public final LayoutComponent getComponent() {
        return this.component;
    }

    public final SprintDebugState getDebugState() {
        return this.debugState;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final boolean getNetworkCycleSkipped() {
        return this.networkCycleSkipped;
    }

    public final boolean getNetworkDataFailed() {
        return this.networkDataFailed;
    }

    public final boolean getNetworkLayoutFailed() {
        return this.networkLayoutFailed;
    }

    public final RenderCycle getRenderCycle() {
        return this.renderCycle;
    }

    public final SDUIThemeData getTheme() {
        return this.theme;
    }

    public final UiRenderNode getUiRenderRoot() {
        return this.uiRenderRoot;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isLoading) * 31;
        String str = this.errorMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        LayoutComponent layoutComponent = this.component;
        int iHashCode3 = (iHashCode2 + (layoutComponent == null ? 0 : layoutComponent.hashCode())) * 31;
        UiRenderNode uiRenderNode = this.uiRenderRoot;
        int iHashCode4 = (((((iHashCode3 + (uiRenderNode == null ? 0 : uiRenderNode.hashCode())) * 31) + this.renderCycle.hashCode()) * 31) + this.theme.hashCode()) * 31;
        SprintScreenChrome sprintScreenChrome = this.chrome;
        int iHashCode5 = (iHashCode4 + (sprintScreenChrome == null ? 0 : sprintScreenChrome.hashCode())) * 31;
        CacheType cacheType = this.cacheLayoutType;
        int iHashCode6 = (iHashCode5 + (cacheType == null ? 0 : cacheType.hashCode())) * 31;
        CacheType cacheType2 = this.cacheDataType;
        return ((((((((((((((((((iHashCode6 + (cacheType2 != null ? cacheType2.hashCode() : 0)) * 31) + Boolean.hashCode(this.cacheLayoutFailed)) * 31) + Boolean.hashCode(this.cacheDataFailed)) * 31) + Boolean.hashCode(this.networkLayoutFailed)) * 31) + Boolean.hashCode(this.networkDataFailed)) * 31) + Boolean.hashCode(this.cacheRenderSkipped)) * 31) + Boolean.hashCode(this.networkCycleSkipped)) * 31) + Boolean.hashCode(this.isDebugMode)) * 31) + Boolean.hashCode(this.isRetryable)) * 31) + this.debugState.hashCode();
    }

    public final boolean isDebugMode() {
        return this.isDebugMode;
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public final boolean isRetryable() {
        return this.isRetryable;
    }

    public String toString() {
        return "SprintScreenUiState(isLoading=" + this.isLoading + ", errorMessage=" + this.errorMessage + ", component=" + this.component + ", uiRenderRoot=" + this.uiRenderRoot + ", renderCycle=" + this.renderCycle + ", theme=" + this.theme + ", chrome=" + this.chrome + ", cacheLayoutType=" + this.cacheLayoutType + ", cacheDataType=" + this.cacheDataType + ", cacheLayoutFailed=" + this.cacheLayoutFailed + ", cacheDataFailed=" + this.cacheDataFailed + ", networkLayoutFailed=" + this.networkLayoutFailed + ", networkDataFailed=" + this.networkDataFailed + ", cacheRenderSkipped=" + this.cacheRenderSkipped + ", networkCycleSkipped=" + this.networkCycleSkipped + ", isDebugMode=" + this.isDebugMode + ", isRetryable=" + this.isRetryable + ", debugState=" + this.debugState + ")";
    }

    public SprintScreenUiState(boolean z10, String str, LayoutComponent layoutComponent, UiRenderNode uiRenderNode, RenderCycle renderCycle, SDUIThemeData theme, SprintScreenChrome sprintScreenChrome, CacheType cacheType, CacheType cacheType2, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, SprintDebugState debugState) {
        Intrinsics.checkNotNullParameter(renderCycle, "renderCycle");
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(debugState, "debugState");
        this.isLoading = z10;
        this.errorMessage = str;
        this.component = layoutComponent;
        this.uiRenderRoot = uiRenderNode;
        this.renderCycle = renderCycle;
        this.theme = theme;
        this.chrome = sprintScreenChrome;
        this.cacheLayoutType = cacheType;
        this.cacheDataType = cacheType2;
        this.cacheLayoutFailed = z11;
        this.cacheDataFailed = z12;
        this.networkLayoutFailed = z13;
        this.networkDataFailed = z14;
        this.cacheRenderSkipped = z15;
        this.networkCycleSkipped = z16;
        this.isDebugMode = z17;
        this.isRetryable = z18;
        this.debugState = debugState;
    }

    public static /* synthetic */ SprintScreenUiState copy$default(SprintScreenUiState sprintScreenUiState, boolean z10, String str, LayoutComponent layoutComponent, UiRenderNode uiRenderNode, RenderCycle renderCycle, SDUIThemeData sDUIThemeData, SprintScreenChrome sprintScreenChrome, CacheType cacheType, CacheType cacheType2, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, int i10, Object obj) {
        boolean z19;
        boolean z20;
        boolean z21 = (i10 & 1) != 0 ? sprintScreenUiState.isLoading : z10;
        String str2 = (i10 & 2) != 0 ? sprintScreenUiState.errorMessage : str;
        LayoutComponent layoutComponent2 = (i10 & 4) != 0 ? sprintScreenUiState.component : layoutComponent;
        UiRenderNode uiRenderNode2 = (i10 & 8) != 0 ? sprintScreenUiState.uiRenderRoot : uiRenderNode;
        RenderCycle renderCycle2 = (i10 & 16) != 0 ? sprintScreenUiState.renderCycle : renderCycle;
        SDUIThemeData sDUIThemeData2 = (i10 & 32) != 0 ? sprintScreenUiState.theme : sDUIThemeData;
        SprintScreenChrome sprintScreenChrome2 = (i10 & 64) != 0 ? sprintScreenUiState.chrome : sprintScreenChrome;
        CacheType cacheType3 = (i10 & 128) != 0 ? sprintScreenUiState.cacheLayoutType : cacheType;
        CacheType cacheType4 = (i10 & 256) != 0 ? sprintScreenUiState.cacheDataType : cacheType2;
        boolean z22 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? sprintScreenUiState.cacheLayoutFailed : z11;
        boolean z23 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? sprintScreenUiState.cacheDataFailed : z12;
        boolean z24 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? sprintScreenUiState.networkLayoutFailed : z13;
        boolean z25 = (i10 & 4096) != 0 ? sprintScreenUiState.networkDataFailed : z14;
        boolean z26 = (i10 & 8192) != 0 ? sprintScreenUiState.cacheRenderSkipped : z15;
        boolean z27 = z21;
        boolean z28 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? sprintScreenUiState.networkCycleSkipped : z16;
        boolean z29 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? sprintScreenUiState.isDebugMode : z17;
        if ((i10 & 65536) != 0) {
            z20 = z29;
            z19 = sprintScreenUiState.isRetryable;
        } else {
            z19 = z18;
            z20 = z29;
        }
        return sprintScreenUiState.copy(z27, str2, layoutComponent2, uiRenderNode2, renderCycle2, sDUIThemeData2, sprintScreenChrome2, cacheType3, cacheType4, z22, z23, z24, z25, z26, z28, z20, z19);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility only")
    public final /* synthetic */ SprintScreenUiState copy(boolean isLoading, String errorMessage, LayoutComponent component, UiRenderNode uiRenderRoot, RenderCycle renderCycle, SDUIThemeData theme, SprintScreenChrome chrome, CacheType cacheLayoutType, CacheType cacheDataType, boolean cacheLayoutFailed, boolean cacheDataFailed, boolean networkLayoutFailed, boolean networkDataFailed, boolean cacheRenderSkipped, boolean networkCycleSkipped, boolean isDebugMode, boolean isRetryable) {
        Intrinsics.checkNotNullParameter(renderCycle, "renderCycle");
        Intrinsics.checkNotNullParameter(theme, "theme");
        return copy$default(this, isLoading, errorMessage, component, uiRenderRoot, renderCycle, theme, chrome, cacheLayoutType, cacheDataType, cacheLayoutFailed, cacheDataFailed, networkLayoutFailed, networkDataFailed, cacheRenderSkipped, networkCycleSkipped, isDebugMode, isRetryable, null, 131072, null);
    }

    public /* synthetic */ SprintScreenUiState(boolean z10, String str, LayoutComponent layoutComponent, UiRenderNode uiRenderNode, RenderCycle renderCycle, SDUIThemeData sDUIThemeData, SprintScreenChrome sprintScreenChrome, CacheType cacheType, CacheType cacheType2, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, SprintDebugState sprintDebugState, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? true : z10, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : layoutComponent, (i10 & 8) != 0 ? null : uiRenderNode, (i10 & 16) != 0 ? RenderCycle.CACHE : renderCycle, (i10 & 32) != 0 ? new SDUIThemeData(null, null, null, null, 15, null) : sDUIThemeData, (i10 & 64) != 0 ? null : sprintScreenChrome, (i10 & 128) != 0 ? null : cacheType, (i10 & 256) == 0 ? cacheType2 : null, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? false : z11, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? false : z12, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? false : z13, (i10 & 4096) != 0 ? false : z14, (i10 & 8192) != 0 ? false : z15, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? false : z16, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? false : z17, (i10 & 65536) != 0 ? true : z18, (i10 & 131072) != 0 ? new SprintDebugState(null, false, null, null, 0, 0, 0, 127, null) : sprintDebugState);
    }

    public /* synthetic */ SprintScreenUiState(boolean z10, String str, LayoutComponent layoutComponent, UiRenderNode uiRenderNode, RenderCycle renderCycle, SDUIThemeData sDUIThemeData, SprintScreenChrome sprintScreenChrome, CacheType cacheType, CacheType cacheType2, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? true : z10, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : layoutComponent, (i10 & 8) != 0 ? null : uiRenderNode, (i10 & 16) != 0 ? RenderCycle.CACHE : renderCycle, (i10 & 32) != 0 ? new SDUIThemeData(null, null, null, null, 15, null) : sDUIThemeData, (i10 & 64) != 0 ? null : sprintScreenChrome, (i10 & 128) != 0 ? null : cacheType, (i10 & 256) == 0 ? cacheType2 : null, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? false : z11, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? false : z12, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? false : z13, (i10 & 4096) != 0 ? false : z14, (i10 & 8192) != 0 ? false : z15, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? false : z16, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? false : z17, (i10 & 65536) != 0 ? true : z18);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility only")
    public /* synthetic */ SprintScreenUiState(boolean z10, String str, LayoutComponent layoutComponent, UiRenderNode uiRenderNode, RenderCycle renderCycle, SDUIThemeData theme, SprintScreenChrome sprintScreenChrome, CacheType cacheType, CacheType cacheType2, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18) {
        this(z10, str, layoutComponent, uiRenderNode, renderCycle, theme, sprintScreenChrome, cacheType, cacheType2, z11, z12, z13, z14, z15, z16, z17, z18, new SprintDebugState(null, false, null, null, 0, 0, 0, 127, null));
        Intrinsics.checkNotNullParameter(renderCycle, "renderCycle");
        Intrinsics.checkNotNullParameter(theme, "theme");
    }
}
