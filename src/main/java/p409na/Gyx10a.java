package p409na;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import p499qa.PGzD6265;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Gyx10a extends PGzD6265 implements U080F {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Gyx10a(Map values) {
        super(true, values);
        Intrinsics.checkNotNullParameter(values, "values");
    }

    public String toString() {
        return "Headers " + entries();
    }
}
