package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.QLaNltKD;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Lx1jI extends androidx.compose.foundation.lazy.layout.U080F implements LksRT6 {
    public List aXYSYCVY;
    public final QLaNltKD eszJ2B0a = new QLaNltKD();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ Object $contentType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Object obj) {
            super(1);
            this.$contentType = obj;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).intValue());
        }

        public final Object invoke(int i10) {
            return this.$contentType;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ Object $key;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Object obj) {
            super(1);
            this.$key = obj;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).intValue());
        }

        public final Object invoke(int i10) {
            return this.$key;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function4 {
        final /* synthetic */ Function3<androidx.compose.foundation.lazy.RFQ3AA8, androidx.compose.runtime.SFMiYa, Integer, Unit> $content;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RFQ3AA8(Function3<? super androidx.compose.foundation.lazy.RFQ3AA8, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function3) {
            super(4);
            this.$content = function3;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            invoke((androidx.compose.foundation.lazy.RFQ3AA8) obj, ((Number) obj2).intValue(), (androidx.compose.runtime.SFMiYa) obj3, ((Number) obj4).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.foundation.lazy.RFQ3AA8 rfq3aa8, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
            if ((i11 & 6) == 0) {
                i11 |= sFMiYa.mTWLV(rfq3aa8) ? 4 : 2;
            }
            if ((i11 & 131) == 130 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1010194746, i11, -1, "androidx.compose.foundation.lazy.LazyListIntervalContent.item.<anonymous> (LazyListIntervalContent.kt:58)");
            }
            this.$content.invoke(rfq3aa8, sFMiYa, Integer.valueOf(i11 & 14));
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    public Lx1jI(Function1 function1) {
        function1.invoke(this);
    }

    @Override // androidx.compose.foundation.lazy.LksRT6
    public void eszJ2B0a(Object obj, Object obj2, Function3 function3) {
        q1ORKN().eLbhX59K(1, new JQAVH(obj != null ? new MY3jR(obj) : null, new AAnYcst(obj2), androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1010194746, true, new RFQ3AA8(function3))));
    }

    @Override // androidx.compose.foundation.lazy.layout.U080F
    /* JADX INFO: renamed from: mTWLV, reason: merged with bridge method [inline-methods] */
    public QLaNltKD q1ORKN() {
        return this.eszJ2B0a;
    }

    @Override // androidx.compose.foundation.lazy.LksRT6
    public void rjljd6i(int i10, Function1 function1, Function1 function2, Function4 function4) {
        q1ORKN().eLbhX59K(i10, new JQAVH(function1, function2, function4));
    }

    public final List yxejkub() {
        List list = this.aXYSYCVY;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    @Override // androidx.compose.foundation.lazy.LksRT6
    public void zPJpxWz(Object obj, Object obj2, Function3 function3) {
        List arrayList = this.aXYSYCVY;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.aXYSYCVY = arrayList;
        }
        arrayList.add(Integer.valueOf(q1ORKN().aXYSYCVY()));
        eszJ2B0a(obj, obj2, function3);
    }
}
