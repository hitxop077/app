package com.paytm.scannerx.scan.text;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst {
    public final long aXYSYCVY;
    public long dUI84;
    public final int eLbhX59K;
    public final int eszJ2B0a;
    public boolean oZ7qYn;
    public final int zDWsfFRp;
    public final Map ivfTYNl = new LinkedHashMap();
    public final List osx7Pl0E = new ArrayList();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues((Float) ((Triple) obj2).getSecond(), (Float) ((Triple) obj).getSecond());
        }
    }

    public AAnYcst(int i10, long j10, int i11, int i12) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = j10;
        this.eLbhX59K = i11;
        this.zDWsfFRp = i12;
    }

    public static final CharSequence zPJpxWz(Triple it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2.getFirst() + SFMiYa.EQUAL_TO + ((int) (((Number) it2.getSecond()).floatValue() * 100)) + "%(" + it2.getThird() + "x)";
    }

    public final boolean aXYSYCVY(String text, List confidences) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(confidences, "confidences");
        int i10 = 0;
        if (!this.oZ7qYn) {
            return false;
        }
        String upperCase = new Regex("\\s").replace(text, "").toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        upperCase.length();
        if (upperCase.length() != this.eszJ2B0a) {
            return false;
        }
        int i11 = 0;
        while (i10 < upperCase.length()) {
            char cCharAt = upperCase.charAt(i10);
            int i12 = i11 + 1;
            Float f10 = (Float) CollectionsKt.getOrNull(confidences, i11);
            float fFloatValue = f10 != null ? f10.floatValue() : 0.5f;
            Map map = this.ivfTYNl;
            Integer numValueOf = Integer.valueOf(i11);
            Object linkedHashMap = map.get(numValueOf);
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
                map.put(numValueOf, linkedHashMap);
            }
            Map map2 = (Map) linkedHashMap;
            Character chValueOf = Character.valueOf(cCharAt);
            Object arrayList = map2.get(chValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList();
                map2.put(chValueOf, arrayList);
            }
            ((List) arrayList).add(Float.valueOf(fFloatValue));
            i10++;
            i11 = i12;
        }
        this.osx7Pl0E.add(upperCase);
        this.osx7Pl0E.size();
        rjljd6i();
        return true;
    }

    public final int dUI84() {
        return this.osx7Pl0E.size();
    }

    public final float eLbhX59K() {
        Iterator it2 = this.ivfTYNl.values().iterator();
        float fSumOfFloat = 0.0f;
        int size = 0;
        while (it2.hasNext()) {
            for (List list : ((Map) it2.next()).values()) {
                fSumOfFloat += CollectionsKt.sumOfFloat(list);
                size += list.size();
            }
        }
        if (size > 0) {
            return fSumOfFloat / size;
        }
        return 0.5f;
    }

    public final String ivfTYNl() {
        Object next;
        if (!this.oZ7qYn || this.osx7Pl0E.isEmpty()) {
            return null;
        }
        this.osx7Pl0E.size();
        float fELbhX59K = eLbhX59K();
        IntRange intRangeUntil = RangesKt.until(0, this.eszJ2B0a);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it2 = intRangeUntil.iterator();
        while (true) {
            char cCharValue = '?';
            if (!it2.hasNext()) {
                break;
            }
            Map map = (Map) this.ivfTYNl.get(Integer.valueOf(((IntIterator) it2).nextInt()));
            if (map != null && !map.isEmpty()) {
                ArrayList arrayList2 = new ArrayList(map.size());
                for (Map.Entry entry : map.entrySet()) {
                    Character ch2 = (Character) entry.getKey();
                    ch2.charValue();
                    List list = (List) entry.getValue();
                    float fAverageOfFloat = (float) CollectionsKt.averageOfFloat(list);
                    float size = list.size();
                    float f10 = size + 3.0f;
                    arrayList2.add(new Triple(ch2, Float.valueOf(((size / f10) * fAverageOfFloat) + ((3.0f / f10) * fELbhX59K)), Integer.valueOf((int) size)));
                }
                Iterator it3 = arrayList2.iterator();
                if (it3.hasNext()) {
                    next = it3.next();
                    if (it3.hasNext()) {
                        float fFloatValue = ((Number) ((Triple) next).getSecond()).floatValue();
                        do {
                            Object next2 = it3.next();
                            float fFloatValue2 = ((Number) ((Triple) next2).getSecond()).floatValue();
                            if (Float.compare(fFloatValue, fFloatValue2) < 0) {
                                next = next2;
                                fFloatValue = fFloatValue2;
                            }
                        } while (it3.hasNext());
                    }
                } else {
                    next = null;
                }
                Triple triple = (Triple) next;
                cCharValue = triple != null ? ((Character) triple.getFirst()).charValue() : '?';
                if (triple != null) {
                    ((Number) triple.getSecond()).floatValue();
                }
                if (triple != null) {
                    ((Number) triple.getThird()).intValue();
                }
            }
            arrayList.add(Character.valueOf(cCharValue));
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null);
        XbU7b.zPJpxWz.osx7Pl0E(osx7Pl0E());
        for (int i10 = 0; i10 < strJoinToString$default.length(); i10++) {
            strJoinToString$default.charAt(i10);
        }
        this.oZ7qYn = false;
        if (StringsKt.contains$default((CharSequence) strJoinToString$default, '?', false, 2, (Object) null)) {
            return null;
        }
        return strJoinToString$default;
    }

    public final boolean oZ7qYn() {
        if (this.oZ7qYn) {
            return (((System.currentTimeMillis() - this.dUI84) > this.aXYSYCVY ? 1 : ((System.currentTimeMillis() - this.dUI84) == this.aXYSYCVY ? 0 : -1)) >= 0) && !(this.osx7Pl0E.size() >= this.eLbhX59K);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003b  */
    public final float osx7Pl0E() {
        float fFloatValue;
        if (this.osx7Pl0E.isEmpty()) {
            return 0.0f;
        }
        IntRange intRangeUntil = RangesKt.until(0, this.eszJ2B0a);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it2 = intRangeUntil.iterator();
        while (it2.hasNext()) {
            Map map = (Map) this.ivfTYNl.get(Integer.valueOf(((IntIterator) it2).nextInt()));
            if (map == null) {
                fFloatValue = 0.0f;
            } else {
                ArrayList arrayList2 = new ArrayList(map.size());
                Iterator it3 = map.entrySet().iterator();
                while (it3.hasNext()) {
                    arrayList2.add(Float.valueOf((float) CollectionsKt.averageOfFloat((List) ((Map.Entry) it3.next()).getValue())));
                }
                Float fMaxOrNull = CollectionsKt.maxOrNull((Iterable<? extends Float>) arrayList2);
                if (fMaxOrNull != null) {
                    fFloatValue = fMaxOrNull.floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
            }
            arrayList.add(Float.valueOf(fFloatValue));
        }
        return (float) CollectionsKt.averageOfFloat(arrayList);
    }

    public final boolean q1ORKN() {
        if (!this.oZ7qYn) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.dUI84;
        int size = this.osx7Pl0E.size();
        boolean z10 = jCurrentTimeMillis >= this.aXYSYCVY;
        boolean z11 = size >= this.eLbhX59K;
        if (size >= this.zDWsfFRp) {
            return true;
        }
        return z10 && z11;
    }

    public final void qLLw0g() {
        this.oZ7qYn = false;
        this.ivfTYNl.clear();
        this.osx7Pl0E.clear();
    }

    public final void rjljd6i() {
        if (this.osx7Pl0E.size() % 3 == 0) {
            this.osx7Pl0E.size();
            float fELbhX59K = eLbhX59K();
            Iterator<Integer> it2 = RangesKt.until(0, this.eszJ2B0a).iterator();
            while (it2.hasNext()) {
                Map map = (Map) this.ivfTYNl.get(Integer.valueOf(((IntIterator) it2).nextInt()));
                if (map != null && !map.isEmpty()) {
                    ArrayList arrayList = new ArrayList(map.size());
                    for (Map.Entry entry : map.entrySet()) {
                        Character ch2 = (Character) entry.getKey();
                        ch2.charValue();
                        List list = (List) entry.getValue();
                        float fAverageOfFloat = (float) CollectionsKt.averageOfFloat(list);
                        float size = list.size();
                        float f10 = size + 3.0f;
                        arrayList.add(new Triple(ch2, Float.valueOf(((size / f10) * fAverageOfFloat) + ((3.0f / f10) * fELbhX59K)), Integer.valueOf(list.size())));
                    }
                    List listSortedWith = CollectionsKt.sortedWith(arrayList, new MY3jR());
                    Triple triple = (Triple) CollectionsKt.firstOrNull(listSortedWith);
                    if (triple != null) {
                        Object first = triple.getFirst();
                        int iFloatValue = (int) (((Number) triple.getSecond()).floatValue() * 100);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(first);
                        sb2.append("(");
                        sb2.append(iFloatValue);
                        sb2.append("%)");
                    }
                    CollectionsKt.joinToString$default(CollectionsKt.take(listSortedWith, 3), ", ", null, null, 0, null, new Function1() { // from class: com.paytm.scannerx.scan.text.MY3jR
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return AAnYcst.zPJpxWz((Triple) obj);
                        }
                    }, 30, null);
                }
            }
        }
    }

    public final void uTIfLNK0() {
        this.dUI84 = System.currentTimeMillis();
        this.oZ7qYn = true;
        this.ivfTYNl.clear();
        this.osx7Pl0E.clear();
        System.currentTimeMillis();
    }

    public final Float zDWsfFRp() {
        if (!this.oZ7qYn || this.osx7Pl0E.isEmpty()) {
            return null;
        }
        return Float.valueOf(osx7Pl0E());
    }
}
