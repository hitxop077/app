package kotlinx.datetime.internal.format.parser;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class GU39Hcg implements U080F {
    public final int aXYSYCVY;
    public final boolean eLbhX59K;
    public final List eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function0 {
        final /* synthetic */ Ref.IntRef $digitsInRow;
        final /* synthetic */ GU39Hcg this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Ref.IntRef intRef, GU39Hcg gU39Hcg) {
            super(0);
            this.$digitsInRow = intRef;
            this.this$0 = gU39Hcg;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "Only found " + this.$digitsInRow.element + " digits in a row, but need to parse " + this.this$0.zDWsfFRp();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "Unexpected end of input: yet to parse " + GU39Hcg.this.zDWsfFRp();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        final /* synthetic */ W7Cnq5 $error;
        final /* synthetic */ int $i;
        final /* synthetic */ String $numberString;
        final /* synthetic */ GU39Hcg this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String str, GU39Hcg gU39Hcg, int i10, W7Cnq5 w7Cnq5) {
            super(0);
            this.$numberString = str;
            this.this$0 = gU39Hcg;
            this.$i = i10;
            this.$error = w7Cnq5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "Can not interpret the string '" + this.$numberString + "' as " + ((N1vNRFSd) this.this$0.eLbhX59K().get(this.$i)).eLbhX59K() + ": " + this.$error.eszJ2B0a();
        }
    }

    public GU39Hcg(List consumers) {
        boolean z10;
        boolean z11;
        int i10;
        Intrinsics.checkNotNullParameter(consumers, "consumers");
        this.eszJ2B0a = consumers;
        Iterator it2 = consumers.iterator();
        int i11 = 0;
        while (true) {
            int iIntValue = 1;
            if (!it2.hasNext()) {
                break;
            }
            Integer numAXYSYCVY = ((N1vNRFSd) it2.next()).aXYSYCVY();
            if (numAXYSYCVY != null) {
                iIntValue = numAXYSYCVY.intValue();
            }
            i11 += iIntValue;
        }
        this.aXYSYCVY = i11;
        List list = this.eszJ2B0a;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it3 = list.iterator();
            while (true) {
                if (it3.hasNext()) {
                    if (((N1vNRFSd) it3.next()).aXYSYCVY() == null) {
                        z10 = true;
                        break;
                    }
                } else {
                    z10 = false;
                    break;
                }
            }
        } else {
            z10 = false;
            break;
        }
        this.eLbhX59K = z10;
        List list2 = this.eszJ2B0a;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it4 = list2.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    z11 = true;
                    break;
                }
                Integer numAXYSYCVY2 = ((N1vNRFSd) it4.next()).aXYSYCVY();
                if (!((numAXYSYCVY2 != null ? numAXYSYCVY2.intValue() : IntCompanionObject.MAX_VALUE) > 0)) {
                    z11 = false;
                    break;
                }
            }
        } else {
            z11 = true;
            break;
        }
        if (!z11) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        List list3 = this.eszJ2B0a;
        if ((list3 instanceof Collection) && list3.isEmpty()) {
            i10 = 0;
        } else {
            Iterator it5 = list3.iterator();
            i10 = 0;
            while (it5.hasNext()) {
                if ((((N1vNRFSd) it5.next()).aXYSYCVY() == null) && (i10 = i10 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (i10 <= 1) {
            return;
        }
        List list4 = this.eszJ2B0a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list4) {
            if (((N1vNRFSd) obj).aXYSYCVY() == null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it6 = arrayList.iterator();
        while (it6.hasNext()) {
            arrayList2.add(((N1vNRFSd) it6.next()).eLbhX59K());
        }
        throw new IllegalArgumentException(("At most one variable-length numeric field in a row is allowed, but got several: " + arrayList2 + ". Parsing is undefined: for example, with variable-length month number and variable-length day of month, '111' can be parsed as Jan 11th or Nov 1st.").toString());
    }

    public final List eLbhX59K() {
        return this.eszJ2B0a;
    }

    @Override // kotlinx.datetime.internal.format.parser.U080F
    public Object eszJ2B0a(Object obj, CharSequence input, int i10) {
        Intrinsics.checkNotNullParameter(input, "input");
        if (this.aXYSYCVY + i10 > input.length()) {
            return Lx1jI.eszJ2B0a.eszJ2B0a(i10, new MY3jR());
        }
        Ref.IntRef intRef = new Ref.IntRef();
        while (intRef.element + i10 < input.length() && Character.isDigit(input.charAt(intRef.element + i10))) {
            intRef.element++;
        }
        if (intRef.element < this.aXYSYCVY) {
            return Lx1jI.eszJ2B0a.eszJ2B0a(i10, new AAnYcst(intRef, this));
        }
        int size = this.eszJ2B0a.size();
        int i11 = 0;
        while (i11 < size) {
            Integer numAXYSYCVY = ((N1vNRFSd) this.eszJ2B0a.get(i11)).aXYSYCVY();
            int iIntValue = (numAXYSYCVY != null ? numAXYSYCVY.intValue() : (intRef.element - this.aXYSYCVY) + 1) + i10;
            String string = input.subSequence(i10, iIntValue).toString();
            W7Cnq5 w7Cnq5EszJ2B0a = ((N1vNRFSd) this.eszJ2B0a.get(i11)).eszJ2B0a(obj, string);
            if (w7Cnq5EszJ2B0a != null) {
                return Lx1jI.eszJ2B0a.eszJ2B0a(i10, new RFQ3AA8(string, this, i11, w7Cnq5EszJ2B0a));
            }
            i11++;
            i10 = iIntValue;
        }
        return Lx1jI.eszJ2B0a.aXYSYCVY(i10);
    }

    public String toString() {
        return zDWsfFRp();
    }

    public final String zDWsfFRp() {
        List<N1vNRFSd> list = this.eszJ2B0a;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (N1vNRFSd n1vNRFSd : list) {
            StringBuilder sb2 = new StringBuilder();
            Integer numAXYSYCVY = n1vNRFSd.aXYSYCVY();
            sb2.append(numAXYSYCVY == null ? "at least one digit" : numAXYSYCVY + " digits");
            sb2.append(" for ");
            sb2.append(n1vNRFSd.eLbhX59K());
            arrayList.add(sb2.toString());
        }
        if (this.eLbhX59K) {
            return "a number with at least " + this.aXYSYCVY + " digits: " + arrayList;
        }
        return "a number with exactly " + this.aXYSYCVY + " digits: " + arrayList;
    }
}
