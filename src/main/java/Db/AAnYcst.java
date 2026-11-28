package Db;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.internal.B7egvu;
import kotlinx.serialization.json.internal.Db8eU7XV;
import kotlinx.serialization.json.internal.FsJiNjAN;
import kotlinx.serialization.json.internal.I1KGSb0S;
import kotlinx.serialization.json.internal.RNKsLmd;
import kotlinx.serialization.json.internal.ZQB7k;
import kotlinx.serialization.json.internal.ZTkvew3;
import kotlinx.serialization.json.internal.ZnYtB8l;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AAnYcst implements p739yb.O5Z56VT6 {
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public final Eb.AAnYcst aXYSYCVY;
    public final kotlinx.serialization.json.internal.Jg4Z0Io9 eLbhX59K;
    public final W7Cnq5 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AAnYcst {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
            super(new W7Cnq5(false, false, false, false, false, false, null, false, false, null, false, false, null, false, false, false, null, 131071, null), Eb.RFQ3AA8.eszJ2B0a(), null);
        }
    }

    public /* synthetic */ AAnYcst(W7Cnq5 w7Cnq5, Eb.AAnYcst aAnYcst, DefaultConstructorMarker defaultConstructorMarker) {
        this(w7Cnq5, aAnYcst);
    }

    @Override // p739yb.O5Z56VT6
    public final String aXYSYCVY(p739yb.VI3TfJlk serializer, Object obj) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        I1KGSb0S i1KGSb0S = new I1KGSb0S();
        try {
            RNKsLmd.eszJ2B0a(this, i1KGSb0S, serializer, obj);
            return i1KGSb0S.toString();
        } finally {
            i1KGSb0S.oZ7qYn();
        }
    }

    public final kotlinx.serialization.json.internal.Jg4Z0Io9 dUI84() {
        return this.eLbhX59K;
    }

    public final Object eLbhX59K(p739yb.MY3jR deserializer, JsonElement element) {
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        Intrinsics.checkNotNullParameter(element, "element");
        return ZnYtB8l.eszJ2B0a(this, element, deserializer);
    }

    @Override // p739yb.VVpVRy
    public Eb.AAnYcst eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public final JsonElement ivfTYNl(p739yb.VI3TfJlk serializer, Object obj) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        return B7egvu.zDWsfFRp(this, obj, serializer);
    }

    public final JsonElement oZ7qYn(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        return (JsonElement) zDWsfFRp(Gyx10a.eszJ2B0a, string);
    }

    public final W7Cnq5 osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public final Object zDWsfFRp(p739yb.MY3jR deserializer, String string) {
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        Intrinsics.checkNotNullParameter(string, "string");
        ZTkvew3 zTkvew3EszJ2B0a = ZQB7k.eszJ2B0a(this, string);
        Object objMK94T = new FsJiNjAN(this, Db8eU7XV.OBJ, zTkvew3EszJ2B0a, deserializer.getDescriptor(), null).mK94T(deserializer);
        zTkvew3EszJ2B0a.c1pvtY();
        return objMK94T;
    }

    public AAnYcst(W7Cnq5 w7Cnq5, Eb.AAnYcst aAnYcst) {
        this.eszJ2B0a = w7Cnq5;
        this.aXYSYCVY = aAnYcst;
        this.eLbhX59K = new kotlinx.serialization.json.internal.Jg4Z0Io9();
    }
}
