package net.one97.paytm.design.element.actionsheet.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\bX\b\u0087\b\u0018\u00002\u00020\u0001B¥\u0003\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\t\u0012\b\b\u0002\u0010\u0012\u001a\u00020\t\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0014\u001a\u00020\t\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0018\u001a\u00020\t\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0005\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010!\u001a\u00020\u0002\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010#\u001a\u00020\u0002\u0012\b\b\u0002\u0010$\u001a\u00020\u0005\u0012\b\b\u0002\u0010%\u001a\u00020\u0005\u0012\b\b\u0002\u0010&\u001a\u00020\t\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010(\u001a\u00020\u0005\u0012\b\b\u0002\u0010)\u001a\u00020\u0002\u0012\b\b\u0002\u0010*\u001a\u00020\u0002\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b,\u0010-J\u001d\u00102\u001a\u0002012\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020\u0005¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\u0005¢\u0006\u0004\b4\u00105J\u0010\u00106\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b6\u00107J\u0010\u00108\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b8\u00105J\u001a\u0010;\u001a\u00020\t2\b\u0010:\u001a\u0004\u0018\u000109HÖ\u0003¢\u0006\u0004\b;\u0010<R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u00107R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b@\u0010>\u001a\u0004\bA\u00107R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u00105R\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bI\u0010G\u001a\u0004\bJ\u00105R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u0017\u0010\u000b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bO\u0010G\u001a\u0004\bP\u00105R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\bQ\u0010C\u001a\u0004\bR\u0010ER\u0017\u0010\r\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bS\u0010G\u001a\u0004\bT\u00105R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bU\u0010>\u001a\u0004\bV\u00107R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\bW\u0010C\u001a\u0004\bX\u0010ER\u0017\u0010\u0010\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bY\u0010G\u001a\u0004\bZ\u00105R\u0017\u0010\u0011\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b[\u0010L\u001a\u0004\b\\\u0010NR\u0017\u0010\u0012\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b]\u0010L\u001a\u0004\b^\u0010NR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b_\u0010C\u001a\u0004\b`\u0010ER\u0017\u0010\u0014\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\ba\u0010L\u001a\u0004\bb\u0010NR\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bc\u0010>\u001a\u0004\bd\u00107R\u0017\u0010\u0016\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\be\u0010G\u001a\u0004\bf\u00105R\u0017\u0010\u0017\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bg\u0010G\u001a\u0004\bh\u00105R\u0017\u0010\u0018\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\bi\u0010L\u001a\u0004\bj\u0010NR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\bk\u0010C\u001a\u0004\bl\u0010ER\u0017\u0010\u001a\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bm\u0010G\u001a\u0004\bn\u00105R\u0017\u0010\u001b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bo\u0010>\u001a\u0004\bp\u00107R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\bq\u0010C\u001a\u0004\br\u0010ER\u0017\u0010\u001d\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bs\u0010G\u001a\u0004\bt\u00105R\u0017\u0010\u001e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bu\u0010>\u001a\u0004\bv\u00107R\u0017\u0010\u001f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bw\u0010G\u001a\u0004\bx\u00105R\u0019\u0010 \u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\by\u0010C\u001a\u0004\bz\u0010ER\u0017\u0010!\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b{\u0010>\u001a\u0004\b|\u00107R\u0019\u0010\"\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b}\u0010C\u001a\u0004\b~\u0010ER\u0018\u0010#\u001a\u00020\u00028\u0006¢\u0006\r\n\u0004\b\u007f\u0010>\u001a\u0005\b\u0080\u0001\u00107R\u0019\u0010$\u001a\u00020\u00058\u0006¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010G\u001a\u0005\b\u0082\u0001\u00105R\u0019\u0010%\u001a\u00020\u00058\u0006¢\u0006\u000e\n\u0005\b\u0083\u0001\u0010G\u001a\u0005\b\u0084\u0001\u00105R\u0019\u0010&\u001a\u00020\t8\u0006¢\u0006\u000e\n\u0005\b\u0085\u0001\u0010L\u001a\u0005\b\u0086\u0001\u0010NR\u001b\u0010'\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\u000e\n\u0005\b\u0087\u0001\u0010C\u001a\u0005\b\u0088\u0001\u0010ER\u0019\u0010(\u001a\u00020\u00058\u0006¢\u0006\u000e\n\u0005\b\u0089\u0001\u0010G\u001a\u0005\b\u008a\u0001\u00105R\u0019\u0010)\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u008b\u0001\u0010>\u001a\u0005\b\u008c\u0001\u00107R\u0019\u0010*\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u008d\u0001\u0010>\u001a\u0005\b\u008e\u0001\u00107R\u001b\u0010+\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\u000e\n\u0005\b\u008f\u0001\u0010C\u001a\u0005\b\u0090\u0001\u0010E¨\u0006\u0091\u0001"}, d2 = {"Lnet/one97/paytm/design/element/actionsheet/config/PaytmListItemHeaderConfig;", "Landroid/os/Parcelable;", "", "primaryText", "secondaryText", "", "primaryIcon", "leftViewAlignment", "rightViewAlignment", "", "separator", "leftComponent", "leftComponentIcon", "listItemAvatarType", "listItemAvatarInitials", "listItemAvatarDrawable", "rightComponent", "rightComponentCheckboxChecked", "rightComponentRadioChecked", "rightComponentIcon", "rightComponentToggleChecked", "rightComponentBadgeText", "rightComponentBadgeContext", "rightComponentBadgeType", "rightComponentBadgeIsMuted", "rightComponentBadgeIcon", "rightComponentBadgeIconPosition", "rightComponentButtonText", "rightComponentButtonIcon", "rightComponentButtonType", "rightComponentLegendStatusText", "rightComponentLegendStatusType", "rightComponentLegendStatusDrawable", "rightComponentMetaText", "rightComponentMetaRightDrawable", "rightComponentMetaBadgeText", "rightComponentMetaBadgeContext", "rightComponentMetaBadgeType", "rightComponentMetaBadgeIsMuted", "rightComponentMetaBadgeIcon", "rightComponentMetaBadgeIconPosition", "rightComponentDetailText", "rightComponentDetailMetaText", "rightComponentDetailMetaRightDrawable", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;IIZILjava/lang/Integer;ILjava/lang/String;Ljava/lang/Integer;IZZLjava/lang/Integer;ZLjava/lang/String;IIZLjava/lang/Integer;ILjava/lang/String;Ljava/lang/Integer;ILjava/lang/String;ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;IIZLjava/lang/Integer;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "getPrimaryText", "vo5p9AUA", "getSecondaryText", "gmzPK", "Ljava/lang/Integer;", "getPrimaryIcon", "()Ljava/lang/Integer;", "zYD7SXW6", "I", "getLeftViewAlignment", "xINpNt2d", "getRightViewAlignment", "fdmP9GD", "Z", "getSeparator", "()Z", "vskcqLTQ", "getLeftComponent", "pz7TsV", "getLeftComponentIcon", "dNE3s", "getListItemAvatarType", "i2VlO", "getListItemAvatarInitials", "zigsCJW", "getListItemAvatarDrawable", "ca3iT", "getRightComponent", "bBHqyf", "getRightComponentCheckboxChecked", "xnFvJEz", "getRightComponentRadioChecked", "cOkM2", "getRightComponentIcon", "sRtu3PUY", "getRightComponentToggleChecked", "ytgMq", "getRightComponentBadgeText", "lw3QOa", "getRightComponentBadgeContext", "qLTwSRg", "getRightComponentBadgeType", "kEFka3", "getRightComponentBadgeIsMuted", "nhkrxQ", "getRightComponentBadgeIcon", "gzG2nSGx", "getRightComponentBadgeIconPosition", "aunfN", "getRightComponentButtonText", "lxTJQA", "getRightComponentButtonIcon", "c7YX1WU9", "getRightComponentButtonType", "unpHX", "getRightComponentLegendStatusText", "jac3rpKK", "getRightComponentLegendStatusType", "egwiL", "getRightComponentLegendStatusDrawable", "hPPIn", "getRightComponentMetaText", "tEbMphw", "getRightComponentMetaRightDrawable", "vzUOf", "getRightComponentMetaBadgeText", "tsE7SX", "getRightComponentMetaBadgeContext", "rNBr2J6", "getRightComponentMetaBadgeType", "gWHlGdCk", "getRightComponentMetaBadgeIsMuted", "mmRtg", "getRightComponentMetaBadgeIcon", "iAc5tE", "getRightComponentMetaBadgeIconPosition", "jjhZYMmG", "getRightComponentDetailText", "xDFeab8G", "getRightComponentDetailMetaText", "kTQyJgB", "getRightComponentDetailMetaRightDrawable", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PaytmListItemHeaderConfig implements Parcelable {
    public static final Parcelable.Creator<PaytmListItemHeaderConfig> CREATOR = new MY3jR();
    public static final int qfNLGfG = 8;

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata and from toString */
    public final String rightComponentButtonText;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata and from toString */
    public final boolean rightComponentCheckboxChecked;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata and from toString */
    public final int rightComponentButtonType;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata and from toString */
    public final Integer rightComponentIcon;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata and from toString */
    public final int rightComponent;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata and from toString */
    public final int listItemAvatarType;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata and from toString */
    public final Integer rightComponentLegendStatusDrawable;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata and from toString */
    public final boolean separator;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata and from toString */
    public final boolean rightComponentMetaBadgeIsMuted;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public final Integer primaryIcon;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata and from toString */
    public final int rightComponentBadgeIconPosition;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata and from toString */
    public final String rightComponentMetaText;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata and from toString */
    public final String listItemAvatarInitials;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata and from toString */
    public final int rightComponentMetaBadgeIconPosition;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata and from toString */
    public final int rightComponentLegendStatusType;

    /* JADX INFO: renamed from: jjhZYMmG, reason: from kotlin metadata and from toString */
    public final String rightComponentDetailText;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata and from toString */
    public final boolean rightComponentBadgeIsMuted;

    /* JADX INFO: renamed from: kTQyJgB, reason: from kotlin metadata and from toString */
    public final Integer rightComponentDetailMetaRightDrawable;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata and from toString */
    public final int rightComponentBadgeContext;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata and from toString */
    public final Integer rightComponentButtonIcon;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata and from toString */
    public final Integer rightComponentMetaBadgeIcon;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata and from toString */
    public final Integer rightComponentBadgeIcon;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public final String primaryText;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata and from toString */
    public final Integer leftComponentIcon;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata and from toString */
    public final int rightComponentBadgeType;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata and from toString */
    public final int rightComponentMetaBadgeType;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata and from toString */
    public final boolean rightComponentToggleChecked;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata and from toString */
    public final Integer rightComponentMetaRightDrawable;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata and from toString */
    public final int rightComponentMetaBadgeContext;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata and from toString */
    public final String rightComponentLegendStatusText;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public final String secondaryText;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata and from toString */
    public final int leftComponent;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata and from toString */
    public final String rightComponentMetaBadgeText;

    /* JADX INFO: renamed from: xDFeab8G, reason: from kotlin metadata and from toString */
    public final String rightComponentDetailMetaText;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata and from toString */
    public final int rightViewAlignment;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata and from toString */
    public final boolean rightComponentRadioChecked;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata and from toString */
    public final String rightComponentBadgeText;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata and from toString */
    public final int leftViewAlignment;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata and from toString */
    public final Integer listItemAvatarDrawable;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final PaytmListItemHeaderConfig[] newArray(int i10) {
            return new PaytmListItemHeaderConfig[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final PaytmListItemHeaderConfig createFromParcel(Parcel parcel) {
            boolean z10;
            boolean z11;
            boolean z12;
            boolean z13;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            int i10 = parcel.readInt();
            int i11 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z11 = false;
                z10 = true;
            } else {
                z10 = false;
                z11 = false;
            }
            int i12 = parcel.readInt();
            Integer numValueOf2 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            boolean z14 = z11;
            int i13 = parcel.readInt();
            Integer num = numValueOf2;
            String string3 = parcel.readString();
            Integer numValueOf3 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            boolean z15 = true;
            int i14 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z12 = z14;
                z13 = true;
            } else {
                z12 = z14;
                z13 = z12;
            }
            if (parcel.readInt() == 0) {
                z15 = z12;
            }
            Integer numValueOf4 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            boolean z16 = z12;
            if (parcel.readInt() == 0) {
                z15 = z16;
            }
            Integer num2 = numValueOf4;
            String string4 = parcel.readString();
            boolean z17 = true;
            int i15 = parcel.readInt();
            int i16 = parcel.readInt();
            if (parcel.readInt() == 0) {
                z17 = z16;
            }
            Integer numValueOf5 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            int i17 = parcel.readInt();
            Integer num3 = numValueOf5;
            String string5 = parcel.readString();
            Integer numValueOf6 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            int i18 = parcel.readInt();
            Integer num4 = numValueOf6;
            String string6 = parcel.readString();
            int i19 = parcel.readInt();
            Integer numValueOf7 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            String string7 = parcel.readString();
            Integer numValueOf8 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            String string8 = parcel.readString();
            boolean z18 = true;
            Integer num5 = numValueOf7;
            Integer num6 = numValueOf8;
            int i20 = parcel.readInt();
            int i21 = parcel.readInt();
            if (parcel.readInt() == 0) {
                z18 = z16;
            }
            return new PaytmListItemHeaderConfig(string, string2, numValueOf, i10, i11, z10, i12, num, i13, string3, numValueOf3, i14, z13, z15, num2, z15, string4, i15, i16, z17, num3, i17, string5, num4, i18, string6, i19, num5, string7, num6, string8, i20, i21, z18, parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null);
        }
    }

    public PaytmListItemHeaderConfig(String primaryText, String str, Integer num, int i10, int i11, boolean z10, int i12, Integer num2, int i13, String str2, Integer num3, int i14, boolean z11, boolean z12, Integer num4, boolean z13, String rightComponentBadgeText, int i15, int i16, boolean z14, Integer num5, int i17, String rightComponentButtonText, Integer num6, int i18, String rightComponentLegendStatusText, int i19, Integer num7, String rightComponentMetaText, Integer num8, String rightComponentMetaBadgeText, int i20, int i21, boolean z15, Integer num9, int i22, String rightComponentDetailText, String rightComponentDetailMetaText, Integer num10) {
        Intrinsics.checkNotNullParameter(primaryText, "primaryText");
        Intrinsics.checkNotNullParameter(rightComponentBadgeText, "rightComponentBadgeText");
        Intrinsics.checkNotNullParameter(rightComponentButtonText, "rightComponentButtonText");
        Intrinsics.checkNotNullParameter(rightComponentLegendStatusText, "rightComponentLegendStatusText");
        Intrinsics.checkNotNullParameter(rightComponentMetaText, "rightComponentMetaText");
        Intrinsics.checkNotNullParameter(rightComponentMetaBadgeText, "rightComponentMetaBadgeText");
        Intrinsics.checkNotNullParameter(rightComponentDetailText, "rightComponentDetailText");
        Intrinsics.checkNotNullParameter(rightComponentDetailMetaText, "rightComponentDetailMetaText");
        this.primaryText = primaryText;
        this.secondaryText = str;
        this.primaryIcon = num;
        this.leftViewAlignment = i10;
        this.rightViewAlignment = i11;
        this.separator = z10;
        this.leftComponent = i12;
        this.leftComponentIcon = num2;
        this.listItemAvatarType = i13;
        this.listItemAvatarInitials = str2;
        this.listItemAvatarDrawable = num3;
        this.rightComponent = i14;
        this.rightComponentCheckboxChecked = z11;
        this.rightComponentRadioChecked = z12;
        this.rightComponentIcon = num4;
        this.rightComponentToggleChecked = z13;
        this.rightComponentBadgeText = rightComponentBadgeText;
        this.rightComponentBadgeContext = i15;
        this.rightComponentBadgeType = i16;
        this.rightComponentBadgeIsMuted = z14;
        this.rightComponentBadgeIcon = num5;
        this.rightComponentBadgeIconPosition = i17;
        this.rightComponentButtonText = rightComponentButtonText;
        this.rightComponentButtonIcon = num6;
        this.rightComponentButtonType = i18;
        this.rightComponentLegendStatusText = rightComponentLegendStatusText;
        this.rightComponentLegendStatusType = i19;
        this.rightComponentLegendStatusDrawable = num7;
        this.rightComponentMetaText = rightComponentMetaText;
        this.rightComponentMetaRightDrawable = num8;
        this.rightComponentMetaBadgeText = rightComponentMetaBadgeText;
        this.rightComponentMetaBadgeContext = i20;
        this.rightComponentMetaBadgeType = i21;
        this.rightComponentMetaBadgeIsMuted = z15;
        this.rightComponentMetaBadgeIcon = num9;
        this.rightComponentMetaBadgeIconPosition = i22;
        this.rightComponentDetailText = rightComponentDetailText;
        this.rightComponentDetailMetaText = rightComponentDetailMetaText;
        this.rightComponentDetailMetaRightDrawable = num10;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaytmListItemHeaderConfig)) {
            return false;
        }
        PaytmListItemHeaderConfig paytmListItemHeaderConfig = (PaytmListItemHeaderConfig) other;
        return Intrinsics.areEqual(this.primaryText, paytmListItemHeaderConfig.primaryText) && Intrinsics.areEqual(this.secondaryText, paytmListItemHeaderConfig.secondaryText) && Intrinsics.areEqual(this.primaryIcon, paytmListItemHeaderConfig.primaryIcon) && this.leftViewAlignment == paytmListItemHeaderConfig.leftViewAlignment && this.rightViewAlignment == paytmListItemHeaderConfig.rightViewAlignment && this.separator == paytmListItemHeaderConfig.separator && this.leftComponent == paytmListItemHeaderConfig.leftComponent && Intrinsics.areEqual(this.leftComponentIcon, paytmListItemHeaderConfig.leftComponentIcon) && this.listItemAvatarType == paytmListItemHeaderConfig.listItemAvatarType && Intrinsics.areEqual(this.listItemAvatarInitials, paytmListItemHeaderConfig.listItemAvatarInitials) && Intrinsics.areEqual(this.listItemAvatarDrawable, paytmListItemHeaderConfig.listItemAvatarDrawable) && this.rightComponent == paytmListItemHeaderConfig.rightComponent && this.rightComponentCheckboxChecked == paytmListItemHeaderConfig.rightComponentCheckboxChecked && this.rightComponentRadioChecked == paytmListItemHeaderConfig.rightComponentRadioChecked && Intrinsics.areEqual(this.rightComponentIcon, paytmListItemHeaderConfig.rightComponentIcon) && this.rightComponentToggleChecked == paytmListItemHeaderConfig.rightComponentToggleChecked && Intrinsics.areEqual(this.rightComponentBadgeText, paytmListItemHeaderConfig.rightComponentBadgeText) && this.rightComponentBadgeContext == paytmListItemHeaderConfig.rightComponentBadgeContext && this.rightComponentBadgeType == paytmListItemHeaderConfig.rightComponentBadgeType && this.rightComponentBadgeIsMuted == paytmListItemHeaderConfig.rightComponentBadgeIsMuted && Intrinsics.areEqual(this.rightComponentBadgeIcon, paytmListItemHeaderConfig.rightComponentBadgeIcon) && this.rightComponentBadgeIconPosition == paytmListItemHeaderConfig.rightComponentBadgeIconPosition && Intrinsics.areEqual(this.rightComponentButtonText, paytmListItemHeaderConfig.rightComponentButtonText) && Intrinsics.areEqual(this.rightComponentButtonIcon, paytmListItemHeaderConfig.rightComponentButtonIcon) && this.rightComponentButtonType == paytmListItemHeaderConfig.rightComponentButtonType && Intrinsics.areEqual(this.rightComponentLegendStatusText, paytmListItemHeaderConfig.rightComponentLegendStatusText) && this.rightComponentLegendStatusType == paytmListItemHeaderConfig.rightComponentLegendStatusType && Intrinsics.areEqual(this.rightComponentLegendStatusDrawable, paytmListItemHeaderConfig.rightComponentLegendStatusDrawable) && Intrinsics.areEqual(this.rightComponentMetaText, paytmListItemHeaderConfig.rightComponentMetaText) && Intrinsics.areEqual(this.rightComponentMetaRightDrawable, paytmListItemHeaderConfig.rightComponentMetaRightDrawable) && Intrinsics.areEqual(this.rightComponentMetaBadgeText, paytmListItemHeaderConfig.rightComponentMetaBadgeText) && this.rightComponentMetaBadgeContext == paytmListItemHeaderConfig.rightComponentMetaBadgeContext && this.rightComponentMetaBadgeType == paytmListItemHeaderConfig.rightComponentMetaBadgeType && this.rightComponentMetaBadgeIsMuted == paytmListItemHeaderConfig.rightComponentMetaBadgeIsMuted && Intrinsics.areEqual(this.rightComponentMetaBadgeIcon, paytmListItemHeaderConfig.rightComponentMetaBadgeIcon) && this.rightComponentMetaBadgeIconPosition == paytmListItemHeaderConfig.rightComponentMetaBadgeIconPosition && Intrinsics.areEqual(this.rightComponentDetailText, paytmListItemHeaderConfig.rightComponentDetailText) && Intrinsics.areEqual(this.rightComponentDetailMetaText, paytmListItemHeaderConfig.rightComponentDetailMetaText) && Intrinsics.areEqual(this.rightComponentDetailMetaRightDrawable, paytmListItemHeaderConfig.rightComponentDetailMetaRightDrawable);
    }

    public int hashCode() {
        int iHashCode = this.primaryText.hashCode() * 31;
        String str = this.secondaryText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.primaryIcon;
        int iHashCode3 = (((((((((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.leftViewAlignment)) * 31) + Integer.hashCode(this.rightViewAlignment)) * 31) + Boolean.hashCode(this.separator)) * 31) + Integer.hashCode(this.leftComponent)) * 31;
        Integer num2 = this.leftComponentIcon;
        int iHashCode4 = (((iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31) + Integer.hashCode(this.listItemAvatarType)) * 31;
        String str2 = this.listItemAvatarInitials;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num3 = this.listItemAvatarDrawable;
        int iHashCode6 = (((((((iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31) + Integer.hashCode(this.rightComponent)) * 31) + Boolean.hashCode(this.rightComponentCheckboxChecked)) * 31) + Boolean.hashCode(this.rightComponentRadioChecked)) * 31;
        Integer num4 = this.rightComponentIcon;
        int iHashCode7 = (((((((((((iHashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31) + Boolean.hashCode(this.rightComponentToggleChecked)) * 31) + this.rightComponentBadgeText.hashCode()) * 31) + Integer.hashCode(this.rightComponentBadgeContext)) * 31) + Integer.hashCode(this.rightComponentBadgeType)) * 31) + Boolean.hashCode(this.rightComponentBadgeIsMuted)) * 31;
        Integer num5 = this.rightComponentBadgeIcon;
        int iHashCode8 = (((((iHashCode7 + (num5 == null ? 0 : num5.hashCode())) * 31) + Integer.hashCode(this.rightComponentBadgeIconPosition)) * 31) + this.rightComponentButtonText.hashCode()) * 31;
        Integer num6 = this.rightComponentButtonIcon;
        int iHashCode9 = (((((((iHashCode8 + (num6 == null ? 0 : num6.hashCode())) * 31) + Integer.hashCode(this.rightComponentButtonType)) * 31) + this.rightComponentLegendStatusText.hashCode()) * 31) + Integer.hashCode(this.rightComponentLegendStatusType)) * 31;
        Integer num7 = this.rightComponentLegendStatusDrawable;
        int iHashCode10 = (((iHashCode9 + (num7 == null ? 0 : num7.hashCode())) * 31) + this.rightComponentMetaText.hashCode()) * 31;
        Integer num8 = this.rightComponentMetaRightDrawable;
        int iHashCode11 = (((((((((iHashCode10 + (num8 == null ? 0 : num8.hashCode())) * 31) + this.rightComponentMetaBadgeText.hashCode()) * 31) + Integer.hashCode(this.rightComponentMetaBadgeContext)) * 31) + Integer.hashCode(this.rightComponentMetaBadgeType)) * 31) + Boolean.hashCode(this.rightComponentMetaBadgeIsMuted)) * 31;
        Integer num9 = this.rightComponentMetaBadgeIcon;
        int iHashCode12 = (((((((iHashCode11 + (num9 == null ? 0 : num9.hashCode())) * 31) + Integer.hashCode(this.rightComponentMetaBadgeIconPosition)) * 31) + this.rightComponentDetailText.hashCode()) * 31) + this.rightComponentDetailMetaText.hashCode()) * 31;
        Integer num10 = this.rightComponentDetailMetaRightDrawable;
        return iHashCode12 + (num10 != null ? num10.hashCode() : 0);
    }

    public String toString() {
        return "PaytmListItemHeaderConfig(primaryText=" + this.primaryText + ", secondaryText=" + this.secondaryText + ", primaryIcon=" + this.primaryIcon + ", leftViewAlignment=" + this.leftViewAlignment + ", rightViewAlignment=" + this.rightViewAlignment + ", separator=" + this.separator + ", leftComponent=" + this.leftComponent + ", leftComponentIcon=" + this.leftComponentIcon + ", listItemAvatarType=" + this.listItemAvatarType + ", listItemAvatarInitials=" + this.listItemAvatarInitials + ", listItemAvatarDrawable=" + this.listItemAvatarDrawable + ", rightComponent=" + this.rightComponent + ", rightComponentCheckboxChecked=" + this.rightComponentCheckboxChecked + ", rightComponentRadioChecked=" + this.rightComponentRadioChecked + ", rightComponentIcon=" + this.rightComponentIcon + ", rightComponentToggleChecked=" + this.rightComponentToggleChecked + ", rightComponentBadgeText=" + this.rightComponentBadgeText + ", rightComponentBadgeContext=" + this.rightComponentBadgeContext + ", rightComponentBadgeType=" + this.rightComponentBadgeType + ", rightComponentBadgeIsMuted=" + this.rightComponentBadgeIsMuted + ", rightComponentBadgeIcon=" + this.rightComponentBadgeIcon + ", rightComponentBadgeIconPosition=" + this.rightComponentBadgeIconPosition + ", rightComponentButtonText=" + this.rightComponentButtonText + ", rightComponentButtonIcon=" + this.rightComponentButtonIcon + ", rightComponentButtonType=" + this.rightComponentButtonType + ", rightComponentLegendStatusText=" + this.rightComponentLegendStatusText + ", rightComponentLegendStatusType=" + this.rightComponentLegendStatusType + ", rightComponentLegendStatusDrawable=" + this.rightComponentLegendStatusDrawable + ", rightComponentMetaText=" + this.rightComponentMetaText + ", rightComponentMetaRightDrawable=" + this.rightComponentMetaRightDrawable + ", rightComponentMetaBadgeText=" + this.rightComponentMetaBadgeText + ", rightComponentMetaBadgeContext=" + this.rightComponentMetaBadgeContext + ", rightComponentMetaBadgeType=" + this.rightComponentMetaBadgeType + ", rightComponentMetaBadgeIsMuted=" + this.rightComponentMetaBadgeIsMuted + ", rightComponentMetaBadgeIcon=" + this.rightComponentMetaBadgeIcon + ", rightComponentMetaBadgeIconPosition=" + this.rightComponentMetaBadgeIconPosition + ", rightComponentDetailText=" + this.rightComponentDetailText + ", rightComponentDetailMetaText=" + this.rightComponentDetailMetaText + ", rightComponentDetailMetaRightDrawable=" + this.rightComponentDetailMetaRightDrawable + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.primaryText);
        dest.writeString(this.secondaryText);
        Integer num = this.primaryIcon;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeInt(this.leftViewAlignment);
        dest.writeInt(this.rightViewAlignment);
        dest.writeInt(this.separator ? 1 : 0);
        dest.writeInt(this.leftComponent);
        Integer num2 = this.leftComponentIcon;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeInt(this.listItemAvatarType);
        dest.writeString(this.listItemAvatarInitials);
        Integer num3 = this.listItemAvatarDrawable;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
        dest.writeInt(this.rightComponent);
        dest.writeInt(this.rightComponentCheckboxChecked ? 1 : 0);
        dest.writeInt(this.rightComponentRadioChecked ? 1 : 0);
        Integer num4 = this.rightComponentIcon;
        if (num4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num4.intValue());
        }
        dest.writeInt(this.rightComponentToggleChecked ? 1 : 0);
        dest.writeString(this.rightComponentBadgeText);
        dest.writeInt(this.rightComponentBadgeContext);
        dest.writeInt(this.rightComponentBadgeType);
        dest.writeInt(this.rightComponentBadgeIsMuted ? 1 : 0);
        Integer num5 = this.rightComponentBadgeIcon;
        if (num5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num5.intValue());
        }
        dest.writeInt(this.rightComponentBadgeIconPosition);
        dest.writeString(this.rightComponentButtonText);
        Integer num6 = this.rightComponentButtonIcon;
        if (num6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num6.intValue());
        }
        dest.writeInt(this.rightComponentButtonType);
        dest.writeString(this.rightComponentLegendStatusText);
        dest.writeInt(this.rightComponentLegendStatusType);
        Integer num7 = this.rightComponentLegendStatusDrawable;
        if (num7 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num7.intValue());
        }
        dest.writeString(this.rightComponentMetaText);
        Integer num8 = this.rightComponentMetaRightDrawable;
        if (num8 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num8.intValue());
        }
        dest.writeString(this.rightComponentMetaBadgeText);
        dest.writeInt(this.rightComponentMetaBadgeContext);
        dest.writeInt(this.rightComponentMetaBadgeType);
        dest.writeInt(this.rightComponentMetaBadgeIsMuted ? 1 : 0);
        Integer num9 = this.rightComponentMetaBadgeIcon;
        if (num9 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num9.intValue());
        }
        dest.writeInt(this.rightComponentMetaBadgeIconPosition);
        dest.writeString(this.rightComponentDetailText);
        dest.writeString(this.rightComponentDetailMetaText);
        Integer num10 = this.rightComponentDetailMetaRightDrawable;
        if (num10 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num10.intValue());
        }
    }
}
