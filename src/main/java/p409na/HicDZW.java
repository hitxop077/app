package p409na;

import java.util.List;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class HicDZW implements U080F {
    public static final HicDZW eLbhX59K = new HicDZW();

    @Override // p499qa.H8UuVVi
    public boolean aXYSYCVY() {
        return true;
    }

    @Override // p499qa.H8UuVVi
    public void eLbhX59K(Function2 function2) {
        U080F.AAnYcst.eszJ2B0a(this, function2);
    }

    @Override // p499qa.H8UuVVi
    public Set entries() {
        return SetsKt.emptySet();
    }

    @Override // p499qa.H8UuVVi
    public List eszJ2B0a(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return null;
    }

    @Override // p499qa.H8UuVVi
    public String get(String str) {
        return U080F.AAnYcst.aXYSYCVY(this, str);
    }

    @Override // p499qa.H8UuVVi
    public Set names() {
        return SetsKt.emptySet();
    }

    public String toString() {
        return "Headers " + entries();
    }
}
