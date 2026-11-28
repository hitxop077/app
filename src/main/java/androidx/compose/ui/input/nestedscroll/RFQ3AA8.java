package androidx.compose.ui.input.nestedscroll;

import androidx.compose.ui.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RFQ3AA8 {
    public static /* synthetic */ JQAVH aXYSYCVY(JQAVH jqavh, MY3jR mY3jR, AAnYcst aAnYcst, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            aAnYcst = null;
        }
        return eszJ2B0a(jqavh, mY3jR, aAnYcst);
    }

    public static final JQAVH eszJ2B0a(JQAVH jqavh, MY3jR mY3jR, AAnYcst aAnYcst) {
        return jqavh.ivfTYNl(new NestedScrollElement(mY3jR, aAnYcst));
    }
}
