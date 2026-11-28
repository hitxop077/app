package com.paytm.sprint.sdk.sdui.actions;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¨\u0006\n"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/MathOperations;", "", "<init>", "()V", "evaluate", "", "op", "", "args", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MathOperations {
    public static final int $stable = 0;
    public static final MathOperations INSTANCE = new MathOperations();

    private MathOperations() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:146:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:148:0x02f7  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final Number evaluate(String op2, List<? extends Number> args) {
        boolean z10;
        double dAbs;
        Object next;
        Object next2;
        long j10;
        Intrinsics.checkNotNullParameter(op2, "op");
        Intrinsics.checkNotNullParameter(args, "args");
        if (args.isEmpty()) {
            return null;
        }
        List<? extends Number> list = args;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z10 = false;
                    break;
                }
                Number number = (Number) it2.next();
                if (!(number.doubleValue() == ((double) number.longValue()))) {
                    z10 = true;
                    break;
                }
            }
        } else {
            z10 = false;
            break;
        }
        String upperCase = op2.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        switch (upperCase.hashCode()) {
            case 64594:
                if (!upperCase.equals("ABS") || args.size() != 1) {
                    return null;
                }
                dAbs = Math.abs(args.get(0).doubleValue());
                if (!z10) {
                    j10 = (long) dAbs;
                    if (dAbs == j10) {
                        return Long.valueOf(j10);
                    }
                }
                return Double.valueOf(dAbs);
            case 64641:
                if (upperCase.equals("ADD")) {
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it3 = list.iterator();
                    while (it3.hasNext()) {
                        arrayList.add(Double.valueOf(((Number) it3.next()).doubleValue()));
                    }
                    Iterator it4 = arrayList.iterator();
                    if (!it4.hasNext()) {
                        throw new UnsupportedOperationException("Empty collection can't be reduced.");
                    }
                    Object next3 = it4.next();
                    while (it4.hasNext()) {
                        next3 = Double.valueOf(((Number) next3).doubleValue() + ((Number) it4.next()).doubleValue());
                    }
                    dAbs = ((Number) next3).doubleValue();
                    if (!z10) {
                        j10 = (long) dAbs;
                        if (dAbs == j10) {
                            return Long.valueOf(j10);
                        }
                    }
                    return Double.valueOf(dAbs);
                }
                return null;
            case 67697:
                if (!upperCase.equals("DIV") || args.size() < 2 || args.get(1).doubleValue() == 0.0d) {
                    return null;
                }
                dAbs = args.get(0).doubleValue() / args.get(1).doubleValue();
                if (!z10) {
                    j10 = (long) dAbs;
                    if (dAbs == j10) {
                        return Long.valueOf(j10);
                    }
                }
                return Double.valueOf(dAbs);
            case 76100:
                if (upperCase.equals("MAX")) {
                    Iterator<T> it5 = list.iterator();
                    if (it5.hasNext()) {
                        next = it5.next();
                        if (it5.hasNext()) {
                            double dDoubleValue = ((Number) next).doubleValue();
                            do {
                                Object next4 = it5.next();
                                double dDoubleValue2 = ((Number) next4).doubleValue();
                                if (Double.compare(dDoubleValue, dDoubleValue2) < 0) {
                                    next = next4;
                                    dDoubleValue = dDoubleValue2;
                                }
                            } while (it5.hasNext());
                        }
                    } else {
                        next = null;
                    }
                    Number number2 = (Number) next;
                    if (number2 == null) {
                        return null;
                    }
                    dAbs = number2.doubleValue();
                    if (!z10) {
                        j10 = (long) dAbs;
                        if (dAbs == j10) {
                            return Long.valueOf(j10);
                        }
                    }
                    return Double.valueOf(dAbs);
                }
                return null;
            case 76338:
                if (upperCase.equals("MIN")) {
                    Iterator<T> it6 = list.iterator();
                    if (it6.hasNext()) {
                        next2 = it6.next();
                        if (it6.hasNext()) {
                            double dDoubleValue3 = ((Number) next2).doubleValue();
                            do {
                                Object next5 = it6.next();
                                double dDoubleValue4 = ((Number) next5).doubleValue();
                                if (Double.compare(dDoubleValue3, dDoubleValue4) > 0) {
                                    next2 = next5;
                                    dDoubleValue3 = dDoubleValue4;
                                }
                            } while (it6.hasNext());
                        }
                    } else {
                        next2 = null;
                    }
                    Number number3 = (Number) next2;
                    if (number3 == null) {
                        return null;
                    }
                    dAbs = number3.doubleValue();
                    if (!z10) {
                        j10 = (long) dAbs;
                        if (dAbs == j10) {
                            return Long.valueOf(j10);
                        }
                    }
                    return Double.valueOf(dAbs);
                }
                return null;
            case 76514:
                if (!upperCase.equals("MOD") || args.size() < 2 || args.get(1).doubleValue() == 0.0d) {
                    return null;
                }
                dAbs = args.get(0).doubleValue() % args.get(1).doubleValue();
                if (!z10) {
                    j10 = (long) dAbs;
                    if (dAbs == j10) {
                        return Long.valueOf(j10);
                    }
                }
                return Double.valueOf(dAbs);
            case 76708:
                if (upperCase.equals("MUL")) {
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it7 = list.iterator();
                    while (it7.hasNext()) {
                        arrayList2.add(Double.valueOf(((Number) it7.next()).doubleValue()));
                    }
                    Iterator it8 = arrayList2.iterator();
                    if (!it8.hasNext()) {
                        throw new UnsupportedOperationException("Empty collection can't be reduced.");
                    }
                    Object next6 = it8.next();
                    while (it8.hasNext()) {
                        next6 = Double.valueOf(((Number) next6).doubleValue() * ((Number) it8.next()).doubleValue());
                    }
                    dAbs = ((Number) next6).doubleValue();
                    if (!z10) {
                        j10 = (long) dAbs;
                        if (dAbs == j10) {
                            return Long.valueOf(j10);
                        }
                    }
                    return Double.valueOf(dAbs);
                }
                return null;
            case 79416:
                if (!upperCase.equals("POW") || args.size() != 2) {
                    return null;
                }
                dAbs = Math.pow(args.get(0).doubleValue(), args.get(1).doubleValue());
                if (!z10) {
                    j10 = (long) dAbs;
                    if (dAbs == j10) {
                        return Long.valueOf(j10);
                    }
                }
                return Double.valueOf(dAbs);
            case 82464:
                if (!upperCase.equals("SUB") || args.size() < 2) {
                    return null;
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it9 = list.iterator();
                while (it9.hasNext()) {
                    arrayList3.add(Double.valueOf(((Number) it9.next()).doubleValue()));
                }
                Iterator it10 = arrayList3.iterator();
                if (!it10.hasNext()) {
                    throw new UnsupportedOperationException("Empty collection can't be reduced.");
                }
                Object next7 = it10.next();
                while (it10.hasNext()) {
                    next7 = Double.valueOf(((Number) next7).doubleValue() - ((Number) it10.next()).doubleValue());
                }
                dAbs = ((Number) next7).doubleValue();
                if (!z10) {
                    j10 = (long) dAbs;
                    if (dAbs == j10) {
                        return Long.valueOf(j10);
                    }
                }
                return Double.valueOf(dAbs);
            default:
                return null;
        }
    }
}
