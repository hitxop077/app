package androidx.paging;

import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class ECK8f {
    public final Jg4Z0Io9 eszJ2B0a = new Jg4Z0Io9(RFQ3AA8.INSTANCE, null, 2, 0 == true ? 1 : 0);

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst {

        /* JADX INFO: renamed from: androidx.paging.ECK8f$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0639AAnYcst extends AAnYcst {
            public C0639AAnYcst() {
                super(null);
            }

            public String toString() {
                return "LoadResult.Invalid";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends AAnYcst {
            public final Throwable njNibPNp;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Throwable throwable) {
                super(null);
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                this.njNibPNp = throwable;
            }

            public final Throwable eLbhX59K() {
                return this.njNibPNp;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof MY3jR) && Intrinsics.areEqual(this.njNibPNp, ((MY3jR) obj).njNibPNp);
            }

            public int hashCode() {
                return this.njNibPNp.hashCode();
            }

            public String toString() {
                return StringsKt.trimMargin$default("LoadResult.Error(\n                    |   throwable: " + this.njNibPNp + "\n                    |) ", null, 1, null);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends AAnYcst implements Iterable, KMappedMarker {
            public static final MY3jR fdmP9GD = new MY3jR(null);
            public static final RFQ3AA8 vskcqLTQ = new RFQ3AA8(CollectionsKt.emptyList(), null, null, 0, 0);
            public final Object gmzPK;
            public final List njNibPNp;
            public final Object vo5p9AUA;
            public final int xINpNt2d;
            public final int zYD7SXW6;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR {
                public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public MY3jR() {
                }
            }

            public /* synthetic */ RFQ3AA8(List list, Object obj, Object obj2, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
                this(list, obj, obj2, (i12 & 8) != 0 ? Integer.MIN_VALUE : i10, (i12 & 16) != 0 ? Integer.MIN_VALUE : i11);
            }

            public final int dUI84() {
                return this.zYD7SXW6;
            }

            public final List eLbhX59K() {
                return this.njNibPNp;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof RFQ3AA8)) {
                    return false;
                }
                RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
                return Intrinsics.areEqual(this.njNibPNp, rfq3aa8.njNibPNp) && Intrinsics.areEqual(this.vo5p9AUA, rfq3aa8.vo5p9AUA) && Intrinsics.areEqual(this.gmzPK, rfq3aa8.gmzPK) && this.zYD7SXW6 == rfq3aa8.zYD7SXW6 && this.xINpNt2d == rfq3aa8.xINpNt2d;
            }

            public int hashCode() {
                int iHashCode = this.njNibPNp.hashCode() * 31;
                Object obj = this.vo5p9AUA;
                int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
                Object obj2 = this.gmzPK;
                return ((((iHashCode2 + (obj2 != null ? obj2.hashCode() : 0)) * 31) + Integer.hashCode(this.zYD7SXW6)) * 31) + Integer.hashCode(this.xINpNt2d);
            }

            @Override // java.lang.Iterable
            public Iterator iterator() {
                return this.njNibPNp.listIterator();
            }

            public final int ivfTYNl() {
                return this.xINpNt2d;
            }

            public final Object q1ORKN() {
                return this.vo5p9AUA;
            }

            public final Object qLLw0g() {
                return this.gmzPK;
            }

            public String toString() {
                return StringsKt.trimMargin$default("LoadResult.Page(\n                    |   data size: " + this.njNibPNp.size() + "\n                    |   first Item: " + CollectionsKt.firstOrNull(this.njNibPNp) + "\n                    |   last Item: " + CollectionsKt.lastOrNull(this.njNibPNp) + "\n                    |   nextKey: " + this.gmzPK + "\n                    |   prevKey: " + this.vo5p9AUA + "\n                    |   itemsBefore: " + this.zYD7SXW6 + "\n                    |   itemsAfter: " + this.xINpNt2d + "\n                    |) ", null, 1, null);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(List data, Object obj, Object obj2, int i10, int i11) {
                super(null);
                Intrinsics.checkNotNullParameter(data, "data");
                this.njNibPNp = data;
                this.vo5p9AUA = obj;
                this.gmzPK = obj2;
                this.zYD7SXW6 = i10;
                this.xINpNt2d = i11;
                if (i10 != Integer.MIN_VALUE && i10 < 0) {
                    throw new IllegalArgumentException("itemsBefore cannot be negative");
                }
                if (i11 != Integer.MIN_VALUE && i11 < 0) {
                    throw new IllegalArgumentException("itemsAfter cannot be negative");
                }
            }
        }

        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR {
        public static final AAnYcst eLbhX59K = new AAnYcst(null);
        public final boolean aXYSYCVY;
        public final int eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst {

            /* JADX INFO: renamed from: androidx.paging.ECK8f$MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public /* synthetic */ class C0640MY3jR {
                public static final /* synthetic */ int[] eszJ2B0a;

                static {
                    int[] iArr = new int[RkdvoZ.values().length];
                    try {
                        iArr[RkdvoZ.REFRESH.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[RkdvoZ.PREPEND.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[RkdvoZ.APPEND.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    eszJ2B0a = iArr;
                }
            }

            public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final MY3jR eszJ2B0a(RkdvoZ loadType, Object obj, int i10, boolean z10) {
                Intrinsics.checkNotNullParameter(loadType, "loadType");
                int i11 = C0640MY3jR.eszJ2B0a[loadType.ordinal()];
                if (i11 == 1) {
                    return new LNd998w(obj, i10, z10);
                }
                if (i11 == 2) {
                    if (obj != null) {
                        return new RFQ3AA8(obj, i10, z10);
                    }
                    throw new IllegalArgumentException("key cannot be null for prepend");
                }
                if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                if (obj != null) {
                    return new C0641MY3jR(obj, i10, z10);
                }
                throw new IllegalArgumentException("key cannot be null for append");
            }

            public AAnYcst() {
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w extends MY3jR {
            public final Object zDWsfFRp;

            public LNd998w(Object obj, int i10, boolean z10) {
                super(i10, z10, null);
                this.zDWsfFRp = obj;
            }

            @Override // androidx.paging.ECK8f.MY3jR
            public Object eszJ2B0a() {
                return this.zDWsfFRp;
            }
        }

        /* JADX INFO: renamed from: androidx.paging.ECK8f$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0641MY3jR extends MY3jR {
            public final Object zDWsfFRp;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0641MY3jR(Object key, int i10, boolean z10) {
                super(i10, z10, null);
                Intrinsics.checkNotNullParameter(key, "key");
                this.zDWsfFRp = key;
            }

            @Override // androidx.paging.ECK8f.MY3jR
            public Object eszJ2B0a() {
                return this.zDWsfFRp;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends MY3jR {
            public final Object zDWsfFRp;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(Object key, int i10, boolean z10) {
                super(i10, z10, null);
                Intrinsics.checkNotNullParameter(key, "key");
                this.zDWsfFRp = key;
            }

            @Override // androidx.paging.ECK8f.MY3jR
            public Object eszJ2B0a() {
                return this.zDWsfFRp;
            }
        }

        public /* synthetic */ MY3jR(int i10, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
            this(i10, z10);
        }

        public final int aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public abstract Object eszJ2B0a();

        public MY3jR(int i10, boolean z10) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = z10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        public static final RFQ3AA8 INSTANCE = new RFQ3AA8();

        public RFQ3AA8() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Function0<Unit>) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(Function0<Unit> it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            it2.invoke();
        }
    }

    public abstract boolean aXYSYCVY();

    public final void dUI84(Function0 onInvalidatedCallback) {
        Intrinsics.checkNotNullParameter(onInvalidatedCallback, "onInvalidatedCallback");
        this.eszJ2B0a.eLbhX59K(onInvalidatedCallback);
    }

    public boolean eLbhX59K() {
        return false;
    }

    public final boolean eszJ2B0a() {
        return this.eszJ2B0a.eszJ2B0a();
    }

    public final void ivfTYNl() {
        IMpOqqn iMpOqqnEszJ2B0a;
        if (this.eszJ2B0a.aXYSYCVY() && (iMpOqqnEszJ2B0a = PGzD6265.eszJ2B0a()) != null && iMpOqqnEszJ2B0a.isLoggable(3)) {
            iMpOqqnEszJ2B0a.eszJ2B0a(3, "Invalidated PagingSource " + this, null);
        }
    }

    public final void oZ7qYn(Function0 onInvalidatedCallback) {
        Intrinsics.checkNotNullParameter(onInvalidatedCallback, "onInvalidatedCallback");
        this.eszJ2B0a.zDWsfFRp(onInvalidatedCallback);
    }

    public abstract Object osx7Pl0E(MY3jR mY3jR, Continuation continuation);

    public abstract Object zDWsfFRp(ZTkvew3 zTkvew3);
}
