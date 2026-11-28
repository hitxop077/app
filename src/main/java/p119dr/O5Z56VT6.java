package p119dr;

import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.ExceptionsKt;
import kotlin.TuplesKt;
import kotlin.UShort;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import p090cr.Bv3FS;
import p090cr.JQAVH;
import p090cr.UjGBKKw;
import p090cr.W7Cnq5;
import p090cr.ZKBAd;
import p090cr.ZQB7k;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class O5Z56VT6 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(((SFMiYa) obj).aXYSYCVY(), ((SFMiYa) obj2).aXYSYCVY());
        }
    }

    public static final long dUI84(long j10) {
        return (j10 / ((long) ModuleDescriptor.MODULE_VERSION)) - 11644473600000L;
    }

    public static final Map ivfTYNl(List list) {
        UjGBKKw ujGBKKwIvfTYNl = UjGBKKw.MY3jR.ivfTYNl(UjGBKKw.vo5p9AUA, "/", false, 1, null);
        Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to(ujGBKKwIvfTYNl, new SFMiYa(ujGBKKwIvfTYNl, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, null, null, null, 65532, null)));
        for (SFMiYa sFMiYa : CollectionsKt.sortedWith(list, new MY3jR())) {
            if (((SFMiYa) mapMutableMapOf.put(sFMiYa.aXYSYCVY(), sFMiYa)) == null) {
                while (true) {
                    UjGBKKw ujGBKKwQ1ORKN = sFMiYa.aXYSYCVY().q1ORKN();
                    if (ujGBKKwQ1ORKN == null) {
                        break;
                    }
                    SFMiYa sFMiYa2 = (SFMiYa) mapMutableMapOf.get(ujGBKKwQ1ORKN);
                    if (sFMiYa2 != null) {
                        sFMiYa2.eLbhX59K().add(sFMiYa.aXYSYCVY());
                        break;
                    }
                    SFMiYa sFMiYa3 = new SFMiYa(ujGBKKwQ1ORKN, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, null, null, null, 65532, null);
                    mapMutableMapOf.put(ujGBKKwQ1ORKN, sFMiYa3);
                    sFMiYa3.eLbhX59K().add(sFMiYa.aXYSYCVY());
                    sFMiYa = sFMiYa3;
                }
            }
        }
        return mapMutableMapOf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final SFMiYa jAM6dcNA(final W7Cnq5 w7Cnq5, SFMiYa sFMiYa) throws IOException {
        int iNuVNgEgU = w7Cnq5.nuVNgEgU();
        if (iNuVNgEgU != 67324752) {
            throw new IOException("bad zip: expected " + oZ7qYn(67324752) + " but was " + oZ7qYn(iNuVNgEgU));
        }
        w7Cnq5.skip(2L);
        short sZgyCN88q = w7Cnq5.zgyCN88q();
        int i10 = sZgyCN88q & UShort.MAX_VALUE;
        if ((sZgyCN88q & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + oZ7qYn(i10));
        }
        w7Cnq5.skip(18L);
        long jZgyCN88q = ((long) w7Cnq5.zgyCN88q()) & 65535;
        int iZgyCN88q = w7Cnq5.zgyCN88q() & UShort.MAX_VALUE;
        w7Cnq5.skip(jZgyCN88q);
        if (sFMiYa == null) {
            w7Cnq5.skip(iZgyCN88q);
            return null;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        mTWLV(w7Cnq5, iZgyCN88q, new Function2() { // from class: dr.U080F
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return O5Z56VT6.rtsRj(w7Cnq5, objectRef, objectRef2, objectRef3, ((Integer) obj).intValue(), ((Long) obj2).longValue());
            }
        });
        return sFMiYa.eszJ2B0a((Integer) objectRef.element, (Integer) objectRef2.element, (Integer) objectRef3.element);
    }

    public static final void mTWLV(W7Cnq5 w7Cnq5, int i10, Function2 function2) throws IOException {
        long j10 = i10;
        while (j10 != 0) {
            if (j10 < 4) {
                throw new IOException("bad zip: truncated header in extra field");
            }
            int iZgyCN88q = w7Cnq5.zgyCN88q() & UShort.MAX_VALUE;
            long jZgyCN88q = ((long) w7Cnq5.zgyCN88q()) & 65535;
            long j11 = j10 - ((long) 4);
            if (j11 < jZgyCN88q) {
                throw new IOException("bad zip: truncated value in extra field");
            }
            w7Cnq5.ceTXybVl(jZgyCN88q);
            long size = w7Cnq5.zDWsfFRp().size();
            function2.invoke(Integer.valueOf(iZgyCN88q), Long.valueOf(jZgyCN88q));
            long size2 = (w7Cnq5.zDWsfFRp().size() + jZgyCN88q) - size;
            if (size2 < 0) {
                throw new IOException("unsupported zip: too many bytes processed for " + iZgyCN88q);
            }
            if (size2 > 0) {
                w7Cnq5.zDWsfFRp().skip(size2);
            }
            j10 = j11 - jZgyCN88q;
        }
    }

    public static final void n84TFkA9(W7Cnq5 w7Cnq5) throws IOException {
        Intrinsics.checkNotNullParameter(w7Cnq5, "<this>");
        jAM6dcNA(w7Cnq5, null);
    }

    public static final String oZ7qYn(int i10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("0x");
        String string = Integer.toString(i10, CharsKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb2.append(string);
        return sb2.toString();
    }

    public static final Long osx7Pl0E(int i10, int i11) {
        if (i11 == -1) {
            return null;
        }
        return Long.valueOf(JmXmcSi.eszJ2B0a(((i10 >> 9) & 127) + 1980, (i10 >> 5) & 15, i10 & 31, (i11 >> 11) & 31, (i11 >> 5) & 63, (i11 & 31) << 1));
    }

    public static final GU39Hcg oyaOvpOs(W7Cnq5 w7Cnq5, GU39Hcg gU39Hcg) throws IOException {
        w7Cnq5.skip(12L);
        int iNuVNgEgU = w7Cnq5.nuVNgEgU();
        int iNuVNgEgU2 = w7Cnq5.nuVNgEgU();
        long jAsrpyB = w7Cnq5.asrpyB();
        if (jAsrpyB != w7Cnq5.asrpyB() || iNuVNgEgU != 0 || iNuVNgEgU2 != 0) {
            throw new IOException("unsupported zip: spanned");
        }
        w7Cnq5.skip(8L);
        return new GU39Hcg(jAsrpyB, w7Cnq5.asrpyB(), gU39Hcg.aXYSYCVY());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final SFMiYa q1ORKN(final W7Cnq5 w7Cnq5) throws IOException {
        Intrinsics.checkNotNullParameter(w7Cnq5, "<this>");
        int iNuVNgEgU = w7Cnq5.nuVNgEgU();
        if (iNuVNgEgU != 33639248) {
            throw new IOException("bad zip: expected " + oZ7qYn(33639248) + " but was " + oZ7qYn(iNuVNgEgU));
        }
        w7Cnq5.skip(4L);
        short sZgyCN88q = w7Cnq5.zgyCN88q();
        int i10 = sZgyCN88q & UShort.MAX_VALUE;
        if ((sZgyCN88q & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + oZ7qYn(i10));
        }
        int iZgyCN88q = w7Cnq5.zgyCN88q() & UShort.MAX_VALUE;
        int iZgyCN88q2 = w7Cnq5.zgyCN88q() & UShort.MAX_VALUE;
        int iZgyCN88q3 = w7Cnq5.zgyCN88q() & UShort.MAX_VALUE;
        long jNuVNgEgU = ((long) w7Cnq5.nuVNgEgU()) & 4294967295L;
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = ((long) w7Cnq5.nuVNgEgU()) & 4294967295L;
        final Ref.LongRef longRef2 = new Ref.LongRef();
        longRef2.element = ((long) w7Cnq5.nuVNgEgU()) & 4294967295L;
        int iZgyCN88q4 = w7Cnq5.zgyCN88q() & UShort.MAX_VALUE;
        int iZgyCN88q5 = w7Cnq5.zgyCN88q() & UShort.MAX_VALUE;
        int iZgyCN88q6 = w7Cnq5.zgyCN88q() & UShort.MAX_VALUE;
        w7Cnq5.skip(8L);
        final Ref.LongRef longRef3 = new Ref.LongRef();
        longRef3.element = ((long) w7Cnq5.nuVNgEgU()) & 4294967295L;
        String strSgCXktTD = w7Cnq5.sgCXktTD(iZgyCN88q4);
        if (StringsKt.contains$default((CharSequence) strSgCXktTD, (char) 0, false, 2, (Object) null)) {
            throw new IOException("bad zip: filename contains 0x00");
        }
        long j10 = longRef2.element == 4294967295L ? 8 : 0L;
        if (longRef.element == 4294967295L) {
            j10 += (long) 8;
        }
        if (longRef3.element == 4294967295L) {
            j10 += (long) 8;
        }
        final long j11 = j10;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        mTWLV(w7Cnq5, iZgyCN88q5, new Function2() { // from class: dr.VI3TfJlk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return O5Z56VT6.uTIfLNK0(booleanRef, j11, longRef2, w7Cnq5, longRef, longRef3, objectRef, objectRef2, objectRef3, ((Integer) obj).intValue(), ((Long) obj2).longValue());
            }
        });
        if (j11 <= 0 || booleanRef.element) {
            return new SFMiYa(UjGBKKw.MY3jR.ivfTYNl(UjGBKKw.vo5p9AUA, "/", false, 1, null).yxejkub(strSgCXktTD), StringsKt.endsWith$default(strSgCXktTD, "/", false, 2, (Object) null), w7Cnq5.sgCXktTD(iZgyCN88q6), jNuVNgEgU, longRef.element, longRef2.element, iZgyCN88q, longRef3.element, iZgyCN88q3, iZgyCN88q2, (Long) objectRef.element, (Long) objectRef2.element, (Long) objectRef3.element, null, null, null, 57344, null);
        }
        throw new IOException("bad zip: zip64 extra required but absent");
    }

    public static final boolean qLLw0g(SFMiYa it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return true;
    }

    public static final SFMiYa rJCQt16(W7Cnq5 w7Cnq5, SFMiYa centralDirectoryZipEntry) throws IOException {
        Intrinsics.checkNotNullParameter(w7Cnq5, "<this>");
        Intrinsics.checkNotNullParameter(centralDirectoryZipEntry, "centralDirectoryZipEntry");
        SFMiYa sFMiYaJAM6dcNA = jAM6dcNA(w7Cnq5, centralDirectoryZipEntry);
        Intrinsics.checkNotNull(sFMiYaJAM6dcNA);
        return sFMiYaJAM6dcNA;
    }

    public static final ZQB7k rjljd6i(UjGBKKw zipPath, Bv3FS fileSystem, Function1 predicate) {
        Throwable th2;
        Throwable th3;
        Throwable th4;
        Intrinsics.checkNotNullParameter(zipPath, "zipPath");
        Intrinsics.checkNotNullParameter(fileSystem, "fileSystem");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        JQAVH jqavhJAM6dcNA = fileSystem.jAM6dcNA(zipPath);
        try {
            long size = jqavhJAM6dcNA.size() - ((long) 22);
            if (size < 0) {
                throw new IOException("not a zip: size=" + jqavhJAM6dcNA.size());
            }
            long jMax = Math.max(size - 65536, 0L);
            do {
                W7Cnq5 w7Cnq5ELbhX59K = ZKBAd.eLbhX59K(jqavhJAM6dcNA.uTIfLNK0(size));
                try {
                    if (w7Cnq5ELbhX59K.nuVNgEgU() == 101010256) {
                        GU39Hcg gU39HcgYxejkub = yxejkub(w7Cnq5ELbhX59K);
                        String strSgCXktTD = w7Cnq5ELbhX59K.sgCXktTD(gU39HcgYxejkub.aXYSYCVY());
                        w7Cnq5ELbhX59K.close();
                        long j10 = size - ((long) 20);
                        Throwable th5 = null;
                        if (j10 > 0) {
                            W7Cnq5 w7Cnq5ELbhX59K2 = ZKBAd.eLbhX59K(jqavhJAM6dcNA.uTIfLNK0(j10));
                            try {
                                if (w7Cnq5ELbhX59K2.nuVNgEgU() == 117853008) {
                                    int iNuVNgEgU = w7Cnq5ELbhX59K2.nuVNgEgU();
                                    long jAsrpyB = w7Cnq5ELbhX59K2.asrpyB();
                                    if (w7Cnq5ELbhX59K2.nuVNgEgU() != 1 || iNuVNgEgU != 0) {
                                        throw new IOException("unsupported zip: spanned");
                                    }
                                    W7Cnq5 w7Cnq5ELbhX59K3 = ZKBAd.eLbhX59K(jqavhJAM6dcNA.uTIfLNK0(jAsrpyB));
                                    try {
                                        int iNuVNgEgU2 = w7Cnq5ELbhX59K3.nuVNgEgU();
                                        if (iNuVNgEgU2 != 101075792) {
                                            throw new IOException("bad zip: expected " + oZ7qYn(101075792) + " but was " + oZ7qYn(iNuVNgEgU2));
                                        }
                                        gU39HcgYxejkub = oyaOvpOs(w7Cnq5ELbhX59K3, gU39HcgYxejkub);
                                        Unit unit = Unit.INSTANCE;
                                        if (w7Cnq5ELbhX59K3 != null) {
                                            try {
                                                w7Cnq5ELbhX59K3.close();
                                            } catch (Throwable th6) {
                                                th4 = th6;
                                            }
                                        }
                                        th4 = null;
                                        if (th4 != null) {
                                            throw th4;
                                        }
                                    } catch (Throwable th7) {
                                        if (w7Cnq5ELbhX59K3 != null) {
                                            try {
                                                w7Cnq5ELbhX59K3.close();
                                                Unit unit2 = Unit.INSTANCE;
                                            } catch (Throwable th8) {
                                                try {
                                                    ExceptionsKt.addSuppressed(th7, th8);
                                                } catch (Throwable th9) {
                                                    th2 = th9;
                                                    gU39HcgYxejkub = gU39HcgYxejkub;
                                                    if (w7Cnq5ELbhX59K2 != null) {
                                                        try {
                                                            w7Cnq5ELbhX59K2.close();
                                                            Unit unit3 = Unit.INSTANCE;
                                                        } catch (Throwable th10) {
                                                            ExceptionsKt.addSuppressed(th2, th10);
                                                        }
                                                    }
                                                    th3 = th2;
                                                }
                                            }
                                        }
                                        th4 = th7;
                                        gU39HcgYxejkub = gU39HcgYxejkub;
                                    }
                                }
                                Unit unit4 = Unit.INSTANCE;
                                if (w7Cnq5ELbhX59K2 != null) {
                                    try {
                                        w7Cnq5ELbhX59K2.close();
                                    } catch (Throwable th11) {
                                        th3 = th11;
                                    }
                                }
                                th3 = null;
                            } catch (Throwable th12) {
                                th2 = th12;
                            }
                            if (th3 != null) {
                                throw th3;
                            }
                        }
                        ArrayList arrayList = new ArrayList();
                        W7Cnq5 w7Cnq5ELbhX59K4 = ZKBAd.eLbhX59K(jqavhJAM6dcNA.uTIfLNK0(gU39HcgYxejkub.eszJ2B0a()));
                        try {
                            long jELbhX59K = gU39HcgYxejkub.eLbhX59K();
                            for (long j11 = 0; j11 < jELbhX59K; j11++) {
                                SFMiYa sFMiYaQ1ORKN = q1ORKN(w7Cnq5ELbhX59K4);
                                if (sFMiYaQ1ORKN.rjljd6i() >= gU39HcgYxejkub.eszJ2B0a()) {
                                    throw new IOException("bad zip: local file header offset >= central directory offset");
                                }
                                if (((Boolean) predicate.invoke(sFMiYaQ1ORKN)).booleanValue()) {
                                    arrayList.add(sFMiYaQ1ORKN);
                                }
                            }
                            Unit unit5 = Unit.INSTANCE;
                            if (w7Cnq5ELbhX59K4 != null) {
                                try {
                                    w7Cnq5ELbhX59K4.close();
                                } catch (Throwable th13) {
                                    th5 = th13;
                                }
                            }
                        } catch (Throwable th14) {
                            if (w7Cnq5ELbhX59K4 != null) {
                                try {
                                    w7Cnq5ELbhX59K4.close();
                                    Unit unit6 = Unit.INSTANCE;
                                } catch (Throwable th15) {
                                    ExceptionsKt.addSuppressed(th14, th15);
                                }
                            }
                            th5 = th14;
                        }
                        if (th5 != null) {
                            throw th5;
                        }
                        ZQB7k zQB7k = new ZQB7k(zipPath, fileSystem, ivfTYNl(arrayList), strSgCXktTD);
                        if (jqavhJAM6dcNA != null) {
                            try {
                                jqavhJAM6dcNA.close();
                                Unit unit7 = Unit.INSTANCE;
                            } catch (Throwable unused) {
                            }
                        }
                        return zQB7k;
                    }
                    w7Cnq5ELbhX59K.close();
                    size--;
                } catch (Throwable th16) {
                    w7Cnq5ELbhX59K.close();
                    throw th16;
                }
            } while (size >= jMax);
            throw new IOException("not a zip: end of central directory signature not found");
        } catch (Throwable th17) {
            if (jqavhJAM6dcNA == null) {
                throw th17;
            }
            try {
                jqavhJAM6dcNA.close();
                Unit unit8 = Unit.INSTANCE;
                throw th17;
            } catch (Throwable th18) {
                ExceptionsKt.addSuppressed(th17, th18);
                throw th17;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r10v2, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r13v6, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r9v5, types: [T, java.lang.Integer] */
    public static final Unit rtsRj(W7Cnq5 w7Cnq5, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, Ref.ObjectRef objectRef3, int i10, long j10) throws IOException {
        if (i10 == 21589) {
            if (j10 < 1) {
                throw new IOException("bad zip: extended timestamp extra too short");
            }
            byte b10 = w7Cnq5.readByte();
            boolean z10 = (b10 & 1) == 1;
            boolean z11 = (b10 & 2) == 2;
            boolean z12 = (b10 & 4) == 4;
            long j11 = z10 ? 5L : 1L;
            if (z11) {
                j11 += 4;
            }
            if (z12) {
                j11 += 4;
            }
            if (j10 < j11) {
                throw new IOException("bad zip: extended timestamp extra too short");
            }
            if (z10) {
                objectRef.element = Integer.valueOf(w7Cnq5.nuVNgEgU());
            }
            if (z11) {
                objectRef2.element = Integer.valueOf(w7Cnq5.nuVNgEgU());
            }
            if (z12) {
                objectRef3.element = Integer.valueOf(w7Cnq5.nuVNgEgU());
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit uTIfLNK0(Ref.BooleanRef booleanRef, long j10, Ref.LongRef longRef, final W7Cnq5 w7Cnq5, Ref.LongRef longRef2, Ref.LongRef longRef3, final Ref.ObjectRef objectRef, final Ref.ObjectRef objectRef2, final Ref.ObjectRef objectRef3, int i10, long j11) throws IOException {
        if (i10 != 1) {
            if (i10 == 10) {
                if (j11 < 4) {
                    throw new IOException("bad zip: NTFS extra too short");
                }
                w7Cnq5.skip(4L);
                mTWLV(w7Cnq5, (int) (j11 - 4), new Function2() { // from class: dr.Gyx10a
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return O5Z56VT6.uYRSwDm(objectRef, w7Cnq5, objectRef2, objectRef3, ((Integer) obj).intValue(), ((Long) obj2).longValue());
                    }
                });
            }
        } else {
            if (booleanRef.element) {
                throw new IOException("bad zip: zip64 extra repeated");
            }
            booleanRef.element = true;
            if (j11 < j10) {
                throw new IOException("bad zip: zip64 extra too short");
            }
            long jAsrpyB = longRef.element;
            if (jAsrpyB == 4294967295L) {
                jAsrpyB = w7Cnq5.asrpyB();
            }
            longRef.element = jAsrpyB;
            longRef2.element = longRef2.element == 4294967295L ? w7Cnq5.asrpyB() : 0L;
            longRef3.element = longRef3.element == 4294967295L ? w7Cnq5.asrpyB() : 0L;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [T, java.lang.Long] */
    /* JADX WARN: Type inference failed for: r2v6, types: [T, java.lang.Long] */
    /* JADX WARN: Type inference failed for: r6v4, types: [T, java.lang.Long] */
    public static final Unit uYRSwDm(Ref.ObjectRef objectRef, W7Cnq5 w7Cnq5, Ref.ObjectRef objectRef2, Ref.ObjectRef objectRef3, int i10, long j10) throws IOException {
        if (i10 == 1) {
            if (objectRef.element != 0) {
                throw new IOException("bad zip: NTFS extra attribute tag 0x0001 repeated");
            }
            if (j10 != 24) {
                throw new IOException("bad zip: NTFS extra attribute tag 0x0001 size != 24");
            }
            objectRef.element = Long.valueOf(w7Cnq5.asrpyB());
            objectRef2.element = Long.valueOf(w7Cnq5.asrpyB());
            objectRef3.element = Long.valueOf(w7Cnq5.asrpyB());
        }
        return Unit.INSTANCE;
    }

    public static final GU39Hcg yxejkub(W7Cnq5 w7Cnq5) throws IOException {
        int iZgyCN88q = w7Cnq5.zgyCN88q() & UShort.MAX_VALUE;
        int iZgyCN88q2 = w7Cnq5.zgyCN88q() & UShort.MAX_VALUE;
        long jZgyCN88q = w7Cnq5.zgyCN88q() & UShort.MAX_VALUE;
        if (jZgyCN88q != (w7Cnq5.zgyCN88q() & UShort.MAX_VALUE) || iZgyCN88q != 0 || iZgyCN88q2 != 0) {
            throw new IOException("unsupported zip: spanned");
        }
        w7Cnq5.skip(4L);
        return new GU39Hcg(jZgyCN88q, 4294967295L & ((long) w7Cnq5.nuVNgEgU()), w7Cnq5.zgyCN88q() & UShort.MAX_VALUE);
    }

    public static /* synthetic */ ZQB7k zPJpxWz(UjGBKKw ujGBKKw, Bv3FS bv3FS, Function1 function1, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            function1 = new Function1() { // from class: dr.NUIvmoc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(O5Z56VT6.qLLw0g((SFMiYa) obj2));
                }
            };
        }
        return rjljd6i(ujGBKKw, bv3FS, function1);
    }
}
