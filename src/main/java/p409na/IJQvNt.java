package p409na;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p269io.ktor.utils.io.RkdvoZ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class IJQvNt implements RkdvoZ {
    public static final IJQvNt INSTANCE = new IJQvNt();

    private IJQvNt() {
    }

    @Override // p269io.ktor.utils.io.RkdvoZ
    public TPlO3 jvmDeserialize(byte[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return ECK8f.eLbhX59K(StringsKt.decodeToString(value));
    }

    @Override // p269io.ktor.utils.io.RkdvoZ
    public byte[] jvmSerialize(TPlO3 value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return StringsKt.encodeToByteArray(value.getUrlString());
    }
}
