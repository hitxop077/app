package androidx.compose.foundation.pager;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FjjWA4N;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst extends AliKj1I {
    public static final RFQ3AA8 myMyVU = new RFQ3AA8(null);
    public static final androidx.compose.runtime.saveable.JQAVH sgXstV = androidx.compose.runtime.saveable.MY3jR.eszJ2B0a(MY3jR.INSTANCE, C0372AAnYcst.INSTANCE);
    public FjjWA4N f4bPf;

    /* JADX INFO: renamed from: androidx.compose.foundation.pager.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0372AAnYcst extends Lambda implements Function1 {
        public static final C0372AAnYcst INSTANCE = new C0372AAnYcst();

        /* JADX INFO: renamed from: androidx.compose.foundation.pager.AAnYcst$AAnYcst$MY3jR */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function0 {
            final /* synthetic */ List<Object> $it;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(List<? extends Object> list) {
                super(0);
                this.$it = list;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                Object obj = this.$it.get(2);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                return (Integer) obj;
            }
        }

        public C0372AAnYcst() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final AAnYcst invoke(List<? extends Object> list) {
            Object obj = list.get(0);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj).intValue();
            Object obj2 = list.get(1);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Float");
            return new AAnYcst(iIntValue, ((Float) obj2).floatValue(), new MY3jR(list));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function2 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final List<Object> invoke(androidx.compose.runtime.saveable.Bv3FS bv3FS, AAnYcst aAnYcst) {
            return CollectionsKt.listOf(Integer.valueOf(aAnYcst.bsO5Vo()), Float.valueOf(RangesKt.coerceIn(aAnYcst.sMxPLer(), -0.5f, 0.5f)), Integer.valueOf(aAnYcst.fk0tr()));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public /* synthetic */ RFQ3AA8(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final androidx.compose.runtime.saveable.JQAVH eszJ2B0a() {
            return AAnYcst.sgXstV;
        }

        public RFQ3AA8() {
        }
    }

    public AAnYcst(int i10, float f10, Function0 function0) {
        super(i10, f10);
        this.f4bPf = AWBQ0Hz.ivfTYNl(function0, null, 2, null);
    }

    public final FjjWA4N e13FQ6() {
        return this.f4bPf;
    }

    @Override // androidx.compose.foundation.pager.AliKj1I
    public int fk0tr() {
        return ((Number) ((Function0) this.f4bPf.getValue()).invoke()).intValue();
    }
}
