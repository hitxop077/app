package En;

import Cb.FjjWA4N;
import Cb.GMtmhHQ;
import Cb.HUwff;
import Cb.KpPYc30;
import Db.ItX6BnZf;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@p739yb.SFMiYa
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\bf\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\t\b\u0087\b\u0018\u0000 ©\u00012\u00020\u0001:\u0004ª\u0001«\u0001B\u0093\u0002\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0004\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010#\u001a\u0004\u0018\u00010\"\u0012\b\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\b&\u0010'J'\u0010.\u001a\u00020-2\u0006\u0010(\u001a\u00020\u00002\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+H\u0001¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b2\u00103J\u001a\u00106\u001a\u0002052\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b6\u00107R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b8\u00109\u0012\u0004\b=\u0010>\u001a\u0004\b:\u00101\"\u0004\b;\u0010<R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b?\u0010@\u0012\u0004\bE\u0010>\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR.\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bF\u0010G\u0012\u0004\bL\u0010>\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR.\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00000\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bM\u0010G\u0012\u0004\bP\u0010>\u001a\u0004\bN\u0010I\"\u0004\bO\u0010KR.\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bQ\u0010G\u0012\u0004\bT\u0010>\u001a\u0004\bR\u0010I\"\u0004\bS\u0010KR*\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bA\u0010U\u0012\u0004\bY\u0010>\u001a\u0004\bQ\u0010V\"\u0004\bW\u0010XR*\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bH\u0010Z\u0012\u0004\b_\u0010>\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R*\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b`\u0010a\u0012\u0004\be\u0010>\u001a\u0004\b`\u0010b\"\u0004\bc\u0010dR*\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bf\u0010g\u0012\u0004\bk\u0010>\u001a\u0004\bf\u0010h\"\u0004\bi\u0010jR*\u0010\u0015\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bl\u0010Z\u0012\u0004\bn\u0010>\u001a\u0004\bF\u0010\\\"\u0004\bm\u0010^R*\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bN\u00109\u0012\u0004\bp\u0010>\u001a\u0004\b?\u00101\"\u0004\bo\u0010<R*\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bq\u00109\u0012\u0004\bs\u0010>\u001a\u0004\bl\u00101\"\u0004\br\u0010<R*\u0010\u0018\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bt\u0010g\u0012\u0004\bw\u0010>\u001a\u0004\bu\u0010h\"\u0004\bv\u0010jR*\u0010\u0019\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bx\u0010g\u0012\u0004\bz\u0010>\u001a\u0004\bx\u0010h\"\u0004\by\u0010jR*\u0010\u001a\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b:\u0010Z\u0012\u0004\b}\u0010>\u001a\u0004\b{\u0010\\\"\u0004\b|\u0010^R/\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u001d\n\u0004\b~\u0010\u007f\u0012\u0005\b\u0084\u0001\u0010>\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R-\u0010\u001c\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u001b\n\u0004\bR\u00109\u0012\u0005\b\u0087\u0001\u0010>\u001a\u0005\b\u0085\u0001\u00101\"\u0005\b\u0086\u0001\u0010<R-\u0010\u001d\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u001b\n\u0004\bo\u00109\u0012\u0005\b\u008a\u0001\u0010>\u001a\u0005\b\u0088\u0001\u00101\"\u0005\b\u0089\u0001\u0010<R0\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0005\b\u008b\u0001\u0010\u007f\u0012\u0005\b\u008e\u0001\u0010>\u001a\u0006\b\u008c\u0001\u0010\u0081\u0001\"\u0006\b\u008d\u0001\u0010\u0083\u0001R-\u0010\u001f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u001b\n\u0004\bJ\u00109\u0012\u0005\b\u0091\u0001\u0010>\u001a\u0005\b\u008f\u0001\u00101\"\u0005\b\u0090\u0001\u0010<R,\u0010 \u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u001a\n\u0004\bc\u00109\u0012\u0005\b\u0093\u0001\u0010>\u001a\u0004\bt\u00101\"\u0005\b\u0092\u0001\u0010<R-\u0010!\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u001b\n\u0005\b\u0094\u0001\u00109\u0012\u0005\b\u0096\u0001\u0010>\u001a\u0004\bq\u00101\"\u0005\b\u0095\u0001\u0010<R-\u0010#\u001a\u00020\"8\u0006@\u0006X\u0087\u000e¢\u0006\u001d\n\u0005\br\u0010\u0097\u0001\u0012\u0005\b\u009b\u0001\u0010>\u001a\u0005\b~\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001R2\u0010¢\u0001\u001a\u0005\u0018\u00010\u009c\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0005\bO\u0010\u009d\u0001\u0012\u0005\b¡\u0001\u0010>\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0006\b\u0094\u0001\u0010 \u0001R<\u0010¨\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000f0£\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0006\b\u0095\u0001\u0010¤\u0001\u0012\u0005\b§\u0001\u0010>\u001a\u0005\bM\u0010¥\u0001\"\u0006\b\u008b\u0001\u0010¦\u0001¨\u0006¬\u0001"}, d2 = {"LEn/JmXmcSi;", "", "", "seen0", "", "type", "", "id", "", "LEn/GU39Hcg;", "items", "subViews", "viewItems", "LEn/W7Cnq5;", SFAsyncDataSourceManager.DESTINATION_HEADER, "Lkotlinx/serialization/json/JsonElement;", "footer", "LEn/JQAVH;", "metaLayout", "Lkotlinx/serialization/json/JsonObject;", "propertiesMap", "externalConfig", "displayType", "storefrontUiType", "experiment", "tooltipMap", "tips", "tagRequired", "viewTag", "className", "containerSize", p497q7.SFMiYa.EXTRA_LAYOUT_TYPE, "title", "subtitle", "LEn/NUIvmoc;", "uiState", "LCb/FjjWA4N;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/lang/Long;Ljava/util/List;Ljava/util/List;Ljava/util/List;LEn/W7Cnq5;Lkotlinx/serialization/json/JsonElement;LEn/JQAVH;Lkotlinx/serialization/json/JsonObject;Lkotlinx/serialization/json/JsonElement;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlinx/serialization/json/JsonObject;Lkotlinx/serialization/json/JsonElement;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LEn/NUIvmoc;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "nyeBEo", "(LEn/JmXmcSi;LBb/LNd998w;LAb/XbU7b;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Ljava/lang/String;", "yxejkub", "eTQUrp", "(Ljava/lang/String;)V", "getType$annotations", "()V", "aXYSYCVY", "Ljava/lang/Long;", "osx7Pl0E", "()Ljava/lang/Long;", "setId", "(Ljava/lang/Long;)V", "getId$annotations", "eLbhX59K", "Ljava/util/List;", "dUI84", "()Ljava/util/List;", "oyaOvpOs", "(Ljava/util/List;)V", "getItems$annotations", "zDWsfFRp", "qLLw0g", "c1pvtY", "getSubViews$annotations", "ivfTYNl", "rJCQt16", "setViewItems", "getViewItems$annotations", "LEn/W7Cnq5;", "()LEn/W7Cnq5;", "setHeader", "(LEn/W7Cnq5;)V", "getHeader$annotations", "Lkotlinx/serialization/json/JsonElement;", "getFooter", "()Lkotlinx/serialization/json/JsonElement;", "setFooter", "(Lkotlinx/serialization/json/JsonElement;)V", "getFooter$annotations", "oZ7qYn", "LEn/JQAVH;", "()LEn/JQAVH;", "n84TFkA9", "(LEn/JQAVH;)V", "getMetaLayout$annotations", "rjljd6i", "Lkotlinx/serialization/json/JsonObject;", "()Lkotlinx/serialization/json/JsonObject;", "setPropertiesMap", "(Lkotlinx/serialization/json/JsonObject;)V", "getPropertiesMap$annotations", "zPJpxWz", "setExternalConfig", "getExternalConfig$annotations", "jAM6dcNA", "getDisplayType$annotations", "q1ORKN", "sMxPLer", "getStorefrontUiType$annotations", "uTIfLNK0", "getExperiment", "setExperiment", "getExperiment$annotations", "uYRSwDm", "setTooltipMap", "getTooltipMap$annotations", "getTips", "setTips", "getTips$annotations", "mTWLV", "Ljava/lang/Integer;", "getTagRequired", "()Ljava/lang/Integer;", "setTagRequired", "(Ljava/lang/Integer;)V", "getTagRequired$annotations", "getViewTag", "setViewTag", "getViewTag$annotations", "getClassName", "setClassName", "getClassName$annotations", "rtsRj", "getContainerSize", "setContainerSize", "getContainerSize$annotations", "getLayoutType", "setLayoutType", "getLayoutType$annotations", "mK94T", "getTitle$annotations", "bsO5Vo", "eImdmIyv", "getSubtitle$annotations", "LEn/NUIvmoc;", "()LEn/NUIvmoc;", "setUiState", "(LEn/NUIvmoc;)V", "getUiState$annotations", "LEn/VI3TfJlk;", "LEn/VI3TfJlk;", "getPlatformContext", "()LEn/VI3TfJlk;", "(LEn/VI3TfJlk;)V", "getPlatformContext$annotations", "platformContext", "", "Ljava/util/Map;", "()Ljava/util/Map;", "(Ljava/util/Map;)V", "getExtras$annotations", p497q7.SFMiYa.EXTRAS, "Companion", "MY3jR", "AAnYcst", "sf-multiplatform_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class JmXmcSi {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final p739yb.AAnYcst[] mK94T;

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
    public Long id;

    /* JADX INFO: renamed from: bsO5Vo, reason: from kotlin metadata */
    public String subtitle;

    /* JADX INFO: renamed from: c1pvtY, reason: from kotlin metadata */
    public VI3TfJlk platformContext;

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata */
    public JsonElement footer;

    /* JADX INFO: renamed from: eImdmIyv, reason: from kotlin metadata */
    public Map extras;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata */
    public List items;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public String type;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata */
    public List viewItems;

    /* JADX INFO: renamed from: jAM6dcNA, reason: from kotlin metadata */
    public String className;

    /* JADX INFO: renamed from: mTWLV, reason: from kotlin metadata */
    public Integer tagRequired;

    /* JADX INFO: renamed from: n84TFkA9, reason: from kotlin metadata */
    public String title;

    /* JADX INFO: renamed from: oZ7qYn, reason: from kotlin metadata */
    public MetaLayoutData metaLayout;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata */
    public HeaderData header;

    /* JADX INFO: renamed from: oyaOvpOs, reason: from kotlin metadata */
    public String layoutType;

    /* JADX INFO: renamed from: q1ORKN, reason: from kotlin metadata */
    public String storefrontUiType;

    /* JADX INFO: renamed from: qLLw0g, reason: from kotlin metadata */
    public String displayType;

    /* JADX INFO: renamed from: rJCQt16, reason: from kotlin metadata */
    public String viewTag;

    /* JADX INFO: renamed from: rjljd6i, reason: from kotlin metadata */
    public JsonObject propertiesMap;

    /* JADX INFO: renamed from: rtsRj, reason: from kotlin metadata */
    public Integer containerSize;

    /* JADX INFO: renamed from: sMxPLer, reason: from kotlin metadata */
    public SfUiState uiState;

    /* JADX INFO: renamed from: uTIfLNK0, reason: from kotlin metadata */
    public JsonObject experiment;

    /* JADX INFO: renamed from: uYRSwDm, reason: from kotlin metadata */
    public JsonObject tooltipMap;

    /* JADX INFO: renamed from: yxejkub, reason: from kotlin metadata */
    public JsonElement tips;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata */
    public List subViews;

    /* JADX INFO: renamed from: zPJpxWz, reason: from kotlin metadata */
    public JsonElement externalConfig;

    /* JADX INFO: renamed from: En.JmXmcSi$AAnYcst, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public Companion() {
        }

        public final p739yb.AAnYcst serializer() {
            return MY3jR.eszJ2B0a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR implements GMtmhHQ {
        private static final Ab.XbU7b descriptor;
        public static final MY3jR eszJ2B0a;

        static {
            MY3jR mY3jR = new MY3jR();
            eszJ2B0a = mY3jR;
            KpPYc30 kpPYc30 = new KpPYc30("net.one97.paytm.storefront.multiplatform.model.ViewData", mY3jR, 23);
            kpPYc30.uYRSwDm("type", true);
            kpPYc30.uYRSwDm("id", true);
            kpPYc30.uYRSwDm("items", true);
            kpPYc30.uYRSwDm(SFAsyncDataSourceManager.DESTINATION_VIEWS, true);
            kpPYc30.uYRSwDm("viewItems", true);
            kpPYc30.uYRSwDm(SFAsyncDataSourceManager.DESTINATION_HEADER, true);
            kpPYc30.uYRSwDm("footer", true);
            kpPYc30.uYRSwDm("meta_layout", true);
            kpPYc30.uYRSwDm("properties", true);
            kpPYc30.uYRSwDm("config", true);
            kpPYc30.uYRSwDm("display_type", true);
            kpPYc30.uYRSwDm("storefront_ui_type", true);
            kpPYc30.uYRSwDm("experiment", true);
            kpPYc30.uYRSwDm("tooltip_map", true);
            kpPYc30.uYRSwDm("tips", true);
            kpPYc30.uYRSwDm("tag_required", true);
            kpPYc30.uYRSwDm("view_tag", true);
            kpPYc30.uYRSwDm(Item.KEY_CLASS, true);
            kpPYc30.uYRSwDm("container_size", true);
            kpPYc30.uYRSwDm("layout", true);
            kpPYc30.uYRSwDm("title", true);
            kpPYc30.uYRSwDm("subtitle", true);
            kpPYc30.uYRSwDm("_sf_ui_state", true);
            descriptor = kpPYc30;
        }

        @Override // p739yb.MY3jR
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final JmXmcSi deserialize(Bb.N1vNRFSd decoder) {
            int i10;
            String str;
            SfUiState sfUiState;
            String str2;
            String str3;
            String str4;
            Integer num;
            String str5;
            String str6;
            JsonObject jsonObject;
            JsonElement jsonElement;
            Integer num2;
            JsonObject jsonObject2;
            String str7;
            String str8;
            Long l10;
            List list;
            List list2;
            List list3;
            HeaderData w7Cnq5;
            JsonElement jsonElement2;
            MetaLayoutData jqavh;
            JsonObject jsonObject3;
            JsonElement jsonElement3;
            int i11;
            String str9;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            Ab.XbU7b xbU7b = descriptor;
            Bb.RFQ3AA8 rfq3aa8ELbhX59K = decoder.eLbhX59K(xbU7b);
            p739yb.AAnYcst[] aAnYcstArr = JmXmcSi.mK94T;
            JsonObject jsonObject4 = null;
            if (rfq3aa8ELbhX59K.rjljd6i()) {
                HUwff hUwff = HUwff.eszJ2B0a;
                String str10 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 0, hUwff, null);
                Long l11 = (Long) rfq3aa8ELbhX59K.fk0tr(xbU7b, 1, N1vNRFSd.eszJ2B0a, null);
                List list4 = (List) rfq3aa8ELbhX59K.oyaOvpOs(xbU7b, 2, aAnYcstArr[2], null);
                List list5 = (List) rfq3aa8ELbhX59K.oyaOvpOs(xbU7b, 3, new Cb.N1vNRFSd(eszJ2B0a), null);
                List list6 = (List) rfq3aa8ELbhX59K.oyaOvpOs(xbU7b, 4, aAnYcstArr[4], null);
                HeaderData w7Cnq6 = (HeaderData) rfq3aa8ELbhX59K.fk0tr(xbU7b, 5, HeaderData.MY3jR.eszJ2B0a, null);
                Db.Gyx10a gyx10a = Db.Gyx10a.eszJ2B0a;
                JsonElement jsonElement4 = (JsonElement) rfq3aa8ELbhX59K.fk0tr(xbU7b, 6, gyx10a, null);
                MetaLayoutData jqavh2 = (MetaLayoutData) rfq3aa8ELbhX59K.fk0tr(xbU7b, 7, MetaLayoutData.MY3jR.eszJ2B0a, null);
                ItX6BnZf itX6BnZf = ItX6BnZf.eszJ2B0a;
                JsonObject jsonObject5 = (JsonObject) rfq3aa8ELbhX59K.fk0tr(xbU7b, 8, itX6BnZf, null);
                JsonElement jsonElement5 = (JsonElement) rfq3aa8ELbhX59K.fk0tr(xbU7b, 9, gyx10a, null);
                String str11 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 10, hUwff, null);
                String str12 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 11, hUwff, null);
                JsonObject jsonObject6 = (JsonObject) rfq3aa8ELbhX59K.fk0tr(xbU7b, 12, itX6BnZf, null);
                JsonObject jsonObject7 = (JsonObject) rfq3aa8ELbhX59K.fk0tr(xbU7b, 13, itX6BnZf, null);
                JsonElement jsonElement6 = (JsonElement) rfq3aa8ELbhX59K.fk0tr(xbU7b, 14, gyx10a, null);
                LNd998w lNd998w = LNd998w.eszJ2B0a;
                Integer num3 = (Integer) rfq3aa8ELbhX59K.fk0tr(xbU7b, 15, lNd998w, null);
                String str13 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 16, hUwff, null);
                String str14 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 17, hUwff, null);
                Integer num4 = (Integer) rfq3aa8ELbhX59K.fk0tr(xbU7b, 18, lNd998w, null);
                String str15 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 19, hUwff, null);
                String str16 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 20, hUwff, null);
                String str17 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 21, hUwff, null);
                i10 = 8388607;
                str4 = str16;
                sfUiState = (SfUiState) rfq3aa8ELbhX59K.oyaOvpOs(xbU7b, 22, SfUiState.MY3jR.eszJ2B0a, null);
                jsonElement2 = jsonElement4;
                w7Cnq5 = w7Cnq6;
                list2 = list5;
                jsonObject3 = jsonObject5;
                jsonElement = jsonElement6;
                list = list4;
                l10 = l11;
                str = str10;
                jqavh = jqavh2;
                str3 = str15;
                jsonElement3 = jsonElement5;
                num = num4;
                str2 = str17;
                str5 = str14;
                str6 = str13;
                num2 = num3;
                jsonObject = jsonObject7;
                jsonObject2 = jsonObject6;
                str7 = str12;
                str8 = str11;
                list3 = list6;
            } else {
                int i12 = 4;
                int i13 = 2;
                boolean z10 = true;
                i10 = 0;
                JsonObject jsonObject8 = null;
                SfUiState sfUiState2 = null;
                String str18 = null;
                String str19 = null;
                String str20 = null;
                String str21 = null;
                Integer num5 = null;
                String str22 = null;
                String str23 = null;
                JsonElement jsonElement7 = null;
                Integer num6 = null;
                String str24 = null;
                String str25 = null;
                Long l12 = null;
                List list7 = null;
                List list8 = null;
                List list9 = null;
                HeaderData w7Cnq7 = null;
                JsonElement jsonElement8 = null;
                MetaLayoutData jqavh3 = null;
                JsonObject jsonObject9 = null;
                JsonElement jsonElement9 = null;
                while (z10) {
                    String str26 = str24;
                    int iC1pvtY = rfq3aa8ELbhX59K.c1pvtY(xbU7b);
                    switch (iC1pvtY) {
                        case -1:
                            z10 = false;
                            jsonObject8 = jsonObject8;
                            str24 = str26;
                            i13 = 2;
                            i12 = 4;
                            break;
                        case 0:
                            str25 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 0, HUwff.eszJ2B0a, str25);
                            i10 |= 1;
                            jsonObject8 = jsonObject8;
                            str20 = str20;
                            str24 = str26;
                            l12 = l12;
                            i13 = 2;
                            i12 = 4;
                            break;
                        case 1:
                            l12 = (Long) rfq3aa8ELbhX59K.fk0tr(xbU7b, 1, N1vNRFSd.eszJ2B0a, l12);
                            i10 |= 2;
                            jsonObject8 = jsonObject8;
                            str20 = str20;
                            str24 = str26;
                            list7 = list7;
                            i13 = 2;
                            i12 = 4;
                            break;
                        case 2:
                            str9 = str26;
                            int i14 = i13;
                            list7 = (List) rfq3aa8ELbhX59K.oyaOvpOs(xbU7b, i14, aAnYcstArr[i13], list7);
                            i10 |= 4;
                            jsonObject8 = jsonObject8;
                            str20 = str20;
                            list8 = list8;
                            i12 = 4;
                            i13 = i14;
                            str24 = str9;
                            break;
                        case 3:
                            list8 = (List) rfq3aa8ELbhX59K.oyaOvpOs(xbU7b, 3, new Cb.N1vNRFSd(eszJ2B0a), list8);
                            i10 |= 8;
                            jsonObject8 = jsonObject8;
                            str20 = str20;
                            str24 = str26;
                            list9 = list9;
                            i12 = 4;
                            break;
                        case 4:
                            str9 = str26;
                            int i15 = i12;
                            list9 = (List) rfq3aa8ELbhX59K.oyaOvpOs(xbU7b, i15, aAnYcstArr[i12], list9);
                            i10 |= 16;
                            jsonObject8 = jsonObject8;
                            str20 = str20;
                            w7Cnq7 = w7Cnq7;
                            i12 = i15;
                            str24 = str9;
                            break;
                        case 5:
                            w7Cnq7 = (HeaderData) rfq3aa8ELbhX59K.fk0tr(xbU7b, 5, HeaderData.MY3jR.eszJ2B0a, w7Cnq7);
                            i10 |= 32;
                            jsonObject8 = jsonObject8;
                            str20 = str20;
                            str24 = str26;
                            jsonElement8 = jsonElement8;
                            break;
                        case 6:
                            jsonElement8 = (JsonElement) rfq3aa8ELbhX59K.fk0tr(xbU7b, 6, Db.Gyx10a.eszJ2B0a, jsonElement8);
                            i10 |= 64;
                            jsonObject8 = jsonObject8;
                            str20 = str20;
                            str24 = str26;
                            jqavh3 = jqavh3;
                            break;
                        case 7:
                            jqavh3 = (MetaLayoutData) rfq3aa8ELbhX59K.fk0tr(xbU7b, 7, MetaLayoutData.MY3jR.eszJ2B0a, jqavh3);
                            i10 |= 128;
                            jsonObject8 = jsonObject8;
                            str20 = str20;
                            str24 = str26;
                            jsonObject9 = jsonObject9;
                            break;
                        case 8:
                            jsonObject9 = (JsonObject) rfq3aa8ELbhX59K.fk0tr(xbU7b, 8, ItX6BnZf.eszJ2B0a, jsonObject9);
                            i10 |= 256;
                            jsonObject8 = jsonObject8;
                            str20 = str20;
                            str24 = str26;
                            jsonElement9 = jsonElement9;
                            break;
                        case 9:
                            str9 = str26;
                            jsonElement9 = (JsonElement) rfq3aa8ELbhX59K.fk0tr(xbU7b, 9, Db.Gyx10a.eszJ2B0a, jsonElement9);
                            i10 |= ConstantsKt.MINIMUM_BLOCK_SIZE;
                            jsonObject8 = jsonObject8;
                            str20 = str20;
                            str24 = str9;
                            break;
                        case 10:
                            JsonObject jsonObject10 = jsonObject8;
                            String str27 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 10, HUwff.eszJ2B0a, str26);
                            i10 |= RedirectTrail.MAX_SERIALIZED_LEN;
                            str24 = str27;
                            jsonObject8 = jsonObject10;
                            str20 = str20;
                            break;
                        case 11:
                            str20 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 11, HUwff.eszJ2B0a, str20);
                            i10 |= EmiUtil.EMI_PLAN_REQUEST_CODE;
                            jsonObject8 = jsonObject8;
                            str24 = str26;
                            break;
                        case 12:
                            str20 = str20;
                            jsonObject8 = (JsonObject) rfq3aa8ELbhX59K.fk0tr(xbU7b, 12, ItX6BnZf.eszJ2B0a, jsonObject8);
                            i10 |= 4096;
                            str24 = str26;
                            str20 = str20;
                            break;
                        case 13:
                            str20 = str20;
                            jsonObject4 = (JsonObject) rfq3aa8ELbhX59K.fk0tr(xbU7b, 13, ItX6BnZf.eszJ2B0a, jsonObject4);
                            i10 |= 8192;
                            str24 = str26;
                            str20 = str20;
                            break;
                        case 14:
                            str20 = str20;
                            jsonElement7 = (JsonElement) rfq3aa8ELbhX59K.fk0tr(xbU7b, 14, Db.Gyx10a.eszJ2B0a, jsonElement7);
                            i10 |= p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                            str24 = str26;
                            str20 = str20;
                            break;
                        case 15:
                            num6 = (Integer) rfq3aa8ELbhX59K.fk0tr(xbU7b, 15, LNd998w.eszJ2B0a, num6);
                            i11 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE;
                            i10 |= i11;
                            str24 = str26;
                            str20 = str20;
                            break;
                        case 16:
                            str23 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 16, HUwff.eszJ2B0a, str23);
                            i11 = 65536;
                            i10 |= i11;
                            str24 = str26;
                            str20 = str20;
                            break;
                        case 17:
                            str22 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 17, HUwff.eszJ2B0a, str22);
                            i11 = 131072;
                            i10 |= i11;
                            str24 = str26;
                            str20 = str20;
                            break;
                        case 18:
                            num5 = (Integer) rfq3aa8ELbhX59K.fk0tr(xbU7b, 18, LNd998w.eszJ2B0a, num5);
                            i11 = 262144;
                            i10 |= i11;
                            str24 = str26;
                            str20 = str20;
                            break;
                        case 19:
                            str19 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 19, HUwff.eszJ2B0a, str19);
                            i11 = 524288;
                            i10 |= i11;
                            str24 = str26;
                            str20 = str20;
                            break;
                        case 20:
                            str21 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 20, HUwff.eszJ2B0a, str21);
                            i11 = 1048576;
                            i10 |= i11;
                            str24 = str26;
                            str20 = str20;
                            break;
                        case 21:
                            str18 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 21, HUwff.eszJ2B0a, str18);
                            i11 = 2097152;
                            i10 |= i11;
                            str24 = str26;
                            str20 = str20;
                            break;
                        case 22:
                            sfUiState2 = (SfUiState) rfq3aa8ELbhX59K.oyaOvpOs(xbU7b, 22, SfUiState.MY3jR.eszJ2B0a, sfUiState2);
                            i11 = 4194304;
                            i10 |= i11;
                            str24 = str26;
                            str20 = str20;
                            break;
                        default:
                            throw new p739yb.AXWzg4r(iC1pvtY);
                    }
                }
                str = str25;
                sfUiState = sfUiState2;
                str2 = str18;
                str3 = str19;
                str4 = str21;
                num = num5;
                str5 = str22;
                str6 = str23;
                jsonObject = jsonObject4;
                jsonElement = jsonElement7;
                num2 = num6;
                jsonObject2 = jsonObject8;
                str7 = str20;
                str8 = str24;
                l10 = l12;
                list = list7;
                list2 = list8;
                list3 = list9;
                w7Cnq5 = w7Cnq7;
                jsonElement2 = jsonElement8;
                jqavh = jqavh3;
                jsonObject3 = jsonObject9;
                jsonElement3 = jsonElement9;
            }
            int i16 = i10;
            rfq3aa8ELbhX59K.aXYSYCVY(xbU7b);
            return new JmXmcSi(i16, str, l10, list, list2, list3, w7Cnq5, jsonElement2, jqavh, jsonObject3, jsonElement3, str8, str7, jsonObject2, jsonObject, jsonElement, num2, str6, str5, num, str3, str4, str2, sfUiState, null);
        }

        @Override // Cb.GMtmhHQ
        public final p739yb.AAnYcst[] childSerializers() {
            p739yb.AAnYcst[] aAnYcstArr = JmXmcSi.mK94T;
            HUwff hUwff = HUwff.eszJ2B0a;
            p739yb.AAnYcst aAnYcstMTWLV = p768zb.MY3jR.mTWLV(hUwff);
            p739yb.AAnYcst aAnYcstMTWLV2 = p768zb.MY3jR.mTWLV(N1vNRFSd.eszJ2B0a);
            p739yb.AAnYcst aAnYcst = aAnYcstArr[2];
            Cb.N1vNRFSd n1vNRFSd = new Cb.N1vNRFSd(eszJ2B0a);
            p739yb.AAnYcst aAnYcst2 = aAnYcstArr[4];
            p739yb.AAnYcst aAnYcstMTWLV3 = p768zb.MY3jR.mTWLV(HeaderData.MY3jR.eszJ2B0a);
            Db.Gyx10a gyx10a = Db.Gyx10a.eszJ2B0a;
            p739yb.AAnYcst aAnYcstMTWLV4 = p768zb.MY3jR.mTWLV(gyx10a);
            p739yb.AAnYcst aAnYcstMTWLV5 = p768zb.MY3jR.mTWLV(MetaLayoutData.MY3jR.eszJ2B0a);
            ItX6BnZf itX6BnZf = ItX6BnZf.eszJ2B0a;
            p739yb.AAnYcst aAnYcstMTWLV6 = p768zb.MY3jR.mTWLV(itX6BnZf);
            p739yb.AAnYcst aAnYcstMTWLV7 = p768zb.MY3jR.mTWLV(gyx10a);
            p739yb.AAnYcst aAnYcstMTWLV8 = p768zb.MY3jR.mTWLV(hUwff);
            p739yb.AAnYcst aAnYcstMTWLV9 = p768zb.MY3jR.mTWLV(hUwff);
            p739yb.AAnYcst aAnYcstMTWLV10 = p768zb.MY3jR.mTWLV(itX6BnZf);
            p739yb.AAnYcst aAnYcstMTWLV11 = p768zb.MY3jR.mTWLV(itX6BnZf);
            p739yb.AAnYcst aAnYcstMTWLV12 = p768zb.MY3jR.mTWLV(gyx10a);
            LNd998w lNd998w = LNd998w.eszJ2B0a;
            return new p739yb.AAnYcst[]{aAnYcstMTWLV, aAnYcstMTWLV2, aAnYcst, n1vNRFSd, aAnYcst2, aAnYcstMTWLV3, aAnYcstMTWLV4, aAnYcstMTWLV5, aAnYcstMTWLV6, aAnYcstMTWLV7, aAnYcstMTWLV8, aAnYcstMTWLV9, aAnYcstMTWLV10, aAnYcstMTWLV11, aAnYcstMTWLV12, p768zb.MY3jR.mTWLV(lNd998w), p768zb.MY3jR.mTWLV(hUwff), p768zb.MY3jR.mTWLV(hUwff), p768zb.MY3jR.mTWLV(lNd998w), p768zb.MY3jR.mTWLV(hUwff), p768zb.MY3jR.mTWLV(hUwff), p768zb.MY3jR.mTWLV(hUwff), SfUiState.MY3jR.eszJ2B0a};
        }

        @Override // p739yb.VI3TfJlk
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public final void serialize(Bb.XbU7b encoder, JmXmcSi value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            Ab.XbU7b xbU7b = descriptor;
            Bb.LNd998w lNd998wELbhX59K = encoder.eLbhX59K(xbU7b);
            JmXmcSi.nyeBEo(value, lNd998wELbhX59K, xbU7b);
            lNd998wELbhX59K.aXYSYCVY(xbU7b);
        }

        @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
        public final Ab.XbU7b getDescriptor() {
            return descriptor;
        }
    }

    static {
        ItemData.MY3jR mY3jR = ItemData.MY3jR.eszJ2B0a;
        mK94T = new p739yb.AAnYcst[]{null, null, new Cb.N1vNRFSd(mY3jR), null, new Cb.N1vNRFSd(mY3jR), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null};
    }

    public /* synthetic */ JmXmcSi(int i10, String str, Long l10, List list, List list2, List list3, HeaderData w7Cnq5, JsonElement jsonElement, MetaLayoutData jqavh, JsonObject jsonObject, JsonElement jsonElement2, String str2, String str3, JsonObject jsonObject2, JsonObject jsonObject3, JsonElement jsonElement3, Integer num, String str4, String str5, Integer num2, String str6, String str7, String str8, SfUiState sfUiState, FjjWA4N fjjWA4N) {
        if ((i10 & 1) == 0) {
            this.type = null;
        } else {
            this.type = str;
        }
        if ((i10 & 2) == 0) {
            this.id = null;
        } else {
            this.id = l10;
        }
        if ((i10 & 4) == 0) {
            this.items = new ArrayList();
        } else {
            this.items = list;
        }
        if ((i10 & 8) == 0) {
            this.subViews = new ArrayList();
        } else {
            this.subViews = list2;
        }
        if ((i10 & 16) == 0) {
            this.viewItems = new ArrayList();
        } else {
            this.viewItems = list3;
        }
        if ((i10 & 32) == 0) {
            this.header = null;
        } else {
            this.header = w7Cnq5;
        }
        if ((i10 & 64) == 0) {
            this.footer = null;
        } else {
            this.footer = jsonElement;
        }
        if ((i10 & 128) == 0) {
            this.metaLayout = null;
        } else {
            this.metaLayout = jqavh;
        }
        if ((i10 & 256) == 0) {
            this.propertiesMap = null;
        } else {
            this.propertiesMap = jsonObject;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 0) {
            this.externalConfig = null;
        } else {
            this.externalConfig = jsonElement2;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) == 0) {
            this.displayType = null;
        } else {
            this.displayType = str2;
        }
        if ((i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) == 0) {
            this.storefrontUiType = null;
        } else {
            this.storefrontUiType = str3;
        }
        if ((i10 & 4096) == 0) {
            this.experiment = null;
        } else {
            this.experiment = jsonObject2;
        }
        if ((i10 & 8192) == 0) {
            this.tooltipMap = null;
        } else {
            this.tooltipMap = jsonObject3;
        }
        if ((i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) == 0) {
            this.tips = null;
        } else {
            this.tips = jsonElement3;
        }
        if ((32768 & i10) == 0) {
            this.tagRequired = null;
        } else {
            this.tagRequired = num;
        }
        if ((65536 & i10) == 0) {
            this.viewTag = null;
        } else {
            this.viewTag = str4;
        }
        if ((131072 & i10) == 0) {
            this.className = null;
        } else {
            this.className = str5;
        }
        if ((262144 & i10) == 0) {
            this.containerSize = null;
        } else {
            this.containerSize = num2;
        }
        if ((524288 & i10) == 0) {
            this.layoutType = null;
        } else {
            this.layoutType = str6;
        }
        if ((1048576 & i10) == 0) {
            this.title = null;
        } else {
            this.title = str7;
        }
        if ((2097152 & i10) == 0) {
            this.subtitle = null;
        } else {
            this.subtitle = str8;
        }
        this.uiState = (i10 & 4194304) == 0 ? new SfUiState((Map) null, 1, (DefaultConstructorMarker) null) : sfUiState;
        this.platformContext = null;
        this.extras = new LinkedHashMap();
    }

    public static final /* synthetic */ void nyeBEo(JmXmcSi self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
        p739yb.AAnYcst[] aAnYcstArr = mK94T;
        if (output.rtsRj(serialDesc, 0) || self.type != null) {
            output.uTIfLNK0(serialDesc, 0, HUwff.eszJ2B0a, self.type);
        }
        if (output.rtsRj(serialDesc, 1) || self.id != null) {
            output.uTIfLNK0(serialDesc, 1, N1vNRFSd.eszJ2B0a, self.id);
        }
        if (output.rtsRj(serialDesc, 2) || !Intrinsics.areEqual(self.items, new ArrayList())) {
            output.wtGiK9b(serialDesc, 2, aAnYcstArr[2], self.items);
        }
        if (output.rtsRj(serialDesc, 3) || !Intrinsics.areEqual(self.subViews, new ArrayList())) {
            output.wtGiK9b(serialDesc, 3, new Cb.N1vNRFSd(MY3jR.eszJ2B0a), self.subViews);
        }
        if (output.rtsRj(serialDesc, 4) || !Intrinsics.areEqual(self.viewItems, new ArrayList())) {
            output.wtGiK9b(serialDesc, 4, aAnYcstArr[4], self.viewItems);
        }
        if (output.rtsRj(serialDesc, 5) || self.header != null) {
            output.uTIfLNK0(serialDesc, 5, HeaderData.MY3jR.eszJ2B0a, self.header);
        }
        if (output.rtsRj(serialDesc, 6) || self.footer != null) {
            output.uTIfLNK0(serialDesc, 6, Db.Gyx10a.eszJ2B0a, self.footer);
        }
        if (output.rtsRj(serialDesc, 7) || self.metaLayout != null) {
            output.uTIfLNK0(serialDesc, 7, MetaLayoutData.MY3jR.eszJ2B0a, self.metaLayout);
        }
        if (output.rtsRj(serialDesc, 8) || self.propertiesMap != null) {
            output.uTIfLNK0(serialDesc, 8, ItX6BnZf.eszJ2B0a, self.propertiesMap);
        }
        if (output.rtsRj(serialDesc, 9) || self.externalConfig != null) {
            output.uTIfLNK0(serialDesc, 9, Db.Gyx10a.eszJ2B0a, self.externalConfig);
        }
        if (output.rtsRj(serialDesc, 10) || self.displayType != null) {
            output.uTIfLNK0(serialDesc, 10, HUwff.eszJ2B0a, self.displayType);
        }
        if (output.rtsRj(serialDesc, 11) || self.storefrontUiType != null) {
            output.uTIfLNK0(serialDesc, 11, HUwff.eszJ2B0a, self.storefrontUiType);
        }
        if (output.rtsRj(serialDesc, 12) || self.experiment != null) {
            output.uTIfLNK0(serialDesc, 12, ItX6BnZf.eszJ2B0a, self.experiment);
        }
        if (output.rtsRj(serialDesc, 13) || self.tooltipMap != null) {
            output.uTIfLNK0(serialDesc, 13, ItX6BnZf.eszJ2B0a, self.tooltipMap);
        }
        if (output.rtsRj(serialDesc, 14) || self.tips != null) {
            output.uTIfLNK0(serialDesc, 14, Db.Gyx10a.eszJ2B0a, self.tips);
        }
        if (output.rtsRj(serialDesc, 15) || self.tagRequired != null) {
            output.uTIfLNK0(serialDesc, 15, LNd998w.eszJ2B0a, self.tagRequired);
        }
        if (output.rtsRj(serialDesc, 16) || self.viewTag != null) {
            output.uTIfLNK0(serialDesc, 16, HUwff.eszJ2B0a, self.viewTag);
        }
        if (output.rtsRj(serialDesc, 17) || self.className != null) {
            output.uTIfLNK0(serialDesc, 17, HUwff.eszJ2B0a, self.className);
        }
        if (output.rtsRj(serialDesc, 18) || self.containerSize != null) {
            output.uTIfLNK0(serialDesc, 18, LNd998w.eszJ2B0a, self.containerSize);
        }
        if (output.rtsRj(serialDesc, 19) || self.layoutType != null) {
            output.uTIfLNK0(serialDesc, 19, HUwff.eszJ2B0a, self.layoutType);
        }
        if (output.rtsRj(serialDesc, 20) || self.title != null) {
            output.uTIfLNK0(serialDesc, 20, HUwff.eszJ2B0a, self.title);
        }
        if (output.rtsRj(serialDesc, 21) || self.subtitle != null) {
            output.uTIfLNK0(serialDesc, 21, HUwff.eszJ2B0a, self.subtitle);
        }
        if (!output.rtsRj(serialDesc, 22) && Intrinsics.areEqual(self.uiState, new SfUiState((Map) null, 1, (DefaultConstructorMarker) null))) {
            return;
        }
        output.wtGiK9b(serialDesc, 22, SfUiState.MY3jR.eszJ2B0a, self.uiState);
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getDisplayType() {
        return this.displayType;
    }

    public final void bsO5Vo(VI3TfJlk vI3TfJlk) {
        this.platformContext = vI3TfJlk;
    }

    public final void c1pvtY(List list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.subViews = list;
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final List getItems() {
        return this.items;
    }

    public final void eImdmIyv(String str) {
        this.subtitle = str;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final JsonElement getExternalConfig() {
        return this.externalConfig;
    }

    public final void eTQUrp(String str) {
        this.type = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JmXmcSi)) {
            return false;
        }
        JmXmcSi jmXmcSi = (JmXmcSi) other;
        return Intrinsics.areEqual(this.type, jmXmcSi.type) && Intrinsics.areEqual(this.id, jmXmcSi.id) && Intrinsics.areEqual(this.items, jmXmcSi.items) && Intrinsics.areEqual(this.subViews, jmXmcSi.subViews) && Intrinsics.areEqual(this.viewItems, jmXmcSi.viewItems) && Intrinsics.areEqual(this.header, jmXmcSi.header) && Intrinsics.areEqual(this.footer, jmXmcSi.footer) && Intrinsics.areEqual(this.metaLayout, jmXmcSi.metaLayout) && Intrinsics.areEqual(this.propertiesMap, jmXmcSi.propertiesMap) && Intrinsics.areEqual(this.externalConfig, jmXmcSi.externalConfig) && Intrinsics.areEqual(this.displayType, jmXmcSi.displayType) && Intrinsics.areEqual(this.storefrontUiType, jmXmcSi.storefrontUiType) && Intrinsics.areEqual(this.experiment, jmXmcSi.experiment) && Intrinsics.areEqual(this.tooltipMap, jmXmcSi.tooltipMap) && Intrinsics.areEqual(this.tips, jmXmcSi.tips) && Intrinsics.areEqual(this.tagRequired, jmXmcSi.tagRequired) && Intrinsics.areEqual(this.viewTag, jmXmcSi.viewTag) && Intrinsics.areEqual(this.className, jmXmcSi.className) && Intrinsics.areEqual(this.containerSize, jmXmcSi.containerSize) && Intrinsics.areEqual(this.layoutType, jmXmcSi.layoutType) && Intrinsics.areEqual(this.title, jmXmcSi.title) && Intrinsics.areEqual(this.subtitle, jmXmcSi.subtitle) && Intrinsics.areEqual(this.uiState, jmXmcSi.uiState);
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l10 = this.id;
        int iHashCode2 = (((((((iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31) + this.items.hashCode()) * 31) + this.subViews.hashCode()) * 31) + this.viewItems.hashCode()) * 31;
        HeaderData w7Cnq5 = this.header;
        int iHashCode3 = (iHashCode2 + (w7Cnq5 == null ? 0 : w7Cnq5.hashCode())) * 31;
        JsonElement jsonElement = this.footer;
        int iHashCode4 = (iHashCode3 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
        MetaLayoutData jqavh = this.metaLayout;
        int iHashCode5 = (iHashCode4 + (jqavh == null ? 0 : jqavh.hashCode())) * 31;
        JsonObject jsonObject = this.propertiesMap;
        int iHashCode6 = (iHashCode5 + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
        JsonElement jsonElement2 = this.externalConfig;
        int iHashCode7 = (iHashCode6 + (jsonElement2 == null ? 0 : jsonElement2.hashCode())) * 31;
        String str2 = this.displayType;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.storefrontUiType;
        int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        JsonObject jsonObject2 = this.experiment;
        int iHashCode10 = (iHashCode9 + (jsonObject2 == null ? 0 : jsonObject2.hashCode())) * 31;
        JsonObject jsonObject3 = this.tooltipMap;
        int iHashCode11 = (iHashCode10 + (jsonObject3 == null ? 0 : jsonObject3.hashCode())) * 31;
        JsonElement jsonElement3 = this.tips;
        int iHashCode12 = (iHashCode11 + (jsonElement3 == null ? 0 : jsonElement3.hashCode())) * 31;
        Integer num = this.tagRequired;
        int iHashCode13 = (iHashCode12 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.viewTag;
        int iHashCode14 = (iHashCode13 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.className;
        int iHashCode15 = (iHashCode14 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num2 = this.containerSize;
        int iHashCode16 = (iHashCode15 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str6 = this.layoutType;
        int iHashCode17 = (iHashCode16 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.title;
        int iHashCode18 = (iHashCode17 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.subtitle;
        return ((iHashCode18 + (str8 != null ? str8.hashCode() : 0)) * 31) + this.uiState.hashCode();
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final HeaderData getHeader() {
        return this.header;
    }

    public final void jAM6dcNA(String str) {
        this.displayType = str;
    }

    public final void mK94T(String str) {
        this.title = str;
    }

    /* JADX INFO: renamed from: mTWLV, reason: from getter */
    public final SfUiState getUiState() {
        return this.uiState;
    }

    public final void n84TFkA9(MetaLayoutData jqavh) {
        this.metaLayout = jqavh;
    }

    /* JADX INFO: renamed from: oZ7qYn, reason: from getter */
    public final MetaLayoutData getMetaLayout() {
        return this.metaLayout;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final Long getId() {
        return this.id;
    }

    public final void oyaOvpOs(List list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.items = list;
    }

    /* JADX INFO: renamed from: q1ORKN, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: qLLw0g, reason: from getter */
    public final List getSubViews() {
        return this.subViews;
    }

    /* JADX INFO: renamed from: rJCQt16, reason: from getter */
    public final List getViewItems() {
        return this.viewItems;
    }

    /* JADX INFO: renamed from: rjljd6i, reason: from getter */
    public final JsonObject getPropertiesMap() {
        return this.propertiesMap;
    }

    public final void rtsRj(Map map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.extras = map;
    }

    public final void sMxPLer(String str) {
        this.storefrontUiType = str;
    }

    /* JADX INFO: renamed from: uTIfLNK0, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: uYRSwDm, reason: from getter */
    public final JsonObject getTooltipMap() {
        return this.tooltipMap;
    }

    /* JADX INFO: renamed from: yxejkub, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final Map getExtras() {
        return this.extras;
    }

    /* JADX INFO: renamed from: zPJpxWz, reason: from getter */
    public final String getStorefrontUiType() {
        return this.storefrontUiType;
    }

    public String toString() {
        return "ViewData(type=" + this.type + ", id=" + this.id + ", items=" + this.items + ", subViews=" + this.subViews + ", viewItems=" + this.viewItems + ", header=" + this.header + ", footer=" + this.footer + ", metaLayout=" + this.metaLayout + ", propertiesMap=" + this.propertiesMap + ", externalConfig=" + this.externalConfig + ", displayType=" + this.displayType + ", storefrontUiType=" + this.storefrontUiType + ", experiment=" + this.experiment + ", tooltipMap=" + this.tooltipMap + ", tips=" + this.tips + ", tagRequired=" + this.tagRequired + ", viewTag=" + this.viewTag + ", className=" + this.className + jGfEYZZVjlBl.swqV + this.containerSize + ", layoutType=" + this.layoutType + ", title=" + this.title + ", subtitle=" + this.subtitle + ", uiState=" + this.uiState + ")";
    }
}
