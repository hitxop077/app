package com.paytm.android.chat.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class GU39Hcg {
    public static final GU39Hcg eszJ2B0a = new GU39Hcg();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GU39Hcg.uYRSwDm(null, null, null, this);
        }
    }

    public static final List eLbhX59K(String input, String replacePattern) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(replacePattern, "replacePattern");
        return CollectionsKt.filterNotNull(eszJ2B0a.uTIfLNK0(SequencesKt.toList(Regex.findAll$default(new Regex(replacePattern), input, 0, 2, null))));
    }

    public static final String ivfTYNl(String str) {
        boolean zOFBLnx7 = N2.MY3jR.eszJ2B0a().eImdmIyv().oFBLnx7();
        if (str == null || StringsKt.isBlank(str)) {
            return "";
        }
        if (StringsKt.startsWith$default(str, "+91", false, 2, (Object) null)) {
            return zOFBLnx7 ? str : StringsKt.trim((CharSequence) StringsKt.replace$default(str, "+91", "", false, 4, (Object) null)).toString();
        }
        if (!zOFBLnx7) {
            return str;
        }
        return "+91 " + str;
    }

    public static /* synthetic */ Object mTWLV(String str, String str2, Function3 function3, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "\\{\\{(.*?)\\}\\}";
        }
        return uYRSwDm(str, str2, function3, continuation);
    }

    public static final List oZ7qYn(String input, String regexPattern) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(regexPattern, "regexPattern");
        List list = SequencesKt.toList(Regex.findAll$default(new Regex(regexPattern), input, 0, 2, null));
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(((MatchResult) it2.next()).getGroupValues().get(1));
        }
        return arrayList;
    }

    public static final String osx7Pl0E(String str, String str2) {
        return (str2 == null || StringsKt.isBlank(str2)) ? "" : AppUtilKt.q1ORKN(str, N2.MY3jR.eszJ2B0a().eImdmIyv().oFBLnx7(), str2);
    }

    public static /* synthetic */ boolean q1ORKN(GU39Hcg gU39Hcg, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str2 = "\\{\\{(.*?)\\}\\}";
        }
        return gU39Hcg.qLLw0g(str, str2);
    }

    public static /* synthetic */ String rJCQt16(String str, String str2, Function2 function2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "\\{\\{(.*?)\\}\\}";
        }
        return yxejkub(str, str2, function2);
    }

    public static final String rjljd6i(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return "\\{\\{" + key + "\\}\\}";
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0072  */
    /* JADX WARN: Code duplicated, block: B:19:0x00a1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00a2 -> B:21:0x00a4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object uYRSwDm(java.lang.String r12, java.lang.String r13, kotlin.jvm.functions.Function3 r14, kotlin.coroutines.Continuation r15) {
        /*
            boolean r0 = r15 instanceof com.paytm.android.chat.utils.GU39Hcg.MY3jR
            if (r0 == 0) goto L13
            r0 = r15
            com.paytm.android.chat.utils.GU39Hcg$MY3jR r0 = (com.paytm.android.chat.utils.GU39Hcg.MY3jR) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.paytm.android.chat.utils.GU39Hcg$MY3jR r0 = new com.paytm.android.chat.utils.GU39Hcg$MY3jR
            r0.<init>(r15)
        L18:
            java.lang.Object r15 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L44
            if (r2 != r3) goto L3c
            java.lang.Object r12 = r0.L$3
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r13 = r0.L$2
            java.lang.String r13 = (java.lang.String) r13
            java.lang.Object r14 = r0.L$1
            java.util.Iterator r14 = (java.util.Iterator) r14
            java.lang.Object r2 = r0.L$0
            kotlin.jvm.functions.Function3 r2 = (kotlin.jvm.functions.Function3) r2
            kotlin.ResultKt.throwOnFailure(r15)
            r6 = r12
            r7 = r13
            r12 = r2
            goto La4
        L3c:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L44:
            kotlin.ResultKt.throwOnFailure(r15)
            kotlin.text.Regex r15 = new kotlin.text.Regex
            r15.<init>(r13)
            r13 = 2
            r2 = 0
            r4 = 0
            kotlin.sequences.Sequence r13 = kotlin.text.Regex.findAll$default(r15, r12, r4, r13, r2)
            java.util.List r13 = kotlin.sequences.SequencesKt.toList(r13)
            com.paytm.android.chat.utils.GU39Hcg r15 = com.paytm.android.chat.utils.GU39Hcg.eszJ2B0a
            java.util.List r13 = r15.uTIfLNK0(r13)
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.List r13 = kotlin.collections.CollectionsKt.filterNotNull(r13)
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.Iterator r13 = r13.iterator()
            r4 = r12
            r12 = r14
            r14 = r13
        L6c:
            boolean r13 = r14.hasNext()
            if (r13 == 0) goto Laf
            java.lang.Object r13 = r14.next()
            kotlin.Pair r13 = (kotlin.Pair) r13
            java.lang.Object r15 = r13.component1()
            r5 = r15
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r13 = r13.component2()
            java.lang.String r13 = (java.lang.String) r13
            r8 = 6
            r9 = 0
            r6 = 0
            r7 = 0
            int r15 = kotlin.text.StringsKt.indexOf$default(r4, r5, r6, r7, r8, r9)
            java.lang.Integer r15 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r15)
            r0.L$0 = r12
            r0.L$1 = r14
            r0.L$2 = r5
            r0.L$3 = r4
            r0.label = r3
            java.lang.Object r15 = r12.invoke(r13, r15, r0)
            if (r15 != r1) goto La2
            return r1
        La2:
            r6 = r4
            r7 = r5
        La4:
            r8 = r15
            java.lang.String r8 = (java.lang.String) r8
            r10 = 4
            r11 = 0
            r9 = 0
            java.lang.String r4 = kotlin.text.StringsKt.replace$default(r6, r7, r8, r9, r10, r11)
            goto L6c
        Laf:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.utils.GU39Hcg.uYRSwDm(java.lang.String, java.lang.String, kotlin.jvm.functions.Function3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final String yxejkub(String input, String replacePattern, Function2 transformReplace) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(replacePattern, "replacePattern");
        Intrinsics.checkNotNullParameter(transformReplace, "transformReplace");
        String strReplace$default = input;
        for (Pair pair : CollectionsKt.filterNotNull(eszJ2B0a.uTIfLNK0(SequencesKt.toList(Regex.findAll$default(new Regex(replacePattern), input, 0, 2, null))))) {
            String str = (String) pair.component1();
            strReplace$default = StringsKt.replace$default(strReplace$default, str, (String) transformReplace.invoke((String) pair.component2(), Integer.valueOf(StringsKt.indexOf$default((CharSequence) strReplace$default, str, 0, false, 6, (Object) null))), false, 4, (Object) null);
        }
        return strReplace$default;
    }

    public static /* synthetic */ List zDWsfFRp(String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "\\{\\{(.*?)\\}\\}";
        }
        return eLbhX59K(str, str2);
    }

    public final String aXYSYCVY(String amount) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        String strEszJ2B0a = eszJ2B0a(amount);
        return strEszJ2B0a == null ? "" : strEszJ2B0a;
    }

    public final String dUI84(String str) {
        String strSubstringBefore$default;
        return (str == null || (strSubstringBefore$default = StringsKt.substringBefore$default(str, ' ', (String) null, 2, (Object) null)) == null) ? str : strSubstringBefore$default;
    }

    public final String eszJ2B0a(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        BigDecimal bigDecimalEszJ2B0a = com.google.android.gms.internal.measurement.JQAVH.eszJ2B0a(new BigDecimal(AppUtilKt.rJCQt16(str)).setScale(2, RoundingMode.HALF_UP));
        DecimalFormat decimalFormat = new DecimalFormat("##,##,##,##,###.##");
        decimalFormat.setDecimalSeparatorAlwaysShown(false);
        return decimalFormat.format(bigDecimalEszJ2B0a);
    }

    public final String jAM6dcNA(String input, String replaceWith) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(replaceWith, "replaceWith");
        return StringsKt.replace(input, "{replace}", replaceWith, true);
    }

    public final boolean qLLw0g(String str, String pattern) {
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        return str != null && SequencesKt.count(Regex.findAll$default(new Regex(pattern), str, 0, 2, null)) > 0;
    }

    public final List uTIfLNK0(List list) {
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            List<String> groupValues = ((MatchResult) it2.next()).getGroupValues();
            String str = (String) CollectionsKt.firstOrNull((List) groupValues);
            String str2 = (String) CollectionsKt.lastOrNull((List) groupValues);
            arrayList.add((str == null || str2 == null) ? null : TuplesKt.to(str, str2));
        }
        return arrayList;
    }

    public final String zPJpxWz(String str) {
        List listSplit$default;
        String str2;
        if (str == null || (listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{" "}, false, 0, 6, (Object) null)) == null || (str2 = (String) CollectionsKt.getOrNull(listSplit$default, 1)) == null) {
            return null;
        }
        return com.paytm.android.chat.Bv3FS.gA0EO(str2);
    }
}
