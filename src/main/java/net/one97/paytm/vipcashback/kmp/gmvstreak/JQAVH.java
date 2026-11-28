package net.one97.paytm.vipcashback.kmp.gmvstreak;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class JQAVH {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends JQAVH {
        public final List eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(List items) {
            super(null);
            Intrinsics.checkNotNullParameter(items, "items");
            this.eszJ2B0a = items;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((AAnYcst) obj).eszJ2B0a);
        }

        public final List eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "Success(items=" + this.eszJ2B0a + ')';
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends JQAVH {
        public static final MY3jR eszJ2B0a = new MY3jR();

        public MY3jR() {
            super(null);
        }
    }

    public /* synthetic */ JQAVH(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public JQAVH() {
    }
}
