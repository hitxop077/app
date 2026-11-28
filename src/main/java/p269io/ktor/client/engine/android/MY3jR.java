package p269io.ktor.client.engine.android;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p269io.ktor.client.engine.AAnYcst;
import p269io.ktor.client.engine.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR implements Lx1jI {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public boolean equals(Object obj) {
        return this == obj || (obj instanceof MY3jR);
    }

    @Override // p269io.ktor.client.engine.Lx1jI
    public AAnYcst eszJ2B0a(Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        GU39Hcg gU39Hcg = new GU39Hcg();
        block.invoke(gU39Hcg);
        return new LNd998w(gU39Hcg);
    }

    public int hashCode() {
        return 885084173;
    }

    public String toString() {
        return SDKConstants.OS_TYPE;
    }
}
