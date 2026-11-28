package org.jetbrains.compose.resources.vector;

import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.BB13E1gA;
import androidx.compose.ui.graphics.BcXKTU;
import androidx.compose.ui.graphics.DVb0tc;
import androidx.compose.ui.graphics.IvVqPzQ;
import androidx.compose.ui.graphics.QKCGraM;
import androidx.compose.ui.graphics.RVhqXS;
import androidx.compose.ui.graphics.ZCSXESq;
import androidx.compose.ui.graphics.vector.U080F;
import easypay.manager.Constants;
import fu36n3.GU39Hcg;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class RFQ3AA8 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends RestrictedSuspendLambda implements Function2 {
        final /* synthetic */ fu.MY3jR $this_childrenSequence;
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(fu.MY3jR mY3jR, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$this_childrenSequence = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$this_childrenSequence, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0034  */
        /* JADX WARN: Code duplicated, block: B:12:0x004c A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x004a -> B:13:0x004d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 1
                if (r1 == 0) goto L1f
                if (r1 != r2) goto L17
                int r1 = r5.I$1
                int r3 = r5.I$0
                java.lang.Object r4 = r5.L$0
                kotlin.sequences.SequenceScope r4 = (kotlin.sequences.SequenceScope) r4
                kotlin.ResultKt.throwOnFailure(r6)
                goto L4d
            L17:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1f:
                kotlin.ResultKt.throwOnFailure(r6)
                java.lang.Object r6 = r5.L$0
                kotlin.sequences.SequenceScope r6 = (kotlin.sequences.SequenceScope) r6
                fu.MY3jR r1 = r5.$this_childrenSequence
                fu.N1vNRFSd r1 = r1.dUI84()
                int r1 = r1.getLength()
                r3 = 0
                r4 = r6
            L32:
                if (r3 >= r1) goto L4f
                fu.MY3jR r6 = r5.$this_childrenSequence
                fu.N1vNRFSd r6 = r6.dUI84()
                fu.RFQ3AA8 r6 = r6.eszJ2B0a(r3)
                r5.L$0 = r4
                r5.I$0 = r3
                r5.I$1 = r1
                r5.label = r2
                java.lang.Object r6 = r4.yield(r6, r5)
                if (r6 != r0) goto L4d
                return r0
            L4d:
                int r3 = r3 + r2
                goto L32
            L4f:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: org.jetbrains.compose.resources.vector.RFQ3AA8.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SequenceScope<? super fu.RFQ3AA8> sequenceScope, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function1 {
        public static final LNd998w INSTANCE = new LNd998w();

        public LNd998w() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(fu.MY3jR it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            return Boolean.valueOf(Intrinsics.areEqual(it2.aXYSYCVY(), TooltipItemAddressModel.TYPE_ITEM));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(Object obj) {
            return Boolean.valueOf(obj instanceof fu.MY3jR);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function1 {
        public static final N1vNRFSd INSTANCE = new N1vNRFSd();

        public N1vNRFSd() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(Object obj) {
            return Boolean.valueOf(obj instanceof fu.MY3jR);
        }
    }

    /* JADX INFO: renamed from: org.jetbrains.compose.resources.vector.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2154RFQ3AA8 extends Lambda implements Function1 {
        public static final C2154RFQ3AA8 INSTANCE = new C2154RFQ3AA8();

        public C2154RFQ3AA8() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(Object obj) {
            return Boolean.valueOf(obj instanceof fu.MY3jR);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function1 {
        public static final XbU7b INSTANCE = new XbU7b();

        public XbU7b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(Object obj) {
            return Boolean.valueOf(obj instanceof fu.MY3jR);
        }
    }

    public static final String aXYSYCVY(fu.MY3jR mY3jR, String str, String str2) {
        String strELbhX59K = mY3jR.eLbhX59K(str, str2);
        if (StringsKt.isBlank(strELbhX59K)) {
            return null;
        }
        return strELbhX59K;
    }

    public static final BcXKTU dUI84(fu.MY3jR mY3jR) {
        Object next;
        Sequence sequenceFilter = SequencesKt.filter(eLbhX59K(mY3jR), N1vNRFSd.INSTANCE);
        Intrinsics.checkNotNull(sequenceFilter, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        Iterator it2 = sequenceFilter.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!Intrinsics.areEqual(((fu.MY3jR) next).aXYSYCVY(), "gradient"));
        fu.MY3jR mY3jR2 = (fu.MY3jR) next;
        if (mY3jR2 != null) {
            return oZ7qYn(mY3jR2);
        }
        return null;
    }

    public static final Sequence eLbhX59K(fu.MY3jR mY3jR) {
        return SequencesKt.sequence(new AAnYcst(mY3jR, null));
    }

    public static final fu.MY3jR eszJ2B0a(fu.MY3jR mY3jR, String str, String str2) {
        Object next;
        String strZDWsfFRp = mY3jR.zDWsfFRp(str);
        Sequence sequenceFilter = SequencesKt.filter(eLbhX59K(mY3jR), MY3jR.INSTANCE);
        Intrinsics.checkNotNull(sequenceFilter, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        Iterator it2 = sequenceFilter.iterator();
        while (it2.hasNext()) {
            next = it2.next();
            fu.MY3jR mY3jR2 = (fu.MY3jR) next;
            if (Intrinsics.areEqual(mY3jR2.ivfTYNl(), "http://schemas.android.com/aapt") && Intrinsics.areEqual(mY3jR2.osx7Pl0E(), "attr")) {
                if (Intrinsics.areEqual(mY3jR2.eszJ2B0a("name"), strZDWsfFRp + SFMiYa.COLON + str2)) {
                    return (fu.MY3jR) next;
                }
            }
        }
        next = null;
        return (fu.MY3jR) next;
    }

    public static final Pair ivfTYNl(fu.MY3jR mY3jR, float f10) {
        String strAXYSYCVY = aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "offset");
        if (strAXYSYCVY != null) {
            f10 = Float.parseFloat(strAXYSYCVY);
        }
        String strAXYSYCVY2 = aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "color");
        if (strAXYSYCVY2 == null) {
            return null;
        }
        return TuplesKt.to(Float.valueOf(f10), ANa7XE.rjljd6i(IvVqPzQ.aXYSYCVY(org.jetbrains.compose.resources.vector.AAnYcst.eszJ2B0a(strAXYSYCVY2))));
    }

    public static final void mTWLV(fu.MY3jR mY3jR, androidx.compose.ui.graphics.vector.LNd998w.MY3jR mY3jR2, org.jetbrains.compose.resources.vector.MY3jR mY3jR3) {
        Sequence sequenceFilter = SequencesKt.filter(eLbhX59K(mY3jR), XbU7b.INSTANCE);
        Intrinsics.checkNotNull(sequenceFilter, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        Iterator it2 = sequenceFilter.iterator();
        while (it2.hasNext()) {
            yxejkub((fu.MY3jR) it2.next(), mY3jR2, mY3jR3);
        }
    }

    public static final BcXKTU oZ7qYn(fu.MY3jR mY3jR) {
        String strAXYSYCVY = aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "type");
        if (strAXYSYCVY == null) {
            return null;
        }
        int iHashCode = strAXYSYCVY.hashCode();
        if (iHashCode == -1102672091) {
            if (strAXYSYCVY.equals("linear")) {
                return zPJpxWz(mY3jR);
            }
            return null;
        }
        if (iHashCode == -938579425) {
            if (strAXYSYCVY.equals("radial")) {
                return q1ORKN(mY3jR);
            }
            return null;
        }
        if (iHashCode == 109850348 && strAXYSYCVY.equals("sweep")) {
            return uYRSwDm(mY3jR);
        }
        return null;
    }

    public static final Pair[] osx7Pl0E(fu.MY3jR mY3jR) {
        Sequence sequenceFilter = SequencesKt.filter(eLbhX59K(mY3jR), C2154RFQ3AA8.INSTANCE);
        Intrinsics.checkNotNull(sequenceFilter, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        List list = SequencesKt.toList(SequencesKt.filter(sequenceFilter, LNd998w.INSTANCE));
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Pair pairIvfTYNl = ivfTYNl((fu.MY3jR) obj, i10 / RangesKt.coerceAtLeast(CollectionsKt.getLastIndex(list), 1));
            if (pairIvfTYNl != null) {
                arrayList.add(pairIvfTYNl);
            }
            i10 = i11;
        }
        if (arrayList.isEmpty()) {
            String strAXYSYCVY = aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "startColor");
            Integer numValueOf = strAXYSYCVY != null ? Integer.valueOf(org.jetbrains.compose.resources.vector.AAnYcst.eszJ2B0a(strAXYSYCVY)) : null;
            String strAXYSYCVY2 = aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "centerColor");
            Integer numValueOf2 = strAXYSYCVY2 != null ? Integer.valueOf(org.jetbrains.compose.resources.vector.AAnYcst.eszJ2B0a(strAXYSYCVY2)) : null;
            String strAXYSYCVY3 = aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "endColor");
            Integer numValueOf3 = strAXYSYCVY3 != null ? Integer.valueOf(org.jetbrains.compose.resources.vector.AAnYcst.eszJ2B0a(strAXYSYCVY3)) : null;
            if (numValueOf != null) {
                arrayList.add(TuplesKt.to(Float.valueOf(0.0f), ANa7XE.rjljd6i(IvVqPzQ.aXYSYCVY(numValueOf.intValue()))));
            }
            if (numValueOf2 != null) {
                arrayList.add(TuplesKt.to(Float.valueOf(0.5f), ANa7XE.rjljd6i(IvVqPzQ.aXYSYCVY(numValueOf2.intValue()))));
            }
            if (numValueOf3 != null) {
                arrayList.add(TuplesKt.to(Float.valueOf(1.0f), ANa7XE.rjljd6i(IvVqPzQ.aXYSYCVY(numValueOf3.intValue()))));
            }
        }
        return (Pair[]) arrayList.toArray(new Pair[0]);
    }

    public static final BcXKTU q1ORKN(fu.MY3jR mY3jR) {
        BcXKTU.MY3jR mY3jR2 = BcXKTU.Companion;
        Pair[] pairArrOsx7Pl0E = osx7Pl0E(mY3jR);
        Pair[] pairArr = (Pair[]) Arrays.copyOf(pairArrOsx7Pl0E, pairArrOsx7Pl0E.length);
        String strAXYSYCVY = aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "centerX");
        float f10 = strAXYSYCVY != null ? Float.parseFloat(strAXYSYCVY) : 0.0f;
        String strAXYSYCVY2 = aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "centerY");
        long jEszJ2B0a = GU39Hcg.eszJ2B0a(f10, strAXYSYCVY2 != null ? Float.parseFloat(strAXYSYCVY2) : 0.0f);
        String strAXYSYCVY3 = aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "gradientRadius");
        float f11 = strAXYSYCVY3 != null ? Float.parseFloat(strAXYSYCVY3) : 0.0f;
        String strAXYSYCVY4 = aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "tileMode");
        return mY3jR2.rjljd6i(pairArr, jEszJ2B0a, f11, strAXYSYCVY4 != null ? org.jetbrains.compose.resources.vector.AAnYcst.osx7Pl0E(strAXYSYCVY4) : RVhqXS.eszJ2B0a.eszJ2B0a());
    }

    public static final void qLLw0g(fu.MY3jR mY3jR, androidx.compose.ui.graphics.vector.LNd998w.MY3jR mY3jR2) {
        BcXKTU bcXKTUDUI84;
        BcXKTU bcXKTUDUI85;
        BB13E1gA bB13E1gAUTIfLNK0;
        List listEszJ2B0a = U080F.eszJ2B0a(aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "pathData"));
        String strAXYSYCVY = aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "fillType");
        int iELbhX59K = strAXYSYCVY != null ? org.jetbrains.compose.resources.vector.AAnYcst.eLbhX59K(strAXYSYCVY) : QKCGraM.eszJ2B0a.aXYSYCVY();
        String strAXYSYCVY2 = aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "name");
        if (strAXYSYCVY2 == null) {
            strAXYSYCVY2 = "";
        }
        String str = strAXYSYCVY2;
        String strAXYSYCVY3 = aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "fillColor");
        if (strAXYSYCVY3 == null || (bcXKTUDUI84 = uTIfLNK0(strAXYSYCVY3)) == null) {
            fu.MY3jR mY3jREszJ2B0a = eszJ2B0a(mY3jR, "http://schemas.android.com/apk/res/android", "fillColor");
            bcXKTUDUI84 = mY3jREszJ2B0a != null ? dUI84(mY3jREszJ2B0a) : null;
        }
        String strAXYSYCVY4 = aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "fillAlpha");
        float f10 = strAXYSYCVY4 != null ? Float.parseFloat(strAXYSYCVY4) : 1.0f;
        String strAXYSYCVY5 = aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "strokeColor");
        if (strAXYSYCVY5 == null || (bB13E1gAUTIfLNK0 = uTIfLNK0(strAXYSYCVY5)) == null) {
            fu.MY3jR mY3jREszJ2B0a2 = eszJ2B0a(mY3jR, "http://schemas.android.com/apk/res/android", "strokeColor");
            bcXKTUDUI85 = mY3jREszJ2B0a2 != null ? dUI84(mY3jREszJ2B0a2) : null;
        } else {
            bcXKTUDUI85 = bB13E1gAUTIfLNK0;
        }
        String strAXYSYCVY6 = aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "strokeAlpha");
        float f11 = strAXYSYCVY6 != null ? Float.parseFloat(strAXYSYCVY6) : 1.0f;
        String strAXYSYCVY7 = aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "strokeWidth");
        float f12 = strAXYSYCVY7 != null ? Float.parseFloat(strAXYSYCVY7) : 1.0f;
        String strAXYSYCVY8 = aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "strokeLineCap");
        int iZDWsfFRp = strAXYSYCVY8 != null ? org.jetbrains.compose.resources.vector.AAnYcst.zDWsfFRp(strAXYSYCVY8) : DVb0tc.eszJ2B0a.eszJ2B0a();
        String strAXYSYCVY9 = aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "strokeLineJoin");
        int iIvfTYNl = strAXYSYCVY9 != null ? org.jetbrains.compose.resources.vector.AAnYcst.ivfTYNl(strAXYSYCVY9) : ZCSXESq.eszJ2B0a.aXYSYCVY();
        String strAXYSYCVY10 = aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "strokeMiterLimit");
        float f13 = strAXYSYCVY10 != null ? Float.parseFloat(strAXYSYCVY10) : 1.0f;
        String strAXYSYCVY11 = aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "trimPathStart");
        float f14 = strAXYSYCVY11 != null ? Float.parseFloat(strAXYSYCVY11) : 0.0f;
        String strAXYSYCVY12 = aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "trimPathEnd");
        float f15 = strAXYSYCVY12 != null ? Float.parseFloat(strAXYSYCVY12) : 1.0f;
        String strAXYSYCVY13 = aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "trimPathOffset");
        mY3jR2.eLbhX59K(listEszJ2B0a, iELbhX59K, str, bcXKTUDUI84, f10, bcXKTUDUI85, f11, f12, iZDWsfFRp, iIvfTYNl, f13, f14, f15, strAXYSYCVY13 != null ? Float.parseFloat(strAXYSYCVY13) : 0.0f);
    }

    public static final androidx.compose.ui.graphics.vector.LNd998w rJCQt16(fu.MY3jR mY3jR, fxz8mb.LNd998w density) {
        Intrinsics.checkNotNullParameter(mY3jR, "<this>");
        Intrinsics.checkNotNullParameter(density, "density");
        org.jetbrains.compose.resources.vector.MY3jR mY3jR2 = new org.jetbrains.compose.resources.vector.MY3jR();
        float fAXYSYCVY = org.jetbrains.compose.resources.vector.AAnYcst.aXYSYCVY(aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", SFMiYa.WIDTH), density);
        float fAXYSYCVY2 = org.jetbrains.compose.resources.vector.AAnYcst.aXYSYCVY(aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "height"), density);
        String strAXYSYCVY = aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "viewportWidth");
        float f10 = strAXYSYCVY != null ? Float.parseFloat(strAXYSYCVY) : 0.0f;
        String strAXYSYCVY2 = aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "viewportHeight");
        androidx.compose.ui.graphics.vector.LNd998w.MY3jR mY3jR3 = new androidx.compose.ui.graphics.vector.LNd998w.MY3jR(null, fAXYSYCVY, fAXYSYCVY2, f10, strAXYSYCVY2 != null ? Float.parseFloat(strAXYSYCVY2) : 0.0f, 0L, 0, false, Constants.EASY_PAY_GENERIC_CALLBACK, null);
        mTWLV(mY3jR, mY3jR3, mY3jR2);
        return mY3jR3.osx7Pl0E();
    }

    public static final void rjljd6i(fu.MY3jR mY3jR, androidx.compose.ui.graphics.vector.LNd998w.MY3jR mY3jR2, org.jetbrains.compose.resources.vector.MY3jR mY3jR3) {
        org.jetbrains.compose.resources.vector.MY3jR.EnumC2153MY3jR enumC2153MY3jR;
        String strAXYSYCVY = aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "name");
        if (strAXYSYCVY == null) {
            strAXYSYCVY = "";
        }
        String str = strAXYSYCVY;
        String strAXYSYCVY2 = aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "rotation");
        float f10 = strAXYSYCVY2 != null ? Float.parseFloat(strAXYSYCVY2) : 0.0f;
        String strAXYSYCVY3 = aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "pivotX");
        float f11 = strAXYSYCVY3 != null ? Float.parseFloat(strAXYSYCVY3) : 0.0f;
        String strAXYSYCVY4 = aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "pivotY");
        float f12 = strAXYSYCVY4 != null ? Float.parseFloat(strAXYSYCVY4) : 0.0f;
        String strAXYSYCVY5 = aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "scaleX");
        float f13 = strAXYSYCVY5 != null ? Float.parseFloat(strAXYSYCVY5) : 1.0f;
        String strAXYSYCVY6 = aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "scaleY");
        float f14 = strAXYSYCVY6 != null ? Float.parseFloat(strAXYSYCVY6) : 1.0f;
        String strAXYSYCVY7 = aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "translateX");
        float f15 = strAXYSYCVY7 != null ? Float.parseFloat(strAXYSYCVY7) : 0.0f;
        String strAXYSYCVY8 = aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "translateY");
        mY3jR2.eszJ2B0a(str, f10, f11, f12, f13, f14, f15, strAXYSYCVY8 != null ? Float.parseFloat(strAXYSYCVY8) : 0.0f, U080F.ivfTYNl());
        mY3jR3.eszJ2B0a().add(org.jetbrains.compose.resources.vector.MY3jR.EnumC2153MY3jR.Real);
        mTWLV(mY3jR, mY3jR2, mY3jR3);
        do {
            enumC2153MY3jR = (org.jetbrains.compose.resources.vector.MY3jR.EnumC2153MY3jR) CollectionsKt.removeLastOrNull(mY3jR3.eszJ2B0a());
            mY3jR2.dUI84();
        } while (enumC2153MY3jR == org.jetbrains.compose.resources.vector.MY3jR.EnumC2153MY3jR.Virtual);
    }

    public static final BB13E1gA uTIfLNK0(String str) {
        return new BB13E1gA(IvVqPzQ.aXYSYCVY(org.jetbrains.compose.resources.vector.AAnYcst.eszJ2B0a(str)), null);
    }

    public static final BcXKTU uYRSwDm(fu.MY3jR mY3jR) {
        BcXKTU.MY3jR mY3jR2 = BcXKTU.Companion;
        Pair[] pairArrOsx7Pl0E = osx7Pl0E(mY3jR);
        Pair[] pairArr = (Pair[]) Arrays.copyOf(pairArrOsx7Pl0E, pairArrOsx7Pl0E.length);
        String strAXYSYCVY = aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "centerX");
        float f10 = strAXYSYCVY != null ? Float.parseFloat(strAXYSYCVY) : 0.0f;
        String strAXYSYCVY2 = aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "centerY");
        return mY3jR2.uTIfLNK0(pairArr, GU39Hcg.eszJ2B0a(f10, strAXYSYCVY2 != null ? Float.parseFloat(strAXYSYCVY2) : 0.0f));
    }

    public static final void yxejkub(fu.MY3jR mY3jR, androidx.compose.ui.graphics.vector.LNd998w.MY3jR mY3jR2, org.jetbrains.compose.resources.vector.MY3jR mY3jR3) {
        String strAXYSYCVY = mY3jR.aXYSYCVY();
        int iHashCode = strAXYSYCVY.hashCode();
        if (iHashCode == -1649314686) {
            if (strAXYSYCVY.equals("clip-path")) {
                zDWsfFRp(mY3jR, mY3jR2, mY3jR3);
            }
        } else if (iHashCode == 3433509) {
            if (strAXYSYCVY.equals("path")) {
                qLLw0g(mY3jR, mY3jR2);
            }
        } else if (iHashCode == 98629247 && strAXYSYCVY.equals("group")) {
            rjljd6i(mY3jR, mY3jR2, mY3jR3);
        }
    }

    public static final void zDWsfFRp(fu.MY3jR mY3jR, androidx.compose.ui.graphics.vector.LNd998w.MY3jR mY3jR2, org.jetbrains.compose.resources.vector.MY3jR mY3jR3) {
        String strAXYSYCVY = aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "name");
        if (strAXYSYCVY == null) {
            strAXYSYCVY = "";
        }
        androidx.compose.ui.graphics.vector.LNd998w.MY3jR.aXYSYCVY(mY3jR2, strAXYSYCVY, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, U080F.eszJ2B0a(aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "pathData")), 254, null);
        mY3jR3.eszJ2B0a().add(org.jetbrains.compose.resources.vector.MY3jR.EnumC2153MY3jR.Virtual);
    }

    public static final BcXKTU zPJpxWz(fu.MY3jR mY3jR) {
        BcXKTU.MY3jR mY3jR2 = BcXKTU.Companion;
        Pair[] pairArrOsx7Pl0E = osx7Pl0E(mY3jR);
        Pair[] pairArr = (Pair[]) Arrays.copyOf(pairArrOsx7Pl0E, pairArrOsx7Pl0E.length);
        String strAXYSYCVY = aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "startX");
        float f10 = strAXYSYCVY != null ? Float.parseFloat(strAXYSYCVY) : 0.0f;
        String strAXYSYCVY2 = aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "startY");
        long jEszJ2B0a = GU39Hcg.eszJ2B0a(f10, strAXYSYCVY2 != null ? Float.parseFloat(strAXYSYCVY2) : 0.0f);
        String strAXYSYCVY3 = aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "endX");
        float f11 = strAXYSYCVY3 != null ? Float.parseFloat(strAXYSYCVY3) : 0.0f;
        String strAXYSYCVY4 = aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "endY");
        long jEszJ2B0a2 = GU39Hcg.eszJ2B0a(f11, strAXYSYCVY4 != null ? Float.parseFloat(strAXYSYCVY4) : 0.0f);
        String strAXYSYCVY5 = aXYSYCVY(mY3jR, "http://schemas.android.com/apk/res/android", "tileMode");
        return mY3jR2.osx7Pl0E(pairArr, jEszJ2B0a, jEszJ2B0a2, strAXYSYCVY5 != null ? org.jetbrains.compose.resources.vector.AAnYcst.osx7Pl0E(strAXYSYCVY5) : RVhqXS.eszJ2B0a.eszJ2B0a());
    }
}
