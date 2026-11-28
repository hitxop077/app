package com.google.android.gms.internal.mlkit_vision_text_common;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 extends AL02fFI {
    public final /* synthetic */ N1vNRFSd njNibPNp;

    public RFQ3AA8(N1vNRFSd n1vNRFSd) {
        this.njNibPNp = n1vNRFSd;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.AL02fFI
    public final Map aXYSYCVY() {
        return this.njNibPNp;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.AL02fFI, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Set setEntrySet = this.njNibPNp.gmzPK.entrySet();
        setEntrySet.getClass();
        try {
            return setEntrySet.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new LNd998w(this.njNibPNp);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!contains(obj)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Objects.requireNonNull(entry);
        N1vNRFSd n1vNRFSd = this.njNibPNp;
        VVpVRy.zzk(n1vNRFSd.zYD7SXW6, entry.getKey());
        return true;
    }
}
