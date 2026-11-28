package com.paytm.android.pd.tomobile.entity;

import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class Bv3FS implements IJRDataModel {
    public static final int $stable = 0;
    public static final MY3jR Companion = new MY3jR(null);
    public static final int MAPPER = 1002;
    public static final int VPA = 1001;
    private final int groupId;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public Bv3FS(int i10) {
        this.groupId = i10;
    }

    public static /* synthetic */ Bv3FS copy$default(Bv3FS bv3FS, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = bv3FS.groupId;
        }
        return bv3FS.copy(i10);
    }

    public final int component1() {
        return this.groupId;
    }

    public final Bv3FS copy(int i10) {
        return new Bv3FS(i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Bv3FS) && this.groupId == ((Bv3FS) obj).groupId;
    }

    public final int getGroupId() {
        return this.groupId;
    }

    public int hashCode() {
        return Integer.hashCode(this.groupId);
    }

    public String toString() {
        return "ShimmerDataBean(groupId=" + this.groupId + ")";
    }
}
