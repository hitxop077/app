package androidx.room;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Jg4Z0Io9 {
    public final int[] aXYSYCVY;
    public final String[] eLbhX59K;
    public final NUIvmoc.AAnYcst eszJ2B0a;
    public final Set zDWsfFRp;

    public Jg4Z0Io9(NUIvmoc.AAnYcst observer, int[] tableIds, String[] tableNames) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        Intrinsics.checkNotNullParameter(tableIds, "tableIds");
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        this.eszJ2B0a = observer;
        this.aXYSYCVY = tableIds;
        this.eLbhX59K = tableNames;
        if (tableIds.length != tableNames.length) {
            throw new IllegalStateException("Check failed.");
        }
        this.zDWsfFRp = !(tableNames.length == 0) ? SetsKt.setOf(tableNames[0]) : SetsKt.emptySet();
    }

    public final int[] aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final void eLbhX59K(Set invalidatedTablesIds) {
        Set setEmptySet;
        Intrinsics.checkNotNullParameter(invalidatedTablesIds, "invalidatedTablesIds");
        int[] iArr = this.aXYSYCVY;
        int length = iArr.length;
        if (length != 0) {
            int i10 = 0;
            if (length != 1) {
                Set setCreateSetBuilder = SetsKt.createSetBuilder();
                int[] iArr2 = this.aXYSYCVY;
                int length2 = iArr2.length;
                int i11 = 0;
                while (i10 < length2) {
                    int i12 = i11 + 1;
                    if (invalidatedTablesIds.contains(Integer.valueOf(iArr2[i10]))) {
                        setCreateSetBuilder.add(this.eLbhX59K[i11]);
                    }
                    i10++;
                    i11 = i12;
                }
                setEmptySet = SetsKt.build(setCreateSetBuilder);
            } else {
                setEmptySet = invalidatedTablesIds.contains(Integer.valueOf(iArr[0])) ? this.zDWsfFRp : SetsKt.emptySet();
            }
        } else {
            setEmptySet = SetsKt.emptySet();
        }
        if (setEmptySet.isEmpty()) {
            return;
        }
        this.eszJ2B0a.eLbhX59K(setEmptySet);
    }

    public final NUIvmoc.AAnYcst eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public final void zDWsfFRp(Set invalidatedTablesNames) {
        Set setEmptySet;
        Intrinsics.checkNotNullParameter(invalidatedTablesNames, "invalidatedTablesNames");
        int length = this.eLbhX59K.length;
        if (length == 0) {
            setEmptySet = SetsKt.emptySet();
        } else if (length == 1) {
            Set set = invalidatedTablesNames;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                Iterator it2 = set.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (StringsKt.equals((String) it2.next(), this.eLbhX59K[0], true)) {
                            setEmptySet = this.zDWsfFRp;
                            break;
                        }
                    } else {
                        setEmptySet = SetsKt.emptySet();
                        break;
                    }
                }
            } else {
                setEmptySet = SetsKt.emptySet();
                break;
            }
        } else {
            Set setCreateSetBuilder = SetsKt.createSetBuilder();
            Iterator it3 = invalidatedTablesNames.iterator();
            while (it3.hasNext()) {
                String str = (String) it3.next();
                for (String str2 : this.eLbhX59K) {
                    if (StringsKt.equals(str2, str, true)) {
                        setCreateSetBuilder.add(str2);
                        break;
                    }
                }
            }
            setEmptySet = SetsKt.build(setCreateSetBuilder);
        }
        if (setEmptySet.isEmpty()) {
            return;
        }
        this.eszJ2B0a.eLbhX59K(setEmptySet);
    }
}
