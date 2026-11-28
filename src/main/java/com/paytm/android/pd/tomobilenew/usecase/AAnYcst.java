package com.paytm.android.pd.tomobilenew.usecase;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.chat.content.model.ChannelCustomType;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst {
    public final List aXYSYCVY;
    public final Integer eLbhX59K;
    public final boolean eszJ2B0a;

    public AAnYcst(boolean z10, List list, Integer num) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = list;
        this.eLbhX59K = num;
    }

    public final Integer aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final boolean eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return this.eszJ2B0a == aAnYcst.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K);
    }

    public final List eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.eszJ2B0a) * 31;
        List list = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.eLbhX59K;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0066  */
    public String toString() {
        String strJoinToString$default;
        List list = this.aXYSYCVY;
        if (list != null) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                Set<String> types = ((ChannelCustomType) it2.next()).getTypes();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(types, 10));
                Iterator<T> it3 = types.iterator();
                while (it3.hasNext()) {
                    arrayList2.add((String) it3.next());
                }
                arrayList.add(CollectionsKt.joinToString$default(arrayList2, " ,", null, null, 0, null, null, 62, null));
            }
            strJoinToString$default = CollectionsKt.joinToString$default(arrayList, ", ", null, null, 0, null, null, 62, null);
            if (strJoinToString$default == null) {
                strJoinToString$default = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
        } else {
            strJoinToString$default = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
        }
        return "ChatQueryRule(isPinned=" + this.eszJ2B0a + ", customTypes=" + strJoinToString$default + ", limit=" + this.eLbhX59K + ")";
    }
}
