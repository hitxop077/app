package androidx.compose.ui.tooling.animation;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b extends Lambda implements Function1 {
    public static final XbU7b INSTANCE = new XbU7b();

    public XbU7b() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(tmwql.RFQ3AA8 rfq3aa8) {
        return Boolean.valueOf(Intrinsics.areEqual(rfq3aa8.osx7Pl0E(), "remember"));
    }
}
