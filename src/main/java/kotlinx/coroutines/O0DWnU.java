package kotlinx.coroutines;

import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class O0DWnU extends AbstractCoroutineContextElement {
    public static final MY3jR vo5p9AUA = new MY3jR(null);
    public final String njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements CoroutineContext.Key {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public O0DWnU(String str) {
        super(vo5p9AUA);
        this.njNibPNp = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof O0DWnU) && Intrinsics.areEqual(this.njNibPNp, ((O0DWnU) obj).njNibPNp);
    }

    public int hashCode() {
        return this.njNibPNp.hashCode();
    }

    public final String jAM6dcNA() {
        return this.njNibPNp;
    }

    public String toString() {
        return "CoroutineName(" + this.njNibPNp + ')';
    }
}
