package com.paytm.sprint.sdk.sdui.engine;

import Jk.lHPv.dmEsJK;
import com.appsflyer.AdRevenueScheme;
import com.google.android.gms.common.data.kSd.tqdchUKWAvwgVj;
import com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Yul.fsCaRAQgJwKsm;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.analytics.AnalyticsConfig;
import com.paytm.sprint.sdk.debug.BindingTraceBuffer;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.concurrent.internal.IXFl.pdEt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import n6gcj6.sMYe.vCeOCsg;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:#()*+,-./0123456789:;<=>?@ABCDEFGHIJB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u0004\u0018\u00010\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u0015X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u0004\u0018\u00010\u0019X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u0004\u0018\u00010\u001dX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u0004\u0018\u00010!X¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'\u0082\u0001\u001cKLMNOPQRSTUVWXYZ[\\]^_`abcdef¨\u0006g"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "", "<init>", "()V", "modifier", "Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "getModifier", "()Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "actions", "", "Lkotlinx/serialization/json/JsonElement;", "getActions", "()Ljava/util/List;", "eventActions", "getEventActions", "()Lkotlinx/serialization/json/JsonElement;", "visibility", "Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "getVisibility", "()Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "animation", "Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "getAnimation", "()Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "id", "", "getId", "()Ljava/lang/String;", "analytics", "Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "getAnalytics", "()Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "dataProvider", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "getDataProvider", "()Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "transitions", "Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;", "getTransitions", "()Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;", "Column", "Row", "Box", "Text", "RichText", "Button", "Card", SFConstants.IMAGE, "Rive", "Lottie", "Spacer", "LazyListScrollIndicatorVariant", "LazyListScrollIndicatorPlacement", "LazyListScrollIndicatorAlignment", "LazyListScrollIndicator", "PaginationConfig", "LazyList", "LazyGrid", "Divider", "Icon", "TextField", "SearchBarPlaceholder", "SearchBar", "Checkbox", "Switch", "LinearProgress", "CircularProgress", "Custom", "RefNode", "Dialog", "BottomSheet", "Tabs", "CollapsingLayout", "RangedFactor", "TopBar", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$BottomSheet;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Box;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Button;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Card;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Checkbox;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$CircularProgress;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$CollapsingLayout;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Column;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Custom;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Dialog;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Divider;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Icon;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Image;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyGrid;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyList;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LinearProgress;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Lottie;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$RefNode;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$RichText;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Rive;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Row;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$SearchBar;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Spacer;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Switch;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Tabs;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Text;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$TextField;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$TopBar;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class LayoutComponent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b,\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B³\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0001\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00108\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\t\u0010A\u001a\u00020\u0016HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\u0017\u0010C\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001aHÆ\u0003Jµ\u0001\u0010D\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001aHÆ\u0001J\u0013\u0010E\u001a\u00020\u00162\b\u0010F\u001a\u0004\u0018\u00010GHÖ\u0003J\t\u0010H\u001a\u00020IHÖ\u0001J\t\u0010J\u001a\u00020\rHÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u001f\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b5\u00106¨\u0006K"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$BottomSheet;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "modifier", "Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "actions", "", "Lkotlinx/serialization/json/JsonElement;", "eventActions", "visibility", "Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "animation", "Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "id", "", "analytics", "Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "dataProvider", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "nudge", "Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "content", "skipHalfExpanded", "", "materialStyle", "Lcom/paytm/sprint/sdk/sdui/engine/MaterialStyle;", "bindings", "", "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;ZLcom/paytm/sprint/sdk/sdui/engine/MaterialStyle;Ljava/util/Map;)V", "getModifier", "()Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "getActions", "()Ljava/util/List;", "getEventActions", "()Lkotlinx/serialization/json/JsonElement;", "getVisibility", "()Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "getAnimation", "()Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "getId", "()Ljava/lang/String;", "getAnalytics", "()Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "getDataProvider", "()Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "getNudge", "()Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "getContent", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getSkipHalfExpanded", "()Z", "getMaterialStyle", "()Lcom/paytm/sprint/sdk/sdui/engine/MaterialStyle;", "getBindings", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class BottomSheet extends LayoutComponent {
        public static final int $stable = 0;
        private final List<JsonElement> actions;
        private final AnalyticsConfig analytics;
        private final AnimationConfig animation;
        private final Map<String, String> bindings;
        private final LayoutComponent content;
        private final DataProviderConfig dataProvider;
        private final JsonElement eventActions;
        private final String id;
        private final MaterialStyle materialStyle;
        private final ComponentModifier modifier;
        private final NudgeConfig nudge;
        private final boolean skipHalfExpanded;
        private final VisibilityConfig visibility;

        public BottomSheet() {
            this(null, null, null, null, null, null, null, null, null, null, false, null, null, 8191, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BottomSheet copy$default(BottomSheet bottomSheet, ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, LayoutComponent layoutComponent, boolean z10, MaterialStyle materialStyle, Map map, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                componentModifier = bottomSheet.modifier;
            }
            return bottomSheet.copy(componentModifier, (i10 & 2) != 0 ? bottomSheet.actions : list, (i10 & 4) != 0 ? bottomSheet.eventActions : jsonElement, (i10 & 8) != 0 ? bottomSheet.visibility : visibilityConfig, (i10 & 16) != 0 ? bottomSheet.animation : animationConfig, (i10 & 32) != 0 ? bottomSheet.id : str, (i10 & 64) != 0 ? bottomSheet.analytics : analyticsConfig, (i10 & 128) != 0 ? bottomSheet.dataProvider : dataProviderConfig, (i10 & 256) != 0 ? bottomSheet.nudge : nudgeConfig, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? bottomSheet.content : layoutComponent, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? bottomSheet.skipHalfExpanded : z10, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? bottomSheet.materialStyle : materialStyle, (i10 & 4096) != 0 ? bottomSheet.bindings : map);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ComponentModifier getModifier() {
            return this.modifier;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final LayoutComponent getContent() {
            return this.content;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final boolean getSkipHalfExpanded() {
            return this.skipHalfExpanded;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final MaterialStyle getMaterialStyle() {
            return this.materialStyle;
        }

        public final Map<String, String> component13() {
            return this.bindings;
        }

        public final List<JsonElement> component2() {
            return this.actions;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JsonElement getEventActions() {
            return this.eventActions;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final VisibilityConfig getVisibility() {
            return this.visibility;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final AnimationConfig getAnimation() {
            return this.animation;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final BottomSheet copy(ComponentModifier modifier, List<? extends JsonElement> actions, JsonElement eventActions, VisibilityConfig visibility, AnimationConfig animation, String id2, AnalyticsConfig analytics, DataProviderConfig dataProvider, NudgeConfig nudge, LayoutComponent content, boolean skipHalfExpanded, MaterialStyle materialStyle, Map<String, String> bindings) {
            return new BottomSheet(modifier, actions, eventActions, visibility, animation, id2, analytics, dataProvider, nudge, content, skipHalfExpanded, materialStyle, bindings);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BottomSheet)) {
                return false;
            }
            BottomSheet bottomSheet = (BottomSheet) other;
            return Intrinsics.areEqual(this.modifier, bottomSheet.modifier) && Intrinsics.areEqual(this.actions, bottomSheet.actions) && Intrinsics.areEqual(this.eventActions, bottomSheet.eventActions) && Intrinsics.areEqual(this.visibility, bottomSheet.visibility) && Intrinsics.areEqual(this.animation, bottomSheet.animation) && Intrinsics.areEqual(this.id, bottomSheet.id) && Intrinsics.areEqual(this.analytics, bottomSheet.analytics) && Intrinsics.areEqual(this.dataProvider, bottomSheet.dataProvider) && Intrinsics.areEqual(this.nudge, bottomSheet.nudge) && Intrinsics.areEqual(this.content, bottomSheet.content) && this.skipHalfExpanded == bottomSheet.skipHalfExpanded && Intrinsics.areEqual(this.materialStyle, bottomSheet.materialStyle) && Intrinsics.areEqual(this.bindings, bottomSheet.bindings);
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public List<JsonElement> getActions() {
            return this.actions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnimationConfig getAnimation() {
            return this.animation;
        }

        public final Map<String, String> getBindings() {
            return this.bindings;
        }

        public final LayoutComponent getContent() {
            return this.content;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public JsonElement getEventActions() {
            return this.eventActions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public String getId() {
            return this.id;
        }

        public final MaterialStyle getMaterialStyle() {
            return this.materialStyle;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public ComponentModifier getModifier() {
            return this.modifier;
        }

        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final boolean getSkipHalfExpanded() {
            return this.skipHalfExpanded;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public VisibilityConfig getVisibility() {
            return this.visibility;
        }

        public int hashCode() {
            ComponentModifier componentModifier = this.modifier;
            int iHashCode = (componentModifier == null ? 0 : componentModifier.hashCode()) * 31;
            List<JsonElement> list = this.actions;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            JsonElement jsonElement = this.eventActions;
            int iHashCode3 = (iHashCode2 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
            VisibilityConfig visibilityConfig = this.visibility;
            int iHashCode4 = (iHashCode3 + (visibilityConfig == null ? 0 : visibilityConfig.hashCode())) * 31;
            AnimationConfig animationConfig = this.animation;
            int iHashCode5 = (iHashCode4 + (animationConfig == null ? 0 : animationConfig.hashCode())) * 31;
            String str = this.id;
            int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
            AnalyticsConfig analyticsConfig = this.analytics;
            int iHashCode7 = (iHashCode6 + (analyticsConfig == null ? 0 : analyticsConfig.hashCode())) * 31;
            DataProviderConfig dataProviderConfig = this.dataProvider;
            int iHashCode8 = (iHashCode7 + (dataProviderConfig == null ? 0 : dataProviderConfig.hashCode())) * 31;
            NudgeConfig nudgeConfig = this.nudge;
            int iHashCode9 = (iHashCode8 + (nudgeConfig == null ? 0 : nudgeConfig.hashCode())) * 31;
            LayoutComponent layoutComponent = this.content;
            int iHashCode10 = (((iHashCode9 + (layoutComponent == null ? 0 : layoutComponent.hashCode())) * 31) + Boolean.hashCode(this.skipHalfExpanded)) * 31;
            MaterialStyle materialStyle = this.materialStyle;
            int iHashCode11 = (iHashCode10 + (materialStyle == null ? 0 : materialStyle.hashCode())) * 31;
            Map<String, String> map = this.bindings;
            return iHashCode11 + (map != null ? map.hashCode() : 0);
        }

        public String toString() {
            return "BottomSheet(modifier=" + this.modifier + ", actions=" + this.actions + ", eventActions=" + this.eventActions + ", visibility=" + this.visibility + ", animation=" + this.animation + ", id=" + this.id + ", analytics=" + this.analytics + ", dataProvider=" + this.dataProvider + ", nudge=" + this.nudge + ", content=" + this.content + ", skipHalfExpanded=" + this.skipHalfExpanded + ", materialStyle=" + this.materialStyle + ", bindings=" + this.bindings + ")";
        }

        public /* synthetic */ BottomSheet(ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, LayoutComponent layoutComponent, boolean z10, MaterialStyle materialStyle, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : componentModifier, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : jsonElement, (i10 & 8) != 0 ? null : visibilityConfig, (i10 & 16) != 0 ? null : animationConfig, (i10 & 32) != 0 ? null : str, (i10 & 64) != 0 ? null : analyticsConfig, (i10 & 128) != 0 ? null : dataProviderConfig, (i10 & 256) != 0 ? null : nudgeConfig, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : layoutComponent, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? true : z10, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : materialStyle, (i10 & 4096) != 0 ? null : map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public BottomSheet(ComponentModifier componentModifier, List<? extends JsonElement> list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, LayoutComponent layoutComponent, boolean z10, MaterialStyle materialStyle, Map<String, String> map) {
            super(null);
            this.modifier = componentModifier;
            this.actions = list;
            this.eventActions = jsonElement;
            this.visibility = visibilityConfig;
            this.animation = animationConfig;
            this.id = str;
            this.analytics = analyticsConfig;
            this.dataProvider = dataProviderConfig;
            this.nudge = nudgeConfig;
            this.content = layoutComponent;
            this.skipHalfExpanded = z10;
            this.materialStyle = materialStyle;
            this.bindings = map;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b-\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BÁ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0019\u0012\u0016\b\u0002\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00109\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\t\u0010@\u001a\u00020\u0013HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u0010D\u001a\u00020\u0019HÆ\u0003J\u0017\u0010E\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001bHÆ\u0003JÃ\u0001\u0010F\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0018\u001a\u00020\u00192\u0016\b\u0002\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001bHÆ\u0001J\u0013\u0010G\u001a\u00020\u00192\b\u0010H\u001a\u0004\u0018\u00010IHÖ\u0003J\t\u0010J\u001a\u00020KHÖ\u0001J\t\u0010L\u001a\u00020\rHÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0014\u0010\u0012\u001a\u00020\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b2\u0010!R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b3\u0010)R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u001f\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\b6\u00107¨\u0006M"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Box;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "modifier", "Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "actions", "", "Lkotlinx/serialization/json/JsonElement;", "eventActions", "visibility", "Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "animation", "Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "id", "", "analytics", "Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "dataProvider", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "transitions", "Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;", "nudge", "Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "children", "contentAlignment", "propagateMinConstraints", "", "bindings", "", "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;Ljava/util/List;Ljava/lang/String;ZLjava/util/Map;)V", "getModifier", "()Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "getActions", "()Ljava/util/List;", "getEventActions", "()Lkotlinx/serialization/json/JsonElement;", "getVisibility", "()Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "getAnimation", "()Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "getId", "()Ljava/lang/String;", "getAnalytics", "()Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "getDataProvider", "()Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "getTransitions", "()Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;", "getNudge", "()Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "getChildren", "getContentAlignment", "getPropagateMinConstraints", "()Z", "getBindings", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Box extends LayoutComponent {
        public static final int $stable = 0;
        private final List<JsonElement> actions;
        private final AnalyticsConfig analytics;
        private final AnimationConfig animation;
        private final Map<String, String> bindings;
        private final List<LayoutComponent> children;
        private final String contentAlignment;
        private final DataProviderConfig dataProvider;
        private final JsonElement eventActions;
        private final String id;
        private final ComponentModifier modifier;
        private final NudgeConfig nudge;
        private final boolean propagateMinConstraints;
        private final TransitionList transitions;
        private final VisibilityConfig visibility;

        public Box() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, false, null, 16383, null);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ComponentModifier getModifier() {
            return this.modifier;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final List<LayoutComponent> component11() {
            return this.children;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getContentAlignment() {
            return this.contentAlignment;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final boolean getPropagateMinConstraints() {
            return this.propagateMinConstraints;
        }

        public final Map<String, String> component14() {
            return this.bindings;
        }

        public final List<JsonElement> component2() {
            return this.actions;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JsonElement getEventActions() {
            return this.eventActions;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final VisibilityConfig getVisibility() {
            return this.visibility;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final AnimationConfig getAnimation() {
            return this.animation;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final TransitionList getTransitions() {
            return this.transitions;
        }

        public final Box copy(ComponentModifier modifier, List<? extends JsonElement> actions, JsonElement eventActions, VisibilityConfig visibility, AnimationConfig animation, String id2, AnalyticsConfig analytics, DataProviderConfig dataProvider, TransitionList transitions, NudgeConfig nudge, List<? extends LayoutComponent> children, String contentAlignment, boolean propagateMinConstraints, Map<String, String> bindings) {
            Intrinsics.checkNotNullParameter(transitions, "transitions");
            Intrinsics.checkNotNullParameter(children, "children");
            return new Box(modifier, actions, eventActions, visibility, animation, id2, analytics, dataProvider, transitions, nudge, children, contentAlignment, propagateMinConstraints, bindings);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Box)) {
                return false;
            }
            Box box = (Box) other;
            return Intrinsics.areEqual(this.modifier, box.modifier) && Intrinsics.areEqual(this.actions, box.actions) && Intrinsics.areEqual(this.eventActions, box.eventActions) && Intrinsics.areEqual(this.visibility, box.visibility) && Intrinsics.areEqual(this.animation, box.animation) && Intrinsics.areEqual(this.id, box.id) && Intrinsics.areEqual(this.analytics, box.analytics) && Intrinsics.areEqual(this.dataProvider, box.dataProvider) && Intrinsics.areEqual(this.transitions, box.transitions) && Intrinsics.areEqual(this.nudge, box.nudge) && Intrinsics.areEqual(this.children, box.children) && Intrinsics.areEqual(this.contentAlignment, box.contentAlignment) && this.propagateMinConstraints == box.propagateMinConstraints && Intrinsics.areEqual(this.bindings, box.bindings);
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public List<JsonElement> getActions() {
            return this.actions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnimationConfig getAnimation() {
            return this.animation;
        }

        public final Map<String, String> getBindings() {
            return this.bindings;
        }

        public final List<LayoutComponent> getChildren() {
            return this.children;
        }

        public final String getContentAlignment() {
            return this.contentAlignment;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public JsonElement getEventActions() {
            return this.eventActions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public String getId() {
            return this.id;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public ComponentModifier getModifier() {
            return this.modifier;
        }

        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final boolean getPropagateMinConstraints() {
            return this.propagateMinConstraints;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public TransitionList getTransitions() {
            return this.transitions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public VisibilityConfig getVisibility() {
            return this.visibility;
        }

        public int hashCode() {
            ComponentModifier componentModifier = this.modifier;
            int iHashCode = (componentModifier == null ? 0 : componentModifier.hashCode()) * 31;
            List<JsonElement> list = this.actions;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            JsonElement jsonElement = this.eventActions;
            int iHashCode3 = (iHashCode2 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
            VisibilityConfig visibilityConfig = this.visibility;
            int iHashCode4 = (iHashCode3 + (visibilityConfig == null ? 0 : visibilityConfig.hashCode())) * 31;
            AnimationConfig animationConfig = this.animation;
            int iHashCode5 = (iHashCode4 + (animationConfig == null ? 0 : animationConfig.hashCode())) * 31;
            String str = this.id;
            int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
            AnalyticsConfig analyticsConfig = this.analytics;
            int iHashCode7 = (iHashCode6 + (analyticsConfig == null ? 0 : analyticsConfig.hashCode())) * 31;
            DataProviderConfig dataProviderConfig = this.dataProvider;
            int iHashCode8 = (((iHashCode7 + (dataProviderConfig == null ? 0 : dataProviderConfig.hashCode())) * 31) + this.transitions.hashCode()) * 31;
            NudgeConfig nudgeConfig = this.nudge;
            int iHashCode9 = (((iHashCode8 + (nudgeConfig == null ? 0 : nudgeConfig.hashCode())) * 31) + this.children.hashCode()) * 31;
            String str2 = this.contentAlignment;
            int iHashCode10 = (((iHashCode9 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.propagateMinConstraints)) * 31;
            Map<String, String> map = this.bindings;
            return iHashCode10 + (map != null ? map.hashCode() : 0);
        }

        public /* synthetic */ Box(ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, TransitionList transitionList, NudgeConfig nudgeConfig, List list2, String str2, boolean z10, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : componentModifier, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : jsonElement, (i10 & 8) != 0 ? null : visibilityConfig, (i10 & 16) != 0 ? null : animationConfig, (i10 & 32) != 0 ? null : str, (i10 & 64) != 0 ? null : analyticsConfig, (i10 & 128) != 0 ? null : dataProviderConfig, (i10 & 256) != 0 ? TransitionList.INSTANCE.getEMPTY() : transitionList, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : nudgeConfig, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? CollectionsKt.emptyList() : list2, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str2, (i10 & 4096) != 0 ? false : z10, (i10 & 8192) != 0 ? null : map);
        }

        public String toString() {
            return "Box(modifier=" + this.modifier + ", actions=" + this.actions + ", eventActions=" + this.eventActions + pdEt.piUGxljId + this.visibility + ", animation=" + this.animation + ", id=" + this.id + ", analytics=" + this.analytics + ", dataProvider=" + this.dataProvider + ", transitions=" + this.transitions + ", nudge=" + this.nudge + ", children=" + this.children + ", contentAlignment=" + this.contentAlignment + ", propagateMinConstraints=" + this.propagateMinConstraints + ", bindings=" + this.bindings + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Box(ComponentModifier componentModifier, List<? extends JsonElement> list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, TransitionList transitions, NudgeConfig nudgeConfig, List<? extends LayoutComponent> children, String str2, boolean z10, Map<String, String> map) {
            super(null);
            Intrinsics.checkNotNullParameter(transitions, "transitions");
            Intrinsics.checkNotNullParameter(children, "children");
            this.modifier = componentModifier;
            this.actions = list;
            this.eventActions = jsonElement;
            this.visibility = visibilityConfig;
            this.animation = animationConfig;
            this.id = str;
            this.analytics = analyticsConfig;
            this.dataProvider = dataProviderConfig;
            this.transitions = transitions;
            this.nudge = nudgeConfig;
            this.children = children;
            this.contentAlignment = str2;
            this.propagateMinConstraints = z10;
            this.bindings = map;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\bA\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B©\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\r\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#\u0012\u0016\b\u0002\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010%¢\u0006\u0004\b&\u0010'J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010N\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\t\u0010U\u001a\u00020\u0013HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\t\u0010W\u001a\u00020\rHÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0010\u0010`\u001a\u0004\u0018\u00010 HÆ\u0003¢\u0006\u0002\u0010FJ\u0010\u0010a\u001a\u0004\u0018\u00010 HÆ\u0003¢\u0006\u0002\u0010FJ\u000b\u0010b\u001a\u0004\u0018\u00010#HÆ\u0003J\u0017\u0010c\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010%HÆ\u0003J°\u0002\u0010d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\r2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2\u0016\b\u0002\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010%HÆ\u0001¢\u0006\u0002\u0010eJ\u0013\u0010f\u001a\u00020g2\b\u0010h\u001a\u0004\u0018\u00010iHÖ\u0003J\t\u0010j\u001a\u00020 HÖ\u0001J\t\u0010k\u001a\u00020\rHÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0014\u0010\u0012\u001a\u00020\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0011\u0010\u0016\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b<\u00103R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b=\u00103R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b>\u00103R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b?\u00103R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b@\u00103R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bA\u00103R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bB\u00103R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bC\u00103R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bD\u00103R\u0015\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\n\n\u0002\u0010G\u001a\u0004\bE\u0010FR\u0015\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\n\n\u0002\u0010G\u001a\u0004\bH\u0010FR\u0013\u0010\"\u001a\u0004\u0018\u00010#¢\u0006\b\n\u0000\u001a\u0004\bI\u0010JR\u001f\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010%¢\u0006\b\n\u0000\u001a\u0004\bK\u0010L¨\u0006l"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Button;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "modifier", "Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "actions", "", "Lkotlinx/serialization/json/JsonElement;", "eventActions", "visibility", "Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "animation", "Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "id", "", "analytics", "Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "dataProvider", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "transitions", "Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;", "nudge", "Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "content", "clickId", p497q7.SFMiYa.INSURANCE_VARIENT, p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "leadingIcon", "trailingIcon", "containerColor", "contentColor", "borderColor", "shapeRadius", "", "elevation", "font", "Lcom/paytm/sprint/sdk/sdui/engine/FontConfig;", "bindings", "", "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/paytm/sprint/sdk/sdui/engine/FontConfig;Ljava/util/Map;)V", "getModifier", "()Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "getActions", "()Ljava/util/List;", "getEventActions", "()Lkotlinx/serialization/json/JsonElement;", "getVisibility", "()Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "getAnimation", "()Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "getId", "()Ljava/lang/String;", "getAnalytics", "()Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "getDataProvider", "()Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "getTransitions", "()Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;", "getNudge", "()Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "getContent", "getClickId", "getVariant", "getEnabled", "getLeadingIcon", "getTrailingIcon", "getContainerColor", "getContentColor", "getBorderColor", "getShapeRadius", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getElevation", "getFont", "()Lcom/paytm/sprint/sdk/sdui/engine/FontConfig;", "getBindings", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "copy", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/paytm/sprint/sdk/sdui/engine/FontConfig;Ljava/util/Map;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Button;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Button extends LayoutComponent {
        public static final int $stable = 0;
        private final List<JsonElement> actions;
        private final AnalyticsConfig analytics;
        private final AnimationConfig animation;
        private final Map<String, String> bindings;
        private final String borderColor;
        private final String clickId;
        private final String containerColor;
        private final String content;
        private final String contentColor;
        private final DataProviderConfig dataProvider;
        private final Integer elevation;
        private final String enabled;
        private final JsonElement eventActions;
        private final FontConfig font;
        private final String id;
        private final String leadingIcon;
        private final ComponentModifier modifier;
        private final NudgeConfig nudge;
        private final Integer shapeRadius;
        private final String trailingIcon;
        private final TransitionList transitions;
        private final String variant;
        private final VisibilityConfig visibility;

        public Button() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 8388607, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Button copy$default(Button button, ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, TransitionList transitionList, NudgeConfig nudgeConfig, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Integer num, Integer num2, FontConfig fontConfig, Map map, int i10, Object obj) {
            Map map2;
            FontConfig fontConfig2;
            ComponentModifier componentModifier2 = (i10 & 1) != 0 ? button.modifier : componentModifier;
            List list2 = (i10 & 2) != 0 ? button.actions : list;
            JsonElement jsonElement2 = (i10 & 4) != 0 ? button.eventActions : jsonElement;
            VisibilityConfig visibilityConfig2 = (i10 & 8) != 0 ? button.visibility : visibilityConfig;
            AnimationConfig animationConfig2 = (i10 & 16) != 0 ? button.animation : animationConfig;
            String str11 = (i10 & 32) != 0 ? button.id : str;
            AnalyticsConfig analyticsConfig2 = (i10 & 64) != 0 ? button.analytics : analyticsConfig;
            DataProviderConfig dataProviderConfig2 = (i10 & 128) != 0 ? button.dataProvider : dataProviderConfig;
            TransitionList transitionList2 = (i10 & 256) != 0 ? button.transitions : transitionList;
            NudgeConfig nudgeConfig2 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? button.nudge : nudgeConfig;
            String str12 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? button.content : str2;
            String str13 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? button.clickId : str3;
            String str14 = (i10 & 4096) != 0 ? button.variant : str4;
            String str15 = (i10 & 8192) != 0 ? button.enabled : str5;
            ComponentModifier componentModifier3 = componentModifier2;
            String str16 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? button.leadingIcon : str6;
            String str17 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? button.trailingIcon : str7;
            String str18 = (i10 & 65536) != 0 ? button.containerColor : str8;
            String str19 = (i10 & 131072) != 0 ? button.contentColor : str9;
            String str20 = (i10 & 262144) != 0 ? button.borderColor : str10;
            Integer num3 = (i10 & 524288) != 0 ? button.shapeRadius : num;
            Integer num4 = (i10 & 1048576) != 0 ? button.elevation : num2;
            FontConfig fontConfig3 = (i10 & 2097152) != 0 ? button.font : fontConfig;
            if ((i10 & 4194304) != 0) {
                fontConfig2 = fontConfig3;
                map2 = button.bindings;
            } else {
                map2 = map;
                fontConfig2 = fontConfig3;
            }
            return button.copy(componentModifier3, list2, jsonElement2, visibilityConfig2, animationConfig2, str11, analyticsConfig2, dataProviderConfig2, transitionList2, nudgeConfig2, str12, str13, str14, str15, str16, str17, str18, str19, str20, num3, num4, fontConfig2, map2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ComponentModifier getModifier() {
            return this.modifier;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getContent() {
            return this.content;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getClickId() {
            return this.clickId;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getVariant() {
            return this.variant;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getEnabled() {
            return this.enabled;
        }

        /* JADX INFO: renamed from: component15, reason: from getter */
        public final String getLeadingIcon() {
            return this.leadingIcon;
        }

        /* JADX INFO: renamed from: component16, reason: from getter */
        public final String getTrailingIcon() {
            return this.trailingIcon;
        }

        /* JADX INFO: renamed from: component17, reason: from getter */
        public final String getContainerColor() {
            return this.containerColor;
        }

        /* JADX INFO: renamed from: component18, reason: from getter */
        public final String getContentColor() {
            return this.contentColor;
        }

        /* JADX INFO: renamed from: component19, reason: from getter */
        public final String getBorderColor() {
            return this.borderColor;
        }

        public final List<JsonElement> component2() {
            return this.actions;
        }

        /* JADX INFO: renamed from: component20, reason: from getter */
        public final Integer getShapeRadius() {
            return this.shapeRadius;
        }

        /* JADX INFO: renamed from: component21, reason: from getter */
        public final Integer getElevation() {
            return this.elevation;
        }

        /* JADX INFO: renamed from: component22, reason: from getter */
        public final FontConfig getFont() {
            return this.font;
        }

        public final Map<String, String> component23() {
            return this.bindings;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JsonElement getEventActions() {
            return this.eventActions;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final VisibilityConfig getVisibility() {
            return this.visibility;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final AnimationConfig getAnimation() {
            return this.animation;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final TransitionList getTransitions() {
            return this.transitions;
        }

        public final Button copy(ComponentModifier modifier, List<? extends JsonElement> actions, JsonElement eventActions, VisibilityConfig visibility, AnimationConfig animation, String id2, AnalyticsConfig analytics, DataProviderConfig dataProvider, TransitionList transitions, NudgeConfig nudge, String content, String clickId, String variant, String enabled, String leadingIcon, String trailingIcon, String containerColor, String contentColor, String borderColor, Integer shapeRadius, Integer elevation, FontConfig font, Map<String, String> bindings) {
            Intrinsics.checkNotNullParameter(transitions, "transitions");
            Intrinsics.checkNotNullParameter(content, "content");
            return new Button(modifier, actions, eventActions, visibility, animation, id2, analytics, dataProvider, transitions, nudge, content, clickId, variant, enabled, leadingIcon, trailingIcon, containerColor, contentColor, borderColor, shapeRadius, elevation, font, bindings);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Button)) {
                return false;
            }
            Button button = (Button) other;
            return Intrinsics.areEqual(this.modifier, button.modifier) && Intrinsics.areEqual(this.actions, button.actions) && Intrinsics.areEqual(this.eventActions, button.eventActions) && Intrinsics.areEqual(this.visibility, button.visibility) && Intrinsics.areEqual(this.animation, button.animation) && Intrinsics.areEqual(this.id, button.id) && Intrinsics.areEqual(this.analytics, button.analytics) && Intrinsics.areEqual(this.dataProvider, button.dataProvider) && Intrinsics.areEqual(this.transitions, button.transitions) && Intrinsics.areEqual(this.nudge, button.nudge) && Intrinsics.areEqual(this.content, button.content) && Intrinsics.areEqual(this.clickId, button.clickId) && Intrinsics.areEqual(this.variant, button.variant) && Intrinsics.areEqual(this.enabled, button.enabled) && Intrinsics.areEqual(this.leadingIcon, button.leadingIcon) && Intrinsics.areEqual(this.trailingIcon, button.trailingIcon) && Intrinsics.areEqual(this.containerColor, button.containerColor) && Intrinsics.areEqual(this.contentColor, button.contentColor) && Intrinsics.areEqual(this.borderColor, button.borderColor) && Intrinsics.areEqual(this.shapeRadius, button.shapeRadius) && Intrinsics.areEqual(this.elevation, button.elevation) && Intrinsics.areEqual(this.font, button.font) && Intrinsics.areEqual(this.bindings, button.bindings);
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public List<JsonElement> getActions() {
            return this.actions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnimationConfig getAnimation() {
            return this.animation;
        }

        public final Map<String, String> getBindings() {
            return this.bindings;
        }

        public final String getBorderColor() {
            return this.borderColor;
        }

        public final String getClickId() {
            return this.clickId;
        }

        public final String getContainerColor() {
            return this.containerColor;
        }

        public final String getContent() {
            return this.content;
        }

        public final String getContentColor() {
            return this.contentColor;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        public final Integer getElevation() {
            return this.elevation;
        }

        public final String getEnabled() {
            return this.enabled;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public JsonElement getEventActions() {
            return this.eventActions;
        }

        public final FontConfig getFont() {
            return this.font;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public String getId() {
            return this.id;
        }

        public final String getLeadingIcon() {
            return this.leadingIcon;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public ComponentModifier getModifier() {
            return this.modifier;
        }

        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final Integer getShapeRadius() {
            return this.shapeRadius;
        }

        public final String getTrailingIcon() {
            return this.trailingIcon;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public TransitionList getTransitions() {
            return this.transitions;
        }

        public final String getVariant() {
            return this.variant;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public VisibilityConfig getVisibility() {
            return this.visibility;
        }

        public int hashCode() {
            ComponentModifier componentModifier = this.modifier;
            int iHashCode = (componentModifier == null ? 0 : componentModifier.hashCode()) * 31;
            List<JsonElement> list = this.actions;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            JsonElement jsonElement = this.eventActions;
            int iHashCode3 = (iHashCode2 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
            VisibilityConfig visibilityConfig = this.visibility;
            int iHashCode4 = (iHashCode3 + (visibilityConfig == null ? 0 : visibilityConfig.hashCode())) * 31;
            AnimationConfig animationConfig = this.animation;
            int iHashCode5 = (iHashCode4 + (animationConfig == null ? 0 : animationConfig.hashCode())) * 31;
            String str = this.id;
            int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
            AnalyticsConfig analyticsConfig = this.analytics;
            int iHashCode7 = (iHashCode6 + (analyticsConfig == null ? 0 : analyticsConfig.hashCode())) * 31;
            DataProviderConfig dataProviderConfig = this.dataProvider;
            int iHashCode8 = (((iHashCode7 + (dataProviderConfig == null ? 0 : dataProviderConfig.hashCode())) * 31) + this.transitions.hashCode()) * 31;
            NudgeConfig nudgeConfig = this.nudge;
            int iHashCode9 = (((iHashCode8 + (nudgeConfig == null ? 0 : nudgeConfig.hashCode())) * 31) + this.content.hashCode()) * 31;
            String str2 = this.clickId;
            int iHashCode10 = (iHashCode9 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.variant;
            int iHashCode11 = (iHashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.enabled;
            int iHashCode12 = (iHashCode11 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.leadingIcon;
            int iHashCode13 = (iHashCode12 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.trailingIcon;
            int iHashCode14 = (iHashCode13 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.containerColor;
            int iHashCode15 = (iHashCode14 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.contentColor;
            int iHashCode16 = (iHashCode15 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.borderColor;
            int iHashCode17 = (iHashCode16 + (str9 == null ? 0 : str9.hashCode())) * 31;
            Integer num = this.shapeRadius;
            int iHashCode18 = (iHashCode17 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.elevation;
            int iHashCode19 = (iHashCode18 + (num2 == null ? 0 : num2.hashCode())) * 31;
            FontConfig fontConfig = this.font;
            int iHashCode20 = (iHashCode19 + (fontConfig == null ? 0 : fontConfig.hashCode())) * 31;
            Map<String, String> map = this.bindings;
            return iHashCode20 + (map != null ? map.hashCode() : 0);
        }

        public String toString() {
            return "Button(modifier=" + this.modifier + ", actions=" + this.actions + ", eventActions=" + this.eventActions + ", visibility=" + this.visibility + ", animation=" + this.animation + ", id=" + this.id + ", analytics=" + this.analytics + ", dataProvider=" + this.dataProvider + ", transitions=" + this.transitions + ", nudge=" + this.nudge + ", content=" + this.content + ", clickId=" + this.clickId + ", variant=" + this.variant + ", enabled=" + this.enabled + ", leadingIcon=" + this.leadingIcon + ", trailingIcon=" + this.trailingIcon + ", containerColor=" + this.containerColor + ", contentColor=" + this.contentColor + ", borderColor=" + this.borderColor + ", shapeRadius=" + this.shapeRadius + ", elevation=" + this.elevation + ", font=" + this.font + ", bindings=" + this.bindings + ")";
        }

        public /* synthetic */ Button(ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, TransitionList transitionList, NudgeConfig nudgeConfig, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Integer num, Integer num2, FontConfig fontConfig, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : componentModifier, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : jsonElement, (i10 & 8) != 0 ? null : visibilityConfig, (i10 & 16) != 0 ? null : animationConfig, (i10 & 32) != 0 ? null : str, (i10 & 64) != 0 ? null : analyticsConfig, (i10 & 128) != 0 ? null : dataProviderConfig, (i10 & 256) != 0 ? TransitionList.INSTANCE.getEMPTY() : transitionList, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : nudgeConfig, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? "" : str2, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str3, (i10 & 4096) != 0 ? null : str4, (i10 & 8192) != 0 ? null : str5, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str6, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str7, (i10 & 65536) != 0 ? null : str8, (i10 & 131072) != 0 ? null : str9, (i10 & 262144) != 0 ? null : str10, (i10 & 524288) != 0 ? null : num, (i10 & 1048576) != 0 ? null : num2, (i10 & 2097152) != 0 ? null : fontConfig, (i10 & 4194304) != 0 ? null : map);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Button(ComponentModifier componentModifier, List<? extends JsonElement> list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, TransitionList transitions, NudgeConfig nudgeConfig, String content, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Integer num, Integer num2, FontConfig fontConfig, Map<String, String> map) {
            super(null);
            Intrinsics.checkNotNullParameter(transitions, "transitions");
            Intrinsics.checkNotNullParameter(content, "content");
            this.modifier = componentModifier;
            this.actions = list;
            this.eventActions = jsonElement;
            this.visibility = visibilityConfig;
            this.animation = animationConfig;
            this.id = str;
            this.analytics = analyticsConfig;
            this.dataProvider = dataProviderConfig;
            this.transitions = transitions;
            this.nudge = nudgeConfig;
            this.content = content;
            this.clickId = str2;
            this.variant = str3;
            this.enabled = str4;
            this.leadingIcon = str5;
            this.trailingIcon = str6;
            this.containerColor = str7;
            this.contentColor = str8;
            this.borderColor = str9;
            this.shapeRadius = num;
            this.elevation = num2;
            this.font = fontConfig;
            this.bindings = map;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\b,\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B·\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00108\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\t\u0010?\u001a\u00020\u0013HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005HÆ\u0003J\u0010\u0010B\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0002\u00103J\u0017\u0010C\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001aHÆ\u0003J¾\u0001\u0010D\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001aHÆ\u0001¢\u0006\u0002\u0010EJ\u0013\u0010F\u001a\u00020G2\b\u0010H\u001a\u0004\u0018\u00010IHÖ\u0003J\t\u0010J\u001a\u00020\u0018HÖ\u0001J\t\u0010K\u001a\u00020\rHÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0014\u0010\u0012\u001a\u00020\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u0010 R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\n\n\u0002\u00104\u001a\u0004\b2\u00103R\u001f\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b5\u00106¨\u0006L"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Card;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "modifier", "Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "actions", "", "Lkotlinx/serialization/json/JsonElement;", "eventActions", "visibility", "Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "animation", "Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "id", "", "analytics", "Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "dataProvider", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "transitions", "Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;", "nudge", "Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "children", "elevation", "", "bindings", "", "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;Ljava/util/List;Ljava/lang/Integer;Ljava/util/Map;)V", "getModifier", "()Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "getActions", "()Ljava/util/List;", "getEventActions", "()Lkotlinx/serialization/json/JsonElement;", "getVisibility", "()Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "getAnimation", "()Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "getId", "()Ljava/lang/String;", "getAnalytics", "()Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "getDataProvider", "()Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "getTransitions", "()Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;", "getNudge", "()Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "getChildren", "getElevation", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBindings", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;Ljava/util/List;Ljava/lang/Integer;Ljava/util/Map;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Card;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Card extends LayoutComponent {
        public static final int $stable = 0;
        private final List<JsonElement> actions;
        private final AnalyticsConfig analytics;
        private final AnimationConfig animation;
        private final Map<String, String> bindings;
        private final List<LayoutComponent> children;
        private final DataProviderConfig dataProvider;
        private final Integer elevation;
        private final JsonElement eventActions;
        private final String id;
        private final ComponentModifier modifier;
        private final NudgeConfig nudge;
        private final TransitionList transitions;
        private final VisibilityConfig visibility;

        public Card() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Card copy$default(Card card, ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, TransitionList transitionList, NudgeConfig nudgeConfig, List list2, Integer num, Map map, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                componentModifier = card.modifier;
            }
            return card.copy(componentModifier, (i10 & 2) != 0 ? card.actions : list, (i10 & 4) != 0 ? card.eventActions : jsonElement, (i10 & 8) != 0 ? card.visibility : visibilityConfig, (i10 & 16) != 0 ? card.animation : animationConfig, (i10 & 32) != 0 ? card.id : str, (i10 & 64) != 0 ? card.analytics : analyticsConfig, (i10 & 128) != 0 ? card.dataProvider : dataProviderConfig, (i10 & 256) != 0 ? card.transitions : transitionList, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? card.nudge : nudgeConfig, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? card.children : list2, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? card.elevation : num, (i10 & 4096) != 0 ? card.bindings : map);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ComponentModifier getModifier() {
            return this.modifier;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final List<LayoutComponent> component11() {
            return this.children;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final Integer getElevation() {
            return this.elevation;
        }

        public final Map<String, String> component13() {
            return this.bindings;
        }

        public final List<JsonElement> component2() {
            return this.actions;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JsonElement getEventActions() {
            return this.eventActions;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final VisibilityConfig getVisibility() {
            return this.visibility;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final AnimationConfig getAnimation() {
            return this.animation;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final TransitionList getTransitions() {
            return this.transitions;
        }

        public final Card copy(ComponentModifier modifier, List<? extends JsonElement> actions, JsonElement eventActions, VisibilityConfig visibility, AnimationConfig animation, String id2, AnalyticsConfig analytics, DataProviderConfig dataProvider, TransitionList transitions, NudgeConfig nudge, List<? extends LayoutComponent> children, Integer elevation, Map<String, String> bindings) {
            Intrinsics.checkNotNullParameter(transitions, "transitions");
            Intrinsics.checkNotNullParameter(children, "children");
            return new Card(modifier, actions, eventActions, visibility, animation, id2, analytics, dataProvider, transitions, nudge, children, elevation, bindings);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Card)) {
                return false;
            }
            Card card = (Card) other;
            return Intrinsics.areEqual(this.modifier, card.modifier) && Intrinsics.areEqual(this.actions, card.actions) && Intrinsics.areEqual(this.eventActions, card.eventActions) && Intrinsics.areEqual(this.visibility, card.visibility) && Intrinsics.areEqual(this.animation, card.animation) && Intrinsics.areEqual(this.id, card.id) && Intrinsics.areEqual(this.analytics, card.analytics) && Intrinsics.areEqual(this.dataProvider, card.dataProvider) && Intrinsics.areEqual(this.transitions, card.transitions) && Intrinsics.areEqual(this.nudge, card.nudge) && Intrinsics.areEqual(this.children, card.children) && Intrinsics.areEqual(this.elevation, card.elevation) && Intrinsics.areEqual(this.bindings, card.bindings);
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public List<JsonElement> getActions() {
            return this.actions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnimationConfig getAnimation() {
            return this.animation;
        }

        public final Map<String, String> getBindings() {
            return this.bindings;
        }

        public final List<LayoutComponent> getChildren() {
            return this.children;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        public final Integer getElevation() {
            return this.elevation;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public JsonElement getEventActions() {
            return this.eventActions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public String getId() {
            return this.id;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public ComponentModifier getModifier() {
            return this.modifier;
        }

        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public TransitionList getTransitions() {
            return this.transitions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public VisibilityConfig getVisibility() {
            return this.visibility;
        }

        public int hashCode() {
            ComponentModifier componentModifier = this.modifier;
            int iHashCode = (componentModifier == null ? 0 : componentModifier.hashCode()) * 31;
            List<JsonElement> list = this.actions;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            JsonElement jsonElement = this.eventActions;
            int iHashCode3 = (iHashCode2 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
            VisibilityConfig visibilityConfig = this.visibility;
            int iHashCode4 = (iHashCode3 + (visibilityConfig == null ? 0 : visibilityConfig.hashCode())) * 31;
            AnimationConfig animationConfig = this.animation;
            int iHashCode5 = (iHashCode4 + (animationConfig == null ? 0 : animationConfig.hashCode())) * 31;
            String str = this.id;
            int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
            AnalyticsConfig analyticsConfig = this.analytics;
            int iHashCode7 = (iHashCode6 + (analyticsConfig == null ? 0 : analyticsConfig.hashCode())) * 31;
            DataProviderConfig dataProviderConfig = this.dataProvider;
            int iHashCode8 = (((iHashCode7 + (dataProviderConfig == null ? 0 : dataProviderConfig.hashCode())) * 31) + this.transitions.hashCode()) * 31;
            NudgeConfig nudgeConfig = this.nudge;
            int iHashCode9 = (((iHashCode8 + (nudgeConfig == null ? 0 : nudgeConfig.hashCode())) * 31) + this.children.hashCode()) * 31;
            Integer num = this.elevation;
            int iHashCode10 = (iHashCode9 + (num == null ? 0 : num.hashCode())) * 31;
            Map<String, String> map = this.bindings;
            return iHashCode10 + (map != null ? map.hashCode() : 0);
        }

        public String toString() {
            return "Card(modifier=" + this.modifier + ", actions=" + this.actions + ", eventActions=" + this.eventActions + ", visibility=" + this.visibility + ", animation=" + this.animation + ", id=" + this.id + ", analytics=" + this.analytics + ", dataProvider=" + this.dataProvider + ", transitions=" + this.transitions + ", nudge=" + this.nudge + ", children=" + this.children + ", elevation=" + this.elevation + ", bindings=" + this.bindings + ")";
        }

        public /* synthetic */ Card(ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, TransitionList transitionList, NudgeConfig nudgeConfig, List list2, Integer num, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : componentModifier, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : jsonElement, (i10 & 8) != 0 ? null : visibilityConfig, (i10 & 16) != 0 ? null : animationConfig, (i10 & 32) != 0 ? null : str, (i10 & 64) != 0 ? null : analyticsConfig, (i10 & 128) != 0 ? null : dataProviderConfig, (i10 & 256) != 0 ? TransitionList.INSTANCE.getEMPTY() : transitionList, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : nudgeConfig, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? CollectionsKt.emptyList() : list2, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : num, (i10 & 4096) != 0 ? null : map);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Card(ComponentModifier componentModifier, List<? extends JsonElement> list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, TransitionList transitions, NudgeConfig nudgeConfig, List<? extends LayoutComponent> children, Integer num, Map<String, String> map) {
            super(null);
            Intrinsics.checkNotNullParameter(transitions, "transitions");
            Intrinsics.checkNotNullParameter(children, "children");
            this.modifier = componentModifier;
            this.actions = list;
            this.eventActions = jsonElement;
            this.visibility = visibilityConfig;
            this.animation = animationConfig;
            this.id = str;
            this.analytics = analyticsConfig;
            this.dataProvider = dataProviderConfig;
            this.transitions = transitions;
            this.nudge = nudgeConfig;
            this.children = children;
            this.elevation = num;
            this.bindings = map;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B©\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0018\u0010\u0019J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00101\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\rHÆ\u0003J«\u0001\u0010=\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010>\u001a\u00020?2\b\u0010@\u001a\u0004\u0018\u00010AHÖ\u0003J\t\u0010B\u001a\u00020CHÖ\u0001J\t\u0010D\u001a\u00020\rHÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b,\u0010%R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b-\u0010%R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b.\u0010%R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b/\u0010%¨\u0006E"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Checkbox;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "modifier", "Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "actions", "", "Lkotlinx/serialization/json/JsonElement;", "eventActions", "visibility", "Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "animation", "Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "id", "", "analytics", "Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "dataProvider", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "nudge", "Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "label", "checked", "stateKey", p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getModifier", "()Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "getActions", "()Ljava/util/List;", "getEventActions", "()Lkotlinx/serialization/json/JsonElement;", "getVisibility", "()Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "getAnimation", "()Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "getId", "()Ljava/lang/String;", "getAnalytics", "()Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "getDataProvider", "()Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "getNudge", "()Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "getLabel", "getChecked", "getStateKey", "getEnabled", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Checkbox extends LayoutComponent {
        public static final int $stable = 0;
        private final List<JsonElement> actions;
        private final AnalyticsConfig analytics;
        private final AnimationConfig animation;
        private final String checked;
        private final DataProviderConfig dataProvider;
        private final String enabled;
        private final JsonElement eventActions;
        private final String id;
        private final String label;
        private final ComponentModifier modifier;
        private final NudgeConfig nudge;
        private final String stateKey;
        private final VisibilityConfig visibility;

        public Checkbox() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Checkbox copy$default(Checkbox checkbox, ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, String str2, String str3, String str4, String str5, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                componentModifier = checkbox.modifier;
            }
            return checkbox.copy(componentModifier, (i10 & 2) != 0 ? checkbox.actions : list, (i10 & 4) != 0 ? checkbox.eventActions : jsonElement, (i10 & 8) != 0 ? checkbox.visibility : visibilityConfig, (i10 & 16) != 0 ? checkbox.animation : animationConfig, (i10 & 32) != 0 ? checkbox.id : str, (i10 & 64) != 0 ? checkbox.analytics : analyticsConfig, (i10 & 128) != 0 ? checkbox.dataProvider : dataProviderConfig, (i10 & 256) != 0 ? checkbox.nudge : nudgeConfig, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? checkbox.label : str2, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? checkbox.checked : str3, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? checkbox.stateKey : str4, (i10 & 4096) != 0 ? checkbox.enabled : str5);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ComponentModifier getModifier() {
            return this.modifier;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getChecked() {
            return this.checked;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getStateKey() {
            return this.stateKey;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getEnabled() {
            return this.enabled;
        }

        public final List<JsonElement> component2() {
            return this.actions;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JsonElement getEventActions() {
            return this.eventActions;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final VisibilityConfig getVisibility() {
            return this.visibility;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final AnimationConfig getAnimation() {
            return this.animation;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final Checkbox copy(ComponentModifier modifier, List<? extends JsonElement> actions, JsonElement eventActions, VisibilityConfig visibility, AnimationConfig animation, String id2, AnalyticsConfig analytics, DataProviderConfig dataProvider, NudgeConfig nudge, String label, String checked, String stateKey, String enabled) {
            return new Checkbox(modifier, actions, eventActions, visibility, animation, id2, analytics, dataProvider, nudge, label, checked, stateKey, enabled);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Checkbox)) {
                return false;
            }
            Checkbox checkbox = (Checkbox) other;
            return Intrinsics.areEqual(this.modifier, checkbox.modifier) && Intrinsics.areEqual(this.actions, checkbox.actions) && Intrinsics.areEqual(this.eventActions, checkbox.eventActions) && Intrinsics.areEqual(this.visibility, checkbox.visibility) && Intrinsics.areEqual(this.animation, checkbox.animation) && Intrinsics.areEqual(this.id, checkbox.id) && Intrinsics.areEqual(this.analytics, checkbox.analytics) && Intrinsics.areEqual(this.dataProvider, checkbox.dataProvider) && Intrinsics.areEqual(this.nudge, checkbox.nudge) && Intrinsics.areEqual(this.label, checkbox.label) && Intrinsics.areEqual(this.checked, checkbox.checked) && Intrinsics.areEqual(this.stateKey, checkbox.stateKey) && Intrinsics.areEqual(this.enabled, checkbox.enabled);
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public List<JsonElement> getActions() {
            return this.actions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnimationConfig getAnimation() {
            return this.animation;
        }

        public final String getChecked() {
            return this.checked;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        public final String getEnabled() {
            return this.enabled;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public JsonElement getEventActions() {
            return this.eventActions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public String getId() {
            return this.id;
        }

        public final String getLabel() {
            return this.label;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public ComponentModifier getModifier() {
            return this.modifier;
        }

        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final String getStateKey() {
            return this.stateKey;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public VisibilityConfig getVisibility() {
            return this.visibility;
        }

        public int hashCode() {
            ComponentModifier componentModifier = this.modifier;
            int iHashCode = (componentModifier == null ? 0 : componentModifier.hashCode()) * 31;
            List<JsonElement> list = this.actions;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            JsonElement jsonElement = this.eventActions;
            int iHashCode3 = (iHashCode2 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
            VisibilityConfig visibilityConfig = this.visibility;
            int iHashCode4 = (iHashCode3 + (visibilityConfig == null ? 0 : visibilityConfig.hashCode())) * 31;
            AnimationConfig animationConfig = this.animation;
            int iHashCode5 = (iHashCode4 + (animationConfig == null ? 0 : animationConfig.hashCode())) * 31;
            String str = this.id;
            int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
            AnalyticsConfig analyticsConfig = this.analytics;
            int iHashCode7 = (iHashCode6 + (analyticsConfig == null ? 0 : analyticsConfig.hashCode())) * 31;
            DataProviderConfig dataProviderConfig = this.dataProvider;
            int iHashCode8 = (iHashCode7 + (dataProviderConfig == null ? 0 : dataProviderConfig.hashCode())) * 31;
            NudgeConfig nudgeConfig = this.nudge;
            int iHashCode9 = (iHashCode8 + (nudgeConfig == null ? 0 : nudgeConfig.hashCode())) * 31;
            String str2 = this.label;
            int iHashCode10 = (iHashCode9 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.checked;
            int iHashCode11 = (iHashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.stateKey;
            int iHashCode12 = (iHashCode11 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.enabled;
            return iHashCode12 + (str5 != null ? str5.hashCode() : 0);
        }

        public /* synthetic */ Checkbox(ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, String str2, String str3, String str4, String str5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : componentModifier, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : jsonElement, (i10 & 8) != 0 ? null : visibilityConfig, (i10 & 16) != 0 ? null : animationConfig, (i10 & 32) != 0 ? null : str, (i10 & 64) != 0 ? null : analyticsConfig, (i10 & 128) != 0 ? null : dataProviderConfig, (i10 & 256) != 0 ? null : nudgeConfig, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str2, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str3, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str4, (i10 & 4096) != 0 ? null : str5);
        }

        public String toString() {
            return "Checkbox(modifier=" + this.modifier + ", actions=" + this.actions + ", eventActions=" + this.eventActions + dmEsJK.JxeqIFYOCTUF + this.visibility + ", animation=" + this.animation + ", id=" + this.id + ", analytics=" + this.analytics + ", dataProvider=" + this.dataProvider + ", nudge=" + this.nudge + ", label=" + this.label + ", checked=" + this.checked + ", stateKey=" + this.stateKey + ", enabled=" + this.enabled + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Checkbox(ComponentModifier componentModifier, List<? extends JsonElement> list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, String str2, String str3, String str4, String str5) {
            super(null);
            this.modifier = componentModifier;
            this.actions = list;
            this.eventActions = jsonElement;
            this.visibility = visibilityConfig;
            this.animation = animationConfig;
            this.id = str;
            this.analytics = analyticsConfig;
            this.dataProvider = dataProviderConfig;
            this.nudge = nudgeConfig;
            this.label = str2;
            this.checked = str3;
            this.stateKey = str4;
            this.enabled = str5;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b/\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BÍ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\u0016\b\u0002\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0010\u0010E\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0002\u00104J\u0010\u0010F\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0002\u00104J\u0017\u0010G\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001bHÆ\u0003JÔ\u0001\u0010H\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0016\b\u0002\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001bHÆ\u0001¢\u0006\u0002\u0010IJ\u0013\u0010J\u001a\u00020K2\b\u0010L\u001a\u0004\u0018\u00010MHÖ\u0003J\t\u0010N\u001a\u00020\u0018HÖ\u0001J\t\u0010O\u001a\u00020\rHÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b0\u0010)R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b1\u0010)R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b2\u0010)R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\n\n\u0002\u00105\u001a\u0004\b3\u00104R\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\n\n\u0002\u00105\u001a\u0004\b6\u00104R\u001f\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\b7\u00108¨\u0006P"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$CircularProgress;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "modifier", "Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "actions", "", "Lkotlinx/serialization/json/JsonElement;", "eventActions", "visibility", "Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "animation", "Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "id", "", "analytics", "Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "dataProvider", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "nudge", "Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "progress", "color", "trackColor", "strokeWidth", "", "animateMs", "bindings", "", "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/Map;)V", "getModifier", "()Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "getActions", "()Ljava/util/List;", "getEventActions", "()Lkotlinx/serialization/json/JsonElement;", "getVisibility", "()Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "getAnimation", "()Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "getId", "()Ljava/lang/String;", "getAnalytics", "()Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "getDataProvider", "()Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "getNudge", "()Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "getProgress", "getColor", "getTrackColor", "getStrokeWidth", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAnimateMs", "getBindings", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/Map;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$CircularProgress;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CircularProgress extends LayoutComponent {
        public static final int $stable = 0;
        private final List<JsonElement> actions;
        private final AnalyticsConfig analytics;
        private final Integer animateMs;
        private final AnimationConfig animation;
        private final Map<String, String> bindings;
        private final String color;
        private final DataProviderConfig dataProvider;
        private final JsonElement eventActions;
        private final String id;
        private final ComponentModifier modifier;
        private final NudgeConfig nudge;
        private final String progress;
        private final Integer strokeWidth;
        private final String trackColor;
        private final VisibilityConfig visibility;

        public CircularProgress() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ComponentModifier getModifier() {
            return this.modifier;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getProgress() {
            return this.progress;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getColor() {
            return this.color;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getTrackColor() {
            return this.trackColor;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final Integer getStrokeWidth() {
            return this.strokeWidth;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final Integer getAnimateMs() {
            return this.animateMs;
        }

        public final Map<String, String> component15() {
            return this.bindings;
        }

        public final List<JsonElement> component2() {
            return this.actions;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JsonElement getEventActions() {
            return this.eventActions;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final VisibilityConfig getVisibility() {
            return this.visibility;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final AnimationConfig getAnimation() {
            return this.animation;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final CircularProgress copy(ComponentModifier modifier, List<? extends JsonElement> actions, JsonElement eventActions, VisibilityConfig visibility, AnimationConfig animation, String id2, AnalyticsConfig analytics, DataProviderConfig dataProvider, NudgeConfig nudge, String progress, String color, String trackColor, Integer strokeWidth, Integer animateMs, Map<String, String> bindings) {
            return new CircularProgress(modifier, actions, eventActions, visibility, animation, id2, analytics, dataProvider, nudge, progress, color, trackColor, strokeWidth, animateMs, bindings);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CircularProgress)) {
                return false;
            }
            CircularProgress circularProgress = (CircularProgress) other;
            return Intrinsics.areEqual(this.modifier, circularProgress.modifier) && Intrinsics.areEqual(this.actions, circularProgress.actions) && Intrinsics.areEqual(this.eventActions, circularProgress.eventActions) && Intrinsics.areEqual(this.visibility, circularProgress.visibility) && Intrinsics.areEqual(this.animation, circularProgress.animation) && Intrinsics.areEqual(this.id, circularProgress.id) && Intrinsics.areEqual(this.analytics, circularProgress.analytics) && Intrinsics.areEqual(this.dataProvider, circularProgress.dataProvider) && Intrinsics.areEqual(this.nudge, circularProgress.nudge) && Intrinsics.areEqual(this.progress, circularProgress.progress) && Intrinsics.areEqual(this.color, circularProgress.color) && Intrinsics.areEqual(this.trackColor, circularProgress.trackColor) && Intrinsics.areEqual(this.strokeWidth, circularProgress.strokeWidth) && Intrinsics.areEqual(this.animateMs, circularProgress.animateMs) && Intrinsics.areEqual(this.bindings, circularProgress.bindings);
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public List<JsonElement> getActions() {
            return this.actions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        public final Integer getAnimateMs() {
            return this.animateMs;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnimationConfig getAnimation() {
            return this.animation;
        }

        public final Map<String, String> getBindings() {
            return this.bindings;
        }

        public final String getColor() {
            return this.color;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public JsonElement getEventActions() {
            return this.eventActions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public String getId() {
            return this.id;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public ComponentModifier getModifier() {
            return this.modifier;
        }

        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final String getProgress() {
            return this.progress;
        }

        public final Integer getStrokeWidth() {
            return this.strokeWidth;
        }

        public final String getTrackColor() {
            return this.trackColor;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public VisibilityConfig getVisibility() {
            return this.visibility;
        }

        public int hashCode() {
            ComponentModifier componentModifier = this.modifier;
            int iHashCode = (componentModifier == null ? 0 : componentModifier.hashCode()) * 31;
            List<JsonElement> list = this.actions;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            JsonElement jsonElement = this.eventActions;
            int iHashCode3 = (iHashCode2 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
            VisibilityConfig visibilityConfig = this.visibility;
            int iHashCode4 = (iHashCode3 + (visibilityConfig == null ? 0 : visibilityConfig.hashCode())) * 31;
            AnimationConfig animationConfig = this.animation;
            int iHashCode5 = (iHashCode4 + (animationConfig == null ? 0 : animationConfig.hashCode())) * 31;
            String str = this.id;
            int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
            AnalyticsConfig analyticsConfig = this.analytics;
            int iHashCode7 = (iHashCode6 + (analyticsConfig == null ? 0 : analyticsConfig.hashCode())) * 31;
            DataProviderConfig dataProviderConfig = this.dataProvider;
            int iHashCode8 = (iHashCode7 + (dataProviderConfig == null ? 0 : dataProviderConfig.hashCode())) * 31;
            NudgeConfig nudgeConfig = this.nudge;
            int iHashCode9 = (iHashCode8 + (nudgeConfig == null ? 0 : nudgeConfig.hashCode())) * 31;
            String str2 = this.progress;
            int iHashCode10 = (iHashCode9 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.color;
            int iHashCode11 = (iHashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.trackColor;
            int iHashCode12 = (iHashCode11 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Integer num = this.strokeWidth;
            int iHashCode13 = (iHashCode12 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.animateMs;
            int iHashCode14 = (iHashCode13 + (num2 == null ? 0 : num2.hashCode())) * 31;
            Map<String, String> map = this.bindings;
            return iHashCode14 + (map != null ? map.hashCode() : 0);
        }

        public String toString() {
            return "CircularProgress(modifier=" + this.modifier + ", actions=" + this.actions + ", eventActions=" + this.eventActions + ", visibility=" + this.visibility + ", animation=" + this.animation + ", id=" + this.id + ", analytics=" + this.analytics + ", dataProvider=" + this.dataProvider + ", nudge=" + this.nudge + ", progress=" + this.progress + ", color=" + this.color + ", trackColor=" + this.trackColor + ", strokeWidth=" + this.strokeWidth + ", animateMs=" + this.animateMs + ", bindings=" + this.bindings + ")";
        }

        public /* synthetic */ CircularProgress(ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, String str2, String str3, String str4, Integer num, Integer num2, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : componentModifier, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : jsonElement, (i10 & 8) != 0 ? null : visibilityConfig, (i10 & 16) != 0 ? null : animationConfig, (i10 & 32) != 0 ? null : str, (i10 & 64) != 0 ? null : analyticsConfig, (i10 & 128) != 0 ? null : dataProviderConfig, (i10 & 256) != 0 ? null : nudgeConfig, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str2, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str3, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str4, (i10 & 4096) != 0 ? null : num, (i10 & 8192) != 0 ? null : num2, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public CircularProgress(ComponentModifier componentModifier, List<? extends JsonElement> list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, String str2, String str3, String str4, Integer num, Integer num2, Map<String, String> map) {
            super(null);
            this.modifier = componentModifier;
            this.actions = list;
            this.eventActions = jsonElement;
            this.visibility = visibilityConfig;
            this.animation = animationConfig;
            this.id = str;
            this.analytics = analyticsConfig;
            this.dataProvider = dataProviderConfig;
            this.nudge = nudgeConfig;
            this.progress = str2;
            this.color = str3;
            this.trackColor = str4;
            this.strokeWidth = num;
            this.animateMs = num2;
            this.bindings = map;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b:\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001Bï\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001c\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001c\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001c\u0012\u0016\b\u0002\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010 ¢\u0006\u0004\b!\u0010\"J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010F\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\t\u0010M\u001a\u00020\u0013HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000f\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0010\u0010R\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0002\u0010;J\t\u0010S\u001a\u00020\u001cHÆ\u0003J\t\u0010T\u001a\u00020\u001cHÆ\u0003J\u0010\u0010U\u001a\u0004\u0018\u00010\u001cHÆ\u0003¢\u0006\u0002\u0010AJ\u0017\u0010V\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010 HÆ\u0003Jö\u0001\u0010W\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001c2\u0016\b\u0002\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010 HÆ\u0001¢\u0006\u0002\u0010XJ\u0013\u0010Y\u001a\u00020\u001c2\b\u0010Z\u001a\u0004\u0018\u00010[HÖ\u0003J\t\u0010\\\u001a\u00020\u001aHÖ\u0001J\t\u0010]\u001a\u00020\rHÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0014\u0010\u0012\u001a\u00020\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b7\u0010&R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b8\u0010.R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b9\u0010.R\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\n\n\u0002\u0010<\u001a\u0004\b:\u0010;R\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0011\u0010\u001d\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b?\u0010>R\u0015\u0010\u001e\u001a\u0004\u0018\u00010\u001c¢\u0006\n\n\u0002\u0010B\u001a\u0004\b@\u0010AR\u001f\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010 ¢\u0006\b\n\u0000\u001a\u0004\bC\u0010D¨\u0006^"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Column;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "modifier", "Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "actions", "", "Lkotlinx/serialization/json/JsonElement;", "eventActions", "visibility", "Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "animation", "Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "id", "", "analytics", "Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "dataProvider", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "transitions", "Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;", "nudge", "Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "children", "verticalArrangement", "horizontalAlignment", "spacing", "", "verticalScroll", "", "showScrollIndicator", "clearFocusOnScroll", "bindings", "", "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ZZLjava/lang/Boolean;Ljava/util/Map;)V", "getModifier", "()Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "getActions", "()Ljava/util/List;", "getEventActions", "()Lkotlinx/serialization/json/JsonElement;", "getVisibility", "()Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "getAnimation", "()Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "getId", "()Ljava/lang/String;", "getAnalytics", "()Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "getDataProvider", "()Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "getTransitions", "()Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;", "getNudge", "()Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "getChildren", "getVerticalArrangement", "getHorizontalAlignment", "getSpacing", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getVerticalScroll", "()Z", "getShowScrollIndicator", "getClearFocusOnScroll", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getBindings", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ZZLjava/lang/Boolean;Ljava/util/Map;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Column;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Column extends LayoutComponent {
        public static final int $stable = 0;
        private final List<JsonElement> actions;
        private final AnalyticsConfig analytics;
        private final AnimationConfig animation;
        private final Map<String, String> bindings;
        private final List<LayoutComponent> children;
        private final Boolean clearFocusOnScroll;
        private final DataProviderConfig dataProvider;
        private final JsonElement eventActions;
        private final String horizontalAlignment;
        private final String id;
        private final ComponentModifier modifier;
        private final NudgeConfig nudge;
        private final boolean showScrollIndicator;
        private final Integer spacing;
        private final TransitionList transitions;
        private final String verticalArrangement;
        private final boolean verticalScroll;
        private final VisibilityConfig visibility;

        public Column() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, 262143, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Column copy$default(Column column, ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, TransitionList transitionList, NudgeConfig nudgeConfig, List list2, String str2, String str3, Integer num, boolean z10, boolean z11, Boolean bool, Map map, int i10, Object obj) {
            Map map2;
            Boolean bool2;
            ComponentModifier componentModifier2 = (i10 & 1) != 0 ? column.modifier : componentModifier;
            List list3 = (i10 & 2) != 0 ? column.actions : list;
            JsonElement jsonElement2 = (i10 & 4) != 0 ? column.eventActions : jsonElement;
            VisibilityConfig visibilityConfig2 = (i10 & 8) != 0 ? column.visibility : visibilityConfig;
            AnimationConfig animationConfig2 = (i10 & 16) != 0 ? column.animation : animationConfig;
            String str4 = (i10 & 32) != 0 ? column.id : str;
            AnalyticsConfig analyticsConfig2 = (i10 & 64) != 0 ? column.analytics : analyticsConfig;
            DataProviderConfig dataProviderConfig2 = (i10 & 128) != 0 ? column.dataProvider : dataProviderConfig;
            TransitionList transitionList2 = (i10 & 256) != 0 ? column.transitions : transitionList;
            NudgeConfig nudgeConfig2 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? column.nudge : nudgeConfig;
            List list4 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? column.children : list2;
            String str5 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? column.verticalArrangement : str2;
            String str6 = (i10 & 4096) != 0 ? column.horizontalAlignment : str3;
            Integer num2 = (i10 & 8192) != 0 ? column.spacing : num;
            ComponentModifier componentModifier3 = componentModifier2;
            boolean z12 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? column.verticalScroll : z10;
            boolean z13 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? column.showScrollIndicator : z11;
            Boolean bool3 = (i10 & 65536) != 0 ? column.clearFocusOnScroll : bool;
            if ((i10 & 131072) != 0) {
                bool2 = bool3;
                map2 = column.bindings;
            } else {
                map2 = map;
                bool2 = bool3;
            }
            return column.copy(componentModifier3, list3, jsonElement2, visibilityConfig2, animationConfig2, str4, analyticsConfig2, dataProviderConfig2, transitionList2, nudgeConfig2, list4, str5, str6, num2, z12, z13, bool2, map2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ComponentModifier getModifier() {
            return this.modifier;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final List<LayoutComponent> component11() {
            return this.children;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getVerticalArrangement() {
            return this.verticalArrangement;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getHorizontalAlignment() {
            return this.horizontalAlignment;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final Integer getSpacing() {
            return this.spacing;
        }

        /* JADX INFO: renamed from: component15, reason: from getter */
        public final boolean getVerticalScroll() {
            return this.verticalScroll;
        }

        /* JADX INFO: renamed from: component16, reason: from getter */
        public final boolean getShowScrollIndicator() {
            return this.showScrollIndicator;
        }

        /* JADX INFO: renamed from: component17, reason: from getter */
        public final Boolean getClearFocusOnScroll() {
            return this.clearFocusOnScroll;
        }

        public final Map<String, String> component18() {
            return this.bindings;
        }

        public final List<JsonElement> component2() {
            return this.actions;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JsonElement getEventActions() {
            return this.eventActions;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final VisibilityConfig getVisibility() {
            return this.visibility;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final AnimationConfig getAnimation() {
            return this.animation;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final TransitionList getTransitions() {
            return this.transitions;
        }

        public final Column copy(ComponentModifier modifier, List<? extends JsonElement> actions, JsonElement eventActions, VisibilityConfig visibility, AnimationConfig animation, String id2, AnalyticsConfig analytics, DataProviderConfig dataProvider, TransitionList transitions, NudgeConfig nudge, List<? extends LayoutComponent> children, String verticalArrangement, String horizontalAlignment, Integer spacing, boolean verticalScroll, boolean showScrollIndicator, Boolean clearFocusOnScroll, Map<String, String> bindings) {
            Intrinsics.checkNotNullParameter(transitions, "transitions");
            Intrinsics.checkNotNullParameter(children, "children");
            return new Column(modifier, actions, eventActions, visibility, animation, id2, analytics, dataProvider, transitions, nudge, children, verticalArrangement, horizontalAlignment, spacing, verticalScroll, showScrollIndicator, clearFocusOnScroll, bindings);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Column)) {
                return false;
            }
            Column column = (Column) other;
            return Intrinsics.areEqual(this.modifier, column.modifier) && Intrinsics.areEqual(this.actions, column.actions) && Intrinsics.areEqual(this.eventActions, column.eventActions) && Intrinsics.areEqual(this.visibility, column.visibility) && Intrinsics.areEqual(this.animation, column.animation) && Intrinsics.areEqual(this.id, column.id) && Intrinsics.areEqual(this.analytics, column.analytics) && Intrinsics.areEqual(this.dataProvider, column.dataProvider) && Intrinsics.areEqual(this.transitions, column.transitions) && Intrinsics.areEqual(this.nudge, column.nudge) && Intrinsics.areEqual(this.children, column.children) && Intrinsics.areEqual(this.verticalArrangement, column.verticalArrangement) && Intrinsics.areEqual(this.horizontalAlignment, column.horizontalAlignment) && Intrinsics.areEqual(this.spacing, column.spacing) && this.verticalScroll == column.verticalScroll && this.showScrollIndicator == column.showScrollIndicator && Intrinsics.areEqual(this.clearFocusOnScroll, column.clearFocusOnScroll) && Intrinsics.areEqual(this.bindings, column.bindings);
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public List<JsonElement> getActions() {
            return this.actions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnimationConfig getAnimation() {
            return this.animation;
        }

        public final Map<String, String> getBindings() {
            return this.bindings;
        }

        public final List<LayoutComponent> getChildren() {
            return this.children;
        }

        public final Boolean getClearFocusOnScroll() {
            return this.clearFocusOnScroll;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public JsonElement getEventActions() {
            return this.eventActions;
        }

        public final String getHorizontalAlignment() {
            return this.horizontalAlignment;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public String getId() {
            return this.id;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public ComponentModifier getModifier() {
            return this.modifier;
        }

        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final boolean getShowScrollIndicator() {
            return this.showScrollIndicator;
        }

        public final Integer getSpacing() {
            return this.spacing;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public TransitionList getTransitions() {
            return this.transitions;
        }

        public final String getVerticalArrangement() {
            return this.verticalArrangement;
        }

        public final boolean getVerticalScroll() {
            return this.verticalScroll;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public VisibilityConfig getVisibility() {
            return this.visibility;
        }

        public int hashCode() {
            ComponentModifier componentModifier = this.modifier;
            int iHashCode = (componentModifier == null ? 0 : componentModifier.hashCode()) * 31;
            List<JsonElement> list = this.actions;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            JsonElement jsonElement = this.eventActions;
            int iHashCode3 = (iHashCode2 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
            VisibilityConfig visibilityConfig = this.visibility;
            int iHashCode4 = (iHashCode3 + (visibilityConfig == null ? 0 : visibilityConfig.hashCode())) * 31;
            AnimationConfig animationConfig = this.animation;
            int iHashCode5 = (iHashCode4 + (animationConfig == null ? 0 : animationConfig.hashCode())) * 31;
            String str = this.id;
            int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
            AnalyticsConfig analyticsConfig = this.analytics;
            int iHashCode7 = (iHashCode6 + (analyticsConfig == null ? 0 : analyticsConfig.hashCode())) * 31;
            DataProviderConfig dataProviderConfig = this.dataProvider;
            int iHashCode8 = (((iHashCode7 + (dataProviderConfig == null ? 0 : dataProviderConfig.hashCode())) * 31) + this.transitions.hashCode()) * 31;
            NudgeConfig nudgeConfig = this.nudge;
            int iHashCode9 = (((iHashCode8 + (nudgeConfig == null ? 0 : nudgeConfig.hashCode())) * 31) + this.children.hashCode()) * 31;
            String str2 = this.verticalArrangement;
            int iHashCode10 = (iHashCode9 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.horizontalAlignment;
            int iHashCode11 = (iHashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Integer num = this.spacing;
            int iHashCode12 = (((((iHashCode11 + (num == null ? 0 : num.hashCode())) * 31) + Boolean.hashCode(this.verticalScroll)) * 31) + Boolean.hashCode(this.showScrollIndicator)) * 31;
            Boolean bool = this.clearFocusOnScroll;
            int iHashCode13 = (iHashCode12 + (bool == null ? 0 : bool.hashCode())) * 31;
            Map<String, String> map = this.bindings;
            return iHashCode13 + (map != null ? map.hashCode() : 0);
        }

        public String toString() {
            return "Column(modifier=" + this.modifier + ", actions=" + this.actions + ", eventActions=" + this.eventActions + ", visibility=" + this.visibility + ", animation=" + this.animation + ", id=" + this.id + ", analytics=" + this.analytics + ", dataProvider=" + this.dataProvider + ", transitions=" + this.transitions + ", nudge=" + this.nudge + ", children=" + this.children + ", verticalArrangement=" + this.verticalArrangement + ", horizontalAlignment=" + this.horizontalAlignment + ", spacing=" + this.spacing + ", verticalScroll=" + this.verticalScroll + ", showScrollIndicator=" + this.showScrollIndicator + ", clearFocusOnScroll=" + this.clearFocusOnScroll + ", bindings=" + this.bindings + ")";
        }

        public /* synthetic */ Column(ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, TransitionList transitionList, NudgeConfig nudgeConfig, List list2, String str2, String str3, Integer num, boolean z10, boolean z11, Boolean bool, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : componentModifier, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : jsonElement, (i10 & 8) != 0 ? null : visibilityConfig, (i10 & 16) != 0 ? null : animationConfig, (i10 & 32) != 0 ? null : str, (i10 & 64) != 0 ? null : analyticsConfig, (i10 & 128) != 0 ? null : dataProviderConfig, (i10 & 256) != 0 ? TransitionList.INSTANCE.getEMPTY() : transitionList, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : nudgeConfig, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? CollectionsKt.emptyList() : list2, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str2, (i10 & 4096) != 0 ? null : str3, (i10 & 8192) != 0 ? null : num, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? false : z10, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) == 0 ? z11 : false, (i10 & 65536) != 0 ? null : bool, (i10 & 131072) != 0 ? null : map);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Column(ComponentModifier componentModifier, List<? extends JsonElement> list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, TransitionList transitions, NudgeConfig nudgeConfig, List<? extends LayoutComponent> children, String str2, String str3, Integer num, boolean z10, boolean z11, Boolean bool, Map<String, String> map) {
            super(null);
            Intrinsics.checkNotNullParameter(transitions, "transitions");
            Intrinsics.checkNotNullParameter(children, "children");
            this.modifier = componentModifier;
            this.actions = list;
            this.eventActions = jsonElement;
            this.visibility = visibilityConfig;
            this.animation = animationConfig;
            this.id = str;
            this.analytics = analyticsConfig;
            this.dataProvider = dataProviderConfig;
            this.transitions = transitions;
            this.nudge = nudgeConfig;
            this.children = children;
            this.verticalArrangement = str2;
            this.horizontalAlignment = str3;
            this.spacing = num;
            this.verticalScroll = z10;
            this.showScrollIndicator = z11;
            this.clearFocusOnScroll = bool;
            this.bindings = map;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B£\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\r\u0012\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00103\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\t\u0010;\u001a\u00020\rHÆ\u0003J\u0015\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u0016HÆ\u0003J\t\u0010=\u001a\u00020\u0018HÆ\u0003J¥\u0001\u0010>\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\r2\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u0018HÆ\u0001J\u0013\u0010?\u001a\u00020@2\b\u0010A\u001a\u0004\u0018\u00010BHÖ\u0003J\t\u0010C\u001a\u00020DHÖ\u0001J\t\u0010E\u001a\u00020\rHÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0014\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b-\u0010&R\u001d\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u0016¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b0\u00101¨\u0006F"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Custom;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "modifier", "Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "actions", "", "Lkotlinx/serialization/json/JsonElement;", "eventActions", "visibility", "Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "animation", "Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "id", "", "analytics", "Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "dataProvider", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "nudge", "Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "type", "data", "", "scope", "Lcom/paytm/sprint/sdk/sdui/engine/CustomNodeScope;", "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;Ljava/lang/String;Ljava/util/Map;Lcom/paytm/sprint/sdk/sdui/engine/CustomNodeScope;)V", "getModifier", "()Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "getActions", "()Ljava/util/List;", "getEventActions", "()Lkotlinx/serialization/json/JsonElement;", "getVisibility", "()Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "getAnimation", "()Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "getId", "()Ljava/lang/String;", "getAnalytics", "()Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "getDataProvider", "()Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "getNudge", "()Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "getType", "getData", "()Ljava/util/Map;", "getScope", "()Lcom/paytm/sprint/sdk/sdui/engine/CustomNodeScope;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Custom extends LayoutComponent {
        public static final int $stable = 0;
        private final List<JsonElement> actions;
        private final AnalyticsConfig analytics;
        private final AnimationConfig animation;
        private final Map<String, String> data;
        private final DataProviderConfig dataProvider;
        private final JsonElement eventActions;
        private final String id;
        private final ComponentModifier modifier;
        private final NudgeConfig nudge;
        private final CustomNodeScope scope;
        private final String type;
        private final VisibilityConfig visibility;

        public Custom() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Custom copy$default(Custom custom, ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, String str2, Map map, CustomNodeScope customNodeScope, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                componentModifier = custom.modifier;
            }
            if ((i10 & 2) != 0) {
                list = custom.actions;
            }
            if ((i10 & 4) != 0) {
                jsonElement = custom.eventActions;
            }
            if ((i10 & 8) != 0) {
                visibilityConfig = custom.visibility;
            }
            if ((i10 & 16) != 0) {
                animationConfig = custom.animation;
            }
            if ((i10 & 32) != 0) {
                str = custom.id;
            }
            if ((i10 & 64) != 0) {
                analyticsConfig = custom.analytics;
            }
            if ((i10 & 128) != 0) {
                dataProviderConfig = custom.dataProvider;
            }
            if ((i10 & 256) != 0) {
                nudgeConfig = custom.nudge;
            }
            if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                str2 = custom.type;
            }
            if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                map = custom.data;
            }
            if ((i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                customNodeScope = custom.scope;
            }
            Map map2 = map;
            CustomNodeScope customNodeScope2 = customNodeScope;
            NudgeConfig nudgeConfig2 = nudgeConfig;
            String str3 = str2;
            AnalyticsConfig analyticsConfig2 = analyticsConfig;
            DataProviderConfig dataProviderConfig2 = dataProviderConfig;
            AnimationConfig animationConfig2 = animationConfig;
            String str4 = str;
            return custom.copy(componentModifier, list, jsonElement, visibilityConfig, animationConfig2, str4, analyticsConfig2, dataProviderConfig2, nudgeConfig2, str3, map2, customNodeScope2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ComponentModifier getModifier() {
            return this.modifier;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getType() {
            return this.type;
        }

        public final Map<String, String> component11() {
            return this.data;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final CustomNodeScope getScope() {
            return this.scope;
        }

        public final List<JsonElement> component2() {
            return this.actions;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JsonElement getEventActions() {
            return this.eventActions;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final VisibilityConfig getVisibility() {
            return this.visibility;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final AnimationConfig getAnimation() {
            return this.animation;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Custom)) {
                return false;
            }
            Custom custom = (Custom) other;
            return Intrinsics.areEqual(this.modifier, custom.modifier) && Intrinsics.areEqual(this.actions, custom.actions) && Intrinsics.areEqual(this.eventActions, custom.eventActions) && Intrinsics.areEqual(this.visibility, custom.visibility) && Intrinsics.areEqual(this.animation, custom.animation) && Intrinsics.areEqual(this.id, custom.id) && Intrinsics.areEqual(this.analytics, custom.analytics) && Intrinsics.areEqual(this.dataProvider, custom.dataProvider) && Intrinsics.areEqual(this.nudge, custom.nudge) && Intrinsics.areEqual(this.type, custom.type) && Intrinsics.areEqual(this.data, custom.data) && this.scope == custom.scope;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public List<JsonElement> getActions() {
            return this.actions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnimationConfig getAnimation() {
            return this.animation;
        }

        public final Map<String, String> getData() {
            return this.data;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public JsonElement getEventActions() {
            return this.eventActions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public String getId() {
            return this.id;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public ComponentModifier getModifier() {
            return this.modifier;
        }

        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final CustomNodeScope getScope() {
            return this.scope;
        }

        public final String getType() {
            return this.type;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public VisibilityConfig getVisibility() {
            return this.visibility;
        }

        public int hashCode() {
            ComponentModifier componentModifier = this.modifier;
            int iHashCode = (componentModifier == null ? 0 : componentModifier.hashCode()) * 31;
            List<JsonElement> list = this.actions;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            JsonElement jsonElement = this.eventActions;
            int iHashCode3 = (iHashCode2 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
            VisibilityConfig visibilityConfig = this.visibility;
            int iHashCode4 = (iHashCode3 + (visibilityConfig == null ? 0 : visibilityConfig.hashCode())) * 31;
            AnimationConfig animationConfig = this.animation;
            int iHashCode5 = (iHashCode4 + (animationConfig == null ? 0 : animationConfig.hashCode())) * 31;
            String str = this.id;
            int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
            AnalyticsConfig analyticsConfig = this.analytics;
            int iHashCode7 = (iHashCode6 + (analyticsConfig == null ? 0 : analyticsConfig.hashCode())) * 31;
            DataProviderConfig dataProviderConfig = this.dataProvider;
            int iHashCode8 = (iHashCode7 + (dataProviderConfig == null ? 0 : dataProviderConfig.hashCode())) * 31;
            NudgeConfig nudgeConfig = this.nudge;
            return ((((((iHashCode8 + (nudgeConfig != null ? nudgeConfig.hashCode() : 0)) * 31) + this.type.hashCode()) * 31) + this.data.hashCode()) * 31) + this.scope.hashCode();
        }

        public /* synthetic */ Custom(ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, String str2, Map map, CustomNodeScope customNodeScope, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : componentModifier, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : jsonElement, (i10 & 8) != 0 ? null : visibilityConfig, (i10 & 16) != 0 ? null : animationConfig, (i10 & 32) != 0 ? null : str, (i10 & 64) != 0 ? null : analyticsConfig, (i10 & 128) != 0 ? null : dataProviderConfig, (i10 & 256) != 0 ? null : nudgeConfig, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? "" : str2, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? MapsKt.emptyMap() : map, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? CustomNodeScope.Global : customNodeScope);
        }

        public final Custom copy(ComponentModifier modifier, List<? extends JsonElement> actions, JsonElement eventActions, VisibilityConfig visibility, AnimationConfig animation, String id2, AnalyticsConfig analytics, DataProviderConfig dataProvider, NudgeConfig nudge, String type, Map<String, String> data, CustomNodeScope scope) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(scope, jGfEYZZVjlBl.ErZDjA);
            return new Custom(modifier, actions, eventActions, visibility, animation, id2, analytics, dataProvider, nudge, type, data, scope);
        }

        public String toString() {
            return "Custom(modifier=" + this.modifier + ", actions=" + this.actions + ", eventActions=" + this.eventActions + ", visibility=" + this.visibility + ", animation=" + this.animation + ", id=" + this.id + ", analytics=" + this.analytics + ", dataProvider=" + this.dataProvider + ", nudge=" + this.nudge + ", type=" + this.type + dmEsJK.czDEqi + this.data + ", scope=" + this.scope + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Custom(ComponentModifier componentModifier, List<? extends JsonElement> list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, String type, Map<String, String> data, CustomNodeScope scope) {
            super(null);
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(scope, "scope");
            this.modifier = componentModifier;
            this.actions = list;
            this.eventActions = jsonElement;
            this.visibility = visibilityConfig;
            this.animation = animationConfig;
            this.id = str;
            this.analytics = analyticsConfig;
            this.dataProvider = dataProviderConfig;
            this.nudge = nudgeConfig;
            this.type = type;
            this.data = data;
            this.scope = scope;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bµ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00104\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0001HÆ\u0003J·\u0001\u0010A\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010B\u001a\u00020C2\b\u0010D\u001a\u0004\u0018\u00010EHÖ\u0003J\t\u0010F\u001a\u00020GHÖ\u0001J\t\u0010H\u001a\u00020\rHÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b-\u0010&R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b.\u0010&R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b/\u0010&R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b0\u0010&R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b1\u00102¨\u0006I"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Dialog;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "modifier", "Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "actions", "", "Lkotlinx/serialization/json/JsonElement;", "eventActions", "visibility", "Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "animation", "Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "id", "", "analytics", "Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "dataProvider", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "nudge", "Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "title", "message", "confirmText", "cancelText", "content", "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;)V", "getModifier", "()Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "getActions", "()Ljava/util/List;", "getEventActions", "()Lkotlinx/serialization/json/JsonElement;", "getVisibility", "()Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "getAnimation", "()Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "getId", "()Ljava/lang/String;", "getAnalytics", "()Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "getDataProvider", "()Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "getNudge", "()Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "getTitle", "getMessage", "getConfirmText", "getCancelText", "getContent", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Dialog extends LayoutComponent {
        public static final int $stable = 0;
        private final List<JsonElement> actions;
        private final AnalyticsConfig analytics;
        private final AnimationConfig animation;
        private final String cancelText;
        private final String confirmText;
        private final LayoutComponent content;
        private final DataProviderConfig dataProvider;
        private final JsonElement eventActions;
        private final String id;
        private final String message;
        private final ComponentModifier modifier;
        private final NudgeConfig nudge;
        private final String title;
        private final VisibilityConfig visibility;

        public Dialog() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ComponentModifier getModifier() {
            return this.modifier;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getConfirmText() {
            return this.confirmText;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getCancelText() {
            return this.cancelText;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final LayoutComponent getContent() {
            return this.content;
        }

        public final List<JsonElement> component2() {
            return this.actions;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JsonElement getEventActions() {
            return this.eventActions;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final VisibilityConfig getVisibility() {
            return this.visibility;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final AnimationConfig getAnimation() {
            return this.animation;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final Dialog copy(ComponentModifier modifier, List<? extends JsonElement> actions, JsonElement eventActions, VisibilityConfig visibility, AnimationConfig animation, String id2, AnalyticsConfig analytics, DataProviderConfig dataProvider, NudgeConfig nudge, String title, String message, String confirmText, String cancelText, LayoutComponent content) {
            return new Dialog(modifier, actions, eventActions, visibility, animation, id2, analytics, dataProvider, nudge, title, message, confirmText, cancelText, content);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Dialog)) {
                return false;
            }
            Dialog dialog = (Dialog) other;
            return Intrinsics.areEqual(this.modifier, dialog.modifier) && Intrinsics.areEqual(this.actions, dialog.actions) && Intrinsics.areEqual(this.eventActions, dialog.eventActions) && Intrinsics.areEqual(this.visibility, dialog.visibility) && Intrinsics.areEqual(this.animation, dialog.animation) && Intrinsics.areEqual(this.id, dialog.id) && Intrinsics.areEqual(this.analytics, dialog.analytics) && Intrinsics.areEqual(this.dataProvider, dialog.dataProvider) && Intrinsics.areEqual(this.nudge, dialog.nudge) && Intrinsics.areEqual(this.title, dialog.title) && Intrinsics.areEqual(this.message, dialog.message) && Intrinsics.areEqual(this.confirmText, dialog.confirmText) && Intrinsics.areEqual(this.cancelText, dialog.cancelText) && Intrinsics.areEqual(this.content, dialog.content);
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public List<JsonElement> getActions() {
            return this.actions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnimationConfig getAnimation() {
            return this.animation;
        }

        public final String getCancelText() {
            return this.cancelText;
        }

        public final String getConfirmText() {
            return this.confirmText;
        }

        public final LayoutComponent getContent() {
            return this.content;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public JsonElement getEventActions() {
            return this.eventActions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public String getId() {
            return this.id;
        }

        public final String getMessage() {
            return this.message;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public ComponentModifier getModifier() {
            return this.modifier;
        }

        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final String getTitle() {
            return this.title;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public VisibilityConfig getVisibility() {
            return this.visibility;
        }

        public int hashCode() {
            ComponentModifier componentModifier = this.modifier;
            int iHashCode = (componentModifier == null ? 0 : componentModifier.hashCode()) * 31;
            List<JsonElement> list = this.actions;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            JsonElement jsonElement = this.eventActions;
            int iHashCode3 = (iHashCode2 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
            VisibilityConfig visibilityConfig = this.visibility;
            int iHashCode4 = (iHashCode3 + (visibilityConfig == null ? 0 : visibilityConfig.hashCode())) * 31;
            AnimationConfig animationConfig = this.animation;
            int iHashCode5 = (iHashCode4 + (animationConfig == null ? 0 : animationConfig.hashCode())) * 31;
            String str = this.id;
            int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
            AnalyticsConfig analyticsConfig = this.analytics;
            int iHashCode7 = (iHashCode6 + (analyticsConfig == null ? 0 : analyticsConfig.hashCode())) * 31;
            DataProviderConfig dataProviderConfig = this.dataProvider;
            int iHashCode8 = (iHashCode7 + (dataProviderConfig == null ? 0 : dataProviderConfig.hashCode())) * 31;
            NudgeConfig nudgeConfig = this.nudge;
            int iHashCode9 = (iHashCode8 + (nudgeConfig == null ? 0 : nudgeConfig.hashCode())) * 31;
            String str2 = this.title;
            int iHashCode10 = (iHashCode9 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.message;
            int iHashCode11 = (iHashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.confirmText;
            int iHashCode12 = (iHashCode11 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.cancelText;
            int iHashCode13 = (iHashCode12 + (str5 == null ? 0 : str5.hashCode())) * 31;
            LayoutComponent layoutComponent = this.content;
            return iHashCode13 + (layoutComponent != null ? layoutComponent.hashCode() : 0);
        }

        public String toString() {
            return "Dialog(modifier=" + this.modifier + ", actions=" + this.actions + ", eventActions=" + this.eventActions + ", visibility=" + this.visibility + ", animation=" + this.animation + ", id=" + this.id + ", analytics=" + this.analytics + ", dataProvider=" + this.dataProvider + ", nudge=" + this.nudge + ", title=" + this.title + ", message=" + this.message + ", confirmText=" + this.confirmText + ", cancelText=" + this.cancelText + ", content=" + this.content + ")";
        }

        public /* synthetic */ Dialog(ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, String str2, String str3, String str4, String str5, LayoutComponent layoutComponent, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : componentModifier, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : jsonElement, (i10 & 8) != 0 ? null : visibilityConfig, (i10 & 16) != 0 ? null : animationConfig, (i10 & 32) != 0 ? null : str, (i10 & 64) != 0 ? null : analyticsConfig, (i10 & 128) != 0 ? null : dataProviderConfig, (i10 & 256) != 0 ? null : nudgeConfig, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str2, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str3, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str4, (i10 & 4096) != 0 ? null : str5, (i10 & 8192) != 0 ? null : layoutComponent);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Dialog(ComponentModifier componentModifier, List<? extends JsonElement> list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, String str2, String str3, String str4, String str5, LayoutComponent layoutComponent) {
            super(null);
            this.modifier = componentModifier;
            this.actions = list;
            this.eventActions = jsonElement;
            this.visibility = visibilityConfig;
            this.animation = animationConfig;
            this.id = str;
            this.analytics = analyticsConfig;
            this.dataProvider = dataProviderConfig;
            this.nudge = nudgeConfig;
            this.title = str2;
            this.message = str3;
            this.confirmText = str4;
            this.cancelText = str5;
            this.content = layoutComponent;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b'\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B§\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\r\u0012\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00103\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\t\u0010;\u001a\u00020\u0015HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0017\u0010=\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u0018HÆ\u0003J©\u0001\u0010>\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\r2\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u0018HÆ\u0001J\u0013\u0010?\u001a\u00020@2\b\u0010A\u001a\u0004\u0018\u00010BHÖ\u0003J\t\u0010C\u001a\u00020\u0015HÖ\u0001J\t\u0010D\u001a\u00020\rHÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b/\u0010&R\u001f\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b0\u00101¨\u0006E"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Divider;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "modifier", "Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "actions", "", "Lkotlinx/serialization/json/JsonElement;", "eventActions", "visibility", "Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "animation", "Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "id", "", "analytics", "Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "dataProvider", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "nudge", "Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "thickness", "", "color", "bindings", "", "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;ILjava/lang/String;Ljava/util/Map;)V", "getModifier", "()Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "getActions", "()Ljava/util/List;", "getEventActions", "()Lkotlinx/serialization/json/JsonElement;", "getVisibility", "()Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "getAnimation", "()Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "getId", "()Ljava/lang/String;", "getAnalytics", "()Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "getDataProvider", "()Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "getNudge", "()Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "getThickness", "()I", "getColor", "getBindings", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Divider extends LayoutComponent {
        public static final int $stable = 0;
        private final List<JsonElement> actions;
        private final AnalyticsConfig analytics;
        private final AnimationConfig animation;
        private final Map<String, String> bindings;
        private final String color;
        private final DataProviderConfig dataProvider;
        private final JsonElement eventActions;
        private final String id;
        private final ComponentModifier modifier;
        private final NudgeConfig nudge;
        private final int thickness;
        private final VisibilityConfig visibility;

        public Divider() {
            this(null, null, null, null, null, null, null, null, null, 0, null, null, 4095, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Divider copy$default(Divider divider, ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, int i10, String str2, Map map, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                componentModifier = divider.modifier;
            }
            if ((i11 & 2) != 0) {
                list = divider.actions;
            }
            if ((i11 & 4) != 0) {
                jsonElement = divider.eventActions;
            }
            if ((i11 & 8) != 0) {
                visibilityConfig = divider.visibility;
            }
            if ((i11 & 16) != 0) {
                animationConfig = divider.animation;
            }
            if ((i11 & 32) != 0) {
                str = divider.id;
            }
            if ((i11 & 64) != 0) {
                analyticsConfig = divider.analytics;
            }
            if ((i11 & 128) != 0) {
                dataProviderConfig = divider.dataProvider;
            }
            if ((i11 & 256) != 0) {
                nudgeConfig = divider.nudge;
            }
            if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                i10 = divider.thickness;
            }
            if ((i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                str2 = divider.color;
            }
            if ((i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                map = divider.bindings;
            }
            String str3 = str2;
            Map map2 = map;
            NudgeConfig nudgeConfig2 = nudgeConfig;
            int i12 = i10;
            AnalyticsConfig analyticsConfig2 = analyticsConfig;
            DataProviderConfig dataProviderConfig2 = dataProviderConfig;
            AnimationConfig animationConfig2 = animationConfig;
            String str4 = str;
            return divider.copy(componentModifier, list, jsonElement, visibilityConfig, animationConfig2, str4, analyticsConfig2, dataProviderConfig2, nudgeConfig2, i12, str3, map2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ComponentModifier getModifier() {
            return this.modifier;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final int getThickness() {
            return this.thickness;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getColor() {
            return this.color;
        }

        public final Map<String, String> component12() {
            return this.bindings;
        }

        public final List<JsonElement> component2() {
            return this.actions;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JsonElement getEventActions() {
            return this.eventActions;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final VisibilityConfig getVisibility() {
            return this.visibility;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final AnimationConfig getAnimation() {
            return this.animation;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final Divider copy(ComponentModifier modifier, List<? extends JsonElement> actions, JsonElement eventActions, VisibilityConfig visibility, AnimationConfig animation, String id2, AnalyticsConfig analytics, DataProviderConfig dataProvider, NudgeConfig nudge, int thickness, String color, Map<String, String> bindings) {
            return new Divider(modifier, actions, eventActions, visibility, animation, id2, analytics, dataProvider, nudge, thickness, color, bindings);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Divider)) {
                return false;
            }
            Divider divider = (Divider) other;
            return Intrinsics.areEqual(this.modifier, divider.modifier) && Intrinsics.areEqual(this.actions, divider.actions) && Intrinsics.areEqual(this.eventActions, divider.eventActions) && Intrinsics.areEqual(this.visibility, divider.visibility) && Intrinsics.areEqual(this.animation, divider.animation) && Intrinsics.areEqual(this.id, divider.id) && Intrinsics.areEqual(this.analytics, divider.analytics) && Intrinsics.areEqual(this.dataProvider, divider.dataProvider) && Intrinsics.areEqual(this.nudge, divider.nudge) && this.thickness == divider.thickness && Intrinsics.areEqual(this.color, divider.color) && Intrinsics.areEqual(this.bindings, divider.bindings);
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public List<JsonElement> getActions() {
            return this.actions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnimationConfig getAnimation() {
            return this.animation;
        }

        public final Map<String, String> getBindings() {
            return this.bindings;
        }

        public final String getColor() {
            return this.color;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public JsonElement getEventActions() {
            return this.eventActions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public String getId() {
            return this.id;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public ComponentModifier getModifier() {
            return this.modifier;
        }

        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final int getThickness() {
            return this.thickness;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public VisibilityConfig getVisibility() {
            return this.visibility;
        }

        public int hashCode() {
            ComponentModifier componentModifier = this.modifier;
            int iHashCode = (componentModifier == null ? 0 : componentModifier.hashCode()) * 31;
            List<JsonElement> list = this.actions;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            JsonElement jsonElement = this.eventActions;
            int iHashCode3 = (iHashCode2 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
            VisibilityConfig visibilityConfig = this.visibility;
            int iHashCode4 = (iHashCode3 + (visibilityConfig == null ? 0 : visibilityConfig.hashCode())) * 31;
            AnimationConfig animationConfig = this.animation;
            int iHashCode5 = (iHashCode4 + (animationConfig == null ? 0 : animationConfig.hashCode())) * 31;
            String str = this.id;
            int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
            AnalyticsConfig analyticsConfig = this.analytics;
            int iHashCode7 = (iHashCode6 + (analyticsConfig == null ? 0 : analyticsConfig.hashCode())) * 31;
            DataProviderConfig dataProviderConfig = this.dataProvider;
            int iHashCode8 = (iHashCode7 + (dataProviderConfig == null ? 0 : dataProviderConfig.hashCode())) * 31;
            NudgeConfig nudgeConfig = this.nudge;
            int iHashCode9 = (((iHashCode8 + (nudgeConfig == null ? 0 : nudgeConfig.hashCode())) * 31) + Integer.hashCode(this.thickness)) * 31;
            String str2 = this.color;
            int iHashCode10 = (iHashCode9 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Map<String, String> map = this.bindings;
            return iHashCode10 + (map != null ? map.hashCode() : 0);
        }

        public String toString() {
            return "Divider(modifier=" + this.modifier + ", actions=" + this.actions + ", eventActions=" + this.eventActions + ", visibility=" + this.visibility + ", animation=" + this.animation + ", id=" + this.id + ", analytics=" + this.analytics + ", dataProvider=" + this.dataProvider + ", nudge=" + this.nudge + ", thickness=" + this.thickness + ", color=" + this.color + ", bindings=" + this.bindings + ")";
        }

        public /* synthetic */ Divider(ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, int i10, String str2, Map map, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : componentModifier, (i11 & 2) != 0 ? null : list, (i11 & 4) != 0 ? null : jsonElement, (i11 & 8) != 0 ? null : visibilityConfig, (i11 & 16) != 0 ? null : animationConfig, (i11 & 32) != 0 ? null : str, (i11 & 64) != 0 ? null : analyticsConfig, (i11 & 128) != 0 ? null : dataProviderConfig, (i11 & 256) != 0 ? null : nudgeConfig, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? 1 : i10, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str2, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Divider(ComponentModifier componentModifier, List<? extends JsonElement> list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, int i10, String str2, Map<String, String> map) {
            super(null);
            this.modifier = componentModifier;
            this.actions = list;
            this.eventActions = jsonElement;
            this.visibility = visibilityConfig;
            this.animation = animationConfig;
            this.id = str;
            this.analytics = analyticsConfig;
            this.dataProvider = dataProviderConfig;
            this.nudge = nudgeConfig;
            this.thickness = i10;
            this.color = str2;
            this.bindings = map;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b+\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B³\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\r\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r\u0012\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00106\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\t\u0010>\u001a\u00020\rHÆ\u0003J\u0010\u0010?\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0002\u00100J\u000b\u0010@\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0017\u0010A\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u0019HÆ\u0003Jº\u0001\u0010B\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\r2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r2\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u0019HÆ\u0001¢\u0006\u0002\u0010CJ\u0013\u0010D\u001a\u00020E2\b\u0010F\u001a\u0004\u0018\u00010GHÖ\u0003J\t\u0010H\u001a\u00020\u0016HÖ\u0001J\t\u0010I\u001a\u00020\rHÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0014\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b.\u0010'R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\n\n\u0002\u00101\u001a\u0004\b/\u00100R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b2\u0010'R\u001f\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b3\u00104¨\u0006J"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Icon;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "modifier", "Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "actions", "", "Lkotlinx/serialization/json/JsonElement;", "eventActions", "visibility", "Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "animation", "Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "id", "", "analytics", "Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "dataProvider", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "nudge", "Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "name", "size", "", "color", "bindings", "", "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Map;)V", "getModifier", "()Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "getActions", "()Ljava/util/List;", "getEventActions", "()Lkotlinx/serialization/json/JsonElement;", "getVisibility", "()Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "getAnimation", "()Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "getId", "()Ljava/lang/String;", "getAnalytics", "()Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "getDataProvider", "()Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "getNudge", "()Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "getName", "getSize", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getColor", "getBindings", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Map;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Icon;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Icon extends LayoutComponent {
        public static final int $stable = 0;
        private final List<JsonElement> actions;
        private final AnalyticsConfig analytics;
        private final AnimationConfig animation;
        private final Map<String, String> bindings;
        private final String color;
        private final DataProviderConfig dataProvider;
        private final JsonElement eventActions;
        private final String id;
        private final ComponentModifier modifier;
        private final String name;
        private final NudgeConfig nudge;
        private final Integer size;
        private final VisibilityConfig visibility;

        public Icon() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Icon copy$default(Icon icon, ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, String str2, Integer num, String str3, Map map, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                componentModifier = icon.modifier;
            }
            return icon.copy(componentModifier, (i10 & 2) != 0 ? icon.actions : list, (i10 & 4) != 0 ? icon.eventActions : jsonElement, (i10 & 8) != 0 ? icon.visibility : visibilityConfig, (i10 & 16) != 0 ? icon.animation : animationConfig, (i10 & 32) != 0 ? icon.id : str, (i10 & 64) != 0 ? icon.analytics : analyticsConfig, (i10 & 128) != 0 ? icon.dataProvider : dataProviderConfig, (i10 & 256) != 0 ? icon.nudge : nudgeConfig, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? icon.name : str2, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? icon.size : num, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? icon.color : str3, (i10 & 4096) != 0 ? icon.bindings : map);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ComponentModifier getModifier() {
            return this.modifier;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final Integer getSize() {
            return this.size;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getColor() {
            return this.color;
        }

        public final Map<String, String> component13() {
            return this.bindings;
        }

        public final List<JsonElement> component2() {
            return this.actions;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JsonElement getEventActions() {
            return this.eventActions;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final VisibilityConfig getVisibility() {
            return this.visibility;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final AnimationConfig getAnimation() {
            return this.animation;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final Icon copy(ComponentModifier modifier, List<? extends JsonElement> actions, JsonElement eventActions, VisibilityConfig visibility, AnimationConfig animation, String id2, AnalyticsConfig analytics, DataProviderConfig dataProvider, NudgeConfig nudge, String name, Integer size, String color, Map<String, String> bindings) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new Icon(modifier, actions, eventActions, visibility, animation, id2, analytics, dataProvider, nudge, name, size, color, bindings);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) other;
            return Intrinsics.areEqual(this.modifier, icon.modifier) && Intrinsics.areEqual(this.actions, icon.actions) && Intrinsics.areEqual(this.eventActions, icon.eventActions) && Intrinsics.areEqual(this.visibility, icon.visibility) && Intrinsics.areEqual(this.animation, icon.animation) && Intrinsics.areEqual(this.id, icon.id) && Intrinsics.areEqual(this.analytics, icon.analytics) && Intrinsics.areEqual(this.dataProvider, icon.dataProvider) && Intrinsics.areEqual(this.nudge, icon.nudge) && Intrinsics.areEqual(this.name, icon.name) && Intrinsics.areEqual(this.size, icon.size) && Intrinsics.areEqual(this.color, icon.color) && Intrinsics.areEqual(this.bindings, icon.bindings);
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public List<JsonElement> getActions() {
            return this.actions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnimationConfig getAnimation() {
            return this.animation;
        }

        public final Map<String, String> getBindings() {
            return this.bindings;
        }

        public final String getColor() {
            return this.color;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public JsonElement getEventActions() {
            return this.eventActions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public String getId() {
            return this.id;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public ComponentModifier getModifier() {
            return this.modifier;
        }

        public final String getName() {
            return this.name;
        }

        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final Integer getSize() {
            return this.size;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public VisibilityConfig getVisibility() {
            return this.visibility;
        }

        public int hashCode() {
            ComponentModifier componentModifier = this.modifier;
            int iHashCode = (componentModifier == null ? 0 : componentModifier.hashCode()) * 31;
            List<JsonElement> list = this.actions;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            JsonElement jsonElement = this.eventActions;
            int iHashCode3 = (iHashCode2 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
            VisibilityConfig visibilityConfig = this.visibility;
            int iHashCode4 = (iHashCode3 + (visibilityConfig == null ? 0 : visibilityConfig.hashCode())) * 31;
            AnimationConfig animationConfig = this.animation;
            int iHashCode5 = (iHashCode4 + (animationConfig == null ? 0 : animationConfig.hashCode())) * 31;
            String str = this.id;
            int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
            AnalyticsConfig analyticsConfig = this.analytics;
            int iHashCode7 = (iHashCode6 + (analyticsConfig == null ? 0 : analyticsConfig.hashCode())) * 31;
            DataProviderConfig dataProviderConfig = this.dataProvider;
            int iHashCode8 = (iHashCode7 + (dataProviderConfig == null ? 0 : dataProviderConfig.hashCode())) * 31;
            NudgeConfig nudgeConfig = this.nudge;
            int iHashCode9 = (((iHashCode8 + (nudgeConfig == null ? 0 : nudgeConfig.hashCode())) * 31) + this.name.hashCode()) * 31;
            Integer num = this.size;
            int iHashCode10 = (iHashCode9 + (num == null ? 0 : num.hashCode())) * 31;
            String str2 = this.color;
            int iHashCode11 = (iHashCode10 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Map<String, String> map = this.bindings;
            return iHashCode11 + (map != null ? map.hashCode() : 0);
        }

        public String toString() {
            return "Icon(modifier=" + this.modifier + ", actions=" + this.actions + ", eventActions=" + this.eventActions + ", visibility=" + this.visibility + ", animation=" + this.animation + ", id=" + this.id + ", analytics=" + this.analytics + ", dataProvider=" + this.dataProvider + ", nudge=" + this.nudge + ", name=" + this.name + ", size=" + this.size + ", color=" + this.color + ", bindings=" + this.bindings + ")";
        }

        public /* synthetic */ Icon(ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, String str2, Integer num, String str3, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : componentModifier, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : jsonElement, (i10 & 8) != 0 ? null : visibilityConfig, (i10 & 16) != 0 ? null : animationConfig, (i10 & 32) != 0 ? null : str, (i10 & 64) != 0 ? null : analyticsConfig, (i10 & 128) != 0 ? null : dataProviderConfig, (i10 & 256) != 0 ? null : nudgeConfig, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? "" : str2, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : num, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str3, (i10 & 4096) != 0 ? null : map);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Icon(ComponentModifier componentModifier, List<? extends JsonElement> list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, String name, Integer num, String str2, Map<String, String> map) {
            super(null);
            Intrinsics.checkNotNullParameter(name, "name");
            this.modifier = componentModifier;
            this.actions = list;
            this.eventActions = jsonElement;
            this.visibility = visibilityConfig;
            this.animation = animationConfig;
            this.id = str;
            this.analytics = analyticsConfig;
            this.dataProvider = dataProviderConfig;
            this.nudge = nudgeConfig;
            this.name = name;
            this.size = num;
            this.color = str2;
            this.bindings = map;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010$\n\u0002\b=\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B©\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\r\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\r\u0012\u0016\b\u0002\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010#¢\u0006\u0004\b$\u0010%J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010I\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\t\u0010P\u001a\u00020\u0013HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\t\u0010R\u001a\u00020\rHÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0017\u0010^\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010#HÆ\u0003J«\u0002\u0010_\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\r2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\r2\u0016\b\u0002\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010#HÆ\u0001J\u0013\u0010`\u001a\u00020a2\b\u0010b\u001a\u0004\u0018\u00010cHÖ\u0003J\t\u0010d\u001a\u00020eHÖ\u0001J\t\u0010f\u001a\u00020\rHÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0014\u0010\u0012\u001a\u00020\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0011\u0010\u0016\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b:\u00101R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b;\u00101R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b<\u00101R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b=\u00101R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b>\u00101R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b?\u00101R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b@\u00101R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bA\u00101R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bB\u00101R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bC\u00101R\u0013\u0010 \u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bD\u00101R\u0013\u0010!\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bE\u00101R\u001f\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010#¢\u0006\b\n\u0000\u001a\u0004\bF\u0010G¨\u0006g"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Image;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "modifier", "Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "actions", "", "Lkotlinx/serialization/json/JsonElement;", "eventActions", "visibility", "Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "animation", "Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "id", "", "analytics", "Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "dataProvider", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "transitions", "Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;", "nudge", "Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "url", "contentScale", "asset", "placeholder", "errorImage", "placeholderAsset", "errorAsset", ScanNPayPaymentsConstants.KEY_BUNDLE, "placeholderAssetBundle", "errorAssetBundle", "contentDescription", "colorFilter", "bindings", "", "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getModifier", "()Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "getActions", "()Ljava/util/List;", "getEventActions", "()Lkotlinx/serialization/json/JsonElement;", "getVisibility", "()Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "getAnimation", "()Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "getId", "()Ljava/lang/String;", "getAnalytics", "()Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "getDataProvider", "()Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "getTransitions", "()Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;", "getNudge", "()Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "getUrl", "getContentScale", "getAsset", "getPlaceholder", "getErrorImage", "getPlaceholderAsset", "getErrorAsset", "getBundle", "getPlaceholderAssetBundle", "getErrorAssetBundle", "getContentDescription", "getColorFilter", "getBindings", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Image extends LayoutComponent {
        public static final int $stable = 0;
        private final List<JsonElement> actions;
        private final AnalyticsConfig analytics;
        private final AnimationConfig animation;
        private final String asset;
        private final Map<String, String> bindings;
        private final String bundle;
        private final String colorFilter;
        private final String contentDescription;
        private final String contentScale;
        private final DataProviderConfig dataProvider;
        private final String errorAsset;
        private final String errorAssetBundle;
        private final String errorImage;
        private final JsonElement eventActions;
        private final String id;
        private final ComponentModifier modifier;
        private final NudgeConfig nudge;
        private final String placeholder;
        private final String placeholderAsset;
        private final String placeholderAssetBundle;
        private final TransitionList transitions;
        private final String url;
        private final VisibilityConfig visibility;

        public Image() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 8388607, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Image copy$default(Image image, ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, TransitionList transitionList, NudgeConfig nudgeConfig, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, Map map, int i10, Object obj) {
            Map map2;
            String str14;
            ComponentModifier componentModifier2 = (i10 & 1) != 0 ? image.modifier : componentModifier;
            List list2 = (i10 & 2) != 0 ? image.actions : list;
            JsonElement jsonElement2 = (i10 & 4) != 0 ? image.eventActions : jsonElement;
            VisibilityConfig visibilityConfig2 = (i10 & 8) != 0 ? image.visibility : visibilityConfig;
            AnimationConfig animationConfig2 = (i10 & 16) != 0 ? image.animation : animationConfig;
            String str15 = (i10 & 32) != 0 ? image.id : str;
            AnalyticsConfig analyticsConfig2 = (i10 & 64) != 0 ? image.analytics : analyticsConfig;
            DataProviderConfig dataProviderConfig2 = (i10 & 128) != 0 ? image.dataProvider : dataProviderConfig;
            TransitionList transitionList2 = (i10 & 256) != 0 ? image.transitions : transitionList;
            NudgeConfig nudgeConfig2 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? image.nudge : nudgeConfig;
            String str16 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? image.url : str2;
            String str17 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? image.contentScale : str3;
            String str18 = (i10 & 4096) != 0 ? image.asset : str4;
            String str19 = (i10 & 8192) != 0 ? image.placeholder : str5;
            ComponentModifier componentModifier3 = componentModifier2;
            String str20 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? image.errorImage : str6;
            String str21 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? image.placeholderAsset : str7;
            String str22 = (i10 & 65536) != 0 ? image.errorAsset : str8;
            String str23 = (i10 & 131072) != 0 ? image.bundle : str9;
            String str24 = (i10 & 262144) != 0 ? image.placeholderAssetBundle : str10;
            String str25 = (i10 & 524288) != 0 ? image.errorAssetBundle : str11;
            String str26 = (i10 & 1048576) != 0 ? image.contentDescription : str12;
            String str27 = (i10 & 2097152) != 0 ? image.colorFilter : str13;
            if ((i10 & 4194304) != 0) {
                str14 = str27;
                map2 = image.bindings;
            } else {
                map2 = map;
                str14 = str27;
            }
            return image.copy(componentModifier3, list2, jsonElement2, visibilityConfig2, animationConfig2, str15, analyticsConfig2, dataProviderConfig2, transitionList2, nudgeConfig2, str16, str17, str18, str19, str20, str21, str22, str23, str24, str25, str26, str14, map2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ComponentModifier getModifier() {
            return this.modifier;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getContentScale() {
            return this.contentScale;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getAsset() {
            return this.asset;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getPlaceholder() {
            return this.placeholder;
        }

        /* JADX INFO: renamed from: component15, reason: from getter */
        public final String getErrorImage() {
            return this.errorImage;
        }

        /* JADX INFO: renamed from: component16, reason: from getter */
        public final String getPlaceholderAsset() {
            return this.placeholderAsset;
        }

        /* JADX INFO: renamed from: component17, reason: from getter */
        public final String getErrorAsset() {
            return this.errorAsset;
        }

        /* JADX INFO: renamed from: component18, reason: from getter */
        public final String getBundle() {
            return this.bundle;
        }

        /* JADX INFO: renamed from: component19, reason: from getter */
        public final String getPlaceholderAssetBundle() {
            return this.placeholderAssetBundle;
        }

        public final List<JsonElement> component2() {
            return this.actions;
        }

        /* JADX INFO: renamed from: component20, reason: from getter */
        public final String getErrorAssetBundle() {
            return this.errorAssetBundle;
        }

        /* JADX INFO: renamed from: component21, reason: from getter */
        public final String getContentDescription() {
            return this.contentDescription;
        }

        /* JADX INFO: renamed from: component22, reason: from getter */
        public final String getColorFilter() {
            return this.colorFilter;
        }

        public final Map<String, String> component23() {
            return this.bindings;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JsonElement getEventActions() {
            return this.eventActions;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final VisibilityConfig getVisibility() {
            return this.visibility;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final AnimationConfig getAnimation() {
            return this.animation;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final TransitionList getTransitions() {
            return this.transitions;
        }

        public final Image copy(ComponentModifier modifier, List<? extends JsonElement> actions, JsonElement eventActions, VisibilityConfig visibility, AnimationConfig animation, String id2, AnalyticsConfig analytics, DataProviderConfig dataProvider, TransitionList transitions, NudgeConfig nudge, String url, String contentScale, String asset, String placeholder, String errorImage, String placeholderAsset, String errorAsset, String bundle, String placeholderAssetBundle, String errorAssetBundle, String contentDescription, String colorFilter, Map<String, String> bindings) {
            Intrinsics.checkNotNullParameter(transitions, "transitions");
            Intrinsics.checkNotNullParameter(url, "url");
            return new Image(modifier, actions, eventActions, visibility, animation, id2, analytics, dataProvider, transitions, nudge, url, contentScale, asset, placeholder, errorImage, placeholderAsset, errorAsset, bundle, placeholderAssetBundle, errorAssetBundle, contentDescription, colorFilter, bindings);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Image)) {
                return false;
            }
            Image image = (Image) other;
            return Intrinsics.areEqual(this.modifier, image.modifier) && Intrinsics.areEqual(this.actions, image.actions) && Intrinsics.areEqual(this.eventActions, image.eventActions) && Intrinsics.areEqual(this.visibility, image.visibility) && Intrinsics.areEqual(this.animation, image.animation) && Intrinsics.areEqual(this.id, image.id) && Intrinsics.areEqual(this.analytics, image.analytics) && Intrinsics.areEqual(this.dataProvider, image.dataProvider) && Intrinsics.areEqual(this.transitions, image.transitions) && Intrinsics.areEqual(this.nudge, image.nudge) && Intrinsics.areEqual(this.url, image.url) && Intrinsics.areEqual(this.contentScale, image.contentScale) && Intrinsics.areEqual(this.asset, image.asset) && Intrinsics.areEqual(this.placeholder, image.placeholder) && Intrinsics.areEqual(this.errorImage, image.errorImage) && Intrinsics.areEqual(this.placeholderAsset, image.placeholderAsset) && Intrinsics.areEqual(this.errorAsset, image.errorAsset) && Intrinsics.areEqual(this.bundle, image.bundle) && Intrinsics.areEqual(this.placeholderAssetBundle, image.placeholderAssetBundle) && Intrinsics.areEqual(this.errorAssetBundle, image.errorAssetBundle) && Intrinsics.areEqual(this.contentDescription, image.contentDescription) && Intrinsics.areEqual(this.colorFilter, image.colorFilter) && Intrinsics.areEqual(this.bindings, image.bindings);
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public List<JsonElement> getActions() {
            return this.actions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnimationConfig getAnimation() {
            return this.animation;
        }

        public final String getAsset() {
            return this.asset;
        }

        public final Map<String, String> getBindings() {
            return this.bindings;
        }

        public final String getBundle() {
            return this.bundle;
        }

        public final String getColorFilter() {
            return this.colorFilter;
        }

        public final String getContentDescription() {
            return this.contentDescription;
        }

        public final String getContentScale() {
            return this.contentScale;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        public final String getErrorAsset() {
            return this.errorAsset;
        }

        public final String getErrorAssetBundle() {
            return this.errorAssetBundle;
        }

        public final String getErrorImage() {
            return this.errorImage;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public JsonElement getEventActions() {
            return this.eventActions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public String getId() {
            return this.id;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public ComponentModifier getModifier() {
            return this.modifier;
        }

        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final String getPlaceholder() {
            return this.placeholder;
        }

        public final String getPlaceholderAsset() {
            return this.placeholderAsset;
        }

        public final String getPlaceholderAssetBundle() {
            return this.placeholderAssetBundle;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public TransitionList getTransitions() {
            return this.transitions;
        }

        public final String getUrl() {
            return this.url;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public VisibilityConfig getVisibility() {
            return this.visibility;
        }

        public int hashCode() {
            ComponentModifier componentModifier = this.modifier;
            int iHashCode = (componentModifier == null ? 0 : componentModifier.hashCode()) * 31;
            List<JsonElement> list = this.actions;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            JsonElement jsonElement = this.eventActions;
            int iHashCode3 = (iHashCode2 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
            VisibilityConfig visibilityConfig = this.visibility;
            int iHashCode4 = (iHashCode3 + (visibilityConfig == null ? 0 : visibilityConfig.hashCode())) * 31;
            AnimationConfig animationConfig = this.animation;
            int iHashCode5 = (iHashCode4 + (animationConfig == null ? 0 : animationConfig.hashCode())) * 31;
            String str = this.id;
            int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
            AnalyticsConfig analyticsConfig = this.analytics;
            int iHashCode7 = (iHashCode6 + (analyticsConfig == null ? 0 : analyticsConfig.hashCode())) * 31;
            DataProviderConfig dataProviderConfig = this.dataProvider;
            int iHashCode8 = (((iHashCode7 + (dataProviderConfig == null ? 0 : dataProviderConfig.hashCode())) * 31) + this.transitions.hashCode()) * 31;
            NudgeConfig nudgeConfig = this.nudge;
            int iHashCode9 = (((iHashCode8 + (nudgeConfig == null ? 0 : nudgeConfig.hashCode())) * 31) + this.url.hashCode()) * 31;
            String str2 = this.contentScale;
            int iHashCode10 = (iHashCode9 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.asset;
            int iHashCode11 = (iHashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.placeholder;
            int iHashCode12 = (iHashCode11 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.errorImage;
            int iHashCode13 = (iHashCode12 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.placeholderAsset;
            int iHashCode14 = (iHashCode13 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.errorAsset;
            int iHashCode15 = (iHashCode14 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.bundle;
            int iHashCode16 = (iHashCode15 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.placeholderAssetBundle;
            int iHashCode17 = (iHashCode16 + (str9 == null ? 0 : str9.hashCode())) * 31;
            String str10 = this.errorAssetBundle;
            int iHashCode18 = (iHashCode17 + (str10 == null ? 0 : str10.hashCode())) * 31;
            String str11 = this.contentDescription;
            int iHashCode19 = (iHashCode18 + (str11 == null ? 0 : str11.hashCode())) * 31;
            String str12 = this.colorFilter;
            int iHashCode20 = (iHashCode19 + (str12 == null ? 0 : str12.hashCode())) * 31;
            Map<String, String> map = this.bindings;
            return iHashCode20 + (map != null ? map.hashCode() : 0);
        }

        public String toString() {
            return "Image(modifier=" + this.modifier + ", actions=" + this.actions + ", eventActions=" + this.eventActions + ", visibility=" + this.visibility + ", animation=" + this.animation + ", id=" + this.id + ", analytics=" + this.analytics + ", dataProvider=" + this.dataProvider + ", transitions=" + this.transitions + ", nudge=" + this.nudge + ", url=" + this.url + ", contentScale=" + this.contentScale + ", asset=" + this.asset + ", placeholder=" + this.placeholder + ", errorImage=" + this.errorImage + ", placeholderAsset=" + this.placeholderAsset + ", errorAsset=" + this.errorAsset + ", bundle=" + this.bundle + ", placeholderAssetBundle=" + this.placeholderAssetBundle + ", errorAssetBundle=" + this.errorAssetBundle + ", contentDescription=" + this.contentDescription + ", colorFilter=" + this.colorFilter + ", bindings=" + this.bindings + ")";
        }

        public /* synthetic */ Image(ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, TransitionList transitionList, NudgeConfig nudgeConfig, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : componentModifier, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : jsonElement, (i10 & 8) != 0 ? null : visibilityConfig, (i10 & 16) != 0 ? null : animationConfig, (i10 & 32) != 0 ? null : str, (i10 & 64) != 0 ? null : analyticsConfig, (i10 & 128) != 0 ? null : dataProviderConfig, (i10 & 256) != 0 ? TransitionList.INSTANCE.getEMPTY() : transitionList, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : nudgeConfig, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? "" : str2, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str3, (i10 & 4096) != 0 ? null : str4, (i10 & 8192) != 0 ? null : str5, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str6, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str7, (i10 & 65536) != 0 ? null : str8, (i10 & 131072) != 0 ? null : str9, (i10 & 262144) != 0 ? null : str10, (i10 & 524288) != 0 ? null : str11, (i10 & 1048576) != 0 ? null : str12, (i10 & 2097152) != 0 ? null : str13, (i10 & 4194304) != 0 ? null : map);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Image(ComponentModifier componentModifier, List<? extends JsonElement> list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, TransitionList transitions, NudgeConfig nudgeConfig, String url, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Map<String, String> map) {
            super(null);
            Intrinsics.checkNotNullParameter(transitions, "transitions");
            Intrinsics.checkNotNullParameter(url, "url");
            this.modifier = componentModifier;
            this.actions = list;
            this.eventActions = jsonElement;
            this.visibility = visibilityConfig;
            this.animation = animationConfig;
            this.id = str;
            this.analytics = analyticsConfig;
            this.dataProvider = dataProviderConfig;
            this.transitions = transitions;
            this.nudge = nudgeConfig;
            this.url = url;
            this.contentScale = str2;
            this.asset = str3;
            this.placeholder = str4;
            this.errorImage = str5;
            this.placeholderAsset = str6;
            this.errorAsset = str7;
            this.bundle = str8;
            this.placeholderAssetBundle = str9;
            this.errorAssetBundle = str10;
            this.contentDescription = str11;
            this.colorFilter = str12;
            this.bindings = map;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bJ\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BÉ\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\r\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0001\u0012\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001d\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0001\u0012\b\b\u0002\u0010#\u001a\u00020$\u0012\u0016\b\u0002\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u0019\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)¢\u0006\u0004\b*\u0010+J\u000b\u0010W\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010X\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\t\u0010`\u001a\u00020\rHÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u0015\u0010c\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u0019HÆ\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u0010f\u001a\u00020\u001dHÆ\u0003J\u0010\u0010g\u001a\u0004\u0018\u00010\u001dHÆ\u0003¢\u0006\u0002\u0010JJ\u0010\u0010h\u001a\u0004\u0018\u00010\u001dHÆ\u0003¢\u0006\u0002\u0010JJ\u0010\u0010i\u001a\u0004\u0018\u00010\u001dHÆ\u0003¢\u0006\u0002\u0010JJ\u000b\u0010j\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\t\u0010l\u001a\u00020$HÆ\u0003J\u0017\u0010m\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u0019HÆ\u0003J\u000b\u0010n\u001a\u0004\u0018\u00010'HÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010)HÆ\u0003JÐ\u0002\u0010p\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\r2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00012\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010#\u001a\u00020$2\u0016\b\u0002\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u00192\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)HÆ\u0001¢\u0006\u0002\u0010qJ\u0013\u0010r\u001a\u00020$2\b\u0010s\u001a\u0004\u0018\u00010tHÖ\u0003J\t\u0010u\u001a\u00020\u001dHÖ\u0001J\t\u0010v\u001a\u00020\rHÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0011\u0010\u0014\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b>\u00107R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u001d\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bE\u00107R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bF\u00107R\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\bG\u0010HR\u0015\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\n\n\u0002\u0010K\u001a\u0004\bI\u0010JR\u0015\u0010\u001f\u001a\u0004\u0018\u00010\u001d¢\u0006\n\n\u0002\u0010K\u001a\u0004\bL\u0010JR\u0015\u0010 \u001a\u0004\u0018\u00010\u001d¢\u0006\n\n\u0002\u0010K\u001a\u0004\bM\u0010JR\u0013\u0010!\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\bN\u0010BR\u0013\u0010\"\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\bO\u0010BR\u0011\u0010#\u001a\u00020$¢\u0006\b\n\u0000\u001a\u0004\bP\u0010QR\u001f\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\bR\u0010DR\u0013\u0010&\u001a\u0004\u0018\u00010'¢\u0006\b\n\u0000\u001a\u0004\bS\u0010TR\u0013\u0010(\u001a\u0004\u0018\u00010)¢\u0006\b\n\u0000\u001a\u0004\bU\u0010V¨\u0006w"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyGrid;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "modifier", "Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "actions", "", "Lkotlinx/serialization/json/JsonElement;", "eventActions", "visibility", "Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "animation", "Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "id", "", "analytics", "Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "dataProvider", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "nudge", "Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "items", "parentContext", "Lcom/paytm/sprint/sdk/sdui/engine/ParentContextValues;", "itemTemplate", "itemTemplates", "", "itemTypeKey", "itemTypeExpr", "columns", "", "spacing", "horizontalSpacing", "verticalSpacing", "emptyView", "loadingView", "useLazy", "", "bindings", "pagination", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$PaginationConfig;", "inlineData", "Lkotlinx/serialization/json/JsonArray;", "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/ParentContextValues;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;ZLjava/util/Map;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$PaginationConfig;Lkotlinx/serialization/json/JsonArray;)V", "getModifier", "()Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "getActions", "()Ljava/util/List;", "getEventActions", "()Lkotlinx/serialization/json/JsonElement;", "getVisibility", "()Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "getAnimation", "()Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "getId", "()Ljava/lang/String;", "getAnalytics", "()Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "getDataProvider", "()Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "getNudge", "()Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "getItems", "getParentContext", "()Lcom/paytm/sprint/sdk/sdui/engine/ParentContextValues;", "getItemTemplate", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getItemTemplates", "()Ljava/util/Map;", "getItemTypeKey", "getItemTypeExpr", "getColumns", "()I", "getSpacing", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getHorizontalSpacing", "getVerticalSpacing", "getEmptyView", "getLoadingView", "getUseLazy", "()Z", "getBindings", "getPagination", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$PaginationConfig;", "getInlineData", "()Lkotlinx/serialization/json/JsonArray;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "copy", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/ParentContextValues;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;ZLjava/util/Map;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$PaginationConfig;Lkotlinx/serialization/json/JsonArray;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyGrid;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class LazyGrid extends LayoutComponent {
        public static final int $stable = 0;
        private final List<JsonElement> actions;
        private final AnalyticsConfig analytics;
        private final AnimationConfig animation;
        private final Map<String, String> bindings;
        private final int columns;
        private final DataProviderConfig dataProvider;
        private final LayoutComponent emptyView;
        private final JsonElement eventActions;
        private final Integer horizontalSpacing;
        private final String id;
        private final JsonArray inlineData;
        private final LayoutComponent itemTemplate;
        private final Map<String, LayoutComponent> itemTemplates;
        private final String itemTypeExpr;
        private final String itemTypeKey;
        private final String items;
        private final LayoutComponent loadingView;
        private final ComponentModifier modifier;
        private final NudgeConfig nudge;
        private final PaginationConfig pagination;
        private final ParentContextValues parentContext;
        private final Integer spacing;
        private final boolean useLazy;
        private final Integer verticalSpacing;
        private final VisibilityConfig visibility;

        public LazyGrid() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, false, null, null, null, 33554431, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LazyGrid copy$default(LazyGrid lazyGrid, ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, String str2, ParentContextValues parentContextValues, LayoutComponent layoutComponent, Map map, String str3, String str4, int i10, Integer num, Integer num2, Integer num3, LayoutComponent layoutComponent2, LayoutComponent layoutComponent3, boolean z10, Map map2, PaginationConfig paginationConfig, JsonArray jsonArray, int i11, Object obj) {
            JsonArray jsonArray2;
            PaginationConfig paginationConfig2;
            ComponentModifier componentModifier2 = (i11 & 1) != 0 ? lazyGrid.modifier : componentModifier;
            List list2 = (i11 & 2) != 0 ? lazyGrid.actions : list;
            JsonElement jsonElement2 = (i11 & 4) != 0 ? lazyGrid.eventActions : jsonElement;
            VisibilityConfig visibilityConfig2 = (i11 & 8) != 0 ? lazyGrid.visibility : visibilityConfig;
            AnimationConfig animationConfig2 = (i11 & 16) != 0 ? lazyGrid.animation : animationConfig;
            String str5 = (i11 & 32) != 0 ? lazyGrid.id : str;
            AnalyticsConfig analyticsConfig2 = (i11 & 64) != 0 ? lazyGrid.analytics : analyticsConfig;
            DataProviderConfig dataProviderConfig2 = (i11 & 128) != 0 ? lazyGrid.dataProvider : dataProviderConfig;
            NudgeConfig nudgeConfig2 = (i11 & 256) != 0 ? lazyGrid.nudge : nudgeConfig;
            String str6 = (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? lazyGrid.items : str2;
            ParentContextValues parentContextValues2 = (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? lazyGrid.parentContext : parentContextValues;
            LayoutComponent layoutComponent4 = (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? lazyGrid.itemTemplate : layoutComponent;
            Map map3 = (i11 & 4096) != 0 ? lazyGrid.itemTemplates : map;
            String str7 = (i11 & 8192) != 0 ? lazyGrid.itemTypeKey : str3;
            ComponentModifier componentModifier3 = componentModifier2;
            String str8 = (i11 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? lazyGrid.itemTypeExpr : str4;
            int i12 = (i11 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? lazyGrid.columns : i10;
            Integer num4 = (i11 & 65536) != 0 ? lazyGrid.spacing : num;
            Integer num5 = (i11 & 131072) != 0 ? lazyGrid.horizontalSpacing : num2;
            Integer num6 = (i11 & 262144) != 0 ? lazyGrid.verticalSpacing : num3;
            LayoutComponent layoutComponent5 = (i11 & 524288) != 0 ? lazyGrid.emptyView : layoutComponent2;
            LayoutComponent layoutComponent6 = (i11 & 1048576) != 0 ? lazyGrid.loadingView : layoutComponent3;
            boolean z11 = (i11 & 2097152) != 0 ? lazyGrid.useLazy : z10;
            Map map4 = (i11 & 4194304) != 0 ? lazyGrid.bindings : map2;
            PaginationConfig paginationConfig3 = (i11 & 8388608) != 0 ? lazyGrid.pagination : paginationConfig;
            if ((i11 & 16777216) != 0) {
                paginationConfig2 = paginationConfig3;
                jsonArray2 = lazyGrid.inlineData;
            } else {
                jsonArray2 = jsonArray;
                paginationConfig2 = paginationConfig3;
            }
            return lazyGrid.copy(componentModifier3, list2, jsonElement2, visibilityConfig2, animationConfig2, str5, analyticsConfig2, dataProviderConfig2, nudgeConfig2, str6, parentContextValues2, layoutComponent4, map3, str7, str8, i12, num4, num5, num6, layoutComponent5, layoutComponent6, z11, map4, paginationConfig2, jsonArray2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ComponentModifier getModifier() {
            return this.modifier;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getItems() {
            return this.items;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final ParentContextValues getParentContext() {
            return this.parentContext;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final LayoutComponent getItemTemplate() {
            return this.itemTemplate;
        }

        public final Map<String, LayoutComponent> component13() {
            return this.itemTemplates;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getItemTypeKey() {
            return this.itemTypeKey;
        }

        /* JADX INFO: renamed from: component15, reason: from getter */
        public final String getItemTypeExpr() {
            return this.itemTypeExpr;
        }

        /* JADX INFO: renamed from: component16, reason: from getter */
        public final int getColumns() {
            return this.columns;
        }

        /* JADX INFO: renamed from: component17, reason: from getter */
        public final Integer getSpacing() {
            return this.spacing;
        }

        /* JADX INFO: renamed from: component18, reason: from getter */
        public final Integer getHorizontalSpacing() {
            return this.horizontalSpacing;
        }

        /* JADX INFO: renamed from: component19, reason: from getter */
        public final Integer getVerticalSpacing() {
            return this.verticalSpacing;
        }

        public final List<JsonElement> component2() {
            return this.actions;
        }

        /* JADX INFO: renamed from: component20, reason: from getter */
        public final LayoutComponent getEmptyView() {
            return this.emptyView;
        }

        /* JADX INFO: renamed from: component21, reason: from getter */
        public final LayoutComponent getLoadingView() {
            return this.loadingView;
        }

        /* JADX INFO: renamed from: component22, reason: from getter */
        public final boolean getUseLazy() {
            return this.useLazy;
        }

        public final Map<String, String> component23() {
            return this.bindings;
        }

        /* JADX INFO: renamed from: component24, reason: from getter */
        public final PaginationConfig getPagination() {
            return this.pagination;
        }

        /* JADX INFO: renamed from: component25, reason: from getter */
        public final JsonArray getInlineData() {
            return this.inlineData;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JsonElement getEventActions() {
            return this.eventActions;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final VisibilityConfig getVisibility() {
            return this.visibility;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final AnimationConfig getAnimation() {
            return this.animation;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final LazyGrid copy(ComponentModifier modifier, List<? extends JsonElement> actions, JsonElement eventActions, VisibilityConfig visibility, AnimationConfig animation, String id2, AnalyticsConfig analytics, DataProviderConfig dataProvider, NudgeConfig nudge, String items, ParentContextValues parentContext, LayoutComponent itemTemplate, Map<String, ? extends LayoutComponent> itemTemplates, String itemTypeKey, String itemTypeExpr, int columns, Integer spacing, Integer horizontalSpacing, Integer verticalSpacing, LayoutComponent emptyView, LayoutComponent loadingView, boolean useLazy, Map<String, String> bindings, PaginationConfig pagination, JsonArray inlineData) {
            Intrinsics.checkNotNullParameter(items, "items");
            Intrinsics.checkNotNullParameter(itemTemplates, "itemTemplates");
            return new LazyGrid(modifier, actions, eventActions, visibility, animation, id2, analytics, dataProvider, nudge, items, parentContext, itemTemplate, itemTemplates, itemTypeKey, itemTypeExpr, columns, spacing, horizontalSpacing, verticalSpacing, emptyView, loadingView, useLazy, bindings, pagination, inlineData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LazyGrid)) {
                return false;
            }
            LazyGrid lazyGrid = (LazyGrid) other;
            return Intrinsics.areEqual(this.modifier, lazyGrid.modifier) && Intrinsics.areEqual(this.actions, lazyGrid.actions) && Intrinsics.areEqual(this.eventActions, lazyGrid.eventActions) && Intrinsics.areEqual(this.visibility, lazyGrid.visibility) && Intrinsics.areEqual(this.animation, lazyGrid.animation) && Intrinsics.areEqual(this.id, lazyGrid.id) && Intrinsics.areEqual(this.analytics, lazyGrid.analytics) && Intrinsics.areEqual(this.dataProvider, lazyGrid.dataProvider) && Intrinsics.areEqual(this.nudge, lazyGrid.nudge) && Intrinsics.areEqual(this.items, lazyGrid.items) && Intrinsics.areEqual(this.parentContext, lazyGrid.parentContext) && Intrinsics.areEqual(this.itemTemplate, lazyGrid.itemTemplate) && Intrinsics.areEqual(this.itemTemplates, lazyGrid.itemTemplates) && Intrinsics.areEqual(this.itemTypeKey, lazyGrid.itemTypeKey) && Intrinsics.areEqual(this.itemTypeExpr, lazyGrid.itemTypeExpr) && this.columns == lazyGrid.columns && Intrinsics.areEqual(this.spacing, lazyGrid.spacing) && Intrinsics.areEqual(this.horizontalSpacing, lazyGrid.horizontalSpacing) && Intrinsics.areEqual(this.verticalSpacing, lazyGrid.verticalSpacing) && Intrinsics.areEqual(this.emptyView, lazyGrid.emptyView) && Intrinsics.areEqual(this.loadingView, lazyGrid.loadingView) && this.useLazy == lazyGrid.useLazy && Intrinsics.areEqual(this.bindings, lazyGrid.bindings) && Intrinsics.areEqual(this.pagination, lazyGrid.pagination) && Intrinsics.areEqual(this.inlineData, lazyGrid.inlineData);
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public List<JsonElement> getActions() {
            return this.actions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnimationConfig getAnimation() {
            return this.animation;
        }

        public final Map<String, String> getBindings() {
            return this.bindings;
        }

        public final int getColumns() {
            return this.columns;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        public final LayoutComponent getEmptyView() {
            return this.emptyView;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public JsonElement getEventActions() {
            return this.eventActions;
        }

        public final Integer getHorizontalSpacing() {
            return this.horizontalSpacing;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public String getId() {
            return this.id;
        }

        public final JsonArray getInlineData() {
            return this.inlineData;
        }

        public final LayoutComponent getItemTemplate() {
            return this.itemTemplate;
        }

        public final Map<String, LayoutComponent> getItemTemplates() {
            return this.itemTemplates;
        }

        public final String getItemTypeExpr() {
            return this.itemTypeExpr;
        }

        public final String getItemTypeKey() {
            return this.itemTypeKey;
        }

        public final String getItems() {
            return this.items;
        }

        public final LayoutComponent getLoadingView() {
            return this.loadingView;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public ComponentModifier getModifier() {
            return this.modifier;
        }

        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final PaginationConfig getPagination() {
            return this.pagination;
        }

        public final ParentContextValues getParentContext() {
            return this.parentContext;
        }

        public final Integer getSpacing() {
            return this.spacing;
        }

        public final boolean getUseLazy() {
            return this.useLazy;
        }

        public final Integer getVerticalSpacing() {
            return this.verticalSpacing;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public VisibilityConfig getVisibility() {
            return this.visibility;
        }

        public int hashCode() {
            ComponentModifier componentModifier = this.modifier;
            int iHashCode = (componentModifier == null ? 0 : componentModifier.hashCode()) * 31;
            List<JsonElement> list = this.actions;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            JsonElement jsonElement = this.eventActions;
            int iHashCode3 = (iHashCode2 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
            VisibilityConfig visibilityConfig = this.visibility;
            int iHashCode4 = (iHashCode3 + (visibilityConfig == null ? 0 : visibilityConfig.hashCode())) * 31;
            AnimationConfig animationConfig = this.animation;
            int iHashCode5 = (iHashCode4 + (animationConfig == null ? 0 : animationConfig.hashCode())) * 31;
            String str = this.id;
            int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
            AnalyticsConfig analyticsConfig = this.analytics;
            int iHashCode7 = (iHashCode6 + (analyticsConfig == null ? 0 : analyticsConfig.hashCode())) * 31;
            DataProviderConfig dataProviderConfig = this.dataProvider;
            int iHashCode8 = (iHashCode7 + (dataProviderConfig == null ? 0 : dataProviderConfig.hashCode())) * 31;
            NudgeConfig nudgeConfig = this.nudge;
            int iHashCode9 = (((iHashCode8 + (nudgeConfig == null ? 0 : nudgeConfig.hashCode())) * 31) + this.items.hashCode()) * 31;
            ParentContextValues parentContextValues = this.parentContext;
            int iHashCode10 = (iHashCode9 + (parentContextValues == null ? 0 : parentContextValues.hashCode())) * 31;
            LayoutComponent layoutComponent = this.itemTemplate;
            int iHashCode11 = (((iHashCode10 + (layoutComponent == null ? 0 : layoutComponent.hashCode())) * 31) + this.itemTemplates.hashCode()) * 31;
            String str2 = this.itemTypeKey;
            int iHashCode12 = (iHashCode11 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.itemTypeExpr;
            int iHashCode13 = (((iHashCode12 + (str3 == null ? 0 : str3.hashCode())) * 31) + Integer.hashCode(this.columns)) * 31;
            Integer num = this.spacing;
            int iHashCode14 = (iHashCode13 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.horizontalSpacing;
            int iHashCode15 = (iHashCode14 + (num2 == null ? 0 : num2.hashCode())) * 31;
            Integer num3 = this.verticalSpacing;
            int iHashCode16 = (iHashCode15 + (num3 == null ? 0 : num3.hashCode())) * 31;
            LayoutComponent layoutComponent2 = this.emptyView;
            int iHashCode17 = (iHashCode16 + (layoutComponent2 == null ? 0 : layoutComponent2.hashCode())) * 31;
            LayoutComponent layoutComponent3 = this.loadingView;
            int iHashCode18 = (((iHashCode17 + (layoutComponent3 == null ? 0 : layoutComponent3.hashCode())) * 31) + Boolean.hashCode(this.useLazy)) * 31;
            Map<String, String> map = this.bindings;
            int iHashCode19 = (iHashCode18 + (map == null ? 0 : map.hashCode())) * 31;
            PaginationConfig paginationConfig = this.pagination;
            int iHashCode20 = (iHashCode19 + (paginationConfig == null ? 0 : paginationConfig.hashCode())) * 31;
            JsonArray jsonArray = this.inlineData;
            return iHashCode20 + (jsonArray != null ? jsonArray.hashCode() : 0);
        }

        public /* synthetic */ LazyGrid(ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, String str2, ParentContextValues parentContextValues, LayoutComponent layoutComponent, Map map, String str3, String str4, int i10, Integer num, Integer num2, Integer num3, LayoutComponent layoutComponent2, LayoutComponent layoutComponent3, boolean z10, Map map2, PaginationConfig paginationConfig, JsonArray jsonArray, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : componentModifier, (i11 & 2) != 0 ? null : list, (i11 & 4) != 0 ? null : jsonElement, (i11 & 8) != 0 ? null : visibilityConfig, (i11 & 16) != 0 ? null : animationConfig, (i11 & 32) != 0 ? null : str, (i11 & 64) != 0 ? null : analyticsConfig, (i11 & 128) != 0 ? null : dataProviderConfig, (i11 & 256) != 0 ? null : nudgeConfig, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? "" : str2, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : parentContextValues, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : layoutComponent, (i11 & 4096) != 0 ? MapsKt.emptyMap() : map, (i11 & 8192) != 0 ? null : str3, (i11 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str4, (i11 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? 2 : i10, (i11 & 65536) != 0 ? null : num, (i11 & 131072) != 0 ? null : num2, (i11 & 262144) != 0 ? null : num3, (i11 & 524288) != 0 ? null : layoutComponent2, (i11 & 1048576) != 0 ? null : layoutComponent3, (i11 & 2097152) != 0 ? true : z10, (i11 & 4194304) != 0 ? null : map2, (i11 & 8388608) != 0 ? null : paginationConfig, (i11 & 16777216) != 0 ? null : jsonArray);
        }

        public String toString() {
            return "LazyGrid(modifier=" + this.modifier + ", actions=" + this.actions + vCeOCsg.FDtMG + this.eventActions + ", visibility=" + this.visibility + ", animation=" + this.animation + ", id=" + this.id + ", analytics=" + this.analytics + ", dataProvider=" + this.dataProvider + ", nudge=" + this.nudge + ", items=" + this.items + ", parentContext=" + this.parentContext + ", itemTemplate=" + this.itemTemplate + ", itemTemplates=" + this.itemTemplates + ", itemTypeKey=" + this.itemTypeKey + ", itemTypeExpr=" + this.itemTypeExpr + ", columns=" + this.columns + ", spacing=" + this.spacing + ", horizontalSpacing=" + this.horizontalSpacing + ", verticalSpacing=" + this.verticalSpacing + ", emptyView=" + this.emptyView + ", loadingView=" + this.loadingView + ", useLazy=" + this.useLazy + ", bindings=" + this.bindings + ", pagination=" + this.pagination + ", inlineData=" + this.inlineData + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LazyGrid(ComponentModifier componentModifier, List<? extends JsonElement> list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, String items, ParentContextValues parentContextValues, LayoutComponent layoutComponent, Map<String, ? extends LayoutComponent> itemTemplates, String str2, String str3, int i10, Integer num, Integer num2, Integer num3, LayoutComponent layoutComponent2, LayoutComponent layoutComponent3, boolean z10, Map<String, String> map, PaginationConfig paginationConfig, JsonArray jsonArray) {
            super(null);
            Intrinsics.checkNotNullParameter(items, "items");
            Intrinsics.checkNotNullParameter(itemTemplates, "itemTemplates");
            this.modifier = componentModifier;
            this.actions = list;
            this.eventActions = jsonElement;
            this.visibility = visibilityConfig;
            this.animation = animationConfig;
            this.id = str;
            this.analytics = analyticsConfig;
            this.dataProvider = dataProviderConfig;
            this.nudge = nudgeConfig;
            this.items = items;
            this.parentContext = parentContextValues;
            this.itemTemplate = layoutComponent;
            this.itemTemplates = itemTemplates;
            this.itemTypeKey = str2;
            this.itemTypeExpr = str3;
            this.columns = i10;
            this.spacing = num;
            this.horizontalSpacing = num2;
            this.verticalSpacing = num3;
            this.emptyView = layoutComponent2;
            this.loadingView = layoutComponent3;
            this.useLazy = z10;
            this.bindings = map;
            this.pagination = paginationConfig;
            this.inlineData = jsonArray;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\bf\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001Bã\u0003\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\r\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0001\u0012\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u001a\u001a\u00020\r\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0001\u0012\b\b\u0002\u0010%\u001a\u00020&\u0012\b\b\u0002\u0010'\u001a\u00020&\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)\u0012\u0014\b\u0002\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u001c0\u0017\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010-\u001a\u00020\r\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u001c\u0012\u0016\b\u0002\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u0017\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u000101\u0012\u000e\b\u0002\u00102\u001a\b\u0012\u0004\u0012\u00020\r0\u0005\u0012\b\b\u0002\u00103\u001a\u00020\r\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u000105\u0012\b\b\u0002\u00106\u001a\u00020\u001c\u0012\u000e\b\u0002\u00107\u001a\b\u0012\u0004\u0012\u00020\r0\u0005\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u000109¢\u0006\u0004\b:\u0010;J\u000b\u0010w\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010x\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010y\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010z\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010{\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010|\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010}\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010~\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010\u007f\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\n\u0010\u0080\u0001\u001a\u00020\rHÆ\u0003J\f\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u0016\u0010\u0082\u0001\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u0017HÆ\u0003J\f\u0010\u0083\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003J\f\u0010\u0084\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003J\n\u0010\u0085\u0001\u001a\u00020\rHÆ\u0003J\u0011\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u001cHÆ\u0003¢\u0006\u0002\u0010WJ\f\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u001eHÆ\u0003J\f\u0010\u0088\u0001\u001a\u0004\u0018\u00010 HÆ\u0003J\u0011\u0010\u0089\u0001\u001a\u0004\u0018\u00010\"HÆ\u0003¢\u0006\u0002\u0010^J\f\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\f\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\n\u0010\u008c\u0001\u001a\u00020&HÆ\u0003J\n\u0010\u008d\u0001\u001a\u00020&HÆ\u0003J\f\u0010\u008e\u0001\u001a\u0004\u0018\u00010)HÆ\u0003J\u0016\u0010\u008f\u0001\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u001c0\u0017HÆ\u0003J\u0011\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u001cHÆ\u0003¢\u0006\u0002\u0010WJ\f\u0010\u0091\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003J\n\u0010\u0092\u0001\u001a\u00020\rHÆ\u0003J\u0011\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u001cHÆ\u0003¢\u0006\u0002\u0010WJ\u0018\u0010\u0094\u0001\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u0017HÆ\u0003J\f\u0010\u0095\u0001\u001a\u0004\u0018\u000101HÆ\u0003J\u0010\u0010\u0096\u0001\u001a\b\u0012\u0004\u0012\u00020\r0\u0005HÆ\u0003J\n\u0010\u0097\u0001\u001a\u00020\rHÆ\u0003J\f\u0010\u0098\u0001\u001a\u0004\u0018\u000105HÆ\u0003J\n\u0010\u0099\u0001\u001a\u00020\u001cHÆ\u0003J\u0010\u0010\u009a\u0001\u001a\b\u0012\u0004\u0012\u00020\r0\u0005HÆ\u0003J\f\u0010\u009b\u0001\u001a\u0004\u0018\u000109HÆ\u0003Jì\u0003\u0010\u009c\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\r2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00012\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u001a\u001a\u00020\r2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010%\u001a\u00020&2\b\b\u0002\u0010'\u001a\u00020&2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)2\u0014\b\u0002\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u001c0\u00172\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010-\u001a\u00020\r2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u001c2\u0016\b\u0002\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u00172\n\b\u0002\u00100\u001a\u0004\u0018\u0001012\u000e\b\u0002\u00102\u001a\b\u0012\u0004\u0012\u00020\r0\u00052\b\b\u0002\u00103\u001a\u00020\r2\n\b\u0002\u00104\u001a\u0004\u0018\u0001052\b\b\u0002\u00106\u001a\u00020\u001c2\u000e\b\u0002\u00107\u001a\b\u0012\u0004\u0012\u00020\r0\u00052\n\b\u0002\u00108\u001a\u0004\u0018\u000109HÆ\u0001¢\u0006\u0003\u0010\u009d\u0001J\u0016\u0010\u009e\u0001\u001a\u00020&2\n\u0010\u009f\u0001\u001a\u0005\u0018\u00010 \u0001HÖ\u0003J\n\u0010¡\u0001\u001a\u00020\u001cHÖ\u0001J\n\u0010¢\u0001\u001a\u00020\rHÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bB\u0010CR\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bH\u0010IR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010KR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\bL\u0010MR\u0011\u0010\u0014\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\bN\u0010GR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\bO\u0010PR\u001d\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010RR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bS\u0010GR\u0013\u0010\u0019\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bT\u0010GR\u0011\u0010\u001a\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\bU\u0010GR\u0015\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\n\n\u0002\u0010X\u001a\u0004\bV\u0010WR\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\b\n\u0000\u001a\u0004\bY\u0010ZR\u0013\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\b\n\u0000\u001a\u0004\b[\u0010\\R\u0015\u0010!\u001a\u0004\u0018\u00010\"¢\u0006\n\n\u0002\u0010_\u001a\u0004\b]\u0010^R\u0013\u0010#\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b`\u0010PR\u0013\u0010$\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\ba\u0010PR\u0011\u0010%\u001a\u00020&¢\u0006\b\n\u0000\u001a\u0004\bb\u0010cR\u0011\u0010'\u001a\u00020&¢\u0006\b\n\u0000\u001a\u0004\b'\u0010cR\u0013\u0010(\u001a\u0004\u0018\u00010)¢\u0006\b\n\u0000\u001a\u0004\bd\u0010eR\u001d\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u001c0\u0017¢\u0006\b\n\u0000\u001a\u0004\bf\u0010RR\u0015\u0010+\u001a\u0004\u0018\u00010\u001c¢\u0006\n\n\u0002\u0010X\u001a\u0004\bg\u0010WR\u0013\u0010,\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bh\u0010GR\u0011\u0010-\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\bi\u0010GR\u0015\u0010.\u001a\u0004\u0018\u00010\u001c¢\u0006\n\n\u0002\u0010X\u001a\u0004\bj\u0010WR\u001f\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\bk\u0010RR\u0013\u00100\u001a\u0004\u0018\u000101¢\u0006\b\n\u0000\u001a\u0004\bl\u0010mR\u0017\u00102\u001a\b\u0012\u0004\u0012\u00020\r0\u0005¢\u0006\b\n\u0000\u001a\u0004\bn\u0010?R\u0011\u00103\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\bo\u0010GR\u0013\u00104\u001a\u0004\u0018\u000105¢\u0006\b\n\u0000\u001a\u0004\bp\u0010qR\u0011\u00106\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\br\u0010sR\u0017\u00107\u001a\b\u0012\u0004\u0012\u00020\r0\u0005¢\u0006\b\n\u0000\u001a\u0004\bt\u0010?R\u0013\u00108\u001a\u0004\u0018\u000109¢\u0006\b\n\u0000\u001a\u0004\bu\u0010v¨\u0006£\u0001"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyList;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "modifier", "Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "actions", "", "Lkotlinx/serialization/json/JsonElement;", "eventActions", "visibility", "Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "animation", "Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "id", "", "analytics", "Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "dataProvider", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "nudge", "Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "items", "itemTemplate", "itemTemplates", "", "itemTypeKey", "itemTypeExpr", "orientation", "spacing", "", "contentPadding", "Lcom/paytm/sprint/sdk/sdui/engine/ContentPaddingValues;", "parentContext", "Lcom/paytm/sprint/sdk/sdui/engine/ParentContextValues;", "visibleItems", "", "emptyView", "loadingView", "useLazy", "", "isPagingEnabled", "scrollIndicator", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyListScrollIndicator;", "itemHeights", "itemHeightEstimate", "itemKey", "nestedScrollMode", "shimmerCount", "bindings", "pagination", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$PaginationConfig;", "sectionHeaderTemplates", "sectionBindingKey", "sectionDefault", "Lkotlinx/serialization/json/JsonObject;", "sectionActivationOffset", "stickyHeaderTemplates", "inlineData", "Lkotlinx/serialization/json/JsonArray;", "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/paytm/sprint/sdk/sdui/engine/ContentPaddingValues;Lcom/paytm/sprint/sdk/sdui/engine/ParentContextValues;Ljava/lang/Float;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;ZZLcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyListScrollIndicator;Ljava/util/Map;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/Map;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$PaginationConfig;Ljava/util/List;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;ILjava/util/List;Lkotlinx/serialization/json/JsonArray;)V", "getModifier", "()Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "getActions", "()Ljava/util/List;", "getEventActions", "()Lkotlinx/serialization/json/JsonElement;", "getVisibility", "()Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "getAnimation", "()Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "getId", "()Ljava/lang/String;", "getAnalytics", "()Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "getDataProvider", "()Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "getNudge", "()Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "getItems", "getItemTemplate", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getItemTemplates", "()Ljava/util/Map;", "getItemTypeKey", "getItemTypeExpr", "getOrientation", "getSpacing", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getContentPadding", "()Lcom/paytm/sprint/sdk/sdui/engine/ContentPaddingValues;", "getParentContext", "()Lcom/paytm/sprint/sdk/sdui/engine/ParentContextValues;", "getVisibleItems", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getEmptyView", "getLoadingView", "getUseLazy", "()Z", "getScrollIndicator", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyListScrollIndicator;", "getItemHeights", "getItemHeightEstimate", "getItemKey", "getNestedScrollMode", "getShimmerCount", "getBindings", "getPagination", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$PaginationConfig;", "getSectionHeaderTemplates", "getSectionBindingKey", "getSectionDefault", "()Lkotlinx/serialization/json/JsonObject;", "getSectionActivationOffset", "()I", "getStickyHeaderTemplates", "getInlineData", "()Lkotlinx/serialization/json/JsonArray;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "copy", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/paytm/sprint/sdk/sdui/engine/ContentPaddingValues;Lcom/paytm/sprint/sdk/sdui/engine/ParentContextValues;Ljava/lang/Float;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;ZZLcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyListScrollIndicator;Ljava/util/Map;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/Map;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$PaginationConfig;Ljava/util/List;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;ILjava/util/List;Lkotlinx/serialization/json/JsonArray;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyList;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class LazyList extends LayoutComponent {
        public static final int $stable = 0;
        private final List<JsonElement> actions;
        private final AnalyticsConfig analytics;
        private final AnimationConfig animation;
        private final Map<String, String> bindings;
        private final ContentPaddingValues contentPadding;
        private final DataProviderConfig dataProvider;
        private final LayoutComponent emptyView;
        private final JsonElement eventActions;
        private final String id;
        private final JsonArray inlineData;
        private final boolean isPagingEnabled;
        private final Integer itemHeightEstimate;
        private final Map<String, Integer> itemHeights;
        private final String itemKey;
        private final LayoutComponent itemTemplate;
        private final Map<String, LayoutComponent> itemTemplates;
        private final String itemTypeExpr;
        private final String itemTypeKey;
        private final String items;
        private final LayoutComponent loadingView;
        private final ComponentModifier modifier;
        private final String nestedScrollMode;
        private final NudgeConfig nudge;
        private final String orientation;
        private final PaginationConfig pagination;
        private final ParentContextValues parentContext;
        private final LazyListScrollIndicator scrollIndicator;
        private final int sectionActivationOffset;
        private final String sectionBindingKey;
        private final JsonObject sectionDefault;
        private final List<String> sectionHeaderTemplates;
        private final Integer shimmerCount;
        private final Integer spacing;
        private final List<String> stickyHeaderTemplates;
        private final boolean useLazy;
        private final VisibilityConfig visibility;
        private final Float visibleItems;

        public LazyList() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, -1, 31, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LazyList copy$default(LazyList lazyList, ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, String str2, LayoutComponent layoutComponent, Map map, String str3, String str4, String str5, Integer num, ContentPaddingValues contentPaddingValues, ParentContextValues parentContextValues, Float f10, LayoutComponent layoutComponent2, LayoutComponent layoutComponent3, boolean z10, boolean z11, LazyListScrollIndicator lazyListScrollIndicator, Map map2, Integer num2, String str6, String str7, Integer num3, Map map3, PaginationConfig paginationConfig, List list2, String str8, JsonObject jsonObject, int i10, List list3, JsonArray jsonArray, int i11, int i12, Object obj) {
            JsonArray jsonArray2;
            List list4;
            ComponentModifier componentModifier2 = (i11 & 1) != 0 ? lazyList.modifier : componentModifier;
            List list5 = (i11 & 2) != 0 ? lazyList.actions : list;
            JsonElement jsonElement2 = (i11 & 4) != 0 ? lazyList.eventActions : jsonElement;
            VisibilityConfig visibilityConfig2 = (i11 & 8) != 0 ? lazyList.visibility : visibilityConfig;
            AnimationConfig animationConfig2 = (i11 & 16) != 0 ? lazyList.animation : animationConfig;
            String str9 = (i11 & 32) != 0 ? lazyList.id : str;
            AnalyticsConfig analyticsConfig2 = (i11 & 64) != 0 ? lazyList.analytics : analyticsConfig;
            DataProviderConfig dataProviderConfig2 = (i11 & 128) != 0 ? lazyList.dataProvider : dataProviderConfig;
            NudgeConfig nudgeConfig2 = (i11 & 256) != 0 ? lazyList.nudge : nudgeConfig;
            String str10 = (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? lazyList.items : str2;
            LayoutComponent layoutComponent4 = (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? lazyList.itemTemplate : layoutComponent;
            Map map4 = (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? lazyList.itemTemplates : map;
            String str11 = (i11 & 4096) != 0 ? lazyList.itemTypeKey : str3;
            String str12 = (i11 & 8192) != 0 ? lazyList.itemTypeExpr : str4;
            ComponentModifier componentModifier3 = componentModifier2;
            String str13 = (i11 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? lazyList.orientation : str5;
            Integer num4 = (i11 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? lazyList.spacing : num;
            ContentPaddingValues contentPaddingValues2 = (i11 & 65536) != 0 ? lazyList.contentPadding : contentPaddingValues;
            ParentContextValues parentContextValues2 = (i11 & 131072) != 0 ? lazyList.parentContext : parentContextValues;
            Float f11 = (i11 & 262144) != 0 ? lazyList.visibleItems : f10;
            LayoutComponent layoutComponent5 = (i11 & 524288) != 0 ? lazyList.emptyView : layoutComponent2;
            LayoutComponent layoutComponent6 = (i11 & 1048576) != 0 ? lazyList.loadingView : layoutComponent3;
            boolean z12 = (i11 & 2097152) != 0 ? lazyList.useLazy : z10;
            boolean z13 = (i11 & 4194304) != 0 ? lazyList.isPagingEnabled : z11;
            LazyListScrollIndicator lazyListScrollIndicator2 = (i11 & 8388608) != 0 ? lazyList.scrollIndicator : lazyListScrollIndicator;
            Map map5 = (i11 & 16777216) != 0 ? lazyList.itemHeights : map2;
            Integer num5 = (i11 & 33554432) != 0 ? lazyList.itemHeightEstimate : num2;
            String str14 = (i11 & 67108864) != 0 ? lazyList.itemKey : str6;
            String str15 = (i11 & 134217728) != 0 ? lazyList.nestedScrollMode : str7;
            Integer num6 = (i11 & 268435456) != 0 ? lazyList.shimmerCount : num3;
            Map map6 = (i11 & 536870912) != 0 ? lazyList.bindings : map3;
            PaginationConfig paginationConfig2 = (i11 & 1073741824) != 0 ? lazyList.pagination : paginationConfig;
            List list6 = (i11 & Integer.MIN_VALUE) != 0 ? lazyList.sectionHeaderTemplates : list2;
            String str16 = (i12 & 1) != 0 ? lazyList.sectionBindingKey : str8;
            JsonObject jsonObject2 = (i12 & 2) != 0 ? lazyList.sectionDefault : jsonObject;
            int i13 = (i12 & 4) != 0 ? lazyList.sectionActivationOffset : i10;
            List list7 = (i12 & 8) != 0 ? lazyList.stickyHeaderTemplates : list3;
            if ((i12 & 16) != 0) {
                list4 = list7;
                jsonArray2 = lazyList.inlineData;
            } else {
                jsonArray2 = jsonArray;
                list4 = list7;
            }
            return lazyList.copy(componentModifier3, list5, jsonElement2, visibilityConfig2, animationConfig2, str9, analyticsConfig2, dataProviderConfig2, nudgeConfig2, str10, layoutComponent4, map4, str11, str12, str13, num4, contentPaddingValues2, parentContextValues2, f11, layoutComponent5, layoutComponent6, z12, z13, lazyListScrollIndicator2, map5, num5, str14, str15, num6, map6, paginationConfig2, list6, str16, jsonObject2, i13, list4, jsonArray2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ComponentModifier getModifier() {
            return this.modifier;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getItems() {
            return this.items;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final LayoutComponent getItemTemplate() {
            return this.itemTemplate;
        }

        public final Map<String, LayoutComponent> component12() {
            return this.itemTemplates;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getItemTypeKey() {
            return this.itemTypeKey;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getItemTypeExpr() {
            return this.itemTypeExpr;
        }

        /* JADX INFO: renamed from: component15, reason: from getter */
        public final String getOrientation() {
            return this.orientation;
        }

        /* JADX INFO: renamed from: component16, reason: from getter */
        public final Integer getSpacing() {
            return this.spacing;
        }

        /* JADX INFO: renamed from: component17, reason: from getter */
        public final ContentPaddingValues getContentPadding() {
            return this.contentPadding;
        }

        /* JADX INFO: renamed from: component18, reason: from getter */
        public final ParentContextValues getParentContext() {
            return this.parentContext;
        }

        /* JADX INFO: renamed from: component19, reason: from getter */
        public final Float getVisibleItems() {
            return this.visibleItems;
        }

        public final List<JsonElement> component2() {
            return this.actions;
        }

        /* JADX INFO: renamed from: component20, reason: from getter */
        public final LayoutComponent getEmptyView() {
            return this.emptyView;
        }

        /* JADX INFO: renamed from: component21, reason: from getter */
        public final LayoutComponent getLoadingView() {
            return this.loadingView;
        }

        /* JADX INFO: renamed from: component22, reason: from getter */
        public final boolean getUseLazy() {
            return this.useLazy;
        }

        /* JADX INFO: renamed from: component23, reason: from getter */
        public final boolean getIsPagingEnabled() {
            return this.isPagingEnabled;
        }

        /* JADX INFO: renamed from: component24, reason: from getter */
        public final LazyListScrollIndicator getScrollIndicator() {
            return this.scrollIndicator;
        }

        public final Map<String, Integer> component25() {
            return this.itemHeights;
        }

        /* JADX INFO: renamed from: component26, reason: from getter */
        public final Integer getItemHeightEstimate() {
            return this.itemHeightEstimate;
        }

        /* JADX INFO: renamed from: component27, reason: from getter */
        public final String getItemKey() {
            return this.itemKey;
        }

        /* JADX INFO: renamed from: component28, reason: from getter */
        public final String getNestedScrollMode() {
            return this.nestedScrollMode;
        }

        /* JADX INFO: renamed from: component29, reason: from getter */
        public final Integer getShimmerCount() {
            return this.shimmerCount;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JsonElement getEventActions() {
            return this.eventActions;
        }

        public final Map<String, String> component30() {
            return this.bindings;
        }

        /* JADX INFO: renamed from: component31, reason: from getter */
        public final PaginationConfig getPagination() {
            return this.pagination;
        }

        public final List<String> component32() {
            return this.sectionHeaderTemplates;
        }

        /* JADX INFO: renamed from: component33, reason: from getter */
        public final String getSectionBindingKey() {
            return this.sectionBindingKey;
        }

        /* JADX INFO: renamed from: component34, reason: from getter */
        public final JsonObject getSectionDefault() {
            return this.sectionDefault;
        }

        /* JADX INFO: renamed from: component35, reason: from getter */
        public final int getSectionActivationOffset() {
            return this.sectionActivationOffset;
        }

        public final List<String> component36() {
            return this.stickyHeaderTemplates;
        }

        /* JADX INFO: renamed from: component37, reason: from getter */
        public final JsonArray getInlineData() {
            return this.inlineData;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final VisibilityConfig getVisibility() {
            return this.visibility;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final AnimationConfig getAnimation() {
            return this.animation;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final LazyList copy(ComponentModifier modifier, List<? extends JsonElement> actions, JsonElement eventActions, VisibilityConfig visibility, AnimationConfig animation, String id2, AnalyticsConfig analytics, DataProviderConfig dataProvider, NudgeConfig nudge, String items, LayoutComponent itemTemplate, Map<String, ? extends LayoutComponent> itemTemplates, String itemTypeKey, String itemTypeExpr, String orientation, Integer spacing, ContentPaddingValues contentPadding, ParentContextValues parentContext, Float visibleItems, LayoutComponent emptyView, LayoutComponent loadingView, boolean useLazy, boolean isPagingEnabled, LazyListScrollIndicator scrollIndicator, Map<String, Integer> itemHeights, Integer itemHeightEstimate, String itemKey, String nestedScrollMode, Integer shimmerCount, Map<String, String> bindings, PaginationConfig pagination, List<String> sectionHeaderTemplates, String sectionBindingKey, JsonObject sectionDefault, int sectionActivationOffset, List<String> stickyHeaderTemplates, JsonArray inlineData) {
            Intrinsics.checkNotNullParameter(items, "items");
            Intrinsics.checkNotNullParameter(itemTemplates, "itemTemplates");
            Intrinsics.checkNotNullParameter(orientation, "orientation");
            Intrinsics.checkNotNullParameter(itemHeights, "itemHeights");
            Intrinsics.checkNotNullParameter(nestedScrollMode, "nestedScrollMode");
            Intrinsics.checkNotNullParameter(sectionHeaderTemplates, "sectionHeaderTemplates");
            Intrinsics.checkNotNullParameter(sectionBindingKey, "sectionBindingKey");
            Intrinsics.checkNotNullParameter(stickyHeaderTemplates, "stickyHeaderTemplates");
            return new LazyList(modifier, actions, eventActions, visibility, animation, id2, analytics, dataProvider, nudge, items, itemTemplate, itemTemplates, itemTypeKey, itemTypeExpr, orientation, spacing, contentPadding, parentContext, visibleItems, emptyView, loadingView, useLazy, isPagingEnabled, scrollIndicator, itemHeights, itemHeightEstimate, itemKey, nestedScrollMode, shimmerCount, bindings, pagination, sectionHeaderTemplates, sectionBindingKey, sectionDefault, sectionActivationOffset, stickyHeaderTemplates, inlineData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LazyList)) {
                return false;
            }
            LazyList lazyList = (LazyList) other;
            return Intrinsics.areEqual(this.modifier, lazyList.modifier) && Intrinsics.areEqual(this.actions, lazyList.actions) && Intrinsics.areEqual(this.eventActions, lazyList.eventActions) && Intrinsics.areEqual(this.visibility, lazyList.visibility) && Intrinsics.areEqual(this.animation, lazyList.animation) && Intrinsics.areEqual(this.id, lazyList.id) && Intrinsics.areEqual(this.analytics, lazyList.analytics) && Intrinsics.areEqual(this.dataProvider, lazyList.dataProvider) && Intrinsics.areEqual(this.nudge, lazyList.nudge) && Intrinsics.areEqual(this.items, lazyList.items) && Intrinsics.areEqual(this.itemTemplate, lazyList.itemTemplate) && Intrinsics.areEqual(this.itemTemplates, lazyList.itemTemplates) && Intrinsics.areEqual(this.itemTypeKey, lazyList.itemTypeKey) && Intrinsics.areEqual(this.itemTypeExpr, lazyList.itemTypeExpr) && Intrinsics.areEqual(this.orientation, lazyList.orientation) && Intrinsics.areEqual(this.spacing, lazyList.spacing) && Intrinsics.areEqual(this.contentPadding, lazyList.contentPadding) && Intrinsics.areEqual(this.parentContext, lazyList.parentContext) && Intrinsics.areEqual((Object) this.visibleItems, (Object) lazyList.visibleItems) && Intrinsics.areEqual(this.emptyView, lazyList.emptyView) && Intrinsics.areEqual(this.loadingView, lazyList.loadingView) && this.useLazy == lazyList.useLazy && this.isPagingEnabled == lazyList.isPagingEnabled && Intrinsics.areEqual(this.scrollIndicator, lazyList.scrollIndicator) && Intrinsics.areEqual(this.itemHeights, lazyList.itemHeights) && Intrinsics.areEqual(this.itemHeightEstimate, lazyList.itemHeightEstimate) && Intrinsics.areEqual(this.itemKey, lazyList.itemKey) && Intrinsics.areEqual(this.nestedScrollMode, lazyList.nestedScrollMode) && Intrinsics.areEqual(this.shimmerCount, lazyList.shimmerCount) && Intrinsics.areEqual(this.bindings, lazyList.bindings) && Intrinsics.areEqual(this.pagination, lazyList.pagination) && Intrinsics.areEqual(this.sectionHeaderTemplates, lazyList.sectionHeaderTemplates) && Intrinsics.areEqual(this.sectionBindingKey, lazyList.sectionBindingKey) && Intrinsics.areEqual(this.sectionDefault, lazyList.sectionDefault) && this.sectionActivationOffset == lazyList.sectionActivationOffset && Intrinsics.areEqual(this.stickyHeaderTemplates, lazyList.stickyHeaderTemplates) && Intrinsics.areEqual(this.inlineData, lazyList.inlineData);
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public List<JsonElement> getActions() {
            return this.actions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnimationConfig getAnimation() {
            return this.animation;
        }

        public final Map<String, String> getBindings() {
            return this.bindings;
        }

        public final ContentPaddingValues getContentPadding() {
            return this.contentPadding;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        public final LayoutComponent getEmptyView() {
            return this.emptyView;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public JsonElement getEventActions() {
            return this.eventActions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public String getId() {
            return this.id;
        }

        public final JsonArray getInlineData() {
            return this.inlineData;
        }

        public final Integer getItemHeightEstimate() {
            return this.itemHeightEstimate;
        }

        public final Map<String, Integer> getItemHeights() {
            return this.itemHeights;
        }

        public final String getItemKey() {
            return this.itemKey;
        }

        public final LayoutComponent getItemTemplate() {
            return this.itemTemplate;
        }

        public final Map<String, LayoutComponent> getItemTemplates() {
            return this.itemTemplates;
        }

        public final String getItemTypeExpr() {
            return this.itemTypeExpr;
        }

        public final String getItemTypeKey() {
            return this.itemTypeKey;
        }

        public final String getItems() {
            return this.items;
        }

        public final LayoutComponent getLoadingView() {
            return this.loadingView;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public ComponentModifier getModifier() {
            return this.modifier;
        }

        public final String getNestedScrollMode() {
            return this.nestedScrollMode;
        }

        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final String getOrientation() {
            return this.orientation;
        }

        public final PaginationConfig getPagination() {
            return this.pagination;
        }

        public final ParentContextValues getParentContext() {
            return this.parentContext;
        }

        public final LazyListScrollIndicator getScrollIndicator() {
            return this.scrollIndicator;
        }

        public final int getSectionActivationOffset() {
            return this.sectionActivationOffset;
        }

        public final String getSectionBindingKey() {
            return this.sectionBindingKey;
        }

        public final JsonObject getSectionDefault() {
            return this.sectionDefault;
        }

        public final List<String> getSectionHeaderTemplates() {
            return this.sectionHeaderTemplates;
        }

        public final Integer getShimmerCount() {
            return this.shimmerCount;
        }

        public final Integer getSpacing() {
            return this.spacing;
        }

        public final List<String> getStickyHeaderTemplates() {
            return this.stickyHeaderTemplates;
        }

        public final boolean getUseLazy() {
            return this.useLazy;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public VisibilityConfig getVisibility() {
            return this.visibility;
        }

        public final Float getVisibleItems() {
            return this.visibleItems;
        }

        public int hashCode() {
            ComponentModifier componentModifier = this.modifier;
            int iHashCode = (componentModifier == null ? 0 : componentModifier.hashCode()) * 31;
            List<JsonElement> list = this.actions;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            JsonElement jsonElement = this.eventActions;
            int iHashCode3 = (iHashCode2 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
            VisibilityConfig visibilityConfig = this.visibility;
            int iHashCode4 = (iHashCode3 + (visibilityConfig == null ? 0 : visibilityConfig.hashCode())) * 31;
            AnimationConfig animationConfig = this.animation;
            int iHashCode5 = (iHashCode4 + (animationConfig == null ? 0 : animationConfig.hashCode())) * 31;
            String str = this.id;
            int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
            AnalyticsConfig analyticsConfig = this.analytics;
            int iHashCode7 = (iHashCode6 + (analyticsConfig == null ? 0 : analyticsConfig.hashCode())) * 31;
            DataProviderConfig dataProviderConfig = this.dataProvider;
            int iHashCode8 = (iHashCode7 + (dataProviderConfig == null ? 0 : dataProviderConfig.hashCode())) * 31;
            NudgeConfig nudgeConfig = this.nudge;
            int iHashCode9 = (((iHashCode8 + (nudgeConfig == null ? 0 : nudgeConfig.hashCode())) * 31) + this.items.hashCode()) * 31;
            LayoutComponent layoutComponent = this.itemTemplate;
            int iHashCode10 = (((iHashCode9 + (layoutComponent == null ? 0 : layoutComponent.hashCode())) * 31) + this.itemTemplates.hashCode()) * 31;
            String str2 = this.itemTypeKey;
            int iHashCode11 = (iHashCode10 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.itemTypeExpr;
            int iHashCode12 = (((iHashCode11 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.orientation.hashCode()) * 31;
            Integer num = this.spacing;
            int iHashCode13 = (iHashCode12 + (num == null ? 0 : num.hashCode())) * 31;
            ContentPaddingValues contentPaddingValues = this.contentPadding;
            int iHashCode14 = (iHashCode13 + (contentPaddingValues == null ? 0 : contentPaddingValues.hashCode())) * 31;
            ParentContextValues parentContextValues = this.parentContext;
            int iHashCode15 = (iHashCode14 + (parentContextValues == null ? 0 : parentContextValues.hashCode())) * 31;
            Float f10 = this.visibleItems;
            int iHashCode16 = (iHashCode15 + (f10 == null ? 0 : f10.hashCode())) * 31;
            LayoutComponent layoutComponent2 = this.emptyView;
            int iHashCode17 = (iHashCode16 + (layoutComponent2 == null ? 0 : layoutComponent2.hashCode())) * 31;
            LayoutComponent layoutComponent3 = this.loadingView;
            int iHashCode18 = (((((iHashCode17 + (layoutComponent3 == null ? 0 : layoutComponent3.hashCode())) * 31) + Boolean.hashCode(this.useLazy)) * 31) + Boolean.hashCode(this.isPagingEnabled)) * 31;
            LazyListScrollIndicator lazyListScrollIndicator = this.scrollIndicator;
            int iHashCode19 = (((iHashCode18 + (lazyListScrollIndicator == null ? 0 : lazyListScrollIndicator.hashCode())) * 31) + this.itemHeights.hashCode()) * 31;
            Integer num2 = this.itemHeightEstimate;
            int iHashCode20 = (iHashCode19 + (num2 == null ? 0 : num2.hashCode())) * 31;
            String str4 = this.itemKey;
            int iHashCode21 = (((iHashCode20 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.nestedScrollMode.hashCode()) * 31;
            Integer num3 = this.shimmerCount;
            int iHashCode22 = (iHashCode21 + (num3 == null ? 0 : num3.hashCode())) * 31;
            Map<String, String> map = this.bindings;
            int iHashCode23 = (iHashCode22 + (map == null ? 0 : map.hashCode())) * 31;
            PaginationConfig paginationConfig = this.pagination;
            int iHashCode24 = (((((iHashCode23 + (paginationConfig == null ? 0 : paginationConfig.hashCode())) * 31) + this.sectionHeaderTemplates.hashCode()) * 31) + this.sectionBindingKey.hashCode()) * 31;
            JsonObject jsonObject = this.sectionDefault;
            int iHashCode25 = (((((iHashCode24 + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31) + Integer.hashCode(this.sectionActivationOffset)) * 31) + this.stickyHeaderTemplates.hashCode()) * 31;
            JsonArray jsonArray = this.inlineData;
            return iHashCode25 + (jsonArray != null ? jsonArray.hashCode() : 0);
        }

        public final boolean isPagingEnabled() {
            return this.isPagingEnabled;
        }

        public /* synthetic */ LazyList(ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, String str2, LayoutComponent layoutComponent, Map map, String str3, String str4, String str5, Integer num, ContentPaddingValues contentPaddingValues, ParentContextValues parentContextValues, Float f10, LayoutComponent layoutComponent2, LayoutComponent layoutComponent3, boolean z10, boolean z11, LazyListScrollIndicator lazyListScrollIndicator, Map map2, Integer num2, String str6, String str7, Integer num3, Map map3, PaginationConfig paginationConfig, List list2, String str8, JsonObject jsonObject, int i10, List list3, JsonArray jsonArray, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : componentModifier, (i11 & 2) != 0 ? null : list, (i11 & 4) != 0 ? null : jsonElement, (i11 & 8) != 0 ? null : visibilityConfig, (i11 & 16) != 0 ? null : animationConfig, (i11 & 32) != 0 ? null : str, (i11 & 64) != 0 ? null : analyticsConfig, (i11 & 128) != 0 ? null : dataProviderConfig, (i11 & 256) != 0 ? null : nudgeConfig, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? "" : str2, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : layoutComponent, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? MapsKt.emptyMap() : map, (i11 & 4096) != 0 ? null : str3, (i11 & 8192) != 0 ? null : str4, (i11 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? "vertical" : str5, (i11 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : num, (i11 & 65536) != 0 ? null : contentPaddingValues, (i11 & 131072) != 0 ? null : parentContextValues, (i11 & 262144) != 0 ? null : f10, (i11 & 524288) != 0 ? null : layoutComponent2, (i11 & 1048576) != 0 ? null : layoutComponent3, (i11 & 2097152) != 0 ? true : z10, (i11 & 4194304) != 0 ? false : z11, (i11 & 8388608) != 0 ? null : lazyListScrollIndicator, (i11 & 16777216) != 0 ? MapsKt.emptyMap() : map2, (i11 & 33554432) != 0 ? null : num2, (i11 & 67108864) != 0 ? null : str6, (i11 & 134217728) != 0 ? "auto" : str7, (i11 & 268435456) != 0 ? null : num3, (i11 & 536870912) != 0 ? null : map3, (i11 & 1073741824) != 0 ? null : paginationConfig, (i11 & Integer.MIN_VALUE) != 0 ? CollectionsKt.emptyList() : list2, (i12 & 1) != 0 ? "section" : str8, (i12 & 2) != 0 ? null : jsonObject, (i12 & 4) == 0 ? i10 : 0, (i12 & 8) != 0 ? CollectionsKt.emptyList() : list3, (i12 & 16) != 0 ? null : jsonArray);
        }

        public String toString() {
            return "LazyList(modifier=" + this.modifier + ", actions=" + this.actions + ", eventActions=" + this.eventActions + ", visibility=" + this.visibility + ", animation=" + this.animation + ", id=" + this.id + ", analytics=" + this.analytics + ", dataProvider=" + this.dataProvider + ", nudge=" + this.nudge + fsCaRAQgJwKsm.brilNB + this.items + ", itemTemplate=" + this.itemTemplate + ", itemTemplates=" + this.itemTemplates + ", itemTypeKey=" + this.itemTypeKey + ", itemTypeExpr=" + this.itemTypeExpr + ", orientation=" + this.orientation + ", spacing=" + this.spacing + ", contentPadding=" + this.contentPadding + ", parentContext=" + this.parentContext + ", visibleItems=" + this.visibleItems + ", emptyView=" + this.emptyView + ", loadingView=" + this.loadingView + ", useLazy=" + this.useLazy + ", isPagingEnabled=" + this.isPagingEnabled + ", scrollIndicator=" + this.scrollIndicator + ", itemHeights=" + this.itemHeights + ", itemHeightEstimate=" + this.itemHeightEstimate + ", itemKey=" + this.itemKey + ", nestedScrollMode=" + this.nestedScrollMode + ", shimmerCount=" + this.shimmerCount + ", bindings=" + this.bindings + ", pagination=" + this.pagination + ", sectionHeaderTemplates=" + this.sectionHeaderTemplates + ", sectionBindingKey=" + this.sectionBindingKey + ", sectionDefault=" + this.sectionDefault + ", sectionActivationOffset=" + this.sectionActivationOffset + ", stickyHeaderTemplates=" + this.stickyHeaderTemplates + ", inlineData=" + this.inlineData + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LazyList(ComponentModifier componentModifier, List<? extends JsonElement> list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, String items, LayoutComponent layoutComponent, Map<String, ? extends LayoutComponent> itemTemplates, String str2, String str3, String orientation, Integer num, ContentPaddingValues contentPaddingValues, ParentContextValues parentContextValues, Float f10, LayoutComponent layoutComponent2, LayoutComponent layoutComponent3, boolean z10, boolean z11, LazyListScrollIndicator lazyListScrollIndicator, Map<String, Integer> itemHeights, Integer num2, String str4, String nestedScrollMode, Integer num3, Map<String, String> map, PaginationConfig paginationConfig, List<String> sectionHeaderTemplates, String sectionBindingKey, JsonObject jsonObject, int i10, List<String> stickyHeaderTemplates, JsonArray jsonArray) {
            super(null);
            Intrinsics.checkNotNullParameter(items, "items");
            Intrinsics.checkNotNullParameter(itemTemplates, "itemTemplates");
            Intrinsics.checkNotNullParameter(orientation, "orientation");
            Intrinsics.checkNotNullParameter(itemHeights, "itemHeights");
            Intrinsics.checkNotNullParameter(nestedScrollMode, "nestedScrollMode");
            Intrinsics.checkNotNullParameter(sectionHeaderTemplates, "sectionHeaderTemplates");
            Intrinsics.checkNotNullParameter(sectionBindingKey, "sectionBindingKey");
            Intrinsics.checkNotNullParameter(stickyHeaderTemplates, "stickyHeaderTemplates");
            this.modifier = componentModifier;
            this.actions = list;
            this.eventActions = jsonElement;
            this.visibility = visibilityConfig;
            this.animation = animationConfig;
            this.id = str;
            this.analytics = analyticsConfig;
            this.dataProvider = dataProviderConfig;
            this.nudge = nudgeConfig;
            this.items = items;
            this.itemTemplate = layoutComponent;
            this.itemTemplates = itemTemplates;
            this.itemTypeKey = str2;
            this.itemTypeExpr = str3;
            this.orientation = orientation;
            this.spacing = num;
            this.contentPadding = contentPaddingValues;
            this.parentContext = parentContextValues;
            this.visibleItems = f10;
            this.emptyView = layoutComponent2;
            this.loadingView = layoutComponent3;
            this.useLazy = z10;
            this.isPagingEnabled = z11;
            this.scrollIndicator = lazyListScrollIndicator;
            this.itemHeights = itemHeights;
            this.itemHeightEstimate = num2;
            this.itemKey = str4;
            this.nestedScrollMode = nestedScrollMode;
            this.shimmerCount = num3;
            this.bindings = map;
            this.pagination = paginationConfig;
            this.sectionHeaderTemplates = sectionHeaderTemplates;
            this.sectionBindingKey = sectionBindingKey;
            this.sectionDefault = jsonObject;
            this.sectionActivationOffset = i10;
            this.stickyHeaderTemplates = stickyHeaderTemplates;
            this.inlineData = jsonArray;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b2\b\u0087\b\u0018\u00002\u00020\u0001Bµ\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u00106\u001a\u00020\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u00109\u001a\u00020\tHÆ\u0003J\t\u0010:\u001a\u00020\u000bHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0010\u0010=\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010*J\u0010\u0010>\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010*J\u0010\u0010?\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010*J\u0010\u0010@\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010*J\u0010\u0010A\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0002\u00100J\u0010\u0010B\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010*J\u0010\u0010C\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010*J\u000b\u0010D\u001a\u0004\u0018\u00010\u0019HÆ\u0003J¼\u0001\u0010E\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÆ\u0001¢\u0006\u0002\u0010FJ\u0013\u0010G\u001a\u00020\u00032\b\u0010H\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010I\u001a\u00020\u0010HÖ\u0001J\t\u0010J\u001a\u00020\rHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u0010+\u001a\u0004\b)\u0010*R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u0010+\u001a\u0004\b,\u0010*R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u0010+\u001a\u0004\b-\u0010*R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u0010+\u001a\u0004\b.\u0010*R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\n\n\u0002\u00101\u001a\u0004\b/\u00100R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u0010+\u001a\u0004\b2\u0010*R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u0010+\u001a\u0004\b3\u0010*R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b4\u00105¨\u0006K"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyListScrollIndicator;", "", p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "", "visibility", "Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", p497q7.SFMiYa.INSURANCE_VARIENT, "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyListScrollIndicatorVariant;", AdRevenueScheme.PLACEMENT, "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyListScrollIndicatorPlacement;", "alignment", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyListScrollIndicatorAlignment;", "activeColor", "", "inactiveColor", "dotSize", "", "spacing", "trackHeight", "trackWidth", "trackWidthFraction", "", "thumbWidth", "thumbHeight", "content", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "<init>", "(ZLcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyListScrollIndicatorVariant;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyListScrollIndicatorPlacement;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyListScrollIndicatorAlignment;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;)V", "getEnabled", "()Z", "getVisibility", "()Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "getVariant", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyListScrollIndicatorVariant;", "getPlacement", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyListScrollIndicatorPlacement;", "getAlignment", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyListScrollIndicatorAlignment;", "getActiveColor", "()Ljava/lang/String;", "getInactiveColor", "getDotSize", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSpacing", "getTrackHeight", "getTrackWidth", "getTrackWidthFraction", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getThumbWidth", "getThumbHeight", "getContent", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "(ZLcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyListScrollIndicatorVariant;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyListScrollIndicatorPlacement;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyListScrollIndicatorAlignment;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyListScrollIndicator;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class LazyListScrollIndicator {
        public static final int $stable = 0;
        private final String activeColor;
        private final LazyListScrollIndicatorAlignment alignment;
        private final LayoutComponent content;
        private final Integer dotSize;
        private final boolean enabled;
        private final String inactiveColor;
        private final LazyListScrollIndicatorPlacement placement;
        private final Integer spacing;
        private final Integer thumbHeight;
        private final Integer thumbWidth;
        private final Integer trackHeight;
        private final Integer trackWidth;
        private final Float trackWidthFraction;
        private final LazyListScrollIndicatorVariant variant;
        private final VisibilityConfig visibility;

        public LazyListScrollIndicator() {
            this(false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final Integer getTrackHeight() {
            return this.trackHeight;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final Integer getTrackWidth() {
            return this.trackWidth;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final Float getTrackWidthFraction() {
            return this.trackWidthFraction;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final Integer getThumbWidth() {
            return this.thumbWidth;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final Integer getThumbHeight() {
            return this.thumbHeight;
        }

        /* JADX INFO: renamed from: component15, reason: from getter */
        public final LayoutComponent getContent() {
            return this.content;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final VisibilityConfig getVisibility() {
            return this.visibility;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final LazyListScrollIndicatorVariant getVariant() {
            return this.variant;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final LazyListScrollIndicatorPlacement getPlacement() {
            return this.placement;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final LazyListScrollIndicatorAlignment getAlignment() {
            return this.alignment;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getActiveColor() {
            return this.activeColor;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getInactiveColor() {
            return this.inactiveColor;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final Integer getDotSize() {
            return this.dotSize;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final Integer getSpacing() {
            return this.spacing;
        }

        public final LazyListScrollIndicator copy(boolean enabled, VisibilityConfig visibility, LazyListScrollIndicatorVariant variant, LazyListScrollIndicatorPlacement placement, LazyListScrollIndicatorAlignment alignment, String activeColor, String inactiveColor, Integer dotSize, Integer spacing, Integer trackHeight, Integer trackWidth, Float trackWidthFraction, Integer thumbWidth, Integer thumbHeight, LayoutComponent content) {
            Intrinsics.checkNotNullParameter(placement, "placement");
            Intrinsics.checkNotNullParameter(alignment, "alignment");
            return new LazyListScrollIndicator(enabled, visibility, variant, placement, alignment, activeColor, inactiveColor, dotSize, spacing, trackHeight, trackWidth, trackWidthFraction, thumbWidth, thumbHeight, content);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LazyListScrollIndicator)) {
                return false;
            }
            LazyListScrollIndicator lazyListScrollIndicator = (LazyListScrollIndicator) other;
            return this.enabled == lazyListScrollIndicator.enabled && Intrinsics.areEqual(this.visibility, lazyListScrollIndicator.visibility) && this.variant == lazyListScrollIndicator.variant && this.placement == lazyListScrollIndicator.placement && this.alignment == lazyListScrollIndicator.alignment && Intrinsics.areEqual(this.activeColor, lazyListScrollIndicator.activeColor) && Intrinsics.areEqual(this.inactiveColor, lazyListScrollIndicator.inactiveColor) && Intrinsics.areEqual(this.dotSize, lazyListScrollIndicator.dotSize) && Intrinsics.areEqual(this.spacing, lazyListScrollIndicator.spacing) && Intrinsics.areEqual(this.trackHeight, lazyListScrollIndicator.trackHeight) && Intrinsics.areEqual(this.trackWidth, lazyListScrollIndicator.trackWidth) && Intrinsics.areEqual((Object) this.trackWidthFraction, (Object) lazyListScrollIndicator.trackWidthFraction) && Intrinsics.areEqual(this.thumbWidth, lazyListScrollIndicator.thumbWidth) && Intrinsics.areEqual(this.thumbHeight, lazyListScrollIndicator.thumbHeight) && Intrinsics.areEqual(this.content, lazyListScrollIndicator.content);
        }

        public final String getActiveColor() {
            return this.activeColor;
        }

        public final LazyListScrollIndicatorAlignment getAlignment() {
            return this.alignment;
        }

        public final LayoutComponent getContent() {
            return this.content;
        }

        public final Integer getDotSize() {
            return this.dotSize;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final String getInactiveColor() {
            return this.inactiveColor;
        }

        public final LazyListScrollIndicatorPlacement getPlacement() {
            return this.placement;
        }

        public final Integer getSpacing() {
            return this.spacing;
        }

        public final Integer getThumbHeight() {
            return this.thumbHeight;
        }

        public final Integer getThumbWidth() {
            return this.thumbWidth;
        }

        public final Integer getTrackHeight() {
            return this.trackHeight;
        }

        public final Integer getTrackWidth() {
            return this.trackWidth;
        }

        public final Float getTrackWidthFraction() {
            return this.trackWidthFraction;
        }

        public final LazyListScrollIndicatorVariant getVariant() {
            return this.variant;
        }

        public final VisibilityConfig getVisibility() {
            return this.visibility;
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.enabled) * 31;
            VisibilityConfig visibilityConfig = this.visibility;
            int iHashCode2 = (iHashCode + (visibilityConfig == null ? 0 : visibilityConfig.hashCode())) * 31;
            LazyListScrollIndicatorVariant lazyListScrollIndicatorVariant = this.variant;
            int iHashCode3 = (((((iHashCode2 + (lazyListScrollIndicatorVariant == null ? 0 : lazyListScrollIndicatorVariant.hashCode())) * 31) + this.placement.hashCode()) * 31) + this.alignment.hashCode()) * 31;
            String str = this.activeColor;
            int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.inactiveColor;
            int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Integer num = this.dotSize;
            int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.spacing;
            int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
            Integer num3 = this.trackHeight;
            int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
            Integer num4 = this.trackWidth;
            int iHashCode9 = (iHashCode8 + (num4 == null ? 0 : num4.hashCode())) * 31;
            Float f10 = this.trackWidthFraction;
            int iHashCode10 = (iHashCode9 + (f10 == null ? 0 : f10.hashCode())) * 31;
            Integer num5 = this.thumbWidth;
            int iHashCode11 = (iHashCode10 + (num5 == null ? 0 : num5.hashCode())) * 31;
            Integer num6 = this.thumbHeight;
            int iHashCode12 = (iHashCode11 + (num6 == null ? 0 : num6.hashCode())) * 31;
            LayoutComponent layoutComponent = this.content;
            return iHashCode12 + (layoutComponent != null ? layoutComponent.hashCode() : 0);
        }

        public String toString() {
            return "LazyListScrollIndicator(enabled=" + this.enabled + ", visibility=" + this.visibility + ", variant=" + this.variant + ", placement=" + this.placement + ", alignment=" + this.alignment + ", activeColor=" + this.activeColor + ", inactiveColor=" + this.inactiveColor + ", dotSize=" + this.dotSize + ", spacing=" + this.spacing + ", trackHeight=" + this.trackHeight + ", trackWidth=" + this.trackWidth + ", trackWidthFraction=" + this.trackWidthFraction + ", thumbWidth=" + this.thumbWidth + ", thumbHeight=" + this.thumbHeight + ", content=" + this.content + ")";
        }

        public LazyListScrollIndicator(boolean z10, VisibilityConfig visibilityConfig, LazyListScrollIndicatorVariant lazyListScrollIndicatorVariant, LazyListScrollIndicatorPlacement placement, LazyListScrollIndicatorAlignment alignment, String str, String str2, Integer num, Integer num2, Integer num3, Integer num4, Float f10, Integer num5, Integer num6, LayoutComponent layoutComponent) {
            Intrinsics.checkNotNullParameter(placement, "placement");
            Intrinsics.checkNotNullParameter(alignment, "alignment");
            this.enabled = z10;
            this.visibility = visibilityConfig;
            this.variant = lazyListScrollIndicatorVariant;
            this.placement = placement;
            this.alignment = alignment;
            this.activeColor = str;
            this.inactiveColor = str2;
            this.dotSize = num;
            this.spacing = num2;
            this.trackHeight = num3;
            this.trackWidth = num4;
            this.trackWidthFraction = f10;
            this.thumbWidth = num5;
            this.thumbHeight = num6;
            this.content = layoutComponent;
        }

        public /* synthetic */ LazyListScrollIndicator(boolean z10, VisibilityConfig visibilityConfig, LazyListScrollIndicatorVariant lazyListScrollIndicatorVariant, LazyListScrollIndicatorPlacement lazyListScrollIndicatorPlacement, LazyListScrollIndicatorAlignment lazyListScrollIndicatorAlignment, String str, String str2, Integer num, Integer num2, Integer num3, Integer num4, Float f10, Integer num5, Integer num6, LayoutComponent layoutComponent, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? true : z10, (i10 & 2) != 0 ? null : visibilityConfig, (i10 & 4) != 0 ? null : lazyListScrollIndicatorVariant, (i10 & 8) != 0 ? LazyListScrollIndicatorPlacement.Below : lazyListScrollIndicatorPlacement, (i10 & 16) != 0 ? LazyListScrollIndicatorAlignment.Center : lazyListScrollIndicatorAlignment, (i10 & 32) != 0 ? null : str, (i10 & 64) != 0 ? null : str2, (i10 & 128) != 0 ? null : num, (i10 & 256) != 0 ? null : num2, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : num3, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : num4, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : f10, (i10 & 4096) != 0 ? null : num5, (i10 & 8192) != 0 ? null : num6, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : layoutComponent);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyListScrollIndicatorAlignment;", "", "<init>", "(Ljava/lang/String;I)V", "Start", "Center", "End", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum LazyListScrollIndicatorAlignment {
        Start,
        Center,
        End;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<LazyListScrollIndicatorAlignment> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyListScrollIndicatorPlacement;", "", "<init>", "(Ljava/lang/String;I)V", "Below", "OverlayBottom", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum LazyListScrollIndicatorPlacement {
        Below,
        OverlayBottom;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<LazyListScrollIndicatorPlacement> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyListScrollIndicatorVariant;", "", "<init>", "(Ljava/lang/String;I)V", "Dots", "Progress", "Thumb", "Custom", "None", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum LazyListScrollIndicatorVariant {
        Dots,
        Progress,
        Thumb,
        Custom,
        None;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<LazyListScrollIndicatorVariant> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b/\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BÍ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\u0016\b\u0002\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0010\u0010E\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0002\u00104J\u0010\u0010F\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0002\u00104J\u0017\u0010G\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001bHÆ\u0003JÔ\u0001\u0010H\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0016\b\u0002\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001bHÆ\u0001¢\u0006\u0002\u0010IJ\u0013\u0010J\u001a\u00020K2\b\u0010L\u001a\u0004\u0018\u00010MHÖ\u0003J\t\u0010N\u001a\u00020\u0018HÖ\u0001J\t\u0010O\u001a\u00020\rHÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b0\u0010)R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b1\u0010)R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b2\u0010)R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\n\n\u0002\u00105\u001a\u0004\b3\u00104R\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\n\n\u0002\u00105\u001a\u0004\b6\u00104R\u001f\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\b7\u00108¨\u0006P"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LinearProgress;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "modifier", "Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "actions", "", "Lkotlinx/serialization/json/JsonElement;", "eventActions", "visibility", "Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "animation", "Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "id", "", "analytics", "Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "dataProvider", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "nudge", "Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "progress", "color", "trackColor", "strokeWidth", "", "animateMs", "bindings", "", "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/Map;)V", "getModifier", "()Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "getActions", "()Ljava/util/List;", "getEventActions", "()Lkotlinx/serialization/json/JsonElement;", "getVisibility", "()Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "getAnimation", "()Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "getId", "()Ljava/lang/String;", "getAnalytics", "()Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "getDataProvider", "()Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "getNudge", "()Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "getProgress", "getColor", "getTrackColor", "getStrokeWidth", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAnimateMs", "getBindings", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/Map;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LinearProgress;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class LinearProgress extends LayoutComponent {
        public static final int $stable = 0;
        private final List<JsonElement> actions;
        private final AnalyticsConfig analytics;
        private final Integer animateMs;
        private final AnimationConfig animation;
        private final Map<String, String> bindings;
        private final String color;
        private final DataProviderConfig dataProvider;
        private final JsonElement eventActions;
        private final String id;
        private final ComponentModifier modifier;
        private final NudgeConfig nudge;
        private final String progress;
        private final Integer strokeWidth;
        private final String trackColor;
        private final VisibilityConfig visibility;

        public LinearProgress() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ComponentModifier getModifier() {
            return this.modifier;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getProgress() {
            return this.progress;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getColor() {
            return this.color;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getTrackColor() {
            return this.trackColor;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final Integer getStrokeWidth() {
            return this.strokeWidth;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final Integer getAnimateMs() {
            return this.animateMs;
        }

        public final Map<String, String> component15() {
            return this.bindings;
        }

        public final List<JsonElement> component2() {
            return this.actions;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JsonElement getEventActions() {
            return this.eventActions;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final VisibilityConfig getVisibility() {
            return this.visibility;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final AnimationConfig getAnimation() {
            return this.animation;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final LinearProgress copy(ComponentModifier modifier, List<? extends JsonElement> actions, JsonElement eventActions, VisibilityConfig visibility, AnimationConfig animation, String id2, AnalyticsConfig analytics, DataProviderConfig dataProvider, NudgeConfig nudge, String progress, String color, String trackColor, Integer strokeWidth, Integer animateMs, Map<String, String> bindings) {
            return new LinearProgress(modifier, actions, eventActions, visibility, animation, id2, analytics, dataProvider, nudge, progress, color, trackColor, strokeWidth, animateMs, bindings);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LinearProgress)) {
                return false;
            }
            LinearProgress linearProgress = (LinearProgress) other;
            return Intrinsics.areEqual(this.modifier, linearProgress.modifier) && Intrinsics.areEqual(this.actions, linearProgress.actions) && Intrinsics.areEqual(this.eventActions, linearProgress.eventActions) && Intrinsics.areEqual(this.visibility, linearProgress.visibility) && Intrinsics.areEqual(this.animation, linearProgress.animation) && Intrinsics.areEqual(this.id, linearProgress.id) && Intrinsics.areEqual(this.analytics, linearProgress.analytics) && Intrinsics.areEqual(this.dataProvider, linearProgress.dataProvider) && Intrinsics.areEqual(this.nudge, linearProgress.nudge) && Intrinsics.areEqual(this.progress, linearProgress.progress) && Intrinsics.areEqual(this.color, linearProgress.color) && Intrinsics.areEqual(this.trackColor, linearProgress.trackColor) && Intrinsics.areEqual(this.strokeWidth, linearProgress.strokeWidth) && Intrinsics.areEqual(this.animateMs, linearProgress.animateMs) && Intrinsics.areEqual(this.bindings, linearProgress.bindings);
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public List<JsonElement> getActions() {
            return this.actions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        public final Integer getAnimateMs() {
            return this.animateMs;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnimationConfig getAnimation() {
            return this.animation;
        }

        public final Map<String, String> getBindings() {
            return this.bindings;
        }

        public final String getColor() {
            return this.color;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public JsonElement getEventActions() {
            return this.eventActions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public String getId() {
            return this.id;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public ComponentModifier getModifier() {
            return this.modifier;
        }

        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final String getProgress() {
            return this.progress;
        }

        public final Integer getStrokeWidth() {
            return this.strokeWidth;
        }

        public final String getTrackColor() {
            return this.trackColor;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public VisibilityConfig getVisibility() {
            return this.visibility;
        }

        public int hashCode() {
            ComponentModifier componentModifier = this.modifier;
            int iHashCode = (componentModifier == null ? 0 : componentModifier.hashCode()) * 31;
            List<JsonElement> list = this.actions;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            JsonElement jsonElement = this.eventActions;
            int iHashCode3 = (iHashCode2 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
            VisibilityConfig visibilityConfig = this.visibility;
            int iHashCode4 = (iHashCode3 + (visibilityConfig == null ? 0 : visibilityConfig.hashCode())) * 31;
            AnimationConfig animationConfig = this.animation;
            int iHashCode5 = (iHashCode4 + (animationConfig == null ? 0 : animationConfig.hashCode())) * 31;
            String str = this.id;
            int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
            AnalyticsConfig analyticsConfig = this.analytics;
            int iHashCode7 = (iHashCode6 + (analyticsConfig == null ? 0 : analyticsConfig.hashCode())) * 31;
            DataProviderConfig dataProviderConfig = this.dataProvider;
            int iHashCode8 = (iHashCode7 + (dataProviderConfig == null ? 0 : dataProviderConfig.hashCode())) * 31;
            NudgeConfig nudgeConfig = this.nudge;
            int iHashCode9 = (iHashCode8 + (nudgeConfig == null ? 0 : nudgeConfig.hashCode())) * 31;
            String str2 = this.progress;
            int iHashCode10 = (iHashCode9 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.color;
            int iHashCode11 = (iHashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.trackColor;
            int iHashCode12 = (iHashCode11 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Integer num = this.strokeWidth;
            int iHashCode13 = (iHashCode12 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.animateMs;
            int iHashCode14 = (iHashCode13 + (num2 == null ? 0 : num2.hashCode())) * 31;
            Map<String, String> map = this.bindings;
            return iHashCode14 + (map != null ? map.hashCode() : 0);
        }

        public String toString() {
            return "LinearProgress(modifier=" + this.modifier + ", actions=" + this.actions + ", eventActions=" + this.eventActions + ", visibility=" + this.visibility + ", animation=" + this.animation + ", id=" + this.id + ", analytics=" + this.analytics + ", dataProvider=" + this.dataProvider + ", nudge=" + this.nudge + ", progress=" + this.progress + ", color=" + this.color + ", trackColor=" + this.trackColor + ", strokeWidth=" + this.strokeWidth + ", animateMs=" + this.animateMs + ", bindings=" + this.bindings + ")";
        }

        public /* synthetic */ LinearProgress(ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, String str2, String str3, String str4, Integer num, Integer num2, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : componentModifier, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : jsonElement, (i10 & 8) != 0 ? null : visibilityConfig, (i10 & 16) != 0 ? null : animationConfig, (i10 & 32) != 0 ? null : str, (i10 & 64) != 0 ? null : analyticsConfig, (i10 & 128) != 0 ? null : dataProviderConfig, (i10 & 256) != 0 ? null : nudgeConfig, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str2, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str3, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str4, (i10 & 4096) != 0 ? null : num, (i10 & 8192) != 0 ? null : num2, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public LinearProgress(ComponentModifier componentModifier, List<? extends JsonElement> list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, String str2, String str3, String str4, Integer num, Integer num2, Map<String, String> map) {
            super(null);
            this.modifier = componentModifier;
            this.actions = list;
            this.eventActions = jsonElement;
            this.visibility = visibilityConfig;
            this.animation = animationConfig;
            this.id = str;
            this.analytics = analyticsConfig;
            this.dataProvider = dataProviderConfig;
            this.nudge = nudgeConfig;
            this.progress = str2;
            this.color = str3;
            this.trackColor = str4;
            this.strokeWidth = num;
            this.animateMs = num2;
            this.bindings = map;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b2\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BÏ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\r\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0001\u0012\u0016\b\u0002\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\t\u0010E\u001a\u00020\u0013HÆ\u0003J\t\u0010F\u001a\u00020\rHÆ\u0003J\t\u0010G\u001a\u00020\u0016HÆ\u0003J\t\u0010H\u001a\u00020\u0016HÆ\u0003J\t\u0010I\u001a\u00020\u0019HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u0017\u0010L\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001dHÆ\u0003JÑ\u0001\u0010M\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\r2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00012\u0016\b\u0002\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001dHÆ\u0001J\u0013\u0010N\u001a\u00020\u00162\b\u0010O\u001a\u0004\u0018\u00010PHÖ\u0003J\t\u0010Q\u001a\u00020RHÖ\u0001J\t\u0010S\u001a\u00020\rHÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0014\u0010\u0012\u001a\u00020\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0014\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b2\u0010+R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0011\u0010\u0017\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b5\u00104R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b8\u0010+R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u001f\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<¨\u0006T"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Lottie;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "modifier", "Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "actions", "", "Lkotlinx/serialization/json/JsonElement;", "eventActions", "visibility", "Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "animation", "Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "id", "", "analytics", "Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "dataProvider", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "transitions", "Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;", p497q7.SFMiYa.SOURCE_PARAM, SFConstants.AUTO_PLAY, "", SFConstants.LOOP, "speed", "", "fit", "fallback", "bindings", "", "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;Ljava/lang/String;ZZFLjava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;Ljava/util/Map;)V", "getModifier", "()Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "getActions", "()Ljava/util/List;", "getEventActions", "()Lkotlinx/serialization/json/JsonElement;", "getVisibility", "()Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "getAnimation", "()Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "getId", "()Ljava/lang/String;", "getAnalytics", "()Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "getDataProvider", "()Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "getTransitions", "()Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;", "getSrc", "getAutoplay", "()Z", "getLoop", "getSpeed", "()F", "getFit", "getFallback", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getBindings", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Lottie extends LayoutComponent {
        public static final int $stable = 0;
        private final List<JsonElement> actions;
        private final AnalyticsConfig analytics;
        private final AnimationConfig animation;
        private final boolean autoplay;
        private final Map<String, String> bindings;
        private final DataProviderConfig dataProvider;
        private final JsonElement eventActions;
        private final LayoutComponent fallback;
        private final String fit;
        private final String id;
        private final boolean loop;
        private final ComponentModifier modifier;
        private final float speed;
        private final String src;
        private final TransitionList transitions;
        private final VisibilityConfig visibility;

        public Lottie() {
            this(null, null, null, null, null, null, null, null, null, null, false, false, 0.0f, null, null, null, 65535, null);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ComponentModifier getModifier() {
            return this.modifier;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getSrc() {
            return this.src;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final boolean getAutoplay() {
            return this.autoplay;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final boolean getLoop() {
            return this.loop;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final float getSpeed() {
            return this.speed;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getFit() {
            return this.fit;
        }

        /* JADX INFO: renamed from: component15, reason: from getter */
        public final LayoutComponent getFallback() {
            return this.fallback;
        }

        public final Map<String, String> component16() {
            return this.bindings;
        }

        public final List<JsonElement> component2() {
            return this.actions;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JsonElement getEventActions() {
            return this.eventActions;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final VisibilityConfig getVisibility() {
            return this.visibility;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final AnimationConfig getAnimation() {
            return this.animation;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final TransitionList getTransitions() {
            return this.transitions;
        }

        public final Lottie copy(ComponentModifier modifier, List<? extends JsonElement> actions, JsonElement eventActions, VisibilityConfig visibility, AnimationConfig animation, String id2, AnalyticsConfig analytics, DataProviderConfig dataProvider, TransitionList transitions, String src, boolean autoplay, boolean loop, float speed, String fit, LayoutComponent fallback, Map<String, String> bindings) {
            Intrinsics.checkNotNullParameter(transitions, "transitions");
            Intrinsics.checkNotNullParameter(src, "src");
            return new Lottie(modifier, actions, eventActions, visibility, animation, id2, analytics, dataProvider, transitions, src, autoplay, loop, speed, fit, fallback, bindings);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Lottie)) {
                return false;
            }
            Lottie lottie = (Lottie) other;
            return Intrinsics.areEqual(this.modifier, lottie.modifier) && Intrinsics.areEqual(this.actions, lottie.actions) && Intrinsics.areEqual(this.eventActions, lottie.eventActions) && Intrinsics.areEqual(this.visibility, lottie.visibility) && Intrinsics.areEqual(this.animation, lottie.animation) && Intrinsics.areEqual(this.id, lottie.id) && Intrinsics.areEqual(this.analytics, lottie.analytics) && Intrinsics.areEqual(this.dataProvider, lottie.dataProvider) && Intrinsics.areEqual(this.transitions, lottie.transitions) && Intrinsics.areEqual(this.src, lottie.src) && this.autoplay == lottie.autoplay && this.loop == lottie.loop && Float.compare(this.speed, lottie.speed) == 0 && Intrinsics.areEqual(this.fit, lottie.fit) && Intrinsics.areEqual(this.fallback, lottie.fallback) && Intrinsics.areEqual(this.bindings, lottie.bindings);
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public List<JsonElement> getActions() {
            return this.actions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnimationConfig getAnimation() {
            return this.animation;
        }

        public final boolean getAutoplay() {
            return this.autoplay;
        }

        public final Map<String, String> getBindings() {
            return this.bindings;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public JsonElement getEventActions() {
            return this.eventActions;
        }

        public final LayoutComponent getFallback() {
            return this.fallback;
        }

        public final String getFit() {
            return this.fit;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public String getId() {
            return this.id;
        }

        public final boolean getLoop() {
            return this.loop;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public ComponentModifier getModifier() {
            return this.modifier;
        }

        public final float getSpeed() {
            return this.speed;
        }

        public final String getSrc() {
            return this.src;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public TransitionList getTransitions() {
            return this.transitions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public VisibilityConfig getVisibility() {
            return this.visibility;
        }

        public int hashCode() {
            ComponentModifier componentModifier = this.modifier;
            int iHashCode = (componentModifier == null ? 0 : componentModifier.hashCode()) * 31;
            List<JsonElement> list = this.actions;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            JsonElement jsonElement = this.eventActions;
            int iHashCode3 = (iHashCode2 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
            VisibilityConfig visibilityConfig = this.visibility;
            int iHashCode4 = (iHashCode3 + (visibilityConfig == null ? 0 : visibilityConfig.hashCode())) * 31;
            AnimationConfig animationConfig = this.animation;
            int iHashCode5 = (iHashCode4 + (animationConfig == null ? 0 : animationConfig.hashCode())) * 31;
            String str = this.id;
            int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
            AnalyticsConfig analyticsConfig = this.analytics;
            int iHashCode7 = (iHashCode6 + (analyticsConfig == null ? 0 : analyticsConfig.hashCode())) * 31;
            DataProviderConfig dataProviderConfig = this.dataProvider;
            int iHashCode8 = (((((((((((iHashCode7 + (dataProviderConfig == null ? 0 : dataProviderConfig.hashCode())) * 31) + this.transitions.hashCode()) * 31) + this.src.hashCode()) * 31) + Boolean.hashCode(this.autoplay)) * 31) + Boolean.hashCode(this.loop)) * 31) + Float.hashCode(this.speed)) * 31;
            String str2 = this.fit;
            int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
            LayoutComponent layoutComponent = this.fallback;
            int iHashCode10 = (iHashCode9 + (layoutComponent == null ? 0 : layoutComponent.hashCode())) * 31;
            Map<String, String> map = this.bindings;
            return iHashCode10 + (map != null ? map.hashCode() : 0);
        }

        public String toString() {
            return "Lottie(modifier=" + this.modifier + ", actions=" + this.actions + ", eventActions=" + this.eventActions + ", visibility=" + this.visibility + ", animation=" + this.animation + ", id=" + this.id + ", analytics=" + this.analytics + ", dataProvider=" + this.dataProvider + ", transitions=" + this.transitions + ", src=" + this.src + ", autoplay=" + this.autoplay + ", loop=" + this.loop + ", speed=" + this.speed + ", fit=" + this.fit + ", fallback=" + this.fallback + ", bindings=" + this.bindings + ")";
        }

        public /* synthetic */ Lottie(ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, TransitionList transitionList, String str2, boolean z10, boolean z11, float f10, String str3, LayoutComponent layoutComponent, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : componentModifier, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : jsonElement, (i10 & 8) != 0 ? null : visibilityConfig, (i10 & 16) != 0 ? null : animationConfig, (i10 & 32) != 0 ? null : str, (i10 & 64) != 0 ? null : analyticsConfig, (i10 & 128) != 0 ? null : dataProviderConfig, (i10 & 256) != 0 ? TransitionList.INSTANCE.getEMPTY() : transitionList, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? "" : str2, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? true : z10, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) == 0 ? z11 : true, (i10 & 4096) != 0 ? 1.0f : f10, (i10 & 8192) != 0 ? null : str3, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : layoutComponent, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : map);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Lottie(ComponentModifier componentModifier, List<? extends JsonElement> list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, TransitionList transitions, String src, boolean z10, boolean z11, float f10, String str2, LayoutComponent layoutComponent, Map<String, String> map) {
            super(null);
            Intrinsics.checkNotNullParameter(transitions, "transitions");
            Intrinsics.checkNotNullParameter(src, "src");
            this.modifier = componentModifier;
            this.actions = list;
            this.eventActions = jsonElement;
            this.visibility = visibilityConfig;
            this.animation = animationConfig;
            this.id = str;
            this.analytics = analyticsConfig;
            this.dataProvider = dataProviderConfig;
            this.transitions = transitions;
            this.src = src;
            this.autoplay = z10;
            this.loop = z11;
            this.speed = f10;
            this.fit = str2;
            this.fallback = layoutComponent;
            this.bindings = map;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bq\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\t\u0010$\u001a\u00020\u0006HÆ\u0003J\t\u0010%\u001a\u00020\u0006HÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\t\u0010'\u001a\u00020\u0006HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u0010)\u001a\u00020\u0006HÆ\u0003Jx\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010+J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\u0003HÖ\u0001J\t\u00100\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017¨\u00061"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$PaginationConfig;", "", "prefetchDistance", "", CJRConstants.PAGE_SIZE, "method", "", "cursorArg", "pageSizeArg", "itemsField", "nextCursorField", "hasMoreField", "loadingFooter", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "mode", "<init>", "(ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;Ljava/lang/String;)V", "getPrefetchDistance", "()I", "getPageSize", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMethod", "()Ljava/lang/String;", "getCursorArg", "getPageSizeArg", "getItemsField", "getNextCursorField", "getHasMoreField", "getLoadingFooter", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getMode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;Ljava/lang/String;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$PaginationConfig;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PaginationConfig {
        public static final int $stable = 0;
        private final String cursorArg;
        private final String hasMoreField;
        private final String itemsField;
        private final LayoutComponent loadingFooter;
        private final String method;
        private final String mode;
        private final String nextCursorField;
        private final Integer pageSize;
        private final String pageSizeArg;
        private final int prefetchDistance;

        public PaginationConfig() {
            this(0, null, null, null, null, null, null, null, null, null, 1023, null);
        }

        public static /* synthetic */ PaginationConfig copy$default(PaginationConfig paginationConfig, int i10, Integer num, String str, String str2, String str3, String str4, String str5, String str6, LayoutComponent layoutComponent, String str7, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = paginationConfig.prefetchDistance;
            }
            if ((i11 & 2) != 0) {
                num = paginationConfig.pageSize;
            }
            if ((i11 & 4) != 0) {
                str = paginationConfig.method;
            }
            if ((i11 & 8) != 0) {
                str2 = paginationConfig.cursorArg;
            }
            if ((i11 & 16) != 0) {
                str3 = paginationConfig.pageSizeArg;
            }
            if ((i11 & 32) != 0) {
                str4 = paginationConfig.itemsField;
            }
            if ((i11 & 64) != 0) {
                str5 = paginationConfig.nextCursorField;
            }
            if ((i11 & 128) != 0) {
                str6 = paginationConfig.hasMoreField;
            }
            if ((i11 & 256) != 0) {
                layoutComponent = paginationConfig.loadingFooter;
            }
            if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                str7 = paginationConfig.mode;
            }
            LayoutComponent layoutComponent2 = layoutComponent;
            String str8 = str7;
            String str9 = str5;
            String str10 = str6;
            String str11 = str3;
            String str12 = str4;
            return paginationConfig.copy(i10, num, str, str2, str11, str12, str9, str10, layoutComponent2, str8);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getPrefetchDistance() {
            return this.prefetchDistance;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getMode() {
            return this.mode;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getPageSize() {
            return this.pageSize;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getMethod() {
            return this.method;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCursorArg() {
            return this.cursorArg;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getPageSizeArg() {
            return this.pageSizeArg;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getItemsField() {
            return this.itemsField;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getNextCursorField() {
            return this.nextCursorField;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getHasMoreField() {
            return this.hasMoreField;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final LayoutComponent getLoadingFooter() {
            return this.loadingFooter;
        }

        public final PaginationConfig copy(int prefetchDistance, Integer pageSize, String method, String cursorArg, String pageSizeArg, String itemsField, String nextCursorField, String hasMoreField, LayoutComponent loadingFooter, String mode) {
            Intrinsics.checkNotNullParameter(cursorArg, "cursorArg");
            Intrinsics.checkNotNullParameter(pageSizeArg, "pageSizeArg");
            Intrinsics.checkNotNullParameter(itemsField, "itemsField");
            Intrinsics.checkNotNullParameter(nextCursorField, "nextCursorField");
            Intrinsics.checkNotNullParameter(hasMoreField, "hasMoreField");
            Intrinsics.checkNotNullParameter(mode, "mode");
            return new PaginationConfig(prefetchDistance, pageSize, method, cursorArg, pageSizeArg, itemsField, nextCursorField, hasMoreField, loadingFooter, mode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PaginationConfig)) {
                return false;
            }
            PaginationConfig paginationConfig = (PaginationConfig) other;
            return this.prefetchDistance == paginationConfig.prefetchDistance && Intrinsics.areEqual(this.pageSize, paginationConfig.pageSize) && Intrinsics.areEqual(this.method, paginationConfig.method) && Intrinsics.areEqual(this.cursorArg, paginationConfig.cursorArg) && Intrinsics.areEqual(this.pageSizeArg, paginationConfig.pageSizeArg) && Intrinsics.areEqual(this.itemsField, paginationConfig.itemsField) && Intrinsics.areEqual(this.nextCursorField, paginationConfig.nextCursorField) && Intrinsics.areEqual(this.hasMoreField, paginationConfig.hasMoreField) && Intrinsics.areEqual(this.loadingFooter, paginationConfig.loadingFooter) && Intrinsics.areEqual(this.mode, paginationConfig.mode);
        }

        public final String getCursorArg() {
            return this.cursorArg;
        }

        public final String getHasMoreField() {
            return this.hasMoreField;
        }

        public final String getItemsField() {
            return this.itemsField;
        }

        public final LayoutComponent getLoadingFooter() {
            return this.loadingFooter;
        }

        public final String getMethod() {
            return this.method;
        }

        public final String getMode() {
            return this.mode;
        }

        public final String getNextCursorField() {
            return this.nextCursorField;
        }

        public final Integer getPageSize() {
            return this.pageSize;
        }

        public final String getPageSizeArg() {
            return this.pageSizeArg;
        }

        public final int getPrefetchDistance() {
            return this.prefetchDistance;
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.prefetchDistance) * 31;
            Integer num = this.pageSize;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            String str = this.method;
            int iHashCode3 = (((((((((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.cursorArg.hashCode()) * 31) + this.pageSizeArg.hashCode()) * 31) + this.itemsField.hashCode()) * 31) + this.nextCursorField.hashCode()) * 31) + this.hasMoreField.hashCode()) * 31;
            LayoutComponent layoutComponent = this.loadingFooter;
            return ((iHashCode3 + (layoutComponent != null ? layoutComponent.hashCode() : 0)) * 31) + this.mode.hashCode();
        }

        public String toString() {
            return "PaginationConfig(prefetchDistance=" + this.prefetchDistance + ", pageSize=" + this.pageSize + ", method=" + this.method + ", cursorArg=" + this.cursorArg + ", pageSizeArg=" + this.pageSizeArg + ", itemsField=" + this.itemsField + ", nextCursorField=" + this.nextCursorField + ", hasMoreField=" + this.hasMoreField + ", loadingFooter=" + this.loadingFooter + ", mode=" + this.mode + ")";
        }

        public PaginationConfig(int i10, Integer num, String str, String cursorArg, String pageSizeArg, String itemsField, String nextCursorField, String hasMoreField, LayoutComponent layoutComponent, String mode) {
            Intrinsics.checkNotNullParameter(cursorArg, "cursorArg");
            Intrinsics.checkNotNullParameter(pageSizeArg, "pageSizeArg");
            Intrinsics.checkNotNullParameter(itemsField, "itemsField");
            Intrinsics.checkNotNullParameter(nextCursorField, "nextCursorField");
            Intrinsics.checkNotNullParameter(hasMoreField, "hasMoreField");
            Intrinsics.checkNotNullParameter(mode, "mode");
            this.prefetchDistance = i10;
            this.pageSize = num;
            this.method = str;
            this.cursorArg = cursorArg;
            this.pageSizeArg = pageSizeArg;
            this.itemsField = itemsField;
            this.nextCursorField = nextCursorField;
            this.hasMoreField = hasMoreField;
            this.loadingFooter = layoutComponent;
            this.mode = mode;
        }

        public /* synthetic */ PaginationConfig(int i10, Integer num, String str, String str2, String str3, String str4, String str5, String str6, LayoutComponent layoutComponent, String str7, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? 3 : i10, (i11 & 2) != 0 ? null : num, (i11 & 4) != 0 ? null : str, (i11 & 8) != 0 ? "cursor" : str2, (i11 & 16) != 0 ? CJRConstants.PAGE_SIZE : str3, (i11 & 32) != 0 ? "items" : str4, (i11 & 64) != 0 ? "nextCursor" : str5, (i11 & 128) != 0 ? "hasMore" : str6, (i11 & 256) != 0 ? null : layoutComponent, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? "auto" : str7);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u009f\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0012\u001a\u00020\r\u0012\u0006\u0010\u0013\u001a\u00020\r\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\r¢\u0006\u0004\b\u0018\u0010\u0019B\u007f\b\u0017\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0012\u001a\u00020\r\u0012\u0006\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b\u0018\u0010\u001aJ\u0082\u0001\u00101\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\rH\u0007J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00103\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\t\u0010:\u001a\u00020\rHÆ\u0003J\t\u0010;\u001a\u00020\rHÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\t\u0010>\u001a\u00020\rHÆ\u0003J¥\u0001\u00101\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\r2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0017\u001a\u00020\rHÆ\u0001J\u0013\u0010?\u001a\u00020@2\b\u0010A\u001a\u0004\u0018\u00010BHÖ\u0003J\t\u0010C\u001a\u00020DHÖ\u0001J\t\u0010E\u001a\u00020\rHÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0012\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b+\u0010&R\u0011\u0010\u0013\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b,\u0010&R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b/\u0010.R\u0011\u0010\u0017\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b0\u0010&¨\u0006F"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$RefNode;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "modifier", "Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "actions", "", "Lkotlinx/serialization/json/JsonElement;", "eventActions", "visibility", "Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "animation", "Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "id", "", "analytics", "Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "dataProvider", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", ScanNPayPaymentsConstants.KEY_BUNDLE, "node", "props", "Lkotlinx/serialization/json/JsonObject;", "on", "occurrenceId", "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)V", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Ljava/lang/String;Ljava/lang/String;)V", "getModifier", "()Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "getActions", "()Ljava/util/List;", "getEventActions", "()Lkotlinx/serialization/json/JsonElement;", "getVisibility", "()Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "getAnimation", "()Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "getId", "()Ljava/lang/String;", "getAnalytics", "()Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "getDataProvider", "()Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "getBundle", "getNode", "getProps", "()Lkotlinx/serialization/json/JsonObject;", "getOn", "getOccurrenceId", "copy", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RefNode extends LayoutComponent {
        public static final int $stable = 0;
        private final List<JsonElement> actions;
        private final AnalyticsConfig analytics;
        private final AnimationConfig animation;
        private final String bundle;
        private final DataProviderConfig dataProvider;
        private final JsonElement eventActions;
        private final String id;
        private final ComponentModifier modifier;
        private final String node;
        private final String occurrenceId;
        private final JsonObject on;
        private final JsonObject props;
        private final VisibilityConfig visibility;

        public /* synthetic */ RefNode(ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, String str2, String str3, JsonObject jsonObject, JsonObject jsonObject2, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : componentModifier, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : jsonElement, (i10 & 8) != 0 ? null : visibilityConfig, (i10 & 16) != 0 ? null : animationConfig, (i10 & 32) != 0 ? null : str, (i10 & 64) != 0 ? null : analyticsConfig, (i10 & 128) != 0 ? null : dataProviderConfig, str2, str3, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : jsonObject, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : jsonObject2, (i10 & 4096) != 0 ? "" : str4);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RefNode copy$default(RefNode refNode, ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, String str2, String str3, JsonObject jsonObject, JsonObject jsonObject2, String str4, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                componentModifier = refNode.modifier;
            }
            return refNode.copy(componentModifier, (i10 & 2) != 0 ? refNode.actions : list, (i10 & 4) != 0 ? refNode.eventActions : jsonElement, (i10 & 8) != 0 ? refNode.visibility : visibilityConfig, (i10 & 16) != 0 ? refNode.animation : animationConfig, (i10 & 32) != 0 ? refNode.id : str, (i10 & 64) != 0 ? refNode.analytics : analyticsConfig, (i10 & 128) != 0 ? refNode.dataProvider : dataProviderConfig, (i10 & 256) != 0 ? refNode.bundle : str2, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? refNode.node : str3, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? refNode.props : jsonObject, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? refNode.on : jsonObject2, (i10 & 4096) != 0 ? refNode.occurrenceId : str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ComponentModifier getModifier() {
            return this.modifier;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getNode() {
            return this.node;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final JsonObject getProps() {
            return this.props;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final JsonObject getOn() {
            return this.on;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getOccurrenceId() {
            return this.occurrenceId;
        }

        public final List<JsonElement> component2() {
            return this.actions;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JsonElement getEventActions() {
            return this.eventActions;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final VisibilityConfig getVisibility() {
            return this.visibility;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final AnimationConfig getAnimation() {
            return this.animation;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getBundle() {
            return this.bundle;
        }

        public final RefNode copy(ComponentModifier modifier, List<? extends JsonElement> actions, JsonElement eventActions, VisibilityConfig visibility, AnimationConfig animation, String id2, AnalyticsConfig analytics, DataProviderConfig dataProvider, String bundle, String node, JsonObject props, JsonObject on2, String occurrenceId) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(node, "node");
            Intrinsics.checkNotNullParameter(occurrenceId, "occurrenceId");
            return new RefNode(modifier, actions, eventActions, visibility, animation, id2, analytics, dataProvider, bundle, node, props, on2, occurrenceId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RefNode)) {
                return false;
            }
            RefNode refNode = (RefNode) other;
            return Intrinsics.areEqual(this.modifier, refNode.modifier) && Intrinsics.areEqual(this.actions, refNode.actions) && Intrinsics.areEqual(this.eventActions, refNode.eventActions) && Intrinsics.areEqual(this.visibility, refNode.visibility) && Intrinsics.areEqual(this.animation, refNode.animation) && Intrinsics.areEqual(this.id, refNode.id) && Intrinsics.areEqual(this.analytics, refNode.analytics) && Intrinsics.areEqual(this.dataProvider, refNode.dataProvider) && Intrinsics.areEqual(this.bundle, refNode.bundle) && Intrinsics.areEqual(this.node, refNode.node) && Intrinsics.areEqual(this.props, refNode.props) && Intrinsics.areEqual(this.on, refNode.on) && Intrinsics.areEqual(this.occurrenceId, refNode.occurrenceId);
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public List<JsonElement> getActions() {
            return this.actions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnimationConfig getAnimation() {
            return this.animation;
        }

        public final String getBundle() {
            return this.bundle;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public JsonElement getEventActions() {
            return this.eventActions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public String getId() {
            return this.id;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public ComponentModifier getModifier() {
            return this.modifier;
        }

        public final String getNode() {
            return this.node;
        }

        public final String getOccurrenceId() {
            return this.occurrenceId;
        }

        public final JsonObject getOn() {
            return this.on;
        }

        public final JsonObject getProps() {
            return this.props;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public VisibilityConfig getVisibility() {
            return this.visibility;
        }

        public int hashCode() {
            ComponentModifier componentModifier = this.modifier;
            int iHashCode = (componentModifier == null ? 0 : componentModifier.hashCode()) * 31;
            List<JsonElement> list = this.actions;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            JsonElement jsonElement = this.eventActions;
            int iHashCode3 = (iHashCode2 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
            VisibilityConfig visibilityConfig = this.visibility;
            int iHashCode4 = (iHashCode3 + (visibilityConfig == null ? 0 : visibilityConfig.hashCode())) * 31;
            AnimationConfig animationConfig = this.animation;
            int iHashCode5 = (iHashCode4 + (animationConfig == null ? 0 : animationConfig.hashCode())) * 31;
            String str = this.id;
            int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
            AnalyticsConfig analyticsConfig = this.analytics;
            int iHashCode7 = (iHashCode6 + (analyticsConfig == null ? 0 : analyticsConfig.hashCode())) * 31;
            DataProviderConfig dataProviderConfig = this.dataProvider;
            int iHashCode8 = (((((iHashCode7 + (dataProviderConfig == null ? 0 : dataProviderConfig.hashCode())) * 31) + this.bundle.hashCode()) * 31) + this.node.hashCode()) * 31;
            JsonObject jsonObject = this.props;
            int iHashCode9 = (iHashCode8 + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
            JsonObject jsonObject2 = this.on;
            return ((iHashCode9 + (jsonObject2 != null ? jsonObject2.hashCode() : 0)) * 31) + this.occurrenceId.hashCode();
        }

        public String toString() {
            return "RefNode(modifier=" + this.modifier + ", actions=" + this.actions + ", eventActions=" + this.eventActions + ", visibility=" + this.visibility + ", animation=" + this.animation + ", id=" + this.id + ", analytics=" + this.analytics + ", dataProvider=" + this.dataProvider + ", bundle=" + this.bundle + ", node=" + this.node + ", props=" + this.props + ", on=" + this.on + ", occurrenceId=" + this.occurrenceId + ")";
        }

        public static /* synthetic */ RefNode copy$default(RefNode refNode, ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, String str2, String str3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                componentModifier = refNode.getModifier();
            }
            if ((i10 & 2) != 0) {
                list = refNode.getActions();
            }
            if ((i10 & 4) != 0) {
                jsonElement = refNode.getEventActions();
            }
            if ((i10 & 8) != 0) {
                visibilityConfig = refNode.getVisibility();
            }
            if ((i10 & 16) != 0) {
                animationConfig = refNode.getAnimation();
            }
            if ((i10 & 32) != 0) {
                str = refNode.getId();
            }
            if ((i10 & 64) != 0) {
                analyticsConfig = refNode.getAnalytics();
            }
            if ((i10 & 128) != 0) {
                dataProviderConfig = refNode.getDataProvider();
            }
            if ((i10 & 256) != 0) {
                str2 = refNode.bundle;
            }
            if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                str3 = refNode.node;
            }
            String str4 = str2;
            String str5 = str3;
            AnalyticsConfig analyticsConfig2 = analyticsConfig;
            DataProviderConfig dataProviderConfig2 = dataProviderConfig;
            AnimationConfig animationConfig2 = animationConfig;
            String str6 = str;
            return refNode.copy(componentModifier, list, jsonElement, visibilityConfig, animationConfig2, str6, analyticsConfig2, dataProviderConfig2, str4, str5);
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility only")
        public final /* synthetic */ RefNode copy(ComponentModifier modifier, List actions, JsonElement eventActions, VisibilityConfig visibility, AnimationConfig animation, String id2, AnalyticsConfig analytics, DataProviderConfig dataProvider, String bundle, String node) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(node, "node");
            return copy$default(this, modifier, actions, eventActions, visibility, animation, id2, analytics, dataProvider, bundle, node, null, null, null, 7168, null);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RefNode(ComponentModifier componentModifier, List<? extends JsonElement> list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, String bundle, String node, JsonObject jsonObject, JsonObject jsonObject2, String occurrenceId) {
            super(null);
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(node, "node");
            Intrinsics.checkNotNullParameter(occurrenceId, "occurrenceId");
            this.modifier = componentModifier;
            this.actions = list;
            this.eventActions = jsonElement;
            this.visibility = visibilityConfig;
            this.animation = animationConfig;
            this.id = str;
            this.analytics = analyticsConfig;
            this.dataProvider = dataProviderConfig;
            this.bundle = bundle;
            this.node = node;
            this.props = jsonObject;
            this.on = jsonObject2;
            this.occurrenceId = occurrenceId;
        }

        public /* synthetic */ RefNode(ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : componentModifier, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : jsonElement, (i10 & 8) != 0 ? null : visibilityConfig, (i10 & 16) != 0 ? null : animationConfig, (i10 & 32) != 0 ? null : str, (i10 & 64) != 0 ? null : analyticsConfig, (i10 & 128) != 0 ? null : dataProviderConfig, str2, str3);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility only")
        public /* synthetic */ RefNode(ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, String bundle, String node) {
            this(componentModifier, list, jsonElement, visibilityConfig, animationConfig, str, analyticsConfig, dataProviderConfig, bundle, node, null, null, "");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(node, "node");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010$\n\u0002\b@\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B¯\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0005\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0006\u0012\u0016\b\u0002\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010%¢\u0006\u0004\b&\u0010'J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010M\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\t\u0010T\u001a\u00020\u0013HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000f\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00170\u0005HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0010\u0010X\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0002\u0010?J\u000b\u0010Y\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0010\u0010]\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0002\u0010?J\u000b\u0010^\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0017\u0010b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010%HÆ\u0003J¶\u0002\u0010c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00052\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00062\u0016\b\u0002\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010%HÆ\u0001¢\u0006\u0002\u0010dJ\u0013\u0010e\u001a\u00020f2\b\u0010g\u001a\u0004\u0018\u00010hHÖ\u0003J\t\u0010i\u001a\u00020\u001aHÖ\u0001J\t\u0010j\u001a\u00020\rHÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0014\u0010\u0012\u001a\u00020\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0005¢\u0006\b\n\u0000\u001a\u0004\b<\u0010+R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b=\u00103R\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\n\n\u0002\u0010@\u001a\u0004\b>\u0010?R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bA\u00103R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bB\u00103R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bC\u00103R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bD\u00103R\u0015\u0010\u001f\u001a\u0004\u0018\u00010\u001a¢\u0006\n\n\u0002\u0010@\u001a\u0004\bE\u0010?R\u0013\u0010 \u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bF\u00103R\u0013\u0010!\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bG\u00103R\u0013\u0010\"\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bH\u00103R\u0013\u0010#\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\bI\u0010-R\u001f\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010%¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010K¨\u0006k"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$RichText;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "modifier", "Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "actions", "", "Lkotlinx/serialization/json/JsonElement;", "eventActions", "visibility", "Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "animation", "Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "id", "", "analytics", "Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "dataProvider", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "transitions", "Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;", "nudge", "Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "spans", "Lcom/paytm/sprint/sdk/sdui/engine/RichTextSpan;", "textAlign", "maxLines", "", "overflow", "content", "markup", "baseColor", "baseFontSize", "baseFontWeight", "linkColor", "linkFontWeight", "spanActions", "bindings", "", "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonElement;Ljava/util/Map;)V", "getModifier", "()Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "getActions", "()Ljava/util/List;", "getEventActions", "()Lkotlinx/serialization/json/JsonElement;", "getVisibility", "()Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "getAnimation", "()Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "getId", "()Ljava/lang/String;", "getAnalytics", "()Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "getDataProvider", "()Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "getTransitions", "()Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;", "getNudge", "()Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "getSpans", "getTextAlign", "getMaxLines", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getOverflow", "getContent", "getMarkup", "getBaseColor", "getBaseFontSize", "getBaseFontWeight", "getLinkColor", "getLinkFontWeight", "getSpanActions", "getBindings", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "copy", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonElement;Ljava/util/Map;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$RichText;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RichText extends LayoutComponent {
        public static final int $stable = 0;
        private final List<JsonElement> actions;
        private final AnalyticsConfig analytics;
        private final AnimationConfig animation;
        private final String baseColor;
        private final Integer baseFontSize;
        private final String baseFontWeight;
        private final Map<String, String> bindings;
        private final String content;
        private final DataProviderConfig dataProvider;
        private final JsonElement eventActions;
        private final String id;
        private final String linkColor;
        private final String linkFontWeight;
        private final String markup;
        private final Integer maxLines;
        private final ComponentModifier modifier;
        private final NudgeConfig nudge;
        private final String overflow;
        private final JsonElement spanActions;
        private final List<RichTextSpan> spans;
        private final String textAlign;
        private final TransitionList transitions;
        private final VisibilityConfig visibility;

        public RichText() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 8388607, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RichText copy$default(RichText richText, ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, TransitionList transitionList, NudgeConfig nudgeConfig, List list2, String str2, Integer num, String str3, String str4, String str5, String str6, Integer num2, String str7, String str8, String str9, JsonElement jsonElement2, Map map, int i10, Object obj) {
            Map map2;
            JsonElement jsonElement3;
            ComponentModifier componentModifier2 = (i10 & 1) != 0 ? richText.modifier : componentModifier;
            List list3 = (i10 & 2) != 0 ? richText.actions : list;
            JsonElement jsonElement4 = (i10 & 4) != 0 ? richText.eventActions : jsonElement;
            VisibilityConfig visibilityConfig2 = (i10 & 8) != 0 ? richText.visibility : visibilityConfig;
            AnimationConfig animationConfig2 = (i10 & 16) != 0 ? richText.animation : animationConfig;
            String str10 = (i10 & 32) != 0 ? richText.id : str;
            AnalyticsConfig analyticsConfig2 = (i10 & 64) != 0 ? richText.analytics : analyticsConfig;
            DataProviderConfig dataProviderConfig2 = (i10 & 128) != 0 ? richText.dataProvider : dataProviderConfig;
            TransitionList transitionList2 = (i10 & 256) != 0 ? richText.transitions : transitionList;
            NudgeConfig nudgeConfig2 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? richText.nudge : nudgeConfig;
            List list4 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? richText.spans : list2;
            String str11 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? richText.textAlign : str2;
            Integer num3 = (i10 & 4096) != 0 ? richText.maxLines : num;
            String str12 = (i10 & 8192) != 0 ? richText.overflow : str3;
            ComponentModifier componentModifier3 = componentModifier2;
            String str13 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? richText.content : str4;
            String str14 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? richText.markup : str5;
            String str15 = (i10 & 65536) != 0 ? richText.baseColor : str6;
            Integer num4 = (i10 & 131072) != 0 ? richText.baseFontSize : num2;
            String str16 = (i10 & 262144) != 0 ? richText.baseFontWeight : str7;
            String str17 = (i10 & 524288) != 0 ? richText.linkColor : str8;
            String str18 = (i10 & 1048576) != 0 ? richText.linkFontWeight : str9;
            JsonElement jsonElement5 = (i10 & 2097152) != 0 ? richText.spanActions : jsonElement2;
            if ((i10 & 4194304) != 0) {
                jsonElement3 = jsonElement5;
                map2 = richText.bindings;
            } else {
                map2 = map;
                jsonElement3 = jsonElement5;
            }
            return richText.copy(componentModifier3, list3, jsonElement4, visibilityConfig2, animationConfig2, str10, analyticsConfig2, dataProviderConfig2, transitionList2, nudgeConfig2, list4, str11, num3, str12, str13, str14, str15, num4, str16, str17, str18, jsonElement3, map2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ComponentModifier getModifier() {
            return this.modifier;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final List<RichTextSpan> component11() {
            return this.spans;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getTextAlign() {
            return this.textAlign;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final Integer getMaxLines() {
            return this.maxLines;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getOverflow() {
            return this.overflow;
        }

        /* JADX INFO: renamed from: component15, reason: from getter */
        public final String getContent() {
            return this.content;
        }

        /* JADX INFO: renamed from: component16, reason: from getter */
        public final String getMarkup() {
            return this.markup;
        }

        /* JADX INFO: renamed from: component17, reason: from getter */
        public final String getBaseColor() {
            return this.baseColor;
        }

        /* JADX INFO: renamed from: component18, reason: from getter */
        public final Integer getBaseFontSize() {
            return this.baseFontSize;
        }

        /* JADX INFO: renamed from: component19, reason: from getter */
        public final String getBaseFontWeight() {
            return this.baseFontWeight;
        }

        public final List<JsonElement> component2() {
            return this.actions;
        }

        /* JADX INFO: renamed from: component20, reason: from getter */
        public final String getLinkColor() {
            return this.linkColor;
        }

        /* JADX INFO: renamed from: component21, reason: from getter */
        public final String getLinkFontWeight() {
            return this.linkFontWeight;
        }

        /* JADX INFO: renamed from: component22, reason: from getter */
        public final JsonElement getSpanActions() {
            return this.spanActions;
        }

        public final Map<String, String> component23() {
            return this.bindings;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JsonElement getEventActions() {
            return this.eventActions;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final VisibilityConfig getVisibility() {
            return this.visibility;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final AnimationConfig getAnimation() {
            return this.animation;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final TransitionList getTransitions() {
            return this.transitions;
        }

        public final RichText copy(ComponentModifier modifier, List<? extends JsonElement> actions, JsonElement eventActions, VisibilityConfig visibility, AnimationConfig animation, String id2, AnalyticsConfig analytics, DataProviderConfig dataProvider, TransitionList transitions, NudgeConfig nudge, List<RichTextSpan> spans, String textAlign, Integer maxLines, String overflow, String content, String markup, String baseColor, Integer baseFontSize, String baseFontWeight, String linkColor, String linkFontWeight, JsonElement spanActions, Map<String, String> bindings) {
            Intrinsics.checkNotNullParameter(transitions, "transitions");
            Intrinsics.checkNotNullParameter(spans, "spans");
            return new RichText(modifier, actions, eventActions, visibility, animation, id2, analytics, dataProvider, transitions, nudge, spans, textAlign, maxLines, overflow, content, markup, baseColor, baseFontSize, baseFontWeight, linkColor, linkFontWeight, spanActions, bindings);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RichText)) {
                return false;
            }
            RichText richText = (RichText) other;
            return Intrinsics.areEqual(this.modifier, richText.modifier) && Intrinsics.areEqual(this.actions, richText.actions) && Intrinsics.areEqual(this.eventActions, richText.eventActions) && Intrinsics.areEqual(this.visibility, richText.visibility) && Intrinsics.areEqual(this.animation, richText.animation) && Intrinsics.areEqual(this.id, richText.id) && Intrinsics.areEqual(this.analytics, richText.analytics) && Intrinsics.areEqual(this.dataProvider, richText.dataProvider) && Intrinsics.areEqual(this.transitions, richText.transitions) && Intrinsics.areEqual(this.nudge, richText.nudge) && Intrinsics.areEqual(this.spans, richText.spans) && Intrinsics.areEqual(this.textAlign, richText.textAlign) && Intrinsics.areEqual(this.maxLines, richText.maxLines) && Intrinsics.areEqual(this.overflow, richText.overflow) && Intrinsics.areEqual(this.content, richText.content) && Intrinsics.areEqual(this.markup, richText.markup) && Intrinsics.areEqual(this.baseColor, richText.baseColor) && Intrinsics.areEqual(this.baseFontSize, richText.baseFontSize) && Intrinsics.areEqual(this.baseFontWeight, richText.baseFontWeight) && Intrinsics.areEqual(this.linkColor, richText.linkColor) && Intrinsics.areEqual(this.linkFontWeight, richText.linkFontWeight) && Intrinsics.areEqual(this.spanActions, richText.spanActions) && Intrinsics.areEqual(this.bindings, richText.bindings);
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public List<JsonElement> getActions() {
            return this.actions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnimationConfig getAnimation() {
            return this.animation;
        }

        public final String getBaseColor() {
            return this.baseColor;
        }

        public final Integer getBaseFontSize() {
            return this.baseFontSize;
        }

        public final String getBaseFontWeight() {
            return this.baseFontWeight;
        }

        public final Map<String, String> getBindings() {
            return this.bindings;
        }

        public final String getContent() {
            return this.content;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public JsonElement getEventActions() {
            return this.eventActions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public String getId() {
            return this.id;
        }

        public final String getLinkColor() {
            return this.linkColor;
        }

        public final String getLinkFontWeight() {
            return this.linkFontWeight;
        }

        public final String getMarkup() {
            return this.markup;
        }

        public final Integer getMaxLines() {
            return this.maxLines;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public ComponentModifier getModifier() {
            return this.modifier;
        }

        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final String getOverflow() {
            return this.overflow;
        }

        public final JsonElement getSpanActions() {
            return this.spanActions;
        }

        public final List<RichTextSpan> getSpans() {
            return this.spans;
        }

        public final String getTextAlign() {
            return this.textAlign;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public TransitionList getTransitions() {
            return this.transitions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public VisibilityConfig getVisibility() {
            return this.visibility;
        }

        public int hashCode() {
            ComponentModifier componentModifier = this.modifier;
            int iHashCode = (componentModifier == null ? 0 : componentModifier.hashCode()) * 31;
            List<JsonElement> list = this.actions;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            JsonElement jsonElement = this.eventActions;
            int iHashCode3 = (iHashCode2 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
            VisibilityConfig visibilityConfig = this.visibility;
            int iHashCode4 = (iHashCode3 + (visibilityConfig == null ? 0 : visibilityConfig.hashCode())) * 31;
            AnimationConfig animationConfig = this.animation;
            int iHashCode5 = (iHashCode4 + (animationConfig == null ? 0 : animationConfig.hashCode())) * 31;
            String str = this.id;
            int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
            AnalyticsConfig analyticsConfig = this.analytics;
            int iHashCode7 = (iHashCode6 + (analyticsConfig == null ? 0 : analyticsConfig.hashCode())) * 31;
            DataProviderConfig dataProviderConfig = this.dataProvider;
            int iHashCode8 = (((iHashCode7 + (dataProviderConfig == null ? 0 : dataProviderConfig.hashCode())) * 31) + this.transitions.hashCode()) * 31;
            NudgeConfig nudgeConfig = this.nudge;
            int iHashCode9 = (((iHashCode8 + (nudgeConfig == null ? 0 : nudgeConfig.hashCode())) * 31) + this.spans.hashCode()) * 31;
            String str2 = this.textAlign;
            int iHashCode10 = (iHashCode9 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Integer num = this.maxLines;
            int iHashCode11 = (iHashCode10 + (num == null ? 0 : num.hashCode())) * 31;
            String str3 = this.overflow;
            int iHashCode12 = (iHashCode11 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.content;
            int iHashCode13 = (iHashCode12 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.markup;
            int iHashCode14 = (iHashCode13 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.baseColor;
            int iHashCode15 = (iHashCode14 + (str6 == null ? 0 : str6.hashCode())) * 31;
            Integer num2 = this.baseFontSize;
            int iHashCode16 = (iHashCode15 + (num2 == null ? 0 : num2.hashCode())) * 31;
            String str7 = this.baseFontWeight;
            int iHashCode17 = (iHashCode16 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.linkColor;
            int iHashCode18 = (iHashCode17 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.linkFontWeight;
            int iHashCode19 = (iHashCode18 + (str9 == null ? 0 : str9.hashCode())) * 31;
            JsonElement jsonElement2 = this.spanActions;
            int iHashCode20 = (iHashCode19 + (jsonElement2 == null ? 0 : jsonElement2.hashCode())) * 31;
            Map<String, String> map = this.bindings;
            return iHashCode20 + (map != null ? map.hashCode() : 0);
        }

        public String toString() {
            return "RichText(modifier=" + this.modifier + ", actions=" + this.actions + ", eventActions=" + this.eventActions + ", visibility=" + this.visibility + ", animation=" + this.animation + ", id=" + this.id + ", analytics=" + this.analytics + ", dataProvider=" + this.dataProvider + ", transitions=" + this.transitions + ", nudge=" + this.nudge + ", spans=" + this.spans + ", textAlign=" + this.textAlign + ", maxLines=" + this.maxLines + ", overflow=" + this.overflow + ", content=" + this.content + ", markup=" + this.markup + ", baseColor=" + this.baseColor + ", baseFontSize=" + this.baseFontSize + ", baseFontWeight=" + this.baseFontWeight + ", linkColor=" + this.linkColor + ", linkFontWeight=" + this.linkFontWeight + ", spanActions=" + this.spanActions + ", bindings=" + this.bindings + ")";
        }

        public /* synthetic */ RichText(ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, TransitionList transitionList, NudgeConfig nudgeConfig, List list2, String str2, Integer num, String str3, String str4, String str5, String str6, Integer num2, String str7, String str8, String str9, JsonElement jsonElement2, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : componentModifier, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : jsonElement, (i10 & 8) != 0 ? null : visibilityConfig, (i10 & 16) != 0 ? null : animationConfig, (i10 & 32) != 0 ? null : str, (i10 & 64) != 0 ? null : analyticsConfig, (i10 & 128) != 0 ? null : dataProviderConfig, (i10 & 256) != 0 ? TransitionList.INSTANCE.getEMPTY() : transitionList, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : nudgeConfig, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? CollectionsKt.emptyList() : list2, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str2, (i10 & 4096) != 0 ? null : num, (i10 & 8192) != 0 ? null : str3, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str4, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str5, (i10 & 65536) != 0 ? null : str6, (i10 & 131072) != 0 ? null : num2, (i10 & 262144) != 0 ? null : str7, (i10 & 524288) != 0 ? null : str8, (i10 & 1048576) != 0 ? null : str9, (i10 & 2097152) != 0 ? null : jsonElement2, (i10 & 4194304) != 0 ? null : map);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RichText(ComponentModifier componentModifier, List<? extends JsonElement> list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, TransitionList transitions, NudgeConfig nudgeConfig, List<RichTextSpan> spans, String str2, Integer num, String str3, String str4, String str5, String str6, Integer num2, String str7, String str8, String str9, JsonElement jsonElement2, Map<String, String> map) {
            super(null);
            Intrinsics.checkNotNullParameter(transitions, "transitions");
            Intrinsics.checkNotNullParameter(spans, "spans");
            this.modifier = componentModifier;
            this.actions = list;
            this.eventActions = jsonElement;
            this.visibility = visibilityConfig;
            this.animation = animationConfig;
            this.id = str;
            this.analytics = analyticsConfig;
            this.dataProvider = dataProviderConfig;
            this.transitions = transitions;
            this.nudge = nudgeConfig;
            this.spans = spans;
            this.textAlign = str2;
            this.maxLines = num;
            this.overflow = str3;
            this.content = str4;
            this.markup = str5;
            this.baseColor = str6;
            this.baseFontSize = num2;
            this.baseFontWeight = str7;
            this.linkColor = str8;
            this.linkFontWeight = str9;
            this.spanActions = jsonElement2;
            this.bindings = map;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\bC\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BÃ\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\r\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001c\u0012\u0016\b\u0002\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001e\u0012\u0016\b\u0002\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001e\u0012\u0016\b\u0002\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001e\u0012\b\b\u0002\u0010!\u001a\u00020\u001c\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0001\u0012\u0016\b\u0002\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001e¢\u0006\u0004\b$\u0010%J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010J\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\t\u0010Q\u001a\u00020\u0013HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\t\u0010S\u001a\u00020\rHÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0011\u0010U\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0005HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u0010X\u001a\u00020\u001cHÆ\u0003J\u0017\u0010Y\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001eHÆ\u0003J\u0017\u0010Z\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001eHÆ\u0003J\u0017\u0010[\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001eHÆ\u0003J\t\u0010\\\u001a\u00020\u001cHÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u0017\u0010^\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001eHÆ\u0003JÅ\u0002\u0010_\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\r2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r2\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00052\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\u0016\b\u0002\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001e2\u0016\b\u0002\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001e2\u0016\b\u0002\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001e2\b\b\u0002\u0010!\u001a\u00020\u001c2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00012\u0016\b\u0002\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001eHÆ\u0001J\u0013\u0010`\u001a\u00020\u001c2\b\u0010a\u001a\u0004\u0018\u00010bHÖ\u0003J\t\u0010c\u001a\u00020dHÖ\u0001J\t\u0010e\u001a\u00020\rHÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0014\u0010\u0012\u001a\u00020\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0011\u0010\u0016\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b:\u00101R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b;\u00101R\u0019\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b<\u0010)R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b=\u00101R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b>\u00101R\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u001f\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001e¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u001f\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001e¢\u0006\b\n\u0000\u001a\u0004\bC\u0010BR\u001f\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001e¢\u0006\b\n\u0000\u001a\u0004\bD\u0010BR\u0011\u0010!\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\bE\u0010@R\u0013\u0010\"\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u001f\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001e¢\u0006\b\n\u0000\u001a\u0004\bH\u0010B¨\u0006f"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Rive;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "modifier", "Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "actions", "", "Lkotlinx/serialization/json/JsonElement;", "eventActions", "visibility", "Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "animation", "Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "id", "", "analytics", "Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "dataProvider", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "transitions", "Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;", "nudge", "Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", p497q7.SFMiYa.SOURCE_PARAM, "artboard", "stateMachines", "fit", "alignment", SFConstants.AUTO_PLAY, "", "inputs", "", "textRuns", "dataBinding", "hardwareBitmap", "fallback", "bindings", "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ZLjava/util/Map;Ljava/util/Map;Ljava/util/Map;ZLcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;Ljava/util/Map;)V", "getModifier", "()Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "getActions", "()Ljava/util/List;", "getEventActions", "()Lkotlinx/serialization/json/JsonElement;", "getVisibility", "()Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "getAnimation", "()Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "getId", "()Ljava/lang/String;", "getAnalytics", "()Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "getDataProvider", "()Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "getTransitions", "()Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;", "getNudge", "()Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "getSrc", "getArtboard", "getStateMachines", "getFit", "getAlignment", "getAutoplay", "()Z", "getInputs", "()Ljava/util/Map;", "getTextRuns", "getDataBinding", "getHardwareBitmap", "getFallback", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getBindings", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Rive extends LayoutComponent {
        public static final int $stable = 0;
        private final List<JsonElement> actions;
        private final String alignment;
        private final AnalyticsConfig analytics;
        private final AnimationConfig animation;
        private final String artboard;
        private final boolean autoplay;
        private final Map<String, String> bindings;
        private final Map<String, String> dataBinding;
        private final DataProviderConfig dataProvider;
        private final JsonElement eventActions;
        private final LayoutComponent fallback;
        private final String fit;
        private final boolean hardwareBitmap;
        private final String id;
        private final Map<String, String> inputs;
        private final ComponentModifier modifier;
        private final NudgeConfig nudge;
        private final String src;
        private final List<String> stateMachines;
        private final Map<String, String> textRuns;
        private final TransitionList transitions;
        private final VisibilityConfig visibility;

        public Rive() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, false, null, null, 4194303, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Rive copy$default(Rive rive, ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, TransitionList transitionList, NudgeConfig nudgeConfig, String str2, String str3, List list2, String str4, String str5, boolean z10, Map map, Map map2, Map map3, boolean z11, LayoutComponent layoutComponent, Map map4, int i10, Object obj) {
            Map map5;
            LayoutComponent layoutComponent2;
            ComponentModifier componentModifier2 = (i10 & 1) != 0 ? rive.modifier : componentModifier;
            List list3 = (i10 & 2) != 0 ? rive.actions : list;
            JsonElement jsonElement2 = (i10 & 4) != 0 ? rive.eventActions : jsonElement;
            VisibilityConfig visibilityConfig2 = (i10 & 8) != 0 ? rive.visibility : visibilityConfig;
            AnimationConfig animationConfig2 = (i10 & 16) != 0 ? rive.animation : animationConfig;
            String str6 = (i10 & 32) != 0 ? rive.id : str;
            AnalyticsConfig analyticsConfig2 = (i10 & 64) != 0 ? rive.analytics : analyticsConfig;
            DataProviderConfig dataProviderConfig2 = (i10 & 128) != 0 ? rive.dataProvider : dataProviderConfig;
            TransitionList transitionList2 = (i10 & 256) != 0 ? rive.transitions : transitionList;
            NudgeConfig nudgeConfig2 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? rive.nudge : nudgeConfig;
            String str7 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? rive.src : str2;
            String str8 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? rive.artboard : str3;
            List list4 = (i10 & 4096) != 0 ? rive.stateMachines : list2;
            String str9 = (i10 & 8192) != 0 ? rive.fit : str4;
            ComponentModifier componentModifier3 = componentModifier2;
            String str10 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? rive.alignment : str5;
            boolean z12 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? rive.autoplay : z10;
            Map map6 = (i10 & 65536) != 0 ? rive.inputs : map;
            Map map7 = (i10 & 131072) != 0 ? rive.textRuns : map2;
            Map map8 = (i10 & 262144) != 0 ? rive.dataBinding : map3;
            boolean z13 = (i10 & 524288) != 0 ? rive.hardwareBitmap : z11;
            LayoutComponent layoutComponent3 = (i10 & 1048576) != 0 ? rive.fallback : layoutComponent;
            if ((i10 & 2097152) != 0) {
                layoutComponent2 = layoutComponent3;
                map5 = rive.bindings;
            } else {
                map5 = map4;
                layoutComponent2 = layoutComponent3;
            }
            return rive.copy(componentModifier3, list3, jsonElement2, visibilityConfig2, animationConfig2, str6, analyticsConfig2, dataProviderConfig2, transitionList2, nudgeConfig2, str7, str8, list4, str9, str10, z12, map6, map7, map8, z13, layoutComponent2, map5);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ComponentModifier getModifier() {
            return this.modifier;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getSrc() {
            return this.src;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getArtboard() {
            return this.artboard;
        }

        public final List<String> component13() {
            return this.stateMachines;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getFit() {
            return this.fit;
        }

        /* JADX INFO: renamed from: component15, reason: from getter */
        public final String getAlignment() {
            return this.alignment;
        }

        /* JADX INFO: renamed from: component16, reason: from getter */
        public final boolean getAutoplay() {
            return this.autoplay;
        }

        public final Map<String, String> component17() {
            return this.inputs;
        }

        public final Map<String, String> component18() {
            return this.textRuns;
        }

        public final Map<String, String> component19() {
            return this.dataBinding;
        }

        public final List<JsonElement> component2() {
            return this.actions;
        }

        /* JADX INFO: renamed from: component20, reason: from getter */
        public final boolean getHardwareBitmap() {
            return this.hardwareBitmap;
        }

        /* JADX INFO: renamed from: component21, reason: from getter */
        public final LayoutComponent getFallback() {
            return this.fallback;
        }

        public final Map<String, String> component22() {
            return this.bindings;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JsonElement getEventActions() {
            return this.eventActions;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final VisibilityConfig getVisibility() {
            return this.visibility;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final AnimationConfig getAnimation() {
            return this.animation;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final TransitionList getTransitions() {
            return this.transitions;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Rive)) {
                return false;
            }
            Rive rive = (Rive) other;
            return Intrinsics.areEqual(this.modifier, rive.modifier) && Intrinsics.areEqual(this.actions, rive.actions) && Intrinsics.areEqual(this.eventActions, rive.eventActions) && Intrinsics.areEqual(this.visibility, rive.visibility) && Intrinsics.areEqual(this.animation, rive.animation) && Intrinsics.areEqual(this.id, rive.id) && Intrinsics.areEqual(this.analytics, rive.analytics) && Intrinsics.areEqual(this.dataProvider, rive.dataProvider) && Intrinsics.areEqual(this.transitions, rive.transitions) && Intrinsics.areEqual(this.nudge, rive.nudge) && Intrinsics.areEqual(this.src, rive.src) && Intrinsics.areEqual(this.artboard, rive.artboard) && Intrinsics.areEqual(this.stateMachines, rive.stateMachines) && Intrinsics.areEqual(this.fit, rive.fit) && Intrinsics.areEqual(this.alignment, rive.alignment) && this.autoplay == rive.autoplay && Intrinsics.areEqual(this.inputs, rive.inputs) && Intrinsics.areEqual(this.textRuns, rive.textRuns) && Intrinsics.areEqual(this.dataBinding, rive.dataBinding) && this.hardwareBitmap == rive.hardwareBitmap && Intrinsics.areEqual(this.fallback, rive.fallback) && Intrinsics.areEqual(this.bindings, rive.bindings);
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public List<JsonElement> getActions() {
            return this.actions;
        }

        public final String getAlignment() {
            return this.alignment;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnimationConfig getAnimation() {
            return this.animation;
        }

        public final String getArtboard() {
            return this.artboard;
        }

        public final boolean getAutoplay() {
            return this.autoplay;
        }

        public final Map<String, String> getBindings() {
            return this.bindings;
        }

        public final Map<String, String> getDataBinding() {
            return this.dataBinding;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public JsonElement getEventActions() {
            return this.eventActions;
        }

        public final LayoutComponent getFallback() {
            return this.fallback;
        }

        public final String getFit() {
            return this.fit;
        }

        public final boolean getHardwareBitmap() {
            return this.hardwareBitmap;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public String getId() {
            return this.id;
        }

        public final Map<String, String> getInputs() {
            return this.inputs;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public ComponentModifier getModifier() {
            return this.modifier;
        }

        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final String getSrc() {
            return this.src;
        }

        public final List<String> getStateMachines() {
            return this.stateMachines;
        }

        public final Map<String, String> getTextRuns() {
            return this.textRuns;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public TransitionList getTransitions() {
            return this.transitions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public VisibilityConfig getVisibility() {
            return this.visibility;
        }

        public int hashCode() {
            ComponentModifier componentModifier = this.modifier;
            int iHashCode = (componentModifier == null ? 0 : componentModifier.hashCode()) * 31;
            List<JsonElement> list = this.actions;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            JsonElement jsonElement = this.eventActions;
            int iHashCode3 = (iHashCode2 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
            VisibilityConfig visibilityConfig = this.visibility;
            int iHashCode4 = (iHashCode3 + (visibilityConfig == null ? 0 : visibilityConfig.hashCode())) * 31;
            AnimationConfig animationConfig = this.animation;
            int iHashCode5 = (iHashCode4 + (animationConfig == null ? 0 : animationConfig.hashCode())) * 31;
            String str = this.id;
            int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
            AnalyticsConfig analyticsConfig = this.analytics;
            int iHashCode7 = (iHashCode6 + (analyticsConfig == null ? 0 : analyticsConfig.hashCode())) * 31;
            DataProviderConfig dataProviderConfig = this.dataProvider;
            int iHashCode8 = (((iHashCode7 + (dataProviderConfig == null ? 0 : dataProviderConfig.hashCode())) * 31) + this.transitions.hashCode()) * 31;
            NudgeConfig nudgeConfig = this.nudge;
            int iHashCode9 = (((iHashCode8 + (nudgeConfig == null ? 0 : nudgeConfig.hashCode())) * 31) + this.src.hashCode()) * 31;
            String str2 = this.artboard;
            int iHashCode10 = (iHashCode9 + (str2 == null ? 0 : str2.hashCode())) * 31;
            List<String> list2 = this.stateMachines;
            int iHashCode11 = (iHashCode10 + (list2 == null ? 0 : list2.hashCode())) * 31;
            String str3 = this.fit;
            int iHashCode12 = (iHashCode11 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.alignment;
            int iHashCode13 = (((iHashCode12 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.autoplay)) * 31;
            Map<String, String> map = this.inputs;
            int iHashCode14 = (iHashCode13 + (map == null ? 0 : map.hashCode())) * 31;
            Map<String, String> map2 = this.textRuns;
            int iHashCode15 = (iHashCode14 + (map2 == null ? 0 : map2.hashCode())) * 31;
            Map<String, String> map3 = this.dataBinding;
            int iHashCode16 = (((iHashCode15 + (map3 == null ? 0 : map3.hashCode())) * 31) + Boolean.hashCode(this.hardwareBitmap)) * 31;
            LayoutComponent layoutComponent = this.fallback;
            int iHashCode17 = (iHashCode16 + (layoutComponent == null ? 0 : layoutComponent.hashCode())) * 31;
            Map<String, String> map4 = this.bindings;
            return iHashCode17 + (map4 != null ? map4.hashCode() : 0);
        }

        public String toString() {
            return "Rive(modifier=" + this.modifier + ", actions=" + this.actions + ", eventActions=" + this.eventActions + ", visibility=" + this.visibility + ", animation=" + this.animation + ", id=" + this.id + ", analytics=" + this.analytics + ", dataProvider=" + this.dataProvider + ", transitions=" + this.transitions + ", nudge=" + this.nudge + ", src=" + this.src + ", artboard=" + this.artboard + ", stateMachines=" + this.stateMachines + ", fit=" + this.fit + ", alignment=" + this.alignment + ", autoplay=" + this.autoplay + ", inputs=" + this.inputs + ", textRuns=" + this.textRuns + ", dataBinding=" + this.dataBinding + ", hardwareBitmap=" + this.hardwareBitmap + ", fallback=" + this.fallback + ", bindings=" + this.bindings + ")";
        }

        public /* synthetic */ Rive(ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, TransitionList transitionList, NudgeConfig nudgeConfig, String str2, String str3, List list2, String str4, String str5, boolean z10, Map map, Map map2, Map map3, boolean z11, LayoutComponent layoutComponent, Map map4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : componentModifier, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : jsonElement, (i10 & 8) != 0 ? null : visibilityConfig, (i10 & 16) != 0 ? null : animationConfig, (i10 & 32) != 0 ? null : str, (i10 & 64) != 0 ? null : analyticsConfig, (i10 & 128) != 0 ? null : dataProviderConfig, (i10 & 256) != 0 ? TransitionList.INSTANCE.getEMPTY() : transitionList, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : nudgeConfig, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? "" : str2, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str3, (i10 & 4096) != 0 ? null : list2, (i10 & 8192) != 0 ? null : str4, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str5, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? true : z10, (i10 & 65536) != 0 ? null : map, (i10 & 131072) != 0 ? null : map2, (i10 & 262144) != 0 ? null : map3, (i10 & 524288) != 0 ? false : z11, (i10 & 1048576) != 0 ? null : layoutComponent, (i10 & 2097152) != 0 ? null : map4);
        }

        public final Rive copy(ComponentModifier modifier, List<? extends JsonElement> actions, JsonElement eventActions, VisibilityConfig visibility, AnimationConfig animation, String id2, AnalyticsConfig analytics, DataProviderConfig dataProvider, TransitionList transitions, NudgeConfig nudge, String src, String artboard, List<String> stateMachines, String fit, String alignment, boolean autoplay, Map<String, String> inputs, Map<String, String> textRuns, Map<String, String> dataBinding, boolean hardwareBitmap, LayoutComponent fallback, Map<String, String> bindings) {
            Intrinsics.checkNotNullParameter(transitions, "transitions");
            Intrinsics.checkNotNullParameter(src, tqdchUKWAvwgVj.FOacqJE);
            return new Rive(modifier, actions, eventActions, visibility, animation, id2, analytics, dataProvider, transitions, nudge, src, artboard, stateMachines, fit, alignment, autoplay, inputs, textRuns, dataBinding, hardwareBitmap, fallback, bindings);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Rive(ComponentModifier componentModifier, List<? extends JsonElement> list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, TransitionList transitions, NudgeConfig nudgeConfig, String src, String str2, List<String> list2, String str3, String str4, boolean z10, Map<String, String> map, Map<String, String> map2, Map<String, String> map3, boolean z11, LayoutComponent layoutComponent, Map<String, String> map4) {
            super(null);
            Intrinsics.checkNotNullParameter(transitions, "transitions");
            Intrinsics.checkNotNullParameter(src, "src");
            this.modifier = componentModifier;
            this.actions = list;
            this.eventActions = jsonElement;
            this.visibility = visibilityConfig;
            this.animation = animationConfig;
            this.id = str;
            this.analytics = analyticsConfig;
            this.dataProvider = dataProviderConfig;
            this.transitions = transitions;
            this.nudge = nudgeConfig;
            this.src = src;
            this.artboard = str2;
            this.stateMachines = list2;
            this.fit = str3;
            this.alignment = str4;
            this.autoplay = z10;
            this.inputs = map;
            this.textRuns = map2;
            this.dataBinding = map3;
            this.hardwareBitmap = z11;
            this.fallback = layoutComponent;
            this.bindings = map4;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\b0\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BÏ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\u0016\b\u0002\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010<\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\t\u0010C\u001a\u00020\u0013HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0010\u0010H\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0002\u00107J\u0017\u0010I\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001cHÆ\u0003JÖ\u0001\u0010J\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0016\b\u0002\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001cHÆ\u0001¢\u0006\u0002\u0010KJ\u0013\u0010L\u001a\u00020M2\b\u0010N\u001a\u0004\u0018\u00010OHÖ\u0003J\t\u0010P\u001a\u00020\u001aHÖ\u0001J\t\u0010Q\u001a\u00020\rHÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0014\u0010\u0012\u001a\u00020\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\"R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b4\u0010*R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b5\u0010*R\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\n\n\u0002\u00108\u001a\u0004\b6\u00107R\u001f\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:¨\u0006R"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Row;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "modifier", "Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "actions", "", "Lkotlinx/serialization/json/JsonElement;", "eventActions", "visibility", "Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "animation", "Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "id", "", "analytics", "Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "dataProvider", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "transitions", "Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;", "nudge", "Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "children", "horizontalArrangement", "verticalAlignment", "spacing", "", "bindings", "", "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/Map;)V", "getModifier", "()Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "getActions", "()Ljava/util/List;", "getEventActions", "()Lkotlinx/serialization/json/JsonElement;", "getVisibility", "()Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "getAnimation", "()Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "getId", "()Ljava/lang/String;", "getAnalytics", "()Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "getDataProvider", "()Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "getTransitions", "()Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;", "getNudge", "()Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "getChildren", "getHorizontalArrangement", "getVerticalAlignment", "getSpacing", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBindings", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/Map;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Row;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Row extends LayoutComponent {
        public static final int $stable = 0;
        private final List<JsonElement> actions;
        private final AnalyticsConfig analytics;
        private final AnimationConfig animation;
        private final Map<String, String> bindings;
        private final List<LayoutComponent> children;
        private final DataProviderConfig dataProvider;
        private final JsonElement eventActions;
        private final String horizontalArrangement;
        private final String id;
        private final ComponentModifier modifier;
        private final NudgeConfig nudge;
        private final Integer spacing;
        private final TransitionList transitions;
        private final String verticalAlignment;
        private final VisibilityConfig visibility;

        public Row() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ComponentModifier getModifier() {
            return this.modifier;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final List<LayoutComponent> component11() {
            return this.children;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getHorizontalArrangement() {
            return this.horizontalArrangement;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getVerticalAlignment() {
            return this.verticalAlignment;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final Integer getSpacing() {
            return this.spacing;
        }

        public final Map<String, String> component15() {
            return this.bindings;
        }

        public final List<JsonElement> component2() {
            return this.actions;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JsonElement getEventActions() {
            return this.eventActions;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final VisibilityConfig getVisibility() {
            return this.visibility;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final AnimationConfig getAnimation() {
            return this.animation;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final TransitionList getTransitions() {
            return this.transitions;
        }

        public final Row copy(ComponentModifier modifier, List<? extends JsonElement> actions, JsonElement eventActions, VisibilityConfig visibility, AnimationConfig animation, String id2, AnalyticsConfig analytics, DataProviderConfig dataProvider, TransitionList transitions, NudgeConfig nudge, List<? extends LayoutComponent> children, String horizontalArrangement, String verticalAlignment, Integer spacing, Map<String, String> bindings) {
            Intrinsics.checkNotNullParameter(transitions, "transitions");
            Intrinsics.checkNotNullParameter(children, "children");
            return new Row(modifier, actions, eventActions, visibility, animation, id2, analytics, dataProvider, transitions, nudge, children, horizontalArrangement, verticalAlignment, spacing, bindings);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Row)) {
                return false;
            }
            Row row = (Row) other;
            return Intrinsics.areEqual(this.modifier, row.modifier) && Intrinsics.areEqual(this.actions, row.actions) && Intrinsics.areEqual(this.eventActions, row.eventActions) && Intrinsics.areEqual(this.visibility, row.visibility) && Intrinsics.areEqual(this.animation, row.animation) && Intrinsics.areEqual(this.id, row.id) && Intrinsics.areEqual(this.analytics, row.analytics) && Intrinsics.areEqual(this.dataProvider, row.dataProvider) && Intrinsics.areEqual(this.transitions, row.transitions) && Intrinsics.areEqual(this.nudge, row.nudge) && Intrinsics.areEqual(this.children, row.children) && Intrinsics.areEqual(this.horizontalArrangement, row.horizontalArrangement) && Intrinsics.areEqual(this.verticalAlignment, row.verticalAlignment) && Intrinsics.areEqual(this.spacing, row.spacing) && Intrinsics.areEqual(this.bindings, row.bindings);
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public List<JsonElement> getActions() {
            return this.actions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnimationConfig getAnimation() {
            return this.animation;
        }

        public final Map<String, String> getBindings() {
            return this.bindings;
        }

        public final List<LayoutComponent> getChildren() {
            return this.children;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public JsonElement getEventActions() {
            return this.eventActions;
        }

        public final String getHorizontalArrangement() {
            return this.horizontalArrangement;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public String getId() {
            return this.id;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public ComponentModifier getModifier() {
            return this.modifier;
        }

        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final Integer getSpacing() {
            return this.spacing;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public TransitionList getTransitions() {
            return this.transitions;
        }

        public final String getVerticalAlignment() {
            return this.verticalAlignment;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public VisibilityConfig getVisibility() {
            return this.visibility;
        }

        public int hashCode() {
            ComponentModifier componentModifier = this.modifier;
            int iHashCode = (componentModifier == null ? 0 : componentModifier.hashCode()) * 31;
            List<JsonElement> list = this.actions;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            JsonElement jsonElement = this.eventActions;
            int iHashCode3 = (iHashCode2 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
            VisibilityConfig visibilityConfig = this.visibility;
            int iHashCode4 = (iHashCode3 + (visibilityConfig == null ? 0 : visibilityConfig.hashCode())) * 31;
            AnimationConfig animationConfig = this.animation;
            int iHashCode5 = (iHashCode4 + (animationConfig == null ? 0 : animationConfig.hashCode())) * 31;
            String str = this.id;
            int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
            AnalyticsConfig analyticsConfig = this.analytics;
            int iHashCode7 = (iHashCode6 + (analyticsConfig == null ? 0 : analyticsConfig.hashCode())) * 31;
            DataProviderConfig dataProviderConfig = this.dataProvider;
            int iHashCode8 = (((iHashCode7 + (dataProviderConfig == null ? 0 : dataProviderConfig.hashCode())) * 31) + this.transitions.hashCode()) * 31;
            NudgeConfig nudgeConfig = this.nudge;
            int iHashCode9 = (((iHashCode8 + (nudgeConfig == null ? 0 : nudgeConfig.hashCode())) * 31) + this.children.hashCode()) * 31;
            String str2 = this.horizontalArrangement;
            int iHashCode10 = (iHashCode9 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.verticalAlignment;
            int iHashCode11 = (iHashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Integer num = this.spacing;
            int iHashCode12 = (iHashCode11 + (num == null ? 0 : num.hashCode())) * 31;
            Map<String, String> map = this.bindings;
            return iHashCode12 + (map != null ? map.hashCode() : 0);
        }

        public String toString() {
            return "Row(modifier=" + this.modifier + ", actions=" + this.actions + ", eventActions=" + this.eventActions + ", visibility=" + this.visibility + ", animation=" + this.animation + ", id=" + this.id + ", analytics=" + this.analytics + ", dataProvider=" + this.dataProvider + ", transitions=" + this.transitions + ", nudge=" + this.nudge + ", children=" + this.children + ", horizontalArrangement=" + this.horizontalArrangement + ", verticalAlignment=" + this.verticalAlignment + ", spacing=" + this.spacing + ", bindings=" + this.bindings + ")";
        }

        public /* synthetic */ Row(ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, TransitionList transitionList, NudgeConfig nudgeConfig, List list2, String str2, String str3, Integer num, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : componentModifier, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : jsonElement, (i10 & 8) != 0 ? null : visibilityConfig, (i10 & 16) != 0 ? null : animationConfig, (i10 & 32) != 0 ? null : str, (i10 & 64) != 0 ? null : analyticsConfig, (i10 & 128) != 0 ? null : dataProviderConfig, (i10 & 256) != 0 ? TransitionList.INSTANCE.getEMPTY() : transitionList, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : nudgeConfig, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? CollectionsKt.emptyList() : list2, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str2, (i10 & 4096) != 0 ? null : str3, (i10 & 8192) != 0 ? null : num, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : map);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Row(ComponentModifier componentModifier, List<? extends JsonElement> list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, TransitionList transitions, NudgeConfig nudgeConfig, List<? extends LayoutComponent> children, String str2, String str3, Integer num, Map<String, String> map) {
            super(null);
            Intrinsics.checkNotNullParameter(transitions, "transitions");
            Intrinsics.checkNotNullParameter(children, "children");
            this.modifier = componentModifier;
            this.actions = list;
            this.eventActions = jsonElement;
            this.visibility = visibilityConfig;
            this.animation = animationConfig;
            this.id = str;
            this.analytics = analyticsConfig;
            this.dataProvider = dataProviderConfig;
            this.transitions = transitions;
            this.nudge = nudgeConfig;
            this.children = children;
            this.horizontalArrangement = str2;
            this.verticalAlignment = str3;
            this.spacing = num;
            this.bindings = map;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b_\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BÃ\u0003\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\"\u001a\u00020\u001a\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010$\u001a\u00020\u001a\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010'\u001a\u00020\u001a\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010+\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010+\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u000101\u0012\u0016\b\u0002\u00102\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u000103¢\u0006\u0004\b4\u00105J\u000b\u0010k\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010l\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010m\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010n\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010p\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010q\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010r\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010s\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010t\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010u\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010v\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010w\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0010\u0010x\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0002\u0010NJ\u000b\u0010y\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010z\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010{\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0010\u0010|\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0002\u0010NJ\u000b\u0010}\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010~\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010\u007f\u001a\u0004\u0018\u00010\rHÆ\u0003J\n\u0010\u0080\u0001\u001a\u00020\u001aHÆ\u0003J\f\u0010\u0081\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003J\n\u0010\u0082\u0001\u001a\u00020\u001aHÆ\u0003J\f\u0010\u0083\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003J\f\u0010\u0084\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003J\n\u0010\u0085\u0001\u001a\u00020\u001aHÆ\u0003J\f\u0010\u0086\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0011\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0002\u0010NJ\u0011\u0010\u0088\u0001\u001a\u0004\u0018\u00010+HÆ\u0003¢\u0006\u0002\u0010aJ\f\u0010\u0089\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0011\u0010\u008a\u0001\u001a\u0004\u0018\u00010+HÆ\u0003¢\u0006\u0002\u0010aJ\u0011\u0010\u008b\u0001\u001a\u0004\u0018\u00010+HÆ\u0003¢\u0006\u0002\u0010aJ\u0011\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0002\u0010NJ\f\u0010\u008d\u0001\u001a\u0004\u0018\u000101HÆ\u0003J\u0018\u0010\u008e\u0001\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u000103HÆ\u0003JÌ\u0003\u0010\u008f\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\"\u001a\u00020\u001a2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010$\u001a\u00020\u001a2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010'\u001a\u00020\u001a2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010+2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010+2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u00100\u001a\u0004\u0018\u0001012\u0016\b\u0002\u00102\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u000103HÆ\u0001¢\u0006\u0003\u0010\u0090\u0001J\u0016\u0010\u0091\u0001\u001a\u00020\u001a2\n\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0093\u0001HÖ\u0003J\n\u0010\u0094\u0001\u001a\u00020+HÖ\u0001J\n\u0010\u0095\u0001\u001a\u00020\rHÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bB\u0010CR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bH\u0010AR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bI\u0010AR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010KR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bL\u0010AR\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\n\n\u0002\u0010O\u001a\u0004\bM\u0010NR\u0013\u0010\u001b\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bP\u0010AR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010AR\u0013\u0010\u001d\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bR\u0010AR\u0015\u0010\u001e\u001a\u0004\u0018\u00010\u001a¢\u0006\n\n\u0002\u0010O\u001a\u0004\bS\u0010NR\u0013\u0010\u001f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bT\u0010AR\u0013\u0010 \u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bU\u0010AR\u0013\u0010!\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bV\u0010AR\u0011\u0010\"\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\bW\u0010XR\u0013\u0010#\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bY\u0010AR\u0011\u0010$\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010XR\u0013\u0010%\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b[\u0010AR\u0013\u0010&\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010AR\u0011\u0010'\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b]\u0010XR\u0013\u0010(\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b^\u0010AR\u0015\u0010)\u001a\u0004\u0018\u00010\u001a¢\u0006\n\n\u0002\u0010O\u001a\u0004\b_\u0010NR\u0015\u0010*\u001a\u0004\u0018\u00010+¢\u0006\n\n\u0002\u0010b\u001a\u0004\b`\u0010aR\u0013\u0010,\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bc\u0010AR\u0015\u0010-\u001a\u0004\u0018\u00010+¢\u0006\n\n\u0002\u0010b\u001a\u0004\bd\u0010aR\u0015\u0010.\u001a\u0004\u0018\u00010+¢\u0006\n\n\u0002\u0010b\u001a\u0004\be\u0010aR\u0015\u0010/\u001a\u0004\u0018\u00010\u001a¢\u0006\n\n\u0002\u0010O\u001a\u0004\bf\u0010NR\u0013\u00100\u001a\u0004\u0018\u000101¢\u0006\b\n\u0000\u001a\u0004\bg\u0010hR\u001f\u00102\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u000103¢\u0006\b\n\u0000\u001a\u0004\bi\u0010j¨\u0006\u0096\u0001"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$SearchBar;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "modifier", "Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "actions", "", "Lkotlinx/serialization/json/JsonElement;", "eventActions", "visibility", "Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "animation", "Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "id", "", "analytics", "Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "dataProvider", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "nudge", "Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "value", "stateKey", "placeholder", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$SearchBarPlaceholder;", "placeholderHint", "singleLine", "", "keyboardType", "keyboardTypeStateKey", p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "readOnly", "focusChromeStateKey", "leadingIconUrl", "leadingIconContentDescription", "showSwitch", "switchStateKey", "voiceSearchEnabled", "trailingIconUrl", "dismissIconUrl", "showClearWhenFocusedAndFilled", "emphasis", "hasStroke", "inputCharLimit", "", "testTag", "focusAnimationDurationMs", "switchAnimationDurationMs", "twoWayBinding", "font", "Lcom/paytm/sprint/sdk/sdui/engine/FontConfig;", "bindings", "", "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;Ljava/lang/String;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$SearchBarPlaceholder;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/paytm/sprint/sdk/sdui/engine/FontConfig;Ljava/util/Map;)V", "getModifier", "()Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "getActions", "()Ljava/util/List;", "getEventActions", "()Lkotlinx/serialization/json/JsonElement;", "getVisibility", "()Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "getAnimation", "()Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "getId", "()Ljava/lang/String;", "getAnalytics", "()Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "getDataProvider", "()Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "getNudge", "()Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "getValue", "getStateKey", "getPlaceholder", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$SearchBarPlaceholder;", "getPlaceholderHint", "getSingleLine", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getKeyboardType", "getKeyboardTypeStateKey", "getEnabled", "getReadOnly", "getFocusChromeStateKey", "getLeadingIconUrl", "getLeadingIconContentDescription", "getShowSwitch", "()Z", "getSwitchStateKey", "getVoiceSearchEnabled", "getTrailingIconUrl", "getDismissIconUrl", "getShowClearWhenFocusedAndFilled", "getEmphasis", "getHasStroke", "getInputCharLimit", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTestTag", "getFocusAnimationDurationMs", "getSwitchAnimationDurationMs", "getTwoWayBinding", "getFont", "()Lcom/paytm/sprint/sdk/sdui/engine/FontConfig;", "getBindings", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "copy", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;Ljava/lang/String;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$SearchBarPlaceholder;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/paytm/sprint/sdk/sdui/engine/FontConfig;Ljava/util/Map;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$SearchBar;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SearchBar extends LayoutComponent {
        public static final int $stable = 0;
        private final List<JsonElement> actions;
        private final AnalyticsConfig analytics;
        private final AnimationConfig animation;
        private final Map<String, String> bindings;
        private final DataProviderConfig dataProvider;
        private final String dismissIconUrl;
        private final String emphasis;
        private final String enabled;
        private final JsonElement eventActions;
        private final Integer focusAnimationDurationMs;
        private final String focusChromeStateKey;
        private final FontConfig font;
        private final Boolean hasStroke;
        private final String id;
        private final Integer inputCharLimit;
        private final String keyboardType;
        private final String keyboardTypeStateKey;
        private final String leadingIconContentDescription;
        private final String leadingIconUrl;
        private final ComponentModifier modifier;
        private final NudgeConfig nudge;
        private final SearchBarPlaceholder placeholder;
        private final String placeholderHint;
        private final Boolean readOnly;
        private final boolean showClearWhenFocusedAndFilled;
        private final boolean showSwitch;
        private final Boolean singleLine;
        private final String stateKey;
        private final Integer switchAnimationDurationMs;
        private final String switchStateKey;
        private final String testTag;
        private final String trailingIconUrl;
        private final Boolean twoWayBinding;
        private final String value;
        private final VisibilityConfig visibility;
        private final boolean voiceSearchEnabled;

        public SearchBar() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, -1, 15, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SearchBar copy$default(SearchBar searchBar, ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, String str2, String str3, SearchBarPlaceholder searchBarPlaceholder, String str4, Boolean bool, String str5, String str6, String str7, Boolean bool2, String str8, String str9, String str10, boolean z10, String str11, boolean z11, String str12, String str13, boolean z12, String str14, Boolean bool3, Integer num, String str15, Integer num2, Integer num3, Boolean bool4, FontConfig fontConfig, Map map, int i10, int i11, Object obj) {
            Map map2;
            FontConfig fontConfig2;
            ComponentModifier componentModifier2 = (i10 & 1) != 0 ? searchBar.modifier : componentModifier;
            List list2 = (i10 & 2) != 0 ? searchBar.actions : list;
            JsonElement jsonElement2 = (i10 & 4) != 0 ? searchBar.eventActions : jsonElement;
            VisibilityConfig visibilityConfig2 = (i10 & 8) != 0 ? searchBar.visibility : visibilityConfig;
            AnimationConfig animationConfig2 = (i10 & 16) != 0 ? searchBar.animation : animationConfig;
            String str16 = (i10 & 32) != 0 ? searchBar.id : str;
            AnalyticsConfig analyticsConfig2 = (i10 & 64) != 0 ? searchBar.analytics : analyticsConfig;
            DataProviderConfig dataProviderConfig2 = (i10 & 128) != 0 ? searchBar.dataProvider : dataProviderConfig;
            NudgeConfig nudgeConfig2 = (i10 & 256) != 0 ? searchBar.nudge : nudgeConfig;
            String str17 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? searchBar.value : str2;
            String str18 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? searchBar.stateKey : str3;
            SearchBarPlaceholder searchBarPlaceholder2 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? searchBar.placeholder : searchBarPlaceholder;
            String str19 = (i10 & 4096) != 0 ? searchBar.placeholderHint : str4;
            Boolean bool5 = (i10 & 8192) != 0 ? searchBar.singleLine : bool;
            ComponentModifier componentModifier3 = componentModifier2;
            String str20 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? searchBar.keyboardType : str5;
            String str21 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? searchBar.keyboardTypeStateKey : str6;
            String str22 = (i10 & 65536) != 0 ? searchBar.enabled : str7;
            Boolean bool6 = (i10 & 131072) != 0 ? searchBar.readOnly : bool2;
            String str23 = (i10 & 262144) != 0 ? searchBar.focusChromeStateKey : str8;
            String str24 = (i10 & 524288) != 0 ? searchBar.leadingIconUrl : str9;
            String str25 = (i10 & 1048576) != 0 ? searchBar.leadingIconContentDescription : str10;
            boolean z13 = (i10 & 2097152) != 0 ? searchBar.showSwitch : z10;
            String str26 = (i10 & 4194304) != 0 ? searchBar.switchStateKey : str11;
            boolean z14 = (i10 & 8388608) != 0 ? searchBar.voiceSearchEnabled : z11;
            String str27 = (i10 & 16777216) != 0 ? searchBar.trailingIconUrl : str12;
            String str28 = (i10 & 33554432) != 0 ? searchBar.dismissIconUrl : str13;
            boolean z15 = (i10 & 67108864) != 0 ? searchBar.showClearWhenFocusedAndFilled : z12;
            String str29 = (i10 & 134217728) != 0 ? searchBar.emphasis : str14;
            Boolean bool7 = (i10 & 268435456) != 0 ? searchBar.hasStroke : bool3;
            Integer num4 = (i10 & 536870912) != 0 ? searchBar.inputCharLimit : num;
            String str30 = (i10 & 1073741824) != 0 ? searchBar.testTag : str15;
            Integer num5 = (i10 & Integer.MIN_VALUE) != 0 ? searchBar.focusAnimationDurationMs : num2;
            Integer num6 = (i11 & 1) != 0 ? searchBar.switchAnimationDurationMs : num3;
            Boolean bool8 = (i11 & 2) != 0 ? searchBar.twoWayBinding : bool4;
            FontConfig fontConfig3 = (i11 & 4) != 0 ? searchBar.font : fontConfig;
            if ((i11 & 8) != 0) {
                fontConfig2 = fontConfig3;
                map2 = searchBar.bindings;
            } else {
                map2 = map;
                fontConfig2 = fontConfig3;
            }
            return searchBar.copy(componentModifier3, list2, jsonElement2, visibilityConfig2, animationConfig2, str16, analyticsConfig2, dataProviderConfig2, nudgeConfig2, str17, str18, searchBarPlaceholder2, str19, bool5, str20, str21, str22, bool6, str23, str24, str25, z13, str26, z14, str27, str28, z15, str29, bool7, num4, str30, num5, num6, bool8, fontConfig2, map2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ComponentModifier getModifier() {
            return this.modifier;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getStateKey() {
            return this.stateKey;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final SearchBarPlaceholder getPlaceholder() {
            return this.placeholder;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getPlaceholderHint() {
            return this.placeholderHint;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final Boolean getSingleLine() {
            return this.singleLine;
        }

        /* JADX INFO: renamed from: component15, reason: from getter */
        public final String getKeyboardType() {
            return this.keyboardType;
        }

        /* JADX INFO: renamed from: component16, reason: from getter */
        public final String getKeyboardTypeStateKey() {
            return this.keyboardTypeStateKey;
        }

        /* JADX INFO: renamed from: component17, reason: from getter */
        public final String getEnabled() {
            return this.enabled;
        }

        /* JADX INFO: renamed from: component18, reason: from getter */
        public final Boolean getReadOnly() {
            return this.readOnly;
        }

        /* JADX INFO: renamed from: component19, reason: from getter */
        public final String getFocusChromeStateKey() {
            return this.focusChromeStateKey;
        }

        public final List<JsonElement> component2() {
            return this.actions;
        }

        /* JADX INFO: renamed from: component20, reason: from getter */
        public final String getLeadingIconUrl() {
            return this.leadingIconUrl;
        }

        /* JADX INFO: renamed from: component21, reason: from getter */
        public final String getLeadingIconContentDescription() {
            return this.leadingIconContentDescription;
        }

        /* JADX INFO: renamed from: component22, reason: from getter */
        public final boolean getShowSwitch() {
            return this.showSwitch;
        }

        /* JADX INFO: renamed from: component23, reason: from getter */
        public final String getSwitchStateKey() {
            return this.switchStateKey;
        }

        /* JADX INFO: renamed from: component24, reason: from getter */
        public final boolean getVoiceSearchEnabled() {
            return this.voiceSearchEnabled;
        }

        /* JADX INFO: renamed from: component25, reason: from getter */
        public final String getTrailingIconUrl() {
            return this.trailingIconUrl;
        }

        /* JADX INFO: renamed from: component26, reason: from getter */
        public final String getDismissIconUrl() {
            return this.dismissIconUrl;
        }

        /* JADX INFO: renamed from: component27, reason: from getter */
        public final boolean getShowClearWhenFocusedAndFilled() {
            return this.showClearWhenFocusedAndFilled;
        }

        /* JADX INFO: renamed from: component28, reason: from getter */
        public final String getEmphasis() {
            return this.emphasis;
        }

        /* JADX INFO: renamed from: component29, reason: from getter */
        public final Boolean getHasStroke() {
            return this.hasStroke;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JsonElement getEventActions() {
            return this.eventActions;
        }

        /* JADX INFO: renamed from: component30, reason: from getter */
        public final Integer getInputCharLimit() {
            return this.inputCharLimit;
        }

        /* JADX INFO: renamed from: component31, reason: from getter */
        public final String getTestTag() {
            return this.testTag;
        }

        /* JADX INFO: renamed from: component32, reason: from getter */
        public final Integer getFocusAnimationDurationMs() {
            return this.focusAnimationDurationMs;
        }

        /* JADX INFO: renamed from: component33, reason: from getter */
        public final Integer getSwitchAnimationDurationMs() {
            return this.switchAnimationDurationMs;
        }

        /* JADX INFO: renamed from: component34, reason: from getter */
        public final Boolean getTwoWayBinding() {
            return this.twoWayBinding;
        }

        /* JADX INFO: renamed from: component35, reason: from getter */
        public final FontConfig getFont() {
            return this.font;
        }

        public final Map<String, String> component36() {
            return this.bindings;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final VisibilityConfig getVisibility() {
            return this.visibility;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final AnimationConfig getAnimation() {
            return this.animation;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final SearchBar copy(ComponentModifier modifier, List<? extends JsonElement> actions, JsonElement eventActions, VisibilityConfig visibility, AnimationConfig animation, String id2, AnalyticsConfig analytics, DataProviderConfig dataProvider, NudgeConfig nudge, String value, String stateKey, SearchBarPlaceholder placeholder, String placeholderHint, Boolean singleLine, String keyboardType, String keyboardTypeStateKey, String enabled, Boolean readOnly, String focusChromeStateKey, String leadingIconUrl, String leadingIconContentDescription, boolean showSwitch, String switchStateKey, boolean voiceSearchEnabled, String trailingIconUrl, String dismissIconUrl, boolean showClearWhenFocusedAndFilled, String emphasis, Boolean hasStroke, Integer inputCharLimit, String testTag, Integer focusAnimationDurationMs, Integer switchAnimationDurationMs, Boolean twoWayBinding, FontConfig font, Map<String, String> bindings) {
            return new SearchBar(modifier, actions, eventActions, visibility, animation, id2, analytics, dataProvider, nudge, value, stateKey, placeholder, placeholderHint, singleLine, keyboardType, keyboardTypeStateKey, enabled, readOnly, focusChromeStateKey, leadingIconUrl, leadingIconContentDescription, showSwitch, switchStateKey, voiceSearchEnabled, trailingIconUrl, dismissIconUrl, showClearWhenFocusedAndFilled, emphasis, hasStroke, inputCharLimit, testTag, focusAnimationDurationMs, switchAnimationDurationMs, twoWayBinding, font, bindings);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SearchBar)) {
                return false;
            }
            SearchBar searchBar = (SearchBar) other;
            return Intrinsics.areEqual(this.modifier, searchBar.modifier) && Intrinsics.areEqual(this.actions, searchBar.actions) && Intrinsics.areEqual(this.eventActions, searchBar.eventActions) && Intrinsics.areEqual(this.visibility, searchBar.visibility) && Intrinsics.areEqual(this.animation, searchBar.animation) && Intrinsics.areEqual(this.id, searchBar.id) && Intrinsics.areEqual(this.analytics, searchBar.analytics) && Intrinsics.areEqual(this.dataProvider, searchBar.dataProvider) && Intrinsics.areEqual(this.nudge, searchBar.nudge) && Intrinsics.areEqual(this.value, searchBar.value) && Intrinsics.areEqual(this.stateKey, searchBar.stateKey) && Intrinsics.areEqual(this.placeholder, searchBar.placeholder) && Intrinsics.areEqual(this.placeholderHint, searchBar.placeholderHint) && Intrinsics.areEqual(this.singleLine, searchBar.singleLine) && Intrinsics.areEqual(this.keyboardType, searchBar.keyboardType) && Intrinsics.areEqual(this.keyboardTypeStateKey, searchBar.keyboardTypeStateKey) && Intrinsics.areEqual(this.enabled, searchBar.enabled) && Intrinsics.areEqual(this.readOnly, searchBar.readOnly) && Intrinsics.areEqual(this.focusChromeStateKey, searchBar.focusChromeStateKey) && Intrinsics.areEqual(this.leadingIconUrl, searchBar.leadingIconUrl) && Intrinsics.areEqual(this.leadingIconContentDescription, searchBar.leadingIconContentDescription) && this.showSwitch == searchBar.showSwitch && Intrinsics.areEqual(this.switchStateKey, searchBar.switchStateKey) && this.voiceSearchEnabled == searchBar.voiceSearchEnabled && Intrinsics.areEqual(this.trailingIconUrl, searchBar.trailingIconUrl) && Intrinsics.areEqual(this.dismissIconUrl, searchBar.dismissIconUrl) && this.showClearWhenFocusedAndFilled == searchBar.showClearWhenFocusedAndFilled && Intrinsics.areEqual(this.emphasis, searchBar.emphasis) && Intrinsics.areEqual(this.hasStroke, searchBar.hasStroke) && Intrinsics.areEqual(this.inputCharLimit, searchBar.inputCharLimit) && Intrinsics.areEqual(this.testTag, searchBar.testTag) && Intrinsics.areEqual(this.focusAnimationDurationMs, searchBar.focusAnimationDurationMs) && Intrinsics.areEqual(this.switchAnimationDurationMs, searchBar.switchAnimationDurationMs) && Intrinsics.areEqual(this.twoWayBinding, searchBar.twoWayBinding) && Intrinsics.areEqual(this.font, searchBar.font) && Intrinsics.areEqual(this.bindings, searchBar.bindings);
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public List<JsonElement> getActions() {
            return this.actions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnimationConfig getAnimation() {
            return this.animation;
        }

        public final Map<String, String> getBindings() {
            return this.bindings;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        public final String getDismissIconUrl() {
            return this.dismissIconUrl;
        }

        public final String getEmphasis() {
            return this.emphasis;
        }

        public final String getEnabled() {
            return this.enabled;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public JsonElement getEventActions() {
            return this.eventActions;
        }

        public final Integer getFocusAnimationDurationMs() {
            return this.focusAnimationDurationMs;
        }

        public final String getFocusChromeStateKey() {
            return this.focusChromeStateKey;
        }

        public final FontConfig getFont() {
            return this.font;
        }

        public final Boolean getHasStroke() {
            return this.hasStroke;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public String getId() {
            return this.id;
        }

        public final Integer getInputCharLimit() {
            return this.inputCharLimit;
        }

        public final String getKeyboardType() {
            return this.keyboardType;
        }

        public final String getKeyboardTypeStateKey() {
            return this.keyboardTypeStateKey;
        }

        public final String getLeadingIconContentDescription() {
            return this.leadingIconContentDescription;
        }

        public final String getLeadingIconUrl() {
            return this.leadingIconUrl;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public ComponentModifier getModifier() {
            return this.modifier;
        }

        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final SearchBarPlaceholder getPlaceholder() {
            return this.placeholder;
        }

        public final String getPlaceholderHint() {
            return this.placeholderHint;
        }

        public final Boolean getReadOnly() {
            return this.readOnly;
        }

        public final boolean getShowClearWhenFocusedAndFilled() {
            return this.showClearWhenFocusedAndFilled;
        }

        public final boolean getShowSwitch() {
            return this.showSwitch;
        }

        public final Boolean getSingleLine() {
            return this.singleLine;
        }

        public final String getStateKey() {
            return this.stateKey;
        }

        public final Integer getSwitchAnimationDurationMs() {
            return this.switchAnimationDurationMs;
        }

        public final String getSwitchStateKey() {
            return this.switchStateKey;
        }

        public final String getTestTag() {
            return this.testTag;
        }

        public final String getTrailingIconUrl() {
            return this.trailingIconUrl;
        }

        public final Boolean getTwoWayBinding() {
            return this.twoWayBinding;
        }

        public final String getValue() {
            return this.value;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public VisibilityConfig getVisibility() {
            return this.visibility;
        }

        public final boolean getVoiceSearchEnabled() {
            return this.voiceSearchEnabled;
        }

        public int hashCode() {
            ComponentModifier componentModifier = this.modifier;
            int iHashCode = (componentModifier == null ? 0 : componentModifier.hashCode()) * 31;
            List<JsonElement> list = this.actions;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            JsonElement jsonElement = this.eventActions;
            int iHashCode3 = (iHashCode2 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
            VisibilityConfig visibilityConfig = this.visibility;
            int iHashCode4 = (iHashCode3 + (visibilityConfig == null ? 0 : visibilityConfig.hashCode())) * 31;
            AnimationConfig animationConfig = this.animation;
            int iHashCode5 = (iHashCode4 + (animationConfig == null ? 0 : animationConfig.hashCode())) * 31;
            String str = this.id;
            int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
            AnalyticsConfig analyticsConfig = this.analytics;
            int iHashCode7 = (iHashCode6 + (analyticsConfig == null ? 0 : analyticsConfig.hashCode())) * 31;
            DataProviderConfig dataProviderConfig = this.dataProvider;
            int iHashCode8 = (iHashCode7 + (dataProviderConfig == null ? 0 : dataProviderConfig.hashCode())) * 31;
            NudgeConfig nudgeConfig = this.nudge;
            int iHashCode9 = (iHashCode8 + (nudgeConfig == null ? 0 : nudgeConfig.hashCode())) * 31;
            String str2 = this.value;
            int iHashCode10 = (iHashCode9 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.stateKey;
            int iHashCode11 = (iHashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
            SearchBarPlaceholder searchBarPlaceholder = this.placeholder;
            int iHashCode12 = (iHashCode11 + (searchBarPlaceholder == null ? 0 : searchBarPlaceholder.hashCode())) * 31;
            String str4 = this.placeholderHint;
            int iHashCode13 = (iHashCode12 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Boolean bool = this.singleLine;
            int iHashCode14 = (iHashCode13 + (bool == null ? 0 : bool.hashCode())) * 31;
            String str5 = this.keyboardType;
            int iHashCode15 = (iHashCode14 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.keyboardTypeStateKey;
            int iHashCode16 = (iHashCode15 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.enabled;
            int iHashCode17 = (iHashCode16 + (str7 == null ? 0 : str7.hashCode())) * 31;
            Boolean bool2 = this.readOnly;
            int iHashCode18 = (iHashCode17 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            String str8 = this.focusChromeStateKey;
            int iHashCode19 = (iHashCode18 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.leadingIconUrl;
            int iHashCode20 = (iHashCode19 + (str9 == null ? 0 : str9.hashCode())) * 31;
            String str10 = this.leadingIconContentDescription;
            int iHashCode21 = (((iHashCode20 + (str10 == null ? 0 : str10.hashCode())) * 31) + Boolean.hashCode(this.showSwitch)) * 31;
            String str11 = this.switchStateKey;
            int iHashCode22 = (((iHashCode21 + (str11 == null ? 0 : str11.hashCode())) * 31) + Boolean.hashCode(this.voiceSearchEnabled)) * 31;
            String str12 = this.trailingIconUrl;
            int iHashCode23 = (iHashCode22 + (str12 == null ? 0 : str12.hashCode())) * 31;
            String str13 = this.dismissIconUrl;
            int iHashCode24 = (((iHashCode23 + (str13 == null ? 0 : str13.hashCode())) * 31) + Boolean.hashCode(this.showClearWhenFocusedAndFilled)) * 31;
            String str14 = this.emphasis;
            int iHashCode25 = (iHashCode24 + (str14 == null ? 0 : str14.hashCode())) * 31;
            Boolean bool3 = this.hasStroke;
            int iHashCode26 = (iHashCode25 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
            Integer num = this.inputCharLimit;
            int iHashCode27 = (iHashCode26 + (num == null ? 0 : num.hashCode())) * 31;
            String str15 = this.testTag;
            int iHashCode28 = (iHashCode27 + (str15 == null ? 0 : str15.hashCode())) * 31;
            Integer num2 = this.focusAnimationDurationMs;
            int iHashCode29 = (iHashCode28 + (num2 == null ? 0 : num2.hashCode())) * 31;
            Integer num3 = this.switchAnimationDurationMs;
            int iHashCode30 = (iHashCode29 + (num3 == null ? 0 : num3.hashCode())) * 31;
            Boolean bool4 = this.twoWayBinding;
            int iHashCode31 = (iHashCode30 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
            FontConfig fontConfig = this.font;
            int iHashCode32 = (iHashCode31 + (fontConfig == null ? 0 : fontConfig.hashCode())) * 31;
            Map<String, String> map = this.bindings;
            return iHashCode32 + (map != null ? map.hashCode() : 0);
        }

        public String toString() {
            return "SearchBar(modifier=" + this.modifier + ", actions=" + this.actions + ", eventActions=" + this.eventActions + ", visibility=" + this.visibility + ", animation=" + this.animation + ", id=" + this.id + ", analytics=" + this.analytics + ", dataProvider=" + this.dataProvider + ", nudge=" + this.nudge + ", value=" + this.value + ", stateKey=" + this.stateKey + ", placeholder=" + this.placeholder + ", placeholderHint=" + this.placeholderHint + ", singleLine=" + this.singleLine + ", keyboardType=" + this.keyboardType + ", keyboardTypeStateKey=" + this.keyboardTypeStateKey + ", enabled=" + this.enabled + ", readOnly=" + this.readOnly + ", focusChromeStateKey=" + this.focusChromeStateKey + ", leadingIconUrl=" + this.leadingIconUrl + ", leadingIconContentDescription=" + this.leadingIconContentDescription + ", showSwitch=" + this.showSwitch + ", switchStateKey=" + this.switchStateKey + ", voiceSearchEnabled=" + this.voiceSearchEnabled + ", trailingIconUrl=" + this.trailingIconUrl + ", dismissIconUrl=" + this.dismissIconUrl + ", showClearWhenFocusedAndFilled=" + this.showClearWhenFocusedAndFilled + ", emphasis=" + this.emphasis + ", hasStroke=" + this.hasStroke + ", inputCharLimit=" + this.inputCharLimit + ", testTag=" + this.testTag + ", focusAnimationDurationMs=" + this.focusAnimationDurationMs + ", switchAnimationDurationMs=" + this.switchAnimationDurationMs + ", twoWayBinding=" + this.twoWayBinding + ", font=" + this.font + ", bindings=" + this.bindings + ")";
        }

        public /* synthetic */ SearchBar(ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, String str2, String str3, SearchBarPlaceholder searchBarPlaceholder, String str4, Boolean bool, String str5, String str6, String str7, Boolean bool2, String str8, String str9, String str10, boolean z10, String str11, boolean z11, String str12, String str13, boolean z12, String str14, Boolean bool3, Integer num, String str15, Integer num2, Integer num3, Boolean bool4, FontConfig fontConfig, Map map, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : componentModifier, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : jsonElement, (i10 & 8) != 0 ? null : visibilityConfig, (i10 & 16) != 0 ? null : animationConfig, (i10 & 32) != 0 ? null : str, (i10 & 64) != 0 ? null : analyticsConfig, (i10 & 128) != 0 ? null : dataProviderConfig, (i10 & 256) != 0 ? null : nudgeConfig, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str2, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str3, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : searchBarPlaceholder, (i10 & 4096) != 0 ? null : str4, (i10 & 8192) != 0 ? Boolean.TRUE : bool, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str5, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str6, (i10 & 65536) != 0 ? null : str7, (i10 & 131072) != 0 ? null : bool2, (i10 & 262144) != 0 ? null : str8, (i10 & 524288) != 0 ? null : str9, (i10 & 1048576) != 0 ? null : str10, (i10 & 2097152) != 0 ? false : z10, (i10 & 4194304) != 0 ? null : str11, (i10 & 8388608) == 0 ? z11 : false, (i10 & 16777216) != 0 ? null : str12, (i10 & 33554432) != 0 ? null : str13, (i10 & 67108864) != 0 ? true : z12, (i10 & 134217728) != 0 ? "high" : str14, (i10 & 268435456) != 0 ? Boolean.FALSE : bool3, (i10 & 536870912) != 0 ? 100 : num, (i10 & 1073741824) != 0 ? null : str15, (i10 & Integer.MIN_VALUE) != 0 ? null : num2, (i11 & 1) != 0 ? null : num3, (i11 & 2) != 0 ? null : bool4, (i11 & 4) != 0 ? null : fontConfig, (i11 & 8) != 0 ? null : map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public SearchBar(ComponentModifier componentModifier, List<? extends JsonElement> list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, String str2, String str3, SearchBarPlaceholder searchBarPlaceholder, String str4, Boolean bool, String str5, String str6, String str7, Boolean bool2, String str8, String str9, String str10, boolean z10, String str11, boolean z11, String str12, String str13, boolean z12, String str14, Boolean bool3, Integer num, String str15, Integer num2, Integer num3, Boolean bool4, FontConfig fontConfig, Map<String, String> map) {
            super(null);
            this.modifier = componentModifier;
            this.actions = list;
            this.eventActions = jsonElement;
            this.visibility = visibilityConfig;
            this.animation = animationConfig;
            this.id = str;
            this.analytics = analyticsConfig;
            this.dataProvider = dataProviderConfig;
            this.nudge = nudgeConfig;
            this.value = str2;
            this.stateKey = str3;
            this.placeholder = searchBarPlaceholder;
            this.placeholderHint = str4;
            this.singleLine = bool;
            this.keyboardType = str5;
            this.keyboardTypeStateKey = str6;
            this.enabled = str7;
            this.readOnly = bool2;
            this.focusChromeStateKey = str8;
            this.leadingIconUrl = str9;
            this.leadingIconContentDescription = str10;
            this.showSwitch = z10;
            this.switchStateKey = str11;
            this.voiceSearchEnabled = z11;
            this.trailingIconUrl = str12;
            this.dismissIconUrl = str13;
            this.showClearWhenFocusedAndFilled = z12;
            this.emphasis = str14;
            this.hasStroke = bool3;
            this.inputCharLimit = num;
            this.testTag = str15;
            this.focusAnimationDurationMs = num2;
            this.switchAnimationDurationMs = num3;
            this.twoWayBinding = bool4;
            this.font = fontConfig;
            this.bindings = map;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$SearchBarPlaceholder;", "", "<init>", "()V", "Single", "Multiple", "Split", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$SearchBarPlaceholder$Multiple;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$SearchBarPlaceholder$Single;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$SearchBarPlaceholder$Split;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class SearchBarPlaceholder {
        public static final int $stable = 0;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\bHÖ\u0001J\t\u0010\u001a\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$SearchBarPlaceholder$Multiple;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$SearchBarPlaceholder;", "hints", "", "", "textSwappingDelayMs", "", "animationTransitionTimeMs", "", "<init>", "(Ljava/util/List;JI)V", "getHints", "()Ljava/util/List;", "getTextSwappingDelayMs", "()J", "getAnimationTransitionTimeMs", "()I", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Multiple extends SearchBarPlaceholder {
            public static final int $stable = 8;
            private final int animationTransitionTimeMs;
            private final List<String> hints;
            private final long textSwappingDelayMs;

            public /* synthetic */ Multiple(List list, long j10, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                this(list, (i11 & 2) != 0 ? 2000L : j10, (i11 & 4) != 0 ? p497q7.SFMiYa.REQUEST_CODE_SEND_FEEDBACK : i10);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Multiple copy$default(Multiple multiple, List list, long j10, int i10, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    list = multiple.hints;
                }
                if ((i11 & 2) != 0) {
                    j10 = multiple.textSwappingDelayMs;
                }
                if ((i11 & 4) != 0) {
                    i10 = multiple.animationTransitionTimeMs;
                }
                return multiple.copy(list, j10, i10);
            }

            public final List<String> component1() {
                return this.hints;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final long getTextSwappingDelayMs() {
                return this.textSwappingDelayMs;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final int getAnimationTransitionTimeMs() {
                return this.animationTransitionTimeMs;
            }

            public final Multiple copy(List<String> hints, long textSwappingDelayMs, int animationTransitionTimeMs) {
                Intrinsics.checkNotNullParameter(hints, "hints");
                return new Multiple(hints, textSwappingDelayMs, animationTransitionTimeMs);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Multiple)) {
                    return false;
                }
                Multiple multiple = (Multiple) other;
                return Intrinsics.areEqual(this.hints, multiple.hints) && this.textSwappingDelayMs == multiple.textSwappingDelayMs && this.animationTransitionTimeMs == multiple.animationTransitionTimeMs;
            }

            public final int getAnimationTransitionTimeMs() {
                return this.animationTransitionTimeMs;
            }

            public final List<String> getHints() {
                return this.hints;
            }

            public final long getTextSwappingDelayMs() {
                return this.textSwappingDelayMs;
            }

            public int hashCode() {
                return (((this.hints.hashCode() * 31) + Long.hashCode(this.textSwappingDelayMs)) * 31) + Integer.hashCode(this.animationTransitionTimeMs);
            }

            public String toString() {
                return "Multiple(hints=" + this.hints + ", textSwappingDelayMs=" + this.textSwappingDelayMs + ", animationTransitionTimeMs=" + this.animationTransitionTimeMs + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Multiple(List<String> hints, long j10, int i10) {
                super(null);
                Intrinsics.checkNotNullParameter(hints, "hints");
                this.hints = hints;
                this.textSwappingDelayMs = j10;
                this.animationTransitionTimeMs = i10;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$SearchBarPlaceholder$Single;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$SearchBarPlaceholder;", "hint", "", "<init>", "(Ljava/lang/String;)V", "getHint", "()Ljava/lang/String;", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Single extends SearchBarPlaceholder {
            public static final int $stable = 0;
            private final String hint;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Single(String hint) {
                super(null);
                Intrinsics.checkNotNullParameter(hint, "hint");
                this.hint = hint;
            }

            public static /* synthetic */ Single copy$default(Single single, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = single.hint;
                }
                return single.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getHint() {
                return this.hint;
            }

            public final Single copy(String hint) {
                Intrinsics.checkNotNullParameter(hint, "hint");
                return new Single(hint);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Single) && Intrinsics.areEqual(this.hint, ((Single) other).hint);
            }

            public final String getHint() {
                return this.hint;
            }

            public int hashCode() {
                return this.hint.hashCode();
            }

            public String toString() {
                return "Single(hint=" + this.hint + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J7\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\tHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$SearchBarPlaceholder$Split;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$SearchBarPlaceholder;", "prefix", "", "suffixes", "", "textSwappingDelayMs", "", "animationTransitionTimeMs", "", "<init>", "(Ljava/lang/String;Ljava/util/List;JI)V", "getPrefix", "()Ljava/lang/String;", "getSuffixes", "()Ljava/util/List;", "getTextSwappingDelayMs", "()J", "getAnimationTransitionTimeMs", "()I", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Split extends SearchBarPlaceholder {
            public static final int $stable = 8;
            private final int animationTransitionTimeMs;
            private final String prefix;
            private final List<String> suffixes;
            private final long textSwappingDelayMs;

            public /* synthetic */ Split(String str, List list, long j10, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, list, (i11 & 4) != 0 ? 2000L : j10, (i11 & 8) != 0 ? p497q7.SFMiYa.REQUEST_CODE_SEND_FEEDBACK : i10);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Split copy$default(Split split, String str, List list, long j10, int i10, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    str = split.prefix;
                }
                if ((i11 & 2) != 0) {
                    list = split.suffixes;
                }
                if ((i11 & 4) != 0) {
                    j10 = split.textSwappingDelayMs;
                }
                if ((i11 & 8) != 0) {
                    i10 = split.animationTransitionTimeMs;
                }
                int i12 = i10;
                return split.copy(str, list, j10, i12);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getPrefix() {
                return this.prefix;
            }

            public final List<String> component2() {
                return this.suffixes;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final long getTextSwappingDelayMs() {
                return this.textSwappingDelayMs;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final int getAnimationTransitionTimeMs() {
                return this.animationTransitionTimeMs;
            }

            public final Split copy(String prefix, List<String> suffixes, long textSwappingDelayMs, int animationTransitionTimeMs) {
                Intrinsics.checkNotNullParameter(prefix, "prefix");
                Intrinsics.checkNotNullParameter(suffixes, "suffixes");
                return new Split(prefix, suffixes, textSwappingDelayMs, animationTransitionTimeMs);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Split)) {
                    return false;
                }
                Split split = (Split) other;
                return Intrinsics.areEqual(this.prefix, split.prefix) && Intrinsics.areEqual(this.suffixes, split.suffixes) && this.textSwappingDelayMs == split.textSwappingDelayMs && this.animationTransitionTimeMs == split.animationTransitionTimeMs;
            }

            public final int getAnimationTransitionTimeMs() {
                return this.animationTransitionTimeMs;
            }

            public final String getPrefix() {
                return this.prefix;
            }

            public final List<String> getSuffixes() {
                return this.suffixes;
            }

            public final long getTextSwappingDelayMs() {
                return this.textSwappingDelayMs;
            }

            public int hashCode() {
                return (((((this.prefix.hashCode() * 31) + this.suffixes.hashCode()) * 31) + Long.hashCode(this.textSwappingDelayMs)) * 31) + Integer.hashCode(this.animationTransitionTimeMs);
            }

            public String toString() {
                return "Split(prefix=" + this.prefix + ", suffixes=" + this.suffixes + ", textSwappingDelayMs=" + this.textSwappingDelayMs + ", animationTransitionTimeMs=" + this.animationTransitionTimeMs + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Split(String prefix, List<String> suffixes, long j10, int i10) {
                super(null);
                Intrinsics.checkNotNullParameter(prefix, "prefix");
                Intrinsics.checkNotNullParameter(suffixes, "suffixes");
                this.prefix = prefix;
                this.suffixes = suffixes;
                this.textSwappingDelayMs = j10;
                this.animationTransitionTimeMs = i10;
            }
        }

        public /* synthetic */ SearchBarPlaceholder(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private SearchBarPlaceholder() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001By\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0013HÆ\u0003J{\u00101\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÆ\u0001J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u000105HÖ\u0003J\t\u00106\u001a\u000207HÖ\u0001J\t\u00108\u001a\u00020\rHÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u00069"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Spacer;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "modifier", "Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "actions", "", "Lkotlinx/serialization/json/JsonElement;", "eventActions", "visibility", "Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "animation", "Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "id", "", "analytics", "Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "dataProvider", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "nudge", "Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;)V", "getModifier", "()Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "getActions", "()Ljava/util/List;", "getEventActions", "()Lkotlinx/serialization/json/JsonElement;", "getVisibility", "()Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "getAnimation", "()Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "getId", "()Ljava/lang/String;", "getAnalytics", "()Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "getDataProvider", "()Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "getNudge", "()Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Spacer extends LayoutComponent {
        public static final int $stable = 0;
        private final List<JsonElement> actions;
        private final AnalyticsConfig analytics;
        private final AnimationConfig animation;
        private final DataProviderConfig dataProvider;
        private final JsonElement eventActions;
        private final String id;
        private final ComponentModifier modifier;
        private final NudgeConfig nudge;
        private final VisibilityConfig visibility;

        public Spacer() {
            this(null, null, null, null, null, null, null, null, null, 511, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Spacer copy$default(Spacer spacer, ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                componentModifier = spacer.modifier;
            }
            if ((i10 & 2) != 0) {
                list = spacer.actions;
            }
            if ((i10 & 4) != 0) {
                jsonElement = spacer.eventActions;
            }
            if ((i10 & 8) != 0) {
                visibilityConfig = spacer.visibility;
            }
            if ((i10 & 16) != 0) {
                animationConfig = spacer.animation;
            }
            if ((i10 & 32) != 0) {
                str = spacer.id;
            }
            if ((i10 & 64) != 0) {
                analyticsConfig = spacer.analytics;
            }
            if ((i10 & 128) != 0) {
                dataProviderConfig = spacer.dataProvider;
            }
            if ((i10 & 256) != 0) {
                nudgeConfig = spacer.nudge;
            }
            DataProviderConfig dataProviderConfig2 = dataProviderConfig;
            NudgeConfig nudgeConfig2 = nudgeConfig;
            String str2 = str;
            AnalyticsConfig analyticsConfig2 = analyticsConfig;
            AnimationConfig animationConfig2 = animationConfig;
            JsonElement jsonElement2 = jsonElement;
            return spacer.copy(componentModifier, list, jsonElement2, visibilityConfig, animationConfig2, str2, analyticsConfig2, dataProviderConfig2, nudgeConfig2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ComponentModifier getModifier() {
            return this.modifier;
        }

        public final List<JsonElement> component2() {
            return this.actions;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JsonElement getEventActions() {
            return this.eventActions;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final VisibilityConfig getVisibility() {
            return this.visibility;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final AnimationConfig getAnimation() {
            return this.animation;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final Spacer copy(ComponentModifier modifier, List<? extends JsonElement> actions, JsonElement eventActions, VisibilityConfig visibility, AnimationConfig animation, String id2, AnalyticsConfig analytics, DataProviderConfig dataProvider, NudgeConfig nudge) {
            return new Spacer(modifier, actions, eventActions, visibility, animation, id2, analytics, dataProvider, nudge);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Spacer)) {
                return false;
            }
            Spacer spacer = (Spacer) other;
            return Intrinsics.areEqual(this.modifier, spacer.modifier) && Intrinsics.areEqual(this.actions, spacer.actions) && Intrinsics.areEqual(this.eventActions, spacer.eventActions) && Intrinsics.areEqual(this.visibility, spacer.visibility) && Intrinsics.areEqual(this.animation, spacer.animation) && Intrinsics.areEqual(this.id, spacer.id) && Intrinsics.areEqual(this.analytics, spacer.analytics) && Intrinsics.areEqual(this.dataProvider, spacer.dataProvider) && Intrinsics.areEqual(this.nudge, spacer.nudge);
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public List<JsonElement> getActions() {
            return this.actions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnimationConfig getAnimation() {
            return this.animation;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public JsonElement getEventActions() {
            return this.eventActions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public String getId() {
            return this.id;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public ComponentModifier getModifier() {
            return this.modifier;
        }

        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public VisibilityConfig getVisibility() {
            return this.visibility;
        }

        public int hashCode() {
            ComponentModifier componentModifier = this.modifier;
            int iHashCode = (componentModifier == null ? 0 : componentModifier.hashCode()) * 31;
            List<JsonElement> list = this.actions;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            JsonElement jsonElement = this.eventActions;
            int iHashCode3 = (iHashCode2 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
            VisibilityConfig visibilityConfig = this.visibility;
            int iHashCode4 = (iHashCode3 + (visibilityConfig == null ? 0 : visibilityConfig.hashCode())) * 31;
            AnimationConfig animationConfig = this.animation;
            int iHashCode5 = (iHashCode4 + (animationConfig == null ? 0 : animationConfig.hashCode())) * 31;
            String str = this.id;
            int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
            AnalyticsConfig analyticsConfig = this.analytics;
            int iHashCode7 = (iHashCode6 + (analyticsConfig == null ? 0 : analyticsConfig.hashCode())) * 31;
            DataProviderConfig dataProviderConfig = this.dataProvider;
            int iHashCode8 = (iHashCode7 + (dataProviderConfig == null ? 0 : dataProviderConfig.hashCode())) * 31;
            NudgeConfig nudgeConfig = this.nudge;
            return iHashCode8 + (nudgeConfig != null ? nudgeConfig.hashCode() : 0);
        }

        public String toString() {
            return "Spacer(modifier=" + this.modifier + ", actions=" + this.actions + ", eventActions=" + this.eventActions + ", visibility=" + this.visibility + ", animation=" + this.animation + ", id=" + this.id + ", analytics=" + this.analytics + ", dataProvider=" + this.dataProvider + ", nudge=" + this.nudge + ")";
        }

        public /* synthetic */ Spacer(ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : componentModifier, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : jsonElement, (i10 & 8) != 0 ? null : visibilityConfig, (i10 & 16) != 0 ? null : animationConfig, (i10 & 32) != 0 ? null : str, (i10 & 64) != 0 ? null : analyticsConfig, (i10 & 128) != 0 ? null : dataProviderConfig, (i10 & 256) != 0 ? null : nudgeConfig);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Spacer(ComponentModifier componentModifier, List<? extends JsonElement> list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig) {
            super(null);
            this.modifier = componentModifier;
            this.actions = list;
            this.eventActions = jsonElement;
            this.visibility = visibilityConfig;
            this.animation = animationConfig;
            this.id = str;
            this.analytics = analyticsConfig;
            this.dataProvider = dataProviderConfig;
            this.nudge = nudgeConfig;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bµ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0019\u0010\u001aJ\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00103\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\rHÆ\u0003J·\u0001\u0010@\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010A\u001a\u00020B2\b\u0010C\u001a\u0004\u0018\u00010DHÖ\u0003J\t\u0010E\u001a\u00020FHÖ\u0001J\t\u0010G\u001a\u00020\rHÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b-\u0010&R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b.\u0010&R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b/\u0010&R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b0\u0010&R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b1\u0010&¨\u0006H"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Switch;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "modifier", "Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "actions", "", "Lkotlinx/serialization/json/JsonElement;", "eventActions", "visibility", "Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "animation", "Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "id", "", "analytics", "Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "dataProvider", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "nudge", "Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "label", "checked", "stateKey", "value", p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getModifier", "()Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "getActions", "()Ljava/util/List;", "getEventActions", "()Lkotlinx/serialization/json/JsonElement;", "getVisibility", "()Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "getAnimation", "()Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "getId", "()Ljava/lang/String;", "getAnalytics", "()Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "getDataProvider", "()Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "getNudge", "()Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "getLabel", "getChecked", "getStateKey", "getValue", "getEnabled", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Switch extends LayoutComponent {
        public static final int $stable = 0;
        private final List<JsonElement> actions;
        private final AnalyticsConfig analytics;
        private final AnimationConfig animation;
        private final String checked;
        private final DataProviderConfig dataProvider;
        private final String enabled;
        private final JsonElement eventActions;
        private final String id;
        private final String label;
        private final ComponentModifier modifier;
        private final NudgeConfig nudge;
        private final String stateKey;
        private final String value;
        private final VisibilityConfig visibility;

        public Switch() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ComponentModifier getModifier() {
            return this.modifier;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getChecked() {
            return this.checked;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getStateKey() {
            return this.stateKey;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getEnabled() {
            return this.enabled;
        }

        public final List<JsonElement> component2() {
            return this.actions;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JsonElement getEventActions() {
            return this.eventActions;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final VisibilityConfig getVisibility() {
            return this.visibility;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final AnimationConfig getAnimation() {
            return this.animation;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final Switch copy(ComponentModifier modifier, List<? extends JsonElement> actions, JsonElement eventActions, VisibilityConfig visibility, AnimationConfig animation, String id2, AnalyticsConfig analytics, DataProviderConfig dataProvider, NudgeConfig nudge, String label, String checked, String stateKey, String value, String enabled) {
            return new Switch(modifier, actions, eventActions, visibility, animation, id2, analytics, dataProvider, nudge, label, checked, stateKey, value, enabled);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Switch)) {
                return false;
            }
            Switch r10 = (Switch) other;
            return Intrinsics.areEqual(this.modifier, r10.modifier) && Intrinsics.areEqual(this.actions, r10.actions) && Intrinsics.areEqual(this.eventActions, r10.eventActions) && Intrinsics.areEqual(this.visibility, r10.visibility) && Intrinsics.areEqual(this.animation, r10.animation) && Intrinsics.areEqual(this.id, r10.id) && Intrinsics.areEqual(this.analytics, r10.analytics) && Intrinsics.areEqual(this.dataProvider, r10.dataProvider) && Intrinsics.areEqual(this.nudge, r10.nudge) && Intrinsics.areEqual(this.label, r10.label) && Intrinsics.areEqual(this.checked, r10.checked) && Intrinsics.areEqual(this.stateKey, r10.stateKey) && Intrinsics.areEqual(this.value, r10.value) && Intrinsics.areEqual(this.enabled, r10.enabled);
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public List<JsonElement> getActions() {
            return this.actions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnimationConfig getAnimation() {
            return this.animation;
        }

        public final String getChecked() {
            return this.checked;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        public final String getEnabled() {
            return this.enabled;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public JsonElement getEventActions() {
            return this.eventActions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public String getId() {
            return this.id;
        }

        public final String getLabel() {
            return this.label;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public ComponentModifier getModifier() {
            return this.modifier;
        }

        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final String getStateKey() {
            return this.stateKey;
        }

        public final String getValue() {
            return this.value;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public VisibilityConfig getVisibility() {
            return this.visibility;
        }

        public int hashCode() {
            ComponentModifier componentModifier = this.modifier;
            int iHashCode = (componentModifier == null ? 0 : componentModifier.hashCode()) * 31;
            List<JsonElement> list = this.actions;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            JsonElement jsonElement = this.eventActions;
            int iHashCode3 = (iHashCode2 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
            VisibilityConfig visibilityConfig = this.visibility;
            int iHashCode4 = (iHashCode3 + (visibilityConfig == null ? 0 : visibilityConfig.hashCode())) * 31;
            AnimationConfig animationConfig = this.animation;
            int iHashCode5 = (iHashCode4 + (animationConfig == null ? 0 : animationConfig.hashCode())) * 31;
            String str = this.id;
            int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
            AnalyticsConfig analyticsConfig = this.analytics;
            int iHashCode7 = (iHashCode6 + (analyticsConfig == null ? 0 : analyticsConfig.hashCode())) * 31;
            DataProviderConfig dataProviderConfig = this.dataProvider;
            int iHashCode8 = (iHashCode7 + (dataProviderConfig == null ? 0 : dataProviderConfig.hashCode())) * 31;
            NudgeConfig nudgeConfig = this.nudge;
            int iHashCode9 = (iHashCode8 + (nudgeConfig == null ? 0 : nudgeConfig.hashCode())) * 31;
            String str2 = this.label;
            int iHashCode10 = (iHashCode9 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.checked;
            int iHashCode11 = (iHashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.stateKey;
            int iHashCode12 = (iHashCode11 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.value;
            int iHashCode13 = (iHashCode12 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.enabled;
            return iHashCode13 + (str6 != null ? str6.hashCode() : 0);
        }

        public String toString() {
            return "Switch(modifier=" + this.modifier + ", actions=" + this.actions + ", eventActions=" + this.eventActions + ", visibility=" + this.visibility + ", animation=" + this.animation + ", id=" + this.id + ", analytics=" + this.analytics + ", dataProvider=" + this.dataProvider + ", nudge=" + this.nudge + ", label=" + this.label + ", checked=" + this.checked + ", stateKey=" + this.stateKey + ", value=" + this.value + ", enabled=" + this.enabled + ")";
        }

        public /* synthetic */ Switch(ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, String str2, String str3, String str4, String str5, String str6, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : componentModifier, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : jsonElement, (i10 & 8) != 0 ? null : visibilityConfig, (i10 & 16) != 0 ? null : animationConfig, (i10 & 32) != 0 ? null : str, (i10 & 64) != 0 ? null : analyticsConfig, (i10 & 128) != 0 ? null : dataProviderConfig, (i10 & 256) != 0 ? null : nudgeConfig, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str2, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str3, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str4, (i10 & 4096) != 0 ? null : str5, (i10 & 8192) != 0 ? null : str6);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Switch(ComponentModifier componentModifier, List<? extends JsonElement> list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, String str2, String str3, String str4, String str5, String str6) {
            super(null);
            this.modifier = componentModifier;
            this.actions = list;
            this.eventActions = jsonElement;
            this.visibility = visibilityConfig;
            this.animation = animationConfig;
            this.id = str;
            this.analytics = analyticsConfig;
            this.dataProvider = dataProviderConfig;
            this.nudge = nudgeConfig;
            this.label = str2;
            this.checked = str3;
            this.stateKey = str4;
            this.value = str5;
            this.enabled = str6;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B¥\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\u0005\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\r\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0004\b\u0017\u0010\u0018J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000f\u00107\u001a\b\u0012\u0004\u0012\u00020\r0\u0005HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005HÆ\u0003J§\u0001\u0010:\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\r2\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005HÆ\u0001J\u0013\u0010;\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010>HÖ\u0003J\t\u0010?\u001a\u00020@HÖ\u0001J\t\u0010A\u001a\u00020\rHÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001cR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b,\u0010$R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001c¨\u0006B"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Tabs;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "modifier", "Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "actions", "", "Lkotlinx/serialization/json/JsonElement;", "eventActions", "visibility", "Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "animation", "Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "id", "", "analytics", "Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "dataProvider", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "nudge", "Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "tabs", "selectedIndex", "content", "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "getModifier", "()Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "getActions", "()Ljava/util/List;", "getEventActions", "()Lkotlinx/serialization/json/JsonElement;", "getVisibility", "()Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "getAnimation", "()Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "getId", "()Ljava/lang/String;", "getAnalytics", "()Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "getDataProvider", "()Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "getNudge", "()Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "getTabs", "getSelectedIndex", "getContent", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Tabs extends LayoutComponent {
        public static final int $stable = 0;
        private final List<JsonElement> actions;
        private final AnalyticsConfig analytics;
        private final AnimationConfig animation;
        private final List<LayoutComponent> content;
        private final DataProviderConfig dataProvider;
        private final JsonElement eventActions;
        private final String id;
        private final ComponentModifier modifier;
        private final NudgeConfig nudge;
        private final String selectedIndex;
        private final List<String> tabs;
        private final VisibilityConfig visibility;

        public Tabs() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Tabs copy$default(Tabs tabs, ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, List list2, String str2, List list3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                componentModifier = tabs.modifier;
            }
            if ((i10 & 2) != 0) {
                list = tabs.actions;
            }
            if ((i10 & 4) != 0) {
                jsonElement = tabs.eventActions;
            }
            if ((i10 & 8) != 0) {
                visibilityConfig = tabs.visibility;
            }
            if ((i10 & 16) != 0) {
                animationConfig = tabs.animation;
            }
            if ((i10 & 32) != 0) {
                str = tabs.id;
            }
            if ((i10 & 64) != 0) {
                analyticsConfig = tabs.analytics;
            }
            if ((i10 & 128) != 0) {
                dataProviderConfig = tabs.dataProvider;
            }
            if ((i10 & 256) != 0) {
                nudgeConfig = tabs.nudge;
            }
            if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                list2 = tabs.tabs;
            }
            if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                str2 = tabs.selectedIndex;
            }
            if ((i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                list3 = tabs.content;
            }
            String str3 = str2;
            List list4 = list3;
            NudgeConfig nudgeConfig2 = nudgeConfig;
            List list5 = list2;
            AnalyticsConfig analyticsConfig2 = analyticsConfig;
            DataProviderConfig dataProviderConfig2 = dataProviderConfig;
            AnimationConfig animationConfig2 = animationConfig;
            String str4 = str;
            return tabs.copy(componentModifier, list, jsonElement, visibilityConfig, animationConfig2, str4, analyticsConfig2, dataProviderConfig2, nudgeConfig2, list5, str3, list4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ComponentModifier getModifier() {
            return this.modifier;
        }

        public final List<String> component10() {
            return this.tabs;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getSelectedIndex() {
            return this.selectedIndex;
        }

        public final List<LayoutComponent> component12() {
            return this.content;
        }

        public final List<JsonElement> component2() {
            return this.actions;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JsonElement getEventActions() {
            return this.eventActions;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final VisibilityConfig getVisibility() {
            return this.visibility;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final AnimationConfig getAnimation() {
            return this.animation;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final Tabs copy(ComponentModifier modifier, List<? extends JsonElement> actions, JsonElement eventActions, VisibilityConfig visibility, AnimationConfig animation, String id2, AnalyticsConfig analytics, DataProviderConfig dataProvider, NudgeConfig nudge, List<String> tabs, String selectedIndex, List<? extends LayoutComponent> content) {
            Intrinsics.checkNotNullParameter(tabs, "tabs");
            Intrinsics.checkNotNullParameter(content, "content");
            return new Tabs(modifier, actions, eventActions, visibility, animation, id2, analytics, dataProvider, nudge, tabs, selectedIndex, content);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Tabs)) {
                return false;
            }
            Tabs tabs = (Tabs) other;
            return Intrinsics.areEqual(this.modifier, tabs.modifier) && Intrinsics.areEqual(this.actions, tabs.actions) && Intrinsics.areEqual(this.eventActions, tabs.eventActions) && Intrinsics.areEqual(this.visibility, tabs.visibility) && Intrinsics.areEqual(this.animation, tabs.animation) && Intrinsics.areEqual(this.id, tabs.id) && Intrinsics.areEqual(this.analytics, tabs.analytics) && Intrinsics.areEqual(this.dataProvider, tabs.dataProvider) && Intrinsics.areEqual(this.nudge, tabs.nudge) && Intrinsics.areEqual(this.tabs, tabs.tabs) && Intrinsics.areEqual(this.selectedIndex, tabs.selectedIndex) && Intrinsics.areEqual(this.content, tabs.content);
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public List<JsonElement> getActions() {
            return this.actions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnimationConfig getAnimation() {
            return this.animation;
        }

        public final List<LayoutComponent> getContent() {
            return this.content;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public JsonElement getEventActions() {
            return this.eventActions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public String getId() {
            return this.id;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public ComponentModifier getModifier() {
            return this.modifier;
        }

        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final String getSelectedIndex() {
            return this.selectedIndex;
        }

        public final List<String> getTabs() {
            return this.tabs;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public VisibilityConfig getVisibility() {
            return this.visibility;
        }

        public int hashCode() {
            ComponentModifier componentModifier = this.modifier;
            int iHashCode = (componentModifier == null ? 0 : componentModifier.hashCode()) * 31;
            List<JsonElement> list = this.actions;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            JsonElement jsonElement = this.eventActions;
            int iHashCode3 = (iHashCode2 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
            VisibilityConfig visibilityConfig = this.visibility;
            int iHashCode4 = (iHashCode3 + (visibilityConfig == null ? 0 : visibilityConfig.hashCode())) * 31;
            AnimationConfig animationConfig = this.animation;
            int iHashCode5 = (iHashCode4 + (animationConfig == null ? 0 : animationConfig.hashCode())) * 31;
            String str = this.id;
            int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
            AnalyticsConfig analyticsConfig = this.analytics;
            int iHashCode7 = (iHashCode6 + (analyticsConfig == null ? 0 : analyticsConfig.hashCode())) * 31;
            DataProviderConfig dataProviderConfig = this.dataProvider;
            int iHashCode8 = (iHashCode7 + (dataProviderConfig == null ? 0 : dataProviderConfig.hashCode())) * 31;
            NudgeConfig nudgeConfig = this.nudge;
            int iHashCode9 = (((iHashCode8 + (nudgeConfig == null ? 0 : nudgeConfig.hashCode())) * 31) + this.tabs.hashCode()) * 31;
            String str2 = this.selectedIndex;
            return ((iHashCode9 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.content.hashCode();
        }

        public String toString() {
            return "Tabs(modifier=" + this.modifier + ", actions=" + this.actions + ", eventActions=" + this.eventActions + ", visibility=" + this.visibility + ", animation=" + this.animation + ", id=" + this.id + ", analytics=" + this.analytics + ", dataProvider=" + this.dataProvider + ", nudge=" + this.nudge + ", tabs=" + this.tabs + ", selectedIndex=" + this.selectedIndex + ", content=" + this.content + ")";
        }

        public /* synthetic */ Tabs(ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, List list2, String str2, List list3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : componentModifier, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : jsonElement, (i10 & 8) != 0 ? null : visibilityConfig, (i10 & 16) != 0 ? null : animationConfig, (i10 & 32) != 0 ? null : str, (i10 & 64) != 0 ? null : analyticsConfig, (i10 & 128) != 0 ? null : dataProviderConfig, (i10 & 256) != 0 ? null : nudgeConfig, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? CollectionsKt.emptyList() : list2, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str2, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? CollectionsKt.emptyList() : list3);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Tabs(ComponentModifier componentModifier, List<? extends JsonElement> list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, List<String> tabs, String str2, List<? extends LayoutComponent> content) {
            super(null);
            Intrinsics.checkNotNullParameter(tabs, "tabs");
            Intrinsics.checkNotNullParameter(content, "content");
            this.modifier = componentModifier;
            this.actions = list;
            this.eventActions = jsonElement;
            this.visibility = visibilityConfig;
            this.animation = animationConfig;
            this.id = str;
            this.analytics = analyticsConfig;
            this.dataProvider = dataProviderConfig;
            this.nudge = nudgeConfig;
            this.tabs = tabs;
            this.selectedIndex = str2;
            this.content = content;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010$\n\u0002\bM\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001Bå\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\r\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\r\u0012\u0016\b\u0002\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010+¢\u0006\u0004\b,\u0010-J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010[\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\t\u0010b\u001a\u00020\u0013HÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\t\u0010d\u001a\u00020\rHÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\u0010\u0010f\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0002\u0010FJ\u000b\u0010g\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010i\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0010\u0010k\u001a\u0004\u0018\u00010 HÆ\u0003¢\u0006\u0002\u0010MJ\u000b\u0010l\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0010\u0010m\u001a\u0004\u0018\u00010 HÆ\u0003¢\u0006\u0002\u0010MJ\u000b\u0010n\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010p\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0010\u0010q\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0002\u0010FJ\u000b\u0010r\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010s\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010t\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0017\u0010u\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010+HÆ\u0003Jì\u0002\u0010v\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\r2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\r2\u0016\b\u0002\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010+HÆ\u0001¢\u0006\u0002\u0010wJ\u0013\u0010x\u001a\u00020y2\b\u0010z\u001a\u0004\u0018\u00010{HÖ\u0003J\t\u0010|\u001a\u00020\u001aHÖ\u0001J\t\u0010}\u001a\u00020\rHÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0014\u0010\u0012\u001a\u00020\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR\u0011\u0010\u0016\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\bB\u00109R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\n\n\u0002\u0010G\u001a\u0004\bE\u0010FR\u0013\u0010\u001b\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bH\u00109R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bI\u00109R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bJ\u00109R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bK\u00109R\u0015\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\n\n\u0002\u0010N\u001a\u0004\bL\u0010MR\u0013\u0010!\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bO\u00109R\u0015\u0010\"\u001a\u0004\u0018\u00010 ¢\u0006\n\n\u0002\u0010N\u001a\u0004\bP\u0010MR\u0013\u0010#\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bQ\u00109R\u0013\u0010$\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bR\u00109R\u0013\u0010%\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bS\u00109R\u0015\u0010&\u001a\u0004\u0018\u00010\u001a¢\u0006\n\n\u0002\u0010G\u001a\u0004\bT\u0010FR\u0013\u0010'\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bU\u00109R\u0013\u0010(\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bV\u00109R\u0013\u0010)\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bW\u00109R\u001f\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010+¢\u0006\b\n\u0000\u001a\u0004\bX\u0010Y¨\u0006~"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Text;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "modifier", "Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "actions", "", "Lkotlinx/serialization/json/JsonElement;", "eventActions", "visibility", "Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "animation", "Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "id", "", "analytics", "Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "dataProvider", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "transitions", "Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;", "nudge", "Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "content", "font", "Lcom/paytm/sprint/sdk/sdui/engine/FontConfig;", "fontSize", "", "fontSizeBind", "fontWeight", "fontFamily", "fontStyle", "letterSpacing", "", "letterSpacingBind", "lineHeight", "lineHeightBind", "color", "textAlign", "maxLines", "overflow", "style", "textDecoration", "bindings", "", "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/FontConfig;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getModifier", "()Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "getActions", "()Ljava/util/List;", "getEventActions", "()Lkotlinx/serialization/json/JsonElement;", "getVisibility", "()Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "getAnimation", "()Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "getId", "()Ljava/lang/String;", "getAnalytics", "()Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "getDataProvider", "()Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "getTransitions", "()Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;", "getNudge", "()Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "getContent", "getFont", "()Lcom/paytm/sprint/sdk/sdui/engine/FontConfig;", "getFontSize", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getFontSizeBind", "getFontWeight", "getFontFamily", "getFontStyle", "getLetterSpacing", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getLetterSpacingBind", "getLineHeight", "getLineHeightBind", "getColor", "getTextAlign", "getMaxLines", "getOverflow", "getStyle", "getTextDecoration", "getBindings", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "copy", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/FontConfig;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Text;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Text extends LayoutComponent {
        public static final int $stable = 0;
        private final List<JsonElement> actions;
        private final AnalyticsConfig analytics;
        private final AnimationConfig animation;
        private final Map<String, String> bindings;
        private final String color;
        private final String content;
        private final DataProviderConfig dataProvider;
        private final JsonElement eventActions;
        private final FontConfig font;
        private final String fontFamily;
        private final Integer fontSize;
        private final String fontSizeBind;
        private final String fontStyle;
        private final String fontWeight;
        private final String id;
        private final Float letterSpacing;
        private final String letterSpacingBind;
        private final Float lineHeight;
        private final String lineHeightBind;
        private final Integer maxLines;
        private final ComponentModifier modifier;
        private final NudgeConfig nudge;
        private final String overflow;
        private final String style;
        private final String textAlign;
        private final String textDecoration;
        private final TransitionList transitions;
        private final VisibilityConfig visibility;

        public Text() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 268435455, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Text copy$default(Text text, ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, TransitionList transitionList, NudgeConfig nudgeConfig, String str2, FontConfig fontConfig, Integer num, String str3, String str4, String str5, String str6, Float f10, String str7, Float f11, String str8, String str9, String str10, Integer num2, String str11, String str12, String str13, Map map, int i10, Object obj) {
            Map map2;
            String str14;
            ComponentModifier componentModifier2 = (i10 & 1) != 0 ? text.modifier : componentModifier;
            List list2 = (i10 & 2) != 0 ? text.actions : list;
            JsonElement jsonElement2 = (i10 & 4) != 0 ? text.eventActions : jsonElement;
            VisibilityConfig visibilityConfig2 = (i10 & 8) != 0 ? text.visibility : visibilityConfig;
            AnimationConfig animationConfig2 = (i10 & 16) != 0 ? text.animation : animationConfig;
            String str15 = (i10 & 32) != 0 ? text.id : str;
            AnalyticsConfig analyticsConfig2 = (i10 & 64) != 0 ? text.analytics : analyticsConfig;
            DataProviderConfig dataProviderConfig2 = (i10 & 128) != 0 ? text.dataProvider : dataProviderConfig;
            TransitionList transitionList2 = (i10 & 256) != 0 ? text.transitions : transitionList;
            NudgeConfig nudgeConfig2 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? text.nudge : nudgeConfig;
            String str16 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? text.content : str2;
            FontConfig fontConfig2 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? text.font : fontConfig;
            Integer num3 = (i10 & 4096) != 0 ? text.fontSize : num;
            String str17 = (i10 & 8192) != 0 ? text.fontSizeBind : str3;
            ComponentModifier componentModifier3 = componentModifier2;
            String str18 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? text.fontWeight : str4;
            String str19 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? text.fontFamily : str5;
            String str20 = (i10 & 65536) != 0 ? text.fontStyle : str6;
            Float f12 = (i10 & 131072) != 0 ? text.letterSpacing : f10;
            String str21 = (i10 & 262144) != 0 ? text.letterSpacingBind : str7;
            Float f13 = (i10 & 524288) != 0 ? text.lineHeight : f11;
            String str22 = (i10 & 1048576) != 0 ? text.lineHeightBind : str8;
            String str23 = (i10 & 2097152) != 0 ? text.color : str9;
            String str24 = (i10 & 4194304) != 0 ? text.textAlign : str10;
            Integer num4 = (i10 & 8388608) != 0 ? text.maxLines : num2;
            String str25 = (i10 & 16777216) != 0 ? text.overflow : str11;
            String str26 = (i10 & 33554432) != 0 ? text.style : str12;
            String str27 = (i10 & 67108864) != 0 ? text.textDecoration : str13;
            if ((i10 & 134217728) != 0) {
                str14 = str27;
                map2 = text.bindings;
            } else {
                map2 = map;
                str14 = str27;
            }
            return text.copy(componentModifier3, list2, jsonElement2, visibilityConfig2, animationConfig2, str15, analyticsConfig2, dataProviderConfig2, transitionList2, nudgeConfig2, str16, fontConfig2, num3, str17, str18, str19, str20, f12, str21, f13, str22, str23, str24, num4, str25, str26, str14, map2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ComponentModifier getModifier() {
            return this.modifier;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getContent() {
            return this.content;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final FontConfig getFont() {
            return this.font;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final Integer getFontSize() {
            return this.fontSize;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getFontSizeBind() {
            return this.fontSizeBind;
        }

        /* JADX INFO: renamed from: component15, reason: from getter */
        public final String getFontWeight() {
            return this.fontWeight;
        }

        /* JADX INFO: renamed from: component16, reason: from getter */
        public final String getFontFamily() {
            return this.fontFamily;
        }

        /* JADX INFO: renamed from: component17, reason: from getter */
        public final String getFontStyle() {
            return this.fontStyle;
        }

        /* JADX INFO: renamed from: component18, reason: from getter */
        public final Float getLetterSpacing() {
            return this.letterSpacing;
        }

        /* JADX INFO: renamed from: component19, reason: from getter */
        public final String getLetterSpacingBind() {
            return this.letterSpacingBind;
        }

        public final List<JsonElement> component2() {
            return this.actions;
        }

        /* JADX INFO: renamed from: component20, reason: from getter */
        public final Float getLineHeight() {
            return this.lineHeight;
        }

        /* JADX INFO: renamed from: component21, reason: from getter */
        public final String getLineHeightBind() {
            return this.lineHeightBind;
        }

        /* JADX INFO: renamed from: component22, reason: from getter */
        public final String getColor() {
            return this.color;
        }

        /* JADX INFO: renamed from: component23, reason: from getter */
        public final String getTextAlign() {
            return this.textAlign;
        }

        /* JADX INFO: renamed from: component24, reason: from getter */
        public final Integer getMaxLines() {
            return this.maxLines;
        }

        /* JADX INFO: renamed from: component25, reason: from getter */
        public final String getOverflow() {
            return this.overflow;
        }

        /* JADX INFO: renamed from: component26, reason: from getter */
        public final String getStyle() {
            return this.style;
        }

        /* JADX INFO: renamed from: component27, reason: from getter */
        public final String getTextDecoration() {
            return this.textDecoration;
        }

        public final Map<String, String> component28() {
            return this.bindings;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JsonElement getEventActions() {
            return this.eventActions;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final VisibilityConfig getVisibility() {
            return this.visibility;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final AnimationConfig getAnimation() {
            return this.animation;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final TransitionList getTransitions() {
            return this.transitions;
        }

        public final Text copy(ComponentModifier modifier, List<? extends JsonElement> actions, JsonElement eventActions, VisibilityConfig visibility, AnimationConfig animation, String id2, AnalyticsConfig analytics, DataProviderConfig dataProvider, TransitionList transitions, NudgeConfig nudge, String content, FontConfig font, Integer fontSize, String fontSizeBind, String fontWeight, String fontFamily, String fontStyle, Float letterSpacing, String letterSpacingBind, Float lineHeight, String lineHeightBind, String color, String textAlign, Integer maxLines, String overflow, String style, String textDecoration, Map<String, String> bindings) {
            Intrinsics.checkNotNullParameter(transitions, "transitions");
            Intrinsics.checkNotNullParameter(content, "content");
            return new Text(modifier, actions, eventActions, visibility, animation, id2, analytics, dataProvider, transitions, nudge, content, font, fontSize, fontSizeBind, fontWeight, fontFamily, fontStyle, letterSpacing, letterSpacingBind, lineHeight, lineHeightBind, color, textAlign, maxLines, overflow, style, textDecoration, bindings);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Text)) {
                return false;
            }
            Text text = (Text) other;
            return Intrinsics.areEqual(this.modifier, text.modifier) && Intrinsics.areEqual(this.actions, text.actions) && Intrinsics.areEqual(this.eventActions, text.eventActions) && Intrinsics.areEqual(this.visibility, text.visibility) && Intrinsics.areEqual(this.animation, text.animation) && Intrinsics.areEqual(this.id, text.id) && Intrinsics.areEqual(this.analytics, text.analytics) && Intrinsics.areEqual(this.dataProvider, text.dataProvider) && Intrinsics.areEqual(this.transitions, text.transitions) && Intrinsics.areEqual(this.nudge, text.nudge) && Intrinsics.areEqual(this.content, text.content) && Intrinsics.areEqual(this.font, text.font) && Intrinsics.areEqual(this.fontSize, text.fontSize) && Intrinsics.areEqual(this.fontSizeBind, text.fontSizeBind) && Intrinsics.areEqual(this.fontWeight, text.fontWeight) && Intrinsics.areEqual(this.fontFamily, text.fontFamily) && Intrinsics.areEqual(this.fontStyle, text.fontStyle) && Intrinsics.areEqual((Object) this.letterSpacing, (Object) text.letterSpacing) && Intrinsics.areEqual(this.letterSpacingBind, text.letterSpacingBind) && Intrinsics.areEqual((Object) this.lineHeight, (Object) text.lineHeight) && Intrinsics.areEqual(this.lineHeightBind, text.lineHeightBind) && Intrinsics.areEqual(this.color, text.color) && Intrinsics.areEqual(this.textAlign, text.textAlign) && Intrinsics.areEqual(this.maxLines, text.maxLines) && Intrinsics.areEqual(this.overflow, text.overflow) && Intrinsics.areEqual(this.style, text.style) && Intrinsics.areEqual(this.textDecoration, text.textDecoration) && Intrinsics.areEqual(this.bindings, text.bindings);
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public List<JsonElement> getActions() {
            return this.actions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnimationConfig getAnimation() {
            return this.animation;
        }

        public final Map<String, String> getBindings() {
            return this.bindings;
        }

        public final String getColor() {
            return this.color;
        }

        public final String getContent() {
            return this.content;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public JsonElement getEventActions() {
            return this.eventActions;
        }

        public final FontConfig getFont() {
            return this.font;
        }

        public final String getFontFamily() {
            return this.fontFamily;
        }

        public final Integer getFontSize() {
            return this.fontSize;
        }

        public final String getFontSizeBind() {
            return this.fontSizeBind;
        }

        public final String getFontStyle() {
            return this.fontStyle;
        }

        public final String getFontWeight() {
            return this.fontWeight;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public String getId() {
            return this.id;
        }

        public final Float getLetterSpacing() {
            return this.letterSpacing;
        }

        public final String getLetterSpacingBind() {
            return this.letterSpacingBind;
        }

        public final Float getLineHeight() {
            return this.lineHeight;
        }

        public final String getLineHeightBind() {
            return this.lineHeightBind;
        }

        public final Integer getMaxLines() {
            return this.maxLines;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public ComponentModifier getModifier() {
            return this.modifier;
        }

        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final String getOverflow() {
            return this.overflow;
        }

        public final String getStyle() {
            return this.style;
        }

        public final String getTextAlign() {
            return this.textAlign;
        }

        public final String getTextDecoration() {
            return this.textDecoration;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public TransitionList getTransitions() {
            return this.transitions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public VisibilityConfig getVisibility() {
            return this.visibility;
        }

        public int hashCode() {
            ComponentModifier componentModifier = this.modifier;
            int iHashCode = (componentModifier == null ? 0 : componentModifier.hashCode()) * 31;
            List<JsonElement> list = this.actions;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            JsonElement jsonElement = this.eventActions;
            int iHashCode3 = (iHashCode2 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
            VisibilityConfig visibilityConfig = this.visibility;
            int iHashCode4 = (iHashCode3 + (visibilityConfig == null ? 0 : visibilityConfig.hashCode())) * 31;
            AnimationConfig animationConfig = this.animation;
            int iHashCode5 = (iHashCode4 + (animationConfig == null ? 0 : animationConfig.hashCode())) * 31;
            String str = this.id;
            int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
            AnalyticsConfig analyticsConfig = this.analytics;
            int iHashCode7 = (iHashCode6 + (analyticsConfig == null ? 0 : analyticsConfig.hashCode())) * 31;
            DataProviderConfig dataProviderConfig = this.dataProvider;
            int iHashCode8 = (((iHashCode7 + (dataProviderConfig == null ? 0 : dataProviderConfig.hashCode())) * 31) + this.transitions.hashCode()) * 31;
            NudgeConfig nudgeConfig = this.nudge;
            int iHashCode9 = (((iHashCode8 + (nudgeConfig == null ? 0 : nudgeConfig.hashCode())) * 31) + this.content.hashCode()) * 31;
            FontConfig fontConfig = this.font;
            int iHashCode10 = (iHashCode9 + (fontConfig == null ? 0 : fontConfig.hashCode())) * 31;
            Integer num = this.fontSize;
            int iHashCode11 = (iHashCode10 + (num == null ? 0 : num.hashCode())) * 31;
            String str2 = this.fontSizeBind;
            int iHashCode12 = (iHashCode11 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.fontWeight;
            int iHashCode13 = (iHashCode12 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.fontFamily;
            int iHashCode14 = (iHashCode13 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.fontStyle;
            int iHashCode15 = (iHashCode14 + (str5 == null ? 0 : str5.hashCode())) * 31;
            Float f10 = this.letterSpacing;
            int iHashCode16 = (iHashCode15 + (f10 == null ? 0 : f10.hashCode())) * 31;
            String str6 = this.letterSpacingBind;
            int iHashCode17 = (iHashCode16 + (str6 == null ? 0 : str6.hashCode())) * 31;
            Float f11 = this.lineHeight;
            int iHashCode18 = (iHashCode17 + (f11 == null ? 0 : f11.hashCode())) * 31;
            String str7 = this.lineHeightBind;
            int iHashCode19 = (iHashCode18 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.color;
            int iHashCode20 = (iHashCode19 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.textAlign;
            int iHashCode21 = (iHashCode20 + (str9 == null ? 0 : str9.hashCode())) * 31;
            Integer num2 = this.maxLines;
            int iHashCode22 = (iHashCode21 + (num2 == null ? 0 : num2.hashCode())) * 31;
            String str10 = this.overflow;
            int iHashCode23 = (iHashCode22 + (str10 == null ? 0 : str10.hashCode())) * 31;
            String str11 = this.style;
            int iHashCode24 = (iHashCode23 + (str11 == null ? 0 : str11.hashCode())) * 31;
            String str12 = this.textDecoration;
            int iHashCode25 = (iHashCode24 + (str12 == null ? 0 : str12.hashCode())) * 31;
            Map<String, String> map = this.bindings;
            return iHashCode25 + (map != null ? map.hashCode() : 0);
        }

        public String toString() {
            return "Text(modifier=" + this.modifier + ", actions=" + this.actions + ", eventActions=" + this.eventActions + ", visibility=" + this.visibility + ", animation=" + this.animation + ", id=" + this.id + ", analytics=" + this.analytics + ", dataProvider=" + this.dataProvider + ", transitions=" + this.transitions + ", nudge=" + this.nudge + ", content=" + this.content + ", font=" + this.font + ", fontSize=" + this.fontSize + ", fontSizeBind=" + this.fontSizeBind + ", fontWeight=" + this.fontWeight + ", fontFamily=" + this.fontFamily + ", fontStyle=" + this.fontStyle + ", letterSpacing=" + this.letterSpacing + ", letterSpacingBind=" + this.letterSpacingBind + ", lineHeight=" + this.lineHeight + ", lineHeightBind=" + this.lineHeightBind + ", color=" + this.color + ", textAlign=" + this.textAlign + ", maxLines=" + this.maxLines + ", overflow=" + this.overflow + ", style=" + this.style + ", textDecoration=" + this.textDecoration + ", bindings=" + this.bindings + ")";
        }

        public /* synthetic */ Text(ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, TransitionList transitionList, NudgeConfig nudgeConfig, String str2, FontConfig fontConfig, Integer num, String str3, String str4, String str5, String str6, Float f10, String str7, Float f11, String str8, String str9, String str10, Integer num2, String str11, String str12, String str13, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : componentModifier, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : jsonElement, (i10 & 8) != 0 ? null : visibilityConfig, (i10 & 16) != 0 ? null : animationConfig, (i10 & 32) != 0 ? null : str, (i10 & 64) != 0 ? null : analyticsConfig, (i10 & 128) != 0 ? null : dataProviderConfig, (i10 & 256) != 0 ? TransitionList.INSTANCE.getEMPTY() : transitionList, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : nudgeConfig, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? "" : str2, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : fontConfig, (i10 & 4096) != 0 ? null : num, (i10 & 8192) != 0 ? null : str3, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str4, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str5, (i10 & 65536) != 0 ? null : str6, (i10 & 131072) != 0 ? null : f10, (i10 & 262144) != 0 ? null : str7, (i10 & 524288) != 0 ? null : f11, (i10 & 1048576) != 0 ? null : str8, (i10 & 2097152) != 0 ? null : str9, (i10 & 4194304) != 0 ? null : str10, (i10 & 8388608) != 0 ? null : num2, (i10 & 16777216) != 0 ? null : str11, (i10 & 33554432) != 0 ? null : str12, (i10 & 67108864) != 0 ? null : str13, (i10 & 134217728) != 0 ? null : map);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Text(ComponentModifier componentModifier, List<? extends JsonElement> list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, TransitionList transitions, NudgeConfig nudgeConfig, String content, FontConfig fontConfig, Integer num, String str2, String str3, String str4, String str5, Float f10, String str6, Float f11, String str7, String str8, String str9, Integer num2, String str10, String str11, String str12, Map<String, String> map) {
            super(null);
            Intrinsics.checkNotNullParameter(transitions, "transitions");
            Intrinsics.checkNotNullParameter(content, "content");
            this.modifier = componentModifier;
            this.actions = list;
            this.eventActions = jsonElement;
            this.visibility = visibilityConfig;
            this.animation = animationConfig;
            this.id = str;
            this.analytics = analyticsConfig;
            this.dataProvider = dataProviderConfig;
            this.transitions = transitions;
            this.nudge = nudgeConfig;
            this.content = content;
            this.font = fontConfig;
            this.fontSize = num;
            this.fontSizeBind = str2;
            this.fontWeight = str3;
            this.fontFamily = str4;
            this.fontStyle = str5;
            this.letterSpacing = f10;
            this.letterSpacingBind = str6;
            this.lineHeight = f11;
            this.lineHeightBind = str7;
            this.color = str8;
            this.textAlign = str9;
            this.maxLines = num2;
            this.overflow = str10;
            this.style = str11;
            this.textDecoration = str12;
            this.bindings = map;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\bQ\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001Bó\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0019\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0019\u0012\u0016\b\u0002\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010+¢\u0006\u0004\b,\u0010-BÑ\u0002\b\u0017\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0019\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&\u0012\u0016\b\u0002\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010+¢\u0006\u0004\b,\u0010.JÕ\u0002\u0010[\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u001c\u001a\u00020\u00192\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&2\u0016\b\u0002\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010+H\u0007¢\u0006\u0002\u0010\\J\u000b\u0010]\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010^\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010i\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0010\u0010j\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0002\u0010FJ\u000b\u0010k\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u0010m\u001a\u00020\u0019HÆ\u0003J\u000b\u0010n\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0010\u0010o\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0002\u0010FJ\u000b\u0010p\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010q\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0010\u0010r\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0002\u0010FJ\u0010\u0010s\u001a\u0004\u0018\u00010#HÆ\u0003¢\u0006\u0002\u0010QJ\u0010\u0010t\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0002\u0010FJ\u000b\u0010u\u001a\u0004\u0018\u00010&HÆ\u0003J\u000b\u0010v\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010w\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0010\u0010x\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0002\u0010FJ\u0017\u0010y\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010+HÆ\u0003Jú\u0002\u0010[\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u001c\u001a\u00020\u00192\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00192\u0016\b\u0002\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010+HÆ\u0001¢\u0006\u0002\u0010zJ\u0013\u0010{\u001a\u00020\u00192\b\u0010|\u001a\u0004\u0018\u00010}HÖ\u0003J\t\u0010~\u001a\u00020#HÖ\u0001J\t\u0010\u007f\u001a\u00020\rHÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bA\u0010:R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bB\u0010:R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bC\u0010:R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bD\u0010:R\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\n\n\u0002\u0010G\u001a\u0004\bE\u0010FR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bH\u0010:R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bI\u0010:R\u0011\u0010\u001c\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010JR\u0013\u0010\u001d\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bK\u0010:R\u0015\u0010\u001e\u001a\u0004\u0018\u00010\u0019¢\u0006\n\n\u0002\u0010G\u001a\u0004\bL\u0010FR\u0013\u0010\u001f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bM\u0010:R\u0013\u0010 \u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bN\u0010:R\u0015\u0010!\u001a\u0004\u0018\u00010\u0019¢\u0006\n\n\u0002\u0010G\u001a\u0004\bO\u0010FR\u0015\u0010\"\u001a\u0004\u0018\u00010#¢\u0006\n\n\u0002\u0010R\u001a\u0004\bP\u0010QR\u0015\u0010$\u001a\u0004\u0018\u00010\u0019¢\u0006\n\n\u0002\u0010G\u001a\u0004\bS\u0010FR\u0013\u0010%\u001a\u0004\u0018\u00010&¢\u0006\b\n\u0000\u001a\u0004\bT\u0010UR\u0013\u0010'\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bV\u0010:R\u0013\u0010(\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bW\u0010:R\u0015\u0010)\u001a\u0004\u0018\u00010\u0019¢\u0006\n\n\u0002\u0010G\u001a\u0004\bX\u0010FR\u001f\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010+¢\u0006\b\n\u0000\u001a\u0004\bY\u0010Z¨\u0006\u0080\u0001"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$TextField;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "modifier", "Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "actions", "", "Lkotlinx/serialization/json/JsonElement;", "eventActions", "visibility", "Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "animation", "Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "id", "", "analytics", "Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "dataProvider", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "nudge", "Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "value", "placeholder", "label", "stateKey", "singleLine", "", "keyboardType", "keyboardTypeStateKey", "isPassword", p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "readOnly", "leadingIcon", "trailingIcon", "outlined", "shapeRadius", "", "twoWayBinding", "font", "Lcom/paytm/sprint/sdk/sdui/engine/FontConfig;", "color", "placeholderColor", "plain", "bindings", "", "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/paytm/sprint/sdk/sdui/engine/FontConfig;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/Map;)V", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/paytm/sprint/sdk/sdui/engine/FontConfig;Ljava/util/Map;)V", "getModifier", "()Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "getActions", "()Ljava/util/List;", "getEventActions", "()Lkotlinx/serialization/json/JsonElement;", "getVisibility", "()Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "getAnimation", "()Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "getId", "()Ljava/lang/String;", "getAnalytics", "()Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "getDataProvider", "()Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "getNudge", "()Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "getValue", "getPlaceholder", "getLabel", "getStateKey", "getSingleLine", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getKeyboardType", "getKeyboardTypeStateKey", "()Z", "getEnabled", "getReadOnly", "getLeadingIcon", "getTrailingIcon", "getOutlined", "getShapeRadius", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTwoWayBinding", "getFont", "()Lcom/paytm/sprint/sdk/sdui/engine/FontConfig;", "getColor", "getPlaceholderColor", "getPlain", "getBindings", "()Ljava/util/Map;", "copy", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/paytm/sprint/sdk/sdui/engine/FontConfig;Ljava/util/Map;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$TextField;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/paytm/sprint/sdk/sdui/engine/FontConfig;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/Map;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$TextField;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class TextField extends LayoutComponent {
        public static final int $stable = 0;
        private final List<JsonElement> actions;
        private final AnalyticsConfig analytics;
        private final AnimationConfig animation;
        private final Map<String, String> bindings;
        private final String color;
        private final DataProviderConfig dataProvider;
        private final String enabled;
        private final JsonElement eventActions;
        private final FontConfig font;
        private final String id;
        private final boolean isPassword;
        private final String keyboardType;
        private final String keyboardTypeStateKey;
        private final String label;
        private final String leadingIcon;
        private final ComponentModifier modifier;
        private final NudgeConfig nudge;
        private final Boolean outlined;
        private final String placeholder;
        private final String placeholderColor;
        private final Boolean plain;
        private final Boolean readOnly;
        private final Integer shapeRadius;
        private final Boolean singleLine;
        private final String stateKey;
        private final String trailingIcon;
        private final Boolean twoWayBinding;
        private final String value;
        private final VisibilityConfig visibility;

        public TextField() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, 536870911, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TextField copy$default(TextField textField, ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, String str2, String str3, String str4, String str5, Boolean bool, String str6, String str7, boolean z10, String str8, Boolean bool2, String str9, String str10, Boolean bool3, Integer num, Boolean bool4, FontConfig fontConfig, String str11, String str12, Boolean bool5, Map map, int i10, Object obj) {
            Map map2;
            Boolean bool6;
            ComponentModifier componentModifier2 = (i10 & 1) != 0 ? textField.modifier : componentModifier;
            List list2 = (i10 & 2) != 0 ? textField.actions : list;
            JsonElement jsonElement2 = (i10 & 4) != 0 ? textField.eventActions : jsonElement;
            VisibilityConfig visibilityConfig2 = (i10 & 8) != 0 ? textField.visibility : visibilityConfig;
            AnimationConfig animationConfig2 = (i10 & 16) != 0 ? textField.animation : animationConfig;
            String str13 = (i10 & 32) != 0 ? textField.id : str;
            AnalyticsConfig analyticsConfig2 = (i10 & 64) != 0 ? textField.analytics : analyticsConfig;
            DataProviderConfig dataProviderConfig2 = (i10 & 128) != 0 ? textField.dataProvider : dataProviderConfig;
            NudgeConfig nudgeConfig2 = (i10 & 256) != 0 ? textField.nudge : nudgeConfig;
            String str14 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? textField.value : str2;
            String str15 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? textField.placeholder : str3;
            String str16 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? textField.label : str4;
            String str17 = (i10 & 4096) != 0 ? textField.stateKey : str5;
            Boolean bool7 = (i10 & 8192) != 0 ? textField.singleLine : bool;
            ComponentModifier componentModifier3 = componentModifier2;
            String str18 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? textField.keyboardType : str6;
            String str19 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? textField.keyboardTypeStateKey : str7;
            boolean z11 = (i10 & 65536) != 0 ? textField.isPassword : z10;
            String str20 = (i10 & 131072) != 0 ? textField.enabled : str8;
            Boolean bool8 = (i10 & 262144) != 0 ? textField.readOnly : bool2;
            String str21 = (i10 & 524288) != 0 ? textField.leadingIcon : str9;
            String str22 = (i10 & 1048576) != 0 ? textField.trailingIcon : str10;
            Boolean bool9 = (i10 & 2097152) != 0 ? textField.outlined : bool3;
            Integer num2 = (i10 & 4194304) != 0 ? textField.shapeRadius : num;
            Boolean bool10 = (i10 & 8388608) != 0 ? textField.twoWayBinding : bool4;
            FontConfig fontConfig2 = (i10 & 16777216) != 0 ? textField.font : fontConfig;
            String str23 = (i10 & 33554432) != 0 ? textField.color : str11;
            String str24 = (i10 & 67108864) != 0 ? textField.placeholderColor : str12;
            Boolean bool11 = (i10 & 134217728) != 0 ? textField.plain : bool5;
            if ((i10 & 268435456) != 0) {
                bool6 = bool11;
                map2 = textField.bindings;
            } else {
                map2 = map;
                bool6 = bool11;
            }
            return textField.copy(componentModifier3, list2, jsonElement2, visibilityConfig2, animationConfig2, str13, analyticsConfig2, dataProviderConfig2, nudgeConfig2, str14, str15, str16, str17, bool7, str18, str19, z11, str20, bool8, str21, str22, bool9, num2, bool10, fontConfig2, str23, str24, bool6, map2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ComponentModifier getModifier() {
            return this.modifier;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getPlaceholder() {
            return this.placeholder;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getStateKey() {
            return this.stateKey;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final Boolean getSingleLine() {
            return this.singleLine;
        }

        /* JADX INFO: renamed from: component15, reason: from getter */
        public final String getKeyboardType() {
            return this.keyboardType;
        }

        /* JADX INFO: renamed from: component16, reason: from getter */
        public final String getKeyboardTypeStateKey() {
            return this.keyboardTypeStateKey;
        }

        /* JADX INFO: renamed from: component17, reason: from getter */
        public final boolean getIsPassword() {
            return this.isPassword;
        }

        /* JADX INFO: renamed from: component18, reason: from getter */
        public final String getEnabled() {
            return this.enabled;
        }

        /* JADX INFO: renamed from: component19, reason: from getter */
        public final Boolean getReadOnly() {
            return this.readOnly;
        }

        public final List<JsonElement> component2() {
            return this.actions;
        }

        /* JADX INFO: renamed from: component20, reason: from getter */
        public final String getLeadingIcon() {
            return this.leadingIcon;
        }

        /* JADX INFO: renamed from: component21, reason: from getter */
        public final String getTrailingIcon() {
            return this.trailingIcon;
        }

        /* JADX INFO: renamed from: component22, reason: from getter */
        public final Boolean getOutlined() {
            return this.outlined;
        }

        /* JADX INFO: renamed from: component23, reason: from getter */
        public final Integer getShapeRadius() {
            return this.shapeRadius;
        }

        /* JADX INFO: renamed from: component24, reason: from getter */
        public final Boolean getTwoWayBinding() {
            return this.twoWayBinding;
        }

        /* JADX INFO: renamed from: component25, reason: from getter */
        public final FontConfig getFont() {
            return this.font;
        }

        /* JADX INFO: renamed from: component26, reason: from getter */
        public final String getColor() {
            return this.color;
        }

        /* JADX INFO: renamed from: component27, reason: from getter */
        public final String getPlaceholderColor() {
            return this.placeholderColor;
        }

        /* JADX INFO: renamed from: component28, reason: from getter */
        public final Boolean getPlain() {
            return this.plain;
        }

        public final Map<String, String> component29() {
            return this.bindings;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JsonElement getEventActions() {
            return this.eventActions;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final VisibilityConfig getVisibility() {
            return this.visibility;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final AnimationConfig getAnimation() {
            return this.animation;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final TextField copy(ComponentModifier modifier, List<? extends JsonElement> actions, JsonElement eventActions, VisibilityConfig visibility, AnimationConfig animation, String id2, AnalyticsConfig analytics, DataProviderConfig dataProvider, NudgeConfig nudge, String value, String placeholder, String label, String stateKey, Boolean singleLine, String keyboardType, String keyboardTypeStateKey, boolean isPassword, String enabled, Boolean readOnly, String leadingIcon, String trailingIcon, Boolean outlined, Integer shapeRadius, Boolean twoWayBinding, FontConfig font, String color, String placeholderColor, Boolean plain, Map<String, String> bindings) {
            return new TextField(modifier, actions, eventActions, visibility, animation, id2, analytics, dataProvider, nudge, value, placeholder, label, stateKey, singleLine, keyboardType, keyboardTypeStateKey, isPassword, enabled, readOnly, leadingIcon, trailingIcon, outlined, shapeRadius, twoWayBinding, font, color, placeholderColor, plain, bindings);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TextField)) {
                return false;
            }
            TextField textField = (TextField) other;
            return Intrinsics.areEqual(this.modifier, textField.modifier) && Intrinsics.areEqual(this.actions, textField.actions) && Intrinsics.areEqual(this.eventActions, textField.eventActions) && Intrinsics.areEqual(this.visibility, textField.visibility) && Intrinsics.areEqual(this.animation, textField.animation) && Intrinsics.areEqual(this.id, textField.id) && Intrinsics.areEqual(this.analytics, textField.analytics) && Intrinsics.areEqual(this.dataProvider, textField.dataProvider) && Intrinsics.areEqual(this.nudge, textField.nudge) && Intrinsics.areEqual(this.value, textField.value) && Intrinsics.areEqual(this.placeholder, textField.placeholder) && Intrinsics.areEqual(this.label, textField.label) && Intrinsics.areEqual(this.stateKey, textField.stateKey) && Intrinsics.areEqual(this.singleLine, textField.singleLine) && Intrinsics.areEqual(this.keyboardType, textField.keyboardType) && Intrinsics.areEqual(this.keyboardTypeStateKey, textField.keyboardTypeStateKey) && this.isPassword == textField.isPassword && Intrinsics.areEqual(this.enabled, textField.enabled) && Intrinsics.areEqual(this.readOnly, textField.readOnly) && Intrinsics.areEqual(this.leadingIcon, textField.leadingIcon) && Intrinsics.areEqual(this.trailingIcon, textField.trailingIcon) && Intrinsics.areEqual(this.outlined, textField.outlined) && Intrinsics.areEqual(this.shapeRadius, textField.shapeRadius) && Intrinsics.areEqual(this.twoWayBinding, textField.twoWayBinding) && Intrinsics.areEqual(this.font, textField.font) && Intrinsics.areEqual(this.color, textField.color) && Intrinsics.areEqual(this.placeholderColor, textField.placeholderColor) && Intrinsics.areEqual(this.plain, textField.plain) && Intrinsics.areEqual(this.bindings, textField.bindings);
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public List<JsonElement> getActions() {
            return this.actions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnimationConfig getAnimation() {
            return this.animation;
        }

        public final Map<String, String> getBindings() {
            return this.bindings;
        }

        public final String getColor() {
            return this.color;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        public final String getEnabled() {
            return this.enabled;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public JsonElement getEventActions() {
            return this.eventActions;
        }

        public final FontConfig getFont() {
            return this.font;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public String getId() {
            return this.id;
        }

        public final String getKeyboardType() {
            return this.keyboardType;
        }

        public final String getKeyboardTypeStateKey() {
            return this.keyboardTypeStateKey;
        }

        public final String getLabel() {
            return this.label;
        }

        public final String getLeadingIcon() {
            return this.leadingIcon;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public ComponentModifier getModifier() {
            return this.modifier;
        }

        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final Boolean getOutlined() {
            return this.outlined;
        }

        public final String getPlaceholder() {
            return this.placeholder;
        }

        public final String getPlaceholderColor() {
            return this.placeholderColor;
        }

        public final Boolean getPlain() {
            return this.plain;
        }

        public final Boolean getReadOnly() {
            return this.readOnly;
        }

        public final Integer getShapeRadius() {
            return this.shapeRadius;
        }

        public final Boolean getSingleLine() {
            return this.singleLine;
        }

        public final String getStateKey() {
            return this.stateKey;
        }

        public final String getTrailingIcon() {
            return this.trailingIcon;
        }

        public final Boolean getTwoWayBinding() {
            return this.twoWayBinding;
        }

        public final String getValue() {
            return this.value;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public VisibilityConfig getVisibility() {
            return this.visibility;
        }

        public int hashCode() {
            ComponentModifier componentModifier = this.modifier;
            int iHashCode = (componentModifier == null ? 0 : componentModifier.hashCode()) * 31;
            List<JsonElement> list = this.actions;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            JsonElement jsonElement = this.eventActions;
            int iHashCode3 = (iHashCode2 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
            VisibilityConfig visibilityConfig = this.visibility;
            int iHashCode4 = (iHashCode3 + (visibilityConfig == null ? 0 : visibilityConfig.hashCode())) * 31;
            AnimationConfig animationConfig = this.animation;
            int iHashCode5 = (iHashCode4 + (animationConfig == null ? 0 : animationConfig.hashCode())) * 31;
            String str = this.id;
            int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
            AnalyticsConfig analyticsConfig = this.analytics;
            int iHashCode7 = (iHashCode6 + (analyticsConfig == null ? 0 : analyticsConfig.hashCode())) * 31;
            DataProviderConfig dataProviderConfig = this.dataProvider;
            int iHashCode8 = (iHashCode7 + (dataProviderConfig == null ? 0 : dataProviderConfig.hashCode())) * 31;
            NudgeConfig nudgeConfig = this.nudge;
            int iHashCode9 = (iHashCode8 + (nudgeConfig == null ? 0 : nudgeConfig.hashCode())) * 31;
            String str2 = this.value;
            int iHashCode10 = (iHashCode9 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.placeholder;
            int iHashCode11 = (iHashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.label;
            int iHashCode12 = (iHashCode11 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.stateKey;
            int iHashCode13 = (iHashCode12 + (str5 == null ? 0 : str5.hashCode())) * 31;
            Boolean bool = this.singleLine;
            int iHashCode14 = (iHashCode13 + (bool == null ? 0 : bool.hashCode())) * 31;
            String str6 = this.keyboardType;
            int iHashCode15 = (iHashCode14 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.keyboardTypeStateKey;
            int iHashCode16 = (((iHashCode15 + (str7 == null ? 0 : str7.hashCode())) * 31) + Boolean.hashCode(this.isPassword)) * 31;
            String str8 = this.enabled;
            int iHashCode17 = (iHashCode16 + (str8 == null ? 0 : str8.hashCode())) * 31;
            Boolean bool2 = this.readOnly;
            int iHashCode18 = (iHashCode17 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            String str9 = this.leadingIcon;
            int iHashCode19 = (iHashCode18 + (str9 == null ? 0 : str9.hashCode())) * 31;
            String str10 = this.trailingIcon;
            int iHashCode20 = (iHashCode19 + (str10 == null ? 0 : str10.hashCode())) * 31;
            Boolean bool3 = this.outlined;
            int iHashCode21 = (iHashCode20 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
            Integer num = this.shapeRadius;
            int iHashCode22 = (iHashCode21 + (num == null ? 0 : num.hashCode())) * 31;
            Boolean bool4 = this.twoWayBinding;
            int iHashCode23 = (iHashCode22 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
            FontConfig fontConfig = this.font;
            int iHashCode24 = (iHashCode23 + (fontConfig == null ? 0 : fontConfig.hashCode())) * 31;
            String str11 = this.color;
            int iHashCode25 = (iHashCode24 + (str11 == null ? 0 : str11.hashCode())) * 31;
            String str12 = this.placeholderColor;
            int iHashCode26 = (iHashCode25 + (str12 == null ? 0 : str12.hashCode())) * 31;
            Boolean bool5 = this.plain;
            int iHashCode27 = (iHashCode26 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
            Map<String, String> map = this.bindings;
            return iHashCode27 + (map != null ? map.hashCode() : 0);
        }

        public final boolean isPassword() {
            return this.isPassword;
        }

        public String toString() {
            return "TextField(modifier=" + this.modifier + ", actions=" + this.actions + ", eventActions=" + this.eventActions + ", visibility=" + this.visibility + ", animation=" + this.animation + ", id=" + this.id + ", analytics=" + this.analytics + ", dataProvider=" + this.dataProvider + ", nudge=" + this.nudge + ", value=" + this.value + ", placeholder=" + this.placeholder + ", label=" + this.label + ", stateKey=" + this.stateKey + ", singleLine=" + this.singleLine + ", keyboardType=" + this.keyboardType + ", keyboardTypeStateKey=" + this.keyboardTypeStateKey + ", isPassword=" + this.isPassword + ", enabled=" + this.enabled + ", readOnly=" + this.readOnly + ", leadingIcon=" + this.leadingIcon + ", trailingIcon=" + this.trailingIcon + ", outlined=" + this.outlined + ", shapeRadius=" + this.shapeRadius + ", twoWayBinding=" + this.twoWayBinding + ", font=" + this.font + ", color=" + this.color + ", placeholderColor=" + this.placeholderColor + ", plain=" + this.plain + ", bindings=" + this.bindings + ")";
        }

        public /* synthetic */ TextField(ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, String str2, String str3, String str4, String str5, Boolean bool, String str6, String str7, boolean z10, String str8, Boolean bool2, String str9, String str10, Boolean bool3, Integer num, Boolean bool4, FontConfig fontConfig, String str11, String str12, Boolean bool5, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : componentModifier, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : jsonElement, (i10 & 8) != 0 ? null : visibilityConfig, (i10 & 16) != 0 ? null : animationConfig, (i10 & 32) != 0 ? null : str, (i10 & 64) != 0 ? null : analyticsConfig, (i10 & 128) != 0 ? null : dataProviderConfig, (i10 & 256) != 0 ? null : nudgeConfig, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str2, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str3, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str4, (i10 & 4096) != 0 ? null : str5, (i10 & 8192) != 0 ? null : bool, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str6, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str7, (i10 & 65536) != 0 ? false : z10, (i10 & 131072) != 0 ? null : str8, (i10 & 262144) != 0 ? null : bool2, (i10 & 524288) != 0 ? null : str9, (i10 & 1048576) != 0 ? null : str10, (i10 & 2097152) != 0 ? null : bool3, (i10 & 4194304) != 0 ? null : num, (i10 & 8388608) != 0 ? null : bool4, (i10 & 16777216) != 0 ? null : fontConfig, (i10 & 33554432) != 0 ? null : str11, (i10 & 67108864) != 0 ? null : str12, (i10 & 134217728) != 0 ? null : bool5, (i10 & 268435456) != 0 ? null : map);
        }

        public static /* synthetic */ TextField copy$default(TextField textField, ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, String str2, String str3, String str4, String str5, Boolean bool, String str6, String str7, boolean z10, String str8, Boolean bool2, String str9, String str10, Boolean bool3, Integer num, Boolean bool4, FontConfig fontConfig, Map map, int i10, Object obj) {
            Map map2;
            FontConfig fontConfig2;
            ComponentModifier modifier = (i10 & 1) != 0 ? textField.getModifier() : componentModifier;
            List actions = (i10 & 2) != 0 ? textField.getActions() : list;
            JsonElement eventActions = (i10 & 4) != 0 ? textField.getEventActions() : jsonElement;
            VisibilityConfig visibility = (i10 & 8) != 0 ? textField.getVisibility() : visibilityConfig;
            AnimationConfig animation = (i10 & 16) != 0 ? textField.getAnimation() : animationConfig;
            String id2 = (i10 & 32) != 0 ? textField.getId() : str;
            AnalyticsConfig analytics = (i10 & 64) != 0 ? textField.getAnalytics() : analyticsConfig;
            DataProviderConfig dataProvider = (i10 & 128) != 0 ? textField.getDataProvider() : dataProviderConfig;
            NudgeConfig nudgeConfig2 = (i10 & 256) != 0 ? textField.nudge : nudgeConfig;
            String str11 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? textField.value : str2;
            String str12 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? textField.placeholder : str3;
            String str13 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? textField.label : str4;
            String str14 = (i10 & 4096) != 0 ? textField.stateKey : str5;
            Boolean bool5 = (i10 & 8192) != 0 ? textField.singleLine : bool;
            ComponentModifier componentModifier2 = modifier;
            String str15 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? textField.keyboardType : str6;
            String str16 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? textField.keyboardTypeStateKey : str7;
            boolean z11 = (i10 & 65536) != 0 ? textField.isPassword : z10;
            String str17 = (i10 & 131072) != 0 ? textField.enabled : str8;
            Boolean bool6 = (i10 & 262144) != 0 ? textField.readOnly : bool2;
            String str18 = (i10 & 524288) != 0 ? textField.leadingIcon : str9;
            String str19 = (i10 & 1048576) != 0 ? textField.trailingIcon : str10;
            Boolean bool7 = (i10 & 2097152) != 0 ? textField.outlined : bool3;
            Integer num2 = (i10 & 4194304) != 0 ? textField.shapeRadius : num;
            Boolean bool8 = (i10 & 8388608) != 0 ? textField.twoWayBinding : bool4;
            FontConfig fontConfig3 = (i10 & 16777216) != 0 ? textField.font : fontConfig;
            if ((i10 & 33554432) != 0) {
                fontConfig2 = fontConfig3;
                map2 = textField.bindings;
            } else {
                map2 = map;
                fontConfig2 = fontConfig3;
            }
            return textField.copy(componentModifier2, actions, eventActions, visibility, animation, id2, analytics, dataProvider, nudgeConfig2, str11, str12, str13, str14, bool5, str15, str16, z11, str17, bool6, str18, str19, bool7, num2, bool8, fontConfig2, map2);
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility only")
        public final /* synthetic */ TextField copy(ComponentModifier modifier, List actions, JsonElement eventActions, VisibilityConfig visibility, AnimationConfig animation, String id2, AnalyticsConfig analytics, DataProviderConfig dataProvider, NudgeConfig nudge, String value, String placeholder, String label, String stateKey, Boolean singleLine, String keyboardType, String keyboardTypeStateKey, boolean isPassword, String enabled, Boolean readOnly, String leadingIcon, String trailingIcon, Boolean outlined, Integer shapeRadius, Boolean twoWayBinding, FontConfig font, Map bindings) {
            return copy$default(this, modifier, actions, eventActions, visibility, animation, id2, analytics, dataProvider, nudge, value, placeholder, label, stateKey, singleLine, keyboardType, keyboardTypeStateKey, isPassword, enabled, readOnly, leadingIcon, trailingIcon, outlined, shapeRadius, twoWayBinding, font, null, null, null, bindings, 234881024, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public TextField(ComponentModifier componentModifier, List<? extends JsonElement> list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, String str2, String str3, String str4, String str5, Boolean bool, String str6, String str7, boolean z10, String str8, Boolean bool2, String str9, String str10, Boolean bool3, Integer num, Boolean bool4, FontConfig fontConfig, String str11, String str12, Boolean bool5, Map<String, String> map) {
            super(null);
            this.modifier = componentModifier;
            this.actions = list;
            this.eventActions = jsonElement;
            this.visibility = visibilityConfig;
            this.animation = animationConfig;
            this.id = str;
            this.analytics = analyticsConfig;
            this.dataProvider = dataProviderConfig;
            this.nudge = nudgeConfig;
            this.value = str2;
            this.placeholder = str3;
            this.label = str4;
            this.stateKey = str5;
            this.singleLine = bool;
            this.keyboardType = str6;
            this.keyboardTypeStateKey = str7;
            this.isPassword = z10;
            this.enabled = str8;
            this.readOnly = bool2;
            this.leadingIcon = str9;
            this.trailingIcon = str10;
            this.outlined = bool3;
            this.shapeRadius = num;
            this.twoWayBinding = bool4;
            this.font = fontConfig;
            this.color = str11;
            this.placeholderColor = str12;
            this.plain = bool5;
            this.bindings = map;
        }

        public /* synthetic */ TextField(ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, String str2, String str3, String str4, String str5, Boolean bool, String str6, String str7, boolean z10, String str8, Boolean bool2, String str9, String str10, Boolean bool3, Integer num, Boolean bool4, FontConfig fontConfig, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : componentModifier, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : jsonElement, (i10 & 8) != 0 ? null : visibilityConfig, (i10 & 16) != 0 ? null : animationConfig, (i10 & 32) != 0 ? null : str, (i10 & 64) != 0 ? null : analyticsConfig, (i10 & 128) != 0 ? null : dataProviderConfig, (i10 & 256) != 0 ? null : nudgeConfig, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str2, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str3, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str4, (i10 & 4096) != 0 ? null : str5, (i10 & 8192) != 0 ? null : bool, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str6, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str7, (i10 & 65536) != 0 ? false : z10, (i10 & 131072) != 0 ? null : str8, (i10 & 262144) != 0 ? null : bool2, (i10 & 524288) != 0 ? null : str9, (i10 & 1048576) != 0 ? null : str10, (i10 & 2097152) != 0 ? null : bool3, (i10 & 4194304) != 0 ? null : num, (i10 & 8388608) != 0 ? null : bool4, (i10 & 16777216) != 0 ? null : fontConfig, (i10 & 33554432) != 0 ? null : map);
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility only")
        public /* synthetic */ TextField(ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, String str2, String str3, String str4, String str5, Boolean bool, String str6, String str7, boolean z10, String str8, Boolean bool2, String str9, String str10, Boolean bool3, Integer num, Boolean bool4, FontConfig fontConfig, Map map) {
            this(componentModifier, list, jsonElement, visibilityConfig, animationConfig, str, analyticsConfig, dataProviderConfig, nudgeConfig, str2, str3, str4, str5, bool, str6, str7, z10, str8, bool2, str9, str10, bool3, num, bool4, fontConfig, null, null, null, map);
        }
    }

    public /* synthetic */ LayoutComponent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract List<JsonElement> getActions();

    public abstract AnalyticsConfig getAnalytics();

    public abstract AnimationConfig getAnimation();

    public abstract DataProviderConfig getDataProvider();

    public abstract JsonElement getEventActions();

    public abstract String getId();

    public abstract ComponentModifier getModifier();

    public TransitionList getTransitions() {
        return TransitionList.INSTANCE.getEMPTY();
    }

    public abstract VisibilityConfig getVisibility();

    private LayoutComponent() {
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b@\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B¡\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0001\u0012\u0006\u0010\u0015\u001a\u00020\u0001\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\r\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u001b\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0001\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001e\u0012\b\b\u0002\u0010\u001f\u001a\u00020\r\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\r\u0012\u0014\b\u0002\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u001e0\"\u0012\u0014\b\u0002\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020$0\"\u0012\u0016\b\u0002\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\"¢\u0006\u0004\b&\u0010'J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010M\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\t\u0010U\u001a\u00020\u0001HÆ\u0003J\t\u0010V\u001a\u00020\u0001HÆ\u0003J\t\u0010W\u001a\u00020\u0017HÆ\u0003J\t\u0010X\u001a\u00020\u0017HÆ\u0003J\t\u0010Y\u001a\u00020\rHÆ\u0003J\t\u0010Z\u001a\u00020\u001bHÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\t\u0010\\\u001a\u00020\u001eHÆ\u0003J\t\u0010]\u001a\u00020\rHÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0015\u0010_\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u001e0\"HÆ\u0003J\u0015\u0010`\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020$0\"HÆ\u0003J\u0017\u0010a\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\"HÆ\u0003J§\u0002\u0010b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00012\b\b\u0002\u0010\u0015\u001a\u00020\u00012\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\r2\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\r2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\r2\u0014\b\u0002\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u001e0\"2\u0014\b\u0002\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020$0\"2\u0016\b\u0002\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\"HÆ\u0001J\u0013\u0010c\u001a\u00020\u001b2\b\u0010d\u001a\u0004\u0018\u00010eHÖ\u0003J\t\u0010f\u001a\u00020\u0017HÖ\u0001J\t\u0010g\u001a\u00020\rHÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0011\u0010\u0014\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0011\u0010\u0015\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b<\u0010;R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0011\u0010\u0018\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b?\u0010>R\u0011\u0010\u0019\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b@\u00103R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\bC\u0010;R\u0011\u0010\u001d\u001a\u00020\u001e¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\u0011\u0010\u001f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\bF\u00103R\u0013\u0010 \u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bG\u00103R\u001d\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u001e0\"¢\u0006\b\n\u0000\u001a\u0004\bH\u0010IR\u001d\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020$0\"¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010IR\u001f\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\"¢\u0006\b\n\u0000\u001a\u0004\bK\u0010I¨\u0006h"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$CollapsingLayout;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "modifier", "Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "actions", "", "Lkotlinx/serialization/json/JsonElement;", "eventActions", "visibility", "Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "animation", "Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "id", "", "analytics", "Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "dataProvider", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "nudge", "Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "topBar", "content", "expandedHeight", "", "collapsedHeight", "scrollBehavior", "enableSnap", "", "pinnedSlot", "parallaxFactor", "", "fractionBindingKey", "statusBarScrimColor", "factors", "", "rangedFactors", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$RangedFactor;", "bindings", "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;IILjava/lang/String;ZLcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;FLjava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "getModifier", "()Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "getActions", "()Ljava/util/List;", "getEventActions", "()Lkotlinx/serialization/json/JsonElement;", "getVisibility", "()Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "getAnimation", "()Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "getId", "()Ljava/lang/String;", "getAnalytics", "()Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "getDataProvider", "()Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "getNudge", "()Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "getTopBar", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getContent", "getExpandedHeight", "()I", "getCollapsedHeight", "getScrollBehavior", "getEnableSnap", "()Z", "getPinnedSlot", "getParallaxFactor", "()F", "getFractionBindingKey", "getStatusBarScrimColor", "getFactors", "()Ljava/util/Map;", "getRangedFactors", "getBindings", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CollapsingLayout extends LayoutComponent {
        public static final int $stable = 0;
        private final List<JsonElement> actions;
        private final AnalyticsConfig analytics;
        private final AnimationConfig animation;
        private final Map<String, String> bindings;
        private final int collapsedHeight;
        private final LayoutComponent content;
        private final DataProviderConfig dataProvider;
        private final boolean enableSnap;
        private final JsonElement eventActions;
        private final int expandedHeight;
        private final Map<String, Float> factors;
        private final String fractionBindingKey;
        private final String id;
        private final ComponentModifier modifier;
        private final NudgeConfig nudge;
        private final float parallaxFactor;
        private final LayoutComponent pinnedSlot;
        private final Map<String, RangedFactor> rangedFactors;
        private final String scrollBehavior;
        private final String statusBarScrimColor;
        private final LayoutComponent topBar;
        private final VisibilityConfig visibility;

        public /* synthetic */ CollapsingLayout(ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, LayoutComponent layoutComponent, LayoutComponent layoutComponent2, int i10, int i11, String str2, boolean z10, LayoutComponent layoutComponent3, float f10, String str3, String str4, Map map, Map map2, Map map3, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this((i12 & 1) != 0 ? null : componentModifier, (i12 & 2) != 0 ? null : list, (i12 & 4) != 0 ? null : jsonElement, (i12 & 8) != 0 ? null : visibilityConfig, (i12 & 16) != 0 ? null : animationConfig, (i12 & 32) != 0 ? null : str, (i12 & 64) != 0 ? null : analyticsConfig, (i12 & 128) != 0 ? null : dataProviderConfig, (i12 & 256) != 0 ? null : nudgeConfig, layoutComponent, layoutComponent2, (i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 200 : i10, (i12 & 4096) != 0 ? 56 : i11, (i12 & 8192) != 0 ? "exitUntilCollapsed" : str2, (i12 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? false : z10, (32768 & i12) != 0 ? null : layoutComponent3, (65536 & i12) != 0 ? 0.5f : f10, (131072 & i12) != 0 ? BindingTraceBuffer.KIND_COLLAPSING : str3, (262144 & i12) != 0 ? null : str4, (524288 & i12) != 0 ? MapsKt.emptyMap() : map, (1048576 & i12) != 0 ? MapsKt.emptyMap() : map2, (i12 & 2097152) != 0 ? null : map3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CollapsingLayout copy$default(CollapsingLayout collapsingLayout, ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, LayoutComponent layoutComponent, LayoutComponent layoutComponent2, int i10, int i11, String str2, boolean z10, LayoutComponent layoutComponent3, float f10, String str3, String str4, Map map, Map map2, Map map3, int i12, Object obj) {
            Map map4;
            Map map5;
            ComponentModifier componentModifier2 = (i12 & 1) != 0 ? collapsingLayout.modifier : componentModifier;
            List list2 = (i12 & 2) != 0 ? collapsingLayout.actions : list;
            JsonElement jsonElement2 = (i12 & 4) != 0 ? collapsingLayout.eventActions : jsonElement;
            VisibilityConfig visibilityConfig2 = (i12 & 8) != 0 ? collapsingLayout.visibility : visibilityConfig;
            AnimationConfig animationConfig2 = (i12 & 16) != 0 ? collapsingLayout.animation : animationConfig;
            String str5 = (i12 & 32) != 0 ? collapsingLayout.id : str;
            AnalyticsConfig analyticsConfig2 = (i12 & 64) != 0 ? collapsingLayout.analytics : analyticsConfig;
            DataProviderConfig dataProviderConfig2 = (i12 & 128) != 0 ? collapsingLayout.dataProvider : dataProviderConfig;
            NudgeConfig nudgeConfig2 = (i12 & 256) != 0 ? collapsingLayout.nudge : nudgeConfig;
            LayoutComponent layoutComponent4 = (i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? collapsingLayout.topBar : layoutComponent;
            LayoutComponent layoutComponent5 = (i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? collapsingLayout.content : layoutComponent2;
            int i13 = (i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? collapsingLayout.expandedHeight : i10;
            int i14 = (i12 & 4096) != 0 ? collapsingLayout.collapsedHeight : i11;
            String str6 = (i12 & 8192) != 0 ? collapsingLayout.scrollBehavior : str2;
            ComponentModifier componentModifier3 = componentModifier2;
            boolean z11 = (i12 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? collapsingLayout.enableSnap : z10;
            LayoutComponent layoutComponent6 = (i12 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? collapsingLayout.pinnedSlot : layoutComponent3;
            float f11 = (i12 & 65536) != 0 ? collapsingLayout.parallaxFactor : f10;
            String str7 = (i12 & 131072) != 0 ? collapsingLayout.fractionBindingKey : str3;
            String str8 = (i12 & 262144) != 0 ? collapsingLayout.statusBarScrimColor : str4;
            Map map6 = (i12 & 524288) != 0 ? collapsingLayout.factors : map;
            Map map7 = (i12 & 1048576) != 0 ? collapsingLayout.rangedFactors : map2;
            if ((i12 & 2097152) != 0) {
                map5 = map7;
                map4 = collapsingLayout.bindings;
            } else {
                map4 = map3;
                map5 = map7;
            }
            return collapsingLayout.copy(componentModifier3, list2, jsonElement2, visibilityConfig2, animationConfig2, str5, analyticsConfig2, dataProviderConfig2, nudgeConfig2, layoutComponent4, layoutComponent5, i13, i14, str6, z11, layoutComponent6, f11, str7, str8, map6, map5, map4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ComponentModifier getModifier() {
            return this.modifier;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final LayoutComponent getTopBar() {
            return this.topBar;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final LayoutComponent getContent() {
            return this.content;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final int getExpandedHeight() {
            return this.expandedHeight;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final int getCollapsedHeight() {
            return this.collapsedHeight;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getScrollBehavior() {
            return this.scrollBehavior;
        }

        /* JADX INFO: renamed from: component15, reason: from getter */
        public final boolean getEnableSnap() {
            return this.enableSnap;
        }

        /* JADX INFO: renamed from: component16, reason: from getter */
        public final LayoutComponent getPinnedSlot() {
            return this.pinnedSlot;
        }

        /* JADX INFO: renamed from: component17, reason: from getter */
        public final float getParallaxFactor() {
            return this.parallaxFactor;
        }

        /* JADX INFO: renamed from: component18, reason: from getter */
        public final String getFractionBindingKey() {
            return this.fractionBindingKey;
        }

        /* JADX INFO: renamed from: component19, reason: from getter */
        public final String getStatusBarScrimColor() {
            return this.statusBarScrimColor;
        }

        public final List<JsonElement> component2() {
            return this.actions;
        }

        public final Map<String, Float> component20() {
            return this.factors;
        }

        public final Map<String, RangedFactor> component21() {
            return this.rangedFactors;
        }

        public final Map<String, String> component22() {
            return this.bindings;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JsonElement getEventActions() {
            return this.eventActions;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final VisibilityConfig getVisibility() {
            return this.visibility;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final AnimationConfig getAnimation() {
            return this.animation;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final CollapsingLayout copy(ComponentModifier modifier, List<? extends JsonElement> actions, JsonElement eventActions, VisibilityConfig visibility, AnimationConfig animation, String id2, AnalyticsConfig analytics, DataProviderConfig dataProvider, NudgeConfig nudge, LayoutComponent topBar, LayoutComponent content, int expandedHeight, int collapsedHeight, String scrollBehavior, boolean enableSnap, LayoutComponent pinnedSlot, float parallaxFactor, String fractionBindingKey, String statusBarScrimColor, Map<String, Float> factors, Map<String, RangedFactor> rangedFactors, Map<String, String> bindings) {
            Intrinsics.checkNotNullParameter(topBar, "topBar");
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(scrollBehavior, "scrollBehavior");
            Intrinsics.checkNotNullParameter(fractionBindingKey, "fractionBindingKey");
            Intrinsics.checkNotNullParameter(factors, "factors");
            Intrinsics.checkNotNullParameter(rangedFactors, "rangedFactors");
            return new CollapsingLayout(modifier, actions, eventActions, visibility, animation, id2, analytics, dataProvider, nudge, topBar, content, expandedHeight, collapsedHeight, scrollBehavior, enableSnap, pinnedSlot, parallaxFactor, fractionBindingKey, statusBarScrimColor, factors, rangedFactors, bindings);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CollapsingLayout)) {
                return false;
            }
            CollapsingLayout collapsingLayout = (CollapsingLayout) other;
            return Intrinsics.areEqual(this.modifier, collapsingLayout.modifier) && Intrinsics.areEqual(this.actions, collapsingLayout.actions) && Intrinsics.areEqual(this.eventActions, collapsingLayout.eventActions) && Intrinsics.areEqual(this.visibility, collapsingLayout.visibility) && Intrinsics.areEqual(this.animation, collapsingLayout.animation) && Intrinsics.areEqual(this.id, collapsingLayout.id) && Intrinsics.areEqual(this.analytics, collapsingLayout.analytics) && Intrinsics.areEqual(this.dataProvider, collapsingLayout.dataProvider) && Intrinsics.areEqual(this.nudge, collapsingLayout.nudge) && Intrinsics.areEqual(this.topBar, collapsingLayout.topBar) && Intrinsics.areEqual(this.content, collapsingLayout.content) && this.expandedHeight == collapsingLayout.expandedHeight && this.collapsedHeight == collapsingLayout.collapsedHeight && Intrinsics.areEqual(this.scrollBehavior, collapsingLayout.scrollBehavior) && this.enableSnap == collapsingLayout.enableSnap && Intrinsics.areEqual(this.pinnedSlot, collapsingLayout.pinnedSlot) && Float.compare(this.parallaxFactor, collapsingLayout.parallaxFactor) == 0 && Intrinsics.areEqual(this.fractionBindingKey, collapsingLayout.fractionBindingKey) && Intrinsics.areEqual(this.statusBarScrimColor, collapsingLayout.statusBarScrimColor) && Intrinsics.areEqual(this.factors, collapsingLayout.factors) && Intrinsics.areEqual(this.rangedFactors, collapsingLayout.rangedFactors) && Intrinsics.areEqual(this.bindings, collapsingLayout.bindings);
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public List<JsonElement> getActions() {
            return this.actions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnimationConfig getAnimation() {
            return this.animation;
        }

        public final Map<String, String> getBindings() {
            return this.bindings;
        }

        public final int getCollapsedHeight() {
            return this.collapsedHeight;
        }

        public final LayoutComponent getContent() {
            return this.content;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        public final boolean getEnableSnap() {
            return this.enableSnap;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public JsonElement getEventActions() {
            return this.eventActions;
        }

        public final int getExpandedHeight() {
            return this.expandedHeight;
        }

        public final Map<String, Float> getFactors() {
            return this.factors;
        }

        public final String getFractionBindingKey() {
            return this.fractionBindingKey;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public String getId() {
            return this.id;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public ComponentModifier getModifier() {
            return this.modifier;
        }

        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final float getParallaxFactor() {
            return this.parallaxFactor;
        }

        public final LayoutComponent getPinnedSlot() {
            return this.pinnedSlot;
        }

        public final Map<String, RangedFactor> getRangedFactors() {
            return this.rangedFactors;
        }

        public final String getScrollBehavior() {
            return this.scrollBehavior;
        }

        public final String getStatusBarScrimColor() {
            return this.statusBarScrimColor;
        }

        public final LayoutComponent getTopBar() {
            return this.topBar;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public VisibilityConfig getVisibility() {
            return this.visibility;
        }

        public int hashCode() {
            ComponentModifier componentModifier = this.modifier;
            int iHashCode = (componentModifier == null ? 0 : componentModifier.hashCode()) * 31;
            List<JsonElement> list = this.actions;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            JsonElement jsonElement = this.eventActions;
            int iHashCode3 = (iHashCode2 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
            VisibilityConfig visibilityConfig = this.visibility;
            int iHashCode4 = (iHashCode3 + (visibilityConfig == null ? 0 : visibilityConfig.hashCode())) * 31;
            AnimationConfig animationConfig = this.animation;
            int iHashCode5 = (iHashCode4 + (animationConfig == null ? 0 : animationConfig.hashCode())) * 31;
            String str = this.id;
            int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
            AnalyticsConfig analyticsConfig = this.analytics;
            int iHashCode7 = (iHashCode6 + (analyticsConfig == null ? 0 : analyticsConfig.hashCode())) * 31;
            DataProviderConfig dataProviderConfig = this.dataProvider;
            int iHashCode8 = (iHashCode7 + (dataProviderConfig == null ? 0 : dataProviderConfig.hashCode())) * 31;
            NudgeConfig nudgeConfig = this.nudge;
            int iHashCode9 = (((((((((((((iHashCode8 + (nudgeConfig == null ? 0 : nudgeConfig.hashCode())) * 31) + this.topBar.hashCode()) * 31) + this.content.hashCode()) * 31) + Integer.hashCode(this.expandedHeight)) * 31) + Integer.hashCode(this.collapsedHeight)) * 31) + this.scrollBehavior.hashCode()) * 31) + Boolean.hashCode(this.enableSnap)) * 31;
            LayoutComponent layoutComponent = this.pinnedSlot;
            int iHashCode10 = (((((iHashCode9 + (layoutComponent == null ? 0 : layoutComponent.hashCode())) * 31) + Float.hashCode(this.parallaxFactor)) * 31) + this.fractionBindingKey.hashCode()) * 31;
            String str2 = this.statusBarScrimColor;
            int iHashCode11 = (((((iHashCode10 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.factors.hashCode()) * 31) + this.rangedFactors.hashCode()) * 31;
            Map<String, String> map = this.bindings;
            return iHashCode11 + (map != null ? map.hashCode() : 0);
        }

        public String toString() {
            return "CollapsingLayout(modifier=" + this.modifier + ", actions=" + this.actions + ", eventActions=" + this.eventActions + ", visibility=" + this.visibility + ", animation=" + this.animation + ", id=" + this.id + ", analytics=" + this.analytics + ", dataProvider=" + this.dataProvider + ", nudge=" + this.nudge + ", topBar=" + this.topBar + ", content=" + this.content + ", expandedHeight=" + this.expandedHeight + ", collapsedHeight=" + this.collapsedHeight + ", scrollBehavior=" + this.scrollBehavior + ", enableSnap=" + this.enableSnap + ", pinnedSlot=" + this.pinnedSlot + ", parallaxFactor=" + this.parallaxFactor + ", fractionBindingKey=" + this.fractionBindingKey + ", statusBarScrimColor=" + this.statusBarScrimColor + ", factors=" + this.factors + ", rangedFactors=" + this.rangedFactors + ", bindings=" + this.bindings + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public CollapsingLayout(ComponentModifier componentModifier, List<? extends JsonElement> list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, LayoutComponent topBar, LayoutComponent content, int i10, int i11, String scrollBehavior, boolean z10, LayoutComponent layoutComponent, float f10, String fractionBindingKey, String str2, Map<String, Float> factors, Map<String, RangedFactor> rangedFactors, Map<String, String> map) {
            super(null);
            Intrinsics.checkNotNullParameter(topBar, "topBar");
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(scrollBehavior, "scrollBehavior");
            Intrinsics.checkNotNullParameter(fractionBindingKey, "fractionBindingKey");
            Intrinsics.checkNotNullParameter(factors, "factors");
            Intrinsics.checkNotNullParameter(rangedFactors, "rangedFactors");
            this.modifier = componentModifier;
            this.actions = list;
            this.eventActions = jsonElement;
            this.visibility = visibilityConfig;
            this.animation = animationConfig;
            this.id = str;
            this.analytics = analyticsConfig;
            this.dataProvider = dataProviderConfig;
            this.nudge = nudgeConfig;
            this.topBar = topBar;
            this.content = content;
            this.expandedHeight = i10;
            this.collapsedHeight = i11;
            this.scrollBehavior = scrollBehavior;
            this.enableSnap = z10;
            this.pinnedSlot = layoutComponent;
            this.parallaxFactor = f10;
            this.fractionBindingKey = fractionBindingKey;
            this.statusBarScrimColor = str2;
            this.factors = factors;
            this.rangedFactors = rangedFactors;
            this.bindings = map;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$RangedFactor;", "", "from", "", "to", "startAt", "endAt", "<init>", "(FFFF)V", "getFrom", "()F", "getTo", "getStartAt", "getEndAt", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RangedFactor {
        public static final int $stable = 0;
        private final float endAt;
        private final float from;
        private final float startAt;
        private final float to;

        public RangedFactor(float f10, float f11, float f12, float f13) {
            this.from = f10;
            this.to = f11;
            this.startAt = f12;
            this.endAt = f13;
        }

        public static /* synthetic */ RangedFactor copy$default(RangedFactor rangedFactor, float f10, float f11, float f12, float f13, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = rangedFactor.from;
            }
            if ((i10 & 2) != 0) {
                f11 = rangedFactor.to;
            }
            if ((i10 & 4) != 0) {
                f12 = rangedFactor.startAt;
            }
            if ((i10 & 8) != 0) {
                f13 = rangedFactor.endAt;
            }
            return rangedFactor.copy(f10, f11, f12, f13);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final float getFrom() {
            return this.from;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final float getTo() {
            return this.to;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final float getStartAt() {
            return this.startAt;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final float getEndAt() {
            return this.endAt;
        }

        public final RangedFactor copy(float from, float to2, float startAt, float endAt) {
            return new RangedFactor(from, to2, startAt, endAt);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RangedFactor)) {
                return false;
            }
            RangedFactor rangedFactor = (RangedFactor) other;
            return Float.compare(this.from, rangedFactor.from) == 0 && Float.compare(this.to, rangedFactor.to) == 0 && Float.compare(this.startAt, rangedFactor.startAt) == 0 && Float.compare(this.endAt, rangedFactor.endAt) == 0;
        }

        public final float getEndAt() {
            return this.endAt;
        }

        public final float getFrom() {
            return this.from;
        }

        public final float getStartAt() {
            return this.startAt;
        }

        public final float getTo() {
            return this.to;
        }

        public int hashCode() {
            return (((((Float.hashCode(this.from) * 31) + Float.hashCode(this.to)) * 31) + Float.hashCode(this.startAt)) * 31) + Float.hashCode(this.endAt);
        }

        public String toString() {
            return "RangedFactor(from=" + this.from + ", to=" + this.to + ", startAt=" + this.startAt + ", endAt=" + this.endAt + ")";
        }

        public /* synthetic */ RangedFactor(float f10, float f11, float f12, float f13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(f10, f11, (i10 & 4) != 0 ? 0.0f : f12, (i10 & 8) != 0 ? 1.0f : f13);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\bE\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B½\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\r\u0012\b\b\u0002\u0010\u0015\u001a\u00020\r\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0001\u0012\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005\u0012\u0006\u0010\u001c\u001a\u00020\u0001\u0012\b\b\u0002\u0010\u001d\u001a\u00020\r\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001f\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#\u0012\u0016\b\u0002\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010%\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b'\u0010(J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010P\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\t\u0010X\u001a\u00020\rHÆ\u0003J\t\u0010Y\u001a\u00020\rHÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000f\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005HÆ\u0003J\t\u0010`\u001a\u00020\u0001HÆ\u0003J\t\u0010a\u001a\u00020\rHÆ\u0003J\t\u0010b\u001a\u00020\u001fHÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010#HÆ\u0003J\u0017\u0010f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010%HÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\rHÆ\u0003JÁ\u0002\u0010h\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\r2\b\b\u0002\u0010\u0015\u001a\u00020\r2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00012\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u001c\u001a\u00020\u00012\b\b\u0002\u0010\u001d\u001a\u00020\r2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2\u0016\b\u0002\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010%2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010i\u001a\u00020\u001f2\b\u0010j\u001a\u0004\u0018\u00010kHÖ\u0003J\t\u0010l\u001a\u00020mHÖ\u0001J\t\u0010n\u001a\u00020\rHÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0011\u0010\u0014\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b;\u00104R\u0011\u0010\u0015\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b<\u00104R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b=\u00104R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b>\u00104R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b?\u00104R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b@\u00104R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bC\u0010,R\u0011\u0010\u001c\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\bD\u0010BR\u0011\u0010\u001d\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\bE\u00104R\u0011\u0010\u001e\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0013\u0010 \u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bH\u00104R\u0013\u0010!\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bI\u00104R\u0013\u0010\"\u001a\u0004\u0018\u00010#¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010KR\u001f\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010%¢\u0006\b\n\u0000\u001a\u0004\bL\u0010MR\u0013\u0010&\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bN\u00104¨\u0006o"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$TopBar;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "modifier", "Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "actions", "", "Lkotlinx/serialization/json/JsonElement;", "eventActions", "visibility", "Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "animation", "Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "id", "", "analytics", "Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "dataProvider", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "nudge", "Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", p497q7.SFMiYa.INSURANCE_VARIENT, "title", "subtitle", "toolbarColor", "titleColor", "subtitleColor", "navigationIcon", "toolbarActions", "content", "scrollBehavior", "enableSnap", "", "heroImageUrl", "statusBarScrimColor", "materialStyle", "Lcom/paytm/sprint/sdk/sdui/engine/MaterialStyle;", "bindings", "", "collapsedTitle", "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;Ljava/util/List;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/MaterialStyle;Ljava/util/Map;Ljava/lang/String;)V", "getModifier", "()Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "getActions", "()Ljava/util/List;", "getEventActions", "()Lkotlinx/serialization/json/JsonElement;", "getVisibility", "()Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "getAnimation", "()Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "getId", "()Ljava/lang/String;", "getAnalytics", "()Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "getDataProvider", "()Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "getNudge", "()Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "getVariant", "getTitle", "getSubtitle", "getToolbarColor", "getTitleColor", "getSubtitleColor", "getNavigationIcon", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getToolbarActions", "getContent", "getScrollBehavior", "getEnableSnap", "()Z", "getHeroImageUrl", "getStatusBarScrimColor", "getMaterialStyle", "()Lcom/paytm/sprint/sdk/sdui/engine/MaterialStyle;", "getBindings", "()Ljava/util/Map;", "getCollapsedTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class TopBar extends LayoutComponent {
        public static final int $stable = 0;
        private final List<JsonElement> actions;
        private final AnalyticsConfig analytics;
        private final AnimationConfig animation;
        private final Map<String, String> bindings;
        private final String collapsedTitle;
        private final LayoutComponent content;
        private final DataProviderConfig dataProvider;
        private final boolean enableSnap;
        private final JsonElement eventActions;
        private final String heroImageUrl;
        private final String id;
        private final MaterialStyle materialStyle;
        private final ComponentModifier modifier;
        private final LayoutComponent navigationIcon;
        private final NudgeConfig nudge;
        private final String scrollBehavior;
        private final String statusBarScrimColor;
        private final String subtitle;
        private final String subtitleColor;
        private final String title;
        private final String titleColor;
        private final List<LayoutComponent> toolbarActions;
        private final String toolbarColor;
        private final String variant;
        private final VisibilityConfig visibility;

        public /* synthetic */ TopBar(ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, String str2, String str3, String str4, String str5, String str6, String str7, LayoutComponent layoutComponent, List list2, LayoutComponent layoutComponent2, String str8, boolean z10, String str9, String str10, MaterialStyle materialStyle, Map map, String str11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : componentModifier, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : jsonElement, (i10 & 8) != 0 ? null : visibilityConfig, (i10 & 16) != 0 ? null : animationConfig, (i10 & 32) != 0 ? null : str, (i10 & 64) != 0 ? null : analyticsConfig, (i10 & 128) != 0 ? null : dataProviderConfig, (i10 & 256) != 0 ? null : nudgeConfig, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? "small" : str2, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? "" : str3, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str4, (i10 & 4096) != 0 ? null : str5, (i10 & 8192) != 0 ? null : str6, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str7, (32768 & i10) != 0 ? null : layoutComponent, (65536 & i10) != 0 ? CollectionsKt.emptyList() : list2, layoutComponent2, (262144 & i10) != 0 ? "exitUntilCollapsed" : str8, (524288 & i10) != 0 ? false : z10, (1048576 & i10) != 0 ? null : str9, (2097152 & i10) != 0 ? null : str10, (4194304 & i10) != 0 ? null : materialStyle, (8388608 & i10) != 0 ? null : map, (i10 & 16777216) != 0 ? null : str11);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TopBar copy$default(TopBar topBar, ComponentModifier componentModifier, List list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, String str2, String str3, String str4, String str5, String str6, String str7, LayoutComponent layoutComponent, List list2, LayoutComponent layoutComponent2, String str8, boolean z10, String str9, String str10, MaterialStyle materialStyle, Map map, String str11, int i10, Object obj) {
            String str12;
            Map map2;
            ComponentModifier componentModifier2 = (i10 & 1) != 0 ? topBar.modifier : componentModifier;
            List list3 = (i10 & 2) != 0 ? topBar.actions : list;
            JsonElement jsonElement2 = (i10 & 4) != 0 ? topBar.eventActions : jsonElement;
            VisibilityConfig visibilityConfig2 = (i10 & 8) != 0 ? topBar.visibility : visibilityConfig;
            AnimationConfig animationConfig2 = (i10 & 16) != 0 ? topBar.animation : animationConfig;
            String str13 = (i10 & 32) != 0 ? topBar.id : str;
            AnalyticsConfig analyticsConfig2 = (i10 & 64) != 0 ? topBar.analytics : analyticsConfig;
            DataProviderConfig dataProviderConfig2 = (i10 & 128) != 0 ? topBar.dataProvider : dataProviderConfig;
            NudgeConfig nudgeConfig2 = (i10 & 256) != 0 ? topBar.nudge : nudgeConfig;
            String str14 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? topBar.variant : str2;
            String str15 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? topBar.title : str3;
            String str16 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? topBar.subtitle : str4;
            String str17 = (i10 & 4096) != 0 ? topBar.toolbarColor : str5;
            String str18 = (i10 & 8192) != 0 ? topBar.titleColor : str6;
            ComponentModifier componentModifier3 = componentModifier2;
            String str19 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? topBar.subtitleColor : str7;
            LayoutComponent layoutComponent3 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? topBar.navigationIcon : layoutComponent;
            List list4 = (i10 & 65536) != 0 ? topBar.toolbarActions : list2;
            LayoutComponent layoutComponent4 = (i10 & 131072) != 0 ? topBar.content : layoutComponent2;
            String str20 = (i10 & 262144) != 0 ? topBar.scrollBehavior : str8;
            boolean z11 = (i10 & 524288) != 0 ? topBar.enableSnap : z10;
            String str21 = (i10 & 1048576) != 0 ? topBar.heroImageUrl : str9;
            String str22 = (i10 & 2097152) != 0 ? topBar.statusBarScrimColor : str10;
            MaterialStyle materialStyle2 = (i10 & 4194304) != 0 ? topBar.materialStyle : materialStyle;
            Map map3 = (i10 & 8388608) != 0 ? topBar.bindings : map;
            if ((i10 & 16777216) != 0) {
                map2 = map3;
                str12 = topBar.collapsedTitle;
            } else {
                str12 = str11;
                map2 = map3;
            }
            return topBar.copy(componentModifier3, list3, jsonElement2, visibilityConfig2, animationConfig2, str13, analyticsConfig2, dataProviderConfig2, nudgeConfig2, str14, str15, str16, str17, str18, str19, layoutComponent3, list4, layoutComponent4, str20, z11, str21, str22, materialStyle2, map2, str12);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ComponentModifier getModifier() {
            return this.modifier;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getVariant() {
            return this.variant;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getToolbarColor() {
            return this.toolbarColor;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getTitleColor() {
            return this.titleColor;
        }

        /* JADX INFO: renamed from: component15, reason: from getter */
        public final String getSubtitleColor() {
            return this.subtitleColor;
        }

        /* JADX INFO: renamed from: component16, reason: from getter */
        public final LayoutComponent getNavigationIcon() {
            return this.navigationIcon;
        }

        public final List<LayoutComponent> component17() {
            return this.toolbarActions;
        }

        /* JADX INFO: renamed from: component18, reason: from getter */
        public final LayoutComponent getContent() {
            return this.content;
        }

        /* JADX INFO: renamed from: component19, reason: from getter */
        public final String getScrollBehavior() {
            return this.scrollBehavior;
        }

        public final List<JsonElement> component2() {
            return this.actions;
        }

        /* JADX INFO: renamed from: component20, reason: from getter */
        public final boolean getEnableSnap() {
            return this.enableSnap;
        }

        /* JADX INFO: renamed from: component21, reason: from getter */
        public final String getHeroImageUrl() {
            return this.heroImageUrl;
        }

        /* JADX INFO: renamed from: component22, reason: from getter */
        public final String getStatusBarScrimColor() {
            return this.statusBarScrimColor;
        }

        /* JADX INFO: renamed from: component23, reason: from getter */
        public final MaterialStyle getMaterialStyle() {
            return this.materialStyle;
        }

        public final Map<String, String> component24() {
            return this.bindings;
        }

        /* JADX INFO: renamed from: component25, reason: from getter */
        public final String getCollapsedTitle() {
            return this.collapsedTitle;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JsonElement getEventActions() {
            return this.eventActions;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final VisibilityConfig getVisibility() {
            return this.visibility;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final AnimationConfig getAnimation() {
            return this.animation;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final TopBar copy(ComponentModifier modifier, List<? extends JsonElement> actions, JsonElement eventActions, VisibilityConfig visibility, AnimationConfig animation, String id2, AnalyticsConfig analytics, DataProviderConfig dataProvider, NudgeConfig nudge, String variant, String title, String subtitle, String toolbarColor, String titleColor, String subtitleColor, LayoutComponent navigationIcon, List<? extends LayoutComponent> toolbarActions, LayoutComponent content, String scrollBehavior, boolean enableSnap, String heroImageUrl, String statusBarScrimColor, MaterialStyle materialStyle, Map<String, String> bindings, String collapsedTitle) {
            Intrinsics.checkNotNullParameter(variant, "variant");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(toolbarActions, "toolbarActions");
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(scrollBehavior, "scrollBehavior");
            return new TopBar(modifier, actions, eventActions, visibility, animation, id2, analytics, dataProvider, nudge, variant, title, subtitle, toolbarColor, titleColor, subtitleColor, navigationIcon, toolbarActions, content, scrollBehavior, enableSnap, heroImageUrl, statusBarScrimColor, materialStyle, bindings, collapsedTitle);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TopBar)) {
                return false;
            }
            TopBar topBar = (TopBar) other;
            return Intrinsics.areEqual(this.modifier, topBar.modifier) && Intrinsics.areEqual(this.actions, topBar.actions) && Intrinsics.areEqual(this.eventActions, topBar.eventActions) && Intrinsics.areEqual(this.visibility, topBar.visibility) && Intrinsics.areEqual(this.animation, topBar.animation) && Intrinsics.areEqual(this.id, topBar.id) && Intrinsics.areEqual(this.analytics, topBar.analytics) && Intrinsics.areEqual(this.dataProvider, topBar.dataProvider) && Intrinsics.areEqual(this.nudge, topBar.nudge) && Intrinsics.areEqual(this.variant, topBar.variant) && Intrinsics.areEqual(this.title, topBar.title) && Intrinsics.areEqual(this.subtitle, topBar.subtitle) && Intrinsics.areEqual(this.toolbarColor, topBar.toolbarColor) && Intrinsics.areEqual(this.titleColor, topBar.titleColor) && Intrinsics.areEqual(this.subtitleColor, topBar.subtitleColor) && Intrinsics.areEqual(this.navigationIcon, topBar.navigationIcon) && Intrinsics.areEqual(this.toolbarActions, topBar.toolbarActions) && Intrinsics.areEqual(this.content, topBar.content) && Intrinsics.areEqual(this.scrollBehavior, topBar.scrollBehavior) && this.enableSnap == topBar.enableSnap && Intrinsics.areEqual(this.heroImageUrl, topBar.heroImageUrl) && Intrinsics.areEqual(this.statusBarScrimColor, topBar.statusBarScrimColor) && Intrinsics.areEqual(this.materialStyle, topBar.materialStyle) && Intrinsics.areEqual(this.bindings, topBar.bindings) && Intrinsics.areEqual(this.collapsedTitle, topBar.collapsedTitle);
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public List<JsonElement> getActions() {
            return this.actions;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public AnimationConfig getAnimation() {
            return this.animation;
        }

        public final Map<String, String> getBindings() {
            return this.bindings;
        }

        public final String getCollapsedTitle() {
            return this.collapsedTitle;
        }

        public final LayoutComponent getContent() {
            return this.content;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public DataProviderConfig getDataProvider() {
            return this.dataProvider;
        }

        public final boolean getEnableSnap() {
            return this.enableSnap;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public JsonElement getEventActions() {
            return this.eventActions;
        }

        public final String getHeroImageUrl() {
            return this.heroImageUrl;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public String getId() {
            return this.id;
        }

        public final MaterialStyle getMaterialStyle() {
            return this.materialStyle;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public ComponentModifier getModifier() {
            return this.modifier;
        }

        public final LayoutComponent getNavigationIcon() {
            return this.navigationIcon;
        }

        public final NudgeConfig getNudge() {
            return this.nudge;
        }

        public final String getScrollBehavior() {
            return this.scrollBehavior;
        }

        public final String getStatusBarScrimColor() {
            return this.statusBarScrimColor;
        }

        public final String getSubtitle() {
            return this.subtitle;
        }

        public final String getSubtitleColor() {
            return this.subtitleColor;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getTitleColor() {
            return this.titleColor;
        }

        public final List<LayoutComponent> getToolbarActions() {
            return this.toolbarActions;
        }

        public final String getToolbarColor() {
            return this.toolbarColor;
        }

        public final String getVariant() {
            return this.variant;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.LayoutComponent
        public VisibilityConfig getVisibility() {
            return this.visibility;
        }

        public int hashCode() {
            ComponentModifier componentModifier = this.modifier;
            int iHashCode = (componentModifier == null ? 0 : componentModifier.hashCode()) * 31;
            List<JsonElement> list = this.actions;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            JsonElement jsonElement = this.eventActions;
            int iHashCode3 = (iHashCode2 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
            VisibilityConfig visibilityConfig = this.visibility;
            int iHashCode4 = (iHashCode3 + (visibilityConfig == null ? 0 : visibilityConfig.hashCode())) * 31;
            AnimationConfig animationConfig = this.animation;
            int iHashCode5 = (iHashCode4 + (animationConfig == null ? 0 : animationConfig.hashCode())) * 31;
            String str = this.id;
            int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
            AnalyticsConfig analyticsConfig = this.analytics;
            int iHashCode7 = (iHashCode6 + (analyticsConfig == null ? 0 : analyticsConfig.hashCode())) * 31;
            DataProviderConfig dataProviderConfig = this.dataProvider;
            int iHashCode8 = (iHashCode7 + (dataProviderConfig == null ? 0 : dataProviderConfig.hashCode())) * 31;
            NudgeConfig nudgeConfig = this.nudge;
            int iHashCode9 = (((((iHashCode8 + (nudgeConfig == null ? 0 : nudgeConfig.hashCode())) * 31) + this.variant.hashCode()) * 31) + this.title.hashCode()) * 31;
            String str2 = this.subtitle;
            int iHashCode10 = (iHashCode9 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.toolbarColor;
            int iHashCode11 = (iHashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.titleColor;
            int iHashCode12 = (iHashCode11 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.subtitleColor;
            int iHashCode13 = (iHashCode12 + (str5 == null ? 0 : str5.hashCode())) * 31;
            LayoutComponent layoutComponent = this.navigationIcon;
            int iHashCode14 = (((((((((iHashCode13 + (layoutComponent == null ? 0 : layoutComponent.hashCode())) * 31) + this.toolbarActions.hashCode()) * 31) + this.content.hashCode()) * 31) + this.scrollBehavior.hashCode()) * 31) + Boolean.hashCode(this.enableSnap)) * 31;
            String str6 = this.heroImageUrl;
            int iHashCode15 = (iHashCode14 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.statusBarScrimColor;
            int iHashCode16 = (iHashCode15 + (str7 == null ? 0 : str7.hashCode())) * 31;
            MaterialStyle materialStyle = this.materialStyle;
            int iHashCode17 = (iHashCode16 + (materialStyle == null ? 0 : materialStyle.hashCode())) * 31;
            Map<String, String> map = this.bindings;
            int iHashCode18 = (iHashCode17 + (map == null ? 0 : map.hashCode())) * 31;
            String str8 = this.collapsedTitle;
            return iHashCode18 + (str8 != null ? str8.hashCode() : 0);
        }

        public String toString() {
            return "TopBar(modifier=" + this.modifier + ", actions=" + this.actions + ", eventActions=" + this.eventActions + ", visibility=" + this.visibility + ", animation=" + this.animation + ", id=" + this.id + ", analytics=" + this.analytics + ", dataProvider=" + this.dataProvider + ", nudge=" + this.nudge + ", variant=" + this.variant + ", title=" + this.title + ", subtitle=" + this.subtitle + ", toolbarColor=" + this.toolbarColor + ", titleColor=" + this.titleColor + ", subtitleColor=" + this.subtitleColor + ", navigationIcon=" + this.navigationIcon + ", toolbarActions=" + this.toolbarActions + ", content=" + this.content + ", scrollBehavior=" + this.scrollBehavior + ", enableSnap=" + this.enableSnap + ", heroImageUrl=" + this.heroImageUrl + ", statusBarScrimColor=" + this.statusBarScrimColor + ", materialStyle=" + this.materialStyle + ", bindings=" + this.bindings + ", collapsedTitle=" + this.collapsedTitle + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public TopBar(ComponentModifier componentModifier, List<? extends JsonElement> list, JsonElement jsonElement, VisibilityConfig visibilityConfig, AnimationConfig animationConfig, String str, AnalyticsConfig analyticsConfig, DataProviderConfig dataProviderConfig, NudgeConfig nudgeConfig, String variant, String title, String str2, String str3, String str4, String str5, LayoutComponent layoutComponent, List<? extends LayoutComponent> toolbarActions, LayoutComponent content, String scrollBehavior, boolean z10, String str6, String str7, MaterialStyle materialStyle, Map<String, String> map, String str8) {
            super(null);
            Intrinsics.checkNotNullParameter(variant, "variant");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(toolbarActions, "toolbarActions");
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(scrollBehavior, "scrollBehavior");
            this.modifier = componentModifier;
            this.actions = list;
            this.eventActions = jsonElement;
            this.visibility = visibilityConfig;
            this.animation = animationConfig;
            this.id = str;
            this.analytics = analyticsConfig;
            this.dataProvider = dataProviderConfig;
            this.nudge = nudgeConfig;
            this.variant = variant;
            this.title = title;
            this.subtitle = str2;
            this.toolbarColor = str3;
            this.titleColor = str4;
            this.subtitleColor = str5;
            this.navigationIcon = layoutComponent;
            this.toolbarActions = toolbarActions;
            this.content = content;
            this.scrollBehavior = scrollBehavior;
            this.enableSnap = z10;
            this.heroImageUrl = str6;
            this.statusBarScrimColor = str7;
            this.materialStyle = materialStyle;
            this.bindings = map;
            this.collapsedTitle = str8;
        }
    }
}
