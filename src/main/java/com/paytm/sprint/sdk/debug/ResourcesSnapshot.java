package com.paytm.sprint.sdk.debug;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.widgets.component.apprating.viewmodel.RatingViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\fHÆ\u0003JU\u0010\u001e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00172\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0018¨\u0006%"}, d2 = {"Lcom/paytm/sprint/sdk/debug/ResourcesSnapshot;", "", "colors", "", "Lcom/paytm/sprint/sdk/debug/ResourceTraceBuffer$ColorFailureEntry;", "fonts", "Lcom/paytm/sprint/sdk/debug/ResourceTraceBuffer$FontFailureEntry;", RatingViewModel.KEY_IMAGES, "Lcom/paytm/sprint/sdk/debug/ResourceTraceBuffer$ImageFailureEntry;", "lottie", "Lcom/paytm/sprint/sdk/debug/ResourceTraceBuffer$LottieEntry;", "chrome", "Lcom/paytm/sprint/sdk/debug/ResourceTraceBuffer$ChromeEntry;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/paytm/sprint/sdk/debug/ResourceTraceBuffer$ChromeEntry;)V", "getColors", "()Ljava/util/List;", "getFonts", "getImages", "getLottie", "getChrome", "()Lcom/paytm/sprint/sdk/debug/ResourceTraceBuffer$ChromeEntry;", "isEmpty", "", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ResourcesSnapshot {
    public static final int $stable = 8;
    private final ResourceTraceBuffer.ChromeEntry chrome;
    private final List<ResourceTraceBuffer.ColorFailureEntry> colors;
    private final List<ResourceTraceBuffer.FontFailureEntry> fonts;
    private final List<ResourceTraceBuffer.ImageFailureEntry> images;
    private final List<ResourceTraceBuffer.LottieEntry> lottie;

    public ResourcesSnapshot(List<ResourceTraceBuffer.ColorFailureEntry> colors, List<ResourceTraceBuffer.FontFailureEntry> fonts, List<ResourceTraceBuffer.ImageFailureEntry> images, List<ResourceTraceBuffer.LottieEntry> lottie, ResourceTraceBuffer.ChromeEntry chromeEntry) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(fonts, "fonts");
        Intrinsics.checkNotNullParameter(images, "images");
        Intrinsics.checkNotNullParameter(lottie, "lottie");
        this.colors = colors;
        this.fonts = fonts;
        this.images = images;
        this.lottie = lottie;
        this.chrome = chromeEntry;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ResourcesSnapshot copy$default(ResourcesSnapshot resourcesSnapshot, List list, List list2, List list3, List list4, ResourceTraceBuffer.ChromeEntry chromeEntry, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = resourcesSnapshot.colors;
        }
        if ((i10 & 2) != 0) {
            list2 = resourcesSnapshot.fonts;
        }
        if ((i10 & 4) != 0) {
            list3 = resourcesSnapshot.images;
        }
        if ((i10 & 8) != 0) {
            list4 = resourcesSnapshot.lottie;
        }
        if ((i10 & 16) != 0) {
            chromeEntry = resourcesSnapshot.chrome;
        }
        ResourceTraceBuffer.ChromeEntry chromeEntry2 = chromeEntry;
        List list5 = list3;
        return resourcesSnapshot.copy(list, list2, list5, list4, chromeEntry2);
    }

    public final List<ResourceTraceBuffer.ColorFailureEntry> component1() {
        return this.colors;
    }

    public final List<ResourceTraceBuffer.FontFailureEntry> component2() {
        return this.fonts;
    }

    public final List<ResourceTraceBuffer.ImageFailureEntry> component3() {
        return this.images;
    }

    public final List<ResourceTraceBuffer.LottieEntry> component4() {
        return this.lottie;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ResourceTraceBuffer.ChromeEntry getChrome() {
        return this.chrome;
    }

    public final ResourcesSnapshot copy(List<ResourceTraceBuffer.ColorFailureEntry> colors, List<ResourceTraceBuffer.FontFailureEntry> fonts, List<ResourceTraceBuffer.ImageFailureEntry> images, List<ResourceTraceBuffer.LottieEntry> lottie, ResourceTraceBuffer.ChromeEntry chrome) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(fonts, "fonts");
        Intrinsics.checkNotNullParameter(images, "images");
        Intrinsics.checkNotNullParameter(lottie, "lottie");
        return new ResourcesSnapshot(colors, fonts, images, lottie, chrome);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResourcesSnapshot)) {
            return false;
        }
        ResourcesSnapshot resourcesSnapshot = (ResourcesSnapshot) other;
        return Intrinsics.areEqual(this.colors, resourcesSnapshot.colors) && Intrinsics.areEqual(this.fonts, resourcesSnapshot.fonts) && Intrinsics.areEqual(this.images, resourcesSnapshot.images) && Intrinsics.areEqual(this.lottie, resourcesSnapshot.lottie) && Intrinsics.areEqual(this.chrome, resourcesSnapshot.chrome);
    }

    public final ResourceTraceBuffer.ChromeEntry getChrome() {
        return this.chrome;
    }

    public final List<ResourceTraceBuffer.ColorFailureEntry> getColors() {
        return this.colors;
    }

    public final List<ResourceTraceBuffer.FontFailureEntry> getFonts() {
        return this.fonts;
    }

    public final List<ResourceTraceBuffer.ImageFailureEntry> getImages() {
        return this.images;
    }

    public final List<ResourceTraceBuffer.LottieEntry> getLottie() {
        return this.lottie;
    }

    public int hashCode() {
        int iHashCode = ((((((this.colors.hashCode() * 31) + this.fonts.hashCode()) * 31) + this.images.hashCode()) * 31) + this.lottie.hashCode()) * 31;
        ResourceTraceBuffer.ChromeEntry chromeEntry = this.chrome;
        return iHashCode + (chromeEntry == null ? 0 : chromeEntry.hashCode());
    }

    public final boolean isEmpty() {
        return this.colors.isEmpty() && this.fonts.isEmpty() && this.images.isEmpty() && this.lottie.isEmpty();
    }

    public String toString() {
        return "ResourcesSnapshot(colors=" + this.colors + ", fonts=" + this.fonts + ", images=" + this.images + ", lottie=" + this.lottie + ", chrome=" + this.chrome + ")";
    }
}
