package kotlinx.datetime.internal.format.parser;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class VI3TfJlk {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        final /* synthetic */ Object $conflictingValue;
        final /* synthetic */ kotlinx.datetime.internal.format.parser.MY3jR $this_setWithoutReassigning;
        final /* synthetic */ Object $value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Object obj, Object obj2, kotlinx.datetime.internal.format.parser.MY3jR mY3jR) {
            super(0);
            this.$conflictingValue = obj;
            this.$value = obj2;
            this.$this_setWithoutReassigning = mY3jR;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "Attempting to assign conflicting values '" + this.$conflictingValue + "' and '" + this.$value + "' to field '" + this.$this_setWithoutReassigning.getName() + '\'';
        }
    }

    public static final Object eLbhX59K(kotlinx.datetime.internal.format.parser.MY3jR mY3jR, Object obj, Object obj2, int i10, int i11) {
        Object objELbhX59K = mY3jR.eLbhX59K(obj, obj2);
        return objELbhX59K == null ? Lx1jI.eszJ2B0a.aXYSYCVY(i11) : Lx1jI.eszJ2B0a.eszJ2B0a(i10, new MY3jR(objELbhX59K, obj2, mY3jR));
    }

    public static final Gyx10a eszJ2B0a(Integer num, Integer num2, Integer num3, kotlinx.datetime.internal.format.parser.MY3jR setter, String name, Integer num4) {
        Intrinsics.checkNotNullParameter(setter, "setter");
        Intrinsics.checkNotNullParameter(name, "name");
        List listMutableListOf = CollectionsKt.mutableListOf(zDWsfFRp(num, num2, num3, setter, name, true));
        if (num4 != null) {
            listMutableListOf.add(ivfTYNl(num, num4, num3, setter, name, false, 32, null));
            listMutableListOf.add(new Gyx10a(CollectionsKt.listOf((Object[]) new U080F[]{new NUIvmoc(ku.XbU7b.ANY_NON_NULL_MARKER), new GU39Hcg(CollectionsKt.listOf(new Jg4Z0Io9(Integer.valueOf(num4.intValue() + 1), num2, setter, name, false)))}), CollectionsKt.emptyList()));
        } else {
            listMutableListOf.add(ivfTYNl(num, num2, num3, setter, name, false, 32, null));
        }
        return new Gyx10a(CollectionsKt.emptyList(), listMutableListOf);
    }

    public static /* synthetic */ Gyx10a ivfTYNl(Integer num, Integer num2, Integer num3, kotlinx.datetime.internal.format.parser.MY3jR mY3jR, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 32) != 0) {
            z10 = false;
        }
        return zDWsfFRp(num, num2, num3, mY3jR, str, z10);
    }

    public static final Gyx10a osx7Pl0E(boolean z10, kotlinx.datetime.internal.format.parser.MY3jR mY3jR, String str, int i10, int i11) {
        if (i11 < (z10 ? 1 : 0) + 1) {
            throw new IllegalStateException("Check failed.");
        }
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        if (z10) {
            listCreateListBuilder.add(new NUIvmoc(Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER));
        }
        listCreateListBuilder.add(new GU39Hcg(CollectionsKt.listOf(new Jg4Z0Io9(Integer.valueOf(i10 - (z10 ? 1 : 0)), Integer.valueOf(i11 - (z10 ? 1 : 0)), mY3jR, str, z10))));
        return new Gyx10a(CollectionsKt.build(listCreateListBuilder), CollectionsKt.emptyList());
    }

    public static final Gyx10a zDWsfFRp(Integer num, Integer num2, Integer num3, kotlinx.datetime.internal.format.parser.MY3jR setter, String name, boolean z10) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(setter, "setter");
        Intrinsics.checkNotNullParameter(name, "name");
        int iIntValue2 = (num != null ? num.intValue() : 1) + (z10 ? 1 : 0);
        if (num2 != null) {
            iIntValue = num2.intValue();
            if (z10) {
                iIntValue++;
            }
        } else {
            iIntValue = IntCompanionObject.MAX_VALUE;
        }
        int iIntValue3 = num3 != null ? num3.intValue() : 0;
        int iMin = Math.min(iIntValue, iIntValue3);
        if (iIntValue2 >= iMin) {
            return osx7Pl0E(z10, setter, name, iIntValue2, iIntValue);
        }
        Gyx10a gyx10aOsx7Pl0E = osx7Pl0E(z10, setter, name, iIntValue2, iIntValue2);
        while (iIntValue2 < iMin) {
            iIntValue2++;
            gyx10aOsx7Pl0E = new Gyx10a(CollectionsKt.emptyList(), CollectionsKt.listOf((Object[]) new Gyx10a[]{osx7Pl0E(z10, setter, name, iIntValue2, iIntValue2), SFMiYa.aXYSYCVY(CollectionsKt.listOf((Object[]) new Gyx10a[]{new Gyx10a(CollectionsKt.listOf(new NUIvmoc(" ")), CollectionsKt.emptyList()), gyx10aOsx7Pl0E}))}));
        }
        if (iIntValue3 > iIntValue) {
            return SFMiYa.aXYSYCVY(CollectionsKt.listOf((Object[]) new Gyx10a[]{new Gyx10a(CollectionsKt.listOf(new NUIvmoc(StringsKt.repeat(" ", iIntValue3 - iIntValue))), CollectionsKt.emptyList()), gyx10aOsx7Pl0E}));
        }
        return iIntValue3 == iIntValue ? gyx10aOsx7Pl0E : new Gyx10a(CollectionsKt.emptyList(), CollectionsKt.listOf((Object[]) new Gyx10a[]{osx7Pl0E(z10, setter, name, iIntValue3 + 1, iIntValue), gyx10aOsx7Pl0E}));
    }
}
