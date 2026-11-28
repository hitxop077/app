package Db;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonNull;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class IMpOqqn implements p739yb.AAnYcst {
    public static final IMpOqqn eszJ2B0a = new IMpOqqn();
    public static final Ab.XbU7b aXYSYCVY = Ab.Bv3FS.oZ7qYn("kotlinx.serialization.json.JsonNull", Ab.VVpVRy.AAnYcst.eszJ2B0a, new Ab.XbU7b[0], null, 8, null);

    @Override // p739yb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public JsonNull deserialize(Bb.N1vNRFSd decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        NUIvmoc.dUI84(decoder);
        if (decoder.egsKh()) {
            throw new kotlinx.serialization.json.internal.LksRT6("Expected 'null' literal");
        }
        decoder.osx7Pl0E();
        return JsonNull.INSTANCE;
    }

    @Override // p739yb.VI3TfJlk
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public void serialize(Bb.XbU7b encoder, JsonNull value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        NUIvmoc.oZ7qYn(encoder);
        encoder.mK94T();
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public Ab.XbU7b getDescriptor() {
        return aXYSYCVY;
    }
}
