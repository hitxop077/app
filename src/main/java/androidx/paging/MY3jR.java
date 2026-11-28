package androidx.paging;

import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR {
    public final H8UuVVi.MY3jR[] aXYSYCVY;
    public final ArrayDeque eLbhX59K;
    public final EnumC0655MY3jR[] eszJ2B0a;
    public boolean zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public ZTkvew3 aXYSYCVY;
        public final RkdvoZ eszJ2B0a;

        public AAnYcst(RkdvoZ loadType, ZTkvew3 pagingState) {
            Intrinsics.checkNotNullParameter(loadType, "loadType");
            Intrinsics.checkNotNullParameter(pagingState, "pagingState");
            this.eszJ2B0a = loadType;
            this.aXYSYCVY = pagingState;
        }

        public final ZTkvew3 aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final void eLbhX59K(ZTkvew3 zTkvew3) {
            Intrinsics.checkNotNullParameter(zTkvew3, "<set-?>");
            this.aXYSYCVY = zTkvew3;
        }

        public final RkdvoZ eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function1 {
        final /* synthetic */ RkdvoZ $loadType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(RkdvoZ rkdvoZ) {
            super(1);
            this.$loadType = rkdvoZ;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(AAnYcst it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            return Boolean.valueOf(it2.eszJ2B0a() == this.$loadType);
        }
    }

    /* JADX INFO: renamed from: androidx.paging.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public enum EnumC0655MY3jR {
        UNBLOCKED,
        COMPLETED,
        REQUIRES_REFRESH
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[RkdvoZ.values().length];
            try {
                iArr[RkdvoZ.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[EnumC0655MY3jR.values().length];
            try {
                iArr2[EnumC0655MY3jR.COMPLETED.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[EnumC0655MY3jR.REQUIRES_REFRESH.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[EnumC0655MY3jR.UNBLOCKED.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            aXYSYCVY = iArr2;
        }
    }

    public MY3jR() {
        int length = RkdvoZ.values().length;
        EnumC0655MY3jR[] enumC0655MY3jRArr = new EnumC0655MY3jR[length];
        for (int i10 = 0; i10 < length; i10++) {
            enumC0655MY3jRArr[i10] = EnumC0655MY3jR.UNBLOCKED;
        }
        this.eszJ2B0a = enumC0655MY3jRArr;
        int length2 = RkdvoZ.values().length;
        H8UuVVi.MY3jR[] mY3jRArr = new H8UuVVi.MY3jR[length2];
        for (int i11 = 0; i11 < length2; i11++) {
            mY3jRArr[i11] = null;
        }
        this.aXYSYCVY = mY3jRArr;
        this.eLbhX59K = new ArrayDeque();
    }

    public final void aXYSYCVY() {
        int length = this.aXYSYCVY.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.aXYSYCVY[i10] = null;
        }
    }

    public final Pair dUI84() {
        Object next;
        Iterator<E> it2 = this.eLbhX59K.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            AAnYcst aAnYcst = (AAnYcst) next;
            if (aAnYcst.eszJ2B0a() != RkdvoZ.REFRESH && this.eszJ2B0a[aAnYcst.eszJ2B0a().ordinal()] == EnumC0655MY3jR.UNBLOCKED) {
                break;
            }
        }
        AAnYcst aAnYcst2 = (AAnYcst) next;
        if (aAnYcst2 != null) {
            return TuplesKt.to(aAnYcst2.eszJ2B0a(), aAnYcst2.aXYSYCVY());
        }
        return null;
    }

    public final void eLbhX59K(RkdvoZ loadType) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        CollectionsKt.removeAll((List) this.eLbhX59K, (Function1) new LNd998w(loadType));
    }

    public final boolean eszJ2B0a(RkdvoZ loadType, ZTkvew3 pagingState) {
        Object next;
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        Intrinsics.checkNotNullParameter(pagingState, "pagingState");
        Iterator<E> it2 = this.eLbhX59K.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (((AAnYcst) next).eszJ2B0a() != loadType);
        AAnYcst aAnYcst = (AAnYcst) next;
        if (aAnYcst != null) {
            aAnYcst.eLbhX59K(pagingState);
            return false;
        }
        EnumC0655MY3jR enumC0655MY3jR = this.eszJ2B0a[loadType.ordinal()];
        if (enumC0655MY3jR == EnumC0655MY3jR.REQUIRES_REFRESH && loadType != RkdvoZ.REFRESH) {
            this.eLbhX59K.add(new AAnYcst(loadType, pagingState));
            return false;
        }
        if (enumC0655MY3jR != EnumC0655MY3jR.UNBLOCKED && loadType != RkdvoZ.REFRESH) {
            return false;
        }
        RkdvoZ rkdvoZ = RkdvoZ.REFRESH;
        if (loadType == rkdvoZ) {
            qLLw0g(rkdvoZ, null);
        }
        if (this.aXYSYCVY[loadType.ordinal()] == null) {
            return this.eLbhX59K.add(new AAnYcst(loadType, pagingState));
        }
        return false;
    }

    public final LksRT6 ivfTYNl() {
        return new LksRT6(osx7Pl0E(RkdvoZ.REFRESH), osx7Pl0E(RkdvoZ.PREPEND), osx7Pl0E(RkdvoZ.APPEND));
    }

    public final ZTkvew3 oZ7qYn() {
        Object next;
        Iterator<E> it2 = this.eLbhX59K.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (((AAnYcst) next).eszJ2B0a() != RkdvoZ.REFRESH);
        AAnYcst aAnYcst = (AAnYcst) next;
        if (aAnYcst != null) {
            return aAnYcst.aXYSYCVY();
        }
        return null;
    }

    public final H8UuVVi osx7Pl0E(RkdvoZ rkdvoZ) {
        EnumC0655MY3jR enumC0655MY3jR = this.eszJ2B0a[rkdvoZ.ordinal()];
        ArrayDeque arrayDeque = this.eLbhX59K;
        if (arrayDeque == null || !arrayDeque.isEmpty()) {
            Iterator<E> it2 = arrayDeque.iterator();
            while (it2.hasNext()) {
                if (((AAnYcst) it2.next()).eszJ2B0a() == rkdvoZ) {
                    if (enumC0655MY3jR == EnumC0655MY3jR.REQUIRES_REFRESH) {
                        break;
                    }
                    return H8UuVVi.AAnYcst.aXYSYCVY;
                }
            }
        }
        H8UuVVi.MY3jR mY3jR = this.aXYSYCVY[rkdvoZ.ordinal()];
        if (mY3jR != null) {
            return mY3jR;
        }
        int i10 = RFQ3AA8.aXYSYCVY[enumC0655MY3jR.ordinal()];
        if (i10 == 1) {
            return RFQ3AA8.eszJ2B0a[rkdvoZ.ordinal()] == 1 ? H8UuVVi.RFQ3AA8.aXYSYCVY.aXYSYCVY() : H8UuVVi.RFQ3AA8.aXYSYCVY.eszJ2B0a();
        }
        if (i10 == 2) {
            return H8UuVVi.RFQ3AA8.aXYSYCVY.aXYSYCVY();
        }
        if (i10 == 3) {
            return H8UuVVi.RFQ3AA8.aXYSYCVY.aXYSYCVY();
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void q1ORKN(boolean z10) {
        this.zDWsfFRp = z10;
    }

    public final void qLLw0g(RkdvoZ loadType, H8UuVVi.MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        this.aXYSYCVY[loadType.ordinal()] = mY3jR;
    }

    public final boolean rjljd6i() {
        return this.zDWsfFRp;
    }

    public final void zDWsfFRp() {
        this.eLbhX59K.clear();
    }

    public final void zPJpxWz(RkdvoZ loadType, EnumC0655MY3jR state) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        Intrinsics.checkNotNullParameter(state, "state");
        this.eszJ2B0a[loadType.ordinal()] = state;
    }
}
