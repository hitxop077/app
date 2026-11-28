package kotlinx.serialization.json.internal;

import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class RFQ3AA8 extends Cb.Kuh1mAB7 implements Db.GU39Hcg {
    public final Db.W7Cnq5 dUI84;
    public final JsonElement ivfTYNl;
    public final String osx7Pl0E;
    public final Db.AAnYcst zDWsfFRp;

    public /* synthetic */ RFQ3AA8(Db.AAnYcst aAnYcst, JsonElement jsonElement, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(aAnYcst, jsonElement, str);
    }

    public final String aB0u11() {
        return this.osx7Pl0E;
    }

    public void aXYSYCVY(Ab.XbU7b descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
    }

    public final JsonElement ajI4U() {
        JsonElement jsonElementE13FQ6;
        String str = (String) wZvYQ();
        return (str == null || (jsonElementE13FQ6 = e13FQ6(str)) == null) ? sgCXktTD() : jsonElementE13FQ6;
    }

    @Override // Cb.CpUzy
    /* JADX INFO: renamed from: asrpyB, reason: merged with bridge method [inline-methods] */
    public Bb.N1vNRFSd yiLiUsMh(String tag, Ab.XbU7b inlineDescriptor) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(inlineDescriptor, "inlineDescriptor");
        if (!ECK8f.aXYSYCVY(inlineDescriptor)) {
            return super.yiLiUsMh(tag, inlineDescriptor);
        }
        Db.AAnYcst aAnYcstZDWsfFRp = zDWsfFRp();
        JsonElement jsonElementE13FQ6 = e13FQ6(tag);
        String strOZ7qYn = inlineDescriptor.oZ7qYn();
        if (jsonElementE13FQ6 instanceof JsonPrimitive) {
            return new H8UuVVi(ZQB7k.eszJ2B0a(aAnYcstZDWsfFRp, ((JsonPrimitive) jsonElementE13FQ6).dUI84()), zDWsfFRp());
        }
        throw AliKj1I.osx7Pl0E(-1, "Expected " + Reflection.getOrCreateKotlinClass(JsonPrimitive.class).getSimpleName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementE13FQ6.getClass()).getSimpleName() + " as the serialized body of " + strOZ7qYn + " at element: " + pv6OM(tag), jsonElementE13FQ6.toString());
    }

    @Override // Cb.CpUzy
    /* JADX INFO: renamed from: ax4dV, reason: merged with bridge method [inline-methods] */
    public float hOK23P5(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        JsonElement jsonElementE13FQ6 = e13FQ6(tag);
        if (jsonElementE13FQ6 instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementE13FQ6;
            try {
                float fZPJpxWz = Db.JQAVH.zPJpxWz(jsonPrimitive);
                if (zDWsfFRp().osx7Pl0E().aXYSYCVY() || Math.abs(fZPJpxWz) <= Float.MAX_VALUE) {
                    return fZPJpxWz;
                }
                throw AliKj1I.eszJ2B0a(Float.valueOf(fZPJpxWz), tag, ajI4U().toString());
            } catch (IllegalArgumentException unused) {
                nZaGFW(jsonPrimitive, "float", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw AliKj1I.osx7Pl0E(-1, "Expected " + Reflection.getOrCreateKotlinClass(JsonPrimitive.class).getSimpleName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementE13FQ6.getClass()).getSimpleName() + " as the serialized body of float at element: " + pv6OM(tag), jsonElementE13FQ6.toString());
    }

    @Override // Cb.Kuh1mAB7
    public String baBvqf(String parentName, String childName) {
        Intrinsics.checkNotNullParameter(parentName, "parentName");
        Intrinsics.checkNotNullParameter(childName, "childName");
        return childName;
    }

    @Override // Db.GU39Hcg
    public JsonElement bsO5Vo() {
        return ajI4U();
    }

    @Override // Cb.CpUzy
    /* JADX INFO: renamed from: cNOKsX, reason: merged with bridge method [inline-methods] */
    public short jNLC3lHE(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        JsonElement jsonElementE13FQ6 = e13FQ6(tag);
        if (jsonElementE13FQ6 instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementE13FQ6;
            try {
                long jOyaOvpOs = Db.JQAVH.oyaOvpOs(jsonPrimitive);
                Short shValueOf = (-32768 > jOyaOvpOs || jOyaOvpOs > 32767) ? null : Short.valueOf((short) jOyaOvpOs);
                if (shValueOf != null) {
                    return shValueOf.shortValue();
                }
                nZaGFW(jsonPrimitive, "short", tag);
                throw new KotlinNothingValueException();
            } catch (IllegalArgumentException unused) {
                nZaGFW(jsonPrimitive, "short", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw AliKj1I.osx7Pl0E(-1, "Expected " + Reflection.getOrCreateKotlinClass(JsonPrimitive.class).getSimpleName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementE13FQ6.getClass()).getSimpleName() + " as the serialized body of short at element: " + pv6OM(tag), jsonElementE13FQ6.toString());
    }

    public abstract JsonElement e13FQ6(String str);

    @Override // Bb.N1vNRFSd
    public Bb.RFQ3AA8 eLbhX59K(Ab.XbU7b descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        JsonElement jsonElementAjI4U = ajI4U();
        Ab.VVpVRy kind = descriptor.getKind();
        if (Intrinsics.areEqual(kind, Ab.SFMiYa.AAnYcst.eszJ2B0a) || (kind instanceof Ab.LNd998w)) {
            Db.AAnYcst aAnYcstZDWsfFRp = zDWsfFRp();
            String strOZ7qYn = descriptor.oZ7qYn();
            if (jsonElementAjI4U instanceof JsonArray) {
                return new UvR31Td(aAnYcstZDWsfFRp, (JsonArray) jsonElementAjI4U);
            }
            throw AliKj1I.osx7Pl0E(-1, "Expected " + Reflection.getOrCreateKotlinClass(JsonArray.class).getSimpleName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementAjI4U.getClass()).getSimpleName() + " as the serialized body of " + strOZ7qYn + " at element: " + supclA(), jsonElementAjI4U.toString());
        }
        if (!Intrinsics.areEqual(kind, Ab.SFMiYa.RFQ3AA8.eszJ2B0a)) {
            Db.AAnYcst aAnYcstZDWsfFRp2 = zDWsfFRp();
            String strOZ7qYn2 = descriptor.oZ7qYn();
            if (jsonElementAjI4U instanceof JsonObject) {
                return new UjGBKKw(aAnYcstZDWsfFRp2, (JsonObject) jsonElementAjI4U, this.osx7Pl0E, null, 8, null);
            }
            throw AliKj1I.osx7Pl0E(-1, "Expected " + Reflection.getOrCreateKotlinClass(JsonObject.class).getSimpleName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementAjI4U.getClass()).getSimpleName() + " as the serialized body of " + strOZ7qYn2 + " at element: " + supclA(), jsonElementAjI4U.toString());
        }
        Db.AAnYcst aAnYcstZDWsfFRp3 = zDWsfFRp();
        Ab.XbU7b xbU7bEszJ2B0a = TPlO3.eszJ2B0a(descriptor.zDWsfFRp(0), aAnYcstZDWsfFRp3.eszJ2B0a());
        Ab.VVpVRy kind2 = xbU7bEszJ2B0a.getKind();
        if ((kind2 instanceof Ab.N1vNRFSd) || Intrinsics.areEqual(kind2, Ab.VVpVRy.AAnYcst.eszJ2B0a)) {
            Db.AAnYcst aAnYcstZDWsfFRp4 = zDWsfFRp();
            String strOZ7qYn3 = descriptor.oZ7qYn();
            if (jsonElementAjI4U instanceof JsonObject) {
                return new QLaNltKD(aAnYcstZDWsfFRp4, (JsonObject) jsonElementAjI4U);
            }
            throw AliKj1I.osx7Pl0E(-1, "Expected " + Reflection.getOrCreateKotlinClass(JsonObject.class).getSimpleName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementAjI4U.getClass()).getSimpleName() + " as the serialized body of " + strOZ7qYn3 + " at element: " + supclA(), jsonElementAjI4U.toString());
        }
        if (!aAnYcstZDWsfFRp3.osx7Pl0E().eLbhX59K()) {
            throw AliKj1I.zDWsfFRp(xbU7bEszJ2B0a);
        }
        Db.AAnYcst aAnYcstZDWsfFRp5 = zDWsfFRp();
        String strOZ7qYn4 = descriptor.oZ7qYn();
        if (jsonElementAjI4U instanceof JsonArray) {
            return new UvR31Td(aAnYcstZDWsfFRp5, (JsonArray) jsonElementAjI4U);
        }
        throw AliKj1I.osx7Pl0E(-1, "Expected " + Reflection.getOrCreateKotlinClass(JsonArray.class).getSimpleName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementAjI4U.getClass()).getSimpleName() + " as the serialized body of " + strOZ7qYn4 + " at element: " + supclA(), jsonElementAjI4U.toString());
    }

    @Override // Bb.N1vNRFSd
    public boolean egsKh() {
        return !(ajI4U() instanceof JsonNull);
    }

    @Override // Bb.RFQ3AA8
    public Eb.AAnYcst eszJ2B0a() {
        return zDWsfFRp().eszJ2B0a();
    }

    @Override // Cb.CpUzy, Bb.N1vNRFSd
    public Bb.N1vNRFSd gA0EO(Ab.XbU7b descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return wZvYQ() != null ? super.gA0EO(descriptor) : new EY5bX(zDWsfFRp(), sgCXktTD(), this.osx7Pl0E).gA0EO(descriptor);
    }

    @Override // Cb.CpUzy
    /* JADX INFO: renamed from: iQPti, reason: merged with bridge method [inline-methods] */
    public byte fIz14cTt(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        JsonElement jsonElementE13FQ6 = e13FQ6(tag);
        if (jsonElementE13FQ6 instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementE13FQ6;
            try {
                long jOyaOvpOs = Db.JQAVH.oyaOvpOs(jsonPrimitive);
                Byte bValueOf = (-128 > jOyaOvpOs || jOyaOvpOs > 127) ? null : Byte.valueOf((byte) jOyaOvpOs);
                if (bValueOf != null) {
                    return bValueOf.byteValue();
                }
                nZaGFW(jsonPrimitive, "byte", tag);
                throw new KotlinNothingValueException();
            } catch (IllegalArgumentException unused) {
                nZaGFW(jsonPrimitive, "byte", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw AliKj1I.osx7Pl0E(-1, "Expected " + Reflection.getOrCreateKotlinClass(JsonPrimitive.class).getSimpleName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementE13FQ6.getClass()).getSimpleName() + " as the serialized body of byte at element: " + pv6OM(tag), jsonElementE13FQ6.toString());
    }

    @Override // Cb.CpUzy
    /* JADX INFO: renamed from: k1RnCK1W, reason: merged with bridge method [inline-methods] */
    public int gOqrBax(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        JsonElement jsonElementE13FQ6 = e13FQ6(tag);
        if (jsonElementE13FQ6 instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementE13FQ6;
            try {
                long jOyaOvpOs = Db.JQAVH.oyaOvpOs(jsonPrimitive);
                Integer numValueOf = (-2147483648L > jOyaOvpOs || jOyaOvpOs > 2147483647L) ? null : Integer.valueOf((int) jOyaOvpOs);
                if (numValueOf != null) {
                    return numValueOf.intValue();
                }
                nZaGFW(jsonPrimitive, "int", tag);
                throw new KotlinNothingValueException();
            } catch (IllegalArgumentException unused) {
                nZaGFW(jsonPrimitive, "int", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw AliKj1I.osx7Pl0E(-1, "Expected " + Reflection.getOrCreateKotlinClass(JsonPrimitive.class).getSimpleName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementE13FQ6.getClass()).getSimpleName() + " as the serialized body of int at element: " + pv6OM(tag), jsonElementE13FQ6.toString());
    }

    @Override // Bb.N1vNRFSd
    public Object mK94T(p739yb.MY3jR deserializer) {
        JsonPrimitive jsonPrimitiveMTWLV;
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        if (!(deserializer instanceof Cb.AAnYcst) || zDWsfFRp().osx7Pl0E().mTWLV()) {
            return deserializer.deserialize(this);
        }
        Cb.AAnYcst aAnYcst = (Cb.AAnYcst) deserializer;
        String strELbhX59K = BgOcqi.eLbhX59K(aAnYcst.getDescriptor(), zDWsfFRp());
        JsonElement jsonElementBsO5Vo = bsO5Vo();
        String strOZ7qYn = aAnYcst.getDescriptor().oZ7qYn();
        if (jsonElementBsO5Vo instanceof JsonObject) {
            JsonObject jsonObject = (JsonObject) jsonElementBsO5Vo;
            JsonElement jsonElement = (JsonElement) jsonObject.get(strELbhX59K);
            try {
                p739yb.MY3jR mY3jREszJ2B0a = p739yb.GU39Hcg.eszJ2B0a((Cb.AAnYcst) deserializer, this, (jsonElement == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement)) == null) ? null : Db.JQAVH.dUI84(jsonPrimitiveMTWLV));
                Intrinsics.checkNotNull(mY3jREszJ2B0a, "null cannot be cast to non-null type kotlinx.serialization.DeserializationStrategy<T of kotlinx.serialization.json.internal.PolymorphicKt.decodeSerializableValuePolymorphic>");
                return ZnYtB8l.aXYSYCVY(zDWsfFRp(), strELbhX59K, jsonObject, mY3jREszJ2B0a);
            } catch (p739yb.U080F e10) {
                String message = e10.getMessage();
                Intrinsics.checkNotNull(message);
                throw AliKj1I.osx7Pl0E(-1, message, jsonObject.toString());
            }
        }
        throw AliKj1I.osx7Pl0E(-1, "Expected " + Reflection.getOrCreateKotlinClass(JsonObject.class).getSimpleName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementBsO5Vo.getClass()).getSimpleName() + " as the serialized body of " + strOZ7qYn + " at element: " + supclA(), jsonElementBsO5Vo.toString());
    }

    public final Void nZaGFW(JsonPrimitive jsonPrimitive, String str, String str2) {
        StringBuilder sb2;
        String str3;
        if (StringsKt.startsWith$default(str, "i", false, 2, (Object) null)) {
            sb2 = new StringBuilder();
            str3 = "an ";
        } else {
            sb2 = new StringBuilder();
            str3 = "a ";
        }
        sb2.append(str3);
        sb2.append(str);
        throw AliKj1I.osx7Pl0E(-1, "Failed to parse literal '" + jsonPrimitive + "' as " + sb2.toString() + " value at element: " + pv6OM(str2), ajI4U().toString());
    }

    @Override // Cb.CpUzy
    /* JADX INFO: renamed from: pGHyP, reason: merged with bridge method [inline-methods] */
    public double m7KrVcu(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        JsonElement jsonElementE13FQ6 = e13FQ6(tag);
        if (jsonElementE13FQ6 instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementE13FQ6;
            try {
                double dOZ7qYn = Db.JQAVH.oZ7qYn(jsonPrimitive);
                if (zDWsfFRp().osx7Pl0E().aXYSYCVY() || Math.abs(dOZ7qYn) <= Double.MAX_VALUE) {
                    return dOZ7qYn;
                }
                throw AliKj1I.eszJ2B0a(Double.valueOf(dOZ7qYn), tag, ajI4U().toString());
            } catch (IllegalArgumentException unused) {
                nZaGFW(jsonPrimitive, "double", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw AliKj1I.osx7Pl0E(-1, "Expected " + Reflection.getOrCreateKotlinClass(JsonPrimitive.class).getSimpleName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementE13FQ6.getClass()).getSimpleName() + " as the serialized body of double at element: " + pv6OM(tag), jsonElementE13FQ6.toString());
    }

    @Override // Cb.CpUzy
    /* JADX INFO: renamed from: pIeOLUO0, reason: merged with bridge method [inline-methods] */
    public long bzHsCEa(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        JsonElement jsonElementE13FQ6 = e13FQ6(tag);
        if (jsonElementE13FQ6 instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementE13FQ6;
            try {
                return Db.JQAVH.oyaOvpOs(jsonPrimitive);
            } catch (IllegalArgumentException unused) {
                nZaGFW(jsonPrimitive, "long", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw AliKj1I.osx7Pl0E(-1, "Expected " + Reflection.getOrCreateKotlinClass(JsonPrimitive.class).getSimpleName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementE13FQ6.getClass()).getSimpleName() + " as the serialized body of long at element: " + pv6OM(tag), jsonElementE13FQ6.toString());
    }

    public final String pv6OM(String currentTag) {
        Intrinsics.checkNotNullParameter(currentTag, "currentTag");
        return supclA() + '.' + currentTag;
    }

    public abstract JsonElement sgCXktTD();

    @Override // Cb.CpUzy
    /* JADX INFO: renamed from: u4hrVG5i, reason: merged with bridge method [inline-methods] */
    public String kOOHmYh(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        JsonElement jsonElementE13FQ6 = e13FQ6(tag);
        if (!(jsonElementE13FQ6 instanceof JsonPrimitive)) {
            throw AliKj1I.osx7Pl0E(-1, "Expected " + Reflection.getOrCreateKotlinClass(JsonPrimitive.class).getSimpleName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementE13FQ6.getClass()).getSimpleName() + " as the serialized body of string at element: " + pv6OM(tag), jsonElementE13FQ6.toString());
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementE13FQ6;
        if (!(jsonPrimitive instanceof Db.XR9Xco)) {
            throw AliKj1I.osx7Pl0E(-1, "Expected string value for a non-null key '" + tag + "', got null literal instead at element: " + pv6OM(tag), ajI4U().toString());
        }
        Db.XR9Xco xR9Xco = (Db.XR9Xco) jsonPrimitive;
        if (xR9Xco.qLLw0g() || zDWsfFRp().osx7Pl0E().rJCQt16()) {
            return xR9Xco.dUI84();
        }
        throw AliKj1I.osx7Pl0E(-1, "String literal for key '" + tag + "' should be quoted at element: " + pv6OM(tag) + ".\nUse 'isLenient = true' in 'Json {}' builder to accept non-compliant JSON.", ajI4U().toString());
    }

    @Override // Cb.CpUzy
    /* JADX INFO: renamed from: yRhi0ouT, reason: merged with bridge method [inline-methods] */
    public boolean aNB31q(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        JsonElement jsonElementE13FQ6 = e13FQ6(tag);
        if (jsonElementE13FQ6 instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementE13FQ6;
            try {
                Boolean boolOsx7Pl0E = Db.JQAVH.osx7Pl0E(jsonPrimitive);
                if (boolOsx7Pl0E != null) {
                    return boolOsx7Pl0E.booleanValue();
                }
                nZaGFW(jsonPrimitive, "boolean", tag);
                throw new KotlinNothingValueException();
            } catch (IllegalArgumentException unused) {
                nZaGFW(jsonPrimitive, "boolean", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw AliKj1I.osx7Pl0E(-1, "Expected " + Reflection.getOrCreateKotlinClass(JsonPrimitive.class).getSimpleName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementE13FQ6.getClass()).getSimpleName() + " as the serialized body of boolean at element: " + pv6OM(tag), jsonElementE13FQ6.toString());
    }

    @Override // Db.GU39Hcg
    public Db.AAnYcst zDWsfFRp() {
        return this.zDWsfFRp;
    }

    @Override // Cb.CpUzy
    /* JADX INFO: renamed from: zgyCN88q, reason: merged with bridge method [inline-methods] */
    public int rrOpSI(String tag, Ab.XbU7b enumDescriptor) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        Db.AAnYcst aAnYcstZDWsfFRp = zDWsfFRp();
        JsonElement jsonElementE13FQ6 = e13FQ6(tag);
        String strOZ7qYn = enumDescriptor.oZ7qYn();
        if (jsonElementE13FQ6 instanceof JsonPrimitive) {
            return GMtmhHQ.qLLw0g(enumDescriptor, aAnYcstZDWsfFRp, ((JsonPrimitive) jsonElementE13FQ6).dUI84(), null, 4, null);
        }
        throw AliKj1I.osx7Pl0E(-1, "Expected " + Reflection.getOrCreateKotlinClass(JsonPrimitive.class).getSimpleName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementE13FQ6.getClass()).getSimpleName() + " as the serialized body of " + strOZ7qYn + " at element: " + pv6OM(tag), jsonElementE13FQ6.toString());
    }

    public /* synthetic */ RFQ3AA8(Db.AAnYcst aAnYcst, JsonElement jsonElement, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aAnYcst, jsonElement, (i10 & 4) != 0 ? null : str, null);
    }

    @Override // Cb.CpUzy
    /* JADX INFO: renamed from: rCZ0V, reason: merged with bridge method [inline-methods] */
    public char sVizei(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        JsonElement jsonElementE13FQ6 = e13FQ6(tag);
        boolean z10 = jsonElementE13FQ6 instanceof JsonPrimitive;
        String str = jGfEYZZVjlBl.xSZUqH;
        if (z10) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementE13FQ6;
            try {
                return StringsKt.single(jsonPrimitive.dUI84());
            } catch (IllegalArgumentException unused) {
                nZaGFW(jsonPrimitive, str, tag);
                throw new KotlinNothingValueException();
            }
        }
        throw AliKj1I.osx7Pl0E(-1, "Expected " + Reflection.getOrCreateKotlinClass(JsonPrimitive.class).getSimpleName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementE13FQ6.getClass()).getSimpleName() + " as the serialized body of " + str + " at element: " + pv6OM(tag), jsonElementE13FQ6.toString());
    }

    public RFQ3AA8(Db.AAnYcst aAnYcst, JsonElement jsonElement, String str) {
        this.zDWsfFRp = aAnYcst;
        this.ivfTYNl = jsonElement;
        this.osx7Pl0E = str;
        this.dUI84 = zDWsfFRp().osx7Pl0E();
    }
}
