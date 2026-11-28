package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.HTDmd;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.ui.layout.Q5YIo;
import androidx.compose.ui.layout.TPlO3;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class ZKBAd {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ int $index;
        final /* synthetic */ Object $key;
        final /* synthetic */ EY5bX $pinnedItemList;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(Object obj, int i10, EY5bX eY5bX, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2, int i11) {
            super(2);
            this.$key = obj;
            this.$index = i10;
            this.$pinnedItemList = eY5bX;
            this.$content = function2;
            this.$$changed = i11;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            ZKBAd.eszJ2B0a(this.$key, this.$index, this.$pinnedItemList, this.$content, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ GMtmhHQ $pinnableItem;

        /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.ZKBAd$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0371MY3jR implements androidx.compose.runtime.UvR31Td {
            public final /* synthetic */ GMtmhHQ eszJ2B0a;

            public C0371MY3jR(GMtmhHQ gMtmhHQ) {
                this.eszJ2B0a = gMtmhHQ;
            }

            @Override // androidx.compose.runtime.UvR31Td
            public void dispose() {
                this.eszJ2B0a.osx7Pl0E();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(GMtmhHQ gMtmhHQ) {
            super(1);
            this.$pinnableItem = gMtmhHQ;
        }

        @Override // kotlin.jvm.functions.Function1
        public final androidx.compose.runtime.UvR31Td invoke(androidx.compose.runtime.O0DWnU o0DWnU) {
            return new C0371MY3jR(this.$pinnableItem);
        }
    }

    public static final void eszJ2B0a(Object obj, int i10, EY5bX eY5bX, Function2 function2, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-2079116560);
        if ((i11 & 6) == 0) {
            i12 = (sFMiYaMK94T.aNB31q(obj) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= sFMiYaMK94T.n84TFkA9(i10) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(eY5bX) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function2) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i12 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-2079116560, i12, -1, "androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItem (LazyLayoutPinnableItem.kt:52)");
            }
            boolean zMTWLV = sFMiYaMK94T.mTWLV(obj) | sFMiYaMK94T.mTWLV(eY5bX);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new GMtmhHQ(obj, eY5bX);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            GMtmhHQ gMtmhHQ = (GMtmhHQ) objSgXstV;
            gMtmhHQ.dUI84(i10);
            gMtmhHQ.rjljd6i((TPlO3) sFMiYaMK94T.gA0EO(Q5YIo.eszJ2B0a()));
            boolean zMTWLV2 = sFMiYaMK94T.mTWLV(gMtmhHQ);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zMTWLV2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new MY3jR(gMtmhHQ);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            androidx.compose.runtime.CWlPQz9u.eLbhX59K(gMtmhHQ, (Function1) objSgXstV2, sFMiYaMK94T, 0);
            androidx.compose.runtime.LksRT6.eszJ2B0a(Q5YIo.eszJ2B0a().zDWsfFRp(gMtmhHQ), function2, sFMiYaMK94T, ((i12 >> 6) & 112) | HTDmd.rjljd6i);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(obj, i10, eY5bX, function2, i11));
        }
    }
}
