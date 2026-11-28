package kotlinx.serialization.json.internal;

import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class N1vNRFSd extends Cb.ECK8f implements Db.O5Z56VT6 {
    public final Db.AAnYcst aXYSYCVY;
    public final Function1 eLbhX59K;
    public String ivfTYNl;
    public String osx7Pl0E;
    public final Db.W7Cnq5 zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Bb.AAnYcst {
        public final /* synthetic */ String eLbhX59K;
        public final Eb.AAnYcst eszJ2B0a;

        public AAnYcst(String str) {
            this.eLbhX59K = str;
            this.eszJ2B0a = N1vNRFSd.this.zDWsfFRp().eszJ2B0a();
        }

        @Override // Bb.AAnYcst, Bb.XbU7b
        public void eImdmIyv(long j10) {
            f4bPf(GU39Hcg.eszJ2B0a(ULong.m603constructorimpl(j10), 10));
        }

        @Override // Bb.XbU7b
        public Eb.AAnYcst eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public final void f4bPf(String s10) {
            Intrinsics.checkNotNullParameter(s10, "s");
            N1vNRFSd.this.pIeOLUO0(this.eLbhX59K, new Db.XR9Xco(s10, false, null, 4, null));
        }

        @Override // Bb.AAnYcst, Bb.XbU7b
        public void mTWLV(int i10) {
            f4bPf(Long.toString(((long) UInt.m524constructorimpl(i10)) & 4294967295L, 10));
        }

        @Override // Bb.AAnYcst, Bb.XbU7b
        public void oZ7qYn(short s10) {
            f4bPf(UShort.m754toStringimpl(UShort.m710constructorimpl(s10)));
        }

        @Override // Bb.AAnYcst, Bb.XbU7b
        public void osx7Pl0E(byte b10) {
            f4bPf(UByte.m491toStringimpl(UByte.m447constructorimpl(b10)));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Bb.AAnYcst {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ Ab.XbU7b eLbhX59K;

        public MY3jR(String str, Ab.XbU7b xbU7b) {
            this.aXYSYCVY = str;
            this.eLbhX59K = xbU7b;
        }

        @Override // Bb.XbU7b
        public Eb.AAnYcst eszJ2B0a() {
            return N1vNRFSd.this.zDWsfFRp().eszJ2B0a();
        }

        @Override // Bb.AAnYcst, Bb.XbU7b
        public void rJCQt16(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            N1vNRFSd.this.pIeOLUO0(this.aXYSYCVY, new Db.XR9Xco(value, false, this.eLbhX59K));
        }
    }

    public /* synthetic */ N1vNRFSd(Db.AAnYcst aAnYcst, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(aAnYcst, function1);
    }

    public static final Unit baBvqf(N1vNRFSd n1vNRFSd, JsonElement node) {
        Intrinsics.checkNotNullParameter(node, "node");
        n1vNRFSd.pIeOLUO0((String) n1vNRFSd.gOqrBax(), node);
        return Unit.INSTANCE;
    }

    @Override // Cb.IvVqPzQ
    /* JADX INFO: renamed from: ajI4U, reason: merged with bridge method [inline-methods] */
    public void sVizei(String tag, int i10) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        pIeOLUO0(tag, Db.JQAVH.aXYSYCVY(Integer.valueOf(i10)));
    }

    @Override // Cb.ECK8f
    public String akPTh9t(String parentName, String childName) {
        Intrinsics.checkNotNullParameter(parentName, "parentName");
        Intrinsics.checkNotNullParameter(childName, "childName");
        return childName;
    }

    public final MY3jR asrpyB(String str, Ab.XbU7b xbU7b) {
        return new MY3jR(str, xbU7b);
    }

    public final Function1 ax4dV() {
        return this.eLbhX59K;
    }

    @Override // Cb.IvVqPzQ
    /* JADX INFO: renamed from: cn2fu, reason: merged with bridge method [inline-methods] */
    public void ydGaB1bU(String tag, Ab.XbU7b enumDescriptor, int i10) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        pIeOLUO0(tag, Db.JQAVH.eLbhX59K(enumDescriptor.osx7Pl0E(i10)));
    }

    @Override // Cb.IvVqPzQ
    /* JADX INFO: renamed from: e13FQ6, reason: merged with bridge method [inline-methods] */
    public Bb.XbU7b fIz14cTt(String tag, Ab.XbU7b inlineDescriptor) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(inlineDescriptor, "inlineDescriptor");
        if (ECK8f.aXYSYCVY(inlineDescriptor)) {
            return k1RnCK1W(tag);
        }
        return ECK8f.eszJ2B0a(inlineDescriptor) ? asrpyB(tag, inlineDescriptor) : super.fIz14cTt(tag, inlineDescriptor);
    }

    @Override // Bb.XbU7b
    public Bb.LNd998w eLbhX59K(Ab.XbU7b descriptor) {
        N1vNRFSd o0DWnU;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Function1 function1 = bzHsCEa() == null ? this.eLbhX59K : new Function1() { // from class: kotlinx.serialization.json.internal.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return N1vNRFSd.baBvqf(this.njNibPNp, (JsonElement) obj);
            }
        };
        Ab.VVpVRy kind = descriptor.getKind();
        if (Intrinsics.areEqual(kind, Ab.SFMiYa.AAnYcst.eszJ2B0a) || (kind instanceof Ab.LNd998w)) {
            o0DWnU = new O0DWnU(this.aXYSYCVY, function1);
        } else if (Intrinsics.areEqual(kind, Ab.SFMiYa.RFQ3AA8.eszJ2B0a)) {
            Db.AAnYcst aAnYcst = this.aXYSYCVY;
            Ab.XbU7b xbU7bEszJ2B0a = TPlO3.eszJ2B0a(descriptor.zDWsfFRp(0), aAnYcst.eszJ2B0a());
            Ab.VVpVRy kind2 = xbU7bEszJ2B0a.getKind();
            if ((kind2 instanceof Ab.N1vNRFSd) || Intrinsics.areEqual(kind2, Ab.VVpVRy.AAnYcst.eszJ2B0a)) {
                o0DWnU = new YcaGN(this.aXYSYCVY, function1);
            } else {
                if (!aAnYcst.osx7Pl0E().eLbhX59K()) {
                    throw AliKj1I.zDWsfFRp(xbU7bEszJ2B0a);
                }
                o0DWnU = new O0DWnU(this.aXYSYCVY, function1);
            }
        } else {
            o0DWnU = new QChIE25g(this.aXYSYCVY, function1);
        }
        String str = this.ivfTYNl;
        if (str != null) {
            if (o0DWnU instanceof YcaGN) {
                YcaGN ycaGN = (YcaGN) o0DWnU;
                ycaGN.pIeOLUO0("key", Db.JQAVH.eLbhX59K(str));
                String strOZ7qYn = this.osx7Pl0E;
                if (strOZ7qYn == null) {
                    strOZ7qYn = descriptor.oZ7qYn();
                }
                ycaGN.pIeOLUO0("value", Db.JQAVH.eLbhX59K(strOZ7qYn));
            } else {
                String strOZ7qYn2 = this.osx7Pl0E;
                if (strOZ7qYn2 == null) {
                    strOZ7qYn2 = descriptor.oZ7qYn();
                }
                o0DWnU.pIeOLUO0(str, Db.JQAVH.eLbhX59K(strOZ7qYn2));
            }
            this.ivfTYNl = null;
            this.osx7Pl0E = null;
        }
        return o0DWnU;
    }

    @Override // Bb.XbU7b
    public final Eb.AAnYcst eszJ2B0a() {
        return this.aXYSYCVY.eszJ2B0a();
    }

    @Override // Cb.IvVqPzQ
    /* JADX INFO: renamed from: gbFHS2, reason: merged with bridge method [inline-methods] */
    public void myMyVU(String tag, char c10) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        pIeOLUO0(tag, Db.JQAVH.eLbhX59K(String.valueOf(c10)));
    }

    public void iQPti(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        pIeOLUO0(tag, JsonNull.INSTANCE);
    }

    public final AAnYcst k1RnCK1W(String str) {
        return new AAnYcst(str);
    }

    @Override // Bb.XbU7b
    public void mK94T() {
        String str = (String) bzHsCEa();
        if (str == null) {
            this.eLbhX59K.invoke(JsonNull.INSTANCE);
        } else {
            iQPti(str);
        }
    }

    @Override // Cb.IvVqPzQ
    /* JADX INFO: renamed from: oFBLnx7, reason: merged with bridge method [inline-methods] */
    public void f4bPf(String tag, byte b10) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        pIeOLUO0(tag, Db.JQAVH.aXYSYCVY(Byte.valueOf(b10)));
    }

    @Override // Cb.ECK8f
    public String oqgjooY(Ab.XbU7b descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return GMtmhHQ.oZ7qYn(descriptor, this.aXYSYCVY, i10);
    }

    @Override // Cb.IvVqPzQ
    /* JADX INFO: renamed from: pGHyP, reason: merged with bridge method [inline-methods] */
    public void hOK23P5(String tag, String value) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(value, "value");
        pIeOLUO0(tag, Db.JQAVH.eLbhX59K(value));
    }

    public abstract void pIeOLUO0(String str, JsonElement jsonElement);

    /* JADX WARN: Code duplicated, block: B:28:0x0087  */
    @Override // Bb.XbU7b
    public void q1ORKN(p739yb.VI3TfJlk serializer, Object obj) {
        String strELbhX59K;
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        if (bzHsCEa() == null && B7egvu.eLbhX59K(TPlO3.eszJ2B0a(serializer.getDescriptor(), eszJ2B0a()))) {
            new Qq2TyU2J(this.aXYSYCVY, this.eLbhX59K).q1ORKN(serializer, obj);
            return;
        }
        if (zDWsfFRp().osx7Pl0E().mTWLV()) {
            serializer.serialize(this, obj);
            return;
        }
        boolean z10 = serializer instanceof Cb.AAnYcst;
        if (!z10) {
            int i10 = BgOcqi.MY3jR.eszJ2B0a[zDWsfFRp().osx7Pl0E().osx7Pl0E().ordinal()];
            if (i10 != 1 && i10 != 2) {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                Ab.VVpVRy kind = serializer.getDescriptor().getKind();
                strELbhX59K = (Intrinsics.areEqual(kind, Ab.SFMiYa.MY3jR.eszJ2B0a) || Intrinsics.areEqual(kind, Ab.SFMiYa.LNd998w.eszJ2B0a)) ? BgOcqi.eLbhX59K(serializer.getDescriptor(), zDWsfFRp()) : null;
            }
        } else if (zDWsfFRp().osx7Pl0E().osx7Pl0E() != Db.MY3jR.NONE) {
        }
        if (z10) {
            Cb.AAnYcst aAnYcst = (Cb.AAnYcst) serializer;
            if (obj == null) {
                throw new IllegalArgumentException(("Value for serializer " + aAnYcst.getDescriptor() + " should always be non-null. Please report issue to the kotlinx.serialization tracker.").toString());
            }
            p739yb.VI3TfJlk vI3TfJlkAXYSYCVY = p739yb.GU39Hcg.aXYSYCVY(aAnYcst, this, obj);
            if (strELbhX59K != null) {
                BgOcqi.ivfTYNl(serializer, vI3TfJlkAXYSYCVY, strELbhX59K);
                BgOcqi.aXYSYCVY(vI3TfJlkAXYSYCVY.getDescriptor().getKind());
            }
            Intrinsics.checkNotNull(vI3TfJlkAXYSYCVY, "null cannot be cast to non-null type kotlinx.serialization.SerializationStrategy<T of kotlinx.serialization.json.internal.PolymorphicKt.encodePolymorphically>");
            serializer = vI3TfJlkAXYSYCVY;
        }
        if (strELbhX59K != null) {
            String strOZ7qYn = serializer.getDescriptor().oZ7qYn();
            this.ivfTYNl = strELbhX59K;
            this.osx7Pl0E = strOZ7qYn;
        }
        serializer.serialize(this, obj);
    }

    @Override // Cb.IvVqPzQ
    /* JADX INFO: renamed from: qCP0O, reason: merged with bridge method [inline-methods] */
    public void aNB31q(String tag, float f10) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        pIeOLUO0(tag, Db.JQAVH.aXYSYCVY(Float.valueOf(f10)));
        if (!this.zDWsfFRp.aXYSYCVY() && Math.abs(f10) > Float.MAX_VALUE) {
            throw AliKj1I.eLbhX59K(Float.valueOf(f10), tag, zgyCN88q().toString());
        }
    }

    @Override // Cb.IvVqPzQ
    /* JADX INFO: renamed from: rCZ0V, reason: merged with bridge method [inline-methods] */
    public void rrOpSI(String tag, short s10) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        pIeOLUO0(tag, Db.JQAVH.aXYSYCVY(Short.valueOf(s10)));
    }

    @Override // Bb.LNd998w
    public boolean rtsRj(Ab.XbU7b descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this.zDWsfFRp.rjljd6i();
    }

    @Override // Cb.IvVqPzQ, Bb.XbU7b
    public Bb.XbU7b sMxPLer(Ab.XbU7b descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (bzHsCEa() == null) {
            return new Qq2TyU2J(this.aXYSYCVY, this.eLbhX59K).sMxPLer(descriptor);
        }
        if (this.ivfTYNl != null) {
            this.osx7Pl0E = descriptor.oZ7qYn();
        }
        return super.sMxPLer(descriptor);
    }

    @Override // Cb.IvVqPzQ
    /* JADX INFO: renamed from: supclA, reason: merged with bridge method [inline-methods] */
    public void sgXstV(String tag, double d10) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        pIeOLUO0(tag, Db.JQAVH.aXYSYCVY(Double.valueOf(d10)));
        if (!this.zDWsfFRp.aXYSYCVY() && Math.abs(d10) > Double.MAX_VALUE) {
            throw AliKj1I.eLbhX59K(Double.valueOf(d10), tag, zgyCN88q().toString());
        }
    }

    @Override // Cb.IvVqPzQ
    /* JADX INFO: renamed from: yRhi0ouT, reason: merged with bridge method [inline-methods] */
    public void m7KrVcu(String tag, long j10) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        pIeOLUO0(tag, Db.JQAVH.aXYSYCVY(Long.valueOf(j10)));
    }

    @Override // Cb.IvVqPzQ
    public void yiLiUsMh(Ab.XbU7b descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.eLbhX59K.invoke(zgyCN88q());
    }

    @Override // Db.O5Z56VT6
    public void yxejkub(JsonElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        if (this.ivfTYNl == null || (element instanceof JsonObject)) {
            q1ORKN(Db.Gyx10a.eszJ2B0a, element);
        } else {
            BgOcqi.zDWsfFRp(this.osx7Pl0E, element);
            throw new KotlinNothingValueException();
        }
    }

    @Override // Db.O5Z56VT6
    public final Db.AAnYcst zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public abstract JsonElement zgyCN88q();

    @Override // Cb.IvVqPzQ
    /* JADX INFO: renamed from: zlPyDfl, reason: merged with bridge method [inline-methods] */
    public void d3penA(String tag, boolean z10) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        pIeOLUO0(tag, Db.JQAVH.eszJ2B0a(Boolean.valueOf(z10)));
    }

    public N1vNRFSd(Db.AAnYcst aAnYcst, Function1 function1) {
        this.aXYSYCVY = aAnYcst;
        this.eLbhX59K = function1;
        this.zDWsfFRp = aAnYcst.osx7Pl0E();
    }

    @Override // Bb.XbU7b
    public void fk0tr() {
    }
}
