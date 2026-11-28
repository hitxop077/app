package net.one97.paytm.recharge.model.v4;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\bN\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0001mB\u009f\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a\u0012\b\b\u0002\u0010\u001c\u001a\u00020\b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u001f\u0010 J\u000e\u0010G\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001aJ\u0006\u0010H\u001a\u00020\u0018J\u0006\u0010I\u001a\u00020\u0018J\u0006\u0010J\u001a\u00020\u0018J\u0006\u0010K\u001a\u00020\u0018J\u0006\u0010L\u001a\u00020\u0018J\u0006\u0010M\u001a\u00020\u0018J\r\u0010N\u001a\u0004\u0018\u00010\u0018¢\u0006\u0002\u0010;J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010S\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010)J\u0010\u0010T\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010)J\u000b\u0010U\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010Z\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010)J\u000b\u0010[\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u0010\u0010\\\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u00101J\u0010\u0010]\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u00101J\u000b\u0010^\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010a\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0002\u0010;J\u0011\u0010b\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aHÆ\u0003J\t\u0010c\u001a\u00020\bHÆ\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010e\u001a\u0004\u0018\u00010\bHÂ\u0003¢\u0006\u0002\u0010)J¦\u0002\u0010f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010gJ\u0013\u0010h\u001a\u00020\u00182\b\u0010i\u001a\u0004\u0018\u00010jHÖ\u0003J\t\u0010k\u001a\u00020\bHÖ\u0001J\t\u0010l\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\"R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\"\"\u0004\b&\u0010'R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010*\u001a\u0004\b(\u0010)R\u001a\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010*\u001a\u0004\b+\u0010)R\u0014\u0010\n\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R \u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\"\"\u0004\b-\u0010'R\u0012\u0010\r\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\"R\u001a\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010*\u001a\u0004\b/\u0010)R\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u00104\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u00104\u001a\u0004\b5\u00101\"\u0004\b6\u00103R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\"R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\"R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\"R\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010<\u001a\u0004\b:\u0010;R\u001e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0016\u0010\u001c\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010?R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u0010\"R\u0016\u0010\u001e\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\u0004\n\u0002\u0010*R\u0013\u0010A\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\bB\u0010\"R(\u0010D\u001a\u0004\u0018\u00010\u00032\b\u0010C\u001a\u0004\u0018\u00010\u00038F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bE\u0010\"\"\u0004\bF\u0010'¨\u0006n"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRInputFieldsItem;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "name", "", SFMiYa.WEEX_HANSEL_CONFIG_KEY, "sampleBill", "regex", "showPhoneBook", "", "readOnly", "_title", "hideInputField", "label", "_type", "message", "mandatory", "dynamicLength", "min", "", "max", "hideFieldConfigKeys", "hideFieldCondition", "groupingCategoryId", "showContact", "", "help", "", "Lnet/one97/paytm/recharge/model/v4/Help;", "isAlphanumeric", "maxFieldLength", "optional", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;ILjava/lang/String;Ljava/lang/Integer;)V", "getName", "()Ljava/lang/String;", "getConfigKey", "getSampleBill", "getRegex", "setRegex", "(Ljava/lang/String;)V", "getShowPhoneBook", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getReadOnly", "getLabel", "setLabel", "getMessage", "getMandatory", "getMin", "()Ljava/lang/Double;", "setMin", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getMax", "setMax", "getHideFieldConfigKeys", "getHideFieldCondition", "getGroupingCategoryId", "getShowContact", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getHelp", "()Ljava/util/List;", "()I", "getMaxFieldLength", "type", "getType", "value", "title", "getTitle", "setTitle", "getHideConfigKeyList", "getAlphanumeric", "isHideInputField", "isShowPhoneBook", "isReadOnly", "isMandatory", "isOptional", "isDynamicLength", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;ILjava/lang/String;Ljava/lang/Integer;)Lnet/one97/paytm/recharge/model/v4/CJRInputFieldsItem;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "Builder", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CJRInputFieldsItem implements IJRDataModel {

    @SerializedName("title")
    private String _title;

    @SerializedName("type")
    private final String _type;

    @SerializedName(SFMiYa.WEEX_HANSEL_CONFIG_KEY)
    private final String configKey;

    @SerializedName("dynamicLength")
    private final String dynamicLength;

    @SerializedName("url")
    private final String groupingCategoryId;

    @SerializedName("help")
    private final List<Help> help;

    @SerializedName("hideFieldCondition")
    private final String hideFieldCondition;

    @SerializedName("hideFieldConfigKeys")
    private final String hideFieldConfigKeys;

    @SerializedName("hide")
    private String hideInputField;

    @SerializedName("isAlphanumeric")
    private final int isAlphanumeric;

    @SerializedName("label")
    private String label;

    @SerializedName("mandatory")
    private final Integer mandatory;

    @SerializedName("max")
    private Double max;

    @SerializedName("maxFieldLength")
    private final String maxFieldLength;

    @SerializedName("message")
    private final String message;

    @SerializedName("min")
    private Double min;

    @SerializedName("name")
    private final String name;

    @SerializedName("optional")
    private Integer optional;

    @SerializedName("readOnly")
    private final Integer readOnly;

    @SerializedName("regex")
    private String regex;

    @SerializedName("sampleBill")
    private final String sampleBill;

    @SerializedName("show_contact")
    private final Boolean showContact;

    @SerializedName("showPhoneBook")
    private final Integer showPhoneBook;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\fJ\u0006\u0010\u0010\u001a\u00020\u0011R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006\u0012"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRInputFieldsItem$Builder;", "", "<init>", "()V", "readOnly", "", "Ljava/lang/Integer;", "title", "", "mandatory", "setIsReadyOnly", "isReadOnly", "", "setTitle", "setMandatory", "isMandatory", "build", "Lnet/one97/paytm/recharge/model/v4/CJRInputFieldsItem;", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Builder {
        private Integer mandatory;
        private Integer readOnly;
        private String title;

        public final CJRInputFieldsItem build() {
            return new CJRInputFieldsItem(null, null, null, null, null, this.readOnly, this.title, null, null, null, null, this.mandatory, null, null, null, null, null, null, null, null, 0, null, null, 8384512, null);
        }

        public final Builder setIsReadyOnly(boolean isReadOnly) {
            this.readOnly = Integer.valueOf(isReadOnly ? 1 : 0);
            return this;
        }

        public final Builder setMandatory(boolean isMandatory) {
            this.mandatory = Integer.valueOf(isMandatory ? 1 : 0);
            return this;
        }

        public final Builder setTitle(String title) {
            Intrinsics.checkNotNullParameter(title, "title");
            this.title = title;
            return this;
        }
    }

    public CJRInputFieldsItem() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, 8388607, null);
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    private final String get_type() {
        return this._type;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    private final String getDynamicLength() {
        return this.dynamicLength;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    private final Integer getOptional() {
        return this.optional;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    private final String get_title() {
        return this._title;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    private final String getHideInputField() {
        return this.hideInputField;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CJRInputFieldsItem copy$default(CJRInputFieldsItem cJRInputFieldsItem, String str, String str2, String str3, String str4, Integer num, Integer num2, String str5, String str6, String str7, String str8, String str9, Integer num3, String str10, Double d10, Double d11, String str11, String str12, String str13, Boolean bool, List list, int i10, String str14, Integer num4, int i11, Object obj) {
        Integer num5;
        String str15;
        String str16 = (i11 & 1) != 0 ? cJRInputFieldsItem.name : str;
        String str17 = (i11 & 2) != 0 ? cJRInputFieldsItem.configKey : str2;
        String str18 = (i11 & 4) != 0 ? cJRInputFieldsItem.sampleBill : str3;
        String str19 = (i11 & 8) != 0 ? cJRInputFieldsItem.regex : str4;
        Integer num6 = (i11 & 16) != 0 ? cJRInputFieldsItem.showPhoneBook : num;
        Integer num7 = (i11 & 32) != 0 ? cJRInputFieldsItem.readOnly : num2;
        String str20 = (i11 & 64) != 0 ? cJRInputFieldsItem._title : str5;
        String str21 = (i11 & 128) != 0 ? cJRInputFieldsItem.hideInputField : str6;
        String str22 = (i11 & 256) != 0 ? cJRInputFieldsItem.label : str7;
        String str23 = (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? cJRInputFieldsItem._type : str8;
        String str24 = (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? cJRInputFieldsItem.message : str9;
        Integer num8 = (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? cJRInputFieldsItem.mandatory : num3;
        String str25 = (i11 & 4096) != 0 ? cJRInputFieldsItem.dynamicLength : str10;
        Double d12 = (i11 & 8192) != 0 ? cJRInputFieldsItem.min : d10;
        String str26 = str16;
        Double d13 = (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? cJRInputFieldsItem.max : d11;
        String str27 = (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? cJRInputFieldsItem.hideFieldConfigKeys : str11;
        String str28 = (i11 & 65536) != 0 ? cJRInputFieldsItem.hideFieldCondition : str12;
        String str29 = (i11 & 131072) != 0 ? cJRInputFieldsItem.groupingCategoryId : str13;
        Boolean bool2 = (i11 & 262144) != 0 ? cJRInputFieldsItem.showContact : bool;
        List list2 = (i11 & 524288) != 0 ? cJRInputFieldsItem.help : list;
        int i12 = (i11 & 1048576) != 0 ? cJRInputFieldsItem.isAlphanumeric : i10;
        String str30 = (i11 & 2097152) != 0 ? cJRInputFieldsItem.maxFieldLength : str14;
        if ((i11 & 4194304) != 0) {
            str15 = str30;
            num5 = cJRInputFieldsItem.optional;
        } else {
            num5 = num4;
            str15 = str30;
        }
        return cJRInputFieldsItem.copy(str26, str17, str18, str19, num6, num7, str20, str21, str22, str23, str24, num8, str25, d12, d13, str27, str28, str29, bool2, list2, i12, str15, num5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Integer getMandatory() {
        return this.mandatory;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Double getMin() {
        return this.min;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Double getMax() {
        return this.max;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getHideFieldConfigKeys() {
        return this.hideFieldConfigKeys;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getHideFieldCondition() {
        return this.hideFieldCondition;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getGroupingCategoryId() {
        return this.groupingCategoryId;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Boolean getShowContact() {
        return this.showContact;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConfigKey() {
        return this.configKey;
    }

    public final List<Help> component20() {
        return this.help;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final int getIsAlphanumeric() {
        return this.isAlphanumeric;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getMaxFieldLength() {
        return this.maxFieldLength;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSampleBill() {
        return this.sampleBill;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRegex() {
        return this.regex;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getShowPhoneBook() {
        return this.showPhoneBook;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getReadOnly() {
        return this.readOnly;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public final CJRInputFieldsItem copy(String name, String configKey, String sampleBill, String regex, Integer showPhoneBook, Integer readOnly, String _title, String hideInputField, String label, String _type, String message, Integer mandatory, String dynamicLength, Double min, Double max, String hideFieldConfigKeys, String hideFieldCondition, String groupingCategoryId, Boolean showContact, List<Help> help, int isAlphanumeric, String maxFieldLength, Integer optional) {
        return new CJRInputFieldsItem(name, configKey, sampleBill, regex, showPhoneBook, readOnly, _title, hideInputField, label, _type, message, mandatory, dynamicLength, min, max, hideFieldConfigKeys, hideFieldCondition, groupingCategoryId, showContact, help, isAlphanumeric, maxFieldLength, optional);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CJRInputFieldsItem)) {
            return false;
        }
        CJRInputFieldsItem cJRInputFieldsItem = (CJRInputFieldsItem) other;
        return Intrinsics.areEqual(this.name, cJRInputFieldsItem.name) && Intrinsics.areEqual(this.configKey, cJRInputFieldsItem.configKey) && Intrinsics.areEqual(this.sampleBill, cJRInputFieldsItem.sampleBill) && Intrinsics.areEqual(this.regex, cJRInputFieldsItem.regex) && Intrinsics.areEqual(this.showPhoneBook, cJRInputFieldsItem.showPhoneBook) && Intrinsics.areEqual(this.readOnly, cJRInputFieldsItem.readOnly) && Intrinsics.areEqual(this._title, cJRInputFieldsItem._title) && Intrinsics.areEqual(this.hideInputField, cJRInputFieldsItem.hideInputField) && Intrinsics.areEqual(this.label, cJRInputFieldsItem.label) && Intrinsics.areEqual(this._type, cJRInputFieldsItem._type) && Intrinsics.areEqual(this.message, cJRInputFieldsItem.message) && Intrinsics.areEqual(this.mandatory, cJRInputFieldsItem.mandatory) && Intrinsics.areEqual(this.dynamicLength, cJRInputFieldsItem.dynamicLength) && Intrinsics.areEqual((Object) this.min, (Object) cJRInputFieldsItem.min) && Intrinsics.areEqual((Object) this.max, (Object) cJRInputFieldsItem.max) && Intrinsics.areEqual(this.hideFieldConfigKeys, cJRInputFieldsItem.hideFieldConfigKeys) && Intrinsics.areEqual(this.hideFieldCondition, cJRInputFieldsItem.hideFieldCondition) && Intrinsics.areEqual(this.groupingCategoryId, cJRInputFieldsItem.groupingCategoryId) && Intrinsics.areEqual(this.showContact, cJRInputFieldsItem.showContact) && Intrinsics.areEqual(this.help, cJRInputFieldsItem.help) && this.isAlphanumeric == cJRInputFieldsItem.isAlphanumeric && Intrinsics.areEqual(this.maxFieldLength, cJRInputFieldsItem.maxFieldLength) && Intrinsics.areEqual(this.optional, cJRInputFieldsItem.optional);
    }

    public final boolean getAlphanumeric() {
        return this.isAlphanumeric != 0;
    }

    public final String getConfigKey() {
        return this.configKey;
    }

    public final String getGroupingCategoryId() {
        return this.groupingCategoryId;
    }

    public final List<Help> getHelp() {
        return this.help;
    }

    public final List<String> getHideConfigKeyList() {
        String str = this.hideFieldConfigKeys;
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        String str2 = this.hideFieldConfigKeys;
        Intrinsics.checkNotNull(str2);
        return CollectionsKt.toList(StringsKt.split$default((CharSequence) str2, new String[]{","}, false, 0, 6, (Object) null));
    }

    public final String getHideFieldCondition() {
        return this.hideFieldCondition;
    }

    public final String getHideFieldConfigKeys() {
        return this.hideFieldConfigKeys;
    }

    public final String getLabel() {
        return this.label;
    }

    public final Integer getMandatory() {
        return this.mandatory;
    }

    public final Double getMax() {
        return this.max;
    }

    public final String getMaxFieldLength() {
        return this.maxFieldLength;
    }

    public final String getMessage() {
        return this.message;
    }

    public final Double getMin() {
        return this.min;
    }

    public final String getName() {
        return this.name;
    }

    public final Integer getReadOnly() {
        return this.readOnly;
    }

    public final String getRegex() {
        return this.regex;
    }

    public final String getSampleBill() {
        return this.sampleBill;
    }

    public final Boolean getShowContact() {
        return this.showContact;
    }

    public final Integer getShowPhoneBook() {
        return this.showPhoneBook;
    }

    public final String getTitle() {
        return !TextUtils.isEmpty(this._title) ? this._title : this.label;
    }

    public final String getType() {
        return !TextUtils.isEmpty(this._type) ? this._type : this.name;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.configKey;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.sampleBill;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.regex;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.showPhoneBook;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.readOnly;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str5 = this._title;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.hideInputField;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.label;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this._type;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.message;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Integer num3 = this.mandatory;
        int iHashCode12 = (iHashCode11 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str10 = this.dynamicLength;
        int iHashCode13 = (iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Double d10 = this.min;
        int iHashCode14 = (iHashCode13 + (d10 == null ? 0 : d10.hashCode())) * 31;
        Double d11 = this.max;
        int iHashCode15 = (iHashCode14 + (d11 == null ? 0 : d11.hashCode())) * 31;
        String str11 = this.hideFieldConfigKeys;
        int iHashCode16 = (iHashCode15 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.hideFieldCondition;
        int iHashCode17 = (iHashCode16 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.groupingCategoryId;
        int iHashCode18 = (iHashCode17 + (str13 == null ? 0 : str13.hashCode())) * 31;
        Boolean bool = this.showContact;
        int iHashCode19 = (iHashCode18 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<Help> list = this.help;
        int iHashCode20 = (((iHashCode19 + (list == null ? 0 : list.hashCode())) * 31) + Integer.hashCode(this.isAlphanumeric)) * 31;
        String str14 = this.maxFieldLength;
        int iHashCode21 = (iHashCode20 + (str14 == null ? 0 : str14.hashCode())) * 31;
        Integer num4 = this.optional;
        return iHashCode21 + (num4 != null ? num4.hashCode() : 0);
    }

    public final int isAlphanumeric() {
        return this.isAlphanumeric;
    }

    public final Boolean isDynamicLength() {
        String str = this.dynamicLength;
        if (str == null) {
            return Boolean.FALSE;
        }
        if (str != null) {
            return Boolean.valueOf(StringsKt.equals(str, "1", true));
        }
        return null;
    }

    public final boolean isHideInputField() {
        return StringsKt.equals("TRUE", this.hideInputField, true);
    }

    public final boolean isMandatory() {
        Integer num = this.mandatory;
        return num != null && num.intValue() == 1;
    }

    public final boolean isOptional() {
        Integer num = this.optional;
        return num != null && num.intValue() == 1;
    }

    public final boolean isReadOnly() {
        Integer num = this.readOnly;
        return num != null && num.intValue() == 1;
    }

    public final boolean isShowPhoneBook() {
        Integer num = this.showPhoneBook;
        return num != null && num.intValue() == 1;
    }

    public final void setLabel(String str) {
        this.label = str;
    }

    public final void setMax(Double d10) {
        this.max = d10;
    }

    public final void setMin(Double d10) {
        this.min = d10;
    }

    public final void setRegex(String str) {
        this.regex = str;
    }

    public final void setTitle(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.isEmpty(this._title)) {
            this.label = str;
        } else {
            this._title = str;
        }
    }

    public String toString() {
        return "CJRInputFieldsItem(name=" + this.name + ", configKey=" + this.configKey + ", sampleBill=" + this.sampleBill + ", regex=" + this.regex + ", showPhoneBook=" + this.showPhoneBook + ", readOnly=" + this.readOnly + ", _title=" + this._title + ", hideInputField=" + this.hideInputField + ", label=" + this.label + ", _type=" + this._type + ", message=" + this.message + ", mandatory=" + this.mandatory + ", dynamicLength=" + this.dynamicLength + ", min=" + this.min + ", max=" + this.max + ", hideFieldConfigKeys=" + this.hideFieldConfigKeys + ", hideFieldCondition=" + this.hideFieldCondition + ", groupingCategoryId=" + this.groupingCategoryId + ", showContact=" + this.showContact + ", help=" + this.help + ", isAlphanumeric=" + this.isAlphanumeric + ", maxFieldLength=" + this.maxFieldLength + ", optional=" + this.optional + ")";
    }

    public CJRInputFieldsItem(String str, String str2, String str3, String str4, Integer num, Integer num2, String str5, String str6, String str7, String str8, String str9, Integer num3, String str10, Double d10, Double d11, String str11, String str12, String str13, Boolean bool, List<Help> list, int i10, String str14, Integer num4) {
        this.name = str;
        this.configKey = str2;
        this.sampleBill = str3;
        this.regex = str4;
        this.showPhoneBook = num;
        this.readOnly = num2;
        this._title = str5;
        this.hideInputField = str6;
        this.label = str7;
        this._type = str8;
        this.message = str9;
        this.mandatory = num3;
        this.dynamicLength = str10;
        this.min = d10;
        this.max = d11;
        this.hideFieldConfigKeys = str11;
        this.hideFieldCondition = str12;
        this.groupingCategoryId = str13;
        this.showContact = bool;
        this.help = list;
        this.isAlphanumeric = i10;
        this.maxFieldLength = str14;
        this.optional = num4;
    }

    public /* synthetic */ CJRInputFieldsItem(String str, String str2, String str3, String str4, Integer num, Integer num2, String str5, String str6, String str7, String str8, String str9, Integer num3, String str10, Double d10, Double d11, String str11, String str12, String str13, Boolean bool, List list, int i10, String str14, Integer num4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : str4, (i11 & 16) != 0 ? null : num, (i11 & 32) != 0 ? null : num2, (i11 & 64) != 0 ? null : str5, (i11 & 128) != 0 ? null : str6, (i11 & 256) != 0 ? null : str7, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str8, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str9, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : num3, (i11 & 4096) != 0 ? null : str10, (i11 & 8192) != 0 ? null : d10, (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : d11, (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str11, (i11 & 65536) != 0 ? null : str12, (i11 & 131072) != 0 ? null : str13, (i11 & 262144) != 0 ? Boolean.FALSE : bool, (i11 & 524288) != 0 ? null : list, (i11 & 1048576) != 0 ? 1 : i10, (i11 & 2097152) != 0 ? null : str14, (i11 & 4194304) != 0 ? null : num4);
    }
}
