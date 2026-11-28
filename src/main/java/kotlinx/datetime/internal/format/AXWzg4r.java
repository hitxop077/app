package kotlinx.datetime.internal.format;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.one97.paytm.oauth.utils.Oyh.RMYshdd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AXWzg4r implements O5Z56VT6 {
    public final U080F aXYSYCVY;
    public final List eLbhX59K;
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst extends FunctionReferenceImpl implements Function1 {
        public AAnYcst(Object obj) {
            super(1, obj, Jg4Z0Io9.class, "test", "test(Ljava/lang/Object;)Z", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(Object obj) {
            return Boolean.valueOf(((Jg4Z0Io9) this.receiver).test(obj));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function1 {
        public LNd998w() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m1950invoke(obj);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m1950invoke(Object obj) {
            for (MY3jR mY3jR : AXWzg4r.this.eLbhX59K) {
                mY3jR.eszJ2B0a.eLbhX59K(obj, mY3jR.aXYSYCVY);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final C1528MY3jR eLbhX59K = new C1528MY3jR(null);
        public final Object aXYSYCVY;
        public final kotlinx.datetime.internal.format.AAnYcst eszJ2B0a;

        /* JADX INFO: renamed from: kotlinx.datetime.internal.format.AXWzg4r$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1528MY3jR {
            public /* synthetic */ C1528MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final MY3jR eszJ2B0a(SFMiYa field) {
                Intrinsics.checkNotNullParameter(field, "field");
                Object objEszJ2B0a = field.eszJ2B0a();
                if (objEszJ2B0a != null) {
                    return new MY3jR(field.aXYSYCVY(), objEszJ2B0a, null);
                }
                throw new IllegalArgumentException(("The field '" + field.getName() + "' does not define a default value").toString());
            }

            public C1528MY3jR() {
            }
        }

        public /* synthetic */ MY3jR(kotlinx.datetime.internal.format.AAnYcst aAnYcst, Object obj, DefaultConstructorMarker defaultConstructorMarker) {
            this(aAnYcst, obj);
        }

        public MY3jR(kotlinx.datetime.internal.format.AAnYcst aAnYcst, Object obj) {
            this.eszJ2B0a = aAnYcst;
            this.aXYSYCVY = obj;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(Object obj) {
            return Boolean.valueOf(((IMpOqqn) this.receiver).test(obj));
        }

        public RFQ3AA8(Object obj) {
            super(1, obj, IMpOqqn.class, "test", RMYshdd.DcFGHCV, 0);
        }
    }

    public AXWzg4r(String onZero, U080F format) {
        Intrinsics.checkNotNullParameter(onZero, "onZero");
        Intrinsics.checkNotNullParameter(format, "format");
        this.eszJ2B0a = onZero;
        this.aXYSYCVY = format;
        List listAXYSYCVY = VI3TfJlk.aXYSYCVY(format);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listAXYSYCVY, 10));
        Iterator it2 = listAXYSYCVY.iterator();
        while (it2.hasNext()) {
            arrayList.add(((Bv3FS) it2.next()).eLbhX59K());
        }
        List listDistinct = CollectionsKt.distinct(arrayList);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listDistinct, 10));
        Iterator it3 = listDistinct.iterator();
        while (it3.hasNext()) {
            arrayList2.add(MY3jR.eLbhX59K.eszJ2B0a((SFMiYa) it3.next()));
        }
        this.eLbhX59K = arrayList2;
    }

    @Override // kotlinx.datetime.internal.format.U080F
    public kotlinx.datetime.internal.format.parser.Gyx10a aXYSYCVY() {
        return new kotlinx.datetime.internal.format.parser.Gyx10a(CollectionsKt.emptyList(), CollectionsKt.listOf((Object[]) new kotlinx.datetime.internal.format.parser.Gyx10a[]{this.aXYSYCVY.aXYSYCVY(), kotlinx.datetime.internal.format.parser.SFMiYa.aXYSYCVY(CollectionsKt.listOf((Object[]) new kotlinx.datetime.internal.format.parser.Gyx10a[]{new JQAVH(this.eszJ2B0a).aXYSYCVY(), new kotlinx.datetime.internal.format.parser.Gyx10a(this.eLbhX59K.isEmpty() ? CollectionsKt.emptyList() : CollectionsKt.listOf(new kotlinx.datetime.internal.format.parser.JmXmcSi(new LNd998w())), CollectionsKt.emptyList())}))}));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AXWzg4r)) {
            return false;
        }
        AXWzg4r aXWzg4r = (AXWzg4r) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, aXWzg4r.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aXWzg4r.aXYSYCVY);
    }

    @Override // kotlinx.datetime.internal.format.U080F
    public p530rb.N1vNRFSd eszJ2B0a() {
        p530rb.N1vNRFSd n1vNRFSdEszJ2B0a = this.aXYSYCVY.eszJ2B0a();
        List<MY3jR> list = this.eLbhX59K;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (MY3jR mY3jR : list) {
            arrayList.add(new W7Cnq5(mY3jR.aXYSYCVY, new JmXmcSi(mY3jR.eszJ2B0a)));
        }
        Jg4Z0Io9 jg4Z0Io9EszJ2B0a = XR9Xco.eszJ2B0a(arrayList);
        return jg4Z0Io9EszJ2B0a instanceof IMpOqqn ? new p530rb.RFQ3AA8(this.eszJ2B0a) : new p530rb.AAnYcst(CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(new AAnYcst(jg4Z0Io9EszJ2B0a), new p530rb.RFQ3AA8(this.eszJ2B0a)), TuplesKt.to(new RFQ3AA8(IMpOqqn.eszJ2B0a), n1vNRFSdEszJ2B0a)}));
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "Optional(" + this.eszJ2B0a + ", " + this.aXYSYCVY + ')';
    }

    public final U080F zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
