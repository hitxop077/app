package com.paytm.sprint.sdk.image;

import Ac.RFQ3AA8;
import androidx.compose.ui.graphics.CpUzy;
import androidx.compose.ui.layout.Lx1jI;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b1\b\u0087\b\u0018\u0000 ?2\u00020\u0001:\u0002@?B\u0081\u0001\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0016J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0016J\u0010\u0010\u001a\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0016J\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u0016J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u0016J\u0012\u0010#\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b%\u0010$J\u009c\u0001\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b(\u0010\u0016J\u0010\u0010)\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010,\u001a\u00020\u00072\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b,\u0010-R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010.\u001a\u0004\b/\u0010\u0016R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010.\u001a\u0004\b0\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010.\u001a\u0004\b1\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010.\u001a\u0004\b2\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u00103\u001a\u0004\b4\u0010\u001bR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u00105\u001a\u0004\b6\u0010\u001dR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u00107\u001a\u0004\b8\u0010\u001fR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010.\u001a\u0004\b9\u0010\u0016R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010.\u001a\u0004\b:\u0010\u0016R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010.\u001a\u0004\b;\u0010\u0016R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010<\u001a\u0004\b=\u0010$R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0012\u0010<\u001a\u0004\b>\u0010$¨\u0006A"}, d2 = {"Lcom/paytm/sprint/sdk/image/ImageConfig;", "", "", "imgUrl", "contentDescription", "verticalName", "screenName", "", "shouldSkipPlaceholder", "Landroidx/compose/ui/layout/Lx1jI;", "contentScale", "Landroidx/compose/ui/graphics/CpUzy;", "colorFilter", "placeholderUrl", "placeholderColor", "errorImageUrl", "", "placeholderAssetResId", "errorAssetResId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLandroidx/compose/ui/layout/Lx1jI;Landroidx/compose/ui/graphics/CpUzy;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Z", "component6", "()Landroidx/compose/ui/layout/Lx1jI;", "component7", "()Landroidx/compose/ui/graphics/CpUzy;", "component8", "component9", "component10", "component11", "()Ljava/lang/Integer;", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLandroidx/compose/ui/layout/Lx1jI;Landroidx/compose/ui/graphics/CpUzy;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/paytm/sprint/sdk/image/ImageConfig;", "toString", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getImgUrl", "getContentDescription", "getVerticalName", "getScreenName", "Z", "getShouldSkipPlaceholder", "Landroidx/compose/ui/layout/Lx1jI;", "getContentScale", "Landroidx/compose/ui/graphics/CpUzy;", "getColorFilter", "getPlaceholderUrl", "getPlaceholderColor", "getErrorImageUrl", "Ljava/lang/Integer;", "getPlaceholderAssetResId", "getErrorAssetResId", "Companion", "Builder", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ImageConfig {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final CpUzy colorFilter;
    private final String contentDescription;
    private final Lx1jI contentScale;
    private final Integer errorAssetResId;
    private final String errorImageUrl;
    private final String imgUrl;
    private final Integer placeholderAssetResId;
    private final String placeholderColor;
    private final String placeholderUrl;
    private final String screenName;
    private final boolean shouldSkipPlaceholder;
    private final String verticalName;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\u0007J\u0017\u0010\f\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\u0007J\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0019\u0010\u0007J\u0017\u0010\u001b\u001a\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001b\u0010\u0007J\u0017\u0010\u001c\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001c\u0010\u0007J\u0017\u0010\u001f\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b!\u0010 J\r\u0010#\u001a\u00020\"¢\u0006\u0004\b#\u0010$R\u0016\u0010\u0006\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010%R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010%R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010%R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010%R\u0016\u0010\u000f\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010&R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010'R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010(R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010%R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010%R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010%R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010)R\u0018\u0010!\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010)¨\u0006*"}, d2 = {"Lcom/paytm/sprint/sdk/image/ImageConfig$Builder;", "", "<init>", "()V", "", "url", "imgUrl", "(Ljava/lang/String;)Lcom/paytm/sprint/sdk/image/ImageConfig$Builder;", SFMiYa.UTILITY_KEY_DESCRIPTION, "contentDescription", "name", "verticalName", "screenName", "", "skip", "shouldSkipPlaceholder", "(Z)Lcom/paytm/sprint/sdk/image/ImageConfig$Builder;", "Landroidx/compose/ui/layout/Lx1jI;", "scale", "contentScale", "(Landroidx/compose/ui/layout/Lx1jI;)Lcom/paytm/sprint/sdk/image/ImageConfig$Builder;", "Landroidx/compose/ui/graphics/CpUzy;", RFQ3AA8.GTM_KEY_PDP_MORE_SELLER_ACTION_TYPE_FILTER_VALUE, "colorFilter", "(Landroidx/compose/ui/graphics/CpUzy;)Lcom/paytm/sprint/sdk/image/ImageConfig$Builder;", "placeholderUrl", "color", "placeholderColor", "errorImageUrl", "", "resId", "placeholderAssetResId", "(Ljava/lang/Integer;)Lcom/paytm/sprint/sdk/image/ImageConfig$Builder;", "errorAssetResId", "Lcom/paytm/sprint/sdk/image/ImageConfig;", "build", "()Lcom/paytm/sprint/sdk/image/ImageConfig;", "Ljava/lang/String;", "Z", "Landroidx/compose/ui/layout/Lx1jI;", "Landroidx/compose/ui/graphics/CpUzy;", "Ljava/lang/Integer;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Builder {
        public static final int $stable = 8;
        private CpUzy colorFilter;
        private String contentDescription;
        private Lx1jI contentScale;
        private Integer errorAssetResId;
        private String errorImageUrl;
        private String imgUrl = "";
        private Integer placeholderAssetResId;
        private String placeholderColor;
        private String placeholderUrl;
        private String screenName;
        private boolean shouldSkipPlaceholder;
        private String verticalName;

        public final ImageConfig build() {
            return new ImageConfig(this.imgUrl, this.contentDescription, this.verticalName, this.screenName, this.shouldSkipPlaceholder, this.contentScale, this.colorFilter, this.placeholderUrl, this.placeholderColor, this.errorImageUrl, this.placeholderAssetResId, this.errorAssetResId, null);
        }

        public final Builder colorFilter(CpUzy filter) {
            this.colorFilter = filter;
            return this;
        }

        public final Builder contentDescription(String description) {
            this.contentDescription = description;
            return this;
        }

        public final Builder contentScale(Lx1jI scale) {
            this.contentScale = scale;
            return this;
        }

        public final Builder errorAssetResId(Integer resId) {
            this.errorAssetResId = resId;
            return this;
        }

        public final Builder errorImageUrl(String url) {
            this.errorImageUrl = url;
            return this;
        }

        public final Builder imgUrl(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.imgUrl = url;
            return this;
        }

        public final Builder placeholderAssetResId(Integer resId) {
            this.placeholderAssetResId = resId;
            return this;
        }

        public final Builder placeholderColor(String color) {
            this.placeholderColor = color;
            return this;
        }

        public final Builder placeholderUrl(String url) {
            this.placeholderUrl = url;
            return this;
        }

        public final Builder screenName(String name) {
            this.screenName = name;
            return this;
        }

        public final Builder shouldSkipPlaceholder(boolean skip) {
            this.shouldSkipPlaceholder = skip;
            return this;
        }

        public final Builder verticalName(String name) {
            this.verticalName = name;
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¨\u0006\u000b"}, d2 = {"Lcom/paytm/sprint/sdk/image/ImageConfig$Companion;", "", "<init>", "()V", "builder", "Lcom/paytm/sprint/sdk/image/ImageConfig$Builder;", "fromUrl", "Lcom/paytm/sprint/sdk/image/ImageConfig;", "url", "", "contentDescription", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ ImageConfig fromUrl$default(Companion companion, String str, String str2, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                str2 = null;
            }
            return companion.fromUrl(str, str2);
        }

        public final Builder builder() {
            return new Builder();
        }

        public final ImageConfig fromUrl(String url, String contentDescription) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new Builder().imgUrl(url).contentDescription(contentDescription).build();
        }

        private Companion() {
        }
    }

    public /* synthetic */ ImageConfig(String str, String str2, String str3, String str4, boolean z10, Lx1jI lx1jI, CpUzy cpUzy, String str5, String str6, String str7, Integer num, Integer num2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, z10, lx1jI, cpUzy, str5, str6, str7, num, num2);
    }

    public static /* synthetic */ ImageConfig copy$default(ImageConfig imageConfig, String str, String str2, String str3, String str4, boolean z10, Lx1jI lx1jI, CpUzy cpUzy, String str5, String str6, String str7, Integer num, Integer num2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = imageConfig.imgUrl;
        }
        if ((i10 & 2) != 0) {
            str2 = imageConfig.contentDescription;
        }
        if ((i10 & 4) != 0) {
            str3 = imageConfig.verticalName;
        }
        if ((i10 & 8) != 0) {
            str4 = imageConfig.screenName;
        }
        if ((i10 & 16) != 0) {
            z10 = imageConfig.shouldSkipPlaceholder;
        }
        if ((i10 & 32) != 0) {
            lx1jI = imageConfig.contentScale;
        }
        if ((i10 & 64) != 0) {
            cpUzy = imageConfig.colorFilter;
        }
        if ((i10 & 128) != 0) {
            str5 = imageConfig.placeholderUrl;
        }
        if ((i10 & 256) != 0) {
            str6 = imageConfig.placeholderColor;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            str7 = imageConfig.errorImageUrl;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            num = imageConfig.placeholderAssetResId;
        }
        if ((i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
            num2 = imageConfig.errorAssetResId;
        }
        Integer num3 = num;
        Integer num4 = num2;
        String str8 = str6;
        String str9 = str7;
        CpUzy cpUzy2 = cpUzy;
        String str10 = str5;
        boolean z11 = z10;
        Lx1jI lx1jI2 = lx1jI;
        return imageConfig.copy(str, str2, str3, str4, z11, lx1jI2, cpUzy2, str10, str8, str9, num3, num4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getImgUrl() {
        return this.imgUrl;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getErrorImageUrl() {
        return this.errorImageUrl;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Integer getPlaceholderAssetResId() {
        return this.placeholderAssetResId;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Integer getErrorAssetResId() {
        return this.errorAssetResId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVerticalName() {
        return this.verticalName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getScreenName() {
        return this.screenName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getShouldSkipPlaceholder() {
        return this.shouldSkipPlaceholder;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Lx1jI getContentScale() {
        return this.contentScale;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CpUzy getColorFilter() {
        return this.colorFilter;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPlaceholderUrl() {
        return this.placeholderUrl;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPlaceholderColor() {
        return this.placeholderColor;
    }

    public final ImageConfig copy(String imgUrl, String contentDescription, String verticalName, String screenName, boolean shouldSkipPlaceholder, Lx1jI contentScale, CpUzy colorFilter, String placeholderUrl, String placeholderColor, String errorImageUrl, Integer placeholderAssetResId, Integer errorAssetResId) {
        Intrinsics.checkNotNullParameter(imgUrl, "imgUrl");
        return new ImageConfig(imgUrl, contentDescription, verticalName, screenName, shouldSkipPlaceholder, contentScale, colorFilter, placeholderUrl, placeholderColor, errorImageUrl, placeholderAssetResId, errorAssetResId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageConfig)) {
            return false;
        }
        ImageConfig imageConfig = (ImageConfig) other;
        return Intrinsics.areEqual(this.imgUrl, imageConfig.imgUrl) && Intrinsics.areEqual(this.contentDescription, imageConfig.contentDescription) && Intrinsics.areEqual(this.verticalName, imageConfig.verticalName) && Intrinsics.areEqual(this.screenName, imageConfig.screenName) && this.shouldSkipPlaceholder == imageConfig.shouldSkipPlaceholder && Intrinsics.areEqual(this.contentScale, imageConfig.contentScale) && Intrinsics.areEqual(this.colorFilter, imageConfig.colorFilter) && Intrinsics.areEqual(this.placeholderUrl, imageConfig.placeholderUrl) && Intrinsics.areEqual(this.placeholderColor, imageConfig.placeholderColor) && Intrinsics.areEqual(this.errorImageUrl, imageConfig.errorImageUrl) && Intrinsics.areEqual(this.placeholderAssetResId, imageConfig.placeholderAssetResId) && Intrinsics.areEqual(this.errorAssetResId, imageConfig.errorAssetResId);
    }

    public final CpUzy getColorFilter() {
        return this.colorFilter;
    }

    public final String getContentDescription() {
        return this.contentDescription;
    }

    public final Lx1jI getContentScale() {
        return this.contentScale;
    }

    public final Integer getErrorAssetResId() {
        return this.errorAssetResId;
    }

    public final String getErrorImageUrl() {
        return this.errorImageUrl;
    }

    public final String getImgUrl() {
        return this.imgUrl;
    }

    public final Integer getPlaceholderAssetResId() {
        return this.placeholderAssetResId;
    }

    public final String getPlaceholderColor() {
        return this.placeholderColor;
    }

    public final String getPlaceholderUrl() {
        return this.placeholderUrl;
    }

    public final String getScreenName() {
        return this.screenName;
    }

    public final boolean getShouldSkipPlaceholder() {
        return this.shouldSkipPlaceholder;
    }

    public final String getVerticalName() {
        return this.verticalName;
    }

    public int hashCode() {
        int iHashCode = this.imgUrl.hashCode() * 31;
        String str = this.contentDescription;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.verticalName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.screenName;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + Boolean.hashCode(this.shouldSkipPlaceholder)) * 31;
        Lx1jI lx1jI = this.contentScale;
        int iHashCode5 = (iHashCode4 + (lx1jI == null ? 0 : lx1jI.hashCode())) * 31;
        CpUzy cpUzy = this.colorFilter;
        int iHashCode6 = (iHashCode5 + (cpUzy == null ? 0 : cpUzy.hashCode())) * 31;
        String str4 = this.placeholderUrl;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.placeholderColor;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.errorImageUrl;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.placeholderAssetResId;
        int iHashCode10 = (iHashCode9 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.errorAssetResId;
        return iHashCode10 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "ImageConfig(imgUrl=" + this.imgUrl + ", contentDescription=" + this.contentDescription + ", verticalName=" + this.verticalName + ", screenName=" + this.screenName + ", shouldSkipPlaceholder=" + this.shouldSkipPlaceholder + ", contentScale=" + this.contentScale + ", colorFilter=" + this.colorFilter + ", placeholderUrl=" + this.placeholderUrl + ", placeholderColor=" + this.placeholderColor + ", errorImageUrl=" + this.errorImageUrl + ", placeholderAssetResId=" + this.placeholderAssetResId + ", errorAssetResId=" + this.errorAssetResId + ")";
    }

    private ImageConfig(String str, String str2, String str3, String str4, boolean z10, Lx1jI lx1jI, CpUzy cpUzy, String str5, String str6, String str7, Integer num, Integer num2) {
        this.imgUrl = str;
        this.contentDescription = str2;
        this.verticalName = str3;
        this.screenName = str4;
        this.shouldSkipPlaceholder = z10;
        this.contentScale = lx1jI;
        this.colorFilter = cpUzy;
        this.placeholderUrl = str5;
        this.placeholderColor = str6;
        this.errorImageUrl = str7;
        this.placeholderAssetResId = num;
        this.errorAssetResId = num2;
    }

    public /* synthetic */ ImageConfig(String str, String str2, String str3, String str4, boolean z10, Lx1jI lx1jI, CpUzy cpUzy, String str5, String str6, String str7, Integer num, Integer num2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, z10, lx1jI, cpUzy, str5, str6, str7, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : num, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : num2);
    }
}
