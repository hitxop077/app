package androidx.compose.ui.tooling;

import fxz8mb.VI3TfJlk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class U080F {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Comparable<?> invoke(SFMiYa sFMiYa) {
            return sFMiYa.zDWsfFRp();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function1 {
        public static final LNd998w INSTANCE = new LNd998w();

        public LNd998w() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Comparable<?> invoke(SFMiYa sFMiYa) {
            return Integer.valueOf(sFMiYa.eszJ2B0a().size());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(SFMiYa sFMiYa) {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        public static final RFQ3AA8 INSTANCE = new RFQ3AA8();

        public RFQ3AA8() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Comparable<?> invoke(SFMiYa sFMiYa) {
            return Integer.valueOf(sFMiYa.osx7Pl0E());
        }
    }

    public static final String aXYSYCVY(List list, int i10, Function1 function1) {
        String strRepeat = StringsKt.repeat(".", i10);
        StringBuilder sb2 = new StringBuilder();
        for (SFMiYa sFMiYa : CollectionsKt.sortedWith(eszJ2B0a(list, function1), ComparisonsKt.compareBy(AAnYcst.INSTANCE, RFQ3AA8.INSTANCE, LNd998w.INSTANCE))) {
            if (sFMiYa.dUI84() != null) {
                sb2.append(strRepeat + '|' + sFMiYa.zDWsfFRp() + ':' + sFMiYa.osx7Pl0E());
                Intrinsics.checkNotNullExpressionValue(sb2, "append(value)");
                sb2.append('\n');
                Intrinsics.checkNotNullExpressionValue(sb2, "append('\\n')");
            } else {
                sb2.append(strRepeat + "|<root>");
                Intrinsics.checkNotNullExpressionValue(sb2, "append(value)");
                sb2.append('\n');
                Intrinsics.checkNotNullExpressionValue(sb2, "append('\\n')");
            }
            String string = StringsKt.trim((CharSequence) aXYSYCVY(sFMiYa.eLbhX59K(), i10 + 1, function1)).toString();
            if (string.length() > 0) {
                sb2.append(string);
                Intrinsics.checkNotNullExpressionValue(sb2, "append(value)");
                sb2.append('\n');
                Intrinsics.checkNotNullExpressionValue(sb2, "append('\\n')");
            }
        }
        return sb2.toString();
    }

    public static /* synthetic */ String eLbhX59K(List list, int i10, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        if ((i11 & 2) != 0) {
            function1 = MY3jR.INSTANCE;
        }
        return aXYSYCVY(list, i10, function1);
    }

    public static final List eszJ2B0a(List list, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            SFMiYa sFMiYa = (SFMiYa) it2.next();
            List<SFMiYa> listEszJ2B0a = eszJ2B0a(sFMiYa.eLbhX59K(), function1);
            ArrayList arrayList2 = new ArrayList();
            for (SFMiYa sFMiYa2 : listEszJ2B0a) {
                CollectionsKt.addAll(arrayList2, sFMiYa2.dUI84() == null ? sFMiYa2.eLbhX59K() : CollectionsKt.listOf(sFMiYa2));
            }
            CollectionsKt.addAll(arrayList, ((Boolean) function1.invoke(sFMiYa)).booleanValue() ? CollectionsKt.listOf(new SFMiYa(sFMiYa.zDWsfFRp(), sFMiYa.osx7Pl0E(), sFMiYa.aXYSYCVY(), sFMiYa.dUI84(), arrayList2, sFMiYa.ivfTYNl())) : CollectionsKt.listOf(new SFMiYa("<root>", -1, VI3TfJlk.ivfTYNl.eszJ2B0a(), null, arrayList2, null)));
        }
        return arrayList;
    }
}
