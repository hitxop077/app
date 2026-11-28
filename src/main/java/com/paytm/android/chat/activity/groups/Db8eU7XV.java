package com.paytm.android.chat.activity.groups;

import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.chat.split.ChatLaunchMode;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class Db8eU7XV implements IJRDataModel {
    public static final int $stable = 0;
    private final double amount;
    private final ChatLaunchMode launchMode;
    private final B7egvu mode;
    private final DrXCNOo9 source;
    private final String splitDesc;
    private final String splitName;

    public Db8eU7XV(double d10, String splitName, String str, ChatLaunchMode launchMode, B7egvu mode, DrXCNOo9 source) {
        Intrinsics.checkNotNullParameter(splitName, "splitName");
        Intrinsics.checkNotNullParameter(launchMode, "launchMode");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(source, "source");
        this.amount = d10;
        this.splitName = splitName;
        this.splitDesc = str;
        this.launchMode = launchMode;
        this.mode = mode;
        this.source = source;
    }

    public static /* synthetic */ Db8eU7XV copy$default(Db8eU7XV db8eU7XV, double d10, String str, String str2, ChatLaunchMode chatLaunchMode, B7egvu b7egvu, DrXCNOo9 drXCNOo9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = db8eU7XV.amount;
        }
        double d11 = d10;
        if ((i10 & 2) != 0) {
            str = db8eU7XV.splitName;
        }
        String str3 = str;
        if ((i10 & 4) != 0) {
            str2 = db8eU7XV.splitDesc;
        }
        String str4 = str2;
        if ((i10 & 8) != 0) {
            chatLaunchMode = db8eU7XV.launchMode;
        }
        ChatLaunchMode chatLaunchMode2 = chatLaunchMode;
        if ((i10 & 16) != 0) {
            b7egvu = db8eU7XV.mode;
        }
        B7egvu b7egvu2 = b7egvu;
        if ((i10 & 32) != 0) {
            drXCNOo9 = db8eU7XV.source;
        }
        return db8eU7XV.copy(d11, str3, str4, chatLaunchMode2, b7egvu2, drXCNOo9);
    }

    public final double component1() {
        return this.amount;
    }

    public final String component2() {
        return this.splitName;
    }

    public final String component3() {
        return this.splitDesc;
    }

    public final ChatLaunchMode component4() {
        return this.launchMode;
    }

    public final B7egvu component5() {
        return this.mode;
    }

    public final DrXCNOo9 component6() {
        return this.source;
    }

    public final Db8eU7XV copy(double d10, String splitName, String str, ChatLaunchMode launchMode, B7egvu mode, DrXCNOo9 source) {
        Intrinsics.checkNotNullParameter(splitName, "splitName");
        Intrinsics.checkNotNullParameter(launchMode, "launchMode");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(source, "source");
        return new Db8eU7XV(d10, splitName, str, launchMode, mode, source);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Db8eU7XV)) {
            return false;
        }
        Db8eU7XV db8eU7XV = (Db8eU7XV) obj;
        return Double.compare(this.amount, db8eU7XV.amount) == 0 && Intrinsics.areEqual(this.splitName, db8eU7XV.splitName) && Intrinsics.areEqual(this.splitDesc, db8eU7XV.splitDesc) && this.launchMode == db8eU7XV.launchMode && this.mode == db8eU7XV.mode && Intrinsics.areEqual(this.source, db8eU7XV.source);
    }

    public final double getAmount() {
        return this.amount;
    }

    public final ChatLaunchMode getLaunchMode() {
        return this.launchMode;
    }

    public final B7egvu getMode() {
        return this.mode;
    }

    public final DrXCNOo9 getSource() {
        return this.source;
    }

    public final String getSplitDesc() {
        return this.splitDesc;
    }

    public final String getSplitName() {
        return this.splitName;
    }

    public int hashCode() {
        int iHashCode = ((Double.hashCode(this.amount) * 31) + this.splitName.hashCode()) * 31;
        String str = this.splitDesc;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.launchMode.hashCode()) * 31) + this.mode.hashCode()) * 31) + this.source.hashCode();
    }

    public String toString() {
        return "SplitLaunchParam(amount=" + this.amount + ", splitName=" + this.splitName + ", splitDesc=" + this.splitDesc + ", launchMode=" + this.launchMode + ", mode=" + this.mode + ", source=" + this.source + ")";
    }
}
