package com.paytm.android.pd.tomobilenew.adapters;

import com.paytm.android.pd.tomobile.entity.ContactDetail;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class VI3TfJlk extends androidx.recyclerview.widget.JQAVH.XbU7b {
    @Override // androidx.recyclerview.widget.JQAVH.XbU7b
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public boolean areItemsTheSame(IJRDataModel oldItem, IJRDataModel newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        if ((oldItem instanceof ContactDetail) && (newItem instanceof ContactDetail)) {
            return Intrinsics.areEqual(((ContactDetail) oldItem).getContactId(), ((ContactDetail) newItem).getContactId());
        }
        if ((oldItem instanceof com.paytm.android.pd.tomobile.entity.N1vNRFSd) && (newItem instanceof com.paytm.android.pd.tomobile.entity.N1vNRFSd)) {
            return ((com.paytm.android.pd.tomobile.entity.N1vNRFSd) oldItem).getGroupId() == ((com.paytm.android.pd.tomobile.entity.N1vNRFSd) newItem).getGroupId();
        }
        if ((oldItem instanceof com.paytm.android.pd.tomobile.entity.RFQ3AA8) && (newItem instanceof com.paytm.android.pd.tomobile.entity.RFQ3AA8)) {
            return Intrinsics.areEqual(((com.paytm.android.pd.tomobile.entity.RFQ3AA8) oldItem).getTitle(), ((com.paytm.android.pd.tomobile.entity.RFQ3AA8) newItem).getTitle());
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.JQAVH.XbU7b
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public boolean areContentsTheSame(IJRDataModel oldItem, IJRDataModel newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        if ((oldItem instanceof ContactDetail) && (newItem instanceof ContactDetail)) {
            ContactDetail contactDetail = (ContactDetail) oldItem;
            ContactDetail contactDetail2 = (ContactDetail) newItem;
            return Intrinsics.areEqual(contactDetail.getContactId(), contactDetail2.getContactId()) && Intrinsics.areEqual(contactDetail.getContactName(), contactDetail2.getContactName()) && Intrinsics.areEqual(contactDetail.getDisplayName(), contactDetail2.getDisplayName()) && Intrinsics.areEqual(contactDetail.getDisplayProfileHex(), contactDetail2.getDisplayProfileHex()) && Intrinsics.areEqual(contactDetail.getDisplayImageUrl(), contactDetail2.getDisplayImageUrl()) && Intrinsics.areEqual(contactDetail.getNameSearchStartIndex(), contactDetail2.getNameSearchStartIndex()) && Intrinsics.areEqual(contactDetail.getNameSearchEndIndex(), contactDetail2.getNameSearchEndIndex()) && Intrinsics.areEqual(contactDetail.getNumberSearchStartIndex(), contactDetail2.getNumberSearchStartIndex()) && contactDetail.getReceiverUserState() == contactDetail2.getReceiverUserState() && Intrinsics.areEqual(contactDetail.getInputStringCheck(), contactDetail2.getInputStringCheck()) && Intrinsics.areEqual(contactDetail.getNumberSearchEndIndex(), contactDetail2.getNumberSearchEndIndex());
        }
        if ((oldItem instanceof com.paytm.android.pd.tomobile.entity.N1vNRFSd) && (newItem instanceof com.paytm.android.pd.tomobile.entity.N1vNRFSd)) {
            com.paytm.android.pd.tomobile.entity.N1vNRFSd n1vNRFSd = (com.paytm.android.pd.tomobile.entity.N1vNRFSd) oldItem;
            com.paytm.android.pd.tomobile.entity.N1vNRFSd n1vNRFSd2 = (com.paytm.android.pd.tomobile.entity.N1vNRFSd) newItem;
            return Intrinsics.areEqual(n1vNRFSd.getTitle(), n1vNRFSd2.getTitle()) && Intrinsics.areEqual(n1vNRFSd.getSubtitle(), n1vNRFSd2.getSubtitle());
        }
        if ((oldItem instanceof com.paytm.android.pd.tomobile.entity.RFQ3AA8) && (newItem instanceof com.paytm.android.pd.tomobile.entity.RFQ3AA8)) {
            return Intrinsics.areEqual(((com.paytm.android.pd.tomobile.entity.RFQ3AA8) oldItem).getTitle(), ((com.paytm.android.pd.tomobile.entity.RFQ3AA8) newItem).getTitle());
        }
        return false;
    }
}
