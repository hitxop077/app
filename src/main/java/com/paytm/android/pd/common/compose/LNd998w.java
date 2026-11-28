package com.paytm.android.pd.common.compose;

import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.FjjWA4N;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class LNd998w {
    public static final String dUI84(FjjWA4N fjjWA4N) {
        return (String) fjjWA4N.getValue();
    }

    public static final Unit ivfTYNl(androidx.compose.ui.text.QLaNltKD it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Unit.INSTANCE;
    }

    public static final void oZ7qYn(FjjWA4N fjjWA4N, String str) {
        fjjWA4N.setValue(str);
    }

    public static final Unit osx7Pl0E(String str, androidx.compose.ui.JQAVH jqavh, long j10, long j11, androidx.compose.ui.text.font.IMpOqqn iMpOqqn, androidx.compose.ui.text.font.ZKBAd zKBAd, androidx.compose.ui.text.font.VI3TfJlk vI3TfJlk, long j12, androidx.compose.ui.text.style.Lx1jI lx1jI, androidx.compose.ui.text.style.JQAVH jqavh2, long j13, int i10, boolean z10, int i11, Map map, Function1 function1, androidx.compose.ui.text.ZTkvew3 zTkvew3, int i12, int i13, int i14, androidx.compose.runtime.SFMiYa sFMiYa, int i15) {
        zDWsfFRp(str, jqavh, j10, j11, iMpOqqn, zKBAd, vI3TfJlk, j12, lx1jI, jqavh2, j13, i10, z10, i11, map, function1, zTkvew3, sFMiYa, FOuNY.eszJ2B0a(i12 | 1), FOuNY.eszJ2B0a(i13), i14);
        return Unit.INSTANCE;
    }

    public static final String q1ORKN(String str, androidx.compose.ui.text.QLaNltKD qLaNltKD) {
        if (str.length() > 5) {
            int iCoerceAtLeast = qLaNltKD.uYRSwDm() > 0 ? RangesKt.coerceAtLeast((androidx.compose.ui.text.QLaNltKD.mTWLV(qLaNltKD, 0, false, 2, null) - qLaNltKD.n84TFkA9(0)) - 3, 2) : RangesKt.coerceAtLeast((int) (((double) str.length()) * 0.4d), 1);
            int iCoerceAtLeast2 = RangesKt.coerceAtLeast(iCoerceAtLeast / 2, 1);
            int iCoerceAtLeast3 = RangesKt.coerceAtLeast(iCoerceAtLeast - iCoerceAtLeast2, 1);
            if (iCoerceAtLeast2 + iCoerceAtLeast3 + 3 < str.length()) {
                String strSubstring = str.substring(0, iCoerceAtLeast2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String strSubstring2 = str.substring(str.length() - iCoerceAtLeast3);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                return strSubstring + p497q7.SFMiYa.ELLIPSIZE + strSubstring2;
            }
        }
        return str;
    }

    public static final Unit qLLw0g(String str, Function1 function1, FjjWA4N fjjWA4N, FjjWA4N fjjWA4N2, androidx.compose.ui.text.QLaNltKD layoutResult) {
        Intrinsics.checkNotNullParameter(layoutResult, "layoutResult");
        if (Intrinsics.areEqual(dUI84(fjjWA4N), str) && !rjljd6i(fjjWA4N2) && (layoutResult.dUI84() || (layoutResult.uYRSwDm() > 0 && androidx.compose.ui.text.QLaNltKD.mTWLV(layoutResult, 0, false, 2, null) < str.length()))) {
            zPJpxWz(fjjWA4N2, true);
            oZ7qYn(fjjWA4N, q1ORKN(str, layoutResult));
        }
        function1.invoke(layoutResult);
        return Unit.INSTANCE;
    }

    public static final boolean rjljd6i(FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    /* JADX WARN: Failed to calculate best type for var: r27v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r27v2 ??, new type: androidx.compose.runtime.SFMiYa
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r27v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r27v3 ??, new type: androidx.compose.runtime.SFMiYa
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r27v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r27v4 ??, new type: androidx.compose.runtime.SFMiYa
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r4v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v2 ??, new type: androidx.compose.runtime.SFMiYa
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r4v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v2 ??, new type: androidx.compose.runtime.SFMiYa
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r64v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r64v0 ??, new type: androidx.compose.runtime.SFMiYa
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r8v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v7 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r8v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v7 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r64v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r64v0 ??, new type: androidx.compose.runtime.SFMiYa
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v7 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public static final void zDWsfFRp(java.lang.String r43, androidx.compose.ui.JQAVH r44, long r45, long r47, androidx.compose.ui.text.font.IMpOqqn r49, androidx.compose.ui.text.font.ZKBAd r50, androidx.compose.ui.text.font.VI3TfJlk r51, long r52, androidx.compose.ui.text.style.Lx1jI r54, androidx.compose.ui.text.style.JQAVH r55, long r56, int r58, boolean r59, int r60, java.util.Map r61, kotlin.jvm.functions.Function1 r62, androidx.compose.ui.text.ZTkvew3 r63, androidx.compose.runtime.SFMiYa r64, int r65, int r66, int r67) {
        /*
            Method dump skipped, instruction units count: 1174
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.pd.common.compose.LNd998w.zDWsfFRp(java.lang.String, androidx.compose.ui.JQAVH, long, long, androidx.compose.ui.text.font.IMpOqqn, androidx.compose.ui.text.font.ZKBAd, androidx.compose.ui.text.font.VI3TfJlk, long, androidx.compose.ui.text.style.Lx1jI, androidx.compose.ui.text.style.JQAVH, long, int, boolean, int, java.util.Map, kotlin.jvm.functions.Function1, androidx.compose.ui.text.ZTkvew3, androidx.compose.runtime.SFMiYa, int, int, int):void");
    }

    public static final void zPJpxWz(FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }
}
