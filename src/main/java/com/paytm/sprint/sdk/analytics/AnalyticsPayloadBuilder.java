package com.paytm.sprint.sdk.analytics;

import com.paytm.sprint.sdk.platform.TimeUtils_androidKt;
import com.paytm.sprint.sdk.sdui.actions.ActionEvent;
import com.paytm.sprint.sdk.sdui.engine.LayoutComponent;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\tH\u0002J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u0012"}, d2 = {"Lcom/paytm/sprint/sdk/analytics/AnalyticsPayloadBuilder;", "", "<init>", "()V", "buildPayload", "Lcom/paytm/sprint/sdk/analytics/AnalyticsPayload;", "state", "Lcom/paytm/sprint/sdk/analytics/AnalyticsState;", "generateEventName", "", "getComponentTypeName", "component", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "buildComponentInfo", "Lcom/paytm/sprint/sdk/analytics/ComponentInfo;", "path", "buildInteractionInfo", "Lcom/paytm/sprint/sdk/analytics/InteractionInfo;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AnalyticsPayloadBuilder {
    public static final int $stable = 0;
    public static final AnalyticsPayloadBuilder INSTANCE = new AnalyticsPayloadBuilder();

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ActionEvent.values().length];
            try {
                iArr[ActionEvent.ON_CLICK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ActionEvent.ON_CHANGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ActionEvent.ON_FOCUS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ActionEvent.ON_BLUR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ActionEvent.ON_TOGGLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ActionEvent.ON_APPEAR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ActionEvent.ON_DISAPPEAR.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ActionEvent.ON_LOAD.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ActionEvent.ON_SCROLL.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ActionEvent.ON_SWIPE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[ActionEvent.ON_LONG_PRESS.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[ActionEvent.ON_ITEM_CLICK.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[ActionEvent.ON_SUBMIT.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[ActionEvent.ON_RESET.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private AnalyticsPayloadBuilder() {
    }

    private final ComponentInfo buildComponentInfo(LayoutComponent component, String path) {
        return new ComponentInfo(component.getId(), getComponentTypeName(component), path);
    }

    private final InteractionInfo buildInteractionInfo(AnalyticsState state) {
        String string;
        switch (WhenMappings.$EnumSwitchMapping$0[state.getEventType().ordinal()]) {
            case 1:
                return InteractionInfo.Click.INSTANCE;
            case 2:
                Object interactionValue = state.getInteractionValue();
                if (interactionValue == null || (string = interactionValue.toString()) == null) {
                    string = "";
                }
                return new InteractionInfo.Change(string, string.length());
            case 3:
                return InteractionInfo.Focus.INSTANCE;
            case 4:
                return InteractionInfo.Blur.INSTANCE;
            case 5:
                Object interactionValue2 = state.getInteractionValue();
                Boolean bool = interactionValue2 instanceof Boolean ? (Boolean) interactionValue2 : null;
                boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                return new InteractionInfo.Toggle(zBooleanValue, !zBooleanValue);
            case 6:
                return InteractionInfo.Appear.INSTANCE;
            case 7:
                return InteractionInfo.Disappear.INSTANCE;
            case 8:
                return InteractionInfo.Load.INSTANCE;
            case 9:
                Object interactionValue3 = state.getInteractionValue();
                Map mapEmptyMap = interactionValue3 instanceof Map ? (Map) interactionValue3 : null;
                if (mapEmptyMap == null) {
                    mapEmptyMap = MapsKt.emptyMap();
                }
                Object obj = mapEmptyMap.get("position");
                Number number = obj instanceof Number ? (Number) obj : null;
                int iIntValue = number != null ? number.intValue() : 0;
                Object obj2 = mapEmptyMap.get("delta");
                Number number2 = obj2 instanceof Number ? (Number) obj2 : null;
                return new InteractionInfo.Scroll(iIntValue, number2 != null ? number2.intValue() : 0);
            case 10:
                Object interactionValue4 = state.getInteractionValue();
                Map mapEmptyMap2 = interactionValue4 instanceof Map ? (Map) interactionValue4 : null;
                if (mapEmptyMap2 == null) {
                    mapEmptyMap2 = MapsKt.emptyMap();
                }
                Object obj3 = mapEmptyMap2.get("direction");
                String str = obj3 instanceof String ? (String) obj3 : null;
                if (str == null) {
                    str = SDKConstants.UNKNOWN;
                }
                Object obj4 = mapEmptyMap2.get("distance");
                Number number3 = obj4 instanceof Number ? (Number) obj4 : null;
                return new InteractionInfo.Swipe(str, number3 != null ? number3.floatValue() : 0.0f);
            case 11:
                return InteractionInfo.LongPress.INSTANCE;
            case 12:
                JsonElement dataJson = state.getDataJson();
                if (dataJson == null) {
                    dataJson = new JsonObject(MapsKt.emptyMap());
                }
                Integer itemIndex = state.getItemIndex();
                return new InteractionInfo.ItemClick(itemIndex != null ? itemIndex.intValue() : 0, dataJson);
            case 13:
                return InteractionInfo.Submit.INSTANCE;
            case 14:
                return InteractionInfo.Reset.INSTANCE;
            default:
                return InteractionInfo.Click.INSTANCE;
        }
    }

    private final String generateEventName(AnalyticsState state) {
        String eventName;
        EventConfig analyticsConfig = state.getAnalyticsConfig();
        if (analyticsConfig != null && (eventName = analyticsConfig.getEventName()) != null) {
            return eventName;
        }
        String componentTypeName = getComponentTypeName(state.getComponent());
        Locale locale = Locale.ROOT;
        String lowerCase = componentTypeName.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String lowerCase2 = state.getEventType().name().toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        return lowerCase + "_" + StringsKt.removePrefix(lowerCase2, (CharSequence) "on_");
    }

    private final String getComponentTypeName(LayoutComponent component) {
        if (component instanceof LayoutComponent.Column) {
            return "Column";
        }
        if (component instanceof LayoutComponent.Row) {
            return "Row";
        }
        if (component instanceof LayoutComponent.Box) {
            return "Box";
        }
        if (component instanceof LayoutComponent.Text) {
            return "Text";
        }
        if (component instanceof LayoutComponent.RichText) {
            return "RichText";
        }
        if (component instanceof LayoutComponent.Button) {
            return "Button";
        }
        if (component instanceof LayoutComponent.Card) {
            return "Card";
        }
        if (component instanceof LayoutComponent.Image) {
            return SFConstants.IMAGE;
        }
        if (component instanceof LayoutComponent.Rive) {
            return "Rive";
        }
        if (component instanceof LayoutComponent.Spacer) {
            return "Spacer";
        }
        if (component instanceof LayoutComponent.LazyList) {
            return "LazyList";
        }
        if (component instanceof LayoutComponent.LazyGrid) {
            return "LazyGrid";
        }
        if (component instanceof LayoutComponent.Divider) {
            return "Divider";
        }
        if (component instanceof LayoutComponent.Icon) {
            return "Icon";
        }
        if (component instanceof LayoutComponent.TextField) {
            return "TextField";
        }
        if (component instanceof LayoutComponent.SearchBar) {
            return "SearchBar";
        }
        if (component instanceof LayoutComponent.Checkbox) {
            return "Checkbox";
        }
        if (component instanceof LayoutComponent.Switch) {
            return "Switch";
        }
        if (component instanceof LayoutComponent.LinearProgress) {
            return "LinearProgress";
        }
        if (component instanceof LayoutComponent.CircularProgress) {
            return "CircularProgress";
        }
        if (component instanceof LayoutComponent.Custom) {
            String type = ((LayoutComponent.Custom) component).getType();
            return type.length() == 0 ? "Custom" : type;
        }
        if (component instanceof LayoutComponent.RefNode) {
            return "TemplateBundleRef";
        }
        if (component instanceof LayoutComponent.Dialog) {
            return "Dialog";
        }
        if (component instanceof LayoutComponent.BottomSheet) {
            return "BottomSheet";
        }
        if (component instanceof LayoutComponent.Tabs) {
            return "Tabs";
        }
        if (component instanceof LayoutComponent.CollapsingLayout) {
            return "CollapsingLayout";
        }
        if (component instanceof LayoutComponent.TopBar) {
            return "TopBar";
        }
        if (component instanceof LayoutComponent.Lottie) {
            return "Lottie";
        }
        throw new NoWhenBranchMatchedException();
    }

    public final AnalyticsPayload buildPayload(AnalyticsState state) {
        Map<String, String> mapEmptyMap;
        Intrinsics.checkNotNullParameter(state, "state");
        String strGenerateEventName = generateEventName(state);
        String lowerCase = state.getEventType().name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String strRemovePrefix = StringsKt.removePrefix(lowerCase, (CharSequence) "on_");
        ComponentInfo componentInfoBuildComponentInfo = buildComponentInfo(state.getComponent(), state.getComponentPath());
        InteractionInfo interactionInfoBuildInteractionInfo = buildInteractionInfo(state);
        EventConfig analyticsConfig = state.getAnalyticsConfig();
        if (analyticsConfig == null || (mapEmptyMap = analyticsConfig.getProperties()) == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        return new AnalyticsPayload(strGenerateEventName, strRemovePrefix, TimeUtils_androidKt.currentTimeMillis(), componentInfoBuildComponentInfo, interactionInfoBuildInteractionInfo, mapEmptyMap, state.getDataJson());
    }
}
