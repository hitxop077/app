package com.paytm.android.pd.tomobile.entity;

import com.paytm.network.utils.RedirectTrail;
import kotlin.Pair;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.chat.content.model.MPCChatChannel;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class W7Cnq5 implements IJRDataModel {
    public static final int $stable = 8;
    private final boolean applyBlur;
    private final Pair<Integer, Integer> avatarColors;
    private final boolean canShowInwardTxnIcon;
    private final String identifierLine;
    private final String inwardTxnIconUrl;
    private final boolean isBusinessProfile;
    private final boolean isInwardTxn;
    private final MPCChatChannel mpcChatChannel;
    private final String previewTextAndDate;
    private final int recentListPosition;
    private final boolean showSubtitle;
    private final boolean showVerifiedNameInTitle;
    private final boolean showVerifiedTick;

    public W7Cnq5(boolean z10, MPCChatChannel mpcChatChannel, String previewTextAndDate, boolean z11, boolean z12, int i10, boolean z13, boolean z14, String str, boolean z15, String str2, boolean z16, Pair<Integer, Integer> avatarColors) {
        Intrinsics.checkNotNullParameter(mpcChatChannel, "mpcChatChannel");
        Intrinsics.checkNotNullParameter(previewTextAndDate, "previewTextAndDate");
        Intrinsics.checkNotNullParameter(avatarColors, "avatarColors");
        this.applyBlur = z10;
        this.mpcChatChannel = mpcChatChannel;
        this.previewTextAndDate = previewTextAndDate;
        this.isBusinessProfile = z11;
        this.showVerifiedTick = z12;
        this.recentListPosition = i10;
        this.showVerifiedNameInTitle = z13;
        this.showSubtitle = z14;
        this.identifierLine = str;
        this.isInwardTxn = z15;
        this.inwardTxnIconUrl = str2;
        this.canShowInwardTxnIcon = z16;
        this.avatarColors = avatarColors;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ W7Cnq5 copy$default(W7Cnq5 w7Cnq5, boolean z10, MPCChatChannel mPCChatChannel, String str, boolean z11, boolean z12, int i10, boolean z13, boolean z14, String str2, boolean z15, String str3, boolean z16, Pair pair, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = w7Cnq5.applyBlur;
        }
        return w7Cnq5.copy(z10, (i11 & 2) != 0 ? w7Cnq5.mpcChatChannel : mPCChatChannel, (i11 & 4) != 0 ? w7Cnq5.previewTextAndDate : str, (i11 & 8) != 0 ? w7Cnq5.isBusinessProfile : z11, (i11 & 16) != 0 ? w7Cnq5.showVerifiedTick : z12, (i11 & 32) != 0 ? w7Cnq5.recentListPosition : i10, (i11 & 64) != 0 ? w7Cnq5.showVerifiedNameInTitle : z13, (i11 & 128) != 0 ? w7Cnq5.showSubtitle : z14, (i11 & 256) != 0 ? w7Cnq5.identifierLine : str2, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? w7Cnq5.isInwardTxn : z15, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? w7Cnq5.inwardTxnIconUrl : str3, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? w7Cnq5.canShowInwardTxnIcon : z16, (i11 & 4096) != 0 ? w7Cnq5.avatarColors : pair);
    }

    public final boolean component1() {
        return this.applyBlur;
    }

    public final boolean component10() {
        return this.isInwardTxn;
    }

    public final String component11() {
        return this.inwardTxnIconUrl;
    }

    public final boolean component12() {
        return this.canShowInwardTxnIcon;
    }

    public final Pair<Integer, Integer> component13() {
        return this.avatarColors;
    }

    public final MPCChatChannel component2() {
        return this.mpcChatChannel;
    }

    public final String component3() {
        return this.previewTextAndDate;
    }

    public final boolean component4() {
        return this.isBusinessProfile;
    }

    public final boolean component5() {
        return this.showVerifiedTick;
    }

    public final int component6() {
        return this.recentListPosition;
    }

    public final boolean component7() {
        return this.showVerifiedNameInTitle;
    }

    public final boolean component8() {
        return this.showSubtitle;
    }

    public final String component9() {
        return this.identifierLine;
    }

    public final W7Cnq5 copy(boolean z10, MPCChatChannel mpcChatChannel, String previewTextAndDate, boolean z11, boolean z12, int i10, boolean z13, boolean z14, String str, boolean z15, String str2, boolean z16, Pair<Integer, Integer> avatarColors) {
        Intrinsics.checkNotNullParameter(mpcChatChannel, "mpcChatChannel");
        Intrinsics.checkNotNullParameter(previewTextAndDate, "previewTextAndDate");
        Intrinsics.checkNotNullParameter(avatarColors, "avatarColors");
        return new W7Cnq5(z10, mpcChatChannel, previewTextAndDate, z11, z12, i10, z13, z14, str, z15, str2, z16, avatarColors);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W7Cnq5)) {
            return false;
        }
        W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
        return this.applyBlur == w7Cnq5.applyBlur && Intrinsics.areEqual(this.mpcChatChannel, w7Cnq5.mpcChatChannel) && Intrinsics.areEqual(this.previewTextAndDate, w7Cnq5.previewTextAndDate) && this.isBusinessProfile == w7Cnq5.isBusinessProfile && this.showVerifiedTick == w7Cnq5.showVerifiedTick && this.recentListPosition == w7Cnq5.recentListPosition && this.showVerifiedNameInTitle == w7Cnq5.showVerifiedNameInTitle && this.showSubtitle == w7Cnq5.showSubtitle && Intrinsics.areEqual(this.identifierLine, w7Cnq5.identifierLine) && this.isInwardTxn == w7Cnq5.isInwardTxn && Intrinsics.areEqual(this.inwardTxnIconUrl, w7Cnq5.inwardTxnIconUrl) && this.canShowInwardTxnIcon == w7Cnq5.canShowInwardTxnIcon && Intrinsics.areEqual(this.avatarColors, w7Cnq5.avatarColors);
    }

    public final boolean getApplyBlur() {
        return this.applyBlur;
    }

    public final Pair<Integer, Integer> getAvatarColors() {
        return this.avatarColors;
    }

    public final boolean getCanShowInwardTxnIcon() {
        return this.canShowInwardTxnIcon;
    }

    public final String getIdentifierLine() {
        return this.identifierLine;
    }

    public final String getInwardTxnIconUrl() {
        return this.inwardTxnIconUrl;
    }

    public final MPCChatChannel getMpcChatChannel() {
        return this.mpcChatChannel;
    }

    public final String getPreviewTextAndDate() {
        return this.previewTextAndDate;
    }

    public final int getRecentListPosition() {
        return this.recentListPosition;
    }

    public final boolean getShowSubtitle() {
        return this.showSubtitle;
    }

    public final boolean getShowVerifiedNameInTitle() {
        return this.showVerifiedNameInTitle;
    }

    public final boolean getShowVerifiedTick() {
        return this.showVerifiedTick;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((Boolean.hashCode(this.applyBlur) * 31) + this.mpcChatChannel.hashCode()) * 31) + this.previewTextAndDate.hashCode()) * 31) + Boolean.hashCode(this.isBusinessProfile)) * 31) + Boolean.hashCode(this.showVerifiedTick)) * 31) + Integer.hashCode(this.recentListPosition)) * 31) + Boolean.hashCode(this.showVerifiedNameInTitle)) * 31) + Boolean.hashCode(this.showSubtitle)) * 31;
        String str = this.identifierLine;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isInwardTxn)) * 31;
        String str2 = this.inwardTxnIconUrl;
        return ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.canShowInwardTxnIcon)) * 31) + this.avatarColors.hashCode();
    }

    public final boolean isBusinessProfile() {
        return this.isBusinessProfile;
    }

    public final boolean isInwardTxn() {
        return this.isInwardTxn;
    }

    public String toString() {
        return "MPCChatChannelModel(applyBlur=" + this.applyBlur + ", mpcChatChannel=" + this.mpcChatChannel + ", previewTextAndDate=" + this.previewTextAndDate + ", isBusinessProfile=" + this.isBusinessProfile + ", showVerifiedTick=" + this.showVerifiedTick + ", recentListPosition=" + this.recentListPosition + ", showVerifiedNameInTitle=" + this.showVerifiedNameInTitle + ", showSubtitle=" + this.showSubtitle + ", identifierLine=" + this.identifierLine + ", isInwardTxn=" + this.isInwardTxn + ", inwardTxnIconUrl=" + this.inwardTxnIconUrl + ", canShowInwardTxnIcon=" + this.canShowInwardTxnIcon + ", avatarColors=" + this.avatarColors + ")";
    }

    public /* synthetic */ W7Cnq5(boolean z10, MPCChatChannel mPCChatChannel, String str, boolean z11, boolean z12, int i10, boolean z13, boolean z14, String str2, boolean z15, String str3, boolean z16, Pair pair, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z10, mPCChatChannel, str, z11, z12, i10, (i11 & 64) != 0 ? false : z13, (i11 & 128) != 0 ? true : z14, (i11 & 256) != 0 ? null : str2, z15, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str3, z16, pair);
    }
}
