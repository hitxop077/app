package androidx.compose.runtime;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class QChIE25g implements B7jyquGm {
    public final Function1 njNibPNp;
    public UvR31Td vo5p9AUA;

    public QChIE25g(Function1 function1) {
        this.njNibPNp = function1;
    }

    @Override // androidx.compose.runtime.B7jyquGm
    public void onForgotten() {
        UvR31Td uvR31Td = this.vo5p9AUA;
        if (uvR31Td != null) {
            uvR31Td.dispose();
        }
        this.vo5p9AUA = null;
    }

    @Override // androidx.compose.runtime.B7jyquGm
    public void onRemembered() {
        this.vo5p9AUA = (UvR31Td) this.njNibPNp.invoke(CWlPQz9u.eszJ2B0a);
    }

    @Override // androidx.compose.runtime.B7jyquGm
    public void onAbandoned() {
    }
}
