package com.paytm.sprint.sdk.sdui.engine;

import com.appsflyer.AdRevenueScheme;
import com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Yul.fsCaRAQgJwKsm;
import com.paytm.sprint.sdk.analytics.AnalyticsConfig;
import com.paytm.sprint.sdk.analytics.EventConfig;
import com.paytm.sprint.sdk.color.SprintColorDelegateKt;
import com.paytm.sprint.sdk.debug.BindingTraceBuffer;
import com.paytm.sprint.sdk.debug.SprintLogger;
import com.paytm.sprint.sdk.debug.WarningsSnapshotBuilder;
import com.paytm.sprint.sdk.platform.PlatformAssetKey_androidKt;
import com.paytm.sprint.sdk.sdui.theme.FontDefaults;
import com.paytm.sprint.sdk.template.BundleConfig;
import com.paytm.sprint.sdk.template.BundleSource;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.concurrent.internal.IXFl.pdEt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlin.text.UStringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.utils.ItemViewHolderFactory;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.viewholder.JourneyWidgetV2;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0080\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020(2\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020+2\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b,\u0010-J\u001b\u0010/\u001a\u0004\u0018\u00010\u00042\b\u0010.\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b/\u00100J\u001b\u00101\u001a\u0004\u0018\u00010\u00042\b\u0010.\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b1\u00100J\u0017\u00103\u001a\u0002022\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u0002052\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u0002082\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b9\u0010:J\u0019\u0010<\u001a\u0004\u0018\u00010;2\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b<\u0010=J%\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0?2\b\u0010>\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020B2\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\bC\u0010DJ\u001b\u0010F\u001a\u0004\u0018\u00010E2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020H2\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\bI\u0010JJ\u001b\u0010L\u001a\u0004\u0018\u00010K2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\bL\u0010MJ%\u0010O\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020N0?2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\bO\u0010AJ\u0017\u0010Q\u001a\u00020P2\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\bQ\u0010RJ\u0017\u0010T\u001a\u00020S2\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\bT\u0010UJ\u0017\u0010W\u001a\u00020V2\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\bW\u0010XJ\u0017\u0010Z\u001a\u00020Y2\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\bZ\u0010[J\u0017\u0010]\u001a\u00020\\2\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b]\u0010^J\u0019\u0010`\u001a\u0004\u0018\u00010_2\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b`\u0010aJ\u0017\u0010c\u001a\u00020b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\bc\u0010dJ\u0017\u0010f\u001a\u00020e2\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\bf\u0010gJ\u0017\u0010i\u001a\u00020h2\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\bi\u0010jJ\u0017\u0010l\u001a\u00020k2\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\bl\u0010mJ\u0017\u0010o\u001a\u00020n2\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\bo\u0010pJ\u0017\u0010r\u001a\u00020q2\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\br\u0010sJ\u0017\u0010u\u001a\u00020t2\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\bu\u0010vJ\u0019\u0010x\u001a\u0004\u0018\u00010w2\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\bx\u0010yJ\u0019\u0010{\u001a\u0004\u0018\u00010z2\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b{\u0010|J \u0010\u007f\u001a\u00020~2\u0006\u0010}\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001J!\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\f0$2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0005\b\u0081\u0001\u0010'J#\u0010\u0082\u0001\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010$2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0005\b\u0082\u0001\u0010'J\u001f\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0083\u00012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u001f\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0086\u00012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u001b\u0010\u008a\u0001\u001a\u00030\u0089\u00012\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u001f\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008c\u00012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u001f\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008f\u00012\b\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u001d\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0092\u00012\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u001f\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u0095\u00012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J\u001d\u0010\u0099\u0001\u001a\u00020B2\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J'\u0010\u009b\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010?2\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0005\b\u009b\u0001\u0010AJ(\u0010\u009d\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010?2\u0007\u0010\u009c\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\b\u009d\u0001\u0010AJ'\u0010¡\u0001\u001a\u0005\u0018\u00010 \u00012\u0007\u0010\u009e\u0001\u001a\u00020\u00062\u0007\u0010\u009f\u0001\u001a\u00020\u0004H\u0002¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\u001f\u0010¤\u0001\u001a\u0005\u0018\u00010£\u00012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0006\b¤\u0001\u0010¥\u0001J\u001f\u0010§\u0001\u001a\u0005\u0018\u00010¦\u00012\b\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0006\b§\u0001\u0010¨\u0001J\u001f\u0010ª\u0001\u001a\u0005\u0018\u00010©\u00012\b\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0006\bª\u0001\u0010«\u0001J-\u0010®\u0001\u001a\u0013\u0012\u0006\u0012\u0004\u0018\u00010N\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00ad\u00012\b\u0010¬\u0001\u001a\u00030 \u0001H\u0002¢\u0006\u0006\b®\u0001\u0010¯\u0001J\u001f\u0010±\u0001\u001a\u0005\u0018\u00010°\u00012\b\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0006\b±\u0001\u0010²\u0001J\u001f\u0010´\u0001\u001a\u0005\u0018\u00010³\u00012\b\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0006\b´\u0001\u0010µ\u0001J\u001f\u0010·\u0001\u001a\u0005\u0018\u00010¶\u00012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0006\b·\u0001\u0010¸\u0001J\u001f\u0010º\u0001\u001a\u0005\u0018\u00010¹\u00012\b\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0006\bº\u0001\u0010»\u0001J\u001f\u0010½\u0001\u001a\u0005\u0018\u00010¼\u00012\b\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0006\b½\u0001\u0010¾\u0001J\u001f\u0010À\u0001\u001a\u0005\u0018\u00010¿\u00012\b\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0006\bÀ\u0001\u0010Á\u0001J\u001f\u0010Ã\u0001\u001a\u0005\u0018\u00010Â\u00012\b\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0006\bÃ\u0001\u0010Ä\u0001J\u001b\u0010Æ\u0001\u001a\u00030Å\u00012\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0006\bÆ\u0001\u0010Ç\u0001J\u001b\u0010É\u0001\u001a\u0004\u0018\u00010\f2\u0007\u0010È\u0001\u001a\u00020\u0004¢\u0006\u0006\bÉ\u0001\u0010Ê\u0001J%\u0010Ë\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020N0?2\u0007\u0010È\u0001\u001a\u00020\u0004¢\u0006\u0006\bË\u0001\u0010Ì\u0001J\u001b\u0010Í\u0001\u001a\u0004\u0018\u00010N2\u0007\u0010È\u0001\u001a\u00020\u0004¢\u0006\u0006\bÍ\u0001\u0010Î\u0001J\u001b\u0010Ï\u0001\u001a\u0004\u0018\u00010\u00042\u0007\u0010È\u0001\u001a\u00020\u0004¢\u0006\u0006\bÏ\u0001\u0010Ð\u0001J&\u0010Ò\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0004\u0012\u0005\u0012\u00030Ñ\u00010?2\u0007\u0010È\u0001\u001a\u00020\u0004¢\u0006\u0006\bÒ\u0001\u0010Ì\u0001J%\u0010Ó\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040?2\u0007\u0010È\u0001\u001a\u00020\u0004¢\u0006\u0006\bÓ\u0001\u0010Ì\u0001J\u0019\u0010Ô\u0001\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0005\bÔ\u0001\u0010\u000eJ#\u0010Ø\u0001\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0007\u0010Õ\u0001\u001a\u00020\u0004H\u0000¢\u0006\u0006\bÖ\u0001\u0010×\u0001J\u001d\u0010Ú\u0001\u001a\u0004\u0018\u00010\u00042\b\u0010#\u001a\u0004\u0018\u00010\"H\u0000¢\u0006\u0005\bÙ\u0001\u00100R\u0018\u0010Ü\u0001\u001a\u00030Û\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÜ\u0001\u0010Ý\u0001R\u0017\u0010Þ\u0001\u001a\u00020\u00048\u0000X\u0080T¢\u0006\b\n\u0006\bÞ\u0001\u0010ß\u0001R\u0017\u0010à\u0001\u001a\u00020\u00048\u0002X\u0082T¢\u0006\b\n\u0006\bà\u0001\u0010ß\u0001R\u001e\u0010â\u0001\u001a\t\u0012\u0004\u0012\u00020\u00040á\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bâ\u0001\u0010ã\u0001¨\u0006ä\u0001"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LayoutParser;", "", "<init>", "()V", "", "name", "Lkotlinx/serialization/json/JsonObject;", "entry", "Lcom/paytm/sprint/sdk/template/BundleSource;", "parseInlineBundleSource", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/template/BundleSource;", "jsonObject", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "parseLegacyComponent", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "obj", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Column;", "parseColumn", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Column;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Row;", "parseRow", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Row;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Box;", "parseBox", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Box;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Text;", "parseText", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Text;", "Lcom/paytm/sprint/sdk/sdui/engine/FontConfig;", "parseFontConfig", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/engine/FontConfig;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$RichText;", "parseRichText", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$RichText;", "Lkotlinx/serialization/json/JsonElement;", "element", "", "Lcom/paytm/sprint/sdk/sdui/engine/RichTextSpan;", "parseRichTextSpans", "(Lkotlinx/serialization/json/JsonElement;)Ljava/util/List;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Button;", "parseButton", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Button;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Card;", "parseCard", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Card;", "el", "parsePlatformAssetName", "(Lkotlinx/serialization/json/JsonElement;)Ljava/lang/String;", "parsePlatformString", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Image;", "parseImage", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Image;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Rive;", "parseRive", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Rive;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Spacer;", "parseSpacer", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Spacer;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$RefNode;", "parseRefNode", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$RefNode;", "templatesObj", "", "parseItemTemplatesMap", "(Lkotlinx/serialization/json/JsonObject;)Ljava/util/Map;", "", "parseListGridUseLazy", "(Lkotlinx/serialization/json/JsonObject;)Z", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyListScrollIndicator;", "parseLazyListScrollIndicator", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyListScrollIndicator;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyList;", "parseLazyList", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyList;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$PaginationConfig;", "parsePagination", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$PaginationConfig;", "", "parseIntMap", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyGrid;", "parseLazyGrid", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyGrid;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Divider;", "parseDivider", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Divider;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Icon;", "parseIcon", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Icon;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$TextField;", "parseTextField", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$TextField;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$SearchBar;", "parseSearchBar", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$SearchBar;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$SearchBarPlaceholder;", "parseSearchBarPlaceholderObject", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$SearchBarPlaceholder;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Checkbox;", "parseCheckbox", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Checkbox;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Switch;", "parseSwitch", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Switch;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LinearProgress;", "parseLinearProgress", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LinearProgress;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$CircularProgress;", "parseCircularProgress", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$CircularProgress;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Dialog;", "parseDialog", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Dialog;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$BottomSheet;", "parseBottomSheet", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$BottomSheet;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Tabs;", "parseTabs", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Tabs;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$CollapsingLayout;", "parseCollapsingLayout", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$CollapsingLayout;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$TopBar;", "parseTopBar", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$TopBar;", "type", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Custom;", "parseCustom", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Custom;", "parseChildren", "parseActions", "Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "parseVisibility", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "parseAnimation", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;", "parseTransitionsField", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;", "Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "parseAnalytics", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "parseNudgeConfig", "(Lkotlinx/serialization/json/JsonElement;)Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgeSpec;", "parseSimpleNudgeSpec", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgeSpec;", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "parseDataProvider", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "s", "mayBindToken", "(Ljava/lang/String;)Z", "parseBindings", "baseObj", "parseModifierBindings", "root", "key", "Lkotlinx/serialization/json/JsonPrimitive;", "resolveDottedPrimitive", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Lkotlinx/serialization/json/JsonPrimitive;", "Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "parseModifier", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "Lcom/paytm/sprint/sdk/sdui/engine/ParentContextValues;", "parseParentContext", "(Lkotlinx/serialization/json/JsonElement;)Lcom/paytm/sprint/sdk/sdui/engine/ParentContextValues;", "Lcom/paytm/sprint/sdk/sdui/engine/ContentPaddingValues;", "parseContentPadding", "(Lkotlinx/serialization/json/JsonElement;)Lcom/paytm/sprint/sdk/sdui/engine/ContentPaddingValues;", "prim", "Lkotlin/Pair;", "contentPaddingScalar", "(Lkotlinx/serialization/json/JsonPrimitive;)Lkotlin/Pair;", "Lcom/paytm/sprint/sdk/sdui/engine/PaddingValues;", "parsePadding", "(Lkotlinx/serialization/json/JsonElement;)Lcom/paytm/sprint/sdk/sdui/engine/PaddingValues;", "Lcom/paytm/sprint/sdk/sdui/engine/BorderValues;", "parseBorder", "(Lkotlinx/serialization/json/JsonElement;)Lcom/paytm/sprint/sdk/sdui/engine/BorderValues;", "Lcom/paytm/sprint/sdk/sdui/engine/ShadowValues;", "parseShadow", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/engine/ShadowValues;", "Lcom/paytm/sprint/sdk/sdui/engine/GradientValues;", "parseGradient", "(Lkotlinx/serialization/json/JsonElement;)Lcom/paytm/sprint/sdk/sdui/engine/GradientValues;", "Lcom/paytm/sprint/sdk/sdui/engine/MaterialStyle;", "parseMaterialStyle", "(Lkotlinx/serialization/json/JsonElement;)Lcom/paytm/sprint/sdk/sdui/engine/MaterialStyle;", "Lcom/paytm/sprint/sdk/sdui/engine/PressFeedbackValues;", "parsePressFeedback", "(Lkotlinx/serialization/json/JsonElement;)Lcom/paytm/sprint/sdk/sdui/engine/PressFeedbackValues;", "Lcom/paytm/sprint/sdk/sdui/engine/AndroidPressFeedbackValues;", "parseAndroidPressFeedback", "(Lkotlinx/serialization/json/JsonElement;)Lcom/paytm/sprint/sdk/sdui/engine/AndroidPressFeedbackValues;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Lottie;", "parseLottie", "(Lkotlinx/serialization/json/JsonObject;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Lottie;", "jsonString", "createLayoutComponent", "(Ljava/lang/String;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "parseBundleVersions", "(Ljava/lang/String;)Ljava/util/Map;", "parseMinSprintSdkVersion", "(Ljava/lang/String;)Ljava/lang/Integer;", "parseScreenChrome", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/paytm/sprint/sdk/template/BundleConfig;", "parseLayoutBundles", "parseInitialState", "parseComponent", "path", "normalizeReservedKeys$sprint_sdk_release", "(Lkotlinx/serialization/json/JsonElement;Ljava/lang/String;)Lkotlinx/serialization/json/JsonElement;", "normalizeReservedKeys", "parseColorValue$sprint_sdk_release", "parseColorValue", "LDb/AAnYcst;", "json", "LDb/AAnYcst;", "OCCURRENCE_KEY", "Ljava/lang/String;", "FROM_CALLER_KEY", "", "MODIFIER_BIND_KEYS", "Ljava/util/Set;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LayoutParser {
    private static final String FROM_CALLER_KEY = "$fromCaller";
    public static final String OCCURRENCE_KEY = "$occurrence";
    public static final LayoutParser INSTANCE = new LayoutParser();
    private static final Db.AAnYcst json = Db.Jg4Z0Io9.aXYSYCVY(null, new Function1() { // from class: com.paytm.sprint.sdk.sdui.engine.UpCEL
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return LayoutParser.json$lambda$0((Db.N1vNRFSd) obj);
        }
    }, 1, null);
    private static final Set<String> MODIFIER_BIND_KEYS = SetsKt.setOf((Object[]) new String[]{"fillMaxWidth", "fillMaxHeight", "fillMaxSize", "widthPercent", "heightPercent", "size", "weight", "cornerRadius", "cornerRadiusTopStart", "cornerRadiusTopEnd", "cornerRadiusBottomStart", "cornerRadiusBottomEnd", "aspectRatio", "wrapContentWidth", "wrapContentHeight", "wrapContentSize", "align", "matchParentSize", "zIndex", "clipToBounds", "pressFeedback.type", "pressFeedback.android.radius", "padding.all", "padding.start", "padding.top", "padding.end", "padding.bottom", "padding.horizontal", "padding.vertical", "margin.all", "margin.start", "margin.top", "margin.end", "margin.bottom", "margin.horizontal", "margin.vertical", "border.width", "border.radius", "shadow.elevation", "gradient.angle"});
    public static final int $stable = 8;

    private LayoutParser() {
    }

    private final Pair<Integer, String> contentPaddingScalar(JsonPrimitive prim) {
        if (!prim.qLLw0g()) {
            Integer numUTIfLNK0 = Db.JQAVH.uTIfLNK0(prim);
            if (numUTIfLNK0 == null) {
                Double dRjljd6i = Db.JQAVH.rjljd6i(prim);
                numUTIfLNK0 = dRjljd6i != null ? Integer.valueOf((int) dRjljd6i.doubleValue()) : null;
            }
            return TuplesKt.to(numUTIfLNK0, null);
        }
        String strDUI84 = prim.dUI84();
        if (mayBindToken(strDUI84)) {
            return TuplesKt.to(null, strDUI84);
        }
        Integer intOrNull = StringsKt.toIntOrNull(strDUI84);
        if (intOrNull == null) {
            Double doubleOrNull = StringsKt.toDoubleOrNull(strDUI84);
            intOrNull = doubleOrNull != null ? Integer.valueOf((int) doubleOrNull.doubleValue()) : null;
        }
        return TuplesKt.to(intOrNull, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(Db.N1vNRFSd Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.osx7Pl0E(true);
        Json.dUI84(true);
        return Unit.INSTANCE;
    }

    private final boolean mayBindToken(String s10) {
        return (s10 == null || s10.length() == 0 || (!StringsKt.contains$default((CharSequence) s10, '{', false, 2, (Object) null) && !StringsKt.startsWith$default(s10, "$", false, 2, (Object) null))) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<JsonElement> parseActions(JsonElement element) {
        if (element == 0 || !(element instanceof JsonArray)) {
            return null;
        }
        return CollectionsKt.toList((Iterable) element);
    }

    /* JADX WARN: Code duplicated, block: B:90:0x01c6  */
    private final AnalyticsConfig parseAnalytics(JsonObject obj) {
        Map mapEmptyMap;
        List listEmptyList;
        String strDUI84;
        Map mapEmptyMap2;
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonObject jsonObjectYxejkub;
        Set<Map.Entry<String, JsonElement>> setEntrySet;
        JsonPrimitive jsonPrimitiveMTWLV5;
        JsonPrimitive jsonPrimitiveMTWLV6;
        JsonPrimitive jsonPrimitiveMTWLV7;
        if (obj == null) {
            return null;
        }
        JsonElement jsonElement = (JsonElement) obj.get("dataPath");
        String strDUI85 = (jsonElement == null || (jsonPrimitiveMTWLV7 = Db.JQAVH.mTWLV(jsonElement)) == null) ? null : jsonPrimitiveMTWLV7.dUI84();
        JsonElement jsonElement2 = (JsonElement) obj.get("events");
        JsonObject jsonObjectYxejkub2 = jsonElement2 != null ? Db.JQAVH.yxejkub(jsonElement2) : null;
        if (jsonObjectYxejkub2 != null) {
            Set<Map.Entry<String, JsonElement>> setEntrySet2 = jsonObjectYxejkub2.entrySet();
            mapEmptyMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setEntrySet2, 10)), 16));
            Iterator<T> it2 = setEntrySet2.iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                String str = (String) entry.getKey();
                JsonObject jsonObjectYxejkub3 = Db.JQAVH.yxejkub((JsonElement) entry.getValue());
                JsonElement jsonElement3 = (JsonElement) jsonObjectYxejkub3.get("eventName");
                String strDUI86 = (jsonElement3 == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement3)) == null) ? null : jsonPrimitiveMTWLV6.dUI84();
                JsonElement jsonElement4 = (JsonElement) jsonObjectYxejkub3.get("condition");
                String strDUI87 = (jsonElement4 == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement4)) == null) ? null : jsonPrimitiveMTWLV5.dUI84();
                JsonElement jsonElement5 = (JsonElement) jsonObjectYxejkub3.get("properties");
                if (jsonElement5 == null || (jsonObjectYxejkub = Db.JQAVH.yxejkub(jsonElement5)) == null || (setEntrySet = jsonObjectYxejkub.entrySet()) == null) {
                    mapEmptyMap2 = MapsKt.emptyMap();
                } else {
                    Set<Map.Entry<String, JsonElement>> set = setEntrySet;
                    mapEmptyMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(set, 10)), 16));
                    Iterator<T> it3 = set.iterator();
                    while (it3.hasNext()) {
                        Map.Entry entry2 = (Map.Entry) it3.next();
                        String str2 = (String) entry2.getKey();
                        String strDUI88 = Db.JQAVH.dUI84(Db.JQAVH.mTWLV((JsonElement) entry2.getValue()));
                        if (strDUI88 == null) {
                            strDUI88 = "";
                        }
                        Pair pair = TuplesKt.to(str2, strDUI88);
                        mapEmptyMap2.put(pair.getFirst(), pair.getSecond());
                    }
                }
                JsonElement jsonElement6 = (JsonElement) jsonObjectYxejkub3.get(SFConstants.THRESHOLD);
                Integer numUTIfLNK0 = (jsonElement6 == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement6)) == null) ? null : Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV4);
                JsonElement jsonElement7 = (JsonElement) jsonObjectYxejkub3.get("debounceMs");
                Long lRtsRj = (jsonElement7 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement7)) == null) ? null : Db.JQAVH.rtsRj(jsonPrimitiveMTWLV3);
                JsonElement jsonElement8 = (JsonElement) jsonObjectYxejkub3.get("once");
                String strDUI89 = (jsonElement8 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement8)) == null) ? null : Db.JQAVH.dUI84(jsonPrimitiveMTWLV2);
                JsonElement jsonElement9 = (JsonElement) jsonObjectYxejkub3.get("customPayloadTag");
                Pair pair2 = TuplesKt.to(str, new EventConfig(strDUI86, strDUI87, mapEmptyMap2, numUTIfLNK0, lRtsRj, strDUI89, (jsonElement9 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement9)) == null) ? null : jsonPrimitiveMTWLV.dUI84()));
                mapEmptyMap.put(pair2.getFirst(), pair2.getSecond());
            }
        } else {
            mapEmptyMap = MapsKt.emptyMap();
        }
        Object obj2 = (JsonElement) obj.get("emitKey");
        if (obj2 == null) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            if (obj2 instanceof JsonArray) {
                listEmptyList = new ArrayList();
                Iterator it4 = ((Iterable) obj2).iterator();
                while (it4.hasNext()) {
                    String strDUI810 = Db.JQAVH.dUI84(Db.JQAVH.mTWLV((JsonElement) it4.next()));
                    if (strDUI810 != null) {
                        listEmptyList.add(strDUI810);
                    }
                }
            } else if (!(obj2 instanceof JsonPrimitive) || (strDUI84 = Db.JQAVH.dUI84((JsonPrimitive) obj2)) == null || (listEmptyList = CollectionsKt.listOf(strDUI84)) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
        }
        return new AnalyticsConfig(strDUI85, mapEmptyMap, listEmptyList);
    }

    private final AndroidPressFeedbackValues parseAndroidPressFeedback(JsonElement element) {
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonPrimitive jsonPrimitiveMTWLV2;
        Boolean boolOsx7Pl0E;
        Integer numUTIfLNK0 = null;
        JsonObject jsonObject = element instanceof JsonObject ? (JsonObject) element : null;
        if (jsonObject == null) {
            return null;
        }
        JsonElement jsonElement = (JsonElement) jsonObject.get("bounded");
        boolean zBooleanValue = (jsonElement == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement)) == null || (boolOsx7Pl0E = Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV2)) == null) ? true : boolOsx7Pl0E.booleanValue();
        JsonElement jsonElement2 = (JsonElement) jsonObject.get("radius");
        if (jsonElement2 != null && (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement2)) != null) {
            numUTIfLNK0 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV);
        }
        return new AndroidPressFeedbackValues(zBooleanValue, numUTIfLNK0);
    }

    private final AnimationConfig parseAnimation(JsonObject obj) {
        String strDUI84;
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonPrimitive jsonPrimitiveMTWLV2;
        Integer numUTIfLNK0;
        JsonPrimitive jsonPrimitiveMTWLV3;
        Integer numUTIfLNK1;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonPrimitive jsonPrimitiveMTWLV5;
        String strDUI85 = null;
        if (obj == null) {
            return null;
        }
        JsonElement jsonElement = (JsonElement) obj.get("enter");
        String strDUI86 = (jsonElement == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement)) == null) ? null : jsonPrimitiveMTWLV5.dUI84();
        JsonElement jsonElement2 = (JsonElement) obj.get("exit");
        if (jsonElement2 != null && (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement2)) != null) {
            strDUI85 = jsonPrimitiveMTWLV4.dUI84();
        }
        String str = strDUI85;
        JsonElement jsonElement3 = (JsonElement) obj.get("duration");
        int iIntValue = (jsonElement3 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement3)) == null || (numUTIfLNK1 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV3)) == null) ? 300 : numUTIfLNK1.intValue();
        JsonElement jsonElement4 = (JsonElement) obj.get("delay");
        int iIntValue2 = (jsonElement4 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement4)) == null || (numUTIfLNK0 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV2)) == null) ? 0 : numUTIfLNK0.intValue();
        JsonElement jsonElement5 = (JsonElement) obj.get("easing");
        if (jsonElement5 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement5)) == null || (strDUI84 = jsonPrimitiveMTWLV.dUI84()) == null) {
            strDUI84 = "easeInOut";
        }
        return new AnimationConfig(strDUI86, str, iIntValue, iIntValue2, strDUI84);
    }

    private final Map<String, String> parseBindings(JsonObject obj) {
        LinkedHashMap linkedHashMap = null;
        for (Map.Entry<String, JsonElement> entry : obj.entrySet()) {
            String key = entry.getKey();
            JsonElement value = entry.getValue();
            JsonPrimitive jsonPrimitive = value instanceof JsonPrimitive ? (JsonPrimitive) value : null;
            if (jsonPrimitive != null && jsonPrimitive.qLLw0g()) {
                String strDUI84 = jsonPrimitive.dUI84();
                if (mayBindToken(strDUI84)) {
                    if (linkedHashMap == null) {
                        linkedHashMap = new LinkedHashMap();
                    }
                    linkedHashMap.put(key, strDUI84);
                }
            }
        }
        return linkedHashMap;
    }

    private final BorderValues parseBorder(JsonElement element) {
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonPrimitive jsonPrimitiveMTWLV2;
        Integer numUTIfLNK0;
        Integer numUTIfLNK1 = null;
        if (element == null || !(element instanceof JsonObject)) {
            return null;
        }
        JsonObject jsonObject = (JsonObject) element;
        JsonElement jsonElement = (JsonElement) jsonObject.get(p497q7.SFMiYa.WIDTH);
        int iIntValue = (jsonElement == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement)) == null || (numUTIfLNK0 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV2)) == null) ? 1 : numUTIfLNK0.intValue();
        String colorValue$sprint_sdk_release = parseColorValue$sprint_sdk_release((JsonElement) jsonObject.get("color"));
        if (colorValue$sprint_sdk_release == null) {
            colorValue$sprint_sdk_release = "#E0E0E0";
        }
        JsonElement jsonElement2 = (JsonElement) jsonObject.get("radius");
        if (jsonElement2 != null && (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement2)) != null) {
            numUTIfLNK1 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV);
        }
        return new BorderValues(iIntValue, colorValue$sprint_sdk_release, numUTIfLNK1);
    }

    private final LayoutComponent.BottomSheet parseBottomSheet(JsonObject obj) {
        JsonPrimitive jsonPrimitiveMTWLV;
        Boolean boolOsx7Pl0E;
        JsonObject jsonObjectYxejkub;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonElement jsonElement = (JsonElement) obj.get("modifier");
        LayoutComponent component = null;
        ComponentModifier modifier = parseModifier(jsonElement != null ? Db.JQAVH.yxejkub(jsonElement) : null);
        List<JsonElement> actions = parseActions((JsonElement) obj.get("actions"));
        JsonElement jsonElement2 = (JsonElement) obj.get("eventActions");
        JsonElement jsonElement3 = (JsonElement) obj.get("visibility");
        VisibilityConfig visibility = parseVisibility(jsonElement3 != null ? Db.JQAVH.yxejkub(jsonElement3) : null);
        JsonElement jsonElement4 = (JsonElement) obj.get("animation");
        AnimationConfig animation = parseAnimation(jsonElement4 != null ? Db.JQAVH.yxejkub(jsonElement4) : null);
        JsonElement jsonElement5 = (JsonElement) obj.get("id");
        String strDUI84 = (jsonElement5 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement5)) == null) ? null : jsonPrimitiveMTWLV2.dUI84();
        JsonElement jsonElement6 = (JsonElement) obj.get("analytics");
        AnalyticsConfig analytics = parseAnalytics(jsonElement6 != null ? Db.JQAVH.yxejkub(jsonElement6) : null);
        JsonElement jsonElement7 = (JsonElement) obj.get("dataProvider");
        DataProviderConfig dataProvider = parseDataProvider(jsonElement7 != null ? Db.JQAVH.yxejkub(jsonElement7) : null);
        NudgeConfig nudgeConfig = parseNudgeConfig((JsonElement) obj.get("nudge"));
        JsonElement jsonElement8 = (JsonElement) obj.get("content");
        if (jsonElement8 != null && (jsonObjectYxejkub = Db.JQAVH.yxejkub(jsonElement8)) != null) {
            component = INSTANCE.parseComponent(jsonObjectYxejkub);
        }
        LayoutComponent layoutComponent = component;
        JsonElement jsonElement9 = (JsonElement) obj.get("skipHalfExpanded");
        return new LayoutComponent.BottomSheet(modifier, actions, jsonElement2, visibility, animation, strDUI84, analytics, dataProvider, nudgeConfig, layoutComponent, (jsonElement9 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement9)) == null || (boolOsx7Pl0E = Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV)) == null) ? true : boolOsx7Pl0E.booleanValue(), parseMaterialStyle((JsonElement) obj.get("materialStyle")), parseBindings(obj));
    }

    private final LayoutComponent.Box parseBox(JsonObject obj) {
        JsonPrimitive jsonPrimitiveMTWLV;
        Boolean boolOsx7Pl0E;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonElement jsonElement = (JsonElement) obj.get("modifier");
        ComponentModifier modifier = parseModifier(jsonElement != null ? Db.JQAVH.yxejkub(jsonElement) : null);
        List<JsonElement> actions = parseActions((JsonElement) obj.get("actions"));
        JsonElement jsonElement2 = (JsonElement) obj.get("eventActions");
        JsonElement jsonElement3 = (JsonElement) obj.get("visibility");
        VisibilityConfig visibility = parseVisibility(jsonElement3 != null ? Db.JQAVH.yxejkub(jsonElement3) : null);
        JsonElement jsonElement4 = (JsonElement) obj.get("animation");
        AnimationConfig animation = parseAnimation(jsonElement4 != null ? Db.JQAVH.yxejkub(jsonElement4) : null);
        JsonElement jsonElement5 = (JsonElement) obj.get("id");
        String strDUI84 = (jsonElement5 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement5)) == null) ? null : jsonPrimitiveMTWLV3.dUI84();
        JsonElement jsonElement6 = (JsonElement) obj.get("analytics");
        AnalyticsConfig analytics = parseAnalytics(jsonElement6 != null ? Db.JQAVH.yxejkub(jsonElement6) : null);
        JsonElement jsonElement7 = (JsonElement) obj.get("dataProvider");
        DataProviderConfig dataProvider = parseDataProvider(jsonElement7 != null ? Db.JQAVH.yxejkub(jsonElement7) : null);
        String strDUI85 = null;
        TransitionList transitionsField = parseTransitionsField(obj);
        NudgeConfig nudgeConfig = parseNudgeConfig((JsonElement) obj.get("nudge"));
        List<LayoutComponent> children = parseChildren((JsonElement) obj.get("children"));
        JsonElement jsonElement8 = (JsonElement) obj.get("contentAlignment");
        if (jsonElement8 != null && (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement8)) != null) {
            strDUI85 = jsonPrimitiveMTWLV2.dUI84();
        }
        JsonElement jsonElement9 = (JsonElement) obj.get("propagateMinConstraints");
        return new LayoutComponent.Box(modifier, actions, jsonElement2, visibility, animation, strDUI84, analytics, dataProvider, transitionsField, nudgeConfig, children, strDUI85, (jsonElement9 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement9)) == null || (boolOsx7Pl0E = Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV)) == null) ? false : boolOsx7Pl0E.booleanValue(), parseBindings(obj));
    }

    private final LayoutComponent.Button parseButton(JsonObject obj) {
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonPrimitive jsonPrimitiveMTWLV5;
        JsonPrimitive jsonPrimitiveMTWLV6;
        JsonPrimitive jsonPrimitiveMTWLV7;
        JsonPrimitive jsonPrimitiveMTWLV8;
        JsonElement jsonElement = (JsonElement) obj.get("modifier");
        ComponentModifier modifier = parseModifier(jsonElement != null ? Db.JQAVH.yxejkub(jsonElement) : null);
        List<JsonElement> actions = parseActions((JsonElement) obj.get("actions"));
        JsonElement jsonElement2 = (JsonElement) obj.get("eventActions");
        JsonElement jsonElement3 = (JsonElement) obj.get("visibility");
        VisibilityConfig visibility = parseVisibility(jsonElement3 != null ? Db.JQAVH.yxejkub(jsonElement3) : null);
        JsonElement jsonElement4 = (JsonElement) obj.get("animation");
        AnimationConfig animation = parseAnimation(jsonElement4 != null ? Db.JQAVH.yxejkub(jsonElement4) : null);
        JsonElement jsonElement5 = (JsonElement) obj.get("id");
        String strDUI84 = (jsonElement5 == null || (jsonPrimitiveMTWLV8 = Db.JQAVH.mTWLV(jsonElement5)) == null) ? null : jsonPrimitiveMTWLV8.dUI84();
        JsonElement jsonElement6 = (JsonElement) obj.get("analytics");
        AnalyticsConfig analytics = parseAnalytics(jsonElement6 != null ? Db.JQAVH.yxejkub(jsonElement6) : null);
        JsonElement jsonElement7 = (JsonElement) obj.get("dataProvider");
        DataProviderConfig dataProvider = parseDataProvider(jsonElement7 != null ? Db.JQAVH.yxejkub(jsonElement7) : null);
        TransitionList transitionsField = parseTransitionsField(obj);
        NudgeConfig nudgeConfig = parseNudgeConfig((JsonElement) obj.get("nudge"));
        String platformString = parsePlatformString((JsonElement) obj.get("content"));
        if (platformString == null) {
            platformString = "";
        }
        JsonElement jsonElement8 = (JsonElement) obj.get("clickId");
        String strDUI85 = (jsonElement8 == null || (jsonPrimitiveMTWLV7 = Db.JQAVH.mTWLV(jsonElement8)) == null) ? null : jsonPrimitiveMTWLV7.dUI84();
        JsonElement jsonElement9 = (JsonElement) obj.get(p497q7.SFMiYa.INSURANCE_VARIENT);
        String strDUI86 = (jsonElement9 == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement9)) == null) ? null : jsonPrimitiveMTWLV6.dUI84();
        JsonElement jsonElement10 = (JsonElement) obj.get(p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON);
        String strDUI87 = (jsonElement10 == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement10)) == null) ? null : jsonPrimitiveMTWLV5.dUI84();
        JsonElement jsonElement11 = (JsonElement) obj.get("leadingIcon");
        String strDUI88 = (jsonElement11 == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement11)) == null) ? null : jsonPrimitiveMTWLV4.dUI84();
        JsonElement jsonElement12 = (JsonElement) obj.get("trailingIcon");
        String strDUI89 = (jsonElement12 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement12)) == null) ? null : jsonPrimitiveMTWLV3.dUI84();
        String colorValue$sprint_sdk_release = parseColorValue$sprint_sdk_release((JsonElement) obj.get("containerColor"));
        String colorValue$sprint_sdk_release2 = parseColorValue$sprint_sdk_release((JsonElement) obj.get("contentColor"));
        String colorValue$sprint_sdk_release3 = parseColorValue$sprint_sdk_release((JsonElement) obj.get("borderColor"));
        JsonElement jsonElement13 = (JsonElement) obj.get("shapeRadius");
        Integer numUTIfLNK0 = (jsonElement13 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement13)) == null) ? null : Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV2);
        JsonElement jsonElement14 = (JsonElement) obj.get("elevation");
        Integer numUTIfLNK1 = (jsonElement14 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement14)) == null) ? null : Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV);
        JsonElement jsonElement15 = (JsonElement) obj.get("font");
        return new LayoutComponent.Button(modifier, actions, jsonElement2, visibility, animation, strDUI84, analytics, dataProvider, transitionsField, nudgeConfig, platformString, strDUI85, strDUI86, strDUI87, strDUI88, strDUI89, colorValue$sprint_sdk_release, colorValue$sprint_sdk_release2, colorValue$sprint_sdk_release3, numUTIfLNK0, numUTIfLNK1, parseFontConfig(jsonElement15 != null ? Db.JQAVH.yxejkub(jsonElement15) : null), parseBindings(obj));
    }

    private final LayoutComponent.Card parseCard(JsonObject obj) {
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonElement jsonElement = (JsonElement) obj.get("modifier");
        ComponentModifier modifier = parseModifier(jsonElement != null ? Db.JQAVH.yxejkub(jsonElement) : null);
        List<JsonElement> actions = parseActions((JsonElement) obj.get("actions"));
        JsonElement jsonElement2 = (JsonElement) obj.get("eventActions");
        JsonElement jsonElement3 = (JsonElement) obj.get("visibility");
        VisibilityConfig visibility = parseVisibility(jsonElement3 != null ? Db.JQAVH.yxejkub(jsonElement3) : null);
        JsonElement jsonElement4 = (JsonElement) obj.get("animation");
        AnimationConfig animation = parseAnimation(jsonElement4 != null ? Db.JQAVH.yxejkub(jsonElement4) : null);
        JsonElement jsonElement5 = (JsonElement) obj.get("id");
        String strDUI84 = (jsonElement5 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement5)) == null) ? null : jsonPrimitiveMTWLV2.dUI84();
        JsonElement jsonElement6 = (JsonElement) obj.get("analytics");
        AnalyticsConfig analytics = parseAnalytics(jsonElement6 != null ? Db.JQAVH.yxejkub(jsonElement6) : null);
        JsonElement jsonElement7 = (JsonElement) obj.get("dataProvider");
        DataProviderConfig dataProvider = parseDataProvider(jsonElement7 != null ? Db.JQAVH.yxejkub(jsonElement7) : null);
        Integer numUTIfLNK0 = null;
        TransitionList transitionsField = parseTransitionsField(obj);
        NudgeConfig nudgeConfig = parseNudgeConfig((JsonElement) obj.get("nudge"));
        List<LayoutComponent> children = parseChildren((JsonElement) obj.get("children"));
        JsonElement jsonElement8 = (JsonElement) obj.get("elevation");
        if (jsonElement8 != null && (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement8)) != null) {
            numUTIfLNK0 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV);
        }
        return new LayoutComponent.Card(modifier, actions, jsonElement2, visibility, animation, strDUI84, analytics, dataProvider, transitionsField, nudgeConfig, children, numUTIfLNK0, parseBindings(obj));
    }

    private final LayoutComponent.Checkbox parseCheckbox(JsonObject obj) {
        String str;
        String str2;
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonElement jsonElement = (JsonElement) obj.get("modifier");
        ComponentModifier modifier = parseModifier(jsonElement != null ? Db.JQAVH.yxejkub(jsonElement) : null);
        List<JsonElement> actions = parseActions((JsonElement) obj.get("actions"));
        JsonElement jsonElement2 = (JsonElement) obj.get("eventActions");
        JsonElement jsonElement3 = (JsonElement) obj.get("visibility");
        VisibilityConfig visibility = parseVisibility(jsonElement3 != null ? Db.JQAVH.yxejkub(jsonElement3) : null);
        JsonElement jsonElement4 = (JsonElement) obj.get("animation");
        AnimationConfig animation = parseAnimation(jsonElement4 != null ? Db.JQAVH.yxejkub(jsonElement4) : null);
        JsonElement jsonElement5 = (JsonElement) obj.get("id");
        String strDUI84 = (jsonElement5 == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement5)) == null) ? null : jsonPrimitiveMTWLV4.dUI84();
        JsonElement jsonElement6 = (JsonElement) obj.get("analytics");
        AnalyticsConfig analytics = parseAnalytics(jsonElement6 != null ? Db.JQAVH.yxejkub(jsonElement6) : null);
        JsonElement jsonElement7 = (JsonElement) obj.get("dataProvider");
        DataProviderConfig dataProvider = parseDataProvider(jsonElement7 != null ? Db.JQAVH.yxejkub(jsonElement7) : null);
        NudgeConfig nudgeConfig = parseNudgeConfig((JsonElement) obj.get("nudge"));
        String platformString = parsePlatformString((JsonElement) obj.get("label"));
        JsonElement jsonElement8 = (JsonElement) obj.get("checked");
        String strDUI85 = (jsonElement8 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement8)) == null) ? null : jsonPrimitiveMTWLV3.dUI84();
        JsonElement jsonElement9 = (JsonElement) obj.get("stateKey");
        String strDUI86 = (jsonElement9 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement9)) == null) ? null : jsonPrimitiveMTWLV2.dUI84();
        JsonElement jsonElement10 = (JsonElement) obj.get(p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON);
        if (jsonElement10 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement10)) == null) {
            str = strDUI85;
            str2 = null;
        } else {
            String strDUI87 = jsonPrimitiveMTWLV.dUI84();
            String str3 = strDUI85;
            str2 = strDUI87;
            str = str3;
        }
        return new LayoutComponent.Checkbox(modifier, actions, jsonElement2, visibility, animation, strDUI84, analytics, dataProvider, nudgeConfig, platformString, str, strDUI86, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<LayoutComponent> parseChildren(JsonElement element) {
        if (element == 0 || !(element instanceof JsonArray)) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (JsonElement jsonElement : (Iterable) element) {
            LayoutComponent component = jsonElement instanceof JsonObject ? INSTANCE.parseComponent((JsonObject) jsonElement) : null;
            if (component != null) {
                arrayList.add(component);
            }
        }
        return arrayList;
    }

    private final LayoutComponent.CircularProgress parseCircularProgress(JsonObject obj) {
        JsonPrimitive jsonPrimitiveMTWLV;
        String strDUI84;
        JsonPrimitive jsonPrimitiveMTWLV2;
        String strDUI85;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonPrimitive jsonPrimitiveMTWLV5;
        JsonPrimitive jsonPrimitiveMTWLV6;
        JsonElement jsonElement = (JsonElement) obj.get("modifier");
        ComponentModifier modifier = parseModifier(jsonElement != null ? Db.JQAVH.yxejkub(jsonElement) : null);
        List<JsonElement> actions = parseActions((JsonElement) obj.get("actions"));
        JsonElement jsonElement2 = (JsonElement) obj.get("eventActions");
        JsonElement jsonElement3 = (JsonElement) obj.get("visibility");
        VisibilityConfig visibility = parseVisibility(jsonElement3 != null ? Db.JQAVH.yxejkub(jsonElement3) : null);
        JsonElement jsonElement4 = (JsonElement) obj.get("animation");
        AnimationConfig animation = parseAnimation(jsonElement4 != null ? Db.JQAVH.yxejkub(jsonElement4) : null);
        JsonElement jsonElement5 = (JsonElement) obj.get("id");
        String strDUI86 = (jsonElement5 == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement5)) == null) ? null : jsonPrimitiveMTWLV6.dUI84();
        JsonElement jsonElement6 = (JsonElement) obj.get("analytics");
        AnalyticsConfig analytics = parseAnalytics(jsonElement6 != null ? Db.JQAVH.yxejkub(jsonElement6) : null);
        JsonElement jsonElement7 = (JsonElement) obj.get("dataProvider");
        DataProviderConfig dataProvider = parseDataProvider(jsonElement7 != null ? Db.JQAVH.yxejkub(jsonElement7) : null);
        NudgeConfig nudgeConfig = parseNudgeConfig((JsonElement) obj.get("nudge"));
        JsonElement jsonElement8 = (JsonElement) obj.get("progress");
        String strDUI87 = (jsonElement8 == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement8)) == null) ? null : jsonPrimitiveMTWLV5.dUI84();
        JsonElement jsonElement9 = (JsonElement) obj.get("color");
        String strDUI88 = (jsonElement9 == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement9)) == null) ? null : jsonPrimitiveMTWLV4.dUI84();
        JsonElement jsonElement10 = (JsonElement) obj.get("trackColor");
        String strDUI89 = (jsonElement10 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement10)) == null) ? null : jsonPrimitiveMTWLV3.dUI84();
        JsonElement jsonElement11 = (JsonElement) obj.get("strokeWidth");
        Integer intOrNull = (jsonElement11 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement11)) == null || (strDUI85 = jsonPrimitiveMTWLV2.dUI84()) == null) ? null : StringsKt.toIntOrNull(strDUI85);
        JsonElement jsonElement12 = (JsonElement) obj.get("animateMs");
        return new LayoutComponent.CircularProgress(modifier, actions, jsonElement2, visibility, animation, strDUI86, analytics, dataProvider, nudgeConfig, strDUI87, strDUI88, strDUI89, intOrNull, (jsonElement12 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement12)) == null || (strDUI84 = jsonPrimitiveMTWLV.dUI84()) == null) ? null : StringsKt.toIntOrNull(strDUI84), parseBindings(obj));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:165:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:209:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:212:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:240:0x0433  */
    /* JADX WARN: Code duplicated, block: B:243:0x0439  */
    /* JADX WARN: Code duplicated, block: B:245:0x0443  */
    /* JADX WARN: Code duplicated, block: B:246:0x0470  */
    /* JADX WARN: Code duplicated, block: B:247:0x0474  */
    /* JADX WARN: Code duplicated, block: B:249:0x0496  */
    /* JADX WARN: Code duplicated, block: B:263:0x0302 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:0x0499 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0115  */
    /* JADX WARN: Code duplicated, block: B:61:0x0118  */
    /* JADX WARN: Code duplicated, block: B:63:0x0122  */
    /* JADX WARN: Failed to find 'out' block for switch in B:47:0x00f0. Please report as an issue. */
    /* JADX WARN: Instruction removed from duplicated block: B:245:0x0443, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x0122, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    private final LayoutComponent.CollapsingLayout parseCollapsingLayout(JsonObject obj) {
        JsonObject jsonObjectYxejkub;
        LayoutParser layoutParser;
        LayoutComponent component;
        JsonObject jsonObjectYxejkub2;
        LayoutComponent component2;
        Pair pair;
        String str;
        float fDoubleValue;
        JsonPrimitive jsonPrimitiveMTWLV;
        Double dRjljd6i;
        String strDUI84;
        ComponentModifier componentModifier;
        JsonObject jsonObject;
        Map mapEmptyMap;
        Map map;
        List<JsonElement> list;
        JsonElement jsonElement;
        Map mapEmptyMap2;
        Set<Map.Entry<String, JsonElement>> setEntrySet;
        Map map2;
        Float fValueOf;
        JsonElement jsonElement2;
        Float fValueOf2;
        List<JsonElement> list2;
        float fFloatValue;
        JsonElement jsonElement3;
        float fFloatValue2;
        Object obj2;
        SprintLogger sprintLogger;
        SprintLogger.Level level;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonPrimitive jsonPrimitiveMTWLV3;
        Float fValueOf3;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonPrimitive jsonPrimitiveMTWLV5;
        Set<Map.Entry<String, JsonElement>> setEntrySet2;
        ComponentModifier componentModifier2;
        float fFloatValue3;
        Pair pair2;
        JsonPrimitive jsonPrimitiveMTWLV6;
        JsonPrimitive jsonPrimitiveMTWLV7;
        JsonPrimitive jsonPrimitiveMTWLV8;
        Float fQLLw0g;
        JsonObject jsonObjectYxejkub3;
        JsonPrimitive jsonPrimitiveMTWLV9;
        Boolean boolOsx7Pl0E;
        JsonPrimitive jsonPrimitiveMTWLV10;
        JsonPrimitive jsonPrimitiveMTWLV11;
        JsonPrimitive jsonPrimitiveMTWLV12;
        Integer numUTIfLNK0;
        JsonPrimitive jsonPrimitiveMTWLV13;
        Integer numUTIfLNK1;
        JsonElement jsonElement4 = (JsonElement) obj.get("topBar");
        if (jsonElement4 == null || (jsonObjectYxejkub = Db.JQAVH.yxejkub(jsonElement4)) == null || (component = (layoutParser = INSTANCE).parseComponent(jsonObjectYxejkub)) == null) {
            SprintLogger.INSTANCE.w("LayoutParser", "collapsingLayout: missing required 'topBar'");
            return null;
        }
        JsonElement jsonElement5 = (JsonElement) obj.get("content");
        if (jsonElement5 == null || (jsonObjectYxejkub2 = Db.JQAVH.yxejkub(jsonElement5)) == null || (component2 = layoutParser.parseComponent(jsonObjectYxejkub2)) == null) {
            SprintLogger.INSTANCE.w("LayoutParser", "collapsingLayout: missing required 'content'");
            return null;
        }
        JsonElement jsonElement6 = (JsonElement) obj.get("expandedHeight");
        int iIntValue = (jsonElement6 == null || (jsonPrimitiveMTWLV13 = Db.JQAVH.mTWLV(jsonElement6)) == null || (numUTIfLNK1 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV13)) == null) ? 200 : numUTIfLNK1.intValue();
        JsonElement jsonElement7 = (JsonElement) obj.get("collapsedHeight");
        int iIntValue2 = (jsonElement7 == null || (jsonPrimitiveMTWLV12 = Db.JQAVH.mTWLV(jsonElement7)) == null || (numUTIfLNK0 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV12)) == null) ? 56 : numUTIfLNK0.intValue();
        if (iIntValue2 >= iIntValue) {
            SprintLogger sprintLogger2 = SprintLogger.INSTANCE;
            SprintLogger.Level level2 = SprintLogger.Level.WARN;
            if (sprintLogger2.isEnabled(level2)) {
                sprintLogger2.log(level2, "LayoutParser", "collapsingLayout: collapsedHeight (" + iIntValue2 + ") >= expandedHeight (" + iIntValue + "); reverting to defaults 200/56");
            }
            pair = TuplesKt.to(200, 56);
        } else {
            pair = TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
        }
        int iIntValue3 = ((Number) pair.component1()).intValue();
        int iIntValue4 = ((Number) pair.component2()).intValue();
        JsonElement jsonElement8 = (JsonElement) obj.get("scrollBehavior");
        String strDUI85 = (jsonElement8 == null || (jsonPrimitiveMTWLV11 = Db.JQAVH.mTWLV(jsonElement8)) == null) ? null : Db.JQAVH.dUI84(jsonPrimitiveMTWLV11);
        if (strDUI85 != null) {
            switch (strDUI85) {
                case "exitUntilCollapsed":
                case "pinned":
                case "scroll":
                case "enterAlways":
                    str = strDUI85;
                    break;
                default:
                    SprintLogger sprintLogger3 = SprintLogger.INSTANCE;
                    SprintLogger.Level level3 = SprintLogger.Level.WARN;
                    if (sprintLogger3.isEnabled(level3)) {
                        sprintLogger3.log(level3, "LayoutParser", "collapsingLayout: unknown scrollBehavior '" + strDUI85 + "'; falling back to exitUntilCollapsed");
                    }
                    str = "exitUntilCollapsed";
                    break;
            }
        } else {
            str = "exitUntilCollapsed";
        }
        JsonElement jsonElement9 = (JsonElement) obj.get("modifier");
        ComponentModifier modifier = parseModifier(jsonElement9 != null ? Db.JQAVH.yxejkub(jsonElement9) : null);
        List<JsonElement> actions = parseActions((JsonElement) obj.get("actions"));
        JsonElement jsonElement10 = (JsonElement) obj.get("eventActions");
        JsonElement jsonElement11 = (JsonElement) obj.get("visibility");
        VisibilityConfig visibility = parseVisibility(jsonElement11 != null ? Db.JQAVH.yxejkub(jsonElement11) : null);
        JsonElement jsonElement12 = (JsonElement) obj.get("animation");
        AnimationConfig animation = parseAnimation(jsonElement12 != null ? Db.JQAVH.yxejkub(jsonElement12) : null);
        JsonElement jsonElement13 = (JsonElement) obj.get("id");
        String strDUI86 = (jsonElement13 == null || (jsonPrimitiveMTWLV10 = Db.JQAVH.mTWLV(jsonElement13)) == null) ? null : jsonPrimitiveMTWLV10.dUI84();
        JsonElement jsonElement14 = (JsonElement) obj.get("analytics");
        AnalyticsConfig analytics = parseAnalytics(jsonElement14 != null ? Db.JQAVH.yxejkub(jsonElement14) : null);
        JsonElement jsonElement15 = (JsonElement) obj.get("dataProvider");
        DataProviderConfig dataProvider = parseDataProvider(jsonElement15 != null ? Db.JQAVH.yxejkub(jsonElement15) : null);
        NudgeConfig nudgeConfig = parseNudgeConfig((JsonElement) obj.get("nudge"));
        JsonElement jsonElement16 = (JsonElement) obj.get("enableSnap");
        boolean zBooleanValue = (jsonElement16 == null || (jsonPrimitiveMTWLV9 = Db.JQAVH.mTWLV(jsonElement16)) == null || (boolOsx7Pl0E = Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV9)) == null) ? false : boolOsx7Pl0E.booleanValue();
        JsonElement jsonElement17 = (JsonElement) obj.get("pinnedSlot");
        LayoutComponent component3 = (jsonElement17 == null || (jsonObjectYxejkub3 = Db.JQAVH.yxejkub(jsonElement17)) == null) ? null : layoutParser.parseComponent(jsonObjectYxejkub3);
        JsonElement jsonElement18 = (JsonElement) obj.get("parallaxFactor");
        if (jsonElement18 == null || (jsonPrimitiveMTWLV8 = Db.JQAVH.mTWLV(jsonElement18)) == null || (fQLLw0g = Db.JQAVH.qLLw0g(jsonPrimitiveMTWLV8)) == null) {
            JsonElement jsonElement19 = (JsonElement) obj.get("parallaxFactor");
            fDoubleValue = (jsonElement19 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement19)) == null || (dRjljd6i = Db.JQAVH.rjljd6i(jsonPrimitiveMTWLV)) == null) ? 0.5f : (float) dRjljd6i.doubleValue();
        } else {
            fDoubleValue = fQLLw0g.floatValue();
        }
        float f10 = fDoubleValue;
        JsonElement jsonElement20 = (JsonElement) obj.get("fractionBindingKey");
        if (jsonElement20 == null || (jsonPrimitiveMTWLV7 = Db.JQAVH.mTWLV(jsonElement20)) == null || (strDUI84 = Db.JQAVH.dUI84(jsonPrimitiveMTWLV7)) == null) {
            strDUI84 = BindingTraceBuffer.KIND_COLLAPSING;
        }
        String str2 = strDUI84;
        JsonElement jsonElement21 = (JsonElement) obj.get("statusBarScrimColor");
        String strDUI87 = (jsonElement21 == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement21)) == null) ? null : Db.JQAVH.dUI84(jsonPrimitiveMTWLV6);
        Object obj3 = obj.get("factors");
        JsonObject jsonObject2 = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
        if (jsonObject2 == null || (setEntrySet2 = jsonObject2.entrySet()) == null) {
            componentModifier = modifier;
            jsonObject = null;
            mapEmptyMap = null;
        } else {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it2 = setEntrySet2.iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                String str3 = (String) entry.getKey();
                JsonElement jsonElement22 = (JsonElement) entry.getValue();
                JsonPrimitive jsonPrimitive = jsonElement22 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement22 : null;
                if (jsonPrimitive == null) {
                    componentModifier2 = modifier;
                } else {
                    Float fQLLw0g2 = Db.JQAVH.qLLw0g(jsonPrimitive);
                    if (fQLLw0g2 != null) {
                        fFloatValue3 = fQLLw0g2.floatValue();
                        componentModifier2 = modifier;
                    } else {
                        Double dRjljd6i2 = Db.JQAVH.rjljd6i(jsonPrimitive);
                        componentModifier2 = modifier;
                        Float fValueOf4 = dRjljd6i2 != null ? Float.valueOf((float) dRjljd6i2.doubleValue()) : null;
                        if (fValueOf4 != null) {
                            fFloatValue3 = fValueOf4.floatValue();
                        }
                        if (pair2 != null) {
                            arrayList.add(pair2);
                        }
                        modifier = componentModifier2;
                    }
                    pair2 = TuplesKt.to(str3, Float.valueOf(fFloatValue3));
                    if (pair2 != null) {
                        arrayList.add(pair2);
                    }
                    modifier = componentModifier2;
                }
                pair2 = null;
                if (pair2 != null) {
                    arrayList.add(pair2);
                }
                modifier = componentModifier2;
            }
            componentModifier = modifier;
            jsonObject = null;
            mapEmptyMap = MapsKt.toMap(arrayList);
        }
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        Object obj4 = obj.get("rangedFactors");
        JsonObject jsonObject3 = obj4 instanceof JsonObject ? (JsonObject) obj4 : jsonObject;
        if (jsonObject3 == null || (setEntrySet = jsonObject3.entrySet()) == null) {
            map = mapEmptyMap;
            list = actions;
            jsonElement = jsonElement10;
            mapEmptyMap2 = jsonObject;
        } else {
            ArrayList arrayList2 = new ArrayList();
            Iterator it3 = setEntrySet.iterator();
            while (it3.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it3.next();
                String str4 = (String) entry2.getKey();
                JsonElement jsonElement23 = (JsonElement) entry2.getValue();
                JsonObject jsonObject4 = jsonElement23 instanceof JsonObject ? (JsonObject) jsonElement23 : jsonObject;
                if (jsonObject4 == null) {
                    map2 = mapEmptyMap;
                    list2 = actions;
                } else {
                    JsonElement jsonElement24 = (JsonElement) jsonObject4.get("from");
                    if (jsonElement24 == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement24)) == null) {
                        map2 = mapEmptyMap;
                    } else {
                        Float fQLLw0g3 = Db.JQAVH.qLLw0g(jsonPrimitiveMTWLV5);
                        if (fQLLw0g3 == null) {
                            Double dRjljd6i3 = Db.JQAVH.rjljd6i(jsonPrimitiveMTWLV5);
                            map2 = mapEmptyMap;
                            if (dRjljd6i3 != null) {
                                fValueOf = Float.valueOf((float) dRjljd6i3.doubleValue());
                            }
                        } else {
                            map2 = mapEmptyMap;
                            fValueOf = fQLLw0g3;
                        }
                        jsonElement2 = (JsonElement) jsonObject4.get("to");
                        if (jsonElement2 != null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement2)) == null) {
                            fValueOf2 = jsonObject;
                        } else {
                            Float fQLLw0g4 = Db.JQAVH.qLLw0g(jsonPrimitiveMTWLV4);
                            fValueOf2 = fQLLw0g4;
                            if (fQLLw0g4 == null) {
                                Double dRjljd6i4 = Db.JQAVH.rjljd6i(jsonPrimitiveMTWLV4);
                                if (dRjljd6i4 != null) {
                                    fValueOf2 = Float.valueOf((float) dRjljd6i4.doubleValue());
                                } else {
                                    fValueOf2 = jsonObject;
                                }
                            }
                        }
                        if (fValueOf != 0 || fValueOf2 == 0) {
                            list2 = actions;
                        } else {
                            JsonElement jsonElement25 = (JsonElement) jsonObject4.get("startAt");
                            if (jsonElement25 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement25)) == null) {
                                list2 = actions;
                            } else {
                                Float fQLLw0g5 = Db.JQAVH.qLLw0g(jsonPrimitiveMTWLV3);
                                if (fQLLw0g5 == null) {
                                    Double dRjljd6i5 = Db.JQAVH.rjljd6i(jsonPrimitiveMTWLV3);
                                    list2 = actions;
                                    fValueOf3 = dRjljd6i5 != null ? Float.valueOf((float) dRjljd6i5.doubleValue()) : jsonObject;
                                } else {
                                    list2 = actions;
                                    fValueOf3 = fQLLw0g5;
                                }
                                fFloatValue = fValueOf3 != 0 ? fValueOf3.floatValue() : 0.0f;
                                jsonElement3 = (JsonElement) jsonObject4.get("endAt");
                                if (jsonElement3 != null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement3)) == null) {
                                    fFloatValue2 = 1.0f;
                                } else {
                                    Float fQLLw0g6 = Db.JQAVH.qLLw0g(jsonPrimitiveMTWLV2);
                                    Float fValueOf5 = fQLLw0g6;
                                    if (fQLLw0g6 == null) {
                                        Double dRjljd6i6 = Db.JQAVH.rjljd6i(jsonPrimitiveMTWLV2);
                                        fValueOf5 = dRjljd6i6 != null ? Float.valueOf((float) dRjljd6i6.doubleValue()) : jsonObject;
                                    }
                                    if (fValueOf5 != 0) {
                                        fFloatValue2 = fValueOf5.floatValue();
                                    } else {
                                        fFloatValue2 = 1.0f;
                                    }
                                }
                                if (fFloatValue2 <= fFloatValue) {
                                    sprintLogger = SprintLogger.INSTANCE;
                                    level = SprintLogger.Level.WARN;
                                    if (sprintLogger.isEnabled(level)) {
                                        sprintLogger.log(level, "LayoutParser", "collapsingLayout.rangedFactors[" + str4 + "]: endAt (" + fFloatValue2 + ") must be > startAt (" + fFloatValue + "); skipping");
                                    }
                                } else {
                                    it3 = it3;
                                    obj2 = TuplesKt.to(str4, new LayoutComponent.RangedFactor(fValueOf.floatValue(), fValueOf2.floatValue(), RangesKt.coerceIn(fFloatValue, 0.0f, 1.0f), RangesKt.coerceIn(fFloatValue2, 0.0f, 1.0f)));
                                }
                                if (obj2 != null) {
                                    arrayList2.add(obj2);
                                }
                                jsonElement10 = jsonElement10;
                                mapEmptyMap = map2;
                                actions = list2;
                                it3 = it3;
                            }
                            jsonElement3 = (JsonElement) jsonObject4.get("endAt");
                            if (jsonElement3 != null) {
                                fFloatValue2 = 1.0f;
                            } else {
                                fFloatValue2 = 1.0f;
                            }
                            if (fFloatValue2 <= fFloatValue) {
                                sprintLogger = SprintLogger.INSTANCE;
                                level = SprintLogger.Level.WARN;
                                if (sprintLogger.isEnabled(level)) {
                                    sprintLogger.log(level, "LayoutParser", "collapsingLayout.rangedFactors[" + str4 + "]: endAt (" + fFloatValue2 + ") must be > startAt (" + fFloatValue + "); skipping");
                                }
                            } else {
                                it3 = it3;
                                obj2 = TuplesKt.to(str4, new LayoutComponent.RangedFactor(fValueOf.floatValue(), fValueOf2.floatValue(), RangesKt.coerceIn(fFloatValue, 0.0f, 1.0f), RangesKt.coerceIn(fFloatValue2, 0.0f, 1.0f)));
                            }
                            if (obj2 != null) {
                                arrayList2.add(obj2);
                            }
                            jsonElement10 = jsonElement10;
                            mapEmptyMap = map2;
                            actions = list2;
                            it3 = it3;
                        }
                    }
                    fValueOf = jsonObject;
                    jsonElement2 = (JsonElement) jsonObject4.get("to");
                    if (jsonElement2 != null) {
                        fValueOf2 = jsonObject;
                    } else {
                        fValueOf2 = jsonObject;
                    }
                    if (fValueOf != 0) {
                        list2 = actions;
                    } else {
                        list2 = actions;
                    }
                    if (obj2 != null) {
                        arrayList2.add(obj2);
                    }
                    jsonElement10 = jsonElement10;
                    mapEmptyMap = map2;
                    actions = list2;
                    it3 = it3;
                }
                obj2 = jsonObject;
                if (obj2 != null) {
                    arrayList2.add(obj2);
                }
                jsonElement10 = jsonElement10;
                mapEmptyMap = map2;
                actions = list2;
                it3 = it3;
            }
            map = mapEmptyMap;
            list = actions;
            jsonElement = jsonElement10;
            mapEmptyMap2 = MapsKt.toMap(arrayList2);
        }
        if (mapEmptyMap2 == null) {
            mapEmptyMap2 = MapsKt.emptyMap();
        }
        return new LayoutComponent.CollapsingLayout(componentModifier, list, jsonElement, visibility, animation, strDUI86, analytics, dataProvider, nudgeConfig, component, component2, iIntValue3, iIntValue4, str, zBooleanValue, component3, f10, str2, strDUI87, map, mapEmptyMap2, parseBindings(obj));
    }

    private final LayoutComponent.Column parseColumn(JsonObject obj) {
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonPrimitive jsonPrimitiveMTWLV2;
        Boolean boolOsx7Pl0E;
        JsonPrimitive jsonPrimitiveMTWLV3;
        Boolean boolOsx7Pl0E2;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonPrimitive jsonPrimitiveMTWLV5;
        JsonPrimitive jsonPrimitiveMTWLV6;
        JsonPrimitive jsonPrimitiveMTWLV7;
        JsonElement jsonElement = (JsonElement) obj.get("modifier");
        ComponentModifier modifier = parseModifier(jsonElement != null ? Db.JQAVH.yxejkub(jsonElement) : null);
        List<JsonElement> actions = parseActions((JsonElement) obj.get("actions"));
        JsonElement jsonElement2 = (JsonElement) obj.get("eventActions");
        JsonElement jsonElement3 = (JsonElement) obj.get("visibility");
        VisibilityConfig visibility = parseVisibility(jsonElement3 != null ? Db.JQAVH.yxejkub(jsonElement3) : null);
        JsonElement jsonElement4 = (JsonElement) obj.get("animation");
        AnimationConfig animation = parseAnimation(jsonElement4 != null ? Db.JQAVH.yxejkub(jsonElement4) : null);
        JsonElement jsonElement5 = (JsonElement) obj.get("id");
        String strDUI84 = (jsonElement5 == null || (jsonPrimitiveMTWLV7 = Db.JQAVH.mTWLV(jsonElement5)) == null) ? null : jsonPrimitiveMTWLV7.dUI84();
        JsonElement jsonElement6 = (JsonElement) obj.get("analytics");
        AnalyticsConfig analytics = parseAnalytics(jsonElement6 != null ? Db.JQAVH.yxejkub(jsonElement6) : null);
        JsonElement jsonElement7 = (JsonElement) obj.get("dataProvider");
        DataProviderConfig dataProvider = parseDataProvider(jsonElement7 != null ? Db.JQAVH.yxejkub(jsonElement7) : null);
        TransitionList transitionsField = parseTransitionsField(obj);
        NudgeConfig nudgeConfig = parseNudgeConfig((JsonElement) obj.get("nudge"));
        List<LayoutComponent> children = parseChildren((JsonElement) obj.get("children"));
        JsonElement jsonElement8 = (JsonElement) obj.get("verticalArrangement");
        String strDUI85 = (jsonElement8 == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement8)) == null) ? null : jsonPrimitiveMTWLV6.dUI84();
        JsonElement jsonElement9 = (JsonElement) obj.get("horizontalAlignment");
        String strDUI86 = (jsonElement9 == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement9)) == null) ? null : jsonPrimitiveMTWLV5.dUI84();
        JsonElement jsonElement10 = (JsonElement) obj.get("spacing");
        Integer numUTIfLNK0 = (jsonElement10 == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement10)) == null) ? null : Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV4);
        JsonElement jsonElement11 = (JsonElement) obj.get("verticalScroll");
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = (jsonElement11 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement11)) == null || (boolOsx7Pl0E2 = Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV3)) == null) ? false : boolOsx7Pl0E2.booleanValue();
        JsonElement jsonElement12 = (JsonElement) obj.get("showScrollIndicator");
        if (jsonElement12 != null && (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement12)) != null && (boolOsx7Pl0E = Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV2)) != null) {
            zBooleanValue = boolOsx7Pl0E.booleanValue();
        }
        JsonElement jsonElement13 = (JsonElement) obj.get("clearFocusOnScroll");
        return new LayoutComponent.Column(modifier, actions, jsonElement2, visibility, animation, strDUI84, analytics, dataProvider, transitionsField, nudgeConfig, children, strDUI85, strDUI86, numUTIfLNK0, zBooleanValue2, zBooleanValue, (jsonElement13 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement13)) == null) ? null : Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV), parseBindings(obj));
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0113  */
    /* JADX WARN: Code duplicated, block: B:38:0x011d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0126 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:? A[LOOP:0: B:36:0x0117->B:46:?, LOOP_END, SYNTHETIC] */
    private final ContentPaddingValues parseContentPadding(JsonElement element) {
        List listListOf;
        Iterator it2;
        JsonPrimitive jsonPrimitive = element instanceof JsonPrimitive ? (JsonPrimitive) element : null;
        if (jsonPrimitive != null) {
            Pair<Integer, String> pairContentPaddingScalar = INSTANCE.contentPaddingScalar(jsonPrimitive);
            Integer numComponent1 = pairContentPaddingScalar.component1();
            String strComponent2 = pairContentPaddingScalar.component2();
            if (numComponent1 == null && strComponent2 == null) {
                return null;
            }
            return new ContentPaddingValues(numComponent1, numComponent1, numComponent1, numComponent1, strComponent2, strComponent2, strComponent2, strComponent2);
        }
        JsonObject jsonObject = element instanceof JsonObject ? (JsonObject) element : null;
        if (jsonObject == null) {
            return null;
        }
        Pair<Integer, String> contentPadding$edge = parseContentPadding$edge(jsonObject, "all");
        Pair<Integer, String> contentPadding$edge2 = parseContentPadding$edge(jsonObject, "horizontal");
        Pair<Integer, String> contentPadding$edge3 = parseContentPadding$edge(jsonObject, "vertical");
        Pair<Integer, String> contentPadding$resolve = parseContentPadding$resolve(contentPadding$edge, parseContentPadding$edge(jsonObject, "start", SFConstants.LEFT), contentPadding$edge2);
        Integer numComponent2 = contentPadding$resolve.component1();
        String strComponent3 = contentPadding$resolve.component2();
        Pair<Integer, String> contentPadding$resolve2 = parseContentPadding$resolve(contentPadding$edge, parseContentPadding$edge(jsonObject, SFConstants.TOP), contentPadding$edge3);
        Integer numComponent3 = contentPadding$resolve2.component1();
        String strComponent4 = contentPadding$resolve2.component2();
        Pair<Integer, String> contentPadding$resolve3 = parseContentPadding$resolve(contentPadding$edge, parseContentPadding$edge(jsonObject, "end", SFConstants.RIGHT), contentPadding$edge2);
        Integer numComponent4 = contentPadding$resolve3.component1();
        String strComponent5 = contentPadding$resolve3.component2();
        Pair<Integer, String> contentPadding$resolve4 = parseContentPadding$resolve(contentPadding$edge, parseContentPadding$edge(jsonObject, "bottom"), contentPadding$edge3);
        Integer numComponent5 = contentPadding$resolve4.component1();
        String strComponent6 = contentPadding$resolve4.component2();
        List listListOf2 = CollectionsKt.listOf((Object[]) new Integer[]{numComponent2, numComponent3, numComponent4, numComponent5});
        if ((listListOf2 instanceof Collection) && listListOf2.isEmpty()) {
            listListOf = CollectionsKt.listOf((Object[]) new String[]{strComponent3, strComponent4, strComponent5, strComponent6});
            if (listListOf instanceof Collection) {
                it2 = listListOf.iterator();
                while (it2.hasNext()) {
                    if (((String) it2.next()) == null) {
                    }
                }
            } else {
                it2 = listListOf.iterator();
                while (it2.hasNext()) {
                    if (((String) it2.next()) == null) {
                    }
                }
            }
            return null;
        }
        Iterator it3 = listListOf2.iterator();
        while (it3.hasNext()) {
            if (((Integer) it3.next()) == null) {
            }
        }
        listListOf = CollectionsKt.listOf((Object[]) new String[]{strComponent3, strComponent4, strComponent5, strComponent6});
        if ((listListOf instanceof Collection) || !listListOf.isEmpty()) {
            it2 = listListOf.iterator();
            while (it2.hasNext()) {
                if (((String) it2.next()) == null) {
                }
            }
        }
        return null;
        return new ContentPaddingValues(numComponent2, numComponent3, numComponent4, numComponent5, strComponent3, strComponent4, strComponent5, strComponent6);
    }

    private static final Pair<Integer, String> parseContentPadding$edge(JsonObject jsonObject, String... strArr) {
        JsonElement jsonElement;
        int length = strArr.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                jsonElement = null;
                break;
            }
            jsonElement = (JsonElement) jsonObject.get(strArr[i10]);
            if (jsonElement != null) {
                break;
            }
            i10++;
        }
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        return jsonPrimitive == null ? TuplesKt.to(null, null) : INSTANCE.contentPaddingScalar(jsonPrimitive);
    }

    private static final Pair<Integer, String> parseContentPadding$resolve(Pair<Integer, String> pair, Pair<Integer, String> pair2, Pair<Integer, String> pair3) {
        if (pair2.getFirst() == null && pair2.getSecond() == null) {
            return (pair3.getFirst() == null && pair3.getSecond() == null) ? pair : pair3;
        }
        return pair2;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x008a  */
    private final LayoutComponent.Custom parseCustom(String type, JsonObject obj) {
        String lowerCase;
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonPrimitive jsonPrimitiveMTWLV2;
        String strDUI84;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> it2 = obj.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            String str = (String) entry.getKey();
            JsonElement jsonElement = (JsonElement) entry.getValue();
            if (!CollectionsKt.listOf((Object[]) new String[]{"modifier", "actions", "eventActions", "children", "type", "visibility", "animation", "id", "analytics", "dataProvider", "nudge", "scope"}).contains(str)) {
                if (jsonElement instanceof JsonPrimitive) {
                    linkedHashMap.put(str, ((JsonPrimitive) jsonElement).dUI84());
                } else {
                    linkedHashMap.put(str, jsonElement.toString());
                }
            }
        }
        JsonElement jsonElement2 = (JsonElement) obj.get("scope");
        if (jsonElement2 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement2)) == null || (strDUI84 = jsonPrimitiveMTWLV2.dUI84()) == null) {
            lowerCase = DataProviderConfigKt.DATASOURCE_TYPE_GLOBAL;
        } else {
            lowerCase = strDUI84.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase == null) {
                lowerCase = DataProviderConfigKt.DATASOURCE_TYPE_GLOBAL;
            }
        }
        CustomNodeScope customNodeScope = Intrinsics.areEqual(lowerCase, DataProviderConfigKt.DATASOURCE_TYPE_LOCAL) ? CustomNodeScope.Local : CustomNodeScope.Global;
        JsonElement jsonElement3 = (JsonElement) obj.get("modifier");
        ComponentModifier modifier = parseModifier(jsonElement3 != null ? Db.JQAVH.yxejkub(jsonElement3) : null);
        List<JsonElement> actions = parseActions((JsonElement) obj.get("actions"));
        JsonElement jsonElement4 = (JsonElement) obj.get("eventActions");
        JsonElement jsonElement5 = (JsonElement) obj.get("visibility");
        VisibilityConfig visibility = parseVisibility(jsonElement5 != null ? Db.JQAVH.yxejkub(jsonElement5) : null);
        JsonElement jsonElement6 = (JsonElement) obj.get("animation");
        AnimationConfig animation = parseAnimation(jsonElement6 != null ? Db.JQAVH.yxejkub(jsonElement6) : null);
        JsonElement jsonElement7 = (JsonElement) obj.get("id");
        String strDUI85 = (jsonElement7 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement7)) == null) ? null : jsonPrimitiveMTWLV.dUI84();
        JsonElement jsonElement8 = (JsonElement) obj.get("analytics");
        AnalyticsConfig analytics = parseAnalytics(jsonElement8 != null ? Db.JQAVH.yxejkub(jsonElement8) : null);
        JsonElement jsonElement9 = (JsonElement) obj.get("dataProvider");
        return new LayoutComponent.Custom(modifier, actions, jsonElement4, visibility, animation, strDUI85, analytics, parseDataProvider(jsonElement9 != null ? Db.JQAVH.yxejkub(jsonElement9) : null), parseNudgeConfig((JsonElement) obj.get("nudge")), type, linkedHashMap, customNodeScope);
    }

    /* JADX WARN: Code duplicated, block: B:150:0x026b  */
    /* JADX WARN: Code duplicated, block: B:170:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:196:0x0341  */
    /* JADX WARN: Code duplicated, block: B:199:0x034c  */
    /* JADX WARN: Code duplicated, block: B:200:0x034f  */
    /* JADX WARN: Code duplicated, block: B:202:0x0352  */
    /* JADX WARN: Code duplicated, block: B:203:0x0358  */
    /* JADX WARN: Code duplicated, block: B:206:0x0361  */
    /* JADX WARN: Code duplicated, block: B:207:0x0364  */
    /* JADX WARN: Code duplicated, block: B:209:0x0367  */
    /* JADX WARN: Code duplicated, block: B:212:0x0376  */
    /* JADX WARN: Code duplicated, block: B:217:0x0390  */
    /* JADX WARN: Code duplicated, block: B:218:0x0393  */
    /* JADX WARN: Code duplicated, block: B:233:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:239:0x0417  */
    /* JADX WARN: Code duplicated, block: B:343:0x0386 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:345:0x0370 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x00e3  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [kotlinx.serialization.json.JsonObject] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [kotlinx.serialization.json.JsonObject] */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v30, types: [kotlinx.serialization.json.JsonPrimitive] */
    /* JADX WARN: Type inference failed for: r7v40 */
    private final DataProviderConfig parseDataProvider(JsonObject obj) {
        JsonArray jsonArrayUYRSwDm;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitiveMTWLV;
        String strDUI84;
        String strDUI85;
        JsonPrimitive jsonPrimitiveMTWLV2;
        ShimmerConfig shimmerConfig;
        String strDUI86;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonObject jsonObjectYxejkub;
        String strDUI87;
        JsonPrimitive jsonPrimitiveMTWLV5;
        JsonPrimitive jsonPrimitiveMTWLV6;
        JsonPrimitive jsonPrimitiveMTWLV7;
        JsonPrimitive jsonPrimitiveMTWLV8;
        Integer numUTIfLNK0;
        JsonPrimitive jsonPrimitiveMTWLV9;
        JsonPrimitive jsonPrimitiveMTWLV10;
        JsonPrimitive jsonPrimitiveMTWLV11;
        String strDUI88;
        JsonElement jsonElement2;
        JsonPrimitive jsonPrimitiveMTWLV12;
        String strDUI89;
        Object objDUI84;
        JsonPrimitive jsonPrimitiveMTWLV13;
        ApiRequestConfig apiRequestConfig;
        DataProviderFilter dataProviderFilter;
        JsonPrimitive jsonPrimitiveMTWLV14;
        String strDUI810;
        String strDUI811;
        String str;
        JsonPrimitive jsonPrimitiveMTWLV15;
        String strDUI812;
        JsonElement jsonElement3;
        String strDUI813;
        Object obj2;
        JsonPrimitive jsonPrimitive;
        String strDUI814;
        Object obj3;
        JsonArray jsonArray;
        ArrayList arrayList;
        JsonElement jsonElement4;
        Map mapEmptyMap;
        JsonElement jsonElement5;
        Integer numUTIfLNK1;
        JsonPrimitive jsonPrimitiveMTWLV16;
        JsonObject jsonObjectYxejkub2;
        Set<Map.Entry<String, JsonElement>> setEntrySet;
        ArrayList arrayList2;
        Iterator<JsonElement> it2;
        String strDUI815;
        JsonPrimitive jsonPrimitiveMTWLV17;
        DataProviderFilter dataProviderFilter2;
        List listEmptyList;
        String str2;
        JsonPrimitive jsonPrimitiveMTWLV18;
        Map mapEmptyMap2;
        Map mapEmptyMap3;
        JsonPrimitive jsonPrimitiveMTWLV19;
        JsonPrimitive jsonPrimitiveMTWLV20;
        JsonObject jsonObjectYxejkub3;
        Set<Map.Entry<String, JsonElement>> setEntrySet2;
        JsonObject jsonObjectYxejkub4;
        Set<Map.Entry<String, JsonElement>> setEntrySet3;
        JsonPrimitive jsonPrimitiveMTWLV21;
        JsonPrimitive jsonPrimitiveMTWLV22;
        String strDUI816;
        String strDUI817;
        JsonPrimitive jsonPrimitiveMTWLV23;
        JsonPrimitive jsonPrimitiveMTWLV24;
        DataProviderSourceConfig dataProviderSourceConfig = null;
        if (obj == null) {
            return null;
        }
        JsonElement jsonElement6 = (JsonElement) obj.get("sources");
        if (jsonElement6 == null || (jsonArrayUYRSwDm = Db.JQAVH.uYRSwDm(jsonElement6)) == null) {
            return null;
        }
        ArrayList arrayList3 = new ArrayList();
        for (JsonElement jsonElement7 : jsonArrayUYRSwDm) {
            ?? r10 = jsonElement7 instanceof JsonObject ? (JsonObject) jsonElement7 : dataProviderSourceConfig;
            if (r10 != 0) {
                JsonElement jsonElement8 = (JsonElement) r10.get("method");
                if (jsonElement8 == null || (jsonPrimitiveMTWLV11 = Db.JQAVH.mTWLV(jsonElement8)) == null || (strDUI88 = jsonPrimitiveMTWLV11.dUI84()) == null || (jsonElement2 = (JsonElement) r10.get("key")) == null || (jsonPrimitiveMTWLV12 = Db.JQAVH.mTWLV(jsonElement2)) == null || (strDUI89 = jsonPrimitiveMTWLV12.dUI84()) == null) {
                    dataProviderSourceConfig = null;
                } else {
                    JsonElement jsonElement9 = (JsonElement) r10.get(SFConstants.EXTERNAL_DATA_SOURCE_TYPE);
                    if (jsonElement9 == null || (jsonPrimitiveMTWLV24 = Db.JQAVH.mTWLV(jsonElement9)) == null || (objDUI84 = Db.JQAVH.dUI84(jsonPrimitiveMTWLV24)) == null) {
                        JsonElement jsonElement10 = (JsonElement) r10.get("datasourceType");
                        objDUI84 = (jsonElement10 == null || (jsonPrimitiveMTWLV13 = Db.JQAVH.mTWLV(jsonElement10)) == null) ? dataProviderSourceConfig : Db.JQAVH.dUI84(jsonPrimitiveMTWLV13);
                        if (objDUI84 == null) {
                            objDUI84 = DataProviderConfigKt.DATASOURCE_TYPE_GLOBAL;
                        }
                    }
                    ?? r11 = objDUI84;
                    JsonElement jsonElement11 = (JsonElement) r10.get("apiTemplate");
                    Object objDUI85 = (jsonElement11 == null || (jsonPrimitiveMTWLV23 = Db.JQAVH.mTWLV(jsonElement11)) == null) ? dataProviderSourceConfig : Db.JQAVH.dUI84(jsonPrimitiveMTWLV23);
                    JsonElement jsonElement12 = (JsonElement) r10.get("api");
                    Object obj4 = objDUI85;
                    if (objDUI85 == null) {
                        ?? r12 = jsonElement12 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement12 : dataProviderSourceConfig;
                        if (r12 == 0 || (strDUI817 = Db.JQAVH.dUI84(r12)) == null) {
                            obj4 = dataProviderSourceConfig;
                        } else {
                            boolean zContains$default = StringsKt.contains$default((CharSequence) strDUI817, (CharSequence) "{", false, 2, (Object) dataProviderSourceConfig);
                            obj4 = strDUI817;
                            if (!zContains$default) {
                                boolean zStartsWith$default = StringsKt.startsWith$default(strDUI817, "$", false, 2, (Object) dataProviderSourceConfig);
                                obj4 = strDUI817;
                                if (!zStartsWith$default) {
                                    obj4 = dataProviderSourceConfig;
                                }
                            }
                        }
                    }
                    ?? r13 = jsonElement12 instanceof JsonObject ? (JsonObject) jsonElement12 : dataProviderSourceConfig;
                    if (r13 != 0) {
                        JsonElement jsonElement13 = (JsonElement) r13.get("url");
                        String str3 = (jsonElement13 == null || (jsonPrimitiveMTWLV22 = Db.JQAVH.mTWLV(jsonElement13)) == null || (strDUI816 = Db.JQAVH.dUI84(jsonPrimitiveMTWLV22)) == null) ? "" : strDUI816;
                        JsonElement jsonElement14 = (JsonElement) r13.get("httpMethod");
                        if (jsonElement14 == null || (jsonPrimitiveMTWLV21 = Db.JQAVH.mTWLV(jsonElement14)) == null || (strDUI84 = Db.JQAVH.dUI84(jsonPrimitiveMTWLV21)) == null) {
                            JsonElement jsonElement15 = (JsonElement) r13.get("method");
                            String strDUI818 = (jsonElement15 == null || (jsonPrimitiveMTWLV18 = Db.JQAVH.mTWLV(jsonElement15)) == null) ? null : Db.JQAVH.dUI84(jsonPrimitiveMTWLV18);
                            if (strDUI818 == null) {
                                String strDUI819 = "GET";
                                str2 = strDUI819;
                            } else {
                                str2 = strDUI818;
                            }
                        } else {
                            str2 = strDUI819;
                        }
                        JsonElement jsonElement16 = (JsonElement) r13.get("headers");
                        if (jsonElement16 == null || (jsonObjectYxejkub4 = Db.JQAVH.yxejkub(jsonElement16)) == null || (setEntrySet3 = jsonObjectYxejkub4.entrySet()) == null) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            Set<Map.Entry<String, JsonElement>> set = setEntrySet3;
                            mapEmptyMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(set, 10)), 16));
                            Iterator it3 = set.iterator();
                            while (it3.hasNext()) {
                                Map.Entry entry = (Map.Entry) it3.next();
                                String str4 = (String) entry.getKey();
                                String strDUI820 = Db.JQAVH.dUI84(Db.JQAVH.mTWLV((JsonElement) entry.getValue()));
                                if (strDUI820 == null) {
                                    strDUI820 = "";
                                }
                                Pair pair = TuplesKt.to(str4, strDUI820);
                                mapEmptyMap2.put(pair.getFirst(), pair.getSecond());
                            }
                        }
                        Map map = mapEmptyMap2;
                        JsonElement jsonElement17 = (JsonElement) r13.get("queryParams");
                        if (jsonElement17 == null || (jsonObjectYxejkub3 = Db.JQAVH.yxejkub(jsonElement17)) == null || (setEntrySet2 = jsonObjectYxejkub3.entrySet()) == null) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            Set<Map.Entry<String, JsonElement>> set2 = setEntrySet2;
                            mapEmptyMap3 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(set2, 10)), 16));
                            Iterator it4 = set2.iterator();
                            while (it4.hasNext()) {
                                Map.Entry entry2 = (Map.Entry) it4.next();
                                String str5 = (String) entry2.getKey();
                                String strDUI821 = Db.JQAVH.dUI84(Db.JQAVH.mTWLV((JsonElement) entry2.getValue()));
                                if (strDUI821 == null) {
                                    strDUI821 = "";
                                }
                                Pair pair2 = TuplesKt.to(str5, strDUI821);
                                mapEmptyMap3.put(pair2.getFirst(), pair2.getSecond());
                            }
                        }
                        Map map2 = mapEmptyMap3;
                        JsonElement jsonElement18 = (JsonElement) r13.get(ScanNPayPaymentsConstants.BODY);
                        JsonElement jsonElement19 = (JsonElement) r13.get("timeoutMs");
                        Long lRtsRj = (jsonElement19 == null || (jsonPrimitiveMTWLV20 = Db.JQAVH.mTWLV(jsonElement19)) == null) ? null : Db.JQAVH.rtsRj(jsonPrimitiveMTWLV20);
                        JsonElement jsonElement20 = (JsonElement) r13.get("responsePath");
                        apiRequestConfig = new ApiRequestConfig(str3, str2, map, map2, jsonElement18, lRtsRj, (jsonElement20 == null || (jsonPrimitiveMTWLV19 = Db.JQAVH.mTWLV(jsonElement20)) == null) ? null : Db.JQAVH.dUI84(jsonPrimitiveMTWLV19));
                    } else {
                        apiRequestConfig = null;
                    }
                    if (Intrinsics.areEqual((Object) r11, "api") && r13 == 0 && obj4 == null) {
                        dataProviderSourceConfig = null;
                    } else {
                        JsonElement jsonElement21 = (JsonElement) r10.get(Ac.RFQ3AA8.GTM_KEY_PDP_MORE_SELLER_ACTION_TYPE_FILTER_VALUE);
                        JsonElement jsonElement22 = (JsonElement) r10.get("filterTemplate");
                        if (jsonElement21 instanceof JsonObject) {
                            Map.Entry entry3 = (Map.Entry) CollectionsKt.firstOrNull(((JsonObject) jsonElement21).entrySet());
                            if (entry3 != null) {
                                Object value = entry3.getValue();
                                JsonArray jsonArray2 = value instanceof JsonArray ? (JsonArray) value : null;
                                if (jsonArray2 != null) {
                                    listEmptyList = new ArrayList();
                                    Iterator<JsonElement> it5 = jsonArray2.iterator();
                                    while (it5.hasNext()) {
                                        String strDUI822 = Db.JQAVH.dUI84(Db.JQAVH.mTWLV(it5.next()));
                                        if (strDUI822 != null) {
                                            listEmptyList.add(strDUI822);
                                        }
                                    }
                                } else {
                                    listEmptyList = CollectionsKt.emptyList();
                                }
                                if (listEmptyList.isEmpty()) {
                                    dataProviderFilter2 = null;
                                } else {
                                    dataProviderFilter2 = new DataProviderFilter((String) entry3.getKey(), listEmptyList);
                                }
                            } else {
                                dataProviderFilter2 = null;
                            }
                            dataProviderFilter = dataProviderFilter2;
                        } else {
                            if (jsonElement21 != null && (jsonPrimitiveMTWLV15 = Db.JQAVH.mTWLV(jsonElement21)) != null && (strDUI812 = Db.JQAVH.dUI84(jsonPrimitiveMTWLV15)) != null && StringsKt.contains$default((CharSequence) strDUI812, (CharSequence) "{", false, 2, (Object) null)) {
                                strDUI811 = Db.JQAVH.mTWLV(jsonElement21).dUI84();
                            } else if (jsonElement22 == null || (jsonPrimitiveMTWLV14 = Db.JQAVH.mTWLV(jsonElement22)) == null || (strDUI810 = Db.JQAVH.dUI84(jsonPrimitiveMTWLV14)) == null || !StringsKt.contains$default((CharSequence) strDUI810, (CharSequence) "{", false, 2, (Object) null)) {
                                dataProviderFilter = null;
                            } else {
                                strDUI811 = Db.JQAVH.mTWLV(jsonElement22).dUI84();
                            }
                            str = strDUI811;
                            dataProviderFilter = null;
                            jsonElement3 = (JsonElement) r10.get("input");
                            if (jsonElement3 != null || (jsonPrimitiveMTWLV17 = Db.JQAVH.mTWLV(jsonElement3)) == null) {
                                strDUI813 = null;
                            } else {
                                strDUI813 = jsonPrimitiveMTWLV17.dUI84();
                            }
                            obj2 = r10.get("source");
                            if (obj2 instanceof JsonPrimitive) {
                                jsonPrimitive = (JsonPrimitive) obj2;
                            } else {
                                jsonPrimitive = null;
                            }
                            if (jsonPrimitive != null) {
                                strDUI814 = Db.JQAVH.dUI84(jsonPrimitive);
                            } else {
                                strDUI814 = null;
                            }
                            obj3 = r10.get("source");
                            if (obj3 instanceof JsonArray) {
                                jsonArray = (JsonArray) obj3;
                            } else {
                                jsonArray = null;
                            }
                            if (jsonArray != null) {
                                arrayList2 = new ArrayList();
                                it2 = jsonArray.iterator();
                                while (it2.hasNext()) {
                                    strDUI815 = Db.JQAVH.dUI84(Db.JQAVH.mTWLV(it2.next()));
                                    if (strDUI815 != null) {
                                        arrayList2.add(strDUI815);
                                    }
                                }
                                if (arrayList2.isEmpty()) {
                                    arrayList = null;
                                } else {
                                    arrayList = arrayList2;
                                }
                            } else {
                                arrayList = null;
                            }
                            jsonElement4 = (JsonElement) r10.get("args");
                            if (jsonElement4 != null || (jsonObjectYxejkub2 = Db.JQAVH.yxejkub(jsonElement4)) == null || (setEntrySet = jsonObjectYxejkub2.entrySet()) == null) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                Set<Map.Entry<String, JsonElement>> set3 = setEntrySet;
                                mapEmptyMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(set3, 10)), 16));
                                Iterator it6 = set3.iterator();
                                while (it6.hasNext()) {
                                    Map.Entry entry4 = (Map.Entry) it6.next();
                                    String str6 = (String) entry4.getKey();
                                    String strDUI823 = Db.JQAVH.dUI84(Db.JQAVH.mTWLV((JsonElement) entry4.getValue()));
                                    if (strDUI823 == null) {
                                        strDUI823 = "";
                                    }
                                    Pair pair3 = TuplesKt.to(str6, strDUI823);
                                    mapEmptyMap.put(pair3.getFirst(), pair3.getSecond());
                                }
                            }
                            Map map3 = mapEmptyMap;
                            jsonElement5 = (JsonElement) r10.get("position");
                            if (jsonElement5 != null || (jsonPrimitiveMTWLV16 = Db.JQAVH.mTWLV(jsonElement5)) == null) {
                                numUTIfLNK1 = null;
                            } else {
                                numUTIfLNK1 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV16);
                            }
                            dataProviderSourceConfig = new DataProviderSourceConfig(strDUI89, strDUI88, r11, obj4, apiRequestConfig, strDUI813, strDUI814, arrayList, map3, dataProviderFilter, str, numUTIfLNK1);
                        }
                        str = null;
                        jsonElement3 = (JsonElement) r10.get("input");
                        if (jsonElement3 != null) {
                            strDUI813 = null;
                        } else {
                            strDUI813 = null;
                        }
                        obj2 = r10.get("source");
                        if (obj2 instanceof JsonPrimitive) {
                            jsonPrimitive = (JsonPrimitive) obj2;
                        } else {
                            jsonPrimitive = null;
                        }
                        if (jsonPrimitive != null) {
                            strDUI814 = Db.JQAVH.dUI84(jsonPrimitive);
                        } else {
                            strDUI814 = null;
                        }
                        obj3 = r10.get("source");
                        if (obj3 instanceof JsonArray) {
                            jsonArray = (JsonArray) obj3;
                        } else {
                            jsonArray = null;
                        }
                        if (jsonArray != null) {
                            arrayList2 = new ArrayList();
                            it2 = jsonArray.iterator();
                            while (it2.hasNext()) {
                                strDUI815 = Db.JQAVH.dUI84(Db.JQAVH.mTWLV(it2.next()));
                                if (strDUI815 != null) {
                                    arrayList2.add(strDUI815);
                                }
                            }
                            if (arrayList2.isEmpty()) {
                                arrayList = arrayList2;
                            } else {
                                arrayList = null;
                            }
                        } else {
                            arrayList = null;
                        }
                        jsonElement4 = (JsonElement) r10.get("args");
                        if (jsonElement4 != null) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = MapsKt.emptyMap();
                        }
                        Map map4 = mapEmptyMap;
                        jsonElement5 = (JsonElement) r10.get("position");
                        if (jsonElement5 != null) {
                            numUTIfLNK1 = null;
                        } else {
                            numUTIfLNK1 = null;
                        }
                        dataProviderSourceConfig = new DataProviderSourceConfig(strDUI89, strDUI88, r11, obj4, apiRequestConfig, strDUI813, strDUI814, arrayList, map4, dataProviderFilter, str, numUTIfLNK1);
                    }
                }
            }
            if (dataProviderSourceConfig != null) {
                arrayList3.add(dataProviderSourceConfig);
            }
            dataProviderSourceConfig = null;
        }
        if (arrayList3.isEmpty() || (jsonElement = (JsonElement) obj.get("storeAt")) == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement)) == null || (strDUI84 = jsonPrimitiveMTWLV.dUI84()) == null) {
            return null;
        }
        JsonElement jsonElement23 = (JsonElement) obj.get("renderMode");
        if (jsonElement23 == null || (jsonPrimitiveMTWLV10 = Db.JQAVH.mTWLV(jsonElement23)) == null || (strDUI85 = jsonPrimitiveMTWLV10.dUI84()) == null) {
            JsonElement jsonElement24 = (JsonElement) obj.get("renderMode1");
            strDUI85 = (jsonElement24 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement24)) == null) ? DataProviderConfig.RENDER_MODE_DEFERRED : jsonPrimitiveMTWLV2.dUI84();
        }
        String str7 = strDUI85;
        JsonElement jsonElement25 = (JsonElement) obj.get("shimmer");
        if (jsonElement25 == null || (jsonObjectYxejkub = Db.JQAVH.yxejkub(jsonElement25)) == null) {
            shimmerConfig = null;
        } else {
            JsonElement jsonElement26 = (JsonElement) jsonObjectYxejkub.get("type");
            if (jsonElement26 == null || (jsonPrimitiveMTWLV9 = Db.JQAVH.mTWLV(jsonElement26)) == null || (strDUI87 = jsonPrimitiveMTWLV9.dUI84()) == null) {
                strDUI87 = p497q7.SFMiYa.FILTER_TYPE_RECTANGULAR;
            }
            String str8 = strDUI87;
            JsonElement jsonElement27 = (JsonElement) jsonObjectYxejkub.get("lines");
            int iIntValue = (jsonElement27 == null || (jsonPrimitiveMTWLV8 = Db.JQAVH.mTWLV(jsonElement27)) == null || (numUTIfLNK0 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV8)) == null) ? 1 : numUTIfLNK0.intValue();
            JsonElement jsonElement28 = (JsonElement) jsonObjectYxejkub.get("height");
            String strDUI824 = (jsonElement28 == null || (jsonPrimitiveMTWLV7 = Db.JQAVH.mTWLV(jsonElement28)) == null) ? null : jsonPrimitiveMTWLV7.dUI84();
            JsonElement jsonElement29 = (JsonElement) jsonObjectYxejkub.get(p497q7.SFMiYa.WIDTH);
            String strDUI825 = (jsonElement29 == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement29)) == null) ? null : jsonPrimitiveMTWLV6.dUI84();
            JsonElement jsonElement30 = (JsonElement) jsonObjectYxejkub.get("borderRadius");
            String strDUI826 = (jsonElement30 == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement30)) == null) ? null : jsonPrimitiveMTWLV5.dUI84();
            LayoutParser layoutParser = INSTANCE;
            shimmerConfig = new ShimmerConfig(str8, iIntValue, strDUI824, strDUI825, strDUI826, layoutParser.parseColorValue$sprint_sdk_release((JsonElement) jsonObjectYxejkub.get("baseColor")), layoutParser.parseColorValue$sprint_sdk_release((JsonElement) jsonObjectYxejkub.get("highlightColor")));
        }
        JsonElement jsonElement31 = (JsonElement) obj.get("ttl");
        Integer numUTIfLNK2 = (jsonElement31 == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement31)) == null) ? null : Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV4);
        JsonElement jsonElement32 = (JsonElement) obj.get("prefetch");
        if (jsonElement32 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement32)) == null || (strDUI86 = Db.JQAVH.dUI84(jsonPrimitiveMTWLV3)) == null) {
            strDUI86 = SDKConstants.FALSE;
        }
        return new DataProviderConfig(arrayList3, strDUI84, str7, shimmerConfig, numUTIfLNK2, strDUI86);
    }

    private final LayoutComponent.Dialog parseDialog(JsonObject obj) {
        JsonObject jsonObjectYxejkub;
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonElement jsonElement = (JsonElement) obj.get("modifier");
        LayoutComponent component = null;
        ComponentModifier modifier = parseModifier(jsonElement != null ? Db.JQAVH.yxejkub(jsonElement) : null);
        List<JsonElement> actions = parseActions((JsonElement) obj.get("actions"));
        JsonElement jsonElement2 = (JsonElement) obj.get("eventActions");
        JsonElement jsonElement3 = (JsonElement) obj.get("visibility");
        VisibilityConfig visibility = parseVisibility(jsonElement3 != null ? Db.JQAVH.yxejkub(jsonElement3) : null);
        JsonElement jsonElement4 = (JsonElement) obj.get("animation");
        AnimationConfig animation = parseAnimation(jsonElement4 != null ? Db.JQAVH.yxejkub(jsonElement4) : null);
        JsonElement jsonElement5 = (JsonElement) obj.get("id");
        String strDUI84 = (jsonElement5 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement5)) == null) ? null : jsonPrimitiveMTWLV.dUI84();
        JsonElement jsonElement6 = (JsonElement) obj.get("analytics");
        AnalyticsConfig analytics = parseAnalytics(jsonElement6 != null ? Db.JQAVH.yxejkub(jsonElement6) : null);
        JsonElement jsonElement7 = (JsonElement) obj.get("dataProvider");
        DataProviderConfig dataProvider = parseDataProvider(jsonElement7 != null ? Db.JQAVH.yxejkub(jsonElement7) : null);
        NudgeConfig nudgeConfig = parseNudgeConfig((JsonElement) obj.get("nudge"));
        String platformString = parsePlatformString((JsonElement) obj.get("title"));
        String platformString2 = parsePlatformString((JsonElement) obj.get("message"));
        String platformString3 = parsePlatformString((JsonElement) obj.get("confirmText"));
        String platformString4 = parsePlatformString((JsonElement) obj.get("cancelText"));
        JsonElement jsonElement8 = (JsonElement) obj.get("content");
        if (jsonElement8 != null && (jsonObjectYxejkub = Db.JQAVH.yxejkub(jsonElement8)) != null) {
            component = INSTANCE.parseComponent(jsonObjectYxejkub);
        }
        return new LayoutComponent.Dialog(modifier, actions, jsonElement2, visibility, animation, strDUI84, analytics, dataProvider, nudgeConfig, platformString, platformString2, platformString3, platformString4, component);
    }

    private final LayoutComponent.Divider parseDivider(JsonObject obj) {
        JsonPrimitive jsonPrimitiveMTWLV;
        Integer numUTIfLNK0;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonElement jsonElement = (JsonElement) obj.get("modifier");
        ComponentModifier modifier = parseModifier(jsonElement != null ? Db.JQAVH.yxejkub(jsonElement) : null);
        List<JsonElement> actions = parseActions((JsonElement) obj.get("actions"));
        JsonElement jsonElement2 = (JsonElement) obj.get("eventActions");
        JsonElement jsonElement3 = (JsonElement) obj.get("visibility");
        VisibilityConfig visibility = parseVisibility(jsonElement3 != null ? Db.JQAVH.yxejkub(jsonElement3) : null);
        JsonElement jsonElement4 = (JsonElement) obj.get("animation");
        AnimationConfig animation = parseAnimation(jsonElement4 != null ? Db.JQAVH.yxejkub(jsonElement4) : null);
        JsonElement jsonElement5 = (JsonElement) obj.get("id");
        String strDUI84 = (jsonElement5 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement5)) == null) ? null : jsonPrimitiveMTWLV2.dUI84();
        JsonElement jsonElement6 = (JsonElement) obj.get("analytics");
        AnalyticsConfig analytics = parseAnalytics(jsonElement6 != null ? Db.JQAVH.yxejkub(jsonElement6) : null);
        JsonElement jsonElement7 = (JsonElement) obj.get("dataProvider");
        DataProviderConfig dataProvider = parseDataProvider(jsonElement7 != null ? Db.JQAVH.yxejkub(jsonElement7) : null);
        NudgeConfig nudgeConfig = parseNudgeConfig((JsonElement) obj.get("nudge"));
        JsonElement jsonElement8 = (JsonElement) obj.get("thickness");
        return new LayoutComponent.Divider(modifier, actions, jsonElement2, visibility, animation, strDUI84, analytics, dataProvider, nudgeConfig, (jsonElement8 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement8)) == null || (numUTIfLNK0 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV)) == null) ? 1 : numUTIfLNK0.intValue(), parseColorValue$sprint_sdk_release((JsonElement) obj.get("color")), parseBindings(obj));
    }

    private final FontConfig parseFontConfig(JsonObject obj) {
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonPrimitive jsonPrimitiveMTWLV5;
        JsonPrimitive jsonPrimitiveMTWLV6;
        JsonPrimitive jsonPrimitiveMTWLV7;
        String strDUI84 = null;
        if (obj == null) {
            return null;
        }
        JsonElement jsonElement = (JsonElement) obj.get("family");
        String strDUI85 = (jsonElement == null || (jsonPrimitiveMTWLV7 = Db.JQAVH.mTWLV(jsonElement)) == null) ? null : jsonPrimitiveMTWLV7.dUI84();
        JsonElement jsonElement2 = (JsonElement) obj.get("weight");
        String strDUI86 = (jsonElement2 == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement2)) == null) ? null : jsonPrimitiveMTWLV6.dUI84();
        JsonElement jsonElement3 = (JsonElement) obj.get("style");
        String strDUI87 = (jsonElement3 == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement3)) == null) ? null : jsonPrimitiveMTWLV5.dUI84();
        JsonElement jsonElement4 = (JsonElement) obj.get("size");
        Integer numUTIfLNK0 = (jsonElement4 == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement4)) == null) ? null : Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV4);
        JsonElement jsonElement5 = (JsonElement) obj.get("lineHeight");
        Float fQLLw0g = (jsonElement5 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement5)) == null) ? null : Db.JQAVH.qLLw0g(jsonPrimitiveMTWLV3);
        JsonElement jsonElement6 = (JsonElement) obj.get("letterSpacing");
        Float fQLLw0g2 = (jsonElement6 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement6)) == null) ? null : Db.JQAVH.qLLw0g(jsonPrimitiveMTWLV2);
        JsonElement jsonElement7 = (JsonElement) obj.get("token");
        if (jsonElement7 != null && (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement7)) != null) {
            strDUI84 = jsonPrimitiveMTWLV.dUI84();
        }
        return new FontConfig(strDUI85, strDUI86, strDUI87, numUTIfLNK0, fQLLw0g, fQLLw0g2, strDUI84);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final GradientValues parseGradient(JsonElement element) {
        List listEmptyList;
        JsonPrimitive jsonPrimitiveMTWLV;
        Float fQLLw0g;
        JsonArray jsonArrayUYRSwDm;
        if (element == 0) {
            return null;
        }
        float fFloatValue = 0.0f;
        if (element instanceof JsonArray) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = ((Iterable) element).iterator();
            while (it2.hasNext()) {
                String colorValue$sprint_sdk_release = INSTANCE.parseColorValue$sprint_sdk_release((JsonElement) it2.next());
                if (colorValue$sprint_sdk_release != null) {
                    arrayList.add(colorValue$sprint_sdk_release);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (!StringsKt.isBlank((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            return new GradientValues(arrayList2, 0.0f);
        }
        if (!(element instanceof JsonObject)) {
            if (element instanceof JsonPrimitive) {
                return new GradientValues(CollectionsKt.listOf(((JsonPrimitive) element).dUI84()), 0.0f);
            }
            return null;
        }
        JsonObject jsonObject = (JsonObject) element;
        JsonElement jsonElement = (JsonElement) jsonObject.get("colors");
        if (jsonElement == null || (jsonArrayUYRSwDm = Db.JQAVH.uYRSwDm(jsonElement)) == null) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            ArrayList arrayList3 = new ArrayList();
            Iterator<JsonElement> it3 = jsonArrayUYRSwDm.iterator();
            while (it3.hasNext()) {
                String colorValue$sprint_sdk_release2 = INSTANCE.parseColorValue$sprint_sdk_release(it3.next());
                if (colorValue$sprint_sdk_release2 != null) {
                    arrayList3.add(colorValue$sprint_sdk_release2);
                }
            }
            listEmptyList = new ArrayList();
            for (Object obj2 : arrayList3) {
                if (!StringsKt.isBlank((String) obj2)) {
                    listEmptyList.add(obj2);
                }
            }
        }
        JsonElement jsonElement2 = (JsonElement) jsonObject.get("angle");
        if (jsonElement2 != null && (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement2)) != null && (fQLLw0g = Db.JQAVH.qLLw0g(jsonPrimitiveMTWLV)) != null) {
            fFloatValue = fQLLw0g.floatValue();
        }
        return new GradientValues(listEmptyList, fFloatValue);
    }

    private final LayoutComponent.Icon parseIcon(JsonObject obj) {
        String strDUI84;
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonElement jsonElement = (JsonElement) obj.get("modifier");
        Integer numUTIfLNK0 = null;
        ComponentModifier modifier = parseModifier(jsonElement != null ? Db.JQAVH.yxejkub(jsonElement) : null);
        List<JsonElement> actions = parseActions((JsonElement) obj.get("actions"));
        JsonElement jsonElement2 = (JsonElement) obj.get("eventActions");
        JsonElement jsonElement3 = (JsonElement) obj.get("visibility");
        VisibilityConfig visibility = parseVisibility(jsonElement3 != null ? Db.JQAVH.yxejkub(jsonElement3) : null);
        JsonElement jsonElement4 = (JsonElement) obj.get("animation");
        AnimationConfig animation = parseAnimation(jsonElement4 != null ? Db.JQAVH.yxejkub(jsonElement4) : null);
        JsonElement jsonElement5 = (JsonElement) obj.get("id");
        String strDUI85 = (jsonElement5 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement5)) == null) ? null : jsonPrimitiveMTWLV3.dUI84();
        JsonElement jsonElement6 = (JsonElement) obj.get("analytics");
        AnalyticsConfig analytics = parseAnalytics(jsonElement6 != null ? Db.JQAVH.yxejkub(jsonElement6) : null);
        JsonElement jsonElement7 = (JsonElement) obj.get("dataProvider");
        DataProviderConfig dataProvider = parseDataProvider(jsonElement7 != null ? Db.JQAVH.yxejkub(jsonElement7) : null);
        NudgeConfig nudgeConfig = parseNudgeConfig((JsonElement) obj.get("nudge"));
        JsonElement jsonElement8 = (JsonElement) obj.get("name");
        if (jsonElement8 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement8)) == null || (strDUI84 = jsonPrimitiveMTWLV2.dUI84()) == null) {
            strDUI84 = "";
        }
        JsonElement jsonElement9 = (JsonElement) obj.get("size");
        if (jsonElement9 != null && (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement9)) != null) {
            numUTIfLNK0 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV);
        }
        return new LayoutComponent.Icon(modifier, actions, jsonElement2, visibility, animation, strDUI85, analytics, dataProvider, nudgeConfig, strDUI84, numUTIfLNK0, parseColorValue$sprint_sdk_release((JsonElement) obj.get("color")), parseBindings(obj));
    }

    private final LayoutComponent.Image parseImage(JsonObject obj) {
        String strDUI84;
        JsonPrimitive jsonPrimitiveMTWLV;
        String strDUI85;
        JsonPrimitive jsonPrimitiveMTWLV2;
        String strDUI86;
        JsonPrimitive jsonPrimitiveMTWLV3;
        String strDUI87;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonPrimitive jsonPrimitiveMTWLV5;
        JsonPrimitive jsonPrimitiveMTWLV6;
        JsonPrimitive jsonPrimitiveMTWLV7;
        JsonPrimitive jsonPrimitiveMTWLV8;
        JsonElement jsonElement = (JsonElement) obj.get("modifier");
        ComponentModifier modifier = parseModifier(jsonElement != null ? Db.JQAVH.yxejkub(jsonElement) : null);
        List<JsonElement> actions = parseActions((JsonElement) obj.get("actions"));
        JsonElement jsonElement2 = (JsonElement) obj.get("eventActions");
        JsonElement jsonElement3 = (JsonElement) obj.get("visibility");
        VisibilityConfig visibility = parseVisibility(jsonElement3 != null ? Db.JQAVH.yxejkub(jsonElement3) : null);
        JsonElement jsonElement4 = (JsonElement) obj.get("animation");
        AnimationConfig animation = parseAnimation(jsonElement4 != null ? Db.JQAVH.yxejkub(jsonElement4) : null);
        JsonElement jsonElement5 = (JsonElement) obj.get("id");
        String strDUI88 = (jsonElement5 == null || (jsonPrimitiveMTWLV8 = Db.JQAVH.mTWLV(jsonElement5)) == null) ? null : jsonPrimitiveMTWLV8.dUI84();
        JsonElement jsonElement6 = (JsonElement) obj.get("analytics");
        AnalyticsConfig analytics = parseAnalytics(jsonElement6 != null ? Db.JQAVH.yxejkub(jsonElement6) : null);
        JsonElement jsonElement7 = (JsonElement) obj.get("dataProvider");
        DataProviderConfig dataProvider = parseDataProvider(jsonElement7 != null ? Db.JQAVH.yxejkub(jsonElement7) : null);
        TransitionList transitionsField = parseTransitionsField(obj);
        NudgeConfig nudgeConfig = parseNudgeConfig((JsonElement) obj.get("nudge"));
        JsonElement jsonElement8 = (JsonElement) obj.get("url");
        if (jsonElement8 == null || (jsonPrimitiveMTWLV7 = Db.JQAVH.mTWLV(jsonElement8)) == null || (strDUI84 = jsonPrimitiveMTWLV7.dUI84()) == null) {
            strDUI84 = "";
        }
        String str = strDUI84;
        JsonElement jsonElement9 = (JsonElement) obj.get("contentScale");
        String strDUI89 = (jsonElement9 == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement9)) == null) ? null : jsonPrimitiveMTWLV6.dUI84();
        String platformAssetName = parsePlatformAssetName((JsonElement) obj.get("asset"));
        JsonElement jsonElement10 = (JsonElement) obj.get("placeholder");
        String strDUI810 = (jsonElement10 == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement10)) == null) ? null : jsonPrimitiveMTWLV5.dUI84();
        JsonElement jsonElement11 = (JsonElement) obj.get("errorImage");
        String strDUI811 = (jsonElement11 == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement11)) == null) ? null : jsonPrimitiveMTWLV4.dUI84();
        String platformAssetName2 = parsePlatformAssetName((JsonElement) obj.get("placeholderAsset"));
        String platformAssetName3 = parsePlatformAssetName((JsonElement) obj.get("errorAsset"));
        JsonElement jsonElement12 = (JsonElement) obj.get(ScanNPayPaymentsConstants.KEY_BUNDLE);
        String str2 = (jsonElement12 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement12)) == null || (strDUI87 = jsonPrimitiveMTWLV3.dUI84()) == null || strDUI87.length() <= 0) ? null : strDUI87;
        JsonElement jsonElement13 = (JsonElement) obj.get("placeholderAssetBundle");
        String str3 = (jsonElement13 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement13)) == null || (strDUI86 = jsonPrimitiveMTWLV2.dUI84()) == null || strDUI86.length() <= 0) ? null : strDUI86;
        JsonElement jsonElement14 = (JsonElement) obj.get("errorAssetBundle");
        return new LayoutComponent.Image(modifier, actions, jsonElement2, visibility, animation, strDUI88, analytics, dataProvider, transitionsField, nudgeConfig, str, strDUI89, platformAssetName, strDUI810, strDUI811, platformAssetName2, platformAssetName3, str2, str3, (jsonElement14 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement14)) == null || (strDUI85 = jsonPrimitiveMTWLV.dUI84()) == null || strDUI85.length() <= 0) ? null : strDUI85, parsePlatformString((JsonElement) obj.get("contentDescription")), parseColorValue$sprint_sdk_release((JsonElement) obj.get("colorFilter")), parseBindings(obj));
    }

    private final BundleSource parseInlineBundleSource(String name, JsonObject entry) {
        String lowerCase;
        String strDUI84;
        Object obj = entry.get("type");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null || (strDUI84 = Db.JQAVH.dUI84(jsonPrimitive)) == null) {
            lowerCase = null;
        } else {
            lowerCase = strDUI84.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        if (Intrinsics.areEqual(lowerCase, "asset")) {
            Object obj2 = entry.get(HawkEyeUtils.FILE_NAME);
            JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
            String strDUI85 = jsonPrimitive2 != null ? Db.JQAVH.dUI84(jsonPrimitive2) : null;
            if (strDUI85 != null && !StringsKt.isBlank(strDUI85)) {
                return new BundleSource.Asset(strDUI85);
            }
            SprintLogger sprintLogger = SprintLogger.INSTANCE;
            SprintLogger.Level level = SprintLogger.Level.WARN;
            if (sprintLogger.isEnabled(level)) {
                sprintLogger.log(level, "LayoutParser", "bundles['" + name + "'] type=asset missing 'fileName' — skipping");
            }
            return null;
        }
        if (Intrinsics.areEqual(lowerCase, "inline")) {
            Object obj3 = entry.get("json");
            JsonPrimitive jsonPrimitive3 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
            String strDUI86 = jsonPrimitive3 != null ? Db.JQAVH.dUI84(jsonPrimitive3) : null;
            if (strDUI86 != null && !StringsKt.isBlank(strDUI86)) {
                return new BundleSource.Inline(strDUI86);
            }
            SprintLogger sprintLogger2 = SprintLogger.INSTANCE;
            SprintLogger.Level level2 = SprintLogger.Level.WARN;
            if (sprintLogger2.isEnabled(level2)) {
                sprintLogger2.log(level2, "LayoutParser", "bundles['" + name + "'] type=inline missing 'json' — skipping");
            }
            return null;
        }
        if (Intrinsics.areEqual(lowerCase, "network")) {
            Object obj4 = entry.get("url");
            JsonPrimitive jsonPrimitive4 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
            String strDUI87 = jsonPrimitive4 != null ? Db.JQAVH.dUI84(jsonPrimitive4) : null;
            if (strDUI87 != null && !StringsKt.isBlank(strDUI87)) {
                return new BundleSource.Network(strDUI87);
            }
            SprintLogger sprintLogger3 = SprintLogger.INSTANCE;
            SprintLogger.Level level3 = SprintLogger.Level.WARN;
            if (sprintLogger3.isEnabled(level3)) {
                sprintLogger3.log(level3, "LayoutParser", "bundles['" + name + "'] type=network missing 'url' — skipping");
            }
            return null;
        }
        if (lowerCase != null || entry.get("url") == null) {
            SprintLogger sprintLogger4 = SprintLogger.INSTANCE;
            SprintLogger.Level level4 = SprintLogger.Level.WARN;
            if (sprintLogger4.isEnabled(level4)) {
                sprintLogger4.log(level4, "LayoutParser", "bundles['" + name + "'] has unknown or missing 'type' (expected asset / inline / network) — skipping");
            }
            return null;
        }
        Object obj5 = entry.get("url");
        JsonPrimitive jsonPrimitive5 = obj5 instanceof JsonPrimitive ? (JsonPrimitive) obj5 : null;
        String strDUI88 = jsonPrimitive5 != null ? Db.JQAVH.dUI84(jsonPrimitive5) : null;
        if (strDUI88 != null && !StringsKt.isBlank(strDUI88)) {
            return new BundleSource.Network(strDUI88);
        }
        SprintLogger sprintLogger5 = SprintLogger.INSTANCE;
        SprintLogger.Level level5 = SprintLogger.Level.WARN;
        if (sprintLogger5.isEnabled(level5)) {
            sprintLogger5.log(level5, "LayoutParser", "bundles['" + name + "'] missing 'url' — skipping");
        }
        return null;
    }

    private final Map<String, Integer> parseIntMap(JsonObject obj) {
        Integer numUTIfLNK0;
        if (obj == null) {
            return MapsKt.emptyMap();
        }
        Set<Map.Entry<String, JsonElement>> setEntrySet = obj.entrySet();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it2 = setEntrySet.iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            String str = (String) entry.getKey();
            JsonElement jsonElement = (JsonElement) entry.getValue();
            Pair pair = null;
            JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
            if (jsonPrimitive != null && (numUTIfLNK0 = Db.JQAVH.uTIfLNK0(jsonPrimitive)) != null) {
                pair = TuplesKt.to(str, Integer.valueOf(numUTIfLNK0.intValue()));
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return MapsKt.toMap(arrayList);
    }

    private final Map<String, LayoutComponent> parseItemTemplatesMap(JsonObject templatesObj) {
        LayoutComponent component;
        if (templatesObj == null) {
            return MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, JsonElement> entry : templatesObj.entrySet()) {
            String key = entry.getKey();
            JsonElement value = entry.getValue();
            if ((value instanceof JsonObject) && (component = parseComponent((JsonObject) value)) != null) {
                linkedHashMap.put(key, component);
            }
        }
        return linkedHashMap;
    }

    private final LayoutComponent.LazyGrid parseLazyGrid(JsonObject obj) {
        String strDUI84;
        JsonObject jsonObjectYxejkub;
        JsonObject jsonObjectYxejkub2;
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonPrimitive jsonPrimitiveMTWLV4;
        Integer numUTIfLNK0;
        JsonPrimitive jsonPrimitiveMTWLV5;
        JsonPrimitive jsonPrimitiveMTWLV6;
        JsonObject jsonObjectYxejkub3;
        JsonPrimitive jsonPrimitiveMTWLV7;
        JsonPrimitive jsonPrimitiveMTWLV8;
        ParentContextValues parentContext = parseParentContext((JsonElement) obj.get("parentContext"));
        JsonElement jsonElement = (JsonElement) obj.get("modifier");
        ComponentModifier modifier = parseModifier(jsonElement != null ? Db.JQAVH.yxejkub(jsonElement) : null);
        List<JsonElement> actions = parseActions((JsonElement) obj.get("actions"));
        JsonElement jsonElement2 = (JsonElement) obj.get("eventActions");
        JsonElement jsonElement3 = (JsonElement) obj.get("visibility");
        VisibilityConfig visibility = parseVisibility(jsonElement3 != null ? Db.JQAVH.yxejkub(jsonElement3) : null);
        JsonElement jsonElement4 = (JsonElement) obj.get("animation");
        AnimationConfig animation = parseAnimation(jsonElement4 != null ? Db.JQAVH.yxejkub(jsonElement4) : null);
        JsonElement jsonElement5 = (JsonElement) obj.get("id");
        String strDUI85 = (jsonElement5 == null || (jsonPrimitiveMTWLV8 = Db.JQAVH.mTWLV(jsonElement5)) == null) ? null : jsonPrimitiveMTWLV8.dUI84();
        JsonElement jsonElement6 = (JsonElement) obj.get("analytics");
        AnalyticsConfig analytics = parseAnalytics(jsonElement6 != null ? Db.JQAVH.yxejkub(jsonElement6) : null);
        JsonElement jsonElement7 = (JsonElement) obj.get("dataProvider");
        DataProviderConfig dataProvider = parseDataProvider(jsonElement7 != null ? Db.JQAVH.yxejkub(jsonElement7) : null);
        NudgeConfig nudgeConfig = parseNudgeConfig((JsonElement) obj.get("nudge"));
        JsonElement jsonElement8 = (JsonElement) obj.get("items");
        if (jsonElement8 == null || (jsonPrimitiveMTWLV7 = Db.JQAVH.mTWLV(jsonElement8)) == null || (strDUI84 = jsonPrimitiveMTWLV7.dUI84()) == null) {
            strDUI84 = "";
        }
        String str = strDUI84;
        JsonElement jsonElement9 = (JsonElement) obj.get("itemTemplate");
        LayoutComponent component = (jsonElement9 == null || (jsonObjectYxejkub3 = Db.JQAVH.yxejkub(jsonElement9)) == null) ? null : INSTANCE.parseComponent(jsonObjectYxejkub3);
        JsonElement jsonElement10 = (JsonElement) obj.get("itemTemplates");
        Map<String, LayoutComponent> itemTemplatesMap = parseItemTemplatesMap(jsonElement10 != null ? Db.JQAVH.yxejkub(jsonElement10) : null);
        JsonElement jsonElement11 = (JsonElement) obj.get("itemTypeKey");
        String strDUI86 = (jsonElement11 == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement11)) == null) ? null : jsonPrimitiveMTWLV6.dUI84();
        JsonElement jsonElement12 = (JsonElement) obj.get("itemTypeExpr");
        String strDUI87 = (jsonElement12 == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement12)) == null) ? null : jsonPrimitiveMTWLV5.dUI84();
        JsonElement jsonElement13 = (JsonElement) obj.get("columns");
        int iIntValue = (jsonElement13 == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement13)) == null || (numUTIfLNK0 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV4)) == null) ? 2 : numUTIfLNK0.intValue();
        JsonElement jsonElement14 = (JsonElement) obj.get("spacing");
        Integer numUTIfLNK1 = (jsonElement14 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement14)) == null) ? null : Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV3);
        JsonElement jsonElement15 = (JsonElement) obj.get("horizontalSpacing");
        Integer numUTIfLNK2 = (jsonElement15 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement15)) == null) ? null : Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV2);
        JsonElement jsonElement16 = (JsonElement) obj.get("verticalSpacing");
        Integer numUTIfLNK3 = (jsonElement16 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement16)) == null) ? null : Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV);
        JsonElement jsonElement17 = (JsonElement) obj.get("emptyView");
        LayoutComponent component2 = (jsonElement17 == null || (jsonObjectYxejkub2 = Db.JQAVH.yxejkub(jsonElement17)) == null) ? null : INSTANCE.parseComponent(jsonObjectYxejkub2);
        JsonElement jsonElement18 = (JsonElement) obj.get("loadingView");
        LayoutComponent component3 = (jsonElement18 == null || (jsonObjectYxejkub = Db.JQAVH.yxejkub(jsonElement18)) == null) ? null : INSTANCE.parseComponent(jsonObjectYxejkub);
        boolean listGridUseLazy = parseListGridUseLazy(obj);
        Map<String, String> bindings = parseBindings(obj);
        JsonElement jsonElement19 = (JsonElement) obj.get("pagination");
        LayoutComponent.PaginationConfig pagination = parsePagination(jsonElement19 != null ? Db.JQAVH.yxejkub(jsonElement19) : null);
        Object obj2 = obj.get("data");
        return new LayoutComponent.LazyGrid(modifier, actions, jsonElement2, visibility, animation, strDUI85, analytics, dataProvider, nudgeConfig, str, parentContext, component, itemTemplatesMap, strDUI86, strDUI87, iIntValue, numUTIfLNK1, numUTIfLNK2, numUTIfLNK3, component2, component3, listGridUseLazy, bindings, pagination, obj2 instanceof JsonArray ? (JsonArray) obj2 : null);
    }

    private final LayoutComponent.LazyList parseLazyList(JsonObject obj) {
        String strDUI84;
        String strDUI85;
        JsonObject jsonObjectYxejkub;
        String strDUI86;
        List listEmptyList;
        String strDUI87;
        List listEmptyList2;
        JsonPrimitive jsonPrimitiveMTWLV;
        Integer numUTIfLNK0;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonPrimitive jsonPrimitiveMTWLV5;
        JsonPrimitive jsonPrimitiveMTWLV6;
        JsonPrimitive jsonPrimitiveMTWLV7;
        Boolean boolOsx7Pl0E;
        JsonObject jsonObjectYxejkub2;
        JsonObject jsonObjectYxejkub3;
        JsonPrimitive jsonPrimitiveMTWLV8;
        JsonPrimitive jsonPrimitiveMTWLV9;
        JsonPrimitive jsonPrimitiveMTWLV10;
        JsonPrimitive jsonPrimitiveMTWLV11;
        JsonPrimitive jsonPrimitiveMTWLV12;
        JsonObject jsonObjectYxejkub4;
        JsonPrimitive jsonPrimitiveMTWLV13;
        JsonPrimitive jsonPrimitiveMTWLV14;
        JsonElement jsonElement = (JsonElement) obj.get("modifier");
        ComponentModifier modifier = parseModifier(jsonElement != null ? Db.JQAVH.yxejkub(jsonElement) : null);
        List<JsonElement> actions = parseActions((JsonElement) obj.get("actions"));
        JsonElement jsonElement2 = (JsonElement) obj.get("eventActions");
        JsonElement jsonElement3 = (JsonElement) obj.get("visibility");
        VisibilityConfig visibility = parseVisibility(jsonElement3 != null ? Db.JQAVH.yxejkub(jsonElement3) : null);
        JsonElement jsonElement4 = (JsonElement) obj.get("animation");
        AnimationConfig animation = parseAnimation(jsonElement4 != null ? Db.JQAVH.yxejkub(jsonElement4) : null);
        JsonElement jsonElement5 = (JsonElement) obj.get("id");
        String strDUI88 = (jsonElement5 == null || (jsonPrimitiveMTWLV14 = Db.JQAVH.mTWLV(jsonElement5)) == null) ? null : jsonPrimitiveMTWLV14.dUI84();
        JsonElement jsonElement6 = (JsonElement) obj.get("analytics");
        AnalyticsConfig analytics = parseAnalytics(jsonElement6 != null ? Db.JQAVH.yxejkub(jsonElement6) : null);
        JsonElement jsonElement7 = (JsonElement) obj.get("dataProvider");
        DataProviderConfig dataProvider = parseDataProvider(jsonElement7 != null ? Db.JQAVH.yxejkub(jsonElement7) : null);
        NudgeConfig nudgeConfig = parseNudgeConfig((JsonElement) obj.get("nudge"));
        JsonElement jsonElement8 = (JsonElement) obj.get("items");
        if (jsonElement8 == null || (jsonPrimitiveMTWLV13 = Db.JQAVH.mTWLV(jsonElement8)) == null || (strDUI84 = jsonPrimitiveMTWLV13.dUI84()) == null) {
            strDUI84 = "";
        }
        String str = strDUI84;
        JsonElement jsonElement9 = (JsonElement) obj.get("itemTemplate");
        LayoutComponent component = (jsonElement9 == null || (jsonObjectYxejkub4 = Db.JQAVH.yxejkub(jsonElement9)) == null) ? null : INSTANCE.parseComponent(jsonObjectYxejkub4);
        JsonElement jsonElement10 = (JsonElement) obj.get("itemTemplates");
        Map<String, LayoutComponent> itemTemplatesMap = parseItemTemplatesMap(jsonElement10 != null ? Db.JQAVH.yxejkub(jsonElement10) : null);
        JsonElement jsonElement11 = (JsonElement) obj.get("itemTypeKey");
        String strDUI89 = (jsonElement11 == null || (jsonPrimitiveMTWLV12 = Db.JQAVH.mTWLV(jsonElement11)) == null) ? null : jsonPrimitiveMTWLV12.dUI84();
        JsonElement jsonElement12 = (JsonElement) obj.get("itemTypeExpr");
        String strDUI810 = (jsonElement12 == null || (jsonPrimitiveMTWLV11 = Db.JQAVH.mTWLV(jsonElement12)) == null) ? null : jsonPrimitiveMTWLV11.dUI84();
        ContentPaddingValues contentPadding = parseContentPadding((JsonElement) obj.get("contentPadding"));
        ParentContextValues parentContext = parseParentContext((JsonElement) obj.get("parentContext"));
        JsonElement jsonElement13 = (JsonElement) obj.get("orientation");
        if (jsonElement13 == null || (jsonPrimitiveMTWLV10 = Db.JQAVH.mTWLV(jsonElement13)) == null || (strDUI85 = jsonPrimitiveMTWLV10.dUI84()) == null) {
            strDUI85 = "vertical";
        }
        String str2 = strDUI85;
        JsonElement jsonElement14 = (JsonElement) obj.get("spacing");
        Integer numUTIfLNK1 = (jsonElement14 == null || (jsonPrimitiveMTWLV9 = Db.JQAVH.mTWLV(jsonElement14)) == null) ? null : Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV9);
        JsonElement jsonElement15 = (JsonElement) obj.get("visibleItems");
        Float fQLLw0g = (jsonElement15 == null || (jsonPrimitiveMTWLV8 = Db.JQAVH.mTWLV(jsonElement15)) == null) ? null : Db.JQAVH.qLLw0g(jsonPrimitiveMTWLV8);
        JsonElement jsonElement16 = (JsonElement) obj.get("emptyView");
        LayoutComponent component2 = (jsonElement16 == null || (jsonObjectYxejkub3 = Db.JQAVH.yxejkub(jsonElement16)) == null) ? null : INSTANCE.parseComponent(jsonObjectYxejkub3);
        JsonElement jsonElement17 = (JsonElement) obj.get("loadingView");
        LayoutComponent component3 = (jsonElement17 == null || (jsonObjectYxejkub2 = Db.JQAVH.yxejkub(jsonElement17)) == null) ? null : INSTANCE.parseComponent(jsonObjectYxejkub2);
        boolean listGridUseLazy = parseListGridUseLazy(obj);
        JsonElement jsonElement18 = (JsonElement) obj.get("isPagingEnabled");
        boolean zBooleanValue = (jsonElement18 == null || (jsonPrimitiveMTWLV7 = Db.JQAVH.mTWLV(jsonElement18)) == null || (boolOsx7Pl0E = Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV7)) == null) ? false : boolOsx7Pl0E.booleanValue();
        JsonElement jsonElement19 = (JsonElement) obj.get("scrollIndicator");
        if (jsonElement19 == null || (jsonObjectYxejkub = Db.JQAVH.yxejkub(jsonElement19)) == null) {
            JsonElement jsonElement20 = (JsonElement) obj.get("scroll_indicator");
            jsonObjectYxejkub = jsonElement20 != null ? Db.JQAVH.yxejkub(jsonElement20) : null;
        }
        LayoutComponent.LazyListScrollIndicator lazyListScrollIndicator = parseLazyListScrollIndicator(jsonObjectYxejkub);
        JsonElement jsonElement21 = (JsonElement) obj.get("itemHeights");
        Map<String, Integer> intMap = parseIntMap(jsonElement21 != null ? Db.JQAVH.yxejkub(jsonElement21) : null);
        JsonElement jsonElement22 = (JsonElement) obj.get("itemHeightEstimate");
        Integer numUTIfLNK2 = (jsonElement22 == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement22)) == null) ? null : Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV6);
        JsonElement jsonElement23 = (JsonElement) obj.get("itemKey");
        String strDUI811 = (jsonElement23 == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement23)) == null) ? null : jsonPrimitiveMTWLV5.dUI84();
        JsonElement jsonElement24 = (JsonElement) obj.get("nestedScrollMode");
        if (jsonElement24 == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement24)) == null || (strDUI86 = jsonPrimitiveMTWLV4.dUI84()) == null) {
            strDUI86 = "auto";
        }
        String str3 = strDUI86;
        JsonElement jsonElement25 = (JsonElement) obj.get("shimmerCount");
        Integer numUTIfLNK3 = (jsonElement25 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement25)) == null) ? null : Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV3);
        Map<String, String> bindings = parseBindings(obj);
        JsonElement jsonElement26 = (JsonElement) obj.get("pagination");
        LayoutComponent.PaginationConfig pagination = parsePagination(jsonElement26 != null ? Db.JQAVH.yxejkub(jsonElement26) : null);
        Object obj2 = obj.get("sectionHeaderTemplates");
        JsonArray jsonArray = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
        if (jsonArray != null) {
            listEmptyList = new ArrayList();
            for (JsonElement jsonElement27 : jsonArray) {
                JsonPrimitive jsonPrimitive = jsonElement27 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement27 : null;
                String strDUI812 = jsonPrimitive != null ? Db.JQAVH.dUI84(jsonPrimitive) : null;
                if (strDUI812 != null) {
                    listEmptyList.add(strDUI812);
                }
            }
        } else {
            listEmptyList = null;
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        JsonElement jsonElement28 = (JsonElement) obj.get("sectionBindingKey");
        if (jsonElement28 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement28)) == null || (strDUI87 = Db.JQAVH.dUI84(jsonPrimitiveMTWLV2)) == null) {
            strDUI87 = "section";
        }
        String str4 = strDUI87;
        Object obj3 = obj.get("sectionDefault");
        JsonObject jsonObject = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
        JsonElement jsonElement29 = (JsonElement) obj.get("sectionActivationOffset");
        int iIntValue = (jsonElement29 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement29)) == null || (numUTIfLNK0 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV)) == null) ? 0 : numUTIfLNK0.intValue();
        Object obj4 = obj.get("stickyHeaderTemplates");
        JsonArray jsonArray2 = obj4 instanceof JsonArray ? (JsonArray) obj4 : null;
        if (jsonArray2 != null) {
            listEmptyList2 = new ArrayList();
            Iterator<JsonElement> it2 = jsonArray2.iterator();
            while (it2.hasNext()) {
                JsonObject jsonObject2 = jsonObject;
                JsonElement next = it2.next();
                Iterator<JsonElement> it3 = it2;
                JsonPrimitive jsonPrimitive2 = next instanceof JsonPrimitive ? (JsonPrimitive) next : null;
                String strDUI813 = jsonPrimitive2 != null ? Db.JQAVH.dUI84(jsonPrimitive2) : null;
                if (strDUI813 != null) {
                    listEmptyList2.add(strDUI813);
                }
                it2 = it3;
                jsonObject = jsonObject2;
            }
        } else {
            listEmptyList2 = null;
        }
        JsonObject jsonObject3 = jsonObject;
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        Object obj5 = obj.get("data");
        return new LayoutComponent.LazyList(modifier, actions, jsonElement2, visibility, animation, strDUI88, analytics, dataProvider, nudgeConfig, str, component, itemTemplatesMap, strDUI89, strDUI810, str2, numUTIfLNK1, contentPadding, parentContext, fQLLw0g, component2, component3, listGridUseLazy, zBooleanValue, lazyListScrollIndicator, intMap, numUTIfLNK2, strDUI811, str3, numUTIfLNK3, bindings, pagination, listEmptyList, str4, jsonObject3, iIntValue, listEmptyList2, obj5 instanceof JsonArray ? (JsonArray) obj5 : null);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0098 A[PHI: r3
  0x0098: PHI (r3v143 com.paytm.sprint.sdk.sdui.engine.LayoutComponent) = 
  (r3v12 com.paytm.sprint.sdk.sdui.engine.LayoutComponent)
  (r3v17 com.paytm.sprint.sdk.sdui.engine.LayoutComponent)
  (r3v145 com.paytm.sprint.sdk.sdui.engine.LayoutComponent)
 binds: [B:57:0x00b3, B:62:0x00c5, B:48:0x0095] A[DONT_GENERATE, DONT_INLINE]] */
    private final LayoutComponent.LazyListScrollIndicator parseLazyListScrollIndicator(JsonObject obj) {
        String lowerCase;
        LayoutComponent.LazyListScrollIndicatorVariant lazyListScrollIndicatorVariant;
        LayoutComponent component;
        LayoutComponent layoutComponent;
        JsonObject jsonObjectYxejkub;
        JsonObject jsonObjectYxejkub2;
        String lowerCase2;
        String lowerCase3;
        LayoutComponent.LazyListScrollIndicatorAlignment lazyListScrollIndicatorAlignment;
        Integer num;
        JsonPrimitive jsonPrimitiveMTWLV;
        Integer num2;
        JsonPrimitive jsonPrimitiveMTWLV2;
        Integer num3;
        JsonPrimitive jsonPrimitiveMTWLV3;
        Float f10;
        JsonPrimitive jsonPrimitiveMTWLV4;
        Integer num4;
        JsonPrimitive jsonPrimitiveMTWLV5;
        Integer num5;
        JsonPrimitive jsonPrimitiveMTWLV6;
        JsonPrimitive jsonPrimitiveMTWLV7;
        Integer numUTIfLNK0;
        JsonPrimitive jsonPrimitiveMTWLV8;
        JsonPrimitive jsonPrimitiveMTWLV9;
        JsonPrimitive jsonPrimitiveMTWLV10;
        JsonPrimitive jsonPrimitiveMTWLV11;
        JsonPrimitive jsonPrimitiveMTWLV12;
        JsonPrimitive jsonPrimitiveMTWLV13;
        JsonPrimitive jsonPrimitiveMTWLV14;
        Boolean boolOsx7Pl0E;
        JsonPrimitive jsonPrimitiveMTWLV15;
        String strDUI84;
        JsonPrimitive jsonPrimitiveMTWLV16;
        String strDUI85;
        JsonObject jsonObjectYxejkub3;
        LayoutComponent.LazyListScrollIndicatorVariant lazyListScrollIndicatorVariant2;
        JsonPrimitive jsonPrimitiveMTWLV17;
        String strDUI86;
        Integer numUTIfLNK1 = null;
        if (obj == null) {
            return null;
        }
        JsonElement jsonElement = (JsonElement) obj.get(p497q7.SFMiYa.INSURANCE_VARIENT);
        if (jsonElement == null || (jsonPrimitiveMTWLV17 = Db.JQAVH.mTWLV(jsonElement)) == null || (strDUI86 = jsonPrimitiveMTWLV17.dUI84()) == null) {
            lowerCase = null;
        } else {
            lowerCase = strDUI86.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        if (lowerCase != null) {
            switch (lowerCase) {
                case "custom":
                    lazyListScrollIndicatorVariant2 = LayoutComponent.LazyListScrollIndicatorVariant.Custom;
                    lazyListScrollIndicatorVariant = lazyListScrollIndicatorVariant2;
                    break;
                case "progress":
                    lazyListScrollIndicatorVariant2 = LayoutComponent.LazyListScrollIndicatorVariant.Progress;
                    lazyListScrollIndicatorVariant = lazyListScrollIndicatorVariant2;
                    break;
                case "dots":
                    lazyListScrollIndicatorVariant2 = LayoutComponent.LazyListScrollIndicatorVariant.Dots;
                    lazyListScrollIndicatorVariant = lazyListScrollIndicatorVariant2;
                    break;
                case "none":
                    lazyListScrollIndicatorVariant2 = LayoutComponent.LazyListScrollIndicatorVariant.None;
                    lazyListScrollIndicatorVariant = lazyListScrollIndicatorVariant2;
                    break;
                case "thumb":
                    lazyListScrollIndicatorVariant2 = LayoutComponent.LazyListScrollIndicatorVariant.Thumb;
                    lazyListScrollIndicatorVariant = lazyListScrollIndicatorVariant2;
                    break;
                case "scrollbar":
                    lazyListScrollIndicatorVariant2 = LayoutComponent.LazyListScrollIndicatorVariant.Thumb;
                    lazyListScrollIndicatorVariant = lazyListScrollIndicatorVariant2;
                    break;
                default:
                    lazyListScrollIndicatorVariant = null;
                    break;
            }
        } else {
            lazyListScrollIndicatorVariant = null;
        }
        JsonElement jsonElement2 = (JsonElement) obj.get("content");
        if (jsonElement2 == null || (jsonObjectYxejkub3 = Db.JQAVH.yxejkub(jsonElement2)) == null || (component = INSTANCE.parseComponent(jsonObjectYxejkub3)) == null) {
            JsonElement jsonElement3 = (JsonElement) obj.get("indicatorContent");
            component = (jsonElement3 == null || (jsonObjectYxejkub2 = Db.JQAVH.yxejkub(jsonElement3)) == null) ? null : INSTANCE.parseComponent(jsonObjectYxejkub2);
            if (component != null) {
                layoutComponent = component;
            } else {
                JsonElement jsonElement4 = (JsonElement) obj.get("indicator_content");
                if (jsonElement4 == null || (jsonObjectYxejkub = Db.JQAVH.yxejkub(jsonElement4)) == null) {
                    layoutComponent = null;
                } else {
                    component = INSTANCE.parseComponent(jsonObjectYxejkub);
                    layoutComponent = component;
                }
            }
        } else {
            layoutComponent = component;
        }
        JsonElement jsonElement5 = (JsonElement) obj.get(AdRevenueScheme.PLACEMENT);
        if (jsonElement5 == null || (jsonPrimitiveMTWLV16 = Db.JQAVH.mTWLV(jsonElement5)) == null || (strDUI85 = jsonPrimitiveMTWLV16.dUI84()) == null) {
            lowerCase2 = null;
        } else {
            lowerCase2 = strDUI85.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        }
        LayoutComponent.LazyListScrollIndicatorPlacement lazyListScrollIndicatorPlacement = Intrinsics.areEqual(lowerCase2, "overlay_bottom") ? LayoutComponent.LazyListScrollIndicatorPlacement.OverlayBottom : LayoutComponent.LazyListScrollIndicatorPlacement.Below;
        JsonElement jsonElement6 = (JsonElement) obj.get("alignment");
        if (jsonElement6 == null || (jsonPrimitiveMTWLV15 = Db.JQAVH.mTWLV(jsonElement6)) == null || (strDUI84 = jsonPrimitiveMTWLV15.dUI84()) == null) {
            lowerCase3 = null;
        } else {
            lowerCase3 = strDUI84.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
        }
        if (Intrinsics.areEqual(lowerCase3, "start")) {
            lazyListScrollIndicatorAlignment = LayoutComponent.LazyListScrollIndicatorAlignment.Start;
        } else {
            lazyListScrollIndicatorAlignment = Intrinsics.areEqual(lowerCase3, "end") ? LayoutComponent.LazyListScrollIndicatorAlignment.End : LayoutComponent.LazyListScrollIndicatorAlignment.Center;
        }
        LayoutComponent.LazyListScrollIndicatorAlignment lazyListScrollIndicatorAlignment2 = lazyListScrollIndicatorAlignment;
        JsonElement jsonElement7 = (JsonElement) obj.get(p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON);
        boolean zBooleanValue = (jsonElement7 == null || (jsonPrimitiveMTWLV14 = Db.JQAVH.mTWLV(jsonElement7)) == null || (boolOsx7Pl0E = Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV14)) == null) ? true : boolOsx7Pl0E.booleanValue();
        JsonElement jsonElement8 = (JsonElement) obj.get("visibility");
        VisibilityConfig visibility = parseVisibility(jsonElement8 != null ? Db.JQAVH.yxejkub(jsonElement8) : null);
        String colorValue$sprint_sdk_release = parseColorValue$sprint_sdk_release((JsonElement) obj.get("activeColor"));
        if (colorValue$sprint_sdk_release == null) {
            colorValue$sprint_sdk_release = parseColorValue$sprint_sdk_release((JsonElement) obj.get("active_color"));
        }
        String str = colorValue$sprint_sdk_release;
        String colorValue$sprint_sdk_release2 = parseColorValue$sprint_sdk_release((JsonElement) obj.get("inactiveColor"));
        if (colorValue$sprint_sdk_release2 == null) {
            colorValue$sprint_sdk_release2 = parseColorValue$sprint_sdk_release((JsonElement) obj.get(JourneyWidgetV2.KEY_INACTIVE_COLOR));
        }
        String str2 = colorValue$sprint_sdk_release2;
        JsonElement jsonElement9 = (JsonElement) obj.get("dotSize");
        if (jsonElement9 == null || (jsonPrimitiveMTWLV13 = Db.JQAVH.mTWLV(jsonElement9)) == null || (numUTIfLNK0 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV13)) == null) {
            JsonElement jsonElement10 = (JsonElement) obj.get("dot_size");
            if (jsonElement10 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement10)) == null) {
                num = null;
            } else {
                Integer numUTIfLNK2 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV);
                num = numUTIfLNK2;
            }
        } else {
            num = numUTIfLNK2;
        }
        JsonElement jsonElement11 = (JsonElement) obj.get("spacing");
        Integer numUTIfLNK3 = (jsonElement11 == null || (jsonPrimitiveMTWLV12 = Db.JQAVH.mTWLV(jsonElement11)) == null) ? null : Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV12);
        JsonElement jsonElement12 = (JsonElement) obj.get("trackHeight");
        if (jsonElement12 == null || (jsonPrimitiveMTWLV11 = Db.JQAVH.mTWLV(jsonElement12)) == null || (numUTIfLNK0 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV11)) == null) {
            JsonElement jsonElement13 = (JsonElement) obj.get("track_height");
            if (jsonElement13 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement13)) == null) {
                num2 = null;
            } else {
                Integer numUTIfLNK4 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV2);
                num2 = numUTIfLNK4;
            }
        } else {
            num2 = numUTIfLNK4;
        }
        JsonElement jsonElement14 = (JsonElement) obj.get("trackWidth");
        if (jsonElement14 == null || (jsonPrimitiveMTWLV10 = Db.JQAVH.mTWLV(jsonElement14)) == null || (numUTIfLNK0 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV10)) == null) {
            JsonElement jsonElement15 = (JsonElement) obj.get("track_width");
            if (jsonElement15 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement15)) == null) {
                num3 = null;
            } else {
                Integer numUTIfLNK5 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV3);
                num3 = numUTIfLNK5;
            }
        } else {
            num3 = numUTIfLNK5;
        }
        JsonElement jsonElement16 = (JsonElement) obj.get("trackWidthFraction");
        if (jsonElement16 == null || (jsonPrimitiveMTWLV9 = Db.JQAVH.mTWLV(jsonElement16)) == null || (fQLLw0g = Db.JQAVH.qLLw0g(jsonPrimitiveMTWLV9)) == null) {
            JsonElement jsonElement17 = (JsonElement) obj.get("track_width_fraction");
            if (jsonElement17 == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement17)) == null) {
                f10 = null;
            } else {
                Float fQLLw0g = Db.JQAVH.qLLw0g(jsonPrimitiveMTWLV4);
                f10 = fQLLw0g;
            }
        } else {
            f10 = fQLLw0g;
        }
        JsonElement jsonElement18 = (JsonElement) obj.get("thumbWidth");
        if (jsonElement18 == null || (jsonPrimitiveMTWLV8 = Db.JQAVH.mTWLV(jsonElement18)) == null || (numUTIfLNK0 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV8)) == null) {
            JsonElement jsonElement19 = (JsonElement) obj.get("thumb_width");
            if (jsonElement19 == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement19)) == null) {
                num4 = null;
            } else {
                Integer numUTIfLNK6 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV5);
                num4 = numUTIfLNK6;
            }
        } else {
            num4 = numUTIfLNK6;
        }
        JsonElement jsonElement20 = (JsonElement) obj.get("thumbHeight");
        if (jsonElement20 == null || (jsonPrimitiveMTWLV7 = Db.JQAVH.mTWLV(jsonElement20)) == null || (numUTIfLNK0 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV7)) == null) {
            JsonElement jsonElement21 = (JsonElement) obj.get("thumb_height");
            if (jsonElement21 != null && (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement21)) != null) {
                numUTIfLNK1 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV6);
            }
            num5 = numUTIfLNK1;
        } else {
            num5 = numUTIfLNK0;
        }
        return new LayoutComponent.LazyListScrollIndicator(zBooleanValue, visibility, lazyListScrollIndicatorVariant, lazyListScrollIndicatorPlacement, lazyListScrollIndicatorAlignment2, str, str2, num, numUTIfLNK3, num2, num3, f10, num4, num5, layoutComponent);
    }

    private final LayoutComponent.LinearProgress parseLinearProgress(JsonObject obj) {
        JsonPrimitive jsonPrimitiveMTWLV;
        String strDUI84;
        JsonPrimitive jsonPrimitiveMTWLV2;
        String strDUI85;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonPrimitive jsonPrimitiveMTWLV5;
        JsonPrimitive jsonPrimitiveMTWLV6;
        JsonElement jsonElement = (JsonElement) obj.get("modifier");
        ComponentModifier modifier = parseModifier(jsonElement != null ? Db.JQAVH.yxejkub(jsonElement) : null);
        List<JsonElement> actions = parseActions((JsonElement) obj.get("actions"));
        JsonElement jsonElement2 = (JsonElement) obj.get("eventActions");
        JsonElement jsonElement3 = (JsonElement) obj.get("visibility");
        VisibilityConfig visibility = parseVisibility(jsonElement3 != null ? Db.JQAVH.yxejkub(jsonElement3) : null);
        JsonElement jsonElement4 = (JsonElement) obj.get("animation");
        AnimationConfig animation = parseAnimation(jsonElement4 != null ? Db.JQAVH.yxejkub(jsonElement4) : null);
        JsonElement jsonElement5 = (JsonElement) obj.get("id");
        String strDUI86 = (jsonElement5 == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement5)) == null) ? null : jsonPrimitiveMTWLV6.dUI84();
        JsonElement jsonElement6 = (JsonElement) obj.get("analytics");
        AnalyticsConfig analytics = parseAnalytics(jsonElement6 != null ? Db.JQAVH.yxejkub(jsonElement6) : null);
        JsonElement jsonElement7 = (JsonElement) obj.get("dataProvider");
        DataProviderConfig dataProvider = parseDataProvider(jsonElement7 != null ? Db.JQAVH.yxejkub(jsonElement7) : null);
        NudgeConfig nudgeConfig = parseNudgeConfig((JsonElement) obj.get("nudge"));
        JsonElement jsonElement8 = (JsonElement) obj.get("progress");
        String strDUI87 = (jsonElement8 == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement8)) == null) ? null : jsonPrimitiveMTWLV5.dUI84();
        JsonElement jsonElement9 = (JsonElement) obj.get("color");
        String strDUI88 = (jsonElement9 == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement9)) == null) ? null : jsonPrimitiveMTWLV4.dUI84();
        JsonElement jsonElement10 = (JsonElement) obj.get("trackColor");
        String strDUI89 = (jsonElement10 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement10)) == null) ? null : jsonPrimitiveMTWLV3.dUI84();
        JsonElement jsonElement11 = (JsonElement) obj.get("strokeWidth");
        Integer intOrNull = (jsonElement11 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement11)) == null || (strDUI85 = jsonPrimitiveMTWLV2.dUI84()) == null) ? null : StringsKt.toIntOrNull(strDUI85);
        JsonElement jsonElement12 = (JsonElement) obj.get("animateMs");
        return new LayoutComponent.LinearProgress(modifier, actions, jsonElement2, visibility, animation, strDUI86, analytics, dataProvider, nudgeConfig, strDUI87, strDUI88, strDUI89, intOrNull, (jsonElement12 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement12)) == null || (strDUI84 = jsonPrimitiveMTWLV.dUI84()) == null) ? null : StringsKt.toIntOrNull(strDUI84), parseBindings(obj));
    }

    private final boolean parseListGridUseLazy(JsonObject obj) {
        JsonPrimitive jsonPrimitiveMTWLV;
        Boolean boolOsx7Pl0E;
        JsonPrimitive jsonPrimitiveMTWLV2;
        Boolean boolOsx7Pl0E2;
        JsonElement jsonElement = (JsonElement) obj.get("lazy");
        if (jsonElement != null && (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement)) != null && (boolOsx7Pl0E2 = Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV2)) != null) {
            return boolOsx7Pl0E2.booleanValue();
        }
        JsonElement jsonElement2 = (JsonElement) obj.get("useLazy");
        if (jsonElement2 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement2)) == null || (boolOsx7Pl0E = Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV)) == null) {
            return true;
        }
        return boolOsx7Pl0E.booleanValue();
    }

    private final LayoutComponent.Lottie parseLottie(JsonObject obj) {
        String strDUI84;
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonPrimitive jsonPrimitiveMTWLV2;
        Float fQLLw0g;
        JsonPrimitive jsonPrimitiveMTWLV3;
        String strDUI85;
        Boolean booleanStrictOrNull;
        JsonPrimitive jsonPrimitiveMTWLV4;
        String strDUI86;
        Boolean booleanStrictOrNull2;
        JsonPrimitive jsonPrimitiveMTWLV5;
        JsonPrimitive jsonPrimitiveMTWLV6;
        Object obj2 = obj.get("fallback");
        String strDUI87 = null;
        JsonObject jsonObject = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
        LayoutComponent component = jsonObject != null ? INSTANCE.parseComponent(jsonObject) : null;
        JsonElement jsonElement = (JsonElement) obj.get("modifier");
        ComponentModifier modifier = parseModifier(jsonElement != null ? Db.JQAVH.yxejkub(jsonElement) : null);
        List<JsonElement> actions = parseActions((JsonElement) obj.get("actions"));
        JsonElement jsonElement2 = (JsonElement) obj.get("eventActions");
        JsonElement jsonElement3 = (JsonElement) obj.get("visibility");
        VisibilityConfig visibility = parseVisibility(jsonElement3 != null ? Db.JQAVH.yxejkub(jsonElement3) : null);
        JsonElement jsonElement4 = (JsonElement) obj.get("animation");
        AnimationConfig animation = parseAnimation(jsonElement4 != null ? Db.JQAVH.yxejkub(jsonElement4) : null);
        JsonElement jsonElement5 = (JsonElement) obj.get("id");
        String strDUI88 = (jsonElement5 == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement5)) == null) ? null : jsonPrimitiveMTWLV6.dUI84();
        JsonElement jsonElement6 = (JsonElement) obj.get("analytics");
        AnalyticsConfig analytics = parseAnalytics(jsonElement6 != null ? Db.JQAVH.yxejkub(jsonElement6) : null);
        JsonElement jsonElement7 = (JsonElement) obj.get("dataProvider");
        DataProviderConfig dataProvider = parseDataProvider(jsonElement7 != null ? Db.JQAVH.yxejkub(jsonElement7) : null);
        TransitionList transitionsField = parseTransitionsField(obj);
        JsonElement jsonElement8 = (JsonElement) obj.get(p497q7.SFMiYa.SOURCE_PARAM);
        if (jsonElement8 == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement8)) == null || (strDUI84 = jsonPrimitiveMTWLV5.dUI84()) == null) {
            strDUI84 = "";
        }
        String str = strDUI84;
        JsonElement jsonElement9 = (JsonElement) obj.get(SFConstants.AUTO_PLAY);
        boolean zBooleanValue = true;
        boolean zBooleanValue2 = (jsonElement9 == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement9)) == null || (strDUI86 = jsonPrimitiveMTWLV4.dUI84()) == null || (booleanStrictOrNull2 = StringsKt.toBooleanStrictOrNull(strDUI86)) == null) ? true : booleanStrictOrNull2.booleanValue();
        JsonElement jsonElement10 = (JsonElement) obj.get(SFConstants.LOOP);
        if (jsonElement10 != null && (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement10)) != null && (strDUI85 = jsonPrimitiveMTWLV3.dUI84()) != null && (booleanStrictOrNull = StringsKt.toBooleanStrictOrNull(strDUI85)) != null) {
            zBooleanValue = booleanStrictOrNull.booleanValue();
        }
        boolean z10 = zBooleanValue;
        JsonElement jsonElement11 = (JsonElement) obj.get("speed");
        float fFloatValue = (jsonElement11 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement11)) == null || (fQLLw0g = Db.JQAVH.qLLw0g(jsonPrimitiveMTWLV2)) == null) ? 1.0f : fQLLw0g.floatValue();
        JsonElement jsonElement12 = (JsonElement) obj.get("fit");
        if (jsonElement12 != null && (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement12)) != null) {
            strDUI87 = jsonPrimitiveMTWLV.dUI84();
        }
        return new LayoutComponent.Lottie(modifier, actions, jsonElement2, visibility, animation, strDUI88, analytics, dataProvider, transitionsField, str, zBooleanValue2, z10, fFloatValue, strDUI87, component, parseBindings(obj));
    }

    private final MaterialStyle parseMaterialStyle(JsonElement element) {
        String str;
        String str2;
        String str3;
        JsonPrimitive jsonPrimitiveMTWLV;
        Boolean boolOsx7Pl0E;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonPrimitive jsonPrimitiveMTWLV4;
        int iHashCode;
        JsonPrimitive jsonPrimitiveMTWLV5;
        JsonPrimitive jsonPrimitiveMTWLV6;
        String strDUI84;
        Integer numUTIfLNK0 = null;
        if (element == null || (element instanceof JsonNull)) {
            return null;
        }
        JsonPrimitive jsonPrimitive = element instanceof JsonPrimitive ? (JsonPrimitive) element : null;
        if (jsonPrimitive != null && (strDUI84 = Db.JQAVH.dUI84(jsonPrimitive)) != null) {
            if (Intrinsics.areEqual(strDUI84, "solid") || Intrinsics.areEqual(strDUI84, "glass")) {
                return new MaterialStyle(strDUI84, null, null, null, null, false, 62, null);
            }
            SprintLogger sprintLogger = SprintLogger.INSTANCE;
            SprintLogger.Level level = SprintLogger.Level.WARN;
            if (sprintLogger.isEnabled(level)) {
                sprintLogger.log(level, "LayoutParser", "materialStyle: unknown shorthand '" + strDUI84 + "'; falling back to solid");
            }
            return new MaterialStyle("solid", null, null, null, null, false, 62, null);
        }
        JsonObject jsonObject = element instanceof JsonObject ? (JsonObject) element : null;
        if (jsonObject == null) {
            return null;
        }
        JsonElement jsonElement = (JsonElement) jsonObject.get("type");
        String strDUI85 = (jsonElement == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement)) == null) ? null : Db.JQAVH.dUI84(jsonPrimitiveMTWLV6);
        if (Intrinsics.areEqual(strDUI85, "solid") || Intrinsics.areEqual(strDUI85, "glass")) {
            str = strDUI85;
        } else {
            if (strDUI85 != null) {
                SprintLogger sprintLogger2 = SprintLogger.INSTANCE;
                SprintLogger.Level level2 = SprintLogger.Level.WARN;
                if (sprintLogger2.isEnabled(level2)) {
                    sprintLogger2.log(level2, "LayoutParser", "materialStyle: unknown type '" + strDUI85 + "'; falling back to solid");
                }
            }
            str = "solid";
        }
        JsonElement jsonElement2 = (JsonElement) jsonObject.get(p497q7.SFMiYa.INSURANCE_VARIENT);
        String strDUI86 = (jsonElement2 == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement2)) == null) ? null : Db.JQAVH.dUI84(jsonPrimitiveMTWLV5);
        if (strDUI86 == null || ((iHashCode = strDUI86.hashCode()) == -873624358 ? strDUI86.equals("tinted") : iHashCode == 94746189 ? strDUI86.equals("clear") : iHashCode == 1086463900 && strDUI86.equals(FontDefaults.DEFAULT_FONT_WEIGHT))) {
            str2 = strDUI86;
        } else {
            SprintLogger sprintLogger3 = SprintLogger.INSTANCE;
            SprintLogger.Level level3 = SprintLogger.Level.WARN;
            if (sprintLogger3.isEnabled(level3)) {
                sprintLogger3.log(level3, "LayoutParser", "materialStyle: unknown variant '" + strDUI86 + "'; falling back to regular");
            }
            str2 = null;
        }
        JsonElement jsonElement3 = (JsonElement) jsonObject.get("shape");
        String strDUI87 = (jsonElement3 == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement3)) == null) ? null : Db.JQAVH.dUI84(jsonPrimitiveMTWLV4);
        if (Intrinsics.areEqual(strDUI87, "rect") || Intrinsics.areEqual(strDUI87, "capsule") || strDUI87 == null) {
            str3 = strDUI87;
        } else {
            SprintLogger sprintLogger4 = SprintLogger.INSTANCE;
            SprintLogger.Level level4 = SprintLogger.Level.WARN;
            if (sprintLogger4.isEnabled(level4)) {
                sprintLogger4.log(level4, "LayoutParser", "materialStyle: unknown shape '" + strDUI87 + "'; falling back to rect");
            }
            str3 = null;
        }
        JsonElement jsonElement4 = (JsonElement) jsonObject.get("tint");
        String strDUI88 = (jsonElement4 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement4)) == null) ? null : Db.JQAVH.dUI84(jsonPrimitiveMTWLV3);
        JsonElement jsonElement5 = (JsonElement) jsonObject.get("cornerRadius");
        if (jsonElement5 != null && (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement5)) != null) {
            numUTIfLNK0 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV2);
        }
        Integer num = numUTIfLNK0;
        JsonElement jsonElement6 = (JsonElement) jsonObject.get("interactive");
        return new MaterialStyle(str, str2, strDUI88, str3, num, (jsonElement6 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement6)) == null || (boolOsx7Pl0E = Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV)) == null) ? false : boolOsx7Pl0E.booleanValue());
    }

    /* JADX WARN: Code duplicated, block: B:66:0x01d9  */
    private final ComponentModifier parseModifier(JsonObject obj) {
        boolean z10;
        JsonPrimitive jsonPrimitiveMTWLV;
        Boolean boolOsx7Pl0E;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonPrimitive jsonPrimitiveMTWLV3;
        Boolean boolOsx7Pl0E2;
        JsonPrimitive jsonPrimitiveMTWLV4;
        Boolean boolOsx7Pl0E3;
        JsonPrimitive jsonPrimitiveMTWLV5;
        Boolean boolOsx7Pl0E4;
        JsonPrimitive jsonPrimitiveMTWLV6;
        Boolean boolOsx7Pl0E5;
        JsonPrimitive jsonPrimitiveMTWLV7;
        JsonPrimitive jsonPrimitiveMTWLV8;
        JsonPrimitive jsonPrimitiveMTWLV9;
        JsonPrimitive jsonPrimitiveMTWLV10;
        JsonPrimitive jsonPrimitiveMTWLV11;
        JsonPrimitive jsonPrimitiveMTWLV12;
        JsonPrimitive jsonPrimitiveMTWLV13;
        JsonPrimitive jsonPrimitiveMTWLV14;
        JsonPrimitive jsonPrimitiveMTWLV15;
        JsonPrimitive jsonPrimitiveMTWLV16;
        JsonPrimitive jsonPrimitiveMTWLV17;
        JsonPrimitive jsonPrimitiveMTWLV18;
        Boolean boolOsx7Pl0E6;
        JsonPrimitive jsonPrimitiveMTWLV19;
        Boolean boolOsx7Pl0E7;
        JsonPrimitive jsonPrimitiveMTWLV20;
        Boolean boolOsx7Pl0E8;
        JsonObject jsonObjectYxejkub;
        JsonObject jsonObjectYxejkub2;
        JsonObject jsonObjectYxejkub3;
        JsonObject jsonObject = obj;
        if (jsonObject == null) {
            return null;
        }
        JsonElement jsonElement = (JsonElement) jsonObject.get("base");
        if (jsonElement != null && (jsonObjectYxejkub3 = Db.JQAVH.yxejkub(jsonElement)) != null) {
            jsonObject = jsonObjectYxejkub3;
        }
        String colorValue$sprint_sdk_release = parseColorValue$sprint_sdk_release((JsonElement) jsonObject.get("background"));
        JsonElement jsonElement2 = (JsonElement) jsonObject.get("border");
        String colorValue$sprint_sdk_release2 = parseColorValue$sprint_sdk_release((jsonElement2 == null || (jsonObjectYxejkub2 = Db.JQAVH.yxejkub(jsonElement2)) == null) ? null : (JsonElement) jsonObjectYxejkub2.get("color"));
        JsonElement jsonElement3 = (JsonElement) jsonObject.get("shadow");
        String colorValue$sprint_sdk_release3 = parseColorValue$sprint_sdk_release((jsonElement3 == null || (jsonObjectYxejkub = Db.JQAVH.yxejkub(jsonElement3)) == null) ? null : (JsonElement) jsonObjectYxejkub.get("color"));
        GradientValues gradient = parseGradient((JsonElement) jsonObject.get("gradient"));
        List<String> colors = gradient != null ? gradient.getColors() : null;
        if (colors == null) {
            colors = CollectionsKt.emptyList();
        }
        Pair<Integer, String> modifier$parseOptionalDpField = parseModifier$parseOptionalDpField(jsonObject, "maxHeight");
        Integer numComponent1 = modifier$parseOptionalDpField.component1();
        String strComponent2 = modifier$parseOptionalDpField.component2();
        Pair<Integer, String> modifier$parseOptionalDpField2 = parseModifier$parseOptionalDpField(jsonObject, "minHeight");
        Integer numComponent2 = modifier$parseOptionalDpField2.component1();
        String strComponent3 = modifier$parseOptionalDpField2.component2();
        Pair<Integer, String> modifier$parseOptionalDpField3 = parseModifier$parseOptionalDpField(jsonObject, "defaultMinHeight");
        Integer numComponent3 = modifier$parseOptionalDpField3.component1();
        String strComponent4 = modifier$parseOptionalDpField3.component2();
        Pair<Integer, String> modifier$parseOptionalDpField4 = parseModifier$parseOptionalDpField(jsonObject, p497q7.SFMiYa.WIDTH);
        Integer numComponent4 = modifier$parseOptionalDpField4.component1();
        String strComponent5 = modifier$parseOptionalDpField4.component2();
        Pair<Integer, String> modifier$parseOptionalDpField5 = parseModifier$parseOptionalDpField(jsonObject, "height");
        Integer numComponent5 = modifier$parseOptionalDpField5.component1();
        String strComponent6 = modifier$parseOptionalDpField5.component2();
        Pair<Float, String> modifier$parseOptionalFloatField = parseModifier$parseOptionalFloatField(jsonObject, "alpha");
        Float fComponent1 = modifier$parseOptionalFloatField.component1();
        String strComponent7 = modifier$parseOptionalFloatField.component2();
        Pair<Integer, String> modifier$parseOptionalDpField6 = parseModifier$parseOptionalDpField(jsonObject, "offsetX");
        Integer numComponent6 = modifier$parseOptionalDpField6.component1();
        String strComponent8 = modifier$parseOptionalDpField6.component2();
        Pair<Integer, String> modifier$parseOptionalDpField7 = parseModifier$parseOptionalDpField(jsonObject, "offsetY");
        Integer numComponent7 = modifier$parseOptionalDpField7.component1();
        String strComponent9 = modifier$parseOptionalDpField7.component2();
        Pair<Float, String> modifier$parseOptionalFloatField2 = parseModifier$parseOptionalFloatField(jsonObject, "rotate");
        Float fComponent2 = modifier$parseOptionalFloatField2.component1();
        String strComponent10 = modifier$parseOptionalFloatField2.component2();
        Pair<Float, String> modifier$parseOptionalFloatField3 = parseModifier$parseOptionalFloatField(jsonObject, "scaleX");
        Float fComponent3 = modifier$parseOptionalFloatField3.component1();
        String strComponent11 = modifier$parseOptionalFloatField3.component2();
        Pair<Float, String> modifier$parseOptionalFloatField4 = parseModifier$parseOptionalFloatField(jsonObject, "scaleY");
        Float fComponent4 = modifier$parseOptionalFloatField4.component1();
        String strComponent12 = modifier$parseOptionalFloatField4.component2();
        PressFeedbackValues pressFeedback = parsePressFeedback((JsonElement) jsonObject.get("pressFeedback"));
        Map<String, String> modifierBindings = parseModifierBindings(jsonObject);
        if (modifierBindings != null || parseModifier$mayChangeColor(colorValue$sprint_sdk_release) || parseModifier$mayChangeColor(colorValue$sprint_sdk_release2)) {
            z10 = true;
        } else {
            if (parseModifier$mayChangeColor(pressFeedback != null ? pressFeedback.getColor() : null) || parseModifier$mayChangeColor(colorValue$sprint_sdk_release3)) {
                z10 = true;
            } else {
                List<String> list = colors;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it2 = list.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (parseModifier$mayChangeColor((String) it2.next())) {
                            }
                        } else if (strComponent2 != null && strComponent3 == null && strComponent4 == null && strComponent5 == null && strComponent6 == null && strComponent7 == null && strComponent8 == null && strComponent9 == null && strComponent10 == null && strComponent11 == null && strComponent12 == null) {
                            z10 = false;
                        }
                        z10 = true;
                    }
                } else if (strComponent2 != null) {
                    z10 = true;
                } else {
                    z10 = true;
                }
            }
        }
        JsonElement jsonElement4 = (JsonElement) jsonObject.get("fillMaxWidth");
        boolean zBooleanValue = (jsonElement4 == null || (jsonPrimitiveMTWLV20 = Db.JQAVH.mTWLV(jsonElement4)) == null || (boolOsx7Pl0E8 = Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV20)) == null) ? false : boolOsx7Pl0E8.booleanValue();
        JsonElement jsonElement5 = (JsonElement) jsonObject.get("fillMaxHeight");
        boolean zBooleanValue2 = (jsonElement5 == null || (jsonPrimitiveMTWLV19 = Db.JQAVH.mTWLV(jsonElement5)) == null || (boolOsx7Pl0E7 = Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV19)) == null) ? false : boolOsx7Pl0E7.booleanValue();
        JsonElement jsonElement6 = (JsonElement) jsonObject.get("fillMaxSize");
        boolean zBooleanValue3 = (jsonElement6 == null || (jsonPrimitiveMTWLV18 = Db.JQAVH.mTWLV(jsonElement6)) == null || (boolOsx7Pl0E6 = Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV18)) == null) ? false : boolOsx7Pl0E6.booleanValue();
        JsonElement jsonElement7 = (JsonElement) jsonObject.get("widthPercent");
        Float fQLLw0g = (jsonElement7 == null || (jsonPrimitiveMTWLV17 = Db.JQAVH.mTWLV(jsonElement7)) == null) ? null : Db.JQAVH.qLLw0g(jsonPrimitiveMTWLV17);
        JsonElement jsonElement8 = (JsonElement) jsonObject.get("heightPercent");
        Float fQLLw0g2 = (jsonElement8 == null || (jsonPrimitiveMTWLV16 = Db.JQAVH.mTWLV(jsonElement8)) == null) ? null : Db.JQAVH.qLLw0g(jsonPrimitiveMTWLV16);
        JsonElement jsonElement9 = (JsonElement) jsonObject.get("size");
        Integer numUTIfLNK0 = (jsonElement9 == null || (jsonPrimitiveMTWLV15 = Db.JQAVH.mTWLV(jsonElement9)) == null) ? null : Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV15);
        Float f10 = fQLLw0g2;
        JsonElement jsonElement10 = (JsonElement) jsonObject.get("weight");
        Float fQLLw0g3 = (jsonElement10 == null || (jsonPrimitiveMTWLV14 = Db.JQAVH.mTWLV(jsonElement10)) == null) ? null : Db.JQAVH.qLLw0g(jsonPrimitiveMTWLV14);
        PaddingValues padding = parsePadding((JsonElement) jsonObject.get("padding"));
        PaddingValues padding2 = parsePadding((JsonElement) jsonObject.get("margin"));
        JsonElement jsonElement11 = (JsonElement) jsonObject.get("cornerRadius");
        Integer numUTIfLNK1 = (jsonElement11 == null || (jsonPrimitiveMTWLV13 = Db.JQAVH.mTWLV(jsonElement11)) == null) ? null : Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV13);
        JsonElement jsonElement12 = (JsonElement) jsonObject.get("cornerRadiusTopStart");
        Integer numUTIfLNK2 = (jsonElement12 == null || (jsonPrimitiveMTWLV12 = Db.JQAVH.mTWLV(jsonElement12)) == null) ? null : Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV12);
        JsonElement jsonElement13 = (JsonElement) jsonObject.get("cornerRadiusTopEnd");
        Integer numUTIfLNK3 = (jsonElement13 == null || (jsonPrimitiveMTWLV11 = Db.JQAVH.mTWLV(jsonElement13)) == null) ? null : Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV11);
        JsonElement jsonElement14 = (JsonElement) jsonObject.get("cornerRadiusBottomStart");
        Integer numUTIfLNK4 = (jsonElement14 == null || (jsonPrimitiveMTWLV10 = Db.JQAVH.mTWLV(jsonElement14)) == null) ? null : Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV10);
        JsonElement jsonElement15 = (JsonElement) jsonObject.get("cornerRadiusBottomEnd");
        Integer numUTIfLNK5 = (jsonElement15 == null || (jsonPrimitiveMTWLV9 = Db.JQAVH.mTWLV(jsonElement15)) == null) ? null : Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV9);
        BorderValues border = parseBorder((JsonElement) jsonObject.get("border"));
        JsonElement jsonElement16 = (JsonElement) jsonObject.get("clickId");
        String strDUI84 = (jsonElement16 == null || (jsonPrimitiveMTWLV8 = Db.JQAVH.mTWLV(jsonElement16)) == null) ? null : jsonPrimitiveMTWLV8.dUI84();
        JsonElement jsonElement17 = (JsonElement) jsonObject.get("shadow");
        ShadowValues shadow = parseShadow(jsonElement17 != null ? Db.JQAVH.yxejkub(jsonElement17) : null);
        JsonElement jsonElement18 = (JsonElement) jsonObject.get("aspectRatio");
        Float fQLLw0g4 = (jsonElement18 == null || (jsonPrimitiveMTWLV7 = Db.JQAVH.mTWLV(jsonElement18)) == null) ? null : Db.JQAVH.qLLw0g(jsonPrimitiveMTWLV7);
        JsonElement jsonElement19 = (JsonElement) jsonObject.get("wrapContentWidth");
        boolean zBooleanValue4 = (jsonElement19 == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement19)) == null || (boolOsx7Pl0E5 = Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV6)) == null) ? false : boolOsx7Pl0E5.booleanValue();
        JsonElement jsonElement20 = (JsonElement) jsonObject.get("wrapContentHeight");
        boolean zBooleanValue5 = (jsonElement20 == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement20)) == null || (boolOsx7Pl0E4 = Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV5)) == null) ? false : boolOsx7Pl0E4.booleanValue();
        JsonElement jsonElement21 = (JsonElement) jsonObject.get("wrapContentSize");
        boolean zBooleanValue6 = (jsonElement21 == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement21)) == null || (boolOsx7Pl0E3 = Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV4)) == null) ? false : boolOsx7Pl0E3.booleanValue();
        String modifier$primContent = parseModifier$primContent(jsonObject, "align");
        JsonElement jsonElement22 = (JsonElement) jsonObject.get("matchParentSize");
        boolean zBooleanValue7 = (jsonElement22 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement22)) == null || (boolOsx7Pl0E2 = Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV3)) == null) ? false : boolOsx7Pl0E2.booleanValue();
        JsonElement jsonElement23 = (JsonElement) jsonObject.get("zIndex");
        Float fQLLw0g5 = (jsonElement23 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement23)) == null) ? null : Db.JQAVH.qLLw0g(jsonPrimitiveMTWLV2);
        JsonElement jsonElement24 = (JsonElement) jsonObject.get("clipToBounds");
        return new ComponentModifier(zBooleanValue, zBooleanValue2, zBooleanValue3, fQLLw0g, f10, numComponent4, strComponent5, numComponent5, strComponent6, numComponent1, strComponent2, numComponent2, strComponent3, numComponent3, strComponent4, numUTIfLNK0, fQLLw0g3, padding, padding2, colorValue$sprint_sdk_release, gradient, numUTIfLNK1, numUTIfLNK2, numUTIfLNK3, numUTIfLNK4, numUTIfLNK5, border, strDUI84, fComponent1, strComponent7, shadow, parseMaterialStyle((JsonElement) jsonObject.get("materialStyle")), fQLLw0g4, zBooleanValue4, zBooleanValue5, zBooleanValue6, numComponent6, strComponent8, numComponent7, strComponent9, fComponent2, strComponent10, fComponent3, strComponent11, fComponent4, strComponent12, modifier$primContent, zBooleanValue7, fQLLw0g5, (jsonElement24 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement24)) == null || (boolOsx7Pl0E = Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV)) == null) ? false : boolOsx7Pl0E.booleanValue(), pressFeedback, z10, modifierBindings);
    }

    private static final boolean parseModifier$mayBind(String str) {
        return (str == null || str.length() == 0 || (!StringsKt.contains$default((CharSequence) str, '{', false, 2, (Object) null) && !StringsKt.startsWith$default(str, "$", false, 2, (Object) null))) ? false : true;
    }

    private static final boolean parseModifier$mayChangeColor(String str) {
        if (parseModifier$mayBind(str)) {
            return true;
        }
        return (str == null || str.length() == 0 || !StringsKt.contains$default((CharSequence) str, (CharSequence) SprintColorDelegateKt.COLOR_TOKEN_PREFIX, false, 2, (Object) null)) ? false : true;
    }

    private static final Pair<Integer, String> parseModifier$parseOptionalDpField(JsonObject jsonObject, String str) {
        JsonElement jsonElement = (JsonElement) jsonObject.get(str);
        if (jsonElement == null) {
            return TuplesKt.to(null, null);
        }
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive == null) {
            return TuplesKt.to(null, null);
        }
        if (!jsonPrimitive.qLLw0g()) {
            Integer numUTIfLNK0 = Db.JQAVH.uTIfLNK0(jsonPrimitive);
            if (numUTIfLNK0 == null) {
                Double dRjljd6i = Db.JQAVH.rjljd6i(jsonPrimitive);
                numUTIfLNK0 = dRjljd6i != null ? Integer.valueOf((int) dRjljd6i.doubleValue()) : null;
            }
            return numUTIfLNK0 != null ? TuplesKt.to(numUTIfLNK0, null) : TuplesKt.to(null, null);
        }
        String strDUI84 = jsonPrimitive.dUI84();
        if (parseModifier$mayBind(strDUI84)) {
            return TuplesKt.to(null, strDUI84);
        }
        Integer intOrNull = StringsKt.toIntOrNull(strDUI84);
        if (intOrNull == null) {
            Double doubleOrNull = StringsKt.toDoubleOrNull(strDUI84);
            intOrNull = doubleOrNull != null ? Integer.valueOf((int) doubleOrNull.doubleValue()) : null;
        }
        return TuplesKt.to(intOrNull, null);
    }

    private static final Pair<Float, String> parseModifier$parseOptionalFloatField(JsonObject jsonObject, String str) {
        JsonElement jsonElement = (JsonElement) jsonObject.get(str);
        if (jsonElement == null) {
            return TuplesKt.to(null, null);
        }
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive == null) {
            return TuplesKt.to(null, null);
        }
        if (jsonPrimitive.qLLw0g()) {
            String strDUI84 = jsonPrimitive.dUI84();
            return parseModifier$mayBind(strDUI84) ? TuplesKt.to(null, strDUI84) : TuplesKt.to(StringsKt.toFloatOrNull(strDUI84), null);
        }
        Float fQLLw0g = Db.JQAVH.qLLw0g(jsonPrimitive);
        if (fQLLw0g == null) {
            Double dRjljd6i = Db.JQAVH.rjljd6i(jsonPrimitive);
            fQLLw0g = dRjljd6i != null ? Float.valueOf((float) dRjljd6i.doubleValue()) : null;
        }
        return fQLLw0g != null ? TuplesKt.to(fQLLw0g, null) : TuplesKt.to(null, null);
    }

    private static final String parseModifier$primContent(JsonObject jsonObject, String str) {
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonElement jsonElement = (JsonElement) jsonObject.get(str);
        if (jsonElement != null && (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement)) != null) {
            if (!jsonPrimitiveMTWLV.qLLw0g()) {
                jsonPrimitiveMTWLV = null;
            }
            if (jsonPrimitiveMTWLV != null) {
                return jsonPrimitiveMTWLV.dUI84();
            }
        }
        return null;
    }

    private final Map<String, String> parseModifierBindings(JsonObject baseObj) {
        JsonPrimitive jsonPrimitive = null;
        LinkedHashMap linkedHashMap = null;
        for (String str : MODIFIER_BIND_KEYS) {
            JsonPrimitive jsonPrimitiveResolveDottedPrimitive = resolveDottedPrimitive(baseObj, str);
            if (jsonPrimitiveResolveDottedPrimitive != null && jsonPrimitiveResolveDottedPrimitive.qLLw0g() && mayBindToken(jsonPrimitiveResolveDottedPrimitive.dUI84())) {
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap();
                }
                linkedHashMap.put(str, jsonPrimitiveResolveDottedPrimitive.dUI84());
            }
        }
        Object obj = baseObj.get("pressFeedback");
        JsonPrimitive jsonPrimitive2 = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive2 != null) {
            if (jsonPrimitive2.qLLw0g() && INSTANCE.mayBindToken(jsonPrimitive2.dUI84())) {
                jsonPrimitive = jsonPrimitive2;
            }
            if (jsonPrimitive != null) {
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap();
                }
                linkedHashMap.put("pressFeedback.type", jsonPrimitive.dUI84());
            }
        }
        return linkedHashMap;
    }

    private final NudgeConfig parseNudgeConfig(JsonElement element) {
        LayoutComponent component;
        String strDUI84;
        JsonObject jsonObjectYxejkub;
        List listEmptyList;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonElement jsonElement2;
        JsonArray jsonArrayUYRSwDm;
        String lowerCase;
        JsonElement jsonElement3;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonElement jsonElement4;
        JsonPrimitive jsonPrimitiveMTWLV3;
        if (element != null && (element instanceof JsonObject)) {
            JsonObject jsonObject = (JsonObject) element;
            JsonElement jsonElement5 = (JsonElement) jsonObject.get("title");
            JsonPrimitive jsonPrimitiveMTWLV4 = jsonElement5 != null ? Db.JQAVH.mTWLV(jsonElement5) : null;
            if (jsonPrimitiveMTWLV4 != null && jsonPrimitiveMTWLV4.qLLw0g()) {
                SimpleNudgeSpec simpleNudgeSpec = parseSimpleNudgeSpec(jsonObject);
                if (simpleNudgeSpec == null) {
                    return null;
                }
                return new NudgeConfig.Simple(simpleNudgeSpec);
            }
            JsonElement jsonElement6 = (JsonElement) jsonObject.get("content");
            if (jsonElement6 == null || !(jsonElement6 instanceof JsonObject) || (component = parseComponent((JsonObject) jsonElement6)) == null) {
                return null;
            }
            JsonElement jsonElement7 = (JsonElement) jsonObject.get("appearance");
            JsonObject jsonObjectYxejkub2 = jsonElement7 != null ? Db.JQAVH.yxejkub(jsonElement7) : null;
            if (jsonObjectYxejkub2 == null || (jsonElement4 = (JsonElement) jsonObjectYxejkub2.get("showOn")) == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement4)) == null || (strDUI84 = jsonPrimitiveMTWLV3.dUI84()) == null) {
                strDUI84 = "long_press";
            }
            NudgeAppearanceConfig nudgeAppearanceConfig = new NudgeAppearanceConfig(strDUI84, (jsonObjectYxejkub2 == null || (jsonElement3 = (JsonElement) jsonObjectYxejkub2.get("showWhen")) == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement3)) == null) ? null : jsonPrimitiveMTWLV2.dUI84());
            JsonElement jsonElement8 = (JsonElement) jsonObject.get("dismissConfig");
            if (jsonElement8 == null || (jsonObjectYxejkub = Db.JQAVH.yxejkub(jsonElement8)) == null) {
                JsonElement jsonElement9 = (JsonElement) jsonObject.get("dismiss");
                jsonObjectYxejkub = jsonElement9 != null ? Db.JQAVH.yxejkub(jsonElement9) : null;
            }
            if (jsonObjectYxejkub == null || (jsonElement2 = (JsonElement) jsonObjectYxejkub.get("on")) == null || (jsonArrayUYRSwDm = Db.JQAVH.uYRSwDm(jsonElement2)) == null) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                listEmptyList = new ArrayList();
                Iterator<JsonElement> it2 = jsonArrayUYRSwDm.iterator();
                while (it2.hasNext()) {
                    String strDUI85 = Db.JQAVH.dUI84(Db.JQAVH.mTWLV(it2.next()));
                    if (strDUI85 != null) {
                        lowerCase = strDUI85.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    } else {
                        lowerCase = null;
                    }
                    if (lowerCase != null) {
                        listEmptyList.add(lowerCase);
                    }
                }
            }
            NudgeDismissConfig nudgeDismissConfig = new NudgeDismissConfig((jsonObjectYxejkub == null || (jsonElement = (JsonElement) jsonObjectYxejkub.get("afterMs")) == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement)) == null) ? null : Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV), listEmptyList);
            JsonElement jsonElement10 = (JsonElement) jsonObject.get("eventActions");
            JsonElement jsonElement11 = (JsonElement) jsonObject.get("analytics");
            return new NudgeConfig.Rich(component, nudgeAppearanceConfig, nudgeDismissConfig, jsonElement10, parseAnalytics(jsonElement11 != null ? Db.JQAVH.yxejkub(jsonElement11) : null));
        }
        return null;
    }

    private final PaddingValues parsePadding(JsonElement element) {
        Integer num;
        JsonPrimitive jsonPrimitiveMTWLV;
        Integer num2;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonPrimitive jsonPrimitiveMTWLV5;
        JsonPrimitive jsonPrimitiveMTWLV6;
        JsonPrimitive jsonPrimitiveMTWLV7;
        JsonPrimitive jsonPrimitiveMTWLV8;
        JsonPrimitive jsonPrimitiveMTWLV9;
        Integer numUTIfLNK0 = null;
        if (element == null) {
            return null;
        }
        if (element instanceof JsonPrimitive) {
            return new PaddingValues(Db.JQAVH.uTIfLNK0((JsonPrimitive) element), null, null, null, null, null, null, 126, null);
        }
        if (!(element instanceof JsonObject)) {
            return null;
        }
        JsonObject jsonObject = (JsonObject) element;
        JsonElement jsonElement = (JsonElement) jsonObject.get("all");
        Integer numUTIfLNK1 = (jsonElement == null || (jsonPrimitiveMTWLV9 = Db.JQAVH.mTWLV(jsonElement)) == null) ? null : Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV9);
        JsonElement jsonElement2 = (JsonElement) jsonObject.get("start");
        if (jsonElement2 == null || (jsonPrimitiveMTWLV8 = Db.JQAVH.mTWLV(jsonElement2)) == null || (numUTIfLNK0 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV8)) == null) {
            JsonElement jsonElement3 = (JsonElement) jsonObject.get(SFConstants.LEFT);
            if (jsonElement3 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement3)) == null) {
                num = null;
            } else {
                Integer numUTIfLNK2 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV);
                num = numUTIfLNK2;
            }
        } else {
            num = numUTIfLNK2;
        }
        JsonElement jsonElement4 = (JsonElement) jsonObject.get(SFConstants.TOP);
        Integer numUTIfLNK3 = (jsonElement4 == null || (jsonPrimitiveMTWLV7 = Db.JQAVH.mTWLV(jsonElement4)) == null) ? null : Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV7);
        JsonElement jsonElement5 = (JsonElement) jsonObject.get("end");
        if (jsonElement5 == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement5)) == null || (numUTIfLNK0 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV6)) == null) {
            JsonElement jsonElement6 = (JsonElement) jsonObject.get(SFConstants.RIGHT);
            if (jsonElement6 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement6)) == null) {
                num2 = null;
            } else {
                Integer numUTIfLNK4 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV2);
                num2 = numUTIfLNK4;
            }
        } else {
            num2 = numUTIfLNK4;
        }
        JsonElement jsonElement7 = (JsonElement) jsonObject.get("bottom");
        Integer numUTIfLNK5 = (jsonElement7 == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement7)) == null) ? null : Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV5);
        JsonElement jsonElement8 = (JsonElement) jsonObject.get("horizontal");
        Integer numUTIfLNK6 = (jsonElement8 == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement8)) == null) ? null : Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV4);
        JsonElement jsonElement9 = (JsonElement) jsonObject.get("vertical");
        if (jsonElement9 != null && (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement9)) != null) {
            numUTIfLNK0 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV3);
        }
        return new PaddingValues(numUTIfLNK1, num, numUTIfLNK3, num2, numUTIfLNK5, numUTIfLNK6, numUTIfLNK0);
    }

    private final LayoutComponent.PaginationConfig parsePagination(JsonObject obj) {
        String strDUI84;
        String strDUI85;
        String strDUI86;
        String strDUI87;
        String strDUI88;
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonObject jsonObjectYxejkub;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonPrimitive jsonPrimitiveMTWLV5;
        String strDUI89;
        JsonPrimitive jsonPrimitiveMTWLV6;
        JsonPrimitive jsonPrimitiveMTWLV7;
        JsonPrimitive jsonPrimitiveMTWLV8;
        JsonPrimitive jsonPrimitiveMTWLV9;
        Integer numUTIfLNK0;
        LayoutComponent component = null;
        if (obj == null) {
            return null;
        }
        JsonElement jsonElement = (JsonElement) obj.get("prefetchDistance");
        int iIntValue = (jsonElement == null || (jsonPrimitiveMTWLV9 = Db.JQAVH.mTWLV(jsonElement)) == null || (numUTIfLNK0 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV9)) == null) ? 3 : numUTIfLNK0.intValue();
        JsonElement jsonElement2 = (JsonElement) obj.get(CJRConstants.PAGE_SIZE);
        Integer numUTIfLNK1 = (jsonElement2 == null || (jsonPrimitiveMTWLV8 = Db.JQAVH.mTWLV(jsonElement2)) == null) ? null : Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV8);
        JsonElement jsonElement3 = (JsonElement) obj.get("method");
        String strDUI810 = (jsonElement3 == null || (jsonPrimitiveMTWLV7 = Db.JQAVH.mTWLV(jsonElement3)) == null) ? null : jsonPrimitiveMTWLV7.dUI84();
        JsonElement jsonElement4 = (JsonElement) obj.get("cursorArg");
        if (jsonElement4 == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement4)) == null || (strDUI84 = jsonPrimitiveMTWLV6.dUI84()) == null) {
            strDUI84 = "cursor";
        }
        String str = strDUI84;
        JsonElement jsonElement5 = (JsonElement) obj.get("pageSizeArg");
        String str2 = (jsonElement5 == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement5)) == null || (strDUI89 = jsonPrimitiveMTWLV5.dUI84()) == null) ? CJRConstants.PAGE_SIZE : strDUI89;
        JsonElement jsonElement6 = (JsonElement) obj.get("itemsField");
        if (jsonElement6 == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement6)) == null || (strDUI85 = jsonPrimitiveMTWLV4.dUI84()) == null) {
            strDUI85 = "items";
        }
        String str3 = strDUI85;
        JsonElement jsonElement7 = (JsonElement) obj.get("nextCursorField");
        if (jsonElement7 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement7)) == null || (strDUI86 = jsonPrimitiveMTWLV3.dUI84()) == null) {
            strDUI86 = "nextCursor";
        }
        String str4 = strDUI86;
        JsonElement jsonElement8 = (JsonElement) obj.get("hasMoreField");
        if (jsonElement8 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement8)) == null || (strDUI87 = jsonPrimitiveMTWLV2.dUI84()) == null) {
            strDUI87 = "hasMore";
        }
        String str5 = strDUI87;
        JsonElement jsonElement9 = (JsonElement) obj.get("loadingFooter");
        if (jsonElement9 != null && (jsonObjectYxejkub = Db.JQAVH.yxejkub(jsonElement9)) != null) {
            component = INSTANCE.parseComponent(jsonObjectYxejkub);
        }
        LayoutComponent layoutComponent = component;
        JsonElement jsonElement10 = (JsonElement) obj.get("mode");
        if (jsonElement10 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement10)) == null || (strDUI88 = jsonPrimitiveMTWLV.dUI84()) == null) {
            strDUI88 = "auto";
        }
        return new LayoutComponent.PaginationConfig(iIntValue, numUTIfLNK1, strDUI810, str, str2, str3, str4, str5, layoutComponent, strDUI88);
    }

    private final ParentContextValues parseParentContext(JsonElement element) {
        Integer numUTIfLNK0;
        Integer numUTIfLNK1;
        String strDUI84;
        if (element == null) {
            return null;
        }
        String str = "";
        int iIntValue = 0;
        int iIntValue2 = 1;
        if (element instanceof JsonPrimitive) {
            String strDUI85 = Db.JQAVH.dUI84((JsonPrimitive) element);
            String string = strDUI85 != null ? StringsKt.trim((CharSequence) strDUI85).toString() : null;
            if (string != null) {
                str = string;
            }
        } else {
            if (!(element instanceof JsonObject)) {
                return null;
            }
            JsonObject jsonObject = (JsonObject) element;
            Object obj = jsonObject.get(TooltipItemAddressModel.TYPE_ITEM);
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            String string2 = (jsonPrimitive == null || (strDUI84 = Db.JQAVH.dUI84(jsonPrimitive)) == null) ? null : StringsKt.trim((CharSequence) strDUI84).toString();
            str = string2 != null ? string2 : "";
            Object obj2 = jsonObject.get("index");
            JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
            if (jsonPrimitive2 != null && (numUTIfLNK1 = Db.JQAVH.uTIfLNK0(jsonPrimitive2)) != null) {
                iIntValue = numUTIfLNK1.intValue();
            }
            Object obj3 = jsonObject.get("count");
            JsonPrimitive jsonPrimitive3 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
            if (jsonPrimitive3 != null && (numUTIfLNK0 = Db.JQAVH.uTIfLNK0(jsonPrimitive3)) != null) {
                iIntValue2 = numUTIfLNK0.intValue();
            }
        }
        if (str.length() == 0) {
            return null;
        }
        return new ParentContextValues(str, iIntValue, iIntValue2);
    }

    private final String parsePlatformAssetName(JsonElement el2) {
        JsonPrimitive jsonPrimitiveMTWLV;
        if (el2 == null) {
            return null;
        }
        if (!(el2 instanceof JsonObject)) {
            return Db.JQAVH.mTWLV(el2).dUI84();
        }
        JsonElement jsonElement = (JsonElement) ((JsonObject) el2).get(PlatformAssetKey_androidKt.getCurrentPlatformAssetKey());
        if (jsonElement == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement)) == null) {
            return null;
        }
        return jsonPrimitiveMTWLV.dUI84();
    }

    private final String parsePlatformString(JsonElement el2) {
        JsonPrimitive jsonPrimitiveMTWLV;
        if (el2 == null) {
            return null;
        }
        if (!(el2 instanceof JsonObject)) {
            return Db.JQAVH.dUI84(Db.JQAVH.mTWLV(el2));
        }
        JsonObject jsonObject = (JsonObject) el2;
        JsonElement jsonElement = (JsonElement) jsonObject.get(PlatformAssetKey_androidKt.getCurrentPlatformAssetKey());
        if (jsonElement == null) {
            jsonElement = (JsonElement) CollectionsKt.firstOrNull(jsonObject.values());
        }
        if (jsonElement == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement)) == null) {
            return null;
        }
        return Db.JQAVH.dUI84(jsonPrimitiveMTWLV);
    }

    private final PressFeedbackValues parsePressFeedback(JsonElement element) {
        JsonPrimitive jsonPrimitiveMTWLV;
        Boolean boolOsx7Pl0E;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonPrimitive jsonPrimitiveMTWLV3;
        Boolean boolOsx7Pl0E2;
        String strDUI84 = null;
        if (element == null || (element instanceof JsonNull)) {
            return null;
        }
        JsonPrimitive jsonPrimitive = element instanceof JsonPrimitive ? (JsonPrimitive) element : null;
        if (jsonPrimitive == null) {
            JsonObject jsonObject = element instanceof JsonObject ? (JsonObject) element : null;
            if (jsonObject == null) {
                return null;
            }
            JsonElement jsonElement = (JsonElement) jsonObject.get(p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON);
            boolean zBooleanValue = (jsonElement == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement)) == null || (boolOsx7Pl0E2 = Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV3)) == null) ? true : boolOsx7Pl0E2.booleanValue();
            PressFeedbackType.Companion companion = PressFeedbackType.INSTANCE;
            JsonElement jsonElement2 = (JsonElement) jsonObject.get("type");
            if (jsonElement2 != null && (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement2)) != null) {
                strDUI84 = Db.JQAVH.dUI84(jsonPrimitiveMTWLV2);
            }
            PressFeedbackType pressFeedbackTypeFromJson = companion.fromJson(strDUI84);
            String colorValue$sprint_sdk_release = parseColorValue$sprint_sdk_release((JsonElement) jsonObject.get("color"));
            AndroidPressFeedbackValues androidPressFeedback = parseAndroidPressFeedback((JsonElement) jsonObject.get("android"));
            JsonElement jsonElement3 = (JsonElement) jsonObject.get("respondsToAncestor");
            return new PressFeedbackValues(zBooleanValue, pressFeedbackTypeFromJson, colorValue$sprint_sdk_release, androidPressFeedback, (jsonElement3 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement3)) == null || (boolOsx7Pl0E = Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV)) == null) ? false : boolOsx7Pl0E.booleanValue());
        }
        Boolean boolOsx7Pl0E3 = Db.JQAVH.osx7Pl0E(jsonPrimitive);
        if (boolOsx7Pl0E3 != null) {
            return new PressFeedbackValues(boolOsx7Pl0E3.booleanValue(), null, null, null, false, 30, null);
        }
        if (jsonPrimitive.qLLw0g()) {
            PressFeedbackType pressFeedbackTypeFromJson2 = PressFeedbackType.INSTANCE.fromJson(jsonPrimitive.dUI84());
            if (pressFeedbackTypeFromJson2 != null) {
                return new PressFeedbackValues(false, pressFeedbackTypeFromJson2, null, null, false, 29, null);
            }
            if (INSTANCE.mayBindToken(jsonPrimitive.dUI84())) {
                return new PressFeedbackValues(false, null, null, null, false, 31, null);
            }
        }
        SprintLogger sprintLogger = SprintLogger.INSTANCE;
        SprintLogger.Level level = SprintLogger.Level.WARN;
        if (sprintLogger.isEnabled(level)) {
            sprintLogger.log(level, "LayoutParser", "pressFeedback: expected a boolean, a role name or an object, got '" + jsonPrimitive.dUI84() + "'; ignoring");
        }
        return null;
    }

    private final LayoutComponent.RefNode parseRefNode(JsonObject obj) {
        String strDUI84;
        JsonPrimitive jsonPrimitiveMTWLV;
        String strDUI85;
        JsonElement jsonElement = (JsonElement) obj.get("$ref");
        String string = (jsonElement == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement)) == null || (strDUI85 = Db.JQAVH.dUI84(jsonPrimitiveMTWLV)) == null) ? null : StringsKt.trim((CharSequence) strDUI85).toString();
        if (string != null && string.length() != 0) {
            List listSplit$default = StringsKt.split$default((CharSequence) string, new String[]{"/"}, false, 2, 2, (Object) null);
            if (listSplit$default.size() == 2 && !StringsKt.isBlank((CharSequence) listSplit$default.get(0)) && !StringsKt.isBlank((CharSequence) listSplit$default.get(1))) {
                String str = (String) listSplit$default.get(0);
                String str2 = (String) listSplit$default.get(1);
                Object obj2 = obj.get("props");
                JsonObject jsonObject = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
                Object obj3 = obj.get("on");
                JsonObject jsonObject2 = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
                Object obj4 = obj.get(OCCURRENCE_KEY);
                JsonPrimitive jsonPrimitive = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
                if (jsonPrimitive == null || (strDUI84 = Db.JQAVH.dUI84(jsonPrimitive)) == null) {
                    strDUI84 = "ref-" + UStringsKt.m1795toStringJSWoG40(ULong.m603constructorimpl(Random.INSTANCE.nextLong()), 36);
                }
                return new LayoutComponent.RefNode(null, null, null, null, null, null, null, null, str, str2, jsonObject, jsonObject2, strDUI84, 255, null);
            }
        }
        return null;
    }

    private final LayoutComponent.RichText parseRichText(JsonObject obj) {
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonPrimitive jsonPrimitiveMTWLV5;
        JsonPrimitive jsonPrimitiveMTWLV6;
        JsonPrimitive jsonPrimitiveMTWLV7;
        JsonElement jsonElement = (JsonElement) obj.get("modifier");
        ComponentModifier modifier = parseModifier(jsonElement != null ? Db.JQAVH.yxejkub(jsonElement) : null);
        List<JsonElement> actions = parseActions((JsonElement) obj.get("actions"));
        JsonElement jsonElement2 = (JsonElement) obj.get("eventActions");
        JsonElement jsonElement3 = (JsonElement) obj.get("visibility");
        VisibilityConfig visibility = parseVisibility(jsonElement3 != null ? Db.JQAVH.yxejkub(jsonElement3) : null);
        JsonElement jsonElement4 = (JsonElement) obj.get("animation");
        AnimationConfig animation = parseAnimation(jsonElement4 != null ? Db.JQAVH.yxejkub(jsonElement4) : null);
        JsonElement jsonElement5 = (JsonElement) obj.get("id");
        String strDUI84 = (jsonElement5 == null || (jsonPrimitiveMTWLV7 = Db.JQAVH.mTWLV(jsonElement5)) == null) ? null : jsonPrimitiveMTWLV7.dUI84();
        JsonElement jsonElement6 = (JsonElement) obj.get("analytics");
        AnalyticsConfig analytics = parseAnalytics(jsonElement6 != null ? Db.JQAVH.yxejkub(jsonElement6) : null);
        JsonElement jsonElement7 = (JsonElement) obj.get("dataProvider");
        DataProviderConfig dataProvider = parseDataProvider(jsonElement7 != null ? Db.JQAVH.yxejkub(jsonElement7) : null);
        TransitionList transitionsField = parseTransitionsField(obj);
        NudgeConfig nudgeConfig = parseNudgeConfig((JsonElement) obj.get("nudge"));
        List<RichTextSpan> richTextSpans = parseRichTextSpans((JsonElement) obj.get("spans"));
        JsonElement jsonElement8 = (JsonElement) obj.get("textAlign");
        String strDUI85 = (jsonElement8 == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement8)) == null) ? null : jsonPrimitiveMTWLV6.dUI84();
        JsonElement jsonElement9 = (JsonElement) obj.get("maxLines");
        Integer numUTIfLNK0 = (jsonElement9 == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement9)) == null) ? null : Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV5);
        JsonElement jsonElement10 = (JsonElement) obj.get("overflow");
        String strDUI86 = (jsonElement10 == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement10)) == null) ? null : jsonPrimitiveMTWLV4.dUI84();
        String platformString = parsePlatformString((JsonElement) obj.get("content"));
        String platformString2 = parsePlatformString((JsonElement) obj.get("markup"));
        String colorValue$sprint_sdk_release = parseColorValue$sprint_sdk_release((JsonElement) obj.get("baseColor"));
        JsonElement jsonElement11 = (JsonElement) obj.get("baseFontSize");
        Integer numUTIfLNK1 = (jsonElement11 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement11)) == null) ? null : Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV3);
        JsonElement jsonElement12 = (JsonElement) obj.get("baseFontWeight");
        String strDUI87 = (jsonElement12 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement12)) == null) ? null : jsonPrimitiveMTWLV2.dUI84();
        String colorValue$sprint_sdk_release2 = parseColorValue$sprint_sdk_release((JsonElement) obj.get("linkColor"));
        JsonElement jsonElement13 = (JsonElement) obj.get("linkFontWeight");
        return new LayoutComponent.RichText(modifier, actions, jsonElement2, visibility, animation, strDUI84, analytics, dataProvider, transitionsField, nudgeConfig, richTextSpans, strDUI85, numUTIfLNK0, strDUI86, platformString, platformString2, colorValue$sprint_sdk_release, numUTIfLNK1, strDUI87, colorValue$sprint_sdk_release2, (jsonElement13 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement13)) == null) ? null : jsonPrimitiveMTWLV.dUI84(), (JsonElement) obj.get("spanActions"), parseBindings(obj));
    }

    /* JADX WARN: Code duplicated, block: B:112:0x01a5  */
    private final LayoutComponent.Rive parseRive(JsonObject obj) {
        Map map;
        Map map2;
        Map map3;
        ArrayList arrayList;
        String strDUI84;
        boolean zBooleanValue;
        JsonPrimitive jsonPrimitiveMTWLV;
        String strDUI85;
        JsonPrimitive jsonPrimitiveMTWLV2;
        String strDUI86;
        Boolean booleanStrictOrNull;
        JsonPrimitive jsonPrimitiveMTWLV3;
        String strDUI87;
        Boolean booleanStrictOrNull2;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonPrimitive jsonPrimitiveMTWLV5;
        JsonPrimitive jsonPrimitiveMTWLV6;
        JsonPrimitive jsonPrimitiveMTWLV7;
        JsonPrimitive jsonPrimitiveMTWLV8;
        String strDUI88;
        String strDUI89;
        String strDUI810;
        Object obj2 = obj.get("inputs");
        Boolean booleanStrictOrNull3 = null;
        JsonObject jsonObject = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
        if (jsonObject != null) {
            Set<Map.Entry<String, JsonElement>> setEntrySet = jsonObject.entrySet();
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it2 = setEntrySet.iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                String str = (String) entry.getKey();
                JsonElement jsonElement = (JsonElement) entry.getValue();
                JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
                Pair pair = (jsonPrimitive == null || (strDUI810 = jsonPrimitive.dUI84()) == null) ? null : TuplesKt.to(str, strDUI810);
                if (pair != null) {
                    arrayList2.add(pair);
                }
            }
            Map map4 = MapsKt.toMap(arrayList2);
            if (map4.isEmpty()) {
                map4 = null;
            }
            map = map4;
        } else {
            map = null;
        }
        Object obj3 = obj.get("textRuns");
        JsonObject jsonObject2 = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
        if (jsonObject2 == null) {
            Object obj4 = obj.get("text_runs");
            jsonObject2 = obj4 instanceof JsonObject ? (JsonObject) obj4 : null;
        }
        if (jsonObject2 != null) {
            Set<Map.Entry<String, JsonElement>> setEntrySet2 = jsonObject2.entrySet();
            ArrayList arrayList3 = new ArrayList();
            Iterator<T> it3 = setEntrySet2.iterator();
            while (it3.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it3.next();
                String str2 = (String) entry2.getKey();
                JsonElement jsonElement2 = (JsonElement) entry2.getValue();
                JsonPrimitive jsonPrimitive2 = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
                Pair pair2 = (jsonPrimitive2 == null || (strDUI89 = jsonPrimitive2.dUI84()) == null) ? null : TuplesKt.to(str2, strDUI89);
                if (pair2 != null) {
                    arrayList3.add(pair2);
                }
            }
            Map map5 = MapsKt.toMap(arrayList3);
            if (map5.isEmpty()) {
                map5 = null;
            }
            map2 = map5;
        } else {
            map2 = null;
        }
        Object obj5 = obj.get("dataBinding");
        JsonObject jsonObject3 = obj5 instanceof JsonObject ? (JsonObject) obj5 : null;
        if (jsonObject3 == null) {
            Object obj6 = obj.get("data_binding");
            jsonObject3 = obj6 instanceof JsonObject ? (JsonObject) obj6 : null;
        }
        if (jsonObject3 != null) {
            Set<Map.Entry<String, JsonElement>> setEntrySet3 = jsonObject3.entrySet();
            ArrayList arrayList4 = new ArrayList();
            Iterator<T> it4 = setEntrySet3.iterator();
            while (it4.hasNext()) {
                Map.Entry entry3 = (Map.Entry) it4.next();
                String str3 = (String) entry3.getKey();
                JsonElement jsonElement3 = (JsonElement) entry3.getValue();
                JsonPrimitive jsonPrimitive3 = jsonElement3 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement3 : null;
                Pair pair3 = (jsonPrimitive3 == null || (strDUI88 = jsonPrimitive3.dUI84()) == null) ? null : TuplesKt.to(str3, strDUI88);
                if (pair3 != null) {
                    arrayList4.add(pair3);
                }
            }
            Map map6 = MapsKt.toMap(arrayList4);
            if (map6.isEmpty()) {
                map6 = null;
            }
            map3 = map6;
        } else {
            map3 = null;
        }
        Object obj7 = obj.get("stateMachines");
        JsonArray jsonArray = obj7 instanceof JsonArray ? (JsonArray) obj7 : null;
        if (jsonArray == null) {
            Object obj8 = obj.get("state_machines");
            jsonArray = obj8 instanceof JsonArray ? (JsonArray) obj8 : null;
        }
        if (jsonArray != null) {
            ArrayList arrayList5 = new ArrayList();
            for (JsonElement jsonElement4 : jsonArray) {
                JsonPrimitive jsonPrimitive4 = jsonElement4 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement4 : null;
                String strDUI811 = jsonPrimitive4 != null ? jsonPrimitive4.dUI84() : null;
                if (strDUI811 != null) {
                    arrayList5.add(strDUI811);
                }
            }
            if (arrayList5.isEmpty()) {
                arrayList = null;
            } else {
                arrayList = arrayList5;
            }
        } else {
            arrayList = null;
        }
        Object obj9 = obj.get("fallback");
        JsonObject jsonObject4 = obj9 instanceof JsonObject ? (JsonObject) obj9 : null;
        LayoutComponent component = jsonObject4 != null ? INSTANCE.parseComponent(jsonObject4) : null;
        JsonElement jsonElement5 = (JsonElement) obj.get("modifier");
        ComponentModifier modifier = parseModifier(jsonElement5 != null ? Db.JQAVH.yxejkub(jsonElement5) : null);
        List<JsonElement> actions = parseActions((JsonElement) obj.get("actions"));
        JsonElement jsonElement6 = (JsonElement) obj.get("eventActions");
        JsonElement jsonElement7 = (JsonElement) obj.get("visibility");
        VisibilityConfig visibility = parseVisibility(jsonElement7 != null ? Db.JQAVH.yxejkub(jsonElement7) : null);
        JsonElement jsonElement8 = (JsonElement) obj.get("animation");
        AnimationConfig animation = parseAnimation(jsonElement8 != null ? Db.JQAVH.yxejkub(jsonElement8) : null);
        JsonElement jsonElement9 = (JsonElement) obj.get("id");
        String strDUI812 = (jsonElement9 == null || (jsonPrimitiveMTWLV8 = Db.JQAVH.mTWLV(jsonElement9)) == null) ? null : jsonPrimitiveMTWLV8.dUI84();
        JsonElement jsonElement10 = (JsonElement) obj.get("analytics");
        AnalyticsConfig analytics = parseAnalytics(jsonElement10 != null ? Db.JQAVH.yxejkub(jsonElement10) : null);
        JsonElement jsonElement11 = (JsonElement) obj.get("dataProvider");
        DataProviderConfig dataProvider = parseDataProvider(jsonElement11 != null ? Db.JQAVH.yxejkub(jsonElement11) : null);
        TransitionList transitionsField = parseTransitionsField(obj);
        NudgeConfig nudgeConfig = parseNudgeConfig((JsonElement) obj.get("nudge"));
        JsonElement jsonElement12 = (JsonElement) obj.get(p497q7.SFMiYa.SOURCE_PARAM);
        if (jsonElement12 == null || (jsonPrimitiveMTWLV7 = Db.JQAVH.mTWLV(jsonElement12)) == null || (strDUI84 = jsonPrimitiveMTWLV7.dUI84()) == null) {
            strDUI84 = "";
        }
        String str4 = strDUI84;
        JsonElement jsonElement13 = (JsonElement) obj.get("artboard");
        String strDUI813 = (jsonElement13 == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement13)) == null) ? null : jsonPrimitiveMTWLV6.dUI84();
        JsonElement jsonElement14 = (JsonElement) obj.get("fit");
        String strDUI814 = (jsonElement14 == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement14)) == null) ? null : jsonPrimitiveMTWLV5.dUI84();
        JsonElement jsonElement15 = (JsonElement) obj.get("alignment");
        String strDUI815 = (jsonElement15 == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement15)) == null) ? null : jsonPrimitiveMTWLV4.dUI84();
        JsonElement jsonElement16 = (JsonElement) obj.get(SFConstants.AUTO_PLAY);
        boolean zBooleanValue2 = (jsonElement16 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement16)) == null || (strDUI87 = jsonPrimitiveMTWLV3.dUI84()) == null || (booleanStrictOrNull2 = StringsKt.toBooleanStrictOrNull(strDUI87)) == null) ? true : booleanStrictOrNull2.booleanValue();
        JsonElement jsonElement17 = (JsonElement) obj.get("hardwareBitmap");
        if (jsonElement17 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement17)) == null || (strDUI86 = jsonPrimitiveMTWLV2.dUI84()) == null || (booleanStrictOrNull = StringsKt.toBooleanStrictOrNull(strDUI86)) == null) {
            JsonElement jsonElement18 = (JsonElement) obj.get("hardware_bitmap");
            if (jsonElement18 != null && (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement18)) != null && (strDUI85 = jsonPrimitiveMTWLV.dUI84()) != null) {
                booleanStrictOrNull3 = StringsKt.toBooleanStrictOrNull(strDUI85);
            }
            zBooleanValue = booleanStrictOrNull3 != null ? booleanStrictOrNull3.booleanValue() : false;
        } else {
            zBooleanValue = booleanStrictOrNull.booleanValue();
        }
        return new LayoutComponent.Rive(modifier, actions, jsonElement6, visibility, animation, strDUI812, analytics, dataProvider, transitionsField, nudgeConfig, str4, strDUI813, arrayList, strDUI814, strDUI815, zBooleanValue2, map, map2, map3, zBooleanValue, component, parseBindings(obj));
    }

    private final LayoutComponent.Row parseRow(JsonObject obj) {
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonElement jsonElement = (JsonElement) obj.get("modifier");
        ComponentModifier modifier = parseModifier(jsonElement != null ? Db.JQAVH.yxejkub(jsonElement) : null);
        List<JsonElement> actions = parseActions((JsonElement) obj.get("actions"));
        JsonElement jsonElement2 = (JsonElement) obj.get("eventActions");
        JsonElement jsonElement3 = (JsonElement) obj.get("visibility");
        VisibilityConfig visibility = parseVisibility(jsonElement3 != null ? Db.JQAVH.yxejkub(jsonElement3) : null);
        JsonElement jsonElement4 = (JsonElement) obj.get("animation");
        AnimationConfig animation = parseAnimation(jsonElement4 != null ? Db.JQAVH.yxejkub(jsonElement4) : null);
        JsonElement jsonElement5 = (JsonElement) obj.get("id");
        String strDUI84 = (jsonElement5 == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement5)) == null) ? null : jsonPrimitiveMTWLV4.dUI84();
        JsonElement jsonElement6 = (JsonElement) obj.get("analytics");
        AnalyticsConfig analytics = parseAnalytics(jsonElement6 != null ? Db.JQAVH.yxejkub(jsonElement6) : null);
        JsonElement jsonElement7 = (JsonElement) obj.get("dataProvider");
        DataProviderConfig dataProvider = parseDataProvider(jsonElement7 != null ? Db.JQAVH.yxejkub(jsonElement7) : null);
        TransitionList transitionsField = parseTransitionsField(obj);
        NudgeConfig nudgeConfig = parseNudgeConfig((JsonElement) obj.get("nudge"));
        List<LayoutComponent> children = parseChildren((JsonElement) obj.get("children"));
        JsonElement jsonElement8 = (JsonElement) obj.get("horizontalArrangement");
        String strDUI85 = (jsonElement8 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement8)) == null) ? null : jsonPrimitiveMTWLV3.dUI84();
        JsonElement jsonElement9 = (JsonElement) obj.get("verticalAlignment");
        String strDUI86 = (jsonElement9 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement9)) == null) ? null : jsonPrimitiveMTWLV2.dUI84();
        JsonElement jsonElement10 = (JsonElement) obj.get("spacing");
        return new LayoutComponent.Row(modifier, actions, jsonElement2, visibility, animation, strDUI84, analytics, dataProvider, transitionsField, nudgeConfig, children, strDUI85, strDUI86, (jsonElement10 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement10)) == null) ? null : Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV), parseBindings(obj));
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000f  */
    private final LayoutComponent.SearchBar parseSearchBar(JsonObject obj) {
        LayoutComponent.SearchBarPlaceholder searchBarPlaceholderObject;
        String str;
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonPrimitive jsonPrimitiveMTWLV5;
        JsonPrimitive jsonPrimitiveMTWLV6;
        JsonPrimitive jsonPrimitiveMTWLV7;
        JsonPrimitive jsonPrimitiveMTWLV8;
        Boolean boolOsx7Pl0E;
        JsonPrimitive jsonPrimitiveMTWLV9;
        JsonPrimitive jsonPrimitiveMTWLV10;
        JsonPrimitive jsonPrimitiveMTWLV11;
        Boolean boolOsx7Pl0E2;
        JsonPrimitive jsonPrimitiveMTWLV12;
        JsonPrimitive jsonPrimitiveMTWLV13;
        Boolean boolOsx7Pl0E3;
        JsonPrimitive jsonPrimitiveMTWLV14;
        JsonPrimitive jsonPrimitiveMTWLV15;
        JsonPrimitive jsonPrimitiveMTWLV16;
        JsonPrimitive jsonPrimitiveMTWLV17;
        JsonPrimitive jsonPrimitiveMTWLV18;
        JsonPrimitive jsonPrimitiveMTWLV19;
        JsonPrimitive jsonPrimitiveMTWLV20;
        JsonPrimitive jsonPrimitiveMTWLV21;
        JsonPrimitive jsonPrimitiveMTWLV22;
        JsonPrimitive jsonPrimitiveMTWLV23;
        JsonPrimitive jsonPrimitiveMTWLV24;
        JsonElement jsonElement = (JsonElement) obj.get("placeholder");
        if (jsonElement == null) {
            searchBarPlaceholderObject = null;
        } else if (jsonElement instanceof JsonPrimitive) {
            searchBarPlaceholderObject = new LayoutComponent.SearchBarPlaceholder.Single(((JsonPrimitive) jsonElement).dUI84());
        } else if (jsonElement instanceof JsonObject) {
            searchBarPlaceholderObject = parseSearchBarPlaceholderObject((JsonObject) jsonElement);
        } else {
            searchBarPlaceholderObject = null;
        }
        String platformString = parsePlatformString((JsonElement) obj.get("placeholderHint"));
        if (platformString != null) {
            str = platformString;
        } else if (searchBarPlaceholderObject instanceof LayoutComponent.SearchBarPlaceholder.Single) {
            platformString = ((LayoutComponent.SearchBarPlaceholder.Single) searchBarPlaceholderObject).getHint();
            str = platformString;
        } else {
            str = null;
        }
        JsonElement jsonElement2 = (JsonElement) obj.get("modifier");
        ComponentModifier modifier = parseModifier(jsonElement2 != null ? Db.JQAVH.yxejkub(jsonElement2) : null);
        List<JsonElement> actions = parseActions((JsonElement) obj.get("actions"));
        JsonElement jsonElement3 = (JsonElement) obj.get("eventActions");
        JsonElement jsonElement4 = (JsonElement) obj.get("visibility");
        VisibilityConfig visibility = parseVisibility(jsonElement4 != null ? Db.JQAVH.yxejkub(jsonElement4) : null);
        JsonElement jsonElement5 = (JsonElement) obj.get("animation");
        AnimationConfig animation = parseAnimation(jsonElement5 != null ? Db.JQAVH.yxejkub(jsonElement5) : null);
        JsonElement jsonElement6 = (JsonElement) obj.get("id");
        String strDUI84 = (jsonElement6 == null || (jsonPrimitiveMTWLV24 = Db.JQAVH.mTWLV(jsonElement6)) == null) ? null : jsonPrimitiveMTWLV24.dUI84();
        JsonElement jsonElement7 = (JsonElement) obj.get("analytics");
        AnalyticsConfig analytics = parseAnalytics(jsonElement7 != null ? Db.JQAVH.yxejkub(jsonElement7) : null);
        JsonElement jsonElement8 = (JsonElement) obj.get("dataProvider");
        DataProviderConfig dataProvider = parseDataProvider(jsonElement8 != null ? Db.JQAVH.yxejkub(jsonElement8) : null);
        NudgeConfig nudgeConfig = parseNudgeConfig((JsonElement) obj.get("nudge"));
        JsonElement jsonElement9 = (JsonElement) obj.get("value");
        String strDUI85 = (jsonElement9 == null || (jsonPrimitiveMTWLV23 = Db.JQAVH.mTWLV(jsonElement9)) == null) ? null : jsonPrimitiveMTWLV23.dUI84();
        JsonElement jsonElement10 = (JsonElement) obj.get("stateKey");
        String strDUI86 = (jsonElement10 == null || (jsonPrimitiveMTWLV22 = Db.JQAVH.mTWLV(jsonElement10)) == null) ? null : jsonPrimitiveMTWLV22.dUI84();
        JsonElement jsonElement11 = (JsonElement) obj.get("singleLine");
        Boolean boolOsx7Pl0E4 = (jsonElement11 == null || (jsonPrimitiveMTWLV21 = Db.JQAVH.mTWLV(jsonElement11)) == null) ? null : Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV21);
        JsonElement jsonElement12 = (JsonElement) obj.get("keyboardType");
        String strDUI87 = (jsonElement12 == null || (jsonPrimitiveMTWLV20 = Db.JQAVH.mTWLV(jsonElement12)) == null) ? null : jsonPrimitiveMTWLV20.dUI84();
        JsonElement jsonElement13 = (JsonElement) obj.get("keyboardTypeStateKey");
        String strDUI88 = (jsonElement13 == null || (jsonPrimitiveMTWLV19 = Db.JQAVH.mTWLV(jsonElement13)) == null) ? null : jsonPrimitiveMTWLV19.dUI84();
        JsonElement jsonElement14 = (JsonElement) obj.get(p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON);
        String strDUI89 = (jsonElement14 == null || (jsonPrimitiveMTWLV18 = Db.JQAVH.mTWLV(jsonElement14)) == null) ? null : jsonPrimitiveMTWLV18.dUI84();
        JsonElement jsonElement15 = (JsonElement) obj.get("readOnly");
        Boolean boolOsx7Pl0E5 = (jsonElement15 == null || (jsonPrimitiveMTWLV17 = Db.JQAVH.mTWLV(jsonElement15)) == null) ? null : Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV17);
        JsonElement jsonElement16 = (JsonElement) obj.get("focusChromeStateKey");
        String strDUI810 = (jsonElement16 == null || (jsonPrimitiveMTWLV16 = Db.JQAVH.mTWLV(jsonElement16)) == null) ? null : jsonPrimitiveMTWLV16.dUI84();
        JsonElement jsonElement17 = (JsonElement) obj.get("leadingIconUrl");
        String strDUI811 = (jsonElement17 == null || (jsonPrimitiveMTWLV15 = Db.JQAVH.mTWLV(jsonElement17)) == null) ? null : jsonPrimitiveMTWLV15.dUI84();
        JsonElement jsonElement18 = (JsonElement) obj.get("leadingIconContentDescription");
        String strDUI812 = (jsonElement18 == null || (jsonPrimitiveMTWLV14 = Db.JQAVH.mTWLV(jsonElement18)) == null) ? null : jsonPrimitiveMTWLV14.dUI84();
        JsonElement jsonElement19 = (JsonElement) obj.get("showSwitch");
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = (jsonElement19 == null || (jsonPrimitiveMTWLV13 = Db.JQAVH.mTWLV(jsonElement19)) == null || (boolOsx7Pl0E3 = Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV13)) == null) ? false : boolOsx7Pl0E3.booleanValue();
        JsonElement jsonElement20 = (JsonElement) obj.get("switchStateKey");
        String strDUI813 = (jsonElement20 == null || (jsonPrimitiveMTWLV12 = Db.JQAVH.mTWLV(jsonElement20)) == null) ? null : jsonPrimitiveMTWLV12.dUI84();
        JsonElement jsonElement21 = (JsonElement) obj.get("voiceSearchEnabled");
        if (jsonElement21 != null && (jsonPrimitiveMTWLV11 = Db.JQAVH.mTWLV(jsonElement21)) != null && (boolOsx7Pl0E2 = Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV11)) != null) {
            zBooleanValue = boolOsx7Pl0E2.booleanValue();
        }
        boolean z10 = zBooleanValue;
        JsonElement jsonElement22 = (JsonElement) obj.get("trailingIconUrl");
        String strDUI814 = (jsonElement22 == null || (jsonPrimitiveMTWLV10 = Db.JQAVH.mTWLV(jsonElement22)) == null) ? null : jsonPrimitiveMTWLV10.dUI84();
        JsonElement jsonElement23 = (JsonElement) obj.get("dismissIconUrl");
        String strDUI815 = (jsonElement23 == null || (jsonPrimitiveMTWLV9 = Db.JQAVH.mTWLV(jsonElement23)) == null) ? null : jsonPrimitiveMTWLV9.dUI84();
        JsonElement jsonElement24 = (JsonElement) obj.get("showClearWhenFocusedAndFilled");
        boolean zBooleanValue3 = (jsonElement24 == null || (jsonPrimitiveMTWLV8 = Db.JQAVH.mTWLV(jsonElement24)) == null || (boolOsx7Pl0E = Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV8)) == null) ? true : boolOsx7Pl0E.booleanValue();
        JsonElement jsonElement25 = (JsonElement) obj.get("emphasis");
        String strDUI816 = (jsonElement25 == null || (jsonPrimitiveMTWLV7 = Db.JQAVH.mTWLV(jsonElement25)) == null) ? null : jsonPrimitiveMTWLV7.dUI84();
        JsonElement jsonElement26 = (JsonElement) obj.get("hasStroke");
        Boolean boolOsx7Pl0E6 = (jsonElement26 == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement26)) == null) ? null : Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV6);
        JsonElement jsonElement27 = (JsonElement) obj.get("inputCharLimit");
        Integer numUTIfLNK0 = (jsonElement27 == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement27)) == null) ? null : Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV5);
        JsonElement jsonElement28 = (JsonElement) obj.get("testTag");
        String strDUI817 = (jsonElement28 == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement28)) == null) ? null : jsonPrimitiveMTWLV4.dUI84();
        JsonElement jsonElement29 = (JsonElement) obj.get("focusAnimationDurationMs");
        Integer numUTIfLNK1 = (jsonElement29 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement29)) == null) ? null : Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV3);
        JsonElement jsonElement30 = (JsonElement) obj.get("switchAnimationDurationMs");
        Integer numUTIfLNK2 = (jsonElement30 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement30)) == null) ? null : Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV2);
        JsonElement jsonElement31 = (JsonElement) obj.get("twoWayBinding");
        Boolean boolOsx7Pl0E7 = (jsonElement31 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement31)) == null) ? null : Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV);
        JsonElement jsonElement32 = (JsonElement) obj.get("font");
        return new LayoutComponent.SearchBar(modifier, actions, jsonElement3, visibility, animation, strDUI84, analytics, dataProvider, nudgeConfig, strDUI85, strDUI86, searchBarPlaceholderObject, str, boolOsx7Pl0E4, strDUI87, strDUI88, strDUI89, boolOsx7Pl0E5, strDUI810, strDUI811, strDUI812, zBooleanValue2, strDUI813, z10, strDUI814, strDUI815, zBooleanValue3, strDUI816, boolOsx7Pl0E6, numUTIfLNK0, strDUI817, numUTIfLNK1, numUTIfLNK2, boolOsx7Pl0E7, parseFontConfig(jsonElement32 != null ? Db.JQAVH.yxejkub(jsonElement32) : null), parseBindings(obj));
    }

    /* JADX WARN: Code duplicated, block: B:114:0x019d A[PHI: r2
  0x019d: PHI (r2v31 java.lang.Long) = (r2v24 java.lang.Long), (r2v33 java.lang.Long) binds: [B:121:0x01b9, B:113:0x019b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x00bb A[PHI: r2
  0x00bb: PHI (r2v51 java.lang.Long) = (r2v46 java.lang.Long), (r2v54 java.lang.Long) binds: [B:53:0x00d5, B:45:0x00b9] A[DONT_GENERATE, DONT_INLINE]] */
    private final LayoutComponent.SearchBarPlaceholder parseSearchBarPlaceholderObject(JsonObject obj) {
        JsonPrimitive jsonPrimitiveMTWLV;
        String strDUI84;
        String platformString;
        String platformString2;
        JsonElement jsonElement;
        JsonArray jsonArrayUYRSwDm;
        Long lRtsRj;
        long jLongValue;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonPrimitive jsonPrimitiveMTWLV4;
        Integer numUTIfLNK0;
        JsonPrimitive jsonPrimitiveMTWLV5;
        JsonElement jsonElement2;
        JsonArray jsonArrayUYRSwDm2;
        Long lRtsRj2;
        long jLongValue2;
        JsonPrimitive jsonPrimitiveMTWLV6;
        JsonPrimitive jsonPrimitiveMTWLV7;
        JsonPrimitive jsonPrimitiveMTWLV8;
        Integer numUTIfLNK1;
        JsonPrimitive jsonPrimitiveMTWLV9;
        JsonElement jsonElement3 = (JsonElement) obj.get("type");
        if (jsonElement3 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement3)) == null || (strDUI84 = jsonPrimitiveMTWLV.dUI84()) == null) {
            return null;
        }
        String lowerCase = strDUI84.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (lowerCase == null) {
            return null;
        }
        int iHashCode = lowerCase.hashCode();
        if (iHashCode == -902265784) {
            if (lowerCase.equals("single") && (platformString = parsePlatformString((JsonElement) obj.get("hint"))) != null) {
                return new LayoutComponent.SearchBarPlaceholder.Single(platformString);
            }
            return null;
        }
        int iIntValue = p497q7.SFMiYa.REQUEST_CODE_SEND_FEEDBACK;
        if (iHashCode != 109648666) {
            if (iHashCode != 653829648 || !lowerCase.equals("multiple") || (jsonElement2 = (JsonElement) obj.get("hints")) == null || (jsonArrayUYRSwDm2 = Db.JQAVH.uYRSwDm(jsonElement2)) == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (JsonElement jsonElement4 : jsonArrayUYRSwDm2) {
                JsonPrimitive jsonPrimitive = jsonElement4 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement4 : null;
                String strDUI85 = jsonPrimitive != null ? jsonPrimitive.dUI84() : null;
                if (strDUI85 != null) {
                    arrayList.add(strDUI85);
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            JsonElement jsonElement5 = (JsonElement) obj.get("textSwappingDelay");
            if (jsonElement5 == null || (jsonPrimitiveMTWLV9 = Db.JQAVH.mTWLV(jsonElement5)) == null || (lRtsRj2 = Db.JQAVH.rtsRj(jsonPrimitiveMTWLV9)) == null) {
                JsonElement jsonElement6 = (JsonElement) obj.get("textSwappingDelayMs");
                lRtsRj2 = (jsonElement6 == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement6)) == null) ? null : Db.JQAVH.rtsRj(jsonPrimitiveMTWLV6);
                if (lRtsRj2 != null) {
                    jLongValue2 = lRtsRj2.longValue();
                } else {
                    jLongValue2 = 2000;
                }
            } else {
                jLongValue2 = lRtsRj2.longValue();
            }
            JsonElement jsonElement7 = (JsonElement) obj.get("animationTransitionTime");
            if (jsonElement7 == null || (jsonPrimitiveMTWLV8 = Db.JQAVH.mTWLV(jsonElement7)) == null || (numUTIfLNK1 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV8)) == null) {
                JsonElement jsonElement8 = (JsonElement) obj.get("animationTransitionTimeMs");
                Integer numUTIfLNK2 = (jsonElement8 == null || (jsonPrimitiveMTWLV7 = Db.JQAVH.mTWLV(jsonElement8)) == null) ? null : Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV7);
                if (numUTIfLNK2 != null) {
                    iIntValue = numUTIfLNK2.intValue();
                }
            } else {
                iIntValue = numUTIfLNK1.intValue();
            }
            if (jLongValue2 < 2000) {
                throw new IllegalArgumentException("textSwappingDelay must be >= 2000");
            }
            if (500 > iIntValue || iIntValue >= 1501) {
                throw new IllegalArgumentException("animationTransitionTime must be in 500..1500");
            }
            return new LayoutComponent.SearchBarPlaceholder.Multiple(arrayList, jLongValue2, iIntValue);
        }
        if (!lowerCase.equals("split") || (platformString2 = parsePlatformString((JsonElement) obj.get("prefix"))) == null || (jsonElement = (JsonElement) obj.get("suffixes")) == null || (jsonArrayUYRSwDm = Db.JQAVH.uYRSwDm(jsonElement)) == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        for (JsonElement jsonElement9 : jsonArrayUYRSwDm) {
            JsonPrimitive jsonPrimitive2 = jsonElement9 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement9 : null;
            String strDUI86 = jsonPrimitive2 != null ? jsonPrimitive2.dUI84() : null;
            if (strDUI86 != null) {
                arrayList2.add(strDUI86);
            }
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        JsonElement jsonElement10 = (JsonElement) obj.get("textSwappingDelay");
        if (jsonElement10 == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement10)) == null || (lRtsRj = Db.JQAVH.rtsRj(jsonPrimitiveMTWLV5)) == null) {
            JsonElement jsonElement11 = (JsonElement) obj.get("textSwappingDelayMs");
            lRtsRj = (jsonElement11 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement11)) == null) ? null : Db.JQAVH.rtsRj(jsonPrimitiveMTWLV2);
            if (lRtsRj != null) {
                jLongValue = lRtsRj.longValue();
            } else {
                jLongValue = 2000;
            }
        } else {
            jLongValue = lRtsRj.longValue();
        }
        JsonElement jsonElement12 = (JsonElement) obj.get("animationTransitionTime");
        if (jsonElement12 == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement12)) == null || (numUTIfLNK0 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV4)) == null) {
            JsonElement jsonElement13 = (JsonElement) obj.get("animationTransitionTimeMs");
            Integer numUTIfLNK3 = (jsonElement13 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement13)) == null) ? null : Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV3);
            if (numUTIfLNK3 != null) {
                iIntValue = numUTIfLNK3.intValue();
            }
        } else {
            iIntValue = numUTIfLNK0.intValue();
        }
        if (jLongValue < 2000) {
            throw new IllegalArgumentException("textSwappingDelay must be >= 2000");
        }
        if (500 > iIntValue || iIntValue >= 1501) {
            throw new IllegalArgumentException("animationTransitionTime must be in 500..1500");
        }
        return new LayoutComponent.SearchBarPlaceholder.Split(platformString2, arrayList2, jLongValue, iIntValue);
    }

    private final ShadowValues parseShadow(JsonObject obj) {
        JsonPrimitive jsonPrimitiveMTWLV;
        Integer numUTIfLNK0;
        if (obj == null) {
            return null;
        }
        JsonElement jsonElement = (JsonElement) obj.get("elevation");
        return new ShadowValues((jsonElement == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement)) == null || (numUTIfLNK0 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV)) == null) ? 4 : numUTIfLNK0.intValue(), parseColorValue$sprint_sdk_release((JsonElement) obj.get("color")));
    }

    /* JADX WARN: Code duplicated, block: B:172:0x0289  */
    /* JADX WARN: Code duplicated, block: B:173:0x028f  */
    /* JADX WARN: Code duplicated, block: B:180:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:182:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:185:0x02be  */
    /* JADX WARN: Code duplicated, block: B:189:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:279:0x02cf A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    private final SimpleNudgeSpec parseSimpleNudgeSpec(JsonObject obj) {
        String strDUI84;
        SimpleNudgeChromeColors simpleNudgeChromeColors;
        SimpleNudgeAppearanceConfig simpleNudgeAppearanceConfig;
        String str;
        JsonObject jsonObject;
        List listEmptyList;
        Object simpleNudgeAnalyticsConfig;
        SimpleNudgeEventsConfig simpleNudgeEventsConfig;
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonPrimitive jsonPrimitiveMTWLV5;
        JsonPrimitive jsonPrimitiveMTWLV6;
        JsonPrimitive jsonPrimitiveMTWLV7;
        JsonPrimitive jsonPrimitiveMTWLV8;
        JsonPrimitive jsonPrimitiveMTWLV9;
        JsonPrimitive jsonPrimitiveMTWLV10;
        JsonPrimitive jsonPrimitiveMTWLV11;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitiveMTWLV12;
        String strDUI85;
        JsonElement jsonElement2;
        Iterator<JsonElement> it2;
        JsonPrimitive jsonPrimitiveMTWLV13;
        JsonObject jsonObject2;
        String str2;
        SimpleNudgeActionChromeColors simpleNudgeActionChromeColors;
        SimpleNudgeActionAppearanceConfig simpleNudgeActionAppearanceConfig;
        SimpleNudgeActionSpec simpleNudgeActionSpec;
        JsonElement jsonElement3;
        JsonElement jsonElement4;
        String strDUI86;
        JsonPrimitive jsonPrimitiveMTWLV14;
        JsonPrimitive jsonPrimitiveMTWLV15;
        JsonElement jsonElement5;
        String strDUI87;
        JsonPrimitive jsonPrimitiveMTWLV16;
        JsonPrimitive jsonPrimitiveMTWLV17;
        JsonElement jsonElement6;
        JsonPrimitive jsonPrimitiveMTWLV18;
        JsonElement jsonElement7;
        JsonPrimitive jsonPrimitiveMTWLV19;
        JsonElement jsonElement8;
        JsonPrimitive jsonPrimitiveMTWLV20;
        JsonPrimitive jsonPrimitiveMTWLV21;
        JsonPrimitive jsonPrimitiveMTWLV22;
        JsonElement jsonElement9;
        JsonObject jsonObjectYxejkub;
        JsonPrimitive jsonPrimitiveMTWLV23;
        JsonPrimitive jsonPrimitiveMTWLV24;
        JsonPrimitive jsonPrimitiveMTWLV25;
        JsonPrimitive jsonPrimitiveMTWLV26;
        JsonPrimitive jsonPrimitiveMTWLV27;
        JsonPrimitive jsonPrimitiveMTWLV28;
        JsonElement jsonElement10;
        JsonPrimitive jsonPrimitiveMTWLV29;
        String platformString = parsePlatformString((JsonElement) obj.get("title"));
        if (platformString == null) {
            return null;
        }
        String str3 = !StringsKt.isBlank(platformString) ? platformString : null;
        if (str3 == null) {
            return null;
        }
        JsonElement jsonElement11 = (JsonElement) obj.get("trigger");
        JsonObject jsonObjectYxejkub2 = jsonElement11 != null ? Db.JQAVH.yxejkub(jsonElement11) : null;
        if (jsonObjectYxejkub2 == null || (jsonElement10 = (JsonElement) jsonObjectYxejkub2.get("showOn")) == null || (jsonPrimitiveMTWLV29 = Db.JQAVH.mTWLV(jsonElement10)) == null || (strDUI84 = jsonPrimitiveMTWLV29.dUI84()) == null) {
            strDUI84 = "on_long_press";
        }
        SimpleNudgeTriggerConfig simpleNudgeTriggerConfig = new SimpleNudgeTriggerConfig(strDUI84);
        String str4 = "appearance";
        JsonElement jsonElement12 = (JsonElement) obj.get("appearance");
        JsonObject jsonObjectYxejkub3 = jsonElement12 != null ? Db.JQAVH.yxejkub(jsonElement12) : null;
        String str5 = "colors";
        if (jsonObjectYxejkub3 == null || (jsonElement9 = (JsonElement) jsonObjectYxejkub3.get("colors")) == null || (jsonObjectYxejkub = Db.JQAVH.yxejkub(jsonElement9)) == null) {
            simpleNudgeChromeColors = null;
        } else {
            JsonElement jsonElement13 = (JsonElement) jsonObjectYxejkub.get("background");
            String strDUI88 = (jsonElement13 == null || (jsonPrimitiveMTWLV28 = Db.JQAVH.mTWLV(jsonElement13)) == null) ? null : Db.JQAVH.dUI84(jsonPrimitiveMTWLV28);
            JsonElement jsonElement14 = (JsonElement) jsonObjectYxejkub.get("title");
            String strDUI89 = (jsonElement14 == null || (jsonPrimitiveMTWLV27 = Db.JQAVH.mTWLV(jsonElement14)) == null) ? null : Db.JQAVH.dUI84(jsonPrimitiveMTWLV27);
            JsonElement jsonElement15 = (JsonElement) jsonObjectYxejkub.get("message");
            String strDUI810 = (jsonElement15 == null || (jsonPrimitiveMTWLV26 = Db.JQAVH.mTWLV(jsonElement15)) == null) ? null : Db.JQAVH.dUI84(jsonPrimitiveMTWLV26);
            JsonElement jsonElement16 = (JsonElement) jsonObjectYxejkub.get("action");
            String strDUI811 = (jsonElement16 == null || (jsonPrimitiveMTWLV25 = Db.JQAVH.mTWLV(jsonElement16)) == null) ? null : Db.JQAVH.dUI84(jsonPrimitiveMTWLV25);
            JsonElement jsonElement17 = (JsonElement) jsonObjectYxejkub.get("closeButton");
            String strDUI812 = (jsonElement17 == null || (jsonPrimitiveMTWLV24 = Db.JQAVH.mTWLV(jsonElement17)) == null) ? null : Db.JQAVH.dUI84(jsonPrimitiveMTWLV24);
            JsonElement jsonElement18 = (JsonElement) jsonObjectYxejkub.get("border");
            simpleNudgeChromeColors = new SimpleNudgeChromeColors(strDUI88, strDUI89, strDUI810, strDUI811, strDUI812, (jsonElement18 == null || (jsonPrimitiveMTWLV23 = Db.JQAVH.mTWLV(jsonElement18)) == null) ? null : Db.JQAVH.dUI84(jsonPrimitiveMTWLV23));
        }
        if (jsonObjectYxejkub3 != null) {
            JsonElement jsonElement19 = (JsonElement) jsonObjectYxejkub3.get("cornerRadiusDp");
            Integer numUTIfLNK0 = (jsonElement19 == null || (jsonPrimitiveMTWLV22 = Db.JQAVH.mTWLV(jsonElement19)) == null) ? null : Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV22);
            JsonElement jsonElement20 = (JsonElement) jsonObjectYxejkub3.get("showDismissButton");
            simpleNudgeAppearanceConfig = new SimpleNudgeAppearanceConfig(simpleNudgeChromeColors, numUTIfLNK0, (jsonElement20 == null || (jsonPrimitiveMTWLV21 = Db.JQAVH.mTWLV(jsonElement20)) == null) ? null : Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV21));
        } else {
            simpleNudgeAppearanceConfig = null;
        }
        JsonElement jsonElement21 = (JsonElement) obj.get("dismiss");
        JsonObject jsonObjectYxejkub4 = jsonElement21 != null ? Db.JQAVH.yxejkub(jsonElement21) : null;
        SimpleNudgeDismissConfig simpleNudgeDismissConfig = new SimpleNudgeDismissConfig((jsonObjectYxejkub4 == null || (jsonElement8 = (JsonElement) jsonObjectYxejkub4.get("autoHideAfterMs")) == null || (jsonPrimitiveMTWLV20 = Db.JQAVH.mTWLV(jsonElement8)) == null) ? null : Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV20));
        JsonElement jsonElement22 = (JsonElement) obj.get("policy");
        JsonObject jsonObjectYxejkub5 = jsonElement22 != null ? Db.JQAVH.yxejkub(jsonElement22) : null;
        SimpleNudgePolicyConfig simpleNudgePolicyConfig = new SimpleNudgePolicyConfig((jsonObjectYxejkub5 == null || (jsonElement7 = (JsonElement) jsonObjectYxejkub5.get("maxDisplayCount")) == null || (jsonPrimitiveMTWLV19 = Db.JQAVH.mTWLV(jsonElement7)) == null) ? null : Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV19), (jsonObjectYxejkub5 == null || (jsonElement6 = (JsonElement) jsonObjectYxejkub5.get("cooldownBetweenShowsMs")) == null || (jsonPrimitiveMTWLV18 = Db.JQAVH.mTWLV(jsonElement6)) == null) ? null : Db.JQAVH.rtsRj(jsonPrimitiveMTWLV18));
        JsonElement jsonElement23 = (JsonElement) obj.get("actions");
        JsonArray jsonArrayUYRSwDm = jsonElement23 != null ? Db.JQAVH.uYRSwDm(jsonElement23) : null;
        if (jsonArrayUYRSwDm != null) {
            listEmptyList = new ArrayList();
            Iterator<JsonElement> it3 = jsonArrayUYRSwDm.iterator();
            while (it3.hasNext()) {
                JsonElement next = it3.next();
                JsonObject jsonObject3 = next instanceof JsonObject ? (JsonObject) next : null;
                if (jsonObject3 == null || (jsonElement = (JsonElement) jsonObject3.get("id")) == null || (jsonPrimitiveMTWLV12 = Db.JQAVH.mTWLV(jsonElement)) == null || (strDUI85 = jsonPrimitiveMTWLV12.dUI84()) == null || (jsonElement2 = (JsonElement) jsonObject3.get("title")) == null || (jsonPrimitiveMTWLV13 = Db.JQAVH.mTWLV(jsonElement2)) == null) {
                    it2 = it3;
                } else {
                    it2 = it3;
                    String strDUI813 = jsonPrimitiveMTWLV13.dUI84();
                    if (strDUI813 != null) {
                        JsonElement jsonElement24 = (JsonElement) jsonObject3.get(str4);
                        JsonObject jsonObjectYxejkub6 = jsonElement24 != null ? Db.JQAVH.yxejkub(jsonElement24) : null;
                        if (jsonObjectYxejkub6 == null || (jsonElement5 = (JsonElement) jsonObjectYxejkub6.get(str5)) == null) {
                            jsonObject2 = jsonObjectYxejkub6;
                            str2 = str5;
                        } else {
                            jsonObject2 = jsonObjectYxejkub6;
                            JsonObject jsonObjectYxejkub7 = Db.JQAVH.yxejkub(jsonElement5);
                            str2 = str5;
                            if (jsonObjectYxejkub7 != null) {
                                JsonElement jsonElement25 = (JsonElement) jsonObjectYxejkub7.get("label");
                                if (jsonElement25 == null || (jsonPrimitiveMTWLV17 = Db.JQAVH.mTWLV(jsonElement25)) == null || (strDUI87 = Db.JQAVH.dUI84(jsonPrimitiveMTWLV17)) == null) {
                                    JsonElement jsonElement26 = (JsonElement) jsonObjectYxejkub7.get("title");
                                    strDUI87 = (jsonElement26 == null || (jsonPrimitiveMTWLV16 = Db.JQAVH.mTWLV(jsonElement26)) == null) ? null : Db.JQAVH.dUI84(jsonPrimitiveMTWLV16);
                                }
                                simpleNudgeActionChromeColors = new SimpleNudgeActionChromeColors(strDUI87);
                            }
                            if (jsonObject2 != null) {
                                simpleNudgeActionAppearanceConfig = new SimpleNudgeActionAppearanceConfig(simpleNudgeActionChromeColors);
                            } else {
                                simpleNudgeActionAppearanceConfig = null;
                            }
                            jsonElement3 = (JsonElement) jsonObject3.get("deeplinkUrl");
                            if (jsonElement3 != null || (jsonPrimitiveMTWLV15 = Db.JQAVH.mTWLV(jsonElement3)) == null || (strDUI86 = Db.JQAVH.dUI84(jsonPrimitiveMTWLV15)) == null) {
                                jsonElement4 = (JsonElement) jsonObject3.get("deeplink");
                                if (jsonElement4 != null || (jsonPrimitiveMTWLV14 = Db.JQAVH.mTWLV(jsonElement4)) == null) {
                                    strDUI86 = null;
                                } else {
                                    strDUI86 = Db.JQAVH.dUI84(jsonPrimitiveMTWLV14);
                                }
                            }
                            simpleNudgeActionSpec = new SimpleNudgeActionSpec(strDUI85, strDUI813, simpleNudgeActionAppearanceConfig, strDUI86);
                        }
                        simpleNudgeActionChromeColors = null;
                        if (jsonObject2 != null) {
                            simpleNudgeActionAppearanceConfig = new SimpleNudgeActionAppearanceConfig(simpleNudgeActionChromeColors);
                        } else {
                            simpleNudgeActionAppearanceConfig = null;
                        }
                        jsonElement3 = (JsonElement) jsonObject3.get("deeplinkUrl");
                        if (jsonElement3 != null) {
                            jsonElement4 = (JsonElement) jsonObject3.get("deeplink");
                            if (jsonElement4 != null) {
                                strDUI86 = null;
                            } else {
                                strDUI86 = null;
                            }
                        } else {
                            jsonElement4 = (JsonElement) jsonObject3.get("deeplink");
                            if (jsonElement4 != null) {
                                strDUI86 = null;
                            } else {
                                strDUI86 = null;
                            }
                        }
                        simpleNudgeActionSpec = new SimpleNudgeActionSpec(strDUI85, strDUI813, simpleNudgeActionAppearanceConfig, strDUI86);
                    }
                    if (simpleNudgeActionSpec != null) {
                        listEmptyList.add(simpleNudgeActionSpec);
                    }
                    str4 = str4;
                    it3 = it2;
                    str5 = str2;
                    str3 = str3;
                }
                str2 = str5;
                str3 = str3;
                simpleNudgeActionSpec = null;
                if (simpleNudgeActionSpec != null) {
                    listEmptyList.add(simpleNudgeActionSpec);
                }
                str4 = str4;
                it3 = it2;
                str5 = str2;
                str3 = str3;
            }
            str = str3;
            jsonObject = null;
        } else {
            str = str3;
            jsonObject = null;
            listEmptyList = CollectionsKt.emptyList();
        }
        List list = listEmptyList;
        JsonElement jsonElement27 = (JsonElement) obj.get("analytics");
        JsonObject jsonObjectYxejkub8 = jsonElement27 != null ? Db.JQAVH.yxejkub(jsonElement27) : jsonObject;
        if (jsonObjectYxejkub8 != null) {
            JsonElement jsonElement28 = (JsonElement) jsonObjectYxejkub8.get("impressionEvent");
            String strDUI814 = (jsonElement28 == null || (jsonPrimitiveMTWLV11 = Db.JQAVH.mTWLV(jsonElement28)) == null) ? jsonObject : Db.JQAVH.dUI84(jsonPrimitiveMTWLV11);
            JsonElement jsonElement29 = (JsonElement) jsonObjectYxejkub8.get("actionEvent");
            String strDUI815 = (jsonElement29 == null || (jsonPrimitiveMTWLV10 = Db.JQAVH.mTWLV(jsonElement29)) == null) ? jsonObject : Db.JQAVH.dUI84(jsonPrimitiveMTWLV10);
            JsonElement jsonElement30 = (JsonElement) jsonObjectYxejkub8.get("dismissEvent");
            simpleNudgeAnalyticsConfig = new SimpleNudgeAnalyticsConfig(strDUI814, strDUI815, (jsonElement30 == null || (jsonPrimitiveMTWLV9 = Db.JQAVH.mTWLV(jsonElement30)) == null) ? jsonObject : Db.JQAVH.dUI84(jsonPrimitiveMTWLV9));
        } else {
            simpleNudgeAnalyticsConfig = jsonObject;
        }
        JsonElement jsonElement31 = (JsonElement) obj.get("events");
        JsonObject jsonObjectYxejkub9 = jsonElement31 != null ? Db.JQAVH.yxejkub(jsonElement31) : jsonObject;
        if (jsonObjectYxejkub9 != null) {
            JsonElement jsonElement32 = (JsonElement) jsonObjectYxejkub9.get("emitOnShow");
            Boolean boolOsx7Pl0E = (jsonElement32 == null || (jsonPrimitiveMTWLV8 = Db.JQAVH.mTWLV(jsonElement32)) == null) ? jsonObject : Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV8);
            JsonElement jsonElement33 = (JsonElement) jsonObjectYxejkub9.get("emitOnDismiss");
            Boolean boolOsx7Pl0E2 = (jsonElement33 == null || (jsonPrimitiveMTWLV7 = Db.JQAVH.mTWLV(jsonElement33)) == null) ? jsonObject : Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV7);
            JsonElement jsonElement34 = (JsonElement) jsonObjectYxejkub9.get("emitOnAction");
            Boolean boolOsx7Pl0E3 = (jsonElement34 == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement34)) == null) ? jsonObject : Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV6);
            JsonElement jsonElement35 = (JsonElement) jsonObjectYxejkub9.get("onShow");
            String strDUI816 = (jsonElement35 == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement35)) == null) ? jsonObject : Db.JQAVH.dUI84(jsonPrimitiveMTWLV5);
            JsonElement jsonElement36 = (JsonElement) jsonObjectYxejkub9.get("onDismiss");
            String strDUI817 = (jsonElement36 == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement36)) == null) ? jsonObject : Db.JQAVH.dUI84(jsonPrimitiveMTWLV4);
            JsonElement jsonElement37 = (JsonElement) jsonObjectYxejkub9.get("onAction");
            simpleNudgeEventsConfig = new SimpleNudgeEventsConfig(boolOsx7Pl0E, boolOsx7Pl0E2, boolOsx7Pl0E3, strDUI816, strDUI817, (jsonElement37 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement37)) == null) ? jsonObject : Db.JQAVH.dUI84(jsonPrimitiveMTWLV3));
        } else {
            simpleNudgeEventsConfig = jsonObject;
        }
        JsonElement jsonElement38 = (JsonElement) obj.get("id");
        String strDUI818 = (jsonElement38 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement38)) == null) ? jsonObject : Db.JQAVH.dUI84(jsonPrimitiveMTWLV2);
        String platformString2 = parsePlatformString((JsonElement) obj.get("message"));
        JsonElement jsonElement39 = (JsonElement) obj.get("showWhen");
        new SimpleNudgeSpec(strDUI818, str, platformString2, (jsonElement39 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement39)) == null) ? jsonObject : Db.JQAVH.dUI84(jsonPrimitiveMTWLV), simpleNudgeTriggerConfig, simpleNudgeAppearanceConfig, simpleNudgeDismissConfig, list, simpleNudgePolicyConfig, simpleNudgeAnalyticsConfig, simpleNudgeEventsConfig);
        return r2;
    }

    private final LayoutComponent.Spacer parseSpacer(JsonObject obj) {
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonElement jsonElement = (JsonElement) obj.get("modifier");
        ComponentModifier modifier = parseModifier(jsonElement != null ? Db.JQAVH.yxejkub(jsonElement) : null);
        List<JsonElement> actions = parseActions((JsonElement) obj.get("actions"));
        JsonElement jsonElement2 = (JsonElement) obj.get("eventActions");
        JsonElement jsonElement3 = (JsonElement) obj.get("visibility");
        VisibilityConfig visibility = parseVisibility(jsonElement3 != null ? Db.JQAVH.yxejkub(jsonElement3) : null);
        JsonElement jsonElement4 = (JsonElement) obj.get("animation");
        AnimationConfig animation = parseAnimation(jsonElement4 != null ? Db.JQAVH.yxejkub(jsonElement4) : null);
        JsonElement jsonElement5 = (JsonElement) obj.get("id");
        String strDUI84 = (jsonElement5 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement5)) == null) ? null : jsonPrimitiveMTWLV.dUI84();
        JsonElement jsonElement6 = (JsonElement) obj.get("analytics");
        AnalyticsConfig analytics = parseAnalytics(jsonElement6 != null ? Db.JQAVH.yxejkub(jsonElement6) : null);
        JsonElement jsonElement7 = (JsonElement) obj.get("dataProvider");
        return new LayoutComponent.Spacer(modifier, actions, jsonElement2, visibility, animation, strDUI84, analytics, parseDataProvider(jsonElement7 != null ? Db.JQAVH.yxejkub(jsonElement7) : null), parseNudgeConfig((JsonElement) obj.get("nudge")));
    }

    private final LayoutComponent.Switch parseSwitch(JsonObject obj) {
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonPrimitive jsonPrimitiveMTWLV5;
        JsonElement jsonElement = (JsonElement) obj.get("id");
        String strDUI84 = (jsonElement == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement)) == null) ? null : jsonPrimitiveMTWLV5.dUI84();
        JsonElement jsonElement2 = (JsonElement) obj.get("stateKey");
        String strDUI85 = (jsonElement2 == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement2)) == null) ? null : jsonPrimitiveMTWLV4.dUI84();
        JsonElement jsonElement3 = (JsonElement) obj.get("value");
        String strDUI86 = (jsonElement3 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement3)) == null) ? null : jsonPrimitiveMTWLV3.dUI84();
        JsonElement jsonElement4 = (JsonElement) obj.get("checked");
        String strDUI87 = (jsonElement4 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement4)) == null) ? null : jsonPrimitiveMTWLV2.dUI84();
        if (strDUI86 == null) {
            strDUI86 = null;
        } else if (Intrinsics.areEqual(strDUI86, "")) {
            SprintLogger sprintLogger = SprintLogger.INSTANCE;
            SprintLogger.Level level = SprintLogger.Level.WARN;
            if (sprintLogger.isEnabled(level)) {
                sprintLogger.log(level, "LayoutParser", "switch[id=" + strDUI84 + "]: 'value' is empty string; dropping (reserved as deselection sentinel)");
            }
            strDUI86 = null;
        }
        if ((strDUI85 == null || strDUI85.length() == 0) && strDUI86 != null) {
            SprintLogger sprintLogger2 = SprintLogger.INSTANCE;
            SprintLogger.Level level2 = SprintLogger.Level.WARN;
            if (sprintLogger2.isEnabled(level2)) {
                sprintLogger2.log(level2, "LayoutParser", "switch[id=" + strDUI84 + "]: 'value' set without 'stateKey'; ignoring 'value' (no group anchor)");
            }
            strDUI86 = null;
        }
        if (strDUI86 != null && strDUI87 != null) {
            SprintLogger sprintLogger3 = SprintLogger.INSTANCE;
            SprintLogger.Level level3 = SprintLogger.Level.WARN;
            if (sprintLogger3.isEnabled(level3)) {
                sprintLogger3.log(level3, "LayoutParser", "switch[id=" + strDUI84 + "]: 'checked' ignored in group mode (value=\"" + strDUI86 + "\")");
            }
        }
        JsonElement jsonElement5 = (JsonElement) obj.get("modifier");
        ComponentModifier modifier = parseModifier(jsonElement5 != null ? Db.JQAVH.yxejkub(jsonElement5) : null);
        List<JsonElement> actions = parseActions((JsonElement) obj.get("actions"));
        JsonElement jsonElement6 = (JsonElement) obj.get("eventActions");
        JsonElement jsonElement7 = (JsonElement) obj.get("visibility");
        VisibilityConfig visibility = parseVisibility(jsonElement7 != null ? Db.JQAVH.yxejkub(jsonElement7) : null);
        JsonElement jsonElement8 = (JsonElement) obj.get("animation");
        AnimationConfig animation = parseAnimation(jsonElement8 != null ? Db.JQAVH.yxejkub(jsonElement8) : null);
        JsonElement jsonElement9 = (JsonElement) obj.get("analytics");
        AnalyticsConfig analytics = parseAnalytics(jsonElement9 != null ? Db.JQAVH.yxejkub(jsonElement9) : null);
        JsonElement jsonElement10 = (JsonElement) obj.get("dataProvider");
        DataProviderConfig dataProvider = parseDataProvider(jsonElement10 != null ? Db.JQAVH.yxejkub(jsonElement10) : null);
        NudgeConfig nudgeConfig = parseNudgeConfig((JsonElement) obj.get("nudge"));
        String platformString = parsePlatformString((JsonElement) obj.get("label"));
        JsonElement jsonElement11 = (JsonElement) obj.get(p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON);
        return new LayoutComponent.Switch(modifier, actions, jsonElement6, visibility, animation, strDUI84, analytics, dataProvider, nudgeConfig, platformString, strDUI87, strDUI85, strDUI86, (jsonElement11 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement11)) == null) ? null : jsonPrimitiveMTWLV.dUI84());
    }

    private final LayoutComponent.Tabs parseTabs(JsonObject obj) {
        List listEmptyList;
        List listEmptyList2;
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonArray jsonArrayUYRSwDm;
        JsonArray jsonArrayUYRSwDm2;
        JsonElement jsonElement = (JsonElement) obj.get("tabs");
        if (jsonElement == null || (jsonArrayUYRSwDm2 = Db.JQAVH.uYRSwDm(jsonElement)) == null) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            listEmptyList = new ArrayList();
            Iterator<JsonElement> it2 = jsonArrayUYRSwDm2.iterator();
            while (it2.hasNext()) {
                String strDUI84 = Db.JQAVH.dUI84(Db.JQAVH.mTWLV(it2.next()));
                if (strDUI84 != null) {
                    listEmptyList.add(strDUI84);
                }
            }
        }
        List list = listEmptyList;
        JsonElement jsonElement2 = (JsonElement) obj.get("content");
        String strDUI85 = null;
        if (jsonElement2 == null || (jsonArrayUYRSwDm = Db.JQAVH.uYRSwDm(jsonElement2)) == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        } else {
            listEmptyList2 = new ArrayList();
            for (JsonElement jsonElement3 : jsonArrayUYRSwDm) {
                LayoutComponent component = jsonElement3 instanceof JsonObject ? INSTANCE.parseComponent((JsonObject) jsonElement3) : null;
                if (component != null) {
                    listEmptyList2.add(component);
                }
            }
        }
        List list2 = listEmptyList2;
        JsonElement jsonElement4 = (JsonElement) obj.get("modifier");
        ComponentModifier modifier = parseModifier(jsonElement4 != null ? Db.JQAVH.yxejkub(jsonElement4) : null);
        List<JsonElement> actions = parseActions((JsonElement) obj.get("actions"));
        JsonElement jsonElement5 = (JsonElement) obj.get("eventActions");
        JsonElement jsonElement6 = (JsonElement) obj.get("visibility");
        VisibilityConfig visibility = parseVisibility(jsonElement6 != null ? Db.JQAVH.yxejkub(jsonElement6) : null);
        JsonElement jsonElement7 = (JsonElement) obj.get("animation");
        AnimationConfig animation = parseAnimation(jsonElement7 != null ? Db.JQAVH.yxejkub(jsonElement7) : null);
        JsonElement jsonElement8 = (JsonElement) obj.get("id");
        String strDUI86 = (jsonElement8 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement8)) == null) ? null : jsonPrimitiveMTWLV2.dUI84();
        JsonElement jsonElement9 = (JsonElement) obj.get("analytics");
        AnalyticsConfig analytics = parseAnalytics(jsonElement9 != null ? Db.JQAVH.yxejkub(jsonElement9) : null);
        JsonElement jsonElement10 = (JsonElement) obj.get("dataProvider");
        DataProviderConfig dataProvider = parseDataProvider(jsonElement10 != null ? Db.JQAVH.yxejkub(jsonElement10) : null);
        NudgeConfig nudgeConfig = parseNudgeConfig((JsonElement) obj.get("nudge"));
        JsonElement jsonElement11 = (JsonElement) obj.get("selectedIndex");
        if (jsonElement11 != null && (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement11)) != null) {
            strDUI85 = jsonPrimitiveMTWLV.dUI84();
        }
        return new LayoutComponent.Tabs(modifier, actions, jsonElement5, visibility, animation, strDUI86, analytics, dataProvider, nudgeConfig, list, strDUI85, list2);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:126:0x020e  */
    /* JADX WARN: Code duplicated, block: B:142:0x0249  */
    /* JADX WARN: Code duplicated, block: B:162:0x0280  */
    /* JADX WARN: Code duplicated, block: B:50:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:70:0x013c  */
    /* JADX WARN: Multi-variable type inference failed */
    private final LayoutComponent.Text parseText(JsonObject obj) {
        Integer numValueOf;
        ComponentModifier componentModifier;
        List<JsonElement> list;
        JsonElement jsonElement;
        String strDUI84;
        Float f10;
        Float f11;
        String str;
        String str2;
        Float fValueOf;
        Float f12;
        String str3;
        String str4;
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonPrimitive jsonPrimitiveMTWLV5;
        String strDUI85;
        String strDUI86;
        Float fValueOf2;
        JsonPrimitive jsonPrimitiveMTWLV6;
        JsonPrimitive jsonPrimitiveMTWLV7;
        JsonPrimitive jsonPrimitiveMTWLV8;
        JsonPrimitive jsonPrimitiveMTWLV9;
        JsonElement jsonElement2 = (JsonElement) obj.get("modifier");
        ComponentModifier modifier = parseModifier(jsonElement2 != null ? Db.JQAVH.yxejkub(jsonElement2) : null);
        List<JsonElement> actions = parseActions((JsonElement) obj.get("actions"));
        JsonElement jsonElement3 = (JsonElement) obj.get("eventActions");
        JsonElement jsonElement4 = (JsonElement) obj.get("visibility");
        VisibilityConfig visibility = parseVisibility(jsonElement4 != null ? Db.JQAVH.yxejkub(jsonElement4) : null);
        JsonElement jsonElement5 = (JsonElement) obj.get("animation");
        AnimationConfig animation = parseAnimation(jsonElement5 != null ? Db.JQAVH.yxejkub(jsonElement5) : null);
        JsonElement jsonElement6 = (JsonElement) obj.get("id");
        String strDUI87 = (jsonElement6 == null || (jsonPrimitiveMTWLV9 = Db.JQAVH.mTWLV(jsonElement6)) == null) ? null : jsonPrimitiveMTWLV9.dUI84();
        JsonElement jsonElement7 = (JsonElement) obj.get("analytics");
        AnalyticsConfig analytics = parseAnalytics(jsonElement7 != null ? Db.JQAVH.yxejkub(jsonElement7) : null);
        JsonElement jsonElement8 = (JsonElement) obj.get("dataProvider");
        DataProviderConfig dataProvider = parseDataProvider(jsonElement8 != null ? Db.JQAVH.yxejkub(jsonElement8) : null);
        TransitionList transitionsField = parseTransitionsField(obj);
        NudgeConfig nudgeConfig = parseNudgeConfig((JsonElement) obj.get("nudge"));
        String platformString = parsePlatformString((JsonElement) obj.get("content"));
        if (platformString == null) {
            platformString = "";
        }
        String str5 = platformString;
        JsonElement jsonElement9 = (JsonElement) obj.get("font");
        FontConfig fontConfig = parseFontConfig(jsonElement9 != null ? Db.JQAVH.yxejkub(jsonElement9) : null);
        JsonElement jsonElement10 = (JsonElement) obj.get("fontSize");
        if (jsonElement10 == null) {
            numValueOf = null;
        } else {
            JsonPrimitive jsonPrimitive = jsonElement10 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement10 : null;
            if (jsonPrimitive == null || jsonPrimitive.qLLw0g()) {
                numValueOf = null;
            } else {
                Integer numUTIfLNK0 = Db.JQAVH.uTIfLNK0(jsonPrimitive);
                if (numUTIfLNK0 == null) {
                    Double dRjljd6i = Db.JQAVH.rjljd6i(jsonPrimitive);
                    if (dRjljd6i != null) {
                        numValueOf = Integer.valueOf((int) dRjljd6i.doubleValue());
                    } else {
                        numValueOf = null;
                    }
                } else {
                    numValueOf = numUTIfLNK0;
                }
            }
        }
        Object obj2 = obj.get("fontSize");
        JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
        Integer num = numValueOf;
        if (jsonPrimitive2 == null) {
            componentModifier = modifier;
            list = actions;
            jsonElement = jsonElement3;
            strDUI84 = null;
        } else {
            if (!jsonPrimitive2.qLLw0g()) {
                jsonPrimitive2 = null;
            }
            if (jsonPrimitive2 != null) {
                componentModifier = modifier;
                strDUI84 = jsonPrimitive2.dUI84();
                list = actions;
                jsonElement = jsonElement3;
                if (strDUI84 == null || (!StringsKt.contains$default((CharSequence) strDUI84, (CharSequence) "{", false, 2, (Object) null) && !StringsKt.startsWith$default(strDUI84, "$", false, 2, (Object) null))) {
                }
            } else {
                componentModifier = modifier;
                list = actions;
                jsonElement = jsonElement3;
            }
            strDUI84 = null;
        }
        JsonElement jsonElement11 = (JsonElement) obj.get("fontWeight");
        String strDUI88 = (jsonElement11 == null || (jsonPrimitiveMTWLV8 = Db.JQAVH.mTWLV(jsonElement11)) == null) ? null : jsonPrimitiveMTWLV8.dUI84();
        JsonElement jsonElement12 = (JsonElement) obj.get("fontFamily");
        String strDUI89 = (jsonElement12 == null || (jsonPrimitiveMTWLV7 = Db.JQAVH.mTWLV(jsonElement12)) == null) ? null : jsonPrimitiveMTWLV7.dUI84();
        JsonElement jsonElement13 = (JsonElement) obj.get("fontStyle");
        String strDUI810 = (jsonElement13 == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement13)) == null) ? null : jsonPrimitiveMTWLV6.dUI84();
        ComponentModifier componentModifier2 = componentModifier;
        JsonElement jsonElement14 = (JsonElement) obj.get("letterSpacing");
        List<JsonElement> list2 = list;
        if (jsonElement14 != null) {
            JsonPrimitive jsonPrimitive3 = jsonElement14 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement14 : null;
            if (jsonPrimitive3 == null || jsonPrimitive3.qLLw0g()) {
                fValueOf2 = null;
            } else {
                Float fQLLw0g = Db.JQAVH.qLLw0g(jsonPrimitive3);
                if (fQLLw0g == null) {
                    Double dRjljd6i2 = Db.JQAVH.rjljd6i(jsonPrimitive3);
                    if (dRjljd6i2 != null) {
                        fValueOf2 = Float.valueOf((float) dRjljd6i2.doubleValue());
                    } else {
                        fValueOf2 = null;
                    }
                } else {
                    fValueOf2 = fQLLw0g;
                }
            }
            f10 = fValueOf2;
        } else {
            f10 = null;
        }
        Object obj3 = obj.get("letterSpacing");
        JsonPrimitive jsonPrimitive4 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
        if (jsonPrimitive4 == null) {
            f11 = f10;
            str = strDUI89;
        } else {
            if (!jsonPrimitive4.qLLw0g()) {
                jsonPrimitive4 = null;
            }
            if (jsonPrimitive4 == null || (strDUI86 = jsonPrimitive4.dUI84()) == null) {
                f11 = f10;
                str = strDUI89;
            } else {
                f11 = f10;
                str = strDUI89;
                str2 = (StringsKt.contains$default((CharSequence) strDUI86, (CharSequence) "{", false, 2, (Object) null) || StringsKt.startsWith$default(strDUI86, "$", false, 2, (Object) null)) ? strDUI86 : null;
            }
        }
        JsonElement jsonElement15 = (JsonElement) obj.get("lineHeight");
        if (jsonElement15 == null) {
            fValueOf = null;
        } else {
            JsonPrimitive jsonPrimitive5 = jsonElement15 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement15 : null;
            if (jsonPrimitive5 == null || jsonPrimitive5.qLLw0g()) {
                fValueOf = null;
            } else {
                Float fQLLw0g2 = Db.JQAVH.qLLw0g(jsonPrimitive5);
                if (fQLLw0g2 == null) {
                    Double dRjljd6i3 = Db.JQAVH.rjljd6i(jsonPrimitive5);
                    if (dRjljd6i3 != null) {
                        fValueOf = Float.valueOf((float) dRjljd6i3.doubleValue());
                    } else {
                        fValueOf = null;
                    }
                } else {
                    fValueOf = fQLLw0g2;
                }
            }
        }
        Object obj4 = obj.get("lineHeight");
        JsonPrimitive jsonPrimitive6 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
        if (jsonPrimitive6 == null) {
            f12 = fValueOf;
            str3 = null;
            str4 = str3;
        } else {
            if (!jsonPrimitive6.qLLw0g()) {
                jsonPrimitive6 = null;
            }
            if (jsonPrimitive6 == null || (strDUI85 = jsonPrimitive6.dUI84()) == null) {
                f12 = fValueOf;
                str3 = null;
            } else {
                f12 = fValueOf;
                str3 = null;
                if (StringsKt.contains$default((CharSequence) strDUI85, (CharSequence) "{", false, 2, (Object) null) || StringsKt.startsWith$default(strDUI85, "$", false, 2, (Object) null)) {
                    str4 = strDUI85;
                }
            }
            str4 = str3;
        }
        String colorValue$sprint_sdk_release = parseColorValue$sprint_sdk_release((JsonElement) obj.get("color"));
        JsonElement jsonElement16 = (JsonElement) obj.get("textAlign");
        String strDUI811 = (jsonElement16 == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement16)) == null) ? str3 : jsonPrimitiveMTWLV5.dUI84();
        JsonElement jsonElement17 = (JsonElement) obj.get("maxLines");
        Integer numUTIfLNK1 = (jsonElement17 == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement17)) == null) ? str3 : Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV4);
        JsonElement jsonElement18 = (JsonElement) obj.get("overflow");
        String strDUI812 = (jsonElement18 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement18)) == null) ? str3 : jsonPrimitiveMTWLV3.dUI84();
        JsonElement jsonElement19 = (JsonElement) obj.get("style");
        String strDUI813 = (jsonElement19 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement19)) == null) ? str3 : jsonPrimitiveMTWLV2.dUI84();
        JsonElement jsonElement20 = (JsonElement) obj.get("textDecoration");
        return new LayoutComponent.Text(componentModifier2, list2, jsonElement, visibility, animation, strDUI87, analytics, dataProvider, transitionsField, nudgeConfig, str5, fontConfig, num, strDUI84, strDUI88, str, strDUI810, f11, str2, f12, str4, colorValue$sprint_sdk_release, strDUI811, numUTIfLNK1, strDUI812, strDUI813, (jsonElement20 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement20)) == null) ? str3 : jsonPrimitiveMTWLV.dUI84(), parseBindings(obj));
    }

    private final LayoutComponent.TextField parseTextField(JsonObject obj) {
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonPrimitive jsonPrimitiveMTWLV5;
        JsonPrimitive jsonPrimitiveMTWLV6;
        JsonPrimitive jsonPrimitiveMTWLV7;
        JsonPrimitive jsonPrimitiveMTWLV8;
        JsonPrimitive jsonPrimitiveMTWLV9;
        Boolean boolOsx7Pl0E;
        JsonPrimitive jsonPrimitiveMTWLV10;
        JsonPrimitive jsonPrimitiveMTWLV11;
        JsonPrimitive jsonPrimitiveMTWLV12;
        JsonPrimitive jsonPrimitiveMTWLV13;
        JsonPrimitive jsonPrimitiveMTWLV14;
        JsonPrimitive jsonPrimitiveMTWLV15;
        JsonElement jsonElement = (JsonElement) obj.get("modifier");
        ComponentModifier modifier = parseModifier(jsonElement != null ? Db.JQAVH.yxejkub(jsonElement) : null);
        List<JsonElement> actions = parseActions((JsonElement) obj.get("actions"));
        JsonElement jsonElement2 = (JsonElement) obj.get("eventActions");
        JsonElement jsonElement3 = (JsonElement) obj.get("visibility");
        VisibilityConfig visibility = parseVisibility(jsonElement3 != null ? Db.JQAVH.yxejkub(jsonElement3) : null);
        JsonElement jsonElement4 = (JsonElement) obj.get("animation");
        AnimationConfig animation = parseAnimation(jsonElement4 != null ? Db.JQAVH.yxejkub(jsonElement4) : null);
        JsonElement jsonElement5 = (JsonElement) obj.get("id");
        String strDUI84 = (jsonElement5 == null || (jsonPrimitiveMTWLV15 = Db.JQAVH.mTWLV(jsonElement5)) == null) ? null : jsonPrimitiveMTWLV15.dUI84();
        JsonElement jsonElement6 = (JsonElement) obj.get("analytics");
        AnalyticsConfig analytics = parseAnalytics(jsonElement6 != null ? Db.JQAVH.yxejkub(jsonElement6) : null);
        JsonElement jsonElement7 = (JsonElement) obj.get("dataProvider");
        DataProviderConfig dataProvider = parseDataProvider(jsonElement7 != null ? Db.JQAVH.yxejkub(jsonElement7) : null);
        NudgeConfig nudgeConfig = parseNudgeConfig((JsonElement) obj.get("nudge"));
        JsonElement jsonElement8 = (JsonElement) obj.get("value");
        String strDUI85 = (jsonElement8 == null || (jsonPrimitiveMTWLV14 = Db.JQAVH.mTWLV(jsonElement8)) == null) ? null : jsonPrimitiveMTWLV14.dUI84();
        String platformString = parsePlatformString((JsonElement) obj.get("placeholder"));
        String platformString2 = parsePlatformString((JsonElement) obj.get("label"));
        JsonElement jsonElement9 = (JsonElement) obj.get("stateKey");
        String strDUI86 = (jsonElement9 == null || (jsonPrimitiveMTWLV13 = Db.JQAVH.mTWLV(jsonElement9)) == null) ? null : jsonPrimitiveMTWLV13.dUI84();
        JsonElement jsonElement10 = (JsonElement) obj.get("singleLine");
        Boolean boolOsx7Pl0E2 = (jsonElement10 == null || (jsonPrimitiveMTWLV12 = Db.JQAVH.mTWLV(jsonElement10)) == null) ? null : Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV12);
        JsonElement jsonElement11 = (JsonElement) obj.get("keyboardType");
        String strDUI87 = (jsonElement11 == null || (jsonPrimitiveMTWLV11 = Db.JQAVH.mTWLV(jsonElement11)) == null) ? null : jsonPrimitiveMTWLV11.dUI84();
        JsonElement jsonElement12 = (JsonElement) obj.get("keyboardTypeStateKey");
        String strDUI88 = (jsonElement12 == null || (jsonPrimitiveMTWLV10 = Db.JQAVH.mTWLV(jsonElement12)) == null) ? null : jsonPrimitiveMTWLV10.dUI84();
        JsonElement jsonElement13 = (JsonElement) obj.get("isPassword");
        boolean zBooleanValue = (jsonElement13 == null || (jsonPrimitiveMTWLV9 = Db.JQAVH.mTWLV(jsonElement13)) == null || (boolOsx7Pl0E = Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV9)) == null) ? false : boolOsx7Pl0E.booleanValue();
        JsonElement jsonElement14 = (JsonElement) obj.get(p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON);
        String strDUI89 = (jsonElement14 == null || (jsonPrimitiveMTWLV8 = Db.JQAVH.mTWLV(jsonElement14)) == null) ? null : jsonPrimitiveMTWLV8.dUI84();
        JsonElement jsonElement15 = (JsonElement) obj.get("readOnly");
        Boolean boolOsx7Pl0E3 = (jsonElement15 == null || (jsonPrimitiveMTWLV7 = Db.JQAVH.mTWLV(jsonElement15)) == null) ? null : Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV7);
        JsonElement jsonElement16 = (JsonElement) obj.get("leadingIcon");
        String strDUI810 = (jsonElement16 == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement16)) == null) ? null : jsonPrimitiveMTWLV6.dUI84();
        JsonElement jsonElement17 = (JsonElement) obj.get("trailingIcon");
        String strDUI811 = (jsonElement17 == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement17)) == null) ? null : jsonPrimitiveMTWLV5.dUI84();
        JsonElement jsonElement18 = (JsonElement) obj.get("outlined");
        Boolean boolOsx7Pl0E4 = (jsonElement18 == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement18)) == null) ? null : Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV4);
        JsonElement jsonElement19 = (JsonElement) obj.get("shapeRadius");
        Integer numUTIfLNK0 = (jsonElement19 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement19)) == null) ? null : Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV3);
        JsonElement jsonElement20 = (JsonElement) obj.get("twoWayBinding");
        Boolean boolOsx7Pl0E5 = (jsonElement20 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement20)) == null) ? null : Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV2);
        JsonElement jsonElement21 = (JsonElement) obj.get("font");
        FontConfig fontConfig = parseFontConfig(jsonElement21 != null ? Db.JQAVH.yxejkub(jsonElement21) : null);
        String colorValue$sprint_sdk_release = parseColorValue$sprint_sdk_release((JsonElement) obj.get("color"));
        String colorValue$sprint_sdk_release2 = parseColorValue$sprint_sdk_release((JsonElement) obj.get("placeholderColor"));
        JsonElement jsonElement22 = (JsonElement) obj.get("plain");
        return new LayoutComponent.TextField(modifier, actions, jsonElement2, visibility, animation, strDUI84, analytics, dataProvider, nudgeConfig, strDUI85, platformString, platformString2, strDUI86, boolOsx7Pl0E2, strDUI87, strDUI88, zBooleanValue, strDUI89, boolOsx7Pl0E3, strDUI810, strDUI811, boolOsx7Pl0E4, numUTIfLNK0, boolOsx7Pl0E5, fontConfig, colorValue$sprint_sdk_release, colorValue$sprint_sdk_release2, (jsonElement22 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement22)) == null) ? null : Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV), parseBindings(obj));
    }

    private final TransitionList parseTransitionsField(JsonObject obj) {
        TransitionParser transitionParser = TransitionParser.INSTANCE;
        TransitionList transitions = transitionParser.parseTransitions((JsonElement) obj.get("transitions"));
        TransitionList transitionSugar = transitionParser.parseTransitionSugar((JsonElement) obj.get("transition"));
        return (transitions.getEntries().isEmpty() && transitionSugar.getEntries().isEmpty()) ? TransitionList.INSTANCE.getEMPTY() : new TransitionList(CollectionsKt.plus((Collection) transitions.getEntries(), (Iterable) transitionSugar.getEntries()));
    }

    private final VisibilityConfig parseVisibility(JsonObject obj) {
        JsonPrimitive jsonPrimitiveMTWLV;
        String strDUI84;
        String strDUI85;
        JsonPrimitive jsonPrimitiveMTWLV2;
        VisibilityConfig visibilityConfig = null;
        if (obj == null) {
            return null;
        }
        JsonElement jsonElement = (JsonElement) obj.get("condition");
        if (jsonElement != null && (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement)) != null && (strDUI84 = jsonPrimitiveMTWLV.dUI84()) != null) {
            JsonElement jsonElement2 = (JsonElement) obj.get("hideMode");
            if (jsonElement2 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement2)) == null || (strDUI85 = jsonPrimitiveMTWLV2.dUI84()) == null) {
                strDUI85 = "gone";
            }
            visibilityConfig = new VisibilityConfig(strDUI84, strDUI85);
        }
        return visibilityConfig;
    }

    private final JsonPrimitive resolveDottedPrimitive(JsonObject root, String key) {
        List listSplit$default = StringsKt.split$default((CharSequence) key, new char[]{'.'}, false, 0, 6, (Object) null);
        int size = listSplit$default.size() - 1;
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = root.get(listSplit$default.get(i10));
            root = obj instanceof JsonObject ? (JsonObject) obj : null;
            if (root == null) {
                return null;
            }
        }
        Object obj2 = root.get(CollectionsKt.last(listSplit$default));
        if (obj2 instanceof JsonPrimitive) {
            return (JsonPrimitive) obj2;
        }
        return null;
    }

    public final LayoutComponent createLayoutComponent(String jsonString) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        try {
            JsonElement jsonElementOZ7qYn = json.oZ7qYn(jsonString);
            if (StringsKt.contains$default((CharSequence) jsonString, (CharSequence) "$ref", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) jsonString, (CharSequence) "$fromCaller", false, 2, (Object) null)) {
                jsonElementOZ7qYn = normalizeReservedKeys$sprint_sdk_release(jsonElementOZ7qYn, "");
            }
            return parseComponent(Db.JQAVH.yxejkub(jsonElementOZ7qYn));
        } catch (Exception e10) {
            SprintLogger sprintLogger = SprintLogger.INSTANCE;
            SprintLogger.Level level = SprintLogger.Level.ERROR;
            if (sprintLogger.isEnabled(level)) {
                sprintLogger.log(level, "LayoutParser", "Error parsing layout JSON: " + e10.getMessage());
            }
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final JsonElement normalizeReservedKeys$sprint_sdk_release(JsonElement element, String path) {
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(path, "path");
        if (!(element instanceof JsonObject)) {
            if (!(element instanceof JsonArray)) {
                return element;
            }
            Iterable iterable = (Iterable) element;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            boolean z10 = false;
            int i10 = 0;
            for (Object obj : iterable) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                JsonElement jsonElement = (JsonElement) obj;
                JsonElement jsonElementNormalizeReservedKeys$sprint_sdk_release = INSTANCE.normalizeReservedKeys$sprint_sdk_release(jsonElement, path + "/" + i10);
                if (jsonElementNormalizeReservedKeys$sprint_sdk_release != jsonElement) {
                    z10 = true;
                }
                arrayList.add(jsonElementNormalizeReservedKeys$sprint_sdk_release);
                i10 = i11;
            }
            return z10 ? new JsonArray(arrayList) : (JsonArray) element;
        }
        JsonObject jsonObject = (JsonObject) element;
        boolean zContainsKey = jsonObject.containsKey("$fromCaller");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((Map) element).entrySet()) {
            if (!Intrinsics.areEqual((String) entry.getKey(), "$fromCaller")) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Object key = entry2.getKey();
            String str = (String) entry2.getKey();
            JsonElement jsonElement2 = (JsonElement) entry2.getValue();
            JsonElement jsonElementNormalizeReservedKeys$sprint_sdk_release2 = INSTANCE.normalizeReservedKeys$sprint_sdk_release(jsonElement2, path + "/" + str);
            if (jsonElementNormalizeReservedKeys$sprint_sdk_release2 != jsonElement2) {
                zContainsKey = true;
            }
            linkedHashMap2.put(key, jsonElementNormalizeReservedKeys$sprint_sdk_release2);
        }
        Object obj2 = jsonObject.get("$ref");
        JsonPrimitive jsonPrimitive = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
        String strDUI84 = jsonPrimitive != null ? Db.JQAVH.dUI84(jsonPrimitive) : null;
        if (strDUI84 == null) {
            return zContainsKey ? new JsonObject(linkedHashMap2) : jsonObject;
        }
        return new JsonObject(MapsKt.plus(linkedHashMap2, TuplesKt.to(OCCURRENCE_KEY, Db.JQAVH.eLbhX59K("ref:" + path + p497q7.SFMiYa.COLON + strDUI84))));
    }

    public final Map<String, Integer> parseBundleVersions(String jsonString) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        try {
            JsonElement jsonElementOZ7qYn = json.oZ7qYn(jsonString);
            JsonObject jsonObject = jsonElementOZ7qYn instanceof JsonObject ? (JsonObject) jsonElementOZ7qYn : null;
            if (jsonObject == null) {
                return MapsKt.emptyMap();
            }
            Object obj = jsonObject.get("bundleVersions");
            JsonObject jsonObject2 = obj instanceof JsonObject ? (JsonObject) obj : null;
            if (jsonObject2 == null) {
                return MapsKt.emptyMap();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, JsonElement> entry : jsonObject2.entrySet()) {
                String key = entry.getKey();
                JsonElement value = entry.getValue();
                JsonPrimitive jsonPrimitive = value instanceof JsonPrimitive ? (JsonPrimitive) value : null;
                Integer numUTIfLNK0 = jsonPrimitive != null ? Db.JQAVH.uTIfLNK0(jsonPrimitive) : null;
                if (numUTIfLNK0 != null) {
                    linkedHashMap.put(key, numUTIfLNK0);
                }
            }
            return linkedHashMap;
        } catch (Exception e10) {
            SprintLogger sprintLogger = SprintLogger.INSTANCE;
            SprintLogger.Level level = SprintLogger.Level.ERROR;
            if (sprintLogger.isEnabled(level)) {
                sprintLogger.log(level, "LayoutParser", "parseBundleVersions error: " + e10.getMessage());
            }
            return MapsKt.emptyMap();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0038  */
    /* JADX WARN: Multi-variable type inference failed */
    public final String parseColorValue$sprint_sdk_release(JsonElement element) {
        String strDUI84;
        if (element == 0) {
            return null;
        }
        if (!(element instanceof JsonArray)) {
            if (element instanceof JsonPrimitive) {
                JsonPrimitive jsonPrimitive = (JsonPrimitive) element;
                if (jsonPrimitive.qLLw0g()) {
                    return jsonPrimitive.dUI84();
                }
            }
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (JsonElement jsonElement : (Iterable) element) {
            JsonPrimitive jsonPrimitive2 = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
            if (jsonPrimitive2 == null) {
                strDUI84 = null;
            } else {
                if (!jsonPrimitive2.qLLw0g()) {
                    jsonPrimitive2 = null;
                }
                if (jsonPrimitive2 != null) {
                    strDUI84 = jsonPrimitive2.dUI84();
                } else {
                    strDUI84 = null;
                }
            }
            if (strDUI84 != null) {
                arrayList.add(strDUI84);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = !arrayList2.isEmpty() ? arrayList2 : null;
        if (arrayList3 != null) {
            return CollectionsKt.joinToString$default(arrayList3, "||", null, null, 0, null, null, 62, null);
        }
        return null;
    }

    public final LayoutComponent parseComponent(JsonObject jsonObject) {
        Object next;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        try {
            if (jsonObject.containsKey("$ref")) {
                return parseRefNode(jsonObject);
            }
            if (jsonObject.containsKey("column")) {
                Object obj = jsonObject.get("column");
                JsonObject jsonObject2 = obj instanceof JsonObject ? (JsonObject) obj : null;
                if (jsonObject2 != null) {
                    return INSTANCE.parseColumn(jsonObject2);
                }
                return null;
            }
            if (jsonObject.containsKey("row")) {
                Object obj2 = jsonObject.get("row");
                JsonObject jsonObject3 = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
                if (jsonObject3 != null) {
                    return INSTANCE.parseRow(jsonObject3);
                }
                return null;
            }
            if (jsonObject.containsKey("box")) {
                Object obj3 = jsonObject.get("box");
                JsonObject jsonObject4 = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
                if (jsonObject4 != null) {
                    return INSTANCE.parseBox(jsonObject4);
                }
                return null;
            }
            if (jsonObject.containsKey("richText")) {
                Object obj4 = jsonObject.get("richText");
                JsonObject jsonObject5 = obj4 instanceof JsonObject ? (JsonObject) obj4 : null;
                if (jsonObject5 != null) {
                    return INSTANCE.parseRichText(jsonObject5);
                }
                return null;
            }
            if (jsonObject.containsKey("rich_text")) {
                Object obj5 = jsonObject.get("rich_text");
                JsonObject jsonObject6 = obj5 instanceof JsonObject ? (JsonObject) obj5 : null;
                if (jsonObject6 != null) {
                    return INSTANCE.parseRichText(jsonObject6);
                }
                return null;
            }
            if (jsonObject.containsKey("text")) {
                Object obj6 = jsonObject.get("text");
                JsonObject jsonObject7 = obj6 instanceof JsonObject ? (JsonObject) obj6 : null;
                if (jsonObject7 != null) {
                    return INSTANCE.parseText(jsonObject7);
                }
                return null;
            }
            if (jsonObject.containsKey("button")) {
                Object obj7 = jsonObject.get("button");
                JsonObject jsonObject8 = obj7 instanceof JsonObject ? (JsonObject) obj7 : null;
                if (jsonObject8 != null) {
                    return INSTANCE.parseButton(jsonObject8);
                }
                return null;
            }
            if (jsonObject.containsKey(BaseViewModel.PaymentType.CARD)) {
                Object obj8 = jsonObject.get(BaseViewModel.PaymentType.CARD);
                JsonObject jsonObject9 = obj8 instanceof JsonObject ? (JsonObject) obj8 : null;
                if (jsonObject9 != null) {
                    return INSTANCE.parseCard(jsonObject9);
                }
                return null;
            }
            if (jsonObject.containsKey("image")) {
                Object obj9 = jsonObject.get("image");
                JsonObject jsonObject10 = obj9 instanceof JsonObject ? (JsonObject) obj9 : null;
                if (jsonObject10 != null) {
                    return INSTANCE.parseImage(jsonObject10);
                }
                return null;
            }
            if (jsonObject.containsKey("rive")) {
                Object obj10 = jsonObject.get("rive");
                JsonObject jsonObject11 = obj10 instanceof JsonObject ? (JsonObject) obj10 : null;
                if (jsonObject11 != null) {
                    return INSTANCE.parseRive(jsonObject11);
                }
                return null;
            }
            if (jsonObject.containsKey("lottie")) {
                Object obj11 = jsonObject.get("lottie");
                JsonObject jsonObject12 = obj11 instanceof JsonObject ? (JsonObject) obj11 : null;
                if (jsonObject12 != null) {
                    return INSTANCE.parseLottie(jsonObject12);
                }
                return null;
            }
            if (jsonObject.containsKey("spacer")) {
                Object obj12 = jsonObject.get("spacer");
                JsonObject jsonObject13 = obj12 instanceof JsonObject ? (JsonObject) obj12 : null;
                if (jsonObject13 != null) {
                    return INSTANCE.parseSpacer(jsonObject13);
                }
                return null;
            }
            if (jsonObject.containsKey("lazyList")) {
                Object obj13 = jsonObject.get("lazyList");
                JsonObject jsonObject14 = obj13 instanceof JsonObject ? (JsonObject) obj13 : null;
                if (jsonObject14 != null) {
                    return INSTANCE.parseLazyList(jsonObject14);
                }
                return null;
            }
            if (jsonObject.containsKey("lazy_list")) {
                Object obj14 = jsonObject.get("lazy_list");
                JsonObject jsonObject15 = obj14 instanceof JsonObject ? (JsonObject) obj14 : null;
                if (jsonObject15 != null) {
                    return INSTANCE.parseLazyList(jsonObject15);
                }
                return null;
            }
            if (jsonObject.containsKey("list")) {
                Object obj15 = jsonObject.get("list");
                JsonObject jsonObject16 = obj15 instanceof JsonObject ? (JsonObject) obj15 : null;
                if (jsonObject16 != null) {
                    return INSTANCE.parseLazyList(jsonObject16);
                }
                return null;
            }
            if (jsonObject.containsKey("lazyGrid")) {
                Object obj16 = jsonObject.get("lazyGrid");
                JsonObject jsonObject17 = obj16 instanceof JsonObject ? (JsonObject) obj16 : null;
                if (jsonObject17 != null) {
                    return INSTANCE.parseLazyGrid(jsonObject17);
                }
                return null;
            }
            if (jsonObject.containsKey("lazy_grid")) {
                Object obj17 = jsonObject.get("lazy_grid");
                JsonObject jsonObject18 = obj17 instanceof JsonObject ? (JsonObject) obj17 : null;
                if (jsonObject18 != null) {
                    return INSTANCE.parseLazyGrid(jsonObject18);
                }
                return null;
            }
            if (jsonObject.containsKey("divider")) {
                Object obj18 = jsonObject.get("divider");
                JsonObject jsonObject19 = obj18 instanceof JsonObject ? (JsonObject) obj18 : null;
                if (jsonObject19 != null) {
                    return INSTANCE.parseDivider(jsonObject19);
                }
                return null;
            }
            if (jsonObject.containsKey(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON)) {
                Object obj19 = jsonObject.get(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON);
                JsonObject jsonObject20 = obj19 instanceof JsonObject ? (JsonObject) obj19 : null;
                if (jsonObject20 != null) {
                    return INSTANCE.parseIcon(jsonObject20);
                }
                return null;
            }
            if (jsonObject.containsKey("textField")) {
                Object obj20 = jsonObject.get("textField");
                JsonObject jsonObject21 = obj20 instanceof JsonObject ? (JsonObject) obj20 : null;
                if (jsonObject21 != null) {
                    return INSTANCE.parseTextField(jsonObject21);
                }
                return null;
            }
            if (jsonObject.containsKey("textfield")) {
                Object obj21 = jsonObject.get("textfield");
                JsonObject jsonObject22 = obj21 instanceof JsonObject ? (JsonObject) obj21 : null;
                if (jsonObject22 != null) {
                    return INSTANCE.parseTextField(jsonObject22);
                }
                return null;
            }
            if (jsonObject.containsKey("searchBar")) {
                Object obj22 = jsonObject.get("searchBar");
                JsonObject jsonObject23 = obj22 instanceof JsonObject ? (JsonObject) obj22 : null;
                if (jsonObject23 != null) {
                    return INSTANCE.parseSearchBar(jsonObject23);
                }
                return null;
            }
            if (jsonObject.containsKey("search_bar")) {
                Object obj23 = jsonObject.get("search_bar");
                JsonObject jsonObject24 = obj23 instanceof JsonObject ? (JsonObject) obj23 : null;
                if (jsonObject24 != null) {
                    return INSTANCE.parseSearchBar(jsonObject24);
                }
                return null;
            }
            if (jsonObject.containsKey("checkbox")) {
                Object obj24 = jsonObject.get("checkbox");
                JsonObject jsonObject25 = obj24 instanceof JsonObject ? (JsonObject) obj24 : null;
                if (jsonObject25 != null) {
                    return INSTANCE.parseCheckbox(jsonObject25);
                }
                return null;
            }
            if (jsonObject.containsKey("switch")) {
                Object obj25 = jsonObject.get("switch");
                JsonObject jsonObject26 = obj25 instanceof JsonObject ? (JsonObject) obj25 : null;
                if (jsonObject26 != null) {
                    return INSTANCE.parseSwitch(jsonObject26);
                }
                return null;
            }
            if (jsonObject.containsKey("linearProgress")) {
                Object obj26 = jsonObject.get("linearProgress");
                JsonObject jsonObject27 = obj26 instanceof JsonObject ? (JsonObject) obj26 : null;
                if (jsonObject27 != null) {
                    return INSTANCE.parseLinearProgress(jsonObject27);
                }
                return null;
            }
            if (jsonObject.containsKey("circularProgress")) {
                Object obj27 = jsonObject.get("circularProgress");
                JsonObject jsonObject28 = obj27 instanceof JsonObject ? (JsonObject) obj27 : null;
                if (jsonObject28 != null) {
                    return INSTANCE.parseCircularProgress(jsonObject28);
                }
                return null;
            }
            if (jsonObject.containsKey("dialog")) {
                Object obj28 = jsonObject.get("dialog");
                JsonObject jsonObject29 = obj28 instanceof JsonObject ? (JsonObject) obj28 : null;
                if (jsonObject29 != null) {
                    return INSTANCE.parseDialog(jsonObject29);
                }
                return null;
            }
            if (jsonObject.containsKey("bottomSheet")) {
                Object obj29 = jsonObject.get("bottomSheet");
                JsonObject jsonObject30 = obj29 instanceof JsonObject ? (JsonObject) obj29 : null;
                if (jsonObject30 != null) {
                    return INSTANCE.parseBottomSheet(jsonObject30);
                }
                return null;
            }
            if (jsonObject.containsKey("tabs")) {
                Object obj30 = jsonObject.get("tabs");
                JsonObject jsonObject31 = obj30 instanceof JsonObject ? (JsonObject) obj30 : null;
                if (jsonObject31 != null) {
                    return INSTANCE.parseTabs(jsonObject31);
                }
                return null;
            }
            if (jsonObject.containsKey("collapsingLayout")) {
                Object obj31 = jsonObject.get("collapsingLayout");
                JsonObject jsonObject32 = obj31 instanceof JsonObject ? (JsonObject) obj31 : null;
                if (jsonObject32 != null) {
                    return INSTANCE.parseCollapsingLayout(jsonObject32);
                }
                return null;
            }
            if (jsonObject.containsKey("collapsing_layout")) {
                Object obj32 = jsonObject.get("collapsing_layout");
                JsonObject jsonObject33 = obj32 instanceof JsonObject ? (JsonObject) obj32 : null;
                if (jsonObject33 != null) {
                    return INSTANCE.parseCollapsingLayout(jsonObject33);
                }
                return null;
            }
            if (jsonObject.containsKey("collapsingToolbar")) {
                Object obj33 = jsonObject.get("collapsingToolbar");
                JsonObject jsonObject34 = obj33 instanceof JsonObject ? (JsonObject) obj33 : null;
                if (jsonObject34 != null) {
                    return INSTANCE.parseCollapsingLayout(jsonObject34);
                }
                return null;
            }
            if (jsonObject.containsKey("editable_text_field")) {
                Object obj34 = jsonObject.get("editable_text_field");
                JsonObject jsonObject35 = obj34 instanceof JsonObject ? (JsonObject) obj34 : null;
                if (jsonObject35 != null) {
                    return INSTANCE.parseCustom("editable_text_field", jsonObject35);
                }
                return null;
            }
            if (jsonObject.containsKey("type")) {
                return parseLegacyComponent(jsonObject);
            }
            if (jsonObject.containsKey("topBar")) {
                Object obj35 = jsonObject.get("topBar");
                JsonObject jsonObject36 = obj35 instanceof JsonObject ? (JsonObject) obj35 : null;
                if (jsonObject36 != null) {
                    return INSTANCE.parseTopBar(jsonObject36);
                }
                return null;
            }
            if (jsonObject.containsKey("top_bar")) {
                Object obj36 = jsonObject.get("top_bar");
                JsonObject jsonObject37 = obj36 instanceof JsonObject ? (JsonObject) obj36 : null;
                if (jsonObject37 != null) {
                    return INSTANCE.parseTopBar(jsonObject37);
                }
                return null;
            }
            Iterator<T> it2 = jsonObject.keySet().iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (CollectionsKt.listOf((Object[]) new String[]{"modifier", "actions", "eventActions", "children", "visibility", "animation", "id", "analytics", "dataProvider", "nudge", "searchBar", "search_bar"}).contains((String) next));
            String str = (String) next;
            if (str != null) {
                SprintLogger sprintLogger = SprintLogger.INSTANCE;
                SprintLogger.Level level = SprintLogger.Level.WARN;
                if (sprintLogger.isEnabled(level)) {
                    sprintLogger.log(level, WarningsSnapshotBuilder.TAG_SCHEMA, "unknown component type '" + str + "' — rendering as Custom fallback");
                }
                Object obj37 = jsonObject.get(str);
                JsonObject jsonObject38 = obj37 instanceof JsonObject ? (JsonObject) obj37 : null;
                if (jsonObject38 != null) {
                    return INSTANCE.parseCustom(str, jsonObject38);
                }
            }
            return null;
        } catch (Exception e10) {
            SprintLogger sprintLogger2 = SprintLogger.INSTANCE;
            SprintLogger.Level level2 = SprintLogger.Level.ERROR;
            if (sprintLogger2.isEnabled(level2)) {
                sprintLogger2.log(level2, "LayoutParser", "Error parsing component: " + e10.getMessage());
            }
            e10.printStackTrace();
            return null;
        }
    }

    public final Map<String, String> parseInitialState(String jsonString) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        try {
            JsonElement jsonElementOZ7qYn = json.oZ7qYn(jsonString);
            JsonObject jsonObject = jsonElementOZ7qYn instanceof JsonObject ? (JsonObject) jsonElementOZ7qYn : null;
            if (jsonObject == null) {
                return MapsKt.emptyMap();
            }
            JsonElement jsonElement = (JsonElement) jsonObject.get("initialState");
            if (jsonElement == null) {
                jsonElement = (JsonElement) jsonObject.get("initial_state");
            }
            JsonObject jsonObject2 = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
            if (jsonObject2 == null) {
                return MapsKt.emptyMap();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, JsonElement> entry : jsonObject2.entrySet()) {
                String key = entry.getKey();
                JsonElement value = entry.getValue();
                JsonPrimitive jsonPrimitive = value instanceof JsonPrimitive ? (JsonPrimitive) value : null;
                String strDUI84 = jsonPrimitive != null ? Db.JQAVH.dUI84(jsonPrimitive) : null;
                if (strDUI84 != null) {
                    linkedHashMap.put(key, strDUI84);
                }
            }
            return linkedHashMap;
        } catch (Exception e10) {
            SprintLogger sprintLogger = SprintLogger.INSTANCE;
            SprintLogger.Level level = SprintLogger.Level.ERROR;
            if (sprintLogger.isEnabled(level)) {
                sprintLogger.log(level, "LayoutParser", "parseInitialState error: " + e10.getMessage());
            }
            return MapsKt.emptyMap();
        }
    }

    public final Map<String, BundleConfig> parseLayoutBundles(String jsonString) {
        Long lRtsRj;
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        try {
            JsonElement jsonElementOZ7qYn = json.oZ7qYn(jsonString);
            JsonObject jsonObject = jsonElementOZ7qYn instanceof JsonObject ? (JsonObject) jsonElementOZ7qYn : null;
            if (jsonObject == null) {
                return MapsKt.emptyMap();
            }
            Object obj = jsonObject.get("bundles");
            JsonObject jsonObject2 = obj instanceof JsonObject ? (JsonObject) obj : null;
            if (jsonObject2 == null) {
                return MapsKt.emptyMap();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, JsonElement> entry : jsonObject2.entrySet()) {
                String key = entry.getKey();
                JsonElement value = entry.getValue();
                JsonObject jsonObject3 = value instanceof JsonObject ? (JsonObject) value : null;
                if (jsonObject3 == null) {
                    SprintLogger sprintLogger = SprintLogger.INSTANCE;
                    SprintLogger.Level level = SprintLogger.Level.WARN;
                    if (sprintLogger.isEnabled(level)) {
                        sprintLogger.log(level, "LayoutParser", "bundles['" + key + "'] is not an object — skipping");
                    }
                } else {
                    BundleSource inlineBundleSource = parseInlineBundleSource(key, jsonObject3);
                    if (inlineBundleSource != null) {
                        BundleConfig.Builder builder = BundleConfig.INSTANCE.builder(inlineBundleSource);
                        Object obj2 = jsonObject3.get("timeoutMs");
                        JsonPrimitive jsonPrimitive = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                        if (jsonPrimitive != null && (lRtsRj = Db.JQAVH.rtsRj(jsonPrimitive)) != null) {
                            builder.timeoutMs(lRtsRj.longValue());
                        }
                        linkedHashMap.put(key, builder.build());
                    }
                }
            }
            return linkedHashMap;
        } catch (Exception e10) {
            SprintLogger sprintLogger2 = SprintLogger.INSTANCE;
            SprintLogger.Level level2 = SprintLogger.Level.ERROR;
            if (sprintLogger2.isEnabled(level2)) {
                sprintLogger2.log(level2, "LayoutParser", "parseLayoutBundles error: " + e10.getMessage());
            }
            return MapsKt.emptyMap();
        }
    }

    public final String parseScreenChrome(String jsonString) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        try {
            JsonElement jsonElementOZ7qYn = json.oZ7qYn(jsonString);
            JsonObject jsonObject = jsonElementOZ7qYn instanceof JsonObject ? (JsonObject) jsonElementOZ7qYn : null;
            if (jsonObject == null) {
                return null;
            }
            Object obj = jsonObject.get("chrome");
            JsonObject jsonObject2 = obj instanceof JsonObject ? (JsonObject) obj : null;
            if (jsonObject2 == null) {
                return null;
            }
            return parseColorValue$sprint_sdk_release((JsonElement) jsonObject2.get("pageBackground"));
        } catch (Exception e10) {
            SprintLogger sprintLogger = SprintLogger.INSTANCE;
            SprintLogger.Level level = SprintLogger.Level.ERROR;
            if (sprintLogger.isEnabled(level)) {
                sprintLogger.log(level, "LayoutParser", "parseScreenChrome error: " + e10.getMessage());
            }
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x014b, code lost:
    
        if (r1.equals("search_bar") == false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0153, code lost:
    
        return parseSearchBar(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x015a, code lost:
    
        if (r1.equals("rich_text") == false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0164, code lost:
    
        if (r1.equals("topbar") == false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x016e, code lost:
    
        if (r1.equals("tabrow") == false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0196, code lost:
    
        if (r1.equals("textfield") == false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x01af, code lost:
    
        if (r1.equals("top_bar") == false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x01b7, code lost:
    
        return parseTopBar(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x01be, code lost:
    
        if (r1.equals("lazylist") == false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0033, code lost:
    
        if (r1.equals(p012a8.QSF.unxpZGuGQEiNMG.XxqLVVoW) == false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x01c6, code lost:
    
        return parseLazyList(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x01cd, code lost:
    
        if (r1.equals("lazygrid") == false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x01d5, code lost:
    
        return parseLazyGrid(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0207, code lost:
    
        if (r1.equals("richtext") == false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x020e, code lost:
    
        return parseRichText(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0215, code lost:
    
        if (r1.equals("tab_row") == false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003d, code lost:
    
        if (r1.equals("searchbar") == false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x021c, code lost:
    
        return parseTabs(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0223, code lost:
    
        if (r1.equals(net.one97.storefront.utils.SFConstants.ITEM_TYPE_INTERSTITIAL_BS) == false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x022a, code lost:
    
        return parseBottomSheet(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0231, code lost:
    
        if (r1.equals("circularprogress") == false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0238, code lost:
    
        return parseCircularProgress(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x023f, code lost:
    
        if (r1.equals("linearprogress") == false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x0246, code lost:
    
        return parseLinearProgress(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x024d, code lost:
    
        if (r1.equals("text_field") == false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x0258, code lost:
    
        return parseTextField(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0056, code lost:
    
        if (r1.equals("collapsinglayout") == false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006f, code lost:
    
        if (r1.equals("circular_progress") == false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0079, code lost:
    
        if (r1.equals("collapsingtoolbar") == false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0083, code lost:
    
        if (r1.equals("linear_progress") == false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x008d, code lost:
    
        if (r1.equals("input") == false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00b5, code lost:
    
        if (r1.equals("tabs") == false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00ce, code lost:
    
        if (r1.equals("list") == false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00e7, code lost:
    
        if (r1.equals("grid") == false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x011e, code lost:
    
        if (r1.equals("lazy_list") == false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0128, code lost:
    
        if (r1.equals("lazy_grid") == false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0132, code lost:
    
        if (r1.equals("collapsing_layout") == false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x013a, code lost:
    
        return parseCollapsingLayout(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0141, code lost:
    
        if (r1.equals("bottomsheet") == false) goto L190;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final com.paytm.sprint.sdk.sdui.engine.LayoutComponent parseLegacyComponent(kotlinx.serialization.json.JsonObject r4) {
        /*
            Method dump skipped, instruction units count: 778
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.engine.LayoutParser.parseLegacyComponent(kotlinx.serialization.json.JsonObject):com.paytm.sprint.sdk.sdui.engine.LayoutComponent");
    }

    private final List<RichTextSpan> parseRichTextSpans(JsonElement element) {
        RichTextSpan richTextSpan;
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonPrimitive jsonPrimitiveMTWLV5;
        JsonArray jsonArray = element instanceof JsonArray ? (JsonArray) element : null;
        if (jsonArray == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (JsonElement jsonElement : jsonArray) {
            JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
            if (jsonObject == null) {
                richTextSpan = null;
            } else {
                LayoutParser layoutParser = INSTANCE;
                String platformString = layoutParser.parsePlatformString((JsonElement) jsonObject.get("text"));
                if (platformString == null) {
                    platformString = "";
                }
                String colorValue$sprint_sdk_release = layoutParser.parseColorValue$sprint_sdk_release((JsonElement) jsonObject.get("color"));
                JsonElement jsonElement2 = (JsonElement) jsonObject.get("fontSize");
                Integer numUTIfLNK0 = (jsonElement2 == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement2)) == null) ? null : Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV5);
                JsonElement jsonElement3 = (JsonElement) jsonObject.get("fontWeight");
                String strDUI84 = (jsonElement3 == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement3)) == null) ? null : jsonPrimitiveMTWLV4.dUI84();
                JsonElement jsonElement4 = (JsonElement) jsonObject.get("fontFamily");
                String strDUI85 = (jsonElement4 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement4)) == null) ? null : jsonPrimitiveMTWLV3.dUI84();
                JsonElement jsonElement5 = (JsonElement) jsonObject.get("fontStyle");
                String strDUI86 = (jsonElement5 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement5)) == null) ? null : jsonPrimitiveMTWLV2.dUI84();
                JsonElement jsonElement6 = (JsonElement) jsonObject.get("textDecoration");
                richTextSpan = new RichTextSpan(platformString, colorValue$sprint_sdk_release, numUTIfLNK0, strDUI84, strDUI85, strDUI86, (jsonElement6 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement6)) == null) ? null : jsonPrimitiveMTWLV.dUI84(), (JsonElement) jsonObject.get(pdEt.tls));
            }
            if (richTextSpan != null) {
                arrayList.add(richTextSpan);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:58:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00da  */
    /* JADX WARN: Code duplicated, block: B:64:0x0101  */
    /* JADX WARN: Code duplicated, block: B:65:0x0104  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0048, code lost:
    
        if (r2.equals("small") == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0051, code lost:
    
        if (r2.equals(net.one97.storefront.utils.ViewHolderFactory.LARGE) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005a, code lost:
    
        if (r2.equals("hero") == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0063, code lost:
    
        if (r2.equals("medium") != false) goto L36;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:45:0x00aa. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:61:0x00da, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final com.paytm.sprint.sdk.sdui.engine.LayoutComponent.TopBar parseTopBar(kotlinx.serialization.json.JsonObject r33) {
        /*
            Method dump skipped, instruction units count: 816
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.engine.LayoutParser.parseTopBar(kotlinx.serialization.json.JsonObject):com.paytm.sprint.sdk.sdui.engine.LayoutComponent$TopBar");
    }

    public final Integer parseMinSprintSdkVersion(String jsonString) {
        Intrinsics.checkNotNullParameter(jsonString, fsCaRAQgJwKsm.YAA);
        try {
            JsonElement jsonElementOZ7qYn = json.oZ7qYn(jsonString);
            JsonObject jsonObject = jsonElementOZ7qYn instanceof JsonObject ? (JsonObject) jsonElementOZ7qYn : null;
            if (jsonObject == null) {
                return null;
            }
            JsonElement jsonElement = (JsonElement) jsonObject.get("minSprintSdkVersion");
            if (jsonElement == null && (jsonElement = (JsonElement) jsonObject.get("min_sprint_sdk_version")) == null) {
                return null;
            }
            JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
            if (jsonPrimitive != null) {
                return Db.JQAVH.uTIfLNK0(jsonPrimitive);
            }
            return null;
        } catch (Exception e10) {
            SprintLogger sprintLogger = SprintLogger.INSTANCE;
            SprintLogger.Level level = SprintLogger.Level.ERROR;
            if (sprintLogger.isEnabled(level)) {
                sprintLogger.log(level, "LayoutParser", "parseMinSprintSdkVersion error: " + e10.getMessage());
            }
            return null;
        }
    }
}
