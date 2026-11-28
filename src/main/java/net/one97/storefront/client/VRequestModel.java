package net.one97.storefront.client;

import java.util.HashMap;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0007\u0018\u00002\u00020\u0001BS\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012(\b\u0002\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u0001`\n¢\u0006\u0004\b\u000b\u0010\fB%\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\rBa\b\u0016\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012(\b\u0002\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u0001`\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0010J\u000e\u0010(\u001a\u00020\u00002\u0006\u0010)\u001a\u00020\u0005J\u0010\u0010*\u001a\u00020\u00002\u0006\u0010)\u001a\u00020\u0005H\u0007J\u000e\u0010+\u001a\u00020\u00002\u0006\u0010)\u001a\u00020\u0005J\u000e\u0010,\u001a\u00020\u00002\u0006\u0010)\u001a\u00020\u0005R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0012\"\u0004\b\u0019\u0010\u0014R:\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u0001`\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010#\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0015R\u001e\u0010%\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0015R\u001e\u0010&\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0015R\u001e\u0010'\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0015¨\u0006-"}, d2 = {"Lnet/one97/storefront/client/VRequestModel;", "", "forcedStoreFrontUiType", "", "isVerticalUsingSFBgColor", "", "verticalScreenDefaultBgColor", "getBundledIconMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/util/HashMap;)V", "(Ljava/lang/String;ZLjava/lang/String;)V", "metaDetails", "Lnet/one97/storefront/client/MetaDetails;", "(Ljava/lang/String;ZLjava/lang/String;Ljava/util/HashMap;Lnet/one97/storefront/client/MetaDetails;)V", "getForcedStoreFrontUiType", "()Ljava/lang/String;", "setForcedStoreFrontUiType", "(Ljava/lang/String;)V", "()Z", "setVerticalUsingSFBgColor", "(Z)V", "getVerticalScreenDefaultBgColor", "setVerticalScreenDefaultBgColor", "getGetBundledIconMap", "()Ljava/util/HashMap;", "setGetBundledIconMap", "(Ljava/util/HashMap;)V", "getMetaDetails", "()Lnet/one97/storefront/client/MetaDetails;", "setMetaDetails", "(Lnet/one97/storefront/client/MetaDetails;)V", "value", "flavourBypassAllowed", "getFlavourBypassAllowed", "isHomeExpEnabled", "isPaytmColorPaletteSupported", "isRefreshableApiEnabled", "setFlavourBypassAllowed", "flag", "setHomeExpEnabled", "setPaytmColorsSupported", "setRefreshableApiEnabled", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VRequestModel {
    public static final int $stable = 8;
    private boolean flavourBypassAllowed;
    private String forcedStoreFrontUiType;
    private HashMap<String, Integer> getBundledIconMap;
    private boolean isHomeExpEnabled;
    private boolean isPaytmColorPaletteSupported;
    private boolean isRefreshableApiEnabled;
    private boolean isVerticalUsingSFBgColor;
    private MetaDetails metaDetails;
    private String verticalScreenDefaultBgColor;

    public VRequestModel() {
        this(null, false, null, null, 15, null);
    }

    public final boolean getFlavourBypassAllowed() {
        return this.flavourBypassAllowed;
    }

    public final String getForcedStoreFrontUiType() {
        return this.forcedStoreFrontUiType;
    }

    public final HashMap<String, Integer> getGetBundledIconMap() {
        return this.getBundledIconMap;
    }

    public final MetaDetails getMetaDetails() {
        return this.metaDetails;
    }

    public final String getVerticalScreenDefaultBgColor() {
        return this.verticalScreenDefaultBgColor;
    }

    /* JADX INFO: renamed from: isHomeExpEnabled, reason: from getter */
    public final boolean getIsHomeExpEnabled() {
        return this.isHomeExpEnabled;
    }

    /* JADX INFO: renamed from: isPaytmColorPaletteSupported, reason: from getter */
    public final boolean getIsPaytmColorPaletteSupported() {
        return this.isPaytmColorPaletteSupported;
    }

    /* JADX INFO: renamed from: isRefreshableApiEnabled, reason: from getter */
    public final boolean getIsRefreshableApiEnabled() {
        return this.isRefreshableApiEnabled;
    }

    /* JADX INFO: renamed from: isVerticalUsingSFBgColor, reason: from getter */
    public final boolean getIsVerticalUsingSFBgColor() {
        return this.isVerticalUsingSFBgColor;
    }

    public final VRequestModel setFlavourBypassAllowed(boolean flag) {
        this.flavourBypassAllowed = flag;
        return this;
    }

    public final void setForcedStoreFrontUiType(String str) {
        this.forcedStoreFrontUiType = str;
    }

    public final void setGetBundledIconMap(HashMap<String, Integer> map) {
        this.getBundledIconMap = map;
    }

    public final void setMetaDetails(MetaDetails metaDetails) {
        this.metaDetails = metaDetails;
    }

    public final VRequestModel setPaytmColorsSupported(boolean flag) {
        this.isPaytmColorPaletteSupported = flag;
        return this;
    }

    public final VRequestModel setRefreshableApiEnabled(boolean flag) {
        this.isRefreshableApiEnabled = flag;
        return this;
    }

    public final void setVerticalScreenDefaultBgColor(String str) {
        this.verticalScreenDefaultBgColor = str;
    }

    public final void setVerticalUsingSFBgColor(boolean z10) {
        this.isVerticalUsingSFBgColor = z10;
    }

    public VRequestModel(String str, boolean z10, String str2, HashMap<String, Integer> map) {
        this.forcedStoreFrontUiType = str;
        this.isVerticalUsingSFBgColor = z10;
        this.verticalScreenDefaultBgColor = str2;
        this.getBundledIconMap = map;
        this.isRefreshableApiEnabled = true;
    }

    public /* synthetic */ VRequestModel(String str, boolean z10, String str2, HashMap map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : map);
    }

    public VRequestModel(String str, boolean z10, String str2) {
        this(str, z10, str2, null);
    }

    public /* synthetic */ VRequestModel(String str, boolean z10, String str2, HashMap map, MetaDetails metaDetails, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : map, (i10 & 16) != 0 ? null : metaDetails);
    }

    public VRequestModel(String str, boolean z10, String str2, HashMap<String, Integer> map, MetaDetails metaDetails) {
        this(str, z10, str2, map);
        this.metaDetails = metaDetails;
    }

    @Deprecated(message = "setHomeExpEnabled is of no use now, as all ui will render as V3 without this flag, but storefront ui type should be v1")
    public final VRequestModel setHomeExpEnabled(boolean flag) {
        return this;
    }
}
