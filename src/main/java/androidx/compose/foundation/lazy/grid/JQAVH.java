package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.layout.QLaNltKD;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JQAVH extends androidx.compose.foundation.lazy.layout.U080F implements AliKj1I {
    public boolean eLbhX59K;
    public static final AAnYcst zDWsfFRp = new AAnYcst(null);
    public static final int ivfTYNl = 8;
    public static final Function2 osx7Pl0E = MY3jR.INSTANCE;
    public final Qq2TyU2J eszJ2B0a = new Qq2TyU2J(this);
    public final QLaNltKD aXYSYCVY = new QLaNltKD();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function2 {
        final /* synthetic */ Function1<Gyx10a, androidx.compose.foundation.lazy.grid.RFQ3AA8> $span;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LNd998w(Function1<? super Gyx10a, androidx.compose.foundation.lazy.grid.RFQ3AA8> function1) {
            super(2);
            this.$span = function1;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return androidx.compose.foundation.lazy.grid.RFQ3AA8.eszJ2B0a(m90invoke_orMbw((Gyx10a) obj, ((Number) obj2).intValue()));
        }

        /* JADX INFO: renamed from: invoke-_-orMbw, reason: not valid java name */
        public final long m90invoke_orMbw(Gyx10a gyx10a, int i10) {
            return this.$span.invoke(gyx10a).dUI84();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function2 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return androidx.compose.foundation.lazy.grid.RFQ3AA8.eszJ2B0a(m91invoke_orMbw((Gyx10a) obj, ((Number) obj2).intValue()));
        }

        /* JADX INFO: renamed from: invoke-_-orMbw, reason: not valid java name */
        public final long m91invoke_orMbw(Gyx10a gyx10a, int i10) {
            return EY5bX.eszJ2B0a(1);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function1 {
        final /* synthetic */ Object $contentType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(Object obj) {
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
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        final /* synthetic */ Object $key;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Object obj) {
            super(1);
            this.$key = obj;
        }

        public final Object invoke(int i10) {
            return this.$key;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).intValue());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function4 {
        final /* synthetic */ Function3<U080F, androidx.compose.runtime.SFMiYa, Integer, Unit> $content;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public XbU7b(Function3<? super U080F, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function3) {
            super(4);
            this.$content = function3;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            invoke((U080F) obj, ((Number) obj2).intValue(), (androidx.compose.runtime.SFMiYa) obj3, ((Number) obj4).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(U080F u080f, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
            if ((i11 & 6) == 0) {
                i11 |= sFMiYa.mTWLV(u080f) ? 4 : 2;
            }
            if ((i11 & 131) == 130 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-34608120, i11, -1, "androidx.compose.foundation.lazy.grid.LazyGridIntervalContent.item.<anonymous> (LazyGridIntervalContent.kt:49)");
            }
            this.$content.invoke(u080f, sFMiYa, Integer.valueOf(i11 & 14));
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    public JQAVH(Function1 function1) {
        function1.invoke(this);
    }

    @Override // androidx.compose.foundation.lazy.grid.AliKj1I
    public void aXYSYCVY(Object obj, Function1 function1, Object obj2, Function3 function3) {
        q1ORKN().eLbhX59K(1, new HicDZW(obj != null ? new RFQ3AA8(obj) : null, function1 != null ? new LNd998w(function1) : osx7Pl0E, new N1vNRFSd(obj2), androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-34608120, true, new XbU7b(function3))));
        if (function1 != null) {
            this.eLbhX59K = true;
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.U080F
    /* JADX INFO: renamed from: mTWLV, reason: merged with bridge method [inline-methods] */
    public QLaNltKD q1ORKN() {
        return this.aXYSYCVY;
    }

    @Override // androidx.compose.foundation.lazy.grid.AliKj1I
    public void oZ7qYn(int i10, Function1 function1, Function2 function2, Function1 function3, Function4 function4) {
        q1ORKN().eLbhX59K(i10, new HicDZW(function1, function2 == null ? osx7Pl0E : function2, function3, function4));
        if (function2 != null) {
            this.eLbhX59K = true;
        }
    }

    public final Qq2TyU2J rJCQt16() {
        return this.eszJ2B0a;
    }

    public final boolean yxejkub() {
        return this.eLbhX59K;
    }
}
