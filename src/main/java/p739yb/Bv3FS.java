package p739yb;

import Ab.LNd998w;
import Ab.MY3jR;
import Ab.VVpVRy;
import Ab.XbU7b;
import Bb.RFQ3AA8;
import Cb.AAnYcst;
import java.lang.annotation.Annotation;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KClass;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Bv3FS extends AAnYcst {
    public List aXYSYCVY;
    public final Lazy eLbhX59K;
    public final KClass eszJ2B0a;
    public final Map ivfTYNl;
    public final Map zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Grouping {
        public final /* synthetic */ Iterable eszJ2B0a;

        public MY3jR(Iterable iterable) {
            this.eszJ2B0a = iterable;
        }

        @Override // kotlin.collections.Grouping
        public Object keyOf(Object obj) {
            return ((AAnYcst) ((Map.Entry) obj).getValue()).getDescriptor().oZ7qYn();
        }

        @Override // kotlin.collections.Grouping
        public Iterator sourceIterator() {
            return this.eszJ2B0a.iterator();
        }
    }

    public Bv3FS(final String serialName, KClass baseClass, KClass[] subclasses, AAnYcst[] subclassSerializers) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(subclasses, "subclasses");
        Intrinsics.checkNotNullParameter(subclassSerializers, "subclassSerializers");
        this.eszJ2B0a = baseClass;
        this.aXYSYCVY = CollectionsKt.emptyList();
        this.eLbhX59K = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: yb.HicDZW
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Bv3FS.zPJpxWz(serialName, this);
            }
        });
        if (subclasses.length != subclassSerializers.length) {
            throw new IllegalArgumentException("All subclasses of sealed class " + osx7Pl0E().getSimpleName() + " should be marked @Serializable");
        }
        Map map = MapsKt.toMap(ArraysKt.zip(subclasses, subclassSerializers));
        this.zDWsfFRp = map;
        MY3jR mY3jR = new MY3jR(map.entrySet());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator itSourceIterator = mY3jR.sourceIterator();
        while (itSourceIterator.hasNext()) {
            Object next = itSourceIterator.next();
            Object objKeyOf = mY3jR.keyOf(next);
            Object obj = linkedHashMap.get(objKeyOf);
            if (obj == null) {
                linkedHashMap.containsKey(objKeyOf);
            }
            Map.Entry entry = (Map.Entry) next;
            Map.Entry entry2 = (Map.Entry) obj;
            String str = (String) objKeyOf;
            if (entry2 != null) {
                throw new IllegalStateException(("Multiple sealed subclasses of '" + osx7Pl0E() + "' have the same serial name '" + str + "': '" + entry2.getKey() + "', '" + entry.getKey() + '\'').toString());
            }
            linkedHashMap.put(objKeyOf, entry);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry3 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry3.getKey(), (AAnYcst) ((Map.Entry) entry3.getValue()).getValue());
        }
        this.ivfTYNl = linkedHashMap2;
    }

    public static final Unit q1ORKN(Bv3FS bv3FS, Ab.MY3jR buildSerialDescriptor) {
        Intrinsics.checkNotNullParameter(buildSerialDescriptor, "$this$buildSerialDescriptor");
        for (Map.Entry entry : bv3FS.ivfTYNl.entrySet()) {
            Ab.MY3jR.aXYSYCVY(buildSerialDescriptor, (String) entry.getKey(), ((AAnYcst) entry.getValue()).getDescriptor(), null, false, 12, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit qLLw0g(final Bv3FS bv3FS, Ab.MY3jR buildSerialDescriptor) {
        Intrinsics.checkNotNullParameter(buildSerialDescriptor, "$this$buildSerialDescriptor");
        Ab.MY3jR.aXYSYCVY(buildSerialDescriptor, "type", p768zb.MY3jR.jdF33N(StringCompanionObject.INSTANCE).getDescriptor(), null, false, 12, null);
        Ab.MY3jR.aXYSYCVY(buildSerialDescriptor, "value", Ab.Bv3FS.dUI84("kotlinx.serialization.Sealed<" + bv3FS.osx7Pl0E().getSimpleName() + Typography.greater, VVpVRy.MY3jR.eszJ2B0a, new XbU7b[0], new Function1() { // from class: yb.Lx1jI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Bv3FS.q1ORKN(this.njNibPNp, (MY3jR) obj);
            }
        }), null, false, 12, null);
        buildSerialDescriptor.oZ7qYn(bv3FS.aXYSYCVY);
        return Unit.INSTANCE;
    }

    public static final XbU7b zPJpxWz(String str, final Bv3FS bv3FS) {
        return Ab.Bv3FS.dUI84(str, LNd998w.AAnYcst.eszJ2B0a, new XbU7b[0], new Function1() { // from class: yb.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Bv3FS.qLLw0g(this.njNibPNp, (MY3jR) obj);
            }
        });
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public XbU7b getDescriptor() {
        return (XbU7b) this.eLbhX59K.getValue();
    }

    @Override // Cb.AAnYcst
    public VI3TfJlk ivfTYNl(Bb.XbU7b encoder, Object value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        AAnYcst aAnYcst = (AAnYcst) this.zDWsfFRp.get(Reflection.getOrCreateKotlinClass(value.getClass()));
        AAnYcst aAnYcstIvfTYNl = aAnYcst != null ? aAnYcst : super.ivfTYNl(encoder, value);
        if (aAnYcstIvfTYNl != null) {
            return aAnYcstIvfTYNl;
        }
        return null;
    }

    @Override // Cb.AAnYcst
    public KClass osx7Pl0E() {
        return this.eszJ2B0a;
    }

    @Override // Cb.AAnYcst
    public p739yb.MY3jR zDWsfFRp(RFQ3AA8 decoder, String str) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        AAnYcst aAnYcst = (AAnYcst) this.ivfTYNl.get(str);
        return aAnYcst != null ? aAnYcst : super.zDWsfFRp(decoder, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Bv3FS(String serialName, KClass baseClass, KClass[] subclasses, AAnYcst[] subclassSerializers, Annotation[] classAnnotations) {
        this(serialName, baseClass, subclasses, subclassSerializers);
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(subclasses, "subclasses");
        Intrinsics.checkNotNullParameter(subclassSerializers, "subclassSerializers");
        Intrinsics.checkNotNullParameter(classAnnotations, "classAnnotations");
        this.aXYSYCVY = ArraysKt.asList(classAnnotations);
    }
}
