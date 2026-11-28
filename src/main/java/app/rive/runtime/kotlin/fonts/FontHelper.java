package app.rive.runtime.kotlin.fonts;

import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lapp/rive/runtime/kotlin/fonts/FontHelper;", "", "()V", "Companion", "kotlin_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class FontHelper {
    public static final int $stable = 0;
    private static final String TAG = "FontHelper";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AtomicReference<Map<String, Fonts.Family>> familiesMapCache = new AtomicReference<>(null);
    private static final AtomicReference<List<Fonts.Family>> familiesListCache = new AtomicReference<>(null);

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J8\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004H\u0002J\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002J(\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\n2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\nH\u0002J+\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u0019H\u0000¢\u0006\u0002\b\u001aJ1\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\n2\b\b\u0002\u0010\u0018\u001a\u00020\u0019H\u0000¢\u0006\u0002\b\u001aJ\u0014\u0010\u001b\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\u0014\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u0019J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u001d2\u0006\u0010 \u001a\u00020\u0010J\u0010\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010 \u001a\u00020\u0010J\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0014\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\nH\u0007J\u0013\u0010%\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0000¢\u0006\u0002\b&J\u0019\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\nH\u0000¢\u0006\u0002\b(J:\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\b0+2\b\u0010,\u001a\u0004\u0018\u00010\u00042\b\u0010-\u001a\u0004\u0018\u00010\u00122\b\u0010.\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010/\u001a\u00020\fH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\n0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lapp/rive/runtime/kotlin/fonts/FontHelper$Companion;", "", "()V", RkpDetection.RKP_TAG, "", "familiesListCache", "Ljava/util/concurrent/atomic/AtomicReference;", "", "Lapp/rive/runtime/kotlin/fonts/Fonts$Family;", "familiesMapCache", "", "filterFamilies", "", "families", "resultSet", "", "Lapp/rive/runtime/kotlin/fonts/Fonts$Font;", "weight", "Lapp/rive/runtime/kotlin/fonts/Fonts$Weight;", "style", "filterNonExistingFonts", "fontFamilies", "findMatches", "fontFamiliesList", "opts", "Lapp/rive/runtime/kotlin/fonts/Fonts$FontOpts;", "findMatches$kotlin_release", "getFallbackFont", "getFallbackFontBytes", "", "getFallbackFonts", "getFontBytes", "font", "getFontFile", "Ljava/io/File;", "getSystemFontList", "getSystemFonts", "loadFontList", "loadFontList$kotlin_release", "loadFonts", "loadFonts$kotlin_release", "processMatchingFamilies", "matchingFamiliesSequence", "Lkotlin/sequences/Sequence;", "requestedLang", "requestedWeight", "requestedStyle", "resetForTesting", "kotlin_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void filterFamilies(List<Fonts.Family> families, Set<Fonts.Font> resultSet, Fonts.Weight weight, String style) {
            Sequence<Fonts.Font> sequenceEmptySequence;
            for (Fonts.Family family : families) {
                if (weight == null) {
                    sequenceEmptySequence = SequencesKt.flattenSequenceOfIterable(CollectionsKt.asSequence(family.getFonts().values()));
                } else {
                    List<Fonts.Font> list = family.getFonts().get(weight);
                    if (list == null || (sequenceEmptySequence = CollectionsKt.asSequence(list)) == null) {
                        sequenceEmptySequence = SequencesKt.emptySequence();
                    }
                }
                for (Fonts.Font font : sequenceEmptySequence) {
                    if (style == null || StringsKt.isBlank(style) || Intrinsics.areEqual(font.getStyle(), style)) {
                        resultSet.add(font);
                    }
                }
            }
        }

        private final Map<String, Fonts.Family> filterNonExistingFonts(Map<String, Fonts.Family> fontFamilies) {
            if (fontFamilies.isEmpty()) {
                return fontFamilies;
            }
            List<Fonts.Family> listFilterNonExistingFonts = filterNonExistingFonts(CollectionsKt.toList(fontFamilies.values()));
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listFilterNonExistingFonts, 10)), 16));
            for (Object obj : listFilterNonExistingFonts) {
                Fonts.Family family = (Fonts.Family) obj;
                String name = family.getName();
                linkedHashMap.put((name == null || name.length() == 0) ? ((Fonts.Font) CollectionsKt.first(CollectionsKt.flatten(family.getFonts().values()))).getName() : family.getName(), obj);
            }
            return linkedHashMap;
        }

        public static /* synthetic */ List findMatches$kotlin_release$default(Companion companion, Map map, Fonts.FontOpts fontOpts, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                fontOpts = Fonts.FontOpts.INSTANCE.getDEFAULT();
            }
            return companion.findMatches$kotlin_release((Map<String, Fonts.Family>) map, fontOpts);
        }

        public static /* synthetic */ Fonts.Font getFallbackFont$default(Companion companion, Fonts.FontOpts fontOpts, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                fontOpts = null;
            }
            return companion.getFallbackFont(fontOpts);
        }

        public static /* synthetic */ byte[] getFallbackFontBytes$default(Companion companion, Fonts.FontOpts fontOpts, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                fontOpts = null;
            }
            return companion.getFallbackFontBytes(fontOpts);
        }

        public static /* synthetic */ List getFallbackFonts$default(Companion companion, Fonts.FontOpts fontOpts, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                fontOpts = Fonts.FontOpts.INSTANCE.getDEFAULT();
            }
            return companion.getFallbackFonts(fontOpts);
        }

        private final List<Fonts.Font> processMatchingFamilies(Sequence<Fonts.Family> matchingFamiliesSequence, final String requestedLang, Fonts.Weight requestedWeight, String requestedStyle) {
            List list = SequencesKt.toList(matchingFamiliesSequence);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                String name = ((Fonts.Family) obj).getName();
                if (name == null || StringsKt.isBlank(name)) {
                    arrayList2.add(obj);
                } else {
                    arrayList.add(obj);
                }
            }
            Pair pair = new Pair(arrayList, arrayList2);
            List list2 = (List) pair.component1();
            List list3 = (List) pair.component2();
            List<Fonts.Family> listSortedWith = CollectionsKt.sortedWith(list2, new Comparator() { // from class: app.rive.runtime.kotlin.fonts.FontHelper$Companion$processMatchingFamilies$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t10, T t11) {
                    return ComparisonsKt.compareValues(Boolean.valueOf(Intrinsics.areEqual(((Fonts.Family) t11).getLang(), requestedLang)), Boolean.valueOf(Intrinsics.areEqual(((Fonts.Family) t10).getLang(), requestedLang)));
                }
            });
            List<Fonts.Family> listSortedWith2 = CollectionsKt.sortedWith(list3, new Comparator() { // from class: app.rive.runtime.kotlin.fonts.FontHelper$Companion$processMatchingFamilies$$inlined$sortedByDescending$2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t10, T t11) {
                    return ComparisonsKt.compareValues(Boolean.valueOf(Intrinsics.areEqual(((Fonts.Family) t11).getLang(), requestedLang)), Boolean.valueOf(Intrinsics.areEqual(((Fonts.Family) t10).getLang(), requestedLang)));
                }
            });
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            filterFamilies(listSortedWith, linkedHashSet, requestedWeight, requestedStyle);
            filterFamilies(listSortedWith2, linkedHashSet, requestedWeight, requestedStyle);
            return CollectionsKt.toList(linkedHashSet);
        }

        public final List<Fonts.Font> findMatches$kotlin_release(Map<String, Fonts.Family> fontFamilies, Fonts.FontOpts opts) {
            Intrinsics.checkNotNullParameter(fontFamilies, "fontFamilies");
            Intrinsics.checkNotNullParameter(opts, "opts");
            final String familyName = opts.getFamilyName();
            final String lang = opts.getLang();
            return processMatchingFamilies(SequencesKt.map(SequencesKt.filter(MapsKt.asSequence(fontFamilies), new Function1<Map.Entry<? extends String, ? extends Fonts.Family>, Boolean>() { // from class: app.rive.runtime.kotlin.fonts.FontHelper$Companion$findMatches$matchingFamiliesSequence$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final Boolean invoke2(Map.Entry<String, Fonts.Family> entry) {
                    Intrinsics.checkNotNullParameter(entry, "<name for destructuring parameter 0>");
                    Fonts.Family value = entry.getValue();
                    boolean z10 = true;
                    if ((familyName != null && !StringsKt.equals(value.getName(), familyName, true)) || (lang != null && !Intrinsics.areEqual(value.getLang(), lang))) {
                        z10 = false;
                    }
                    return Boolean.valueOf(z10);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Map.Entry<? extends String, ? extends Fonts.Family> entry) {
                    return invoke2((Map.Entry<String, Fonts.Family>) entry);
                }
            }), new Function1<Map.Entry<? extends String, ? extends Fonts.Family>, Fonts.Family>() { // from class: app.rive.runtime.kotlin.fonts.FontHelper$Companion$findMatches$matchingFamiliesSequence$2
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final Fonts.Family invoke2(Map.Entry<String, Fonts.Family> it2) {
                    Intrinsics.checkNotNullParameter(it2, "it");
                    return it2.getValue();
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Fonts.Family invoke(Map.Entry<? extends String, ? extends Fonts.Family> entry) {
                    return invoke2((Map.Entry<String, Fonts.Family>) entry);
                }
            }), opts.getLang(), opts.getWeight(), opts.getStyle());
        }

        public final Fonts.Font getFallbackFont(Fonts.FontOpts opts) {
            if (opts == null) {
                opts = Fonts.FontOpts.INSTANCE.getDEFAULT();
            }
            return (Fonts.Font) CollectionsKt.firstOrNull((List) getFallbackFonts(opts));
        }

        public final byte[] getFallbackFontBytes(Fonts.FontOpts opts) {
            if (opts == null) {
                opts = Fonts.FontOpts.INSTANCE.getDEFAULT();
            }
            Fonts.Font fallbackFont = getFallbackFont(opts);
            if (fallbackFont != null) {
                return FontHelper.INSTANCE.getFontBytes(fallbackFont);
            }
            return null;
        }

        public final List<Fonts.Font> getFallbackFonts(Fonts.FontOpts opts) {
            Intrinsics.checkNotNullParameter(opts, "opts");
            List<Fonts.Family> systemFontList = getSystemFontList();
            return systemFontList.isEmpty() ? CollectionsKt.emptyList() : findMatches$kotlin_release(systemFontList, opts);
        }

        public final byte[] getFontBytes(Fonts.Font font) {
            Intrinsics.checkNotNullParameter(font, "font");
            File fontFile = getFontFile(font);
            if (fontFile != null) {
                return FilesKt.readBytes(fontFile);
            }
            return null;
        }

        public final File getFontFile(final Fonts.Font font) {
            Object next;
            Intrinsics.checkNotNullParameter(font, "font");
            Iterator it2 = SequencesKt.map(CollectionsKt.asSequence(SystemFontsParser.INSTANCE.getSYSTEM_FONTS_PATHS$kotlin_release()), new Function1<String, File>() { // from class: app.rive.runtime.kotlin.fonts.FontHelper$Companion$getFontFile$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final File invoke(String basePath) {
                    Intrinsics.checkNotNullParameter(basePath, "basePath");
                    return new File(basePath, StringsKt.trim((CharSequence) font.getName()).toString());
                }
            }).iterator();
            while (it2.hasNext()) {
                next = it2.next();
                if (((File) next).exists()) {
                    return (File) next;
                }
            }
            next = null;
            return (File) next;
        }

        public final List<Fonts.Family> getSystemFontList() {
            List<Fonts.Family> listLoadFontList$kotlin_release;
            List<Fonts.Family> list = (List) FontHelper.familiesListCache.get();
            if (list != null) {
                return list;
            }
            synchronized (this) {
                try {
                    listLoadFontList$kotlin_release = (List) FontHelper.familiesListCache.get();
                    if (listLoadFontList$kotlin_release == null) {
                        listLoadFontList$kotlin_release = FontHelper.INSTANCE.loadFontList$kotlin_release();
                    } else {
                        Intrinsics.checkNotNull(listLoadFontList$kotlin_release);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return listLoadFontList$kotlin_release;
        }

        @Deprecated(level = DeprecationLevel.WARNING, message = "Use getSystemFontList() instead. Map approach can lose unnamed families with colliding first font names.", replaceWith = @ReplaceWith(expression = "getSystemFontList()", imports = {}))
        public final Map<String, Fonts.Family> getSystemFonts() {
            Map<String, Fonts.Family> mapLoadFonts$kotlin_release;
            Map<String, Fonts.Family> map = (Map) FontHelper.familiesMapCache.get();
            if (map != null) {
                return map;
            }
            synchronized (this) {
                try {
                    mapLoadFonts$kotlin_release = (Map) FontHelper.familiesMapCache.get();
                    if (mapLoadFonts$kotlin_release == null) {
                        mapLoadFonts$kotlin_release = FontHelper.INSTANCE.loadFonts$kotlin_release();
                    } else {
                        Intrinsics.checkNotNull(mapLoadFonts$kotlin_release);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return mapLoadFonts$kotlin_release;
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0054  */
        public final List<Fonts.Family> loadFontList$kotlin_release() {
            Object next;
            List<Fonts.Family> listEmptyList;
            Iterator it2 = SequencesKt.map(SequencesKt.sequenceOf((Object[]) new String[]{SystemFontsParser.FONTS_XML_PATH, SystemFontsParser.SYSTEM_FONTS_XML_PATH, SystemFontsParser.FALLBACK_FONTS_XML_PATH}), new Function1<String, File>() { // from class: app.rive.runtime.kotlin.fonts.FontHelper$Companion$loadFontList$validPath$1
                @Override // kotlin.jvm.functions.Function1
                public final File invoke(String pathStr) {
                    Intrinsics.checkNotNullParameter(pathStr, "pathStr");
                    return new File(pathStr);
                }
            }).iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!((File) next).exists());
            File file = (File) next;
            if (file != null) {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    try {
                        listEmptyList = SystemFontsParser.INSTANCE.parseFontsXML$kotlin_release(fileInputStream);
                    } catch (Exception e10) {
                        e10.getMessage();
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    CloseableKt.closeFinally(fileInputStream, null);
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(fileInputStream, th2);
                        throw th3;
                    }
                }
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            List<Fonts.Family> listFilterNonExistingFonts = filterNonExistingFonts(listEmptyList);
            FontHelper.familiesListCache.set(listFilterNonExistingFonts);
            return listFilterNonExistingFonts;
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0054  */
        public final Map<String, Fonts.Family> loadFonts$kotlin_release() {
            Object next;
            Map<String, Fonts.Family> mapEmptyMap;
            Iterator it2 = SequencesKt.map(SequencesKt.sequenceOf((Object[]) new String[]{SystemFontsParser.FONTS_XML_PATH, SystemFontsParser.SYSTEM_FONTS_XML_PATH, SystemFontsParser.FALLBACK_FONTS_XML_PATH}), new Function1<String, File>() { // from class: app.rive.runtime.kotlin.fonts.FontHelper$Companion$loadFonts$validPath$1
                @Override // kotlin.jvm.functions.Function1
                public final File invoke(String pathStr) {
                    Intrinsics.checkNotNullParameter(pathStr, "pathStr");
                    return new File(pathStr);
                }
            }).iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!((File) next).exists());
            File file = (File) next;
            if (file != null) {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    try {
                        mapEmptyMap = SystemFontsParser.INSTANCE.parseFontsXMLMap$kotlin_release(fileInputStream);
                    } catch (Exception e10) {
                        e10.getMessage();
                        mapEmptyMap = MapsKt.emptyMap();
                    }
                    CloseableKt.closeFinally(fileInputStream, null);
                    if (mapEmptyMap == null) {
                        mapEmptyMap = MapsKt.emptyMap();
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(fileInputStream, th2);
                        throw th3;
                    }
                }
            } else {
                mapEmptyMap = MapsKt.emptyMap();
            }
            Map<String, Fonts.Family> mapFilterNonExistingFonts = filterNonExistingFonts(mapEmptyMap);
            FontHelper.familiesMapCache.set(mapFilterNonExistingFonts);
            return mapFilterNonExistingFonts;
        }

        public final void resetForTesting() {
            FontHelper.familiesMapCache.set(null);
            FontHelper.familiesListCache.set(null);
        }

        private Companion() {
        }

        public static /* synthetic */ List findMatches$kotlin_release$default(Companion companion, List list, Fonts.FontOpts fontOpts, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                fontOpts = Fonts.FontOpts.INSTANCE.getDEFAULT();
            }
            return companion.findMatches$kotlin_release((List<Fonts.Family>) list, fontOpts);
        }

        public final List<Fonts.Font> findMatches$kotlin_release(List<Fonts.Family> fontFamiliesList, Fonts.FontOpts opts) {
            Intrinsics.checkNotNullParameter(fontFamiliesList, "fontFamiliesList");
            Intrinsics.checkNotNullParameter(opts, "opts");
            final String familyName = opts.getFamilyName();
            final String lang = opts.getLang();
            return processMatchingFamilies(SequencesKt.filter(CollectionsKt.asSequence(fontFamiliesList), new Function1<Fonts.Family, Boolean>() { // from class: app.rive.runtime.kotlin.fonts.FontHelper$Companion$findMatches$matchingFamiliesSequence$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(Fonts.Family family) {
                    Intrinsics.checkNotNullParameter(family, "family");
                    boolean z10 = true;
                    if ((familyName != null && !StringsKt.equals(family.getName(), familyName, true)) || (lang != null && !Intrinsics.areEqual(family.getLang(), lang))) {
                        z10 = false;
                    }
                    return Boolean.valueOf(z10);
                }
            }), opts.getLang(), opts.getWeight(), opts.getStyle());
        }

        private final List<Fonts.Family> filterNonExistingFonts(List<Fonts.Family> fontFamilies) {
            if (fontFamilies.isEmpty()) {
                return fontFamilies;
            }
            ArrayList arrayList = new ArrayList();
            for (Fonts.Family family : fontFamilies) {
                Map<Fonts.Weight, List<Fonts.Font>> fonts = family.getFonts();
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(fonts.size()));
                Iterator<T> it2 = fonts.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    Object key = entry.getKey();
                    List list = (List) entry.getValue();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : list) {
                        if (FontHelper.INSTANCE.getFontFile((Fonts.Font) obj) != null) {
                            arrayList2.add(obj);
                        }
                    }
                    linkedHashMap.put(key, arrayList2);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    if (!((List) entry2.getValue()).isEmpty()) {
                        linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                    }
                }
                Fonts.Family family2 = !linkedHashMap2.isEmpty() ? new Fonts.Family(family.getName(), family.getVariant(), family.getLang(), linkedHashMap2) : null;
                if (family2 != null) {
                    arrayList.add(family2);
                }
            }
            return arrayList;
        }
    }
}
