package com.paytm.sprint.sdk.debug;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import kotlinx.coroutines.flow.Lx1jI;
import net.one97.paytm.auth.OAuthDataProviderImpl;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001:\u0005=>?@AB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ%\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\rJ-\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\rJ\u0015\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001b¢\u0006\u0004\b \u0010\u001eJ\u0013\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u001b¢\u0006\u0004\b\"\u0010\u001eJ\u0013\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u001b¢\u0006\u0004\b$\u0010\u001eJ\u000f\u0010%\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u000b¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010+R\u001c\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u001c\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010-R\u001c\u0010/\u001a\b\u0012\u0004\u0012\u00020!0\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010-R\u001c\u00100\u001a\b\u0012\u0004\u0012\u00020#0\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\t038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u001d\u00107\u001a\b\u0012\u0004\u0012\u00020\t068\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0011\u0010<\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b;\u0010+¨\u0006B"}, d2 = {"Lcom/paytm/sprint/sdk/debug/ResourceTraceBuffer;", "", "", "capacity", "<init>", "(I)V", "", "rawCandidate", "reason", "", "timestampMs", "", "addColorFailure", "(Ljava/lang/String;Ljava/lang/String;J)V", "requestedName", "addFontFailure", SFMiYa.KEY_CONTACT_IMAGEURL, "fallbackType", "addImageFailure", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "assetSrc", "kind", "addLottieEntry", "Lcom/paytm/sprint/sdk/debug/ResourceTraceBuffer$ChromeEntry;", "entry", "setChrome", "(Lcom/paytm/sprint/sdk/debug/ResourceTraceBuffer$ChromeEntry;)V", "", "Lcom/paytm/sprint/sdk/debug/ResourceTraceBuffer$ColorFailureEntry;", "snapshotColors", "()Ljava/util/List;", "Lcom/paytm/sprint/sdk/debug/ResourceTraceBuffer$FontFailureEntry;", "snapshotFonts", "Lcom/paytm/sprint/sdk/debug/ResourceTraceBuffer$ImageFailureEntry;", "snapshotImages", "Lcom/paytm/sprint/sdk/debug/ResourceTraceBuffer$LottieEntry;", "snapshotLottie", "snapshotChrome", "()Lcom/paytm/sprint/sdk/debug/ResourceTraceBuffer$ChromeEntry;", "clear", "()V", "I", "getCapacity", "()I", "colorList", "Ljava/util/List;", "fontList", "imageList", "lottieList", "_chrome", "Lcom/paytm/sprint/sdk/debug/ResourceTraceBuffer$ChromeEntry;", "Lkotlinx/coroutines/flow/ItX6BnZf;", "_version", "Lkotlinx/coroutines/flow/ItX6BnZf;", "Lkotlinx/coroutines/flow/CWlPQz9u;", "version", "Lkotlinx/coroutines/flow/CWlPQz9u;", "getVersion", "()Lkotlinx/coroutines/flow/CWlPQz9u;", "getSize", "size", "ColorFailureEntry", "FontFailureEntry", "ImageFailureEntry", "LottieEntry", "ChromeEntry", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ResourceTraceBuffer {
    public static final int $stable = 8;
    private volatile ChromeEntry _chrome;
    private final ItX6BnZf _version;
    private final int capacity;
    private volatile List<ColorFailureEntry> colorList;
    private volatile List<FontFailureEntry> fontList;
    private volatile List<ImageFailureEntry> imageList;
    private volatile List<LottieEntry> lottieList;
    private final CWlPQz9u version;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/paytm/sprint/sdk/debug/ResourceTraceBuffer$ChromeEntry;", "", "pageBackground", "", "source", OAuthDataProviderImpl.IS_DARK_MODE, "", "isDarkModeSource", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getPageBackground", "()Ljava/lang/String;", "getSource", "()Z", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "Companion", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ChromeEntry {
        public static final int $stable = 0;
        public static final String DARK_MODE_DEFAULT = "default(false)";
        public static final String DARK_MODE_FROM_COLOR_DELEGATE = "colorDelegate";
        public static final String SOURCE_NONE = "none";
        private final boolean isDarkMode;
        private final String isDarkModeSource;
        private final String pageBackground;
        private final String source;

        public ChromeEntry(String str, String source, boolean z10, String isDarkModeSource) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(isDarkModeSource, "isDarkModeSource");
            this.pageBackground = str;
            this.source = source;
            this.isDarkMode = z10;
            this.isDarkModeSource = isDarkModeSource;
        }

        public static /* synthetic */ ChromeEntry copy$default(ChromeEntry chromeEntry, String str, String str2, boolean z10, String str3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = chromeEntry.pageBackground;
            }
            if ((i10 & 2) != 0) {
                str2 = chromeEntry.source;
            }
            if ((i10 & 4) != 0) {
                z10 = chromeEntry.isDarkMode;
            }
            if ((i10 & 8) != 0) {
                str3 = chromeEntry.isDarkModeSource;
            }
            return chromeEntry.copy(str, str2, z10, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPageBackground() {
            return this.pageBackground;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSource() {
            return this.source;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsDarkMode() {
            return this.isDarkMode;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getIsDarkModeSource() {
            return this.isDarkModeSource;
        }

        public final ChromeEntry copy(String pageBackground, String source, boolean isDarkMode, String isDarkModeSource) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(isDarkModeSource, "isDarkModeSource");
            return new ChromeEntry(pageBackground, source, isDarkMode, isDarkModeSource);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChromeEntry)) {
                return false;
            }
            ChromeEntry chromeEntry = (ChromeEntry) other;
            return Intrinsics.areEqual(this.pageBackground, chromeEntry.pageBackground) && Intrinsics.areEqual(this.source, chromeEntry.source) && this.isDarkMode == chromeEntry.isDarkMode && Intrinsics.areEqual(this.isDarkModeSource, chromeEntry.isDarkModeSource);
        }

        public final String getPageBackground() {
            return this.pageBackground;
        }

        public final String getSource() {
            return this.source;
        }

        public int hashCode() {
            String str = this.pageBackground;
            return ((((((str == null ? 0 : str.hashCode()) * 31) + this.source.hashCode()) * 31) + Boolean.hashCode(this.isDarkMode)) * 31) + this.isDarkModeSource.hashCode();
        }

        public final boolean isDarkMode() {
            return this.isDarkMode;
        }

        public final String isDarkModeSource() {
            return this.isDarkModeSource;
        }

        public String toString() {
            return "ChromeEntry(pageBackground=" + this.pageBackground + ", source=" + this.source + ", isDarkMode=" + this.isDarkMode + ", isDarkModeSource=" + this.isDarkModeSource + ")";
        }
    }

    public ResourceTraceBuffer() {
        this(0, 1, null);
    }

    public final void addColorFailure(String rawCandidate, String reason, long timestampMs) {
        Pair pair;
        Intrinsics.checkNotNullParameter(rawCandidate, "rawCandidate");
        Intrinsics.checkNotNullParameter(reason, "reason");
        List<ColorFailureEntry> listDropLast = this.colorList;
        int i10 = this.capacity;
        Iterator<ColorFailureEntry> it2 = listDropLast.iterator();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i12 = -1;
                break;
            }
            ColorFailureEntry next = it2.next();
            if (Intrinsics.areEqual(next.getRawCandidate(), rawCandidate) && Intrinsics.areEqual(next.getReason(), reason)) {
                break;
            } else {
                i12++;
            }
        }
        if (i12 >= 0) {
            ColorFailureEntry colorFailureEntry = listDropLast.get(i12);
            List listListOf = CollectionsKt.listOf(ColorFailureEntry.copy$default(colorFailureEntry, null, null, colorFailureEntry.getCount() + 1, timestampMs, 3, null));
            ArrayList arrayList = new ArrayList();
            for (Object obj : listDropLast) {
                int i13 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (i11 != i12) {
                    arrayList.add(obj);
                }
                i11 = i13;
            }
            pair = TuplesKt.to(CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList), Boolean.FALSE);
        } else {
            if (listDropLast.size() >= i10) {
                listDropLast = CollectionsKt.dropLast(listDropLast, 1);
            }
            pair = TuplesKt.to(CollectionsKt.plus((Collection) CollectionsKt.listOf(new ColorFailureEntry(rawCandidate, reason, 1, timestampMs)), (Iterable) listDropLast), Boolean.TRUE);
        }
        List<ColorFailureEntry> list = (List) pair.component1();
        boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
        this.colorList = list;
        if (zBooleanValue) {
            ItX6BnZf itX6BnZf = this._version;
            itX6BnZf.setValue(Long.valueOf(((Number) itX6BnZf.getValue()).longValue() + 1));
        }
    }

    public final void addFontFailure(String requestedName, String reason, long timestampMs) {
        Pair pair;
        Intrinsics.checkNotNullParameter(requestedName, "requestedName");
        Intrinsics.checkNotNullParameter(reason, "reason");
        List<FontFailureEntry> listDropLast = this.fontList;
        int i10 = this.capacity;
        Iterator<FontFailureEntry> it2 = listDropLast.iterator();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i12 = -1;
                break;
            }
            FontFailureEntry next = it2.next();
            if (Intrinsics.areEqual(next.getRequestedName(), requestedName) && Intrinsics.areEqual(next.getReason(), reason)) {
                break;
            } else {
                i12++;
            }
        }
        if (i12 >= 0) {
            FontFailureEntry fontFailureEntry = listDropLast.get(i12);
            List listListOf = CollectionsKt.listOf(FontFailureEntry.copy$default(fontFailureEntry, null, null, fontFailureEntry.getCount() + 1, timestampMs, 3, null));
            ArrayList arrayList = new ArrayList();
            for (Object obj : listDropLast) {
                int i13 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (i11 != i12) {
                    arrayList.add(obj);
                }
                i11 = i13;
            }
            pair = TuplesKt.to(CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList), Boolean.FALSE);
        } else {
            if (listDropLast.size() >= i10) {
                listDropLast = CollectionsKt.dropLast(listDropLast, 1);
            }
            pair = TuplesKt.to(CollectionsKt.plus((Collection) CollectionsKt.listOf(new FontFailureEntry(requestedName, reason, 1, timestampMs)), (Iterable) listDropLast), Boolean.TRUE);
        }
        List<FontFailureEntry> list = (List) pair.component1();
        boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
        this.fontList = list;
        if (zBooleanValue) {
            ItX6BnZf itX6BnZf = this._version;
            itX6BnZf.setValue(Long.valueOf(((Number) itX6BnZf.getValue()).longValue() + 1));
        }
    }

    public final void addImageFailure(String imageUrl, String fallbackType, String reason, long timestampMs) {
        Pair pair;
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(fallbackType, "fallbackType");
        Intrinsics.checkNotNullParameter(reason, "reason");
        List<ImageFailureEntry> listDropLast = this.imageList;
        int i10 = this.capacity;
        Iterator<ImageFailureEntry> it2 = listDropLast.iterator();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i12 = -1;
                break;
            }
            ImageFailureEntry next = it2.next();
            if (Intrinsics.areEqual(next.getImageUrl(), imageUrl) && Intrinsics.areEqual(next.getFallbackType(), fallbackType) && Intrinsics.areEqual(next.getReason(), reason)) {
                break;
            } else {
                i12++;
            }
        }
        if (i12 >= 0) {
            ImageFailureEntry imageFailureEntry = listDropLast.get(i12);
            List listListOf = CollectionsKt.listOf(ImageFailureEntry.copy$default(imageFailureEntry, null, null, null, imageFailureEntry.getCount() + 1, timestampMs, 7, null));
            ArrayList arrayList = new ArrayList();
            for (Object obj : listDropLast) {
                int i13 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (i11 != i12) {
                    arrayList.add(obj);
                }
                i11 = i13;
            }
            pair = TuplesKt.to(CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList), Boolean.FALSE);
        } else {
            if (listDropLast.size() >= i10) {
                listDropLast = CollectionsKt.dropLast(listDropLast, 1);
            }
            pair = TuplesKt.to(CollectionsKt.plus((Collection) CollectionsKt.listOf(new ImageFailureEntry(imageUrl, fallbackType, reason, 1, timestampMs)), (Iterable) listDropLast), Boolean.TRUE);
        }
        List<ImageFailureEntry> list = (List) pair.component1();
        boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
        this.imageList = list;
        if (zBooleanValue) {
            ItX6BnZf itX6BnZf = this._version;
            itX6BnZf.setValue(Long.valueOf(((Number) itX6BnZf.getValue()).longValue() + 1));
        }
    }

    public final void addLottieEntry(String assetSrc, String kind, long timestampMs) {
        Pair pair;
        Intrinsics.checkNotNullParameter(assetSrc, "assetSrc");
        Intrinsics.checkNotNullParameter(kind, "kind");
        List<LottieEntry> listDropLast = this.lottieList;
        int i10 = this.capacity;
        Iterator<LottieEntry> it2 = listDropLast.iterator();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i12 = -1;
                break;
            }
            LottieEntry next = it2.next();
            if (Intrinsics.areEqual(next.getAssetSrc(), assetSrc) && Intrinsics.areEqual(next.getKind(), kind)) {
                break;
            } else {
                i12++;
            }
        }
        if (i12 >= 0) {
            LottieEntry lottieEntry = listDropLast.get(i12);
            List listListOf = CollectionsKt.listOf(LottieEntry.copy$default(lottieEntry, null, null, lottieEntry.getCount() + 1, timestampMs, 3, null));
            ArrayList arrayList = new ArrayList();
            for (Object obj : listDropLast) {
                int i13 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (i11 != i12) {
                    arrayList.add(obj);
                }
                i11 = i13;
            }
            pair = TuplesKt.to(CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList), Boolean.FALSE);
        } else {
            if (listDropLast.size() >= i10) {
                listDropLast = CollectionsKt.dropLast(listDropLast, 1);
            }
            pair = TuplesKt.to(CollectionsKt.plus((Collection) CollectionsKt.listOf(new LottieEntry(assetSrc, kind, 1, timestampMs)), (Iterable) listDropLast), Boolean.TRUE);
        }
        List<LottieEntry> list = (List) pair.component1();
        boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
        this.lottieList = list;
        if (zBooleanValue) {
            ItX6BnZf itX6BnZf = this._version;
            itX6BnZf.setValue(Long.valueOf(((Number) itX6BnZf.getValue()).longValue() + 1));
        }
    }

    public final void clear() {
        if (getSize() == 0 && this._chrome == null) {
            return;
        }
        this.colorList = CollectionsKt.emptyList();
        this.fontList = CollectionsKt.emptyList();
        this.imageList = CollectionsKt.emptyList();
        this.lottieList = CollectionsKt.emptyList();
        this._chrome = null;
        ItX6BnZf itX6BnZf = this._version;
        itX6BnZf.setValue(Long.valueOf(((Number) itX6BnZf.getValue()).longValue() + 1));
    }

    public final int getCapacity() {
        return this.capacity;
    }

    public final int getSize() {
        return this.colorList.size() + this.fontList.size() + this.imageList.size() + this.lottieList.size();
    }

    public final CWlPQz9u getVersion() {
        return this.version;
    }

    public final void setChrome(ChromeEntry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        if (Intrinsics.areEqual(this._chrome, entry)) {
            return;
        }
        this._chrome = entry;
        ItX6BnZf itX6BnZf = this._version;
        itX6BnZf.setValue(Long.valueOf(((Number) itX6BnZf.getValue()).longValue() + 1));
    }

    /* JADX INFO: renamed from: snapshotChrome, reason: from getter */
    public final ChromeEntry get_chrome() {
        return this._chrome;
    }

    public final List<ColorFailureEntry> snapshotColors() {
        return this.colorList;
    }

    public final List<FontFailureEntry> snapshotFonts() {
        return this.fontList;
    }

    public final List<ImageFailureEntry> snapshotImages() {
        return this.imageList;
    }

    public final List<LottieEntry> snapshotLottie() {
        return this.lottieList;
    }

    public ResourceTraceBuffer(int i10) {
        this.capacity = i10;
        this.colorList = CollectionsKt.emptyList();
        this.fontList = CollectionsKt.emptyList();
        this.imageList = CollectionsKt.emptyList();
        this.lottieList = CollectionsKt.emptyList();
        ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(0L);
        this._version = itX6BnZfEszJ2B0a;
        this.version = Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a);
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/paytm/sprint/sdk/debug/ResourceTraceBuffer$ColorFailureEntry;", "", "rawCandidate", "", "reason", "count", "", "timestampMs", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;IJ)V", "getRawCandidate", "()Ljava/lang/String;", "getReason", "getCount", "()I", "getTimestampMs", "()J", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ColorFailureEntry {
        public static final int $stable = 0;
        private final int count;
        private final String rawCandidate;
        private final String reason;
        private final long timestampMs;

        public ColorFailureEntry(String rawCandidate, String reason, int i10, long j10) {
            Intrinsics.checkNotNullParameter(rawCandidate, "rawCandidate");
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.rawCandidate = rawCandidate;
            this.reason = reason;
            this.count = i10;
            this.timestampMs = j10;
        }

        public static /* synthetic */ ColorFailureEntry copy$default(ColorFailureEntry colorFailureEntry, String str, String str2, int i10, long j10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = colorFailureEntry.rawCandidate;
            }
            if ((i11 & 2) != 0) {
                str2 = colorFailureEntry.reason;
            }
            if ((i11 & 4) != 0) {
                i10 = colorFailureEntry.count;
            }
            if ((i11 & 8) != 0) {
                j10 = colorFailureEntry.timestampMs;
            }
            int i12 = i10;
            return colorFailureEntry.copy(str, str2, i12, j10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getRawCandidate() {
            return this.rawCandidate;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getCount() {
            return this.count;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getTimestampMs() {
            return this.timestampMs;
        }

        public final ColorFailureEntry copy(String rawCandidate, String reason, int count, long timestampMs) {
            Intrinsics.checkNotNullParameter(rawCandidate, "rawCandidate");
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new ColorFailureEntry(rawCandidate, reason, count, timestampMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ColorFailureEntry)) {
                return false;
            }
            ColorFailureEntry colorFailureEntry = (ColorFailureEntry) other;
            return Intrinsics.areEqual(this.rawCandidate, colorFailureEntry.rawCandidate) && Intrinsics.areEqual(this.reason, colorFailureEntry.reason) && this.count == colorFailureEntry.count && this.timestampMs == colorFailureEntry.timestampMs;
        }

        public final int getCount() {
            return this.count;
        }

        public final String getRawCandidate() {
            return this.rawCandidate;
        }

        public final String getReason() {
            return this.reason;
        }

        public final long getTimestampMs() {
            return this.timestampMs;
        }

        public int hashCode() {
            return (((((this.rawCandidate.hashCode() * 31) + this.reason.hashCode()) * 31) + Integer.hashCode(this.count)) * 31) + Long.hashCode(this.timestampMs);
        }

        public String toString() {
            return "ColorFailureEntry(rawCandidate=" + this.rawCandidate + ", reason=" + this.reason + ", count=" + this.count + ", timestampMs=" + this.timestampMs + ")";
        }

        public /* synthetic */ ColorFailureEntry(String str, String str2, int i10, long j10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i11 & 4) != 0 ? 1 : i10, j10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/paytm/sprint/sdk/debug/ResourceTraceBuffer$FontFailureEntry;", "", "requestedName", "", "reason", "count", "", "timestampMs", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;IJ)V", "getRequestedName", "()Ljava/lang/String;", "getReason", "getCount", "()I", "getTimestampMs", "()J", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class FontFailureEntry {
        public static final int $stable = 0;
        private final int count;
        private final String reason;
        private final String requestedName;
        private final long timestampMs;

        public FontFailureEntry(String requestedName, String reason, int i10, long j10) {
            Intrinsics.checkNotNullParameter(requestedName, "requestedName");
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.requestedName = requestedName;
            this.reason = reason;
            this.count = i10;
            this.timestampMs = j10;
        }

        public static /* synthetic */ FontFailureEntry copy$default(FontFailureEntry fontFailureEntry, String str, String str2, int i10, long j10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = fontFailureEntry.requestedName;
            }
            if ((i11 & 2) != 0) {
                str2 = fontFailureEntry.reason;
            }
            if ((i11 & 4) != 0) {
                i10 = fontFailureEntry.count;
            }
            if ((i11 & 8) != 0) {
                j10 = fontFailureEntry.timestampMs;
            }
            int i12 = i10;
            return fontFailureEntry.copy(str, str2, i12, j10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getRequestedName() {
            return this.requestedName;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getCount() {
            return this.count;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getTimestampMs() {
            return this.timestampMs;
        }

        public final FontFailureEntry copy(String requestedName, String reason, int count, long timestampMs) {
            Intrinsics.checkNotNullParameter(requestedName, "requestedName");
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new FontFailureEntry(requestedName, reason, count, timestampMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FontFailureEntry)) {
                return false;
            }
            FontFailureEntry fontFailureEntry = (FontFailureEntry) other;
            return Intrinsics.areEqual(this.requestedName, fontFailureEntry.requestedName) && Intrinsics.areEqual(this.reason, fontFailureEntry.reason) && this.count == fontFailureEntry.count && this.timestampMs == fontFailureEntry.timestampMs;
        }

        public final int getCount() {
            return this.count;
        }

        public final String getReason() {
            return this.reason;
        }

        public final String getRequestedName() {
            return this.requestedName;
        }

        public final long getTimestampMs() {
            return this.timestampMs;
        }

        public int hashCode() {
            return (((((this.requestedName.hashCode() * 31) + this.reason.hashCode()) * 31) + Integer.hashCode(this.count)) * 31) + Long.hashCode(this.timestampMs);
        }

        public String toString() {
            return "FontFailureEntry(requestedName=" + this.requestedName + ", reason=" + this.reason + ", count=" + this.count + ", timestampMs=" + this.timestampMs + ")";
        }

        public /* synthetic */ FontFailureEntry(String str, String str2, int i10, long j10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i11 & 4) != 0 ? 1 : i10, j10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/paytm/sprint/sdk/debug/ResourceTraceBuffer$LottieEntry;", "", "assetSrc", "", "kind", "count", "", "timestampMs", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;IJ)V", "getAssetSrc", "()Ljava/lang/String;", "getKind", "getCount", "()I", "getTimestampMs", "()J", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class LottieEntry {
        public static final int $stable = 0;
        private final String assetSrc;
        private final int count;
        private final String kind;
        private final long timestampMs;

        public LottieEntry(String assetSrc, String kind, int i10, long j10) {
            Intrinsics.checkNotNullParameter(assetSrc, "assetSrc");
            Intrinsics.checkNotNullParameter(kind, "kind");
            this.assetSrc = assetSrc;
            this.kind = kind;
            this.count = i10;
            this.timestampMs = j10;
        }

        public static /* synthetic */ LottieEntry copy$default(LottieEntry lottieEntry, String str, String str2, int i10, long j10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = lottieEntry.assetSrc;
            }
            if ((i11 & 2) != 0) {
                str2 = lottieEntry.kind;
            }
            if ((i11 & 4) != 0) {
                i10 = lottieEntry.count;
            }
            if ((i11 & 8) != 0) {
                j10 = lottieEntry.timestampMs;
            }
            int i12 = i10;
            return lottieEntry.copy(str, str2, i12, j10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAssetSrc() {
            return this.assetSrc;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getKind() {
            return this.kind;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getCount() {
            return this.count;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getTimestampMs() {
            return this.timestampMs;
        }

        public final LottieEntry copy(String assetSrc, String kind, int count, long timestampMs) {
            Intrinsics.checkNotNullParameter(assetSrc, "assetSrc");
            Intrinsics.checkNotNullParameter(kind, "kind");
            return new LottieEntry(assetSrc, kind, count, timestampMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LottieEntry)) {
                return false;
            }
            LottieEntry lottieEntry = (LottieEntry) other;
            return Intrinsics.areEqual(this.assetSrc, lottieEntry.assetSrc) && Intrinsics.areEqual(this.kind, lottieEntry.kind) && this.count == lottieEntry.count && this.timestampMs == lottieEntry.timestampMs;
        }

        public final String getAssetSrc() {
            return this.assetSrc;
        }

        public final int getCount() {
            return this.count;
        }

        public final String getKind() {
            return this.kind;
        }

        public final long getTimestampMs() {
            return this.timestampMs;
        }

        public int hashCode() {
            return (((((this.assetSrc.hashCode() * 31) + this.kind.hashCode()) * 31) + Integer.hashCode(this.count)) * 31) + Long.hashCode(this.timestampMs);
        }

        public String toString() {
            return "LottieEntry(assetSrc=" + this.assetSrc + ", kind=" + this.kind + ", count=" + this.count + ", timestampMs=" + this.timestampMs + ")";
        }

        public /* synthetic */ LottieEntry(String str, String str2, int i10, long j10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i11 & 4) != 0 ? 1 : i10, j10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/paytm/sprint/sdk/debug/ResourceTraceBuffer$ImageFailureEntry;", "", SFMiYa.KEY_CONTACT_IMAGEURL, "", "fallbackType", "reason", "count", "", "timestampMs", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJ)V", "getImageUrl", "()Ljava/lang/String;", "getFallbackType", "getReason", "getCount", "()I", "getTimestampMs", "()J", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ImageFailureEntry {
        public static final int $stable = 0;
        private final int count;
        private final String fallbackType;
        private final String imageUrl;
        private final String reason;
        private final long timestampMs;

        public ImageFailureEntry(String imageUrl, String fallbackType, String reason, int i10, long j10) {
            Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
            Intrinsics.checkNotNullParameter(fallbackType, "fallbackType");
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.imageUrl = imageUrl;
            this.fallbackType = fallbackType;
            this.reason = reason;
            this.count = i10;
            this.timestampMs = j10;
        }

        public static /* synthetic */ ImageFailureEntry copy$default(ImageFailureEntry imageFailureEntry, String str, String str2, String str3, int i10, long j10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = imageFailureEntry.imageUrl;
            }
            if ((i11 & 2) != 0) {
                str2 = imageFailureEntry.fallbackType;
            }
            if ((i11 & 4) != 0) {
                str3 = imageFailureEntry.reason;
            }
            if ((i11 & 8) != 0) {
                i10 = imageFailureEntry.count;
            }
            if ((i11 & 16) != 0) {
                j10 = imageFailureEntry.timestampMs;
            }
            long j11 = j10;
            return imageFailureEntry.copy(str, str2, str3, i10, j11);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getImageUrl() {
            return this.imageUrl;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getFallbackType() {
            return this.fallbackType;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getCount() {
            return this.count;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final long getTimestampMs() {
            return this.timestampMs;
        }

        public final ImageFailureEntry copy(String imageUrl, String fallbackType, String reason, int count, long timestampMs) {
            Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
            Intrinsics.checkNotNullParameter(fallbackType, "fallbackType");
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new ImageFailureEntry(imageUrl, fallbackType, reason, count, timestampMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ImageFailureEntry)) {
                return false;
            }
            ImageFailureEntry imageFailureEntry = (ImageFailureEntry) other;
            return Intrinsics.areEqual(this.imageUrl, imageFailureEntry.imageUrl) && Intrinsics.areEqual(this.fallbackType, imageFailureEntry.fallbackType) && Intrinsics.areEqual(this.reason, imageFailureEntry.reason) && this.count == imageFailureEntry.count && this.timestampMs == imageFailureEntry.timestampMs;
        }

        public final int getCount() {
            return this.count;
        }

        public final String getFallbackType() {
            return this.fallbackType;
        }

        public final String getImageUrl() {
            return this.imageUrl;
        }

        public final String getReason() {
            return this.reason;
        }

        public final long getTimestampMs() {
            return this.timestampMs;
        }

        public int hashCode() {
            return (((((((this.imageUrl.hashCode() * 31) + this.fallbackType.hashCode()) * 31) + this.reason.hashCode()) * 31) + Integer.hashCode(this.count)) * 31) + Long.hashCode(this.timestampMs);
        }

        public String toString() {
            return "ImageFailureEntry(imageUrl=" + this.imageUrl + ", fallbackType=" + this.fallbackType + ", reason=" + this.reason + ", count=" + this.count + ", timestampMs=" + this.timestampMs + ")";
        }

        public /* synthetic */ ImageFailureEntry(String str, String str2, String str3, int i10, long j10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, (i11 & 8) != 0 ? 1 : i10, j10);
        }
    }

    public /* synthetic */ ResourceTraceBuffer(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 60 : i10);
    }
}
