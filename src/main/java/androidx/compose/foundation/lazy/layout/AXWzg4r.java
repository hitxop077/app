package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AXWzg4r {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $index;
        final /* synthetic */ JmXmcSi $itemProvider;
        final /* synthetic */ Object $key;
        final /* synthetic */ Object $saveableStateHolder;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(JmXmcSi jmXmcSi, Object obj, int i10, Object obj2, int i11) {
            super(2);
            this.$itemProvider = jmXmcSi;
            this.$saveableStateHolder = obj;
            this.$index = i10;
            this.$key = obj2;
            this.$$changed = i11;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            AXWzg4r.eszJ2B0a(this.$itemProvider, this.$saveableStateHolder, this.$index, this.$key, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function2 {
        final /* synthetic */ int $index;
        final /* synthetic */ JmXmcSi $itemProvider;
        final /* synthetic */ Object $key;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(JmXmcSi jmXmcSi, int i10, Object obj) {
            super(2);
            this.$itemProvider = jmXmcSi;
            this.$index = i10;
            this.$key = obj;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(980966366, i10, -1, "androidx.compose.foundation.lazy.layout.SkippableItem.<anonymous> (LazyLayoutItemContentFactory.kt:135)");
            }
            this.$itemProvider.Item(this.$index, this.$key, sFMiYa, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    public static final void eszJ2B0a(JmXmcSi jmXmcSi, Object obj, int i10, Object obj2, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1439843069);
        if ((i11 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(jmXmcSi) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(obj) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= sFMiYaMK94T.n84TFkA9(i10) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(obj2) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i12 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1439843069, i12, -1, "androidx.compose.foundation.lazy.layout.SkippableItem (LazyLayoutItemContentFactory.kt:133)");
            }
            ((androidx.compose.runtime.saveable.LNd998w) obj).ivfTYNl(obj2, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(980966366, true, new MY3jR(jmXmcSi, i10, obj2), sFMiYaMK94T, 54), sFMiYaMK94T, 48);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(jmXmcSi, obj, i10, obj2, i11));
        }
    }
}
