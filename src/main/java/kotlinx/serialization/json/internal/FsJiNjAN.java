package kotlinx.serialization.json.internal;

import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class FsJiNjAN extends Bb.MY3jR implements Db.GU39Hcg {
    public final Db.AAnYcst aXYSYCVY;
    public MY3jR dUI84;
    public final Db8eU7XV eLbhX59K;
    public final Eb.AAnYcst ivfTYNl;
    public final Db.W7Cnq5 oZ7qYn;
    public int osx7Pl0E;
    public final RkdvoZ rjljd6i;
    public final kotlinx.serialization.json.internal.MY3jR zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Db8eU7XV.values().length];
            try {
                iArr[Db8eU7XV.LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Db8eU7XV.MAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Db8eU7XV.POLY_OBJ.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Db8eU7XV.OBJ.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public String eszJ2B0a;

        public MY3jR(String str) {
            this.eszJ2B0a = str;
        }
    }

    public FsJiNjAN(Db.AAnYcst json, Db8eU7XV mode, kotlinx.serialization.json.internal.MY3jR lexer, Ab.XbU7b descriptor, MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(lexer, "lexer");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.aXYSYCVY = json;
        this.eLbhX59K = mode;
        this.zDWsfFRp = lexer;
        this.ivfTYNl = json.eszJ2B0a();
        this.osx7Pl0E = -1;
        this.dUI84 = mY3jR;
        Db.W7Cnq5 w7Cnq5Osx7Pl0E = json.osx7Pl0E();
        this.oZ7qYn = w7Cnq5Osx7Pl0E;
        this.rjljd6i = w7Cnq5Osx7Pl0E.zPJpxWz() ? null : new RkdvoZ(descriptor);
    }

    public final int aNB31q() {
        int i10 = this.osx7Pl0E;
        boolean zSgXstV = false;
        boolean z10 = i10 % 2 != 0;
        if (!z10) {
            this.zDWsfFRp.uTIfLNK0(':');
        } else if (i10 != -1) {
            zSgXstV = this.zDWsfFRp.sgXstV();
        }
        if (!this.zDWsfFRp.osx7Pl0E()) {
            if (!zSgXstV || this.aXYSYCVY.osx7Pl0E().zDWsfFRp()) {
                return -1;
            }
            AliKj1I.oZ7qYn(this.zDWsfFRp, null, 1, null);
            throw new KotlinNothingValueException();
        }
        if (z10) {
            if (this.osx7Pl0E == -1) {
                kotlinx.serialization.json.internal.MY3jR mY3jR = this.zDWsfFRp;
                int i11 = mY3jR.eszJ2B0a;
                if (zSgXstV) {
                    kotlinx.serialization.json.internal.MY3jR.mK94T(mY3jR, "Unexpected leading comma", i11, null, 4, null);
                    throw new KotlinNothingValueException();
                }
            } else {
                kotlinx.serialization.json.internal.MY3jR mY3jR2 = this.zDWsfFRp;
                boolean z11 = zSgXstV;
                int i12 = mY3jR2.eszJ2B0a;
                if (!z11) {
                    kotlinx.serialization.json.internal.MY3jR.mK94T(mY3jR2, "Expected comma after the key-value pair", i12, null, 4, null);
                    throw new KotlinNothingValueException();
                }
            }
        }
        int i13 = this.osx7Pl0E + 1;
        this.osx7Pl0E = i13;
        return i13;
    }

    @Override // Bb.MY3jR, Bb.RFQ3AA8
    public void aXYSYCVY(Ab.XbU7b descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (descriptor.ivfTYNl() == 0 && GMtmhHQ.uTIfLNK0(descriptor, this.aXYSYCVY)) {
            rrOpSI(descriptor);
        }
        if (this.zDWsfFRp.sgXstV() && !this.aXYSYCVY.osx7Pl0E().zDWsfFRp()) {
            AliKj1I.dUI84(this.zDWsfFRp, "");
            throw new KotlinNothingValueException();
        }
        this.zDWsfFRp.uTIfLNK0(this.eLbhX59K.end);
        this.zDWsfFRp.aXYSYCVY.aXYSYCVY();
    }

    @Override // Db.GU39Hcg
    public JsonElement bsO5Vo() {
        return new CWlPQz9u(this.aXYSYCVY.osx7Pl0E(), this.zDWsfFRp).ivfTYNl();
    }

    @Override // Bb.RFQ3AA8
    public int c1pvtY(Ab.XbU7b descriptor) {
        int iANB31q;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        int i10 = AAnYcst.eszJ2B0a[this.eLbhX59K.ordinal()];
        if (i10 != 2) {
            iANB31q = i10 != 4 ? ydGaB1bU() : fIz14cTt(descriptor);
        } else {
            iANB31q = aNB31q();
        }
        if (this.eLbhX59K != Db8eU7XV.MAP) {
            this.zDWsfFRp.aXYSYCVY.dUI84(iANB31q);
        }
        return iANB31q;
    }

    @Override // Bb.MY3jR, Bb.N1vNRFSd
    public byte ceTXybVl() {
        long jUYRSwDm = this.zDWsfFRp.uYRSwDm();
        byte b10 = (byte) jUYRSwDm;
        if (jUYRSwDm == b10) {
            return b10;
        }
        kotlinx.serialization.json.internal.MY3jR.mK94T(this.zDWsfFRp, "Failed to parse byte for input '" + jUYRSwDm + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @Override // Bb.MY3jR, Bb.N1vNRFSd
    public Bb.RFQ3AA8 eLbhX59K(Ab.XbU7b descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Db8eU7XV db8eU7XVAXYSYCVY = TPlO3.aXYSYCVY(this.aXYSYCVY, descriptor);
        this.zDWsfFRp.aXYSYCVY.eLbhX59K(descriptor);
        this.zDWsfFRp.uTIfLNK0(db8eU7XVAXYSYCVY.begin);
        myMyVU();
        int i10 = AAnYcst.eszJ2B0a[db8eU7XVAXYSYCVY.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            return new FsJiNjAN(this.aXYSYCVY, db8eU7XVAXYSYCVY, this.zDWsfFRp, descriptor, this.dUI84);
        }
        return (this.eLbhX59K == db8eU7XVAXYSYCVY && this.aXYSYCVY.osx7Pl0E().zPJpxWz()) ? this : new FsJiNjAN(this.aXYSYCVY, db8eU7XVAXYSYCVY, this.zDWsfFRp, descriptor, this.dUI84);
    }

    @Override // Bb.MY3jR, Bb.N1vNRFSd
    public boolean egsKh() {
        RkdvoZ rkdvoZ = this.rjljd6i;
        return ((rkdvoZ != null ? rkdvoZ.aXYSYCVY() : false) || kotlinx.serialization.json.internal.MY3jR.aNB31q(this.zDWsfFRp, false, 1, null)) ? false : true;
    }

    @Override // Bb.RFQ3AA8
    public Eb.AAnYcst eszJ2B0a() {
        return this.ivfTYNl;
    }

    public final int fIz14cTt(Ab.XbU7b xbU7b) {
        boolean zSgXstV;
        boolean zSgXstV2 = this.zDWsfFRp.sgXstV();
        while (true) {
            boolean z10 = true;
            if (!this.zDWsfFRp.osx7Pl0E()) {
                if (zSgXstV2 && !this.aXYSYCVY.osx7Pl0E().zDWsfFRp()) {
                    AliKj1I.oZ7qYn(this.zDWsfFRp, null, 1, null);
                    throw new KotlinNothingValueException();
                }
                RkdvoZ rkdvoZ = this.rjljd6i;
                if (rkdvoZ != null) {
                    return rkdvoZ.zDWsfFRp();
                }
                return -1;
            }
            String strSVizei = sVizei();
            this.zDWsfFRp.uTIfLNK0(':');
            int iRjljd6i = GMtmhHQ.rjljd6i(xbU7b, this.aXYSYCVY, strSVizei);
            if (iRjljd6i == -3) {
                zSgXstV = false;
            } else {
                if (!this.oZ7qYn.dUI84() || !sgXstV(xbU7b, iRjljd6i)) {
                    RkdvoZ rkdvoZ2 = this.rjljd6i;
                    if (rkdvoZ2 != null) {
                        rkdvoZ2.eLbhX59K(iRjljd6i);
                    }
                    return iRjljd6i;
                }
                zSgXstV = this.zDWsfFRp.sgXstV();
                z10 = false;
            }
            zSgXstV2 = z10 ? m7KrVcu(xbU7b, strSVizei) : zSgXstV;
        }
    }

    @Override // Bb.MY3jR, Bb.N1vNRFSd
    public Bb.N1vNRFSd gA0EO(Ab.XbU7b descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return ECK8f.aXYSYCVY(descriptor) ? new H8UuVVi(this.zDWsfFRp, this.aXYSYCVY) : super.gA0EO(descriptor);
    }

    public final boolean hOK23P5(MY3jR mY3jR, String str) {
        if (mY3jR == null || !Intrinsics.areEqual(mY3jR.eszJ2B0a, str)) {
            return false;
        }
        mY3jR.eszJ2B0a = null;
        return true;
    }

    @Override // Bb.MY3jR, Bb.N1vNRFSd
    public String jAM6dcNA() {
        return this.oZ7qYn.rJCQt16() ? this.zDWsfFRp.oyaOvpOs() : this.zDWsfFRp.rJCQt16();
    }

    public final boolean m7KrVcu(Ab.XbU7b xbU7b, String str) {
        if (GMtmhHQ.uTIfLNK0(xbU7b, this.aXYSYCVY) || hOK23P5(this.dUI84, str)) {
            this.zDWsfFRp.ceTXybVl(this.oZ7qYn.rJCQt16());
        } else {
            this.zDWsfFRp.aXYSYCVY.aXYSYCVY();
            this.zDWsfFRp.eTQUrp(str);
        }
        return this.zDWsfFRp.sgXstV();
    }

    /* JADX WARN: Code duplicated, block: B:45:0x015a  */
    /* JADX WARN: Code duplicated, block: B:46:0x015b  */
    /* JADX WARN: Instruction removed from duplicated block: B:46:0x015b, please report this as an issue */
    @Override // Bb.N1vNRFSd
    public Object mK94T(p739yb.MY3jR deserializer) {
        String message;
        JsonPrimitive jsonPrimitiveMTWLV;
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        try {
            if ((deserializer instanceof Cb.AAnYcst) && !this.aXYSYCVY.osx7Pl0E().mTWLV()) {
                String strELbhX59K = BgOcqi.eLbhX59K(((Cb.AAnYcst) deserializer).getDescriptor(), this.aXYSYCVY);
                String strGA0EO = this.zDWsfFRp.gA0EO(strELbhX59K, this.oZ7qYn.rJCQt16());
                if (strGA0EO != null) {
                    try {
                        p739yb.MY3jR mY3jREszJ2B0a = p739yb.GU39Hcg.eszJ2B0a((Cb.AAnYcst) deserializer, this, strGA0EO);
                        Intrinsics.checkNotNull(mY3jREszJ2B0a, "null cannot be cast to non-null type kotlinx.serialization.DeserializationStrategy<T of kotlinx.serialization.json.internal.StreamingJsonDecoder.decodeSerializableValue>");
                        this.dUI84 = new MY3jR(strELbhX59K);
                        return mY3jREszJ2B0a.deserialize(this);
                    } catch (p739yb.U080F e10) {
                        String message2 = e10.getMessage();
                        Intrinsics.checkNotNull(message2);
                        String strRemoveSuffix = StringsKt.removeSuffix(StringsKt.substringBefore$default(message2, '\n', (String) null, 2, (Object) null), (CharSequence) ".");
                        String message3 = e10.getMessage();
                        Intrinsics.checkNotNull(message3);
                        kotlinx.serialization.json.internal.MY3jR.mK94T(this.zDWsfFRp, strRemoveSuffix, 0, StringsKt.substringAfter(message3, '\n', ""), 2, null);
                        throw new KotlinNothingValueException();
                    }
                }
                if (deserializer != null && !zDWsfFRp().osx7Pl0E().mTWLV()) {
                    String strELbhX59K2 = BgOcqi.eLbhX59K(((Cb.AAnYcst) deserializer).getDescriptor(), zDWsfFRp());
                    JsonElement jsonElementBsO5Vo = bsO5Vo();
                    String strOZ7qYn = ((Cb.AAnYcst) deserializer).getDescriptor().oZ7qYn();
                    if (jsonElementBsO5Vo instanceof JsonObject) {
                        JsonObject jsonObject = (JsonObject) jsonElementBsO5Vo;
                        JsonElement jsonElement = (JsonElement) jsonObject.get(strELbhX59K2);
                        try {
                            p739yb.MY3jR mY3jREszJ2B0a2 = p739yb.GU39Hcg.eszJ2B0a((Cb.AAnYcst) deserializer, this, (jsonElement == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement)) == null) ? null : Db.JQAVH.dUI84(jsonPrimitiveMTWLV));
                            Intrinsics.checkNotNull(mY3jREszJ2B0a2, "null cannot be cast to non-null type kotlinx.serialization.DeserializationStrategy<T of kotlinx.serialization.json.internal.PolymorphicKt.decodeSerializableValuePolymorphic>");
                            return ZnYtB8l.aXYSYCVY(zDWsfFRp(), strELbhX59K2, jsonObject, mY3jREszJ2B0a2);
                        } catch (p739yb.U080F e11) {
                            String message4 = e11.getMessage();
                            Intrinsics.checkNotNull(message4);
                            throw AliKj1I.osx7Pl0E(-1, message4, jsonObject.toString());
                        }
                    }
                    throw AliKj1I.osx7Pl0E(-1, "Expected " + Reflection.getOrCreateKotlinClass(JsonObject.class).getSimpleName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementBsO5Vo.getClass()).getSimpleName() + " as the serialized body of " + strOZ7qYn + " at element: " + this.zDWsfFRp.aXYSYCVY.eszJ2B0a(), jsonElementBsO5Vo.toString());
                }
                return deserializer.deserialize(this);
                message = e.getMessage();
                Intrinsics.checkNotNull(message);
                if (StringsKt.contains$default((CharSequence) message, (CharSequence) "at path", false, 2, (Object) null)) {
                    throw e;
                }
                throw new p739yb.RFQ3AA8(e.getMissingFields(), e.getMessage() + " at path: " + this.zDWsfFRp.aXYSYCVY.eszJ2B0a(), e);
            }
            return deserializer.deserialize(this);
        } catch (p739yb.RFQ3AA8 e12) {
            message = e12.getMessage();
            Intrinsics.checkNotNull(message);
            if (StringsKt.contains$default((CharSequence) message, (CharSequence) "at path", false, 2, (Object) null)) {
                throw e12;
            }
            throw new p739yb.RFQ3AA8(e12.getMissingFields(), e12.getMessage() + " at path: " + this.zDWsfFRp.aXYSYCVY.eszJ2B0a(), e12);
        }
    }

    public final void myMyVU() {
        if (this.zDWsfFRp.fk0tr() != 4) {
            return;
        }
        kotlinx.serialization.json.internal.MY3jR.mK94T(this.zDWsfFRp, "Unexpected leading comma", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @Override // Bb.MY3jR, Bb.N1vNRFSd
    public float nyeBEo() {
        kotlinx.serialization.json.internal.MY3jR mY3jR = this.zDWsfFRp;
        String strRtsRj = mY3jR.rtsRj();
        try {
            float f10 = Float.parseFloat(strRtsRj);
            if (this.aXYSYCVY.osx7Pl0E().aXYSYCVY() || Math.abs(f10) <= Float.MAX_VALUE) {
                return f10;
            }
            AliKj1I.qLLw0g(this.zDWsfFRp, Float.valueOf(f10));
            throw new KotlinNothingValueException();
        } catch (IllegalArgumentException unused) {
            kotlinx.serialization.json.internal.MY3jR.mK94T(mY3jR, "Failed to parse type 'float' for input '" + strRtsRj + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // Bb.MY3jR, Bb.N1vNRFSd
    public long oZ7qYn() {
        return this.zDWsfFRp.uYRSwDm();
    }

    @Override // Bb.MY3jR, Bb.N1vNRFSd
    public Void osx7Pl0E() {
        return null;
    }

    @Override // Bb.MY3jR, Bb.RFQ3AA8
    public Object oyaOvpOs(Ab.XbU7b descriptor, int i10, p739yb.MY3jR deserializer, Object obj) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        boolean z10 = this.eLbhX59K == Db8eU7XV.MAP && (i10 & 1) == 0;
        if (z10) {
            this.zDWsfFRp.aXYSYCVY.zDWsfFRp();
        }
        Object objOyaOvpOs = super.oyaOvpOs(descriptor, i10, deserializer, obj);
        if (z10) {
            this.zDWsfFRp.aXYSYCVY.osx7Pl0E(objOyaOvpOs);
        }
        return objOyaOvpOs;
    }

    @Override // Bb.MY3jR, Bb.N1vNRFSd
    public double q1ORKN() {
        kotlinx.serialization.json.internal.MY3jR mY3jR = this.zDWsfFRp;
        String strRtsRj = mY3jR.rtsRj();
        try {
            double d10 = Double.parseDouble(strRtsRj);
            if (this.aXYSYCVY.osx7Pl0E().aXYSYCVY() || Math.abs(d10) <= Double.MAX_VALUE) {
                return d10;
            }
            AliKj1I.qLLw0g(this.zDWsfFRp, Double.valueOf(d10));
            throw new KotlinNothingValueException();
        } catch (IllegalArgumentException unused) {
            kotlinx.serialization.json.internal.MY3jR.mK94T(mY3jR, "Failed to parse type 'double' for input '" + strRtsRj + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    public final void rrOpSI(Ab.XbU7b xbU7b) {
        while (c1pvtY(xbU7b) != -1) {
        }
    }

    @Override // Bb.MY3jR, Bb.N1vNRFSd
    public int sMxPLer() {
        long jUYRSwDm = this.zDWsfFRp.uYRSwDm();
        int i10 = (int) jUYRSwDm;
        if (jUYRSwDm == i10) {
            return i10;
        }
        kotlinx.serialization.json.internal.MY3jR.mK94T(this.zDWsfFRp, "Failed to parse int for input '" + jUYRSwDm + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public final String sVizei() {
        return this.oZ7qYn.rJCQt16() ? this.zDWsfFRp.oyaOvpOs() : this.zDWsfFRp.zPJpxWz();
    }

    public final boolean sgXstV(Ab.XbU7b xbU7b, int i10) {
        String strZ3luKc;
        Db.AAnYcst aAnYcst = this.aXYSYCVY;
        boolean zRjljd6i = xbU7b.rjljd6i(i10);
        Ab.XbU7b xbU7bZDWsfFRp = xbU7b.zDWsfFRp(i10);
        if (zRjljd6i && !xbU7bZDWsfFRp.aXYSYCVY() && this.zDWsfFRp.ydGaB1bU(true)) {
            return true;
        }
        if (!Intrinsics.areEqual(xbU7bZDWsfFRp.getKind(), Ab.VVpVRy.AAnYcst.eszJ2B0a) || ((xbU7bZDWsfFRp.aXYSYCVY() && this.zDWsfFRp.ydGaB1bU(false)) || (strZ3luKc = this.zDWsfFRp.z3luKc(this.oZ7qYn.rJCQt16())) == null)) {
            return false;
        }
        int iRjljd6i = GMtmhHQ.rjljd6i(xbU7bZDWsfFRp, aAnYcst, strZ3luKc);
        boolean z10 = !aAnYcst.osx7Pl0E().zPJpxWz() && xbU7bZDWsfFRp.aXYSYCVY();
        if (iRjljd6i == -3 && (zRjljd6i || z10)) {
            this.zDWsfFRp.rJCQt16();
            return true;
        }
        return false;
    }

    @Override // Bb.MY3jR, Bb.N1vNRFSd
    public char uYRSwDm() {
        String strRtsRj = this.zDWsfFRp.rtsRj();
        if (strRtsRj.length() == 1) {
            return strRtsRj.charAt(0);
        }
        kotlinx.serialization.json.internal.MY3jR.mK94T(this.zDWsfFRp, "Expected single char, but got '" + strRtsRj + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @Override // Bb.MY3jR, Bb.N1vNRFSd
    public boolean wtGiK9b() {
        return this.zDWsfFRp.oZ7qYn();
    }

    public final int ydGaB1bU() {
        boolean zSgXstV = this.zDWsfFRp.sgXstV();
        if (!this.zDWsfFRp.osx7Pl0E()) {
            if (!zSgXstV || this.aXYSYCVY.osx7Pl0E().zDWsfFRp()) {
                return -1;
            }
            AliKj1I.dUI84(this.zDWsfFRp, "array");
            throw new KotlinNothingValueException();
        }
        int i10 = this.osx7Pl0E;
        if (i10 != -1 && !zSgXstV) {
            kotlinx.serialization.json.internal.MY3jR.mK94T(this.zDWsfFRp, "Expected end of the array or comma", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        int i11 = i10 + 1;
        this.osx7Pl0E = i11;
        return i11;
    }

    @Override // Bb.MY3jR, Bb.N1vNRFSd
    public int z3luKc(Ab.XbU7b enumDescriptor) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        return GMtmhHQ.zPJpxWz(enumDescriptor, this.aXYSYCVY, jAM6dcNA(), " at path " + this.zDWsfFRp.aXYSYCVY.eszJ2B0a());
    }

    @Override // Db.GU39Hcg
    public final Db.AAnYcst zDWsfFRp() {
        return this.aXYSYCVY;
    }

    @Override // Bb.MY3jR, Bb.N1vNRFSd
    public short zPJpxWz() {
        long jUYRSwDm = this.zDWsfFRp.uYRSwDm();
        short s10 = (short) jUYRSwDm;
        if (jUYRSwDm == s10) {
            return s10;
        }
        kotlinx.serialization.json.internal.MY3jR.mK94T(this.zDWsfFRp, "Failed to parse short for input '" + jUYRSwDm + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }
}
