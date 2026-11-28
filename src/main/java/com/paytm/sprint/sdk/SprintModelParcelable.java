package com.paytm.sprint.sdk;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytm.sprint.sdk.sdui.actions.DataConfig;
import com.paytm.sprint.sdk.sdui.actions.LayoutConfig;
import com.paytm.sprint.sdk.sdui.engine.DataProviderConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 B2\u00020\u0001:\u0001BB±\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0006\u0010$\u001a\u00020%J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\rHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J·\u0001\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u00105\u001a\u000206J\u0013\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010:HÖ\u0003J\t\u0010;\u001a\u000206HÖ\u0001J\t\u0010<\u001a\u00020\u0003HÖ\u0001J\u0016\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u000206R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015¨\u0006C"}, d2 = {"Lcom/paytm/sprint/sdk/SprintModelParcelable;", "Landroid/os/Parcelable;", "layoutUrl", "", "dataUrl", p497q7.SFMiYa.EXTRA_LAYOUT_TYPE, "dataType", "layoutCacheTag", "dataCacheTag", "layoutMetaCommandsJson", "dataMetaCommandsJson", "title", p497q7.SFMiYa.EXTRAS, "", "mode", "presentationStyle", "dataInline", "refPolicy", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLayoutUrl", "()Ljava/lang/String;", "getDataUrl", "getLayoutType", "getDataType", "getLayoutCacheTag", "getDataCacheTag", "getLayoutMetaCommandsJson", "getDataMetaCommandsJson", "getTitle", "getExtras", "()Ljava/util/Map;", "getMode", "getPresentationStyle", "getDataInline", "getRefPolicy", "toSprintModel", "Lcom/paytm/sprint/sdk/SprintModel;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "describeContents", "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SprintModelParcelable implements Parcelable {
    private final String dataCacheTag;
    private final String dataInline;
    private final String dataMetaCommandsJson;
    private final String dataType;
    private final String dataUrl;
    private final Map<String, String> extras;
    private final String layoutCacheTag;
    private final String layoutMetaCommandsJson;
    private final String layoutType;
    private final String layoutUrl;
    private final String mode;
    private final String presentationStyle;
    private final String refPolicy;
    private final String title;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    public static final Parcelable.Creator<SprintModelParcelable> CREATOR = new Creator();

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u001e\u0010\b\u001a\u0004\u0018\u00010\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u000bH\u0002J\u001e\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\tH\u0002J\f\u0010\u000e\u001a\u00020\u000f*\u00020\u0001H\u0002J\u0018\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u000b*\u00020\u000fH\u0002J\f\u0010\u0011\u001a\u00020\u0001*\u00020\u000fH\u0002¨\u0006\u0012"}, d2 = {"Lcom/paytm/sprint/sdk/SprintModelParcelable$Companion;", "", "<init>", "()V", "fromSprintModel", "Lcom/paytm/sprint/sdk/SprintModelParcelable;", "model", "Lcom/paytm/sprint/sdk/SprintModel;", "serializeMetaCommands", "", "metaCommands", "", "parseMetaCommandsJson", "json", "toJsonElement", "Lkotlinx/serialization/json/JsonElement;", "toMap", "toAny", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[RefreshPolicy.values().length];
                try {
                    iArr[RefreshPolicy.BG_REFRESH.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[RefreshPolicy.DEFERRED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[RefreshPolicy.DEFAULT.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Map<String, Object> parseMetaCommandsJson(String json) {
            if (json == null) {
                return MapsKt.emptyMap();
            }
            try {
                JsonElement jsonElementOZ7qYn = Db.AAnYcst.zDWsfFRp.oZ7qYn(json);
                return jsonElementOZ7qYn instanceof JsonObject ? toMap(jsonElementOZ7qYn) : MapsKt.emptyMap();
            } catch (Exception unused) {
                return MapsKt.emptyMap();
            }
        }

        private final String serializeMetaCommands(Map<String, ? extends Object> metaCommands) {
            if (metaCommands.isEmpty()) {
                return null;
            }
            try {
                Db.AliKj1I aliKj1I = new Db.AliKj1I();
                for (Map.Entry<String, ? extends Object> entry : metaCommands.entrySet()) {
                    aliKj1I.aXYSYCVY(entry.getKey(), SprintModelParcelable.INSTANCE.toJsonElement(entry.getValue()));
                }
                JsonObject jsonObjectEszJ2B0a = aliKj1I.eszJ2B0a();
                Db.AAnYcst.MY3jR mY3jR = Db.AAnYcst.zDWsfFRp;
                mY3jR.eszJ2B0a();
                return mY3jR.aXYSYCVY(JsonObject.INSTANCE.serializer(), jsonObjectEszJ2B0a);
            } catch (Exception unused) {
                return null;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        private final Object toAny(JsonElement jsonElement) {
            if (jsonElement instanceof JsonPrimitive) {
                JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElement;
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
            if (jsonElement instanceof JsonObject) {
                Set<Map.Entry<String, JsonElement>> setEntrySet = ((JsonObject) jsonElement).entrySet();
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10)), 16));
                Iterator<T> it2 = setEntrySet.iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    Pair pair = TuplesKt.to((String) entry.getKey(), SprintModelParcelable.INSTANCE.toAny((JsonElement) entry.getValue()));
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
                return linkedHashMap;
            }
            if (!(jsonElement instanceof JsonArray)) {
                if (jsonElement instanceof JsonNull) {
                    return "";
                }
                throw new NoWhenBranchMatchedException();
            }
            Iterable iterable = (Iterable) jsonElement;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            Iterator it3 = iterable.iterator();
            while (it3.hasNext()) {
                arrayList.add(SprintModelParcelable.INSTANCE.toAny((JsonElement) it3.next()));
            }
            return arrayList;
        }

        private final JsonElement toJsonElement(Object obj) {
            JsonElement jsonElement;
            if (obj instanceof String) {
                return Db.JQAVH.eLbhX59K((String) obj);
            }
            if (obj instanceof Number) {
                return Db.JQAVH.aXYSYCVY((Number) obj);
            }
            if (obj instanceof Boolean) {
                return Db.JQAVH.eszJ2B0a((Boolean) obj);
            }
            if (!(obj instanceof Map)) {
                if (!(obj instanceof List)) {
                    return Db.JQAVH.eLbhX59K(obj.toString());
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : (Iterable) obj) {
                    if (obj2 == null) {
                        obj2 = null;
                    }
                    JsonElement jsonElement2 = obj2 != null ? SprintModelParcelable.INSTANCE.toJsonElement(obj2) : null;
                    if (jsonElement2 != null) {
                        arrayList.add(jsonElement2);
                    }
                }
                return new JsonArray(arrayList);
            }
            Db.AliKj1I aliKj1I = new Db.AliKj1I();
            Map map = obj != null ? (Map) obj : null;
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (value == null) {
                        value = null;
                    }
                    if (value == null || (jsonElement = SprintModelParcelable.INSTANCE.toJsonElement(value)) == null) {
                        jsonElement = JsonNull.INSTANCE;
                    }
                    aliKj1I.aXYSYCVY(str, jsonElement);
                }
            }
            return aliKj1I.eszJ2B0a();
        }

        private final Map<String, Object> toMap(JsonElement jsonElement) {
            if (!(jsonElement instanceof JsonObject)) {
                return MapsKt.emptyMap();
            }
            Set<Map.Entry<String, JsonElement>> setEntrySet = ((JsonObject) jsonElement).entrySet();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10)), 16));
            Iterator<T> it2 = setEntrySet.iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                Pair pair = TuplesKt.to((String) entry.getKey(), SprintModelParcelable.INSTANCE.toAny((JsonElement) entry.getValue()));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            return linkedHashMap;
        }

        public final SprintModelParcelable fromSprintModel(SprintModel model) {
            String str;
            Intrinsics.checkNotNullParameter(model, "model");
            String layoutUrl = model.getLayout().getLayoutUrl();
            String dataUrl = model.getData().getDataUrl();
            String layoutType = model.getLayout().getLayoutType();
            String dataType = model.getData().getDataType();
            String layoutCacheTag = model.getLayout().getLayoutCacheTag();
            String dataCacheTag = model.getData().getDataCacheTag();
            String strSerializeMetaCommands = serializeMetaCommands(model.getLayout().getMetaCommands());
            String strSerializeMetaCommands2 = serializeMetaCommands(model.getData().getMetaCommands());
            String title = model.getTitle();
            Map<String, String> extras = model.getExtras();
            String mode = model.getMode();
            String presentationStyle = model.getPresentationStyle();
            String dataInline = model.getData().getDataInline();
            int i10 = WhenMappings.$EnumSwitchMapping$0[model.getRefPolicy().ordinal()];
            if (i10 == 1) {
                str = "bgRefresh";
            } else if (i10 == 2) {
                str = DataProviderConfig.RENDER_MODE_DEFERRED;
            } else {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                str = null;
            }
            return new SprintModelParcelable(layoutUrl, dataUrl, layoutType, dataType, layoutCacheTag, dataCacheTag, strSerializeMetaCommands, strSerializeMetaCommands2, title, extras, mode, presentationStyle, dataInline, str);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SprintModelParcelable> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SprintModelParcelable createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            String string9 = parcel.readString();
            int i10 = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i10);
            for (int i11 = 0; i11 != i10; i11++) {
                linkedHashMap.put(parcel.readString(), parcel.readString());
            }
            return new SprintModelParcelable(string, string2, string3, string4, string5, string6, string7, string8, string9, linkedHashMap, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SprintModelParcelable[] newArray(int i10) {
            return new SprintModelParcelable[i10];
        }
    }

    public SprintModelParcelable(String layoutUrl, String dataUrl, String str, String str2, String str3, String str4, String str5, String str6, String str7, Map<String, String> extras, String str8, String str9, String str10, String str11) {
        Intrinsics.checkNotNullParameter(layoutUrl, "layoutUrl");
        Intrinsics.checkNotNullParameter(dataUrl, "dataUrl");
        Intrinsics.checkNotNullParameter(extras, "extras");
        this.layoutUrl = layoutUrl;
        this.dataUrl = dataUrl;
        this.layoutType = str;
        this.dataType = str2;
        this.layoutCacheTag = str3;
        this.dataCacheTag = str4;
        this.layoutMetaCommandsJson = str5;
        this.dataMetaCommandsJson = str6;
        this.title = str7;
        this.extras = extras;
        this.mode = str8;
        this.presentationStyle = str9;
        this.dataInline = str10;
        this.refPolicy = str11;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLayoutUrl() {
        return this.layoutUrl;
    }

    public final Map<String, String> component10() {
        return this.extras;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getMode() {
        return this.mode;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getPresentationStyle() {
        return this.presentationStyle;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getDataInline() {
        return this.dataInline;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getRefPolicy() {
        return this.refPolicy;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDataUrl() {
        return this.dataUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLayoutType() {
        return this.layoutType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDataType() {
        return this.dataType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLayoutCacheTag() {
        return this.layoutCacheTag;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDataCacheTag() {
        return this.dataCacheTag;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLayoutMetaCommandsJson() {
        return this.layoutMetaCommandsJson;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDataMetaCommandsJson() {
        return this.dataMetaCommandsJson;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final SprintModelParcelable copy(String layoutUrl, String dataUrl, String layoutType, String dataType, String layoutCacheTag, String dataCacheTag, String layoutMetaCommandsJson, String dataMetaCommandsJson, String title, Map<String, String> extras, String mode, String presentationStyle, String dataInline, String refPolicy) {
        Intrinsics.checkNotNullParameter(layoutUrl, "layoutUrl");
        Intrinsics.checkNotNullParameter(dataUrl, "dataUrl");
        Intrinsics.checkNotNullParameter(extras, "extras");
        return new SprintModelParcelable(layoutUrl, dataUrl, layoutType, dataType, layoutCacheTag, dataCacheTag, layoutMetaCommandsJson, dataMetaCommandsJson, title, extras, mode, presentationStyle, dataInline, refPolicy);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SprintModelParcelable)) {
            return false;
        }
        SprintModelParcelable sprintModelParcelable = (SprintModelParcelable) other;
        return Intrinsics.areEqual(this.layoutUrl, sprintModelParcelable.layoutUrl) && Intrinsics.areEqual(this.dataUrl, sprintModelParcelable.dataUrl) && Intrinsics.areEqual(this.layoutType, sprintModelParcelable.layoutType) && Intrinsics.areEqual(this.dataType, sprintModelParcelable.dataType) && Intrinsics.areEqual(this.layoutCacheTag, sprintModelParcelable.layoutCacheTag) && Intrinsics.areEqual(this.dataCacheTag, sprintModelParcelable.dataCacheTag) && Intrinsics.areEqual(this.layoutMetaCommandsJson, sprintModelParcelable.layoutMetaCommandsJson) && Intrinsics.areEqual(this.dataMetaCommandsJson, sprintModelParcelable.dataMetaCommandsJson) && Intrinsics.areEqual(this.title, sprintModelParcelable.title) && Intrinsics.areEqual(this.extras, sprintModelParcelable.extras) && Intrinsics.areEqual(this.mode, sprintModelParcelable.mode) && Intrinsics.areEqual(this.presentationStyle, sprintModelParcelable.presentationStyle) && Intrinsics.areEqual(this.dataInline, sprintModelParcelable.dataInline) && Intrinsics.areEqual(this.refPolicy, sprintModelParcelable.refPolicy);
    }

    public final String getDataCacheTag() {
        return this.dataCacheTag;
    }

    public final String getDataInline() {
        return this.dataInline;
    }

    public final String getDataMetaCommandsJson() {
        return this.dataMetaCommandsJson;
    }

    public final String getDataType() {
        return this.dataType;
    }

    public final String getDataUrl() {
        return this.dataUrl;
    }

    public final Map<String, String> getExtras() {
        return this.extras;
    }

    public final String getLayoutCacheTag() {
        return this.layoutCacheTag;
    }

    public final String getLayoutMetaCommandsJson() {
        return this.layoutMetaCommandsJson;
    }

    public final String getLayoutType() {
        return this.layoutType;
    }

    public final String getLayoutUrl() {
        return this.layoutUrl;
    }

    public final String getMode() {
        return this.mode;
    }

    public final String getPresentationStyle() {
        return this.presentationStyle;
    }

    public final String getRefPolicy() {
        return this.refPolicy;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((this.layoutUrl.hashCode() * 31) + this.dataUrl.hashCode()) * 31;
        String str = this.layoutType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.dataType;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.layoutCacheTag;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.dataCacheTag;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.layoutMetaCommandsJson;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.dataMetaCommandsJson;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.title;
        int iHashCode8 = (((iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.extras.hashCode()) * 31;
        String str8 = this.mode;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.presentationStyle;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.dataInline;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.refPolicy;
        return iHashCode11 + (str11 != null ? str11.hashCode() : 0);
    }

    public final SprintModel toSprintModel() {
        Companion companion = INSTANCE;
        return new SprintModel(new LayoutConfig(this.layoutUrl, (String) null, this.layoutType, this.layoutCacheTag, companion.parseMetaCommandsJson(this.layoutMetaCommandsJson), 2, (DefaultConstructorMarker) null), new DataConfig(this.dataUrl, null, this.dataType, this.dataCacheTag, companion.parseMetaCommandsJson(this.dataMetaCommandsJson), this.dataInline, 2, null), this.title, this.extras, null, null, this.mode, this.presentationStyle, RefreshPolicy.INSTANCE.fromString(this.refPolicy), 48, null);
    }

    public String toString() {
        return "SprintModelParcelable(layoutUrl=" + this.layoutUrl + ", dataUrl=" + this.dataUrl + ", layoutType=" + this.layoutType + ", dataType=" + this.dataType + ", layoutCacheTag=" + this.layoutCacheTag + ", dataCacheTag=" + this.dataCacheTag + ", layoutMetaCommandsJson=" + this.layoutMetaCommandsJson + ", dataMetaCommandsJson=" + this.dataMetaCommandsJson + ", title=" + this.title + ", extras=" + this.extras + ", mode=" + this.mode + ", presentationStyle=" + this.presentationStyle + ", dataInline=" + this.dataInline + ", refPolicy=" + this.refPolicy + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.layoutUrl);
        dest.writeString(this.dataUrl);
        dest.writeString(this.layoutType);
        dest.writeString(this.dataType);
        dest.writeString(this.layoutCacheTag);
        dest.writeString(this.dataCacheTag);
        dest.writeString(this.layoutMetaCommandsJson);
        dest.writeString(this.dataMetaCommandsJson);
        dest.writeString(this.title);
        Map<String, String> map = this.extras;
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
        dest.writeString(this.mode);
        dest.writeString(this.presentationStyle);
        dest.writeString(this.dataInline);
        dest.writeString(this.refPolicy);
    }

    public /* synthetic */ SprintModelParcelable(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Map map, String str10, String str11, String str12, String str13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? MapsKt.emptyMap() : map, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str10, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str11, (i10 & 4096) != 0 ? null : str12, (i10 & 8192) != 0 ? null : str13);
    }
}
