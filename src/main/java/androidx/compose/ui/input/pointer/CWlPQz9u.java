package androidx.compose.ui.input.pointer;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class CWlPQz9u implements Function1 {
    public I1KGSb0S njNibPNp;

    public final void aXYSYCVY(I1KGSb0S i1KGSb0S) {
        this.njNibPNp = i1KGSb0S;
    }

    public void eszJ2B0a(boolean z10) {
        I1KGSb0S i1KGSb0S = this.njNibPNp;
        if (i1KGSb0S == null) {
            return;
        }
        i1KGSb0S.q1ORKN(z10);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        eszJ2B0a(((Boolean) obj).booleanValue());
        return Unit.INSTANCE;
    }
}
