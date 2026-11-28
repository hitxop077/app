package p186g2;

import androidx.recyclerview.widget.JQAVH;
import com.paytm.android.chat.contact.XbU7b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class N1vNRFSd extends JQAVH.XbU7b {
    @Override // androidx.recyclerview.widget.JQAVH.XbU7b
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public boolean areItemsTheSame(XbU7b oldItem, XbU7b newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return Intrinsics.areEqual(oldItem.getPhnNo(), newItem.getPhnNo());
    }

    @Override // androidx.recyclerview.widget.JQAVH.XbU7b
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public boolean areContentsTheSame(XbU7b oldItem, XbU7b newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return Intrinsics.areEqual(oldItem.getContactId(), newItem.getContactId()) && Intrinsics.areEqual(oldItem.getPhnNo(), newItem.getPhnNo()) && Intrinsics.areEqual(oldItem.getName(), newItem.getName()) && Intrinsics.areEqual(oldItem.getPhotoUri(), newItem.getPhotoUri()) && oldItem.isSelected() == newItem.isSelected() && oldItem.isValidUser() == newItem.isValidUser() && oldItem.isDividerVisible() == newItem.isDividerVisible();
    }
}
