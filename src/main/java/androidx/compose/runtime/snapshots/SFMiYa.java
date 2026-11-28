package androidx.compose.runtime.snapshots;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class SFMiYa implements Iterable, KMappedMarker {
    public final int gmzPK;
    public final long njNibPNp;
    public final long vo5p9AUA;
    public final int[] zYD7SXW6;
    public static final MY3jR xINpNt2d = new MY3jR(null);
    public static final SFMiYa fdmP9GD = new SFMiYa(0, 0, 0, null);

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class AAnYcst extends RestrictedSuspendLambda implements Function2 {
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = SFMiYa.this.new AAnYcst(continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        /* JADX WARN: Code duplicated, block: B:36:0x00c7  */
        /* JADX WARN: Code duplicated, block: B:38:0x00d4  */
        /* JADX WARN: Code duplicated, block: B:41:0x00f0  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0079 -> B:19:0x007d). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x009b -> B:30:0x00b7). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00b4 -> B:30:0x00b7). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00d2 -> B:43:0x00f2). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00f0 -> B:42:0x00f1). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                Method dump skipped, instruction units count: 247
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.SFMiYa.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SequenceScope<? super Integer> sequenceScope, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SFMiYa eszJ2B0a() {
            return SFMiYa.fdmP9GD;
        }

        public MY3jR() {
        }
    }

    public SFMiYa(long j10, long j11, int i10, int[] iArr) {
        this.njNibPNp = j10;
        this.vo5p9AUA = j11;
        this.gmzPK = i10;
        this.zYD7SXW6 = iArr;
    }

    public final int c1pvtY(int i10) {
        int[] iArr = this.zYD7SXW6;
        if (iArr != null) {
            return iArr[0];
        }
        long j10 = this.vo5p9AUA;
        if (j10 != 0) {
            return this.gmzPK + Long.numberOfTrailingZeros(j10);
        }
        long j11 = this.njNibPNp;
        return j11 != 0 ? this.gmzPK + 64 + Long.numberOfTrailingZeros(j11) : i10;
    }

    public final SFMiYa eImdmIyv(SFMiYa sFMiYa) {
        SFMiYa sFMiYaNyeBEo;
        SFMiYa sFMiYa2 = fdmP9GD;
        if (sFMiYa == sFMiYa2) {
            return this;
        }
        if (this == sFMiYa2) {
            return sFMiYa;
        }
        int i10 = sFMiYa.gmzPK;
        int i11 = this.gmzPK;
        if (i10 == i11) {
            int[] iArr = sFMiYa.zYD7SXW6;
            int[] iArr2 = this.zYD7SXW6;
            if (iArr == iArr2) {
                return new SFMiYa(this.njNibPNp | sFMiYa.njNibPNp, this.vo5p9AUA | sFMiYa.vo5p9AUA, i11, iArr2);
            }
        }
        int i12 = 0;
        if (this.zYD7SXW6 == null) {
            int[] iArr3 = this.zYD7SXW6;
            if (iArr3 != null) {
                for (int i13 : iArr3) {
                    sFMiYa = sFMiYa.nyeBEo(i13);
                }
            }
            if (this.vo5p9AUA != 0) {
                for (int i14 = 0; i14 < 64; i14++) {
                    if ((this.vo5p9AUA & (1 << i14)) != 0) {
                        sFMiYa = sFMiYa.nyeBEo(this.gmzPK + i14);
                    }
                }
            }
            if (this.njNibPNp != 0) {
                while (i12 < 64) {
                    if ((this.njNibPNp & (1 << i12)) != 0) {
                        sFMiYa = sFMiYa.nyeBEo(i12 + 64 + this.gmzPK);
                    }
                    i12++;
                }
            }
            return sFMiYa;
        }
        int[] iArr4 = sFMiYa.zYD7SXW6;
        if (iArr4 != null) {
            sFMiYaNyeBEo = this;
            for (int i15 : iArr4) {
                sFMiYaNyeBEo = sFMiYaNyeBEo.nyeBEo(i15);
            }
        } else {
            sFMiYaNyeBEo = this;
        }
        if (sFMiYa.vo5p9AUA != 0) {
            for (int i16 = 0; i16 < 64; i16++) {
                if ((sFMiYa.vo5p9AUA & (1 << i16)) != 0) {
                    sFMiYaNyeBEo = sFMiYaNyeBEo.nyeBEo(sFMiYa.gmzPK + i16);
                }
            }
        }
        if (sFMiYa.njNibPNp != 0) {
            while (i12 < 64) {
                if ((sFMiYa.njNibPNp & (1 << i12)) != 0) {
                    sFMiYaNyeBEo = sFMiYaNyeBEo.nyeBEo(i12 + 64 + sFMiYa.gmzPK);
                }
                i12++;
            }
        }
        return sFMiYaNyeBEo;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return SequencesKt.sequence(new AAnYcst(null)).iterator();
    }

    public final SFMiYa mTWLV(int i10) {
        int[] iArr;
        int iEszJ2B0a;
        int i11 = this.gmzPK;
        int i12 = i10 - i11;
        if (i12 >= 0 && i12 < 64) {
            long j10 = 1 << i12;
            long j11 = this.vo5p9AUA;
            if ((j11 & j10) != 0) {
                return new SFMiYa(this.njNibPNp, (~j10) & j11, i11, this.zYD7SXW6);
            }
        } else if (i12 >= 64 && i12 < 128) {
            long j12 = 1 << (i12 - 64);
            long j13 = this.njNibPNp;
            if ((j13 & j12) != 0) {
                return new SFMiYa((~j12) & j13, this.vo5p9AUA, i11, this.zYD7SXW6);
            }
        } else if (i12 < 0 && (iArr = this.zYD7SXW6) != null && (iEszJ2B0a = U080F.eszJ2B0a(iArr, i10)) >= 0) {
            int length = iArr.length;
            int i13 = length - 1;
            if (i13 == 0) {
                return new SFMiYa(this.njNibPNp, this.vo5p9AUA, this.gmzPK, null);
            }
            int[] iArr2 = new int[i13];
            if (iEszJ2B0a > 0) {
                ArraysKt.copyInto(iArr, iArr2, 0, 0, iEszJ2B0a);
            }
            if (iEszJ2B0a < i13) {
                ArraysKt.copyInto(iArr, iArr2, iEszJ2B0a, iEszJ2B0a + 1, length);
            }
            return new SFMiYa(this.njNibPNp, this.vo5p9AUA, this.gmzPK, iArr2);
        }
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0084 A[PHI: r9
  0x0084: PHI (r9v5 java.util.ArrayList) = (r9v2 java.util.ArrayList), (r9v7 java.util.ArrayList) binds: [B:24:0x0063, B:26:0x006c] A[DONT_GENERATE, DONT_INLINE]] */
    public final SFMiYa nyeBEo(int i10) {
        int i11;
        int[] intArray;
        long j10;
        int i12 = this.gmzPK;
        int i13 = i10 - i12;
        long j11 = 1;
        long j12 = 0;
        if (i13 >= 0 && i13 < 64) {
            long j13 = 1 << i13;
            long j14 = this.vo5p9AUA;
            if ((j14 & j13) == 0) {
                return new SFMiYa(this.njNibPNp, j14 | j13, i12, this.zYD7SXW6);
            }
        } else if (i13 >= 64 && i13 < 128) {
            long j15 = 1 << (i13 - 64);
            long j16 = this.njNibPNp;
            if ((j16 & j15) == 0) {
                return new SFMiYa(j16 | j15, this.vo5p9AUA, i12, this.zYD7SXW6);
            }
        } else if (i13 < 128) {
            int[] iArr = this.zYD7SXW6;
            if (iArr == null) {
                return new SFMiYa(this.njNibPNp, this.vo5p9AUA, i12, new int[]{i10});
            }
            int iEszJ2B0a = U080F.eszJ2B0a(iArr, i10);
            if (iEszJ2B0a < 0) {
                int i14 = -(iEszJ2B0a + 1);
                int length = iArr.length;
                int[] iArr2 = new int[length + 1];
                ArraysKt.copyInto(iArr, iArr2, 0, 0, i14);
                ArraysKt.copyInto(iArr, iArr2, i14 + 1, i14, length);
                iArr2[i14] = i10;
                return new SFMiYa(this.njNibPNp, this.vo5p9AUA, this.gmzPK, iArr2);
            }
        } else if (!sMxPLer(i10)) {
            long j17 = this.njNibPNp;
            long j18 = this.vo5p9AUA;
            int i15 = this.gmzPK;
            int i16 = ((i10 + 1) / 64) * 64;
            ArrayList arrayList = null;
            long j19 = j18;
            long j20 = j17;
            while (true) {
                if (i15 >= i16) {
                    i11 = i15;
                    break;
                }
                if (j19 != j12) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        int[] iArr3 = this.zYD7SXW6;
                        if (iArr3 != null) {
                            int length2 = iArr3.length;
                            int i17 = 0;
                            while (i17 < length2) {
                                arrayList.add(Integer.valueOf(iArr3[i17]));
                                i17++;
                                j12 = j12;
                            }
                        }
                    }
                    j10 = j12;
                    for (int i18 = 0; i18 < 64; i18++) {
                        if (((j11 << i18) & j19) != j10) {
                            arrayList.add(Integer.valueOf(i18 + i15));
                        }
                    }
                } else {
                    j11 = j11;
                    j10 = j12;
                }
                if (j20 == j10) {
                    i11 = i16;
                    j19 = j10;
                    break;
                }
                i15 += 64;
                j19 = j20;
                j11 = j11;
                j12 = j10;
                j20 = j12;
            }
            if (arrayList == null || (intArray = CollectionsKt.toIntArray(arrayList)) == null) {
                intArray = this.zYD7SXW6;
            }
            return new SFMiYa(j20, j19, i11, intArray).nyeBEo(i10);
        }
        return this;
    }

    public final boolean sMxPLer(int i10) {
        int[] iArr;
        int i11 = i10 - this.gmzPK;
        if (i11 >= 0 && i11 < 64) {
            return ((1 << i11) & this.vo5p9AUA) != 0;
        }
        if (i11 < 64 || i11 >= 128) {
            return i11 <= 0 && (iArr = this.zYD7SXW6) != null && U080F.eszJ2B0a(iArr, i10) >= 0;
        }
        return ((1 << (i11 - 64)) & this.njNibPNp) != 0;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append(" [");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(this, 10));
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            arrayList.add(String.valueOf(((Number) it2.next()).intValue()));
        }
        sb2.append(androidx.compose.runtime.snapshots.AAnYcst.zDWsfFRp(arrayList, null, null, null, 0, null, null, 63, null));
        sb2.append(']');
        return sb2.toString();
    }

    public final SFMiYa yxejkub(SFMiYa sFMiYa) {
        SFMiYa sFMiYaMTWLV;
        SFMiYa sFMiYa2 = fdmP9GD;
        if (sFMiYa == sFMiYa2) {
            return this;
        }
        if (this == sFMiYa2) {
            return sFMiYa2;
        }
        int i10 = sFMiYa.gmzPK;
        int i11 = this.gmzPK;
        if (i10 == i11) {
            int[] iArr = sFMiYa.zYD7SXW6;
            int[] iArr2 = this.zYD7SXW6;
            if (iArr == iArr2) {
                return new SFMiYa(this.njNibPNp & (~sFMiYa.njNibPNp), this.vo5p9AUA & (~sFMiYa.vo5p9AUA), i11, iArr2);
            }
        }
        int[] iArr3 = sFMiYa.zYD7SXW6;
        if (iArr3 != null) {
            sFMiYaMTWLV = this;
            for (int i12 : iArr3) {
                sFMiYaMTWLV = sFMiYaMTWLV.mTWLV(i12);
            }
        } else {
            sFMiYaMTWLV = this;
        }
        if (sFMiYa.vo5p9AUA != 0) {
            for (int i13 = 0; i13 < 64; i13++) {
                if ((sFMiYa.vo5p9AUA & (1 << i13)) != 0) {
                    sFMiYaMTWLV = sFMiYaMTWLV.mTWLV(sFMiYa.gmzPK + i13);
                }
            }
        }
        if (sFMiYa.njNibPNp != 0) {
            for (int i14 = 0; i14 < 64; i14++) {
                if ((sFMiYa.njNibPNp & (1 << i14)) != 0) {
                    sFMiYaMTWLV = sFMiYaMTWLV.mTWLV(i14 + 64 + sFMiYa.gmzPK);
                }
            }
        }
        return sFMiYaMTWLV;
    }
}
