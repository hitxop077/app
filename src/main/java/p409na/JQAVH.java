package p409na;

import java.util.List;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class JQAVH implements ZKBAd {
    public static final JQAVH eLbhX59K = new JQAVH();

    @Override // p499qa.H8UuVVi
    public boolean aXYSYCVY() {
        return true;
    }

    @Override // p499qa.H8UuVVi
    public void eLbhX59K(Function2 function2) {
        ZKBAd.AAnYcst.eszJ2B0a(this, function2);
    }

    @Override // p499qa.H8UuVVi
    public Set entries() {
        return SetsKt.emptySet();
    }

    public boolean equals(Object obj) {
        return (obj instanceof ZKBAd) && ((ZKBAd) obj).isEmpty();
    }

    @Override // p499qa.H8UuVVi
    public List eszJ2B0a(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return null;
    }

    @Override // p499qa.H8UuVVi
    public boolean isEmpty() {
        return true;
    }

    @Override // p499qa.H8UuVVi
    public Set names() {
        return SetsKt.emptySet();
    }

    public String toString() {
        return "Parameters " + entries();
    }
}
