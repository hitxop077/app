package androidx.compose.foundation.layout;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AXWzg4r implements androidx.compose.ui.modifier.LNd998w {
    public ANa7XE ivfTYNl;
    public final Function1 zDWsfFRp;

    public AXWzg4r(Function1 function1) {
        this.zDWsfFRp = function1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AXWzg4r) && ((AXWzg4r) obj).zDWsfFRp == this.zDWsfFRp;
    }

    public int hashCode() {
        return this.zDWsfFRp.hashCode();
    }

    @Override // androidx.compose.ui.modifier.LNd998w
    public void oZ7qYn(androidx.compose.ui.modifier.Lx1jI lx1jI) {
        ANa7XE aNa7XE = (ANa7XE) lx1jI.yxejkub(IDClkQ0.eszJ2B0a());
        if (Intrinsics.areEqual(aNa7XE, this.ivfTYNl)) {
            return;
        }
        this.ivfTYNl = aNa7XE;
        this.zDWsfFRp.invoke(aNa7XE);
    }
}
