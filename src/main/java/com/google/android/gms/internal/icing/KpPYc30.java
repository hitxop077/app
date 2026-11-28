package com.google.android.gms.internal.icing;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class KpPYc30 extends PNhZ1c {
    public static final Class eLbhX59K = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    public /* synthetic */ KpPYc30(D4KLUvX d4KLUvX) {
        super(null);
    }

    @Override // com.google.android.gms.internal.icing.PNhZ1c
    public final void aXYSYCVY(Object obj, Object obj2, long j10) {
        List list;
        List list2;
        List listRrOpSI;
        List list3 = (List) OTtpwH.rtsRj(obj2, j10);
        int size = list3.size();
        List list4 = (List) OTtpwH.rtsRj(obj, j10);
        if (list4.isEmpty()) {
            if (list4 instanceof IJQvNt) {
                listRrOpSI = new CuakH3s9(size);
            } else {
                listRrOpSI = ((list4 instanceof IGmZk) && (list4 instanceof Db8eU7XV)) ? ((Db8eU7XV) list4).rrOpSI(size) : new ArrayList(size);
            }
            OTtpwH.oyaOvpOs(obj, j10, listRrOpSI);
            list2 = listRrOpSI;
        } else {
            if (eLbhX59K.isAssignableFrom(list4.getClass())) {
                ArrayList arrayList = new ArrayList(list4.size() + size);
                arrayList.addAll(list4);
                OTtpwH.oyaOvpOs(obj, j10, arrayList);
                list = arrayList;
            } else if (list4 instanceof B7jyquGm) {
                CuakH3s9 cuakH3s9 = new CuakH3s9(list4.size() + size);
                cuakH3s9.addAll(cuakH3s9.size(), (B7jyquGm) list4);
                OTtpwH.oyaOvpOs(obj, j10, cuakH3s9);
                list = cuakH3s9;
            } else {
                boolean z10 = list4 instanceof IGmZk;
                list2 = list4;
                if (z10) {
                    boolean z11 = list4 instanceof Db8eU7XV;
                    list2 = list4;
                    if (z11) {
                        Db8eU7XV db8eU7XV = (Db8eU7XV) list4;
                        list2 = list4;
                        if (!db8eU7XV.zza()) {
                            Db8eU7XV db8eU7XVRrOpSI = db8eU7XV.rrOpSI(list4.size() + size);
                            OTtpwH.oyaOvpOs(obj, j10, db8eU7XVRrOpSI);
                            list2 = db8eU7XVRrOpSI;
                        }
                    }
                }
            }
            list2 = list;
        }
        int size2 = list2.size();
        int size3 = list3.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list3);
        }
        if (size2 > 0) {
            list3 = list2;
        }
        OTtpwH.oyaOvpOs(obj, j10, list3);
    }

    @Override // com.google.android.gms.internal.icing.PNhZ1c
    public final void eszJ2B0a(Object obj, long j10) {
        Object objUnmodifiableList;
        List list = (List) OTtpwH.rtsRj(obj, j10);
        if (list instanceof IJQvNt) {
            objUnmodifiableList = ((IJQvNt) list).oZ7qYn();
        } else {
            if (eLbhX59K.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof IGmZk) && (list instanceof Db8eU7XV)) {
                Db8eU7XV db8eU7XV = (Db8eU7XV) list;
                if (db8eU7XV.zza()) {
                    db8eU7XV.zzb();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        OTtpwH.oyaOvpOs(obj, j10, objUnmodifiableList);
    }
}
