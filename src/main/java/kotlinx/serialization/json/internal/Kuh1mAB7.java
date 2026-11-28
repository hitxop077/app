package kotlinx.serialization.json.internal;

import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Kuh1mAB7 extends Bb.AAnYcst implements Db.O5Z56VT6 {
    public final Db.AAnYcst aXYSYCVY;
    public boolean dUI84;
    public final Db8eU7XV eLbhX59K;
    public final SFMiYa eszJ2B0a;
    public final Eb.AAnYcst ivfTYNl;
    public String oZ7qYn;
    public final Db.W7Cnq5 osx7Pl0E;
    public String rjljd6i;
    public final Db.O5Z56VT6[] zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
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
            eszJ2B0a = iArr;
        }
    }

    public Kuh1mAB7(SFMiYa composer, Db.AAnYcst json, Db8eU7XV mode, Db.O5Z56VT6[] o5z56vt6Arr) {
        Intrinsics.checkNotNullParameter(composer, "composer");
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.eszJ2B0a = composer;
        this.aXYSYCVY = json;
        this.eLbhX59K = mode;
        this.zDWsfFRp = o5z56vt6Arr;
        this.ivfTYNl = zDWsfFRp().eszJ2B0a();
        this.osx7Pl0E = zDWsfFRp().osx7Pl0E();
        int iOrdinal = mode.ordinal();
        if (o5z56vt6Arr != null) {
            Db.O5Z56VT6 o5z56vt6 = o5z56vt6Arr[iOrdinal];
            if (o5z56vt6 == null && o5z56vt6 == this) {
                return;
            }
            o5z56vt6Arr[iOrdinal] = this;
        }
    }

    @Override // Bb.AAnYcst, Bb.LNd998w
    public void aXYSYCVY(Ab.XbU7b descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (this.eLbhX59K.end != 0) {
            this.eszJ2B0a.rJCQt16();
            this.eszJ2B0a.zDWsfFRp();
            this.eszJ2B0a.osx7Pl0E(this.eLbhX59K.end);
        }
    }

    @Override // Bb.AAnYcst
    public boolean ceTXybVl(Ab.XbU7b descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        int i11 = MY3jR.eszJ2B0a[this.eLbhX59K.ordinal()];
        if (i11 != 1) {
            boolean z10 = false;
            if (i11 != 2) {
                if (i11 != 3) {
                    if (!this.eszJ2B0a.eszJ2B0a()) {
                        this.eszJ2B0a.osx7Pl0E(',');
                    }
                    this.eszJ2B0a.eLbhX59K();
                    rJCQt16(GMtmhHQ.oZ7qYn(descriptor, zDWsfFRp(), i10));
                    this.eszJ2B0a.osx7Pl0E(':');
                    this.eszJ2B0a.mTWLV();
                } else {
                    if (i10 == 0) {
                        this.dUI84 = true;
                    }
                    if (i10 == 1) {
                        this.eszJ2B0a.osx7Pl0E(',');
                        this.eszJ2B0a.mTWLV();
                        this.dUI84 = false;
                    }
                }
            } else if (this.eszJ2B0a.eszJ2B0a()) {
                this.dUI84 = true;
                this.eszJ2B0a.eLbhX59K();
            } else {
                if (i10 % 2 == 0) {
                    this.eszJ2B0a.osx7Pl0E(',');
                    this.eszJ2B0a.eLbhX59K();
                    z10 = true;
                } else {
                    this.eszJ2B0a.osx7Pl0E(':');
                    this.eszJ2B0a.mTWLV();
                }
                this.dUI84 = z10;
            }
        } else {
            if (!this.eszJ2B0a.eszJ2B0a()) {
                this.eszJ2B0a.osx7Pl0E(',');
            }
            this.eszJ2B0a.eLbhX59K();
        }
        return true;
    }

    @Override // Bb.AAnYcst, Bb.XbU7b
    public void eImdmIyv(long j10) {
        if (this.dUI84) {
            rJCQt16(String.valueOf(j10));
        } else {
            this.eszJ2B0a.zPJpxWz(j10);
        }
    }

    @Override // Bb.AAnYcst, Bb.XbU7b
    public Bb.LNd998w eLbhX59K(Ab.XbU7b descriptor) {
        Db.O5Z56VT6 o5z56vt6;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Db8eU7XV db8eU7XVAXYSYCVY = TPlO3.aXYSYCVY(zDWsfFRp(), descriptor);
        char c10 = db8eU7XVAXYSYCVY.begin;
        if (c10 != 0) {
            this.eszJ2B0a.osx7Pl0E(c10);
            this.eszJ2B0a.aXYSYCVY();
        }
        String str = this.oZ7qYn;
        if (str != null) {
            String strOZ7qYn = this.rjljd6i;
            if (strOZ7qYn == null) {
                strOZ7qYn = descriptor.oZ7qYn();
            }
            f4bPf(str, strOZ7qYn);
            this.oZ7qYn = null;
            this.rjljd6i = null;
        }
        if (this.eLbhX59K == db8eU7XVAXYSYCVY) {
            return this;
        }
        Db.O5Z56VT6[] o5z56vt6Arr = this.zDWsfFRp;
        return (o5z56vt6Arr == null || (o5z56vt6 = o5z56vt6Arr[db8eU7XVAXYSYCVY.ordinal()]) == null) ? new Kuh1mAB7(this.eszJ2B0a, zDWsfFRp(), db8eU7XVAXYSYCVY, this.zDWsfFRp) : o5z56vt6;
    }

    @Override // Bb.XbU7b
    public Eb.AAnYcst eszJ2B0a() {
        return this.ivfTYNl;
    }

    public final void f4bPf(String str, String str2) {
        this.eszJ2B0a.eLbhX59K();
        rJCQt16(str);
        this.eszJ2B0a.osx7Pl0E(':');
        this.eszJ2B0a.mTWLV();
        rJCQt16(str2);
    }

    @Override // Bb.AAnYcst, Bb.XbU7b
    public void gA0EO(char c10) {
        rJCQt16(String.valueOf(c10));
    }

    @Override // Bb.AAnYcst, Bb.XbU7b
    public void ivfTYNl(Ab.XbU7b enumDescriptor, int i10) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        rJCQt16(enumDescriptor.osx7Pl0E(i10));
    }

    @Override // Bb.AAnYcst, Bb.XbU7b
    public void jAM6dcNA(double d10) {
        if (this.dUI84) {
            rJCQt16(String.valueOf(d10));
        } else {
            this.eszJ2B0a.dUI84(d10);
        }
        if (!this.osx7Pl0E.aXYSYCVY() && Math.abs(d10) > Double.MAX_VALUE) {
            throw AliKj1I.aXYSYCVY(Double.valueOf(d10), this.eszJ2B0a.eszJ2B0a.toString());
        }
    }

    @Override // Bb.AAnYcst, Bb.XbU7b
    public void mK94T() {
        this.eszJ2B0a.qLLw0g(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL);
    }

    @Override // Bb.AAnYcst, Bb.XbU7b
    public void mTWLV(int i10) {
        if (this.dUI84) {
            rJCQt16(String.valueOf(i10));
        } else {
            this.eszJ2B0a.rjljd6i(i10);
        }
    }

    @Override // Bb.AAnYcst, Bb.XbU7b
    public void oZ7qYn(short s10) {
        if (this.dUI84) {
            rJCQt16(String.valueOf((int) s10));
        } else {
            this.eszJ2B0a.q1ORKN(s10);
        }
    }

    @Override // Bb.AAnYcst, Bb.XbU7b
    public void osx7Pl0E(byte b10) {
        if (this.dUI84) {
            rJCQt16(String.valueOf((int) b10));
        } else {
            this.eszJ2B0a.ivfTYNl(b10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0061  */
    @Override // Bb.XbU7b
    public void q1ORKN(p739yb.VI3TfJlk serializer, Object obj) {
        String strELbhX59K;
        Intrinsics.checkNotNullParameter(serializer, "serializer");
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
            this.oZ7qYn = strELbhX59K;
            this.rjljd6i = strOZ7qYn;
        }
        serializer.serialize(this, obj);
    }

    @Override // Bb.AAnYcst, Bb.XbU7b
    public void qLLw0g(float f10) {
        if (this.dUI84) {
            rJCQt16(String.valueOf(f10));
        } else {
            this.eszJ2B0a.oZ7qYn(f10);
        }
        if (!this.osx7Pl0E.aXYSYCVY() && Math.abs(f10) > Float.MAX_VALUE) {
            throw AliKj1I.aXYSYCVY(Float.valueOf(f10), this.eszJ2B0a.eszJ2B0a.toString());
        }
    }

    @Override // Bb.AAnYcst, Bb.XbU7b
    public void rJCQt16(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.eszJ2B0a.uYRSwDm(value);
    }

    @Override // Bb.AAnYcst, Bb.XbU7b
    public void rjljd6i(boolean z10) {
        if (this.dUI84) {
            rJCQt16(String.valueOf(z10));
        } else {
            this.eszJ2B0a.uTIfLNK0(z10);
        }
    }

    @Override // Bb.LNd998w
    public boolean rtsRj(Ab.XbU7b descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this.osx7Pl0E.rjljd6i();
    }

    @Override // Bb.AAnYcst, Bb.XbU7b
    public Bb.XbU7b sMxPLer(Ab.XbU7b descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (ECK8f.aXYSYCVY(descriptor)) {
            SFMiYa nUIvmoc = this.eszJ2B0a;
            if (!(nUIvmoc instanceof NUIvmoc)) {
                nUIvmoc = new NUIvmoc(nUIvmoc.eszJ2B0a, this.dUI84);
            }
            return new Kuh1mAB7(nUIvmoc, zDWsfFRp(), this.eLbhX59K, (Db.O5Z56VT6[]) null);
        }
        if (ECK8f.eszJ2B0a(descriptor)) {
            SFMiYa u080f = this.eszJ2B0a;
            if (!(u080f instanceof U080F)) {
                u080f = new U080F(u080f.eszJ2B0a, this.dUI84);
            }
            return new Kuh1mAB7(u080f, zDWsfFRp(), this.eLbhX59K, (Db.O5Z56VT6[]) null);
        }
        if (this.oZ7qYn == null) {
            return super.sMxPLer(descriptor);
        }
        this.rjljd6i = descriptor.oZ7qYn();
        return this;
    }

    @Override // Bb.AAnYcst, Bb.LNd998w
    public void uTIfLNK0(Ab.XbU7b descriptor, int i10, p739yb.VI3TfJlk serializer, Object obj) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        if (obj != null || this.osx7Pl0E.zPJpxWz()) {
            super.uTIfLNK0(descriptor, i10, serializer, obj);
        }
    }

    @Override // Db.O5Z56VT6
    public void yxejkub(JsonElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        if (this.oZ7qYn == null || (element instanceof JsonObject)) {
            q1ORKN(Db.Gyx10a.eszJ2B0a, element);
        } else {
            BgOcqi.zDWsfFRp(this.rjljd6i, element);
            throw new KotlinNothingValueException();
        }
    }

    @Override // Db.O5Z56VT6
    public Db.AAnYcst zDWsfFRp() {
        return this.aXYSYCVY;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Kuh1mAB7(XR9Xco output, Db.AAnYcst json, Db8eU7XV mode, Db.O5Z56VT6[] modeReuseCache) {
        this(AXWzg4r.eszJ2B0a(output, json), json, mode, modeReuseCache);
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(modeReuseCache, "modeReuseCache");
    }
}
