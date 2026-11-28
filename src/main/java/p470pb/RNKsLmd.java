package p470pb;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlinx.datetime.internal.format.H8UuVVi;
import kotlinx.datetime.internal.format.PGzD6265;
import kotlinx.datetime.internal.format.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RNKsLmd {
    public static final RFQ3AA8 aXYSYCVY;
    public static final PGzD6265 eLbhX59K;
    public static final RNKsLmd eszJ2B0a = new RNKsLmd();
    public static final PGzD6265 ivfTYNl;
    public static final PGzD6265 zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements VVpVRy {
        public final H8UuVVi eszJ2B0a = new H8UuVVi(new MutablePropertyReference1Impl() { // from class: pb.RNKsLmd.RFQ3AA8.MY3jR
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((QLaNltKD) obj).eszJ2B0a();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((QLaNltKD) obj).ivfTYNl((Boolean) obj2);
            }
        });

        @Override // kotlinx.datetime.internal.format.VVpVRy
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public H8UuVVi eszJ2B0a() {
            return this.eszJ2B0a;
        }

        @Override // kotlinx.datetime.internal.format.VVpVRy
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public boolean aXYSYCVY(QLaNltKD obj) {
            Intrinsics.checkNotNullParameter(obj, "obj");
            Integer numRtsRj = obj.rtsRj();
            if ((numRtsRj != null ? numRtsRj.intValue() : 0) == 0) {
                Integer numOyaOvpOs = obj.oyaOvpOs();
                if ((numOyaOvpOs != null ? numOyaOvpOs.intValue() : 0) == 0) {
                    Integer numQ1ORKN = obj.q1ORKN();
                    if ((numQ1ORKN != null ? numQ1ORKN.intValue() : 0) == 0) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    static {
        RFQ3AA8 rfq3aa8 = new RFQ3AA8();
        aXYSYCVY = rfq3aa8;
        eLbhX59K = new PGzD6265(new H8UuVVi(new MutablePropertyReference1Impl() { // from class: pb.RNKsLmd.LNd998w
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((QLaNltKD) obj).rtsRj();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((QLaNltKD) obj).oZ7qYn((Integer) obj2);
            }
        }), 0, 18, null, 0, rfq3aa8, 8, null);
        zDWsfFRp = new PGzD6265(new H8UuVVi(new MutablePropertyReference1Impl() { // from class: pb.RNKsLmd.MY3jR
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((QLaNltKD) obj).oyaOvpOs();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((QLaNltKD) obj).osx7Pl0E((Integer) obj2);
            }
        }), 0, 59, null, 0, rfq3aa8, 8, null);
        ivfTYNl = new PGzD6265(new H8UuVVi(new MutablePropertyReference1Impl() { // from class: pb.RNKsLmd.AAnYcst
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((QLaNltKD) obj).q1ORKN();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((QLaNltKD) obj).bsO5Vo((Integer) obj2);
            }
        }), 0, 59, null, 0, rfq3aa8, 8, null);
    }

    public final PGzD6265 aXYSYCVY() {
        return ivfTYNl;
    }

    public final PGzD6265 eLbhX59K() {
        return eLbhX59K;
    }

    public final PGzD6265 eszJ2B0a() {
        return zDWsfFRp;
    }
}
