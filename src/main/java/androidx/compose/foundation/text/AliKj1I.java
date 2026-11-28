package androidx.compose.foundation.text;

import androidx.compose.runtime.ANdw3bYe;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AliKj1I {
    public final int eszJ2B0a = 1;
    public final int aXYSYCVY = 2;
    public final int eLbhX59K = 4;
    public final androidx.compose.runtime.AjKBk zDWsfFRp = ANdw3bYe.eszJ2B0a(0);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
        public final /* synthetic */ androidx.collection.AfGFIA njNibPNp;
        public final /* synthetic */ AliKj1I vo5p9AUA;

        public MY3jR(androidx.collection.AfGFIA afGFIA, AliKj1I aliKj1I) {
            this.njNibPNp = afGFIA;
            this.vo5p9AUA = aliKj1I;
        }

        @Override // kotlinx.coroutines.flow.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final Object emit(androidx.compose.foundation.interaction.JQAVH jqavh, Continuation continuation) {
            int i10;
            if (jqavh instanceof androidx.compose.foundation.interaction.GU39Hcg ? true : jqavh instanceof androidx.compose.foundation.interaction.N1vNRFSd ? true : jqavh instanceof androidx.compose.foundation.interaction.U080F.AAnYcst) {
                this.njNibPNp.ivfTYNl(jqavh);
            } else if (jqavh instanceof androidx.compose.foundation.interaction.HicDZW) {
                this.njNibPNp.oZ7qYn(((androidx.compose.foundation.interaction.HicDZW) jqavh).eszJ2B0a());
            } else if (jqavh instanceof androidx.compose.foundation.interaction.XbU7b) {
                this.njNibPNp.oZ7qYn(((androidx.compose.foundation.interaction.XbU7b) jqavh).eszJ2B0a());
            } else if (jqavh instanceof androidx.compose.foundation.interaction.U080F.RFQ3AA8) {
                this.njNibPNp.oZ7qYn(((androidx.compose.foundation.interaction.U080F.RFQ3AA8) jqavh).eszJ2B0a());
            } else if (jqavh instanceof androidx.compose.foundation.interaction.U080F.MY3jR) {
                this.njNibPNp.oZ7qYn(((androidx.compose.foundation.interaction.U080F.MY3jR) jqavh).eszJ2B0a());
            }
            androidx.collection.AfGFIA afGFIA = this.njNibPNp;
            AliKj1I aliKj1I = this.vo5p9AUA;
            Object[] objArr = afGFIA.eszJ2B0a;
            int i11 = afGFIA.aXYSYCVY;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                androidx.compose.foundation.interaction.JQAVH jqavh2 = (androidx.compose.foundation.interaction.JQAVH) objArr[i13];
                if (jqavh2 instanceof androidx.compose.foundation.interaction.GU39Hcg) {
                    i10 = aliKj1I.aXYSYCVY;
                } else if (jqavh2 instanceof androidx.compose.foundation.interaction.N1vNRFSd) {
                    i10 = aliKj1I.eszJ2B0a;
                } else {
                    if (jqavh2 instanceof androidx.compose.foundation.interaction.U080F.AAnYcst) {
                        i10 = aliKj1I.eLbhX59K;
                    }
                }
                i12 |= i10;
            }
            this.vo5p9AUA.zDWsfFRp.dUI84(i12);
            return Unit.INSTANCE;
        }
    }

    public final boolean dUI84() {
        return (this.zDWsfFRp.zDWsfFRp() & this.aXYSYCVY) != 0;
    }

    public final Object ivfTYNl(androidx.compose.foundation.interaction.Lx1jI lx1jI, Continuation continuation) {
        Object objCollect = lx1jI.eLbhX59K().collect(new MY3jR(new androidx.collection.AfGFIA(0, 1, null), this), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public final boolean oZ7qYn() {
        return (this.zDWsfFRp.zDWsfFRp() & this.eLbhX59K) != 0;
    }

    public final boolean osx7Pl0E() {
        return (this.zDWsfFRp.zDWsfFRp() & this.eszJ2B0a) != 0;
    }
}
