package Db;

import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Gyx10a implements p739yb.AAnYcst {
    public static final Gyx10a eszJ2B0a = new Gyx10a();
    public static final Ab.XbU7b aXYSYCVY = Ab.Bv3FS.dUI84("kotlinx.serialization.json.JsonElement", Ab.LNd998w.AAnYcst.eszJ2B0a, new Ab.XbU7b[0], new Function1() { // from class: Db.Lx1jI
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return Gyx10a.oZ7qYn((Ab.MY3jR) obj);
        }
    });

    public static final Unit oZ7qYn(Ab.MY3jR buildSerialDescriptor) {
        Intrinsics.checkNotNullParameter(buildSerialDescriptor, "$this$buildSerialDescriptor");
        Ab.MY3jR.aXYSYCVY(buildSerialDescriptor, "JsonPrimitive", NUIvmoc.osx7Pl0E(new Function0() { // from class: Db.Bv3FS
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Gyx10a.rjljd6i();
            }
        }), null, false, 12, null);
        Ab.MY3jR.aXYSYCVY(buildSerialDescriptor, "JsonNull", NUIvmoc.osx7Pl0E(new Function0() { // from class: Db.VVpVRy
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Gyx10a.zPJpxWz();
            }
        }), null, false, 12, null);
        Ab.MY3jR.aXYSYCVY(buildSerialDescriptor, "JsonLiteral", NUIvmoc.osx7Pl0E(new Function0() { // from class: Db.SFMiYa
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Gyx10a.qLLw0g();
            }
        }), null, false, 12, null);
        Ab.MY3jR.aXYSYCVY(buildSerialDescriptor, "JsonObject", NUIvmoc.osx7Pl0E(new Function0() { // from class: Db.U080F
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Gyx10a.q1ORKN();
            }
        }), null, false, 12, null);
        Ab.MY3jR.aXYSYCVY(buildSerialDescriptor, "JsonArray", NUIvmoc.osx7Pl0E(new Function0() { // from class: Db.VI3TfJlk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Gyx10a.uTIfLNK0();
            }
        }), null, false, 12, null);
        return Unit.INSTANCE;
    }

    public static final Ab.XbU7b q1ORKN() {
        return ItX6BnZf.eszJ2B0a.getDescriptor();
    }

    public static final Ab.XbU7b qLLw0g() {
        return H8UuVVi.eszJ2B0a.getDescriptor();
    }

    public static final Ab.XbU7b rjljd6i() {
        return GMtmhHQ.eszJ2B0a.getDescriptor();
    }

    public static final Ab.XbU7b uTIfLNK0() {
        return LNd998w.eszJ2B0a.getDescriptor();
    }

    public static final Ab.XbU7b zPJpxWz() {
        return IMpOqqn.eszJ2B0a.getDescriptor();
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public Ab.XbU7b getDescriptor() {
        return aXYSYCVY;
    }

    @Override // p739yb.MY3jR
    /* JADX INFO: renamed from: uYRSwDm, reason: merged with bridge method [inline-methods] */
    public JsonElement deserialize(Bb.N1vNRFSd decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return NUIvmoc.zDWsfFRp(decoder).bsO5Vo();
    }

    @Override // p739yb.VI3TfJlk
    /* JADX INFO: renamed from: yxejkub, reason: merged with bridge method [inline-methods] */
    public void serialize(Bb.XbU7b encoder, JsonElement value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        NUIvmoc.oZ7qYn(encoder);
        if (value instanceof JsonPrimitive) {
            encoder.q1ORKN(GMtmhHQ.eszJ2B0a, value);
        } else if (value instanceof JsonObject) {
            encoder.q1ORKN(ItX6BnZf.eszJ2B0a, value);
        } else {
            if (!(value instanceof JsonArray)) {
                throw new NoWhenBranchMatchedException();
            }
            encoder.q1ORKN(LNd998w.eszJ2B0a, value);
        }
    }
}
