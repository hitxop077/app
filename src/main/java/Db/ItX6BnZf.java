package Db;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class ItX6BnZf implements p739yb.AAnYcst {
    public static final ItX6BnZf eszJ2B0a = new ItX6BnZf();
    public static final Ab.XbU7b aXYSYCVY = MY3jR.aXYSYCVY;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Ab.XbU7b {
        public static final MY3jR aXYSYCVY = new MY3jR();
        public static final String eLbhX59K = "kotlinx.serialization.json.JsonObject";
        public final /* synthetic */ Ab.XbU7b eszJ2B0a = p768zb.MY3jR.rjljd6i(p768zb.MY3jR.jdF33N(StringCompanionObject.INSTANCE), Gyx10a.eszJ2B0a).getDescriptor();

        @Override // Ab.XbU7b
        public boolean aXYSYCVY() {
            return this.eszJ2B0a.aXYSYCVY();
        }

        @Override // Ab.XbU7b
        public List dUI84(int i10) {
            return this.eszJ2B0a.dUI84(i10);
        }

        @Override // Ab.XbU7b
        public int eLbhX59K(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return this.eszJ2B0a.eLbhX59K(name);
        }

        @Override // Ab.XbU7b
        public List getAnnotations() {
            return this.eszJ2B0a.getAnnotations();
        }

        @Override // Ab.XbU7b
        public Ab.VVpVRy getKind() {
            return this.eszJ2B0a.getKind();
        }

        @Override // Ab.XbU7b
        public boolean isInline() {
            return this.eszJ2B0a.isInline();
        }

        @Override // Ab.XbU7b
        public int ivfTYNl() {
            return this.eszJ2B0a.ivfTYNl();
        }

        @Override // Ab.XbU7b
        public String oZ7qYn() {
            return eLbhX59K;
        }

        @Override // Ab.XbU7b
        public String osx7Pl0E(int i10) {
            return this.eszJ2B0a.osx7Pl0E(i10);
        }

        @Override // Ab.XbU7b
        public boolean rjljd6i(int i10) {
            return this.eszJ2B0a.rjljd6i(i10);
        }

        @Override // Ab.XbU7b
        public Ab.XbU7b zDWsfFRp(int i10) {
            return this.eszJ2B0a.zDWsfFRp(i10);
        }
    }

    @Override // p739yb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public JsonObject deserialize(Bb.N1vNRFSd decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        NUIvmoc.dUI84(decoder);
        return new JsonObject((Map) p768zb.MY3jR.rjljd6i(p768zb.MY3jR.jdF33N(StringCompanionObject.INSTANCE), Gyx10a.eszJ2B0a).deserialize(decoder));
    }

    @Override // p739yb.VI3TfJlk
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public void serialize(Bb.XbU7b encoder, JsonObject value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        NUIvmoc.oZ7qYn(encoder);
        p768zb.MY3jR.rjljd6i(p768zb.MY3jR.jdF33N(StringCompanionObject.INSTANCE), Gyx10a.eszJ2B0a).serialize(encoder, value);
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public Ab.XbU7b getDescriptor() {
        return aXYSYCVY;
    }
}
