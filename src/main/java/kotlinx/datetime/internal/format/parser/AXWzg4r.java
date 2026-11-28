package kotlinx.datetime.internal.format.parser;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AXWzg4r implements U080F {
    public final String aXYSYCVY;
    public final MY3jR eLbhX59K;
    public final kotlinx.datetime.internal.format.parser.MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues((String) ((Pair) obj).getFirst(), (String) ((Pair) obj2).getFirst());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        final /* synthetic */ Ref.IntRef $index;
        final /* synthetic */ CharSequence $input;
        final /* synthetic */ int $startIndex;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(CharSequence charSequence, int i10, Ref.IntRef intRef) {
            super(0);
            this.$input = charSequence;
            this.$startIndex = i10;
            this.$index = intRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "Expected " + AXWzg4r.this.aXYSYCVY + " but got " + this.$input.subSequence(this.$startIndex, this.$index.element).toString();
        }
    }

    public AXWzg4r(Collection strings, kotlinx.datetime.internal.format.parser.MY3jR setter, String whatThisExpects) {
        Intrinsics.checkNotNullParameter(strings, "strings");
        Intrinsics.checkNotNullParameter(setter, "setter");
        Intrinsics.checkNotNullParameter(whatThisExpects, "whatThisExpects");
        this.eszJ2B0a = setter;
        this.aXYSYCVY = whatThisExpects;
        byte b10 = 0;
        byte b11 = 0;
        boolean z10 = false;
        int i10 = 3;
        this.eLbhX59K = new MY3jR(null, z10, i10, 0 == true ? 1 : 0);
        Iterator it2 = strings.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            if (str.length() <= 0) {
                throw new IllegalArgumentException(("Found an empty string in " + this.aXYSYCVY).toString());
            }
            MY3jR mY3jR = this.eLbhX59K;
            int length = str.length();
            for (int i11 = 0; i11 < length; i11++) {
                char cCharAt = str.charAt(i11);
                List listEszJ2B0a = mY3jR.eszJ2B0a();
                int iBinarySearch = CollectionsKt.binarySearch(listEszJ2B0a, 0, listEszJ2B0a.size(), new LNd998w(String.valueOf(cCharAt)));
                if (iBinarySearch < 0) {
                    MY3jR mY3jR2 = new MY3jR(b11 == true ? 1 : 0, z10, i10, b10 == true ? 1 : 0);
                    mY3jR.eszJ2B0a().add((-iBinarySearch) - 1, TuplesKt.to(String.valueOf(cCharAt), mY3jR2));
                    mY3jR = mY3jR2;
                } else {
                    mY3jR = (MY3jR) ((Pair) mY3jR.eszJ2B0a().get(iBinarySearch)).getSecond();
                }
            }
            if (mY3jR.aXYSYCVY()) {
                throw new IllegalArgumentException(("The string '" + str + "' was passed several times").toString());
            }
            mY3jR.eLbhX59K(true);
        }
        aXYSYCVY(this.eLbhX59K);
    }

    public static final void aXYSYCVY(MY3jR mY3jR) {
        Iterator it2 = mY3jR.eszJ2B0a().iterator();
        while (it2.hasNext()) {
            aXYSYCVY((MY3jR) ((Pair) it2.next()).component2());
        }
        ArrayList arrayList = new ArrayList();
        for (Pair pair : mY3jR.eszJ2B0a()) {
            String str = (String) pair.component1();
            MY3jR mY3jR2 = (MY3jR) pair.component2();
            if (mY3jR2.aXYSYCVY() || mY3jR2.eszJ2B0a().size() != 1) {
                arrayList.add(TuplesKt.to(str, mY3jR2));
            } else {
                Pair pair2 = (Pair) CollectionsKt.single(mY3jR2.eszJ2B0a());
                String str2 = (String) pair2.component1();
                arrayList.add(TuplesKt.to(str + str2, (MY3jR) pair2.component2()));
            }
        }
        mY3jR.eszJ2B0a().clear();
        mY3jR.eszJ2B0a().addAll(CollectionsKt.sortedWith(arrayList, new AAnYcst()));
    }

    @Override // kotlinx.datetime.internal.format.parser.U080F
    public Object eszJ2B0a(Object obj, CharSequence input, int i10) {
        String str;
        MY3jR mY3jR;
        CharSequence charSequence;
        Intrinsics.checkNotNullParameter(input, "input");
        MY3jR mY3jR2 = this.eLbhX59K;
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = i10;
        Integer numValueOf = null;
        loop0: while (intRef.element <= input.length()) {
            if (mY3jR2.aXYSYCVY()) {
                numValueOf = Integer.valueOf(intRef.element);
            }
            Iterator it2 = mY3jR2.eszJ2B0a().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break loop0;
                }
                Pair pair = (Pair) it2.next();
                str = (String) pair.component1();
                mY3jR = (MY3jR) pair.component2();
                charSequence = input;
                if (StringsKt.startsWith$default(charSequence, (CharSequence) str, intRef.element, false, 4, (Object) null)) {
                    break;
                }
                input = charSequence;
            }
            intRef.element += str.length();
            mY3jR2 = mY3jR;
            input = charSequence;
        }
        CharSequence charSequence2 = input;
        return numValueOf != null ? VI3TfJlk.eLbhX59K(this.eszJ2B0a, obj, charSequence2.subSequence(i10, numValueOf.intValue()).toString(), i10, numValueOf.intValue()) : Lx1jI.eszJ2B0a.eszJ2B0a(i10, new RFQ3AA8(charSequence2, i10, intRef));
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function1 {
        final /* synthetic */ Comparable $key;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(Comparable comparable) {
            super(1);
            this.$key = comparable;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Integer invoke(Pair<? extends String, ? extends MY3jR> pair) {
            return Integer.valueOf(ComparisonsKt.compareValues(pair.getFirst(), this.$key));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke((Pair<? extends String, ? extends MY3jR>) obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public boolean aXYSYCVY;
        public final List eszJ2B0a;

        public MY3jR(List children, boolean z10) {
            Intrinsics.checkNotNullParameter(children, "children");
            this.eszJ2B0a = children;
            this.aXYSYCVY = z10;
        }

        public final boolean aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final void eLbhX59K(boolean z10) {
            this.aXYSYCVY = z10;
        }

        public final List eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public /* synthetic */ MY3jR(List list, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? new ArrayList() : list, (i10 & 2) != 0 ? false : z10);
        }
    }
}
