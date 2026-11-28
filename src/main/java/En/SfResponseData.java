package En;

import Cb.FjjWA4N;
import Cb.HUwff;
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
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: renamed from: En.Gyx10a, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@p739yb.SFMiYa
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\bJ\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\b\n\b\u0087\b\u0018\u0000 \u0086\u00012\u00020\u0001:\u0004\u0087\u0001\u0088\u0001B·\u0001\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010%\u001a\u00020$2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010-\u001a\u00020,2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b-\u0010.R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b/\u00100\u0012\u0004\b5\u00106\u001a\u0004\b1\u00102\"\u0004\b3\u00104R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b1\u00107\u0012\u0004\b<\u00106\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R*\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b=\u0010>\u0012\u0004\bB\u00106\u001a\u0004\b?\u0010(\"\u0004\b@\u0010AR*\u0010\n\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bC\u0010>\u0012\u0004\bF\u00106\u001a\u0004\bD\u0010(\"\u0004\bE\u0010AR*\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bD\u0010>\u0012\u0004\bI\u00106\u001a\u0004\bG\u0010(\"\u0004\bH\u0010AR*\u0010\f\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bJ\u0010>\u0012\u0004\bM\u00106\u001a\u0004\bK\u0010(\"\u0004\bL\u0010AR*\u0010\r\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b8\u0010>\u0012\u0004\bO\u00106\u001a\u0004\bC\u0010(\"\u0004\bN\u0010AR*\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bP\u0010>\u0012\u0004\bS\u00106\u001a\u0004\bQ\u0010(\"\u0004\bR\u0010AR*\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bQ\u0010>\u0012\u0004\bV\u00106\u001a\u0004\bT\u0010(\"\u0004\bU\u0010AR*\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bK\u0010>\u0012\u0004\bY\u00106\u001a\u0004\bW\u0010(\"\u0004\bX\u0010AR*\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bZ\u0010[\u0012\u0004\b`\u00106\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R*\u0010\u0013\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\ba\u0010[\u0012\u0004\bd\u00106\u001a\u0004\bb\u0010]\"\u0004\bc\u0010_R*\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b%\u0010e\u0012\u0004\bi\u00106\u001a\u0004\bJ\u0010f\"\u0004\bg\u0010hR*\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bj\u0010k\u0012\u0004\bp\u00106\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR.\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bq\u0010r\u0012\u0004\bv\u00106\u001a\u0004\bP\u0010s\"\u0004\bt\u0010uR*\u0010~\u001a\u0004\u0018\u00010w8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bx\u0010y\u0012\u0004\b}\u00106\u001a\u0004\bz\u0010{\"\u0004\ba\u0010|R:\u0010\u0085\u0001\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00160\u007f8\u0006@\u0006X\u0087\u000e¢\u0006\u001d\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u0012\u0005\b\u0084\u0001\u00106\u001a\u0005\b=\u0010\u0082\u0001\"\u0005\bZ\u0010\u0083\u0001¨\u0006\u0089\u0001"}, d2 = {"LEn/Gyx10a;", "", "", "seen0", "LEn/AXWzg4r;", "context", "", SFConstants.PAGE_ID, "", "pageName", "gaKey", "gaCategory", "verticalName", "funnelSource", "storefrontUiType", net.one97.paytm.common.utils.LNd998w.SERVER_TIME, "segmentationSource", "Lkotlinx/serialization/json/JsonObject;", "metaData", "experiment", "LEn/HicDZW;", "layout", "Lkotlinx/serialization/json/JsonElement;", p497q7.SFMiYa.KEY_CONTACT_IMAGEURL, "", "LEn/Lx1jI;", "pages", "LCb/FjjWA4N;", "serializationConstructorMarker", "<init>", "(ILEn/AXWzg4r;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlinx/serialization/json/JsonObject;LEn/HicDZW;Lkotlinx/serialization/json/JsonElement;Ljava/util/List;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "uTIfLNK0", "(LEn/Gyx10a;LBb/LNd998w;LAb/XbU7b;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "LEn/AXWzg4r;", "aXYSYCVY", "()LEn/AXWzg4r;", "setContext", "(LEn/AXWzg4r;)V", "getContext$annotations", "()V", "Ljava/lang/Long;", "dUI84", "()Ljava/lang/Long;", "setPageId", "(Ljava/lang/Long;)V", "getPageId$annotations", "eLbhX59K", "Ljava/lang/String;", "getPageName", "setPageName", "(Ljava/lang/String;)V", "getPageName$annotations", "zDWsfFRp", "ivfTYNl", "setGaKey", "getGaKey$annotations", "getGaCategory", "setGaCategory", "getGaCategory$annotations", "osx7Pl0E", "zPJpxWz", "setVerticalName", "getVerticalName$annotations", "setFunnelSource", "getFunnelSource$annotations", "oZ7qYn", "rjljd6i", "setStorefrontUiType", "getStorefrontUiType$annotations", "getServerTime", "setServerTime", "getServerTime$annotations", "getSegmentationSource", "setSegmentationSource", "getSegmentationSource$annotations", "qLLw0g", "Lkotlinx/serialization/json/JsonObject;", "getMetaData", "()Lkotlinx/serialization/json/JsonObject;", "setMetaData", "(Lkotlinx/serialization/json/JsonObject;)V", "getMetaData$annotations", "q1ORKN", "getExperiment", "setExperiment", "getExperiment$annotations", "LEn/HicDZW;", "()LEn/HicDZW;", "setLayout", "(LEn/HicDZW;)V", "getLayout$annotations", "uYRSwDm", "Lkotlinx/serialization/json/JsonElement;", "getImageUrl", "()Lkotlinx/serialization/json/JsonElement;", "setImageUrl", "(Lkotlinx/serialization/json/JsonElement;)V", "getImageUrl$annotations", "yxejkub", "Ljava/util/List;", "()Ljava/util/List;", "setPages", "(Ljava/util/List;)V", "getPages$annotations", "LEn/VI3TfJlk;", "mTWLV", "LEn/VI3TfJlk;", "getPlatformContext", "()LEn/VI3TfJlk;", "(LEn/VI3TfJlk;)V", "getPlatformContext$annotations", "platformContext", "", "rJCQt16", "Ljava/util/Map;", "()Ljava/util/Map;", "(Ljava/util/Map;)V", "getExtras$annotations", p497q7.SFMiYa.EXTRAS, "Companion", "MY3jR", "AAnYcst", "sf-multiplatform_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SfResponseData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final p739yb.AAnYcst[] jAM6dcNA = {null, null, null, null, null, null, null, null, null, null, null, null, null, null, new Cb.N1vNRFSd(PageData.MY3jR.eszJ2B0a)};

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
    public Long pageId;

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata and from toString */
    public String funnelSource;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata and from toString */
    public String pageName;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
    public UserContext context;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata and from toString */
    public String gaCategory;

    /* JADX INFO: renamed from: mTWLV, reason: from kotlin metadata */
    public VI3TfJlk platformContext;

    /* JADX INFO: renamed from: oZ7qYn, reason: from kotlin metadata and from toString */
    public String storefrontUiType;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata and from toString */
    public String verticalName;

    /* JADX INFO: renamed from: q1ORKN, reason: from kotlin metadata and from toString */
    public JsonObject experiment;

    /* JADX INFO: renamed from: qLLw0g, reason: from kotlin metadata and from toString */
    public JsonObject metaData;

    /* JADX INFO: renamed from: rJCQt16, reason: from kotlin metadata */
    public Map extras;

    /* JADX INFO: renamed from: rjljd6i, reason: from kotlin metadata and from toString */
    public String serverTime;

    /* JADX INFO: renamed from: uTIfLNK0, reason: from kotlin metadata and from toString */
    public LayoutData layout;

    /* JADX INFO: renamed from: uYRSwDm, reason: from kotlin metadata and from toString */
    public JsonElement imageUrl;

    /* JADX INFO: renamed from: yxejkub, reason: from kotlin metadata and from toString */
    public List pages;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata and from toString */
    public String gaKey;

    /* JADX INFO: renamed from: zPJpxWz, reason: from kotlin metadata and from toString */
    public String segmentationSource;

    /* JADX INFO: renamed from: En.Gyx10a$AAnYcst, reason: from kotlin metadata */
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

    public /* synthetic */ SfResponseData(int i10, UserContext userContext, Long l10, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, JsonObject jsonObject, JsonObject jsonObject2, LayoutData layoutData, JsonElement jsonElement, List list, FjjWA4N fjjWA4N) {
        if ((i10 & 1) == 0) {
            this.context = null;
        } else {
            this.context = userContext;
        }
        if ((i10 & 2) == 0) {
            this.pageId = null;
        } else {
            this.pageId = l10;
        }
        if ((i10 & 4) == 0) {
            this.pageName = null;
        } else {
            this.pageName = str;
        }
        if ((i10 & 8) == 0) {
            this.gaKey = null;
        } else {
            this.gaKey = str2;
        }
        if ((i10 & 16) == 0) {
            this.gaCategory = null;
        } else {
            this.gaCategory = str3;
        }
        if ((i10 & 32) == 0) {
            this.verticalName = null;
        } else {
            this.verticalName = str4;
        }
        if ((i10 & 64) == 0) {
            this.funnelSource = null;
        } else {
            this.funnelSource = str5;
        }
        if ((i10 & 128) == 0) {
            this.storefrontUiType = null;
        } else {
            this.storefrontUiType = str6;
        }
        if ((i10 & 256) == 0) {
            this.serverTime = null;
        } else {
            this.serverTime = str7;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 0) {
            this.segmentationSource = null;
        } else {
            this.segmentationSource = str8;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) == 0) {
            this.metaData = null;
        } else {
            this.metaData = jsonObject;
        }
        if ((i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) == 0) {
            this.experiment = null;
        } else {
            this.experiment = jsonObject2;
        }
        if ((i10 & 4096) == 0) {
            this.layout = null;
        } else {
            this.layout = layoutData;
        }
        if ((i10 & 8192) == 0) {
            this.imageUrl = null;
        } else {
            this.imageUrl = jsonElement;
        }
        this.pages = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) == 0 ? new ArrayList() : list;
        this.platformContext = null;
        this.extras = new LinkedHashMap();
    }

    public static final /* synthetic */ void uTIfLNK0(SfResponseData self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
        p739yb.AAnYcst[] aAnYcstArr = jAM6dcNA;
        if (output.rtsRj(serialDesc, 0) || self.context != null) {
            output.uTIfLNK0(serialDesc, 0, UserContext.MY3jR.eszJ2B0a, self.context);
        }
        if (output.rtsRj(serialDesc, 1) || self.pageId != null) {
            output.uTIfLNK0(serialDesc, 1, N1vNRFSd.eszJ2B0a, self.pageId);
        }
        if (output.rtsRj(serialDesc, 2) || self.pageName != null) {
            output.uTIfLNK0(serialDesc, 2, HUwff.eszJ2B0a, self.pageName);
        }
        if (output.rtsRj(serialDesc, 3) || self.gaKey != null) {
            output.uTIfLNK0(serialDesc, 3, HUwff.eszJ2B0a, self.gaKey);
        }
        if (output.rtsRj(serialDesc, 4) || self.gaCategory != null) {
            output.uTIfLNK0(serialDesc, 4, HUwff.eszJ2B0a, self.gaCategory);
        }
        if (output.rtsRj(serialDesc, 5) || self.verticalName != null) {
            output.uTIfLNK0(serialDesc, 5, HUwff.eszJ2B0a, self.verticalName);
        }
        if (output.rtsRj(serialDesc, 6) || self.funnelSource != null) {
            output.uTIfLNK0(serialDesc, 6, HUwff.eszJ2B0a, self.funnelSource);
        }
        if (output.rtsRj(serialDesc, 7) || self.storefrontUiType != null) {
            output.uTIfLNK0(serialDesc, 7, HUwff.eszJ2B0a, self.storefrontUiType);
        }
        if (output.rtsRj(serialDesc, 8) || self.serverTime != null) {
            output.uTIfLNK0(serialDesc, 8, HUwff.eszJ2B0a, self.serverTime);
        }
        if (output.rtsRj(serialDesc, 9) || self.segmentationSource != null) {
            output.uTIfLNK0(serialDesc, 9, HUwff.eszJ2B0a, self.segmentationSource);
        }
        if (output.rtsRj(serialDesc, 10) || self.metaData != null) {
            output.uTIfLNK0(serialDesc, 10, ItX6BnZf.eszJ2B0a, self.metaData);
        }
        if (output.rtsRj(serialDesc, 11) || self.experiment != null) {
            output.uTIfLNK0(serialDesc, 11, ItX6BnZf.eszJ2B0a, self.experiment);
        }
        if (output.rtsRj(serialDesc, 12) || self.layout != null) {
            output.uTIfLNK0(serialDesc, 12, LayoutData.MY3jR.eszJ2B0a, self.layout);
        }
        if (output.rtsRj(serialDesc, 13) || self.imageUrl != null) {
            output.uTIfLNK0(serialDesc, 13, Db.Gyx10a.eszJ2B0a, self.imageUrl);
        }
        if (!output.rtsRj(serialDesc, 14) && Intrinsics.areEqual(self.pages, new ArrayList())) {
            return;
        }
        output.wtGiK9b(serialDesc, 14, aAnYcstArr[14], self.pages);
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final UserContext getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final Long getPageId() {
        return this.pageId;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final Map getExtras() {
        return this.extras;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SfResponseData)) {
            return false;
        }
        SfResponseData sfResponseData = (SfResponseData) other;
        return Intrinsics.areEqual(this.context, sfResponseData.context) && Intrinsics.areEqual(this.pageId, sfResponseData.pageId) && Intrinsics.areEqual(this.pageName, sfResponseData.pageName) && Intrinsics.areEqual(this.gaKey, sfResponseData.gaKey) && Intrinsics.areEqual(this.gaCategory, sfResponseData.gaCategory) && Intrinsics.areEqual(this.verticalName, sfResponseData.verticalName) && Intrinsics.areEqual(this.funnelSource, sfResponseData.funnelSource) && Intrinsics.areEqual(this.storefrontUiType, sfResponseData.storefrontUiType) && Intrinsics.areEqual(this.serverTime, sfResponseData.serverTime) && Intrinsics.areEqual(this.segmentationSource, sfResponseData.segmentationSource) && Intrinsics.areEqual(this.metaData, sfResponseData.metaData) && Intrinsics.areEqual(this.experiment, sfResponseData.experiment) && Intrinsics.areEqual(this.layout, sfResponseData.layout) && Intrinsics.areEqual(this.imageUrl, sfResponseData.imageUrl) && Intrinsics.areEqual(this.pages, sfResponseData.pages);
    }

    public int hashCode() {
        UserContext userContext = this.context;
        int iHashCode = (userContext == null ? 0 : userContext.hashCode()) * 31;
        Long l10 = this.pageId;
        int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str = this.pageName;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.gaKey;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.gaCategory;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.verticalName;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.funnelSource;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.storefrontUiType;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.serverTime;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.segmentationSource;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        JsonObject jsonObject = this.metaData;
        int iHashCode11 = (iHashCode10 + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
        JsonObject jsonObject2 = this.experiment;
        int iHashCode12 = (iHashCode11 + (jsonObject2 == null ? 0 : jsonObject2.hashCode())) * 31;
        LayoutData layoutData = this.layout;
        int iHashCode13 = (iHashCode12 + (layoutData == null ? 0 : layoutData.hashCode())) * 31;
        JsonElement jsonElement = this.imageUrl;
        return ((iHashCode13 + (jsonElement != null ? jsonElement.hashCode() : 0)) * 31) + this.pages.hashCode();
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final String getGaKey() {
        return this.gaKey;
    }

    /* JADX INFO: renamed from: oZ7qYn, reason: from getter */
    public final List getPages() {
        return this.pages;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final LayoutData getLayout() {
        return this.layout;
    }

    public final void q1ORKN(VI3TfJlk vI3TfJlk) {
        this.platformContext = vI3TfJlk;
    }

    public final void qLLw0g(Map map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.extras = map;
    }

    /* JADX INFO: renamed from: rjljd6i, reason: from getter */
    public final String getStorefrontUiType() {
        return this.storefrontUiType;
    }

    public String toString() {
        return "SfResponseData(context=" + this.context + ", pageId=" + this.pageId + ", pageName=" + this.pageName + ", gaKey=" + this.gaKey + ", gaCategory=" + this.gaCategory + ", verticalName=" + this.verticalName + ", funnelSource=" + this.funnelSource + ", storefrontUiType=" + this.storefrontUiType + ", serverTime=" + this.serverTime + ", segmentationSource=" + this.segmentationSource + ", metaData=" + this.metaData + ", experiment=" + this.experiment + ", layout=" + this.layout + ", imageUrl=" + this.imageUrl + ", pages=" + this.pages + ")";
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final String getFunnelSource() {
        return this.funnelSource;
    }

    /* JADX INFO: renamed from: zPJpxWz, reason: from getter */
    public final String getVerticalName() {
        return this.verticalName;
    }
}
