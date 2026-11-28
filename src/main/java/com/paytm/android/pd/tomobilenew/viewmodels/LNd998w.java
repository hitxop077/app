package com.paytm.android.pd.tomobilenew.viewmodels;

import com.paytm.android.pd.tomobile.entity.ContactDetail;
import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class LNd998w {
    public final boolean aXYSYCVY;
    public final boolean dUI84;
    public final boolean eLbhX59K;
    public final boolean eszJ2B0a;
    public final boolean ivfTYNl;
    public final boolean oZ7qYn;
    public final boolean osx7Pl0E;
    public final Map q1ORKN;
    public final ContactDetail qLLw0g;
    public final List rjljd6i;
    public final boolean zDWsfFRp;
    public final ContactDetail zPJpxWz;

    public LNd998w(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, List ids, ContactDetail contactDetail, ContactDetail contactDetail2, Map contactsShown) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(contactsShown, "contactsShown");
        this.eszJ2B0a = z10;
        this.aXYSYCVY = z11;
        this.eLbhX59K = z12;
        this.zDWsfFRp = z13;
        this.ivfTYNl = z14;
        this.osx7Pl0E = z15;
        this.dUI84 = z16;
        this.oZ7qYn = z17;
        this.rjljd6i = ids;
        this.zPJpxWz = contactDetail;
        this.qLLw0g = contactDetail2;
        this.q1ORKN = contactsShown;
    }

    public static /* synthetic */ LNd998w aXYSYCVY(LNd998w lNd998w, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, List list, ContactDetail contactDetail, ContactDetail contactDetail2, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = lNd998w.eszJ2B0a;
        }
        if ((i10 & 2) != 0) {
            z11 = lNd998w.aXYSYCVY;
        }
        if ((i10 & 4) != 0) {
            z12 = lNd998w.eLbhX59K;
        }
        if ((i10 & 8) != 0) {
            z13 = lNd998w.zDWsfFRp;
        }
        if ((i10 & 16) != 0) {
            z14 = lNd998w.ivfTYNl;
        }
        if ((i10 & 32) != 0) {
            z15 = lNd998w.osx7Pl0E;
        }
        if ((i10 & 64) != 0) {
            z16 = lNd998w.dUI84;
        }
        if ((i10 & 128) != 0) {
            z17 = lNd998w.oZ7qYn;
        }
        if ((i10 & 256) != 0) {
            list = lNd998w.rjljd6i;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            contactDetail = lNd998w.zPJpxWz;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            contactDetail2 = lNd998w.qLLw0g;
        }
        if ((i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
            map = lNd998w.q1ORKN;
        }
        ContactDetail contactDetail3 = contactDetail2;
        Map map2 = map;
        List list2 = list;
        ContactDetail contactDetail4 = contactDetail;
        boolean z18 = z16;
        boolean z19 = z17;
        boolean z20 = z14;
        boolean z21 = z15;
        return lNd998w.eszJ2B0a(z10, z11, z12, z13, z20, z21, z18, z19, list2, contactDetail4, contactDetail3, map2);
    }

    public final ContactDetail dUI84() {
        return this.qLLw0g;
    }

    public final boolean eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return this.eszJ2B0a == lNd998w.eszJ2B0a && this.aXYSYCVY == lNd998w.aXYSYCVY && this.eLbhX59K == lNd998w.eLbhX59K && this.zDWsfFRp == lNd998w.zDWsfFRp && this.ivfTYNl == lNd998w.ivfTYNl && this.osx7Pl0E == lNd998w.osx7Pl0E && this.dUI84 == lNd998w.dUI84 && this.oZ7qYn == lNd998w.oZ7qYn && Intrinsics.areEqual(this.rjljd6i, lNd998w.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, lNd998w.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, lNd998w.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, lNd998w.q1ORKN);
    }

    public final LNd998w eszJ2B0a(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, List ids, ContactDetail contactDetail, ContactDetail contactDetail2, Map contactsShown) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(contactsShown, "contactsShown");
        return new LNd998w(z10, z11, z12, z13, z14, z15, z16, z17, ids, contactDetail, contactDetail2, contactsShown);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((Boolean.hashCode(this.eszJ2B0a) * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + Boolean.hashCode(this.zDWsfFRp)) * 31) + Boolean.hashCode(this.ivfTYNl)) * 31) + Boolean.hashCode(this.osx7Pl0E)) * 31) + Boolean.hashCode(this.dUI84)) * 31) + Boolean.hashCode(this.oZ7qYn)) * 31) + this.rjljd6i.hashCode()) * 31;
        ContactDetail contactDetail = this.zPJpxWz;
        int iHashCode2 = (iHashCode + (contactDetail == null ? 0 : contactDetail.hashCode())) * 31;
        ContactDetail contactDetail2 = this.qLLw0g;
        return ((iHashCode2 + (contactDetail2 != null ? contactDetail2.hashCode() : 0)) * 31) + this.q1ORKN.hashCode();
    }

    public final Map ivfTYNl() {
        return this.q1ORKN;
    }

    public final ContactDetail oZ7qYn() {
        return this.zPJpxWz;
    }

    public final List osx7Pl0E() {
        return this.rjljd6i;
    }

    public final boolean q1ORKN() {
        return this.osx7Pl0E;
    }

    public final boolean qLLw0g() {
        return this.zDWsfFRp;
    }

    public final boolean rjljd6i() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "RecentsScreenState(areContactsPresent=" + this.eszJ2B0a + ", isContactsPermissionGranted=" + this.aXYSYCVY + ", areRecentsPresent=" + this.eLbhX59K + ", isMapperApiCalled=" + this.zDWsfFRp + ", isVpaApiCalled=" + this.ivfTYNl + ", isMapperResultShown=" + this.osx7Pl0E + ", isVpaResultShown=" + this.dUI84 + ", isInviteUser=" + this.oZ7qYn + ", ids=" + this.rjljd6i + ", personalDetails=" + this.zPJpxWz + ", merchantDetails=" + this.qLLw0g + ", contactsShown=" + this.q1ORKN + ")";
    }

    public final boolean uTIfLNK0() {
        return this.ivfTYNl;
    }

    public final boolean uYRSwDm() {
        return this.dUI84;
    }

    public final boolean zDWsfFRp() {
        return this.eLbhX59K;
    }

    public final boolean zPJpxWz() {
        return this.oZ7qYn;
    }

    public /* synthetic */ LNd998w(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, List list, ContactDetail contactDetail, ContactDetail contactDetail2, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? false : z12, (i10 & 8) != 0 ? false : z13, (i10 & 16) != 0 ? false : z14, (i10 & 32) != 0 ? false : z15, (i10 & 64) != 0 ? false : z16, (i10 & 128) != 0 ? false : z17, (i10 & 256) != 0 ? CollectionsKt.emptyList() : list, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : contactDetail, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : contactDetail2, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? MapsKt.emptyMap() : map);
    }
}
