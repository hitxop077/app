package com.paytm.sprint.sdk.sdui.actions;

import com.paytm.sprint.sdk.debug.SprintLogger;
import com.paytm.sprint.sdk.sdui.engine.DataProviderConfigKt;
import com.paytm.sprint.sdk.template.BundleInstances;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;
import p176fn.XDu.zkhTrzmEWKTQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u008c\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\u00152\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00010\u00182\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020#2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020&2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020)2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020,2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020/2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u0002022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u0002052\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u0002082\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020;2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020>2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b?\u0010@J\u0017\u0010B\u001a\u00020A2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\bB\u0010CJ\u0017\u0010E\u001a\u00020D2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\bE\u0010FJ\u0017\u0010H\u001a\u00020G2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\bH\u0010IJ\u0017\u0010K\u001a\u00020J2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\bK\u0010LJ\u0017\u0010N\u001a\u00020M2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\bN\u0010OJ\u0017\u0010Q\u001a\u00020P2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\bQ\u0010RJ\u0017\u0010T\u001a\u00020S2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\bT\u0010UJ\u0017\u0010W\u001a\u00020V2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\bW\u0010XJ\u0017\u0010Z\u001a\u00020Y2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\bZ\u0010[J\u0017\u0010]\u001a\u00020\\2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b]\u0010^J\u0017\u0010`\u001a\u00020_2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b`\u0010aJ\u0017\u0010c\u001a\u00020b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\bc\u0010dJ\u0017\u0010f\u001a\u00020e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\bf\u0010gJ\u0017\u0010i\u001a\u00020h2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\bi\u0010jJ\u0017\u0010l\u001a\u00020k2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\bl\u0010mJ\u0017\u0010o\u001a\u00020n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\bo\u0010pJ\u0017\u0010r\u001a\u00020q2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\br\u0010sJ\u0017\u0010u\u001a\u00020t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\bu\u0010vJ\u0017\u0010x\u001a\u00020w2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\bx\u0010yJ%\u0010{\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u00182\b\u0010z\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b{\u0010|J\u0017\u0010}\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b}\u0010~J!\u0010\u0081\u0001\u001a\t\u0012\u0005\u0012\u00030\u0080\u00010\u007f2\b\u0010z\u001a\u0004\u0018\u00010\u001c¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u001d\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0080\u00012\b\u0010z\u001a\u0004\u0018\u00010\u001c¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J-\u0010\u0086\u0001\u001a\u0016\u0012\u0005\u0012\u00030\u0085\u0001\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0080\u00010\u007f0\u00182\b\u0010z\u001a\u0004\u0018\u00010\u001c¢\u0006\u0005\b\u0086\u0001\u0010|J:\u0010\u0086\u0001\u001a\u0016\u0012\u0005\u0012\u00030\u0085\u0001\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0080\u00010\u007f0\u00182\b\u0010z\u001a\u0004\u0018\u00010\u001c2\b\u0010\u0088\u0001\u001a\u00030\u0087\u0001H\u0000¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J,\u0010\u008b\u0001\u001a\u0015\u0012\u0004\u0012\u00020\u0019\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0080\u00010\u007f0\u00182\b\u0010z\u001a\u0004\u0018\u00010\u001c¢\u0006\u0005\b\u008b\u0001\u0010|J\u001d\u0010\u008f\u0001\u001a\u00030\u008c\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u001c\u0010\u0092\u0001\u001a\u00030\u0091\u00012\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u0019¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0095\u0001\u0010\u009c\u0001\u001an\u0012\u0016\u0012\u00140\u0019¢\u0006\u000f\b\u0095\u0001\u0012\n\b\u0096\u0001\u0012\u0005\b\b(\u0097\u0001\u0012\u0016\u0012\u00140\u0019¢\u0006\u000f\b\u0095\u0001\u0012\n\b\u0096\u0001\u0012\u0005\b\b(\u0098\u0001\u0012\u0018\u0012\u0016\u0018\u00010\u0019¢\u0006\u000f\b\u0095\u0001\u0012\n\b\u0096\u0001\u0012\u0005\b\b(\u0099\u0001\u0012\u0016\u0012\u00140\u0019¢\u0006\u000f\b\u0095\u0001\u0012\n\b\u0096\u0001\u0012\u0005\b\b(\u009a\u0001\u0012\u0005\u0012\u00030\u009b\u0001\u0018\u00010\u0094\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009c\u0001\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0006\b \u0001\u0010¡\u0001R\u0018\u0010£\u0001\u001a\u00030¢\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001¨\u0006¥\u0001"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/ActionParser;", "", "<init>", "()V", "Lkotlinx/serialization/json/JsonObject;", "obj", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Deeplink;", "parseDeeplink", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/actions/Action$Deeplink;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$GoBack;", "parseGoBack", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/actions/Action$GoBack;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$FinishHost;", "parseFinishHost", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/actions/Action$FinishHost;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$OpenSprintUI;", "parseOpenSprintUI", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/actions/Action$OpenSprintUI;", "Lcom/paytm/sprint/sdk/sdui/actions/LayoutConfig;", "parseLayoutConfig", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/actions/LayoutConfig;", "Lcom/paytm/sprint/sdk/sdui/actions/DataConfig;", "parseDataConfig", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/actions/DataConfig;", "", "", "parseMetaCommands", "(Lkotlinx/serialization/json/JsonObject;)Ljava/util/Map;", "Lkotlinx/serialization/json/JsonElement;", "value", "parseMetaCommandValue", "(Lkotlinx/serialization/json/JsonElement;)Ljava/lang/Object;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$OpenSprintDeeplink;", "parseLaunchSprintDeeplink", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/actions/Action$OpenSprintDeeplink;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$OpenSprintDialog;", "parseOpenSprintDialog", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/actions/Action$OpenSprintDialog;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$OpenSprintBottomSheet;", "parseOpenSprintBottomSheet", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/actions/Action$OpenSprintBottomSheet;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$SetState;", "parseSetState", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/actions/Action$SetState;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$ScrollTo;", "parseScrollTo", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/actions/Action$ScrollTo;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$RequestFocus;", "parseRequestFocus", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/actions/Action$RequestFocus;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$TriggerOnChange;", "parseTriggerOnChange", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/actions/Action$TriggerOnChange;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$ResetForm;", "parseResetForm", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/actions/Action$ResetForm;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$SubmitDialog;", "parseSubmitDialog", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/actions/Action$SubmitDialog;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$SubmitForm;", "parseSubmitForm", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/actions/Action$SubmitForm;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$HttpRequest;", "parseHttpRequest", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/actions/Action$HttpRequest;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$TriggerAnimation;", "parseTriggerAnimation", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/actions/Action$TriggerAnimation;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$TriggerRiveInput;", "parseTriggerRiveInput", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/actions/Action$TriggerRiveInput;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$ShowToast;", "parseShowToast", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/actions/Action$ShowToast;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$ShowDialog;", "parseShowDialog", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/actions/Action$ShowDialog;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$ValidateForm;", "parseValidateForm", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/actions/Action$ValidateForm;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Validate;", "parseValidate", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/actions/Action$Validate;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Log;", "parseLog", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/actions/Action$Log;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Delay;", "parseDelay", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/actions/Action$Delay;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Vibrate;", "parseVibrate", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/actions/Action$Vibrate;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$CopyToClipboard;", "parseCopyToClipboard", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/actions/Action$CopyToClipboard;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$DispatchEvent;", "parseDispatchEvent", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/actions/Action$DispatchEvent;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Emit;", "parseEmit", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/actions/Action$Emit;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Sequence;", "parseSequence", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/actions/Action$Sequence;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Parallel;", "parseParallel", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/actions/Action$Parallel;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Condition;", "parseCondition", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/actions/Action$Condition;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Debounce;", "parseDebounce", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/actions/Action$Debounce;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Loop;", "parseLoop", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/actions/Action$Loop;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Switch;", "parseSwitch", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/actions/Action$Switch;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$CustomSprintAction;", "parseCustomSprintAction", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/actions/Action$CustomSprintAction;", "element", "parseStringMap", "(Lkotlinx/serialization/json/JsonElement;)Ljava/util/Map;", "stringifyMapValue", "(Lkotlinx/serialization/json/JsonElement;)Ljava/lang/String;", "", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "parseActions", "(Lkotlinx/serialization/json/JsonElement;)Ljava/util/List;", "parseAction", "(Lkotlinx/serialization/json/JsonElement;)Lcom/paytm/sprint/sdk/sdui/actions/Action;", "Lcom/paytm/sprint/sdk/sdui/actions/ActionEvent;", "parseEventActions", "", "customEventsHandled", "parseEventActions$sprint_sdk_release", "(Lkotlinx/serialization/json/JsonElement;Z)Ljava/util/Map;", "parseCustomEventActions", "Lcom/paytm/sprint/sdk/sdui/actions/ActionOptions;", "parseActionOptions$sprint_sdk_release", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/actions/ActionOptions;", "parseActionOptions", "raw", "Lcom/paytm/sprint/sdk/sdui/actions/DelegateScope;", "parseDelegateScope", "(Ljava/lang/String;)Lcom/paytm/sprint/sdk/sdui/actions/DelegateScope;", "Lkotlin/Function4;", "Lkotlin/ParameterName;", "name", "reason", "key", "detail", "rawJson", "", "droppedActionSink", "Lkotlin/jvm/functions/Function4;", "getDroppedActionSink", "()Lkotlin/jvm/functions/Function4;", "setDroppedActionSink", "(Lkotlin/jvm/functions/Function4;)V", "LDb/AAnYcst;", "json", "LDb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ActionParser {
    private static Function4<? super String, ? super String, ? super String, ? super String, Unit> droppedActionSink;
    public static final ActionParser INSTANCE = new ActionParser();
    private static final Db.AAnYcst json = Db.Jg4Z0Io9.aXYSYCVY(null, new Function1() { // from class: com.paytm.sprint.sdk.sdui.actions.JQAVH
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ActionParser.json$lambda$0((Db.N1vNRFSd) obj);
        }
    }, 1, null);
    public static final int $stable = 8;

    private ActionParser() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(Db.N1vNRFSd Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.osx7Pl0E(true);
        Json.dUI84(true);
        Json.eLbhX59K(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence parseActionOptions$lambda$12$lambda$11(IosActionOptions.Dismissal it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2.getWire();
    }

    private final Action.Condition parseCondition(JsonObject obj) {
        String strDUI84;
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        JsonElement jsonElement3;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonElement jsonElement4 = (JsonElement) obj.get("params");
        JsonObject jsonObjectYxejkub = jsonElement4 != null ? Db.JQAVH.yxejkub(jsonElement4) : null;
        if (jsonObjectYxejkub == null || (jsonElement3 = (JsonElement) jsonObjectYxejkub.get("condition")) == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement3)) == null || (strDUI84 = jsonPrimitiveMTWLV2.dUI84()) == null) {
            JsonElement jsonElement5 = (JsonElement) obj.get("condition");
            strDUI84 = (jsonElement5 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement5)) == null) ? "" : jsonPrimitiveMTWLV.dUI84();
        }
        if (jsonObjectYxejkub == null || (jsonElement = (JsonElement) jsonObjectYxejkub.get("then")) == null) {
            jsonElement = (JsonElement) obj.get("then");
        }
        List<Action> actions = parseActions(jsonElement);
        if (jsonObjectYxejkub == null || (jsonElement2 = (JsonElement) jsonObjectYxejkub.get("else")) == null) {
            jsonElement2 = (JsonElement) obj.get("else");
        }
        return new Action.Condition(strDUI84, actions, parseActions(jsonElement2));
    }

    private final Action.CopyToClipboard parseCopyToClipboard(JsonObject obj) {
        String strDUI84;
        JsonPrimitive jsonPrimitiveMTWLV;
        boolean zBooleanValue;
        JsonPrimitive jsonPrimitiveMTWLV2;
        String strDUI85;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitiveMTWLV5;
        String strDUI86;
        JsonElement jsonElement2;
        JsonPrimitive jsonPrimitiveMTWLV6;
        JsonElement jsonElement3;
        JsonPrimitive jsonPrimitiveMTWLV7;
        Boolean boolOsx7Pl0E;
        JsonElement jsonElement4;
        JsonPrimitive jsonPrimitiveMTWLV8;
        JsonElement jsonElement5 = (JsonElement) obj.get("params");
        String strDUI87 = null;
        JsonObject jsonObjectYxejkub = jsonElement5 != null ? Db.JQAVH.yxejkub(jsonElement5) : null;
        if (jsonObjectYxejkub == null || (jsonElement4 = (JsonElement) jsonObjectYxejkub.get("value")) == null || (jsonPrimitiveMTWLV8 = Db.JQAVH.mTWLV(jsonElement4)) == null || (strDUI84 = jsonPrimitiveMTWLV8.dUI84()) == null) {
            JsonElement jsonElement6 = (JsonElement) obj.get("value");
            strDUI84 = (jsonElement6 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement6)) == null) ? "" : jsonPrimitiveMTWLV.dUI84();
        }
        if (jsonObjectYxejkub == null || (jsonElement3 = (JsonElement) jsonObjectYxejkub.get("showToast")) == null || (jsonPrimitiveMTWLV7 = Db.JQAVH.mTWLV(jsonElement3)) == null || (boolOsx7Pl0E = Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV7)) == null) {
            JsonElement jsonElement7 = (JsonElement) obj.get("showToast");
            Boolean boolOsx7Pl0E2 = (jsonElement7 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement7)) == null) ? null : Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV2);
            zBooleanValue = boolOsx7Pl0E2 != null ? boolOsx7Pl0E2.booleanValue() : true;
        } else {
            zBooleanValue = boolOsx7Pl0E.booleanValue();
        }
        if (jsonObjectYxejkub == null || (jsonElement2 = (JsonElement) jsonObjectYxejkub.get("toastMessage")) == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement2)) == null || (strDUI85 = jsonPrimitiveMTWLV6.dUI84()) == null) {
            JsonElement jsonElement8 = (JsonElement) obj.get("toastMessage");
            strDUI85 = (jsonElement8 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement8)) == null) ? "Copied to clipboard" : jsonPrimitiveMTWLV3.dUI84();
        }
        if (jsonObjectYxejkub == null || (jsonElement = (JsonElement) jsonObjectYxejkub.get("condition")) == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement)) == null || (strDUI86 = jsonPrimitiveMTWLV5.dUI84()) == null) {
            JsonElement jsonElement9 = (JsonElement) obj.get("condition");
            if (jsonElement9 != null && (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement9)) != null) {
                strDUI87 = jsonPrimitiveMTWLV4.dUI84();
            }
        } else {
            strDUI87 = strDUI86;
        }
        return new Action.CopyToClipboard(strDUI84, zBooleanValue, strDUI85, strDUI87);
    }

    private final Action.CustomSprintAction parseCustomSprintAction(JsonObject obj) {
        String str;
        JsonPrimitive jsonPrimitiveMTWLV;
        String str2;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        String strDUI84;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonElement jsonElement3;
        String strDUI85;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonPrimitive jsonPrimitiveMTWLV5;
        JsonElement jsonElement4;
        JsonElement jsonElement5;
        JsonElement jsonElement6;
        JsonPrimitive jsonPrimitiveMTWLV6;
        String strDUI86;
        JsonElement jsonElement7;
        JsonPrimitive jsonPrimitiveMTWLV7;
        JsonElement jsonElement8;
        JsonPrimitive jsonPrimitiveMTWLV8;
        JsonElement jsonElement9;
        JsonPrimitive jsonPrimitiveMTWLV9;
        String strDUI87;
        JsonElement jsonElement10;
        JsonPrimitive jsonPrimitiveMTWLV10;
        JsonElement jsonElement11 = (JsonElement) obj.get("params");
        String strDUI88 = null;
        JsonObject jsonObjectYxejkub = jsonElement11 != null ? Db.JQAVH.yxejkub(jsonElement11) : null;
        String strDUI89 = "";
        if (jsonObjectYxejkub == null || (jsonElement10 = (JsonElement) jsonObjectYxejkub.get("delegate")) == null || (jsonPrimitiveMTWLV10 = Db.JQAVH.mTWLV(jsonElement10)) == null || (strDUI84 = jsonPrimitiveMTWLV10.dUI84()) == null) {
            JsonElement jsonElement12 = (JsonElement) obj.get("delegate");
            if (jsonElement12 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement12)) == null) {
                str = "";
            } else {
                String strDUI810 = jsonPrimitiveMTWLV.dUI84();
                str = strDUI810;
            }
        } else {
            str = strDUI810;
        }
        if (jsonObjectYxejkub == null || (jsonElement9 = (JsonElement) jsonObjectYxejkub.get("method")) == null || (jsonPrimitiveMTWLV9 = Db.JQAVH.mTWLV(jsonElement9)) == null || (strDUI87 = jsonPrimitiveMTWLV9.dUI84()) == null) {
            JsonElement jsonElement13 = (JsonElement) obj.get("method");
            if (jsonElement13 != null && (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement13)) != null) {
                strDUI89 = jsonPrimitiveMTWLV2.dUI84();
            }
            str2 = strDUI89;
        } else {
            str2 = strDUI87;
        }
        if (jsonObjectYxejkub == null || (jsonElement = (JsonElement) jsonObjectYxejkub.get("onSuccess")) == null) {
            jsonElement = (JsonElement) obj.get("onSuccess");
        }
        int size = parseActions(jsonElement).size();
        if (jsonObjectYxejkub == null || (jsonElement2 = (JsonElement) jsonObjectYxejkub.get("onFailure")) == null) {
            jsonElement2 = (JsonElement) obj.get("onFailure");
        }
        int size2 = parseActions(jsonElement2).size();
        if (jsonObjectYxejkub == null || (jsonElement8 = (JsonElement) jsonObjectYxejkub.get("delegateScope")) == null || (jsonPrimitiveMTWLV8 = Db.JQAVH.mTWLV(jsonElement8)) == null || (strDUI84 = Db.JQAVH.dUI84(jsonPrimitiveMTWLV8)) == null) {
            JsonElement jsonElement14 = (JsonElement) obj.get("delegateScope");
            strDUI84 = (jsonElement14 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement14)) == null) ? null : Db.JQAVH.dUI84(jsonPrimitiveMTWLV3);
        }
        SprintLogger sprintLogger = SprintLogger.INSTANCE;
        SprintLogger.Level level = SprintLogger.Level.DEBUG;
        if (sprintLogger.isEnabled(level)) {
            sprintLogger.log(level, "ActionParser", "Parsing customSprintAction - delegate='" + str + "', method='" + str2 + "', delegateScope=" + strDUI84 + ", onSuccess=" + size + ", onFailure=" + size2);
        }
        if (jsonObjectYxejkub == null || (jsonElement3 = (JsonElement) jsonObjectYxejkub.get("args")) == null) {
            jsonElement3 = (JsonElement) obj.get("args");
        }
        Map<String, String> stringMap = parseStringMap(jsonElement3);
        if (jsonObjectYxejkub == null || (jsonElement7 = (JsonElement) jsonObjectYxejkub.get("storeResultIn")) == null || (jsonPrimitiveMTWLV7 = Db.JQAVH.mTWLV(jsonElement7)) == null || (strDUI85 = jsonPrimitiveMTWLV7.dUI84()) == null) {
            JsonElement jsonElement15 = (JsonElement) obj.get("storeResultIn");
            strDUI85 = (jsonElement15 == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement15)) == null) ? null : jsonPrimitiveMTWLV4.dUI84();
        }
        if (jsonObjectYxejkub == null || (jsonElement6 = (JsonElement) jsonObjectYxejkub.get("condition")) == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement6)) == null || (strDUI86 = jsonPrimitiveMTWLV6.dUI84()) == null) {
            JsonElement jsonElement16 = (JsonElement) obj.get("condition");
            if (jsonElement16 != null && (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement16)) != null) {
                strDUI88 = jsonPrimitiveMTWLV5.dUI84();
            }
        } else {
            strDUI88 = strDUI86;
        }
        if (jsonObjectYxejkub == null || (jsonElement4 = (JsonElement) jsonObjectYxejkub.get("onSuccess")) == null) {
            jsonElement4 = (JsonElement) obj.get("onSuccess");
        }
        List<Action> actions = parseActions(jsonElement4);
        if (jsonObjectYxejkub == null || (jsonElement5 = (JsonElement) jsonObjectYxejkub.get("onFailure")) == null) {
            jsonElement5 = (JsonElement) obj.get("onFailure");
        }
        return new Action.CustomSprintAction(str, str2, stringMap, strDUI85, strDUI88, actions, parseActions(jsonElement5), parseDelegateScope(strDUI84));
    }

    private final DataConfig parseDataConfig(JsonObject obj) {
        String strDUI84;
        String str;
        JsonPrimitive jsonPrimitiveMTWLV;
        String str2;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonObject jsonObjectYxejkub;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonPrimitive jsonPrimitiveMTWLV5;
        JsonPrimitive jsonPrimitiveMTWLV6;
        if (obj == null) {
            return new DataConfig("", null, null, null, MapsKt.emptyMap(), null, 34, null);
        }
        JsonElement jsonElement = (JsonElement) obj.get("dataUrl");
        if (jsonElement == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement)) == null || (strDUI84 = jsonPrimitiveMTWLV6.dUI84()) == null) {
            strDUI84 = "";
        }
        String str3 = strDUI84;
        JsonElement jsonElement2 = (JsonElement) obj.get("dataUrlTag");
        JsonObject jsonObjectYxejkub2 = null;
        if (jsonElement2 == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement2)) == null || (strDUI84 = jsonPrimitiveMTWLV5.dUI84()) == null) {
            JsonElement jsonElement3 = (JsonElement) obj.get("data_url_tag");
            if (jsonElement3 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement3)) == null) {
                str = null;
            } else {
                String strDUI85 = jsonPrimitiveMTWLV.dUI84();
                str = strDUI85;
            }
        } else {
            str = strDUI85;
        }
        if (StringsKt.isBlank(str3) && (str == null || StringsKt.isBlank(str))) {
            throw new IllegalArgumentException("Either dataUrl or dataUrlTag is required in data config");
        }
        JsonElement jsonElement4 = (JsonElement) obj.get("dataType");
        String strDUI86 = (jsonElement4 == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement4)) == null) ? null : jsonPrimitiveMTWLV4.dUI84();
        JsonElement jsonElement5 = (JsonElement) obj.get("dataCacheTag");
        if (jsonElement5 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement5)) == null || (strDUI84 = jsonPrimitiveMTWLV3.dUI84()) == null) {
            JsonElement jsonElement6 = (JsonElement) obj.get("data_cache_tag");
            if (jsonElement6 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement6)) == null) {
                str2 = null;
            } else {
                String strDUI87 = jsonPrimitiveMTWLV2.dUI84();
                str2 = strDUI87;
            }
        } else {
            str2 = strDUI87;
        }
        JsonElement jsonElement7 = (JsonElement) obj.get("meta_commands");
        if (jsonElement7 == null || (jsonObjectYxejkub = Db.JQAVH.yxejkub(jsonElement7)) == null) {
            JsonElement jsonElement8 = (JsonElement) obj.get("metaCommands");
            if (jsonElement8 != null) {
                jsonObjectYxejkub2 = Db.JQAVH.yxejkub(jsonElement8);
            }
        } else {
            jsonObjectYxejkub2 = jsonObjectYxejkub;
        }
        return new DataConfig(str3, str, strDUI86, str2, parseMetaCommands(jsonObjectYxejkub2), null, 32, null);
    }

    private final Action.Debounce parseDebounce(JsonObject obj) {
        JsonElement jsonElement;
        long jLongValue;
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonElement jsonElement2;
        JsonPrimitive jsonPrimitiveMTWLV3;
        String strDUI84;
        JsonElement jsonElement3;
        JsonPrimitive jsonPrimitiveMTWLV4;
        Long lRtsRj;
        JsonElement jsonElement4 = (JsonElement) obj.get("params");
        String strDUI85 = null;
        JsonObject jsonObjectYxejkub = jsonElement4 != null ? Db.JQAVH.yxejkub(jsonElement4) : null;
        if (jsonObjectYxejkub == null || (jsonElement = (JsonElement) jsonObjectYxejkub.get("action")) == null) {
            jsonElement = (JsonElement) obj.get("action");
        }
        Action action = parseAction(jsonElement);
        if (action == null) {
            throw new IllegalArgumentException("Debounce action requires a valid action to debounce");
        }
        if (jsonObjectYxejkub == null || (jsonElement3 = (JsonElement) jsonObjectYxejkub.get("ms")) == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement3)) == null || (lRtsRj = Db.JQAVH.rtsRj(jsonPrimitiveMTWLV4)) == null) {
            JsonElement jsonElement5 = (JsonElement) obj.get("ms");
            Long lRtsRj2 = (jsonElement5 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement5)) == null) ? null : Db.JQAVH.rtsRj(jsonPrimitiveMTWLV);
            jLongValue = lRtsRj2 != null ? lRtsRj2.longValue() : 300L;
        } else {
            jLongValue = lRtsRj.longValue();
        }
        if (jsonObjectYxejkub == null || (jsonElement2 = (JsonElement) jsonObjectYxejkub.get("condition")) == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement2)) == null || (strDUI84 = jsonPrimitiveMTWLV3.dUI84()) == null) {
            JsonElement jsonElement6 = (JsonElement) obj.get("condition");
            if (jsonElement6 != null && (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement6)) != null) {
                strDUI85 = jsonPrimitiveMTWLV2.dUI84();
            }
        } else {
            strDUI85 = strDUI84;
        }
        return new Action.Debounce(action, jLongValue, strDUI85);
    }

    private final Action.Deeplink parseDeeplink(JsonObject obj) {
        String strDUI84;
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitiveMTWLV3;
        String strDUI85;
        JsonElement jsonElement2;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonElement jsonElement3 = (JsonElement) obj.get("params");
        String strDUI86 = null;
        JsonObject jsonObjectYxejkub = jsonElement3 != null ? Db.JQAVH.yxejkub(jsonElement3) : null;
        if (jsonObjectYxejkub == null || (jsonElement2 = (JsonElement) jsonObjectYxejkub.get("url")) == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement2)) == null || (strDUI84 = jsonPrimitiveMTWLV4.dUI84()) == null) {
            JsonElement jsonElement4 = (JsonElement) obj.get("url");
            strDUI84 = (jsonElement4 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement4)) == null) ? "" : jsonPrimitiveMTWLV.dUI84();
        }
        if (jsonObjectYxejkub == null || (jsonElement = (JsonElement) jsonObjectYxejkub.get("condition")) == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement)) == null || (strDUI85 = jsonPrimitiveMTWLV3.dUI84()) == null) {
            JsonElement jsonElement5 = (JsonElement) obj.get("condition");
            if (jsonElement5 != null && (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement5)) != null) {
                strDUI86 = jsonPrimitiveMTWLV2.dUI84();
            }
        } else {
            strDUI86 = strDUI85;
        }
        return new Action.Deeplink(strDUI84, strDUI86);
    }

    private final Action.Delay parseDelay(JsonObject obj) {
        long jLongValue;
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitiveMTWLV3;
        String strDUI84;
        JsonElement jsonElement2;
        JsonPrimitive jsonPrimitiveMTWLV4;
        Long lRtsRj;
        JsonElement jsonElement3 = (JsonElement) obj.get("params");
        String strDUI85 = null;
        JsonObject jsonObjectYxejkub = jsonElement3 != null ? Db.JQAVH.yxejkub(jsonElement3) : null;
        if (jsonObjectYxejkub == null || (jsonElement2 = (JsonElement) jsonObjectYxejkub.get("ms")) == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement2)) == null || (lRtsRj = Db.JQAVH.rtsRj(jsonPrimitiveMTWLV4)) == null) {
            JsonElement jsonElement4 = (JsonElement) obj.get("ms");
            Long lRtsRj2 = (jsonElement4 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement4)) == null) ? null : Db.JQAVH.rtsRj(jsonPrimitiveMTWLV);
            jLongValue = lRtsRj2 != null ? lRtsRj2.longValue() : 0L;
        } else {
            jLongValue = lRtsRj.longValue();
        }
        if (jsonObjectYxejkub == null || (jsonElement = (JsonElement) jsonObjectYxejkub.get("condition")) == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement)) == null || (strDUI84 = jsonPrimitiveMTWLV3.dUI84()) == null) {
            JsonElement jsonElement5 = (JsonElement) obj.get("condition");
            if (jsonElement5 != null && (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement5)) != null) {
                strDUI85 = jsonPrimitiveMTWLV2.dUI84();
            }
        } else {
            strDUI85 = strDUI84;
        }
        return new Action.Delay(jLongValue, strDUI85);
    }

    private final Action.DispatchEvent parseDispatchEvent(JsonObject obj) {
        String strDUI84;
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonElement jsonElement2;
        JsonPrimitive jsonPrimitiveMTWLV3;
        String strDUI85;
        JsonElement jsonElement3;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonElement jsonElement4 = (JsonElement) obj.get("params");
        String strDUI86 = null;
        JsonObject jsonObjectYxejkub = jsonElement4 != null ? Db.JQAVH.yxejkub(jsonElement4) : null;
        if (jsonObjectYxejkub == null || (jsonElement3 = (JsonElement) jsonObjectYxejkub.get(GAUtil.EVENT)) == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement3)) == null || (strDUI84 = jsonPrimitiveMTWLV4.dUI84()) == null) {
            JsonElement jsonElement5 = (JsonElement) obj.get(GAUtil.EVENT);
            strDUI84 = (jsonElement5 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement5)) == null) ? "" : jsonPrimitiveMTWLV.dUI84();
        }
        if (jsonObjectYxejkub == null || (jsonElement = (JsonElement) jsonObjectYxejkub.get("payload")) == null) {
            jsonElement = (JsonElement) obj.get("payload");
        }
        Map<String, String> stringMap = parseStringMap(jsonElement);
        if (jsonObjectYxejkub == null || (jsonElement2 = (JsonElement) jsonObjectYxejkub.get("condition")) == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement2)) == null || (strDUI85 = jsonPrimitiveMTWLV3.dUI84()) == null) {
            JsonElement jsonElement6 = (JsonElement) obj.get("condition");
            if (jsonElement6 != null && (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement6)) != null) {
                strDUI86 = jsonPrimitiveMTWLV2.dUI84();
            }
        } else {
            strDUI86 = strDUI85;
        }
        return new Action.DispatchEvent(strDUI84, stringMap, strDUI86);
    }

    private final Action.Emit parseEmit(JsonObject obj) {
        String strDUI84;
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonElement jsonElement2;
        JsonPrimitive jsonPrimitiveMTWLV3;
        String strDUI85;
        JsonElement jsonElement3;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonElement jsonElement4 = (JsonElement) obj.get("params");
        String strDUI86 = null;
        JsonObject jsonObjectYxejkub = jsonElement4 != null ? Db.JQAVH.yxejkub(jsonElement4) : null;
        if (jsonObjectYxejkub == null || (jsonElement3 = (JsonElement) jsonObjectYxejkub.get(GAUtil.EVENT)) == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement3)) == null || (strDUI84 = jsonPrimitiveMTWLV4.dUI84()) == null) {
            JsonElement jsonElement5 = (JsonElement) obj.get(GAUtil.EVENT);
            strDUI84 = (jsonElement5 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement5)) == null) ? "" : jsonPrimitiveMTWLV.dUI84();
        }
        if (jsonObjectYxejkub == null || (jsonElement = (JsonElement) jsonObjectYxejkub.get("payload")) == null) {
            jsonElement = (JsonElement) obj.get("payload");
        }
        Map<String, String> stringMap = parseStringMap(jsonElement);
        if (jsonObjectYxejkub == null || (jsonElement2 = (JsonElement) jsonObjectYxejkub.get("condition")) == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement2)) == null || (strDUI85 = jsonPrimitiveMTWLV3.dUI84()) == null) {
            JsonElement jsonElement6 = (JsonElement) obj.get("condition");
            if (jsonElement6 != null && (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement6)) != null) {
                strDUI86 = jsonPrimitiveMTWLV2.dUI84();
            }
        } else {
            strDUI86 = strDUI85;
        }
        return new Action.Emit(strDUI84, stringMap, strDUI86);
    }

    private final Action.FinishHost parseFinishHost(JsonObject obj) {
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitiveMTWLV2;
        String strDUI84;
        JsonElement jsonElement2 = (JsonElement) obj.get("params");
        String strDUI85 = null;
        JsonObject jsonObjectYxejkub = jsonElement2 != null ? Db.JQAVH.yxejkub(jsonElement2) : null;
        if (jsonObjectYxejkub == null || (jsonElement = (JsonElement) jsonObjectYxejkub.get("condition")) == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement)) == null || (strDUI84 = jsonPrimitiveMTWLV2.dUI84()) == null) {
            JsonElement jsonElement3 = (JsonElement) obj.get("condition");
            if (jsonElement3 != null && (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement3)) != null) {
                strDUI85 = jsonPrimitiveMTWLV.dUI84();
            }
        } else {
            strDUI85 = strDUI84;
        }
        return new Action.FinishHost(strDUI85);
    }

    private final Action.GoBack parseGoBack(JsonObject obj) {
        String strDUI84;
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonElement jsonElement3 = (JsonElement) obj.get("params");
        JsonObject jsonObjectYxejkub = jsonElement3 != null ? Db.JQAVH.yxejkub(jsonElement3) : null;
        if (jsonObjectYxejkub == null || (jsonElement2 = (JsonElement) jsonObjectYxejkub.get("condition")) == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement2)) == null || (strDUI84 = jsonPrimitiveMTWLV2.dUI84()) == null) {
            JsonElement jsonElement4 = (JsonElement) obj.get("condition");
            strDUI84 = (jsonElement4 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement4)) == null) ? null : jsonPrimitiveMTWLV.dUI84();
        }
        if (jsonObjectYxejkub == null || (jsonElement = (JsonElement) jsonObjectYxejkub.get("options")) == null) {
            jsonElement = (JsonElement) obj.get("options");
        }
        return new Action.GoBack(strDUI84, parseActionOptions$sprint_sdk_release(jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null));
    }

    private final Action.HttpRequest parseHttpRequest(JsonObject obj) {
        String strDUI84;
        JsonPrimitive jsonPrimitiveMTWLV;
        String strDUI85;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonElement jsonElement;
        String str;
        String str2;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonElement jsonElement2;
        JsonElement jsonElement3;
        JsonElement jsonElement4;
        JsonPrimitive jsonPrimitiveMTWLV4;
        String strDUI86;
        JsonElement jsonElement5;
        JsonElement jsonElement6;
        JsonPrimitive jsonPrimitiveMTWLV5;
        JsonElement jsonElement7;
        JsonPrimitive jsonPrimitiveMTWLV6;
        JsonElement jsonElement8 = (JsonElement) obj.get("params");
        String strDUI87 = null;
        JsonObject jsonObjectYxejkub = jsonElement8 != null ? Db.JQAVH.yxejkub(jsonElement8) : null;
        if (jsonObjectYxejkub == null || (jsonElement7 = (JsonElement) jsonObjectYxejkub.get("url")) == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement7)) == null || (strDUI84 = jsonPrimitiveMTWLV6.dUI84()) == null) {
            JsonElement jsonElement9 = (JsonElement) obj.get("url");
            strDUI84 = (jsonElement9 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement9)) == null) ? "" : jsonPrimitiveMTWLV.dUI84();
        }
        String str3 = strDUI84;
        if (jsonObjectYxejkub == null || (jsonElement6 = (JsonElement) jsonObjectYxejkub.get("method")) == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement6)) == null || (strDUI85 = jsonPrimitiveMTWLV5.dUI84()) == null) {
            JsonElement jsonElement10 = (JsonElement) obj.get("method");
            strDUI85 = (jsonElement10 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement10)) == null) ? "GET" : jsonPrimitiveMTWLV2.dUI84();
        }
        String str4 = strDUI85;
        if (jsonObjectYxejkub == null || (jsonElement = (JsonElement) jsonObjectYxejkub.get("headers")) == null) {
            jsonElement = (JsonElement) obj.get("headers");
        }
        Map<String, String> stringMap = parseStringMap(jsonElement);
        if (jsonObjectYxejkub == null || (jsonElement5 = (JsonElement) jsonObjectYxejkub.get(ScanNPayPaymentsConstants.BODY)) == null || (string = jsonElement5.toString()) == null) {
            JsonElement jsonElement11 = (JsonElement) obj.get(ScanNPayPaymentsConstants.BODY);
            if (jsonElement11 != null) {
                String string = jsonElement11.toString();
                str = string;
            } else {
                str = null;
            }
        } else {
            str = string;
        }
        if (jsonObjectYxejkub == null || (jsonElement4 = (JsonElement) jsonObjectYxejkub.get("condition")) == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement4)) == null || (strDUI86 = jsonPrimitiveMTWLV4.dUI84()) == null) {
            JsonElement jsonElement12 = (JsonElement) obj.get("condition");
            if (jsonElement12 != null && (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement12)) != null) {
                strDUI87 = jsonPrimitiveMTWLV3.dUI84();
            }
            str2 = strDUI87;
        } else {
            str2 = strDUI86;
        }
        if (jsonObjectYxejkub == null || (jsonElement2 = (JsonElement) jsonObjectYxejkub.get("onSuccess")) == null) {
            jsonElement2 = (JsonElement) obj.get("onSuccess");
        }
        List<Action> actions = parseActions(jsonElement2);
        if (jsonObjectYxejkub == null || (jsonElement3 = (JsonElement) jsonObjectYxejkub.get("onFailure")) == null) {
            jsonElement3 = (JsonElement) obj.get("onFailure");
        }
        return new Action.HttpRequest(str3, str4, stringMap, str, str2, actions, parseActions(jsonElement3));
    }

    private final Action.OpenSprintDeeplink parseLaunchSprintDeeplink(JsonObject obj) {
        String strDUI84;
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        JsonElement jsonElement3;
        JsonPrimitive jsonPrimitiveMTWLV3;
        String strDUI85;
        JsonElement jsonElement4;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonElement jsonElement5 = (JsonElement) obj.get("params");
        String strDUI86 = null;
        JsonObject jsonObjectYxejkub = jsonElement5 != null ? Db.JQAVH.yxejkub(jsonElement5) : null;
        if (jsonObjectYxejkub == null || (jsonElement4 = (JsonElement) jsonObjectYxejkub.get("deeplinkUrl")) == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement4)) == null || (strDUI84 = jsonPrimitiveMTWLV4.dUI84()) == null) {
            JsonElement jsonElement6 = (JsonElement) obj.get("deeplinkUrl");
            strDUI84 = (jsonElement6 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement6)) == null) ? "" : jsonPrimitiveMTWLV.dUI84();
        }
        if (jsonObjectYxejkub == null || (jsonElement3 = (JsonElement) jsonObjectYxejkub.get("condition")) == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement3)) == null || (strDUI85 = jsonPrimitiveMTWLV3.dUI84()) == null) {
            JsonElement jsonElement7 = (JsonElement) obj.get("condition");
            if (jsonElement7 != null && (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement7)) != null) {
                strDUI86 = jsonPrimitiveMTWLV2.dUI84();
            }
        } else {
            strDUI86 = strDUI85;
        }
        if (jsonObjectYxejkub == null || (jsonElement = (JsonElement) jsonObjectYxejkub.get("onSuccess")) == null) {
            jsonElement = (JsonElement) obj.get("onSuccess");
        }
        List<Action> actions = parseActions(jsonElement);
        if (jsonObjectYxejkub == null || (jsonElement2 = (JsonElement) jsonObjectYxejkub.get("onFailure")) == null) {
            jsonElement2 = (JsonElement) obj.get("onFailure");
        }
        return new Action.OpenSprintDeeplink(strDUI84, strDUI86, actions, parseActions(jsonElement2));
    }

    private final LayoutConfig parseLayoutConfig(JsonObject obj) {
        String strDUI84;
        String str;
        JsonPrimitive jsonPrimitiveMTWLV;
        String str2;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonObject jsonObjectYxejkub;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonPrimitive jsonPrimitiveMTWLV5;
        JsonPrimitive jsonPrimitiveMTWLV6;
        if (obj == null) {
            throw new IllegalArgumentException("Layout config is required for openSprintUI action");
        }
        JsonElement jsonElement = (JsonElement) obj.get("layoutUrl");
        if (jsonElement == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement)) == null || (strDUI84 = jsonPrimitiveMTWLV6.dUI84()) == null) {
            strDUI84 = "";
        }
        String str3 = strDUI84;
        JsonElement jsonElement2 = (JsonElement) obj.get("layoutUrlTag");
        JsonObject jsonObjectYxejkub2 = null;
        if (jsonElement2 == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement2)) == null || (strDUI84 = jsonPrimitiveMTWLV5.dUI84()) == null) {
            JsonElement jsonElement3 = (JsonElement) obj.get("layout_url_tag");
            if (jsonElement3 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement3)) == null) {
                str = null;
            } else {
                String strDUI85 = jsonPrimitiveMTWLV.dUI84();
                str = strDUI85;
            }
        } else {
            str = strDUI85;
        }
        if (StringsKt.isBlank(str3) && (str == null || StringsKt.isBlank(str))) {
            throw new IllegalArgumentException("Either layoutUrl or layoutUrlTag is required in layout config");
        }
        JsonElement jsonElement4 = (JsonElement) obj.get(p497q7.SFMiYa.EXTRA_LAYOUT_TYPE);
        String strDUI86 = (jsonElement4 == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement4)) == null) ? null : jsonPrimitiveMTWLV4.dUI84();
        JsonElement jsonElement5 = (JsonElement) obj.get("layoutCacheTag");
        if (jsonElement5 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement5)) == null || (strDUI84 = jsonPrimitiveMTWLV3.dUI84()) == null) {
            JsonElement jsonElement6 = (JsonElement) obj.get("layout_cache_tag");
            if (jsonElement6 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement6)) == null) {
                str2 = null;
            } else {
                String strDUI87 = jsonPrimitiveMTWLV2.dUI84();
                str2 = strDUI87;
            }
        } else {
            str2 = strDUI87;
        }
        JsonElement jsonElement7 = (JsonElement) obj.get("meta_commands");
        if (jsonElement7 == null || (jsonObjectYxejkub = Db.JQAVH.yxejkub(jsonElement7)) == null) {
            JsonElement jsonElement8 = (JsonElement) obj.get("metaCommands");
            if (jsonElement8 != null) {
                jsonObjectYxejkub2 = Db.JQAVH.yxejkub(jsonElement8);
            }
        } else {
            jsonObjectYxejkub2 = jsonObjectYxejkub;
        }
        return new LayoutConfig(str3, str, strDUI86, str2, parseMetaCommands(jsonObjectYxejkub2));
    }

    private final Action.Log parseLog(JsonObject obj) {
        String strDUI84;
        JsonPrimitive jsonPrimitiveMTWLV;
        String strDUI85;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitiveMTWLV4;
        String strDUI86;
        JsonElement jsonElement2;
        JsonPrimitive jsonPrimitiveMTWLV5;
        JsonElement jsonElement3;
        JsonPrimitive jsonPrimitiveMTWLV6;
        JsonElement jsonElement4 = (JsonElement) obj.get("params");
        String strDUI87 = null;
        JsonObject jsonObjectYxejkub = jsonElement4 != null ? Db.JQAVH.yxejkub(jsonElement4) : null;
        if (jsonObjectYxejkub == null || (jsonElement3 = (JsonElement) jsonObjectYxejkub.get("message")) == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement3)) == null || (strDUI84 = jsonPrimitiveMTWLV6.dUI84()) == null) {
            JsonElement jsonElement5 = (JsonElement) obj.get("message");
            strDUI84 = (jsonElement5 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement5)) == null) ? "" : jsonPrimitiveMTWLV.dUI84();
        }
        if (jsonObjectYxejkub == null || (jsonElement2 = (JsonElement) jsonObjectYxejkub.get("level")) == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement2)) == null || (strDUI85 = jsonPrimitiveMTWLV5.dUI84()) == null) {
            JsonElement jsonElement6 = (JsonElement) obj.get("level");
            strDUI85 = (jsonElement6 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement6)) == null) ? p497q7.SFMiYa.KEY_SEATS_INFO : jsonPrimitiveMTWLV2.dUI84();
        }
        if (jsonObjectYxejkub == null || (jsonElement = (JsonElement) jsonObjectYxejkub.get("condition")) == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement)) == null || (strDUI86 = jsonPrimitiveMTWLV4.dUI84()) == null) {
            JsonElement jsonElement7 = (JsonElement) obj.get("condition");
            if (jsonElement7 != null && (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement7)) != null) {
                strDUI87 = jsonPrimitiveMTWLV3.dUI84();
            }
        } else {
            strDUI87 = strDUI86;
        }
        return new Action.Log(strDUI84, strDUI85, strDUI87);
    }

    private final Action.Loop parseLoop(JsonObject obj) {
        JsonElement jsonElement;
        int iIntValue;
        JsonPrimitive jsonPrimitiveMTWLV;
        long jLongValue;
        JsonPrimitive jsonPrimitiveMTWLV2;
        String str;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonElement jsonElement2;
        JsonPrimitive jsonPrimitiveMTWLV4;
        String strDUI84;
        JsonElement jsonElement3;
        JsonPrimitive jsonPrimitiveMTWLV5;
        Long lRtsRj;
        JsonElement jsonElement4;
        JsonPrimitive jsonPrimitiveMTWLV6;
        Integer numUTIfLNK0;
        JsonElement jsonElement5 = (JsonElement) obj.get("params");
        String strDUI85 = null;
        JsonObject jsonObjectYxejkub = jsonElement5 != null ? Db.JQAVH.yxejkub(jsonElement5) : null;
        if (jsonObjectYxejkub == null || (jsonElement = (JsonElement) jsonObjectYxejkub.get("action")) == null) {
            jsonElement = (JsonElement) obj.get("action");
        }
        Action action = parseAction(jsonElement);
        if (action == null) {
            throw new IllegalArgumentException("Loop action requires a valid action to repeat");
        }
        if (jsonObjectYxejkub == null || (jsonElement4 = (JsonElement) jsonObjectYxejkub.get("count")) == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement4)) == null || (numUTIfLNK0 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV6)) == null) {
            JsonElement jsonElement6 = (JsonElement) obj.get("count");
            Integer numUTIfLNK1 = (jsonElement6 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement6)) == null) ? null : Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV);
            iIntValue = numUTIfLNK1 != null ? numUTIfLNK1.intValue() : 1;
        } else {
            iIntValue = numUTIfLNK0.intValue();
        }
        int i10 = iIntValue;
        if (jsonObjectYxejkub == null || (jsonElement3 = (JsonElement) jsonObjectYxejkub.get("delayMs")) == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement3)) == null || (lRtsRj = Db.JQAVH.rtsRj(jsonPrimitiveMTWLV5)) == null) {
            JsonElement jsonElement7 = (JsonElement) obj.get("delayMs");
            Long lRtsRj2 = (jsonElement7 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement7)) == null) ? null : Db.JQAVH.rtsRj(jsonPrimitiveMTWLV2);
            jLongValue = lRtsRj2 != null ? lRtsRj2.longValue() : 0L;
        } else {
            jLongValue = lRtsRj.longValue();
        }
        long j10 = jLongValue;
        if (jsonObjectYxejkub == null || (jsonElement2 = (JsonElement) jsonObjectYxejkub.get("condition")) == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement2)) == null || (strDUI84 = jsonPrimitiveMTWLV4.dUI84()) == null) {
            JsonElement jsonElement8 = (JsonElement) obj.get("condition");
            if (jsonElement8 != null && (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement8)) != null) {
                strDUI85 = jsonPrimitiveMTWLV3.dUI84();
            }
            str = strDUI85;
        } else {
            str = strDUI84;
        }
        return new Action.Loop(action, i10, j10, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object parseMetaCommandValue(JsonElement value) {
        if (value instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) value;
            if (jsonPrimitive.qLLw0g()) {
                return jsonPrimitive.dUI84();
            }
            if (Db.JQAVH.osx7Pl0E(jsonPrimitive) != null) {
                Boolean boolOsx7Pl0E = Db.JQAVH.osx7Pl0E(jsonPrimitive);
                Intrinsics.checkNotNull(boolOsx7Pl0E);
                return boolOsx7Pl0E;
            }
            if (Db.JQAVH.rtsRj(jsonPrimitive) != null) {
                Long lRtsRj = Db.JQAVH.rtsRj(jsonPrimitive);
                Intrinsics.checkNotNull(lRtsRj);
                return lRtsRj;
            }
            if (Db.JQAVH.rjljd6i(jsonPrimitive) == null) {
                return jsonPrimitive.dUI84();
            }
            Double dRjljd6i = Db.JQAVH.rjljd6i(jsonPrimitive);
            Intrinsics.checkNotNull(dRjljd6i);
            return dRjljd6i;
        }
        if (value instanceof JsonObject) {
            Set<Map.Entry<String, JsonElement>> setEntrySet = ((JsonObject) value).entrySet();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10)), 16));
            Iterator<T> it2 = setEntrySet.iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                Pair pair = TuplesKt.to((String) entry.getKey(), INSTANCE.parseMetaCommandValue((JsonElement) entry.getValue()));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            return linkedHashMap;
        }
        if (!(value instanceof JsonArray)) {
            return value instanceof JsonNull ? "" : value.toString();
        }
        Iterable iterable = (Iterable) value;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        Iterator it3 = iterable.iterator();
        while (it3.hasNext()) {
            arrayList.add(INSTANCE.parseMetaCommandValue((JsonElement) it3.next()));
        }
        return arrayList;
    }

    private final Map<String, Object> parseMetaCommands(JsonObject obj) {
        if (obj == null) {
            return MapsKt.emptyMap();
        }
        Set<Map.Entry<String, JsonElement>> setEntrySet = obj.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10)), 16));
        Iterator<T> it2 = setEntrySet.iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            Pair pair = TuplesKt.to((String) entry.getKey(), INSTANCE.parseMetaCommandValue((JsonElement) entry.getValue()));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    private final Action.OpenSprintBottomSheet parseOpenSprintBottomSheet(JsonObject obj) {
        String strDUI84;
        JsonPrimitive jsonPrimitiveMTWLV;
        String str;
        JsonPrimitive jsonPrimitiveMTWLV2;
        String strDUI85;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonPrimitive jsonPrimitiveMTWLV5;
        String strDUI86;
        JsonPrimitive jsonPrimitiveMTWLV6;
        JsonElement jsonElement2;
        JsonPrimitive jsonPrimitiveMTWLV7;
        JsonPrimitive jsonPrimitiveMTWLV8;
        String strDUI87;
        JsonPrimitive jsonPrimitiveMTWLV9;
        String strDUI88;
        JsonPrimitive jsonPrimitiveMTWLV10;
        String strDUI89;
        JsonPrimitive jsonPrimitiveMTWLV11;
        JsonElement jsonElement3;
        String strDUI810;
        JsonPrimitive jsonPrimitiveMTWLV12;
        String str2;
        JsonPrimitive jsonPrimitiveMTWLV13;
        JsonElement jsonElement4;
        JsonPrimitive jsonPrimitiveMTWLV14;
        String strDUI811;
        JsonElement jsonElement5;
        JsonPrimitive jsonPrimitiveMTWLV15;
        JsonElement jsonElement6;
        JsonPrimitive jsonPrimitiveMTWLV16;
        JsonElement jsonElement7;
        JsonPrimitive jsonPrimitiveMTWLV17;
        JsonElement jsonElement8;
        JsonPrimitive jsonPrimitiveMTWLV18;
        JsonElement jsonElement9;
        JsonPrimitive jsonPrimitiveMTWLV19;
        JsonElement jsonElement10;
        JsonPrimitive jsonPrimitiveMTWLV20;
        JsonElement jsonElement11;
        JsonPrimitive jsonPrimitiveMTWLV21;
        String strDUI812;
        JsonElement jsonElement12;
        JsonPrimitive jsonPrimitiveMTWLV22;
        JsonElement jsonElement13 = (JsonElement) obj.get("params");
        String strDUI813 = null;
        JsonObject jsonObjectYxejkub = jsonElement13 != null ? Db.JQAVH.yxejkub(jsonElement13) : null;
        String strDUI814 = "";
        if (jsonObjectYxejkub == null || (jsonElement12 = (JsonElement) jsonObjectYxejkub.get("layoutUrl")) == null || (jsonPrimitiveMTWLV22 = Db.JQAVH.mTWLV(jsonElement12)) == null || (strDUI84 = jsonPrimitiveMTWLV22.dUI84()) == null) {
            JsonElement jsonElement14 = (JsonElement) obj.get("layoutUrl");
            strDUI84 = (jsonElement14 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement14)) == null) ? "" : jsonPrimitiveMTWLV.dUI84();
        }
        if (jsonObjectYxejkub == null || (jsonElement11 = (JsonElement) jsonObjectYxejkub.get("dataUrl")) == null || (jsonPrimitiveMTWLV21 = Db.JQAVH.mTWLV(jsonElement11)) == null || (strDUI812 = jsonPrimitiveMTWLV21.dUI84()) == null) {
            JsonElement jsonElement15 = (JsonElement) obj.get("dataUrl");
            if (jsonElement15 != null && (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement15)) != null) {
                strDUI814 = jsonPrimitiveMTWLV2.dUI84();
            }
            str = strDUI814;
        } else {
            str = strDUI812;
        }
        if (jsonObjectYxejkub == null || (jsonElement10 = (JsonElement) jsonObjectYxejkub.get("layoutUrlTag")) == null || (jsonPrimitiveMTWLV20 = Db.JQAVH.mTWLV(jsonElement10)) == null || (strDUI85 = jsonPrimitiveMTWLV20.dUI84()) == null) {
            JsonElement jsonElement16 = (JsonElement) obj.get("layoutUrlTag");
            if (jsonElement16 == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement16)) == null) {
                strDUI85 = (jsonObjectYxejkub == null || (jsonElement = (JsonElement) jsonObjectYxejkub.get("layoutUt")) == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement)) == null) ? null : jsonPrimitiveMTWLV4.dUI84();
                if (strDUI85 == null) {
                    JsonElement jsonElement17 = (JsonElement) obj.get("layoutUt");
                    strDUI85 = (jsonElement17 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement17)) == null) ? null : jsonPrimitiveMTWLV3.dUI84();
                }
            } else {
                strDUI85 = jsonPrimitiveMTWLV5.dUI84();
            }
        }
        if (jsonObjectYxejkub == null || (jsonElement9 = (JsonElement) jsonObjectYxejkub.get("dataUrlTag")) == null || (jsonPrimitiveMTWLV19 = Db.JQAVH.mTWLV(jsonElement9)) == null || (strDUI86 = jsonPrimitiveMTWLV19.dUI84()) == null) {
            JsonElement jsonElement18 = (JsonElement) obj.get("dataUrlTag");
            if (jsonElement18 == null || (jsonPrimitiveMTWLV8 = Db.JQAVH.mTWLV(jsonElement18)) == null) {
                strDUI86 = (jsonObjectYxejkub == null || (jsonElement2 = (JsonElement) jsonObjectYxejkub.get("dataUt")) == null || (jsonPrimitiveMTWLV7 = Db.JQAVH.mTWLV(jsonElement2)) == null) ? null : jsonPrimitiveMTWLV7.dUI84();
                if (strDUI86 == null) {
                    JsonElement jsonElement19 = (JsonElement) obj.get("dataUt");
                    strDUI86 = (jsonElement19 == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement19)) == null) ? null : jsonPrimitiveMTWLV6.dUI84();
                }
            } else {
                strDUI86 = jsonPrimitiveMTWLV8.dUI84();
            }
        }
        if (jsonObjectYxejkub == null || (jsonElement8 = (JsonElement) jsonObjectYxejkub.get(p497q7.SFMiYa.EXTRA_LAYOUT_TYPE)) == null || (jsonPrimitiveMTWLV18 = Db.JQAVH.mTWLV(jsonElement8)) == null || (strDUI87 = jsonPrimitiveMTWLV18.dUI84()) == null) {
            JsonElement jsonElement20 = (JsonElement) obj.get(p497q7.SFMiYa.EXTRA_LAYOUT_TYPE);
            strDUI87 = (jsonElement20 == null || (jsonPrimitiveMTWLV9 = Db.JQAVH.mTWLV(jsonElement20)) == null) ? null : jsonPrimitiveMTWLV9.dUI84();
        }
        if (jsonObjectYxejkub == null || (jsonElement7 = (JsonElement) jsonObjectYxejkub.get("dataType")) == null || (jsonPrimitiveMTWLV17 = Db.JQAVH.mTWLV(jsonElement7)) == null || (strDUI88 = jsonPrimitiveMTWLV17.dUI84()) == null) {
            JsonElement jsonElement21 = (JsonElement) obj.get("dataType");
            strDUI88 = (jsonElement21 == null || (jsonPrimitiveMTWLV10 = Db.JQAVH.mTWLV(jsonElement21)) == null) ? null : jsonPrimitiveMTWLV10.dUI84();
        }
        if (jsonObjectYxejkub == null || (jsonElement6 = (JsonElement) jsonObjectYxejkub.get("title")) == null || (jsonPrimitiveMTWLV16 = Db.JQAVH.mTWLV(jsonElement6)) == null || (strDUI89 = jsonPrimitiveMTWLV16.dUI84()) == null) {
            JsonElement jsonElement22 = (JsonElement) obj.get("title");
            strDUI89 = (jsonElement22 == null || (jsonPrimitiveMTWLV11 = Db.JQAVH.mTWLV(jsonElement22)) == null) ? null : jsonPrimitiveMTWLV11.dUI84();
        }
        if (jsonObjectYxejkub == null || (jsonElement3 = (JsonElement) jsonObjectYxejkub.get("params")) == null) {
            jsonElement3 = (JsonElement) obj.get("screenParams");
        }
        Map<String, String> stringMap = parseStringMap(jsonElement3);
        if (jsonObjectYxejkub == null || (jsonElement5 = (JsonElement) jsonObjectYxejkub.get("resultKey")) == null || (jsonPrimitiveMTWLV15 = Db.JQAVH.mTWLV(jsonElement5)) == null || (strDUI810 = jsonPrimitiveMTWLV15.dUI84()) == null) {
            JsonElement jsonElement23 = (JsonElement) obj.get("resultKey");
            strDUI810 = (jsonElement23 == null || (jsonPrimitiveMTWLV12 = Db.JQAVH.mTWLV(jsonElement23)) == null) ? "dialogResult" : jsonPrimitiveMTWLV12.dUI84();
        }
        if (jsonObjectYxejkub == null || (jsonElement4 = (JsonElement) jsonObjectYxejkub.get("condition")) == null || (jsonPrimitiveMTWLV14 = Db.JQAVH.mTWLV(jsonElement4)) == null || (strDUI811 = jsonPrimitiveMTWLV14.dUI84()) == null) {
            JsonElement jsonElement24 = (JsonElement) obj.get("condition");
            if (jsonElement24 != null && (jsonPrimitiveMTWLV13 = Db.JQAVH.mTWLV(jsonElement24)) != null) {
                strDUI813 = jsonPrimitiveMTWLV13.dUI84();
            }
            str2 = strDUI813;
        } else {
            str2 = strDUI811;
        }
        return new Action.OpenSprintBottomSheet(strDUI84, str, strDUI85, strDUI86, strDUI87, strDUI88, strDUI89, stringMap, strDUI810, str2);
    }

    private final Action.OpenSprintDialog parseOpenSprintDialog(JsonObject obj) {
        String strDUI84;
        JsonPrimitive jsonPrimitiveMTWLV;
        String str;
        JsonPrimitive jsonPrimitiveMTWLV2;
        String strDUI85;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonPrimitive jsonPrimitiveMTWLV5;
        String strDUI86;
        JsonPrimitive jsonPrimitiveMTWLV6;
        JsonElement jsonElement2;
        JsonPrimitive jsonPrimitiveMTWLV7;
        JsonPrimitive jsonPrimitiveMTWLV8;
        String strDUI87;
        JsonPrimitive jsonPrimitiveMTWLV9;
        String strDUI88;
        JsonPrimitive jsonPrimitiveMTWLV10;
        String strDUI89;
        JsonPrimitive jsonPrimitiveMTWLV11;
        JsonElement jsonElement3;
        String strDUI810;
        JsonPrimitive jsonPrimitiveMTWLV12;
        String str2;
        JsonPrimitive jsonPrimitiveMTWLV13;
        JsonElement jsonElement4;
        JsonPrimitive jsonPrimitiveMTWLV14;
        String strDUI811;
        JsonElement jsonElement5;
        JsonPrimitive jsonPrimitiveMTWLV15;
        JsonElement jsonElement6;
        JsonPrimitive jsonPrimitiveMTWLV16;
        JsonElement jsonElement7;
        JsonPrimitive jsonPrimitiveMTWLV17;
        JsonElement jsonElement8;
        JsonPrimitive jsonPrimitiveMTWLV18;
        JsonElement jsonElement9;
        JsonPrimitive jsonPrimitiveMTWLV19;
        JsonElement jsonElement10;
        JsonPrimitive jsonPrimitiveMTWLV20;
        JsonElement jsonElement11;
        JsonPrimitive jsonPrimitiveMTWLV21;
        String strDUI812;
        JsonElement jsonElement12;
        JsonPrimitive jsonPrimitiveMTWLV22;
        JsonElement jsonElement13 = (JsonElement) obj.get("params");
        String strDUI813 = null;
        JsonObject jsonObjectYxejkub = jsonElement13 != null ? Db.JQAVH.yxejkub(jsonElement13) : null;
        String strDUI814 = "";
        if (jsonObjectYxejkub == null || (jsonElement12 = (JsonElement) jsonObjectYxejkub.get("layoutUrl")) == null || (jsonPrimitiveMTWLV22 = Db.JQAVH.mTWLV(jsonElement12)) == null || (strDUI84 = jsonPrimitiveMTWLV22.dUI84()) == null) {
            JsonElement jsonElement14 = (JsonElement) obj.get("layoutUrl");
            strDUI84 = (jsonElement14 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement14)) == null) ? "" : jsonPrimitiveMTWLV.dUI84();
        }
        if (jsonObjectYxejkub == null || (jsonElement11 = (JsonElement) jsonObjectYxejkub.get("dataUrl")) == null || (jsonPrimitiveMTWLV21 = Db.JQAVH.mTWLV(jsonElement11)) == null || (strDUI812 = jsonPrimitiveMTWLV21.dUI84()) == null) {
            JsonElement jsonElement15 = (JsonElement) obj.get("dataUrl");
            if (jsonElement15 != null && (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement15)) != null) {
                strDUI814 = jsonPrimitiveMTWLV2.dUI84();
            }
            str = strDUI814;
        } else {
            str = strDUI812;
        }
        if (jsonObjectYxejkub == null || (jsonElement10 = (JsonElement) jsonObjectYxejkub.get("layoutUrlTag")) == null || (jsonPrimitiveMTWLV20 = Db.JQAVH.mTWLV(jsonElement10)) == null || (strDUI85 = jsonPrimitiveMTWLV20.dUI84()) == null) {
            JsonElement jsonElement16 = (JsonElement) obj.get("layoutUrlTag");
            if (jsonElement16 == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement16)) == null) {
                strDUI85 = (jsonObjectYxejkub == null || (jsonElement = (JsonElement) jsonObjectYxejkub.get("layoutUt")) == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement)) == null) ? null : jsonPrimitiveMTWLV4.dUI84();
                if (strDUI85 == null) {
                    JsonElement jsonElement17 = (JsonElement) obj.get("layoutUt");
                    strDUI85 = (jsonElement17 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement17)) == null) ? null : jsonPrimitiveMTWLV3.dUI84();
                }
            } else {
                strDUI85 = jsonPrimitiveMTWLV5.dUI84();
            }
        }
        if (jsonObjectYxejkub == null || (jsonElement9 = (JsonElement) jsonObjectYxejkub.get("dataUrlTag")) == null || (jsonPrimitiveMTWLV19 = Db.JQAVH.mTWLV(jsonElement9)) == null || (strDUI86 = jsonPrimitiveMTWLV19.dUI84()) == null) {
            JsonElement jsonElement18 = (JsonElement) obj.get("dataUrlTag");
            if (jsonElement18 == null || (jsonPrimitiveMTWLV8 = Db.JQAVH.mTWLV(jsonElement18)) == null) {
                strDUI86 = (jsonObjectYxejkub == null || (jsonElement2 = (JsonElement) jsonObjectYxejkub.get("dataUt")) == null || (jsonPrimitiveMTWLV7 = Db.JQAVH.mTWLV(jsonElement2)) == null) ? null : jsonPrimitiveMTWLV7.dUI84();
                if (strDUI86 == null) {
                    JsonElement jsonElement19 = (JsonElement) obj.get("dataUt");
                    strDUI86 = (jsonElement19 == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement19)) == null) ? null : jsonPrimitiveMTWLV6.dUI84();
                }
            } else {
                strDUI86 = jsonPrimitiveMTWLV8.dUI84();
            }
        }
        if (jsonObjectYxejkub == null || (jsonElement8 = (JsonElement) jsonObjectYxejkub.get(p497q7.SFMiYa.EXTRA_LAYOUT_TYPE)) == null || (jsonPrimitiveMTWLV18 = Db.JQAVH.mTWLV(jsonElement8)) == null || (strDUI87 = jsonPrimitiveMTWLV18.dUI84()) == null) {
            JsonElement jsonElement20 = (JsonElement) obj.get(p497q7.SFMiYa.EXTRA_LAYOUT_TYPE);
            strDUI87 = (jsonElement20 == null || (jsonPrimitiveMTWLV9 = Db.JQAVH.mTWLV(jsonElement20)) == null) ? null : jsonPrimitiveMTWLV9.dUI84();
        }
        if (jsonObjectYxejkub == null || (jsonElement7 = (JsonElement) jsonObjectYxejkub.get("dataType")) == null || (jsonPrimitiveMTWLV17 = Db.JQAVH.mTWLV(jsonElement7)) == null || (strDUI88 = jsonPrimitiveMTWLV17.dUI84()) == null) {
            JsonElement jsonElement21 = (JsonElement) obj.get("dataType");
            strDUI88 = (jsonElement21 == null || (jsonPrimitiveMTWLV10 = Db.JQAVH.mTWLV(jsonElement21)) == null) ? null : jsonPrimitiveMTWLV10.dUI84();
        }
        if (jsonObjectYxejkub == null || (jsonElement6 = (JsonElement) jsonObjectYxejkub.get("title")) == null || (jsonPrimitiveMTWLV16 = Db.JQAVH.mTWLV(jsonElement6)) == null || (strDUI89 = jsonPrimitiveMTWLV16.dUI84()) == null) {
            JsonElement jsonElement22 = (JsonElement) obj.get("title");
            strDUI89 = (jsonElement22 == null || (jsonPrimitiveMTWLV11 = Db.JQAVH.mTWLV(jsonElement22)) == null) ? null : jsonPrimitiveMTWLV11.dUI84();
        }
        if (jsonObjectYxejkub == null || (jsonElement3 = (JsonElement) jsonObjectYxejkub.get("params")) == null) {
            jsonElement3 = (JsonElement) obj.get("screenParams");
        }
        Map<String, String> stringMap = parseStringMap(jsonElement3);
        if (jsonObjectYxejkub == null || (jsonElement5 = (JsonElement) jsonObjectYxejkub.get("resultKey")) == null || (jsonPrimitiveMTWLV15 = Db.JQAVH.mTWLV(jsonElement5)) == null || (strDUI810 = jsonPrimitiveMTWLV15.dUI84()) == null) {
            JsonElement jsonElement23 = (JsonElement) obj.get("resultKey");
            strDUI810 = (jsonElement23 == null || (jsonPrimitiveMTWLV12 = Db.JQAVH.mTWLV(jsonElement23)) == null) ? "dialogResult" : jsonPrimitiveMTWLV12.dUI84();
        }
        if (jsonObjectYxejkub == null || (jsonElement4 = (JsonElement) jsonObjectYxejkub.get("condition")) == null || (jsonPrimitiveMTWLV14 = Db.JQAVH.mTWLV(jsonElement4)) == null || (strDUI811 = jsonPrimitiveMTWLV14.dUI84()) == null) {
            JsonElement jsonElement24 = (JsonElement) obj.get("condition");
            if (jsonElement24 != null && (jsonPrimitiveMTWLV13 = Db.JQAVH.mTWLV(jsonElement24)) != null) {
                strDUI813 = jsonPrimitiveMTWLV13.dUI84();
            }
            str2 = strDUI813;
        } else {
            str2 = strDUI811;
        }
        return new Action.OpenSprintDialog(strDUI84, str, strDUI85, strDUI86, strDUI87, strDUI88, strDUI89, stringMap, strDUI810, str2);
    }

    private final Action.OpenSprintUI parseOpenSprintUI(JsonObject obj) {
        JsonObject jsonObjectYxejkub;
        JsonObject jsonObjectYxejkub2;
        String str;
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonElement jsonElement;
        String str2;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonElement jsonElement2;
        JsonElement jsonElement3;
        JsonElement jsonElement4;
        JsonPrimitive jsonPrimitiveMTWLV3;
        String strDUI84;
        JsonElement jsonElement5;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonElement jsonElement6;
        JsonElement jsonElement7;
        JsonElement jsonElement8 = (JsonElement) obj.get("params");
        String strDUI85 = null;
        JsonObject jsonObjectYxejkub3 = jsonElement8 != null ? Db.JQAVH.yxejkub(jsonElement8) : null;
        if (jsonObjectYxejkub3 == null || (jsonElement7 = (JsonElement) jsonObjectYxejkub3.get("layout")) == null || (jsonObjectYxejkub = Db.JQAVH.yxejkub(jsonElement7)) == null) {
            JsonElement jsonElement9 = (JsonElement) obj.get("layout");
            jsonObjectYxejkub = jsonElement9 != null ? Db.JQAVH.yxejkub(jsonElement9) : null;
        }
        LayoutConfig layoutConfig = parseLayoutConfig(jsonObjectYxejkub);
        if (jsonObjectYxejkub3 == null || (jsonElement6 = (JsonElement) jsonObjectYxejkub3.get("data")) == null || (jsonObjectYxejkub2 = Db.JQAVH.yxejkub(jsonElement6)) == null) {
            JsonElement jsonElement10 = (JsonElement) obj.get("data");
            jsonObjectYxejkub2 = jsonElement10 != null ? Db.JQAVH.yxejkub(jsonElement10) : null;
        }
        DataConfig dataConfig = parseDataConfig(jsonObjectYxejkub2);
        if (jsonObjectYxejkub3 == null || (jsonElement5 = (JsonElement) jsonObjectYxejkub3.get("title")) == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement5)) == null || (strDUI84 = jsonPrimitiveMTWLV4.dUI84()) == null) {
            JsonElement jsonElement11 = (JsonElement) obj.get("title");
            if (jsonElement11 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement11)) == null) {
                str = null;
            } else {
                String strDUI86 = jsonPrimitiveMTWLV.dUI84();
                str = strDUI86;
            }
        } else {
            str = strDUI86;
        }
        if (jsonObjectYxejkub3 == null || (jsonElement = (JsonElement) jsonObjectYxejkub3.get("params")) == null) {
            jsonElement = (JsonElement) obj.get("screenParams");
        }
        Map<String, String> stringMap = parseStringMap(jsonElement);
        if (jsonObjectYxejkub3 == null || (jsonElement4 = (JsonElement) jsonObjectYxejkub3.get("condition")) == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement4)) == null || (strDUI84 = jsonPrimitiveMTWLV3.dUI84()) == null) {
            JsonElement jsonElement12 = (JsonElement) obj.get("condition");
            if (jsonElement12 != null && (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement12)) != null) {
                strDUI85 = jsonPrimitiveMTWLV2.dUI84();
            }
            str2 = strDUI85;
        } else {
            str2 = strDUI84;
        }
        if (jsonObjectYxejkub3 == null || (jsonElement2 = (JsonElement) jsonObjectYxejkub3.get("onSuccess")) == null) {
            jsonElement2 = (JsonElement) obj.get("onSuccess");
        }
        List<Action> actions = parseActions(jsonElement2);
        if (jsonObjectYxejkub3 == null || (jsonElement3 = (JsonElement) jsonObjectYxejkub3.get("onFailure")) == null) {
            jsonElement3 = (JsonElement) obj.get("onFailure");
        }
        return new Action.OpenSprintUI(layoutConfig, dataConfig, str, stringMap, str2, actions, parseActions(jsonElement3));
    }

    private final Action.Parallel parseParallel(JsonObject obj) {
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonElement jsonElement2;
        JsonPrimitive jsonPrimitiveMTWLV2;
        String strDUI84;
        JsonElement jsonElement3 = (JsonElement) obj.get("params");
        String strDUI85 = null;
        JsonObject jsonObjectYxejkub = jsonElement3 != null ? Db.JQAVH.yxejkub(jsonElement3) : null;
        if (jsonObjectYxejkub == null || (jsonElement = (JsonElement) jsonObjectYxejkub.get("actions")) == null) {
            jsonElement = (JsonElement) obj.get("actions");
        }
        List<Action> actions = parseActions(jsonElement);
        if (jsonObjectYxejkub == null || (jsonElement2 = (JsonElement) jsonObjectYxejkub.get("condition")) == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement2)) == null || (strDUI84 = jsonPrimitiveMTWLV2.dUI84()) == null) {
            JsonElement jsonElement4 = (JsonElement) obj.get("condition");
            if (jsonElement4 != null && (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement4)) != null) {
                strDUI85 = jsonPrimitiveMTWLV.dUI84();
            }
        } else {
            strDUI85 = strDUI84;
        }
        return new Action.Parallel(actions, strDUI85);
    }

    private final Action.RequestFocus parseRequestFocus(JsonObject obj) {
        String strDUI84;
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonElement jsonElement2;
        JsonPrimitive jsonPrimitiveMTWLV5;
        String strDUI85;
        JsonElement jsonElement3;
        JsonPrimitive jsonPrimitiveMTWLV6;
        JsonElement jsonElement4 = (JsonElement) obj.get("params");
        String strDUI86 = null;
        JsonObject jsonObjectYxejkub = jsonElement4 != null ? Db.JQAVH.yxejkub(jsonElement4) : null;
        if (jsonObjectYxejkub == null || (jsonElement3 = (JsonElement) jsonObjectYxejkub.get("componentId")) == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement3)) == null || (strDUI84 = jsonPrimitiveMTWLV6.dUI84()) == null) {
            if (jsonObjectYxejkub == null || (jsonElement = (JsonElement) jsonObjectYxejkub.get("id")) == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement)) == null) {
                JsonElement jsonElement5 = (JsonElement) obj.get("componentId");
                String strDUI87 = (jsonElement5 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement5)) == null) ? null : jsonPrimitiveMTWLV2.dUI84();
                if (strDUI87 == null) {
                    JsonElement jsonElement6 = (JsonElement) obj.get("id");
                    strDUI84 = (jsonElement6 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement6)) == null) ? null : jsonPrimitiveMTWLV.dUI84();
                    if (strDUI84 == null) {
                        strDUI84 = "";
                    }
                } else {
                    strDUI84 = strDUI87;
                }
            } else {
                strDUI84 = jsonPrimitiveMTWLV3.dUI84();
            }
        }
        if (jsonObjectYxejkub == null || (jsonElement2 = (JsonElement) jsonObjectYxejkub.get("condition")) == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement2)) == null || (strDUI85 = jsonPrimitiveMTWLV5.dUI84()) == null) {
            JsonElement jsonElement7 = (JsonElement) obj.get("condition");
            if (jsonElement7 != null && (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement7)) != null) {
                strDUI86 = jsonPrimitiveMTWLV4.dUI84();
            }
        } else {
            strDUI86 = strDUI85;
        }
        return new Action.RequestFocus(strDUI84, strDUI86);
    }

    private final Action.ResetForm parseResetForm(JsonObject obj) {
        String strDUI84;
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitiveMTWLV3;
        String strDUI85;
        JsonElement jsonElement2;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonElement jsonElement3 = (JsonElement) obj.get("params");
        String strDUI86 = null;
        JsonObject jsonObjectYxejkub = jsonElement3 != null ? Db.JQAVH.yxejkub(jsonElement3) : null;
        if (jsonObjectYxejkub == null || (jsonElement2 = (JsonElement) jsonObjectYxejkub.get("formId")) == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement2)) == null || (strDUI84 = jsonPrimitiveMTWLV4.dUI84()) == null) {
            JsonElement jsonElement4 = (JsonElement) obj.get("formId");
            strDUI84 = (jsonElement4 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement4)) == null) ? "" : jsonPrimitiveMTWLV.dUI84();
        }
        if (jsonObjectYxejkub == null || (jsonElement = (JsonElement) jsonObjectYxejkub.get("condition")) == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement)) == null || (strDUI85 = jsonPrimitiveMTWLV3.dUI84()) == null) {
            JsonElement jsonElement5 = (JsonElement) obj.get("condition");
            if (jsonElement5 != null && (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement5)) != null) {
                strDUI86 = jsonPrimitiveMTWLV2.dUI84();
            }
        } else {
            strDUI86 = strDUI85;
        }
        return new Action.ResetForm(strDUI84, strDUI86);
    }

    private final Action.ScrollTo parseScrollTo(JsonObject obj) {
        JsonElement jsonElement = (JsonElement) obj.get("params");
        JsonObject jsonObjectYxejkub = jsonElement != null ? Db.JQAVH.yxejkub(jsonElement) : null;
        String scrollTo$str = parseScrollTo$str(jsonObjectYxejkub, obj, "target");
        if (scrollTo$str == null) {
            scrollTo$str = "";
        }
        String scrollTo$str2 = parseScrollTo$str(jsonObjectYxejkub, obj, "direction");
        Integer scrollTo$int = parseScrollTo$int(jsonObjectYxejkub, obj, "index");
        Float scrollTo$flt = parseScrollTo$flt(jsonObjectYxejkub, obj, "offset");
        Float scrollTo$flt2 = parseScrollTo$flt(jsonObjectYxejkub, obj, "dx");
        Float scrollTo$flt3 = parseScrollTo$flt(jsonObjectYxejkub, obj, "dy");
        Boolean scrollTo$bool = parseScrollTo$bool(jsonObjectYxejkub, obj, "animate");
        return new Action.ScrollTo(scrollTo$str, scrollTo$str2, scrollTo$int, scrollTo$flt, scrollTo$flt2, scrollTo$flt3, scrollTo$bool != null ? scrollTo$bool.booleanValue() : true, parseScrollTo$str(jsonObjectYxejkub, obj, "condition"));
    }

    private static final Boolean parseScrollTo$bool(JsonObject jsonObject, JsonObject jsonObject2, String str) {
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitiveMTWLV2;
        Boolean boolOsx7Pl0E;
        if (jsonObject != null && (jsonElement = (JsonElement) jsonObject.get(str)) != null && (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement)) != null && (boolOsx7Pl0E = Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV2)) != null) {
            return boolOsx7Pl0E;
        }
        JsonElement jsonElement2 = (JsonElement) jsonObject2.get(str);
        if (jsonElement2 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement2)) == null) {
            return null;
        }
        return Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV);
    }

    private static final Float parseScrollTo$flt(JsonObject jsonObject, JsonObject jsonObject2, String str) {
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitiveMTWLV2;
        Float fQLLw0g;
        if (jsonObject != null && (jsonElement = (JsonElement) jsonObject.get(str)) != null && (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement)) != null && (fQLLw0g = Db.JQAVH.qLLw0g(jsonPrimitiveMTWLV2)) != null) {
            return fQLLw0g;
        }
        JsonElement jsonElement2 = (JsonElement) jsonObject2.get(str);
        Float fQLLw0g2 = (jsonElement2 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement2)) == null) ? null : Db.JQAVH.qLLw0g(jsonPrimitiveMTWLV);
        if (fQLLw0g2 != null) {
            return fQLLw0g2;
        }
        Integer scrollTo$int = parseScrollTo$int(jsonObject, jsonObject2, str);
        if (scrollTo$int != null) {
            return Float.valueOf(scrollTo$int.intValue());
        }
        return null;
    }

    private static final Integer parseScrollTo$int(JsonObject jsonObject, JsonObject jsonObject2, String str) {
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitiveMTWLV2;
        Integer numUTIfLNK0;
        if (jsonObject != null && (jsonElement = (JsonElement) jsonObject.get(str)) != null && (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement)) != null && (numUTIfLNK0 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV2)) != null) {
            return numUTIfLNK0;
        }
        JsonElement jsonElement2 = (JsonElement) jsonObject2.get(str);
        if (jsonElement2 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement2)) == null) {
            return null;
        }
        return Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV);
    }

    private static final String parseScrollTo$str(JsonObject jsonObject, JsonObject jsonObject2, String str) {
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitiveMTWLV2;
        String strDUI84;
        if (jsonObject != null && (jsonElement = (JsonElement) jsonObject.get(str)) != null && (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement)) != null && (strDUI84 = Db.JQAVH.dUI84(jsonPrimitiveMTWLV2)) != null) {
            return strDUI84;
        }
        JsonElement jsonElement2 = (JsonElement) jsonObject2.get(str);
        if (jsonElement2 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement2)) == null) {
            return null;
        }
        return Db.JQAVH.dUI84(jsonPrimitiveMTWLV);
    }

    private final Action.Sequence parseSequence(JsonObject obj) {
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonElement jsonElement2;
        JsonPrimitive jsonPrimitiveMTWLV2;
        String strDUI84;
        JsonElement jsonElement3 = (JsonElement) obj.get("params");
        String strDUI85 = null;
        JsonObject jsonObjectYxejkub = jsonElement3 != null ? Db.JQAVH.yxejkub(jsonElement3) : null;
        if (jsonObjectYxejkub == null || (jsonElement = (JsonElement) jsonObjectYxejkub.get("actions")) == null) {
            jsonElement = (JsonElement) obj.get("actions");
        }
        List<Action> actions = parseActions(jsonElement);
        if (jsonObjectYxejkub == null || (jsonElement2 = (JsonElement) jsonObjectYxejkub.get("condition")) == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement2)) == null || (strDUI84 = jsonPrimitiveMTWLV2.dUI84()) == null) {
            JsonElement jsonElement4 = (JsonElement) obj.get("condition");
            if (jsonElement4 != null && (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement4)) != null) {
                strDUI85 = jsonPrimitiveMTWLV.dUI84();
            }
        } else {
            strDUI85 = strDUI84;
        }
        return new Action.Sequence(actions, strDUI85);
    }

    private final Action.SetState parseSetState(JsonObject obj) {
        String strDUI84;
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitiveMTWLV4;
        String strDUI85;
        JsonElement jsonElement2;
        JsonPrimitive jsonPrimitiveMTWLV5;
        String strDUI86;
        JsonElement jsonElement3;
        JsonPrimitive jsonPrimitiveMTWLV6;
        JsonElement jsonElement4 = (JsonElement) obj.get("params");
        String strDUI87 = null;
        JsonObject jsonObjectYxejkub = jsonElement4 != null ? Db.JQAVH.yxejkub(jsonElement4) : null;
        String strDUI88 = "";
        if (jsonObjectYxejkub == null || (jsonElement3 = (JsonElement) jsonObjectYxejkub.get("key")) == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement3)) == null || (strDUI84 = jsonPrimitiveMTWLV6.dUI84()) == null) {
            JsonElement jsonElement5 = (JsonElement) obj.get("key");
            strDUI84 = (jsonElement5 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement5)) == null) ? "" : jsonPrimitiveMTWLV.dUI84();
        }
        if (jsonObjectYxejkub == null || (jsonElement2 = (JsonElement) jsonObjectYxejkub.get("value")) == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement2)) == null || (strDUI86 = jsonPrimitiveMTWLV5.dUI84()) == null) {
            JsonElement jsonElement6 = (JsonElement) obj.get("value");
            if (jsonElement6 != null && (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement6)) != null) {
                strDUI88 = jsonPrimitiveMTWLV2.dUI84();
            }
        } else {
            strDUI88 = strDUI86;
        }
        if (jsonObjectYxejkub == null || (jsonElement = (JsonElement) jsonObjectYxejkub.get("condition")) == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement)) == null || (strDUI85 = jsonPrimitiveMTWLV4.dUI84()) == null) {
            JsonElement jsonElement7 = (JsonElement) obj.get("condition");
            if (jsonElement7 != null && (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement7)) != null) {
                strDUI87 = jsonPrimitiveMTWLV3.dUI84();
            }
        } else {
            strDUI87 = strDUI85;
        }
        return new Action.SetState(strDUI84, strDUI88, strDUI87);
    }

    private final Action.ShowDialog parseShowDialog(JsonObject obj) {
        String strDUI84;
        JsonPrimitive jsonPrimitiveMTWLV;
        String str;
        JsonPrimitive jsonPrimitiveMTWLV2;
        String strDUI85;
        JsonPrimitive jsonPrimitiveMTWLV3;
        String strDUI86;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonPrimitive jsonPrimitiveMTWLV5;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        JsonElement jsonElement3;
        JsonPrimitive jsonPrimitiveMTWLV6;
        String strDUI87;
        JsonElement jsonElement4;
        JsonPrimitive jsonPrimitiveMTWLV7;
        JsonElement jsonElement5;
        JsonPrimitive jsonPrimitiveMTWLV8;
        JsonElement jsonElement6;
        JsonPrimitive jsonPrimitiveMTWLV9;
        String strDUI88;
        JsonElement jsonElement7;
        JsonPrimitive jsonPrimitiveMTWLV10;
        JsonElement jsonElement8 = (JsonElement) obj.get("params");
        String strDUI89 = null;
        JsonObject jsonObjectYxejkub = jsonElement8 != null ? Db.JQAVH.yxejkub(jsonElement8) : null;
        String strDUI810 = "";
        if (jsonObjectYxejkub == null || (jsonElement7 = (JsonElement) jsonObjectYxejkub.get("title")) == null || (jsonPrimitiveMTWLV10 = Db.JQAVH.mTWLV(jsonElement7)) == null || (strDUI84 = jsonPrimitiveMTWLV10.dUI84()) == null) {
            JsonElement jsonElement9 = (JsonElement) obj.get("title");
            strDUI84 = (jsonElement9 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement9)) == null) ? "" : jsonPrimitiveMTWLV.dUI84();
        }
        if (jsonObjectYxejkub == null || (jsonElement6 = (JsonElement) jsonObjectYxejkub.get("message")) == null || (jsonPrimitiveMTWLV9 = Db.JQAVH.mTWLV(jsonElement6)) == null || (strDUI88 = jsonPrimitiveMTWLV9.dUI84()) == null) {
            JsonElement jsonElement10 = (JsonElement) obj.get("message");
            if (jsonElement10 != null && (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement10)) != null) {
                strDUI810 = jsonPrimitiveMTWLV2.dUI84();
            }
            str = strDUI810;
        } else {
            str = strDUI88;
        }
        if (jsonObjectYxejkub == null || (jsonElement5 = (JsonElement) jsonObjectYxejkub.get("confirmText")) == null || (jsonPrimitiveMTWLV8 = Db.JQAVH.mTWLV(jsonElement5)) == null || (strDUI85 = jsonPrimitiveMTWLV8.dUI84()) == null) {
            JsonElement jsonElement11 = (JsonElement) obj.get("confirmText");
            strDUI85 = (jsonElement11 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement11)) == null) ? "OK" : jsonPrimitiveMTWLV3.dUI84();
        }
        if (jsonObjectYxejkub == null || (jsonElement4 = (JsonElement) jsonObjectYxejkub.get("cancelText")) == null || (jsonPrimitiveMTWLV7 = Db.JQAVH.mTWLV(jsonElement4)) == null || (strDUI86 = jsonPrimitiveMTWLV7.dUI84()) == null) {
            JsonElement jsonElement12 = (JsonElement) obj.get("cancelText");
            strDUI86 = (jsonElement12 == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement12)) == null) ? null : jsonPrimitiveMTWLV4.dUI84();
        }
        if (jsonObjectYxejkub == null || (jsonElement3 = (JsonElement) jsonObjectYxejkub.get("condition")) == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement3)) == null || (strDUI87 = jsonPrimitiveMTWLV6.dUI84()) == null) {
            JsonElement jsonElement13 = (JsonElement) obj.get("condition");
            if (jsonElement13 != null && (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement13)) != null) {
                strDUI89 = jsonPrimitiveMTWLV5.dUI84();
            }
        } else {
            strDUI89 = strDUI87;
        }
        if (jsonObjectYxejkub == null || (jsonElement = (JsonElement) jsonObjectYxejkub.get("onConfirm")) == null) {
            jsonElement = (JsonElement) obj.get("onConfirm");
        }
        List<Action> actions = parseActions(jsonElement);
        if (jsonObjectYxejkub == null || (jsonElement2 = (JsonElement) jsonObjectYxejkub.get("onCancel")) == null) {
            jsonElement2 = (JsonElement) obj.get("onCancel");
        }
        return new Action.ShowDialog(strDUI84, str, strDUI85, strDUI86, strDUI89, actions, parseActions(jsonElement2));
    }

    private final Action.ShowToast parseShowToast(JsonObject obj) {
        String strDUI84;
        JsonPrimitive jsonPrimitiveMTWLV;
        String strDUI85;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitiveMTWLV4;
        String strDUI86;
        JsonElement jsonElement2;
        JsonPrimitive jsonPrimitiveMTWLV5;
        JsonElement jsonElement3;
        JsonPrimitive jsonPrimitiveMTWLV6;
        JsonElement jsonElement4 = (JsonElement) obj.get("params");
        String strDUI87 = null;
        JsonObject jsonObjectYxejkub = jsonElement4 != null ? Db.JQAVH.yxejkub(jsonElement4) : null;
        if (jsonObjectYxejkub == null || (jsonElement3 = (JsonElement) jsonObjectYxejkub.get("message")) == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement3)) == null || (strDUI84 = jsonPrimitiveMTWLV6.dUI84()) == null) {
            JsonElement jsonElement5 = (JsonElement) obj.get("message");
            strDUI84 = (jsonElement5 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement5)) == null) ? "" : jsonPrimitiveMTWLV.dUI84();
        }
        if (jsonObjectYxejkub == null || (jsonElement2 = (JsonElement) jsonObjectYxejkub.get("duration")) == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement2)) == null || (strDUI85 = jsonPrimitiveMTWLV5.dUI84()) == null) {
            JsonElement jsonElement6 = (JsonElement) obj.get("duration");
            strDUI85 = (jsonElement6 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement6)) == null) ? "short" : jsonPrimitiveMTWLV2.dUI84();
        }
        if (jsonObjectYxejkub == null || (jsonElement = (JsonElement) jsonObjectYxejkub.get("condition")) == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement)) == null || (strDUI86 = jsonPrimitiveMTWLV4.dUI84()) == null) {
            JsonElement jsonElement7 = (JsonElement) obj.get("condition");
            if (jsonElement7 != null && (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement7)) != null) {
                strDUI87 = jsonPrimitiveMTWLV3.dUI84();
            }
        } else {
            strDUI87 = strDUI86;
        }
        return new Action.ShowToast(strDUI84, strDUI85, strDUI87);
    }

    private final Map<String, String> parseStringMap(JsonElement element) {
        if (element == null || !(element instanceof JsonObject)) {
            return MapsKt.emptyMap();
        }
        Set<Map.Entry<String, JsonElement>> setEntrySet = ((JsonObject) element).entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10)), 16));
        Iterator<T> it2 = setEntrySet.iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            Pair pair = TuplesKt.to((String) entry.getKey(), INSTANCE.stringifyMapValue((JsonElement) entry.getValue()));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    private final Action.SubmitDialog parseSubmitDialog(JsonObject obj) {
        String strDUI84;
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonElement jsonElement3;
        JsonPrimitive jsonPrimitiveMTWLV3;
        String strDUI85;
        JsonElement jsonElement4;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonElement jsonElement5 = (JsonElement) obj.get("params");
        String strDUI86 = null;
        JsonObject jsonObjectYxejkub = jsonElement5 != null ? Db.JQAVH.yxejkub(jsonElement5) : null;
        if (jsonObjectYxejkub == null || (jsonElement4 = (JsonElement) jsonObjectYxejkub.get("formId")) == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement4)) == null || (strDUI84 = jsonPrimitiveMTWLV4.dUI84()) == null) {
            JsonElement jsonElement6 = (JsonElement) obj.get("formId");
            strDUI84 = (jsonElement6 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement6)) == null) ? null : jsonPrimitiveMTWLV.dUI84();
        }
        if (jsonObjectYxejkub == null || (jsonElement = (JsonElement) jsonObjectYxejkub.get("data")) == null) {
            jsonElement = (JsonElement) obj.get("data");
        }
        Map<String, String> stringMap = parseStringMap(jsonElement);
        if (jsonObjectYxejkub == null || (jsonElement2 = (JsonElement) jsonObjectYxejkub.get("actions")) == null) {
            jsonElement2 = (JsonElement) obj.get("actions");
        }
        List<Action> actions = parseActions(jsonElement2);
        if (jsonObjectYxejkub == null || (jsonElement3 = (JsonElement) jsonObjectYxejkub.get("condition")) == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement3)) == null || (strDUI85 = jsonPrimitiveMTWLV3.dUI84()) == null) {
            JsonElement jsonElement7 = (JsonElement) obj.get("condition");
            if (jsonElement7 != null && (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement7)) != null) {
                strDUI86 = jsonPrimitiveMTWLV2.dUI84();
            }
        } else {
            strDUI86 = strDUI85;
        }
        return new Action.SubmitDialog(strDUI84, stringMap, actions, strDUI86);
    }

    private final Action.Switch parseSwitch(JsonObject obj) {
        JsonElement jsonElement;
        String strDUI84;
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonElement jsonElement2;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonElement jsonElement3;
        JsonPrimitive jsonPrimitiveMTWLV3;
        String strDUI85;
        JsonElement jsonElement4;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonElement jsonElement5 = (JsonElement) obj.get("params");
        String strDUI86 = null;
        JsonObject jsonObjectYxejkub = jsonElement5 != null ? Db.JQAVH.yxejkub(jsonElement5) : null;
        if (jsonObjectYxejkub == null || (jsonElement = (JsonElement) jsonObjectYxejkub.get("cases")) == null) {
            jsonElement = (JsonElement) obj.get("cases");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (jsonElement instanceof JsonObject) {
            Iterator<T> it2 = ((JsonObject) jsonElement).entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                linkedHashMap.put((String) entry.getKey(), INSTANCE.parseActions((JsonElement) entry.getValue()));
            }
        }
        if (jsonObjectYxejkub == null || (jsonElement4 = (JsonElement) jsonObjectYxejkub.get("expression")) == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement4)) == null || (strDUI84 = jsonPrimitiveMTWLV4.dUI84()) == null) {
            JsonElement jsonElement6 = (JsonElement) obj.get("expression");
            strDUI84 = (jsonElement6 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement6)) == null) ? "" : jsonPrimitiveMTWLV.dUI84();
        }
        if (jsonObjectYxejkub == null || (jsonElement2 = (JsonElement) jsonObjectYxejkub.get("default")) == null) {
            jsonElement2 = (JsonElement) obj.get("default");
        }
        List<Action> actions = parseActions(jsonElement2);
        if (jsonObjectYxejkub == null || (jsonElement3 = (JsonElement) jsonObjectYxejkub.get("condition")) == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement3)) == null || (strDUI85 = jsonPrimitiveMTWLV3.dUI84()) == null) {
            JsonElement jsonElement7 = (JsonElement) obj.get("condition");
            if (jsonElement7 != null && (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement7)) != null) {
                strDUI86 = jsonPrimitiveMTWLV2.dUI84();
            }
        } else {
            strDUI86 = strDUI85;
        }
        return new Action.Switch(strDUI84, linkedHashMap, actions, strDUI86);
    }

    private final Action.TriggerAnimation parseTriggerAnimation(JsonObject obj) {
        String strDUI84;
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonPrimitive jsonPrimitiveMTWLV2;
        String strDUI85;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitiveMTWLV4;
        String strDUI86;
        JsonElement jsonElement2;
        JsonPrimitive jsonPrimitiveMTWLV5;
        JsonElement jsonElement3;
        JsonPrimitive jsonPrimitiveMTWLV6;
        JsonElement jsonElement4 = (JsonElement) obj.get("params");
        String strDUI87 = null;
        JsonObject jsonObjectYxejkub = jsonElement4 != null ? Db.JQAVH.yxejkub(jsonElement4) : null;
        if (jsonObjectYxejkub == null || (jsonElement3 = (JsonElement) jsonObjectYxejkub.get("target")) == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement3)) == null || (strDUI84 = jsonPrimitiveMTWLV6.dUI84()) == null) {
            JsonElement jsonElement5 = (JsonElement) obj.get("target");
            strDUI84 = (jsonElement5 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement5)) == null) ? "self" : jsonPrimitiveMTWLV.dUI84();
        }
        if (jsonObjectYxejkub == null || (jsonElement2 = (JsonElement) jsonObjectYxejkub.get("id")) == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement2)) == null || (strDUI85 = jsonPrimitiveMTWLV5.dUI84()) == null) {
            JsonElement jsonElement6 = (JsonElement) obj.get("id");
            if (jsonElement6 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement6)) == null) {
                throw new IllegalArgumentException("triggerAnimation action requires `id` (the transitions[] entry id to fire)");
            }
            strDUI85 = jsonPrimitiveMTWLV2.dUI84();
        }
        if (jsonObjectYxejkub == null || (jsonElement = (JsonElement) jsonObjectYxejkub.get("condition")) == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement)) == null || (strDUI86 = jsonPrimitiveMTWLV4.dUI84()) == null) {
            JsonElement jsonElement7 = (JsonElement) obj.get("condition");
            if (jsonElement7 != null && (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement7)) != null) {
                strDUI87 = jsonPrimitiveMTWLV3.dUI84();
            }
        } else {
            strDUI87 = strDUI86;
        }
        return new Action.TriggerAnimation(strDUI84, strDUI85, strDUI87);
    }

    private final Action.TriggerOnChange parseTriggerOnChange(JsonObject obj) {
        String strDUI84;
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonElement jsonElement2;
        JsonPrimitive jsonPrimitiveMTWLV5;
        String strDUI85;
        JsonElement jsonElement3;
        JsonPrimitive jsonPrimitiveMTWLV6;
        JsonElement jsonElement4 = (JsonElement) obj.get("params");
        String strDUI86 = null;
        JsonObject jsonObjectYxejkub = jsonElement4 != null ? Db.JQAVH.yxejkub(jsonElement4) : null;
        if (jsonObjectYxejkub == null || (jsonElement3 = (JsonElement) jsonObjectYxejkub.get("stateKey")) == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement3)) == null || (strDUI84 = jsonPrimitiveMTWLV6.dUI84()) == null) {
            if (jsonObjectYxejkub == null || (jsonElement = (JsonElement) jsonObjectYxejkub.get("key")) == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement)) == null) {
                JsonElement jsonElement5 = (JsonElement) obj.get("stateKey");
                String strDUI87 = (jsonElement5 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement5)) == null) ? null : jsonPrimitiveMTWLV2.dUI84();
                if (strDUI87 == null) {
                    JsonElement jsonElement6 = (JsonElement) obj.get("key");
                    strDUI84 = (jsonElement6 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement6)) == null) ? null : jsonPrimitiveMTWLV.dUI84();
                    if (strDUI84 == null) {
                        strDUI84 = "";
                    }
                } else {
                    strDUI84 = strDUI87;
                }
            } else {
                strDUI84 = jsonPrimitiveMTWLV3.dUI84();
            }
        }
        if (jsonObjectYxejkub == null || (jsonElement2 = (JsonElement) jsonObjectYxejkub.get("condition")) == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement2)) == null || (strDUI85 = jsonPrimitiveMTWLV5.dUI84()) == null) {
            JsonElement jsonElement7 = (JsonElement) obj.get("condition");
            if (jsonElement7 != null && (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement7)) != null) {
                strDUI86 = jsonPrimitiveMTWLV4.dUI84();
            }
        } else {
            strDUI86 = strDUI85;
        }
        return new Action.TriggerOnChange(strDUI84, strDUI86);
    }

    private final Action.TriggerRiveInput parseTriggerRiveInput(JsonObject obj) {
        String strDUI84;
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonPrimitive jsonPrimitiveMTWLV2;
        String strDUI85;
        String str;
        JsonPrimitive jsonPrimitiveMTWLV3;
        String strDUI86;
        String str2;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitiveMTWLV5;
        JsonPrimitive jsonPrimitiveMTWLV6;
        String str3;
        JsonPrimitive jsonPrimitiveMTWLV7;
        JsonElement jsonElement2;
        JsonPrimitive jsonPrimitiveMTWLV8;
        String strDUI87;
        JsonElement jsonElement3;
        JsonPrimitive jsonPrimitiveMTWLV9;
        JsonElement jsonElement4;
        JsonPrimitive jsonPrimitiveMTWLV10;
        JsonElement jsonElement5;
        JsonPrimitive jsonPrimitiveMTWLV11;
        JsonElement jsonElement6;
        JsonPrimitive jsonPrimitiveMTWLV12;
        JsonElement jsonElement7 = (JsonElement) obj.get("params");
        String strDUI88 = null;
        JsonObject jsonObjectYxejkub = jsonElement7 != null ? Db.JQAVH.yxejkub(jsonElement7) : null;
        if (jsonObjectYxejkub == null || (jsonElement6 = (JsonElement) jsonObjectYxejkub.get("target")) == null || (jsonPrimitiveMTWLV12 = Db.JQAVH.mTWLV(jsonElement6)) == null || (strDUI84 = jsonPrimitiveMTWLV12.dUI84()) == null) {
            JsonElement jsonElement8 = (JsonElement) obj.get("target");
            strDUI84 = (jsonElement8 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement8)) == null) ? "self" : jsonPrimitiveMTWLV.dUI84();
        }
        String str4 = strDUI84;
        if (jsonObjectYxejkub == null || (jsonElement5 = (JsonElement) jsonObjectYxejkub.get("input")) == null || (jsonPrimitiveMTWLV11 = Db.JQAVH.mTWLV(jsonElement5)) == null || (strDUI85 = jsonPrimitiveMTWLV11.dUI84()) == null) {
            JsonElement jsonElement9 = (JsonElement) obj.get("input");
            if (jsonElement9 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement9)) == null) {
                throw new IllegalArgumentException("triggerRiveInput action requires `input` (the state-machine input name)");
            }
            strDUI85 = jsonPrimitiveMTWLV2.dUI84();
        }
        String str5 = strDUI85;
        if (jsonObjectYxejkub == null || (jsonElement4 = (JsonElement) jsonObjectYxejkub.get("value")) == null || (jsonPrimitiveMTWLV10 = Db.JQAVH.mTWLV(jsonElement4)) == null || (strDUI84 = jsonPrimitiveMTWLV10.dUI84()) == null) {
            JsonElement jsonElement10 = (JsonElement) obj.get("value");
            if (jsonElement10 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement10)) == null) {
                str = null;
            } else {
                String strDUI89 = jsonPrimitiveMTWLV3.dUI84();
                str = strDUI89;
            }
        } else {
            str = strDUI89;
        }
        if (jsonObjectYxejkub == null || (jsonElement3 = (JsonElement) jsonObjectYxejkub.get("stateMachine")) == null || (jsonPrimitiveMTWLV9 = Db.JQAVH.mTWLV(jsonElement3)) == null || (strDUI86 = jsonPrimitiveMTWLV9.dUI84()) == null) {
            JsonElement jsonElement11 = (JsonElement) obj.get("stateMachine");
            if (jsonElement11 == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement11)) == null) {
                strDUI86 = (jsonObjectYxejkub == null || (jsonElement = (JsonElement) jsonObjectYxejkub.get("state_machine")) == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement)) == null) ? null : jsonPrimitiveMTWLV5.dUI84();
                if (strDUI86 == null) {
                    JsonElement jsonElement12 = (JsonElement) obj.get("state_machine");
                    if (jsonElement12 == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement12)) == null) {
                        str2 = null;
                    } else {
                        strDUI86 = jsonPrimitiveMTWLV4.dUI84();
                    }
                }
            } else {
                strDUI86 = jsonPrimitiveMTWLV6.dUI84();
            }
            str2 = strDUI86;
        } else {
            str2 = strDUI86;
        }
        if (jsonObjectYxejkub == null || (jsonElement2 = (JsonElement) jsonObjectYxejkub.get("condition")) == null || (jsonPrimitiveMTWLV8 = Db.JQAVH.mTWLV(jsonElement2)) == null || (strDUI87 = jsonPrimitiveMTWLV8.dUI84()) == null) {
            JsonElement jsonElement13 = (JsonElement) obj.get("condition");
            if (jsonElement13 != null && (jsonPrimitiveMTWLV7 = Db.JQAVH.mTWLV(jsonElement13)) != null) {
                strDUI88 = jsonPrimitiveMTWLV7.dUI84();
            }
            str3 = strDUI88;
        } else {
            str3 = strDUI87;
        }
        return new Action.TriggerRiveInput(str4, str5, str, str2, str3);
    }

    private final Action.Validate parseValidate(JsonObject obj) {
        String str;
        JsonPrimitive jsonPrimitiveMTWLV;
        String strDUI84;
        JsonPrimitive jsonPrimitiveMTWLV2;
        String str2;
        JsonPrimitive jsonPrimitiveMTWLV3;
        boolean zBooleanValue;
        JsonPrimitive jsonPrimitiveMTWLV4;
        boolean zBooleanValue2;
        JsonPrimitive jsonPrimitiveMTWLV5;
        String str3;
        String str4;
        JsonPrimitive jsonPrimitiveMTWLV6;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitiveMTWLV7;
        String strDUI85;
        JsonElement jsonElement2;
        JsonPrimitive jsonPrimitiveMTWLV8;
        Boolean boolOsx7Pl0E;
        JsonElement jsonElement3;
        JsonPrimitive jsonPrimitiveMTWLV9;
        Boolean boolOsx7Pl0E2;
        JsonElement jsonElement4;
        JsonPrimitive jsonPrimitiveMTWLV10;
        String strDUI86;
        JsonElement jsonElement5;
        JsonPrimitive jsonPrimitiveMTWLV11;
        JsonElement jsonElement6;
        JsonPrimitive jsonPrimitiveMTWLV12;
        JsonElement jsonElement7 = (JsonElement) obj.get("params");
        String strDUI87 = null;
        JsonObject jsonObjectYxejkub = jsonElement7 != null ? Db.JQAVH.yxejkub(jsonElement7) : null;
        String strDUI88 = "";
        if (jsonObjectYxejkub == null || (jsonElement6 = (JsonElement) jsonObjectYxejkub.get("field")) == null || (jsonPrimitiveMTWLV12 = Db.JQAVH.mTWLV(jsonElement6)) == null || (strDUI84 = jsonPrimitiveMTWLV12.dUI84()) == null) {
            JsonElement jsonElement8 = (JsonElement) obj.get("field");
            if (jsonElement8 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement8)) == null) {
                str = "";
            } else {
                String strDUI89 = jsonPrimitiveMTWLV.dUI84();
                str = strDUI89;
            }
        } else {
            str = strDUI89;
        }
        if (jsonObjectYxejkub == null || (jsonElement5 = (JsonElement) jsonObjectYxejkub.get("regex")) == null || (jsonPrimitiveMTWLV11 = Db.JQAVH.mTWLV(jsonElement5)) == null || (strDUI84 = jsonPrimitiveMTWLV11.dUI84()) == null) {
            JsonElement jsonElement9 = (JsonElement) obj.get("regex");
            strDUI84 = (jsonElement9 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement9)) == null) ? "" : jsonPrimitiveMTWLV2.dUI84();
        }
        if (jsonObjectYxejkub == null || (jsonElement4 = (JsonElement) jsonObjectYxejkub.get("errorMessage")) == null || (jsonPrimitiveMTWLV10 = Db.JQAVH.mTWLV(jsonElement4)) == null || (strDUI86 = jsonPrimitiveMTWLV10.dUI84()) == null) {
            JsonElement jsonElement10 = (JsonElement) obj.get("errorMessage");
            if (jsonElement10 != null && (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement10)) != null) {
                strDUI88 = jsonPrimitiveMTWLV3.dUI84();
            }
            str2 = strDUI88;
        } else {
            str2 = strDUI86;
        }
        if (jsonObjectYxejkub == null || (jsonElement3 = (JsonElement) jsonObjectYxejkub.get("validateOnInput")) == null || (jsonPrimitiveMTWLV9 = Db.JQAVH.mTWLV(jsonElement3)) == null || (boolOsx7Pl0E2 = Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV9)) == null) {
            JsonElement jsonElement11 = (JsonElement) obj.get("validateOnInput");
            Boolean boolOsx7Pl0E3 = (jsonElement11 == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement11)) == null) ? null : Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV4);
            zBooleanValue = boolOsx7Pl0E3 != null ? boolOsx7Pl0E3.booleanValue() : true;
        } else {
            zBooleanValue = boolOsx7Pl0E2.booleanValue();
        }
        if (jsonObjectYxejkub == null || (jsonElement2 = (JsonElement) jsonObjectYxejkub.get("validateOnClick")) == null || (jsonPrimitiveMTWLV8 = Db.JQAVH.mTWLV(jsonElement2)) == null || (boolOsx7Pl0E = Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV8)) == null) {
            JsonElement jsonElement12 = (JsonElement) obj.get("validateOnClick");
            Boolean boolOsx7Pl0E4 = (jsonElement12 == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement12)) == null) ? null : Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV5);
            zBooleanValue2 = boolOsx7Pl0E4 != null ? boolOsx7Pl0E4.booleanValue() : false;
        } else {
            zBooleanValue2 = boolOsx7Pl0E.booleanValue();
        }
        if (jsonObjectYxejkub == null || (jsonElement = (JsonElement) jsonObjectYxejkub.get("condition")) == null || (jsonPrimitiveMTWLV7 = Db.JQAVH.mTWLV(jsonElement)) == null || (strDUI85 = jsonPrimitiveMTWLV7.dUI84()) == null) {
            JsonElement jsonElement13 = (JsonElement) obj.get("condition");
            if (jsonElement13 != null && (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement13)) != null) {
                strDUI87 = jsonPrimitiveMTWLV6.dUI84();
            }
            str3 = strDUI84;
            str4 = strDUI87;
        } else {
            str3 = strDUI84;
            str4 = strDUI85;
        }
        return new Action.Validate(str, str3, str2, zBooleanValue, zBooleanValue2, str4);
    }

    private final Action.ValidateForm parseValidateForm(JsonObject obj) {
        String strDUI84;
        JsonPrimitive jsonPrimitiveMTWLV;
        String strDUI85;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        JsonElement jsonElement3;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonElement jsonElement4;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonElement jsonElement5 = (JsonElement) obj.get("params");
        JsonObject jsonObjectYxejkub = jsonElement5 != null ? Db.JQAVH.yxejkub(jsonElement5) : null;
        if (jsonObjectYxejkub == null || (jsonElement4 = (JsonElement) jsonObjectYxejkub.get("formId")) == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement4)) == null || (strDUI84 = jsonPrimitiveMTWLV4.dUI84()) == null) {
            JsonElement jsonElement6 = (JsonElement) obj.get("formId");
            strDUI84 = (jsonElement6 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement6)) == null) ? "" : jsonPrimitiveMTWLV.dUI84();
        }
        if (jsonObjectYxejkub == null || (jsonElement3 = (JsonElement) jsonObjectYxejkub.get("condition")) == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement3)) == null || (strDUI85 = jsonPrimitiveMTWLV3.dUI84()) == null) {
            JsonElement jsonElement7 = (JsonElement) obj.get("condition");
            strDUI85 = (jsonElement7 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement7)) == null) ? null : jsonPrimitiveMTWLV2.dUI84();
        }
        if (jsonObjectYxejkub == null || (jsonElement = (JsonElement) jsonObjectYxejkub.get("onValid")) == null) {
            JsonElement jsonElement8 = jsonObjectYxejkub != null ? (JsonElement) jsonObjectYxejkub.get("then") : null;
            if (jsonElement8 == null) {
                JsonElement jsonElement9 = (JsonElement) obj.get("onValid");
                jsonElement = jsonElement9 == null ? (JsonElement) obj.get("then") : jsonElement9;
            } else {
                jsonElement = jsonElement8;
            }
        }
        List<Action> actions = parseActions(jsonElement);
        if (jsonObjectYxejkub == null || (jsonElement2 = (JsonElement) jsonObjectYxejkub.get("onInvalid")) == null) {
            JsonElement jsonElement10 = jsonObjectYxejkub != null ? (JsonElement) jsonObjectYxejkub.get("else") : null;
            if (jsonElement10 == null) {
                JsonElement jsonElement11 = (JsonElement) obj.get("onInvalid");
                jsonElement2 = jsonElement11 == null ? (JsonElement) obj.get("else") : jsonElement11;
            } else {
                jsonElement2 = jsonElement10;
            }
        }
        return new Action.ValidateForm(strDUI84, strDUI85, actions, parseActions(jsonElement2));
    }

    private final String stringifyMapValue(JsonElement value) {
        String strDUI84;
        JsonPrimitive jsonPrimitive = value instanceof JsonPrimitive ? (JsonPrimitive) value : null;
        return (jsonPrimitive == null || (strDUI84 = Db.JQAVH.dUI84(jsonPrimitive)) == null) ? value.toString() : strDUI84;
    }

    public final Function4<String, String, String, String, Unit> getDroppedActionSink() {
        return droppedActionSink;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final ActionOptions parseActionOptions$sprint_sdk_release(JsonObject obj) {
        AndroidActionOptions androidActionOptions;
        Boolean boolOsx7Pl0E;
        Boolean boolOsx7Pl0E2;
        if (obj == null) {
            return new ActionOptions(false, (AndroidActionOptions) null, (IosActionOptions) null, 7, (DefaultConstructorMarker) null);
        }
        Object obj2 = obj.get("animated");
        IosActionOptions iosActionOptions = null;
        JsonPrimitive jsonPrimitive = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
        boolean zBooleanValue = (jsonPrimitive == null || (boolOsx7Pl0E2 = Db.JQAVH.osx7Pl0E(jsonPrimitive)) == null) ? true : boolOsx7Pl0E2.booleanValue();
        Object obj3 = obj.get("android");
        JsonObject jsonObject = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
        if (jsonObject != null) {
            Object obj4 = jsonObject.get("finishActivity");
            JsonPrimitive jsonPrimitive2 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
            androidActionOptions = new AndroidActionOptions((jsonPrimitive2 == null || (boolOsx7Pl0E = Db.JQAVH.osx7Pl0E(jsonPrimitive2)) == null) ? false : boolOsx7Pl0E.booleanValue());
        } else {
            androidActionOptions = null;
        }
        Object obj5 = obj.get("ios");
        JsonObject jsonObject2 = obj5 instanceof JsonObject ? (JsonObject) obj5 : null;
        if (jsonObject2 != null) {
            Object obj6 = jsonObject2.get("dismissal");
            JsonPrimitive jsonPrimitive3 = obj6 instanceof JsonPrimitive ? (JsonPrimitive) obj6 : null;
            String strDUI84 = jsonPrimitive3 != null ? Db.JQAVH.dUI84(jsonPrimitive3) : null;
            if (!IosActionOptions.Dismissal.INSTANCE.isKnown(strDUI84)) {
                SprintLogger.INSTANCE.w("ActionParser", "unknown options.ios.dismissal '" + strDUI84 + "' — expected one of " + CollectionsKt.joinToString$default(IosActionOptions.Dismissal.getEntries(), null, null, null, 0, null, new Function1() { // from class: com.paytm.sprint.sdk.sdui.actions.Lx1jI
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj7) {
                        return ActionParser.parseActionOptions$lambda$12$lambda$11((IosActionOptions.Dismissal) obj7);
                    }
                }, 31, null) + "; falling back to '" + IosActionOptions.Dismissal.AUTO.getWire() + "'");
            }
            iosActionOptions = new IosActionOptions(strDUI84);
        }
        return new ActionOptions(zBooleanValue, androidActionOptions, iosActionOptions);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<Action> parseActions(JsonElement element) {
        if (element == 0) {
            return CollectionsKt.emptyList();
        }
        if (!(element instanceof JsonArray)) {
            return element instanceof JsonObject ? CollectionsKt.listOfNotNull(parseAction(element)) : CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = ((Iterable) element).iterator();
        while (it2.hasNext()) {
            Action action = INSTANCE.parseAction((JsonElement) it2.next());
            if (action != null) {
                arrayList.add(action);
            }
        }
        return arrayList;
    }

    public final Map<String, List<Action>> parseCustomEventActions(JsonElement element) {
        if (element == null || !(element instanceof JsonObject)) {
            return MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> it2 = ((JsonObject) element).entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            String str = (String) entry.getKey();
            JsonElement jsonElement = (JsonElement) entry.getValue();
            if (ActionKt.toActionEvent(str) == null) {
                List<Action> actions = INSTANCE.parseActions(jsonElement);
                if (!actions.isEmpty()) {
                    linkedHashMap.put(str, actions);
                }
            }
        }
        return linkedHashMap;
    }

    public final DelegateScope parseDelegateScope(String raw) {
        if (raw == null || StringsKt.isBlank(raw)) {
            return DelegateScope.Global;
        }
        String lowerCase = StringsKt.trim((CharSequence) raw).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (Intrinsics.areEqual(lowerCase, DataProviderConfigKt.DATASOURCE_TYPE_LOCAL)) {
            return DelegateScope.Local;
        }
        return Intrinsics.areEqual(lowerCase, DataProviderConfigKt.DATASOURCE_TYPE_GLOBAL) ? DelegateScope.Global : DelegateScope.Global;
    }

    public final Map<ActionEvent, List<Action>> parseEventActions(JsonElement element) {
        return parseEventActions$sprint_sdk_release(element, false);
    }

    public final Map<ActionEvent, List<Action>> parseEventActions$sprint_sdk_release(JsonElement element, boolean customEventsHandled) {
        if (element == null || !(element instanceof JsonObject)) {
            return MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> it2 = ((JsonObject) element).entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            String str = (String) entry.getKey();
            JsonElement jsonElement = (JsonElement) entry.getValue();
            ActionEvent actionEvent = ActionKt.toActionEvent(str);
            if (actionEvent != null) {
                List<Action> actions = INSTANCE.parseActions(jsonElement);
                SprintLogger sprintLogger = SprintLogger.INSTANCE;
                SprintLogger.Level level = SprintLogger.Level.DEBUG;
                if (sprintLogger.isEnabled(level)) {
                    sprintLogger.log(level, "ActionParser", "Parsed " + actions.size() + " actions for event '" + str + "' -> " + actionEvent);
                }
                if (!actions.isEmpty()) {
                    linkedHashMap.put(actionEvent, actions);
                }
            } else if (!customEventsHandled) {
                SprintLogger sprintLogger2 = SprintLogger.INSTANCE;
                SprintLogger.Level level2 = SprintLogger.Level.WARN;
                if (sprintLogger2.isEnabled(level2)) {
                    sprintLogger2.log(level2, "ActionParser", "Unknown event key '" + str + "'");
                }
                Function4<? super String, ? super String, ? super String, ? super String, Unit> function4 = droppedActionSink;
                if (function4 != null) {
                    function4.invoke("unknown_event_key", str, null, StringsKt.take(jsonElement.toString(), 200));
                }
            }
        }
        SprintLogger sprintLogger3 = SprintLogger.INSTANCE;
        SprintLogger.Level level3 = SprintLogger.Level.DEBUG;
        if (sprintLogger3.isEnabled(level3)) {
            sprintLogger3.log(level3, "ActionParser", "Total events parsed: " + linkedHashMap.size());
        }
        return linkedHashMap;
    }

    public final void setDroppedActionSink(Function4<? super String, ? super String, ? super String, ? super String, Unit> function4) {
        droppedActionSink = function4;
    }

    private final Action.SubmitForm parseSubmitForm(JsonObject obj) {
        String strDUI84;
        JsonPrimitive jsonPrimitiveMTWLV;
        String str;
        JsonPrimitive jsonPrimitiveMTWLV2;
        String strDUI85;
        JsonPrimitive jsonPrimitiveMTWLV3;
        String str2;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        JsonElement jsonElement3;
        JsonPrimitive jsonPrimitiveMTWLV5;
        String strDUI86;
        JsonElement jsonElement4;
        JsonPrimitive jsonPrimitiveMTWLV6;
        JsonElement jsonElement5;
        JsonPrimitive jsonPrimitiveMTWLV7;
        JsonElement jsonElement6;
        JsonPrimitive jsonPrimitiveMTWLV8;
        JsonElement jsonElement7 = (JsonElement) obj.get("params");
        String strDUI87 = null;
        JsonObject jsonObjectYxejkub = jsonElement7 != null ? Db.JQAVH.yxejkub(jsonElement7) : null;
        if (jsonObjectYxejkub == null || (jsonElement6 = (JsonElement) jsonObjectYxejkub.get("formId")) == null || (jsonPrimitiveMTWLV8 = Db.JQAVH.mTWLV(jsonElement6)) == null || (strDUI84 = jsonPrimitiveMTWLV8.dUI84()) == null) {
            JsonElement jsonElement8 = (JsonElement) obj.get("formId");
            strDUI84 = (jsonElement8 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement8)) == null) ? aOrlEQzSQza.PmcCpXpIfaW : jsonPrimitiveMTWLV.dUI84();
        }
        String str3 = strDUI84;
        if (jsonObjectYxejkub == null || (jsonElement5 = (JsonElement) jsonObjectYxejkub.get("url")) == null || (jsonPrimitiveMTWLV7 = Db.JQAVH.mTWLV(jsonElement5)) == null || (strDUI84 = jsonPrimitiveMTWLV7.dUI84()) == null) {
            JsonElement jsonElement9 = (JsonElement) obj.get("url");
            if (jsonElement9 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement9)) == null) {
                str = null;
            } else {
                String strDUI88 = jsonPrimitiveMTWLV2.dUI84();
                str = strDUI88;
            }
        } else {
            str = strDUI88;
        }
        if (jsonObjectYxejkub == null || (jsonElement4 = (JsonElement) jsonObjectYxejkub.get("method")) == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement4)) == null || (strDUI85 = jsonPrimitiveMTWLV6.dUI84()) == null) {
            JsonElement jsonElement10 = (JsonElement) obj.get("method");
            strDUI85 = (jsonElement10 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement10)) == null) ? "POST" : jsonPrimitiveMTWLV3.dUI84();
        }
        String str4 = strDUI85;
        if (jsonObjectYxejkub == null || (jsonElement3 = (JsonElement) jsonObjectYxejkub.get("condition")) == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement3)) == null || (strDUI86 = jsonPrimitiveMTWLV5.dUI84()) == null) {
            JsonElement jsonElement11 = (JsonElement) obj.get("condition");
            if (jsonElement11 != null && (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement11)) != null) {
                strDUI87 = jsonPrimitiveMTWLV4.dUI84();
            }
            str2 = strDUI87;
        } else {
            str2 = strDUI86;
        }
        if (jsonObjectYxejkub == null || (jsonElement = (JsonElement) jsonObjectYxejkub.get("onSuccess")) == null) {
            jsonElement = (JsonElement) obj.get("onSuccess");
        }
        List<Action> actions = parseActions(jsonElement);
        if (jsonObjectYxejkub == null || (jsonElement2 = (JsonElement) jsonObjectYxejkub.get("onFailure")) == null) {
            jsonElement2 = (JsonElement) obj.get("onFailure");
        }
        return new Action.SubmitForm(str3, str, str4, str2, actions, parseActions(jsonElement2));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001d  */
    /* JADX WARN: Multi-variable type inference failed */
    private final Action.Vibrate parseVibrate(JsonObject obj) {
        JsonElement jsonElement;
        List listListOf;
        JsonPrimitive jsonPrimitiveMTWLV;
        Long lRtsRj;
        String strDUI84;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonElement jsonElement2;
        JsonPrimitive jsonPrimitiveMTWLV5;
        String strDUI85;
        JsonElement jsonElement3;
        JsonPrimitive jsonPrimitiveMTWLV6;
        JsonElement jsonElement4 = (JsonElement) obj.get("params");
        String strDUI86 = null;
        JsonObject jsonObjectYxejkub = jsonElement4 != null ? Db.JQAVH.yxejkub(jsonElement4) : null;
        if (jsonObjectYxejkub != null) {
            JsonElement jsonElement5 = (JsonElement) jsonObjectYxejkub.get("pattern");
            jsonElement = jsonElement5;
            if (jsonElement5 == null) {
                jsonElement = (JsonElement) obj.get("pattern");
            }
        } else {
            jsonElement = (JsonElement) obj.get("pattern");
        }
        if (jsonElement instanceof JsonArray) {
            listListOf = new ArrayList();
            Iterator it2 = ((Iterable) jsonElement).iterator();
            while (it2.hasNext()) {
                Long lRtsRj2 = Db.JQAVH.rtsRj(Db.JQAVH.mTWLV((JsonElement) it2.next()));
                if (lRtsRj2 != null) {
                    listListOf.add(lRtsRj2);
                }
            }
        } else {
            listListOf = CollectionsKt.listOf(Long.valueOf((jsonElement == 0 || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement)) == null || (lRtsRj = Db.JQAVH.rtsRj(jsonPrimitiveMTWLV)) == null) ? 100L : lRtsRj.longValue()));
        }
        if (jsonObjectYxejkub == null || (jsonElement3 = (JsonElement) jsonObjectYxejkub.get("type")) == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement3)) == null || (strDUI84 = jsonPrimitiveMTWLV6.dUI84()) == null) {
            JsonElement jsonElement6 = (JsonElement) obj.get("vibrationType");
            if (jsonElement6 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement6)) == null) {
                JsonElement jsonElement7 = (JsonElement) obj.get("intensity");
                strDUI84 = (jsonElement7 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement7)) == null) ? null : jsonPrimitiveMTWLV2.dUI84();
                if (strDUI84 == null) {
                    strDUI84 = "medium";
                }
            } else {
                strDUI84 = jsonPrimitiveMTWLV3.dUI84();
            }
        }
        String str = aOrlEQzSQza.ZLcceOGIkBhLoMn;
        if (jsonObjectYxejkub == null || (jsonElement2 = (JsonElement) jsonObjectYxejkub.get(str)) == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement2)) == null || (strDUI85 = jsonPrimitiveMTWLV5.dUI84()) == null) {
            JsonElement jsonElement8 = (JsonElement) obj.get(str);
            if (jsonElement8 != null && (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement8)) != null) {
                strDUI86 = jsonPrimitiveMTWLV4.dUI84();
            }
        } else {
            strDUI86 = strDUI85;
        }
        return new Action.Vibrate(listListOf, strDUI84, strDUI86);
    }

    /* JADX WARN: Code duplicated, block: B:143:0x0250 A[Catch: Exception -> 0x004f, TryCatch #0 {Exception -> 0x004f, blocks: (B:15:0x0028, B:16:0x0037, B:196:0x033e, B:198:0x0348, B:199:0x0361, B:201:0x0365, B:205:0x0380, B:207:0x038c, B:210:0x0392, B:212:0x0398, B:18:0x003c, B:21:0x0046, B:24:0x0052, B:27:0x005c, B:28:0x0065, B:31:0x006f, B:32:0x0078, B:35:0x0082, B:36:0x008b, B:39:0x0095, B:40:0x009e, B:43:0x00a8, B:44:0x00b1, B:177:0x02e8, B:47:0x00bb, B:50:0x00c5, B:51:0x00ce, B:162:0x02a6, B:54:0x00d8, B:57:0x00e2, B:58:0x00eb, B:61:0x00f5, B:62:0x00fe, B:65:0x0108, B:66:0x0111, B:69:0x011b, B:70:0x0124, B:73:0x012e, B:74:0x0137, B:77:0x0141, B:78:0x014a, B:81:0x0154, B:82:0x015d, B:85:0x0167, B:86:0x0170, B:203:0x0377, B:89:0x017a, B:189:0x031d, B:92:0x0184, B:95:0x018e, B:96:0x0197, B:173:0x02d6, B:99:0x01a1, B:102:0x01ab, B:158:0x0293, B:105:0x01b5, B:108:0x01bf, B:109:0x01c8, B:181:0x02fa, B:112:0x01d2, B:147:0x0263, B:115:0x01dc, B:118:0x01e6, B:121:0x01f0, B:122:0x01f9, B:143:0x0250, B:125:0x0203, B:128:0x020d, B:129:0x0216, B:151:0x0276, B:132:0x0220, B:135:0x022a, B:136:0x0233, B:139:0x023d, B:140:0x0246, B:144:0x0259, B:148:0x026c, B:152:0x027f, B:155:0x0289, B:159:0x029c, B:163:0x02af, B:166:0x02b9, B:167:0x02c2, B:170:0x02cc, B:174:0x02df, B:178:0x02f1, B:182:0x0303, B:185:0x030c, B:186:0x0314, B:190:0x0325, B:193:0x032e, B:194:0x0336), top: B:222:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x0263 A[Catch: Exception -> 0x004f, TryCatch #0 {Exception -> 0x004f, blocks: (B:15:0x0028, B:16:0x0037, B:196:0x033e, B:198:0x0348, B:199:0x0361, B:201:0x0365, B:205:0x0380, B:207:0x038c, B:210:0x0392, B:212:0x0398, B:18:0x003c, B:21:0x0046, B:24:0x0052, B:27:0x005c, B:28:0x0065, B:31:0x006f, B:32:0x0078, B:35:0x0082, B:36:0x008b, B:39:0x0095, B:40:0x009e, B:43:0x00a8, B:44:0x00b1, B:177:0x02e8, B:47:0x00bb, B:50:0x00c5, B:51:0x00ce, B:162:0x02a6, B:54:0x00d8, B:57:0x00e2, B:58:0x00eb, B:61:0x00f5, B:62:0x00fe, B:65:0x0108, B:66:0x0111, B:69:0x011b, B:70:0x0124, B:73:0x012e, B:74:0x0137, B:77:0x0141, B:78:0x014a, B:81:0x0154, B:82:0x015d, B:85:0x0167, B:86:0x0170, B:203:0x0377, B:89:0x017a, B:189:0x031d, B:92:0x0184, B:95:0x018e, B:96:0x0197, B:173:0x02d6, B:99:0x01a1, B:102:0x01ab, B:158:0x0293, B:105:0x01b5, B:108:0x01bf, B:109:0x01c8, B:181:0x02fa, B:112:0x01d2, B:147:0x0263, B:115:0x01dc, B:118:0x01e6, B:121:0x01f0, B:122:0x01f9, B:143:0x0250, B:125:0x0203, B:128:0x020d, B:129:0x0216, B:151:0x0276, B:132:0x0220, B:135:0x022a, B:136:0x0233, B:139:0x023d, B:140:0x0246, B:144:0x0259, B:148:0x026c, B:152:0x027f, B:155:0x0289, B:159:0x029c, B:163:0x02af, B:166:0x02b9, B:167:0x02c2, B:170:0x02cc, B:174:0x02df, B:178:0x02f1, B:182:0x0303, B:185:0x030c, B:186:0x0314, B:190:0x0325, B:193:0x032e, B:194:0x0336), top: B:222:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x0276 A[Catch: Exception -> 0x004f, TryCatch #0 {Exception -> 0x004f, blocks: (B:15:0x0028, B:16:0x0037, B:196:0x033e, B:198:0x0348, B:199:0x0361, B:201:0x0365, B:205:0x0380, B:207:0x038c, B:210:0x0392, B:212:0x0398, B:18:0x003c, B:21:0x0046, B:24:0x0052, B:27:0x005c, B:28:0x0065, B:31:0x006f, B:32:0x0078, B:35:0x0082, B:36:0x008b, B:39:0x0095, B:40:0x009e, B:43:0x00a8, B:44:0x00b1, B:177:0x02e8, B:47:0x00bb, B:50:0x00c5, B:51:0x00ce, B:162:0x02a6, B:54:0x00d8, B:57:0x00e2, B:58:0x00eb, B:61:0x00f5, B:62:0x00fe, B:65:0x0108, B:66:0x0111, B:69:0x011b, B:70:0x0124, B:73:0x012e, B:74:0x0137, B:77:0x0141, B:78:0x014a, B:81:0x0154, B:82:0x015d, B:85:0x0167, B:86:0x0170, B:203:0x0377, B:89:0x017a, B:189:0x031d, B:92:0x0184, B:95:0x018e, B:96:0x0197, B:173:0x02d6, B:99:0x01a1, B:102:0x01ab, B:158:0x0293, B:105:0x01b5, B:108:0x01bf, B:109:0x01c8, B:181:0x02fa, B:112:0x01d2, B:147:0x0263, B:115:0x01dc, B:118:0x01e6, B:121:0x01f0, B:122:0x01f9, B:143:0x0250, B:125:0x0203, B:128:0x020d, B:129:0x0216, B:151:0x0276, B:132:0x0220, B:135:0x022a, B:136:0x0233, B:139:0x023d, B:140:0x0246, B:144:0x0259, B:148:0x026c, B:152:0x027f, B:155:0x0289, B:159:0x029c, B:163:0x02af, B:166:0x02b9, B:167:0x02c2, B:170:0x02cc, B:174:0x02df, B:178:0x02f1, B:182:0x0303, B:185:0x030c, B:186:0x0314, B:190:0x0325, B:193:0x032e, B:194:0x0336), top: B:222:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x0293 A[Catch: Exception -> 0x004f, TryCatch #0 {Exception -> 0x004f, blocks: (B:15:0x0028, B:16:0x0037, B:196:0x033e, B:198:0x0348, B:199:0x0361, B:201:0x0365, B:205:0x0380, B:207:0x038c, B:210:0x0392, B:212:0x0398, B:18:0x003c, B:21:0x0046, B:24:0x0052, B:27:0x005c, B:28:0x0065, B:31:0x006f, B:32:0x0078, B:35:0x0082, B:36:0x008b, B:39:0x0095, B:40:0x009e, B:43:0x00a8, B:44:0x00b1, B:177:0x02e8, B:47:0x00bb, B:50:0x00c5, B:51:0x00ce, B:162:0x02a6, B:54:0x00d8, B:57:0x00e2, B:58:0x00eb, B:61:0x00f5, B:62:0x00fe, B:65:0x0108, B:66:0x0111, B:69:0x011b, B:70:0x0124, B:73:0x012e, B:74:0x0137, B:77:0x0141, B:78:0x014a, B:81:0x0154, B:82:0x015d, B:85:0x0167, B:86:0x0170, B:203:0x0377, B:89:0x017a, B:189:0x031d, B:92:0x0184, B:95:0x018e, B:96:0x0197, B:173:0x02d6, B:99:0x01a1, B:102:0x01ab, B:158:0x0293, B:105:0x01b5, B:108:0x01bf, B:109:0x01c8, B:181:0x02fa, B:112:0x01d2, B:147:0x0263, B:115:0x01dc, B:118:0x01e6, B:121:0x01f0, B:122:0x01f9, B:143:0x0250, B:125:0x0203, B:128:0x020d, B:129:0x0216, B:151:0x0276, B:132:0x0220, B:135:0x022a, B:136:0x0233, B:139:0x023d, B:140:0x0246, B:144:0x0259, B:148:0x026c, B:152:0x027f, B:155:0x0289, B:159:0x029c, B:163:0x02af, B:166:0x02b9, B:167:0x02c2, B:170:0x02cc, B:174:0x02df, B:178:0x02f1, B:182:0x0303, B:185:0x030c, B:186:0x0314, B:190:0x0325, B:193:0x032e, B:194:0x0336), top: B:222:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:162:0x02a6 A[Catch: Exception -> 0x004f, TryCatch #0 {Exception -> 0x004f, blocks: (B:15:0x0028, B:16:0x0037, B:196:0x033e, B:198:0x0348, B:199:0x0361, B:201:0x0365, B:205:0x0380, B:207:0x038c, B:210:0x0392, B:212:0x0398, B:18:0x003c, B:21:0x0046, B:24:0x0052, B:27:0x005c, B:28:0x0065, B:31:0x006f, B:32:0x0078, B:35:0x0082, B:36:0x008b, B:39:0x0095, B:40:0x009e, B:43:0x00a8, B:44:0x00b1, B:177:0x02e8, B:47:0x00bb, B:50:0x00c5, B:51:0x00ce, B:162:0x02a6, B:54:0x00d8, B:57:0x00e2, B:58:0x00eb, B:61:0x00f5, B:62:0x00fe, B:65:0x0108, B:66:0x0111, B:69:0x011b, B:70:0x0124, B:73:0x012e, B:74:0x0137, B:77:0x0141, B:78:0x014a, B:81:0x0154, B:82:0x015d, B:85:0x0167, B:86:0x0170, B:203:0x0377, B:89:0x017a, B:189:0x031d, B:92:0x0184, B:95:0x018e, B:96:0x0197, B:173:0x02d6, B:99:0x01a1, B:102:0x01ab, B:158:0x0293, B:105:0x01b5, B:108:0x01bf, B:109:0x01c8, B:181:0x02fa, B:112:0x01d2, B:147:0x0263, B:115:0x01dc, B:118:0x01e6, B:121:0x01f0, B:122:0x01f9, B:143:0x0250, B:125:0x0203, B:128:0x020d, B:129:0x0216, B:151:0x0276, B:132:0x0220, B:135:0x022a, B:136:0x0233, B:139:0x023d, B:140:0x0246, B:144:0x0259, B:148:0x026c, B:152:0x027f, B:155:0x0289, B:159:0x029c, B:163:0x02af, B:166:0x02b9, B:167:0x02c2, B:170:0x02cc, B:174:0x02df, B:178:0x02f1, B:182:0x0303, B:185:0x030c, B:186:0x0314, B:190:0x0325, B:193:0x032e, B:194:0x0336), top: B:222:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:173:0x02d6 A[Catch: Exception -> 0x004f, TryCatch #0 {Exception -> 0x004f, blocks: (B:15:0x0028, B:16:0x0037, B:196:0x033e, B:198:0x0348, B:199:0x0361, B:201:0x0365, B:205:0x0380, B:207:0x038c, B:210:0x0392, B:212:0x0398, B:18:0x003c, B:21:0x0046, B:24:0x0052, B:27:0x005c, B:28:0x0065, B:31:0x006f, B:32:0x0078, B:35:0x0082, B:36:0x008b, B:39:0x0095, B:40:0x009e, B:43:0x00a8, B:44:0x00b1, B:177:0x02e8, B:47:0x00bb, B:50:0x00c5, B:51:0x00ce, B:162:0x02a6, B:54:0x00d8, B:57:0x00e2, B:58:0x00eb, B:61:0x00f5, B:62:0x00fe, B:65:0x0108, B:66:0x0111, B:69:0x011b, B:70:0x0124, B:73:0x012e, B:74:0x0137, B:77:0x0141, B:78:0x014a, B:81:0x0154, B:82:0x015d, B:85:0x0167, B:86:0x0170, B:203:0x0377, B:89:0x017a, B:189:0x031d, B:92:0x0184, B:95:0x018e, B:96:0x0197, B:173:0x02d6, B:99:0x01a1, B:102:0x01ab, B:158:0x0293, B:105:0x01b5, B:108:0x01bf, B:109:0x01c8, B:181:0x02fa, B:112:0x01d2, B:147:0x0263, B:115:0x01dc, B:118:0x01e6, B:121:0x01f0, B:122:0x01f9, B:143:0x0250, B:125:0x0203, B:128:0x020d, B:129:0x0216, B:151:0x0276, B:132:0x0220, B:135:0x022a, B:136:0x0233, B:139:0x023d, B:140:0x0246, B:144:0x0259, B:148:0x026c, B:152:0x027f, B:155:0x0289, B:159:0x029c, B:163:0x02af, B:166:0x02b9, B:167:0x02c2, B:170:0x02cc, B:174:0x02df, B:178:0x02f1, B:182:0x0303, B:185:0x030c, B:186:0x0314, B:190:0x0325, B:193:0x032e, B:194:0x0336), top: B:222:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:177:0x02e8 A[Catch: Exception -> 0x004f, TryCatch #0 {Exception -> 0x004f, blocks: (B:15:0x0028, B:16:0x0037, B:196:0x033e, B:198:0x0348, B:199:0x0361, B:201:0x0365, B:205:0x0380, B:207:0x038c, B:210:0x0392, B:212:0x0398, B:18:0x003c, B:21:0x0046, B:24:0x0052, B:27:0x005c, B:28:0x0065, B:31:0x006f, B:32:0x0078, B:35:0x0082, B:36:0x008b, B:39:0x0095, B:40:0x009e, B:43:0x00a8, B:44:0x00b1, B:177:0x02e8, B:47:0x00bb, B:50:0x00c5, B:51:0x00ce, B:162:0x02a6, B:54:0x00d8, B:57:0x00e2, B:58:0x00eb, B:61:0x00f5, B:62:0x00fe, B:65:0x0108, B:66:0x0111, B:69:0x011b, B:70:0x0124, B:73:0x012e, B:74:0x0137, B:77:0x0141, B:78:0x014a, B:81:0x0154, B:82:0x015d, B:85:0x0167, B:86:0x0170, B:203:0x0377, B:89:0x017a, B:189:0x031d, B:92:0x0184, B:95:0x018e, B:96:0x0197, B:173:0x02d6, B:99:0x01a1, B:102:0x01ab, B:158:0x0293, B:105:0x01b5, B:108:0x01bf, B:109:0x01c8, B:181:0x02fa, B:112:0x01d2, B:147:0x0263, B:115:0x01dc, B:118:0x01e6, B:121:0x01f0, B:122:0x01f9, B:143:0x0250, B:125:0x0203, B:128:0x020d, B:129:0x0216, B:151:0x0276, B:132:0x0220, B:135:0x022a, B:136:0x0233, B:139:0x023d, B:140:0x0246, B:144:0x0259, B:148:0x026c, B:152:0x027f, B:155:0x0289, B:159:0x029c, B:163:0x02af, B:166:0x02b9, B:167:0x02c2, B:170:0x02cc, B:174:0x02df, B:178:0x02f1, B:182:0x0303, B:185:0x030c, B:186:0x0314, B:190:0x0325, B:193:0x032e, B:194:0x0336), top: B:222:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:181:0x02fa A[Catch: Exception -> 0x004f, TryCatch #0 {Exception -> 0x004f, blocks: (B:15:0x0028, B:16:0x0037, B:196:0x033e, B:198:0x0348, B:199:0x0361, B:201:0x0365, B:205:0x0380, B:207:0x038c, B:210:0x0392, B:212:0x0398, B:18:0x003c, B:21:0x0046, B:24:0x0052, B:27:0x005c, B:28:0x0065, B:31:0x006f, B:32:0x0078, B:35:0x0082, B:36:0x008b, B:39:0x0095, B:40:0x009e, B:43:0x00a8, B:44:0x00b1, B:177:0x02e8, B:47:0x00bb, B:50:0x00c5, B:51:0x00ce, B:162:0x02a6, B:54:0x00d8, B:57:0x00e2, B:58:0x00eb, B:61:0x00f5, B:62:0x00fe, B:65:0x0108, B:66:0x0111, B:69:0x011b, B:70:0x0124, B:73:0x012e, B:74:0x0137, B:77:0x0141, B:78:0x014a, B:81:0x0154, B:82:0x015d, B:85:0x0167, B:86:0x0170, B:203:0x0377, B:89:0x017a, B:189:0x031d, B:92:0x0184, B:95:0x018e, B:96:0x0197, B:173:0x02d6, B:99:0x01a1, B:102:0x01ab, B:158:0x0293, B:105:0x01b5, B:108:0x01bf, B:109:0x01c8, B:181:0x02fa, B:112:0x01d2, B:147:0x0263, B:115:0x01dc, B:118:0x01e6, B:121:0x01f0, B:122:0x01f9, B:143:0x0250, B:125:0x0203, B:128:0x020d, B:129:0x0216, B:151:0x0276, B:132:0x0220, B:135:0x022a, B:136:0x0233, B:139:0x023d, B:140:0x0246, B:144:0x0259, B:148:0x026c, B:152:0x027f, B:155:0x0289, B:159:0x029c, B:163:0x02af, B:166:0x02b9, B:167:0x02c2, B:170:0x02cc, B:174:0x02df, B:178:0x02f1, B:182:0x0303, B:185:0x030c, B:186:0x0314, B:190:0x0325, B:193:0x032e, B:194:0x0336), top: B:222:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:189:0x031d A[Catch: Exception -> 0x004f, TryCatch #0 {Exception -> 0x004f, blocks: (B:15:0x0028, B:16:0x0037, B:196:0x033e, B:198:0x0348, B:199:0x0361, B:201:0x0365, B:205:0x0380, B:207:0x038c, B:210:0x0392, B:212:0x0398, B:18:0x003c, B:21:0x0046, B:24:0x0052, B:27:0x005c, B:28:0x0065, B:31:0x006f, B:32:0x0078, B:35:0x0082, B:36:0x008b, B:39:0x0095, B:40:0x009e, B:43:0x00a8, B:44:0x00b1, B:177:0x02e8, B:47:0x00bb, B:50:0x00c5, B:51:0x00ce, B:162:0x02a6, B:54:0x00d8, B:57:0x00e2, B:58:0x00eb, B:61:0x00f5, B:62:0x00fe, B:65:0x0108, B:66:0x0111, B:69:0x011b, B:70:0x0124, B:73:0x012e, B:74:0x0137, B:77:0x0141, B:78:0x014a, B:81:0x0154, B:82:0x015d, B:85:0x0167, B:86:0x0170, B:203:0x0377, B:89:0x017a, B:189:0x031d, B:92:0x0184, B:95:0x018e, B:96:0x0197, B:173:0x02d6, B:99:0x01a1, B:102:0x01ab, B:158:0x0293, B:105:0x01b5, B:108:0x01bf, B:109:0x01c8, B:181:0x02fa, B:112:0x01d2, B:147:0x0263, B:115:0x01dc, B:118:0x01e6, B:121:0x01f0, B:122:0x01f9, B:143:0x0250, B:125:0x0203, B:128:0x020d, B:129:0x0216, B:151:0x0276, B:132:0x0220, B:135:0x022a, B:136:0x0233, B:139:0x023d, B:140:0x0246, B:144:0x0259, B:148:0x026c, B:152:0x027f, B:155:0x0289, B:159:0x029c, B:163:0x02af, B:166:0x02b9, B:167:0x02c2, B:170:0x02cc, B:174:0x02df, B:178:0x02f1, B:182:0x0303, B:185:0x030c, B:186:0x0314, B:190:0x0325, B:193:0x032e, B:194:0x0336), top: B:222:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:198:0x0348 A[Catch: Exception -> 0x004f, TryCatch #0 {Exception -> 0x004f, blocks: (B:15:0x0028, B:16:0x0037, B:196:0x033e, B:198:0x0348, B:199:0x0361, B:201:0x0365, B:205:0x0380, B:207:0x038c, B:210:0x0392, B:212:0x0398, B:18:0x003c, B:21:0x0046, B:24:0x0052, B:27:0x005c, B:28:0x0065, B:31:0x006f, B:32:0x0078, B:35:0x0082, B:36:0x008b, B:39:0x0095, B:40:0x009e, B:43:0x00a8, B:44:0x00b1, B:177:0x02e8, B:47:0x00bb, B:50:0x00c5, B:51:0x00ce, B:162:0x02a6, B:54:0x00d8, B:57:0x00e2, B:58:0x00eb, B:61:0x00f5, B:62:0x00fe, B:65:0x0108, B:66:0x0111, B:69:0x011b, B:70:0x0124, B:73:0x012e, B:74:0x0137, B:77:0x0141, B:78:0x014a, B:81:0x0154, B:82:0x015d, B:85:0x0167, B:86:0x0170, B:203:0x0377, B:89:0x017a, B:189:0x031d, B:92:0x0184, B:95:0x018e, B:96:0x0197, B:173:0x02d6, B:99:0x01a1, B:102:0x01ab, B:158:0x0293, B:105:0x01b5, B:108:0x01bf, B:109:0x01c8, B:181:0x02fa, B:112:0x01d2, B:147:0x0263, B:115:0x01dc, B:118:0x01e6, B:121:0x01f0, B:122:0x01f9, B:143:0x0250, B:125:0x0203, B:128:0x020d, B:129:0x0216, B:151:0x0276, B:132:0x0220, B:135:0x022a, B:136:0x0233, B:139:0x023d, B:140:0x0246, B:144:0x0259, B:148:0x026c, B:152:0x027f, B:155:0x0289, B:159:0x029c, B:163:0x02af, B:166:0x02b9, B:167:0x02c2, B:170:0x02cc, B:174:0x02df, B:178:0x02f1, B:182:0x0303, B:185:0x030c, B:186:0x0314, B:190:0x0325, B:193:0x032e, B:194:0x0336), top: B:222:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:201:0x0365 A[Catch: Exception -> 0x004f, TryCatch #0 {Exception -> 0x004f, blocks: (B:15:0x0028, B:16:0x0037, B:196:0x033e, B:198:0x0348, B:199:0x0361, B:201:0x0365, B:205:0x0380, B:207:0x038c, B:210:0x0392, B:212:0x0398, B:18:0x003c, B:21:0x0046, B:24:0x0052, B:27:0x005c, B:28:0x0065, B:31:0x006f, B:32:0x0078, B:35:0x0082, B:36:0x008b, B:39:0x0095, B:40:0x009e, B:43:0x00a8, B:44:0x00b1, B:177:0x02e8, B:47:0x00bb, B:50:0x00c5, B:51:0x00ce, B:162:0x02a6, B:54:0x00d8, B:57:0x00e2, B:58:0x00eb, B:61:0x00f5, B:62:0x00fe, B:65:0x0108, B:66:0x0111, B:69:0x011b, B:70:0x0124, B:73:0x012e, B:74:0x0137, B:77:0x0141, B:78:0x014a, B:81:0x0154, B:82:0x015d, B:85:0x0167, B:86:0x0170, B:203:0x0377, B:89:0x017a, B:189:0x031d, B:92:0x0184, B:95:0x018e, B:96:0x0197, B:173:0x02d6, B:99:0x01a1, B:102:0x01ab, B:158:0x0293, B:105:0x01b5, B:108:0x01bf, B:109:0x01c8, B:181:0x02fa, B:112:0x01d2, B:147:0x0263, B:115:0x01dc, B:118:0x01e6, B:121:0x01f0, B:122:0x01f9, B:143:0x0250, B:125:0x0203, B:128:0x020d, B:129:0x0216, B:151:0x0276, B:132:0x0220, B:135:0x022a, B:136:0x0233, B:139:0x023d, B:140:0x0246, B:144:0x0259, B:148:0x026c, B:152:0x027f, B:155:0x0289, B:159:0x029c, B:163:0x02af, B:166:0x02b9, B:167:0x02c2, B:170:0x02cc, B:174:0x02df, B:178:0x02f1, B:182:0x0303, B:185:0x030c, B:186:0x0314, B:190:0x0325, B:193:0x032e, B:194:0x0336), top: B:222:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:203:0x0377 A[Catch: Exception -> 0x004f, TryCatch #0 {Exception -> 0x004f, blocks: (B:15:0x0028, B:16:0x0037, B:196:0x033e, B:198:0x0348, B:199:0x0361, B:201:0x0365, B:205:0x0380, B:207:0x038c, B:210:0x0392, B:212:0x0398, B:18:0x003c, B:21:0x0046, B:24:0x0052, B:27:0x005c, B:28:0x0065, B:31:0x006f, B:32:0x0078, B:35:0x0082, B:36:0x008b, B:39:0x0095, B:40:0x009e, B:43:0x00a8, B:44:0x00b1, B:177:0x02e8, B:47:0x00bb, B:50:0x00c5, B:51:0x00ce, B:162:0x02a6, B:54:0x00d8, B:57:0x00e2, B:58:0x00eb, B:61:0x00f5, B:62:0x00fe, B:65:0x0108, B:66:0x0111, B:69:0x011b, B:70:0x0124, B:73:0x012e, B:74:0x0137, B:77:0x0141, B:78:0x014a, B:81:0x0154, B:82:0x015d, B:85:0x0167, B:86:0x0170, B:203:0x0377, B:89:0x017a, B:189:0x031d, B:92:0x0184, B:95:0x018e, B:96:0x0197, B:173:0x02d6, B:99:0x01a1, B:102:0x01ab, B:158:0x0293, B:105:0x01b5, B:108:0x01bf, B:109:0x01c8, B:181:0x02fa, B:112:0x01d2, B:147:0x0263, B:115:0x01dc, B:118:0x01e6, B:121:0x01f0, B:122:0x01f9, B:143:0x0250, B:125:0x0203, B:128:0x020d, B:129:0x0216, B:151:0x0276, B:132:0x0220, B:135:0x022a, B:136:0x0233, B:139:0x023d, B:140:0x0246, B:144:0x0259, B:148:0x026c, B:152:0x027f, B:155:0x0289, B:159:0x029c, B:163:0x02af, B:166:0x02b9, B:167:0x02c2, B:170:0x02cc, B:174:0x02df, B:178:0x02f1, B:182:0x0303, B:185:0x030c, B:186:0x0314, B:190:0x0325, B:193:0x032e, B:194:0x0336), top: B:222:0x0028 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:198:0x0348, please report this as an issue */
    public final Action parseAction(JsonElement element) {
        JsonPrimitive jsonPrimitiveMTWLV;
        String strDUI84;
        Action submitForm;
        SprintLogger sprintLogger;
        SprintLogger.Level level;
        Function4<? super String, ? super String, ? super String, ? super String, Unit> function4;
        if (element != null && (element instanceof JsonObject)) {
            JsonObject jsonObject = (JsonObject) element;
            JsonElement jsonElement = (JsonElement) jsonObject.get("type");
            if (jsonElement != null && (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement)) != null && (strDUI84 = jsonPrimitiveMTWLV.dUI84()) != null) {
                try {
                    String lowerCase = strDUI84.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    switch (lowerCase.hashCode()) {
                        case -2111378848:
                            if (!lowerCase.equals("dispatchevent")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseDispatchEvent((JsonObject) element);
                            }
                            break;
                        case -2076278564:
                            if (!lowerCase.equals("submitform")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseSubmitForm((JsonObject) element);
                            }
                            break;
                        case -1884090038:
                            if (!lowerCase.equals("showtoast")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseShowToast((JsonObject) element);
                            }
                            break;
                        case -1421272810:
                            if (!lowerCase.equals("validate")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseValidate((JsonObject) element);
                            }
                            break;
                        case -1352438042:
                            if (!lowerCase.equals("copytoclipboard")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseCopyToClipboard((JsonObject) element);
                            }
                            break;
                        case -1332085432:
                            if (!lowerCase.equals("dialog")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseShowDialog((JsonObject) element);
                            }
                            break;
                        case -1274442605:
                            if (!lowerCase.equals("finish")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseGoBack((JsonObject) element);
                            }
                            break;
                        case -1240638001:
                            if (!lowerCase.equals("goback")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseGoBack((JsonObject) element);
                            }
                            break;
                        case -1232030516:
                            if (!lowerCase.equals("triggeranimation")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseTriggerAnimation((JsonObject) element);
                            }
                            break;
                        case -1007351606:
                            if (!lowerCase.equals("finishhostactivity")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseFinishHost((JsonObject) element);
                            }
                            break;
                        case -934531685:
                            if (!lowerCase.equals("repeat")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseLoop((JsonObject) element);
                            }
                            break;
                        case -933938014:
                            if (!lowerCase.equals("finishactivity")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseFinishHost((JsonObject) element);
                            }
                            break;
                        case -907680051:
                            if (!lowerCase.equals("scroll")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseScrollTo((JsonObject) element);
                            }
                            break;
                        case -889473228:
                            if (!lowerCase.equals("switch")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseSwitch((JsonObject) element);
                            }
                            break;
                        case -861311717:
                            if (!lowerCase.equals("condition")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseCondition((JsonObject) element);
                            }
                            break;
                        case -781654352:
                            if (!lowerCase.equals("opensprintbottomsheet")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseOpenSprintBottomSheet((JsonObject) element);
                            }
                            break;
                        case -489099583:
                            if (!lowerCase.equals("customsprintaction")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseCustomSprintAction((JsonObject) element);
                            }
                            break;
                        case -402164216:
                            if (!lowerCase.equals("scrollto")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseScrollTo((JsonObject) element);
                            }
                            break;
                        case -62579705:
                            if (!lowerCase.equals("triggeronchange")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseTriggerOnChange((JsonObject) element);
                            }
                            break;
                        case 3357:
                            if (!lowerCase.equals("if")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseCondition((JsonObject) element);
                            }
                            break;
                        case 107332:
                            if (!lowerCase.equals("log")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseLog((JsonObject) element);
                            }
                            break;
                        case 3015911:
                            if (!lowerCase.equals("back")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseGoBack((JsonObject) element);
                            }
                            break;
                        case 3046192:
                            if (!lowerCase.equals("case")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseSwitch((JsonObject) element);
                            }
                            break;
                        case 3059573:
                            if (!lowerCase.equals("copy")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseCopyToClipboard((JsonObject) element);
                            }
                            break;
                        case 3117011:
                            if (!lowerCase.equals("emit")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseEmit((JsonObject) element);
                            }
                            break;
                        case 3327652:
                            if (!lowerCase.equals(SFConstants.LOOP)) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseLoop((JsonObject) element);
                            }
                            break;
                        case 92899676:
                            if (!lowerCase.equals("alert")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseShowDialog((JsonObject) element);
                            }
                            break;
                        case 94756344:
                            if (!lowerCase.equals(p497q7.SFMiYa.CLOSE_ACTION)) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseGoBack((JsonObject) element);
                            }
                            break;
                        case 95467907:
                            if (!lowerCase.equals("delay")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseDelay((JsonObject) element);
                            }
                            break;
                        case 110532135:
                            if (!lowerCase.equals("toast")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseShowToast((JsonObject) element);
                            }
                            break;
                        case 284771450:
                            if (!lowerCase.equals("dispatch")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseDispatchEvent((JsonObject) element);
                            }
                            break;
                        case 285524231:
                            if (!lowerCase.equals("httprequest")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseHttpRequest((JsonObject) element);
                            }
                            break;
                        case 451310959:
                            if (!lowerCase.equals("vibrate")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseVibrate((JsonObject) element);
                            }
                            break;
                        case 542694985:
                            if (!lowerCase.equals("debounce")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseDebounce((JsonObject) element);
                            }
                            break;
                        case 629233382:
                            if (!lowerCase.equals("deeplink")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseDeeplink((JsonObject) element);
                            }
                            break;
                        case 668675704:
                            if (!lowerCase.equals("opensprintui")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseOpenSprintUI((JsonObject) element);
                            }
                            break;
                        case 707693996:
                            if (!lowerCase.equals("triggerriveinput")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseTriggerRiveInput((JsonObject) element);
                            }
                            break;
                        case 878349100:
                            if (!lowerCase.equals("opensprintdialog")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseOpenSprintDialog((JsonObject) element);
                            }
                            break;
                        case 1081780954:
                            if (!lowerCase.equals("validateform")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseValidateForm((JsonObject) element);
                            }
                            break;
                        case 1152123067:
                            if (!lowerCase.equals("finishhost")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseFinishHost((JsonObject) element);
                            }
                            break;
                        case 1171402247:
                            if (!lowerCase.equals("parallel")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseParallel((JsonObject) element);
                            }
                            break;
                        case 1259136645:
                            if (!lowerCase.equals("showdialog")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseShowDialog((JsonObject) element);
                            }
                            break;
                        case 1309582249:
                            if (!lowerCase.equals("requestfocus")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseRequestFocus((JsonObject) element);
                            }
                            break;
                        case 1349547969:
                            if (!lowerCase.equals("sequence")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseSequence((JsonObject) element);
                            }
                            break;
                        case 1434023279:
                            if (!lowerCase.equals("setstate")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseSetState((JsonObject) element);
                            }
                            break;
                        case 1792789344:
                            if (!lowerCase.equals("submitdialog")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseSubmitDialog((JsonObject) element);
                            }
                            break;
                        case 2024336019:
                            if (!lowerCase.equals("resetform")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseResetForm((JsonObject) element);
                            }
                            break;
                        case 2096811379:
                            if (!lowerCase.equals("launchsprintdeeplink")) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                                }
                                function4 = droppedActionSink;
                                if (function4 != null) {
                                    function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                                }
                                submitForm = null;
                            } else {
                                submitForm = parseLaunchSprintDeeplink((JsonObject) element);
                            }
                            break;
                        default:
                            sprintLogger = SprintLogger.INSTANCE;
                            level = SprintLogger.Level.WARN;
                            if (sprintLogger.isEnabled(level)) {
                                sprintLogger.log(level, "ActionParser", "Unknown action type '" + strDUI84 + "'");
                            }
                            function4 = droppedActionSink;
                            if (function4 != null) {
                                function4.invoke("unknown_type", strDUI84, null, StringsKt.take(((JsonObject) element).toString(), 200));
                            }
                            submitForm = null;
                            break;
                    }
                    if (submitForm == null) {
                        return null;
                    }
                    Object obj = ((JsonObject) element).get(BundleInstances.FROM_CALLER_KEY);
                    JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                    submitForm.setFromCaller(Intrinsics.areEqual(jsonPrimitive != null ? Db.JQAVH.dUI84(jsonPrimitive) : null, BundleInstances.INSTANCE.getCallerMarkToken$sprint_sdk_release()));
                    return submitForm;
                } catch (Exception e10) {
                    SprintLogger sprintLogger2 = SprintLogger.INSTANCE;
                    SprintLogger.Level level2 = SprintLogger.Level.ERROR;
                    if (sprintLogger2.isEnabled(level2)) {
                        sprintLogger2.log(level2, "ActionParser", zkhTrzmEWKTQ.XBKDIsIRqp + strDUI84 + "': " + e10.getMessage());
                    }
                    Function4<? super String, ? super String, ? super String, ? super String, Unit> function5 = droppedActionSink;
                    if (function5 != null) {
                        function5.invoke("parse_exception", strDUI84, e10.getMessage(), StringsKt.take(jsonObject.toString(), 200));
                    }
                }
            }
        }
        return null;
    }
}
